# The corrections log

`CORRECTIONS.md` at the repository root is a committed, shared list of moments where the agent needed correcting. It lets a mild preference wait for a repeat and brings the whole team's corrections to a pass.

## Entry format

```markdown
## 2026-03-04 stale-fixture

- Agent did: Reported the suite as passing after editing a fixture, without rerunning the tests that load it.
- Expected: Rerun the tests that depend on a changed fixture before reporting a result.
- Skill: none loaded; `code-review` should have loaded
- Strength: 2
- Status: open
```

The heading is the date and a short hyphenated label. Each field takes one sentence. Strength uses this skill's scale of 1 to 3. Status is one of:

- `open`: no pass has handled it.
- `promoted <date>: <carrying change>`: an accepted edit covers it. The date is the day of the pass. Name the branch, commit, or PR number.
- `skipped <date>: <reason>`: the developer chose not to encode it. The date is the day of the pass.

## Rules

1. **No names.** Describe what the agent did, not who worked, reviewed, or owned the code.
2. **Repeats are new entries** with their own date. Separate entries are the recurrence evidence the encoding test counts.
3. **Leave other developers' entries alone.** Never reword, merge, re-rate, or delete one. A pass may change only its status line, with approval.
4. **No pasted diffs or transcript excerpts.**
5. **Prune old promoted entries.** An entry `promoted` for 90 days whose carrying change has merged may go. List the entries and ask first.

## Writing an entry

Write one only when the developer asks, in words such as "log that". Draft it from the conversation and show it in full. Wait for a yes through the harness's question tool, or in plain text without one. Then append it to the file. Commit only under the permission rules in `AGENTS.md`. Logging does not start a pass.

If the file is missing when the developer asks to log something or a pass looks for it, offer to create it. The new file holds a title and one line that says: one entry per moment, no names, format in the `skill-improver` skill. On a no, carry on, and during a pass name the log among the absent sources.

Before a pass commits, make the approved status changes on the same branch as the instruction edits. The review then shows lesson and evidence together.
