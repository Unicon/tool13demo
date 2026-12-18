# Invariants by kind of design

Use this list at stage 2 to draft the rules with the developer. Each kind of design gives invariants, step rules, liveness properties, and observations. Pick what applies, and write each rule in the design's own terms. An observation below may span several steps. Write it as the state at the end of those steps. Every model also needs a type invariant: each variable holds only its declared values.

## Concurrency, locks, leases, and leader election

- Invariant: at most one holder is in the protected section at a time.
- Invariant: the protected resource rejects a write whose fencing token is lower than one it already accepted. This holds even when two clients both believe they hold the lock.
- Step rule: the lock service never issues a token lower than or equal to an earlier one.
- Invariant: two nodes never both act as leader in the same term.
- Liveness property: a process that wants the lock eventually gets it.
- Liveness property: a process gets the lock even when the others keep taking it. This one needs strong fairness.
- Observations: a lease expires while its holder is paused, a second client takes the lock, and the resource rejects a stale token.

## Retries, idempotency, and exactly-once effects

- Invariant: for each idempotency key, the effect happens at most once, however often the client retries.
- Invariant: every response for a key equals the first recorded response.
- Invariant: a reused key with different parameters never makes a new effect.
- Invariant: when the server acknowledged a key, its effect exists.
- Liveness property: a client that keeps retrying eventually gets a final answer.
- Observations: the response is lost after the effect commits, the client retries with the same key, and two retries with one key run at once.

## Multi-step workflows and sagas

- Invariant: a saga marked compensated has compensated every step it completed.
- Invariant: a compensation never runs for a step that never ran.
- Invariant: a local change and its outgoing event exist together or not at all.
- Liveness property: every saga eventually ends completed or compensated.
- Observations: a failure after a middle step, a compensation that fails once and then succeeds, and two sagas that touch the same record.

## Queues and messaging

- Invariant: every message the broker acknowledged is queued, in flight, processed, or dead-lettered. None is lost.
- Invariant: the effect of each message appears at most once, though delivery may repeat.
- Invariant: a message is deleted only after its effect is recorded.
- Invariant: for one key, effects apply in send order.
- Liveness property: every message is eventually processed or dead-lettered.
- Observations: a consumer crashes between the effect and the delete. The visibility timeout expires during slow processing. A poison message reaches the dead-letter queue.

## Money and quantities

- Invariant: no balance falls below zero, or below its allowed overdraft.
- Invariant: the sum of balances plus money in flight equals the starting total plus deposits minus withdrawals. Money in flight is money debited from one account and not yet credited to another. Count it, or the rule fails in correct states between steps.
- Invariant: each balance equals the sum of its ledger entries.
- Invariant: reserved plus sold plus available stock equals the total for each item.
- Liveness property: every accepted transfer is eventually credited or refunded.
- Observations: two transfers from one account interleave, a transfer is refused for lack of funds, and a crash falls between the debit and the credit.

## Caches and replication

- Invariant: after a session writes a version, its later reads return that version or a newer one.
- Step rule: a session never reads an older version than it read before.
- Invariant: a read never returns a version older than the newest one committed more than T steps ago. T is the staleness the design allows.
- Invariant: once an invalidation is processed, the cache never serves the old value again.
- Invariant: the cache never holds a value that was never committed.
- Liveness property: when writes stop, every replica and cache eventually holds the same value.
- Observations: a client switches replicas between a write and a read. A stale fill races an invalidation. A replica falls more than T steps behind.

## Lifecycles and state machines

- Step rule: a status changes only along an edge of the transition table.
- Step rule: a terminal status never changes.
- Invariant: each status has the data it needs, such as a tracking ID for shipped.
- Liveness property: no record stays forever in a status that is not terminal.
- Observations: one for each edge in the transition table. An edge no run reaches is dead design or a model bug.

## Access control

- Invariant: every action performed had permission at the time it ran.
- Invariant: with no policy that permits the request, the decision is deny.
- Invariant: a policy that forbids the request wins over any policy that permits it.
- Invariant: no check that starts after a revocation commits allows the revoked grant.
- Invariant: content created after a revocation is never visible to the revoked user.
- Liveness property: every cache and replica eventually stops granting a revoked permission.
- Observations: a revocation races a check in flight, and a cached allow outlives a revocation.

## Scheduled jobs

- Invariant: the effect of each scheduled slot happens at most once, even when the scheduler starts two runs.
- Invariant: when overlap is forbidden, two runs of one job are never active at once.
- Invariant: a job held by a lease has one runner, as in the lock section.
- Liveness property: every ready job eventually runs. A low-priority job needs strong fairness.
- Liveness property: a job claimed by a worker that crashed eventually returns to the queue.
- Observations: a worker crashes holding a job, the scheduler fires twice for one slot, and a run is still active when the next slot arrives.
