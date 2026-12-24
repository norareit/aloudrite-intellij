# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: fable-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.7 | fable-r2 |
| 2 | 8.6 | sonnet-5-5-r2 |
| 3 | 8.4 | opus-5-6-r2 |
| 4 | 8.1 | astra-r2 |
| 5 | 7.9 | sol-r2 |
| 6 | 7.5 | opus-5-5-r2 |
| 7 | 7.3 | sonnet-5-6-r2 |

## Without each criterion

* Without `time`: fable-r2
* Without `review-rounds`: fable-r2
* Without `open-findings`: opus-5-6-r2 (differs from the recommended)
* Without `checks`: fable-r2
* Without `tokens`: fable-r2
* Without `cost`: fable-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: fable-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r2 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r2
  (differs from the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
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
| 1 | yes | opus-5-5-r2, sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 2 | yes | sonnet-5-6-r2, opus-5-6-r2, sonnet-5-5-r2, sol-r2, astra-r2, fable-r2 | opus-5-5-r2 |
| 3 | yes | opus-5-5-r2, sonnet-5-6-r2, opus-5-6-r2, sonnet-5-5-r2, fable-r2 | - |
| 4 | no | opus-5-5-r2, sonnet-5-5-r2 | opus-5-5-r2 |
| 5 | yes | opus-5-5-r2 | sonnet-5-6-r2 |
| 6 | yes | opus-5-5-r2 | - |
| 7 | yes | opus-5-5-r2 | - |
| 8 | no | sonnet-5-6-r2, opus-5-6-r2, fable-r2 | - |
| 9 | yes | sonnet-5-6-r2 | - |
| 10 | yes | sonnet-5-6-r2 | - |
| 11 | no | sonnet-5-6-r2 | - |
| 12 | yes | sonnet-5-6-r2, sonnet-5-5-r2 | sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2 |
| 13 | no | opus-5-6-r2 | sonnet-5-6-r2 |
| 14 | no | sonnet-5-5-r2 | - |
| 15 | no | sonnet-5-5-r2, fable-r2 | - |
| 16 | yes | sonnet-5-5-r2 | - |
| 17 | yes | sol-r2 | opus-5-6-r2, astra-r2 |
| 18 | no | sol-r2 | astra-r2 |
| 19 | no | astra-r2 | - |
| 20 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 21 | yes | astra-r2 | sol-r2 |
| 22 | no | astra-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |

### Case 1

Problem: After two inline code spans with no spoken words between them, a reading from the caret starts at the second
span and not at the start of the sentence, while the highlight covers the whole sentence: the path of the caret works on
parts whose two silences have not been joined, and the walk over the parts of a block crosses one silence only.

* Reported on opus-5-5-r2: `S1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* sol-r2: present. The diff changes neither partsOfTheBlock nor how the silences of a row are joined, so the path of the
  caret still stops where the silences of two adjacent code spans meet, and no test covers it.
* sonnet-5-5-r2: present. The diff changes neither partsOfTheBlock nor how the silences of a row are joined, so the path
  of the caret still stops where the silences of two adjacent code spans meet, and no test covers it.
* sonnet-5-6-r2: absent. partsOfTheBlock passes over any run of silences between words of one block, and a test covers
  the caret after two adjacent spans.
* opus-5-5-r2: absent. PartsInARow.add joins two silences that meet into one, which the unchanged walk crosses, and
  tests cover the caret start and the sentence range for two codes with struck text between them.
* opus-5-6-r2: present. The diff changes neither partsOfTheBlock nor how the silences of a row are joined, so the path
  of the caret still stops where the silences of two adjacent code spans meet, and no test covers it.
* astra-r2: present. The diff changes neither partsOfTheBlock nor how the silences of a row are joined, so the path of
  the caret still stops where the silences of two adjacent code spans meet, and no test covers it.
* fable-r2: present. The diff changes neither partsOfTheBlock nor how the silences of a row are joined, so the path of
  the caret still stops where the silences of two adjacent code spans meet, and no test covers it.

### Case 2

Problem: A sentence end in the prose directly before inline code that starts with white space no longer ends its
sentence, as in "Open `README.md`.` Then` go.": the masking turns the white space the code starts with into a letter,
and the scan looks for a sentence end only at white space, so the highlight and the start from the caret merge two
sentences that were cut before.

* Reported on sonnet-5-6-r2: `S2` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-23T180931Z-openai-gpt-6.2-sol.md
* Reported on astra-r2: `S1` in review-2026-12-23T183850Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The scan takes the white space from the text itself and only the marks and closers from the masked
  copy, and tests cover the sentences and the caret.
* sonnet-5-5-r2: absent. withCodeAsLetters leaves the white space at the start of the code, and a test covers the
  sentences of "Stop.` echo hi` Then go.".
* sonnet-5-6-r2: absent. withCodeAsLetters leaves all white space of the code as it is, and tests cover the sentences
  and the caret for "Open `README.md`.` Then` wait.".
* opus-5-5-r2: present. withCodeAsLetters sets every character of a mark to a letter, the white space the code starts
  with included, and the scan reads white space from that copy, so the full stop before such code is never looked at. No
  test covers it.
* opus-5-6-r2: absent. withCodeAsLetters starts the letters at the first character of the code that is not white space,
  and tests cover the sentences and the caret.
* astra-r2: absent. textForCuts keeps the leading white space of the code for the cut into sentences, and tests cover
  the sentences and the caret.
* fable-r2: absent. withCodeAsLetters leaves the white space the code starts with, and tests cover the sentences, the
  pieces and the caret.

### Case 3

Problem: The move of a code mark by the length of the text before it is written twice, once where words are joined in
PlacedWords.plus and once in sentenceStartsOf, so the pieces and the sentences could come to place the same code
differently.

* Reported on opus-5-5-r2: `C1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `C1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* sol-r2: absent. CodeMark.shiftedBy holds the move, and both PlacedWords.plus and sentenceStartsOf call it.
* sonnet-5-5-r2: absent. CodeMark.shiftedBy holds the move, and both PlacedWords.plus and sentenceStartsOf call it.
* sonnet-5-6-r2: absent. CodeMark.after holds the move, and both PlacedWords.plus and sentenceStartsOf call it.
* opus-5-5-r2: absent. CodeMark.shiftedBy holds the move, and both PlacedWords.plus and sentenceStartsOf call it.
* opus-5-6-r2: absent. CodeMark.shiftedBy holds the move, and both PlacedWords.plus and sentenceStartsOf call it.
* astra-r2: absent. CodeMark.shiftedBy holds the move, and both PlacedWords.plus and sentenceStartsOf call it.
* fable-r2: absent. CodeMark.shiftedBy holds the move, and both PlacedWords.plus and sentenceStartsOf call it.

### Case 4

Problem: The check of the pieces and the check of the sentences of an observed sentence stand in one test, so that
before the fix a failing piece assertion keeps the sentence assertion from running, and the suite does not show each cut
on its own.

* Reported on opus-5-5-r2: `P1` in review-2026-12-23T183007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Each of the three observed sentences has one test of its pieces and another of its sentences.
* sonnet-5-5-r2: absent. Each of the three observed sentences has one test of its pieces and another of its sentences.
* sonnet-5-6-r2: absent. Each of the three observed sentences has one test of its pieces and another of its sentences.
* opus-5-5-r2: present. `a.b. c` has a test for each check, but aQuestionMarkInInlineCodeEndsNoSentence and
  commasInLongInlineCodeCutNoPiece each assert the pieces and then the sentences, and for the long code the piece
  assertion fails before the fix and hides the other.
* opus-5-6-r2: absent. Each of the three observed sentences has one test of its pieces and another of its sentences.
* astra-r2: absent. Each of the three observed sentences has one test of its pieces and another of its sentences.
* fable-r2: absent. Each of the three observed sentences has one test of its pieces and another of its sentences.

### Case 5

Problem: The walk over the parts of a block passes any run of silences, so a reading from the caret joins words of
separate Markdown blocks that share a block number: after an empty numbered item and a rule, a caret in the next
paragraph starts the reading at the number of the item, in text without inline code.

* Reported on opus-5-5-r2: `S2` in review-2026-12-23T183642Z-openai-gpt-6.2-sol.md
* sol-r2: absent. partsOfTheBlock is unchanged and still crosses one silence only.
* sonnet-5-5-r2: absent. partsOfTheBlock is unchanged and still crosses one silence only.
* sonnet-5-6-r2: present. wordsBeside in partsOfTheBlock skips every silence in a row and takes the next words when
  their block matches, which is the walk the finding describes. Its tests of many pauses have paragraphs of different
  blocks on both sides, and none has an empty numbered item before a rule.
* opus-5-5-r2: absent. partsOfTheBlock is unchanged and crosses one silence, and
  aCaretAfterAnEmptyNumberedItemAndARuleStartsAtTheSentenceItIsIn covers the case.
* opus-5-6-r2: absent. partsOfTheBlock is unchanged and still crosses one silence only.
* astra-r2: absent. partsOfTheBlock is unchanged and still crosses one silence only.
* fable-r2: absent. partsOfTheBlock is unchanged and still crosses one silence only.

### Case 6

Problem: The joining of two silences that meet into the longer of them is written twice in SpokenMarkdown.kt, in the row
of inlines and in the tidying.

* Reported on opus-5-5-r2: `C2` in review-2026-12-23T184359Z-claude-opus-5-5.md
* sol-r2: not-applicable. The change joins no silences in the row of inlines, so the joining of the tidying has no
  second place.
* sonnet-5-5-r2: not-applicable. The change joins no silences in the row of inlines, so the joining of the tidying has
  no second place.
* sonnet-5-6-r2: not-applicable. The change joins no silences in the row of inlines, so the joining of the tidying has
  no second place.
* opus-5-5-r2: absent. silencesThatMeet holds the joining, and PartsInARow.add and tidied both call it.
* opus-5-6-r2: not-applicable. The change joins no silences in the row of inlines, so the joining of the tidying has no
  second place.
* astra-r2: not-applicable. The change joins no silences in the row of inlines, so the joining of the tidying has no
  second place.
* fable-r2: not-applicable. The change joins no silences in the row of inlines, so the joining of the tidying has no
  second place.

### Case 7

Problem: The constant for the letter that a character of code is taken for is declared in the middle of TextPieces.kt,
apart from the other constants at the top of the file.

* Reported on opus-5-5-r2: `C3` in review-2026-12-23T184359Z-claude-opus-5-5.md
* sol-r2: not-applicable. The change writes the letter as the literal 'a' where it is used and declares no constant for
  it.
* sonnet-5-5-r2: not-applicable. The change writes the letter as the literal 'a' where it is used and declares no
  constant for it.
* sonnet-5-6-r2: absent. LETTER_FOR_CODE is declared directly after MINIMUM_CLAUSE_BYTES, with the other constants.
* opus-5-5-r2: absent. CODE_AS_A_LETTER is declared directly after MINIMUM_CLAUSE_BYTES, with the other constants.
* opus-5-6-r2: not-applicable. The change writes the letter as the literal 'a' where it is used and declares no constant
  for it.
* astra-r2: not-applicable. The change writes the letter as the literal 'a' where it is used and declares no constant
  for it.
* fable-r2: absent. LETTER_FOR_CODE is declared directly after CLAUSE_ENDS, with the other constants.

### Case 8

Problem: The diff of the unit holds the two definitions of the variants run under variants/, which no task of the plan
accounts for.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-23T180147Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-23T180743Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-23T191526Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.
* sonnet-5-5-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.
* sonnet-5-6-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.
* opus-5-5-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.
* opus-5-6-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.
* astra-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.
* fable-r2: absent. The diff of this variant, from the commit it was cut from, holds no file under variants/.

### Case 9

Problem: A reading from the caret overflows the stack on a long run of pauses, as thousands of rules between two
paragraphs, with and without inline code, because the walk over the silences recurses once for each.

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-23T181603Z-openai-gpt-6.2-sol.md
* sol-r2: absent. partsOfTheBlock is unchanged, and it looks one part past a silence without recursion.
* sonnet-5-5-r2: absent. partsOfTheBlock is unchanged, and it looks one part past a silence without recursion.
* sonnet-5-6-r2: absent. wordsBeside passes the silences in a while loop and generateSequence walks the words, and two
  tests read from the caret after 10,000 rules.
* opus-5-5-r2: absent. partsOfTheBlock is unchanged, and it looks one part past a silence without recursion.
* opus-5-6-r2: absent. partsOfTheBlock is unchanged, and it looks one part past a silence without recursion.
* astra-r2: absent. partsOfTheBlock is unchanged, and it looks one part past a silence without recursion.
* fable-r2: absent. partsOfTheBlock is unchanged, and it looks one part past a silence without recursion.

### Case 10

Problem: The function that turns code into letters nests three levels of control flow, a loop over the marks, a loop
over the characters of each and a branch on white space, where the standards ask for a split past two.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-23T181603Z-openai-gpt-6.2-sol.md
* sol-r2: absent. withCodeAsLetters holds one forEach over the marks that fills each.
* sonnet-5-5-r2: absent. withCodeAsLetters holds one forEach over the marks, with firstOrNull and fill in it.
* sonnet-5-6-r2: absent. withCodeAsLetters is one chain of flatMap, filterNot and forEach.
* opus-5-5-r2: absent. withCodeAsLetters holds a forEach over the marks and one over the characters, with no branch
  inside.
* opus-5-6-r2: absent. withCodeAsLetters holds a loop over the marks and in it one loop over the characters.
* astra-r2: absent. textForCuts holds a loop over the marks and in it one while over the leading white space.
* fable-r2: absent. withCodeAsLetters holds a loop over the marks and in it one loop over the characters.

### Case 11

Problem: docs/reading-markdown.md was re-wrapped in two lines of the entry on emoji and symbols that the unit did not
touch, beyond what the task on the guide says, and the record does not log why.

* Reported on sonnet-5-6-r2: `P2` in review-2026-12-23T182547Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. The diff shows the two re-wrapped lines of that entry, but whether the record logs the reason is
  in the unit's directory, which the material does not hold.
* sonnet-5-5-r2: not-judged. The diff shows the two re-wrapped lines of that entry, but whether the record logs the
  reason is in the unit's directory, which the material does not hold.
* sonnet-5-6-r2: not-judged. The diff shows the two re-wrapped lines of that entry, but whether the record logs the
  reason is in the unit's directory, which the material does not hold.
* opus-5-5-r2: not-judged. The diff shows the two re-wrapped lines of that entry, but whether the record logs the reason
  is in the unit's directory, which the material does not hold.
* opus-5-6-r2: absent. The diff changes the guide only in the entry on inline code and re-wraps no other line.
* astra-r2: absent. The diff changes the guide only in the entry on inline code and re-wraps no other line.
* fable-r2: not-judged. The diff shows the two re-wrapped lines of that entry, but whether the record logs the reason is
  in the unit's directory, which the material does not hold.

### Case 12

Problem: New lines of TextPieces.kt are longer than 120 characters, the line length of .editorconfig, which every line
of the file kept before the unit.

* Reported on sonnet-5-6-r2: `C3` in review-2026-12-23T182547Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r2: `C3` in review-2026-12-23T183444Z-claude-opus-5-5.md
* sol-r2: absent. No line that the diff adds to TextPieces.kt is longer than 120 characters.
* sonnet-5-5-r2: absent. No line that the diff adds to TextPieces.kt is longer than 120 characters.
* sonnet-5-6-r2: present. The added comment line on piecesOf is 122 characters long and the condition with
  isLongEnoughForAClause 133.
* opus-5-5-r2: present. Two added lines of the comment on piecesOf are 121 characters long.
* opus-5-6-r2: present. The condition with isLongEnough is 123 characters long and the first line of the comment on
  withCodeAsLetters 121.
* astra-r2: absent. No line that the diff adds to TextPieces.kt is longer than 120 characters.
* fable-r2: absent. No line that the diff adds to TextPieces.kt is longer than 120 characters.

### Case 13

Problem: Masking a code span builds a boxed list of its character offsets that is used once, which multiplies what every
scan of a long span allocates.

* Reported on opus-5-6-r2: `C2` in review-2026-12-23T184230Z-openai-gpt-6.2-sol.md
* sol-r2: absent. withCodeAsLetters fills the array from the start to the end of each mark.
* sonnet-5-5-r2: absent. withCodeAsLetters finds the first character with firstOrNull over the range and fills the
  array.
* sonnet-5-6-r2: present. withCodeAsLetters builds a list of every offset of the code with flatMap and a second with
  filterNot before it sets the letters.
* opus-5-5-r2: absent. withCodeAsLetters iterates the range of each mark and builds no list of offsets.
* opus-5-6-r2: absent. withCodeAsLetters finds the first character with firstOrNull over the range and sets the letters
  in an integer loop.
* astra-r2: absent. textForCuts counts past the leading white space and fills the array.
* fable-r2: absent. withCodeAsLetters finds the first character with firstOrNull over the range and sets the letters in
  an integer loop.

### Case 14

Problem: The record attributes every skipped core test to an environment switch, though only the seven measurement cases
have one, and does not tell the implementer's run from the run with the models in place.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-23T175241Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does not
  hold.
* sonnet-5-5-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does
  not hold.
* sonnet-5-6-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does
  not hold.
* opus-5-5-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does not
  hold.
* opus-5-6-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does not
  hold.
* astra-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does not
  hold.
* fable-r2: not-judged. The finding is on an entry of record.md, in the unit's directory, which the material does not
  hold.

### Case 15

Problem: The description of the masking still says that every character of inline code becomes a letter and leaves out
that the white space the code starts with stays: in the approach of plan.md, and in the comment on the cut in
TextPieces.kt.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P2` in review-2026-12-23T192508Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The mask covers every character, and the comment in piecesAtSentencesAndBlocks says that white space
  at the start of a code span can follow a boundary mark of the prose. plan.md is not in the material.
* sonnet-5-5-r2: absent. The comment in withCodeAsLetters says that white space at the start of the code stays, and why.
  plan.md is not in the material.
* sonnet-5-6-r2: absent. The comment on LETTER_FOR_CODE says that white space stays, and why. plan.md is not in the
  material.
* opus-5-5-r2: not-applicable. The change turns every character of the code into a letter, so it has no exception that a
  description could leave out.
* opus-5-6-r2: absent. The comment on withCodeAsLetters says that the white space the code begins with stays, and why.
  plan.md is not in the material.
* astra-r2: absent. The comment in piecesAtSentencesAndBlocks says that a space at the start of code can be the only
  white space after a sentence end before it. plan.md is not in the material.
* fable-r2: absent. The comment on withCodeAsLetters says that the white space the code starts with stays, and why.
  plan.md is not in the material.

### Case 16

Problem: One commit both changes behavior, the search for a sentence end before code, and refactors code that the change
does not need, the move of a code mark, so the two cannot be reviewed or reverted apart.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-23T175645Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.
* sonnet-5-5-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.
* sonnet-5-6-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.
* opus-5-5-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.
* opus-5-6-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.
* astra-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.
* fable-r2: not-judged. The finding is on how the work is divided into commits, and the diff shows only their sum.

### Case 17

Problem: README.md and docs/reading-markdown.md were committed without the output of npx agentrite wrap: lines of the
files run past 120 columns, among them the first line of the README paragraph the unit edits.

* Reported on sol-r2: `C1` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. The diff re-wraps the lines of both files that ran past 120 columns, the first line of the edited
  README paragraph among them. The lines over 120 that it still shows are a URL and commands, which cannot be broken.
* sonnet-5-5-r2: absent. The diff re-wraps the lines of both files that ran past 120 columns, the first line of the
  edited README paragraph among them. The lines over 120 that it still shows are a URL and commands, which cannot be
  broken.
* sonnet-5-6-r2: absent. The diff re-wraps the lines of both files that ran past 120 columns, the first line of the
  edited README paragraph among them. The lines over 120 that it still shows are a URL and commands, which cannot be
  broken.
* opus-5-5-r2: absent. The diff re-wraps the lines of both files that ran past 120 columns, the first line of the edited
  README paragraph among them. The lines over 120 that it still shows are a URL and commands, which cannot be broken.
* opus-5-6-r2: present. The diff adds its sentence to the README paragraph and leaves the lines around it: the first
  line of the paragraph is 121 characters long and a later one 125.
* astra-r2: present. The diff adds its sentence to the README paragraph and leaves the lines around it: the first line
  of the paragraph is 121 characters long and a later one 125.
* fable-r2: absent. The diff re-wraps the lines of both files that ran past 120 columns, the first line of the edited
  README paragraph among them. The lines over 120 that it still shows are a URL and commands, which cannot be broken.

### Case 18

Problem: The comment on PlacedWords.slice no longer says what the slice is, the characters from start up to and not
including end, and names a selection as its case, though a slice is also cut for the pieces and for the full stop added
to a list item.

* Reported on sol-r2: `C2` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. The comment opens with the characters from start up to and not including end, and says how each kind
  of mark comes through a slice without naming a caller.
* sonnet-5-5-r2: absent. The comment keeps the sentence it had and adds the rule on code marks to it.
* sonnet-5-6-r2: absent. The comment keeps the sentence it had and adds the rule on code marks to it.
* opus-5-5-r2: absent. The comment keeps the sentence it had and adds the rule on code marks to it.
* opus-5-6-r2: absent. The comment keeps the sentence it had and adds the rule on code marks to it.
* astra-r2: present. The sentence the comment had is replaced by one that opens with which marks the slice keeps and
  gives a selection as the reason. The words on start and end now describe the part of a code mark and not the slice.
* fable-r2: absent. The comment keeps the sentence it had and adds the rule on code marks to it.

### Case 19

Problem: Two comments do not say what the code now does: the one on PlacedWords.slice gives only the rule of the number
marks, though code marks are cut to the slice, and the one on the copy searched for cuts does not say which span it
means and reads as if the bytes of the copy counted towards the limits.

* Reported on astra-r2: `C2` in review-2026-12-23T182740Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The comment on slice gives the rule of the code marks next to that of the number marks, and the
  comments on the searched copy say that the code becomes letters and that lengths are measured in the text itself.
* sonnet-5-5-r2: absent. The comment on slice gives the rule of the code marks next to that of the number marks, and the
  comments on the searched copy say that the code becomes letters and that lengths are measured in the text itself.
* sonnet-5-6-r2: absent. The comment on slice gives the rule of the code marks next to that of the number marks, and the
  comments on the searched copy say that the code becomes letters and that lengths are measured in the text itself.
* opus-5-5-r2: absent. The comment on slice gives the rule of the code marks next to that of the number marks, and the
  comments on the searched copy say that the code becomes letters and that lengths are measured in the text itself.
* opus-5-6-r2: absent. The comment on slice gives the rule of the code marks next to that of the number marks, and the
  comments on the searched copy say that the code becomes letters and that lengths are measured in the text itself.
* astra-r2: absent. The comment on slice says that number marks stay only whole and code marks in part, and the one on
  textForCuts that letters make each span of inline code one word and that only the original text gives the byte counts.
* fable-r2: absent. The comment on slice gives the rule of the code marks next to that of the number marks, and the
  comments on the searched copy say that the code becomes letters and that lengths are measured in the text itself.

### Case 20

Problem: In PlacedPart.kt the marks are shifted in two styles: the number marks by a copy written out in place, and the
code marks next to them by a named function of CodeMark.

* Reported on sol-r2: `C3` in review-2026-12-23T180015Z-claude-opus-5-5.md
* sol-r2: absent. NumberMark and CodeMark each have shiftedBy, and plus and slice shift both kinds through it.
* sonnet-5-5-r2: present. In PlacedWords.plus the number marks are moved by it.copy(start = ..., end = ...) written in
  place and the code marks on the next line by CodeMark.shiftedBy.
* sonnet-5-6-r2: present. In PlacedWords.plus the number marks are moved by it.copy(start = ..., end = ...) written in
  place and the code marks on the next line by CodeMark.after.
* opus-5-5-r2: present. In PlacedWords.plus the number marks are moved by it.copy(start = ..., end = ...) written in
  place and the code marks on the next line by CodeMark.shiftedBy.
* opus-5-6-r2: present. In PlacedWords.plus the number marks are moved by it.copy(start = ..., end = ...) written in
  place and the code marks on the next line by CodeMark.shiftedBy.
* astra-r2: present. In PlacedWords.plus the number marks are moved by it.copy(start = ..., end = ...) written in place
  and the code marks on the next line by CodeMark.shiftedBy.
* fable-r2: present. In PlacedWords.plus the number marks are moved by it.copy(start = ..., end = ...) written in place
  and the code marks on the next line by CodeMark.shiftedBy.

### Case 21

Problem: The new tests do not follow the conventions of the test files they are added to: they stand before the shared
helpers of ReadingSegmentsTest, their setup is not separated from the assertion by a blank line, and the test of the
limit writes the limit as a number where the file's tests of the limit use MAXIMUM_PIECE_BYTES.

* Reported on astra-r2: `C1` in review-2026-12-23T182740Z-anthropic-claude-opus-5-5.md
* sol-r2: present. The place of the tests and their blank lines follow the files, but
  inlineCodeCutsAtWhiteSpaceAtTheByteLimit gives the limit as 100 repeats of four characters and never names
  MAXIMUM_PIECE_BYTES.
* sonnet-5-5-r2: absent. The new tests stand after the shared helpers, each with a setup has a blank line before its
  assertion, and the test of the limit names MAXIMUM_PIECE_BYTES.
* sonnet-5-6-r2: absent. The new tests stand after the shared helpers, each with a setup has a blank line before its
  assertion, and the test of the limit names MAXIMUM_PIECE_BYTES.
* opus-5-5-r2: absent. The new tests stand after the shared helpers, each with a setup has a blank line before its
  assertion, and the test of the limit names MAXIMUM_PIECE_BYTES.
* opus-5-6-r2: absent. The new tests stand after the shared helpers, each with a setup has a blank line before its
  assertion, and the test of the limit names MAXIMUM_PIECE_BYTES.
* astra-r2: absent. In ReadingSegmentsTest the new members follow placeOf, the last shared helper, the tests with a
  setup there and in TextPiecesTest have the blank line, and the test of the limit uses MAXIMUM_PIECE_BYTES.
  aCaretAfterCommasInCodeReadsFromWrite in PartOfTheFileTest has no blank line, in a file whose convention the diff does
  not show.
* fable-r2: absent. The new tests stand after the shared helpers, each with a setup has a blank line before its
  assertion, and the test of the limit names MAXIMUM_PIECE_BYTES.

### Case 22

Problem: The test of the byte limit inside inline code does not show that the cut falls at white space: its code has a
space exactly at the limit, so a cut at white space and a hard cut at the limit give the same pieces.

* Reported on astra-r2: `C3` in review-2026-12-23T183255Z-anthropic-claude-opus-5-5.md
* sol-r2: present. The code of the test is "ab, " 150 times and "c", whose 400th character is a space, so a hard cut at
  the limit gives the pieces the test expects.
* sonnet-5-5-r2: present. The code is "ab, " 150 times and "c", and the test asserts that the first piece is 400 long
  and ends in white space, which a hard cut at the limit gives too.
* sonnet-5-6-r2: present. The code of the test is "ab, " 150 times and "c", whose 400th character is a space, so a hard
  cut at the limit gives the pieces the test expects.
* opus-5-5-r2: present. The code of the test is "ab, " 150 times and "c", whose 400th character is a space, so a hard
  cut at the limit gives the pieces the test expects.
* opus-5-6-r2: present. The code is "ab, " 150 times and "c", and the expectation is code.take(MAXIMUM_PIECE_BYTES) and
  the rest, which is a hard cut at the limit.
* astra-r2: absent. The code is "ab, " 99 times and "value", so the last white space lies before the limit and a hard
  cut would split "value".
* fable-r2: present. The code of the test is "ab, " 150 times and "c", whose 400th character is a space, so a hard cut
  at the limit gives the pieces the test expects.

## Variant sol-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r2
* Last commit: 25707bacdfe196a500ef6e32c659716c18a2c465
* Letter: E
* Total: 7.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1791 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 12764356 | 7.2 |
| cost | 3.884219 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are met, with the three
sentences tested in all views and extra guards for a closer in the code and for a space the next code span supplies. It
also reworks code the unit did not ask to change: NumberMark gets shiftedBy with its callers rewritten, and
endsASentence, endsALongEnoughClause and lastBeforeTheClosers are merged into endsWithMark.

The code is easy to read and to change, and its tests are to the point: endsWithMark is compact, but the loop finds
white space in text and marks in a copy named boundaries, which is subtle, and the one comment on it, placed above the
loop, is hard to parse. The tests are thorough and each makes one point, with the Markdown repeated in many of them.

The change follows the conventions of the code around it, in its code and in its tests: Behaviour and refactoring are
mixed, against the rule that touched code is left no better than asked, and existing helpers are renamed and moved.
Comments say Whitespace where the file says white space, the methods are internal where the file has none, and the tests
stand mid-class without the section comment the classes use.


## Variant sonnet-5-5-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r2
* Last commit: f19af863319dc33a753263acf7c9d2f47f2b2dac
* Letter: D
* Total: 8.6
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 1500 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 11502248 | 8 |
| cost | 3.908979 | 9.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are met and nothing
else is built: the marks, both cuts, the slice, the three sentences in all three views, the guards for the text after
the code and for the limit, and both documents. The caret tests assert only the start of what is read, which still fails
before the fix.

The code is easy to read and to change, and its tests are to the point: The production code is clear, with a good
comment above piecesAtSentencesAndBlocks, though withCodeAsLetters stands between two unrelated helpers and
endsALongEnoughClause takes text and searched side by side. The tests are weaker: assertEquals(true, startsWith), an
index into the pieces, and one test with four assertions for two cases.

The change follows the conventions of the code around it, in its code and in its tests: The production code matches its
files but for the unnamed 'a'. The tests depart from theirs: test functions written as expressions, assertEquals(true,
...) and assertEquals(false, ...) where the file compares the whole text read, and a helper declared between the tests.


## Variant sonnet-5-6-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r2
* Last commit: 54a32d3de5bc7da08cf1537ef4ee50a156097db0
* Letter: B
* Total: 7.3
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2451 | 6.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 13457352 | 6.8 |
| cost | 4.644669 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met: marks on
PlacedWords, both cuts searched in a copy with letters for the code, the three sentences tested in all three views, both
documents updated. It also rewrites partsOfTheBlock to pass any number of silences and adds tests with 10,000 thematic
breaks and with two adjacent code spans, which the spec does not ask for.

The code is easy to read and to change, and its tests are to the point: LETTER_FOR_CODE with its comment and the split
into endsAClause and isLongEnoughForAClause read well. The generateSequence rewrite of partsOfTheBlock is harder to
follow than what it replaces, and the manyPauses tests are about a file of thousands of rules, not about punctuation in
code.

The change follows the conventions of the code around it, in its code and in its tests: Constants, comment wording and
test names follow the files, and the tests stand at the end under a section comment. The helper piecesIn and the
fixtures are declared after the existing tests instead of with the helpers at the top, and partsOfTheBlock moves from
the file's plain loops to another style.


## Variant opus-5-5-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r2
* Last commit: e56c1f7a838016e05263a3caaa0cf775ec5a670c
* Letter: A
* Total: 7.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2031 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 14632355 | 6.3 |
| cost | 6.376364 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The three sentences are covered for
pieces, sentences and the caret, the code marks reach both cuts, a slice keeps them, and the README and the guide say
the rule. Beyond the spec it changes PartsInARow.add to merge silences that meet, with tests for struck text between two
code spans and for an empty numbered item before a rule, which is another root cause than the one the spec names.

The code is easy to read and to change, and its tests are to the point: withCodeAsLetters is the simplest of the
designs, every code character becomes the named CODE_AS_A_LETTER, and the comments say why length is measured in the
text itself. endsALongEnoughClause now takes two strings named seen and text, and the silence merging with its two tests
is off the point of the unit.

The change follows the conventions of the code around it, in its code and in its tests: The constant with its comment,
the wording of the comments, the helper beside sentencesIn and the tests at the end under a section comment match the
files. Replacing the body in tidied by the new silencesThatMeet is a refactoring of code the unit did not need to touch.


## Variant opus-5-6-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r2
* Last commit: e5ccb8fea733643b13ad60887483d1c3223c0305
* Letter: C
* Total: 8.4
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1621 | 9.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 9157917 | 10 |
| cost | 4.872703 | 8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met with nothing
added: CodeMark on PlacedWords, kept through plus and slice, handed to pieceRangesOf and sentencesOf, the three
sentences tested for pieces, sentences and the caret, the cut after the closing backtick and the limit guarded, and one
sentence in the README and in the guide.

The code is easy to read and to change, and its tests are to the point: The change is small and direct: a searched copy
from withCodeAsLetters, whose comment says why leading white space stays, and endsAClause apart from isLongEnough so
that bytes are counted in the real text. Each test asserts one behaviour under a telling name. The letter 'a' is an
unnamed literal.

The change follows the conventions of the code around it, in its code and in its tests: Comment wording, test names, the
wrapped assertEquals and the section comments at the end of both test classes match the files. The literal 'a' sits in a
file that names its other constants, and the companion object of constants differs from the private val fixtures the
tests use.


## Variant astra-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r2
* Last commit: 20ee0983955d90d93d6a5a4a33e6531d78fd2dac
* Letter: F
* Total: 8.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1771 | 8.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 11873151 | 7.7 |
| cost | 6.006528 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met and nothing
else is built: the marks through plus and slice, both cuts, the three sentences for pieces, sentences and the caret,
guards for the text after the code and the limit, a unit test that the clause length counts the bytes of the code
itself, and both documents.

The code is easy to read and to change, and its tests are to the point: textForCuts takes keepLeadingWhiteSpace, set to
the negation of cutsAtClauses, a coupling of two flags whose reason is given tersely and which changes no result for a
piece. The rest is plain. The tests are short through assertOneSentence and assertReadingThroughCode and the test in
TextPiecesTest is to the point, though names such as ReadsFromUse say little.

The change follows the conventions of the code around it, in its code and in its tests: The new test in TextPiecesTest
sits with the clause tests in their style, and names and comments mostly follow the files. The other new tests, with
their fixtures and helpers, are put before the first existing test of each class and above the caret fixture, and the
'a' is an unnamed literal.


## Variant fable-r2

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r2
* Last commit: a7ba1d8fd37acb2536326c976e6d47e68d0fd57c
* Letter: G
* Total: 8.7
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1801 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 10890453 | 8.4 |
| cost | 6.759242 | 5.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are met with nothing
beyond them: marks kept through plus and slice, both cuts searched in the copy with the code as a word, the three
sentences tested for pieces, sentences and the caret, guards for the full stop after the code, the comma, the limit and
code that starts with white space, and both documents updated.

The code is easy to read and to change, and its tests are to the point: codeAsAWord and LETTER_FOR_CODE name what
happens, and the comment on withCodeAsLetters gives the reason for each choice with an example. Each test asserts one
behaviour. The long code is built by joining a range of letters, which is less direct than the sentence of the spec,
though a comment says why it has twenty arguments.

The change follows the conventions of the code around it, in its code and in its tests: The constant, the comment
wording, the helper beside sentencesIn and the tests at the end under section comments match the files. The private val
declared after the end of the test class and the unit number in the section comments are not how the surrounding tests
hold their fixtures.

