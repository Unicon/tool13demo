---
name: pull-request
description: Drafts commit messages and the title and body of a pull request from the diff, cuts them to what a reviewer needs, and gets them into git and onto the code host. Load it before committing with a message meant to be read, before opening a pull request, and before editing the title or body of one already open. Skip it for scratch commits, whose message is fixed.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Commit messages and pull request descriptions

The skill decides what these texts say and how they reach git and the host. The commit and push permission rules in `AGENTS.md` decide whether you may commit or push at all.

A scratch commit, the kind that only saves progress, is outside this skill. The Git rules in `AGENTS.md` govern scratch commits. You may make one without asking. Its message is `--wip-- [skip ci]` with nothing added or changed. Fold your own scratch commits that are not yet pushed before a real commit, as the Git section of `AGENTS.md` says. Draft nothing for a scratch commit.

Write for a reviewer who has the diff and did not watch the session. Say what the diff cannot: the reason, the choice, the thing to check.

## Rules that hold at every step

1. **The key is real.** Take the work item key from the branch name (pattern `PROJ-\d+`) or from the task. If neither gives one, ask the developer. Do not make one up or fall back to a "no ticket" placeholder on your own. The key for work with no work item is the one `AGENTS.md` sets in its rules on asking before you build. That key is allowed in two cases: the developer picks it, or no one can reply during the run. When no one can reply, take a work item key from the task text or from a commit you bring onto the branch. Failing both, take that `AGENTS.md` key. Whichever key you pick in such a run, flag it in your report as unconfirmed until the developer approves it. A pull request number in a commit message, such as `#482`, is not a work item key, so never take it as one. Whenever a commit carries that `AGENTS.md` key, it gets a body that says why, and the description repeats the reason on its work item line.
2. **The key leads, not a type.** A subject starts with the key. Do not write `fix:`, `feat(export):`, or any other conventional-commit prefix. When the Git section of `AGENTS.md` states a repository format, follow that format instead, prefixes included.
3. **No plan positions.** Words that place the work in a plan ("phase 2", "step 3", "part 1 of 4") stay out of the commit subject and body. They also stay out of the pull request title and the branch name.
4. **No session history.** Leave out what you tried first, commands that failed, and flags you had to add. Also leave out anything that never reached the tree, such as plan edits or scratch scripts.
5. **Figures come from this session.** Write a number, such as a timing, only when a tool printed it during the current session.
6. **One complete post.** Post the finished description in a single action. The host notifies reviewers with whatever arrives first, so never post a blank template to fill later.
7. **The template is filled, not bypassed.** Do not let a tool build the description from commit messages when that skips the template.
8. **A tick is a witnessed pass.** Tick a checklist box only when you ran that check yourself during this session and it succeeded in front of you. Boxes for manual checks stay empty, so that a person does them.
9. **An update starts from the host's copy.** Before changing an existing description, fetch its current body and edit that. A regenerated body erases the edits and ticks people made on the host.
10. **Draft state belongs to the developer.** Open a pull request as a draft unless the developer has already said it is ready for review. Move a draft to ready only on their word.

## Workflow

Work through the steps in order. Steps 1 and 2 finish before any drafting. Step 4 precedes step 5, and both precede step 6.

### 1. Settle the work item key

Rule 1 applies. Put any question through the harness's question tool, following the `AGENTS.md` topic on questions to the developer. Without such a tool, write the question as plain text and wait for the answer. In an unattended run, use the exception in rule 1 instead of waiting.

### 2. Read the diff

Describe the change as it stands, not as you remember making it.

- For a commit, read the staged change: `git diff --cached --stat`, then `git diff --cached`.
- For a pull request, read the whole branch against its base, which is `master` unless the developer named another:

```bash
git fetch origin
git diff --stat origin/master...HEAD
git diff origin/master...HEAD
```

Read the diff text itself for every part you did not write in this session. Keep the `--stat` output for step 4.

### 3. Draft into a file

Shell parsing corrupts quoting and newlines in text typed inline. Every draft therefore lives in a file in `.agent-scratch/`, and git or the host receives the file.

- Commit message: `.agent-scratch/commit-msg.txt`, by [references/commit-message.md](references/commit-message.md).
- Title and description: `.agent-scratch/change-title.txt` (one line) and `.agent-scratch/change-body.md`, by [references/description.md](references/description.md).

### 4. Cut

Run the pass in [references/removal-pass.md](references/removal-pass.md). It only removes or shortens.

You may give this pass to a read-only helper agent, briefed as that reference describes. The helper proposes cuts, and you apply them.

### 5. Clean up the prose

Run the `humanize` skill on what survived the cut, and tell it to keep every identifier, number, and caveat exactly as written. Then wrap a commit body again at 72 characters, because the rewrite moves line ends and nothing later wraps them.

Run steps 4 and 5 once per draft, and again only after you rewrite the draft.

### 6. Deliver

**Commit.** Run `git commit -F .agent-scratch/commit-msg.txt`.

**Open a pull request.** Push the branch first with `git push -u origin HEAD`, since the host cannot open a pull request for a branch it lacks. Then create the pull request with one command that passes the title and the body file together. Always pass the title yourself, or the host takes one from a commit or the branch name and the key may be lost. Rule 10 sets the draft state.

**Update a pull request.** Follow rule 9 and the update steps in the description reference, then post the file.

The commands for this project's host:

- [references/host-github.md](references/host-github.md)

### 7. Read back and report

After posting, fetch the pull request from the host. Confirm that the title starts as the Title section of [references/description.md](references/description.md) says. Confirm that the body matches the draft file: headings, lists, code spans, and checkboxes intact, no literal `\n`, nothing cut short. If either check fails, fix the file and update.

Then tell the developer the link, the draft state, and every checklist box you left unchecked.

### 8. Keep the description true

When a later commit changes a behavior or a figure the description mentions, update the description before you stop. Use the update path in step 6.
