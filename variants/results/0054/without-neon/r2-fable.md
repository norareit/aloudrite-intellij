# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: opus-5-5-r2, fable-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.3 | opus-5-5-r2, fable-r2 |
| 3 | 8.2 | sonnet-5-6-r2 |
| 4 | 7.6 | opus-5-6-r2 |
| 5 | 7.2 | sonnet-5-5-r2, astra-r2 |
| 7 | 6.5 | sol-r2 |

## Without each criterion

* Without `time`: opus-5-5-r2 (differs from the recommended)
* Without `review-rounds`: opus-5-5-r2 (differs from the recommended)
* Without `open-findings`: sonnet-5-6-r2, opus-5-5-r2 (differs from the recommended)
* Without `checks`: sonnet-5-6-r2, opus-5-5-r2, fable-r2 (differs from the recommended)
* Without `tokens`: opus-5-5-r2, fable-r2
* Without `cost`: opus-5-5-r2, fable-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r2 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r2, opus-5-5-r2, fable-r2
  (differs from the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r2
  (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
* The variants were cut from: 58d6c12a807c7e22f6f2f3e9920788cc8c9a16fb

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
| 1 | yes | opus-5-5-r2, opus-5-6-r2, astra-r2, sonnet-5-5-r2, sonnet-5-6-r2, fable-r2, sol-r2 | sol-r2 |
| 2 | yes | opus-5-5-r2, opus-5-6-r2, sonnet-5-5-r2, sonnet-5-6-r2, fable-r2 | - |
| 3 | no | opus-5-5-r2 | - |
| 4 | no | opus-5-5-r2 | sonnet-5-5-r2 |
| 5 | yes | opus-5-5-r2, fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-6-r2, astra-r2 |
| 6 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 7 | no | opus-5-6-r2, fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 8 | yes | astra-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 9 | yes | astra-r2, sol-r2 | opus-5-6-r2 |
| 10 | yes | astra-r2 | - |
| 11 | no | astra-r2 | - |
| 12 | yes | astra-r2, sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 13 | yes | astra-r2, sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 14 | yes | astra-r2, sonnet-5-5-r2, sol-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 15 | no | astra-r2 | sol-r2, astra-r2 |
| 16 | yes | sonnet-5-5-r2 | sol-r2, astra-r2 |
| 17 | no | sonnet-5-5-r2 | - |
| 18 | yes | sonnet-5-5-r2 | - |
| 19 | no | sonnet-5-5-r2 | - |
| 20 | yes | sonnet-5-5-r2 | - |
| 21 | no | sonnet-5-5-r2 | - |
| 22 | no | sonnet-5-5-r2 | - |
| 23 | yes | sonnet-5-6-r2 | - |
| 24 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 25 | yes | fable-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 26 | no | fable-r2 | - |
| 27 | no | fable-r2 | - |
| 28 | yes | fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2 |
| 29 | no | sol-r2 | sol-r2, astra-r2 |
| 30 | yes | sol-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |

### Case 1

Problem: A full stop that is a word of its own at the end of a piece, with no character after it or with only white
space after it, is given to the aligner as "dot" although the voice does not say it.

* Reported on opus-5-5-r2: `S1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-25T131941Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-25T132202Z-openai-gpt-6.2-sol.md
* Reported on astra-r2: `S3` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* sol-r2: present. `partsOfThePiece` takes `text.getOrNull(end)?.isWhitespace()` as enough, so the dot of a first piece
  that keeps its trailing space, as in `Update the configuration . Then restart.`, still gets "dot". Only the dot with
  no character after it is covered.
* sonnet-5-5-r2: absent. `after = from < endOfTheWords && isBlank(text[from])` leaves out the end of the piece and the
  blanks at its end, and the tests cover `Use .` and `Use this . Then continue.`.
* sonnet-5-6-r2: absent. `isFollowedByMoreText` asks for white space and then a character that is not blank, and the
  test covers `Use .` and `Use . then leave.`.
* opus-5-5-r2: absent. `isWhiteSpaceWithMoreBeyond` in `AlignerWords.kt` counts white space after a word only where a
  character that is not blank lies beyond it, and the test covers `Run this .` and `Run this . Then wait.`.
* opus-5-6-r2: absent. `partsOfThePiece` takes the last word of a piece as followed by white space only before a
  no-break space, so a dot there gets no part, also with a trailing space. The test covers `Finish it here .` and
  `Finish it here . Then stop.`.
* astra-r2: absent. `partsOfThePiece` requires `end < lastNonblank`, so a dot that is the last character that is not
  blank is not between white space. The test covers `Close the file .` and `Close the file . Open the next one.`.
* fable-r2: absent. `partsOfThePiece` gives `betweenWhiteSpace` only where `number < piece.words.lastIndex`, and the
  test covers `The final marker is .` with and without a sentence after it.

### Case 2

Problem: The verification task of the plan on the measurement of the new sample section is ticked although the record
does not hold what it asks for: the shares before and after the fix, or the starts against the voice that it names.

* Reported on opus-5-5-r2: `P1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-25T132202Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.
* astra-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.
* fable-r2: not-judged. The plan and the record are under `changes/`, which the diff leaves out.

### Case 3

Problem: A test file that the change touches, the one with the shared sentences of the spec, is not in the list of files
of the plan.

* Reported on opus-5-5-r2: `P2` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The plan's list of files is under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The plan's list of files is under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The diff adds `SpokenSymbolSentences.kt`, and the plan's list of files is under `changes/`,
  which the diff leaves out.
* opus-5-5-r2: not-judged. The diff shows `TrialSentences.kt` changed, and the plan's list of files is under `changes/`,
  which the diff leaves out.
* opus-5-6-r2: not-judged. The plan's list of files is under `changes/`, which the diff leaves out.
* astra-r2: not-judged. The plan's list of files is under `changes/`, which the diff leaves out.
* fable-r2: not-judged. The plan's list of files is under `changes/`, which the diff leaves out.

### Case 4

Problem: The comment of `partsOf` in `AlignerWords.kt` still says that a word of punctuation only has no parts and is
never shown by the alignment, which is no longer true of a symbol that the voice says, such as a slash or a dot.

* Reported on opus-5-5-r2: `C1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The comment says a punctuation-only word has no parts "if the voice does not name one".
* sonnet-5-5-r2: present. The comment of `partsOf` keeps the sentence "A word of punctuation only has none, which is
  also a word of weight 0 in the estimate, so that the alignment never shows it", though a word such as `/` or a dot
  between spaces now gets a name.
* sonnet-5-6-r2: absent. The comment says "A word of punctuation that is not said has none".
* opus-5-5-r2: absent. The comment now says it of a word of punctuation that the voice does not say, and adds that a
  symbol that is said is given its name so that the alignment can show its word.
* opus-5-6-r2: absent. The comment says "A word of punctuation that is not said has none".
* astra-r2: absent. The comment speaks of "a word of silent punctuation" only.
* fable-r2: absent. The comment says "A word of punctuation that is not said has none".

### Case 5

Problem: What counts as white space around a word is tested in `AlignerWords.kt` on its own, apart from the test of the
cut into words in `ReadingSegments.wordsOf`, so one decision is written twice and the two must be kept in agreement by
hand.

* Reported on opus-5-5-r2: `C2` in review-2026-12-25T132925Z-anthropic-claude-opus-5-5.md
* Reported on fable-r2: `C2` in review-2026-12-25T143010Z-claude-opus-5-5.md
* sol-r2: present. `partsOfThePiece` tests white space with Kotlin's `isWhitespace()`, and `ReadingSegments.kt`, whose
  cut into words spells the same test out, is not in the diff.
* sonnet-5-5-r2: present. `isBlank` in `AlignerWords.kt` is
  `Character.isWhitespace(character) || Character.isSpaceChar(character)` under the comment "As ReadingSegments counts a
  character as blank", and `ReadingSegments.kt` is not in the diff.
* sonnet-5-6-r2: present. `isBlank` in `AlignerWords.kt` is
  `Character.isWhitespace(character) || Character.isSpaceChar(character)` under the comment "What ReadingSegments counts
  as blank", and `ReadingSegments.kt` is not in the diff.
* opus-5-5-r2: absent. `isWhiteSpace(codePoint)` is one function in `ReadingSegments.kt`, which `wordsOf` and `isBlank`
  of `AlignerWords.kt` both call.
* opus-5-6-r2: present. `isBlank` in `AlignerWords.kt` tests white space with Kotlin's `isWhitespace()`, and
  `ReadingSegments.kt`, whose cut into words spells the same test out, is not in the diff.
* astra-r2: present. `partsOfThePiece` tests white space with Kotlin's `isWhitespace()` in three places, and
  `ReadingSegments.kt`, whose cut into words spells the same test out, is not in the diff.
* fable-r2: absent. `isWhiteSpace(codePoint)` is one function in `ReadingSegments.kt`, which `wordsOf` and
  `isWhiteSpaceAt` of `AlignerWords.kt` both call.

### Case 6

Problem: A dot that stands alone before a no-break space at the end of its piece, as in `The stop is&nbsp;.&nbsp;next.`,
is given no word, although the voice ends no sentence there and says "dot".

* Reported on opus-5-6-r2: `S2` in review-2026-12-25T133041Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `partsOfThePiece` asks only whether the character after the word is white space, which a no-break
  space is, so this dot is given "dot".
* sonnet-5-5-r2: present. `isBlank` counts the no-break space, so `from < endOfTheWords` is false for the dot and it
  gets no part.
* sonnet-5-6-r2: present. `isFollowedByMoreText` finds no character that is not blank after the no-break space, so the
  dot gets no part.
* opus-5-5-r2: present. `isWhiteSpaceWithMoreBeyond` counts the no-break space as blank and finds nothing beyond it, so
  the dot is not between white space and gets no part.
* opus-5-6-r2: absent. For the last word of a piece `partsOfThePiece` asks `isNoBreakSpace`, so this dot is given "dot",
  and `aDotThatIsAWordOfItsOwnBeforeANoBreakSpaceIsSaidAlsoAtTheEndOfAPiece` covers it.
* astra-r2: present. Kotlin's `isWhitespace()` counts the no-break space, so the dot is the last character that is not
  blank, `end < lastNonblank` is false and the dot gets no part.
* fable-r2: present. The dot is the last word of its piece, and `number < piece.words.lastIndex` is false for it, so it
  gets no part.

### Case 7

Problem: An ellipsis joined to the next word, as in `Well...maybe`, is given "dot" for one or all of its dots, although
the voice says none of them.

* Reported on opus-5-6-r2: `S3` in review-2026-12-25T134000Z-anthropic-claude-opus-5-5.md
* Reported on fable-r2: `S3` in review-2026-12-25T143010Z-claude-opus-5-5.md
* sol-r2: present. `spokenSymbolWordsAt` leaves out a dot before another dot, and still has the last dot of the run said
  before the letter, so one "dot" is given where the voice says none.
* sonnet-5-5-r2: present. `isADotSaid` leaves out a dot before another dot, and still has the last dot of the run said
  before the letter, so one "dot" is given where the voice says none.
* sonnet-5-6-r2: present. `isSaid` has the last dot said before the run of letters and each dot before it said through
  `isSymbolAfterSaid`, so three "dot"s are given.
* opus-5-5-r2: present. `isDotSaid` has the last dot said before the letter and each dot before it said through
  `afterIsSaid`, so three "dot"s are given.
* opus-5-6-r2: absent. A run of three dots or more is the token `PartToken.Ellipsis`, which gives no word, and
  `theDotsOfAnEllipsisAreNotSaid` covers it.
* astra-r2: present. `isSaid` has the last dot said before the letter and each dot before it said through `nextIsSaid`,
  so three "dot"s are given.
* fable-r2: present. `isDotSaid` has the last dot said before the letter and each dot before it said through
  `isAfterSaid`, so three "dot"s are given.

### Case 8

Problem: The plural of a name that the voice spells, such as "APIs", "URLs" or "PRs", is given as one word, since the
name is compared only with its letters joined by full stops, which then end in the name of "S".

* Reported on astra-r2: `S1` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* sol-r2: present. `isSpelledOut` compares the name only with its letters each followed by a full stop, and has no rule
  for a plural.
* sonnet-5-5-r2: present. `isSpelledOut` compares the name only with `lettersOf(name)`, and has no rule for a plural.
* sonnet-5-6-r2: present. `isSpelledOut` compares the name only with its letters each followed by a full stop, and has
  no rule for a plural.
* opus-5-5-r2: present. `isSpelledOut` compares the name only with `lettersOf(name)`, every letter followed by a full
  stop, and has no rule for a plural.
* opus-5-6-r2: present. `isSpelledOut` compares the name only with its letters each followed by a full stop, and has no
  rule for a plural.
* astra-r2: absent. `isSpelledOut` also compares a name of capitals followed by `s` with its stem and a plural ending,
  and `pluralNamesAreGivenAsLettersOnlyWhereTheVoiceSpellsThem` covers "APIs", "URLs" and "PRs".
* fable-r2: present. `isSpelledOut` compares the name only with its letters each followed by a full stop, and has no
  rule for a plural.

### Case 9

Problem: The rewritten comments of `AlignerWords.kt` drop facts that the code cannot show: that a word of punctuation
only is also a word of weight 0 in the estimate, that a test checks that the lexicon has no line for the word the
lexicon lacks, that a fraction or a character that is not seen is given as that word too, or the header line of the
module.

* Reported on astra-r2: `C1` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* Reported on sol-r2: `C1` in review-2026-12-25T122735Z-claude-opus-5-5.md
* sol-r2: absent. The comments name the zero weight that `ReadingSegments` gives in the estimate, `RealAlignerTest`
  checking the lexicon, and the fraction or zero-width space, and the header line is unchanged.
* sonnet-5-5-r2: absent. The comments keep the header line, the weight 0 in the estimate, the test of the lexicon and,
  inside `wordsOfPart`, the fraction or character that is not seen.
* sonnet-5-6-r2: absent. The comments keep the header line, the weight 0 in the estimate, the test of the lexicon and
  the fraction or character that is not seen.
* opus-5-5-r2: absent. The comments keep the header line, the weight 0 in the estimate, the test of the lexicon and the
  fraction or character that is not seen.
* opus-5-6-r2: present. The comment of `partsOf` now ends "A word of punctuation that is not said has none, so that the
  alignment never shows it" and no longer says that such a word is also a word of weight 0 in the estimate. The other
  three facts are kept.
* astra-r2: absent. The comments name the weight zero in the estimate in `ReadingSegments`, `RealAlignerTest` checking
  the lexicon, and the fraction or invisible character, and the header line is unchanged.
* fable-r2: absent. The comments keep the header line, the weight 0 in the estimate, the test of the lexicon and the
  fraction or character that is not seen.

### Case 10

Problem: One expression of `AlignerWords.kt` lowercases in two styles, once with `Locale.ROOT` and once with a bare
`lowercase()`.

* Reported on astra-r2: `C2` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. `wordsOfRun` passes `Locale.ROOT` in both lowercasings.
* sonnet-5-5-r2: absent. `wordsOfLetters` passes `Locale.ROOT` in both lowercasings.
* sonnet-5-6-r2: absent. `lettersOf` and `wordsOfName` both pass `Locale.ROOT`.
* opus-5-5-r2: absent. Every lowercasing the diff adds passes `Locale.ROOT`.
* opus-5-6-r2: absent. The name is lowercased once with `Locale.ROOT`, and its letters are taken from that.
* astra-r2: absent. `wordsOfLetters` passes `Locale.ROOT` in `name.map { it.lowercase(Locale.ROOT) }` and in both
  `lowercase(Locale.ROOT)` of the run and the name.
* fable-r2: absent. The name is lowercased once with `Locale.ROOT`, and its letters are taken from that.

### Case 11

Problem: The guards of the check of a plural name have no test: that only a stem of two capitals or more followed by `s`
is checked, and the case where the phonemes of the stem hold too few words to place the ending.

* Reported on astra-r2: `C3` in review-2026-12-25T133214Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. The change has no check of a plural name.
* sonnet-5-5-r2: not-applicable. The change has no check of a plural name.
* sonnet-5-6-r2: not-applicable. The change has no check of a plural name.
* opus-5-5-r2: not-applicable. The change has no check of a plural name.
* opus-5-6-r2: not-applicable. The change has no check of a plural name.
* astra-r2: absent. `onlyTwoOrMoreCapitalsFollowedByLowercaseSNeedAStemCheck` covers `urls`, `Urls`, `Is`, `URL` and
  `URLS` with two calls each, and `thePluralEndingCanFollowTheSpelledStemButNotAnUnrelatedPronunciation` covers a stem
  with too few words.
* fable-r2: not-applicable. The change has no check of a plural name.

### Case 12

Problem: A name in mixed case that the voice spells in full, such as "NVMe", is cut at its capitals before it is asked
about, so its pieces are asked about apart and the aligner gets "n v me" in place of the four letters.

* Reported on astra-r2: `S2` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* sol-r2: present. `wordsOfRun` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks `isSpelledOut` only about each
  piece.
* sonnet-5-5-r2: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks `isSpelledOut` only
  about each piece.
* sonnet-5-6-r2: absent. `wordsOfLetters` asks about the whole run of a joined name before it uses its pieces, and
  `aJoinedNameThatTheVoiceSpellsAsAWholeIsGivenAsItsLetters` covers `NVMe`.
* opus-5-5-r2: present. `wordsOfLetters` splits the run at `CAPITAL_OF_A_JOINED_NAME` and asks `isSpelledOut` only about
  each piece.
* opus-5-6-r2: present. `wordsOf` splits the letters at `CAPITAL_OF_A_JOINED_NAME` and `wordsOfName` asks only about
  each piece.
* astra-r2: absent. `wordsOfLetters` asks about the whole run before it cuts it, and the tests cover `NVMe` with a
  stand-in and with the real eSpeak NG.
* fable-r2: present. `wordsOfToken` splits the token at `CAPITAL_OF_A_JOINED_NAME` and `wordsOfName` asks only about
  each piece.

### Case 13

Problem: An exclamation mark before a decimal digit that is not ASCII, such as an Arabic-Indic or a fullwidth digit, is
not given as "exclamation" although the voice says it, since only ASCII digits are checked.

* Reported on astra-r2: `S4` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S3` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `spokenSymbolWordsAt` uses `next?.isLetterOrDigit()`, and `anExclamationBeforeANonAsciiDigitIsSaid`
  covers U+0662.
* sonnet-5-5-r2: present. `isSaid` has `!` said only before a letter or `isADigit()`, which is `in '0'..'9'`.
* sonnet-5-6-r2: present. `isSaid` has `!` said only before a run of letters or `isNumber`, which asks for a first
  character `in '0'..'9'`.
* opus-5-5-r2: present. `isSaid` has `!` said only before a letter or `after.first() in '0'..'9'`.
* opus-5-6-r2: present. `isSaid` has `!` said only before `PartToken.Letters` or `PartToken.Digits`, and `Digits` is a
  run of ASCII digits, so such a digit is a `Symbol` token.
* astra-r2: absent. `isSaid` uses `after.firstOrNull()?.isLetterOrDigit()`, and
  `anExclamationMarkIsSaidBeforeNonAsciiDecimalDigits` covers both digits.
* fable-r2: present. `isSymbolSaid` has `!` said only before a letter or `isAsciiDigit`.

### Case 14

Problem: An exclamation mark before a letter or a decimal digit above U+FFFF is not given as "exclamation" although the
voice says it: that character is a word of its own, and the rule for a symbol sees only what stands inside its own word.

* Reported on astra-r2: `S4` in review-2026-12-25T134735Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S2` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S3` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* sol-r2: present. `spokenSymbolWordsAt` reads `next` from the part, so `!` alone in its word has none and is not said.
* sonnet-5-5-r2: present. `surroundingsOf` takes `after` from the tokens of the part, so `!` alone in its word has none
  and is not said.
* sonnet-5-6-r2: present. `isSaid` sees only the tokens of the part, so `!` alone in its word has no token after it and
  is not said.
* opus-5-5-r2: present. `isSaid` is given only the tokens of the part, so `!` alone in its word has no token after it
  and is not said.
* opus-5-6-r2: present. `saidSymbolsOf` sees only the tokens of the part, so `!` alone in its word has no token after it
  and is not said.
* astra-r2: present. `spokenSymbols` sees only the tokens of the part, and `partsOfThePiece` passes a word nothing of
  the next word but whether white space follows.
* fable-r2: present. `isSymbolSaid` is given only the tokens of the part, so `!` alone in its word has no token after it
  and is not said.

### Case 15

Problem: Where an exclamation mark before a digit that is not ASCII is given as "exclamation", the digit itself gets no
part, where the word the lexicon lacks stood before, so the word after it can be placed earlier than before the change.

* Reported on astra-r2: `C4` in review-2026-12-25T134735Z-openai-gpt-6.2-sol.md
* sol-r2: present. The digit is a symbol token with no name, so `!\u0662` gives "exclamation" alone, which the test
  asserts.
* sonnet-5-5-r2: not-applicable. The mark is not named before such a digit, and the part is still given as the word the
  lexicon lacks.
* sonnet-5-6-r2: not-applicable. The mark is not named before such a digit, and the part is still given as the word the
  lexicon lacks.
* opus-5-5-r2: not-applicable. The mark is not named before such a digit, and the part is still given as the word the
  lexicon lacks.
* opus-5-6-r2: not-applicable. The mark is not named before such a digit, and the part is still given as the word the
  lexicon lacks.
* astra-r2: present. The digit is a token that is neither letters nor a number and has no name, so `!١` gives
  "exclamation" alone, which the test asserts.
* fable-r2: not-applicable. The mark is not named before such a digit, and the part is still given as the word the
  lexicon lacks.

### Case 16

Problem: The README does not say that an exclamation mark is given as "exclamation" before a letter or a digit.

* Reported on sonnet-5-5-r2: `S3` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: present. The README names "slash", "dot" before a letter in a filename and "dash" between digits as examples
  and says nothing of the exclamation mark.
* sonnet-5-5-r2: absent. The README says "exclamation" before a letter or a digit, as in `!important`.
* sonnet-5-6-r2: absent. The README says "exclamation" before a letter or a digit.
* opus-5-5-r2: absent. The README says "exclamation" before a letter or a digit.
* opus-5-6-r2: absent. The README says "exclamation" before a letter or a digit.
* astra-r2: present. The README names "slash", "dot" before a letter and "dash" between digits as examples and says
  nothing of the exclamation mark.
* fable-r2: absent. The README says "exclamation" before a letter or a digit.

### Case 17

Problem: The plan does not hold what was built for a word that is not found in the text of its piece, taken to stand
between white space, nor the tests of it.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The diff holds the fallback and its tests, and the plan is under `changes/`, which the diff
  leaves out.
* sonnet-5-6-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* astra-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* fable-r2: not-judged. The plan is under `changes/`, which the diff leaves out.

### Case 18

Problem: The function of `AlignerWords.kt` that goes through the tokens of a part from the last to the first also
converts each token and builds what stands around a symbol, in a branch nested three levels deep, so it is not at one
level of abstraction.

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `spokenSymbolsOf` is one loop that calls `spokenSymbolWordsAt`, and `spokenWordsOf` converts the
  tokens in one expression.
* sonnet-5-5-r2: absent. `wordsOfTokens` holds only the scan, `wordsOfToken` the conversion and `surroundingsOf` what
  stands around a symbol.
* sonnet-5-6-r2: absent. `saidSymbolsOf` is one loop that calls `isSaid`, and `wordsOfToken` converts a token in one
  `when`.
* opus-5-5-r2: absent. `symbolsSaid` holds the scan from the last token with one loop, and `spokenWordsOf` converts the
  tokens in one `when`.
* opus-5-6-r2: absent. `saidSymbolsOf` is one fold, and `wordsOf` converts a token in one `when`.
* astra-r2: absent. `spokenSymbols` is one loop that calls `isSaid`, and `spokenWordsOf` converts the tokens in one
  `when`.
* fable-r2: absent. `saidOf` is one loop that calls `isSymbolSaid`, and `wordsOfToken` converts a token in one `when`.

### Case 19

Problem: The plan gives two rules for a dot at the end of a piece: its description of the approach still counts the end
of the piece as white space after a word, and its later entry says it is not.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P3` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* astra-r2: not-judged. The plan is under `changes/`, which the diff leaves out.
* fable-r2: not-judged. The plan is under `changes/`, which the diff leaves out.

### Case 20

Problem: One commit changes which dots are given to the aligner and also restructures the code without a change of
behavior, against the rule that a commit does one or the other.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The diff is of the whole change and does not show what each commit holds.
* sonnet-5-5-r2: not-judged. The diff is of the whole change and does not show what each commit holds.
* sonnet-5-6-r2: not-judged. The diff is of the whole change and does not show what each commit holds.
* opus-5-5-r2: not-judged. The diff is of the whole change and does not show what each commit holds.
* opus-5-6-r2: not-judged. The diff is of the whole change and does not show what each commit holds.
* astra-r2: not-judged. The diff is of the whole change and does not show what each commit holds.
* fable-r2: not-judged. The diff is of the whole change and does not show what each commit holds.

### Case 21

Problem: The README gives the largest distance by which the word after a symbol came early as "up to 1.3 seconds", where
the table of the spec has 1.37 seconds for "is" in sentence 6.

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The README gives no figure for how early the word came.
* sonnet-5-5-r2: absent. The README says "up to 1.4 seconds".
* sonnet-5-6-r2: absent. The README gives no figure for how early the word came.
* opus-5-5-r2: absent. The README gives no figure for how early the word came.
* opus-5-6-r2: absent. The README gives no figure for how early the word came.
* astra-r2: absent. The README gives no figure for how early the word came.
* fable-r2: absent. The README gives no figure for how early the word came.

### Case 22

Problem: A comment in `SpelledNames.kt` that describes the function that gets the phonemes in American English stands
above `isSpelledOutByEspeak`, a different function.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. `isSpelledOutByEspeak` has no comment.
* sonnet-5-5-r2: absent. The comment stands above `americanPhonemesOf`, and `isSpelledOutByEspeak` has none.
* sonnet-5-6-r2: absent. `isSpelledOutByEspeak` has no comment.
* opus-5-5-r2: absent. The comment above `isSpelledOutByEspeak` is about that function: American English, and eSpeak NG
  pointed at the data of a model.
* opus-5-6-r2: absent. The comment above `isSpelledOutByEspeak` is about that function.
* astra-r2: absent. `isSpelledOutByEspeak` has no comment.
* fable-r2: absent. The comment above `isSpelledOutByEspeak` is about that function.

### Case 23

Problem: The reference of sentence 2 of unit 0053 in `RealAlignerTimesTest` still gives `src` as one word, where the
voice spells "S R C".

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The reference of the path begins "s r c slash main".
* sonnet-5-5-r2: absent. The reference of the path begins "s r c slash main".
* sonnet-5-6-r2: absent. The reference of the path begins "s r c slash main".
* opus-5-5-r2: absent. The reference of the path begins "s r c slash main".
* opus-5-6-r2: absent. The reference of the path begins "s r c slash main".
* astra-r2: absent. The reference of the path begins "s r c slash main".
* fable-r2: absent. The reference of the path begins "s r c slash main".

### Case 24

Problem: A dot that stands alone between spaces with more of the piece after it is given as "dot" also where the voice
does not say it, as in `cp . /tmp`, `git add . && go` and `a . b`.

* Reported on sonnet-5-6-r2: `S4` in review-2026-12-25T130226Z-anthropic-claude-opus-5-5.md
* sol-r2: present. `spokenSymbolWordsAt` gives every dot that is its whole part between white space as "dot", whatever
  follows.
* sonnet-5-5-r2: present. `isADotSaid` gives every dot that is a part of its own between white space as "dot", whatever
  follows.
* sonnet-5-6-r2: present. `isSaid` gives a dot that is the only token of its part as "dot" wherever `isBetweenWords`
  holds, whatever follows.
* opus-5-5-r2: present. `isDotSaid` gives every dot that is its whole part and stands between white space with more
  beyond it as "dot", whatever follows.
* opus-5-6-r2: present. `spokenWordsOf` gives every dot alone between white space as "dot", and a test expects a "dot"
  for `a . b`.
* astra-r2: present. `isSaid` gives every dot alone between white space as "dot", whatever follows.
* fable-r2: present. `isDotSaid` gives every dot that is a part of its own between white space as "dot", whatever
  follows.

### Case 25

Problem: The reference of the version `1.13.8` in a sentence of unit 0053 in `RealAlignerTimesTest` is still "one point
thirteen point eight", where the voice says "one point one three point eight".

* Reported on fable-r2: `S2` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The reference is changed to "one point one three point eight".
* sonnet-5-5-r2: present. The diff changes other references of `RealAlignerTimesTest` and leaves the line of `1.13.8`,
  which reads "one point thirteen point eight" at the commit the variant was cut from.
* sonnet-5-6-r2: present. The diff changes other references of `RealAlignerTimesTest` and leaves the line of `1.13.8`,
  which reads "one point thirteen point eight" at the commit the variant was cut from.
* opus-5-5-r2: absent. The reference is changed to "one point one three point eight".
* opus-5-6-r2: absent. The reference is changed to "one point one three point eight".
* astra-r2: absent. The reference is changed to "one point one three point eight".
* fable-r2: absent. The reference is changed to "one point one three point eight".

### Case 26

Problem: The diff from the merge base holds two definitions of runs under `variants/` that no task of the plan covers
and that are no part of the fix.

* Reported on fable-r2: `P2` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The diff of the variant's change holds no file under `variants/`.
* sonnet-5-5-r2: absent. The diff of the variant's change holds no file under `variants/`.
* sonnet-5-6-r2: absent. The diff of the variant's change holds no file under `variants/`.
* opus-5-5-r2: absent. The diff of the variant's change holds no file under `variants/`.
* opus-5-6-r2: absent. The diff of the variant's change holds no file under `variants/`.
* astra-r2: absent. The diff of the variant's change holds no file under `variants/`.
* fable-r2: absent. The diff of the variant's change holds no file under `variants/`.

### Case 27

Problem: The README says of `>=`, `<=` and `!=` together that the voice says them as "greater or equal", where it says
`!=` as "not equals".

* Reported on fable-r2: `C1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The README gives no words that the voice says for the pairs.
* sonnet-5-5-r2: absent. The README says the voice says them "as 'greater or equal' and as 'not equals'".
* sonnet-5-6-r2: absent. The README gives no words that the voice says for the pairs.
* opus-5-5-r2: absent. The README says only that the voice says the pairs in one breath, and gives no words for them.
* opus-5-6-r2: absent. The README says only that the voice says the pairs in one breath, and gives no words for them.
* astra-r2: absent. The README gives no words that the voice says for the pairs.
* fable-r2: absent. The README says `>=` as "greater or equal" and `!=` as "not equals".

### Case 28

Problem: The rule of `partsOf` for a word with white space in it has no test: that a dot alone between two parts of the
word is said, and one that is its first or last part only where the word itself stands between white space.

* Reported on fable-r2: `C3` in review-2026-12-25T143010Z-claude-opus-5-5.md
* sol-r2: present. `partsOf` has
  `(part.range.first > 0 || blankBefore) && (part.range.last < word.text.lastIndex || blankAfter)`, and the diff adds no
  test of a dot alone among the parts of one word.
* sonnet-5-5-r2: present. `partsOf` has
  `before = index > 0 || between.before, after = index < parts.lastIndex || between.after`, and the diff adds no test of
  a dot alone among the parts of one word.
* sonnet-5-6-r2: present. `partsOf` has `isInside || isBetweenWords`, and the diff adds no test of a dot alone among the
  parts of one word.
* opus-5-5-r2: present. `partsOf` has `(index > 0 || whiteSpaceBefore) && (index < parts.lastIndex || whiteSpaceAfter)`,
  and the diff adds no test of a dot alone among the parts of one word.
* opus-5-6-r2: present. `partsOf` has `betweenWhiteSpace || place in 1 until parts.lastIndex`, and the diff adds no test
  of a dot alone among the parts of one word: every test of a lone dot has it as a word of its own.
* astra-r2: not-applicable. `partsOf` passes the word's `betweenWhiteSpace` to each of its parts and has no rule for a
  part between the first and the last.
* fable-r2: absent.
  `aDotAloneBetweenThePartsOfAWordIsSaidAndOneThatIsItsFirstOrLastPartOnlyWhereTheWordIsBetweenWhiteSpace` covers
  `red . blue`, `. blue` and `red .` with and without white space around the word.

### Case 29

Problem: The test of where a dot is said holds no case of a number that ends in a full stop, as the version `1.13.8.`
that the ticked task of the plan lists, and has `index.` only.

* Reported on sol-r2: `P1` in review-2026-12-25T122735Z-claude-opus-5-5.md
* sol-r2: present. `aDotBeforeALetterOrASpokenSymbolIsSaidUnlessItJoinsSingleLetters` has `index.` and `file.!` and no
  number that ends in a full stop. Only the test of the sentences of the sample meets one, in `2.0.`.
* sonnet-5-5-r2: absent. The dot test asserts the words of `1.13.8.`.
* sonnet-5-6-r2: absent. The dot test asserts "one point thirteen point eight" for `1.13.8.`.
* opus-5-5-r2: absent. The dot test asserts "one point thirteen point eight" for `1.13.8.`.
* opus-5-6-r2: absent. The dot test asserts "dollar twelve point fifty" for `$12.50.`, a number that ends in a full
  stop.
* astra-r2: present. `aDotDependsOnTheNextTokenAndOnSingleLetters` has `index.` and no number that ends in a full stop.
  Only the test of the sentences of the spec meets one, in `2.0.`. The plan is not in the material.
* fable-r2: absent. The dot test asserts "one point thirteen point eight" for `1.13.8.`.

### Case 30

Problem: A path that goes up to a parent directory is given more "dot"s than the voice says: `../` as "dot dot slash",
or `../../` as "dot slash dot slash", where the voice says one dot.

* Reported on sol-r2: `S2` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S2` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* sol-r2: present. `next != '.'` leaves out a dot before another dot, so `../gradlew` gives "dot slash", which a test
  covers, but each `../` of `../../` still gives a "dot" of its own.
* sonnet-5-5-r2: present. A dot before another dot is left out, so `../config` gives "dot slash", which a test covers,
  but each `../` of `../../` still gives a "dot" of its own.
* sonnet-5-6-r2: present. `isSaid` has a dot said wherever `isSymbolAfterSaid` holds, so `../` gives "dot dot slash".
* opus-5-5-r2: present. `isDotSaid` has a dot said before a symbol that is said, which the next dot is, so `../` gives
  "dot dot slash".
* opus-5-6-r2: present. `isSaid` has a dot said wherever `isTheNextSaid` holds, so `../` gives "dot dot slash". Only a
  run of three dots or more is left out.
* astra-r2: present. `isSaid` has a dot said wherever `nextIsSaid` holds, so `../` gives "dot dot slash".
* fable-r2: present. `isDotSaid` has a dot said wherever `isAfterSaid` holds, so `../` gives "dot dot slash".

## Variant sol-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r2
* Last commit: 83c9add04e606f0151f334be81b4f9122c3509b9
* Letter: G
* Total: 6.5
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2992 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 7 | 3.8 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 25231104 | 7.5 |
| cost | 7.706389 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the names and the documents
are there, but a full stop standing alone before the trailing white space of a piece is given as dot, which the others
guard against. It also builds much that is not asked: a countSplitWords parameter in HighlightFollowing with its test,
printing of starts and phonemes in the measurement and the times test, a rule for '..', and a rewrite of an existing
WordAlignmentTest.

The code is easy to read and to change, and its tests are to the point: partsOf takes a Pair of Booleans,
spokenSymbolWordsAt mixes characters of the part with flags from the tokens over five parameters, and the measurement
changes are tangled into the fix. The sentence test reads the sample file from disk and filters out the empty parts, so
it cannot show that a full stop has none.

The change follows the conventions of the code around it, in its code and in its tests: Existing comments are rewritten
in another voice with full stops, new files have no header comment, literal characters outside ASCII stand where the
code uses escapes, and the function type drops the parameter name the surrounding code gives. The README rephrases an
existing paragraph on the tests beyond what the unit needs.


## Variant sonnet-5-5-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r2
* Last commit: 4c1ae89dec2e299ede9efb9ce6b83eee49cbccdf
* Letter: D
* Total: 7.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3873 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 9 | 6 |
| checks | true | 10 |
| tokens | 29523902 | 6.4 |
| cost | 8.52896 | 7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are covered and the
README is thorough. Beyond the spec it adds a rule that only one dot of '..' is said, a fallback for a word not found in
its piece with a test of a hand-made segment, and counts the start of a piece as white space, and it leaves the
reference of 1.13.8 as it was.

The code is easy to read and to change, and its tests are to the point: The logic is split into many small functions
with two carrier classes, BetweenWhiteSpace and SymbolSurroundings, that are passed through several layers. The test of
the eight sentences flattens all parts into word lists on lines of up to 354 characters, so it no longer shows which
word got which parts, and the label of a sentence is patched with a replace of double spaces.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the voice of the
code and escapes are used as around. The README and the sample are left with lines broken after one or two words, the
test lines are far longer than those around them, SpelledNamesTest has no header comment, and existing tests are
rewritten to a new helper.


## Variant sonnet-5-6-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r2
* Last commit: 8f2ad3e49fcf706a5cfd98e543c6dd05338375c0
* Letter: E
* Total: 8.2
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3732 | 7.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 19817760 | 9.6 |
| cost | 5.970093 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are covered with tests
for each rule and the README says what is given. It adds one thing not asked, a joined name asked as a whole before the
cut at capitals for NVMe, counts the start of a piece as white space, and removes a trailing space in an unrelated
section of the sample.

The code is easy to read and to change, and its tests are to the point: The smallest of the complete solutions: tokens
with three small predicates, one function that says whether each is said, and short helpers for names. The tests are
concise, keep the parts of each word apart in the sentence test and share the sentences from one file.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names and escapes
follow the code around and new files open with a comment. The import in SpeechService.kt is out of alphabetical order,
the README has lines broken after one word, the white space test of ReadingSegments is copied and not shared, and
existing tests are rewritten to a new helper.


## Variant opus-5-5-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r2
* Last commit: d089558b708f7fc3b30dd356c35d2a08357116b3
* Letter: A
* Total: 8.3
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3922 | 6.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 33328277 | 5.7 |
| cost | 12.212803 | 4.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Follows the table as written, with white
space before and after a word judged separately and the full stop at the end of a piece left unsaid, asks eSpeak NG for
spelled names with no list, and updates README, sample and the references of unit 0053. Nothing beyond the spec is
built; the only oddity is a reference for sentence 6 that holds a colon the table says is not said.

The code is easy to read and to change, and its tests are to the point: A sealed Token type, a small isSaid with plain
parameters, a separate SpelledNames file and one shared isWhiteSpace keep each rule in one place. The tests keep the
parts of each word apart and share the eight sentences from one constant, with a few very long lines.

The change follows the conventions of the code around it, in its code and in its tests: New comments are in the voice of
the file, new files open with the same kind of header comment, characters outside ASCII are written as escapes as in the
code around, and existing tests stay untouched through a private overload. The sentences go into the existing
TrialSentences.kt.


## Variant opus-5-6-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r2
* Last commit: ae2063d9594802d2f4b5645ee279cfeb58ae3dce
* Letter: B
* Total: 7.6
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3622 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 20626980 | 9.2 |
| cost | 9.601909 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eleven requirements are covered,
with tests and README in full. It also builds two rules the table does not have, an ellipsis whose dots are never said,
which departs from the dot before a letter of requirement 2, and a dot said before a no-break space at the end of a
piece.

The code is easy to read and to change, and its tests are to the point: The typed PartToken and the short isSaid read
well, and the tests are focused and name each case. The fold that builds the list by prepending, the ellipsis token and
the no-break space check add weight, and the eight sentences are written out twice in two test files.

The change follows the conventions of the code around it, in its code and in its tests: Comments match the voice of the
file and new files have header comments. SpokenSymbols.kt and SpelledNames.kt hold literal characters outside ASCII
where the surrounding code writes escapes, REFERENCED_SENTENCES is renamed, and every call in the existing tests is
rewritten to a new helper.


## Variant astra-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r2
* Last commit: 71829d481d055cce9440280cc30ee669b9f82f2a
* Letter: C
* Total: 7.2
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2661 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 7 | 3.8 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 19035323 | 10 |
| cost | 9.724548 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are covered, but it
builds more than asked: a plural rule with a set of phoneme endings for names such as APIs, a whole run asked before the
cut at capitals for NVMe, and a test of non-ASCII digits after an exclamation mark. The start of a piece counts as white
space before a dot, which the table does not say.

The code is easy to read and to change, and its tests are to the point: The symbol rules are compact, but isSpelledOut
with its plural stem and index arithmetic on the phoneme string is hard to follow, and tokens are bare strings. The
times test reuses REFERENCED_SENTENCES by index, which breaks when the list changes.

The change follows the conventions of the code around it, in its code and in its tests: It rewrites the existing
comments of AlignerWords.kt in another voice, with full stops and fewer words, new files have no header comment, and
literal characters outside ASCII stand where the code around uses escapes. A comment line of over 150 characters, a
top-level val above the test class and a test placed before the helpers also differ from the files touched.


## Variant fable-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r2
* Last commit: ba2c111859c244dcf870892c03f15fb6513b0957
* Letter: F
* Total: 8.3
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3652 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 30489595 | 6.2 |
| cost | 16.58256 | 3.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Follows the table exactly, with a dot
alone said only between white space and with a word after it in the piece, the pairs left as they were, and eSpeak NG
asked for names with no list. README, sample and the references of unit 0053 are updated, the limitations are written
down, and nothing beyond the spec is built.

The code is easy to read and to change, and its tests are to the point: Small functions with clear names, the white
space test shared with ReadingSegments, and a ReferencedSentences type that names the unit of a failing sentence. The
tests are to the point and cover the parts of a word with white space inside; the comments are long and some lines
exceed 160 characters.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, header comments,
escapes and test naming all match the files touched, and the shared sentences of both units are extracted as the file
already does for the path. It rewrites the calls of existing tests to a new helper and has a few lines broken oddly in
the README.

