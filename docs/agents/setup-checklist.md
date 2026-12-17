# Setup checklist

Each blank in the packet starts with `TODO(setup)`. Fill them in the order below. An empty blank breaks nothing: `AGENTS.md` tells the agent to treat it as unknown and to ask the developer when it meets one. This list holds only the blanks that your packet ships.

In a repository that already has code, ask the agent to run the `setup-packet` skill. It drafts each blank from the repository, and you accept, edit, or reject each draft.

## Rules file

`AGENTS.md`

- Commands: check each command against the build files and correct any that differ.
- Glossary, first column: a term the product uses in its own sense. Add a row for each one.
- Glossary, second column: the meaning that term has in this product.
- Repository format, in the Git section: write the repository's own branch and commit format if it has one. Write "none" to use the packet's formats.

## Scratch folder

- Add `.agent-scratch/` to `.gitignore`. `AGENTS.md` has the agent save long command output there and keep the folder out of every commit. This step is not a blank. `AGENTS.md` has the agent check the ignore rule before it stages, and tell the developer when the folder is not excluded.

## Skills

In Claude Code, the `code-review` skill in this packet replaces the built-in `/code-review` command. Use the skill for reviews on this project.

`.agents/skills/pull-request/references/description.md`

- Your own review checklist, in place of the sample lines.
- The URL pattern of a work item in your tracker.

`.agents/skills/code-review/references/evidence-and-verification.md`

- The data sets or log sources you accept as evidence of reach, and the query for each.

`.agents/skills/code-review/references/tracker-jira.md`

- The Jira site address and how the agent authenticates.
- Where acceptance criteria sit: a description section, a custom field with its ID, or a checklist.

`.agents/skills/address-review/references/reply-rules.md`

- Three to five real review replies from your team, or "none" to keep the defaults.

`.agents/skills/write-ticket/references/tracker-jira.md`

- The Jira field for developer notes, or "none".
- The Jira field for tester notes, or "none".

`.agents/skills/skill-improver/SKILL.md`

- The marker for agent-authored work, such as a label or a commit trailer.

`.agents/skills/skill-improver/references/corrections.md`

- Where each harness you use keeps transcripts and memory.

## Adoption order

1. Begin with `AGENTS.md` alone. Fill its blanks, do the scratch folder step, and work with it for a week.
2. The Standard and Full tiers ship skills in `.agents/skills/`. If your packet has that folder, add the skills one at a time. Start with the task the team does most often, and fill that skill's blanks first.
   Some skills run others, so add a skill together with the skills it needs. In this packet, `address-review` needs `humanize` and `pull-request`; `code-review`, `pull-request`, `setup-packet`, `skill-improver`, and `write-ticket` need `humanize`; `refine-ticket` needs `humanize` and `write-ticket`.
   To hold back a skill, remove its folder in `.agents/skills/`, its folder or link in `.claude/skills/`, and its line in the skill list of `AGENTS.md`. Restore all three when you adopt the skill. Do not hold back a skill that an adopted skill runs.
3. Keep a log of corrections in `CORRECTIONS.md` at the repository root. Each entry says what the agent did and what the developer wanted.
   `.agents/skills/skill-improver/references/corrections-log.md` gives the entry format.
4. After three weeks, ask the agent to run `skill-improver` on that log. `AGENTS.md` and `.agents/skills/skill-improver/SKILL.md` bar the agent from starting it unasked.
