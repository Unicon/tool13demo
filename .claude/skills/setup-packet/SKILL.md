---
name: setup-packet
description: Sets up this packet in a repository that already has code. Stage 1 fills the TODO(setup) blanks from the repository and asks only what it cannot find. Stage 2 adds the missing checks from docs/agents/tooling.md, one layer at a time. Stage 2 records a baseline, so that only new findings fail. Use only when the developer explicitly asks to set up the packet, fill its blanks, or add the checks. Never start this skill yourself.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Set up the packet in an existing repository

Keep what the repository already has. Where the repository and the packet differ, the repository's existing convention wins. For commit messages, the section "Commits" below says how.

The developer can ask for stage 1, stage 2, or both. Name the stage you start with. Stage 2 can run without stage 1. If stage 2 needs a blank that is still open, ask the developer for that one answer.

## Drafts

A draft is the exact change you propose for one blank or one layer. Show each draft and wait for the developer's answer:

- Accept: write the draft as shown.
- Edit: write the developer's version.
- Reject: leave every file of the draft as it was. Ask whether to try another draft or to skip that blank or layer.

Change no file outside an accepted draft.

A command draft runs a command. The command rewrites too many files to show in advance. Formatters and suppression commands are command drafts. For a command draft:

1. Work from the repository root. Stage the accepted drafts of the layer with `git add`. Then run `git status --porcelain --untracked-files=all`. It must show no unstaged change and no untracked file. If it shows any, ask the developer to commit, stash, or move them. Do not run the command until the list is empty.
2. Run the command. Show `git diff --stat`, a sample of the diff, and any new file that `git status --porcelain` lists as untracked. These are the command's changes only.
3. If the developer rejects the result, undo the command's changes from the repository root. Run `git restore .` for the changed files. Then show the list from `git clean -nd`, and run `git clean -fd` to delete those new files. Step 1 ended with no untracked file, so this list holds only files the command created. If the list names anything else, stop and ask. The staged drafts stay.

## Commits

Follow the Git section of `AGENTS.md`. It asks for permission before the first real commit of a session.

- Branch: before the first commit, start a branch as the Git section says.
- Subject: read the "Repository format" line in the Git section. If it states a format, use that format. If it says "none" or is still blank, use the packet's formats in that section. In stage 1, an accepted draft of that line counts.
- Key: ask for the work item key of the setup work before the first commit. Use `NOTICKET` only as `AGENTS.md` allows.
- Stage 1: make one commit for all the blanks it fills.
- Stage 2: make one commit for each layer that changes. That commit holds the layer's drafts and its command draft results. Layer 1 adds a second commit, described under that layer.

## Stage 1: fill the blanks

`docs/agents/setup-checklist.md` lists each blank in this packet, file by file. The blanks are the lines in the packet files that hold `TODO(setup)`. Stage 1 does two kinds of work from the checklist:

- Fill each blank.
- Do each item that the checklist asks you to do directly. Examples are the scratch folder rule in `.gitignore` and the check of each command in the Commands section of `AGENTS.md`.

Skip the checklist's own "Adoption order" section, which is about adopting the packet over the weeks after setup.

In most repositories, some blanks need an answer that only the developer has, such as the glossary terms and sample review replies. Ask for those answers first, one question at a time. Then fill the other blanks in checklist order.

For each other blank:

1. Look for the answer in these sources, in order, and stop at the first that answers it:
   1. Files that state facts: build files, configuration files, CI files, and the README.
   2. Git history: the recent commit subjects and the remote branch names.
   3. The code, only when the first two give nothing.
2. If no source answers the blank, ask the developer. Ask one question at a time. Use the question tool of your harness. If it has no question tool, ask in plain text.
3. Write the draft from what you found or from the developer's answer.
4. Run the draft's prose through the `humanize` skill.
5. Show the draft.

### The repository format

The Git section of `AGENTS.md` starts with a blank for the repository's own branch and commit format. To draft that blank:

1. Read the last 50 commit subjects with `git log -50 --format=%s`, and the remote branch names with `git branch -r`.
2. Group the subjects by format, and group the branch names the same way. Formats include a Conventional Commits type and colon, a work item key first, and no pattern.
3. Show each format you found with its count. Do not choose for the developer.
4. For the format the developer picks, write one sentence that names the format. Then add one example subject and one example branch name from the history. If the developer picks none of them, write "none".

## Stage 2: add the missing checks

The section "Adoption order for an existing project" in `docs/agents/tooling.md` numbers the layers. This skill uses those numbers. The same file gives the tool for each layer for each stack in this packet. Version updates are optional and not a layer. Do not add them in stage 2. Dependabot alerts and security updates on GitHub are repository settings: name them in the report at layer 5 for the developer to turn on.

Before layer 1, check that `.gitignore` excludes `.agent-scratch/`. If it does not, draft that line first, as stage 1 would. Commit that line on its own, before layer 1.

Work through the layers in order, one layer at a time. For each layer, read the configuration files and the CI configuration. Then sort the layer into one of three states:

- Present: the repository already has the check. Keep the repository's tool even when `tooling.md` names another. If the Commands section of `AGENTS.md` names a different tool for that check, draft the correction.
- Partly present: the repository has the tool. Part of the check is missing, such as a CI step. Keep the tool and draft only the missing part.
- Missing: draft the tool and its configuration from `tooling.md`.

For each layer that changes:

1. Show the drafts, including any command draft the layer needs.
2. Add each new check to the Commands table of `AGENTS.md`. A check for one stack joins that stack's full-check row. A check for the whole repository gets its own row below the stack rows. The full check in that table is the same check that CI runs, so a new check needs an entry in both places.
3. If the repository has CI, draft the CI step for the new check. If it has no CI yet, note the check, and draft its CI step in layer 3.
4. Commit, as described under "Commits".
5. For layer 1, make the second commit described under that layer.
6. Ask before you start the next layer. The developer can stop at any layer.

Write no new tests in this stage. Add the tools and their configuration only.

### Baselines and the suppression rule

`AGENTS.md` allows a suppression only with the developer's approval and a work item that tracks its removal. It names a baseline from this skill as the one exception that hides many findings at once. Before you record any baseline:

1. Run the tool once over the whole repository, and count its findings.
2. Tell the developer how many findings the baseline hides, and in which files.
3. Get the developer's approval.
4. Ask for one work item that tracks clearing all the baselines of this setup. Ask once, and use that key for every baseline. Name the key in each commit body that records a baseline.

### Layer 1: formatter

The formatter rewrites every file. That change conflicts with every branch that is not merged yet. In this order:

1. Draft the formatter configuration, and get it accepted.
2. List the unmerged branches with `git branch -a --no-merged master`.
3. Show the list, and ask the developer when to apply the formatter.
4. At that time, run the formatter as a command draft. The accepted configuration is already staged.
5. Commit the configuration and the formatted files together.

After that commit, draft a `.git-blame-ignore-revs` file at the repository root. The file holds the full hash of the formatting commit, with a comment line above the hash. This file needs a second commit, because a commit cannot contain its own hash.

Tell the developer that anyone who wants local `git blame` to skip the formatting commit runs this command once:

```sh
git config blame.ignoreRevsFile .git-blame-ignore-revs
```

Do not run that command yourself.

### Layer 2: linters and type or null analysis

Record a baseline, as described under "Baselines and the suppression rule". Each tool records its baseline in its own way. Read the reference for the languages in this repository:

- Java: [baselines-java.md](references/baselines-java.md)

For a tool that these references do not cover, look for the tool's own documented method. If you find none, ask the developer.

### Layer 3: tests in CI

Draft a CI step that runs the existing tests. If the repository has no CI configuration, draft the CI file for the CI provider that `tooling.md` names. Draft the CI steps for any checks that layers 1 and 2 noted. If the tests fail today, stop stage 2 and report the failures. A required CI step that fails from the start blocks every change.

The setting that makes a CI step required lives on the code host, not in a file. Tell the developer to mark the step as required there.

### Layer 4: coverage

Measure coverage once. Set the measured figure as the minimum in the coverage tool's configuration, so that coverage cannot drop below today's level.

### Layers 5 to 7

- Layer 5, hooks, secret scanning, the license check, and the vulnerability scan: draft the tools that `tooling.md` names. If the secret scanner finds secrets today, stop and report each one to the developer. Record no baseline for secrets, because a leaked secret needs rotation.
  For Trivy, follow the license check notes and the vulnerability scan notes in `tooling.md`. Pin Trivy's actions by full commit SHA, and a Trivy container image by its digest. Add `.cache/trivy` to `.gitignore`. Draft the scheduled CI job that runs the scan as `tooling.md` describes. Run the scan once with `--format json`, and confirm that `Results` is not empty.
  If the vulnerability scan fails on today's dependencies, add each current vulnerability to `.trivyignore` with an expiry date, as `tooling.md` describes. Follow "Baselines and the suppression rule" first, and ask the developer for the expiry date with the approval. Name the setup work item in the comment above each line. The scan then passes, so it joins the full check that layer 3 made required.
  Draft actionlint and zizmor for the workflows, with the commands that `tooling.md` gives.
  If the license check fails on today's dependencies, stop before you commit layer 5. Report each failing dependency, because a license failure may mean that a dependency must go. Then ask the developer to choose one of two ways. One is to remove the dependency now. The other is to commit the rest of layer 5 without the license check, and to list the check as missing in the report.
- Layer 6, Markdown, spelling, and prose linting: draft the tools, and record a baseline with the methods in [baselines-docs.md](references/baselines-docs.md). If baselines-docs.md does not cover a tool, follow the rule under layer 2.
- Layer 7, property testing: draft the tool and its configuration.

### Layer 8: mutation testing

Draft the mutation testing tool and its configuration, as `docs/agents/mutation-testing.md` describes.

### Layer 9: end-to-end, accessibility, API schema, contract, and fuzz tests

Skip this layer. Its checks are new tests, and this stage writes none. Name layer 9 in the report as work for the team.

## Report

At the end, list:

- The blanks still open, with their files.
- The layers still missing or partly present.
- Layer 9, which the team adds where the project needs it. For accessibility, `docs/agents/testing.md` sets the target and the checks.
- The settings on the code host that the developer must turn on:
  - The required CI check from layer 3.
  - Dependabot alerts and security updates from layer 5.
- Each baseline you recorded, with its work item key.
