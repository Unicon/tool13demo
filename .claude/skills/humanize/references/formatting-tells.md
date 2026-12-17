# Formatting tells

Patterns in the marks on the page. Remove a character only when it sits in prose, not in code, a command, a quoted string, or interface copy.

## Heavy dash use

Look for: a long dash, a spaced hyphen, or a double hyphen that bolts an aside onto a sentence. The example shows the long dash as two hyphens.

Fix: use a period when the aside is its own fact, and a comma, a colon, or parentheses when it is not. Leave hyphens in compound words, flags, and ranges.

> Before: The job failed -- again -- because the token had expired -- a known problem.
>
> After: The job failed again because the token had expired. It also expired on 3 May.

## Excess bold

Look for: bold on ordinary phrases in running text.

Fix: remove it. Keep bold for the one warning a skimming reader must not miss.

Before: `The **new endpoint** requires an **API key** in the header.`

After: `The new endpoint requires an API key in the header.`

## Bullets led by bold labels

Look for: list items that open with a bold label and a colon, then restate the label.

Fix: write a paragraph when the items depend on each other. Drop the labels when the items are parallel. A definition list of real terms stays.

Before:

```text
- **Performance:** The change improves performance by adding an index.
- **Reliability:** The change improves reliability by adding a retry.
```

After: `The change adds an index on created_at and retries the export once.`

## Title-case headings

Look for: headings with every main word capitalized.

Fix: capitalize only the first word and proper nouns. Keep the case of identifiers. Follow a human-written file that uses title case throughout.

Before: `## How To Configure The Retry Policy`

After: `## How to configure the retry policy`

## Decorative symbols

Look for: emoji, check marks, arrows, and sparkles used as bullets, ornaments, or emphasis.

Fix: delete the symbol, or write the verb an arrow stands for. Leave symbols in interface copy and quotes, and status markers that a tool or a team convention reads.

Before: `✅ Build passes → ready to ship! 🚀`

After: `The build passes, so the release can ship.`
