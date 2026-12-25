# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 8 | opus-5-6-r5 |
| 2 | 7.9 | sonnet-5-5-r5 |
| 3 | 7.8 | astra-r5 |
| 4 | 7.7 | opus-5-5-r5 |
| 5 | 7.6 | sonnet-5-6-r5, fable-r5 |
| 7 | 7.1 | sol-r5 |

## Without each criterion

* Without `time`: sonnet-5-5-r5, opus-5-6-r5 (differs from the recommended)
* Without `review-rounds`: sonnet-5-5-r5, opus-5-6-r5 (differs from the recommended)
* Without `open-findings`: sonnet-5-5-r5 (differs from the recommended)
* Without `checks`: sonnet-5-5-r5, opus-5-6-r5 (differs from the recommended)
* Without `tokens`: sonnet-5-5-r5 (differs from the recommended)
* Without `cost`: opus-5-6-r5
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r5
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r5, astra-r5 (differs from
  the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r5 (differs
  from the recommended)

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r5.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r5.json
* The variants were cut from: 205c3229100de0abb726cd09171e0daf6a181d06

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
| 1 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | - |
| 2 | yes | sonnet-5-5-r5 | - |
| 3 | no | sonnet-5-5-r5 | - |
| 4 | yes | sonnet-5-5-r5, opus-5-5-r5 | - |
| 5 | yes | sonnet-5-5-r5, sonnet-5-6-r5, fable-r5 | opus-5-5-r5, opus-5-6-r5 |
| 6 | yes | sonnet-5-5-r5 | - |
| 7 | no | sonnet-5-5-r5 | - |
| 8 | no | sonnet-5-5-r5 | - |
| 9 | no | sonnet-5-5-r5 | sol-r5, sonnet-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 10 | yes | sonnet-5-6-r5, opus-5-6-r5, sol-r5, fable-r5 | sonnet-5-5-r5, opus-5-6-r5, fable-r5 |
| 11 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, fable-r5 |
| 12 | yes | sonnet-5-6-r5, opus-5-6-r5, astra-r5, sol-r5, fable-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 13 | no | sonnet-5-6-r5, sol-r5, fable-r5 | sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5 |
| 14 | no | sonnet-5-6-r5 | sonnet-5-5-r5, opus-5-6-r5, fable-r5 |
| 15 | no | fable-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 16 | no | sonnet-5-6-r5 | - |
| 17 | yes | sonnet-5-6-r5 | - |
| 18 | yes | opus-5-6-r5 | sonnet-5-5-r5, fable-r5 |
| 19 | yes | opus-5-5-r5 | sonnet-5-5-r5 |
| 20 | no | opus-5-5-r5, astra-r5 | fable-r5 |
| 21 | yes | astra-r5, sol-r5 | - |
| 22 | no | astra-r5 | opus-5-6-r5 |
| 23 | no | astra-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, fable-r5 |
| 24 | no | sol-r5 | - |
| 25 | no | sol-r5, fable-r5 | sonnet-5-5-r5, opus-5-5-r5 |

### Case 1

Problem: The test of the times does not fail for a word in the compared range that has no start: it skips a word whose
start is missing, or passes when no word reaches the comparison, so a word that the plugin never highlights can go
unseen.

* Reported on sonnet-5-5-r5: `S1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S3` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* sol-r5: absent. compareStarts adds an error when the expected or the actual start of a word at or after the first
  compared one is missing, and check fails when that word is not in the sentence.
* sonnet-5-5-r5: absent. mismatchOfAWord reports a word whose start is missing in the plugin or in the reference, for
  every word from the first compared one on that has parts on either side, and assertTrue fails when the first compared
  word is not found.
* sonnet-5-6-r5: absent. isOff counts a missing start of the plugin as off, every word from the first compared one on is
  kept, and an empty range gives a failure that names the missing word.
* opus-5-5-r5: absent. failuresOfTheTimes reports a word whose plugin start is missing. It leaves out only a word with
  no reference start, which is a word without reference parts or one of a piece whose rejected reference is reported,
  and check fails when the first word is not found.
* opus-5-6-r5: absent. isNear is false when either start is missing, so the line of such a word is a failure, and
  firstComparedIn checks that the first compared word is there.
* astra-r5: absent. checkSentence reports every word from the first compared one on whose start is missing, timesOf
  requires a reference start for every word, and check fails when the first word is missing.
* fable-r5: absent. isNear takes a start that is missing on one side only as far, so only a word with no start on both
  sides, one of punctuation, passes, and check fails when no word reaches the comparison.

### Case 2

Problem: A number grouped by commas that has a decimal part, such as 1,234.56, is given to the aligner without the word
"point" that the voice says, because the grouped part is matched before the decimal part, while the README says that the
point of a decimal is given as "point".

* Reported on sonnet-5-5-r5: `S2` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. RUNS takes INTEGER, grouped or not, and then each point with a further INTEGER, and wordsOfNumber adds
  point between the parts. No test asserts 1,234.56.
* sonnet-5-5-r5: absent. RUN_OF_LETTERS_OR_DIGITS takes the grouped or the ungrouped integer and then the points and
  digits after it, and AlignerWordsTest asserts that 1,234.56 ends in point, fifty, six.
* sonnet-5-6-r5: absent. NUMBER takes the grouped integer and then the points and digits after it, so 1,234.56 is one
  run and wordsOfANumberRun puts point between its parts. No test asserts it.
* opus-5-5-r5: absent. endOfNumber takes the groups of three after commas and then the runs of digits that points join,
  so 1,234.56 is one number with point between its parts. No test asserts it.
* opus-5-6-r5: absent. NUMBER takes the grouped integer and then the points and digits after it, so 1,234.56 is one run
  and wordsOfANumber puts point between its parts. No test asserts it.
* astra-r5: absent. The pattern of runs takes INTEGER, grouped or not, and then each point with a further INTEGER, and
  wordsWithPoints adds point between the parts. No test asserts 1,234.56.
* fable-r5: absent. RUN_OF_LETTERS_OR_NUMBER takes the grouped integer and then the points and digits after it, and
  spokenWordsOfTheNumber puts the word for the point between the parts. No test asserts 1,234.56.

### Case 3

Problem: The test of the two sentences with a symbol that stands alone stops at the first sentence that fails, so that a
run before the fix shows only one of the two failing.

* Reported on sonnet-5-5-r5: `P1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. checkSymbolSentence reports each piece with a missing start to the ErrorCollector rule, which lets the
  test go on to the next sentence.
* sonnet-5-5-r5: absent. assertEverySymbolSentenceIsAligned collects the problems of both sentences and asserts once at
  the end. Whether the record names the commit of the run before the fix is not in the material.
* sonnet-5-6-r5: absent. aSentenceWithASymbolThatStandsAloneIsAligned collects the unaligned pieces of both sentences at
  both speeds and asserts once.
* opus-5-5-r5: absent. The test adds the failures of every sentence and speed to one list and asserts after the loops.
* opus-5-6-r5: absent. The test gathers the failures of both sentences at both speeds in one list and asserts once.
* astra-r5: absent. The one test adds the failures of every sentence, the two with a symbol among them, to one list and
  asserts at the end.
* fable-r5: absent. The test gathers the words without a start of both sentences at both speeds and asserts once.

### Case 4

Problem: The verification item of plan.md that asks for the same measured shares of highlight following before and after
the fix is not what the runs establish: the shares differ from one making of the audio to the next, so the item is
ticked without being shown or is left as an open box.

* Reported on sonnet-5-5-r5: `P2` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `P1` in review-2026-12-25T041145Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The plan and the record of the measurement are under changes/, which the diff leaves out.
* sonnet-5-5-r5: not-judged. The item is in plan.md and its evidence in record.md, both under changes/, which the diff
  leaves out.
* sonnet-5-6-r5: not-judged. The plan and the record of the measurement are under changes/, which the diff leaves out.
* opus-5-5-r5: not-judged. The item is in plan.md and its evidence in record.md, both under changes/, which the diff
  leaves out.
* opus-5-6-r5: not-judged. The plan and the record of the measurement are under changes/, which the diff leaves out.
* astra-r5: not-judged. The plan and the record of the measurement are under changes/, which the diff leaves out.
* fable-r5: not-judged. The plan and the record of the measurement are under changes/, which the diff leaves out.

### Case 5

Problem: A function that the unit adds to the tests with the real engine and aligner nests deeper than two levels,
against the rule of the standards to split such a function.

* Reported on sonnet-5-5-r5: `C1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-25T031554Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C3` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C5` in review-2026-12-25T035633Z-anthropic-claude-opus-5-5.md
* Reported on fable-r5: `C1` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: absent. compareAtBothSpeeds and checkSymbolsAtBothSpeeds hold two forEach, the inner one a single call, and
  compareSentence, checkSymbolSentence and compareStarts hold one loop with at most one condition in it.
* sonnet-5-5-r5: absent. In RealAlignerTimesTest and RealEngineAndAligner the engine callback holds one loop or one
  flatMap, and the work on a sentence, a piece and a word is in functions of their own. The older test of
  RealAlignerTest, which the change moved onto the shared helper, went from four levels to three and is no function the
  unit adds.
* sonnet-5-6-r5: absent. The loop over the speeds is in atEachSpeed, the makings are in failuresOfEachMaking and the
  work on a piece in timedPieceOf. failuresAtEachSpeed holds the two use blocks and inside them one call, whose lambda
  only passes its arguments on.
* opus-5-5-r5: present. Both test functions of RealAlignerTimesTest nest four levels: the use of the engine, the use of
  the aligner, the loop over the speeds and the loop over the sentences.
* opus-5-6-r5: present. everyWordOfASentenceWithASymbolThatStandsAloneHasAStart nests the callback of
  withTheRealEngineAndAligner, the flatMap over the speeds and the flatMap over the sentences, whose body holds two
  statements. The test of the times nests the same three lambdas.
* astra-r5: absent. The one test function holds the callback and one loop, withRealEngineAndAligner holds the two use
  blocks with two calls, and checkSentence and timesOf stay within two levels.
* fable-r5: absent. The test functions hold the callback with one flatMap, and the work on a sentence, a piece and a
  word is in farFromTheReference, comparedWordsOf and wordsWithoutAStart. The older test of RealAlignerTest went from
  four levels to three and is no function the unit adds.

### Case 6

Problem: The pattern of a number writes the rule for what may follow the integer, a point and digits, twice, once for
the grouped and once for the ungrouped form, so that the two can come to differ.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-25T031554Z-openai-gpt-6.2-sol.md
* sol-r5: absent. INTEGER is one constant, used for the number and for what follows each point.
* sonnet-5-5-r5: absent. RUN_OF_LETTERS_OR_DIGITS matches the grouped or the ungrouped integer first and then one suffix
  of points and digits.
* sonnet-5-6-r5: absent. NUMBER matches the grouped or the ungrouped integer first and then one suffix of points and
  digits.
* opus-5-5-r5: absent. endOfNumber takes the digits and the groups first and then has one loop for the points and the
  digits after them.
* opus-5-6-r5: absent. NUMBER matches the grouped or the ungrouped integer first and then one suffix of points and
  digits.
* astra-r5: absent. INTEGER is one constant, used for the number and for what follows each point.
* fable-r5: absent. RUN_OF_LETTERS_OR_NUMBER matches the grouped or the ungrouped integer first and then one suffix of
  points and digits.

### Case 7

Problem: Step 3 of the rule in plan.md gives the unknown word only to a part made of symbols, while the code gives it to
every part without a letter and without an ASCII digit, and the plan was not amended to the rule as built.

* Reported on sonnet-5-5-r5: `P3` in review-2026-12-25T032301Z-claude-opus-5-5.md
* sol-r5: not-judged. The wording of the rule in plan.md is under changes/, which the diff leaves out.
* sonnet-5-5-r5: not-judged. Whether plan.md states the rule as built is in the unit's directory under changes/, which
  the diff leaves out.
* sonnet-5-6-r5: not-judged. The wording of the rule in plan.md is under changes/, which the diff leaves out.
* opus-5-5-r5: not-judged. The wording of the rule in plan.md is under changes/, which the diff leaves out.
* opus-5-6-r5: not-judged. The wording of the rule in plan.md is under changes/, which the diff leaves out.
* astra-r5: not-judged. The wording of the rule in plan.md is under changes/, which the diff leaves out.
* fable-r5: not-judged. The wording of the rule in plan.md is under changes/, which the diff leaves out.

### Case 8

Problem: In the README, the sentence that the aligning is done on a thread of its own still begins with "It" and now
follows the new sentences on what the aligner is given, so that "It" no longer reads as the aligning.

* Reported on sonnet-5-5-r5: `C3` in review-2026-12-25T032301Z-claude-opus-5-5.md
* sol-r5: absent. After the new sentences, the sentence names its subject: the plugin aligns on a thread of its own.
* sonnet-5-5-r5: absent. The sentence directly follows the one on the aligning, and the new sentences come after it.
* sonnet-5-6-r5: absent. After the new sentences, the sentence names its subject: the plugin aligns on a thread of its
  own.
* opus-5-5-r5: absent. After the new sentences, the sentence names its subject: the plugin aligns on a thread of its
  own.
* opus-5-6-r5: absent. After the new sentences, the sentence names its subject: the plugin aligns on a thread of its
  own.
* astra-r5: absent. After the new sentences, the sentence names its subject: the plugin aligns the audio on a thread of
  its own.
* fable-r5: absent. After the new sentences, the sentence names its subject: the plugin aligns on a thread of its own.

### Case 9

Problem: The README paragraphs that the change wrote have source lines broken well short of the width in the middle of a
paragraph, such as a word alone on a line, though the rendered text is the same.

* Reported on sonnet-5-5-r5: `C3` in review-2026-12-25T032557Z-claude-opus-5-5.md
* sol-r5: present. The new sentences on RealAlignerTimesTest start on a line of their own within the paragraph, which
  leaves "within the audio of the piece." as a line of 30 characters in its middle.
* sonnet-5-5-r5: present. The diff adds a line of 28 characters, "thread of its own, so that a", lines of 70 and 85
  characters in the middle of the same paragraph, and "after" alone on a line in the paragraph on the tests.
* sonnet-5-6-r5: absent. The lines the change wrote are filled to the width. The short lines left, "reading" and the one
  that names RealAlignerTest, were short before the change.
* opus-5-5-r5: absent. Both paragraphs the change wrote are filled to the width, each line but the last at 109
  characters or more.
* opus-5-6-r5: present. A line of 59 characters that ends in "so that a reading" is followed by a full line of the same
  paragraph, and a line of 71 characters is broken before "has a start."
* astra-r5: present. "words, reading a number" and "of its own, so that a" stand as lines of 23 and 21 characters in the
  middle of the paragraph.
* fable-r5: present. A line of 108 characters is broken before "for it.", which leaves a line of 59 characters in the
  middle of the paragraph, and a line of 97 characters is broken before "reference,", each with room for the next words.

### Case 10

Problem: A combining mark or a format character, such as a soft hyphen, a space of no width or a mark of the direction
of the text, is dropped from a word or cuts it, inside the word or at its start. The aligner is then given other words
than before for a sentence with no digit, no punctuation inside a word, no symbol and no joined name, against
requirement 4.

* Reported on sonnet-5-6-r5: `S1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S1` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on fable-r5: `S1` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: absent. A run of letters takes letters, marks and format characters wherever they stand, and tests pin a
  combining mark and a soft hyphen.
* sonnet-5-5-r5: present. A run of letters holds letters and marks only, so a combining mark stays, but a format
  character is a cut: a soft hyphen inside a word splits it in two, and a mark of direction before a word is dropped. No
  test holds either.
* sonnet-5-6-r5: absent. LETTER takes the marks and the invisible characters after a letter, the invisible ones before
  it and the marks at the start of a part, and AlignerWordsTest pins a soft hyphen, U+200E, U+034F and U+0301 at the
  start of a word as given before.
* opus-5-5-r5: absent. isLetterLike keeps every character but punctuation, a symbol or an ASCII digit in its run, at the
  start as inside, and tests pin a combining mark and a soft hyphen.
* opus-5-6-r5: present. LETTERS keeps marks and format characters after a letter, but a run must start with a letter, so
  a format character or a mark before the first letter of a word, as U+200B before a word, is dropped.
* astra-r5: absent. A part with no ASCII digit, punctuation or symbol skips the runs and is given whole, cut only at
  capitals and lowercased, so marks and format characters stay. A test pins a combining mark and a soft hyphen.
* fable-r5: present. A letter is taken with the marks after it, so a combining mark after a letter stays, but a format
  character is a cut: a soft hyphen splits a word, and a mark of direction or a mark before the first letter is dropped.

### Case 11

Problem: A character of another kind that is neither punctuation nor a symbol, such as a fraction, a superscript, a
Roman numeral or a digit of another script, is dropped from its word, and a word of such characters alone is not given
as before. The aligner is then given other words than before for a sentence that requirement 4 covers.

* Reported on opus-5-5-r5: `S1` in review-2026-12-25T042233Z-anthropic-claude-opus-5-5.md
* sol-r5: present. A run holds letters, marks and format characters or ASCII digits, so the superscript of "m²" is
  dropped, and a test pins "½", "²" and an Arabic-Indic digit alone as the word the lexicon lacks, where each was given
  as itself.
* sonnet-5-5-r5: present. Only letters, marks and ASCII digits make a run, so the superscript of "x²" is dropped, and
  "½" or an Arabic-Indic digit alone is given as the word the lexicon lacks, where it was given as itself.
* sonnet-5-6-r5: present. A run holds letters, marks, invisible characters and ASCII digits, so the superscript of "km²"
  is dropped, and a test pins "½" alone as the word the lexicon lacks, where it was given as itself.
* opus-5-5-r5: absent. isLetterLike keeps such characters in their run, and AlignerWordsTest pins "½", "x²", the Roman
  numeral U+216B, Arabic-Indic digits and a soft hyphen as given before.
* opus-5-6-r5: present. A run holds letters, marks, format characters and ASCII digits, so the superscript of "x²" is
  dropped, and a test pins "½" alone as the word the lexicon lacks, where it was given as itself.
* astra-r5: absent. A part with no ASCII digit, punctuation or symbol is given whole, so "½" and "x²" stay as before. No
  test pins them.
* fable-r5: present. Only letters with their marks and ASCII digits make a run, so "x²" is given as "x", and "½" alone,
  which is no symbol, gets no parts at all.

### Case 12

Problem: The test of the times makes sentence 5 once and takes its reference from that same making, in which the aligner
places "before" in one of two ways. So the test does not reliably fail for sentence 5 before the fix, as requirement 5
asks, and where it aligns the same words twice it can fail after the fix when the two calls differ.

* Reported on sonnet-5-6-r5: `S2` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S2` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S1` in review-2026-12-25T044721Z-claude-opus-5-5.md
* Reported on sol-r5: `C3` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on fable-r5: `S2` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: present. The audio is aligned once where the plugin's words are the reference words, so two calls can no
  longer differ, but sentence 5 is still made once at each speed with its reference from that making, and nothing
  repeats or picks the making. The test without a model of the words given for its code is no test of the times.
* sonnet-5-5-r5: present. Sentence 5 is made once at each speed and both alignments are taken of that one making.
  Nothing repeats the making or picks one by its reference, and the same words are aligned twice.
* sonnet-5-6-r5: absent. Sentence 5 has 20 makings, each compared at each speed, and where the plugin's words are the
  reference words the audio is aligned once.
* opus-5-5-r5: present. Sentence 5 is made once at each speed and both alignments are taken of that one making. Nothing
  repeats the making or picks one by its reference, and the same words are aligned twice.
* opus-5-6-r5: absent. Sentence 5 carries the start 2.94 of the spec for "before", and at 1.0× referencedAudioOf makes
  it up to 40 times until the reference places the word near that, and fails when none does.
* astra-r5: present. Sentence 5 is made once at each speed, its reference comes from that making, and the same words are
  aligned twice. Nothing repeats the making or picks one by its reference.
* fable-r5: present. Sentence 5 is made once at each speed, both alignments are always made, and the README itself says
  that this sentence can fail in one run and pass in the next.

### Case 13

Problem: A combining mark or an invisible character between a letter and the capital after it hides the cut of a joined
name, so that a name whose accent is written as a mark of its own, as a decomposed "caféParser", is given as one part
where the composed form is cut in two.

* Reported on sonnet-5-6-r5: `P1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `C4` in review-2026-12-25T041701Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S4` in review-2026-12-25T043042Z-openai-gpt-6.2-sol.md
* sol-r5: absent. namesIn takes the case from the letters and apostrophes only, passing over marks and format
  characters, and tests pin the decomposed name and marked capitals.
* sonnet-5-5-r5: present. startsAWordOfAJoinedName tests the character directly before the capital, which is the mark
  and is neither lowercase nor a capital, so the name is not cut. Marks are part of a run of letters here.
* sonnet-5-6-r5: absent. The cut looks past up to eight marks or invisible characters that a letter carries, and a test
  pins the decomposed name, a soft hyphen before a capital and a marked capital. A name with more than eight of them
  between two letters is still not cut.
* opus-5-5-r5: present. isCutBefore tests the character directly before the capital, which is the mark that the run
  keeps, so the name is not cut.
* opus-5-6-r5: present. START_OF_A_JOINED_WORD looks only at the characters directly beside the cut, so a mark after the
  lowercase letter, which the run keeps, hides it.
* astra-r5: present. capitalBoundary looks only at the characters directly beside the cut, so a mark after the lowercase
  letter hides it.
* fable-r5: absent. cutAtTheCapitals cuts the run into letters with their marks and takes the case from the letter, and
  a test pins a decomposed name and a marked capital.

### Case 14

Problem: The README, the comment of the test class or the name of the test says that the times are checked against the
words the voice says, or against where the voice says them, while the test compares only with the alignment of the
reference words written out by hand, which leave out part of what the voice says.

* Reported on sonnet-5-6-r5: `C2` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C2` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The README speaks of a reference alignment of the same audio, the test is named after its reference,
  and the class has no comment.
* sonnet-5-5-r5: present. The README says the start is compared with the one of the same audio aligned with the words
  the voice says for the code, and names neither the reference of the spec nor what it leaves out. The comment of the
  class adds that the spec lists the words, and the tests are named after the reference.
* sonnet-5-6-r5: absent. The README and the comment of the class name the reference words of the spec and say that they
  leave out part of what the voice says, and the test is named after the reference alignment.
* opus-5-5-r5: absent. The README and the name of the test name the reference words that the spec lists, and the comment
  of the class says the starts are printed so that a run can be checked by ear.
* opus-5-6-r5: present. The test is named theWordsAfterCodeAPathOrANumberStartWhereTheVoiceSaysThem, and the comment of
  the class says it checks that the words start where the voice says them. Only the README speaks of a reference written
  out by hand.
* astra-r5: absent. The README speaks of manually written words, the test is named after the reference, and the class
  has no comment.
* fable-r5: present. The README names the reference of the spec and says what it leaves out, and the tests are named
  after the reference, but the comment of the class still says that the reference words are what the voice says for the
  code, and that the check keeps the highlight from running ahead of the voice.

### Case 15

Problem: What the voice says for a separator inside code or a path, as "slash" for the last slash of a path or "equals"
for the sign of an assignment, is given to the aligner neither by the plugin nor by the reference of the tests. The word
after such code can so still be highlighted about half a second early while the tests of the times pass.

* Reported on fable-r5: `S3` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: present. A slash or an equals sign inside a part is a cut with no word, the reference of the test leaves both
  out too, and nothing in the diff names the limit.
* sonnet-5-5-r5: present. A slash or an equals sign inside a part is a cut with no word, the reference of the test
  leaves both out too, and nothing in the diff names the limit.
* sonnet-5-6-r5: present. A slash or an equals sign inside a part is a cut with no word, and the reference leaves both
  out too. The README and the comment of the test say that the reference lacks part of what the voice says.
* opus-5-5-r5: present. runsOf drops a slash or an equals sign inside a part as a cut, the reference of the test leaves
  both out too, and nothing in the diff names the limit.
* opus-5-6-r5: present. A slash or an equals sign inside a part is a cut with no word, the reference of the test leaves
  both out too, and nothing in the diff names the limit.
* astra-r5: present. A slash or an equals sign inside a part is a cut with no word, the reference of the test leaves
  both out too, and nothing in the diff names the limit.
* fable-r5: present. A symbol or a mark of punctuation inside a part is a cut with no word, and the reference leaves it
  out too. The README states this as a limit, in both paragraphs the change wrote, and the code is as it was.

### Case 16

Problem: plan.md disagrees with the rules as built in two places: it says that every piece is aligned twice, while one
alignment is used where the plugin's words are the reference words, and its step for a part of format characters only
can never be reached after the step before it.

* Reported on sonnet-5-6-r5: `P2` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which the diff
  leaves out.
* sonnet-5-5-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which
  the diff leaves out.
* sonnet-5-6-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which
  the diff leaves out.
* opus-5-5-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which the
  diff leaves out.
* opus-5-6-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which the
  diff leaves out.
* astra-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which the
  diff leaves out.
* fable-r5: not-judged. What plan.md says of the alignments and of the steps of the rule is under changes/, which the
  diff leaves out.

### Case 17

Problem: A helper of the test of the times computes its result and also appends failures to a mutable list that it is
passed, so whether a piece failed shows only in a side effect on an argument, against the rule of the standards that a
function that computes mutates no argument.

* Reported on sonnet-5-6-r5: `C4` in review-2026-12-25T035633Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. No function takes a mutable list. compareStarts and checkSymbolSentence return nothing and report to
  the ErrorCollector rule of the class.
* sonnet-5-5-r5: absent. No function takes a mutable list: the helpers return their failures, and the two assert
  functions gather them in a list of their own.
* sonnet-5-6-r5: absent. timedPieceOf returns a TimedPiece with the words and the rejections, the comparing functions
  return lists, and no function takes a mutable list.
* opus-5-5-r5: absent. failuresOfTheTimes fills a list of its own and returns it, and no function is passed a mutable
  list.
* opus-5-6-r5: absent. No function takes a mutable list: failuresOf and startsOf return their results, and the tests
  gather them.
* astra-r5: absent. checkSentence and timesOf return their results, and only the test function holds the list of
  failures.
* fable-r5: absent. The helpers return lists, and only the test functions hold a list of failures of their own.

### Case 18

Problem: The greatest length of a number that is said as one is written twice, as the constant 18 and as the six names
of the groups of three digits, and the two must agree without either following from the other.

* Reported on opus-5-6-r5: `C1` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The limit is the size of SCALES times DIGITS_PER_GROUP.
* sonnet-5-5-r5: present. MAXIMUM_DIGITS_OF_A_NUMBER is 18 and SCALES holds six entries that the groups index. A longer
  limit without a further name would read past the list.
* sonnet-5-6-r5: absent. MAXIMUM_DIGITS_SAID_AS_ONE_NUMBER is the one limit. wordsOfNumber divides by the scales in turn
  and needs no agreement between the constant and their number.
* opus-5-5-r5: absent. MAXIMUM_DIGITS_AS_A_NUMBER is the one limit. wordsOf divides by the scales in turn and needs no
  agreement between the constant and their number.
* opus-5-6-r5: absent. LONGEST_NUMBER_SAID_AS_ONE is the size of GROUPS times DIGITS_IN_A_GROUP.
* astra-r5: absent. The limit is three times the size of scales.
* fable-r5: present. MAXIMUM_DIGITS_OF_A_COUNTED_NUMBER is 18 and NAMES_OF_THE_THOUSANDS holds six entries indexed by
  the place of a group. Only a comment says that the two belong together.

### Case 19

Problem: The rules of the tokenizer that keep a combining mark in a run of letters, or a digit of another script as it
is, have no unit test, so a change that dropped the accent of a word would pass the suite.

* Reported on opus-5-5-r5: `C1` in review-2026-12-25T041145Z-openai-gpt-6.2-sol.md
* sol-r5: absent. Tests pin combining marks, a format character and an Arabic-Indic digit alone.
* sonnet-5-5-r5: present. A run of letters takes marks, and no test of AlignerWordsTest holds a combining mark. Only an
  Arabic-Indic digit alone is pinned, as the word the lexicon lacks.
* sonnet-5-6-r5: absent. Tests pin an accent written as a mark, a soft hyphen, marks and invisible characters at the
  start of a word, and a joined name whose letters carry them.
* opus-5-5-r5: absent. aCombiningMarkStaysInItsRunOfLetters and digitsOfAnotherScriptThanAsciiStayInTheirRunAsTheyAre
  pin both rules.
* opus-5-6-r5: absent. aMarkOnALetterAndASoftHyphenDoNotCutAWord pins both rules of the run of letters.
* astra-r5: absent. plainWordsKeepCombiningMarksAndSoftHyphens pins the mark and the soft hyphen.
* fable-r5: absent. aCombiningMarkStaysWithItsLetter pins the mark, and the code has no rule of its own for a digit of
  another script.

### Case 20

Problem: A word of symbols with punctuation between them, such as "<->" or "=/=", is not taken as a symbol that stands
alone and holds no letter or digit, so it gets no parts, has no start in an aligned piece and is never highlighted,
though the voice says it.

* Reported on opus-5-5-r5: `C2` in review-2026-12-25T042233Z-anthropic-claude-opus-5-5.md
* Reported on astra-r5: `C2` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. A part that gives no run is given as the word the lexicon lacks, which holds for such a word. No test
  pins it.
* sonnet-5-5-r5: absent. A part that gives no run is given as the word the lexicon lacks, which holds for such a word.
  No test pins it.
* sonnet-5-6-r5: absent. A part that gives no run is given as the word the lexicon lacks, which holds for such a word.
  No test pins it.
* opus-5-5-r5: absent. A part that gives no run is given as the word the lexicon lacks, and a test pins "<->", "=/=" and
  "<-->".
* opus-5-6-r5: absent. A part that gives no run is given as the word the lexicon lacks, and a test pins "=/=".
* astra-r5: absent. A part that holds a symbol and gives no run is given as the word the lexicon lacks, and a test pins
  "<->", "<-->", "=/=" and "^_^".
* fable-r5: present. isASymbolThatStandsAlone asks that every character be a symbol or a mark, so "<->" falls to the
  runs, which find nothing, and the word has no parts.

### Case 21

Problem: The rewritten comment of partsOf no longer says why a word of punctuation only may have no parts: that such a
word has weight 0 in the estimate, so that the alignment never shows it. The code cannot show that reason.

* Reported on astra-r5: `C1` in review-2026-12-25T044721Z-claude-opus-5-5.md
* Reported on sol-r5: `C1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* sol-r5: absent. The comment says that words of punctuation only have weight zero in the estimate, and that giving them
  no part keeps them unhighlighted by the alignment too.
* sonnet-5-5-r5: absent. The comment of partsOf keeps the sentence on the word of punctuation only, its weight 0 in the
  estimate and the alignment never showing it.
* sonnet-5-6-r5: absent. The comment of partsOf keeps the sentence on the word of punctuation only, its weight 0 in the
  estimate and the alignment never showing it.
* opus-5-5-r5: absent. The comment of partsOf keeps the sentence on the word of punctuation only, its weight 0 in the
  estimate and the alignment never showing it.
* opus-5-6-r5: absent. The comment of partsOf keeps the sentence on the word of punctuation only, its weight 0 in the
  estimate and the alignment never showing it.
* astra-r5: absent. The comment says that punctuation alone gets no parts and is never shown by the alignment, as it has
  weight zero in the estimate.
* fable-r5: absent. The comment of partsOf keeps the sentence on the word of punctuation only, its weight 0 in the
  estimate and the alignment never showing it.

### Case 22

Problem: The README says that the cuts at punctuation, at symbols, at capitals and between letters and digits are made
in code and paths, while partsOf makes them in every word, so a reader takes an ordinary hyphenated word as untouched.

* Reported on astra-r5: `C3` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. The README states the cuts for each word in the text.
* sonnet-5-5-r5: absent. The README states the cuts for a word that the aligner is given, without limiting them to code
  or paths.
* sonnet-5-6-r5: absent. The README states the cuts for a word that the aligner is given, without limiting them to code
  or paths.
* opus-5-5-r5: absent. The README states the cuts for a word that the aligner is given, and names a path in code only as
  an example of the result.
* opus-5-6-r5: present. The README says that code, a path or a name is cut at the punctuation and symbols inside it,
  while the cut is made in every word, as the test with "(Well-Known)!" shows.
* astra-r5: absent. The README says that the split is made in prose as well as in code and paths.
* fable-r5: absent. The README states the cuts for a word that the aligner is given, with a path as an example.

### Case 23

Problem: The cut at a capital is made in every word, so an ordinary name that the lexicon holds whole, such as
"McDonald", is given to the aligner as two words, and the README does not say that the rule reaches such names.

* Reported on astra-r5: `C4` in review-2026-12-25T045851Z-openai-gpt-6.2-sol.md
* sol-r5: present. namesIn cuts every run of letters before a capital that follows a lowercase letter, and the README
  speaks only of capitals in a joined name.
* sonnet-5-5-r5: present. cutAtCapitals cuts every run of letters before a capital that follows a lowercase letter, and
  the README speaks only of the capitals of a joined name.
* sonnet-5-6-r5: present. CUT_OF_A_JOINED_NAME cuts every run of letters before a capital that follows a lowercase
  letter, and the README speaks only of the capitals of a joined name.
* opus-5-5-r5: present. cutAtCapitals cuts every run of letters before a capital that follows a lowercase letter, and
  the README speaks only of the capitals of a joined name.
* opus-5-6-r5: present. START_OF_A_JOINED_WORD cuts every run of letters before a capital that follows a lowercase
  letter, and the README speaks only of the capitals of a joined name.
* astra-r5: absent. The code still cuts the name, and the README says so, with "McDonald" given as "mc" and "donald" as
  its example.
* fable-r5: present. cutAtTheCapitals cuts every run of letters before a capital that follows a lowercase letter, and
  the README speaks only of the capitals of a joined name.

### Case 24

Problem: The diff holds two variant definitions, variants/build-opus-sol.json and variants/build-sol-opus.json, which no
task of the plan covers and which have nothing to do with the fix.

* Reported on sol-r5: `P1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* sol-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.
* sonnet-5-5-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.
* sonnet-5-6-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.
* opus-5-5-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.
* opus-5-6-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.
* astra-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.
* fable-r5: absent. The diff from the commit the variant was cut from holds no file under variants/.

### Case 25

Problem: A symbol written with a variation selector or another mark after it, such as a heart or a warning sign shown as
an emoji, is not given to the aligner as the word the lexicon lacks, as the spec has a symbol that stands alone given,
because its mark keeps it from counting as a symbol alone.

* Reported on sol-r5: `C2` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on fable-r5: `S5` in review-2026-12-25T043642Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. DECORATED_SYMBOLS takes symbols with marks and format characters around them as the word the lexicon
  lacks, and a test pins the heart and the warning sign with their selector.
* sonnet-5-5-r5: present. The selector U+FE0F is a mark, and a run of letters may be of marks alone, so a heart with its
  selector gives one run and is given to the aligner as the bare selector, not as WORD_THE_LEXICON_LACKS. No test holds
  that form.
* sonnet-5-6-r5: absent. A mark that follows what is cut starts no run, so the part gives none and is given as the word
  the lexicon lacks, and a test pins the heart with its selector.
* opus-5-5-r5: present. isLetterLike takes the selector U+FE0F, a mark, as a run of letters, so the heart with its
  selector is given to the aligner as the bare selector, not as WORD_THE_LEXICON_LACKS. No test holds that form.
* opus-5-6-r5: absent. A run must start with a letter, so the part gives none and is given as the word the lexicon
  lacks, and a test pins the heart with its selector.
* astra-r5: absent. The part holds a symbol and gives no run, as a run starts with a letter, so it is given as the word
  the lexicon lacks. No test holds the form with a selector.
* fable-r5: absent. isASymbolThatStandsAlone takes a part that starts with a symbol and holds only symbols and marks,
  and a test pins the warning sign and the heart with their selector.

## Variant sol-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r5
* Last commit: a95a09094862b4b3816dedd5baf0999ad08a8f9c
* Letter: F
* Total: 7.1
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3091 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 21430890 | 5.5 |
| cost | 6.383201 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eight requirements are covered, and
the times test uses one alignment where the plugin's words are the reference's. It builds things the spec does not ask
for: a test of its own test helper with a fake aligner, handling and tests of marked capitals in joined names, and a
restyling of the existing RealAlignerTest into an expression body and forEach.

The code is easy to read and to change, and its tests are to the point: The regexes are named, but namesIn with its list
of positions, a var and continue is intricate for what it does, and numberWords mutates a var inside buildList, with few
comments on either. The real test brings in ErrorCollector, lower-cases the keys of its references, writes 0.25 inline
and holds a test that checks the helper and not the plugin.

The change follows the conventions of the code around it, in its code and in its tests: Constants are upper case and
Locale.ROOT is kept, but the comments are imperative sentences with full stops, the new test names drop the sentence
form of the others, and emoji are written as literals where the file used escapes. It rewrites the style of the existing
real test, adds a rule mechanism no other test here shows, and gives the new real test no header comment.


## Variant sonnet-5-5-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r5
* Last commit: d6ac802eb97bf4fd536ad8b589eed5042c6abdab
* Letter: A
* Total: 7.9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2751 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 5 | 3.3 |
| checks | true | 10 |
| tokens | 15882385 | 7.4 |
| cost | 5.202706 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOf cuts paths, joined names,
hashes, versions and grouped numbers as the fix describes and gives a lone symbol the unknown word, with model-free
tests for each kind, a test of the trial sentences for requirement 4, real-engine tests of sentences 1 to 10 and both
symbol sentences at both speeds, and the README paragraph. Little is built beyond that, but a soft hyphen inside a plain
word now cuts it, and the times test has no guard where the plugin's words equal the reference's.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and NumberWords.kt are short,
with small named functions (partsOfAPart, cutAtCapitals, startsAWordOfAJoinedName) and comments that say why, though the
one regex and the lambda of wordsOfANumber are long single lines. The tests are one per kind of word and one per speed
for the times, and the times test aligns the same words twice and compares the two calls with no allowance for the
aligner differing between them.

The change follows the conventions of the code around it, in its code and in its tests: Comments, sentence-like test
names, upper-case constants, Locale.ROOT and the private companion object match the files it touches, and the moved
tests keep their names. The README paragraph it edits is left with ragged short lines, such as the break after "It does
so on a".


## Variant sonnet-5-6-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r5
* Last commit: 210a701e6a7aeb02f69f94217697f4b2aaff31f5
* Letter: B
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 5203 | 4.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 8 | 2.2 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 21019409 | 5.6 |
| cost | 6.726417 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eight requirements are covered, and
the times test is careful about requirement 5: sentence 5 is made 20 times so that it fails before the fix, and one
alignment is used where the plugin's words are the reference's. It builds past the supported usage, though: rules and
four tests for combining marks at the start of a part, control and private-use characters and format characters, with
bounded lookbehinds to carry them.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt is clear, but the regexes of
AlignerWords.kt (LETTER with its start-of-part alternative, CARRIED with a bound of 8, the two-armed
CUT_OF_A_JOINED_NAME) are hard to read and risky to change. The unit tests spend much of their length on invisible
characters, and the times test is sound but carries three small classes, a makings count and println.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, constants
and the companion object follow the surrounding files, the README text is in the voice of the README and also updates
the line that names the tests needing the aligner model. The shared test helper is written as a class with extension
functions where the existing test used plain locals, a small departure.


## Variant opus-5-5-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r5
* Last commit: f8962b184774ee9e506829163872c991372d9a9e
* Letter: D
* Total: 7.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2682 | 9.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 18371839 | 6.4 |
| cost | 8.05834 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every kind of word in requirement 5 has
a model-free test, the trial sentences cover requirement 4, the times of sentences 1 to 10 and the two symbol sentences
are tested at both speeds and the README says what the aligner is given. It adds tests for digits of other scripts,
fractions and Roman numerals, which serve requirement 4 more than the request, and the times test has no guard where the
plugin's words equal the reference's.

The code is easy to read and to change, and its tests are to the point: The cut is a hand-written scanner of 126 lines,
with index loops in runsOf, endOfLetters, endOfNumber and endOfDigits and side effects inside a when through also, which
is more to read and to change than the rule needs, though each function is small and named. The unit tests are clear,
and the two real tests repeat the same twelve lines of engine and aligner setup.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, constants,
the header comment of the real test and the README voice follow the surrounding files. The imperative scanning with var
and while stands apart from the functional chains of the code it replaces.


## Variant opus-5-6-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r5
* Last commit: 2d34aa641617bd87f0f953ae786d3dea9873f648
* Letter: C
* Total: 8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2911 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 11794921 | 10 |
| cost | 6.388377 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cuts, numbers in words, point,
grouped numbers and the unknown word for a lone symbol are all there in 46 lines, with tests for each kind, the trial
sentences for requirement 4, the times of sentences 1 to 10 and the symbol sentences at both speeds, and the README. The
one thing beyond the request is the remaking of sentence 5 up to 40 times until its reference has the start the spec
measured, which the README explains.

The code is easy to read and to change, and its tests are to the point: The main code is the most compact of a clear
shape: three named regexes with a comment each, and wordsSaidFor, wordsOfARun and wordsOfANumber as one-liners over
them. The times test is harder to follow, with Referenced, MadePiece and StartOfAWord, a generateSequence retry and the
value 2.94 taken from the spec, and it selects the audio it compares.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, constants,
Locale.ROOT and the README voice match the surrounding code, and the README line on the models for the tests is updated.
It rewrites more of the existing RealAlignerTest than the extraction needs, changing the signatures and a parameter name
of its helpers to fit a new wrapper class.


## Variant astra-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r5
* Last commit: 4b7414ad4785a3d7aa2b60a6a410675698ec124e
* Letter: E
* Total: 7.8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2451 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 14989776 | 7.9 |
| cost | 8.02894 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The smallest change that covers all
eight requirements: the cuts and number words, the unknown word for a lone symbol, model-free tests for each kind, the
trial sentences for requirement 4, the times of sentences 1 to 10 and the symbol sentences at both speeds, and the
README. Requirements 1, 2, 7 and 8 share one test, so a failure does not say which is broken, and the times test has no
guard where the plugin's words equal the reference's.

The code is easy to read and to change, and its tests are to the point: The main code is short, but its regexes use
possessive quantifiers and carry almost no comments, and the needsRuns shortcut gives a part two paths through
wordsOfPart. The real test is brief but folds the times and the symbol sentences into one test, keys the sentences and
the references in two parallel maps, nests a local function and writes 0.25 inline.

The change follows the conventions of the code around it, in its code and in its tests: Top-level values are lower camel
case (whiteSpace, needsRuns, smallNumbers) beside the upper-case constants of the module, lowercase() drops the
Locale.ROOT the replaced code used, and the comments are terse sentences with full stops in another voice. The real test
has no header comment and no companion object, its test names leave the sentence form of the others, and the README text
is in a different voice with ragged lines.


## Variant fable-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r5
* Last commit: d6c657b8546fa591a6cc6049698211fdc4956c4a
* Letter: G
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3112 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 15836458 | 7.4 |
| cost | 11.099808 | 4.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eight requirements are covered, with
model-free tests for each kind of word, a separate NumberWordsTest, the trial sentences for requirement 4, the times at
each speed in a test of its own and the README. Its README says the sentence with the = can fail in one run and pass in
the next, so the test of that sentence is known to be unsteady, and a symbol with punctuation inside, such as =/=, gets
no word at all.

The code is easy to read and to change, and its tests are to the point: The main code reads well: spokenWordsOf is a
three-branch when, the helpers are small and named, and the comments say why, though cutAtTheCapitals rebuilds the run
from a list of letters with their marks for a case the usage hardly holds. The tests are to the point and split by
speed, with the number words tested on their own, but the times test is left able to fail without a fault.

The change follows the conventions of the code around it, in its code and in its tests: Comments, sentence-like test
names, upper-case constants, Locale.ROOT in the main code, the header comment and private companion object of the real
test and the voice of the README all match what surrounds them. The README line on the models for the tests is updated
too.

