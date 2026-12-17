---
name: model-design
description: Models a design before anyone builds it, and checks the design's rules against the model. Load it after the developer agrees to model a design, or asks to. It fits a design with concurrency, retries or recovery, a multi-step workflow, a protocol between services, or a lifecycle with rules. It writes a small model in specs/. The model uses Quint by default, or TLA+ when a rule must say that something eventually happens. Each counterexample leads to a design change and a test, or to a rule the developer corrects.
metadata:
  copyright: Copyright (c) 2026 Unicon, Inc. All rights reserved.
---

# Model a design before building it

Bugs in concurrent and multi-step designs hide between the steps. Examples are two callers at once, a crash after the first write, and a retry that runs twice. A model checker runs the design's steps in many orders and prints the exact steps that break a rule. Model the design first. Fix the design for each counterexample. Then build the code to match the model.

Terms in this skill:

- Model: the file in `specs/` that describes the design, in Quint or TLA+.
- Rule: an invariant, a step rule, or a liveness property that the developer agreed to.
- Invariant: a rule that must hold in every state, such as "the balance never goes below zero".
- Step rule: a rule about one step, such as "a terminal status never changes".
- Liveness property: something that must happen eventually, such as "every message is processed or dead-lettered".
- Fairness: the assumption that a step that can run keeps getting a chance to run. A liveness property needs it.
- Observation: a state or step the design must be able to reach. An observation catches a model that passes because nothing happens.
- Counterexample: a run of the model that breaks a rule, as a list of steps.

## Hard limits

- Write the model before more code lands. During a spike, model the design, not the spike code. The spike code changes to match the model only through the plan, after the developer approves it again.
- Never change a rule to make broken code pass. Change a rule only when the developer agrees that it was wrong. Record the change in the report.
- Report every result with its strength. A counterexample is conclusive. No counterexample means only that the checked runs found none.
- Ask before installing a tool. Run `quint verify` only when the developer asks.

## Workflow

Do the seven stages in order. Show the developer the result of stages 2, 4, and 6 before you go on.

### 1. Confirm the fit and choose the tool

Confirm that the design has at least one of these traits:

- Concurrency.
- Retries or recovery.
- A multi-step workflow.
- A protocol between services.
- A lifecycle with rules.

Money, caches, access control, and scheduled jobs fit when they also have one of these traits. If the design has none, tell the developer that tests cover it, and stop.

Ask the developer whether any rule must say that something eventually happens. If one must, use TLA+ with TLC, which checks liveness properties under fairness. Otherwise use Quint. If stage 2 later finds a liveness property, switch to TLA+. When the design fits another tool better, as `references/choosing-a-tool.md` describes, tell the developer and stop: this skill covers Quint and TLA+.

Check that the tool runs, as `references/quint.md` or `references/tlaplus.md` describes. Offer to install it if it does not.

### 2. State the rules

Open `references/invariants.md` and find the kinds of design that match. From its entries, draft four lists in plain words: invariants, step rules, liveness properties, and observations. Start the invariants with a type invariant, which limits each variable to its possible values. Write one observation for each step of the design and one for each failure the design must survive.

Show the four lists to the developer and get agreement. The model checks only what these lists hold, so a missing rule or observation is a missing check.

### 3. Write the model

Write `specs/<design>.qnt` or `specs/<design>.tla`. The `specs/` folder is a top-level area of its own. When the task also writes code in another area, `AGENTS.md` requires a question first, so ask before you create the model. Keep the model small:

- State: one variable for each piece of state. Group one actor's state in a record. Use a map from actor to state for several actors.
- Steps: one guarded action for each step of the design. The guard says when the step may happen.
- Failures: write each failure the design must survive as its own action, such as a crash between two writes or a duplicate delivery.
- Size: two or three actors and small value ranges. Model time as a step counter, not as clocks.
- Run length: with Quint, count the steps of the longest failure scenario in the design, then set `--max-steps` to at least twice that count. One DynamoDB bug that AWS reported needed 35 steps. TLC has no step limit, because it explores every reachable state, so keep the constants small.
- Rules: write each rule and each observation from stage 2 into the model.

Run the tool's type or parse check and fix every error. Then start one short run. A model can pass the check and still fail to start, for example on a constant with no value.

### 4. Check it

Run the checks as the tool's reference shows. Read the whole result, not only the exit code:

- Observations: every observation must be reached. With Quint, read the count for each observation. Without `--observation`, an unreached observation does not change the exit code. With TLA+, check each observation as `references/tlaplus.md` describes. An unreached observation means the model cannot do something it should. Fix the model before you trust any pass.
- Deadlocks: TLC and `quint verify` report a deadlock. The Quint simulator does not. With Quint, a run that ends before the step limit can mean a deadlock. Ask the developer whether to run `quint verify`.
- Counterexamples: rerun the counterexample with the seed or the trace the tool printed, and read each step.
- Mutation: remove one guard or one step on purpose, and check that a rule breaks. Then restore the model. A counterexample from the mutation shows that the rules work, and it needs no design change. If no rule breaks, the rules are too weak. Add the missing rule with the developer's agreement.

### 5. Change the design

For each counterexample, ask the developer which is wrong: the design or the rule. Usually the design is wrong. Change the design in the model, for example with a guard, an idempotency key, or a different order of writes. Then check again. Change a rule only when the developer agrees that the rule itself was wrong.

Repeat until every rule holds and every observation is reached.

### 6. Carry the model into the code

- Write one test in the project's test runner for each counterexample that led to a design change. The test follows the counterexample's steps and asserts the rule that broke.
- Name the model file in each test, so a reader can find the rule.
- Build the code as the model describes. Where the code must differ, change the model first and check it again.
- Add the model's fast checks to CI, as the tool's reference shows.

### 7. Report

Report five things:

- The rules and observations, with any rule the developer changed.
- Each counterexample, and the design change or rule change it led to.
- The tests that came from the counterexamples. In a `spike-and-stabilize` task, list instead the tests the plan now holds.
- The mutation check and its result.
- The strength of the final check, worded as the tool's reference shows.

Inside a `spike-and-stabilize` task, do stages 1 to 5, then report. This holds whether the developer picked "Model first" at a stop or agreed to model earlier in the task. Stage 6 changes the plan, so it becomes plan work:

- Add to the plan the model file from stage 3, the design change, the tests to write, and the CI step.
- The `specs/` folder adds a top-level area, which can make the task large under that skill's rules.
- Ask the developer to approve the plan again. A plan file returns to `draft` until then. Show a short-form plan again in full.

Stage 6 starts only after that approval. After a stop, answer the stop again.
