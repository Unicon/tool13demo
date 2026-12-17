# Findings: labels, content, and wording

Apply all of this in phase 5. Apply the wording sections again, lightly, just before posting.

## Shape

A finding starts with one label and a colon, in plain text, then its main point.

```text
defect: An empty `items` list makes `average()` divide by zero, so the report endpoint returns a 500.
```

Use no second label, no decoration in parentheses, no bold, no title, and no heading that groups findings. The label carries the stakes, so the sentences after it state things flatly.

## What each label must contain

| Label | Blocks merge | Required content |
| --- | --- | --- |
| `defect` | Yes | What input or condition sets it off, and what goes wrong as a result |
| `decision` | Yes | At least two options, the one you favor with the reason, and the points the team has to settle |
| `question` | Yes | The question, and what each answer would change |
| `suggestion` | No | The change, as code |
| `nit` | No | The change, as code |

- Take the first label that fits, reading the table top to bottom. A candidate that fits none is dropped. Do not stretch a label to keep it.
- Give the same ask the same label in every review. A point that was a `suggestion` last round is not a `defect` this round unless the code changed.
- A `question` asks for something that no one but the author knows, and it survives only when its answer decides which change is right. If you already know the change, write the change. Doubt that a check would clear up is not a `question`: leave the candidate under its label and put the step you did not do in `unverified`.
- For `suggestion` and `nit`, use the host's one-click suggestion block when the edit is one contiguous range. The installed host file gives the exact fence. Otherwise use an ordinary code block.
- A cosmetic issue that recurs at three or more sites becomes one `suggestion` that lists the sites.

## What is not a finding

Drop each of these:

- Code whose form the author has already defended, whether in the description, in a comment, or in the commit history.
- Speculation about changes that might come later.
- A request for new tests on code the change only removes.
- A follow-up the author already promised.
- Any remark the author can neither act on nor decide.

Every finding says what must change or be decided, and why.

## Volume

- Keep at most five `nit` items in one review. Drop the least useful beyond that, because a long tail of small remarks hides the findings that matter.
- Never drop a `suggestion` or anything above it to shorten the review.

## Wording

**First sentence.** It carries the main point: the problem, the request, the choice, or the proposed edit. It names its own subject, so it still reads correctly when quoted alone in a question to the developer.

**Vocabulary.** Write with terms the reader knows: identifiers from the code, the glossary in `AGENTS.md`, and the ticket's wording. Where the code gives a thing no name, describe it plainly and invent no label for it. Leave out figurative language.

**About the code.** Write about the code and never about the person. "You" and "your" are allowed only for text the author wrote, such as "your description says the cache is per tenant". "I" appears only to mark a judgment, such as "I favor the second option".

**Form matches intent.** State an optional change as a change. Do not dress it as a question. Keep the question form for what the author must tell you. Give an optional item no urgency. Do not soften one that blocks merge.

**Reasons stay inside the comment.** Never send the author to a document they may not be able to open, such as agent instructions or a scratch file. State the principle in your own words. You may cite a committed decision record under `docs/adr/` or a public standard, as long as the finding still makes sense with the link removed.

**Remove from posted prose:**

- An opening line of praise.
- Stacked hedges such as "might possibly", "perhaps consider".
- Report-style density: nested bullets, tables, bold run-in headings.
- Commit hashes.
- Em dashes.
- The patterns the `humanize` skill removes. Run it over every body.

## Review body

Keep it as short as the outcome allows: the outcome first, then any concern that fits no single line. Do not recap the inline comments, repeat CI results, or describe how the review was carried out.

## Candidate fields

Each focused review returns candidates in this shape:

```text
severity: one of the five labels
anchor: path and line or range at the head commit, or "body"
problem: one sentence on what is wrong
stakes: one clause on why it matters
change: the replacement code (suggestion and nit only)
evidence: shown | read | recalled
reach: the caller or the measured count (see the reach rule in phase 4)
unverified: the checklist step you could not do, by name. Empty when you did every step
```

Where a checklist says a read-only sub-agent marks a candidate unverified, it does so by filling `unverified`. The steps in question need code run, a web page read, or a count taken from real data. The main session does the named step in phase 4, before the candidate can become a finding. On the parallel path the verification agent returns such a candidate with the outcome `unjudged`, and the main session judges it once the step is done.
