# Approach review

This review runs after the person has answered the clarifying questions and before any item text is drafted. Its purpose is to catch an item that describes the wrong work, which no amount of careful wording can repair.

## When to run it

| Situation | Review |
| --- | --- |
| Story | All three points |
| Work that crosses components or services | All three points |
| A request phrased as a mechanism ("add a cache", "add a column") whose benefit to users is unclear | All three points |
| Bug | Points 2 and 3 only. A bug restores intended behavior, so there is no alternative approach to weigh. |
| Trivial fix, configuration change, version bump | None. Tell the person in one line, for example "Skipping the approach review: this is a version bump." |
| Spike | Point 3 only. Weighing alternatives is the spike's own job. |
| Task, in any other case | Points 2 and 3 only. |

When an item matches a kind row, Bug, Spike, or Task, and a situation row, the kind row wins.

## The three points

### 1. Is there a substantially different route already in the code?

Look for an existing component, setting, endpoint, or pattern that would meet the same need in a clearly different way. A variation on the same design does not count.

- Raise an alternative only when you can cite the code location that proves the thing exists today. An alternative you imagine but cannot point to costs the person time and trust.
- Raise two alternatives at most. Choose the two that differ most from the request.
- For each, name the trade-off in one sentence: what the person gains and what they give up.
- Do not rewrite the request around an alternative. The person chooses in the "settle open points" step.

### 2. Can each criterion be tested, and what does the need leave out?

- For every intended criterion, ask whether someone could check it today with a yes or no result. Mark those that cannot.
- List edge cases the request does not mention. Common ones: empty or missing input, duplicates, limits and very large input, a user without permission, and two users acting at once. Also common: a dependency that fails or is slow, and existing data created before the change.
- List nearby behavior that the change could break. Find it by looking at what else calls or reads the code involved.
- Bring these to the person as choices, not as an open request to think of more.

### 3. Does the work fit where the product is going?

- Compare the request with what the repository says about direction. Read decision records under `docs/adr/`, roadmap or product documents in the repository, and the project glossary in `AGENTS.md`. Also read open or recently closed items found in the tracker search.
- Flag a conflict, such as work on a component a decision record retires, or a capability another open item removes.
- When the repository holds no evidence about direction, say that. Do not guess the direction. Ask the person, because direction is a claim about the team that code cannot settle.

## What to hand back

Keep the result short. It feeds the summary and the questions in the next step.

```text
Alternatives: none | up to two, each with location and trade-off
Criteria:     which are testable, which need a condition
Gaps:         edge cases and nearby regressions, as options
Fit:          consistent | conflict with <source> | no evidence in the repository
```

## Sequential path

Work through the three points in order, yourself, using the evidence already gathered in the tracker search and the code grounding. This is the default and needs nothing beyond the tools used so far.

## Parallel path with helpers

When the item is large enough that the three points need separate reading, you may give each point to a helper. Run the helpers at the same time.

A helper starts with an empty context. It cannot see this conversation, the person's answers, or what you found. Write each helper a brief that stands alone and contains:

- The need, in two or three sentences, with the kind of item.
- The facts the person supplied, including the edge cases they chose.
- What the tracker search found: related items by key and one-line summary.
- What the code grounding found: verified locations with the revision.
- The one point this helper owns, copied from the section above with its caps.
- The return format: findings as a short list, each with a file path, a symbol or line, and the revision read.
- A statement that the helper only reads. It must not write to the tracker or change files.

When the helpers return, open every location they cite and confirm it says what the helper claims, at the revision you are working from. Drop any finding you cannot confirm. Helpers can report a location that does not exist or that says something else, and the person will act on whatever you pass along.
