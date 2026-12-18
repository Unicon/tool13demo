# Title and description

Draft the title into `.agent-scratch/change-title.txt` and the body into `.agent-scratch/change-body.md`.

## Title

- Start the way the commit subject starts: with the work item key, or as the repository format in `AGENTS.md` says.
- One commit on the branch: copy that commit's subject exactly.
- Several commits: write one line for the whole change, by the commit subject rules.

## Which template

Use the repository's own description template when it has one. The host reference says where to look. Keep its headings and their order, replace its prompt text with content, and apply the guidance below to the nearest matching heading. All of its headings reach the host: under one the change has nothing for, write a single line that says so. Otherwise use this default:

```markdown
## Summary

## Work item

## Reviewer notes

## Verification

## Checklist

- [ ] Automated tests pass
- [ ] Lint, format, and type checks pass
- [ ] New or changed behavior has a test
- [ ] Documentation matches the new behavior
- [ ] Changed path exercised by hand
```

TODO(setup): replace the checklist lines above with the team's own review checklist.

## Summary

State the change as it stands, for a reader who did not watch it being made, in two or three sentences.

- Open with what the product or the code does differently after the merge.
- Put what a user or a caller sees before the mechanism.
- Leave out the path the work took.

Example: "Invoice export now retries an invoice when the gateway times out. Before, one timeout dropped the batch and the job still reported success."

## Work item

One line that links the work item. Do not copy its background, which lives in the tracker and goes stale here.

When the key is the one `AGENTS.md` sets for work with no work item, there is nothing to link. Put the key and the reason on this line, and make it the reason the commit body gives.

TODO(setup): the URL pattern for a work item in the team's tracker.

## Reviewer notes

Write at most five, each sending the reviewer to one place to do one thing.

- Every note opens with its location in the code: the file, the function, or the endpoint.
- Each note is one of three kinds:
  - a choice you want confirmed,
  - something you are unsure about,
  - a cleanup that came along with the change.
- A note that only recounts what you did is not a note.
- When you have nothing to point at, delete the section, heading included, in the default template. In the repository's own template, keep the heading and say so in one line.

Name every cleanup beyond the work item here, so the reviewer reads it as deliberate. When a cleanup means a tester must recheck something by hand, also comment on the work item saying what to recheck. Testers work from the work item. Without tracker access, give the developer the comment text to add.

## Verification

Tell the reviewer how to try the change: which path to run (command, screen, or request), which input failed before, and where the result shows.

Leave out commands that only show the edit is present, such as a search for the new line.

Before-and-after figures go here, not in the reviewer notes, with the command that produced them.

## Checklist

- Rule 8 of the skill governs ticks. The commands that check the code are listed in `AGENTS.md`.
- Remove any box the change gives no occasion for, such as a migration box when no schema changed. A box that applies but is not yet done stays, unticked.

## Updating an open description

1. Fetch the current body from the host into the draft file.
2. Edit only the lines the new commits make untrue: behavior in the summary, steps and figures in the verification section, notes that no longer hold.
3. Keep every edit a person made and every box a person checked. Uncheck one of your own boxes if the new commits mean that check must run again, and say so in your report.
4. Run the removal and cleanup passes on the lines you rewrote.

## Example sections

```markdown
## Reviewer notes

- `export/retry.py`, `should_retry`: retries cover timeouts only, and a
  4xx reply fails at once. Please confirm that matches the gateway
  contract.
- `export/job.py`, `run_nightly`: cleanup beyond the work item. The
  unused `dry_run` argument is removed.

## Verification

1. Run the export against the sandbox with the gateway delay fault on.
2. Before this change, the run ended with exit code 0 and an empty file.
3. Now the log shows `retrying invoice` and the file holds every row.
```
