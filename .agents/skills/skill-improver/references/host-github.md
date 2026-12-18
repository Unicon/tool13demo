# Review threads on GitHub

Read-only commands for step 2.

List recent pull requests and keep those updated inside the agreed window:

```bash
gh pr list --state all --limit 50 --json number,title,headRefName,updatedAt
```

Fetch the repository's review comments updated since the start of the window:

```bash
gh api "repos/{owner}/{repo}/pulls/comments?since=2026-01-01T00:00:00Z&per_page=100" --paginate
```

- The CLI resolves the `{owner}` and `{repo}` placeholders itself.
- `since` is an ISO 8601 timestamp matched against last update time.
- Add `--jq '.[] | {body, path, created_at, in_reply_to_id, html_url, pull_request_url}'` to trim the output.

Keep the comments whose `pull_request_url` names a pull request the agent worked on. Take the quote from `body` and the date from `created_at`. `in_reply_to_id` is set on replies and leads back to the thread's first comment. Record `html_url` as the source.
