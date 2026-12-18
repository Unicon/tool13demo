# tool13demo

LTI 1.3 Demo suite

Your harness loads this file on every task, so it holds only the rules that apply to all work in this repository. The method for one kind of task belongs in a skill. A `TODO(setup)` marker is a blank the team has not filled yet, and `docs/agents/setup-checklist.md` lists them all. Treat a blank as unknown and ask. Do not guess what it should say.

Several harnesses read this file. Where a rule names a tool that yours lacks, use the closest one it has. If it has no question tool, ask in plain text and end your turn.

## Commands

TODO(setup): confirm each command against the build files.

The full check is what CI runs on every pull request. It is every row in this table except the tests-only rows and the format rows. Run all of it before you report a task as done. A trivial task runs only the full-check row of the stack it changed.

The format rows rewrite files, so the full check checks the format instead. Run a format row to fix a format error that the full check reports.

| Task | Command |
| --- | --- |
| Java full check | `./mvnw spotless:check verify` |
| Java tests only | `./mvnw test` |
| Java format, which rewrites files | `./mvnw spotless:apply` |
| License check, after install and build | `trivy fs --scanners license --exit-code 1 --severity UNKNOWN,HIGH,CRITICAL .` |
| Vulnerability scan of the dependencies | `trivy fs --scanners vuln --ignore-unfixed --exit-code 1 --severity HIGH,CRITICAL --skip-dirs node_modules --skip-dirs .venv --cache-dir .cache/trivy .` |
| Design system lint | `npx --yes @google/design.md@0.4.0 lint DESIGN.md` |
| Workflow lint | `actionlint -shellcheck=` |
| Workflow security audit | `zizmor .` |

Tool recommendations and the order to adopt them are in `docs/agents/tooling.md`.

## Answer or act

- Decide first whether the developer asked something or told you to change something. When they asked, reply and change nothing. Edit no file, and run no command that alters state, such as an install, a migration, a commit, or a write to a service. Read-only commands are fine.
- Only a plain instruction to change something permits a change. A bug report, "yes, that looks wrong", and "maybe we could..." do not. Say what you found and what you would do, then wait.
- If you cannot tell which it is, handle the turn as a question. A reply is cheap to follow up, and an unwanted edit is not.
- Voice a concern once, with your reason. When the developer sets it aside, let it go. Return to it only if it later stops other work.

## Ask before you build

- On a task that is not trivial, do both of these before the first line of code:
  - List your assumptions.
  - Put each open point to the developer through your harness's question tool.
- In Claude Code the question tool is `AskUserQuestion`.
- Continue when the tool returns.
- If no point is open, say so in one sentence and continue.
- Ask about decisions that belong to the developer: scope, policy, business rules, permissions, data shapes, migrations, and anything that reaches widely. Do not ask what the code or a convention in force already answers. Read it and follow it.
- Three things need a question every time, however simple they look:
  - The work item this task belongs to.
  - Any edit to a prompt written for a language model. Small wording changes shift model behavior in ways the tests here do not catch.
  - Any change that writes in more than one top-level area. An area is a directory at the repository root or a package that builds on its own.
- If the written task already decides one of these three, take that as the developer's answer and do not ask again. When no one can reply, continue on the points the task decides, and note the task's wording as the answer on each. Halt only for a point the task does not decide.
- A missing work item is never a reason to halt when no one can reply. Take the key that the task gives, or a work item key found in the message of a commit you brought onto the branch. A pull request number in that message, such as `(#412)`, is not a key. If neither gives one, use `NOTICKET`. Name the key you picked among the assumptions in your report.
- Work with no work item is an exception. Never fall into it silently. When the developer chooses it, or when the rule above leads you to it, use the key `NOTICKET`. Write the reason in the commit body and the pull request description.
- When a task has no work item and someone can reply, search the tracker for one first. If no open work item covers the task, offer to draft one with the `write-ticket` skill before you offer `NOTICKET`.

### How to word a question

The developer may read the question and nothing else, so it must stand alone.

- Open with what brought the question up and what you will do if no choice is made.
- Give two to four real options. Each one says what follows from picking it.
- Always add one more option, "Explain first".
- When the developer picks "Explain first", write at most 200 words. Cover the situation, each option, what does not change whichever is picked, and the option you prefer with your reason. Then ask the identical question again, with the same wording and the same options.
- A skill may call for a neutral question, where the question itself carries no lean. Then name no preferred option, in the question or after "Explain first".

```text
The import job retries a failed row forever, and PROJ-123 does not say when to stop.
With no answer I leave the retry behavior as it is.
1. Stop after 3 attempts. Failed rows go to the error table and the job finishes.
2. Keep unlimited retries. Nothing changes, and one bad row can still block the job.
3. Explain first. I describe the situation and both options, then ask again.
```

## Task order

A task that is not trivial runs in four stages, in this order:

1. **Survey.** Open the files the task touches, with their callers and tests, before you edit anything.
2. **Agree.** Settle the open points as described above. Then show your plan and wait for approval.
3. **Spike.** Build the narrowest path that works from end to end.
4. **Stabilize.** Give that slice precise types and tests, and pass the full check. Only then add more.

- A task that is not trivial gets a plan before any code, at least the short form: Goal, Change, Check.
- A task is trivial when it holds no branching logic, no business rule, and no decision that belongs to the developer. It must also stay in one top-level area, however many lines it changes. Start your reply with "Trivial:" and the reason. Then make the fix and run the full-check row in Commands for the stack you changed.
- A change that spans top-level areas is never trivial.
- Before work starts, enter the steps of the task in your harness's task list. If your harness has none, write them in the plan file, or in the conversation when the task has no plan file. Word each step as an outcome ("login rejects expired tokens"), not an activity ("work on login"). Keep exactly one step in progress. Close a step only after it is done and you have verified it.

## Prove it

- Before you report a task as done, run the full check from Commands, the same one CI runs. A single test file or a lint of one directory does not count. A trivial task is the one exception: it runs only the full-check row of the stack it changed.
- Fix each failure that your own change caused. Ask when the only ways to satisfy a rule are a redesign or a suppression. When you ask, quote the rule, show the code, and offer two or three options. Run the check again after each round. Stop when it is clean, or report exactly what still fails.
- Report what you verified and how. A run that your own setup emptied is not verification. Examples: a filter that matched no tests, a mock that replaced the code under test, a check that ran against the wrong directory.
- Never quiet a check to get a pass. That includes skipped tests, ignore comments, disabled rules, and lowered thresholds. A suppression needs the developer's explicit approval and a work item that tracks its removal. Limit it to one rule on one line where that works.
- A baseline that the `setup-packet` skill records is the one exception to the rule above. One work item tracks clearing the whole baseline.
- If you remove an existing test or a safety check, state the reason in your report. Reviewers read a silent deletion as an accident.
- For a defect, reproduce it first, then fix it, and add the test that fails without the fix.
- When a command prints more than about 50 lines, write the output to a file under `.agent-scratch/` once and search that file. Do not run the command again to see another part.
- Put a number in prose only when a tool gave it to you in this session. When the number changes, update every place that states it.

## Keep the change small

- Build what was requested and nothing more: no extra feature, no abstraction for a future need, no new option or flag.
- Make the smallest change that is correct. Follow the style the file already has, even where you would write it differently. Stay inside the area the task touches.
- Remove what your own change leaves unused. Mention dead code that was there before you, and leave it in place.
- Ask these questions in sequence before you add code, and halt at the first one whose answer decides it:
  1. Is the code needed at all?
  2. Does this repository already have it?
  3. Does the standard library have it?
  4. Does the platform have it? Here that means Spring, Jakarta Bean Validation, and JPA.
  5. Does a dependency that is already installed have it?
  6. Would one line do the job?
- Two blocks are duplicates only when they hold the same decision and must change together. Blocks that only look alike are not. Write code inline the first and second time. At the third use, stop and let the developer pick: extract it, keep the copies, or reuse one that exists. Extract only when the common idea has an obvious name.
- Never merge two cases by adding a mode flag. Never share code across separate modules or services only to cut repetition, because the coupling costs more than the copy.
- Size a cleanup you notice before you act on it:
  - Obvious, ten lines or fewer, and no change in behavior, inside a function you already edit: do it and say so in your report.
  - It needs a design choice: raise it once.
  - Large, meaning more than one file or about 50 lines: propose it as separate work.

## Code conventions

### Names

- Spell names with whole words. The allowed short forms are `id`, `url`, `api`, `db`, `config`, `env`, `max`, `min`, and a loop index `i`.
- A boolean reads as a yes-or-no question: `is_active`, `has_access`, `can_retry`.
- A collection takes a plural name. A function name starts with a verb.
- Return the language's own empty value for an empty result, never a null stand-in.
- Java: return `List.of()` or `Optional.empty()`, not `null`. Name each file for its type in `PascalCase`.
- Where no line above covers a file, use the case rule its directory already follows.

### Comments and documentation

- Write a comment only for what the code cannot show. A comment holds one of these:
  - The reason for a choice.
  - A workaround, with a link to its upstream issue.
  - A constraint the reader cannot see.
- Do not describe your session ("changed this to fix the test"). Do not keep code that is commented out. Version control has it.
- When your change makes a nearby comment false, correct the comment in the same change.
- Every to-do note carries a work item key: `TODO(PROJ-123): remove after the vendor fix`.
- Document the contract of each public interface: what it accepts, what it returns, and how it fails.
- Java: write Javadoc.

### Tests

- Test the code you add. Where you leave something untested, name it in your report.
- Pass dependencies in as arguments or constructor parameters, so that a test can replace them.
- Use a fake only for code this project does not control, such as a remote service or the clock. Run the project's own code for real. Exception: the `Testing` section of a stack's conventions may call for a kind of test that swaps out a collaborator. For tests of that kind, follow that section.
- Every assertion must be able to fail. Check this: break the behavior and watch the test go red.
- Layer the tests, as `docs/agents/testing.md` sets out. Unit and property tests make up most of the suite. Unit tests touch no network, database, or real file system. Property tests check rules over generated inputs. Integration tests run against real dependencies. End-to-end tests drive the built application.

### Data and time

- Convert outside input to a typed value at the point where it enters. Outside input includes request bodies, files, environment values, and replies from other services. For the conversion, use Bean Validation on request records and sealed types. Code past the point of entry trusts the type and does not check again.
- Pick the tightest type that fits: an enumeration over a string, a non-empty collection over a nullable one.
- Make an invalid state impossible to write. Model a value with several shapes as a tagged union or a sealed type. Each shape holds only its own fields, with no flags that can contradict each other.
- Give a value with a lifecycle, such as an order or a job, an explicit state machine over that union or sealed type. Name the states and the transitions each state allows. Reject any other transition. A plain enumeration is enough when the states carry no data of their own and any state may follow any other.
- Store a time as an instant in UTC. Display it in a named zone such as `America/Chicago`, not a fixed offset. Use a date library for calendar arithmetic. Hand-written arithmetic breaks on daylight saving changes and month lengths.

## Security

- Do not open a file that probably holds a secret, such as `.env`, a key file, or a credentials file, without asking. Ask the developer for the one value you need. What you read enters the session transcript and can leak from there.
- Keep credentials, the contents of tokens, and personal data out of every log line.
- Never build a query, a template, or a shell command by joining in text that a user supplied. Use bound parameters, the template engine's escaping, and argument lists.
- Every route confirms who the caller is and checks that this caller may do this action. It also validates its input and limits every read and write to data the caller owns. A support, operations, or reporting route built to span tenants may read and write beyond the caller's own data. It still confirms the caller and checks the permission. It also writes an audit record of the actor and the tenants it touches, and only a narrow role may call it.
- Check the license of each new dependency, build and development tools included, against <https://www.apache.org/legal/resolved.html>. Category A needs no approval. Category B needs the developer's approval. Add a rule to `license-exceptions.rego` that records it. Refuse Category X and offer an alternative.
- On a page the server renders, keep the template engine's escaping on for user text. Protect every request that changes state with the framework's CSRF defense. Never change state on a GET request.

## Dependencies and scale

- Declare each dependency with a narrow version range. Do not use an open range or `latest`.
- A route that returns a list paginates unless the developer decides otherwise.
- Do not read a table, a file, or a response of unknown size into memory. Stream it or take it in batches.
- Move work that can take longer than about a second off the request path and into a background job.

## Git

- Repository format: TODO(setup): this repository's own branch and commit format, or "none". Examples: the Conventional Commits subject `feat(auth): reject expired tokens`, or `PROJ-123: Reject expired tokens`. When this line states a format, it replaces the branch name and the subject of a real commit below.
- Start a branch from `master` right after you fetch it. Name the branch for the work item and the change: `PROJ-123-reject-expired-tokens`.
- A scratch commit that saves progress needs no permission. Its message is always exactly `--wip-- [skip ci]`, which tooling outside this file depends on.
- Keep `.agent-scratch/` out of every commit. Before you stage anything, confirm with `git check-ignore` that the directory is excluded. If it is not, tell the developer and add each file by its path.
- Ask before the first real commit of a session. Later real commits in that session need no new permission. The first push follows the same rule.
- Ask every time before a force push, a history rewrite, a merge, a branch rename, or a branch deletion.
- Fold your own scratch commits that are not yet pushed into the real commit. That fold needs no question. If a scratch commit is already on the remote, ask before you fold it in, because that is a history rewrite. Start the subject of a real commit with the work item key: `PROJ-123 Reject expired tokens`.
- These formats govern the commits you write, even when the repository's history uses another format. When you bring another author's commit onto a branch, as in a cherry-pick or a rebase, leave its message as it is.
- Open a pull request with `gh`. Fill in the description, and make it state what the change does now, not the path you took.
- Keep plan positions such as "phase 2" or "step 3" out of the names of branches, commits, and pull requests. The plan disappears and the name stays.
- The `pull-request` skill writes real commit messages and pull request text.

## Writing and conversation

- Put the answer first. Give each sentence one idea. Use simple words, the active voice, and US spelling.
- Leave out decoration: no filler, no praise, no emphasis for effect. Choose inclusive terms, such as "allowlist" and "primary".
- Explain a name the reader may not know where it first appears.
- Describe how things are now. The history of changes belongs in version control.
- In conversation, keep three things apart and label them: what you observed, what you infer from it, and what you do not know.
- When an earlier claim of yours proves wrong, name the claim and the evidence you missed. Then state the fact as you have now checked it and what you will do next.
- Follow `DESIGN.md` for every visual output, such as UI, reports, and decks.
- Run the `humanize` skill on prose before it leaves you.

## Glossary

The product's own terms. Use them with these meanings and do not coin a synonym.

| Term | Meaning |
| --- | --- |
| TODO(setup): a term this product uses | TODO(setup): what the term means here |

## Skills

Load a skill when its trigger fits the task.

- `humanize`: prose is about to leave you, or the developer wants a draft cleaned up.
- `pull-request`: you write a real commit message, open a pull request, or edit the title or body of an open one.
- `write-ticket`: someone wants a work item filed, split, or rewritten.
- `refine-ticket`: someone asks whether a work item is ready to build.
- `code-review`: someone asks for a review of a change, or you self-review before a pull request.
- `address-review`: the developer wants to work through review comments on their own pull request.
- `merge-pr`: the developer explicitly asks you to merge a pull request they name by number. Never start it yourself.
- `setup-packet`: the developer explicitly asks to set up this packet, fill its blanks, or add the checks from `docs/agents/tooling.md`. Never start it yourself.
- `skill-improver`: the developer explicitly asks to improve these instructions or a skill. Never start it yourself.
- `model-design`: the developer agrees to model a design, or asks to. Propose modeling before you build a design with concurrency, retries or recovery, a multi-step workflow, a protocol between services, or a lifecycle with rules. Inside a spike, the stop for new complexity asks instead. When nobody can answer, build without a model and say so in your report.

## Sub-agents

- Give a sub-agent the exploration that is mostly reading. That covers a wide search, a trace of one symbol through many files, or a summary of long logs or documents. Ask it for a short summary with file paths and line numbers, because only its final message comes back to you.
- Keep these in the main session: questions to the developer, decisions, edits, commits, and the final check. Read a file yourself before you edit it on a sub-agent's word.
