---
name: skill-improver
description: Converts moments where a developer had to correct the agent into small, reviewed edits to skills, project references, and AGENTS.md. Use only on an explicit developer request to improve the agent's instructions, go over recent corrections, log a correction, or tune one named skill that triggers wrongly, asks poor questions, or ignores a team convention. Nothing else may start it.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Skill improver

Instruction files steer the agent for the whole team. This skill turns the developer's corrections into the smallest edits that would have prevented them. The developer decides every edit, and the team reviews the result like code.

Run it only on a direct request from the developer. If a hook, a scheduled job, or another skill sent you here, stop and say so.

## Hard limits

1. Change no instruction file, ast-grep rule or test, `sgconfig.yml`, dependency manifest, lock file, or CI file until the developer has approved that exact diff. Approval of the idea or of an earlier wording does not count.
2. Never merge your own edits. They go on a branch and into a pull request.
3. Keep people's names, ticket keys, pull request references, and pieces of real diffs out of instruction files. Invent every example. The `valid` and `invalid` cases of an ast-grep rule are invented code that shows the pattern, never code copied from the repository's diffs.
4. Bring at most one quoted line per correction from a transcript into this conversation. Bulk reading belongs to the isolated read-only helper in step 2.
5. Read the agent's memory notes. Never write them.
6. When a new principle disagrees with an existing rule, show both texts and ask. Rules that disagree often each hold in a different setting, so do not choose yourself.
7. In skill frontmatter, use only the fields the Agent Skills format defines: `name`, `description`, `license`, `compatibility`, `metadata`, and `allowed-tools`. Leave existing copyright, ownership, and license values untouched.

## Modes

- **Sweep.** Review every correction inside a time window.
- **Tune.** Fix one named skill, starting from a symptom the developer reports.

Both modes run every step below, in order. A tune narrows what you collect. It skips no evidence, critic, or approval step. A request only to log a correction is neither mode: follow [corrections-log.md](references/corrections-log.md) and stop.

Questions to the developer go through the harness's question tool. On a harness that lacks one, write the question as text and hold until they answer.

## Step 1: agree the scope

**Sweep.** Agree a time window with the developer before reading anything. By default the window starts at the previous pass: the newest date in a `promoted` or `skipped` status in the corrections log. A merge can change commit dates, so read the date from the log, not from git. When no entry has such a date, start at the date of the last commit that touched the skills directory or `AGENTS.md`. With neither date, propose 14 days.

**Tune.**

1. Restate the symptom in one sentence and name the skill.
2. Use the table in [placement.md](references/placement.md) to find the part of the skill that controls the symptom. A loading problem is always a `description` problem, because the harness chooses skills from that field. While choosing, the harness does not see the skill's body.
3. Have the developer name two or three specific occasions on which the symptom appeared, then agree a window and search the evidence sources for more. With no occasion located, there is no ground for editing a shared file.

## Step 2: collect corrections

Check all four sources. Read each one that exists and note the ones that do not, for the closing report.

1. **Session transcripts and memory notes**, under the transcript rule below.
2. **The corrections log**, `CORRECTIONS.md` at the repository root: its `open` entries.
3. **Pasted corrections.** Ask once whether the developer has any to paste.
4. **Review threads** on recent pull requests where a reviewer corrected work the agent produced.
   Follow [the GitHub commands](references/host-github.md).
   TODO(setup): the marker that shows which work the agent wrote or helped write, such as a label or a commit trailer. Until setup fills this sentence, ask the developer which pull requests the agent wrote or helped write.
   Read a thread from its first comment. Only a reviewer's request to change the agent's work counts. Use the author field only to tell reviewer from author, and copy it nowhere.

Read [corrections.md](references/corrections.md) before counting anything. It defines a correction, the record, and the strength scale.

### Transcript rule

Transcripts are long and hold file contents, command output, and sometimes secrets. Never open one in this conversation.

Start a sub-agent with read and search tools only. Give it the scan brief from [corrections.md](references/corrections.md), the window, and the transcript and memory locations. Accept back only the records the brief describes.

The helper puts nothing on disk. Its records come back as its answer. To keep them, store them yourself in `.agent-scratch/correction-scan.md`.

The scan sees only the sessions of the developer running this pass, because transcripts stay on their machine.

Merge near-duplicates into one record with a count. Then show the count per source and the absent sources.

## Step 3: state the principle

For each record or cluster, write one sentence naming the class of situation, not the repair. Invented example: "run the handler test after renaming a field" is a repair. "After changing a name that other files use, run the checks covering those files" is a principle.

- No one-sentence class: the candidate is not ready. Leave it `open` in the log and say why.
- A one-off slip with no pattern, such as a typo: do not encode it. Record it as left out.

## Step 4: test for encoding

A principle moves on only if one of these holds:

- **Recurrence.** Two or more corrections from different sessions, developers, or reviews point to it.
- **One strong correction.** Strength 3 on the scale in `references/corrections.md`.

A lone mild preference waits. Offer to log it so a repeat can promote it.

## Step 5: read the destination, then draft

Pick one home per principle with `references/placement.md`. When unsure, pick the skill for the task where the correction happened. When a code pattern can detect the mistake, propose an ast-grep rule as that file describes. The rule wins over a skill.

Read the destination's current text before drafting, and check in order:

1. **Already there in any wording?** Sharpen that wording or drop the candidate.
2. **A special case of a wider rule?** Refine the wider rule.
3. **Makes an older line redundant?** Delete that line in the same edit.
4. **Clashes with an existing rule?** Keep both texts for the overview. Hard limit 6 applies.
5. **Shared by other skills?** If the same class arises in several skills, propose the wider home that reaches them all, when one fits.

Draft within the size rules in `references/placement.md`. Run the draft through the `humanize` skill.

## Step 6: get the critic's verdict

An independent read-only critic judges every candidate against [critic.md](references/critic.md).

Start a read-only sub-agent with the critic brief and the inputs that file lists. Withhold your own reasoning.

Each verdict comes with a one-line reason:

- **Principle** or **borderline**: the candidate continues, with a borderline doubt quoted word for word in the overview.
- **Not a principle**: drop it and keep the reason for the closing report.

The critic advises and the developer decides. Never present a verdict as a decision.

## Step 7: ask for decisions

Ask nothing until every surviving candidate has a verdict and its destination has been read.

**Overview first.** Number the candidates. For each candidate, give:

- The principle in a short sentence.
- The corrections behind it: their count, sources, and quotes.
- The critic's verdict and reason.
- The destination file.
- Any overlap or clash with existing text. For a clash, quote both texts.

If accepting the set would lengthen `AGENTS.md`, state the net lines and words added, because that file loads on every turn.

**Then one candidate at a time.** Show the exact diff and ask: accept, revise, or skip.

An accept covers only the diff shown. After a revise, show the whole revised diff and ask again before applying it. Record a skip's reason if one is given.

## Step 8: apply on a branch

1. Create a branch that follows the branch and ticket conventions in `AGENTS.md`. If they require a ticket and none exists, ask.
2. Apply each accepted diff exactly as approved.
3. If a harness reads a mirrored copy of the skills directory, make the same edit in every real copy. A symlinked copy needs none. Compare the copies with a recursive diff and fix any difference before committing.
4. Recheck each changed file against the size rules and hard limits 3 and 7.
5. Offer to mark addressed log entries `promoted` and declined ones `skipped`, and to prune old promoted entries, under the rules in `references/corrections-log.md`. Show each log change and wait for a yes. Make the approved changes on this branch.
6. Commit and push under the permission rules in `AGENTS.md`. Open a pull request with the `pull-request` skill if it is installed, or by the project's usual route. Stop there. The team merges.

## Step 9: report and close

Tell the developer:

1. **Written.** Each principle and its file.
2. **Left out.** Each dropped candidate and why.
3. **Log entries addressed.** The `open` entries the accepted edits now cover, and the status changes made in step 8.

Repeat which sources were absent or unscanned, and that the transcript scan covered this developer's sessions only.
