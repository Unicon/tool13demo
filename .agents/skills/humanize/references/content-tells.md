# Content tells

Patterns in what a sentence claims.

## Overstated importance

Look for: a sentence that says the work matters and not what it changed.

Fix: state the concrete effect, or delete the sentence.

> Before: This migration marks a major milestone for our data platform.
>
> After: This migration ends the nightly lock on the `orders` table.

## Sales-like praise

Look for: brochure adjectives about the author's own work, such as powerful or elegant.

Fix: give a measurement or a description, or delete the adjective.

> Before: The new cache delivers blazing-fast performance.
>
> After: The cache cuts median read time from 40 ms to 6 ms.

## Claims credited to nobody

Look for: an authority with no name, as in "experts recommend" or "industry best practice".

Fix: name the source, or give a reason the reader can test.

> Before: Experts recommend capping the retry delay.
>
> After: Cap the retry delay at 30 s. In March, uncapped retries waited nine minutes.

## Commentary tacked onto the end

Look for: a fact followed by a clause about its general benefit, often opening with "ensuring" or "enabling".

Fix: state the specific result with "so" or "because", or end the sentence at the fact.

> Before: The handler validates the payload first, ensuring data integrity.
>
> After: The handler validates the payload first, so a malformed request fails with a 400.

## Boilerplate sections on challenges and outlook

Look for: a closing section that any document could carry, with general difficulties and a hopeful last sentence.

Fix: keep only open problems that have a name, an effect, and an owner or a ticket. Delete the rest.

> Before: Despite some scalability challenges, the importer is well positioned for growth.
>
> After: Files over 2 GB fail, because the importer loads each file into memory. PROJ-123 tracks the fix.
