# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: opus-5-5-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.8 | opus-5-5-r4 |
| 2 | 9.5 | astra-r4 |
| 3 | 9.2 | sol-r4 |
| 4 | 9.1 | sonnet-5-6-r4 |
| 5 | 8.5 | opus-5-6-r4, fable-r4 |
| 7 | 7.9 | sonnet-5-5-r4 |

## Without each criterion

* Without `open-findings`: opus-5-5-r4
* Without `checks`: opus-5-5-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-5-r4, astra-r4
  (differs from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-5-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-5-r4

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
* Re-weighted from the report:
  .variants/0049-punctuation-in-inline-code-cuts-the-sentence/scores-2026-12-24T054129.989Z.json
* The variants were cut from: eb18c88a9e7c63c90c9d2fcb184ad30dd181fb02

## Weights

* time: 0
* review-rounds: 0
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 0
* cost: 0
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | opus-5-5-r4, opus-5-6-r4, sol-r4, fable-r4, sonnet-5-5-r4, sonnet-5-6-r4, astra-r4 | - |
| 2 | yes | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 3 | yes | opus-5-5-r4, sonnet-5-6-r4 | sonnet-5-5-r4, opus-5-6-r4, fable-r4 |
| 4 | no | opus-5-5-r4, sonnet-5-5-r4 | - |
| 5 | no | opus-5-5-r4 | sonnet-5-5-r4 |
| 6 | yes | opus-5-5-r4, opus-5-6-r4, fable-r4, sonnet-5-5-r4, sonnet-5-6-r4 | - |
| 7 | no | opus-5-5-r4, fable-r4, sonnet-5-5-r4, sonnet-5-6-r4 | - |
| 8 | yes | opus-5-5-r4 | sol-r4 |
| 9 | yes | opus-5-5-r4 | - |
| 10 | no | opus-5-5-r4 | - |
| 11 | no | opus-5-6-r4 | - |
| 12 | yes | opus-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, fable-r4 |
| 13 | no | sol-r4 | - |
| 14 | yes | sol-r4 | - |
| 15 | no | sonnet-5-5-r4 | - |
| 16 | yes | sonnet-5-5-r4 | - |
| 17 | no | sonnet-5-5-r4 | - |
| 18 | no | sonnet-5-5-r4 | sonnet-5-6-r4 |
| 19 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 20 | yes | astra-r4 | - |
| 21 | no | astra-r4 | - |

### Case 1

Problem: Masking leading whitespace in inline code hides the sentence boundary at a prose full stop immediately before
the span, merging highlights and moving the caret start back.

* Reported on opus-5-5-r4: `S1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S1` in review-2026-12-24T041940Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S1` in review-2026-12-24T052650Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-24T041809Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `S1` in review-2026-12-24T050120Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The scan locates whitespace in the original text and checks the preceding period in forCuts. The Next
  tests cover both consumers.
* sonnet-5-5-r4: absent. The fill starts at the first non-space, so the scanner can see the period before the spaces in
  the First. example.
* sonnet-5-6-r4: absent. withCodeAsAWord uses a no-break space for code whitespace, which isWhitespace recognizes. The
  Then tests cover the range and the start.
* opus-5-5-r4: absent. codeAsLetters maps spaces to an em space, still recognized by isWhitespace. The Stop. test
  separates the ranges and expects the caret reading to start at x.
* opus-5-6-r4: absent. withLettersForTheCode fills from the first non-whitespace character, leaving the spaces before
  Next command visible after the prose period.
* astra-r4: absent. When cutting sentences, separators is the original text, so the scanner sees the leading space after
  Stop. even though boundaries masks the code.
* fable-r4: absent. withCodeAsLetters masks only from the first through the last non-space. The leading spaces before
  Then still separate the sentences.

### Case 2

Problem: With two code spans separated only by Markdown formatting, consecutive silences stop the caret's block search
even though the highlight covers both spans and the surrounding sentence.

* Reported on opus-5-5-r4: `S2` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: present. The parser still surrounds both literals with pauses. Passing marks to sentencesOf does not recover
  the earlier words omitted by the unchanged partsOfTheBlock.
* sonnet-5-5-r4: present. Only the literal gains a mark between the two silence entries. Neither the caret path nor the
  one-silence traversal is changed.
* sonnet-5-6-r4: present. wordsOfInlineCode retains a pause on each side, and partsOfTheBlock still bridges only one.
  The caret can therefore start at the second span.
* opus-5-5-r4: absent. nextWordsOfTheBlock skips a run of PlacedSilence in either direction before checking the block.
  The caret test after bold-separated spans expects Use.
* opus-5-6-r4: present. Both pauses around each Code remain, and Sentences.kt changes only sentenceStartsOf. The
  original one-silence search still stops between adjacent spans.
* astra-r4: present. The sentence scan changes after block collection, but nothing joins the caret's block across the
  consecutive trailing and leading code pauses.
* fable-r4: present. The changes to Sentences.kt start after the block search. It still cannot cross the two pauses left
  by formatting alone between code spans.

### Case 3

Problem: A whitespace-only code span between two soft line breaks is mistaken for a blank line, splitting one
paragraph's sentence and advancing the caret start.

* Reported on opus-5-5-r4: `S3` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-24T042545Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Although whitespace positions come from the original text, holdsABlankLine receives maskedWhiteSpace
  with letters between the breaks.
* sonnet-5-5-r4: present. The helper returns from the iteration without masking an all-space mark, and the blank-line
  check sees the original run of breaks and spaces.
* sonnet-5-6-r4: absent. The blank-line check uses seenByTheCuts, where no-break spaces interrupt the blank line. The
  First and Next tests check the range and caret.
* opus-5-5-r4: absent. holdsABlankLine receives the searched copy with em spaces interrupting the two breaks. The Run
  the command tests cover both effects.
* opus-5-6-r4: present. For all-space code firstLetter defaults to mark.end, so the fill is empty. The two breaks and
  intervening spaces reach holdsABlankLine unchanged.
* astra-r4: absent. The sentence scan finds the run in separators but passes a substring of boundaries to
  holdsABlankLine, with code spaces replaced by letters.
* fable-r4: present. The firstOrNull lookup continues to the next mark when the code is all spaces. That leaves a
  blank-looking line in marks for holdsABlankLine.

### Case 4

Problem: The checked test plan does not match the tests: it omits the trailing comma in the selected piece and, in one
report, describes separate caret tests where the checks were grouped.

* Reported on opus-5-5-r4: `P1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The clipping test includes the comma, but the diff omits the plan against which to compare it.
* sonnet-5-5-r4: not-judged. The final diff shows three independent caret tests and the trailing comma. It cannot show
  whether the checked plan agrees.
* sonnet-5-6-r4: not-judged. The selection test expects the comma, but the unit's test plan is outside the diff.
* opus-5-5-r4: not-judged. The test expects two. three, but the checked selection task in plan.md is excluded.
* opus-5-6-r4: not-judged. The selection assertion includes the comma and the caret cases are separate. The task wording
  is not supplied.
* astra-r4: not-judged. The assertion includes the comma despite the selection ending before it. The planned expectation
  is not visible.
* fable-r4: not-judged. The tests show the selected piece and individual caret cases, not what the checked tasks say.

### Case 5

Problem: Pairing piece and highlight assertions in one test per observed input lets the first failure suppress the other
pre-fix result.

* Reported on opus-5-5-r4: `P2` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The three shared examples each feed two independent tests, including separate piece and sentence tests
  for periods.
* sonnet-5-5-r4: present. Each observed example checks sentencesIn before piecesGiven in one method. A pre-fix sentence
  failure for a.b. c prevents its failing piece assertion from running, and the isReady? piece guard is also skipped.
* sonnet-5-6-r4: absent. Each observed example has a CutsNoPiece or CutNoPiece test separate from the sentence test.
* opus-5-5-r4: absent. Each of questionMarkInCode, fullStopInCode and commasInLongCode has a separate test for each cut.
* opus-5-6-r4: absent. Separate test methods check piecesIn and sentencesIn for each of the three inputs.
* astra-r4: absent. The call, use and write inputs each have independent piece and sentence tests.
* fable-r4: absent. All three piece assertions run in different test methods from their corresponding sentence
  assertions.

### Case 6

Problem: Joining words and assembling a block independently implement the same translation of both code-mark endpoints
by the preceding text length.

* Reported on opus-5-5-r4: `C1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `C1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `C1` in review-2026-12-24T052650Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `C1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-24T041809Z-openai-gpt-6.2-sol.md
* sol-r4: absent. CodeMark.shiftedBy implements the offset change once and both joins use it.
* sonnet-5-5-r4: absent. The two callers supply their prefix lengths to the same CodeMark.shiftedBy method.
* sonnet-5-6-r4: absent. CodeMark.after owns the arithmetic for both more.code and part.code.
* opus-5-5-r4: absent. Both plus and sentenceStartsOf delegate the endpoint additions to CodeMark.shiftedBy.
* opus-5-6-r4: absent. Both maps call shiftedBy, with text.length for concatenation and passed for block assembly.
* astra-r4: absent. The map in plus and mapTo in sentenceStartsOf both call shiftedBy.
* fable-r4: absent. CodeMark.shifted is shared by concatenation, sentence assembly and slicing.

### Case 7

Problem: The plan's masking description still says every code character becomes a letter, contradicting the scanner's
treatment of whitespace and the updated work on the leading-space boundary.

* Reported on opus-5-5-r4: `P3` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `P1` in review-2026-12-24T053336Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P3` in review-2026-12-24T040915Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-24T042545Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The code explains the use of original whitespace with masked punctuation, but the plan is not
  included.
* sonnet-5-5-r4: not-judged. Both source comments now mention leading whitespace. The plan's wording and inclusion of
  the two regression cases cannot be checked.
* sonnet-5-6-r4: not-judged. The helper documents no-break spaces, but neither the approach nor the added task is
  available for comparison.
* opus-5-5-r4: not-judged. The scanner comment describes em-space masking and the leading-space exception, but the
  plan's approach and tasks are omitted.
* opus-5-6-r4: not-judged. The helper explains that initial whitespace stays. There is no plan text to check against
  that rule.
* astra-r4: not-judged. The source distinguishes sentence separators from engine separators. The corresponding plan is
  excluded.
* fable-r4: not-judged. The source describes both whitespace edges. The diff cannot show whether the approach and the
  task agree with that description.

### Case 8

Problem: Independent piece and sentence tests in ReadingSegmentsTest define the same Markdown input twice, allowing the
two checks to drift apart.

* Reported on opus-5-5-r4: `C2` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* sol-r4: present. The three observed examples use shared constants, but the separate piece and sentence tests for the
  item number each define the identical Markdown 1. `foo? bar` is it. Next. locally.
* sonnet-5-5-r4: absent. Both assertions use the same local markdown value in each example, so there is no second input
  definition.
* sonnet-5-6-r4: absent. The piece and sentence methods refer to the same three class properties for their Markdown.
* opus-5-5-r4: absent. The paired tests use questionMarkInCode, fullStopInCode and commasInLongCode rather than separate
  definitions.
* opus-5-6-r4: absent. shortCall, codeOfTwoSentences and longCall are defined once and reused by the paired tests.
* astra-r4: absent. The pairs use shared call, use and write properties rather than copying the input literals.
* fable-r4: absent. The independent tests reuse codeWithAQuestionMark, codeWithAFullStop and longCodeWithCommas.

### Case 9

Problem: ReadingSegmentsTest copies the reusable selecting helper from PartOfTheFileTest, leaving two definitions of how
to select from one word through the next.

* Reported on opus-5-5-r4: `C3` in review-2026-12-24T050647Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. The clipping test builds a single Selection from the literal words, not a second helper taking
  from and to.
* sonnet-5-5-r4: not-applicable. There is no new selecting function, only a fixture-specific Selection expression.
* sonnet-5-6-r4: not-applicable. The selection is local to one test and no reusable selection helper is added.
* opus-5-5-r4: absent. The private helper is removed from PartOfTheFileTest and a single selecting function is supplied
  in test fixtures.
* opus-5-6-r4: not-applicable. The selection test uses fixed offsets for two and three directly, without introducing a
  reusable selecting helper.
* astra-r4: not-applicable. The test uses the position of the comma as an explicit endpoint and introduces no two-word
  helper.
* fable-r4: not-applicable. The test constructs its Selection inline and defines no general word-selection helper.

### Case 10

Problem: A test helper that extracts spoken texts is also named piecesOf, making it hard to distinguish from the
production cutter in the same test class.

* Reported on opus-5-5-r4: `C4` in review-2026-12-24T050647Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The extractor for ReadingSegments is named piecesIn.
* sonnet-5-5-r4: absent. The test helper is named piecesGiven.
* sonnet-5-6-r4: absent. The extractor is piecesIn, leaving piecesOf for the production call in the byte-count test.
* opus-5-5-r4: absent. The extractor is named spokenTextsOf.
* opus-5-6-r4: absent. The Markdown-to-pieces helper is named piecesIn.
* astra-r4: absent. The helper that maps spoken Words to text is called piecesIn.
* fable-r4: absent. The spoken-text helper is piecesIn, distinct from piecesOf.

### Case 11

Problem: The plan's documentation wrapping task omits the requirement number R5.

* Reported on opus-5-6-r4: `P1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The supplied files do not show whether a wrapping task exists or names R5.
* sonnet-5-5-r4: not-judged. The README and guide edits do not establish the wording of the plan's wrapping task.
* sonnet-5-6-r4: not-judged. The diff omits plan.md and its task annotations.
* opus-5-5-r4: not-judged. The documentation changes are shown, but the wrapping task is not.
* opus-5-6-r4: not-judged. The diff shows Markdown rewrapping, not the task's requirement annotation in plan.md.
* astra-r4: not-judged. The presence of the R5 edits does not show how a wrapping task was labeled.
* fable-r4: not-judged. The plan is excluded, so the requirement numbers on its tasks cannot be checked.

### Case 12

Problem: New lines in TextPieces.kt exceed the file's 120-character convention.

* Reported on opus-5-6-r4: `C2` in review-2026-12-24T043144Z-claude-opus-5-5.md
* sol-r4: absent. The longest added TextPieces.kt line is 117 characters.
* sonnet-5-5-r4: present. The scanner and clause comments add lines of 122, 127 and 122 characters.
* sonnet-5-6-r4: present. The piecesOf and withCodeAsAWord comments each add a 122-character line and a 121-character
  line.
* opus-5-5-r4: present. Four added comment lines measure 122, 121, 122 and 121 characters, including the first two lines
  above piecesOf.
* opus-5-6-r4: absent. The comments and clause condition are split across lines. The longest addition is 119 characters.
* astra-r4: absent. No added line in TextPieces.kt exceeds 115 characters.
* fable-r4: present. The single line combining cutsAtClauses, endsAClause and isLongEnoughForAClause is 130 characters.

### Case 13

Problem: The comment on PlacedWords.slice loses the exclusive end of the range and leaves unclear that partially
included number marks are dropped.

* Reported on sol-r4: `C1` in review-2026-12-24T041018Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment states that end is excluded and only number marks wholly within the slice are kept.
* sonnet-5-5-r4: absent. The comment defines the half-open slice and limits number marks to those lying within it.
* sonnet-5-6-r4: absent. The comment keeps the range definition and distinguishes contained number marks from clipped
  code marks.
* opus-5-5-r4: absent. The comment retains the exclusive end and says the number marks are those that lie within the
  characters, contrasting them with partial code marks.
* opus-5-6-r4: absent. The comment preserves the original range and containment rule and contrasts it with clipping
  code.
* astra-r4: absent. The comment explicitly excludes end and requires number marks to lie wholly within the slice.
* fable-r4: absent. The original exclusive-end and number-containment wording remains before the code-mark explanation.

### Case 14

Problem: The final sentence of the slice comment ends with a full stop, contrary to the surrounding comment style in
PlacedPart.kt.

* Reported on sol-r4: `C2` in review-2026-12-24T041451Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The period after 'slice' separates sentences. The comment ends in 'inside inline code' without a full
  stop.
* sonnet-5-5-r4: absent. The final words 'inside the code' have no trailing period.
* sonnet-5-6-r4: absent. The last line ends in 'inside code' without a full stop.
* opus-5-5-r4: absent. The final line ends in 'inside the code' without punctuation.
* opus-5-6-r4: absent. The comment ends in 'inside the code' with no final full stop.
* astra-r4: absent. Only the first sentence ends with a period. The last line ends in 'must survive'.
* fable-r4: absent. The last line ends in 'inside inline code' without punctuation.

### Case 15

Problem: The implementation's verification entry overstates model coverage by counting skipped model-gated aligner tests
as opt-in skips.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The implementation run and the record of model coverage are not supplied.
* sonnet-5-5-r4: not-judged. The plan, record and original implementation test results are excluded, so their agreement
  cannot be verified.
* sonnet-5-6-r4: not-judged. The diff does not contain model availability, test results or the verification entry.
* opus-5-5-r4: not-judged. Neither the implementation's test report nor its verification entry is in the diff.
* opus-5-6-r4: not-judged. The supplied code cannot show which model tests ran or how the record described skips.
* astra-r4: not-judged. The code changes do not establish which tests were skipped or what the record claims.
* fable-r4: not-judged. Neither the implementation's aligner results nor the log entry can be checked in this diff.

### Case 16

Problem: The change to sentence-boundary behavior and the independent code-mark translation refactor were put in the
same commit.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-24T040915Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The combined source changes cannot establish the history of the shift helper and the whitespace
  scan.
* sonnet-5-5-r4: not-judged. The aggregate diff cannot show which edits shared a commit or any recorded exception.
* sonnet-5-6-r4: not-judged. The final code shows after and the whitespace handling, not the commits that introduced
  them.
* opus-5-5-r4: not-judged. The cumulative diff shows both changes but no commit boundaries.
* opus-5-6-r4: not-judged. The diff does not show whether shiftedBy and the leading-space behavior landed separately.
* astra-r4: not-judged. The diff contains no commit-by-commit breakdown of the helper and boundary changes.
* fable-r4: not-judged. No individual commits are supplied for shifted and the scanner changes.

### Case 17

Problem: The caret tests assert booleans instead of the heard text, and the leading-whitespace regression can pass when
reading starts too late.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-24T045918Z-claude-opus-5-5.md
* sol-r4: absent. The tests assert complete text, including 'Next| then wait.' for the prose period.
* sonnet-5-5-r4: absent. All four assertions compare the full heard text. The boundary test requires 'next| continues.', not merely the absence of First.
* sonnet-5-6-r4: absent. The tests compare strings. Even after trimStart the boundary assertion requires 'Then| go.', rejecting a later start.
* opus-5-5-r4: absent. The tests compare strings from heard, including the exact start 'x| Carry on.'.
* opus-5-6-r4: absent. The observed examples compare complete readings and the boundary test expects 'Next command| finishes.'.
* astra-r4: absent. The tests compare heard text directly and require 'next| Then go.' for the leading-space case.
* fable-r4: absent. The caret assertions compare the heard strings, with 'Then| go.' required after the boundary.

### Case 18

Problem: The guide's new inline-code sentence has a very short interior line between long lines, making the Markdown
source unnecessarily ragged.

* Reported on sonnet-5-5-r4: `C4` in review-2026-12-24T045918Z-claude-opus-5-5.md
* sol-r4: absent. The addition starts on a new line and runs through 'too long for' before its short final line.
* sonnet-5-5-r4: absent. The continuation now runs from 'character inside the code' through 'too long for', leaving no
  short interior line.
* sonnet-5-6-r4: present. The first line ends in 'A', the next contains only 'character', and the rest of the sentence
  occupies a long third line.
* opus-5-5-r4: absent. The continuation runs through 'too long for'; only the last line is short.
* opus-5-6-r4: absent. The inline-code entry has a full continuation followed by the final 'one piece.', not an isolated
  interior fragment.
* astra-r4: absent. The continuation fills the line through 'one', with only the final word on the last line.
* fable-r4: absent. The middle line runs from 'character' through 'too long'. Only the closing phrase occupies a short
  line.

### Case 19

Problem: The tests do not detect a missing code-mark shift in PlacedWords.plus because the numbered-item example's
punctuation is still covered by an unshifted mark.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-24T043352Z-anthropic-claude-opus-5-5.md
* sol-r4: present. Both numbered-item tests use foo? bar. Neither puts punctuation past the unshifted mark's end, so
  both miss the offset error.
* sonnet-5-5-r4: present. The numbered-item checks use only foo? bar, so an unshifted eight-character mark still hides
  the question mark after the number.
* sonnet-5-6-r4: absent. theCodeOfAnItemIsPassedOverAfterItsNumber uses a? b. Its question mark is at joined index 4,
  outside [0,4) without the shift, and the test checks both cuts.
* opus-5-5-r4: present. The only numbered-code test puts the question mark of foo? bar at joined index 6, still inside
  the unshifted interval [0,8).
* opus-5-6-r4: present. The numbered-item fixture uses foo? bar. Its question mark remains masked without the
  three-character shift; the direct clause test bypasses plus.
* astra-r4: present. The only item-number case uses foo? bar, where the three-character prefix still leaves the question
  mark within the original eight-character interval.
* fable-r4: present. The item test uses foo? bar, whose question mark at index 6 remains covered by the first eight
  characters. The byte-count test supplies a mark directly.

### Case 20

Problem: The piecesOf comment drops the reason for choosing sentence, clause and block boundaries: the engine may pause
there anyway.

* Reported on astra-r4: `C1` in review-2026-12-24T045325Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The original opening about natural engine pauses remains in the context above the new lines.
* sonnet-5-5-r4: absent. The original rationale remains above the added description of code and the piece limit.
* sonnet-5-6-r4: absent. The rewritten comment retains the pause rationale before stating the inline-code rule.
* opus-5-5-r4: absent. The revised opening still explains that the engine may pause at the chosen boundaries.
* opus-5-6-r4: absent. The first line preserves 'where the engine may pause anyway' before describing inline code.
* astra-r4: absent. The comment opens with 'Cuts the text where the engine may pause anyway' and then explains the byte
  limit.
* fable-r4: absent. The explanation of engine pauses stays at the start of the comment.

### Case 21

Problem: The slice comment explains number marks but omits why a code mark overlapping only part of the selection must
be clipped and retained.

* Reported on astra-r4: `C2` in review-2026-12-24T045325Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The second line explicitly links clipping to a selection starting or ending inside inline code.
* sonnet-5-5-r4: absent. The added sentence explains that the code mark is cut to the characters because a selection can
  end or begin inside it.
* sonnet-5-6-r4: absent. The comment names code-mark clipping and gives selection boundaries inside code as the reason.
* opus-5-5-r4: absent. The comment says the overlapping part survives because a selection can start or end inside code.
* opus-5-6-r4: absent. The comment contrasts clipping inline-code marks with number containment and explains selection
  endpoints.
* astra-r4: absent. The comment explicitly says that even a partial code mark must survive when a selection starts or
  ends inside code.
* fable-r4: absent. The comment explains why the portion of a code mark within the selection is kept.

## Variant sol-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r4
* Last commit: 3644ce2aa33a7dedb82ded65d834747d0908677b
* Letter: C
* Total: 9.2
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1681 | 9.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 11334413 | 8.1 |
| cost | 3.294873 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 10 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff protects both cuts, preserves
original bytes and prose separators, updates both documents and tests all nine reported outcomes separately. Each Code
node still contributes a silence on both sides, and the fix only handles parts already grouped into a block, leaving
caret continuity across adjacent formatted code spans unaddressed.

The code is easy to read and to change, and its tests are to the point: CodeMark.withinSlice makes the overlap and
rebasing rules explicit, and the mask uses a single fill per span with a fast path for prose. The tests isolate each
cut, share the exact regression inputs and check both sides of prose punctuation.

The change follows the conventions of the code around it, in its code and in its tests: The range model, offset loop and
descriptive JUnit methods fit the surrounding code. The shared inputs are package-visible constants in
ReadingSegmentsTest.kt used by PartOfTheFileTest, unlike the class-local test helpers shown nearby.


## Variant sonnet-5-5-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r4
* Last commit: ec8afd9e62c4c32b1bfee6684a378ad36e2db7ce
* Letter: E
* Total: 7.9
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2311 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 9634910 | 9.6 |
| cost | 3.538686 | 9.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts receive code marks, both
documents state the rule and all three examples have assertions. An all-space span escapes masking and can form a false
blank line between soft breaks, and the failing sentence assertion for a.b. c prevents its piece assertion from running
before the fix.

The code is easy to read and to change, and its tests are to the point: The no-code fast path and shared masking helper
are compact, but looked and text are easy to interchange in endsALongEnoughClause. Several tests recompute segments for
the same input and combine distinct failures, and the limit test checks only the first piece's length and last character
rather than the complete output.

The change follows the conventions of the code around it, in its code and in its tests: The new range follows NumberMark
and the tests use the established heard, caretIn and sentencesIn idioms. The long comma example in PartOfTheFileTest
repeats the entire invocation in a single oversized assertion rather than using the short named code value already used
in ReadingSegmentsTest.


## Variant sonnet-5-6-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r4
* Last commit: e8f96760e1e02b106a6ccf8249eeef9e4bebb7c4
* Letter: F
* Total: 9.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2512 | 6.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11839093 | 7.8 |
| cost | 4.149954 | 7.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the nine reported
outcomes independently, documents both cuts and explicitly guards whitespace-only code, original UTF-8 lengths and the
engine limit. The masking applies only to already grouped block parts and does not address the consecutive silences
produced by adjacent formatted code spans on the caret path.

The code is easy to read and to change, and its tests are to the point: The dedicated wordsOfInlineCode helper and the
short numbered-item example make the offset rule clear. However, withCodeAsAWord builds a copy even for plain prose, and
the two numbered-item tests exercise essentially the same behavior when the shorter case already detects a missed shift.

The change follows the conventions of the code around it, in its code and in its tests: The range metadata and
descriptive JUnit tests fit the surrounding Kotlin, including reuse of the caret and highlight helpers. The direct
piecesOf byte-length test in ReadingSegmentsTest bypasses the segment-level setup used by its neighbors.


## Variant opus-5-5-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r4
* Last commit: d98802e2becbc29f1c1e049c755eba0a98910fad
* Letter: A
* Total: 9.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2882 | 5.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13340004 | 6.9 |
| cost | 6.007904 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use shifted, clipped code
marks while the original text still supplies the engine bytes. The two documentation updates and independent tests cover
all three examples, and the caret tests show why block traversal must cross consecutive silences between formatted code
spans.

The code is easy to read and to change, and its tests are to the point: The tests isolate each reported cut and exercise
selections, numbered items, adjacent spans and whitespace-only code. The em-space substitution is explained and tested,
but it makes the masking helper depend on the precise whitespace rules of holdsABlankLine.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open range convention, and sentenceStartsOf shifts both in the same loop. The tests reuse heard, caretIn and
sentencesIn, and move the existing selecting helper unchanged into a shared fixture.


## Variant opus-5-6-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r4
* Last commit: 07124e580ffff46d9faec97551b929b94ecfd217
* Letter: B
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1601 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9221796 | 10 |
| cost | 4.731101 | 7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The three examples have independent
piece, sentence and caret tests, both documents state the rule, and byte counting uses the original text. However,
withLettersForTheCode leaves an all-space span unchanged, so a line containing only that span between two soft breaks
can still look like a blank line and split the sentence.

The code is easy to read and to change, and its tests are to the point: Separating endsAClause from the byte check makes
the two inputs clear, and the multibyte test directly guards that distinction. The masking helper copies even unmarked
prose, and the long invocation is repeated in full across inputs and assertions.

The change follows the conventions of the code around it, in its code and in its tests: The mark and its offsets follow
the existing PlacedWords and NumberMark pattern. Descriptive JUnit tests use the existing caret and sentence helpers,
with the direct byte-count check in TextPiecesTest.


## Variant astra-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r4
* Last commit: 587a3137f7f49960af69b501e7b3d96277456088
* Letter: G
* Total: 9.5
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1590 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 9263458 | 10 |
| cost | 4.789046 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change protects punctuation and
closers, keeps byte counting on the actual text and covers the three examples and both documentation sites. Each Code
still adds two surrounding silences, and the sentence change only processes already grouped parts, leaving the caret
case across adjacent formatted spans unaddressed.

The code is easy to read and to change, and its tests are to the point: Range clipping and masking are short and
explicit, and the leading-space test checks both the exact engine pieces and the highlight. Using cutsAtClauses to also
select the whitespace source couples two policies that the flag's name does not convey.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows the existing
half-open number marks and travels through the same join and slice operations. The tests keep private example values
beside related cases and use the existing caret, segment and sentence helpers with descriptive method names.


## Variant fable-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r4
* Last commit: 2018f4615f442076a4b9c4a90ca7d671fec89cee
* Letter: D
* Total: 8.5
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1550 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 12171509 | 7.6 |
| cost | 7.583442 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The two documentation changes and
separate regressions cover the reported cuts, including prose punctuation and the byte limit. In withCodeAsLetters, the
early continue for an all-whitespace span lets two surrounding line breaks form an apparent blank line, so the highlight
and caret can still split there.

The code is easy to read and to change, and its tests are to the point: The clause predicate and original-byte check are
easy to distinguish, and the tests check multibyte text, double backticks and exact engine pieces. Finding both the
first and last non-space characters adds a second scan even though trailing spaces after a masked letter cannot expose
punctuation.

The change follows the conventions of the code around it, in its code and in its tests: The half-open CodeMark, default
empty list and offset accumulation closely follow the neighboring number handling. The integration tests use existing
segment and caret helpers, and the byte-specific assertion sits beside the other clause tests in TextPiecesTest.

