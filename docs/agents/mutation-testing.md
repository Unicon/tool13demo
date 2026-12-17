# Mutation testing

What mutation testing measures in tool13demo, which tool to use, how to read a result, and how to adopt it.

## Terms

- **Mutant.** A copy of the code with one small, deliberate fault, such as `>` turned into `>=`.
- **Killed.** At least one test fails against the mutant. The suite noticed the fault.
- **Survived.** Every test still passes. Either the suite would miss a real bug of that shape, or the fault makes no difference.
- **Score.** Killed mutants as a share of all mutants.

## What the score tells you

Coverage records that a line ran. Mutation testing checks that some test fails when the line is wrong, so it exposes tests that execute code and assert nothing.

A high score does not show that the code is right, because the tests may pin down the wrong behavior. It is also silent about a missing rule: where there is no code, there is no mutant. Follow the score over time and act when it falls. Do not aim for 100, since some survivors cannot be killed.

## Tools

For a first run, pick one module of plain logic with fast unit tests, such as a price calculation or a validator. The tool facts below match each tool's official documentation.

### Java: PIT

PIT runs from the existing build, selects its test plugin automatically, and writes an HTML report.

Add `pitest-maven`, with `pitest-junit5-plugin` as a dependency of that plugin, not of the project. Set `targetClasses` and `targetTests` to one package glob, then run:

```text
./mvnw test-compile org.pitest:pitest-maven:mutationCoverage
```

`mutationThreshold` is the pass mark.

Each mutant reruns tests, so target packages covered by plain unit tests first. Leave out controllers, configuration, and repositories, whose tests start the framework or Testcontainers.

## Blocking a pull request

Turn this on at step 3 of the adoption order below. From then on, a CI job runs mutation testing on the source files each pull request changed. The job fails when the mutation score, the share of mutants killed, falls below 70 percent. On a schedule the team sets, the same job runs over every source file.

None of the tools reads a git diff it can gate on, so the job lists the changed files itself. List them against the merge base, leave out deleted files and test files, and skip the job when the list is empty:

```text
git diff --name-only --diff-filter=d origin/master...HEAD -- <source glob>
```

- Java: turn the changed files into `targetClasses` globs. Run `./mvnw -DtargetClasses=<globs> -DmutationThreshold=70 test-compile org.pitest:pitest-maven:mutationCoverage`. PIT fails the build below the threshold.

## Reading a survivor

| Kind | How to tell | What to do |
| --- | --- | --- |
| Unchecked result | Tests execute the mutated code, yet none inspects a value it changes | Add an assertion on the output that code yields |
| Unreached branch | No test enters the branch | Add a test for the case that takes it |
| No visible effect | No input can make the mutant's output differ | Write no test. Record it in the report |

Answer a survivor with a better test, never an exclusion. Excluding code from mutation, by comment, pragma, or configuration, silences a check like an inline lint ignore. Ask the developer first.

Write each test for the behavior the line exists to deliver. A test shaped around one mutant breaks on the next refactor.

## Adoption order

Repair slow and flaky tests before anything else. A mutation run repeats the suite many times, and a flaky test produces false kills.

1. Run the tool by hand on the files a pull request changes.
2. Publish a report from CI with no pass mark, and watch the trend.
3. Set a pass mark of 70. Apply it only to code that a pull request adds or changes after you set the pass mark.

## How the agent uses it

Mutation testing belongs to stage 4, stabilize, of the task order in `AGENTS.md`. Run it after your tests pass and before the full check.

- Mutate only the files your change touched.
- Run it only when it finishes within five minutes. If it does not, stop it and say so.
- Strengthen your own tests for the survivors.
- List the survivors that remain, each with its kind, in your report.
