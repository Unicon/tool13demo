---
name: merge-pr
description: Waits for the checks on one GitHub pull request to pass, brings its branch up to date with the base when needed, and merges it. Use only when the developer explicitly asks to merge a pull request they name by number. Do not use because a review finished, a fix was pushed, or checks turned green.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Merge a pull request when its checks pass

## Who starts this and what the request allows

Run this skill only when the developer asks you to merge a pull request. An approved review, a fix you just pushed, or a green check run is not that request, so never start a merge on your own.

The request is the permission. It covers the merge and any branch update from the base that the merge needs, so begin without a second confirmation. It covers that one pull request only. Another one, even if related, needs its own request.

## Limits that the permission does not lift

Hand the decision back to the developer, and merge nothing, when any of these is true:

- The pull request is a draft, is closed, or is already merged.
- A reviewer has requested changes, or the repository requires an approval that has not been given.
- The branch conflicts with its base.

The only changes this skill makes to the repository are the branch update from the base and the merge. Do not commit a fix for a failing check, rebase, force push, amend, edit the description, or touch any other branch. Do not merge by another route, such as an administrator override, when the script declines.

After a merge, leave the work item's status and the developer's local branches as they are unless the developer asks.

## Steps

### 1. Get the number

The developer gives the pull request number. If it is missing, ask for it with the harness's question tool, or in plain text where there is none. Do not infer it from the checked-out branch. That branch may not be the one the developer means, and a merge is hard to undo.

### 2. Read the state once

```sh
gh pr view <number> --json number,title,state,isDraft,headRefName,baseRefName,reviewDecision,mergeable,url
```

Stop and report at once, without starting the wait, when you see any of these. The outcome is already known, so the developer should not wait for it.

| Field | Value | Report |
| --- | --- | --- |
| `state` | `CLOSED` or `MERGED` | It is no longer open. |
| `isDraft` | `true` | It is a draft and must be marked ready. |
| `reviewDecision` | `CHANGES_REQUESTED` | A reviewer asked for changes. |
| `reviewDecision` | `REVIEW_REQUIRED` | A required approval is missing. |
| `mergeable` | `CONFLICTING` | It conflicts with the base branch. |

### 3. Announce the merge in one line

Before the wait, tell the developer what is about to merge: the title, the head and base branches, and the review standing. For example: `Merging PR #482 "Fix retry backoff": fix/retry-backoff into master, review approved.` An empty `reviewDecision` means the repository requires no review.

### 4. Start the watch

The bundled script [watch-and-merge.py](watch-and-merge.py) does the waiting and the merge. Do not poll the host yourself. The script needs `python3` and a logged-in `gh`.

```sh
mkdir -p .agent-scratch/
python3 .agents/skills/merge-pr/watch-and-merge.py <number> 60 > .agent-scratch/merge-pr-<number>.log 2>&1
```

- The second argument is the polling interval in seconds: 60 by default, never less than 10.
- The log name carries the number, so a repeat run overwrites that log and no other.
- Add `--repo OWNER/NAME` when running outside a checkout of the repository.
- `--deadline-seconds N` limits the whole watch. The default is 7,200, two hours.

Run the command in the background if the harness can do that. If it cannot, first warn the developer that the command blocks until the outcome is known, then run it.

### 5. Confirm the start, then leave it alone

About 15 seconds after a background start, read the log one time to confirm that the watch began. Then tell the developer three things: the watch is running, the path of the log, and a rough waiting time. Base the estimate on how long the project's checks usually take, and name the two-hour limit as the upper bound.

Do not read the log again while the watch runs. The harness reports the exit of the run by itself, and each extra read spends context without telling you anything new.

### 6. Report the outcome

When the script exits, read the last lines of the log and report by exit code, using the table below. Code 8 means the merge call went through but the script could not read the result back, so the merge is unverified: run `gh pr view <number> --json state` yourself. Report a merge only if `state` is `MERGED`. If it is still open, report it as pending, as for code 5. If your read fails too, say the merge is unconfirmed and give the error text.

## What the script does

Use this to explain an outcome.

- Each poll reads the state, the head commit, and the checks in one call. A failed call ends the watch and is never taken to mean "no checks".
- It waits while a check is pending. It stops without merging when a check failed, was cancelled, timed out, or needs a manual approval. Skipped and neutral checks are not failures.
- A head commit with no checks at all counts as not reporting yet, for at most 300 seconds.
- A new head commit restarts the watch on that commit.
- When checks are done but the merge state is still `UNKNOWN` or `BLOCKED`, it reads again up to 6 times, 10 seconds apart. That state lags the last check result.
- On `BEHIND` it merges the base into the branch and watches the new check run, at most 3 times. It never force pushes.
- It merges on `CLEAN`, `HAS_HOOKS`, or `UNSTABLE`, and pins the merge to the head commit whose checks passed.
- It squashes when the repository allows squash, otherwise makes a merge commit, otherwise rebases. Deleting the head branch is left to the repository's setting.
- After the merge call it reads the pull request again, because the host may queue the merge or set it to auto-merge. If that read fails, it exits 8 and logs a line saying so.
- It never pushes or amends commits, edits the description, or changes another branch.

## Exit codes and what to report

| Code | Meaning | Report |
| --- | --- | --- |
| 0 | Merged, or already merged, confirmed by the host | The merge, as described below. |
| 1 | A check failed, was cancelled, or awaits a manual approval, such as a fork workflow awaiting a maintainer | Each such check by name with its link. Nothing merged. |
| 2 | The host says it cannot merge, or a branch update hit a conflict | The state the host returned and what clears it: an approval, withdrawn change requests, resolved conflicts, or marking the draft ready. |
| 3 | Still behind the base after 3 updates | The base moved faster than the checks finished. Nothing merged. |
| 4 | Closed at the start or during the watch | It was closed. Nothing merged. |
| 5 | Queued, or set to auto-merge | Pending. The host will merge it once its requirements pass, and nothing has landed yet. |
| 6 | The head commit moved and the host refused | A new commit arrived. Nothing merged. |
| 7 | Checks unfinished at the deadline | Which checks were still pending. A job waiting for an offline runner is one cause. |
| 8 | The merge call succeeded, the follow-up read failed | Unconfirmed until your step 6 read: merged only on `MERGED`. |
| 64 | Wrong arguments | The usage error and the corrected command. |
| 65 | Unexpected error | A fault in the script, with the error text. Nothing merged. |
| 70 | A `gh` call failed, or `gh` is missing | The error text. An expired login is a common cause. |
| 130 | Interrupted | Nothing merged, unless the log shows the merge call had already gone out. In that case read the state once with `gh pr view` and report it. |

Rules for every report:

- Say that a merge happened only where the host has confirmed it: code 0, or your own read showing `MERGED` after code 8. Code 5 is pending, never merged.
- If the log lacks a failed check's link, get it with one call: `gh pr checks <number> --json name,bucket,link`.
- State what happened in plain terms, failures included. Do not apologize.
- Where a repeat run could succeed (codes 1, 2, 3, 6, 7, 64, 70, and 130 once the cause is cleared), offer one. Do not start it unasked.

After a confirmed merge, say what landed and where: the title, the number, and the base branch. Then name the next steps, which stay the developer's to take:

- moving the work item, for example PROJ-123, to its next status,
- refreshing the local copy of `master`.
