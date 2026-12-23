# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.2 | sol |
| 2 | 7.7 | sonnet |
| 3 | 7.4 | opus |
| 4 | 7.1 | neon |

## Without each criterion

* Without `time`: sol
* Without `review-rounds`: sol
* Without `blocking-findings`: sol
* Without `checks`: sol
* Without `tokens`: sol
* Without `cost`: sol
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol
* Without `The code is easy to read and to change, and its tests are to the point`: sol
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* The variants were cut from: 081d1bd42f38d7e74a944fbbc966a2aed9f61671

## Weights

* time: 1
* review-rounds: 1
* blocking-findings: 1
* checks: 2
* tokens: 1
* cost: 2
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Variant sonnet

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet
* Last commit: 9f47b2d5b004bc3fcfdcdc4fa0fd6c82818db058
* Letter: C
* Total: 7.7
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1211 | 6 |
| review-rounds | 3 | 5 |
| blocking-findings | 3 | 2.5 |
| checks | true | 10 |
| tokens | 7336821 | 4.3 |
| cost | 1.883153 | 4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The scan preserves leading whitespace
for prose boundaries, masks the rest of each span and measures bytes on the original text. The block walk keeps adjacent
code spans together, and tests cover those boundaries as well as all three reported examples across pieces, highlights
and caret starts; both documents state the rule.

The code is easy to read and to change, and its tests are to the point: The named helpers separate code marking,
boundary detection and byte measurement, and the paired caret and highlight tests make the edge cases clear.
withCodeAsOneWord builds and copies a StringBuilder even when there are no marks.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark, codeWordsOf and the
sentence offset loop fit the existing Kotlin patterns, and the tests reuse heard, caretIn and sentencesIn. The new
assertion wrappers and shared fixtures in the middle of ReadingSegmentsTest depart slightly from the nearby direct
assertions with local Markdown inputs.


## Variant opus

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus
* Last commit: 205e17b08da76dfefb380a565a9a0e74bb6a7951
* Letter: A
* Total: 7.4
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1141 | 6.4 |
| review-rounds | 2 | 6.7 |
| blocking-findings | 2 | 3.3 |
| checks | true | 10 |
| tokens | 4808713 | 6.6 |
| cost | 2.259003 | 3.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The marks reach both cuts, all three
examples have piece, highlight and caret tests, and both documents state the rule. However, withCodeAsLetters masks even
leading spaces, so in Done.`  run` Next. the prose full stop loses the whitespace that previously ended the sentence,
contrary to requirement 3.

The code is easy to read and to change, and its tests are to the point: The named replacement letter and separate scans
of masked and original text make the offset and byte rules clear, and the tests isolate each reported cut. The helper
copies even unmarked prose, and the long comma example is repeated in several tests.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open offsets and PlacedWords' existing filter and map style. The tests put piecesIn beside the other helpers and
reuse the descriptive JUnit names, sentencesIn, heard and caretIn.


## Variant sol

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol
* Last commit: 2f0de70307959deaaf4354923772745bf3f48b44
* Letter: D
* Total: 9.2
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 731 | 10 |
| review-rounds | 1 | 10 |
| blocking-findings | 0 | 10 |
| checks | true | 10 |
| tokens | 3183102 | 10 |
| cost | 0.751754 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The implementation carries marks through
joins and selections, covers all nine requested regression outcomes and updates both documents. Filling the entire span
with letters also hides leading spaces, so in Done.`  run` Next. the prose full stop no longer ends the sentence as
requirement 3 requires.

The code is easy to read and to change, and its tests are to the point: CodeMark.within isolates selection clipping, and
textWithCodeAsLetters avoids copying plain prose while keeping the original text for byte counts. The tests check exact
pieces and tricky closers, though the limit case uses a literal 400 and only ASCII, so it cannot distinguish bytes from
characters.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks and forEach
offset adjustments mirror the number handling, and the tests use the existing descriptive names and caret helpers. The
new piecesIn helper and class-level fixtures interrupt the run of tests rather than keeping inputs local like the
neighboring examples.


## Variant neon

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon
* Last commit: e60c7fbd7031da26c653ef159b0705e42970d695
* Letter: B
* Total: 7.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1701 | 4.3 |
| review-rounds | 3 | 5 |
| blocking-findings | 5 | 1.7 |
| checks | true | 10 |
| tokens | 9143011 | 3.5 |
| cost | 3.174329 | 2.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts scan marked code as letters
and spaces, preserving prose boundaries before leading spaces while keeping the original text for byte limits and
speech. The tests cover all nine requested outcomes, selections, list items and surrounding punctuation, and both
documents explain the rule.

The code is easy to read and to change, and its tests are to the point: The masking helper explains why spaces survive,
and the caret and highlight tests demonstrate that distinction. The long inline expressions for marking code and
checking clause length are harder to scan, and the limit test checks the first piece's size and ending but not the exact
text of both pieces.

The change follows the conventions of the code around it, in its code and in its tests: The range type, block-offset
loop and JUnit assertions closely follow the neighboring number marks and sentence tests. The multi-step Code branch
stands out among the direct expressions for other inline nodes.

