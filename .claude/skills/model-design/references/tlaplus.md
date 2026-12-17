# TLA+ with TLC

TLA+ is a specification language. The `tla2tools.jar` file contains the SANY parser, the PlusCal translator, and the TLC model checker. TLC checks invariants, step rules, deadlocks, and liveness properties under fairness.

## Install

TLC needs a JDK, version 11 or later. Download `tla2tools.jar` from a release at <https://github.com/tlaplus/tlaplus/releases>. Record its version and its SHA-256 checksum.

For editing, the VS Code extension `tlaplus.vscode-ide` parses the model and runs TLC. For a formatter with a check mode, install tlafmt with `cargo install tlafmt`.

## Layout

- Write the agreed rules in the comment above the module. Give each constant an `ASSUME`.
- Keep the type invariant to the possible values only. Put each rule in its own definition.
- Keep the number of state variables small. Keep pure operators apart from actions.
- Keep separate configuration files: `specs/Order.cfg` for invariants and step rules, `specs/OrderLive.cfg` for liveness properties, and one `specs/OrderObs<Name>.cfg` for each observation.

## Check

Parse and check the module. SANY exits with 0 when the module passes, 2 on a parse error, and 4 on a semantic error:

```text
java -cp tla2tools.jar tla2sany.SANY -error-codes specs/Order.tla
```

Check the format without rewriting the file:

```text
tlafmt --check specs/Order.tla
```

When the model uses PlusCal, translate it without touching the configuration:

```text
java -cp tla2tools.jar pcal.trans -nocfg specs/Order.tla
```

The translator rewrites the `.tla` file.

## Model check

`specs/Order.cfg` holds the invariants and step rules. Write a step rule as a property, such as "a terminal status never changes": `[][\A o \in Orders : status[o] \in Terminal => status'[o] = status[o]]_status`.

```text
INIT Init
NEXT Next
CONSTANTS Workers = {w1, w2}
INVARIANTS TypeOK NoDoubleCharge
PROPERTIES TerminalStaysTerminal
```

`specs/OrderLive.cfg` holds the liveness properties. It names `Spec`, which the model defines with fairness, such as `Spec == Init /\ [][Next]_vars /\ WF_vars(Process)`:

```text
SPECIFICATION Spec
CONSTANTS Workers = {w1, w2}
PROPERTIES EveryMessageHandled
```

Without fairness, a run can stop at any point, so "eventually" never has to happen. For an action that stays enabled until it runs, add weak fairness with `WF_vars(Action)`. For an action that is enabled again and again, add strong fairness with `SF_vars(Action)`.

Run TLC with each configuration:

```text
java -cp tla2tools.jar tlc2.TLC -config specs/Order.cfg specs/Order.tla
```

TLC tries every reachable state, so keep the constants small.

A model whose runs finish, such as a saga that ends completed or compensated, has no step left to take at the end. TLC reports that as a deadlock. Add a `Done` action that leaves every variable unchanged once all work is finished, and add it to `Next`. Then exit code 11 means a real deadlock.

Exit codes:

- 0: every check passes.
- 11: a deadlock.
- 12: an invariant breaks.
- 13: a liveness property breaks.
- 150 or 151: a parse error in the model or the configuration.

Read TLC's message to see which rule broke, including a step rule written as a property.

## Observations

TLC has no observation declaration. To check that the model can reach a state, write the state's negation as an invariant, such as `NoRefund == \A o \in Orders : status[o] # "refunded"`. Give each such invariant its own configuration, because TLC stops at the first broken invariant. Run TLC once for each. Exit code 12 means the state is reachable, and the counterexample shows how. Exit code 0 means the state is unreachable, so fix the model.

## CI

On each pull request that changes `specs/`, the CI job runs these checks:

- Set up a JDK and download the pinned `tla2tools.jar`. Check its checksum.
- With PlusCal, run the translator with `-nocfg`, then `git diff --exit-code`, so a stale translation fails the job.
- Install tlafmt, then run SANY and `tlafmt --check`.
- Run TLC with `specs/Order.cfg`, and expect exit code 0.
- Run TLC with each observation configuration, and expect exit code 12.
- Run TLC with the liveness configuration when that run finishes in a few minutes.

Pin each GitHub Action, such as `actions/setup-java`, by its full commit SHA.
