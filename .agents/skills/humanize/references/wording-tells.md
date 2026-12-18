# Wording tells

Patterns in words and sentences.

## Stock vocabulary

Look for: words that generated text overuses. Judge by density, not by single words. One is ordinary English, and three in a paragraph is a cluster.

| Word in the draft | What to write |
| --- | --- |
| leverage, utilize | use |
| facilitate, enable | let, or name the action |
| robust, seamless, comprehensive | what it survives, removes, or covers |
| enhance, streamline, optimize | the change and its size |
| crucial, pivotal, key, vital | what breaks without it |
| delve into, landscape, foster | the plain word, or the actual things |
| additionally, moreover | delete, or "also" |

Keep a listed word when it is the exact term, such as "optimize" for a compiler pass.

> Before: This change leverages a robust retry mechanism to enhance the upload experience.
>
> After: Uploads now retry three times, so a dropped connection no longer restarts the upload.

## Reflexive groups of three

Look for: three adjectives, nouns, or clauses where the content has one or two items.

Fix: count the distinct things and write that many. Three real items stay.

> Before: The new parser is faster, cleaner, and more maintainable.
>
> After: The new parser is twice as fast on the benchmark file and 300 lines shorter.

## Contrast with a claim nobody made

Look for: a denied position that makes the real point sound larger, as in "not just A, but B".

Fix: state the positive claim alone, unless someone did say A.

> Before: This isn't just a refactor, it's a complete rethink of error handling.
>
> After: This refactor moves error handling out of each route and into one middleware.

## Rotating synonyms

Look for: one thing with several names. A technical reader takes a new word to mean a new thing.

Fix: choose one term, preferably the one in the code or the project glossary, and repeat it.

> Before: The worker pulls a job from the queue. Each task has a timeout.
>
> After: The worker pulls a job from the queue. Each job has a timeout.

## Roundabout verbs for "is" and "has"

Look for: "serves as", "acts as", "represents", "boasts", or "features" where the plain verb fits.

Fix: write "is" or "has". Keep "acts as" for a real stand-in role, such as a proxy.

> Before: The `Gateway` class serves as the entry point and boasts three options.
>
> After: The `Gateway` class is the entry point. It has three options.

## Sentences with no actor

Look for: passive or impersonal sentences where the reader needs to know who acted.

Fix: make the actor the subject. If neither the draft nor the work names the actor, do not invent one. Leave the sentence and report it. Passive is fine when the actor does not matter.

> Before: It was decided to deprecate the endpoint, and calls to it are logged.
>
> After: The platform team deprecated the endpoint in 4.2. The gateway logs each call to it.
