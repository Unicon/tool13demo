# Tooling recommendations

An agent can show that a change is correct only when a command says so. Each tool here turns one kind of mistake into a failing command, so people and agents on tool13demo share the same evidence. The recommendations are defaults. A tool that already serves the team stays.

## What each check is for

- A formatter rewrites the code in one layout. Reviewers then see only the lines whose meaning changed.
- A linter and a type checker find mistakes before any test runs, such as an unused variable or a value of the wrong type.
- Tests show that the code does what it should. Coverage shows which lines no test runs.
- Mutation testing makes small changes to the code, such as `<` to `<=`, and checks that some test fails. Coverage cannot tell you that.
- A custom rule catches one mistake that recurs, by its shape in the code. Its tests show that the rule reports that mistake and nothing else.
- A pre-commit hook runs the fast checks before each commit.

CI runs every check again on a clean machine, and only its result decides a merge. A developer can skip a hook, and a laptop can have other tool versions.

## Tools for each stack

### Java

| Layer | Tool | Reason |
| --- | --- | --- |
| Formatter | Spotless | One build plugin checks the format and repairs it. |
| Linters | Error Prone | Reports bug patterns during compilation, with gradle-errorprone-plugin on Gradle. |
| Null analysis | NullAway | Runs inside Error Prone and reads the JSpecify `@NullMarked` packages. |
| Test runner | JUnit Jupiter | Build tools and IDEs launch it through the JUnit Platform. Its license, EPL-2.0, is Category B. `license-exceptions.rego` approves it as a test-only tool. |
| Integration tests | Testcontainers | Creates throwaway database instances in Docker for the tests. |
| End-to-end tests | Testcontainers | Starts the built image of the whole service and calls it over HTTP. |
| Coverage | JaCoCo | Its check rules fail the build below a set ratio. Its license, EPL-2.0, is Category B. `license-exceptions.rego` approves it as a test-only tool. |
| Mutation testing | PIT | Seeds faults and lists the ones that no test catches. |
| Property testing | jetCheck | Generates inputs and shrinks a failure to a minimal case. Do not use jqwik, because its documentation forbids use by AI coding agents. |
| API schema tests | Schemathesis | When the service publishes an OpenAPI schema, generates requests from it and reports server errors. |
| Contract tests | Pact | When another team deploys a service that this one calls or serves, checks the contract between them. |
| Fuzz tests | Jazzer | Runs saved crash inputs with the unit tests, and fuzzes parsers and decoders on request. |

## For every stack

| Layer | Tool | Reason |
| --- | --- | --- |
| Hooks | Lefthook | Can run the commands of a hook concurrently. |
| Secret scanning | Betterleaks | A configurable scanner that finds leaked secrets. |
| Markdown | markdownlint-cli2 | Lints and fixes Markdown files. |
| Spelling | typos | Finds misspellings with few false positives. |
| Prose linting | Vale | Checks docs against style rules, as a linter checks code. |
| License check | Trivy | Runs the license commands in the `Commands` table of `AGENTS.md`, with the policy in `trivy.yaml`. |
| Vulnerability scan | Trivy | Scans the dependency lock files for known vulnerabilities. The scan fails on any HIGH or CRITICAL vulnerability that has a fix. |
| Custom rules | ast-grep | A mistake that recurs and that a code pattern can catch becomes a rule. Tests prove that each rule fires on bad code and stays quiet on good code. ast-grep matches the syntax tree. It covers each programming language in this packet. |
| Design system | `@google/design.md` | Lints `DESIGN.md` against its format: broken references, a missing `primary` color, the section order, and component text contrast. |
| Page accessibility | axe-core | The `@axe-core/playwright` package runs it in Playwright on the pages a back end renders. `docs/agents/testing.md` sets the WCAG tags. |
| Security updates | Dependabot alerts and security updates | Open pull requests only for vulnerable dependencies. Turn both on in the repository settings. Dependabot alerts and security updates are free on private repositories. Neither needs a `dependabot.yml` file. |
| Version updates | Dependabot version updates | Optional. Dependabot opens a pull request for every new version, set in `.github/dependabot.yml`. Keep version updates off by default, because they add noise. Renovate is not recommended: its open-source license, AGPL-3.0, is Category X. A team may use it under a paid commercial license. |
| Workflow linting | actionlint | Checks each workflow's syntax and expressions. Run `actionlint -shellcheck=`: the empty flag turns off the ShellCheck integration, because ShellCheck is GPL-3.0. |
| Workflow security | zizmor | Audits workflows for unpinned actions, broad permissions, and template injection. Run `zizmor .`. |
| Design models | Quint, TLA+ | Check a design's rules before it is built, when the `model-design` skill applies. |

The full check is every row in the `Commands` table of `AGENTS.md` except the tests-only rows and the format rows. The custom rules row is not a tests-only row, so it counts. CI runs it on every pull request. The format rows rewrite files, so the full check checks the format instead.
Any finding or error from the license check, the vulnerability scan, actionlint, or zizmor fails the full check.
A finding from an ast-grep rule at severity `error` fails it too, as the custom rules notes say.

### License check notes

- License check result: the check fails on Category X and on a license Trivy cannot name. It also fails on the other copyleft licenses in Trivy's restricted list. The check reports Category B without failing, because common framework dependencies use Category B licenses.
- Category B approval: the check does not enforce it. The agent asks the developer before adding a Category B dependency. The agent then adds a rule to `license-exceptions.rego` that names the package and the license.
- Accessibility tools: axe-core and its `@axe-core` wrappers use MPL-2.0, which is Category B. `license-exceptions.rego` approves them as test-only tools.
- Java license check: Trivy reads Java licenses from the `.pom` files in the local Maven or Gradle cache, so build first.
- ast-grep and `ast-grep/action`: both use MIT, which is Category A.
- `@google/design.md`: its license, Apache-2.0, is Category A.
- Trivy pinning: pin Trivy and its actions by full commit SHA. An attacker can force-push a version tag to point at a malicious release. Trivy's advisory records such an attack: <https://github.com/aquasecurity/trivy/security/advisories/GHSA-69fq-xp46-6x23>.

### Vulnerability scan notes

- Inputs: Trivy reads the project's lock files and their transitive dependencies, so this scan needs no install. `--skip-dirs` keeps it out of `node_modules` and `.venv`, whose packages ship their own lock files. Trivy skips npm development dependencies by default.
- Empty scan: with no lock file it can read, Trivy finds no packages and passes. Check once that the scan finds them: run it with `--format json` and confirm that `Results` is not empty.
- Java: for `pom.xml`, Trivy resolves dependencies from the local Maven cache and the remote repositories. The scan needs network access.
- Unfixed vulnerabilities: `--ignore-unfixed` keeps a vulnerability with no fix from failing the scan. Add a scheduled CI job that runs the same command without that flag, without `--exit-code`, and with `--ignorefile /dev/null`. It reports every vulnerability, accepted ones included, and fails nothing.
- Database: Trivy downloads its vulnerability database into `.cache/trivy`, the folder `--cache-dir` names. Keep that folder between CI runs, so runs stay fast and avoid rate limits, and add it to `.gitignore`.
- Accepting a vulnerability: add its ID and an expiry date to `.trivyignore`, as in `CVE-2026-12345 exp:2027-03-01`. Write a comment above that line that says why. When the date passes, the vulnerability fails the scan again.

### Custom rules notes

- Setup: `sgconfig.yml` at the repository root names the rule directories in `ruleDirs` and the test directory in `testConfigs`. `ast-grep scan` runs the rules, and `ast-grep test` runs their tests.
- Severity: give each rule that should fail the check the severity `error`. `ast-grep scan` exits with a non-zero code when an `error` rule fires.
- Tests: each rule has a test file with `valid` and `invalid` cases. `ast-grep test` reports a valid case that fires as noisy, and an invalid case that does not fire as missing.
- New rule on existing code: before you commit a rule, run `ast-grep scan` and show the developer each finding. With the developer's approval, fix the findings in the same change. Otherwise start the rule at severity `warning`, and track the fix in a work item. Raise the rule to `error` when the fix lands. Never commit an `error` rule that fails the full check.
- Suppression: the comment `ast-grep-ignore: <rule-id>` suppresses one rule. The suppression rule in `AGENTS.md` under "Prove it" applies to this comment.
- Install: ast-grep is one tool for the whole repository, installed once at the root.
- Binary route: install ast-grep with Homebrew, mise, or a pinned release binary. In GitHub Actions, the `ast-grep/action` action runs `ast-grep scan`. Pin it by full commit SHA, like every other action, and set its `version` input, which defaults to the latest release. The action runs no rule tests, so a second step runs `ast-grep test` with the pinned release binary.
- Full check: once `sgconfig.yml` exists, add a row to the `Commands` table in `AGENTS.md` that runs `ast-grep scan && ast-grep test` from the repository root.
- Proposals: the `skill-improver` skill can propose a rule from the developer's corrections. The developer approves each file it adds.
- Setup and rules guide: <https://ast-grep.github.io/guide/project/project-config.html>.
- Rule tests guide: <https://ast-grep.github.io/guide/test-rule.html>.
- Supported languages: <https://ast-grep.github.io/reference/languages.html>.

### Design system notes

- Version: the Commands row pins `@google/design.md` to 0.4.0. Its format is at version alpha, so a new release may change the rules.
- Install: none. The row runs `npx --yes @google/design.md@0.4.0`, so npx fetches only that pinned package. It needs Node 18 or later and network access, on every stack.
- npx in CI: this row is the one exception to the rule against `npx` in CI, because the pinned version keeps npx from fetching anything else.
- Result: `lint` exits with a non-zero code on an error, so an error fails the full check. A warning, such as low contrast, prints without failing. Fix it or ask the developer.
- Format guide: <https://github.com/google-labs-code/design.md>.

### CI

- CI: a GitHub Actions workflow runs the full check on every pull request. The ruleset rule "Require status checks to pass before merging" on `master` makes it a required check.

## Adoption order for an existing project

A new project can adopt every layer at once, because it has no old code to clean. A new project still writes a custom rule only when a mistake recurs. An existing project does better in this order:

1. Formatter. One reformatting commit keeps every later diff small.
2. Linters and type or null analysis. A baseline of today's findings lets only new ones fail.
   After the linters, add custom rules when a mistake recurs. Write no rule up front.
3. Tests in CI as a required check. Every later layer depends on a trusted test run.
4. Coverage. The measured figure becomes the floor, and new code aims for 80%.
5. Hooks, secret scanning, the license check, and the vulnerability scan. They are cheap once the checks behind them are quiet.
   Turn on Dependabot alerts and security updates in the repository settings at the same step.
   Add actionlint and zizmor for the workflows at the same step.
6. Markdown, spelling, and prose linting. Docs matter, with less urgency.
7. Property testing. Parsers, calculations, and state changes gain the most.
8. Mutation testing. It is slow and needs a fast, stable suite.
9. End-to-end, accessibility, API schema, contract, and fuzz tests, where the project needs them. Each one adds feedback that the lower layers cannot give.

The `setup-packet` skill works through this order with you, one layer at a time.
