# Focused review: correctness

**Owns:** whether changed control flow and data handling do the right thing for every input and ordering.

**Leaves to others:** attacker-driven input (security), query cost and response shapes (data and contracts), whether tests would catch the bug (tests), structure (architecture).

## How to read

1. From the description and ticket, state in one sentence what the change is meant to do. A defect is a difference between that sentence and the code.
2. Read each changed function whole at the head commit. A hunk alone hides the early return above it.
3. For each changed branch or loop, name the input that takes each path.

## Checklist

### Logic

- Inverted or incomplete conditions, off-by-one bounds, wrong operator precedence.
- A changed default that alters behavior for callers that pass nothing.

### Edge inputs

- Empty, single-element, and very large collections.
- Absent, null, blank, and whitespace-only values.
- Zero, negative, and boundary numbers. Integer division and rounding.
- Duplicates where the code assumes uniqueness.

### Time

- Instants handled without an offset, or with the server's local zone assumed.
- Day boundaries, month ends, leap days, and daylight saving shifts in date arithmetic.
- A comparison between a value that carries an offset and one that does not.

### Concurrency

- Check-then-act sequences where another request can change the state in between.
- Read, modify, write cycles that lose a concurrent update.
- Shared mutable state reached from more than one request, thread, or task.

### Asynchronous work

- A promise, future, or task started and never awaited or observed, so its failure vanishes.
- A response from an earlier request that arrives late and overwrites newer state.

### Errors and retries

- A caught error that is neither handled nor passed on.
- A retry wrapped around a non-idempotent call, where one timeout can leave the work done twice.
- Cleanup that does not run on the failure path.

### Shape changes

- A function, event, or record changed in shape while a caller or consumer still assumes the old one. Search the repository at the head commit for every use, including templates, serializers, and configuration.
- A changed enum or status value with a switch elsewhere that has no branch for it.

## Changes that cross client and server

When the change touches both sides, or one side of a call the other side makes:

1. Read the client code and the server code as they stand at the head commit. When the diff holds only one of them, take the other from the base ref, and have the finding state that it did.
2. State what a user would see: the screen, the message, or the missing data. A mismatch described only in terms of fields is easy to dismiss.

## Evidence

- For an edge path that is rarely taken, apply the reach rule. Its data-set count needs a query against real data. A read-only sub-agent marks the candidate unverified and leaves the count to the main session.
- A claim about how a library behaves is `recalled` until you have read its source or documentation. When that reading means opening a web page, a read-only sub-agent marks the candidate unverified and leaves this to the main session.
