# Readiness dimensions

| Dimension | Story or task | Bug | Spike |
| --- | --- | --- | --- |
| Goal and value | Yes | Yes | The question and what waits on it |
| Criteria | Yes | Reproduction instead | End condition and time box |
| Tester guidance | Yes | Yes | `n/a` |
| Size | Yes | Yes | Against the time box |
| Dependencies | Yes | Yes | Yes |
| Feasibility and test risk, in `code-reviews.md` | Yes | Yes | `n/a` |

## Goal and value

A developer new to the item can say what changes and who gains. The reason may sit in a parent. An item that names only a mechanism, such as "add a column", has no stated value.

## Criteria

Presence is not the test.

- **Checkable.** Someone can reach a yes or no for each criterion without reading code or asking the author.
- **Covering.** For each thing the goal promises, some criterion would fail if it were not delivered. A promise with none is a gap, however long the list.
- **Read with the developer notes.** A requirement stated in the notes is stated. At most, suggest moving it.
- **Definition-of-done lines are noise.** Flag a line such as "tests pass" as a `nit` and leave it out of coverage.
- **Do not write a missing criterion** unless the item, an ancestor, or the code supplies its content. Ask the question that would produce it.

## Reproduction, for a bug

A developer can make the bug fail without the reporter:

- **Steps** a stranger can follow: exact actions, inputs, and starting state.
- **Expected and actual** are both written, and they differ.
- **Scope:** the rate it occurs at, who it hits, and the amount of data involved.
- **Where:** the environment, and the record or identifier that shows the failure.
- **Still true.** Trace the steps through today's code. The failure still results, and no earlier validation or guard stops the steps first. If you cannot trace it, say so, and do not rate `ok` from the text alone.

Missing detail becomes a question to the reporter.

## Tester guidance

A tester can start without interviewing the developer: data to set up, roles, where to look. Absent guidance is a finding only when the change has setup cost or regression risk.

## Size and splitting

The split signals in the drafting standard prompt you to consider a split. They never set the verdict. When the content agrees the item is too large, suggest a vertical split. In a vertical split, each piece runs through every layer it needs and is worth shipping alone. Do not cut by layer. Size rates `failing` only when the item cannot fit one iteration and no piece could start as written.

## Dependencies

Look for work or decisions that must land first. Report each as a candidate with the item key or code path and the evidence, worded "may depend on". One with no named item or code path is a hunch for verification to drop or mark low confidence.
