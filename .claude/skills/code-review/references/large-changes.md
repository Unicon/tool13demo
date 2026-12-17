# Large changes

Read this file when the changed file list from phase 1 holds 20 or more files.

## Why size matters

The share of useful review comments falls as a change grows. Czerwonka, Greiler, and Tilford studied code review at Microsoft. They found that "the more files there are in a single review, the lower the overall rate of useful feedback." They add: "The decrease however only starts to be noticeable for reviews with 20 or more changed files." Source: <https://www.microsoft.com/en-us/research/wp-content/uploads/2015/05/PID3556473.pdf>.

A study of review at Google by Sadowski and colleagues found that useful comments decrease "as the size of the change increases." Source: <https://sback.it/publications/icse2018seip.pdf>.

A sliced review keeps each review small. Each slice of the change gets its own run of phase 3, so each reviewer reads a smaller part of the change.

## Ask the developer first

In internal mode, ask nothing. Continue at phase 2 with the normal review, and skip the rest of this file.

In the other modes, ask the developer before phase 2 to choose between a sliced review and the normal review. Use the harness's question tool. Without one, ask in plain text and wait for the answer.

On the parallel path, state the cost in the question. Tell the developer that a sliced review starts more agents than the normal review. Token use grows with the number of agents. The Claude Code cost guide says that "token usage is roughly proportional to team size." Source: <https://code.claude.com/docs/en/costs>. Give no token figure for this review, because no source has one. As background only, Anthropic reports that its multi-agent research systems use about 15 times the tokens of a chat. Source: <https://www.anthropic.com/engineering/multi-agent-research-system>.

If the developer chooses the sliced review, continue with the next section. If not, continue at phase 2 and skip the rest of this file.

## Split the change into slices

Split the changed files into slices by feature. Keep each test in the same slice as the code it tests. Google's guide to small changes splits work by feature. It says that "CLs should include related test code." Source: <https://google.github.io/eng-practices/review/developer/small-cls.html>. In Google's terms, a CL, or changelist, is one self-contained change. Source: <https://google.github.io/eng-practices/>.

A test may cover code in two slices. Put such a test in the slice of the code it tests most. List it as context in the other slice. The reviewer of that other slice may read the test, but raises no candidate on it.

Check that every changed file is in exactly one slice. A file in no slice gets no review. A file in two slices gets duplicate candidates. Write the slices and their files to `.agent-scratch/`. The coverage check at the end of this file compares the coverage notes with this list.

## Review each slice

Run phase 3 once for each slice. Give each slice's reviewers a clear boundary: the slice's file list in place of the full file list. Give them the other phase 3 inputs too.

On the parallel path, start each slice's reviewers as phase 3 says. Anthropic found that each sub-agent needs "clear task boundaries." Source: <https://www.anthropic.com/engineering/multi-agent-research-system>.

When focused reviews run one at a time, finish every focused review of one slice before you start the next.

Each slice's reviewer writes a coverage note that names the files it reviewed. Google's reviewer guide says that a reviewer who looks at part of a change should "note in a comment which parts you reviewed." Source: <https://google.github.io/eng-practices/review/reviewer/looking-for.html>.

## One broad pass

After the slices, review the whole change as one piece yourself. Check whether the change makes sense. Google's reviewer guide asks a reviewer to "Take a broad view of the change." Source: <https://google.github.io/eng-practices/review/reviewer/navigate.html>. Check whether the change fits the rest of the system. Google's guide to what a reviewer looks for says "to think about the CL in the context of the system as a whole." Source: <https://google.github.io/eng-practices/review/reviewer/looking-for.html>.

This pass also checks how the slices fit together. Look for a call from one slice into another. Look for a shared type that two slices change in different ways. The candidates from this pass join the slices' candidates in phase 4.

The broad pass needs no coverage note of its own. Before phase 4, check that the slices' coverage notes together name every file in the slice list. Review any file that no note names, as its own slice.
