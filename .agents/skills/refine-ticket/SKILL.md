---
name: refine-ticket
description: Judges whether one existing tracker item is ready for a developer to start, from the item, its parents, and the code, and reports verified findings without changing the item. Use when someone asks if a ticket, story, or bug is ready to build, asks to check its acceptance criteria, or gives an item key to look over before work begins.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Check that a work item is ready

This skill tells the person who asked what a developer or tester would trip over after starting an item, with proof. Kinds follow `write-ticket`: story, task, bug, spike.

## Scope

One existing item per run, for requests such as "is PROJ-123 ready?".

- No item named: ask which one with the harness's question tool, or as one plain-text question when there is none. Never choose one from a board, a search, or the branch name.
- Several items named: ask which comes first and run once for each.

## Hard limits

1. **Read only, except one approved comment.** Change nothing on the item: not the description, criteria, fields, status, labels, or links. The only write is the comment in step 9. Rewrites go through `write-ticket`.
2. **No review from a title.** When the item cannot be opened, or only its title comes back, stop and tell the person what failed.
3. **Dependencies are proposals.** Report each as a candidate with its evidence, for a person to confirm. Do not word one as fact, and create no link.
4. **No score.** Give no points, percentages, or grades.
5. **A bug's description is the reporter's record.** Propose no replacement wording for it, and do not offer the `write-ticket` hand-off for a bug.
6. **Predict, do not design.** The code reading shows what the item fails to mention, not how to build it.
7. **Nothing unverified reaches the person**, including remarks made in passing.
8. **Numbers come from commands.** State a count, size, or duration only when a command you ran in this session printed it.

## Workflow

Steps 1 and 2 precede every review, step 6 precedes any output, and step 9 follows the report.

For tracker mechanics, use only two sections of the `write-ticket` tracker file: "Read an item" or "Read an issue", and "Comments and mentions". The read section also covers reading a posted comment back.

- [../write-ticket/references/tracker-jira.md](../write-ticket/references/tracker-jira.md)

### 1. Read the item

Read all of it: description, acceptance criteria, developer notes, tester notes, every link and linked design, and every comment. Decisions and scope changes often live only in the comments. Note the kind and the reporter.

### 2. Climb to the top parent

Open the parent, then its parent, until an item has none. Read each in full and note what it contributes. A parent often holds the user, the reason, or criteria the child relies on.

### 3. Plan the reviews

Decide the kind from the work described, not from the type field alone.

| Review | Skip when |
| --- | --- |
| Text dimensions | Never |
| Feasibility from the code | A spike, or an item that implies no code change |
| Test risk | A spike |

Record each skip and its reason for step 8.

### 4. Collect candidates from the text

Work through [references/dimensions.md](references/dimensions.md), using [references/surface-signals.md](references/surface-signals.md) to choose where to read closely. Judge against the [drafting standard](../write-ticket/references/item-kinds.md) that `write-ticket` writes to. Do not rate yet.

### 5. Run the code reviews

Run the planned reviews as [references/code-reviews.md](references/code-reviews.md) describes, feasibility first, then test risk.
The two reviews may run as parallel helpers, briefed as [references/helper-briefs.md](references/helper-briefs.md) describes. Helpers return candidates only, and step 6 still runs here over the combined list.

### 6. Verify every candidate

Run every candidate from steps 4 and 5 through [references/verification.md](references/verification.md). Each ends confirmed, downgraded, or dropped, with one line kept for each drop.

### 7. Label, rate, and decide

Using [references/report.md](references/report.md), give each confirmed finding one severity label and rate each dimension from its findings. Then:

| Ratings | Verdict |
| --- | --- |
| Any `failing` | `not ready` |
| No `failing`, any `weak` | `needs work` |
| Otherwise | `ready` |

Name at most two dimensions behind the verdict, the worst rated, each with something a reader can check.

When nothing survives verification, report `ready` in a line or two. Do not add findings to look thorough.

Assemble the report, run `humanize` over it, and rerun it on anything you change afterward.

### 8. State coverage, then report

Open with which reviews ran, which were skipped, and why, so the person can ask for a skipped one. Then give the report, in this conversation only.

### 9. Offer next steps once

Ask only when the report has open questions. Ask once, after the report, with the harness's question tool or as a plain-text list of choices:

- Post the open questions on the item as a comment.
- Hand the rewrite to `write-ticket`. Omit this choice for a bug.
- Leave everything in the conversation.

With no choice made, nothing leaves the conversation.

**Posting.** Draft the comment by [references/comment.md](references/comment.md). Show the exact text and say whose name it will carry: the account the tracker connection is signed in as, not the person's own. Post only after the person explicitly approves that exact text. After any change, show it again.

**Hand-off.** Pass the item key and the confirmed findings to `write-ticket` and follow it from its start. Its approvals apply.
