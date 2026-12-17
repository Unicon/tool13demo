## Engineering defaults

These defaults apply to every stack. A stack file overrides them where it says so. The code review skill measures each change against this file and the stack files the project installed. Where `docs/adr/` records a decision, or the author gave a written reason, that outranks the default here. A few defaults below also sit in the project's always-on rules, so that a review finds every default in this one file.

### Health of the codebase

- Accept a change that leaves the code at least as healthy as before. Do not hold it back for falling short of ideal, because that stops steady improvement.
- Build for the need in front of you. Flexibility added for a case no one has asked for costs upkeep now and may never pay back.
- Back a request with evidence, such as a rule, a measurement, or a failing case. Where no rule settles a matter of style, the author decides.

### Boundaries

- Turn outside data into a typed value where it crosses into the system. For that step, use Bean Validation on request records and sealed types. Code further in trusts that type and skips a second check.
- Before you write a helper, look for it in Spring, Jakarta Bean Validation, and JPA. A home-made copy has to be tested and maintained here.
- Start from no access. A caller gets in only through an explicit grant, so a missed rule fails closed.
- Take the caller's identity from the verified credential, never from a field in the request. A client-sent ID may only pick among records the caller is already allowed to see.

### Error propagation

- Let an error travel to the layer that decides what the caller sees. Catch it earlier only to add context, release a resource, or convert it to a domain error, and then rethrow.
- Send the client a stable message. Stack traces and internal details stay in the logs.

### Failure

- Every error ends in one of two ways: code deals with it, or it moves up to the caller. An empty `catch` hides the fault from everyone.
- Make sure something watches the outcome of background and asynchronous work: await it, attach a handler, or report it. A task that fails unobserved leaves no trace.

### Retries

- Put a timeout on every remote call. A call with no timeout holds its resources until the peer answers.
- Retry only failures that may pass on a second try: timeouts, dropped connections, and server errors. A client error fails the same way again.
- Retry only idempotent operations. For a write, send an idempotency key that the receiver deduplicates.
- Allow at most 3 retries, with a delay that starts at 100 ms, doubles each time, stops at 5 seconds, and carries random jitter. Without jitter, clients retry in step.
- Retry in one layer only. Three retries in each of five layers multiply the load 243 times.
- When the database reports a serialization failure, rerun the whole transaction.

### Log levels

- `ERROR`: an operation failed and someone must act.
- `WARN`: something unexpected happened and the code recovered.
- `INFO`: a routine event that an operator wants in production.
- `DEBUG`: detail for diagnosis, off in production.
- Log a failure once, in the layer that handles it. A log line at every layer buries the cause.

### State and data

- A read leaves state as it found it. Callers repeat and cache reads on that assumption.
- Give each write exactly one place that opens and commits its transaction. Two owners lead to partial commits.
- Where two writers can collide, the database must enforce the guard. `Concurrent writes` lists the options.
- Put a limit on each read of a collection that can grow, with a page size or a cap.
- Store each time as a UTC instant, and change it to a local zone only where it is shown to a person.

### Concurrent writes

- Assume two requests can change the same record at the same moment. A read followed by a write can lose one of the updates.
- Prefer one atomic statement, such as an increment in the `UPDATE` itself. Otherwise lock the row before the read, or compare a version column in the write and fail on a mismatch.
- Enforce uniqueness with a database constraint. A check before the insert can pass twice.

### Every runtime a change reaches

- Before you call a change done, list each place the code runs: server, browser, build, test runner, CI, container image, migration, and scheduled job.
- Verify the change in each one. A new environment variable, dependency, or API often exists in one runtime and not in the next.

### Accessibility target

- Build every user interface to WCAG 2.2 level AA.
- Check keyboard operation, visible focus, and accessible names on each new control.

### Knowledge

- Keep each fact or decision in a single place. Tolerate a second copy, and raise the third.
- A shared function treats every caller alike. A flag that exists for one caller means two functions share one body, so split them.
- Use the name to tell what a thing is or does, and a comment to tell why.
- Call one concept by one name on both sides of an interface, so that a reader can trace it across.
- Assert behavior that a user or a calling module can see. Such a test goes red only when that behavior breaks, not on a refactor.
