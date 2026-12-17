# Reader burden

Load this part for prose that someone outside the session will read. That reader knows the stack and did not do the work. Each pattern makes them stop, reread, or ask.

## Shorthand never expanded

Look for: labels from the session, such as "option B" or "the Tuesday fix".

Fix: replace the label with what it stands for.

> Before: We went with option B.
>
> After: We store the token in an HTTP-only cookie.

## Bare identifier as the subject

Look for: a sentence that opens with a code name and no hint of what the thing does.

Fix: lead with the role and keep the identifier beside it, unchanged.

> Before: `reconcile_batch` is flaky under load.
>
> After: The nightly job that matches payments to invoices (`reconcile_batch`) times out on batches over 10,000 rows.

## Pointers with no clear referent

Look for: "this", "it", "the above", or "as discussed" where two things could be meant, or the thing is outside the text.

Fix: put the noun back. Replace a pointer to a conversation with the fact or a link.

> Before: As discussed, this breaks that when it runs twice.
>
> After: Running the migration twice drops the `email` index.

## Piled-up nouns

Look for: four or more nouns in a row. The reader has to guess which modifies which.

Fix: unpack the pile with "for", "of", "when", and verbs.

> Before: the session token refresh failure retry policy
>
> After: the policy for retrying when a session token fails to refresh

## Narration of the author's process

Look for: the story of the work in the order it happened, as in "after digging in" or "it turned out that".

Fix: state the finding. Keep a step only if the reader must repeat it or it shows what was ruled out.

> Before: I looked at the logs, then tried a bigger pool, and after some digging found the timeout.
>
> After: The 5 s client timeout caused the errors. A pool of 50 did not help.

## Facts with no stated consequence

Look for: a true statement that leaves the reader asking "so what?".

Fix: add the effect with "so" or "which means". If the author does not know the effect, report the sentence.

> Before: The index on `file_hash` is not unique.
>
> After: The index on `file_hash` is not unique, so importing a file twice creates duplicate rows.

## Every sentence introduces something new

Look for: a paragraph where each sentence brings in a new component and none builds on the one before.

Fix: open each sentence on a thing already mentioned and put the new item last. Drop items this reader can do without.

> Before: The gateway validates tokens. Redis stores rate counters. The audit service writes to object storage.
>
> After: The gateway validates the token on each request. It then checks the caller's rate counter, which it keeps in Redis.

## Uniform sentence length

Look for: four or more sentences in a row within about five words of each other in length. The even beat hides which sentence matters.

Fix: give the decision the shortest sentence. Merge two sentences that share a reason. Never pad to change the count.

> Before: The service reads the config at startup. The config holds the database address. The service connects to the database next. The connection uses a pool of ten.
>
> After: At startup the service reads the database address from the config and opens a pool of ten connections. It reads nothing else.

## Overlong sentences

Look for: a sentence of more than 25 words. Past 40 words it nearly always holds two facts.

Fix: split it where one fact ends, if both parts are worth keeping. Cut a part that is filler.

> Before: The exporter, which was first written for CSV files and later extended to JSON, now fails on any file that has more than one million rows, because it builds the entire output in memory before writing it.
>
> After: The exporter fails on files with more than one million rows, because it builds the whole output in memory. This applies to CSV and JSON.
