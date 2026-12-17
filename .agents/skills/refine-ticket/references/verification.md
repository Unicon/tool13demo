# Verification

Run these checks, in order, over the full candidate list before anything is shown.

1. **Merge** candidates that describe the same gap, keeping the strongest evidence.
2. **Claims that the item omits something.** Search the item's sections, every ancestor, and every comment for the thing and its synonyms. If one supplies it, drop the candidate, or downgrade it to a `nit` when the information sits where a reader is unlikely to look.
3. **Claims that the code lacks something.** Search the whole repository again, under at least two other names, and where such things are registered: routes, wiring, configuration, migrations. Keep the claim only if that also finds nothing, and record the searches.
4. **Citations.** Open each cited location at its commit. It must exist and support the claim. Correct it or drop the finding.
5. **Drop rules.** Apply the table below.
6. **Outcome.** Mark each candidate confirmed, downgraded (real but smaller, so lower the severity and reword), or dropped. Keep one line per drop with the claim and the reason, such as `"No pagination criterion": covered by criterion 4 on the parent.`

| Candidate | Outcome |
| --- | --- |
| A new criterion grounded in neither the item, an ancestor, nor the code | Drop, or keep as a question to the owner |
| Faults the item for following the house standard | Drop |
| A dependency with no item key or code path | Drop, or mark "low confidence" |
| An edge case the touched code cannot reach | Drop |
| A number no command produced | Remove it, or run the command |
| Wording for a bug's description | Make it a question to the reporter |
| Implementation steps | Reduce to the gap |
| A different approach with no code location | Drop |
