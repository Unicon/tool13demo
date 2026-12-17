# Focused review: data and contracts

**Owns:** how the change reads and writes stored data, and what it promises to callers across an interface.

**Leaves to others:** who may read the data (security), logic inside a handler (correctness), where the code lives (architecture).

## Data access

- Per-row queries: a query inside a loop, or a lazy relationship touched once per row. If the number of queries grows with the rows, name the loop and the query.
- Unbounded reads: a read from a table or collection that can grow, with no limit. A list endpoint with no pagination, or pagination the client can switch off. A whole result loaded into memory to count, filter, or sort it.
- Indexes: a large or growing table filtered, joined, or sorted by a column that nothing indexes. Check the schema or the migrations as they stand at the head commit before saying the index is missing. Treat the table's size as `recalled` until someone measures it. A read-only sub-agent marks the candidate unverified and leaves the measurement to the main session.
- Concurrent writes: uniqueness or a balance enforced only in application code. The guard has to be one the database enforces: a unique constraint, a conditional update, a row lock, or a version column.
- Reads that change state: a handler for a read that writes a counter, a timestamp, or a lazily created record.

### Transactions

- More than one owner: a function that opens or commits its own transaction while its caller holds one.
- Writes that must succeed together but sit in separate transactions.
- A network call or slow work held inside an open transaction.

## Migrations

- The migration runs safely while the previous version of the code is still serving. A dropped or renamed column that old code still reads fails during the rollout.
- A lock on a large table held for the length of a rewrite or backfill.
- A new required column with no default on a table that has rows.
- Schema change and data backfill in one step, where a failure halfway leaves neither state.
- The migration and the model disagree.

## Parsing at the boundary

- Data from outside is parsed where it enters. Data from outside means request bodies, query parameters, queue messages, responses from other services, files, and environment values. Parsing uses Bean Validation on request records and sealed types.
- A raw dictionary or untyped object passed inward and indexed deep in the code.
- Parsing that silently drops or coerces a field the code later depends on.

## Contracts

- Response shapes: a field removed, renamed, retyped, or made nullable. A list that became an object, or the reverse. Internal fields exposed because a stored model is returned directly.
- Status codes: success reported for a failure, or a server error reported for a client mistake. A changed code that existing clients branch on.
- Error bodies: errors return a stable body a program can read. The body has a code that does not change with the wording and a message for people.
- The matching client change: a response change with no matching change in the client. The same gap exists when a request field becomes required while some clients still do not send it. Find every consumer in the repository at the head commit. If the consumer is another team's, raise it as a finding another domain must act on.

## Evidence

- A query count comes from a tool or a test, printed exactly. Without one, describe the loop and the query and give no number. A read-only sub-agent marks the candidate unverified and leaves the run to the main session.
- A `defect` about a rarely taken path follows the reach rule. Its data-set count needs a query against real data. A read-only sub-agent marks the candidate unverified and leaves the count to the main session.
