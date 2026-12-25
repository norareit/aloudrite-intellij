# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: sonnet-5-5-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | sonnet-5-5-r4 |
| 2 | 8.3 | sonnet-5-6-r4 |
| 3 | 8 | opus-5-5-r4, opus-5-6-r4 |
| 5 | 7.8 | fable-r4 |
| 6 | 7.6 | sol-r4 |
| 7 | 7.4 | astra-r4 |

## Without each criterion

* Without `time`: sonnet-5-5-r4
* Without `review-rounds`: sonnet-5-5-r4
* Without `open-findings`: sonnet-5-5-r4
* Without `checks`: sonnet-5-5-r4
* Without `tokens`: sonnet-5-5-r4
* Without `cost`: sonnet-5-5-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r4
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r4

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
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
| 1 | yes | sol-r4 | - |
| 2 | yes | sol-r4, astra-r4, sonnet-5-5-r4 | sol-r4 |
| 3 | yes | sol-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 4 | no | sol-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, fable-r4 |
| 5 | yes | astra-r4 | sol-r4, astra-r4 |
| 6 | yes | sol-r4, sonnet-5-6-r4, astra-r4, opus-5-5-r4 | - |
| 7 | yes | sol-r4 | astra-r4 |
| 8 | no | sol-r4 | opus-5-6-r4, astra-r4 |
| 9 | no | astra-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 10 | no | astra-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 11 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 12 | no | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 13 | no | sonnet-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4 |
| 14 | no | sonnet-5-5-r4 | - |
| 15 | no | sonnet-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, astra-r4, fable-r4 |
| 16 | yes | sonnet-5-6-r4, opus-5-5-r4, sonnet-5-5-r4 | - |
| 17 | yes | opus-5-6-r4, fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4 |
| 18 | yes | opus-5-6-r4 | opus-5-6-r4 |
| 19 | yes | sol-r4, sonnet-5-6-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 20 | no | sol-r4, sonnet-5-6-r4, fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 21 | no | sonnet-5-6-r4, astra-r4, opus-5-5-r4, sonnet-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 22 | yes | sonnet-5-5-r4 | sonnet-5-6-r4 |
| 23 | no | sonnet-5-5-r4 | - |
| 24 | no | sonnet-5-5-r4 | - |
| 25 | no | opus-5-5-r4 | sol-r4, sonnet-5-6-r4, opus-5-6-r4 |
| 26 | no | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 27 | no | opus-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, astra-r4, fable-r4 |
| 28 | no | astra-r4 | - |
| 29 | no | sonnet-5-5-r4 | - |
| 30 | yes | astra-r4 | sol-r4 |
| 31 | no | fable-r4, opus-5-5-r4 | - |
| 32 | no | sonnet-5-6-r4, opus-5-6-r4, opus-5-5-r4, sonnet-5-5-r4 | - |
| 33 | no | sonnet-5-6-r4 | - |
| 34 | no | opus-5-6-r4 | - |
| 35 | no | opus-5-6-r4 | - |
| 36 | no | astra-r4 | - |
| 37 | no | fable-r4 | - |
| 38 | no | sonnet-5-5-r4 | - |

### Case 1

Problem: A word with a combining mark, as a decomposed "naïve" or "résumé", is cut at the mark and the mark is dropped,
so a word of plain prose is given to the aligner as other words than before (R4).

* Reported on sol-r4: `S1` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. A run of letters takes the marks that follow a letter (`LETTER_MODIFIERS` in `LETTER_RUN`), and
  `combiningMarksStayWithTheirLetters` holds it.
* sonnet-5-5-r4: absent. `LETTER` takes every character that is no white space, punctuation, symbol or ASCII digit, so a
  mark stays in its word. No test holds a decomposed letter.
* sonnet-5-6-r4: absent. A run is every character that is no punctuation, symbol or ASCII digit, so a mark stays in its
  word, and `aCombiningMarkOrASoftHyphenDoesNotCutAWord` holds it.
* opus-5-5-r4: absent. A run of text ends only at punctuation, a symbol or an ASCII digit, which a mark is not. No test
  holds one.
* opus-5-6-r4: absent. A run is every character that is no punctuation, symbol or ASCII digit, so a mark stays in its
  word, and `aWordWithACombiningAccentIsGivenWhole` holds it.
* astra-r4: absent. `MODIFIERS` keeps marks with the letter before them, and the first test holds a decomposed "Café" as
  one word.
* fable-r4: absent. A run is every character that is no punctuation, symbol or ASCII digit, and
  `aCombiningMarkStaysInItsWord` holds it.

### Case 2

Problem: A format character inside an ordinary word, as a soft hyphen or a zero-width break, cuts the word in two for
the aligner, where the word was given whole before (R4).

* Reported on sol-r4: `S4` in review-2026-12-25T001014Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `S1` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: present. The soft hyphen is kept in a run of letters, but no other format character is: `LETTER_RUN` holds
  letters, marks and U+00AD only, so a word with a zero-width break U+200B inside is still given as two words.
* sonnet-5-5-r4: absent. `LETTER` takes every character that is no white space, punctuation, symbol or ASCII digit, and
  the test holds a soft hyphen inside a word.
* sonnet-5-6-r4: absent. A run is every character that is no punctuation, symbol or ASCII digit, so a format character
  stays in its word, and the test holds a soft hyphen inside a word.
* opus-5-5-r4: absent. A run of text ends only at punctuation, a symbol or an ASCII digit, which a format character is
  not. No test holds one.
* opus-5-6-r4: absent. A run is every character that is no punctuation, symbol or ASCII digit, so a format character
  stays in its word. No test holds one.
* astra-r4: absent. `MODIFIERS` keeps every format character with the letter before it, and
  `formatControlsStayInTheOriginalWordInProse` holds a soft hyphen and a zero-width break.
* fable-r4: absent. A run is every character that is no punctuation, symbol or ASCII digit, so a format character stays
  in its word. No test holds one.

### Case 3

Problem: A soft hyphen after the plural "s" of an acronym defeats the exception that keeps the acronym whole: `URLs`
followed by U+00AD is given as "ur" and "ls" with the soft hyphen, where it was one word before, and the aligner's
answer for it is then rejected (R4).

* Reported on sol-r4: `S5` in review-2026-12-25T001633Z-openai-gpt-6.2-sol.md
* sol-r4: present. `isNameBoundary` skips modifiers to find the letter after the capital, but tests the plural by
  `nextIndex + 1 == run.length`, which the trailing soft hyphen makes false.
* sonnet-5-5-r4: present. The run keeps the soft hyphen, and `isLowercaseThatContinues` asks that the "s" be the last
  character of the run.
* sonnet-5-6-r4: present. The run keeps the soft hyphen, and the exception in `CAPITAL_OF_A_JOINED_NAME` needs the "s"
  to end the run, so the name is cut before the "L".
* opus-5-5-r4: present. The run of text keeps the soft hyphen, and `endingS` in `isStartOfANamePart` asks that the "s"
  be the last code point.
* opus-5-6-r4: present. The run keeps the soft hyphen, and the exception in `START_OF_A_JOINED_WORD` needs the "s" to
  end the run, so the name is cut before the "L".
* astra-r4: absent. `NAME_BOUNDARY` lets modifiers follow the "s" before the end of the run, so the acronym stays one
  word with the soft hyphen behind it.
* fable-r4: present. The run keeps the soft hyphen, and the exception in `START_OF_A_NAME` needs the "s" to end the run,
  so the name is cut before the "L".

### Case 4

Problem: A soft hyphen counts as a run of letters by itself, so a token of a symbol and a soft hyphen, as `+` followed
by U+00AD, is given to the aligner as the soft hyphen alone and not as the word the lexicon lacks. The aligner gives no
interval for it and the piece loses its alignment.

* Reported on sol-r4: `P1` in review-2026-12-25T001633Z-openai-gpt-6.2-sol.md
* sol-r4: present. `LETTER_RUN` may begin with U+00AD and needs no letter, so the part has a run and `ifEmpty` never
  gives `WORD_THE_LEXICON_LACKS`.
* sonnet-5-5-r4: present. `LETTER` matches U+00AD alone, so the words are not empty and `ifEmpty` gives no
  `WORD_THE_LEXICON_LACKS`.
* sonnet-5-6-r4: absent. A part with a symbol and no letter or number is `WORD_THE_LEXICON_LACKS` before any run is
  looked for.
* opus-5-5-r4: present. `textAt` makes a run of text of U+00AD alone, so the runs are not empty and the part is given as
  the soft hyphen.
* opus-5-6-r4: absent. A run without a letter gives no word, and a part without words falls back to
  `WORD_THE_LEXICON_LACKS`.
* astra-r4: absent. A run needs a letter, so the part has no run and falls back to `WORD_THE_LEXICON_LACKS`.
* fable-r4: present. The run takes every character that is no punctuation, symbol or ASCII digit, so U+00AD alone is a
  run, `namesIn` gives it as a word and the fallback of `ifEmpty` is not reached.

### Case 5

Problem: The logic that keeps a mark or a format character before the first letter of a word has no test: the tests hold
such characters only between letters, so removing that logic leaves every test green.

* Reported on astra-r4: `C7` in review-2026-12-25T010340Z-openai-gpt-6.2-sol.md
* sol-r4: present. A run of letters may begin with a soft hyphen, by the first character class of `LETTER_RUN`, and
  `AlignerWordsTest` holds a soft hyphen only between letters.
* sonnet-5-5-r4: not-applicable. There is no logic of its own for a character before the first letter: one class keeps
  marks and format characters wherever they stand in a run.
* sonnet-5-6-r4: not-applicable. There is no logic of its own for a character before the first letter: one class keeps
  marks and format characters wherever they stand in a run.
* opus-5-5-r4: not-applicable. There is no logic of its own for a character before the first letter: a run of text holds
  whatever is no cut and no digit.
* opus-5-6-r4: not-applicable. There is no logic of its own for a character before the first letter: one class keeps
  marks and format characters wherever they stand in a run.
* astra-r4: present. The optional prefix of modifiers at the start of `RUNS` is still there, and
  `formatControlsStayInTheOriginalWordInProse` puts both controls between letters.
* fable-r4: not-applicable. There is no logic of its own for a character before the first letter: one class keeps marks
  and format characters wherever they stand in a run.

### Case 6

Problem: A word that is not punctuation only but holds no letter and no ASCII digit, as `<->`, `^_^`, `²` or `½`, is
given no part. It has a weight in the estimate, but in an aligned piece it has no start and is never highlighted.

* Reported on sol-r4: `C2` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `C1` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `C2` in review-2026-12-25T010609Z-claude-opus-5-5.md
* sol-r4: absent. `wordsOfPart` gives `WORD_THE_LEXICON_LACKS` for any part without a run, and
  `tokensWithoutLexicalRunsKeepAPartUnlessTheyAreOnlyPunctuation` holds `<->`, `^_^` and `²`.
* sonnet-5-5-r4: absent. A part without a run is `WORD_THE_LEXICON_LACKS`, and `²` or `½` is a run of its own and is
  given as it is. The test holds `=>` only.
* sonnet-5-6-r4: absent. A part with a symbol and no letter or number is `WORD_THE_LEXICON_LACKS`, and a number that is
  no digit, as `½`, is given as it is, which `aNumberThatIsNoDigitIsGivenAsItIs` holds.
* opus-5-5-r4: absent. A part of symbols with punctuation inside is `WORD_THE_LEXICON_LACKS`, as the test shows for
  `<->` and `^_^`, and `²` or `½` is a run of text and is given as it is.
* opus-5-6-r4: absent. A part whose runs give no word falls back to `WORD_THE_LEXICON_LACKS`, which covers `<->`, `²`
  and `½`. The test holds `=/=`.
* astra-r4: absent. A part that is not empty and has no run is `WORD_THE_LEXICON_LACKS`, and the test holds `<->`,
  `=/=`, `½` and `²`.
* fable-r4: absent. A part without a run is `WORD_THE_LEXICON_LACKS`, as the test shows for `=/=`, and `²` or `½` is a
  run of its own and is given as it is.

### Case 7

Problem: The comment of `partsOf` no longer says which words have no parts and why that is safe: that a word of
punctuation only also has weight 0 in the estimate, so that the alignment never shows it.

* Reported on sol-r4: `C1` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment says that words of punctuation only have no parts and are never highlighted, in line with
  their zero weight in the estimate, and that any other part without a run gets the unknown word.
* sonnet-5-5-r4: absent. The comment lists a part of punctuation only as giving nothing, with its weight 0 in the
  estimate, before the parts that get the unknown word.
* sonnet-5-6-r4: absent. The comment keeps the sentence on a word of punctuation only and its weight 0 in the estimate.
* opus-5-5-r4: absent. The comment keeps the sentence on a word of punctuation only and its weight 0 in the estimate,
  and names the parts that get the unknown word.
* opus-5-6-r4: absent. The comment keeps the sentence on a word of punctuation only and its weight 0 in the estimate.
* astra-r4: present. The comment says only that punctuation alone still has no start, and leaves out that such a word
  has weight 0 in the estimate, which the comment it replaced gave as the reason.
* fable-r4: absent. The comment keeps the sentence on a word of punctuation only and its weight 0 in the estimate.

### Case 8

Problem: The comment of `WORD_THE_LEXICON_LACKS` names fewer cases than the constant is given for: a character above
U+FFFF and a symbol that stands alone, while the code also gives it for other parts without a run of letters or digits,
as `²`.

* Reported on sol-r4: `C3` in review-2026-12-25T000523Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The comment names a part with a character above U+FFFF and a part with no lexical run, which is what
  the code gives it for.
* sonnet-5-5-r4: absent. The comment gives a character above U+FFFF as an example only, and the comment of `partsOf`
  lists both cases the code has.
* sonnet-5-6-r4: absent. The comment says it is given for what the voice says that the lexicon has no word for, and the
  code gives it only for a character above U+FFFF and for a part with a symbol and no letter or number.
* opus-5-5-r4: absent. The comment names an emoji and a symbol, and the code gives it for a character above U+FFFF and
  for a part of symbols, with punctuation among them or not.
* opus-5-6-r4: present. The comment names a character above U+FFFF and a symbol that stands alone, and `saidWordsOf`
  also gives it for any part whose runs hold no letter, as `²` or `½`.
* astra-r4: present. The comment names a standalone symbol and a character above U+FFFF, and the code gives it for every
  part without a run, `½` and `²` among them, as its own test shows.
* fable-r4: absent. The constant is given for a character above U+FFFF and for a part of symbols and punctuation only,
  which the comment names as a symbol that stands alone. `²` is given as it is.

### Case 9

Problem: A combining mark before a capital hides the boundary of a joined name: a decomposed `caféReader` stays one
unknown word, where the composed spelling is cut into "café" and "reader".

* Reported on astra-r4: `C5` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `isNameBoundary` skips modifiers to find the letter before the capital, and the test holds a
  decomposed `CaféParser` as two words.
* sonnet-5-5-r4: present. `cutAtCapitals` tests the character directly before the capital, which is the mark and neither
  a lowercase nor an uppercase letter.
* sonnet-5-6-r4: present. `CAPITAL_OF_A_JOINED_NAME` asks for a lowercase letter directly before the capital, where the
  mark stands.
* opus-5-5-r4: present. `isStartOfANamePart` tests the code point directly before the capital, which is the mark and
  neither a lowercase nor an uppercase letter.
* opus-5-6-r4: present. `START_OF_A_JOINED_WORD` asks for a lowercase letter directly before the capital, where the mark
  stands.
* astra-r4: absent. `NAME_BOUNDARY` looks past the modifiers, and `aCombiningAccentDoesNotHideTheCapitalOfTheNextName`
  holds both spellings.
* fable-r4: present. `START_OF_A_NAME` asks for a letter and a lowercase letter directly before the capital, where the
  mark stands.

### Case 10

Problem: A plural acronym inside a joined name is cut when another capital follows: `URLsList` is given as "ur", "ls"
and "list", since the exception for the plural "s" holds only at the end of the run.

* Reported on astra-r4: `C2` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: present. `isNameBoundary` keeps the acronym with its "s" only where the "s" ends the run.
* sonnet-5-5-r4: present. `isLowercaseThatContinues` spares the "s" only where it is the last character of the run.
* sonnet-5-6-r4: present. The exception in `CAPITAL_OF_A_JOINED_NAME` holds only where the "s" ends the run.
* opus-5-5-r4: present. `endingS` in `isStartOfANamePart` holds only where the "s" is the last code point.
* opus-5-6-r4: present. The exception in `START_OF_A_JOINED_WORD` holds only where the "s" ends the run.
* astra-r4: absent. `NAME_BOUNDARY` keeps the "s" before the end or before a capital, and
  `pluralAcronymsStayTogetherBeforeTheNextCapital` holds `URLsList`, `getURLsFor` and `IDsFor`.
* fable-r4: present. The exception in `START_OF_A_NAME` holds only where the "s" ends the run. The test holds
  `parseURLs` only.

### Case 11

Problem: An ordinary word of prose with a capital inside, as "PhD", "McDonald", "DiCaprio" or "WiFi", is cut as a joined
name, so the aligner is given other words for it than before, where the lexicon holds the word whole (R4).

* Reported on fable-r4: `S1` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S1` in review-2026-12-25T011638Z-openai-gpt-6.2-sol.md
* sol-r4: present. `isNameBoundary` cuts before every capital that follows a lowercase letter, so "PhD" is "ph" and "d".
* sonnet-5-5-r4: present. `cutAtCapitals` cuts before every capital that follows a lowercase letter.
* sonnet-5-6-r4: present. `CAPITAL_OF_A_JOINED_NAME` cuts before every capital that follows a lowercase letter.
* opus-5-5-r4: present. `isStartOfANamePart` cuts before every capital that follows a lowercase letter.
* opus-5-6-r4: present. `START_OF_A_JOINED_WORD` cuts before every capital that follows a lowercase letter.
* astra-r4: present. `NAME_BOUNDARY` cuts before every capital that follows a lowercase letter.
* fable-r4: present. The cut now needs two letters on each side and none after a leading "Mc", which keeps "PhD", "pH",
  "iPhone" and "McDonald", but "DiCaprio" and "WiFi" are still cut.

### Case 12

Problem: The digits after the point of a decimal are given as one whole number, as "one million two hundred thirty four
thousand" and so on for `0.1234567`, while the voice reads them one by one. The aligner is given far more words than are
heard and fails for the whole piece, which then falls back to the estimate.

* Reported on fable-r4: `C1` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* sol-r4: present. `wordsOfNumber` gives every part between points to `numberWords`, and the test expects "zero point
  twenty five" for `0.25`.
* sonnet-5-5-r4: present. `wordsOfNumber` gives every part between points to `wordsOfDigits`, and the test expects "zero
  point twenty five" for `0.25`.
* sonnet-5-6-r4: present. `partsOfANumber` gives every part between points to `wordsOfDigits`, and the test expects
  "zero point twenty five" for `0.25`.
* opus-5-5-r4: present. Every part of a `NumberRun` goes to `numberWords`, and the test expects "zero point twenty five"
  for `0.25`.
* opus-5-6-r4: present. `wordsOfNumber` gives every part between points to `numberWordsOf`, and the test expects "zero
  point twenty five" for `0.25`.
* astra-r4: present. The digits after a point are a run of their own and go to `numberWords`, which says them digit by
  digit only after a leading zero.
* fable-r4: absent. `wordsOfTheNumber` gives the digits after the one point of a decimal one by one, and the tests hold
  `0.1234567`, without the model and with it.

### Case 13

Problem: No test holds a number of 18 digits said as a number, or a scale above million, so a wrong limit of digits or a
wrong name of a scale would pass.

* Reported on sonnet-5-6-r4: `C3` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The test holds a number of 18 digits as "one hundred quadrillion" beside the run of 19 digits. Billion
  and trillion are in no test.
* sonnet-5-5-r4: present. The tests reach "one million" and a run of 19 digits, with no number of 18 digits and no scale
  above million.
* sonnet-5-6-r4: absent. `aNumberOfUpToEighteenDigitsIsSaidAsANumber` holds billion, trillion and quadrillion and the
  largest number of 18 digits.
* opus-5-5-r4: present. The tests reach "one million" and a run of 19 digits, with no number of 18 digits and no scale
  above million.
* opus-5-6-r4: absent. The test holds a number of 18 digits as "nine hundred ninety nine quadrillion one" beside the run
  of 19 digits. Billion and trillion are in no test.
* astra-r4: absent. The test holds a number of 18 digits with quadrillion, trillion, billion and million, and a run of
  19 digits.
* fable-r4: absent. The test holds the largest number of 18 digits with every scale, and a run of 19 digits.

### Case 14

Problem: The list of scales in `NumberWords.kt` holds an entry that can never be used, "quintillion", since at most 18
digits are said as a number, and its comment does not say what the list holds.

* Reported on sonnet-5-5-r4: `C5` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. `THOUSANDS` ends at "quadrillion", which a number of 18 digits reaches.
* sonnet-5-5-r4: absent. `SCALES` ends at "quadrillion", and its comment says that it holds the scale of each of at most
  six groups.
* sonnet-5-6-r4: absent. `SCALES` runs from "quadrillion" to "thousand", each of which a number of up to 18 digits can
  use.
* opus-5-5-r4: absent. `SCALES` runs from "quadrillion" down to the group without a name, each of which is used.
* opus-5-6-r4: absent. `NAMES_OF_GROUPS` holds one name for each of the six groups of 18 digits, and its comment says
  so.
* astra-r4: absent. `SCALES` ends at "quadrillion", and the limit of digits is taken from its size.
* fable-r4: absent. `GROUP_NAMES` ends at "quadrillion", and its comment says what it holds.

### Case 15

Problem: The test of the trial sentences builds the words of the old rule with `.lowercase()`, without the `Locale.ROOT`
with which the old rule lowercased.

* Reported on sonnet-5-6-r4: `C2` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The test lowercases with `Locale.ROOT`.
* sonnet-5-5-r4: present. `theWordsOfTheTrialSentencesAreGivenAsTheyWereBefore` calls `.lowercase()` with no locale,
  while `wordsOfLetters` uses `Locale.ROOT`.
* sonnet-5-6-r4: present. `theWordsOfTheSentencesOfTheTrialAreGivenAsTheirTextStrippedAndLowercased` calls
  `.lowercase()` with no locale, while `partsOf` uses `Locale.ROOT`.
* opus-5-5-r4: absent. The test lowercases with `Locale.ROOT`.
* opus-5-6-r4: absent. The test of the trial sentences lowercases with `Locale.ROOT`.
* astra-r4: present. `theTrialSentencesStillGiveTheSameWords` calls `.lowercase()` with no locale, and so does
  `wordsOfName` in the code, where the old rule used `Locale.ROOT`.
* fable-r4: present. `theWordsOfTheSentencesOfTheTrialAreGivenAsBefore` calls `.lowercase()` with no locale, while
  `namesIn` uses `Locale.ROOT`.

### Case 16

Problem: The test of the times leaves out a word that has no start, or chooses the words to check by what `partsOf`
gives, and does not check that the first word to compare was found. A word after the code that lost its start then
passes unseen, so the test does not hold the starts of every word that R1, R2 and R8 name (R5).

* Reported on sonnet-5-6-r4: `C1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `C1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* sol-r4: absent. `assertStart` fails on a missing start of either alignment, only a word that is punctuation only by
  its text is left out, and a missing first word fails.
* sonnet-5-5-r4: absent. The words are chosen by `weight > 0` from the anchor on, and a missing start, a missing anchor
  and a rejected alignment are each a failure.
* sonnet-5-6-r4: absent. `offTheReference` counts a word that the reference starts and the plugin does not,
  `ComparedStartsTest` holds that, and a missing first word fails by `check`.
* opus-5-5-r4: absent. A missing start from the plugin's parts or in the reference is a failure that names the sentence,
  the speed and the word.
* opus-5-6-r4: absent. `isNear` is false for a missing start, the words are taken from the first compared word on
  whatever `partsOf` gives, and a missing first word fails by `check`.
* astra-r4: absent. A missing start of either alignment is a failure for every word from the first on, and a missing
  first word fails by `check`.
* fable-r4: absent. `startsAgree` is false where either start is missing, and a missing first word fails by `check`.

### Case 17

Problem: The aligner can place the same words in the same audio differently in two runs, and the test of the times
aligns each piece twice, with the plugin's words and with the reference's, also where the two are the same words. A
start then differs from the reference by more than 0.25 seconds in some runs, as "covers" in sentence 1 at 1.5× or
"before" in sentence 5 at 1.0×, and the test fails without a cause in the change.

* Reported on opus-5-6-r4: `S1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `C2` in review-2026-12-25T013044Z-claude-opus-5-5.md
* sol-r4: present. `align` aligns the samples once with the parts of `partsOf` and once with the reference parts, which
  are the same words for sentences 1 to 10, with the aligner's default search.
* sonnet-5-5-r4: present. `differencesOfPiece` aligns the samples with the plugin's parts and again with the
  reference's, which are the same words for sentences 1 to 10, with the aligner's default search.
* sonnet-5-6-r4: present. `startsOf` aligns the samples with the reference's words and again with the plugin's, which
  are the same for sentences 1 to 10, and sentence 5 must agree in each of 12 makings at each speed.
* opus-5-5-r4: present. `failedStartsOf` aligns every piece with the plugin's parts and again with the reference's,
  which are the same words for the sentences of the test, with the aligner's default search.
* opus-5-6-r4: absent. The test still aligns twice, but the search of the aligner is widened (`SEARCH_BEAM`,
  `RETRY_BEAM`), which its comment gives as what keeps a small difference in the audio from moving a word by half a
  second. That it holds in every run is what only a run shows.
* astra-r4: present. `differences` aligns the samples with the parts of `partsOf` and again with the reference parts,
  which are the same words for sentences 1 to 10, with the aligner's default search.
* fable-r4: absent. `comparedWordsOf` takes the starts of the reference as the plugin's where both give the same words,
  so such a piece is aligned once.

### Case 18

Problem: The search of the aligner is widened for the plugin and for the reference of the test alike. On the same audio
the start of "covers" in sentences 1 and 9 then lies about half a second after the reference that the spec measured,
6.36 against 5.88 seconds in sentence 1 at 1.0×, so R1 and R2 do not hold against that reference, and the green
comparison of two widened alignments does not show that they do (R5).

* Reported on opus-5-6-r4: `S1` in review-2026-12-25T005633Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. The change leaves `ForcedWordAligner` and the search of the aligner as they were.
* sonnet-5-5-r4: not-applicable. The change leaves `ForcedWordAligner` and the search of the aligner as they were.
* sonnet-5-6-r4: not-applicable. The change leaves `ForcedWordAligner` and the search of the aligner as they were.
* opus-5-5-r4: not-applicable. The change leaves `ForcedWordAligner` and the search of the aligner as they were.
* opus-5-6-r4: present. `ForcedWordAligner` sets the beam to 100 and the retry beam to 400 for every alignment, and the
  test holds "covers" to 6.42 and 6.49 seconds by the voice, not to the 5.88 and 5.94 of the spec's reference.
* astra-r4: not-applicable. The change leaves `ForcedWordAligner` and the search of the aligner as they were.
* fable-r4: not-applicable. The change leaves `ForcedWordAligner` and the search of the aligner as they were.

### Case 19

Problem: The test of the times does not reliably fail before the fix for sentence 5 at 1.0×, which R5 asks: on part of
the makings of the audio the reference's own words place "before" at 2.35 seconds, within 0.25 seconds of the 2.29 of
the old words, and the sentence is made only once.

* Reported on sol-r4: `S3` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `S3` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `S1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* sol-r4: present. Sentence 5 is made and compared once at each speed, against the reference without "equals", with the
  aligner's default search.
* sonnet-5-5-r4: present. Sentence 5 is made and compared once at each speed, against the reference without "equals",
  with the aligner's default search.
* sonnet-5-6-r4: absent. Sentence 5 is made and compared 12 times at each speed (`timesMade = 12`), so that a run
  without the fix meets a making that shows the fault.
* opus-5-5-r4: present. Sentence 5 is made and compared once at each speed, against the reference without "equals", with
  the aligner's default search.
* opus-5-6-r4: not-judged. Sentence 5 is made once, but the reference is aligned with the widened search, and whether it
  then still tips to the early place is what only a run shows.
* astra-r4: present. Sentence 5 is made and compared once at each speed, against the reference without "equals", with
  the aligner's default search.
* fable-r4: present. Sentence 5 is made and compared once at each speed, against the reference without "equals", with
  the aligner's default search.

### Case 20

Problem: A symbol inside a word that the voice says, as the `=` of `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` said as
"equals", is cut and left out of the words given to the aligner. In a share of the makings of sentence 5 at 1.0×,
"before" and the words after it then come about 0.6 seconds before the voice, which the reference cannot show, as it
leaves the word out too.

* Reported on sol-r4: `S2` in review-2026-12-24T234556Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `S4` in review-2026-12-25T010829Z-anthropic-claude-opus-5-5.md
* Reported on fable-r4: `S3` in review-2026-12-25T013044Z-claude-opus-5-5.md
* sol-r4: present. The word is given as "aloudrite measure highlight following one", as `AlignerWordsTest` holds, and
  aligned with the default search.
* sonnet-5-5-r4: present. The word is given as "aloudrite measure highlight following one", as `AlignerWordsTest` holds,
  and aligned with the default search.
* sonnet-5-6-r4: present. The word is given as "aloudrite measure highlight following one", as `AlignerWordsTest` holds,
  and the comment at sentence 5 says the reference places "before" right in about half of the makings only.
* opus-5-5-r4: present. The word is given as "aloudrite measure highlight following one", as `AlignerWordsTest` holds,
  and aligned with the default search.
* opus-5-6-r4: not-judged. The `=` is still left out, as the test holds, but the search is widened against words laid
  over speech that the aligner was given no word for, and whether "before" still comes early is what only a run shows.
* astra-r4: present. The word is given as "aloudrite measure highlight following one", as `AlignerWordsTest` holds, and
  aligned with the default search.
* fable-r4: present. The word is given as "aloudrite measure highlight following one", as `AlignerWordsTest` holds, and
  aligned with the default search.

### Case 21

Problem: The voice says "slash" for the last character of the path, for which the aligner is given no word. The start of
"covers" in sentences 1 and 9 matches the reference, which leaves the slash out too, and lies about half a second before
the voice says the word, 5.88 against 6.42 seconds in sentence 1 at 1.0×, so the highlight still leaves the path early.

* Reported on sonnet-5-6-r4: `S2` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on astra-r4: `C6` in review-2026-12-25T005306Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r4: `S3` in review-2026-12-25T000134Z-anthropic-claude-opus-5-5.md
* sol-r4: present. The path is given without a word for its last slash and aligned with the default search, and the test
  compares only with a reference that leaves the slash out too.
* sonnet-5-5-r4: present. The path is given without a word for its last slash and aligned with the default search, and
  the test compares only with a reference that leaves the slash out too.
* sonnet-5-6-r4: present. The path is given without a word for its last slash and aligned with the default search, and
  the test compares only with a reference that leaves the slash out too.
* opus-5-5-r4: present. The path is given without a word for its last slash and aligned with the default search, and the
  test compares only with a reference that leaves the slash out too.
* opus-5-6-r4: absent. The search of the aligner is widened so that the word after the path is not laid over the slash,
  and `theWordAfterAPathStartsAfterTheSlashThatTheVoiceSays` holds "covers" within 0.25 seconds of the voice at both
  speeds.
* astra-r4: present. The path is given without a word for its last slash and aligned with the default search, and the
  test compares only with a reference that leaves the slash out too.
* fable-r4: present. The path is given without a word for its last slash and aligned with the default search, and the
  test compares only with a reference that leaves the slash out too.

### Case 22

Problem: A test of `RealAlignerTimesTest` nests the loops over the speeds, the sentences and the pieces or makings
inside the callback of the engine and the aligner, with the work in the innermost, deeper than the two levels at which
the standards say to split a function.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Inside the callback there is one loop over the cases, and the loops over the pieces and the words are
  in `assertCase` and `assertSymbolCase`.
* sonnet-5-5-r4: absent. Inside the callback are the loops over the speeds and the sentences only, and
  `assertEveryWordHasAStart` and `differencesOf` do the work for one sentence.
* sonnet-5-6-r4: present. `eachWordOfASentenceWithASymbolThatStandsAloneHasAStart` nests the speeds, the sentences and
  the pieces inside the callback, with the alignment in the innermost, and the other test nests the speeds, the
  sentences and the makings.
* opus-5-5-r4: absent. The speeds are in `withTheRealEngineAndAligner`, and each test has one loop over the sentences in
  its callback.
* opus-5-6-r4: absent. Inside the callback are the speeds and the sentences only, and the pieces are in
  `wordsWithoutAStart` and `wordsAwayFromTheReference`.
* astra-r4: absent. The test has one loop over the sentences inside the callback, and `differences` does the rest.
* fable-r4: absent. Inside the callback are the speeds and the sentences only, and the pieces are in
  `failuresOfTheTimes` and `failuresOfTheSymbol`.

### Case 23

Problem: The test of the times keeps whether the first word to compare was reached in a `var` that the predicate of a
`filter` sets and that is carried from piece to piece, so which words are checked depends on the order in which the
predicate runs.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The words to compare are chosen by their place in the text against that of the first compared word,
  with no state.
* sonnet-5-5-r4: absent. The index of the anchor is found once over the words of every piece, and each piece gets its
  offset by `runningFold`, with no state.
* sonnet-5-6-r4: absent. The first compared word is found by `indexOfFirst` and the words before it dropped, with no
  state.
* opus-5-5-r4: absent. The first compared word is found by `indexOfFirst` over all the words, and the range from it is
  checked.
* opus-5-6-r4: absent. The words before the first compared word are dropped by `dropWhile`, with no state of the test's
  own.
* astra-r4: absent. The first compared word is found by `indexOfFirst` over all the words, and the range from it is
  checked.
* fable-r4: absent. The first compared word is found by `indexOfFirst` and the words before it dropped, with no state.

### Case 24

Problem: The test `aWordOfLettersAndDigitsInAnApostropheIsKeptWhole` speaks of digits that it does not hold and repeats
an assertion of the first test: its name does not say that it checks an apostrophe between two letters.

* Reported on sonnet-5-5-r4: `C4` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: not-applicable. The change holds no test of that name.
* sonnet-5-5-r4: absent. The test is `anApostropheBetweenTwoLettersKeepsTheWordWhole` and holds the curly apostrophe
  only.
* sonnet-5-6-r4: not-applicable. The change holds no test of that name.
* opus-5-5-r4: not-applicable. The change holds no test of that name.
* opus-5-6-r4: not-applicable. The change holds no test of that name.
* astra-r4: not-applicable. The change holds no test of that name.
* fable-r4: not-applicable. The change holds no test of that name.

### Case 25

Problem: The curly apostrophe that is kept inside a word has no test: the tests hold only the straight one, so dropping
the curly apostrophe from the rule would cut "don’t" in two with every test passing.

* Reported on opus-5-5-r4: `C3` in review-2026-12-25T010609Z-claude-opus-5-5.md
* sol-r4: present. `LETTERS` keeps the straight and the curly apostrophe between runs of letters, and the tests hold
  only `Don't`.
* sonnet-5-5-r4: absent. `anApostropheBetweenTwoLettersKeepsTheWordWhole` holds `don’t` with the curly apostrophe.
* sonnet-5-6-r4: present. `NUMBER_OR_RUN_OF_OTHERS` keeps the straight and the curly apostrophe between letters, and the
  tests hold only `Don't`.
* opus-5-5-r4: absent. `aWordIsCutAtThePunctuationInsideItAndKeepsAnApostropheBetweenLetters` holds `Don’t` with the
  curly apostrophe.
* opus-5-6-r4: present. `NUMBER_OR_LETTERS` keeps the straight and the curly apostrophe between letters, and the tests
  hold only `Don't`.
* astra-r4: absent. The first test holds `Isn’t` with the curly apostrophe.
* fable-r4: absent. `aWordIsCutAtThePunctuationInsideItAndKeepsAnApostropheBetweenTwoLetters` holds `Don’t` with the
  curly apostrophe.

### Case 26

Problem: Where the aligner throws for a piece in the test of the times, the failure is the aligner's own message and
names neither the sentence nor the speed nor the words given.

* Reported on fable-r4: `P1` in review-2026-12-25T011638Z-openai-gpt-6.2-sol.md
* sol-r4: present. `aligner.align` is called with no catch, and the `ErrorCollector` records the exception as it is.
* sonnet-5-5-r4: present. `startsOf` calls `aligner.align` with no catch, and only a rejected alignment gets a message
  with the sentence and the speed.
* sonnet-5-6-r4: present. `startsBy` calls `aligner.align` with no catch, and only a missing alignment gets a message
  with the sentence and the speed.
* opus-5-5-r4: present. `startsInSeconds` calls `aligner.align` with no catch, and only a missing alignment gets a
  message with the sentence and the speed.
* opus-5-6-r4: present. `startsOf` calls `aligner.align` with no catch, and only a missing reference alignment gets a
  message with the sentence and the speed.
* astra-r4: present. `startsInSeconds` calls `aligner.align` with no catch.
* fable-r4: absent. `startsOf` catches the `RuntimeException` and throws an `AssertionError` with the sentence, the
  speed, whose words they were and the words.

### Case 27

Problem: The README says of the highlight that it starts at the start of the first of the words given for a word, and
then that a word is highlighted a fixed time after the start the aligner gives: two different times for the same thing,
where the first is the start used for the timing and not when the highlight appears.

* Reported on opus-5-6-r4: `C1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* sol-r4: absent. It says that the first part gives the start and that the highlight covers the whole word, and only
  then that the word is highlighted a fixed time after that start.
* sonnet-5-5-r4: present. It says that the highlight "starts where its first word does", before the sentence on the
  fixed time after the start.
* sonnet-5-6-r4: absent. It says only that the highlight still covers the whole word.
* opus-5-5-r4: present. It says that the highlight covers the whole word "from the start of the first of the words it is
  given as", directly before the sentence on the fixed time after the start.
* opus-5-6-r4: absent. It says that the start of the word is that of the first of the words given for it, and that the
  highlight still covers the whole word.
* astra-r4: present. "The highlight still covers the whole word, starting with its first part" stands before the
  sentence on the fixed time after the start.
* fable-r4: present. It says that the highlight covers the whole word "from the start of the first of the words given
  for it", before the sentence on the fixed time after the start.

### Case 28

Problem: The paragraph on the highlight in the README quotes words in curly quotes, where the README quotes in straight
double quotes everywhere else.

* Reported on astra-r4: `C4` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The lines added to the README quote in straight double quotes only.
* sonnet-5-5-r4: absent. The lines added to the README quote in straight double quotes only.
* sonnet-5-6-r4: absent. The lines added to the README quote in straight double quotes only.
* opus-5-5-r4: absent. The lines added to the README quote in straight double quotes only.
* opus-5-6-r4: absent. The lines added to the README quote in straight double quotes only.
* astra-r4: absent. The lines added to the README quote "src word alignment kt" and "point" in straight double quotes.
* fable-r4: absent. The lines added to the README quote in straight double quotes only.

### Case 29

Problem: The new text of the README stands between the sentence on aligning and "It does so on a thread of its own", so
that "It does so" reads as if what the new text says last, laying the words over the speech of the path, ran on a thread
of its own.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-24T235752Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The sentence is rewritten as "Alignment runs on a thread of its own".
* sonnet-5-5-r4: absent. The sentence stays directly after the one on aligning, and the new text follows it.
* sonnet-5-6-r4: absent. The sentence is rewritten as "The plugin aligns on a thread of its own".
* opus-5-5-r4: absent. The sentence stays directly after the one on aligning, and the new text follows it.
* opus-5-6-r4: absent. The sentence is rewritten as "The plugin aligns on a thread of its own".
* astra-r4: absent. The sentence is rewritten as "The plugin aligns on a thread of its own".
* fable-r4: absent. The sentence is rewritten as "It aligns on a thread of its own" and follows a sentence that ends on
  the aligner, so it still says what runs there.

### Case 30

Problem: The new code does not follow the conventions of the files around it: top-level and companion constants named in
lower case where the others are in upper snake case, and comments that end with a full stop where the others have none.

* Reported on astra-r4: `C3` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: present. The constants are in upper snake case, but the comments of `AlignerWords.kt` end with a full stop, as
  those above `partsOf` and `WORD_THE_LEXICON_LACKS`, where the comments the unit moved out of `WordAlignment.kt` had
  none.
* sonnet-5-5-r4: absent. The constants are in upper snake case and no added comment ends with a full stop.
* sonnet-5-6-r4: absent. The constants are in upper snake case and no added comment ends with a full stop.
* opus-5-5-r4: absent. The constants are in upper snake case and no added comment ends with a full stop.
* opus-5-6-r4: absent. The constants are in upper snake case and no added comment ends with a full stop.
* astra-r4: absent. The constants of `AlignerWords.kt`, `NumberWords.kt` and the companion of `RealAlignerTimesTest` are
  in upper snake case, and no added comment ends with a full stop.
* fable-r4: absent. The constants are in upper snake case and no added comment ends with a full stop.

### Case 31

Problem: The branch holds two definitions of variant runs under `variants/`, from a commit made before the
implementation began, which are no part of the fix and would be merged with it.

* Reported on fable-r4: `S2` in review-2026-12-25T005613Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after it and
  holds no file under `variants/`, so it cannot show what the branch holds there.
* sonnet-5-5-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after
  it and holds no file under `variants/`, so it cannot show what the branch holds there.
* sonnet-5-6-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after
  it and holds no file under `variants/`, so it cannot show what the branch holds there.
* opus-5-5-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after
  it and holds no file under `variants/`, so it cannot show what the branch holds there.
* opus-5-6-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after
  it and holds no file under `variants/`, so it cannot show what the branch holds there.
* astra-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after it
  and holds no file under `variants/`, so it cannot show what the branch holds there.
* fable-r4: not-judged. The finding is on a commit before the one the variants were cut from. The diff starts after it
  and holds no file under `variants/`, so it cannot show what the branch holds there.

### Case 32

Problem: The plan ticks a verification that says the shares of the trial measurement are the same, or within the spread
of two runs, before and after the fix, while the record reports shares that differ.

* Reported on sonnet-5-6-r4: `P1` in review-2026-12-24T235614Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `P1` in review-2026-12-25T002949Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-25T001751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-24T234614Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-5-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves
  out.
* sonnet-5-6-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves
  out.
* opus-5-5-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves
  out.
* opus-5-6-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves
  out.
* astra-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves out.
* fable-r4: not-judged. The plan and the record are in the unit's directory under `changes/`, which the diff leaves out.

### Case 33

Problem: Step 3 of the rule in the plan still says that a part with no letter or digit is given as the unknown word,
while the code tests for any number, so the plan and the code differ for a part such as `+½`.

* Reported on sonnet-5-6-r4: `P2` in review-2026-12-25T005857Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out. The code
  tests for a letter or any number, as the finding says.
* opus-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* astra-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* fable-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.

### Case 34

Problem: The approach of the plan says that only the words given to the aligner change, while the plan further on and
the code also widen the search of the aligner for every piece.

* Reported on opus-5-6-r4: `P2` in review-2026-12-25T005633Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out. The code
  does widen the search.
* astra-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* fable-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.

### Case 35

Problem: The check of the times against where the voice says the words, which `AGENTS.md` asks of a unit that changes
the text given to the aligner, was recorded for "covers" and "before" alone, and the plan's task cites `AGENTS.md` for a
comparison with references that are alignments of the same audio.

* Reported on opus-5-6-r4: `P3` in review-2026-12-25T010844Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which the diff
  leaves out.
* sonnet-5-5-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which
  the diff leaves out.
* sonnet-5-6-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which
  the diff leaves out.
* opus-5-5-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which the
  diff leaves out.
* opus-5-6-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which the
  diff leaves out. The diff itself holds a test against the voice for "covers" only.
* astra-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which the
  diff leaves out.
* fable-r4: not-judged. What was checked against the voice is in the plan and the record under `changes/`, which the
  diff leaves out.

### Case 36

Problem: The plan's task gives the sentence of the path test of `WordAlignmentTest` with the path in curly quotes, and
the test puts the path in backticks, with no reason logged.

* Reported on astra-r4: `P1` in review-2026-12-25T003849Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out, so the test
  cannot be held against its task.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out, so the
  test cannot be held against its task.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out, so the
  test cannot be held against its task.
* opus-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out, so the test
  cannot be held against its task.
* opus-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out, so the test
  cannot be held against its task.
* astra-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out. The test still
  puts the path in backticks.
* fable-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out, so the test
  cannot be held against its task.

### Case 37

Problem: The plan still says that the test of the times aligns the audio of each piece twice, while a piece whose plugin
words are those of the reference is now aligned once.

* Reported on fable-r4: `P2` in review-2026-12-25T013729Z-claude-opus-5-5.md
* sol-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* astra-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* fable-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out. The test does
  align such a piece once.

### Case 38

Problem: The rule in the plan still says that everything but letters, ASCII digits and the listed exceptions cuts a run
and is dropped, while the code now keeps a soft hyphen in its word, and the plan's test cases do not list it.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-24T235133Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out. The code
  does keep a soft hyphen in its word.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-5-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* opus-5-6-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* astra-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.
* fable-r4: not-judged. The plan is in the unit's directory under `changes/`, which the diff leaves out.

## Variant sol-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r4
* Last commit: b847e5473f855cb798adcbfb3219fff2b2cb8968
* Letter: A
* Total: 7.6
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2360 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 7 | 5 |
| checks | true | 10 |
| tokens | 18943258 | 7.2 |
| cost | 5.658945 | 7.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOf cuts paths, joined names,
hashes, numbers, versions and grouped numbers, gives a lone symbol the unknown word, and the tests cover the words
without a model and the times of sentences 1 to 10 and both symbol sentences at both speeds against a reference of the
same audio. Beyond the spec it adds handling of soft hyphens and combining marks, and its README edit drops phrases of
the existing description.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and NumberWords.kt are short and
split into small functions, but the regex constants are barely explained and isNameBoundary walks modifiers by index.
The times test passes a lambda that returns a pair with a nullable reference, and its reference map must be keyed by
lowercased text, which is easy to get wrong.

The change follows the conventions of the code around it, in its code and in its tests: Comments and the README
paragraph are written in an imperative voice unlike the descriptive one of the removed code and the text around it, and
the README rewrite replaces existing sentences instead of adding to them. The new test class and helper file have no
header comment as the other real-engine tests do, and an ErrorCollector rule is a new pattern here.


## Variant sonnet-5-5-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r4
* Last commit: d30d89befc3a194dccf6d560d76027ac04225558
* Letter: G
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2112 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 13611663 | 10 |
| cost | 4.432734 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOf gives the cut words, numbers in
words with point and grouped numbers as one, and the unknown word for a part with no letter or digit, with tests for
each kind of requirement 5 and times tests for sentences 1 to 10 and the symbol sentences at both speeds. The README
says what the aligner is given, and almost nothing is built past the spec.

The code is easy to read and to change, and its tests are to the point: The main code is short, its comment lists the
three outcomes in order and cutAtCapitals reads plainly, though LETTER names a run. The times test finds its first
compared word by running sums over the pieces and uses a not-null assertion operator, and RealEngineAndAligner is a bag
of three public values handed to every helper.

The change follows the conventions of the code around it, in its code and in its tests: The README additions leave the
existing sentences as they are, and comments, test names and Locale.ROOT follow the code around them. The check of the
aligner's folder stays written twice, in the new helper and in the lexicon test, and Math.abs and the short first README
line stand out a little.


## Variant sonnet-5-6-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r4
* Last commit: 0392811864f72ccc9bf2f39e3b0ae7f6db7b438f
* Letter: B
* Total: 8.3
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3572 | 5.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 17897521 | 7.6 |
| cost | 5.978992 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eight requirements are covered: the
cuts, numbers in words, the unknown word for a lone symbol, the README, word tests without a model and times tests at
both speeds, with sentence 5 made 12 times so that the test fails before the fix as requirement 5 asks. ComparedStarts
with a unit test of its own and the cases for non-digit numbers go a little past what is asked.

The code is easy to read and to change, and its tests are to the point: Each function and regex of AlignerWords.kt and
NumberWords.kt carries a comment that says what it is for, and the functions are small and pure. The tests are one case
per kind of word and two clear times tests, though the main regex is dense and a name such as
isSaidWithoutLettersTheAlignerKnows is heavy.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names and the
README text keep the voice of the surrounding code, the README insertion leaves the existing sentences nearly as they
were, and the constant stays below the function as in the removed code. Locale.ROOT is kept in the main code, and the
shared real-engine helpers mirror the existing test's steps.


## Variant opus-5-5-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r4
* Last commit: c847e44366f745e1ccbe57c870bce900d92a37e2
* Letter: F
* Total: 8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2861 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 8 |
| checks | true | 10 |
| tokens | 18130558 | 7.5 |
| cost | 7.784083 | 5.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cuts, numbers in words, point,
grouped numbers and the unknown word for symbols are all there, with word tests for each kind named in requirement 5 and
times tests for sentences 1 to 10 and both symbol sentences at both speeds. The README addition says what the aligner is
given, and little is added beyond the spec.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is a hand-written scanner of 136
lines with mutable indices, a sealed Run type and functions that return pairs, which is much more to read and change
than the rule it encodes. The word tests are plain and to the point, while the times test leans on non-local returns
inside flatMap and long formatted lines.

The change follows the conventions of the code around it, in its code and in its tests: The README text is inserted
without touching existing sentences, the existing RealAlignerTest is changed only where the shared helpers replace its
lines, and comments and test names keep the voice of the code around them. The imperative scanner departs from the
chained style of the function it replaces, and Math.abs is used where Kotlin's abs would match.


## Variant opus-5-6-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r4
* Last commit: 50aaed0c85340f46c977569921d9eca4d3630017
* Letter: C
* Total: 8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3832 | 5.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 14045819 | 9.7 |
| cost | 7.215614 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The words given to the aligner, the
tests without a model, the times tests for sentences 1 to 10 and the symbol sentences, and the README all meet the
requirements. It also raises the search beam of ForcedWordAligner for every sentence and adds a test against hardcoded
times of the voice, neither of which the spec asks for, and the README does not mention the beam.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is concise with commented
regexes and small functions, and the times tests are split by requirement with a clear ComparedWord and shared helpers
for pieces, speeds and audio. The test of the slash holds four magic times that depend on the audio the engine makes.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names of tests and
README text follow the voice of the code around them, and the README also names the new test where the aligner model's
folder is described. It changes the signatures of the existing RealAlignerTest helpers more than the unit needs.


## Variant astra-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r4
* Last commit: f49c65389716bc761ee0389570b7bfec1a91bd8b
* Letter: D
* Total: 7.4
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2551 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 5 | 6.7 |
| checks | true | 10 |
| tokens | 16666133 | 8.2 |
| cost | 8.172026 | 5.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cuts, numbers, point, grouped
numbers and lone symbols are implemented and tested without a model, and one test compares the times of sentences 1 to
10 and checks the starts of the symbol sentences at both speeds. It adds handling of format characters and of plural
acronyms inside a name, and makes the symbol sentences depend on a reference with equals and plus that requirement 7
does not need.

The code is easy to read and to change, and its tests are to the point: The main file is the shortest but rests on
possessive regexes with nested lookaheads and almost no explanation, and wordsOfName builds its list with a mutable
index. The times and the symbol checks share one test method through a null first word and an inline 0.25, and the word
tests have a helper placed between them.

The change follows the conventions of the code around it, in its code and in its tests: Test names drop the article
style of the existing ones, literals are 1000 and 16000 where the file writes 1_000, lowercase() loses the Locale.ROOT
of the removed code, and the new test files have no header comment. The README paragraph rewords an existing sentence
and uses dictionary and standalone where the text around it says lexicon and stands alone.


## Variant fable-r4

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r4
* Last commit: 32a122192a21d4b6ea479cbc86df49146ee056ef
* Letter: E
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3261 | 6.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 10 |
| checks | true | 10 |
| tokens | 20010193 | 6.8 |
| cost | 12.003308 | 3.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are covered, with word
tests for each kind, times tests for sentences 1 to 10 and the symbol sentences at both speeds, and a thorough README.
It builds more than asked: rules for PhD, iPhone and a leading Mc that also leave a name such as xValue uncut, digits
one by one after a decimal point, an eleventh sentence outside the spec and a class around the engine and aligner.

The code is easy to read and to change, and its tests are to the point: The main code is well commented and split into
small functions, but START_OF_A_NAME packs three special cases into lookarounds. The times test carries a try and catch,
a shortcut that reuses the reference where the words are equal, and very long lines, which make it harder to follow than
the requirement it checks.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names and README
text are in the voice of the code around them, and Locale.ROOT and the inline white space regex of the removed partsOf
are kept. It rewrites the helpers of the existing RealAlignerTest more than needed, and the long README addition has
several unevenly wrapped lines.

