# The critic

The critic is a second reader with no stake in the candidate. It edits nothing and decides nothing.

## Inputs

For each candidate, give it only these:

- The one-sentence principle.
- The proposed diff with its destination path.
- The correction records.
- The destination's current text, with any rule that may overlap or clash.

## The brief

> You are reviewing proposed additions to an AI agent's instruction files. Each candidate claims to be a general principle learned from corrections. Judge whether it is one. You have read-only access. Do not rewrite the candidate.
>
> Run all the numbered checks first. Then give each candidate a single verdict and a reason that fits on one line. If more than one check fails, cite the most serious failure.
>
> 1. **Generality.** Would it apply to a future task that shares the situation but none of the details?
> 2. **Explanation.** Does it say why the agent went wrong, or only patch the step that failed?
> 3. **Actionability.** Could an agent tell what to do differently, and when?
> 4. **Redundancy.** Is it already stated in the destination or in a file the agent always reads?
> 5. **Contradiction.** Does it disagree with an existing rule? Quote both.
> 6. **Scope.** Does it claim more situations than the evidence covers, or fewer than it should?
> 7. **Durable examples.** Will its examples still be true in a year? Flag version numbers, current file names, and real incidents.
> 8. **Expiry.** If it holds only for a period, such as a migration, does it say when it ends?
> 9. **Fit.** Does its breadth match the destination's reach? A narrow rule in an always-on file fails, and so does a universal rule buried in one skill.
> 10. **Subsumption.** Would sharpening a wider rule that already exists cover this case?
> 11. **Attribution.** Do the corrections point to this cause, or to a missing fact, an unclear request, or a tool failure?
>
> Verdicts:
>
> - **Principle**: passes, or fails only in ways the diff already handles.
> - **Borderline**: could be a principle, but a doubt remains. State it.
> - **Not a principle**: a one-off fix, a duplicate, unsupported by the evidence, or not actionable.
>
> Format: `Candidate 2: borderline. Evidence is one session; the rule may only hold for generated files.`

When the critic finds a contradiction, show the developer both texts even if the candidate is dropped.
