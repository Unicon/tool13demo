# Code reviews

What these reviews yield are candidates for `verification.md`, not findings. Cite each location as path, symbol or line, and commit.

## Feasibility

Find what the developer will run into that the item is silent about. Start from the entry point the work hangs from and follow it through the layers.

| Obstacle | Evidence |
| --- | --- |
| Missing endpoint or contract: the item assumes an API, event, field, or response shape nothing provides | The caller, and where the provider would be |
| Absent foundation: a table, permission, job runner, or switch must exist first | Where it would be used, and the search that found nothing |
| Strained code in the path: long functions, tangled branches, no tests | The location, and what makes it costly |
| Code named but not present: a class, file, flag, or service the repository lacks | The name as written, and the search |

For each, state what the item leaves out and what would close the gap in the item: a sentence, a decision, a linked item. Do not say how to build it.

Cite the closest existing work of the same shape as the pattern to follow. It goes in the report's code notes, not as a finding.

Record the searches behind every absence claim.

## Test risk

1. **Testability.** For each criterion as worded, could someone write a yes-or-no check today? Note those that fail and why.
2. **Edge cases.** List omitted cases this product's domain makes real, such as empty input, limits, missing permission, concurrent users, or old data. Keep a case only when the touched code path can reach it. Phrase each kept case as a question unless the item, an ancestor, or the code answers it.
3. **Regression surface.** Name what else calls, reads, or renders the changed code and could change by accident, with locations.
4. **"No testing needed."** Test the claim: look at what the change touches and who depends on it. Report what needs a check, or where you looked and that the claim holds.
5. **Bug.** Give most weight to the check that would fail if the bug came back. Say whether one exists near the cause and whether the item asks for one.

## A different approach

Raise a materially different route only when a code location shows the codebase supports it today. Such a route can be an existing setting or a component that already does most of the work. Raise at most one, as a `decision` with both routes and your lean.
