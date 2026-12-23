# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: opus-2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | opus-2 |
| 2 | 8.8 | sol-2 |
| 3 | 8.7 | neon-agy-2 |
| 4 | 8.2 | neon-junie-2 |
| 5 | 7.9 | sonnet-2 |

## Without each criterion

* Without `time`: opus-2, sol-2 (differs from the recommended)
* Without `review-rounds`: opus-2, sol-2, neon-agy-2 (differs from the recommended)
* Without `open-findings`: sol-2 (differs from the recommended)
* Without `checks`: opus-2
* Without `tokens`: opus-2, neon-agy-2 (differs from the recommended)
* Without `cost`: opus-2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-2 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-2
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-2

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-2.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage.json
* The variants were cut from: ad741b3ce1060bf724847badf7f12735b8ee7e36

## Weights

* time: 1
* review-rounds: 1
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 1
* cost: 1
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | sonnet-2, neon-agy-2, neon-junie-2 | opus-2, sol-2 |
| 2 | no | sonnet-2, neon-agy-2, neon-junie-2 | - |
| 3 | yes | sonnet-2, neon-agy-2, opus-2, neon-junie-2 | - |
| 4 | yes | sonnet-2 | opus-2, sol-2, neon-junie-2, neon-agy-2 |
| 5 | no | sonnet-2, opus-2 | sonnet-2, sol-2, neon-junie-2 |
| 6 | no | sonnet-2, neon-agy-2 | - |
| 7 | yes | sonnet-2, neon-junie-2 | - |
| 8 | no | sonnet-2 | - |
| 9 | yes | neon-agy-2, neon-junie-2 | - |
| 10 | yes | neon-agy-2, neon-junie-2 | sonnet-2, opus-2, sol-2 |
| 11 | no | neon-agy-2, neon-junie-2 | sonnet-2, opus-2, sol-2 |
| 12 | yes | neon-agy-2, neon-junie-2 | - |
| 13 | yes | neon-agy-2, neon-junie-2 | sonnet-2 |
| 14 | no | neon-agy-2, neon-junie-2 | - |
| 15 | yes | sol-2 | - |
| 16 | no | sol-2 | - |
| 17 | yes | opus-2 | sonnet-2, sol-2, neon-junie-2, neon-agy-2 |
| 18 | yes | opus-2 | - |
| 19 | no | neon-junie-2 | - |
| 20 | no | neon-junie-2 | - |
| 21 | yes | neon-junie-2 | - |
| 22 | no | neon-junie-2 | - |
| 23 | yes | neon-junie-2 | - |
| 24 | no | neon-junie-2 | - |

### Case 1

Problem: When the only space after a prose full stop is at the start of an inline code span, masking that space hides
the sentence boundary from the highlight and caret cuts.

* Reported on sonnet-2: `S1` in merged-2026-12-19T160217Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-agy-2: `S1` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `S1` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. withCodeAsLetters skips whitespace. Both highlight and caret tests cover the stop between README.md
  and a space-prefixed span.
* opus-2: present. withCodeAsAWord fills even the first space with a letter, and textToSearch controls both whitespace
  scans. The preceding full stop is skipped.
* sol-2: present. withCodeAsWords fills the entire mark with letters. The loop looks for whitespace in that copy, so it
  never tests the prose stop before a leading code space.
* neon-junie-2: absent. withCodeAsLetters preserves whitespace. Tests check the highlight and caret after First. with
  both padded and spaces-only code.
* neon-agy-2: absent. The loop finds whitespace in the original text, then checks the preceding punctuation in scanned.
  The Then run tests exercise this boundary.

### Case 2

Problem: Unrelated documentation was rewrapped without accounting for the departure from the planned scope in the plan
or log.

* Reported on sonnet-2: `P1` in merged-2026-12-19T160217Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-agy-2: `P1` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `P1` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-judged. The README and emoji section are rewrapped, but the final plan and its commit points are
  excluded.
* opus-2: not-judged. The extensive README reflow and guide wrapping are visible, but their treatment in the plan and
  log is not.
* sol-2: absent. Only the README sentence-cut passage and the guide's inline-code entry change.
* neon-junie-2: absent. The guide diff ends with the inline-code change, and the README changes only the relevant
  sentence description.
* neon-agy-2: not-judged. The diff shows unrelated wrapping in both documents, not whether the plan or record accounts
  for it.

### Case 3

Problem: Joining placed words and joining a block for sentences independently implement the same translation of both
code-mark endpoints.

* Reported on sonnet-2: `C1` in merged-2026-12-19T160217Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-agy-2: `C1` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on opus-2: `C2` in merged-2026-12-19T155312Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `C2` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. Both joins call CodeMark.shiftedBy with the preceding length.
* opus-2: absent. The maps in plus and sentenceStartsOf both delegate to shiftedBy.
* sol-2: absent. The internal CodeMark.shiftedBy performs the arithmetic for both joins.
* neon-junie-2: absent. Only shiftedBy adds the prefix length to both endpoints for these two callers.
* neon-agy-2: absent. PlacedWords.plus and sentenceStartsOf use the same shiftedBy implementation.

### Case 4

Problem: The numbered-item tests would still pass if PlacedWords.plus failed to shift the code mark past the number
prefix.

* Reported on sonnet-2: `C2` in merged-2026-12-19T160217Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. The added is it? b case puts the question mark beyond the unshifted range in 1, is it? b and checks
  both the piece and the sentence.
* opus-2: present. The separate piece and sentence tests both use foo? bar, whose internal boundary is still covered by
  an unshifted eight-character mark.
* sol-2: present. Both numbered-item tests use foo? bar. Even without the shift, the mask reaches the question mark and
  the space after it.
* neon-junie-2: present. The numbered-item assertions use only foo? bar. Its question mark remains masked even if the
  three-character prefix is ignored.
* neon-agy-2: present. In the only numbered-code example, 1, foo? bar, the unshifted range [0,8) still masks the
  question mark at index 6.

### Case 5

Problem: New Kotlin comment or regression-test lines exceed the project's 120-character limit.

* Reported on sonnet-2: `C3` in merged-2026-12-19T160217Z-anthropic-claude-sonnet-5-5.md
* Reported on opus-2: `C1` in merged-2026-12-19T155312Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: present. The new first line of the slice comment is 122 characters, and ReadingSegmentsTest adds assertions
  of 122 and 123 characters.
* opus-2: absent. The search-copy comment is wrapped, the piece assertions use a local variable, and no added Kotlin
  line exceeds 120.
* sol-2: present. The question-mark and full-stop piece assertions in ReadingSegmentsTest are 138 and 136 characters,
  and two caret assertions also exceed 120.
* neon-junie-2: present. The long comma example adds a 129-character caret-test line and a 123-character expected-list
  line in ReadingSegmentsTest.
* neon-agy-2: absent. The added Kotlin comments and test lines fit within 120 characters.

### Case 6

Problem: The plan's approach still describes the old mask and scan rather than how the final implementation handles code
whitespace and clause checks.

* Reported on sonnet-2: `P2` in merged-2026-12-19T161432Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-agy-2: `P2` in merged-2026-12-19T160317Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-judged. The diff shows preserved whitespace but omits the plan's approach.
* opus-2: not-judged. No plan text is supplied to compare with withCodeAsAWord.
* sol-2: not-judged. The diff shows the full-span fill, not what the plan says about it.
* neon-junie-2: not-judged. The final description of the mask in the unit's plan is excluded.
* neon-agy-2: not-judged. The two scan inputs and clause helper are visible, but the final plan is not.

### Case 7

Problem: The masking function nests a whitespace decision inside a character loop inside a mark loop, exceeding two
levels of nesting.

* Reported on sonnet-2: `C4` in merged-2026-12-19T161432Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `C8` in merged-2026-12-19T161108Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. flatMap, filterNot and forEach are successive operations rather than three nested blocks.
* opus-2: absent. The forEach body is a single range fill.
* sol-2: absent. A single loop calls fill once per mark.
* neon-junie-2: absent. codeMaskOf fills ranges separately; the CharArray initializer makes the whitespace decision at
  one position.
* neon-agy-2: absent. The inner of two loops assigns a letter unconditionally.

### Case 8

Problem: A comment describes each inline span as one word in the comparison copy even though the copy preserves internal
whitespace.

* Reported on sonnet-2: `C5` in merged-2026-12-19T161432Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. The scan comment says code ends nothing, and the helper comment explicitly describes preserved
  whitespace.
* opus-2: absent. The one-word description is accurate here because fill replaces every marked character, spaces
  included.
* sol-2: absent. The entire marked range becomes letters, consistent with the comment about preventing whitespace scans
  across code.
* neon-junie-2: absent. The comment explicitly limits substitution to non-whitespace characters and explains leading
  spaces.
* neon-agy-2: absent. The comments distinguish the original whitespace scan from the fully masked punctuation and
  blank-line checks.

### Case 9

Problem: The mask defensively clamps already valid mark bounds and the parser code needlessly guards against an empty
inline literal.

* Reported on neon-agy-2: `C2` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `C3` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. wordsOfCode always adds a mark, and the sequence uses start until end directly.
* opus-2: absent. The literal gets an unconditional mark and withCodeAsAWord fills the given range without revalidation.
* sol-2: absent. The Code branch always adds the full mark, and fill uses its endpoints directly.
* neon-junie-2: absent. codeWordsOf always creates a mark and codeMaskOf uses its actual endpoints. Clipping in slice
  serves a different purpose.
* neon-agy-2: absent. codeWordsOf marks the literal unconditionally and maskingInlineCode traverses the supplied bounds
  without clamps.

### Case 10

Problem: The scan loop spells out the clause punctuation and byte threshold together in a long condition instead of
keeping the two-text decision in a named step.

* Reported on neon-agy-2: `C3` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `C4` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: present. The condition is wrapped, but the loop still combines endsAClause(prose, ...) and the UTF-8
  threshold on text without explaining the different inputs.
* opus-2: present. The condition spans two lines but still splits the clause decision between endsAClause(textToSearch,
  ...) and a byte comparison in the loop.
* sol-2: present. Despite the line break, the loop itself combines endsAClause(forCuts, ...) with utf8Length(text, ...)
  and the minimum, rather than naming the joint check.
* neon-junie-2: absent. The loop delegates the entire check to endsALongEnoughClause(text, scanned, ...), keeping the
  condition short.
* neon-agy-2: absent. endsALongEnoughClause takes both strings, and its comment explains the punctuation lookup and
  original byte count.

### Case 11

Problem: No regression test distinguishes the real UTF-8 length of marked code from the shorter mask when deciding
whether a following clause ends a piece.

* Reported on neon-agy-2: `C4` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `C5` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: present. The byte-limit example uses ASCII and the comma-after-code test separates the code from the prose.
  Neither distinguishes the two clause lengths.
* opus-2: present. The long-code test exercises the piece limit with ASCII, not the clause threshold with multibyte code
  and an outside comma.
* sol-2: present. No test places multibyte marked text and a following unmarked clause end together in a call to the
  cutter.
* neon-junie-2: absent. TextPiecesTest expects a split after 20 marked euro signs and a prose comma. The original code
  takes 60 bytes, the mask only 20.
* neon-agy-2: absent. TextPiecesTest passes 15 marked four-byte emoji followed by an unmarked comma to piecesOf and
  expects a split.

### Case 12

Problem: Inline-code word creation duplicates the ordinary literal's text, source-offset and block construction instead
of reusing wordsOf.

* Reported on neon-agy-2: `C5` in merged-2026-12-19T155434Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `C1` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. wordsOfCode calls wordsOf and copies only the code field.
* opus-2: absent. The parser copies the wordsOf result without rebuilding source offsets or block information.
* sol-2: absent. The Code branch attaches the mark to the result of wordsOf directly.
* neon-junie-2: absent. codeWordsOf adds a mark with copy on the ordinary wordsOf result.
* neon-agy-2: absent. codeWordsOf delegates placement to wordsOf(text, node).

### Case 13

Problem: A spaces-only inline span between two soft line breaks is treated as a blank line, splitting the highlight and
starting caret reading too late.

* Reported on neon-agy-2: `S2` in merged-2026-12-19T160317Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `S2` in merged-2026-12-19T161108Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: present. withCodeAsLetters preserves every space, and the whole run including both newlines goes to
  holdsABlankLine without code information.
* opus-2: absent. textToSearch contains letters for the entire span, so the two breaks cannot be in one whitespace
  substring.
* sol-2: absent. The full-range fill makes the code spaces non-whitespace in forCuts, separating the newline runs.
* neon-junie-2: absent. holdsABlankLine resets lineBreaks at every inCode position. Both highlight and caret tests cover
  the spaces-only line.
* neon-agy-2: absent. Blank-line detection receives the masked substring, where letters between the two breaks reset the
  count. Both reading paths have tests.

### Case 14

Problem: The record lacks a regression-run entry or an explanation for not running the new clause-byte-count test
against a version without the behavior it protects.

* Reported on neon-agy-2: `P3` in merged-2026-12-19T160317Z-anthropic-claude-sonnet-5-5.md
* Reported on neon-junie-2: `P2` in merged-2026-12-19T161108Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-applicable. No clause-byte-count regression test was added for such an entry to cover.
* opus-2: not-applicable. There is no new multibyte clause test to account for in this finding.
* sol-2: not-applicable. The change has no new original-versus-mask length test.
* neon-junie-2: not-judged. The euro-sign test appears in the diff, but the record of its verification does not.
* neon-agy-2: not-judged. The emoji test is visible but its regression-run log is excluded.

### Case 15

Problem: New comment blocks end with full stops contrary to the convention of the surrounding Kotlin files.

* Reported on sol-2: `C1` in merged-2026-12-19T155936Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. The new slice and masking comment blocks end without full stops, as do the other added comments.
* opus-2: absent. The added comment blocks end without periods, including those for the block walk and the search copy.
* sol-2: absent. The period in the slice comment separates two sentences, and neither that block nor the withCodeAsWords
  comment ends with a period.
* neon-junie-2: absent. The full stop in the blank-line comment is internal to the block; the added blocks omit terminal
  periods.
* neon-agy-2: absent. The new comments on slicing, scanning, masking and clause length omit final full stops.

### Case 16

Problem: The slice comment loses the exclusive end bound and the rule that only wholly contained number marks survive.

* Reported on sol-2: `C2` in merged-2026-12-19T155936Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. The comment retains the exclusive end and contained number marks before explaining clipped code
  marks.
* opus-2: absent. The comment still describes the end as excluded and number marks as those within the slice.
* sol-2: absent. The original sentence on the bounds and number marks is retained before the new selection explanation.
* neon-junie-2: absent. Both original rules remain in the first comment line, with code clipping added on the next.
* neon-agy-2: absent. The comment contrasts number marks within the half-open slice with the parts of code marks within
  it.

### Case 17

Problem: The caret's block walk crosses only one silence, so two adjacent inline spans can make reading skip the start
of a sentence that the whole-file highlight includes.

* Reported on opus-2: `S1` in merged-2026-12-19T155312Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: present. SpokenMarkdown keeps a silence on both sides of each span. Sentences.kt changes only
  sentenceStartsOf, leaving the shared baseline's one-silence walk intact.
* opus-2: absent. nextOfTheBlock loops over consecutive silences in each direction and checks the next words' block. The
  adjacent-span tests cover caret output and highlight agreement.
* sol-2: present. The Code branch keeps both pauses and only the joining of already collected parts changes. The
  baseline walk cannot cross the double pause.
* neon-junie-2: present. The two surrounding silences remain and partsOfTheBlock still has the single-silence lookahead
  shown in the common base. Masking cannot recover omitted words.
* neon-agy-2: present. The parser still produces two silences between adjacent spans, and the unchanged block walk stops
  before the preceding span when finding the caret sentence.

### Case 18

Problem: A failing piece assertion for a.b. c prevents the pre-fix sentence assertion from being reached because both
cuts are tested in the same test.

* Reported on opus-2: `P1` in merged-2026-12-19T155312Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. The full-stop piece and sentence checks are independent tests using codeWithAFullStop.
* opus-2: absent. The final tests for a full stop before whitespace check the piece and sentence in separate methods, so
  neither assertion gates the other.
* sol-2: absent. fullStopsInCodeDoNotCutThePiece and fullStopsInCodeDoNotEndTheSentence are separately annotated tests.
* neon-junie-2: absent. The full-stop-followed-by-space example has separate piece and sentence tests.
* neon-agy-2: absent. Separate test methods check DoesNotSplitThePiece and DoesNotEndTheSentence.

### Case 19

Problem: The comparison-copy helper's name suggests removing CodeMark metadata rather than masking characters in the
text.

* Reported on neon-junie-2: `C6` in merged-2026-12-19T160035Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. withCodeAsLetters names the substitution.
* opus-2: absent. withCodeAsAWord describes the replacement of the span by a word.
* sol-2: absent. withCodeAsWords describes how marked text appears to the scan.
* neon-junie-2: absent. The text-copy helper is called withCodeAsLetters, distinct from codeMaskOf, which builds the
  position mask.
* neon-agy-2: absent. maskingInlineCode describes masking, not removing range metadata.

### Case 20

Problem: The plan attributes the revised masking and shared translation approach to an earlier trial that used the
initial design.

* Reported on neon-junie-2: `P3` in merged-2026-12-19T161108Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-judged. The plan's account of any earlier trial is not included.
* opus-2: not-judged. The diff does not include the plan's description of prior experiments.
* sol-2: not-judged. The material omits the plan and the trial revision.
* neon-junie-2: not-judged. Neither the final approach paragraph nor the trial at 61f2ca7 is supplied.
* neon-agy-2: not-judged. The final source cannot establish which design the plan says was tried.

### Case 21

Problem: A single commit combines a behavioral sentence-boundary fix with behavior-preserving refactoring.

* Reported on neon-junie-2: `C7` in merged-2026-12-19T161108Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-judged. The cumulative diff does not show how masking changes and helper extraction were divided among
  commits.
* opus-2: not-judged. The diff cannot show whether behavior and refactoring were committed together.
* sol-2: not-judged. The aggregate changes do not establish which edits shared a commit.
* neon-junie-2: not-judged. The aggregate diff neither isolates ca0cf37 nor includes the record of the exception.
* neon-agy-2: not-judged. The final tree comparison contains no individual commit boundaries.

### Case 22

Problem: The decline proposal and decision for the mixed commit are not in the structured log forms recognized by
AgentRite.

* Reported on neon-junie-2: `P4` in merged-2026-12-19T163211Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-judged. No unit log is included to establish whether a decline was recorded or how.
* opus-2: not-judged. Neither the presence nor the wording of decline entries can be checked without the log.
* sol-2: not-judged. The supplied changes omit the structured record.
* neon-junie-2: not-judged. The final record is excluded, so the proposal prefix and decision punctuation cannot be
  checked.
* neon-agy-2: not-judged. The proposal and decision entries, if any, are outside the diff.

### Case 23

Problem: An extracted per-mark masking helper mutates a character array supplied by its caller rather than computing a
result.

* Reported on neon-junie-2: `C9` in merged-2026-12-19T163211Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: not-applicable. There is no per-mark array helper. The sequence updates a local copy within
  withCodeAsLetters.
* opus-2: not-applicable. The range fill stays inside withCodeAsAWord on a local array; no helper takes a caller's array
  to change.
* sol-2: not-applicable. withCodeAsWords fills its own local array without a separate per-mark helper.
* neon-junie-2: absent. codeMaskOf creates and returns its own BooleanArray. withCodeAsLetters only reads it while
  constructing a new CharArray; the mutating helper is gone.
* neon-agy-2: not-applicable. The mask loops operate directly on a local copy, with no extracted function taking the
  array.

### Case 24

Problem: Blank-line detection searches the full list of code marks for every ordinary whitespace position, adding
repeated work even on single-line paragraphs.

* Reported on neon-junie-2: `C10` in merged-2026-12-19T163211Z-anthropic-claude-sonnet-5-5.md
* sonnet-2: absent. The mask is built before scanning, and holdsABlankLine receives only the whitespace substring, not
  the marks.
* opus-2: absent. The prefilled search copy determines each run, and holdsABlankLine examines the text substring without
  consulting code ranges.
* sol-2: absent. The code ranges are filled before the scan. The blank-line check reads only a substring of forCuts.
* neon-junie-2: absent. codeMaskOf builds a BooleanArray once per cut pass. Checking inCode[position] is a single
  indexed lookup, not a list scan.
* neon-agy-2: absent. The blank-line check reads a substring of the previously masked copy without searching marks.

## Variant sonnet-2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-2
* Last commit: 2f312984769eeff4012a40ee83c8e42cb23de94f
* Letter: A
* Total: 7.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2361 | 6 |
| review-rounds | 3 | 7.5 |
| blocking-findings | 4 | 4 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13470620 | 6.1 |
| cost | 4.618421 | 6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The marks reach both cuts, the original
text still goes through the byte limiter, and all nine regression checks and both documentation updates are present.
However, withCodeAsLetters retains all code whitespace, so a line containing only a space-filled code span between two
newlines still looks like a blank line to holdsABlankLine and can split the sentence.

The code is easy to read and to change, and its tests are to the point: The typed wordsOfCode helper and shared fixtures
make the path from parser to assertions clear. The sequence of boxed positions in withCodeAsLetters and the
unconditional text copy add work even to a scanner that often has no code to mask.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open ranges, and the tests use the existing heard, caretIn and sentencesIn idioms. The extra section comments
largely repeat the descriptive test names.


## Variant opus-2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-2
* Last commit: 783a32b6d1068890085d37f505799372804efbf3
* Letter: D
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1421 | 10 |
| review-rounds | 2 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 8692680 | 9.4 |
| cost | 4.571531 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change covers the required examples
and documentation, preserves byte-limit cuts and explicitly keeps adjacent code spans in the same block for caret and
highlight calculations. However, withCodeAsAWord masks leading whitespace too, so the outside period in
First.`  token  ` Next. no longer ends the first sentence as it did before.

The code is easy to read and to change, and its tests are to the point: The explanation of consecutive silences and the
paired whole-file and caret assertions make the block traversal change easy to verify. The mask copies even plain prose,
and slicing constructs temporary, potentially inverted CodeMarks before filtering them out.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks and
descriptive JUnit cases fit the surrounding code, including the use of sentencesIn for both whole and partial readings.
In the block loop, code uses a temporary mapped list while the adjacent number-mark collection uses direct forEach
accumulation.


## Variant sol-2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-2
* Last commit: f083df7a98a00aaa1e6482feaf196c2efd876594
* Letter: C
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1531 | 9.3 |
| review-rounds | 2 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 8175828 | 10 |
| cost | 2.793124 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use the parser's marks, all
nine regression cases are covered and both requested documents explain the rule. Filling every code position with a
letter also hides leading whitespace, so in First.`  token  ` Next. the prose full stop loses the whitespace that
previously made it end a sentence.

The code is easy to read and to change, and its tests are to the point: The short withCodeAsWords helper preserves
offsets, returns early for plain prose and leaves byte measurement on the original text. Shared examples keep the
independent piece and sentence assertions concise, though the whitespace tests cover the limit rather than boundaries
between prose and padded code.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors the existing
NumberMark representation and the block loop shifts both kinds of marks together. The new tests sit beside related caret
and sentence cases and use the same named Kotlin tests, helpers and exact string assertions.


## Variant neon-junie-2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon-junie-2
* Last commit: b1d1db798f953479fa71034dccd82555e4586661
* Letter: E
* Total: 8.2
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3012 | 4.7 |
| review-rounds | 4 | 6 |
| blocking-findings | 9 | 2 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 18176595 | 4.5 |
| cost | 7.918711 | 3.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The marks survive joining and selection,
the scanner distinguishes leading whitespace from a false blank line, and the tests and documentation cover all
requested examples and outputs. The parser still places a silence on either side of each span, and no caret test checks
a sentence crossing two adjacent spans with consecutive silences.

The code is easy to read and to change, and its tests are to the point: The tests make the padded-code, whitespace-only
and multibyte cases concrete. Maintaining a BooleanArray as well as a scanned string and passing both into the rewritten
blank-line detector spreads the masking rule across several functions.

The change follows the conventions of the code around it, in its code and in its tests: The new range type, shifted
offsets and codeWordsOf helper follow the existing number-mark and word construction patterns. The tests extend the
existing suites using their descriptive names, helper functions and exact expected pieces and source ranges.


## Variant neon-agy-2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--neon-agy-2
* Last commit: 5468790a2af2a5c48cad54d2700bc90a133383ca
* Letter: B
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1811 | 7.8 |
| review-rounds | 3 | 7.5 |
| blocking-findings | 4 | 4 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 16875121 | 4.8 |
| cost | 6.181611 | 4.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Scanning original whitespace but masked
punctuation and blank lines preserves prose boundaries and the real byte count, with all three examples tested across
all three outputs and both guides updated. The Code branch emits silence on both sides, but the caret tests do not
establish that one sentence survives two adjacent spans with consecutive silences.

The code is easy to read and to change, and its tests are to the point: The scanner explains why it uses two views of
the text, skips copying plain prose and keeps the existing blank-line check. The multibyte and whitespace tests isolate
subtle cases, though the long comma fixture is repeated across tests.

The change follows the conventions of the code around it, in its code and in its tests: Code marks are collected
alongside number marks in the same offset loop, and codeWordsOf delegates to the existing wordsOf helper. The
descriptive JUnit tests reuse segmentsOf, sentencesIn, heard and caretIn with concrete expected text.

