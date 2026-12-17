# Focused review: architecture

**Owns:** whether the change fits the structure of the system and what it adds to the system's upkeep.

**Leaves to others:** bugs (correctness), names and comments (documentation and naming), security of a dependency's use (security).

If the change should not exist in this form, say so first. A structural problem can make the rest of the diff irrelevant.

## Checklist

### Already provided

- Code that reimplements a feature of Spring, Jakarta Bean Validation, and JPA. Examples of such features are validation, retries, date handling, caching, pagination, serialization, and authentication hooks.
- Code that reimplements something another module in the repository already exports.
- Before filing, read the documentation or source of what you say replaces it, and confirm it covers this case. Until then the claim is `recalled`. When that reading means opening a web page, a read-only sub-agent marks the candidate unverified and leaves this to the main session.

### Layering and feature boundaries

- A lower layer that imports from a higher one, for example storage code that knows about transport types.
- One feature reaching into another feature's internals instead of its public surface.
- Business rules placed in a handler, a view, or a migration.
- A new cyclic dependency between modules.

Learn the project's layers from its structure and from `docs/adr/` before judging. A boundary you inferred from two examples is not a rule.

### Placement

- A file in a place where files of its kind do not live in this repository.

### Recorded decisions

- Conflict with a decision record under `docs/adr/`. Cite the record. If the change is right and the record is stale, that is a `decision`: update the record or change the code.

### Repeated knowledge

- The same rule, constant, mapping, or shape in three or more places, so a later edit misses one. With two copies, file nothing.
- Similar code is not always repeated knowledge. Two pieces that look alike but change for different reasons should stay apart.
- A duplication finding lists every instance with its path and line.

### A shared function bent for one caller

- A boolean or mode parameter added to shared code, where one caller passes the new value and every other caller passes the default.
- A branch inside shared code that names or detects a specific caller.

### New dependencies

For each dependency the change adds, read its registry page or repository page now and check:

- It is maintained: recent releases, and issues that get answers.
- Its license permits this use.
- It does not duplicate something already in the manifest.
- The lockfile agrees with the manifest.

A read-only sub-agent marks the candidate unverified and leaves this to the main session.

## Severity guidance

Most architecture findings are a `decision`. Use `defect` only when the structure causes behavior someone can observe. A reasonable alternative shape with no clear advantage is taste. Drop it.
