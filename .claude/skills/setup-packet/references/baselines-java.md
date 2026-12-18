# Baselines for Java tools

Use these methods in stage 2, layer 2. The rules under "Baselines and the suppression rule" in the skill apply first.

## Error Prone

Error Prone has no baseline file. For each check that has findings today, turn that check off in the compiler arguments:

```text
-Xep:<CheckName>:OFF
```

List the checks from one full build. A check with no findings today stays on, so new findings fail at once.

## NullAway

NullAway can write a suppression at each current finding through Error Prone's patch mode:

```text
-XepOpt:NullAway:SuggestSuppressions=true -XepPatchChecks:NullAway -XepPatchLocation:IN_PLACE
```

Patch mode writes `@SuppressWarnings("NullAway")` at each finding. Run it once, as a command draft. Remove the patch flags before the commit. On Error Prone versions after 2.25.0 and before 2.37.0, patch mode does not work with NullAway. On such a version, stop and tell the developer.
