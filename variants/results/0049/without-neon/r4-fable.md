# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | sol-r4 |
| 2 | 8.7 | opus-5-6-r4 |
| 3 | 8.6 | sonnet-5-6-r4 |
| 4 | 8.2 | astra-r4 |
| 5 | 8.1 | fable-r4 |
| 6 | 8 | sonnet-5-5-r4, opus-5-5-r4 |

## Without each criterion

* Without `time`: sol-r4
* Without `review-rounds`: sol-r4, opus-5-6-r4 (differs from the recommended)
* Without `open-findings`: opus-5-6-r4 (differs from the recommended)
* Without `checks`: sol-r4, opus-5-6-r4 (differs from the recommended)
* Without `tokens`: sol-r4
* Without `cost`: opus-5-6-r4 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r4 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r4

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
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
| 1 | yes | fable-r4, opus-5-6-r4, sonnet-5-6-r4, sol-r4, astra-r4, opus-5-5-r4, sonnet-5-5-r4 | - |
| 2 | yes | fable-r4, opus-5-6-r4, sonnet-5-6-r4, opus-5-5-r4, sonnet-5-5-r4 | - |
| 3 | no | fable-r4, sonnet-5-6-r4, opus-5-5-r4 | - |
| 4 | no | sonnet-5-5-r4 | - |
| 5 | no | opus-5-6-r4 | - |
| 6 | yes | opus-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, fable-r4 |
| 7 | yes | sonnet-5-6-r4, opus-5-5-r4 | sonnet-5-5-r4, opus-5-6-r4, fable-r4 |
| 8 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 9 | no | sol-r4 | - |
| 10 | no | astra-r4 | - |
| 11 | yes | sol-r4 | astra-r4 |
| 12 | yes | astra-r4 | - |
| 13 | yes | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 14 | no | opus-5-5-r4 | - |
| 15 | no | opus-5-5-r4, sonnet-5-5-r4 | sonnet-5-5-r4 |
| 16 | yes | opus-5-5-r4 | - |
| 17 | yes | opus-5-5-r4 | - |
| 18 | no | opus-5-5-r4 | - |
| 19 | no | sonnet-5-5-r4 | - |
| 20 | yes | sonnet-5-5-r4 | - |
| 21 | no | sonnet-5-5-r4 | - |
| 22 | no | sonnet-5-5-r4 | sonnet-5-6-r4 |

### Case 1

Problem: A sentence end in the prose directly before inline code that starts with white space no longer ends its
sentence, because the copy of the text that the cuts look at hides the white space of the code: the highlight covers one
sentence where it covered two, and a reading from the caret starts too early. The requirement that the text around
inline code is cut as before (R3) is then false.

* Reported on fable-r4: `S1` in review-2026-12-24T052650Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-24T041809Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S1` in review-2026-12-24T041940Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `S1` in review-2026-12-24T050120Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `piecesAtSentencesAndBlocks` finds the white space in the text itself and looks for the sentence end
  in the masked copy, so the space that starts the code lets the prose full stop before it end the sentence. Tests of
  the sentences and of the caret for "Open `README.md`.` Next` then wait." are in the diff.
* sonnet-5-5-r4: absent. `withCodeAsLetters` fills letters from the first character of the code that is no white space
  to its end, so the white space that starts the code stays. Tests of the sentences and of the caret for "First.` next`
  continues." are in the diff.
* sonnet-5-6-r4: absent. `withCodeAsAWord` makes each white space of the code a no-break space, which the scan still
  takes for white space, so the prose full stop before it ends its sentence. Tests of the sentences and of the caret for
  "Open `README.md`.` Then` go." are in the diff.
* opus-5-5-r4: absent. `codeAsLetters` makes each white space of the code an em space, which the scan still takes for
  white space, so the prose full stop before the code ends its sentence. Tests of the sentences and of the caret for
  "Stop.` x` Carry on." are in the diff.
* opus-5-6-r4: absent. `withLettersForTheCode` fills letters from the first character of the code that is no white space
  to its end, so the leading white space stays white space for the scan. Tests of the sentences and of the caret for
  "Open `README.md`.` Next command` finishes." are in the diff.
* astra-r4: absent. For the cut into sentences the scan takes its separators from the text itself and the punctuation
  from the masked copy, so the leading space of the code separates the prose sentence before it. Tests of the pieces,
  the sentences and the caret for "Intro. Stop.` next` Then go." are in the diff.
* fable-r4: absent. `withCodeAsLetters` in TextPieces.kt puts letters only from the first to the last character of the
  code that is no white space, so the white space that starts the code stays visible to the scan after the prose full
  stop. Tests of the sentences and of the caret for "Open `README.md`.` Then` go." are in the diff.

### Case 2

Problem: The shift of a code mark by the length of the text before it is written out twice, where words are joined in
PlacedPart.kt and in `sentenceStartsOf` in Sentences.kt. Both encode the same translation of the same mark, which the
standards have extracted the second time it appears, as one function on `CodeMark`.

* Reported on fable-r4: `C1` in review-2026-12-24T052650Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `C1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-24T041809Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `C1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `C1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `CodeMark.shiftedBy` holds the translation, and `PlacedWords.plus` and `sentenceStartsOf` both call
  it.
* sonnet-5-5-r4: absent. `CodeMark.shiftedBy` holds the translation, and `PlacedWords.plus` and `sentenceStartsOf` both
  call it.
* sonnet-5-6-r4: absent. `CodeMark.after` holds the translation, and `PlacedWords.plus` and `sentenceStartsOf` both call
  it.
* opus-5-5-r4: absent. `CodeMark.shiftedBy` holds the translation, and `PlacedWords.plus` and `sentenceStartsOf` both
  call it.
* opus-5-6-r4: absent. `CodeMark.shiftedBy` holds the translation, and `PlacedWords.plus` and `sentenceStartsOf` both
  call it.
* astra-r4: absent. `CodeMark.shiftedBy` holds the translation, and `PlacedWords.plus` and `sentenceStartsOf` both call
  it.
* fable-r4: absent. `CodeMark.shifted` holds the translation, and `PlacedWords.plus`, `slice` and `sentenceStartsOf` all
  call it.

### Case 3

Problem: The approach in `plan.md` still describes the first masking rule, that every character of the code becomes a
letter and none of its white space offers a cut, while a later task and the code leave white space of the code visible
to the cuts.

* Reported on fable-r4: `P1` in review-2026-12-24T053336Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `P1` in review-2026-12-24T042545Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P3` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* sonnet-5-5-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does
  not hold.
* sonnet-5-6-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does
  not hold.
* opus-5-5-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* opus-5-6-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* astra-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* fable-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.

### Case 4

Problem: The comment on the scan in TextPieces.kt says that every character of the code is a letter and that none of its
white space offers a cut, while the code on purpose leaves the white space that starts the code visible, so a maintainer
may take the exception for a mistake. The finding names the plan's approach as well, which the diffs do not hold, so the
comments decide here.

* Reported on sonnet-5-5-r4: `P3` in review-2026-12-24T040915Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The comment in the scan says that white space inside code can follow a punctuation mark of the prose
  while the code itself ends nothing, which matches a scan of the white space of the text against a fully masked copy.
* sonnet-5-5-r4: absent. The comment above `piecesAtSentencesAndBlocks` now ends its rule with "but for the white space
  that starts it", and the comment in `withCodeAsLetters` gives the reason.
* sonnet-5-6-r4: absent. The comment on `withCodeAsAWord` says that the code holds letters and white space and that its
  white space stays white space for a mark before code that starts with it, which is what the code does.
* opus-5-5-r4: absent. The comment above `piecesAtSentencesAndBlocks` says that white space at the start of the code
  stays a place to cut after the prose before it, and that the white space of the code makes no blank line, which is
  what `codeAsLetters` does.
* opus-5-6-r4: absent. The comment on `withLettersForTheCode` says that the white space the code starts with stays, and
  why, which is what the code does.
* astra-r4: absent. The comment in `piecesAtSentencesAndBlocks` says that in a joined block a leading space of the code
  can separate it from the prose sentence before, which is what the choice of separators does.
* fable-r4: absent. The comments on `CODE_LETTER` and on `withCodeAsLetters` both say that the white space at the two
  ends of the code stays, and why, which is what the code does.

### Case 5

Problem: The task of wrapping the documentation in `plan.md` does not end with the number of its requirement, R5, as the
planner's rule asks of every task.

* Reported on opus-5-6-r4: `P1` in review-2026-12-24T041831Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* sonnet-5-5-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does
  not hold.
* sonnet-5-6-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does
  not hold.
* opus-5-5-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* opus-5-6-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* astra-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* fable-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.

### Case 6

Problem: New lines of TextPieces.kt are longer than 120 characters, the `max_line_length` of `.editorconfig`, which
every line of the file kept to before the unit, so the file holds two styles against the rule to match the surrounding
code.

* Reported on opus-5-6-r4: `C2` in review-2026-12-24T043144Z-claude-opus-5-5.md
* sol-r4: absent. No added line of TextPieces.kt is longer than 120 characters.
* sonnet-5-5-r4: present. Three added comment lines of TextPieces.kt are 122 to 127 characters long: the two of the
  comment above `piecesAtSentencesAndBlocks` and the one on `endsALongEnoughClause`.
* sonnet-5-6-r4: present. Four added comment lines of TextPieces.kt are 121 or 122 characters long: two of the comment
  on `piecesOf` and two of the comment on `withCodeAsAWord`.
* opus-5-5-r4: present. Four added comment lines of TextPieces.kt are 121 or 122 characters long: two of the comment on
  `piecesOf`, one of the comment above `piecesAtSentencesAndBlocks` and one of the comment on `endsALongEnoughClause`.
* opus-5-6-r4: absent. No added line of TextPieces.kt is longer than 120 characters: the comments are wrapped within it
  and the clause condition takes two lines.
* astra-r4: absent. No added line of TextPieces.kt is longer than 120 characters.
* fable-r4: present. The added clause condition in `piecesAtSentencesAndBlocks`, with `endsAClause` and
  `isLongEnoughForAClause` on one line, is 130 characters long.

### Case 7

Problem: Inline code of white space only between two soft line breaks of one paragraph is taken for a blank line,
because the white space of the code reaches the blank line check as white space. The sentence is then split inside the
paragraph for the highlight and for a reading from the caret, so a character inside inline code ends a sentence (R1).

* Reported on sonnet-5-6-r4: `S2` in review-2026-12-24T042545Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `holdsABlankLine` is given the stretch of the masked copy, in which every character of the code, its
  white space too, is the letter 'a', so the two line breaks are not joined by white space.
* sonnet-5-5-r4: present. `withCodeAsLetters` returns early for a code mark of white space only, the scan runs through
  it, and `holdsABlankLine` gets that stretch of the text itself, the two line breaks with the code's space between
  them.
* sonnet-5-6-r4: absent. The white space of the code is a no-break space in the copy that `holdsABlankLine` is given,
  which the comment on `WHITE_SPACE_OF_CODE` says is no part of a blank line. Tests of the sentences and of the caret
  for "First\n` `\nNext." are in the diff.
* opus-5-5-r4: absent. The white space of the code is an em space in the copy that `holdsABlankLine` is given, which the
  comment on `CODE_WHITE_SPACE` says it counts as no part of a line break. Tests of the sentences and of the caret for
  "Run the command\n` `\nwith care." are in the diff.
* opus-5-6-r4: present. `withLettersForTheCode` fills nothing for code of white space only, the scan runs through it,
  and `holdsABlankLine` gets that stretch of the text itself, the two line breaks with the code's space between them.
* astra-r4: absent. `holdsABlankLine` is given the stretch of the masked copy, in which every character of the code, its
  white space too, is the letter 'a', so the two line breaks are not joined by white space.
* fable-r4: present. `withCodeAsLetters` skips a code mark that holds no character other than white space, so such code
  stays white space in the copy, and `holdsABlankLine` gets the two line breaks with the code's space between them as
  one run.

### Case 8

Problem: No test fails when `PlacedWords.plus` stops shifting the code marks of the words it adds. The one test that
joins a number with code, on "1. `foo? bar` is it. Next.", has its question mark within the length of the code from the
start of the joined words, so a mark left unshifted still covers it. The new logic is untested, against the rule to unit
test all newly added logic.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-24T043352Z-anthropic-claude-opus-5-5.md
* sol-r4: present. The two added tests with code behind a number are both on "1. `foo? bar` is it. Next.", where a mark
  left at 0 to 8 still covers the question mark at index 6, and no other added test has code in the words that `plus`
  adds.
* sonnet-5-5-r4: present. The only added test with code behind a number is on "1. `foo? bar` is it. Next.", where a mark
  left at 0 to 8 still covers the question mark at index 6, and no other added test has code in the words that `plus`
  adds.
* sonnet-5-6-r4: absent. `theCodeOfAnItemIsPassedOverAfterItsNumber` tests "1. `a? b` is it. Next.", whose question mark
  at index 4 lies outside a mark left at 0 to 4, so the test fails without the shift.
* opus-5-5-r4: present. The only added test with code behind a number is on "1. `foo? bar` is it. Next.", where a mark
  left at 0 to 8 still covers the question mark at index 6, and no other added test has code in the words that `plus`
  adds.
* opus-5-6-r4: present. The only added test with code behind a number is on "1. `foo? bar` is it. Next.", where a mark
  left at 0 to 8 still covers the question mark at index 6, and no other added test has code in the words that `plus`
  adds.
* astra-r4: present. The only added test with code behind a number is on "1. `foo? bar` is it. Next.", where a mark left
  at 0 to 8 still covers the question mark at index 6, and no other added test has code in the words that `plus` adds.
* fable-r4: present. The only added test with code behind a number is on "1. `foo? bar` is it. Next.", where a mark left
  at 0 to 8 still covers the question mark at index 6, and no other added test has code in the words that `plus` adds.

### Case 9

Problem: The rewritten comment on `PlacedWords.slice` no longer says that the slice is of the characters from start up
to and not including end, and its words on the number marks can be read as keeping them all, where the code drops each
one that does not lie wholly within the slice.

* Reported on sol-r4: `C1` in review-2026-12-24T041018Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment says again "The characters from start up to and not including end" and that number marks
  are kept only if wholly within the slice.
* sonnet-5-5-r4: absent. The comment keeps its sentence on the characters from start up to and not including end and on
  the number marks that lie within them, and adds a sentence on the code marks.
* sonnet-5-6-r4: absent. The comment keeps its words on the characters from start up to and not including end and on the
  number marks that lie within them, and goes on to the code marks.
* opus-5-5-r4: absent. The comment keeps its sentence on the characters from start up to and not including end and on
  the number marks that lie within them, and adds a sentence on the code marks.
* opus-5-6-r4: absent. The comment keeps its sentence on the characters from start up to and not including end and on
  the number marks that lie within them, and adds a sentence on the code marks.
* astra-r4: absent. The comment gives the characters from start up to and not including end and says that only the
  number marks that lie wholly within them are kept.
* fable-r4: absent. The comment keeps its sentence on the characters from start up to and not including end and on the
  number marks that lie within them, and adds a sentence on the code marks.

### Case 10

Problem: The comment on `PlacedWords.slice` gives the rule for the number marks only. It does not say that a code mark
is cut to the slice and kept also when it lies only partly within it, nor why, so a reader may make the code marks
follow the number marks.

* Reported on astra-r4: `C2` in review-2026-12-24T045325Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment says that code marks are clipped to the slice because a selection can start or end inside
  inline code.
* sonnet-5-5-r4: absent. The comment says that a code mark is cut to the slice, since a selection may start or end
  inside the code.
* sonnet-5-6-r4: absent. The comment says that the code marks are cut to the slice, since a selection may start or end
  inside code.
* opus-5-5-r4: absent. The comment says that a code mark keeps the part of it that lies within the slice, since a
  selection may start or end inside the code.
* opus-5-6-r4: absent. The comment says that a mark of inline code is cut to the slice instead, since a selection may
  start or end inside the code.
* astra-r4: absent. The comment says that a selection may start or end inside inline code, so even the part of a code
  mark in the slice must survive.
* fable-r4: absent. The comment says that a code mark keeps the part of it that lies within the slice, since a selection
  may start or end inside inline code.

### Case 11

Problem: A comment that the change adds ends with a full stop, where the comments of its file end without one, so the
file holds two styles of comment against the rule to match the surrounding code. It was reported on the comment above
`slice` in PlacedPart.kt.

* Reported on sol-r4: `C2` in review-2026-12-24T041451Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment above `slice` ends in "inside inline code" with no full stop, and no other added comment
  ends with one.
* sonnet-5-5-r4: absent. None of the comments added to the Kotlin files ends with a full stop.
* sonnet-5-6-r4: absent. None of the comments added to the Kotlin files ends with a full stop.
* opus-5-5-r4: absent. None of the comments added to the Kotlin files ends with a full stop.
* opus-5-6-r4: absent. None of the comments added to the Kotlin files ends with a full stop. The one added line that
  does is in the middle of the comment on `piecesOf`.
* astra-r4: present. In TextPieces.kt the added comment on `withCodeAsLetters` ends in "of the original text." and the
  one in `piecesAtSentencesAndBlocks` in "must stay with it.", where the other comments of the file end without a full
  stop. The comment above `slice` in PlacedPart.kt ends without one.
* fable-r4: absent. None of the comments added to the Kotlin files ends with a full stop.

### Case 12

Problem: The rewritten comment on `piecesOf` lost "where the engine may pause anyway", the reason the text is cut where
it is, and says only what the code does, against the rule to comment why and to keep what the code cannot show.

* Reported on astra-r4: `C1` in review-2026-12-24T045325Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The first line of the comment on `piecesOf` is unchanged and still reads "Cuts the text where the
  engine may pause anyway".
* sonnet-5-5-r4: absent. The first line of the comment on `piecesOf` is unchanged and still reads "Cuts the text where
  the engine may pause anyway".
* sonnet-5-6-r4: absent. The comment on `piecesOf` still opens with "Cuts the text where the engine may pause anyway".
* opus-5-5-r4: absent. The comment on `piecesOf` still opens with "Cuts the text where the engine may pause anyway".
* opus-5-6-r4: absent. The comment on `piecesOf` still opens with "Cuts the text where the engine may pause anyway".
* astra-r4: absent. The comment on `piecesOf` opens again with "Cuts the text where the engine may pause anyway", and
  adds that only the byte limit can force a cut inside inline code.
* fable-r4: absent. The first line of the comment on `piecesOf` is unchanged and still reads "Cuts the text where the
  engine may pause anyway".

### Case 13

Problem: The start of a reading from the caret and the highlight disagree when two code spans are separated only by
Markdown formatting, as in "Use `foo?`**`bar`** now.": `partsOfTheBlock` crosses one silence only, so with two silences
in a row the caret takes a shorter block and the reading starts at the second code span, while the highlight covers the
whole sentence (R1).

* Reported on opus-5-5-r4: `S2` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: present. The diff leaves `partsOfTheBlock` in Sentences.kt and PartOfTheFile.kt as they were, so the block of
  the caret still ends at two silences in a row, and no test covers two adjoining code spans.
* sonnet-5-5-r4: present. The diff leaves `partsOfTheBlock` in Sentences.kt and PartOfTheFile.kt as they were, so the
  block of the caret still ends at two silences in a row, and no test covers two adjoining code spans.
* sonnet-5-6-r4: present. The diff leaves `partsOfTheBlock` in Sentences.kt and PartOfTheFile.kt as they were, so the
  block of the caret still ends at two silences in a row, and no test covers two adjoining code spans.
* opus-5-5-r4: absent. `partsOfTheBlock` now passes over every silence in a row to the next words of the block, in both
  directions, and the caret test for "Use `foo?`**`bar`** now." expects the reading to start at "Use".
* opus-5-6-r4: present. The diff leaves `partsOfTheBlock` in Sentences.kt and PartOfTheFile.kt as they were, so the
  block of the caret still ends at two silences in a row, and no test covers two adjoining code spans.
* astra-r4: present. The diff leaves `partsOfTheBlock` in Sentences.kt and PartOfTheFile.kt as they were, so the block
  of the caret still ends at two silences in a row, and no test covers two adjoining code spans.
* fable-r4: present. The diff leaves `partsOfTheBlock` in Sentences.kt and PartOfTheFile.kt as they were, so the block
  of the caret still ends at two silences in a row, and no test covers two adjoining code spans.

### Case 14

Problem: The ticked task of `plan.md` on the selection inside code names the expected piece as "two. three", while the
test expects "two. three," with the comma that belongs to the last selected word.

* Reported on opus-5-5-r4: `P1` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* sonnet-5-5-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does
  not hold.
* sonnet-5-6-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does
  not hold.
* opus-5-5-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* opus-5-6-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* astra-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.
* fable-r4: not-judged. The finding is on `plan.md` in the unit's directory under `changes/`, which the diff does not
  hold.

### Case 15

Problem: The regression tests of the sentences under "Observed behavior" put several of the checked cuts in one test
method, the pieces with the sentences of one input or the caret starts of the three inputs. Before the fix the first
failing assertion keeps the later ones from running, so the result the plan names for each cut is not seen on its own.
One of the two findings also names the plan's text on the selection's expected piece, which the diffs do not hold.

* Reported on opus-5-5-r4: `P2` in review-2026-12-24T044101Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The pieces and the sentences of each of the three inputs have a test method each in
  ReadingSegmentsTest, and each caret start has one in PartOfTheFileTest.
* sonnet-5-5-r4: present. The three caret starts have a test each now, but in ReadingSegmentsTest each of the three
  inputs has one method that asserts the sentences and then the pieces, as
  `aFullStopAndWhiteSpaceInInlineCodeEndNoSentenceAndNoPiece`, so for `a.b. c` the failing sentences keep the pieces
  from being checked before the fix.
* sonnet-5-6-r4: absent. The pieces and the sentences of each of the three inputs have a test method each in
  ReadingSegmentsTest, and each caret start has one in PartOfTheFileTest.
* opus-5-5-r4: absent. The pieces and the sentences of each of the three inputs have a test method each in
  ReadingSegmentsTest, and each caret start has one in PartOfTheFileTest.
* opus-5-6-r4: absent. The pieces and the sentences of each of the three inputs have a test method each in
  ReadingSegmentsTest, and each caret start has one in PartOfTheFileTest.
* astra-r4: absent. The pieces and the sentences of each of the three inputs have a test method each in
  ReadingSegmentsTest, and each caret start has one in PartOfTheFileTest.
* fable-r4: absent. The pieces and the sentences of each of the three inputs have a test method each in
  ReadingSegmentsTest, and each caret start has one in PartOfTheFileTest.

### Case 16

Problem: ReadingSegmentsTest writes each of the three Markdown examples of the spec out twice, once in each test of a
pair that covers the same input, so the two copies can drift apart while both tests stay green, against the rule not to
repeat knowledge.

* Reported on opus-5-5-r4: `C2` in review-2026-12-24T045342Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Each example is one constant, `QUESTION_IN_CODE`, `PERIODS_IN_CODE` and `COMMAS_IN_CODE`, which the
  tests of both classes use.
* sonnet-5-5-r4: absent. Each example is written once in ReadingSegmentsTest, as a value of the one method that tests
  it.
* sonnet-5-6-r4: absent. Each example is a property of the class, `questionMarkInCode`, `fullStopInCode` and
  `commasInCode`, which both tests of a pair use.
* opus-5-5-r4: absent. Each example is a property of the class, `questionMarkInCode`, `fullStopInCode` and
  `commasInLongCode`, which both tests of a pair take their input from.
* opus-5-6-r4: absent. Each example is a property of the class, `shortCall`, `codeOfTwoSentences` and `longCall`, which
  both tests of a pair use.
* astra-r4: absent. Each example is a property of the class, `call`, `use` and `write`, which both tests of a pair use.
* fable-r4: absent. Each example is a property of the class, `codeWithAQuestionMark`, `codeWithAFullStop` and
  `longCodeWithCommas`, which both tests of a pair use.

### Case 17

Problem: ReadingSegmentsTest holds a copy of the helper `selecting` of PartOfTheFileTest, which turns two words of the
Markdown into a selection. Both encode the same decision, so a change to one leaves the other quietly different, against
the rule not to repeat knowledge.

* Reported on opus-5-5-r4: `C3` in review-2026-12-24T050647Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The diff adds no helper for a selection: the one test that needs a selection builds it in place with
  `PlaceInTheText.Selection`.
* sonnet-5-5-r4: absent. The diff adds no helper for a selection: the one test that needs a selection builds it in place
  with `PlaceInTheText.Selection`.
* sonnet-5-6-r4: absent. The diff adds no helper for a selection: the one test that needs a selection builds it in place
  with `PlaceInTheText.Selection`.
* opus-5-5-r4: absent. `selecting` is one function in the test fixtures, Selecting.kt, the private one of
  PartOfTheFileTest is removed, and ReadingSegmentsTest calls the shared one.
* opus-5-6-r4: absent. The diff adds no helper for a selection: the one test that needs a selection builds it in place
  with `PlaceInTheText.Selection`.
* astra-r4: absent. The diff adds no helper for a selection: the one test that needs a selection builds it in place with
  `PlaceInTheText.Selection`.
* fable-r4: absent. The diff adds no helper for a selection: the one test that needs a selection builds it in place with
  `PlaceInTheText.Selection`.

### Case 18

Problem: The helper that ReadingSegmentsTest adds for the texts given to the engine is named `piecesOf`, as the function
of TextPieces.kt that the same class calls, so which one a call means depends on the type of its argument.

* Reported on opus-5-5-r4: `C4` in review-2026-12-24T050647Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The helper is named `piecesIn`.
* sonnet-5-5-r4: absent. The helper is named `piecesGiven`.
* sonnet-5-6-r4: absent. The helper is named `piecesIn`.
* opus-5-5-r4: absent. The helper is named `spokenTextsOf`.
* opus-5-6-r4: absent. The helper is named `piecesIn`.
* astra-r4: absent. The helper is named `piecesIn`.
* fable-r4: absent. The helper is named `piecesIn`.

### Case 19

Problem: The record's entry on the implementer's verification says that only opt-in tests were skipped, while in that
run both cases of `RealAlignerTest`, which depends on the model being in place, were skipped.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-24T040549Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run gave,
  neither of which the diff holds.
* sonnet-5-5-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run
  gave, neither of which the diff holds.
* sonnet-5-6-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run
  gave, neither of which the diff holds.
* opus-5-5-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run
  gave, neither of which the diff holds.
* opus-5-6-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run
  gave, neither of which the diff holds.
* astra-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run gave,
  neither of which the diff holds.
* fable-r4: not-judged. The finding is on `record.md` in the unit's directory under `changes/` and on what a run gave,
  neither of which the diff holds.

### Case 20

Problem: One commit holds both the change of behavior that keeps the sentence end before code that starts with white
space and the refactoring that moves the shift of a code mark into `CodeMark`, against the rule that a commit changes
what the code does or how it is written, not both.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-24T040915Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the commit
  the variant was cut from.
* sonnet-5-5-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the
  commit the variant was cut from.
* sonnet-5-6-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the
  commit the variant was cut from.
* opus-5-5-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the
  commit the variant was cut from.
* opus-5-6-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the
  commit the variant was cut from.
* astra-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the commit
  the variant was cut from.
* fable-r4: not-judged. The finding is on how the work is split into commits, and the diff is one change from the commit
  the variant was cut from.

### Case 21

Problem: The new caret tests of PartOfTheFileTest assert a boolean, as `startsWith` or `contains` equal to true or
false, where the other tests of the file assert the text heard, so a failure does not print what was heard. The caret
test of the sentence end before code that starts with white space checks only that the earlier sentence is not heard,
and so does not pin where the reading starts.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-24T045918Z-claude-opus-5-5.md
* sol-r4: absent. The four added caret tests assert the whole text heard with `assertEquals`, and the one for code that starts with white space expects "Next| then wait.".
* sonnet-5-5-r4: absent. The four added caret tests assert the whole text heard with `assertEquals`, and the one for code that starts with white space expects "next| continues.".
* sonnet-5-6-r4: absent. The five added caret tests assert the text heard with `assertEquals`, and the one for code that starts with white space expects "Then| go." of the text heard without its leading white space.
* opus-5-5-r4: absent. The six added caret tests assert the whole text heard with `assertEquals`, and the one for code that starts with white space expects "x| Carry on.".
* opus-5-6-r4: absent. The four added caret tests assert the whole text heard with `assertEquals`, and the one for code that starts with white space expects "Next command| finishes.".
* astra-r4: absent. The four added caret tests assert the whole text heard with `assertEquals`, and the one for code that starts with white space expects "next| Then go.".
* fable-r4: absent. The four added caret tests assert the whole text heard with `assertEquals`, and the one for code that starts with white space expects "Then| go.".

### Case 22

Problem: The sentence added to the entry on inline code in `docs/reading-markdown.md` is broken into ragged lines, with
a line of a word or two in the middle of it, where `npx agentrite wrap` on the entry written as one line gives even
lines. The source is harder to read, though it renders the same.

* Reported on sonnet-5-5-r4: `C4` in review-2026-12-24T045918Z-claude-opus-5-5.md
* sol-r4: absent. The line of the entry that was there is unchanged, and the added sentences follow on one filled line
  and a last line of "one piece.", with no short line in the middle.
* sonnet-5-5-r4: absent. The entry is three lines, of which the first two are filled to the width and the last holds
  "one piece.".
* sonnet-5-6-r4: present. The entry reads "... as it is. A", then a line that holds only "character", then the rest of
  the sentence on one line of 120 characters.
* opus-5-5-r4: absent. The entry is three lines, of which the first two are filled to the width and the last holds "one
  piece.".
* opus-5-6-r4: absent. The entry is three lines, of which the first two are filled to the width and the last holds "one
  piece.".
* astra-r4: absent. The entry is three lines, of which the first two are filled to the width and the last holds
  "piece.".
* fable-r4: absent. The entry is three lines, of which the first two are filled to the width and the last holds "for one
  piece.".

## Variant sol-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r4
* Last commit: 3644ce2aa33a7dedb82ded65d834747d0908677b
* Letter: D
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1681 | 9.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11334413 | 8.1 |
| cost | 3.294873 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code is masked whole, the white
space is walked in the real text, and the blank line check is given the masked run, so no character of the code ends a
sentence or clause while a prose mark before code that starts with a space still does. Limit cut, the cuts around the
code, the tests of requirement 4 and both documents are there, and nothing extra is built. The case of code of white
space only holds by construction and no test pins it.

The code is easy to read and to change, and its tests are to the point: The smallest of the diffs: textWithCodeAsLetters
is five lines, CodeMark carries shiftedBy and withinSlice so slice stays one line, and endsAClause is separated from the
length check. Tests are one behaviour each with clear names. The fixture sentences are top-level constants in
ReadingSegmentsTest.kt that PartOfTheFileTest reads, which ties two test files together, and the two byte clause length
has no test.

The change follows the conventions of the code around it, in its code and in its tests: Shared SCREAMING_CASE
`internal const val` at the top of a test file is unlike the private vals the test classes use, assertEquals is closed
with a trailing comma on its own line unlike its neighbours, and the wording departs from the files: "Periods",
"Whitespace" and "punctuation" where the code says full stop, white space and marks. The existing comment on slice is
reworded and not only extended.


## Variant sonnet-5-5-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r4
* Last commit: ec8afd9e62c4c32b1bfee6684a378ad36e2db7ce
* Letter: G
* Total: 8
* Rank: 6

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
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code is masked from its first
character that is not white space to its end, the limit cut and the cuts around the code are kept, the three observed
sentences are tested for pieces, sentences and caret, and both documents say the rule. Code of white space only stays
white space, so between two line breaks it still makes a blank line that ends the sentence. Nothing extra is built; the
README rewrap looks like the wrap tool and is not counted.

The code is easy to read and to change, and its tests are to the point: The change to the cut is small, but the masked
copy is called `looked`, and endsALongEnoughClause takes both `looked` and `text` where splitting the mark from the
length would have been plainer. Several tests assert pieces and sentences of two or three cases at once, so a failure
does not say which rule broke, and the two byte clause length has no test.

The change follows the conventions of the code around it, in its code and in its tests: Vocabulary, test names and the
mark beside NumberMark match the files, and tests with several assertions have precedent there. One new comment line in
TextPieces.kt runs past the width the others keep, the section comment names the unit number, and the helper is defined
among the tests and not with the other helpers.


## Variant sonnet-5-6-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r4
* Last commit: e8f96760e1e02b106a6ccf8249eeef9e4bebb7c4
* Letter: C
* Total: 8.6
* Rank: 3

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
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every character of the code becomes a
letter or a no-break space, so nothing in it ends a sentence or clause and code of spaces only on a line of its own
makes no blank line, which a test pins. Limit cut, the cuts around the code, all tests of requirement 4 and both
documents are there, and nothing beyond the spec is built. The README rewrap looks like the wrap tool and is not
counted.

The code is easy to read and to change, and its tests are to the point: `seenByTheCuts` and the commented
WHITE_SPACE_OF_CODE make the idea plain, and the comment on withCodeAsAWord argues why leaving white space is safe.
CodeMark.after(length) is a vague name for a shift. Tests are single purpose and two carry a comment saying what they
guard, but one caret assertion calls trimStart on the result, which blurs what is heard.

The change follows the conventions of the code around it, in its code and in its tests: The main code matches its files.
In the tests, assertEquals is closed with a trailing comma and a parenthesis on its own line where the existing tests
close on the last argument, the direct piecesOf test sits in ReadingSegmentsTest and not TextPiecesTest, and the helper
and fixtures are added after the last test and not with the other helpers.


## Variant opus-5-5-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r4
* Last commit: d98802e2becbc29f1c1e049c755eba0a98910fad
* Letter: F
* Total: 8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2882 | 5.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13340004 | 6.9 |
| cost | 6.007904 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements hold, with the
code's white space turned into an em space so that code of spaces only makes no blank line, pinned by a test. It also
rewrites partsOfTheBlock so that a block runs through two silences in a row, for two code spans that only bold
separates: that cut never came from a character inside the code, so it is a fix the spec does not ask for, and it moves
a test helper into a new fixtures file.

The code is easy to read and to change, and its tests are to the point: CODE_LETTER and CODE_WHITE_SPACE are named and
the comment over piecesAtSentencesAndBlocks explains every choice, though at eight lines it is heavy.
endsALongEnoughClause now takes two strings that must stay aligned, and
`while (true) from = nextWordsOfTheBlock(from, -1) ?: break` takes a second read. Tests are thorough and mostly single
purpose, with one that loops over three sentences.

The change follows the conventions of the code around it, in its code and in its tests: Constants, comment voice and
vocabulary match TextPieces.kt, the helper sits with the other test helpers and the new tests come under section
comments as elsewhere in the files. The limit test checks size, length and last character one by one where its
neighbours compare whole lists, and the shared helper goes to a fixtures file the diff gives no precedent for.


## Variant opus-5-6-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r4
* Last commit: 07124e580ffff46d9faec97551b929b94ecfd217
* Letter: B
* Total: 8.7
* Rank: 2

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
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code is masked from its first
character that is not white space to its end, so no mark or closer in it ends anything, the limit cut stays, and all of
requirement 4's tests and both documents are there. Code of white space only is left as white space, so between two line
breaks it still makes a blank line that ends the sentence. Nothing extra is built; the README rewrap looks like the wrap
tool and is not counted.

The code is easy to read and to change, and its tests are to the point: withLettersForTheCode is ten lines with a
comment that gives the one reason leading white space stays, `searched` against `text` makes clear which string is
looked at and which is cut, and isLongEnough keeps the length on the real text. Tests are one behaviour each through a
small piecesIn(markdown, place) helper, plus a three line piecesOf test for the two byte case.

The change follows the conventions of the code around it, in its code and in its tests: Names, comment voice and
vocabulary match TextPieces.kt and PlacedPart.kt, the tests are named like their neighbours, wrap assertEquals as the
existing tests do, sit under a section comment, and the direct piecesOf test is in TextPiecesTest where such tests live.


## Variant astra-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r4
* Last commit: 587a3137f7f49960af69b501e7b3d96277456088
* Letter: E
* Total: 8.2
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1590 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9263458 | 10 |
| cost | 4.789046 | 6.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code is masked whole and both cuts
consult the masked copy, so no character of it ends a sentence or clause, the limit cut is unchanged, a prose full stop
before code that starts with a space still ends the sentence, and requirement 4's tests and both documents are present.
Nothing beyond the spec is built. Code of white space only is covered by construction and not by a test.

The code is easy to read and to change, and its tests are to the point:
`separators = if (cutsAtClauses) boundaries else text` hangs a second, unrelated decision on the clause flag, so pieces
and sentences walk different strings for a reason the comment only half gives, and the loop now reads three strings. The
fixtures are named `call`, `use` and `write`, which say nothing about what they hold, and the limit test writes 400 and
not MAXIMUM_PIECE_BYTES. The tests themselves are single purpose.

The change follows the conventions of the code around it, in its code and in its tests: Test names and vocabulary (full
stop, closer) match, and vals among the tests have precedent in the file. The new comments break the file's voice: full
sentences ending in a full stop on lines of their own, as "Only the byte limit can force a cut inside inline code." and
the imperative "Hide punctuation and closers", and the new caret tests are put before the fixture the section opens
with.


## Variant fable-r4

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r4
* Last commit: 2018f4615f442076a4b9c4a90ca7d671fec89cee
* Letter: A
* Total: 8.1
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
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts search a copy in which the
code is letters, the limit cut is untouched, the three observed sentences are tested for pieces, sentences and caret,
and README and guide say the rule. The white space at both ends of the code stays white space, so code of spaces only
between two line breaks still makes a blank line that ends the sentence. Nothing beyond the spec is built; the README
rewrap looks like the wrap tool and is not counted.

The code is easy to read and to change, and its tests are to the point: The clause check is split cleanly into
endsAClause and isLongEnoughForAClause, CODE_LETTER is named and the comments say why the end white space stays. The
masked copy is called `marks`, which reads as the code marks it is built from. Tests assert one behaviour each, with a
direct piecesOf test for the byte length of a clause that holds code.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors NumberMark and
its comment, the piecesIn helper sits with the other helpers, the new tests come under a section comment like the
existing ones, the piecesOf test is in TextPiecesTest, and the wording (full stop, white space) and the closing of
assertEquals match the files.

