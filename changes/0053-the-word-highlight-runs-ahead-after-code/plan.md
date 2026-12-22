# The word highlight runs ahead after code

## Approach

Only the words given to the aligner change. `partsOf` in `WordAlignment.kt` is the one place that turns a word of the
plugin into the words the aligner is given, and both the plugin (`ReadingAloud.partsOfThePiece`) and the tests and
measurements use it. `HeardWord`, `ReadingSegments`, the spoken text and the estimate are not touched, so the highlight
keeps its words and their characters and the voice hears what it heard before (R3). `wordStartsOf` already gives a word
the start of its first part, so a word given as several parts needs no change there.

`partsOf` moves, with the constant of the unknown word, into a new module `AlignerWords.kt`, whose one job is what the
aligner is given for a word. `WordAlignment.kt` keeps the job of turning intervals into starts and starts into the word
shown. The spelling of a number in English words is a job of its own, in `NumberWords.kt`.

The rule that `partsOf` follows for a word, in this order:

1. Split the text at white space, and strip each part of punctuation at both ends, as today
2. A part that holds a character above U+FFFF is the unknown word, as today
3. A part in which step 4 finds no run of letters and no number is the unknown word, whatever its characters. The case
   that matters is a part that is only symbols, such as `=`, `+` or ❤ (R7), and `=-=`, `½`, digits other than ASCII and
   a zero-width space alone are given so too
4. Any other part is cut into runs of letters and runs of ASCII digits, every other character being a cut and
   dropped, with these exceptions:
    * A combining mark and a character that is not seen, of the Unicode category `Cf`, such as a soft hyphen or a
      zero-width space, stay in the run of letters they are in, also before its first letter (R4)
    * An apostrophe, `'` or `’`, between two letters stays in the run, so that "don't" is still given as "don't",
      which the lexicon of the aligner holds
    * A `.` between two runs of digits joins them into one number with points, said with "point" between its parts
    * A `,` followed by exactly three digits, after a first group of one to three digits, joins the groups into one
      grouped number, said as one number without the commas
5. A run of letters is also cut at the capitals of a joined name: before a capital that follows a lowercase letter, and
   before the last capital of a run of capitals that a lowercase letter follows, as `XMLParser` into "xml" and
   "parser". A run of capitals followed only by a lowercase `s` that ends the run stays one, as `URLs` into "urls"
6. A run of letters becomes its text in lower case, as today
7. A run of digits becomes the number in English words, each word a part: "416" as "four", "hundred", "sixteen",
   "2026" as "two", "thousand", "twenty", "six", with no "and". A run that starts with `0` and has more than one
   digit, or has more than 18 digits, is said digit by digit, "007" as "zero", "zero", "seven". Each part of a number
   with points is said so on its own, with "point" between them: "1.13.8" as "one point thirteen point eight", "0.25"
   as "zero point twenty five". The specifier's trial of R8 used this form and gave the right times, and the spec does
   not ask for the very words of the voice

A sentence whose words hold no digit, no punctuation inside a word, no symbol and no joined name passes only through
steps 1, 2, 4 without a cut and 6, which give what the old rule gave (R4).

The unknown word keeps its text, `emoji`, which the lexicon lacks and a test checks. Its constant is renamed from
`WORD_FOR_AN_EMOJI` to `WORD_THE_LEXICON_LACKS`, since it now stands for a symbol too. The rename and the move are a
commit of their own, before any change of behavior.

The times are checked with the real engine and aligner by a new test class, which makes each sentence as the plugin
does, cuts it into pieces with `ReadingSegments`, and aligns the audio of each piece twice: with the parts that
`partsOf` gives, and with the parts of the reference of the spec. A reference is given per word of the plugin, as the
words the spec lists for it, and words it does not list have their own text stripped and lowercased. Both alignments go
through `wordStartsOf`, so that each gives one start per word of the plugin, and the test compares them for every word
from a named first word after the code to the end of the sentence. The making of a piece's audio and the checks that
the models are in place, which `RealAlignerTest` holds today, move into a test helper that both classes use.

## Files

- `core/src/main/kotlin/com/ritenoar/aloudrite/core/AlignerWords.kt`: new. `partsOf` and `WORD_THE_LEXICON_LACKS`,
  moved from `WordAlignment.kt`, then the rule above
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/NumberWords.kt`: new. The English words of a run of digits
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt`: loses `partsOf` and the constant
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/AlignerWordsTest.kt`: new. The tests of `partsOf`, moved from
  `WordAlignmentTest.kt`, then the new cases
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/WordAlignmentTest.kt`: loses the tests of `partsOf`
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/RealEngineAndAligner.kt`: new test helper. The checks that the fp32
  model and the aligner model are in place, and the audio of a piece made by the engine
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/RealAlignerTest.kt`: uses the helper and the renamed constant
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/RealAlignerTimesTest.kt`: new. The times of R1, R2, R7 and R8
- `README.md`: the description of how the word heard is found (R6), and the description of the tests with the real
  aligner

`ReadingAloud.kt` and `HighlightFollowingMeasurement.kt` call `partsOf` and keep their calls, as it stays in the same
package.

## Tasks

- [x] Move `partsOf` and its constant from `WordAlignment.kt` to the new `AlignerWords.kt`, rename the constant to
  `WORD_THE_LEXICON_LACKS` and reword its comment to say it is given for what the voice says that the lexicon has no
  word for. Move the tests of `partsOf` from `WordAlignmentTest.kt` to the new `AlignerWordsTest.kt`, unchanged, and
  update `RealAlignerTest.kt` to the new name. Behavior is unchanged (R3, R4)
- [x] Move the checks that the models are in place and the making of a piece's audio out of `RealAlignerTest.kt` into
  the new `RealEngineAndAligner.kt`, and have `RealAlignerTest` use them. Its assertions are unchanged (R5)
- [x] In `AlignerWordsTest.kt`, add tests through `partsOf` for (R5, R7, R8):
    * a path, `research/2026-12-21-declines-and-run-outs/` between “ and ”, as "research", "two", "thousand",
      "twenty", "six", "twelve", "twenty", "one", "declines", "and", "run", "outs"
    * a path with a file name, `src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt`, ending in "word",
      "alignment", "kt"
    * joined names: `parseConfig`, `HighlightFollowingMeasurement`, `XMLParser`, `URLs` and
      `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1`, as the rule above gives them
    * a hash, `269ca8b`, as "two", "hundred", "sixty", "nine", "ca", "eight", "b"
    * numbers: `0`, `7`, `13`, `20`, `45`, `100`, `416`, `1000`, `2026`, `1000000`, `007` and a run of 19 digits
    * versions and a decimal: `1.13.8`, `2.0.2` and `0.25`, and `1.13.8.` at the end of a sentence
    * grouped numbers: `21,944,710` as "twenty", "one", "million", "nine", "hundred", "forty", "four", "thousand",
      "seven", "hundred", "ten", and `1,23`, which is not grouped, as "one", "twenty", "three"
    * a symbol that stands alone, `=`, `+`, `“=”` and ❤, as `WORD_THE_LEXICON_LACKS`, which replaces the assertion that
      ❤ is given as it is
    * `(Well-Known)!` as "well", "known", which replaces its assertion in the test of the splitting at white space,
      and `Don't` still as "don't"
    * found by the review, `S1`: a character that is not seen, as a zero-width space, and a combining mark before the
      first letter of a word, which stay in it as before
    * found during the work: a curly apostrophe and one beside a cut, a combining mark and a soft hyphen inside a word,
      which stay in it as before, a symbol with punctuation inside, `=-=`, a heart with a variation selector, `<=` and
      `$` as `WORD_THE_LEXICON_LACKS`, and a grouped number with a decimal
- [x] In `AlignerWordsTest.kt`, add a test that for every word of each of `TRIAL_SENTENCES`, as `ReadingSegments` finds
  them, `partsOf` gives the text split at white space, stripped of punctuation at both ends and lowercased, as before
  (R4)
- [x] In `WordAlignmentTest.kt`, add a test that the parts of
  `The research in “research/2026-12-21-declines-and-run-outs/”
  covers` with one interval per part give one start per word of the plugin, the path's being the start of its first
  part (R3)
- [x] Write `RealAlignerTimesTest.kt`, which skips as `RealAlignerTest` does where a model is missing, and at 1.0× and
  at 1.5× (R1, R2, R5, R7, R8):
    * for each of the sentences 1 to 10 under "Observed behavior" of the spec, each read as a paragraph of its own,
      with the words of the reference that the spec lists, asserts that every word from the first word after the code,
      path or first version to the end of the sentence starts within 0.25 seconds of its start in the reference
      alignment of the same audio. The first words are "covers" in 1 and 9, "in" in 2, "runs" in 3 and 8, "records" in
      4, "before" in 5, "returns" in 6, "at" in 7 and "to" in 10. A reference alignment that `wordStartsOf` rejects
      fails the test, naming the sentence
    * for the two sentences with a symbol that stands alone, asserts that `wordStartsOf` gives an alignment in which
      every word, the symbol among them, has a start
    * each failure names the sentence, the speed, the word and both starts
- [x] Run `RealAlignerTimesTest` and `AlignerWordsTest` at the commit of the tests, and confirm that at 1.0× the times
  fail for the sentences that "Observed behavior" shows to be wrong, 1, 2, 3, 4, 5, 9 and 10, and the alignment for
  both sentences with a symbol, and that the tests of the earlier tasks that pin existing behavior pass. Record the
  outcome in `record.md` (R5)
- [x] Write `NumberWords.kt`: the English words of a run of ASCII digits, as step 7 of the rule gives them (R1, R8)
- [x] Rewrite `partsOf` in `AlignerWords.kt` to the rule above, using `isPunctuation` of `ReadingSegments.kt` for the
  stripping as today, and `NumberWords.kt` for runs of digits. Keep each function at one level: the split at white
  space, the cut of a part into runs, the cut at capitals and the words of a run are separate functions (R1, R2, R4,
  R7, R8)
- [x] Update the comments of `partsOf` and of `WORD_THE_LEXICON_LACKS` to say what the aligner is given and why (R3)
- [x] Rewrite the sentence of the section of the highlight in `README.md` that says the plugin aligns the audio "with
  the words of the piece", to say that a word is given to the aligner as the words the voice says for it, as far as its
  characters tell: cut at the punctuation and symbols inside it, at the capitals of a joined name and between letters
  and digits, each number in words with "point" for the point of a version or a decimal and a grouped number as one,
  and a symbol that stands alone, like an emoji, as a word the aligner's lexicon lacks, while the highlight still covers
  the whole word. Add `RealAlignerTimesTest` to the paragraph on the tests that run the real aligner, saying what it
  compares and that it runs only where both models are in place (R6)

## Verification

- [x] `./gradlew :core:test --tests '*AlignerWordsTest' --tests '*WordAlignmentTest'` passes
- [x] With the fp32 model and the aligner model in place, `./gradlew :core:cleanTest :core:test --tests
  '*RealAlignerTimesTest' --tests '*RealAlignerTest'` passes and is not reported as skipped, at both speeds
- [x] Look at the starts that `RealAlignerTimesTest` prints or compares for sentences 1 and 10, and check them against
  the spec's references, as `AGENTS.md` asks of a unit that changes the text handed to the aligner
- [x] `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 ./gradlew :core:cleanTest :core:test --tests
  com.ritenoar.aloudrite.core.HighlightFollowingMeasurement`, run before and after the fix, shows no loss for the 11
  sentences of the trial in the share by the alignment, and both shares are recorded in `record.md`. They are an
  observation and need not be equal, as the audio of the engine and the pieces left out differ from run to run. That the
  words given for these sentences are the same as before is shown by the test in `AlignerWordsTest.kt` (R4)
- [x] `git diff` from the head of the default branch touches no file of `ReadingSegments`, `SpokenMarkdown`, the
  estimate or the engine (R3)
- [x] `./gradlew test` and `./gradlew buildPlugin` pass on the final tree
- [x] `npm run check-changes` passes

## Commit Points

- [x] The move of `partsOf` and its tests, the rename of the constant and the test helper `RealEngineAndAligner.kt`, a
  refactoring with no change of behavior
- [x] The tests of `AlignerWordsTest.kt`, `WordAlignmentTest.kt` and `RealAlignerTimesTest.kt`, before the code they
  cover, with the outcome of their run in `record.md`
- [x] `NumberWords.kt` and the new `partsOf`, with which every test passes
- [x] The README
