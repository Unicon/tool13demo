# Engineering tells

Patterns in prose about software. They sound technical, which makes them harder to see.

## Engineering metaphor as decoration

Look for: a figure of speech where a literal statement exists, such as "under the hood", "wire up", "heavy lifting", "guardrails", or "load-bearing".

Fix: say what the code does. Leave metaphors that are the standard name for a thing, such as pipeline, deadlock, and handshake, and terms from the project glossary in `AGENTS.md`.

> Before: Under the hood, the adapter does the heavy lifting of wiring up the events.
>
> After: The adapter subscribes each handler to its event.

## Coinages with no definition

Look for: a name that the author made up during the work and uses as if the reader knew it, such as "ghost rows".

Fix: describe the thing. If the text needs the name more than twice, define it at first use. A name that is an identifier in the code stays, with a gloss.

> Before: Ghost rows pile up on the shadow-sync path.
>
> After: When the replica applies a delete before the matching insert, it keeps a row that the primary no longer has.

## Invented acronyms

Look for: capital letters for a phrase the author abbreviated, where the thing has a plain name.

Fix: use the plain name every time. Keep acronyms the reader's field uses, such as HTTP and CI, and those in the project glossary.

> Before: When the RTP (retry token pool) is empty, the DLH takes over.
>
> After: When the retry token pool is empty, the dead-letter handler takes over.

## Vague labels for a category

Look for: a category name where the reader needs the members, such as "various edge cases", "several improvements", or a trailing "etc."

Fix: list the members, or give a count and the one that matters most. If the author does not know them, delete the sentence or report it.

> Before: This change handles various edge cases, etc.
>
> After: This change handles two inputs that used to crash: an empty file and a file with a byte-order mark.
