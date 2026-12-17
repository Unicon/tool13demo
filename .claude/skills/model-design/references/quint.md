# Quint

Quint is a specification language with a simulator and model checkers. These commands match Quint 0.35.

## Install

```text
npm i -g @informalsystems/quint@0.35.0
```

Quint runs on Node.js 18 or later. `quint verify` also needs JDK 21 or later. `quint verify` downloads the Apalache model checker the first time it runs. For editing, the VS Code extension `informal.quint-vscode` shows errors and completes names.

## Layout

- Order a model this way for readers: types, constants, pure functions, state variables, invariants, observations, actions, `init`, and `step`.
- Keep the logic in pure functions, and keep each action thin.
- Use sum types for states, not strings.
- Write invariants as `invariant` declarations and observations as `observation` declarations.
- A Quint invariant sees one state. For a step rule, keep the previous value in a state variable, such as `prevStatus`. Then write the rule as an invariant over both values.

## Check the types

```text
quint typecheck specs/order.qnt
```

The command exits with 0 when the model type checks and with 1 on an error.

## Simulate

```text
quint run specs/order.qnt --max-samples 10000 --max-steps 40
```

- Set `--max-steps` from stage 3 of the skill: at least twice the longest failure scenario.
- With no flag, `quint run` checks every `invariant` in the main module. It counts how many runs reach each `observation`.
- `--invariant <name>` checks one invariant. `--observation <name>` stops at the first run that reaches that observation and prints the run.
- `--seed <seed>` repeats a run. `--verbosity 3` prints each step.
- Exit codes: 1 when an invariant breaks, and 1 when a named `--observation` is never reached. Without `--observation`, an unreached observation prints a warning and exits with 0. Read the counts.

The simulator samples runs and reports the shortest counterexample it found. It does not try every order of steps. It does not report a deadlock, and it does not check liveness properties.

## Model check, on request

```text
quint verify specs/order.qnt --max-steps 40
```

`quint verify` uses the Apalache model checker to check every run up to `--max-steps` steps. A pass holds only up to that bound. `quint verify` reports deadlocks. Its counterexamples are the shortest possible. Apalache checks liveness properties only in part, so use TLA+ with TLC for those.

## CI

On each pull request that changes `specs/`, run the fast checks with a fixed seed, so that a failure repeats:

```text
npm i -g @informalsystems/quint@0.35.0
quint typecheck specs/order.qnt
quint run specs/order.qnt --max-samples 1000 --max-steps 40 --seed 0x1
```

Then run `quint run` once for each observation with `--observation <name>`, so that an unreached observation fails the job. Quint has no formatter or linter.

## Report the strength

| Result | What to report |
| --- | --- |
| Counterexample | The rule breaks. Give the counterexample's steps and the seed |
| No counterexample from `quint run` | No counterexample in N runs of M steps, seed S |
| No counterexample from `quint verify` | No counterexample in any run up to M steps |

Never call a design proven. A correct model also says nothing about the code, so the tests from stage 6 tie the code to the model.

## Agent skills from the Quint project

The Quint project ships agent skills for the language and for writing a model. Ask the developer before installing them. With the GitHub CLI, version 2.90 or later:

```text
gh skill install quint-co/quint --all --pin v0.35.0
```

Their guides name a `--witnesses` flag. Use `observation` declarations in place of that flag.
