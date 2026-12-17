# Host mechanics: GitHub

Commands use `gh`. In `gh api` paths, `{owner}` and `{repo}` fill in from the current repository. `<n>` is the pull request number.

## Find the target (step 1)

```bash
gh pr list --author "@me" --state open --json number,title,url
gh pr view <n> --json number,url,state,author,headRefName,headRefOid
gh api user --jq .login
git fetch origin pull/<n>/head
```

The developer is the author when `author.login` equals the login from the third call. Record `headRefOid` and `headRefName`. The fetch updates only `FETCH_HEAD`, so read code with `git show <headRefOid>:<path>`.

## Fetch every thread (step 2)

Thread state exists only in GraphQL, and the REST list is the dependable way to get every comment, so read both.

```bash
gh api graphql -F owner='{owner}' -F repo='{repo}' -F n=<n> -f query='
query($owner: String!, $repo: String!, $n: Int!, $endCursor: String) {
  repository(owner: $owner, name: $repo) {
    pullRequest(number: $n) {
      reviewThreads(first: 100, after: $endCursor) {
        pageInfo { hasNextPage endCursor }
        nodes {
          id isResolved isOutdated path line viewerCanResolve
          comments(first: 1) { totalCount nodes { fullDatabaseId } }
        }
      }
    }
  }
}' --paginate

gh api repos/{owner}/{repo}/pulls/<n>/comments --paginate
```

Join the two. The `fullDatabaseId` of a thread's first comment equals the `id` of a REST comment without `in_reply_to_id`. REST comments whose `in_reply_to_id` is that `id` are its replies. `user.type` of `Bot` marks an automated reviewer.

**Completeness check.** For every thread, one plus its number of replies equals `totalCount`, and the count of REST comments equals the sum of all `totalCount` values. If not, fetch again. If it still fails, tell the developer.

Review summaries and conversation comments come from `gh pr view <n> --json comments,reviews`. Treat each one that asks for something as a thread with the anchor "general" and no resolve identifier.

For the notes, `reply_to` is the `id` of the top-level comment and `resolve` is the thread's GraphQL `id`.

## Read state (step 3)

- `isResolved` true with no later comment: `resolved`.
- `isOutdated` true: the anchored lines changed, so run the overtaken check. Find the commit with `git log --oneline <original_commit_id>..<headRefOid> -- <path>`.
- A deleted comment is absent from both reads. A thread in the notes that is missing here is therefore `withdrawn`, not a conflict.

## Post a reply

Save the approved text as a file in `.agent-scratch/` and post from that file, which keeps the shell away from its quotes and backticks:

```bash
gh api --method POST repos/{owner}/{repo}/pulls/<n>/comments/<top-level id>/replies -F body=@.agent-scratch/reply-<item>.md
```

`<top-level id>` must be the thread's first comment, because the host rejects a reply to a reply. **Confirm:** in the response, `in_reply_to_id` equals `<top-level id>` and `body` equals the approved text. Record `id`. On an error status, show the response and leave the thread open.

Answer "general" feedback with `gh pr comment <n> --body-file <file>`. Quote the sentence you are answering at the top, and confirm by reading `comments` again.

## Resolve a thread

Check `viewerCanResolve` first.

```bash
gh api graphql -f threadId=<thread id> -f query='
mutation($threadId: ID!) {
  resolveReviewThread(input: {threadId: $threadId}) { thread { id isResolved } }
}'
```

**Confirm:** the returned `id` is the thread you meant and `isResolved` is true.

## Request another review

The host drops a reviewer from the requested list once they submit a review, so asking again is a new request. Send one call per reviewer, so that each has its own approval:

```bash
gh api --method POST repos/{owner}/{repo}/pulls/<n>/requested_reviewers -f 'reviewers[]=<login>'
```

The call notifies the reviewer. **Confirm:** the login appears under `requested_reviewers` in the response.
