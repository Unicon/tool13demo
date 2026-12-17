# Focused review: documentation and naming

**Owns:** whether comments and documents state what is true now and are worth their space, and whether names are consistent.

**Leaves to others:** naming rules a linter enforces, structure (architecture), behavior (correctness).

## The two tests

Apply both to every changed comment and document.

1. **Present truth.** Does it describe the code as it is at the head commit? Check comments near changed code too, since a change can make an untouched comment false.
2. **Earns its place.** Would a reader be worse off without it? A comment that says why, warns of a trap, or explains a hard algorithm earns its place.

## Checklist

- Change narration: a comment that tells the story of the change instead of describing the code. The comment uses words such as "now uses", "previously", "fixed", or "no longer". That story belongs in the commit message.
- Session residue: text left over from writing the change. Examples are notes addressed to a reviewer or an assistant, step markers, placeholder text, debugging output, and references to a conversation the reader cannot see.
- A comment that repeats what the next line already says.
- A to-do or fix-me marker with no tracked work item. A tracked one names its item, for example `PROJ-123`.
- Commented-out code. History keeps the old version.
- Terms that exclude or demean. Use the plain descriptive alternative, such as allowlist and denylist, or primary and replica.
- A diagram that shows a component, a flow, or a name the change altered. Compare each diagram near the change with the code at the head commit.

### Names

- A term used against the project glossary in `AGENTS.md`, or a new term for a concept the glossary already names.
- A break in a naming rule the project states but no tool enforces.
- A name that promises less or more than the thing does: a getter that writes, a `list` that returns one item.
- A concept that changes name across an interface: one word in the response and another in the client. Another case is one word in the schema and another in the code. Follow one field from storage to screen.

### Links

- A relative link whose target file or anchor does not exist at the head commit.
- State that an external link is broken only if you fetched it. A read-only sub-agent marks the candidate unverified and leaves this to the main session.

### Documents the change should have touched

- The change alters how people build, test, run, configure, or call the system, and the document that covers it is unchanged.
- The change removes a feature whose documentation remains.

## Evidence

- For a false comment, cite the comment and the line of code that contradicts it.
- For a glossary break, quote the glossary entry in your own finding. Do not send the author to the file.
- A document that would lead a reader to do the wrong thing is a `defect`: name the reader and the wrong action.
