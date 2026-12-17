# Tracker mechanics: Jira

## Find the ticket

Look for a key that matches `PROJ-\d+`, such as `PROJ-123`, in this order:

1. The title and description of the pull request.
2. The branch name.
3. The commit messages in the change.
4. Links in the description.

One key found everywhere is the ticket. Several different keys, or none, means you ask the developer which ticket the change implements.

## Read the ticket

If the harness provides a Jira tool, use it. Otherwise call the REST API:

```text
GET <site>/rest/api/3/issue/<key>?fields=summary,description,issuetype,status,parent,labels,issuelinks
```

TODO(setup): give the Jira site address and say how the agent authenticates, for example which environment variable holds the API token, or which tool wraps this call.

- `fields` limits the response to what you name. Leave it off to see every field, including custom ones.
- In this API version, rich text fields come back as a structured document, not plain text. Read the text nodes in order and keep list structure, because acceptance criteria are often a list.

## Find the acceptance criteria

TODO(setup): say where this team writes acceptance criteria: a section of the description, a named custom field and its field ID, or a checklist.

## Read the parent chain

The `parent` field names the issue above this one: the story above a subtask, or the epic above a story. Read it with the same call, then read its parent, and continue until an issue has none.

Parents carry the goal and the scope boundary. Criteria on a parent apply to the change only where the child is the piece that delivers them.

Some issues hold the epic in the Epic Link field instead of `parent`. If `parent` is empty on an issue that the board shows under an epic, ask the developer for the epic's key.

## When the fetch fails

| Response | Meaning | What to do |
| --- | --- | --- |
| 401 | The credentials were not accepted | Fix authentication, then retry |
| 404 | The issue does not exist, or this caller may not see it | Check the key, then treat it as a permission problem |
| Timeout or 5xx | The site did not answer | Retry |

A 404 for a key you took from the change is a failed fetch, not a ticket without criteria. Other routes to try: the harness's Jira tool, or the ticket link in a browser tool.
