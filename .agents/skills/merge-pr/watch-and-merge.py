#!/usr/bin/env python3
"""Watch a pull request until its checks finish, then merge it.

When GitHub reports the branch BEHIND its base, update the branch and watch the
new CI run, up to MAX_UPDATE_ROUNDS times. The merge is pinned to the head
commit whose checks passed, so a push that lands during the watch stops it.

Usage: watch-and-merge.py <pull-request-number> [poll-seconds]
                          [--repo OWNER/NAME] [--deadline-seconds N]

Exit codes:
  0    merged, or already merged
  1    a check failed, was cancelled, or needs manual approval
  2    GitHub reports the pull request not mergeable (blocked, conflicts,
       draft, changes requested), or updating the branch hit a conflict
  3    the update-branch cap was reached and the branch is still behind
  4    the pull request is closed
  5    the merge was queued or set to auto-merge, so nothing merged yet
  6    the head commit moved during the watch, so the merge was refused
  7    the deadline passed while checks were still running
  8    the merge call succeeded, but reading the pull request back failed,
       so the merge is not confirmed
  64   usage error
  65   an unexpected error, with no merge
  70   the gh command failed or is not installed
  130  interrupted
"""

from __future__ import annotations

import argparse
import json
import subprocess
import sys
import time
from typing import Any

MAX_UPDATE_ROUNDS = 3
# A fresh head commit can take a little while to show its checks.
CHECKS_APPEAR_TIMEOUT_SECONDS = 300
# mergeStateStatus can lag the final check result, so retry briefly while
# GitHub still reports UNKNOWN or BLOCKED.
SETTLE_ATTEMPTS = 6
SETTLE_SLEEP_SECONDS = 10
# Give GitHub time to register the new head commit before polling its checks.
AFTER_UPDATE_SLEEP_SECONDS = 30
DEFAULT_POLL_SECONDS = 60
# A poll faster than this spends the API rate limit for nothing.
MINIMUM_POLL_SECONDS = 10
DEFAULT_DEADLINE_SECONDS = 2 * 60 * 60

EXIT_MERGED = 0
EXIT_CHECK_FAILED = 1
EXIT_NOT_MERGEABLE = 2
EXIT_STILL_BEHIND = 3
EXIT_CLOSED = 4
EXIT_QUEUED = 5
EXIT_HEAD_MOVED = 6
EXIT_TIMED_OUT = 7
EXIT_UNCONFIRMED = 8
EXIT_USAGE = 64
EXIT_UNEXPECTED = 65
EXIT_COMMAND_FAILED = 70
EXIT_INTERRUPTED = 130

# UNSTABLE covers a skipped or neutral run, which a path-filtered job produces.
# A check that actually failed stops the watch before the state is read.
MERGEABLE_STATES = ("CLEAN", "HAS_HOOKS", "UNSTABLE")
UNSETTLED_STATES = ("UNKNOWN", "BLOCKED")
PENDING_CHECK_STATES = ("QUEUED", "IN_PROGRESS", "WAITING", "PENDING", "REQUESTED", "EXPECTED")
FAILED_CHECK_STATES = ("FAILURE", "TIMED_OUT", "CANCELLED", "STARTUP_FAILURE", "ACTION_REQUIRED", "ERROR")
PULL_REQUEST_FIELDS = "headRefOid,state,mergeStateStatus,reviewDecision,statusCheckRollup,url"


class HeadMoved(Exception):
    """The head commit changed between the last check read and the merge."""


class Snapshot:
    """One read of the pull request: its state, its head commit, and its checks."""

    def __init__(self, payload: dict[str, Any]) -> None:
        self.state: str = payload["state"]
        self.merge_state: str = payload["mergeStateStatus"]
        self.review_decision: str = payload.get("reviewDecision") or ""
        self.head: str = payload["headRefOid"]
        self.url: str = payload["url"]
        self.checks: list[dict[str, Any]] = payload.get("statusCheckRollup") or []

    def _in(self, states: tuple[str, ...]) -> list[dict[str, Any]]:
        selected = []
        for check in self.checks:
            # A CheckRun reports status and then conclusion; a StatusContext reports state.
            conclusion = check.get("conclusion") or check.get("state") or ""
            status = check.get("status") or ""
            current = conclusion if status in ("", "COMPLETED") else status
            if current in states:
                selected.append(check)
        return selected

    @property
    def pending(self) -> list[dict[str, Any]]:
        return self._in(PENDING_CHECK_STATES)

    @property
    def failed(self) -> list[dict[str, Any]]:
        return self._in(FAILED_CHECK_STATES)


def log(message: str) -> None:
    print(f"{time.strftime('%H:%M:%S')} {message}", flush=True)


def describe(check: dict[str, Any]) -> str:
    name = check.get("name") or check.get("context") or "check"
    outcome = check.get("conclusion") or check.get("state") or "unknown"
    link = check.get("detailsUrl") or check.get("targetUrl") or ""
    return f"  {outcome} {name} {link}".rstrip()


class Repository:
    """Every gh call in one place, pinned to one repository."""

    def __init__(self, name: str) -> None:
        self.name = name

    def run(self, arguments: list[str]) -> str:
        completed = subprocess.run(
            ["gh", *arguments, "--repo", self.name], capture_output=True, text=True, check=True
        )
        return completed.stdout.strip()

    def read(self, number: str) -> Snapshot:
        return Snapshot(json.loads(self.run(["pr", "view", number, "--json", PULL_REQUEST_FIELDS])))

    def merge_flag(self) -> str:
        """Squash wins when the repository allows it, as the skill documents."""
        payload = json.loads(
            self.run(["repo", "view", "--json", "squashMergeAllowed,mergeCommitAllowed,rebaseMergeAllowed"])
        )
        if payload["squashMergeAllowed"]:
            return "--squash"
        if payload["mergeCommitAllowed"]:
            return "--merge"
        return "--rebase"

    def merge(self, number: str, head: str) -> None:
        flag = self.merge_flag()
        log(f"merging with {flag}, pinned to head {head[:8]}")
        try:
            self.run(["pr", "merge", number, flag, "--match-head-commit", head])
        except subprocess.CalledProcessError as error:
            if "head commit" in (error.stderr or "").lower():
                raise HeadMoved(error.stderr.strip()) from error
            raise

    def update_branch(self, number: str) -> None:
        self.run(["pr", "update-branch", number])


def resolve_repository(number: str, given: str | None) -> Repository:
    """Takes the repository from the argument, or from the pull request's own URL.

    gh repo view ignores GH_REPO while the gh pr calls honor it, so reading the
    merge settings without a repository can answer for a different one.
    """
    if given:
        return Repository(given)
    url = json.loads(subprocess.run(
        ["gh", "pr", "view", number, "--json", "url"], capture_output=True, text=True, check=True
    ).stdout)["url"]
    owner, name = url.split("/")[3:5]
    return Repository(f"{owner}/{name}")


class Deadline:
    def __init__(self, seconds: int) -> None:
        self.expires_at = time.monotonic() + seconds
        self.seconds = seconds

    @property
    def has_passed(self) -> bool:
        return time.monotonic() >= self.expires_at


def wait_for_checks(repository: Repository, number: str, poll_seconds: int, deadline: Deadline) -> Snapshot | int:
    """Polls until no check is pending. Returns the last read, or an exit code."""
    waited_seconds = 0
    while True:
        snapshot = repository.read(number)
        if snapshot.state != "OPEN":
            return snapshot
        if snapshot.failed:
            log("checks failed, not merging:")
            for check in snapshot.failed:
                log(describe(check))
            return EXIT_CHECK_FAILED
        if snapshot.pending:
            log(f"{len(snapshot.pending)} of {len(snapshot.checks)} checks pending")
        elif not snapshot.checks and waited_seconds < CHECKS_APPEAR_TIMEOUT_SECONDS:
            log("no checks reported yet")
        else:
            return snapshot
        if deadline.has_passed:
            log(f"deadline of {deadline.seconds}s passed with checks still running, not merging")
            return EXIT_TIMED_OUT
        time.sleep(poll_seconds)
        waited_seconds += poll_seconds


def wait_for_settled_state(repository: Repository, number: str) -> Snapshot:
    for attempt in range(1, SETTLE_ATTEMPTS + 1):
        snapshot = repository.read(number)
        if not (snapshot.state == "OPEN" and snapshot.merge_state in UNSETTLED_STATES):
            break
        if attempt < SETTLE_ATTEMPTS:
            time.sleep(SETTLE_SLEEP_SECONDS)
    return snapshot


def report_merge(repository: Repository, number: str) -> int:
    """Reads the pull request back, because gh pr merge also exits 0 when it queues."""
    try:
        payload = json.loads(repository.run(["pr", "view", number, "--json", "state,mergedAt,mergeCommit"]))
    except subprocess.CalledProcessError as error:
        log(f"merge command succeeded, reading it back failed, so the merge is not confirmed: {(error.stderr or '').strip()}")
        return EXIT_UNCONFIRMED
    if payload["state"] != "MERGED":
        log(f"state is {payload['state']}, so the merge is queued or set to auto-merge, nothing merged yet")
        return EXIT_QUEUED
    commit = (payload.get("mergeCommit") or {}).get("oid", "unknown")
    log(f"MERGED at {payload['mergedAt']}, commit {commit}")
    return EXIT_MERGED


def watch(repository: Repository, number: str, poll_seconds: int, deadline: Deadline) -> int:
    update_rounds = 0
    while True:
        result = wait_for_checks(repository, number, poll_seconds, deadline)
        if isinstance(result, int):
            return result
        if result.state == "MERGED":
            log("already merged")
            return EXIT_MERGED
        if result.state == "CLOSED":
            log("pull request is closed, not merging")
            return EXIT_CLOSED

        checked_head = result.head
        snapshot = wait_for_settled_state(repository, number)
        log(f"state: {snapshot.state} {snapshot.merge_state}, head {snapshot.head[:8]}")

        if snapshot.state == "OPEN" and snapshot.head != checked_head:
            log(f"head moved from {checked_head[:8]} to {snapshot.head[:8]}, watching the new commit")
            continue

        if snapshot.state == "MERGED":
            log("already merged")
            return EXIT_MERGED
        if snapshot.state == "CLOSED":
            log("pull request is closed, not merging")
            return EXIT_CLOSED
        if snapshot.review_decision == "CHANGES_REQUESTED":
            log("changes requested on this pull request, not merging")
            return EXIT_NOT_MERGEABLE
        if snapshot.merge_state in MERGEABLE_STATES:
            break
        if snapshot.merge_state == "BEHIND":
            if update_rounds >= MAX_UPDATE_ROUNDS:
                log(f"still behind after {MAX_UPDATE_ROUNDS} branch updates, not merging")
                return EXIT_STILL_BEHIND
            if deadline.has_passed:
                log(f"deadline of {deadline.seconds}s passed before the branch caught up, not merging")
                return EXIT_TIMED_OUT
            update_rounds += 1
            log(f"branch behind base, updating (round {update_rounds} of {MAX_UPDATE_ROUNDS})")
            try:
                repository.update_branch(number)
            except subprocess.CalledProcessError as error:
                log(f"updating the branch failed, treat it as a conflict to resolve: {(error.stderr or '').strip()}")
                return EXIT_NOT_MERGEABLE
            time.sleep(AFTER_UPDATE_SLEEP_SECONDS)
            continue
        log(f"pull request not mergeable ({snapshot.state} {snapshot.merge_state}), not merging")
        return EXIT_NOT_MERGEABLE

    repository.merge(number, snapshot.head)
    return report_merge(repository, number)


def parse_arguments(argv: list[str]) -> argparse.Namespace | None:
    """Returns the parsed arguments, or None after reporting misuse.

    argparse exits 2 on a bad argument, and 2 already means not mergeable, so
    misuse is routed through None to the usage code.
    """
    parser = argparse.ArgumentParser(description="Watch a pull request's checks, then merge it.")
    parser.add_argument("number", type=int, help="the pull request number")
    parser.add_argument(
        "poll_seconds", type=int, nargs="?", default=DEFAULT_POLL_SECONDS, help="seconds between reads"
    )
    parser.add_argument("--repo", dest="repository", help="OWNER/NAME, taken from the pull request when omitted")
    parser.add_argument(
        "--deadline-seconds", type=int, default=DEFAULT_DEADLINE_SECONDS, help="give up after this long"
    )
    try:
        arguments = parser.parse_args(argv)
    except SystemExit:
        return None
    if arguments.number < 1:
        parser.print_usage(sys.stderr)
        print(f"pull request number must be positive, got {arguments.number}", file=sys.stderr)
        return None
    if arguments.poll_seconds < MINIMUM_POLL_SECONDS:
        parser.print_usage(sys.stderr)
        print(f"poll seconds must be at least {MINIMUM_POLL_SECONDS}, got {arguments.poll_seconds}", file=sys.stderr)
        return None
    if arguments.deadline_seconds < arguments.poll_seconds:
        parser.print_usage(sys.stderr)
        print("the deadline must be at least one poll interval", file=sys.stderr)
        return None
    return arguments


def main() -> int:
    arguments = parse_arguments(sys.argv[1:])
    if arguments is None:
        return EXIT_USAGE
    number = str(arguments.number)
    try:
        repository = resolve_repository(number, arguments.repository)
        log(f"watching {repository.name} pull request {number}")
        return watch(repository, number, arguments.poll_seconds, Deadline(arguments.deadline_seconds))
    except HeadMoved as error:
        print(f"the head commit moved during the watch, nothing merged: {error}", file=sys.stderr)
        return EXIT_HEAD_MOVED
    except FileNotFoundError:
        print("gh is not installed or not on PATH", file=sys.stderr)
        return EXIT_COMMAND_FAILED
    except subprocess.CalledProcessError as error:
        command = " ".join(error.cmd)
        print(f"{command} failed with exit {error.returncode}\n{error.stderr}", file=sys.stderr)
        return EXIT_COMMAND_FAILED
    except KeyboardInterrupt:
        print("interrupted, no merge", file=sys.stderr)
        return EXIT_INTERRUPTED
    except Exception as error:  # noqa: BLE001
        print(f"unexpected error, no merge: {error!r}", file=sys.stderr)
        return EXIT_UNEXPECTED


if __name__ == "__main__":
    sys.exit(main())
