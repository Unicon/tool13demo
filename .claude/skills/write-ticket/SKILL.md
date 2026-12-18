---
name: write-ticket
description: Drafts a new tracker work item, or reworks an existing one that is vague, oversized, or stale, as a story, task, bug, or spike grounded in the tracker and the code, and writes it only after the person approves an exact preview. Use when someone asks to file, log, write up, capture, split, or rewrite a ticket, issue, story, bug report, or spike, even when they do not name the tracker.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Write a work item

A work item is a short record that starts a conversation and says how the team will know the work is right. This skill produces one that a stranger can pick up. The item is true to the code as it stands today and limited to what is needed and why. It goes to the tracker only with the person's sign-off on the final wording.

"The person" below is whoever asked for the item. "Item" always means a work item in the tracker.

## Scope

Use this skill to create an item or to improve one that already exists. The person may say "ticket", "issue", "card", or only "write this up". The tracker is the one this project uses.

Hand off instead when the person only wants an opinion on whether an item is ready and does not want it changed. That is the job of `refine-ticket`.

Choose one kind per item:

| Kind | The work is |
| --- | --- |
| Story | Something a user of the product can newly do or see |
| Task | Needed work with no user-visible feature, such as infrastructure, upgrades, or cleanup |
| Bug | Behavior that differs from what was intended |
| Spike | A time-boxed investigation that ends with an answer, not shipped code |

Pick the kind from the work, not from the word the person used. Research filed as a story ("evaluate", "look into", "figure out whether") becomes a spike.

The Spike kind is not the spike stage of `spike-and-stabilize`, despite the shared word. That stage builds code that runs. A Spike item asks a question and closes when the answer is written down. When someone says "spike", work out which of the two they mean before you pick the kind.

When part of the work lives in a system this repository does not own, write the item for this repository's share only. Name the outside part and its owner in one line so nobody assumes it is included.

## Hard limits

These hold in every step. Each one protects something the person cannot easily undo or see.

1. **No write before wording approval.** Create or change nothing in the tracker until the person has approved the exact text in the preview. Agreement with the plan earlier in the conversation does not count, because the plan was not the wording.
2. **Planning fields stay untouched.** Do not set status, assignee, sprint, milestone, release, or estimate unless the person asks for that field by name. Do not write any field another role maintains, such as test results.
3. **Closed items are read-only.** Offer the rewrite as a comment on the closed item or as the seed of a new item.
4. **Never rewrite a bug report's description.** It is the reporter's own account, and editing erases it. Post your findings as a comment to the reporter.
5. **Another author's item gets a comment by default.** The comment asks the author to make the change. Edit their item only when the person approves that specific update in the preview.
6. **Design decisions need a yes first.** Confirm any data model, schema, query, or policy choice with the person before it appears in an item. Written down, a guess reads as a decision.
7. **No inferred placement.** The default parent is none. A parent or epic found by search is a candidate for the person to confirm. Sprint and milestone placement belongs to whoever runs planning.
8. **Nothing the reader cannot open.** Do not point at files under `.agent-scratch/`, local plans, or this conversation. Copy the substance into the item or attach the file.
9. **No universal criteria.** Passing tests, clean lint, and finished review apply to all work and live in the team's definition of done. Leave them out of acceptance criteria.

## Workflow

Copy this checklist and tick each line as you finish it. The order matters: a draft written before the evidence is in tends to keep its wrong claims.

```text
- [ ] 1. Frame the request
- [ ] 2. Search the tracker
- [ ] 3. Ground the claims in code
- [ ] 4. Ask for missing facts
- [ ] 5. Review the approach
- [ ] 6. Settle open points
- [ ] 7. Draft
- [ ] 8. Reread and clean up
- [ ] 9. Preview until approved
- [ ] 10. Write
- [ ] 11. Read back and report
```

Tracker commands, field names, and link mechanics are in the file for this project's tracker:

- [references/tracker-jira.md](references/tracker-jira.md)

### 1. Frame the request

Decide three things from what the person already said: new item or rework, which kind, and which part this repository owns. List every factual claim in the request ("X is broken", "there is no Y", "Z blocks this") for step 3.

For a rework, read the whole item first: description, every comment, every field, every link. Then check which limit applies before planning any edit: closed (limit 3), bug (limit 4), another author (limit 5).

### 2. Search the tracker

Search before every draft, for two things: work that already covers this need, and a parent it could sit under.

- Run at least three different queries. Include the word users see in the product and the name the code uses, because items get written in either vocabulary.
- Include closed items. A closed item may hold the decision not to do this work, or the earlier attempt.
- When an existing item already covers the need, show it to the person and ask whether to update that one. Do not draft a duplicate while waiting.
- Keep any plausible parent as a candidate only (limit 7).

### 3. Ground the claims in code

For everything the draft says the system does, find the proof in today's code and record its location (file, symbol, line). `AGENTS.md` names the project's code-checking commands.

- **Broken, missing, blocking:** confirm that it is. Requests often repeat a belief that was true a few releases ago.
- **Reachability:** when the value depends on what a user can get to, trace the path from the entry point to the behavior. Code that exists but that nobody can reach does not deliver anything.
- **Named features:** confirm the feature exists today. A plan, a flag that is off, or a stub does not count.
- **Citations:** open every code or document reference you intend to keep. Pin each to the revision you read, as a commit SHA, so the citation still points at the same lines after `master` moves.
- **Bugs:** follow the mechanism through the code until you can say why the wrong result appears. Check that no earlier validation, guard, or permission check stops the reproduction before it gets there. Establish that the behavior is unintended, from a test, a document, a contract, or the person, before the word "bug" goes in.
- **Unsupported claims:** drop them, or keep them labeled "unverified". Never smooth one into a confident sentence.

When the item or request says one thing and the code says another, do not pick silently. Give the person the possible readings, say which you favor and why, and ask. Claims about how the team works (who approves, what the release rhythm is) cannot be read from code, so confirm those with the person.

On a rework, repeat this for every claim already in the item before keeping it. Open each linked item and check that it still covers the work this item hands to it. A link to an item whose scope has changed leaves a gap nobody owns. When the work has outgrown or changed its kind, propose a split or a kind change. A longer rewrite of the wrong shape does not help.

Keep two lists as you go: verified, with locations, and not verified, with the reason. Both appear in the preview.

### 4. Ask for missing facts

Each kind has a short list of facts a good draft needs. It is in [references/item-kinds.md](references/item-kinds.md). Compare it with what the person said and what steps 2 and 3 found, and ask only for the remainder.

- Ask for the fewest facts that unblock a good draft, in one round, four questions at most.
- Never ask again for something the person already gave, even in other words.
- For edge cases, propose the likely ones as choices ("empty list, duplicate entry, no permission: which matter here?"). People recognize edge cases more easily than they recall them.
- Use the harness's question tool. Without one, ask in plain text as a short numbered list. `AGENTS.md` covers how to shape a question to the developer.

### 5. Review the approach

Review the approach before drafting. The review covers three points: a different route already in the code, criteria and gaps, and product fit. The table in [references/approach-review.md](references/approach-review.md) sets which points run for each situation. That file also holds the method, the caps, and the rules for skipping.

For a trivial fix, a configuration change, or a version bump, skip the review and tell the person so in one line.

### 6. Settle open points

Give the person a short summary of what steps 2 to 5 found, five lines or fewer. Then ask one question for each point they need to decide before you draft. Ask at most four in a round, and carry any others to a second round. `AGENTS.md` covers how to shape a question. Those points are:

- the kind, if it changed,
- an alternative, if one surfaced,
- scope edges,
- a split.

When a decision is not theirs to make, do not press them for it. Record it in the item as an open question with the owner's name or role.

### 7. Draft

Draft only now. Templates and criteria rules for each kind are in [references/item-kinds.md](references/item-kinds.md).

- **Need and reason first.** The description says what is needed and why. How to build it goes in a developer notes section. How to test it goes in a tester notes section. Use the tracker's dedicated fields for those notes where it has them. Implementation choices stay out of the need and the criteria, so the team remains free to negotiate the solution.
- **Summary.** One plain statement a non-developer can read, 80 characters or fewer. Lead with what the user will see change, or with the outcome. Leave the mechanism to the description. Write "Students can resume a quiz after a timeout", not "Persist quiz session state in Redis".
- **Story form for stories only.** A story names a role, a capability, and a benefit. Do not bend a bug, a spike, or infrastructure work into that sentence.
- **Acceptance criteria.** A short numbered list of outcomes that someone can check, each stating what the system does. At least one must make the promised benefit observable by a person.
- **Split when the signals appear.** The signals and the vertical slicing rule are in the kinds reference. Propose the split to the person. Do not create several items on your own.
- **Decisions.** Limit 6 applies to everything you write here, including developer notes.

### 8. Reread and clean up

Reread the draft as someone who was not in this conversation and does not know the codebase.

- Every sentence must tell that reader something new that changes what they do. Cut restated context, hedges, and anything the summary already said.
- The core is summary, need, and acceptance criteria. Add any other section (background, out of scope, dependencies, open questions) only when it passes the same test.
- Keep an open question only when a search, a look at the code, or a scope call that is yours to make cannot answer it. Answer the rest now.
- Check that nothing points at unreachable material (limit 8) and no criterion is universal (limit 9).

Then run `humanize` over each section of the draft. Run it again on any wording that changes later, including edits made during the preview.

### 9. Preview until approved

Show the person everything the write will produce, in this shape:

```text
Action:           create | update PROJ-123 | comment on PROJ-123
Kind:             story | task | bug | spike, and the tracker's type name
Destination:      project or repository
Summary:          one line
Description:      full text, rendered as the tracker will show it
Developer notes:  full text, or "none"
Tester notes:     full text, or "none"
Parent:           none, or the key the person confirmed
Labels:           list, or "none"
Links:            one line each: this item, link type, direction, target key and title
Left unset:       status, assignee, sprint, milestone, release, estimate
Verified:         claims checked, with code locations and revision
Not verified:     claims kept as unverified, and why
```

Write each link as a sentence that makes the direction plain, such as "this item is blocked by PROJ-123 (Export fails for large courses)". Take link type names from the tracker instance. Do not assume a type exists.

Ask the person to approve, correct, or add. Apply each change, rerun `humanize` on the changed wording, and show the preview again. Stay in this loop for as long as they keep adjusting. Only an explicit approval of the current preview ends it. A reply such as "looks good, but change the title" is a correction, not an approval.

For a comment that will mention someone in a way that notifies them, resolve the account first, as the tracker file describes. When the lookup returns several matches or none, ask the person or write the plain name without the mention. Tell the person that comments post from the connected account, so the comment will carry that account's name.

When no tool in this session can write to the tracker, stop here. Give the person the approved text, laid out so they can paste each part into the tracker themselves.

### 10. Write

Write exactly what was approved, and nothing the preview did not show.

1. Create or update the item, or post the comment.
2. After the item exists, create each link the person approved in the preview. A link needs both ends to exist, and a link the person never saw is a change they did not approve.
3. Leave every field in "Left unset" alone.

When a write fails partway, stop and report what exists and what does not. Do not retry with altered content.

### 11. Read back and report

Fetch the item from the tracker and compare it with the approved preview. Check every section, each field, the parent, the labels, and each link, including which way each link points. Trackers reformat text and store link direction in ways that are easy to reverse.

Report to the person:

- The item key and URL.
- Whether everything rendered as approved, and any difference with what you did about it.
- What you verified in code and what you did not.

## Reference files

- [references/item-kinds.md](references/item-kinds.md): facts to gather, templates, criteria rules, readiness check, and splitting, for each kind.
- [references/approach-review.md](references/approach-review.md): the three review points, caps, and skip rules.
- The tracker file linked under "Workflow": search, create, update, comment, mention, parent, and link mechanics.
