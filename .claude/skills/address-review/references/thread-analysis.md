# Thread analysis

Steps 4 to 6 of the skill use this file. For each live thread, keep these items under `.agent-scratch/`:

- The overview number.
- The anchor: the path and line at the head commit, or "general".
- The ask and the reason.
- The premise verdict, with the lines you read.
- The severity.
- The options and the lean.

## The ask

- Restate the request in your own words before you judge it. If you cannot, the first option is a clarifying question to the reviewer, and no verdict is given yet.
- Take the comment as an effort to improve the change.
- Label the reason `stated` only when the reviewer's own words give it, and `inferred` otherwise. The developer must see the label, because a guessed reason often leads to a fix for the wrong problem.
- Severity is `blocking` when the reviewer makes the point a condition of approval or it concerns correctness, security, or data loss. It is `minor` for naming, layout, and taste. Everything else is `substantive`.

## The premise

1. Read the file with `git show <head>:<path>`, not from the working tree and not from the code quoted in the comment.
2. Follow the comment's claim as far as it reaches: the callers, the guard two frames up, the test that would fail.
3. Give one verdict: `holds`, `partly holds`, `does not hold`, or `cannot tell`. For `cannot tell`, name the test or measurement that would settle it.

A verdict is a finding about the code, not the decision. "Does not hold" never leads straight to a decline. Ask why a careful reader came to the wrong conclusion. If a name, the structure, or a missing explanation caused it, the next reader will stumble the same way. In that case, your first suggestion is a change that makes the code easier to read. Decline with an explanation only when the code was already clear.

## The options

- Option A is the change the reviewer's comment implies, even when you would not choose it.
- Include "decline, with this reason" only when the reason would survive a second reviewer reading it.
- Each option has a trade-off in one line and a rough cost: `S` for under 15 minutes, `M` for under two hours, `L` for more. Name the files it would touch, so that step 9 can tell when a change has outgrown it.
- You may add at most two options the reviewer did not raise. Each must point to a place in this codebase, as path and line at the head commit, where the same pattern is already in use. Drop one that has no such place.
- Close with exactly one lean and its reason. Neutrality belongs to the question in step 8.

## Reopened threads

State what the objection adds: new evidence, a restated preference, or a misreading of the reply. Remove every option the reviewer has already refused with a reason, unless new evidence answers that reason. If only preference is left on both sides, offer to return the decision to the reviewer.

## Overtaken threads

1. Find the commit that rewrote the anchored lines. The host file gives the command.
2. Read the new code at the head commit. A rewrite often carries the same flaw to a new line. If the concern moved, analyze the thread in full at the new location.
3. If the concern is gone, report the thread as overtaken in the overview. Its reply names the rewriting commit and does not present it as a fix aimed at the comment.

## Automated reviewers

A bot states a wrong claim with the same confidence as a right one, so check each premise exactly as for a person. Only the reply is shorter, and a decline still gives its reason.

## Grouping test

Write the line that links the threads. Then ask of each member: if the developer chose the opposite option for the deciding thread, would this thread's answer change too? If not, it does not belong. A shared file, reviewer, or topic does not make a group.

## The doubt pass

The aim is to break your own conclusions. Mark each item held, changed, or unsure.

1. **Premise verdicts.** Assume the reviewer is right and look for the reading of the code that makes them right. Read the cited lines again at the head commit and one level further out: another caller, another branch of the condition. Take the most care with "does not hold" and "partly holds", since those lead the developer to contradict someone.
2. **Extra options.** Confirm that each cited location exists at the head commit and really shows the pattern you named.
3. **Groupings.** Apply the grouping test again. Split any group whose link line you had to stretch.
