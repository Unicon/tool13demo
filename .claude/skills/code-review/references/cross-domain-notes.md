# Findings another domain must act on

Some findings cannot be fixed by the author of the change. The fix belongs to another team, service, or specialty. Posting such a finding only on the pull request tells the one person who cannot act on it.

## Find the owner

Check these places in turn. The first one that yields a name settles it:

1. The linked ticket, including its parents and linked work.
2. The code ownership file for the affected path.
3. The file history of the affected code.
4. The existing discussion on the pull request.

Ask the developer only when none of these names an owner.

## Ask the developer how to route it

Offer three choices through the harness's question tool. Without one, list the three and let the developer answer with the number.

1. A note to the owner, placed in the owner's own ticket or thread.
2. That note, plus a short pointer on the pull request so the author knows it was raised.
3. No post at all.

Keep the question neutral, as with every per-finding question.

## Write the note

The reader has not seen the diff and may not know this repository. Write so the note stands alone. Give, in this order:

1. Why it concerns them.
2. What this side does today, in observable terms.
3. What their side provides as input.
4. The consequence when the two meet.
5. The action needed.

Do not say whose call the point is. That is for the people involved to work out.

All wording rules in [findings-format.md](findings-format.md) apply. The note carries no severity label when it lands outside the review, because the label set means nothing to a reader in another tool.

## The pointer on the pull request

One or two sentences: what was raised and where. Link the owner's ticket or thread only when the author can open it.

## Approval

The note is its own post. Show its exact text, its destination, and the command, and get approval for that text before sending. Approval of the review does not cover it.
