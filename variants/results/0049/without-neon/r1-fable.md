# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: fable-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.4 | fable-r1 |
| 2 | 8 | opus-5-6-r1 |
| 3 | 7.8 | sol-r1, sonnet-5-5-r1 |
| 5 | 7.6 | sonnet-5-6-r1, astra-r1 |
| 7 | 7.4 | opus-5-5-r1 |

## Without each criterion

* Without `time`: fable-r1
* Without `review-rounds`: fable-r1
* Without `open-findings`: sonnet-5-5-r1 (differs from the recommended)
* Without `checks`: fable-r1
* Without `tokens`: fable-r1
* Without `cost`: fable-r1
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r1 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: fable-r1
* Without `The change follows the conventions of the code around it, in its code and in its tests`: fable-r1

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
* The variants were cut from: eb18c88a9e7c63c90c9d2fcb184ad30dd181fb02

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
| 1 | yes | opus-5-5-r1, sonnet-5-5-r1, sol-r1, astra-r1, fable-r1, sonnet-5-6-r1, opus-5-6-r1 | - |
| 2 | yes | fable-r1, opus-5-6-r1 | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1 |
| 3 | yes | opus-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 4 | yes | opus-5-5-r1, sonnet-5-5-r1, fable-r1, sonnet-5-6-r1, opus-5-6-r1 | - |
| 5 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 6 | yes | sonnet-5-5-r1, sol-r1 | sonnet-5-5-r1, astra-r1 |
| 7 | yes | sonnet-5-5-r1 | - |
| 8 | yes | sonnet-5-5-r1 | - |
| 9 | no | opus-5-5-r1, sonnet-5-5-r1, opus-5-6-r1 | - |
| 10 | no | astra-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, fable-r1 |
| 11 | no | astra-r1 | - |
| 12 | no | sonnet-5-5-r1 | - |
| 13 | no | opus-5-5-r1 | - |
| 14 | no | fable-r1 | sonnet-5-6-r1, opus-5-6-r1 |
| 15 | no | sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 16 | no | sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 17 | no | opus-5-5-r1 | - |
| 18 | no | sonnet-5-5-r1 | - |
| 19 | no | sonnet-5-5-r1 | - |
| 20 | no | sol-r1 | - |

### Case 1

Problem: A sentence end in the prose directly after inline code no longer ends the sentence when the next inline code
starts with white space, with or without other characters after it: the white space of the code is hidden from the cut,
so the highlight covers both sentences as one and a reading from the caret starts too early.

* Reported on opus-5-5-r1: `S1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* Reported on sol-r1: `S1` in review-2026-12-23T131614Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-23T133749Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S1` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S2` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `withCodeAsWords` keeps the leading white space of a span for the sentence cut when `endsASentence`
  holds directly before the span, and tests cover the span led by a space and the span of a space only, for the
  sentences and the caret.
* sonnet-5-5-r1: absent. `withCodeAsLetters` fills from the first character that is no white space, and nothing for code
  of white space only, so both shapes keep the cut. Sentence and caret tests cover `` ` ` `` and `` ` --help` ``.
* sonnet-5-6-r1: absent. `withCodeAsLetters` turns only the characters of the code that are no white space into letters,
  so white space at the start of a span still lets the sentence end before it cut. A sentence test covers the span of
  white space only.
* opus-5-5-r1: absent. `withTheCodeAsLetters` masks only from the first to the last character of the code that is no
  white space and skips code of white space only, so the white space a span starts with still ends the sentence before
  it. Tests for the sentences and the caret cover it.
* opus-5-6-r1: absent. `withCodeAsLetters` takes the leading white space of a span for a no-break space, which
  `isWhitespace` counts, so the sentence end before it cuts. Sentence and caret tests cover it.
* astra-r1: absent. `withCodeAsWords` skips the leading white space of each mark before filling, so the full stop before
  `` ` Next` `` ends the sentence. A sentence test and a caret test cover it.
* fable-r1: absent. `withCodeAsLetters` writes the leading white space of a span as a no-break space, which is still
  white space to the cut, so the sentence end before it cuts. Sentence and caret tests cover it.

### Case 2

Problem: Inline code of white space only on a line of its own, between two soft line breaks of one paragraph, is taken
for a blank line: its white space is left as it is for the cut, the two line breaks around it become one run, and the
sentence is cut in two for the highlight and for the start from the caret.

* Reported on fable-r1: `S2` in review-2026-12-23T142024Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S3` in review-2026-12-23T134526Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The leading white space of a span is kept only when a sentence end stands directly before the span.
  After a soft line break it is masked as letters, so the two line breaks are not joined.
* sonnet-5-5-r1: present. For code of white space only `firstNotWhiteSpace` is `mark.end`, so nothing is filled, as the
  comment says, and the space joins the two line breaks into one run given to `holdsABlankLine`.
* sonnet-5-6-r1: present. `withCodeAsLetters` leaves all white space of the code as it is, and the scan and
  `holdsABlankLine` use the text itself, so a span of a space between two line breaks gives one run with both line
  breaks.
* opus-5-5-r1: present. `withTheCodeAsLetters` skips a mark that holds no character but white space (`?: continue`), so
  the space stays a space in the copy and joins the two line breaks into one run that `holdsABlankLine` is given. No
  test covers the case.
* opus-5-6-r1: absent. Leading white space of code becomes `WHITE_SPACE_FOR_CODE`, a no-break space never part of a
  blank line, and `inlineCodeOfWhiteSpaceOnALineOfItsOwnIsNoBlankLine` and the matching caret test cover it.
* astra-r1: present. `withCodeAsWords` advances past all leading white space and fills nothing for a span of white space
  only, so its space joins the line breaks around it into one run given to `holdsABlankLine`.
* fable-r1: absent. The white space a span starts with is written as `CODE_WHITE_SPACE`, a no-break space that is no
  part of a blank line, and tests of the paragraph with `` ` ` `` on its own line assert one sentence and the caret
  start.

### Case 3

Problem: A reading from the caret can start in the middle of the sentence the highlight covers when two inline codes
stand in a row, as in `` `x?`*`next`* ``: the search for the parts of the block looks past only one silence, and two
silences lie between the two codes, so the words before the second code are left out.

* Reported on opus-5-6-r1: `S1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: present. `partsOfTheBlock` is not touched, so it still looks past one silence only, and no test has two codes
  in a row.
* sonnet-5-5-r1: present. `partsOfTheBlock` is not touched, so it still looks past one silence only, and no test has two
  codes in a row.
* sonnet-5-6-r1: present. `partsOfTheBlock` is not touched, so it still looks past one silence only, and no test has two
  codes in a row.
* opus-5-5-r1: present. The diff changes only `sentenceStartsOf` and its comment in `Sentences.kt`. `partsOfTheBlock`
  still steps over a single silence, and no test has two codes in a row.
* opus-5-6-r1: absent. `partsOfTheBlock` now steps over every silence in a row through `nextWordsOfTheBlock`, and
  `aCaretAfterTwoInlineCodesInARowStartsAtTheSentenceThatHoldsBoth` asserts the start at `Run`.
* astra-r1: present. `partsOfTheBlock` is not touched, so it still looks past one silence only, and no test has two
  codes in a row.
* fable-r1: present. `partsOfTheBlock` is not touched, so it still looks past one silence only, and no test has two
  codes in a row.

### Case 4

Problem: The shift of a code mark into joined text, adding the length of the text before it to both of its ends, is
written out twice, once where words are joined and once where the sentences of a block are found, instead of in one
place.

* Reported on opus-5-5-r1: `C1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `C1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `C1` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `C1` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `CodeMark.shiftedBy` is the one shift, used by `PlacedWords.plus` and by `sentenceStartsOf`.
* sonnet-5-5-r1: absent. `CodeMark.shiftedBy` is the one shift, used by `PlacedWords.plus` and by `sentenceStartsOf`.
* sonnet-5-6-r1: absent. `CodeMark.shiftedBy` is the one shift, used by `PlacedWords.plus` and by `sentenceStartsOf`.
* opus-5-5-r1: absent. `CodeMark.shiftedBy` is the one shift, used by `PlacedWords.plus` and by `sentenceStartsOf`.
* opus-5-6-r1: absent. `CodeMark.shiftedBy` is the one shift, used by `PlacedWords.plus`, by `slice` and by
  `sentenceStartsOf`.
* astra-r1: absent. `CodeMark.shiftedBy` is the one shift, used by `PlacedWords.plus` and by `sentenceStartsOf`.
* fable-r1: absent. `CodeMark.shifted` is the one shift, used by `PlacedWords.plus` and by `sentenceStartsOf`.

### Case 5

Problem: No test fails when `PlacedWords.plus` leaves the code marks of the joined words unshifted. The only test of
code joined to the number of an item, `` 1. `foo? bar` ``, passes either way, since an unmoved mark still covers the
question mark and the space after it.

* Reported on fable-r1: `C3` in review-2026-12-23T143331Z-anthropic-claude-opus-5-5.md
* sol-r1: present. `codeStartingANumberedItemStaysWholeWithItsNumber` uses `` 1. `foo? bar` `` only. An unshifted mark
  masks `1, foo? ` and gives the same pieces and sentences.
* sonnet-5-5-r1: present. The only test through the join with a number is
  `inlineCodeAfterTheNumberOfAnItemEndsNoSentence` on `` 1. `foo? bar` ``, which an unshifted mark from 0 to 8 also
  satisfies.
* sonnet-5-6-r1: present. `codeThatStartsANumberedItemCutsNoPieceAndEndsNoSentence` uses `` 1. `foo? bar` `` only, and
  the rewritten `theSegmentsAreTheOnesTheServiceCutBefore` takes the same marks on both sides, so neither fails without
  the shift.
* opus-5-5-r1: present. The only test through the join with a number is
  `inlineCodeThatStartsAnItemEndsNoSentenceAndStaysWithItsNumber` on `` 1. `foo? bar` ``, where a mark left at 0 to 8
  still hides the question mark, so it passes without the shift.
* opus-5-6-r1: present. `inlineCodeAfterTheNumberOfAnItemEndsNoSentence` uses `` 1. `foo? bar` `` only, which an
  unshifted mark from 0 to 8 also satisfies.
* astra-r1: present. `codeJoinedToAnItemNumberEndsNoPiece` and `codeJoinedToAnItemNumberEndsNoSentence` use
  `` 1. `foo? bar` `` only, which an unshifted mark from 0 to 8 also satisfies.
* fable-r1: absent. `aSentenceEndAtTheEndOfCodeThatStartsANumberedItemEndsNoPieceAndNoSentence` and
  `aSelectionWithinCodeThatStartsANumberedItemIsOnePieceWithTheNumber` put the sentence end in the last characters of
  the code, which an unshifted mark leaves out.

### Case 6

Problem: `README.md` and `docs/reading-markdown.md`, the Markdown files of the unit's commit, are not wrapped by
`npx agentrite wrap`: only the changed paragraph and entry are wrapped, and lines of both files longer than the width
stay as they were.

* Reported on sonnet-5-5-r1: `C4` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* Reported on sol-r1: `C1` in review-2026-12-23T130837Z-claude-opus-5-5.md
* sol-r1: absent. The diff rewraps both files whole: 22 hunks of the README break its 71 lines over the width, and the
  guide's two over-long lines near line 161 are broken too.
* sonnet-5-5-r1: present. The README diff is one hunk around the changed paragraph, with the tool's short lines only
  there, and the guide's diff holds only the entry. The other over-long lines that the rewrapping diffs show in both
  files are untouched.
* sonnet-5-6-r1: absent. The diff rewraps both files whole: 22 hunks of the README break its 71 lines over the width,
  and the guide's two over-long lines near line 161 are broken too.
* opus-5-5-r1: absent. The diff rewraps both files whole: 22 hunks of the README break its 71 lines over the width, and
  the guide's two over-long lines near line 161 are broken too.
* opus-5-6-r1: absent. The diff rewraps both files whole: 22 hunks of the README break its 71 lines over the width, and
  the guide's two over-long lines near line 161 are broken too.
* astra-r1: present. The README diff changes two lines by hand and its own context still shows lines over 120
  characters, as the one that starts `only as a preview`. The guide's diff holds only the entry.
* fable-r1: absent. The diff rewraps both files whole: 22 hunks of the README break its 71 lines over the width, and the
  guide's two over-long lines near line 161 are broken too.

### Case 7

Problem: One commit holds both a change of behavior, where sentences break, and an unrelated refactoring, the one place
for the shift of a code mark, against the rule that a commit does one or the other.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.
* sonnet-5-5-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.
* sonnet-5-6-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.
* opus-5-5-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.
* opus-5-6-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.
* astra-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.
* fable-r1: not-judged. The diff is of the whole change and does not show how it was split into commits.

### Case 8

Problem: The unit's `plan.md` holds a line longer than the wrap width, so `npx agentrite wrap` was not run on it before
its commit.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-5-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-6-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-5-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-6-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.
* astra-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.
* fable-r1: not-judged. `plan.md` is in the unit's directory under `changes/`, which the diff leaves out.

### Case 9

Problem: The piece assertion and the sentence assertion of each of the three sentences of the spec stand in one test, so
that before the fix the first failing assertion keeps the other from running and neither result shows on its own.

* Reported on opus-5-5-r1: `P1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `P1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `P1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. Each of the three sentences has an `IsOnePiece` test and a `DoesNotEndTheSentence` test.
* sonnet-5-5-r1: absent. Each of the three sentences has one test ending in `EndsNoSentence` or `EndNoSentence` and one
  ending in `NotCutIntoPieces`.
* sonnet-5-6-r1: absent. Each of the three sentences has a test of its pieces and one of its sentences, as
  `aFullStopInCodeCutsNoPiece` and `aFullStopInCodeEndsNoSentence`.
* opus-5-5-r1: absent. Each of the three sentences has a test of its pieces and a test of its sentences, six in all, as
  `inlineCodeWithAQuestionMarkIsOnePiece` and `aQuestionMarkInInlineCodeEndsNoSentence`.
* opus-5-6-r1: absent. Each of the three sentences has an `EndsNoPiece` test and an `EndsNoSentence` test.
* astra-r1: absent. Each of the three sentences has a test of its pieces and one of its sentences, as
  `aFullStopInsideCodeEndsNoPiece` and `aFullStopInsideCodeEndsNoSentence`.
* fable-r1: absent. Each of the three sentences has a test of its pieces and one of its sentences, as
  `codeWithAFullStopBeforeASpaceIsOnePiece` and `aFullStopBeforeASpaceInInlineCodeEndsNoSentence`.

### Case 10

Problem: The test of inline code longer than a piece does not show that the cut at the limit falls at white space: its
code repeats `ab, `, so the 400th character is a space and a cut at the limit itself gives the same pieces as one that
backs up to the last white space.

* Reported on astra-r1: `C2` in review-2026-12-23T133036Z-claude-opus-5-5.md
* sol-r1: present. `codePastTheByteLimitIsCutAtWhiteSpace` uses `"ab, ".repeat(150) + "c"` with
  `take(MAXIMUM_PIECE_BYTES)`, which a cut at the limit itself also gives.
* sonnet-5-5-r1: present. `inlineCodeLongerThanThePieceLimitIsCutAtWhiteSpaceInIt` uses `"ab, ".repeat(150) + "c"` and
  cuts at 400, where a space stands, and there is no other limit test.
* sonnet-5-6-r1: present. `codeLongerThanAPieceIsCutAtWhiteSpaceAtTheLimit` uses `"ab, ".repeat(150) + "c"`. A first
  piece of 400 bytes that ends in a space is what a cut at the limit itself gives too.
* opus-5-5-r1: present. `inlineCodeLongerThanAPieceIsCutAtTheLimitAtWhiteSpace` uses `"ab, ".repeat(150) + "c"` and no
  other limit test exists, so the cut at 400 is the same either way.
* opus-5-6-r1: present. `inlineCodeOverTheLimitOfAPieceIsCutAtWhiteSpaceOnlyWhereTheLimitFalls` uses
  `"ab, ".repeat(150) + "c"` with `take(MAXIMUM_PIECE_BYTES)`, which a cut at the limit itself also gives.
* astra-r1: absent. `aLimitInsideACodeWordCutsAtThePrecedingSpace` puts the limit inside a word, `abcd, ` 66 times and
  then `abcdefgh`, so only a cut that backs up to the space passes.
* fable-r1: present. `codeLongerThanAPieceIsCutOnlyAtTheLimitAndThereAtWhiteSpace` uses `"ab, ".repeat(150) + "c"`, and
  its first piece of exactly 400 bytes is what a cut at the limit itself gives too.

### Case 11

Problem: The sample sentences that the tests share are constants named after the first word of each sentence, such as
`CALL`, `USE` and `WRITE`, visible to the whole test package, so the names read as verbs and say nothing of what the
sentences hold.

* Reported on astra-r1: `C1` in review-2026-12-23T133036Z-claude-opus-5-5.md
* sol-r1: absent. The shared sentences are private members named for their punctuation, as `codeEndingInAQuestionMark`
  and `codeWithAFullStopAndASpace`.
* sonnet-5-5-r1: absent. The shared sentences are private members of the test class named for what they hold,
  `callIsReady`, `useAB` and `writeLongCode`.
* sonnet-5-6-r1: absent. The shared sentences are private members named for what they hold, `codeEndingAQuestion`,
  `codeHoldingAFullStop` and `codeHoldingCommas`.
* opus-5-5-r1: not-applicable. The tests write each sentence out as a literal in the test that uses it and declare no
  shared constant for them.
* opus-5-6-r1: not-applicable. The tests write each sentence out as a literal in the test that uses it and declare no
  shared constant for them.
* astra-r1: absent. The constants are `QUESTION_MARK_IN_CODE`, `FULL_STOP_IN_CODE`, `COMMAS_IN_LONG_CODE` and
  `PROSE_PERIOD_BEFORE_CODE_SPACE`, and the argument list they share is private to its file.
* fable-r1: absent. The shared sentences are private members named for what they hold, `codeWithAQuestionMark`,
  `codeWithAFullStop` and `longCodeWithCommas`.

### Case 12

Problem: The caret tests of a sentence end before inline code that starts with white space assert too little: only that
the reading does not start at the first word of the line, or only its last part, where the exact reading could be
asserted, so they would also pass on a wrong start.

* Reported on sonnet-5-5-r1: `C5` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. Both caret tests of the boundary assert the reading exactly, `--help? now| Then go.` and `Then go.`.
* sonnet-5-5-r1: absent. Both caret tests of the boundary assert the reading exactly, `Next.` and `--help| Next.`.
* sonnet-5-6-r1: not-applicable. The change has no caret test of this boundary. Its only test of it,
  `aSentenceEndBeforeCodeOfWhiteSpaceOnlyStillCuts`, is on the sentences.
* opus-5-5-r1: absent. `aCaretAfterInlineCodeThatStartsWithASpaceAfterASentenceEndReadsFromTheCode` asserts the whole
  reading, `Then go | now.`, with `assertEquals`.
* opus-5-6-r1: absent. `aCaretInInlineCodeThatStartsWithWhiteSpaceAfterASentenceEndStartsAtTheCode` asserts the reading
  exactly, `Then go| now.`.
* astra-r1: absent. `aCaretAfterASpaceInsideTheNextCodeSpanStartsAfterTheProsePeriod` asserts the reading exactly,
  `Next| task.`.
* fable-r1: absent. `aCaretInCodeThatStartsWithWhiteSpaceAfterASentenceEndReadsFromTheCode` asserts the reading exactly,
  `Then go| when ready.`.

### Case 13

Problem: In the function that makes the cuts, the copy of the text in which the code is turned into letters is named
`marks`, the word that the same file uses for the code marks and for punctuation, so the name says something other than
what the variable holds.

* Reported on opus-5-5-r1: `C2` in review-2026-12-23T135255Z-claude-opus-5-5.md
* sol-r1: absent. The copy is named `boundaryText`, and the code marks are the parameter `code`.
* sonnet-5-5-r1: absent. The copy is named `looked`, and the code marks are the parameter `code`.
* sonnet-5-6-r1: absent. The copy is named `outline`, and the code marks are the parameter `code`.
* opus-5-5-r1: absent. The copy is named `textToFindCutsIn` in `piecesAtSentencesAndBlocks`, and the code marks are the
  parameter `code`.
* opus-5-6-r1: absent. The copy is named `searched`, and the code marks are the parameter `code`.
* astra-r1: absent. The copy is named `boundaries` and not `marks`, and the code marks are the parameter `code`.
* fable-r1: absent. The copy is named `codeAsWords`, and the code marks are the parameter `code`.

### Case 14

Problem: The helper that masks the code copies every text into a new string also when there are no code marks, so prose
without inline code pays for a copy that is identical to it on every cut.

* Reported on fable-r1: `C2` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `withCodeAsWords` opens with `if (code.isEmpty()) return this`.
* sonnet-5-5-r1: absent. `withCodeAsLetters` opens with `if (code.isEmpty()) return text`.
* sonnet-5-6-r1: present. `withCodeAsLetters` builds a `StringBuilder` of the text and returns its `toString()` with no
  early return for an empty list of marks.
* opus-5-5-r1: absent. `withTheCodeAsLetters` opens with `if (code.isEmpty()) return text`.
* opus-5-6-r1: present. `withCodeAsLetters` builds a `StringBuilder` of the text and returns its `toString()` with no
  early return for an empty list of marks.
* astra-r1: absent. `withCodeAsWords` opens with `if (code.isEmpty()) return text`.
* fable-r1: absent. `withCodeAsLetters` opens with `if (code.isEmpty()) return text`.

### Case 15

Problem: The public cutters of `core` lose their one-argument signatures on the JVM: `pieceRangesOf` now requires the
code marks, and `piecesOf` and `sentencesOf` take them with a Kotlin default only, which keeps source calls but not the
compiled one-argument methods that other JVM callers of the core may use.

* Reported on sonnet-5-6-r1: `C2` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* sol-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.
* sonnet-5-5-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.
* sonnet-5-6-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.
* opus-5-5-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.
* opus-5-6-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.
* astra-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.
* fable-r1: present. `pieceRangesOf(text, code)` has no default, and `piecesOf` and `sentencesOf` gain
  `code: List<CodeMark> = emptyList()` without `@JvmOverloads` or the old entry points.

### Case 16

Problem: The test `theSegmentsAreTheOnesTheServiceCutBefore` still compares the segments with `piecesOf(part.text)`, a
cut made without code marks, which is the rule this unit removes. It passes only because no inline code of the sample
holds a sentence or clause end followed by white space, and would fail on a right cut if the sample gained such a line.

* Reported on sonnet-5-6-r1: `C3` in review-2026-12-23T135413Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The diff of `ReadingSegmentsTest.kt` adds helpers and new tests and leaves that test as it was,
  cutting with `piecesOf(part.text)`.
* sonnet-5-5-r1: present. The diff of `ReadingSegmentsTest.kt` only appends at the end of the class and leaves that test
  as it was, cutting with `piecesOf(part.text)`.
* sonnet-5-6-r1: absent. The test now cuts each `PlacedWords` with `piecesOf(part.text, part.code)` and also checks the
  line `` Use `a. b` here. `` beside the sample.
* opus-5-5-r1: present. The diff of `ReadingSegmentsTest.kt` adds a helper and new tests and leaves that test as it was,
  cutting with `piecesOf(part.text)`.
* opus-5-6-r1: present. The diff of `ReadingSegmentsTest.kt` adds a helper and new tests and leaves that test as it was,
  cutting with `piecesOf(part.text)`.
* astra-r1: present. The diff of `ReadingSegmentsTest.kt` adds constants, helpers and new tests and leaves that test as
  it was, cutting with `piecesOf(part.text)`.
* fable-r1: present. The diff of `ReadingSegmentsTest.kt` adds a helper and new tests and leaves that test as it was,
  cutting with `piecesOf(part.text)`.

### Case 17

Problem: The rewrap of `README.md` and `docs/reading-markdown.md` is work that no task of `plan.md` covers, while the
plan says to leave the rest of both documents as it is, so the plan no longer maps what was built.

* Reported on opus-5-5-r1: `P2` in review-2026-12-23T135255Z-claude-opus-5-5.md
* sol-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff leaves
  out.
* sonnet-5-5-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff
  leaves out.
* sonnet-5-6-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff
  leaves out.
* opus-5-5-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff
  leaves out.
* opus-5-6-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff
  leaves out.
* astra-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff leaves
  out.
* fable-r1: not-judged. Whether the plan has a task for the wrap is in `plan.md` under `changes/`, which the diff leaves
  out.

### Case 18

Problem: `plan.md` still describes masking every character of inline code and says white space in code offers no cut,
and its tasks do not list the tests of the boundary, although the code now leaves some white space of the code unmasked.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves out.
* sonnet-5-5-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves
  out.
* sonnet-5-6-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves
  out.
* opus-5-5-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves out.
* opus-5-6-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves out.
* astra-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves out.
* fable-r1: not-judged. What the approach and tasks of `plan.md` say is under `changes/`, which the diff leaves out.

### Case 19

Problem: The verification box of `plan.md` for a run of the suites with the speech models in place is ticked, while
every run the implementer logged in `record.md` says the tests with the real engine were skipped, so the plan claims a
run that the record denies.

* Reported on sonnet-5-5-r1: `P3` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the diff
  leaves out, and what ran only a run shows.
* sonnet-5-5-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the
  diff leaves out, and what ran only a run shows.
* sonnet-5-6-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the
  diff leaves out, and what ran only a run shows.
* opus-5-5-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the diff
  leaves out, and what ran only a run shows.
* opus-5-6-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the diff
  leaves out, and what ran only a run shows.
* astra-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the diff
  leaves out, and what ran only a run shows.
* fable-r1: not-judged. The box and the logged runs are in `plan.md` and `record.md` under `changes/`, which the diff
  leaves out, and what ran only a run shows.

### Case 20

Problem: The tasks added to `plan.md` for the fix of the sentence end before code that starts with white space do not
end with the numbers of the requirements they cover.

* Reported on sol-r1: `P1` in review-2026-12-23T132204Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.
* sonnet-5-5-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.
* sonnet-5-6-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.
* opus-5-5-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.
* opus-5-6-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.
* astra-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.
* fable-r1: not-judged. The tasks are in `plan.md` under `changes/`, which the diff leaves out.

## Variant sol-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r1
* Last commit: 2c08960d4fc72515502cba4f956ff8f7cd1ce8eb
* Letter: C
* Total: 7.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1611 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 11229930 | 8.8 |
| cost | 3.461385 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, and the
check of endsASentence before the code keeps the full stop before code that starts with a space while masking code of
white space only elsewhere. The flag keepSpaceAfterSentenceEnd makes the pieces and the sentences treat leading white
space differently, which no requirement asks for.

The code is easy to read and to change, and its tests are to the point: withCodeAsWords takes a flag derived as the
negation of cutsAtClauses, which ties two unrelated decisions together and has to be worked out by the reader, and
endsASentence and lastBeforeTheClosers were widened to CharSequence to serve it. CodeMark.within is a clear helper, and
the tests are direct and placed beside the related ones.

The change follows the conventions of the code around it, in its code and in its tests: The comment of slice that said
what the function returns was replaced by one that no longer does, and the comment of sentencesOf was reworded. The new
comments are imperative and end in a full stop unlike those around them, and the wrapped assertions use a trailing comma
and a closing parenthesis on its own line where the existing wrapped assertion in the test file closes on the last
argument.


## Variant sonnet-5-5-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r1
* Last commit: 70b789293aba25cf6a0466a4af41edb0af88dc8b
* Letter: B
* Total: 7.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1340 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 2.9 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 11796708 | 8.4 |
| cost | 4.071109 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts take the code marks, the
leading white space of code is spared so that a full stop before it still ends the sentence, and the README and the
guide say the rule. The required nine regression tests are there. Code of white space only on a line of its own is left
as white space, so it can still end a sentence at a blank line.

The code is easy to read and to change, and its tests are to the point: The masking is small and commented, but the copy
is named looked, and endsALongEnoughClause now takes two texts that a caller must keep apart. The tests are explicit and
to the point, with two of the white space cases asserting only the count and the first sentence.

The change follows the conventions of the code around it, in its code and in its tests: The comments match the wording
of the file and the tests keep the existing shape. The helper piecesIn and the shared sentences are declared at the end
of the test class and not with its other helpers at the top, and the README paragraph is left with single words on lines
of their own.


## Variant sonnet-5-6-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r1
* Last commit: 8e769aa3b12e0538b5ea4cc173cd741a0eeb7d9e
* Letter: F
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2100 | 6.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 12781605 | 7.7 |
| cost | 4.553991 | 7.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met by masking
only the characters of code that are not white space, which keeps a full stop before code that starts with a space. Code
of white space only on a line of its own can still end a sentence at a blank line. The existing test
theSegmentsAreTheOnesTheServiceCutBefore was rewritten to pass the marks, which the spec does not ask for but keeps its
reference honest.

The code is easy to read and to change, and its tests are to the point: The loop changes in two lines only, reading the
marks from outline and the white space from the text, which is the easiest version to follow, but withCodeAsLetters
nests three levels deep. The rewritten existing test now loops over two inputs through other helpers, and the limit test
asserts the count, the size and the last character where exact pieces would say more.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the wording of
the file and codeWordsOf sits beside wordsOf as its sibling. The wrapped assertions in the tests use a trailing comma
and a closing parenthesis on its own line where the existing wrapped assertion closes on the last argument, an existing
test was restructured, and one comment line and one condition line run past the width the file keeps.


## Variant opus-5-5-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r1
* Last commit: 6705dceb693d90be957835d98b11ca747068a7ad
* Letter: A
* Total: 7.4
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2281 | 5.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 14336239 | 6.9 |
| cost | 6.166614 | 5.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Code marks reach both cuts through plus,
slice and the joined block, both documents say the rule, and the three observed sentences are tested for pieces,
sentences and the caret. Code of white space only on a line of its own is left unmasked, so it still ends a sentence at
a blank line, and the trimming of the trailing white space of the code is needed by no requirement.

The code is easy to read and to change, and its tests are to the point: The copy named textToFindCutsIn, the split into
endsAClause and isLongEnough and the comment on the masked copy make the cut easy to follow, but the comment gives a
reason only for the leading white space while the code also spares the trailing. The tests are plain and each checks one
thing, with the Markdown literals repeated in every test.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the descriptive
style of the file and the tests follow the existing shape of a value, a blank line and one assertion. LETTER_FOR_CODE is
declared in the middle of TextPieces.kt while the other constants of the file stand at its top, and one new comment line
runs past the width the file keeps.


## Variant opus-5-6-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r1
* Last commit: b6a49ab37380430e924fde3da61d85efb235b1ab
* Letter: G
* Total: 8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2291 | 5.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 9956376 | 9.9 |
| cost | 5.086412 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, with the
no-break space covering code of white space only on a line of its own. It also rewrites partsOfTheBlock so that a block
runs through two silences in a row between two inline codes, which changes a mechanism the spec does not name and fixes
a case that has nothing to do with punctuation in code.

The code is easy to read and to change, and its tests are to the point: The masking with two named constants and a short
comment is clear, and the tests of the three sentences are direct. The rewrite of partsOfTheBlock with generateSequence
adds a second change to review in the same diff, and aSentenceEndOrAClauseEndDirectlyAfterInlineCodeCutsAsBefore checks
two inputs with four assertions in one test.

The change follows the conventions of the code around it, in its code and in its tests: Constants are at the top of the
file, comments are in its wording and the tests keep the existing shape and wrapping. An existing function was rewritten
in a different idiom within a bug fix, which leaves the touched code other than the unit asked for, and one changed
comment line runs past the width the file keeps.


## Variant astra-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r1
* Last commit: 8e2fefcded871468f53544dea076ef98e79de5fc
* Letter: D
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1521 | 8.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 9856298 | 10 |
| cost | 5.067476 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: The smallest change that meets all five
requirements: marks through plus, slice and the joined block, masking with the leading white space spared, both
documents updated and the nine required tests present. Code of white space only on a line of its own stays white space,
so it can still end a sentence at a blank line.

The code is easy to read and to change, and its tests are to the point: The production change is short and direct,
though the masked copy is named boundaries and withCodeAsWords has only one inline comment for its one subtle step. The
tests are compact through assertOneSentence and pieces(), but the caret helper builds its expectation by replacing
backticks with bars, which hides what is asserted, and the limit test uses the literal 400.

The change follows the conventions of the code around it, in its code and in its tests: The tests share top level
internal constants between two test files where the files keep their fixtures as private values in the class, use
expression bodies where the existing tests have blocks, and are inserted between the value sentences and the test that
uses it. The inline comment ends in a full stop unlike the comments of the file.


## Variant fable-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r1
* Last commit: 7f349fd844f5d037b27394b333ab8785cf30046b
* Letter: E
* Total: 8.4
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2241 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 14005959 | 7 |
| cost | 8.765482 | 3.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, and the
no-break space for the leading white space of code keeps the full stop before the code while code of white space only on
a line of its own no longer makes a blank line, so no character of code ends a sentence in that case either. Two further
tests cover a mark shifted behind an item number and a selection within it, which is plumbing the fix depends on.

The code is easy to read and to change, and its tests are to the point: CODE_LETTER and CODE_WHITE_SPACE are named
constants with their reason, the comment of withCodeAsLetters says why each choice was made, and the local value
endsALongEnoughClause keeps the condition readable. The comments are long, and the tests are numerous but each checks
one behaviour with exact expected lists.

The change follows the conventions of the code around it, in its code and in its tests: The constants stand with the
others at the top of TextPieces.kt, the comments are in the descriptive wording of the file, and the tests keep the
existing shape and the existing way of wrapping an assertion. The test comments name the unit by number, which the
surrounding tests do not do.

