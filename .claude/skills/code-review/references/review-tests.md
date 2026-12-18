# Focused review: tests

**Owns:** one question. If the changed behavior broke tomorrow, would these tests fail?

**Leaves to others:** whether the production code is correct (correctness), test file layout (architecture), wording of test names (documentation and naming).

## How to read

1. List the behaviors the change adds or alters, in terms a user or a calling module would recognize.
2. For each behavior, find the test that would fail if it regressed. Search the whole test tree at the head commit before you say none exists, and record the terms you searched.
3. Read each changed test and ask what would have to be true for it to fail.

## Checklist

### Missing coverage of risky paths

- The failure path of a new operation: the error, the timeout, the rejected input.
- The boundary the change introduces: the empty case, the limit, the permission edge.
- A fixed bug with no test that reproduces it.
- A branch added to shared code and exercised only through one caller.

Ask for coverage where a break would do the most damage. Do not ask for tests of code the change only removes.

### Assertions that cannot fail

- A test with no assertion, or one that asserts only that no error was raised.
- An assertion on a value the test itself supplied through a mock.
- An assertion inside a callback or loop that may never run.
- A snapshot so large that nobody reads its diff.
- An expected value computed by the same logic as the code under test.

### Tests tied to implementation detail

A test tied to internals fails when the code is refactored without a behavior change, and can keep passing when the behavior breaks. Look for:

- Assertions on private state, internal method names, or call order between collaborators that the outside cannot observe.
- Mocks of the module under test, or of so much around it that only the wiring is tested.
- Elements found by test identifiers or structure where a user would find them by role, label, or text.

### Time and shared state

- A real clock, a real timer, or a sleep. The test should control time.
- Dependence on the machine's zone or locale.
- Data left behind by one test and read by another. Order-dependent tests.
- Shared fixtures, global singletons, or module state that tests mutate.
- Random input with no fixed seed.
- A real network or an external service.

## Evidence

- "Untested" rests on a search of the whole test tree. State the search.
- When you claim a test cannot fail, say which change to the production code would leave it green.
- Run nothing on the author's branch. If you need to prove a test is hollow, break the production code in the detached copy and run that test there. A read-only sub-agent marks the candidate unverified and leaves this to the main session.
