# Item kinds: facts, templates, criteria, and splitting

## Contents

- Facts each kind needs
- Description templates
- Acceptance criteria rules
- Readiness check for a story
- Turning vague words into conditions
- When and how to split

## Facts each kind needs

Ask only for the facts in this table that the conversation, the tracker search, and the code have not already supplied.

| Kind | Facts a good draft needs |
| --- | --- |
| Story | Who the user is (role). What they can do afterward. What they gain from it. How the team will confirm it. What is deliberately left out. |
| Bug | Steps that reproduce it. What should have happened. What happened instead, with exact messages. Where it happened: environment, version, account type, browser or client. |
| Spike | The question to answer. Who needs the answer or must be consulted. The output that ends the spike, such as a recommendation, a decision record under `docs/adr/`, or a set of follow-up items. |
| Task | The concrete end state. Any boundary on scope, such as which services or which versions. |

For a bug, keep what was observed apart from guesses about the cause. An observation stays true whatever the cause turns out to be, and a guess written as fact sends the fixer to the wrong place.

For a spike, ask the person for the time box. Write it in the description as text. Do not put it in an estimate field.

## Description templates

These are defaults. Follow the team's existing template when the tracker has one. Remove any heading that would be empty.

### Story

```markdown
<Role> can <capability>, so that <benefit>.

## Acceptance criteria
1. <outcome a person can check>
2. <outcome a person can check>

## Out of scope
- <thing a reader would otherwise assume is included>
```

When you cannot fill the benefit clause honestly, the request is probably a mechanism. Ask what users gain.

### Task

```markdown
<What must be true when this is done, and why it matters now.>

## Acceptance criteria
1. <observable end state>

## Scope
- <what is included and what is not>
```

### Bug, as a new item

```markdown
## Steps to reproduce
1. <exact action, with input>
2. <exact action>

## Expected
<what should appear, and the source of that expectation>

## Actual
<what appears, with the exact message>

## Where
<environment, version or revision, role, client>

## How often
<always, or the pattern>
```

For a bug that already exists, do not use this template on the description. Put new findings in a comment that begins by addressing the reporter and states what was confirmed, what could not be reproduced, and what is still needed from them.

### Spike

```markdown
## Question
<the single question, phrased so that an answer is possible>

## Why now
<the decision or item that is waiting for the answer>

## People
<who needs the answer, who to consult>

## Done when
<the output that ends it> within <time box>
```

A spike has no story sentence and no behavior criteria. Its "done when" line is its confirmation.

### Developer notes and tester notes

Developer notes hold what helps someone build it: verified code locations pinned to a commit, constraints, a candidate approach the person has confirmed. Tester notes hold what helps someone check it: data to set up, roles to test with, nearby behavior that could regress. Both are optional. Leave either out when it would only repeat the criteria.

## Acceptance criteria rules

- Write three to seven numbered criteria. More than seven is a signal to split.
- Each criterion states what the system does, in terms someone can verify without reading the code: "The export contains one row per enrolled student", not "Use a streaming writer".
- A criterion that only makes sense to someone who knows the implementation is a developer note. Move it.
- At least one criterion shows the benefit to a person: something they can see, receive, or do.
- One behavior per criterion. "Saves the draft and emails the owner" is two.
- Use the given, when, then layout (a starting context, an action, an observable result) only when the team's existing items already use it. Check a few recent items of the same kind. Otherwise write plain outcome sentences.
- Leave out anything that is true of all work (see the hard limits in `SKILL.md`).

## Readiness check for a story

Run the INVEST check on the draft before the preview. Fix what fails, or raise it with the person.

| Letter | Question | Typical fix |
| --- | --- | --- |
| Independent | Can it be built and released without waiting on another unfinished story? | Reslice, or state the dependency as a link for the person to approve |
| Negotiable | Does it state a goal and leave the solution open? | Move solution detail to developer notes |
| Valuable | Would a user or stakeholder notice it shipped? | Rewrite around the benefit, or reclassify as a task |
| Estimable | Could the team size it from what is written? | Resolve the unknown, or carve out a spike |
| Small | Does it fit comfortably in one iteration? | Split vertically |
| Testable | Could someone write a check for every criterion today? | Replace vague words with conditions |

## Turning vague words into conditions

Words such as "fast", "easy", "intuitive", "robust", "secure", and "scalable" cannot be checked. Replace each with a condition that names a measure, a threshold, and the situation.

| Vague | Testable |
| --- | --- |
| The page loads fast | The course list shows within 2 seconds for a course of 500 students on the staging dataset |
| The form is user-friendly | A field with an invalid value shows a message next to that field naming what to change |

Never invent the threshold. Ask the person for it, or record it as an open question for its owner.

## When and how to split

Propose a split when any of these appears:

- More than seven acceptance criteria.
- A summary verb that covers several capabilities, such as "manage", "handle", "support", or "administer".
- A criterion that joins behaviors which could ship separately.
- Several roles or several workflows.
- Functional behavior and a non-functional target, such as performance or accessibility, in the same item.

Split vertically. Each resulting item goes through every layer it needs (interface, logic, storage) and gives a user something usable without the others. Useful cut lines:

- One role at a time.
- One step of the workflow at a time.
- The main path first, then each variation or rule as its own item.
- One operation at a time, such as view before edit.
- The behavior first, then the non-functional target as its own item with its own measurable criterion.

Never split by layer, such as one item for the API and one for the screen. Neither half can be used or demonstrated alone, and the pair hides the real size of the work.

Show the proposed pieces to the person as one-line summaries and ask which to write up. Each piece then goes through the full workflow as its own item, with its own preview.
