# Severity, ratings, and the report

## Severity labels

Give each confirmed finding one label from this closed set, most severe first.

| Label | Use when | Must include |
| --- | --- | --- |
| `blocker` | A developer cannot begin, or would build the wrong thing | What starting runs into |
| `decision` | The team must choose between routes | At least two options, and your lean |
| `question (blocks start)` or `question (can start)` | One person can supply a missing fact | Who can answer. "Blocks start" only when the answer could change what is built first |
| `suggestion` | The item works and a change would improve it | A concrete alternative the author may decline |
| `nit` | Cosmetic hygiene | The location |
| `note` | Worth knowing, no action | Never proposes work |

## Writing a finding

Write each finding as one short paragraph of four sentences at most. Give its parts in this order:

1. The label.
2. The anchor in the item.
3. The code location and commit, when the finding rests on code.
4. What is missing.
5. The proof.
6. The remedy.

Describe the present state, not how you reached it.

```text
3. question (blocks start). Criterion 2, "sends a reminder to the owner". The item
does not say which owner when a record has several, and `reminders/recipients.py`
(`resolve_owner`, a1b2c3d) returns the earliest. Neither the parent nor the
comments settle it. Ask the product owner whether one or all should receive it.
```

## Rating a dimension

| Rating | The dimension has |
| --- | --- |
| `failing` | A `blocker` or a `question (blocks start)` |
| `weak` | A `decision`, a `question (can start)`, or a `suggestion` that closes a real gap |
| `ok` | Nothing, or only `nit` and `note` findings |
| `n/a` | No bearing on this kind of item, or a skipped review |

## Report layout

Use this order. Omit any empty section except the verdict.

```text
Verdict: ready | needs work | not ready, then at most two dimensions and where to see each gap
Ratings: one line per dimension
Findings: ranked by severity, numbered once across the report
Open questions: each addressed to whoever can answer, with its finding number
Candidate dependencies: item key or code path, evidence, "to confirm"
Code notes: the pattern the work would follow, with its location
Dropped: the claim, and why
```
