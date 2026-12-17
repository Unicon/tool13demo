# Host mechanics: GitHub

All commands use `gh`. In `gh api` paths, `{owner}` and `{repo}` fill in from the current repository. `<n>` is the pull request number.

## Record the target (phase 1)

```bash
gh pr view <n> --json number,url,title,body,author,isDraft,state,baseRefName,baseRefOid,headRefName,headRefOid,files,closingIssuesReferences
```

Record `baseRefOid` and `headRefOid`. Then bring the head commit into the local object store without touching any branch, and save the diff:

```bash
git fetch origin <baseRefName>
git fetch origin pull/<n>/head
git diff <baseRefOid>...<headRefOid> > .agent-scratch/review.diff
git diff --name-only <baseRefOid>...<headRefOid> > .agent-scratch/review.files
```

Fetching without a local branch name updates only `FETCH_HEAD`. Read code with `git show <headRefOid>:<path>` or from the detached copy.

## Read existing activity (phase 2)

```bash
gh pr view <n> --json body,comments,reviews,latestReviews,reviewDecision,statusCheckRollup
gh api repos/{owner}/{repo}/pulls/<n>/reviews --paginate
gh api repos/{owner}/{repo}/pulls/<n>/comments --paginate
```

Reviews carry `state` and `commit_id`. Inline comments carry `path`, `line`, `side`, `original_commit_id`, and `in_reply_to_id`.

Whether a thread is resolved or outdated is only in GraphQL:

```bash
gh api graphql -F owner='{owner}' -F repo='{repo}' -F n=<n> -f query='
query($owner: String!, $repo: String!, $n: Int!, $endCursor: String) {
  repository(owner: $owner, name: $repo) {
    pullRequest(number: $n) {
      reviewThreads(first: 100, after: $endCursor) {
        pageInfo { hasNextPage endCursor }
        nodes {
          isResolved isOutdated path line originalLine
          comments(first: 50) { nodes { databaseId author { login } body } }
        }
      }
    }
  }
}' --paginate
```

To sort your own earlier threads, read each one against the code at the head commit. `isResolved`, or a fix in the code, means resolved. `isOutdated` means the lines changed since the comment, so check whether the problem is still there. A thread whose code no longer exists at the head commit is orphaned. The `commit_id` on your last review is the commit you last reviewed. Lines changed since then are `git diff <that commit>..<headRefOid>`.

## Build and validate the payload (phase 6)

Write one JSON file under `.agent-scratch/`:

```json
{
  "commit_id": "<headRefOid>",
  "event": "REQUEST_CHANGES",
  "body": "<review body>",
  "comments": [
    { "path": "src/app.py", "line": 48, "side": "RIGHT", "body": "<finding>" }
  ]
}
```

| Outcome | `event` |
| --- | --- |
| Block | `REQUEST_CHANGES` |
| Plain comment | `COMMENT` |
| Approve | `APPROVE` |

- Always set `event`. Without it the review stays pending and invisible to the author.
- `body` is required for `REQUEST_CHANGES` and `COMMENT`.
- Always set `commit_id`. Without it the review attaches to whatever the newest commit is when the call arrives.
- `side` is `RIGHT` for added and unchanged lines and `LEFT` for removed lines.
- A range adds `start_line` and `start_side` for its first line. `line` then marks the last.

Validate before the developer sees the payload. Check every comment against the saved diff:

- `path` is a changed file.
- `line`, and `start_line` when present, fall inside one hunk of that file on the stated side.

A line outside the diff makes the whole call fail with 422. Move a failing anchor to the nearest diff line that exposes the problem, or move the finding to the body.

## One-click suggestions

When the edit is one contiguous range, anchor the comment on exactly the lines to replace and put the replacement in a suggestion block:

````markdown
```suggestion
    if not ids:
        return []
```
````

The block replaces the whole anchored range, so include every line that should remain. Applying a suggestion creates a commit on the author's branch. That is the author's action, never yours.

## Replies to existing threads

The review payload cannot carry a reply. Each reply is its own call, to the top-level comment of the thread. Write the reply to a file under `.agent-scratch/` and send that file. Never type the text into the command, where the shell can alter its quotes and backticks:

```bash
gh api --method POST repos/{owner}/{repo}/pulls/<n>/comments/<comment id>/replies -F body=@.agent-scratch/reply-<comment id>.md
```

Each reply is a separate write. After the review posts, show each reply's exact text with its command, and send it only after its own approval.

## Post

```bash
gh api --method POST repos/{owner}/{repo}/pulls/<n>/reviews --input .agent-scratch/review-payload.json
```

This one call carries the body, the outcome, and every inline comment. If the host rejects the outcome, report the response. Do not retry with a weaker outcome unless the developer approves the new payload.

## Confirm

The response contains the review `id` and `html_url`.

```bash
gh api repos/{owner}/{repo}/pulls/<n>/reviews/<id>
gh api repos/{owner}/{repo}/pulls/<n>/reviews/<id>/comments --paginate
```

Check that `state` matches the outcome, that `commit_id` equals the commit you reviewed, and that each comment's `path` and `line` match the payload. Report `html_url`.
