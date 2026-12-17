# Removal pass

Run this at step 4, once the draft is complete, with the `git diff --stat` output beside the draft. Read as the reviewer: someone who has the diff, did not watch the work, and wants to know what to check. A line goes when the reviewer loses nothing without it.

The pass removes text or replaces a line with a shorter one. It never adds a fact, a section, or a caveat. If something is missing, return to drafting, then run this pass and the cleanup pass again.

## Cut

- **Diff restatement.** Lines that list touched files or repeat what the diff shows: "Updated `export.py`", "Added a test for the retry".
- **A body that is not needed.** A commit body under a small commit with no hidden decision, unless the "Keep" list below protects it.
- **Overlong parts.** A summary or a problem statement beyond three sentences. More than five reviewer notes, or a note longer than two sentences. A commit body beyond about 20 lines. Remove the least useful lines first.
- **Empty and filler sections.** A heading with nothing under it, with "N/A" or "None", or with the template's prompt text still in place. In the default template, remove the heading too. In the repository's own template, leave the heading and put one line under it that says the change has nothing for that section, such as "No reviewer notes for this change."
- **Unanchored notes.** A reviewer note that names no file, function, or endpoint.
- **Narrating notes.** A note that tells what you did and asks the reviewer to do nothing.
- **Session history.** First attempts, failed commands, work that is not in the tree.
- **Essay register.** Openers and closers that frame the text instead of informing: "This change aims to", "In summary", "It is worth noting that".
- **Self-grading phrases.** Words that rate the change: "important", "critical fix", "robust", "comprehensive".
- **Jargon the reader does not carry.** Session shorthand, names you coined while working, and abbreviations absent from the code and the project glossary in `AGENTS.md`. Use the plain term or remove the line.

## Keep

- **Every declared cleanup.** An undeclared cleanup looks like an accident in the diff.
- **The reason for work with no work item.** When the key is the one `AGENTS.md` sets for such work, the commit body stays however small the commit is, and the reason stays in it and on the description's work item line.
- **Every heading of the repository's own template.** A reviewer who knows the template reads a missing heading as a section you skipped.
- **Identifiers that exist in the code.** A function, class, flag, endpoint, or file name is not jargon. The reviewer can search for it.
- **Numbers and caveats.** Shorten the sentence around them and leave them intact.

## Running the pass in a helper agent

Start one read-only helper and give it four things: the draft text, its kind (commit message or pull request description), the `git diff --stat` output, and the "Cut" and "Keep" lists above.

Ask the helper to reply with either each line it would cut, quoted exactly and followed by a shorter rewrite or the word "delete", or the single statement that the draft is clean.

Tell the helper not to edit files or add content. Apply the cuts yourself, and reject any that removes a declared cleanup, a heading of the repository's own template, a code identifier, a number, or a caveat.
