# Jira mechanics

Use the Jira tool connected to this session when there is one, and find the operation that matches each heading below. The REST paths are the Jira Cloud platform REST API version 3 and name what each operation does. When no tool can write, follow the last paragraph of step 9, "Preview until approved", in `SKILL.md`.

Jira Cloud screens call items "work items". The REST API calls them "issues".

## Search

- Search with JQL through `GET` or `POST /rest/api/3/search/jql`. Page with `maxResults` and `nextPageToken`. Do not use `/rest/api/3/search`.
- `text ~ "term"` matches the summary, description, environment, comments, and text custom fields. The `text` field accepts only the `~` operator. For an exact phrase, escape inner quotes: `text ~ "\"grade export\""`.
- On an instance with many text custom fields, `summary ~ "term" OR description ~ "term"` is faster than `text`.
- Limit to the project with `project = KEY`. Do not filter on status, so that closed items are included.
- Run one query per keyword: the user-facing term, the code term, and at least one synonym.

```text
project = PROJ AND text ~ "grade export" ORDER BY updated DESC
project = PROJ AND summary ~ "GradebookExporter" ORDER BY updated DESC
```

Search for parent candidates the same way, limited to the item types this instance uses as parents. Take those type names from the project's create metadata. Do not assume "Epic".

## Read an item

Get the item with all fields and its comments. For a rework, note:

- Status, to detect a closed item. Which statuses count as closed is set by the project's workflow.
- Reporter and creator, to detect another author's item.
- Item type, to detect a bug.
- The `issuelinks` field, and then open each linked item.

## Create and update

- Create: `POST /rest/api/3/issue`. The fields a project and item type accept come from the create metadata endpoints. Read them first, because required fields and custom fields differ in every instance.
- Update: `PUT /rest/api/3/issue/{issueIdOrKey}`. The fields that can be edited come from the edit metadata endpoint. This call ignores status transitions, which suits this skill: it never changes status unless asked.
- In version 3, the description and multi-line text custom fields take Atlassian Document Format, a JSON tree with a root node of type `doc` and block nodes such as `paragraph`, `heading`, `orderedList`, `bulletList`, and `codeBlock`. Convert the approved Markdown into those nodes. A Markdown string sent as is will show literal symbols. Single-line text fields take plain strings.
- Send only the fields shown in the preview. Do not send status, assignee, sprint, fix version, or estimate fields.
- Labels: use labels that already exist in the project unless the person approves a new one. A label that does not exist yet may be created by the write, so a typo can become a new label.

### Developer notes and tester notes

Use this instance's dedicated fields when it has them:

- Developer notes field: TODO(setup): name of the Jira field that holds developer or technical notes, or "none"
- Tester notes field: TODO(setup): name of the Jira field that holds tester notes, or "none"

When a field is "none", put the notes in the description under a "Developer notes" or "Tester notes" heading. Never write a field that records test results or test status. QA owns those.

### Parent

Set a parent only when the person confirmed it in the preview. Use the parent field that the create or edit metadata lists for the item type. Sprint and fix version are planning fields and stay untouched.

## Links

- Read the link types from the instance through the issue link types resource. Each type has a `name`, an `outward` description, and an `inward` description, for example name "Blocks", outward "blocks", inward "is blocked by". Admins can add, rename, and delete types, so a type present on another instance may be absent here.
- In the preview, write each link with the description text, such as "this item is blocked by PROJ-140", and not with the type name alone.
- Create a link after the item exists: `POST /rest/api/3/issueLink` with `type`, `inwardIssue`, and `outwardIssue`. The call returns no body.
- Direction is the common failure. The field names do not say which item gets which wording. After creating a link, read the `issuelinks` field of both items. On an item, an entry that carries `outwardIssue` reads with the type's outward description, and an entry that carries `inwardIssue` reads with the inward description. Compare both sentences with the one the person approved.
- When the direction is reversed, tell the person, remove the link, and create it again with the two items swapped. Read both ends again.

## Comments and mentions

- A comment body is also Atlassian Document Format.
- A comment posts as the account behind the connected credentials. Tell the person which account that is before they approve a comment.
- A mention that notifies is a `mention` node whose `attrs.id` is the person's Atlassian account ID. Typing `@Name` as text does not create one.
- Resolve the account ID with the user search resource (`/rest/api/3/user/search`, with a `query` of the name). The call needs the "Browse users and groups" global permission and returns an empty list without it. Jira Cloud identifies people by account ID. The API does not accept usernames or user keys.
- With exactly one active match, use its account ID. With several matches or none, ask the person, or write the plain name as text.
- For a bug, address the comment to the reporter. For another author's item, address it to the author and state the change you propose.

## Read back

Get the item again and compare with the approved preview:

- Summary, item type, and project.
- Description as rendered: headings, numbered lists, and code blocks in place, with no stray Markdown symbols.
- Developer and tester notes, in the field or section the preview named.
- Parent and labels.
- Every link, read from both ends as described under "Links".
- Status, assignee, sprint, fix version, and estimate, unchanged from before the write or left at the project's defaults for a new item.

Hand back the key (like PROJ-123) and the browse URL.
