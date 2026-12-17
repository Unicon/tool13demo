# Evidence and verification

Phase 4 exists to remove wrong findings before anyone reads them. Treat each candidate as a claim to disprove. `SKILL.md` orders the steps. These are the rules they apply.

## Evidence levels

| Level | The claim rests on |
| --- | --- |
| `shown` | Tool output, or the source or documentation of a dependency that you read |
| `read` | Inference from code you cite at the reviewed commit |
| `recalled` | Memory only |

- A finding takes the level of its weakest claim.
- A `recalled` claim may tell you where to search. It cannot carry an assertive finding. Either read the source and raise the level, or drop it. When that reading is a step you cannot do, the candidate stays under the label it had. Its `unverified` field says which step is still owed. The candidate does not turn into a `question`, because the author is not the one who can settle it.
- Four kinds of claim count as `recalled` until you read the source. The four are how a library behaves, which users are affected, how production is configured, and what the security impact is.
- Raising a level by running code or opening a web page is work for the main session. A read-only sub-agent leaves the level where it is and marks the candidate unverified, naming the step in the `unverified` field described in [findings-format.md](findings-format.md).

## Numbers

State a number only when a tool produced it, and report it exactly as printed. A count taken from a data set names the version or revision of the data set that was counted.

## Counter-examples

- A counter-example you can point to at a specific line drops the finding.
- An argument with no located counter-example lowers the severity. It does not drop the finding.
- When you can find no reason for the code, the finding may say that no recorded reason was found. It may not say the author did it by accident.

## The reasonable-engineer test

Ask whether a reasonable engineer could justify the code on grounds the finding has not addressed.

- If so, the finding is no longer a `defect`. It becomes a `decision` for the team.
- If the disagreement is minor, drop it as a matter of taste.
- When the evidence points both ways, keep the finding at the lower severity and say that the evidence conflicts.

## The reach rule

A `defect` on code that processes outside input, or on an edge path that is rarely taken, needs evidence that real input gets there. Accept either:

- A real caller found at the reviewed commit, cited by path and line.
- A nonzero count in a named data set at a named revision.

Taking that count means querying real data. A read-only sub-agent marks the candidate unverified and leaves the count to the main session.

TODO(setup): list the data sets or log sources the team accepts as reach evidence, and how to query each.

Without that evidence:

| Situation | Result |
| --- | --- |
| A channel exists that nobody has measured | Lower to `suggestion` |
| Only the quality of some output suffers | `nit` at most |
| Neither | Drop |

A figure the author supplies is not evidence. It is a prompt to take your own measurement.

## Evidence that specific concerns need

Each checklist file states the extra evidence its concern requires. A candidate that lacks it is dropped, or stays under its label with the step still owed written in `unverified`. It is never recast as a `question`.
