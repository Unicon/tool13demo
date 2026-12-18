---
name: humanize
description: Edits prose so that it reads like a person wrote it for a specific reader, by removing the habits of generated text without changing the meaning. Use before any comment, doc, commit message, pull request description, ticket, or review comment leaves the author, and when the developer asks to clean up a draft or make it sound less like AI.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Humanize

Readers who recognize generated prose trust it less and skim past its facts. This editing pass rewrites such prose for its reader.

## When to run it

Run the pass on prose before anyone else sees it. The pass covers code and doc comments, documentation, commit messages, pull request descriptions, tickets and ticket comments, and review comments and replies. Also run it when the developer asks you to clean up a draft or make it sound less machine-written.

Skip it for:

- A conversational reply of one or two sentences
- Text that a tool produced, such as a generated changelog or report

## What the pass must leave alone

The pass edits prose only.

- **Code.** Do not edit code, commands, configuration, or program output, in a block, inline, or on a bare line. In a source file, edit only the words inside comments.
- **Exact strings.** Do not edit identifiers, file paths, links, version strings, or tracker keys such as `PROJ-123`.
- **Quoted material.** Quotations, error messages, log lines, and interface copy stay exactly as their source wrote them, tells included.
- **Terms that another system spells.** A field in a third-party API, a protocol keyword, and a package name keep their spelling even when the catalog lists the word.
- **Characters that do work.** Before you delete a dash, an asterisk, an emoji, or another symbol, check where it sits. Keep it if its removal alters how code runs or what a user sees.
- **Meaning.** If the plainer wording would say something different, keep the sentence as written and tell the developer what is ambiguous. Do not pick a reading for them.
- **Facts.** Every number, identifier, caveat, and condition in the original survives the rewrite. Drop one only as a deliberate choice, when this reader has no use for it.
- **The catalog's examples.** The "Before" lines in the reference files show the flaw. Never repair them. The "After" lines use invented facts. In a real edit, take facts only from the draft or the work, and delete a claim that has none.

### Wording that needs approval

Some wording carries legal, security, or contractual weight: license text, security advisories, privacy statements, service-level commitments, and deprecation promises. A small change there can change an obligation.

Leave it untouched until the developer says yes. Quote the exact passage in the harness's question tool, or in a plain-text message when no such tool exists, and wait. Meanwhile, edit the rest of the document.

## The pass

Follow the steps in order.

### Step 1: settle who reads it and what it is

Settle two facts before you mark anything:

- **The reader.** By default they know the stack and did not do the work. They have not seen this session, the diff, the logs, or the names you coined.
- **The document kind.** Commit message, design text, review comment, operational document, ticket, or code comment.

These facts decide which terms need a gloss and which tone fits. For terms the project defines, use the project glossary in `AGENTS.md`.

### Step 2: find the voice to match

Look for a writing sample from the developer, then for prose that a person already wrote in the file or thread. If you find one, copy its habits and do not improve on them. Copy its sentence length, how technical its words are, how its paragraphs open, its punctuation, and how it moves between points. If you find none, use the default voice below.

### Step 3: load the catalog parts the draft needs

Read each part at most once per session, and only the parts that apply.

| Part | Load it when the draft |
| --- | --- |
| [Content tells](references/content-tells.md) | Makes claims about value, importance, or status |
| [Wording tells](references/wording-tells.md) | Is longer than a few sentences |
| [Formatting tells](references/formatting-tells.md) | Uses Markdown, headings, lists, or symbols |
| [Tone tells](references/tone-tells.md) | Addresses a person, or began as chat output |
| [Engineering tells](references/engineering-tells.md) | Describes a system, a change, or a bug |
| [Reader burden](references/reader-burden.md) | Will be read outside this session, as a document or a ticket is |

### Step 4: read once as the reader and mark

Read the whole draft once, start to finish, as the reader from step 1, without rewriting. A sentence can look fine alone and fail in context. In your working notes, not in the file, mark:

- Each sentence that matches a catalog pattern, with the pattern's name
- Each place where the reader would stop to reread, look something up, or ask what a word refers to

Then weigh the marks:

- **One match alone.** Reread the sentence. People write this way too, so a lone match often stays.
- **Three or more matches in one paragraph or in five consecutive sentences.** Rewrite the passage. Patching each match leaves the generated shape intact.
- **No matches, but flat text.** Clean text with no voice is also a tell. Treat the passage as marked when all three of these hold:
  - Four or more sentences in a row have about the same length.
  - No opinion appears where the document kind calls for one.
  - No doubt is stated.

For a document of more than about 600 words or more than three headed sections, first list the tells that recur across it. Then rewrite one section at a time with that list in front of you, so the repairs stay consistent.

### Step 5: rewrite in a fixed order

On the marked passages, apply the repairs in this order, because each one makes the next smaller:

1. Cut what the reader can work out alone: restated context, summaries of the paragraph just read, and announcements of what comes next.
2. Replace inflated words with plain ones.
3. Name the actor: the service, the job, the reviewer, "I".

Split a long sentence only when each resulting sentence holds a fact worth keeping. If one half would be filler, cut that half.

The rewrite usually comes out shorter. It may grow when you add an actor, a gloss, or a consequence. If it grows on most passes, go back to the first repair. Do not replace one stock phrase with another.

### Step 6: check for loss against the original

Compare the rewrite with the original. Confirm that every identifier, path, link, version, tracker key, number, unit, condition ("only when", "unless", "after"), caveat, and statement of doubt survived. Confirm also that no protected text changed. Restore anything missing unless you cut it on purpose.

### Step 7: ask once what still reads as generated

Read the rewrite once more and ask: what here would still make a reader think a model wrote it? Fix what you find, then stop. Repeated passes produce the flat prose that step 4 warns about.

### Step 8: deliver

- **Your own draft,** including one that another skill produced in this session. Ship the edited text and say nothing about the edit, apart from an approval request or an ambiguity you could not resolve.
- **A draft the developer gave you.** Put the rewrite first, with no preamble. Add a list of the main tells you removed, three items at most, only if it will help the developer write the next draft. Then name each sentence whose meaning you could not determine, give the possible readings, and leave that sentence unchanged.

## Default voice

When step 2 finds no model, write the way a developer writes a note to a teammate.

- Vary sentence length. A chain of reasoning may run long.
- Give the decision the shortest sentence in its paragraph: "We are keeping the old endpoint."
- Give a reason with each opinion: "I would not cache this, because the value changes on every deploy."
- State doubt plainly, once: "I have not tested this on Windows."
- Use "I" for the author's own actions: "I ran the migration against a copy of production."

## Tone by document kind

| Kind | Tone |
| --- | --- |
| Commit message | Short. The subject says what changed. The body says why, only when the diff does not show it. |
| Design text, including records under `docs/adr/` | Each choice comes with its reason and the option that lost. |
| Review comment or reply | `code-review` and `address-review` own this wording, and their rules outrank the default voice and step 2. For a finding, apply the "Wording" section of the findings reference in `code-review`. For a reply in a thread, apply "The first word", "What a reply never contains", and "Voice" in the reply rules of `address-review`. Edit only what those rules leave open. |
| Operational document, such as a runbook | No jokes and no asides. Someone reads it during an outage. |
