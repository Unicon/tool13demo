# Baselines for Markdown, spelling, and prose tools

Use these methods in stage 2, layer 6. The rules under "Baselines and the suppression rule" in the skill apply first. None of the tools below has a baseline file, so each method records today's findings in the configuration.

## markdownlint-cli2

Add each file with findings today to the `ignores` list in `.markdownlint-cli2.jsonc`. A file that is clean today is not listed, so new findings in it fail. Remove a file from the list when the team fixes the findings in that file.

## typos

Add each correctly spelled word that typos flags to `default.extend-words` in `_typos.toml`. Set the word as its own correction. Add a file with many false findings to `files.extend-exclude`.
