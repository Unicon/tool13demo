# Round notes

The local record of a pull request between review rounds. Step 2 of the skill loads it and step 13 writes it. It caches host state and holds the decisions the host does not store. It is never evidence about the host.

## Location and shape

One file per pull request, never committed: `.agent-scratch/address-review-<number>.json`

```json
{
  "target": "<number or ID>",
  "round": 2,
  "head_commit": "<full hash from step 1>",
  "threads": [
    {
      "host_ids": { "reply_to": "<ID a reply is sent to>", "resolve": "<ID a resolution is sent to, or null>" },
      "anchor": { "path": "src/sync/retry.py", "line": 88 },
      "reviewer": "<account name>",
      "ask": "<the request in one sentence>",
      "group": { "id": "g2", "link": "<the one-line link>", "deciding": true },
      "state": "waiting",
      "outcome": "Alternative",
      "reply_ids": ["<host ID of each reply we posted>"],
      "commits": ["8b1d44a"],
      "follow_up": null,
      "round": 2,
      "last_seen_comment": "<host ID of the newest comment>"
    }
  ]
}
```

- `group` is `null` for a thread that stands alone.
- `outcome` is one of the five first words, `returned` for a decision handed to the reviewer, `question` for a clarifying question, or `null` when nothing was posted.
- `follow_up` is the work item reference of a deferral, and the thread's `round` is the round of its last work.

Store threads in every state. The next round needs the non-live ones to see what moved.

## Comparing notes with the host

Ordinary movement is what a new round should bring. List it at the top of the overview and carry on. Ordinary movement is any of these:

- a thread that is not in the notes,
- a comment newer than `last_seen_comment`,
- a thread the reviewer resolved or reopened,
- a thread the host no longer has because someone deleted it; its state becomes `withdrawn`,
- new commits on a branch that still contains every hash in `commits`.

A conflict is a host fact in the notes, about a thread the host still has, that the host no longer shows:

- a reply ID whose comment is gone or has different text,
- a commit hash that is not on the remote branch,
- an identifier the host rejects,
- fewer replies on the host than the notes record.

On a conflict, stop before assigning states. Tell the developer what the notes say, what the host shows, and the likely cause, and ask how to continue. Do not edit the notes to match the host, or act on the notes against the host, without that answer.

## Writing the notes

Read the thread list and the head commit from the host once more, and build each entry from that read. Add this session's decisions, outcomes, reply IDs, and commits. Record a failed post as not posted: no reply ID, state unchanged. Raise `round` by one over the loaded file, or set it to 1. Write the file in full.
