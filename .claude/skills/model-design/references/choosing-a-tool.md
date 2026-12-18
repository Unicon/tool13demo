# Choosing a tool

This skill covers Quint and TLA+. Quint is the default. When the design fits another tool better, tell the developer and stop.

| Situation | Tool | Why |
| --- | --- | --- |
| Concurrency, retries, a multi-step workflow, or a protocol between services | Quint | A simulator, a syntax like a programming language's, and agent skills from its authors |
| A rule that something eventually happens | TLA+ with TLC | TLC checks liveness properties under fairness |
| A team that wants production logs checked against the model | P | It checks logs against the model after release. It has no formatter or linter |
| One component with a simple reference model | Stateful property tests in the project's own test tool | No new language, and the tests run with the suite |
| A user interface or workflow state machine that the code runs | XState | The machine is the code. It does not check rules |
