# Tone tells

Patterns left over from the chat that produced the text.

## Leftover assistant chatter

Look for: lines to the person who asked for the text, such as an acknowledgment at the top or an offer of more help at the bottom.

Fix: delete them. The document starts at its first fact and ends at its last.

> Before: Sure! Here's the updated description: Adds rate limiting to the login route. Happy to tweak the wording if this misses the mark!
>
> After: Adds rate limiting to the login route.

## Flattery

Look for: praise for the reader or their question, placed before the answer.

Fix: start with the answer. In a review thread, the reply rules of `address-review` decide how the reply opens and what it leaves out.

> Before: Great catch! You're absolutely right that the lock is held too long.
>
> After: Fixed: 8d2e4b7. The HTTP call now runs after the lock is released.

## Stacked hedges

Look for: several softeners on one claim, as in "could potentially" or "it seems like it might".

Fix: say once how sure the author is, and what is untested. If the draft does not show it, keep one hedge and report the sentence.

> Before: This could potentially lead to some issues in certain cases.
>
> After: This may deadlock when two workers claim the same row. I have not reproduced it.

## Filler phrases

Look for: phrases that take up space before the content arrives.

| Phrase | Fix |
| --- | --- |
| it is worth noting that | delete |
| in order to | to |
| due to the fact that | because |
| has the ability to | can |
| when it comes to X | delete, and make X the subject |

> Before: It is worth noting that, in order to run the tests, the database has to be running.
>
> After: The tests need a running database.

## Generic upbeat closers

Look for: a last sentence that sums up with optimism, adds no fact, and could close any document.

Fix: delete it. End on what the reader needs last, such as a next step or an open question.

> Before: With these changes, the service is well equipped for whatever the future brings.
>
> After: The next step is to turn the flag on for 5% of traffic on Monday.

## Sentences that announce

Look for: a sentence that only says content is coming, such as "Let's take a closer look".

Fix: delete it. Keep a lead-in that says something about a list, such as its order.

> Before: Let's take a closer look at the scheduler. It polls the queue every 5 s.
>
> After: The scheduler polls the queue every 5 s.
