# Placement: where an edit goes and how big it may be

## Symptom table for a tune

| Symptom | Controlling part |
| --- | --- |
| Loads when it should not, or fails to load when it should | The `description` in the frontmatter. The harness sees only name and description when it chooses a skill. |
| Puts poor questions to the developer, or the wrong number of them | The body's clarify step or checklist, which lists what to settle before acting |
| Misses a house convention | The skill's checklist, or the project reference the skill already reads when several tasks share the convention |
| The same code mistake recurs in the agent's changes | An ast-grep rule with its tests, under "ast-grep rules" below |

A broader description makes the skill load more often for everyone, so say so in the overview.

## One home per principle

A rule written twice drifts, so each principle gets one place.

| The principle is about | Home |
| --- | --- |
| How to do one kind of task | That task's skill. Also the default when unsure. |
| When a skill should load | That skill's `description` |
| A house convention such as naming, layout, or tooling | The project reference file the skill reads |
| Behavior the agent needs in every session, whatever the task | `AGENTS.md`, under the bar below |
| One file type or one directory | A path-scoped rule where supported, otherwise the nearest skill |
| A mistake that a code pattern can detect | An ast-grep rule with its tests, under "ast-grep rules" below |

If two or more skills meet the same class of situation, prefer the home that reaches all of them. That home is a shared project reference, or `AGENTS.md` when the bar is met. Say in the overview that you widened the placement.

## The bar for `AGENTS.md`

Every sentence there costs attention on unrelated tasks. Propose an edit only when all three hold:

1. You can name no task where the principle is irrelevant.
2. The evidence is strength 3, or the principle recurred in at least three sessions, developers, or reviews.
3. No skill or reference file could carry it and still reach every case.

Even then, tighten an existing sentence before adding one. In a skill, point to an `AGENTS.md` topic and do not restate it.

## Path-scoped rules

A path-scoped rule loads only when the agent works on files matching a pattern.

Claude Code: a Markdown file under `.claude/rules/` whose frontmatter has a `paths` list of globs.
Only the harness that defines such a rule sees it. Note in the overview that agents on other harnesses will not. If the principle matters on every harness the team uses, put it in the nearest skill.

## ast-grep rules

An ast-grep rule matches the syntax tree. The full check then reports every repeat of the mistake, as the full check definition in `docs/agents/tooling.md` says. A rule fits better than text when the mistake shows in the code's structure and recurs. A written instruction fits better when the mistake needs judgment or context that no pattern holds.

The rule is the one home for the principle. Write no text copy of it in a skill or in `AGENTS.md`.

Propose the rule file and its test file. Give the rule the severity `error`. The test file holds `valid` cases that the rule must pass and `invalid` cases that it must report. For the first rule, also propose these:

- `sgconfig.yml`.
- The install from `docs/agents/tooling.md`.
- The CI step from `docs/agents/tooling.md`, when the install needs one.
- The `Commands` row in `AGENTS.md` that the custom rules notes in `docs/agents/tooling.md` give.

`docs/agents/tooling.md` describes the setup. That row adds a command and no principle, so the bar for `AGENTS.md` does not apply to that row.

Each file is its own diff in step 7, where you ask for decisions. In step 8, where you apply on a branch, run `ast-grep test`. Before you commit, run `ast-grep scan` and show the developer each finding in the current code. Then follow the note on a new rule in `docs/agents/tooling.md`: fix the findings, or start the rule at `warning` with a work item.

## Size rules

- A principle takes at most two sentences: what to do, and the reason if a careful reader could not infer it.
- Replace or tighten a line before adding one.
- Keep `SKILL.md` under 300 lines. Past that, move long detail into a file under the skill's `references/` folder and add a line in `SKILL.md` saying when to read it.
- A time-bound rule says when it stops applying.
