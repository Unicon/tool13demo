# Corrections: what counts and how to record one

## What counts

Count an exchange as a correction when the developer, or a reviewer commenting on the agent's work, does any of the following:

1. **Turned down an output**: an edit, command, plan, or answer.
2. **Changed the approach**: another method, file, or order of work.
3. **Asked the agent to remember** a fact or habit.
4. **Repeated the agent's words back as wrong.**
5. **Quietly redid or undid the work**: reverted it, rewrote it by hand, or ran the step themselves without comment. Only what happened next reveals this.

Searching for words such as "no", "instead", "again", or "remember" finds places to look. It counts nothing. Read the whole turn around each hit and the agent turn before it. Read also for corrections with no trigger word: "Could we keep the old signature here?" is one when the agent had just changed the signature.

## The record

Write one record per correction:

- **Quote**: one line of the developer's or reviewer's own words.
- **Source and date**: the evidence source and a pointer, such as a session date, log label, or review thread.
- **Agent action**: what the agent had done, in one sentence.
- **Skill**: the one loaded, the one that should have loaded, or "none".
- **Strength**: 1 to 3, as below.
- **Markers**: signs of force such as capitals, "again", "I already said", or a second correction of the same thing. Keep them. They support the strength.
- **Doubt**: empty, or "doubtful" and why.

## Strength

- **1, mild preference.** Said once, calmly. The work was usable.
- **2, real rework.** The developer had to stop, explain, and wait for a redo.
- **3, costly or rule-breaking miss.** Work was lost or reverted, a stated rule was broken, or the developer was misled.

Two misses normally rate 3 alone: acting without a required approval, and asserting something untrue about the repository. Markers of emphasis or repetition raise the strength one step, up to 3.

## Merging and doubt

Merge records of the same miss into one with a count. Keep the strongest quote, the highest strength, and every source. Count distinct sessions, developers, and reviews, not sentences, because the count feeds the recurrence test. Keep doubtful records, marked.

## Where transcripts and memory notes live

Claude Code keeps one JSON Lines transcript per session at `~/.claude/projects/<project>/<session>.jsonl` and deletes old ones after a retention period. Its memory notes are Markdown files under `~/.claude/projects/<project>/memory/`.
For a harness not described here, ask the developer for both locations. TODO(setup): the transcript and memory locations for each harness this team uses.

Name the source as absent when a harness keeps no transcripts or the window's files are gone. Memory notes are read-only evidence of what the agent was told to remember.

## Scan brief

Give the helper this brief, the window, and the locations above.

> Scan one developer's agent session transcripts and memory notes for moments where the developer corrected the agent. Cover only this repository's sessions inside the window.
>
> Apply "What counts" from this file. Read the surrounding turns before counting a hit.
>
> Return one record per correction with the fields in "The record", the quote on a single line. Return nothing else from the transcripts: no session summaries, file contents, command output, or secrets. Replace any credential or personal data in a quote with `[removed]`.
>
> Keep uncertain moments, marked doubtful. Do not merge records or propose fixes. End with the number of sessions read and their date range.
>
> Create or change nothing on disk. Put the records in your answer.
