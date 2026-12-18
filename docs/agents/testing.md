# Testing

tool13demo layers its tests as this page describes. The `Tests` rules in `AGENTS.md` apply to every layer. The tables in `docs/agents/tooling.md` name the main tool for each layer and stack. The sections below cover the tools and practices above the unit layer, then practices that apply to every test run.

## Layers

| Layer | What it checks | When it runs |
| --- | --- | --- |
| Unit | One function or class, with fakes only for what the project does not control | On every change and in every CI run |
| Property | A rule over generated inputs, such as a parser that reads back what it writes | With the unit tests |
| Integration | The code against real dependencies, such as a database in a container | In every CI run |
| End-to-end | The built application, driven from outside the way a user or a client drives it | In every CI run, or before a release when slow |

Push each test as far down the layers as it can go. A failing unit test points to one function. A failing end-to-end test points only to a broken flow. End-to-end tests also run slower. Keep most of the suite in the unit and property layers. The integration and end-to-end layers then catch what the unit and property layers cannot: wiring, configuration, and real dependencies.

## Property and fuzz tests

- Java: jetCheck, `org.jetbrains:jetCheck`. Call `PropertyChecker.forAll(generator, property)` inside a JUnit test. jetCheck shrinks a failure to a minimal input. jetCheck prints a line that reruns that input. jetCheck has few built-in generators. Build the rest with `Generator.from`, `map`, and `flatMap`.
- Java parsers and decoders: Jazzer, `com.code-intelligence:jazzer-junit`. Each `@FuzzTest` runs its saved crash inputs with the unit tests. Set `JAZZER_FUZZ=1` to search for new crash inputs.

## Integration tests

Integration tests start real dependencies, such as a database, in containers with Testcontainers. Testcontainers needs a Docker-compatible runtime on the machine and in CI.

## End-to-end tests of a back end

- Java: build the image with Testcontainers `new ImageFromDockerfile()` and run it in a `GenericContainer`. Call the application with `HttpClient` on the port from `getMappedPort`.

## Checks between services

Run these checks with the end-to-end tests.

- API schema tests: when the service publishes an OpenAPI schema, run Schemathesis against the running service with `schemathesis run <schema URL> --wait-for-schema 30`. That command waits up to 30 seconds for the schema. Schemathesis generates requests from the schema. It reports server errors and responses that break the schema. Exit code 1 means a check failed. Exit code 2 means the schema did not load or the configuration is wrong.
- Contract tests: use Pact when another team deploys a client of this service or a service that this service calls.

## Accessibility tests

The target is WCAG 2.2 level AA. Automated tools find only part of the issues, so this section also lists the checks a person runs by hand.

axe-core runs the automated checks. Wherever a tool takes a list of axe tags, pass `wcag2a`, `wcag2aa`, `wcag21a`, `wcag21aa`, and `wcag22aa`. axe needs a tag for each level. WCAG 2.2 has six criteria at levels A and AA that WCAG 2.1 lacks. axe checks only one of the six: 2.5.8 Target Size, through its `target-size` rule. That rule is off by default.

Confirm once that a run with these tags reports results for `target-size`. If the results do not name `target-size`, add the run option `rules: { 'target-size': { enabled: true } }`. Record the outcome in a comment beside the tag list.

Each test fails on any item in the axe `violations` list. axe puts the items it could not decide in the `incomplete` list, also called "needs review". The test prints those items, and a person checks them with the manual checks below.

The lists below put the slower browser checks in a CI job beside the end-to-end tests. That job is not part of the full check, so the full check stays offline and fast.

Pages that a back end renders:

- CI job beside the end-to-end tests: Playwright runs `@axe-core/playwright` with the tags above on each route or page the change adds or alters. The job runs on Node.js against the running back end, whatever the back end's language.

A person runs these checks by hand on each new or changed screen:

- Keyboard: reach and operate every control with the keyboard alone.
- Focus: the focus indicator stays visible. No other content hides the focused element, as 2.4.11 Focus Not Obscured requires.
- Screen reader: walk through the changed flow once with a screen reader.
- Other WCAG 2.2 criteria that axe cannot check: 2.5.7 Dragging Movements, 3.2.6 Consistent Help, 3.3.7 Redundant Entry, and 3.3.8 Accessible Authentication.

## A targeted test run

When you run one test file or a few, ask the runner for one worker. The runners below run test files in parallel by default, or when the project configures it. A parallel run takes CPU cores that other work on the machine shares.

- Playwright: pass `--workers=1`.

When you start several sub-agents that may each run tests, make them take turns. Choose one lock file in `.agent-scratch/`, and name it in each sub-agent's task. Each sub-agent takes that lock before a test run. It waits while another run holds the lock.

## Measuring performance

These rules apply when the task runs a benchmark, a load test, or a timing run.

A benchmark repeats each measurement several times. Background load from other programs slows every repetition by a similar amount. A check of the spread between repetitions therefore does not show that load.

Before you measure, check that the machine is quiet. Read the load average and the CPU use of running containers. If either reading shows work that is not yours, the machine is not quiet. Wait until it is quiet. Tell the developer what you are waiting for. Ask the developer before you stop a process or container that no session says is its own. Record the load average with each result that you report.

Other agent sessions are separate sessions on the same machine, not sub-agents that you start. Ask the developer whether other agent sessions share the machine. Message each one, or ask the developer to pass the message on. Tell each one your measurement window: what you measure and for how long. Ask them to pause test suites, type checks, builds, container starts, and installs. Your own sub-agents pause the same work. Start when the sessions have answered and the machine is quiet. If a session does not answer, wait. Tell the developer. Tell the sessions when the window ends.

When another session holds a measurement window, pause your own test suites, type checks, builds, container starts, and installs. To run one of them during the window, ask that session for a slot in the window. Say what you would run and for how long. Run only on the terms that session agrees to.

## Mutation testing

`docs/agents/mutation-testing.md` sets out how a pull request runs mutation testing on the files it changed, and the mutation score it must reach.
