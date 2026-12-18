---
name: code-review
description: Reviews a code change as a peer and reports verified findings, each with one severity label, without touching the author's branch. Use when someone asks for a review or a second opinion on a pull request, an unpublished branch, or a plain diff, for a self-review before opening a pull request, or when another workflow wants its uncommitted work checked before a commit.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Code review

A review is a report. It names what must change or be decided before merge, shows the evidence, and stops. The author applies every fix.

## Limits that hold in every mode

- Leave the author's branch alone. Run no edit, formatter, install, commit, or push on it. Checks and experiments run in a detached copy (phase 2). Describe a fix. Never apply one.
- Write nothing to the host until the developer approves that exact action. This covers a post, an edit, a reply, and a dismissal.
- Base no claim on the working tree you happen to stand in, because it can differ from the change. Read the change at the recorded head commit and base code at the base ref. A finding that leans on base code says so.
- Report only what you found. Do not add findings to look thorough. Attach code only when it removes the problem the finding names.
- Nothing reaches the developer without passing phase 4.
- Skip generated and vendored files. Check a lockfile for one thing: that it agrees with its manifest.
- When the project's checks cannot run, say so and do not recommend approval.

## Choose the mode first

Decide the mode before you investigate anything, because it fixes what you may read and how the review ends.

| Mode | Use it when | Compared against | Host activity | Ticket | Ends with |
| --- | --- | --- | --- | --- | --- |
| Hosted | The change is a pull request on the host | The base the host records | Read | Read | Findings in chat, then a post if the developer wants one |
| Local | The change is a branch with no pull request, or a diff handed over | `origin/master`, fetched now | Not read | Read | Findings in chat |
| Internal | Another workflow names a diff of its own unfinished work | What the caller names | Not read | Not read | Two groups returned to the caller |

If you cannot resolve which pull request, branch, or diff is meant, ask. If the diff is empty, say so and stop.

Internal mode asks the developer nothing and skips phases 8 and 9. It returns one group the caller must fix before it commits (`defect`, `decision`, `question`) and one advisory group (`suggestion`, `nit`).

## The five severity labels

Every finding opens with exactly one of these, in plain text, followed by a colon. The set is closed and ordered. The first three must be settled before merge.

| Label | Meaning |
| --- | --- |
| `defect` | Behavior someone can observe is wrong |
| `decision` | A design choice the team has to settle |
| `question` | Something only the author can answer, where the answer changes what is right |
| `suggestion` | An optional change |
| `nit` | A cosmetic fix |

[references/findings-format.md](references/findings-format.md) holds what each label must contain and how findings are worded.

## Phase 1: frame the target

1. Resolve the target and the mode.
2. Record these before you read any code: the target, the base ref and base commit, the head commit, and the time. In local mode run `git fetch origin master` first and take the merge base with `origin/master`. With no remote configured, skip the fetch and use the local `master`. A diff handed over has no head commit, so save it and record its checksum instead.
3. Save the diff and the list of changed files under `.agent-scratch/`. Strike generated and vendored paths from the list.
4. In local mode, uncommitted edits are outside the review unless they arrive as a diff. Tell the developer when you see some.
5. When the list holds 20 or more files, read [references/large-changes.md](references/large-changes.md) before phase 2.

Host commands: [references/host-github.md](references/host-github.md).

## Phase 2: gather what already exists

Finish this phase before you examine the change.

**Activity (hosted mode).** Read the whole description, every earlier review, every thread, and every comment. Note three things: reasons the author already gave, places where the author asked for feedback, and points other reviewers already made. The places where feedback was requested get your closest reading.

**Your own earlier review.** When a review of yours is already on the pull request, sort each of your threads before anything is drafted:

| State | Meaning | What follows |
| --- | --- | --- |
| Resolved | The author addressed it | Never raise it again |
| Partly resolved | Some of it remains | Reply under the original thread with the remaining gap |
| Still open | Nothing changed | Reply under the original thread. Do not open a new one |
| Orphaned | The code it pointed at is gone | Let it rest unless the problem moved, then anchor it afresh |

Lines changed since the commit you last reviewed get a full first review. A new finding on code the author changed to answer one of your threads says that it is. Keep this table in `.agent-scratch/` and use it in phase 4 only. Points the developer dropped in an earlier round never go into anything a focused review reads. That way, each focused review looks at that code with fresh eyes.

**Ticket (hosted and local modes).** Find the ticket the change implements. Ask the developer when you find several candidates or none. Read the ticket and each parent above it, and list the acceptance criteria. Number them in the ticket's order and keep their wording. If nothing in the ticket reads as criteria, say so and ask the developer. Never derive criteria from the title.

Tracker commands: [references/tracker-jira.md](references/tracker-jira.md).

A fetch that fails for a ticket you know exists is a failure. It never means the ticket has no criteria. Retry twice, try another route to the same ticket, then ask the developer. In an unattended run, continue and open the verdict with the fact that the criteria are missing.

**Checks.** When the change touches source or tests, run the project's check commands on a separate copy. `AGENTS.md` names the commands. One exception applies to a self-review. If the full check finished moments ago on this exact tree, with no edit since, take its result and skip the copy.

```bash
git worktree add --detach "$(mktemp -d)/head" <head commit>
```

When a check fails, run the same check on a second copy at the base commit. A failure the base does not share is a `defect` candidate. In internal mode, apply the caller's diff to a copy at its base commit and run the checks there. Remove the copies when the review ends. If no copy can be made, review in the working tree, change nothing there, and say so in your report.

## Phase 3: examine the change

The change is split across focused reviews. Each one owns a single concern.

| Focused review | Run it when the diff plausibly contains | Checklist |
| --- | --- | --- |
| Correctness | Changed control flow or data handling | [review-correctness.md](references/review-correctness.md) |
| Security | Entry points, identity or tenant checks, untrusted input, secrets, outbound requests, files, pipeline or infrastructure files | [review-security.md](references/review-security.md) |
| Tests | Changed tests, or changed behavior that tests should cover | [review-tests.md](references/review-tests.md) |
| Data and contracts | Queries, transactions, migrations, parsing of outside data, request or response shapes | [review-data-contracts.md](references/review-data-contracts.md) |
| Architecture | New modules, moved files, new dependencies, shared code changed for one caller | [review-architecture.md](references/review-architecture.md) |
| Documentation and naming | Comments, documents, diagrams, new names | [review-docs-naming.md](references/review-docs-naming.md) |

A back end in this project renders pages on the server. When the diff changes a template, a form, a view that renders HTML, or a response header, also judge it against [review-server-pages.md](references/review-server-pages.md).

Run every focused review whose trigger is plausibly present. When in doubt, run it. Before you start, tell the developer which ones will run and which will not, with a short reason for each. In internal mode put that list in the returned report.

Rules for every focused review:

- Stay inside your concern. Leave a topic another focused review owns to that review.
- Do not report what the project's linters, type checkers, scanners, or naming rules already enforce. Read their configuration to learn what they cover.
- Judge against [references/engineering-defaults.md](references/engineering-defaults.md) and against every `references/stack-*.md` file installed with this skill. Each of those covers one stack this project uses.

Each focused review returns two things, in this order:

1. A coverage note of a few lines: what it examined and what it could not reach.
2. Its candidates, with the fields in [findings-format.md](references/findings-format.md).

By default, work through the focused reviews one at a time. Finish one concern and write its coverage note and candidates to `.agent-scratch/` before you start the next. On this path, do not open any record of points the developer dropped in earlier rounds until phase 4, step 6.

### Parallel path

The focused reviews may run as separate agents at the same time. A separate agent sees none of this conversation, so its instructions must be complete in themselves. Give each one:

- The repository path, the base and head commits, the changed file list, and any acceptance criteria.
- The saved diff, and how to read code at the head commit (`git show <head>:<path>` or the detached copy).
- One sentence on the purpose of the change.
- Its checklist file, the engineering defaults, the stack files, the rules above, and the candidate shape.

No review sub-agents are installed here. Start one general agent for each focused review and hand it everything in the list above, since it knows nothing else.

Give it nothing about earlier rounds. Phases 5 to 9 and every approval step are the same on both paths. If agents fail to start, fall back to the one-at-a-time path.

## Phase 4: verify

Examination is finished before this phase starts. Here you try to prove each candidate wrong. [references/evidence-and-verification.md](references/evidence-and-verification.md) has the full rules. In order:

1. Merge candidates that different focused reviews raised about the same thing.
2. Check each premise against the facts it rests on, whatever the severity. Those facts are who owns the code, whether existing code already does the job, the description's exact words, and reasons recorded in the history.
3. Re-read the cited code at the recorded commit. Move the anchor when the right line is clear. Drop the candidate when the code does not support the claim.
4. Hunt for what would defeat it: a guard upstream, a caller that never reaches the path, a recorded reason, a sibling pattern that is deliberate.
5. Set the evidence level and apply the reach rule.
6. Compare with existing activity. Drop what another reviewer already said. Narrow a partial overlap to the new gap. A reason the author already gave answers the finding. Apply the table of your earlier threads. Only now read the points the developer dropped in earlier rounds, and filter against them.
7. Settle the severity. Take the first label that fits, in order. A candidate that fits none is dropped, never relabeled.
8. Once a finding holds, search the rest of the diff for places with the same pattern. Extend the finding to each one, or note what makes a look-alike different.
9. Give each acceptance criterion one state against the diff: met, partly met, not met, or not applicable. Treat a criterion that is partly met or not met as a candidate and take it through steps 2 to 8. If the diff meets none of them, suspect the wrong ticket and raise that with the developer before filing anything.

On the parallel path, after step 1 give the candidates and the phase 3 inputs to a general agent, along with [references/evidence-and-verification.md](references/evidence-and-verification.md) and steps 2 to 5. Tell it to return each candidate's `unverified` field as well, adding any step it could not do itself, and to answer `unjudged` for a candidate whose `unverified` field names a step. For each such candidate the main session does the named step, then judges the candidate itself through steps 2 to 5. Then continue at step 6.

Keep a list of what you dropped, with a short reason for each.

## Phase 5: word the findings

Severity is settled before any wording is drafted. Apply every rule in [references/findings-format.md](references/findings-format.md) now, then run the `humanize` skill over the prose. The wording is final before the developer sees a finding.

## Phase 6: tie each finding to its code

- Use the most specific anchor that fits: one line, then a range, then a file, then the review body. A concern about the whole change goes in the body.
- When the problem lives in code outside the diff, attach the comment to the diff line that exposes it and state where the problem is.
- Merge findings about the same place that one change would fix into a single comment.
- Order structural findings before small ones.
- In hosted mode, build the payload the host file describes and validate that every anchor lies inside the diff. Do this before the developer sees anything.

## Phase 7: present

Give the developer, in this order:

1. A verdict of one paragraph. In an unattended run with missing criteria, that fact comes first. Mention briefly any work in the diff that the ticket did not ask for.
2. The acceptance criteria with their states.
3. The findings, numbered once, in severity order.
4. The dropped candidates, each with its reason.
5. The residual risk: what you could not reach or run. A clean pass is evidence. It is not proof.

Local mode ends here. Internal mode returns the two groups, the coverage notes, and the residual risk.

## Phase 8: collect decisions (hosted mode)

Ask in this order, and post nothing yet.

1. **Each finding.** The developer chooses keep, edit, or drop. Ask one finding per question through the harness's question tool, with the severity and the finding's first sentence inside the question. Keep the question neutral: recommend no option and add no argument. Without a question tool, list the findings and let the developer reply by finding number. `AGENTS.md` covers how to shape a question. This is a neutral question as `AGENTS.md` defines it, so name no preferred option, even after "Explain first".
2. **Routing.** A finding that another domain must act on needs a routing choice. See [references/cross-domain-notes.md](references/cross-domain-notes.md).
3. **Outcome, asked last.** Recommend one of three:

| Remaining after the decisions | Recommend |
| --- | --- |
| Any `defect`, `decision`, or `question` | Block |
| Only `suggestion` items | A plain comment |
| Only `nit` items, or nothing | Approve |

## Phase 9: approve, refresh, post, confirm (hosted mode)

1. **Exact-text approval.** Show the target, the outcome, every comment body with its anchor, and the command that will send it. Post only after the developer approves what is on screen. An instruction given earlier authorizes the intent. It never authorizes text the developer has not seen. Include the warning the host file requires when a post takes several calls.
2. **Refresh.** Just before posting, re-read the head commit and everything said about the change. Drop any finding another reviewer posted in the meantime. If the head moved, fetch it, rebuild the diff, and re-read every anchor at the new head. When the refresh changes the payload, show it again and get approval again.
3. **Light wording pass.** Re-check the bodies against the wording rules. Edits here also need to be seen.
4. **Post.** If the host takes a whole review in one call, send one review that carries the body, the outcome, and every inline comment together. If not, send only the calls the host file lists, in its order, back to back. The review is one write, so one approval of its whole payload covers those calls. A reply to an existing thread is a separate write. After the review posts, show each reply with its command. Send each one only after its own approval. Where the host can tie a review to a commit, tie it to the commit you reviewed.
5. **Confirm.** Read the result back from the host: the outcome and the placement of each inline comment. Where the host records it, also read the commit the review is tied to. Then report the link.
