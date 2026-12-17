# Commit message

Draft into `.agent-scratch/commit-msg.txt`.

When the Git section of `AGENTS.md` states a repository format, use that format for the subject and skip the rules under Subject.

Use this format for each commit you author, even when older commits on the branch follow another one. Do not imitate their style. When you cherry-pick or rebase a commit that another person wrote, leave its message untouched.

## Subject

The work item key, one space, then what the change does:

```text
PROJ-123 Retry invoice export on gateway timeout
```

- Use the imperative: "Retry", not "Retried" or "Retries".
- Name the effect, not the activity. "Update export code" says only that something happened.
- Aim for about 50 characters. 72 is the limit, key included, because log views cut longer lines.
- Start with a capital letter and end without a period.

## When to add a body

Stop at the subject when all three of these hold:

- The commit is small: at most 30 changed lines in at most 3 files.
- The diff shows every decision behind the commit.
- The key names a real work item.

Add a body when the commit is larger, or when a small diff rests on a decision a reader could not recover from it. An example is a one-line timeout change that follows from a measured failure. If you cannot tell, add the body. Do not write one only so the commit looks careful.

Always add a body when the subject carries the key that `AGENTS.md` sets for work with no work item, even for a one-line change. The body says, in a sentence of its own, why the work has no work item. That sentence stays when every other part is dropped, because without it the missing item looks like an oversight.

## Body

Leave one empty line after the subject. Write these parts in order, as plain paragraphs without headings, and drop any part with nothing to say:

1. **Problem.** What was wrong or missing, in at most three sentences.
2. **Goal.** What this commit achieves, in one sentence.
3. **Changes.** A short bullet list of what the diff does not show:
   - a choice that is not obvious, with its reason
   - something left alone on purpose, so nobody "fixes" it later
   - a consequence that is easy to miss, such as a changed default
4. **Notes.** Optional, starting with `Notes:`. Alternatives you rejected and why, or the measurement that settled the approach.

A bullet that names a touched file and what was edited in it repeats the diff. Remove it. If no bullet survives, remove the changes part.

Leave out background the work item already holds. The key points there.

## Wrapping

Wrap body lines at 72 characters, and again after every rewriting pass, because no later tool wraps them. This command prints nothing when every line fits:

```bash
awk 'NR > 2 && length > 72' .agent-scratch/commit-msg.txt
```

## Example

```text
PROJ-123 Retry invoice export on gateway timeout

Exports failed for the whole batch when the payment gateway timed
out on a single invoice, and the nightly job reported success.

Retry the timed-out invoice and fail the job when retries run out.

- Retries apply to timeouts only. A 4xx reply still fails at once,
  because repeating a rejected request cannot succeed.
- The batch size stays at 200. Lowering it hid the timeout without
  removing it.
```
