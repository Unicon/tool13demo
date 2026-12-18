# Running the code reviews with helpers

Give each review to one helper and run both at once.

A helper sees nothing of this conversation, so its brief stands alone:

- The full item text, what each ancestor contributes, and the kind.
- The repository and the commit to read.
- Its one review, copied from `code-reviews.md`.
- Return format: a list of candidates. Each candidate has the anchor in the item, the code location, what the item leaves out, and the searches behind any absence claim.
- Limits: read only, no severity or verdict, no contact with the person, and no number without the command that printed it.

Merge the returned lists with your own candidates and run `verification.md` once, yourself, over the whole set.
