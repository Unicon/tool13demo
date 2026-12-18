# GitHub mechanics

## Find the repository's template

GitHub reads the template from the default branch, at `.github/pull_request_template.md`, `pull_request_template.md` in the root, or `docs/pull_request_template.md`. A `PULL_REQUEST_TEMPLATE/` folder in one of those places holds several templates.

```bash
git ls-tree -r --name-only origin/master | grep -i pull_request_template
git show origin/master:.github/pull_request_template.md
```

If there are several templates, ask the developer which one applies. If there is none, use the default template from the description reference.

## Create

```bash
git push -u origin HEAD
gh pr create --draft \
  --base master \
  --title "$(cat .agent-scratch/change-title.txt)" \
  --body-file .agent-scratch/change-body.md
```

- Drop `--draft` only when the developer has already said the change is ready for review.
- Change `--base` when the developer named another base.
- Do not use `--body`, `--web`, or `--editor`. The body goes from the file.
- Do not use `--fill`, `--fill-first`, or `--fill-verbose`. They take the title and body from commits and skip the template.

The command prints the URL of the new pull request.

## Read back

```bash
gh pr view --json title,body,isDraft,url
gh pr view --json body --jq .body | diff - .agent-scratch/change-body.md
```

`title` starts as the Title section of [description.md](description.md) says, `isDraft` is what you intended, and the `diff` shows nothing beyond a trailing newline. Otherwise fix the file and update.

## Update

Fetch the body from the host, since the new body replaces the old one whole:

```bash
gh pr view --json body --jq .body > .agent-scratch/change-body.md
```

Edit the file, then post it and read back:

```bash
gh pr edit --body-file .agent-scratch/change-body.md
```

Add `--title "$(cat .agent-scratch/change-title.txt)"` when the title changes too.

## Draft and ready

```bash
gh pr ready
```

Run this only when the developer says the pull request is ready for review. It requests reviews from the code owners, so it cannot be taken back unnoticed. `gh pr ready --undo` returns a pull request to draft.
