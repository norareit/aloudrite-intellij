# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | opus-5-6-r1 |
| 2 | 8.3 | sonnet-5-5-r1 |
| 3 | 8 | sol-r1 |
| 4 | 7.7 | astra-r1, fable-r1 |
| 6 | 7.5 | sonnet-5-6-r1 |
| 7 | 6.7 | opus-5-5-r1 |

## Without each criterion

* Without `time`: opus-5-6-r1
* Without `review-rounds`: opus-5-6-r1
* Without `open-findings`: opus-5-6-r1
* Without `checks`: opus-5-6-r1
* Without `tokens`: opus-5-6-r1
* Without `cost`: opus-5-6-r1
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r1
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r1
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r1

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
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
| 1 | yes | sonnet-5-6-r1, opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 2 | yes | sonnet-5-6-r1, opus-5-5-r1 | sonnet-5-6-r1, opus-5-5-r1 |
| 3 | yes | sol-r1, opus-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 4 | yes | sonnet-5-6-r1, opus-5-6-r1, astra-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, fable-r1 |
| 5 | no | sol-r1, fable-r1 | sonnet-5-5-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 6 | yes | sol-r1, fable-r1, astra-r1 | - |
| 7 | no | fable-r1, astra-r1 | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1 |
| 8 | no | fable-r1, sonnet-5-5-r1, astra-r1 | - |
| 9 | no | sonnet-5-6-r1, fable-r1, sonnet-5-5-r1, opus-5-5-r1 | - |
| 10 | no | sonnet-5-6-r1 | - |
| 11 | no | sonnet-5-6-r1 | - |
| 12 | no | sonnet-5-6-r1 | - |
| 13 | no | sol-r1 | - |
| 14 | yes | opus-5-6-r1 | - |
| 15 | no | opus-5-6-r1 | fable-r1 |
| 16 | no | fable-r1 | - |
| 17 | no | fable-r1 | - |
| 18 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 19 | no | fable-r1 | - |
| 20 | no | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 21 | no | fable-r1 | fable-r1 |
| 22 | yes | sonnet-5-5-r1 | - |
| 23 | yes | sonnet-5-5-r1 | sonnet-5-6-r1 |
| 24 | yes | sonnet-5-5-r1 | sonnet-5-6-r1, opus-5-5-r1, fable-r1 |
| 25 | no | sonnet-5-5-r1 | - |
| 26 | no | sonnet-5-5-r1, opus-5-5-r1 | - |
| 27 | yes | opus-5-5-r1 | - |
| 28 | no | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 29 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |

### Case 1

Problem: The aligner is given no word for the slash that the voice says at the end of the path of sentences 1 and 9, and
the reference of the times test leaves it out as well, so the start of 'covers' falls on the spoken 'slash', about half
a second before the voice says the word, while the test passes.

* Reported on sonnet-5-6-r1: `S1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* sol-r1: present. `partsOf` trims the final `/` and `LETTER_OR_NUMBER_RUN` gives no word for a slash, and
  `SPOKEN_RESEARCH_PATH` of the times test holds none either.
* sonnet-5-5-r1: present. `partsOf` trims the final `/` and `RUN` gives no word for a slash, and the test's reference is
  keyed on the path without it and `PATH_WORDS` holds no 'slash'.
* sonnet-5-6-r1: present. `partsOf` trims the final `/` as punctuation and cuts at the inner ones without a word for
  them, and `PATH_WORDS` of `RealAlignerTimesTest` holds no 'slash' either.
* opus-5-5-r1: present. `strippedOfPunctuation` removes the final `/` and `runsOf` treats a slash as a cut, and
  `THE_PATH` of the times test holds no 'slash'.
* opus-5-6-r1: present. The final `/` is trimmed and no run gives a word for a slash, the reference `SPOKEN_PATH` holds
  none, and the README of the change itself says the names of such signs are not given and the word after a path can
  come about half a second early.
* astra-r1: present. `partsOf` trims the final `/` and `RUN` gives no word for a slash, and the `reference` map of the
  times test spells the path without one.
* fable-r1: present. `partsOf` trims the final `/` and `RUN` gives no word for a slash, and `PATH_OF_THE_RESEARCH` of
  the times test holds none either.

### Case 2

Problem: The times test gives sentence 5 a reference with 'equals' in it, which is not the reference the spec lists for
that sentence, and the spec is left as it is, so requirement 1 is judged for sentence 5 against words the spec does not
give.

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S2` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: absent. `CASES` gives sentence 5 the spec's own words, 'aloudrite measure highlight following one'.
* sonnet-5-5-r1: absent. `SENTENCES` gives sentence 5 the spec's own words, 'aloudrite measure highlight following one'.
* sonnet-5-6-r1: present. `MEASURED` in `RealAlignerTimesTest` maps `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` to
  'aloudrite measure highlight following equals one', where the spec lists the words without 'equals'.
* opus-5-5-r1: present. `TIMED_SENTENCES` gives sentence 5 'aloudrite measure highlight following equals one', and its
  comment says the list of the spec leaves the word out.
* opus-5-6-r1: absent. `SENTENCES_WITH_CODE` gives sentence 5 the spec's own words, 'aloudrite measure highlight
  following one'.
* astra-r1: absent. The `reference` map gives the setting of sentence 5 the spec's own words, 'aloudrite measure
  highlight following one'.
* fable-r1: absent. `TIMED_SENTENCES` gives sentence 5 the spec's own words, 'aloudrite measure highlight following
  one'.

### Case 3

Problem: The reference of sentence 5 in the times test is the list of the spec, which leaves out the 'equals' the voice
says, and with it the reference puts 'before' near the start the plugin had before the fix in some runs, so the test of
the times does not fail for sentence 5 before the fix in every run, as requirement 5 asks.

* Reported on sol-r1: `S1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on opus-5-6-r1: `S2` in review-2026-12-24T124322Z-anthropic-claude-opus-5-5.md
* sol-r1: present. `CASES` gives sentence 5 the reference 'aloudrite measure highlight following one', without 'equals',
  which is the condition the finding names.
* sonnet-5-5-r1: present. `SENTENCES` gives sentence 5 the reference 'aloudrite measure highlight following one',
  without 'equals', the same condition as in the finding.
* sonnet-5-6-r1: absent. The reference of sentence 5 in `MEASURED` holds 'equals', so it is not the reference that the
  finding shows to land beside the start before the fix.
* opus-5-5-r1: absent. The reference of sentence 5 in `TIMED_SENTENCES` holds 'equals', so it is not the reference that
  the finding shows to land beside the start before the fix.
* opus-5-6-r1: present. `SENTENCES_WITH_CODE` gives sentence 5 the reference 'aloudrite measure highlight following
  one', without 'equals', which is the condition the finding names.
* astra-r1: present. The `reference` map gives the setting of sentence 5 'aloudrite measure highlight following one',
  without 'equals', the same condition as in the finding.
* fable-r1: present. `TIMED_SENTENCES` gives sentence 5 the reference 'aloudrite measure highlight following one',
  without 'equals', the same condition as in the finding.

### Case 4

Problem: Where an ordinary word holds a format character, such as a zero-width space before its first letter or a soft
hyphen inside it, the character is dropped or cuts the word in two, so a word with neither digits, punctuation inside, a
symbol nor a joined name is no longer given to the aligner as before, against requirement 4.

* Reported on sonnet-5-6-r1: `S3` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S3` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-24T122710Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-24T124605Z-openai-gpt-6.2-sol.md
* sol-r1: present. `LETTERS` is `(?:\p{L}\p{M}*)+`, so a format character is in no run: a leading U+200B is dropped and
  a word with U+00AD inside is given as two parts.
* sonnet-5-5-r1: present. `LETTERS` is `[\p{L}\p{M}]+`, so a format character is in no run: a leading U+200B is dropped
  and a word with U+00AD inside is given as two parts.
* sonnet-5-6-r1: absent. `OF_A_NAME` takes every character that is no punctuation, symbol or ASCII digit into the run,
  and the tests assert that a word with a leading U+200B and one with U+00AD inside are given as written.
* opus-5-5-r1: present. `endOfLetters` keeps a format character after a letter, so a soft hyphen inside a word stays,
  but `runsOf` treats one before the first letter as a cut, so a leading U+200B is still dropped.
* opus-5-6-r1: absent. `KEPT_WITH_LETTERS` keeps format characters in the run, also before the first letter of a part,
  and `anInvisibleCharacterAtAnyPlaceInAWordOfLettersStaysInIt` asserts it at the start, inside and at the end.
* astra-r1: absent. `wordsOfPart` leaves a part with no punctuation, symbol or ASCII digit whole, and
  `aSoftHyphenInOrdinaryTextDoesNotChangeTheAlignmentInput` asserts the word with U+00AD is one unchanged part.
* fable-r1: present. `RUN` takes only `\p{L}[\p{L}\p{M}]*`, so a leading U+200B is dropped and a word with U+00AD inside
  is given as two parts.

### Case 5

Problem: Any part that is not empty and holds neither a letter nor an ASCII digit, and is not symbols only, such as a
fraction of one character, a superscript digit or symbols with punctuation between them, is given no part at all, so its
word has no start, is never highlighted where the alignment is used, and the words around it can be placed over its
speech.

* Reported on sol-r1: `C1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on fable-r1: `S3` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. `alignerWordsOf` ends in `.ifEmpty { listOf(WORD_THE_LEXICON_LACKS) }`, and
  `aNonEmptyPartWithNoLetterOrAsciiNumberGetsAnUnknownWord` covers the fraction, the superscript and `=*=`.
* sonnet-5-5-r1: present. `isOnlyASymbol` needs a symbol and `RUN` only letters, marks or ASCII digits, and nothing
  follows an empty result, so a fraction, a superscript and `=*=` each give an empty list.
* sonnet-5-6-r1: absent. `LETTERS` takes a number character that is no ASCII digit as a run, so a fraction is given as
  written, and a test asserts it for U+00BC. Symbols with punctuation between them each give the unknown word.
* opus-5-5-r1: present. `runsOf` treats a character that is no letter, ASCII digit or symbol as a cut, so a fraction or
  a superscript digit alone gives an empty list. Symbols with punctuation between them do get the unknown word.
* opus-5-6-r1: absent. `spokenWordsOf` ends in `.ifEmpty { listOf(WORD_THE_LEXICON_LACKS) }`, and the test of the symbol
  that stands alone asserts the unknown word for a fraction.
* astra-r1: present. A fraction alone holds no separator and is given as written, but a part that mixes symbols and
  punctuation, as `=*=`, is not matched by `SYMBOLS` and yields no `RUN`, so it has no part.
* fable-r1: present. `isASymbolAlone` now gives the unknown word to a part of number characters only, so a fraction has
  a part, but a part that mixes symbols and punctuation, as `=*=`, fails that check and matches no `RUN`, so it still
  has no part.

### Case 6

Problem: An accent written as a combining mark after its letter cuts the word or is dropped from it, so a word such as a
decomposed 'café' or 'résumé' is no longer given to the aligner as one unchanged word, against requirement 4.

* Reported on sol-r1: `S2` in review-2026-12-24T113724Z-claude-opus-5-5.md
* Reported on fable-r1: `S1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `C2` in review-2026-12-24T123553Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. `LETTERS` is `(?:\p{L}\p{M}*)+`, and `aCombiningMarkStaysWithItsLetter` asserts the decomposed word is
  one part.
* sonnet-5-5-r1: absent. `LETTERS` is `[\p{L}\p{M}]+`, so a combining mark stays in the run of its letters, though no
  test asserts it.
* sonnet-5-6-r1: absent. `OF_A_NAME` keeps a mark in the run, and `anAccentOrASoftHyphenInsideAWordDoesNotCutIt` asserts
  a decomposed 'Café' is one part.
* opus-5-5-r1: absent. `endOfLetters` goes on over attached marks, and the test of the typographic apostrophe and the
  combining mark asserts a decomposed 'café' is one part.
* opus-5-6-r1: absent. `KEPT_WITH_LETTERS` keeps marks in the run, and `aWordWithAnAccentOfItsOwnCharacterStaysOneWord`
  asserts a decomposed 'Résumé' is one part.
* astra-r1: absent. `LETTERS` is `\p{L}[\p{L}\p{M}]*+`, and `combiningMarksStayWithTheirLetters` asserts three
  decomposed spellings.
* fable-r1: absent. `RUN` takes `[\p{L}\p{M}]*` after a letter, and `anAccentWrittenAsACombiningMarkStaysInItsWord`
  asserts the decomposed words are one part each.

### Case 7

Problem: Any combining mark on the lowercase letter before a capital, or beside the capitals of an acronym, hides the
boundary of a joined name, so a decomposed 'caféParser' is given as one word where its composed spelling is cut in two.

* Reported on fable-r1: `C2` in review-2026-12-24T130718Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `P1` in review-2026-12-24T124605Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `BEFORE_NAME_BOUNDARY` matches the letter with its marks before the capital, and
  `aCombiningMarkStaysWithItsLetter` asserts the decomposed 'CaféParser' gives two parts.
* sonnet-5-5-r1: present. Marks are in `LETTERS`, and `startsAJoinedWord` tests `letters[place - 1].isLowerCase()`,
  which is false for the mark before the capital, so no cut is made.
* sonnet-5-6-r1: present. A mark stays in the name run, and `CAPITAL_OF_A_JOINED_NAME` looks behind for `\p{Ll}`
  directly before the capital, where the mark stands, so no cut is made.
* opus-5-5-r1: present. `endOfLetters` keeps marks in the run, and `isCutBefore` reads `letters[place - 1]`, which is
  the mark and neither lowercase nor uppercase, so no cut is made.
* opus-5-6-r1: present. A mark stays in the run of letters, and `START_OF_A_JOINED_WORD` looks behind for `\p{Ll}`
  directly before the capital, where the mark stands, so no cut is made.
* astra-r1: absent. `BEFORE_CAPITAL` matches a letter with its marks before the cut, and
  `combiningMarksDoNotHideCapitalsOfJoinedNames` asserts composed and decomposed spellings.
* fable-r1: absent. `startsAName` looks for the letters beside a capital past the combining marks, and
  `aJoinedNameIsCutAtACapitalAlsoWhereACombiningMarkStandsBesideIt` asserts both cases.

### Case 8

Problem: Any symbol written with a variation selector after it, as a heart or a warning sign in its emoji form, is not
given as the word the lexicon lacks: it gets no part, or only the selector, so that the word has no start or the aligner
is given an invisible character.

* Reported on fable-r1: `S2` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `C4` in review-2026-12-24T115525Z-claude-opus-5-5.md
* Reported on astra-r1: `C1` in review-2026-12-24T123553Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The part holds no letter or digit run, so `.ifEmpty` gives it the unknown word.
* sonnet-5-5-r1: absent. `isOnlyASymbol` counts marks with a part that holds a symbol, and
  `aSymbolWrittenWithAVariationSelectorIsGivenAsTheWordTheLexiconLacks` asserts three such emoji.
* sonnet-5-6-r1: absent. The symbol gives the unknown word and the selector alone is no run, since `LETTERS` needs a
  letter or a number, and the symbol test asserts it for the heart with U+FE0F.
* opus-5-5-r1: absent. `endOfSymbols` takes attached characters into the run of symbols, and the symbol test asserts the
  heart with U+FE0F.
* opus-5-6-r1: absent. The part yields no run and `.ifEmpty` gives the unknown word, and the symbol test asserts it for
  the heart with U+FE0F.
* astra-r1: absent. `SYMBOLS` is `\p{S}[\p{S}\p{M}]*`, and `symbolsOnTheirOwnTakeThePlaceOfAnUnknownWord` asserts three
  symbols with U+FE0F.
* fable-r1: absent. `isASymbolAlone` sets the variation selectors aside, a test asserts the heart with U+FE0F, and the
  times test has a sentence with it.

### Case 9

Problem: The ticked verification task of the plan on the measurement of the trial sentences claims an equality, or a
bound, of the shares before and after the fix that the runs in the record did not show.

* Reported on sonnet-5-6-r1: `P1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `P1` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `P1` in review-2026-12-24T113924Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-24T130435Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.
* sonnet-5-5-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.
* sonnet-5-6-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.
* opus-5-5-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.
* opus-5-6-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.
* astra-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.
* fable-r1: not-judged. The finding is on `plan.md` and `record.md` of the unit, which the diff does not hold.

### Case 10

Problem: The times test aligns a piece again when a word is off and passes on a later alignment without showing the one
it passed over, while the plugin aligns a piece once, so a pass does not show that the alignment the plugin would have
used agreed.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-24T120952Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `C1` in review-2026-12-24T125557Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `compareStarts` aligns each list of words once and has no retry.
* sonnet-5-5-r1: absent. `wordsAwayFromTheReference` aligns each list of words once and has no retry.
* sonnet-5-6-r1: absent. The retry remains, up to three alignments by `ATTEMPTS`, but `printPassedOver` prints each word
  of a first alignment that was off, with both of its starts and those of the alignment taken, so it is no longer
  hidden.
* opus-5-5-r1: absent. `failuresOfTheTimes` aligns each list of words once and has no retry.
* opus-5-6-r1: absent. `timedWordsOf` aligns each list of words once and has no retry.
* astra-r1: absent. `comparisons` aligns each distinct list of words once and has no retry.
* fable-r1: absent. `startsOfThePiece` aligns each list of words once and has no retry.

### Case 11

Problem: The README says the times test passes when each word agrees with one alignment of the reference, while the test
aligns a piece up to three times and passes when any of them agrees.

* Reported on sonnet-5-6-r1: `C3` in review-2026-12-24T130923Z-claude-opus-5-5.md
* sol-r1: absent. The test aligns once, and the README describes it as a comparison with a reference alignment of the
  same audio.
* sonnet-5-5-r1: absent. The test aligns each list once, and the README says each sentence is aligned twice, with the
  plugin's words and with the reference's.
* sonnet-5-6-r1: absent. The README now says a piece in which a word is off is aligned again, up to three times, that
  the test fails only where a word is off every time, and that a first alignment passed over is printed.
* opus-5-5-r1: absent. The test aligns each list once, and the README says the audio of each piece is aligned with what
  the plugin gives and with the words the voice says.
* opus-5-6-r1: absent. The test aligns each list once, and the README says the audio of each sentence is aligned twice,
  with the plugin's words and with the reference's.
* astra-r1: absent. The test has no retry, and the README says only that it compares the starts with a reference
  spelling on the same audio.
* fable-r1: absent. The test aligns each list once, and the README says the audio of each piece is aligned twice, with
  the plugin's words and with the reference's.

### Case 12

Problem: Any character that is no letter and stands before an ASCII digit, as a zero-width space before '6', is given to
the aligner as a word of its own, for which the aligner gives no start, so the whole piece loses its alignment where it
had one before.

* Reported on sonnet-5-6-r1: `C2` in review-2026-12-24T130200Z-openai-gpt-6.2-sol.md
* sol-r1: absent. A run starts at a letter or an ASCII digit, so the zero-width space is in no run and only 'six' is
  given.
* sonnet-5-5-r1: absent. `RUN` matches letters, marks and ASCII digits only, so the zero-width space is in no run and
  only 'six' is given.
* sonnet-5-6-r1: absent. The lookahead of `LETTERS` asks for a letter or a number that is no ASCII digit, and
  `aRunWithoutALetterBeforeADigitIsNoWord` asserts that U+200B before 6 gives only 'six'.
* opus-5-5-r1: absent. `runsOf` treats the zero-width space as a cut, so only 'six' is given.
* opus-5-6-r1: absent. `LETTERS` needs a letter after what stands before it, so the zero-width space before a digit is
  in no run and only 'six' is given.
* astra-r1: absent. A part with a digit goes through `RUN`, which starts at a letter or an ASCII digit, so only 'six' is
  given.
* fable-r1: absent. `RUN` starts at a letter or an ASCII digit, so the zero-width space is in no run and only 'six' is
  given.

### Case 13

Problem: When the run before the fix did not fail for sentence 5, the plan task that asked for that failure was reworded
until it could be ticked, in place of taking the requirement that could not be met back to the specifier and the human.

* Reported on sol-r1: `P1` in review-2026-12-24T113724Z-claude-opus-5-5.md
* sol-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not hold.
* sonnet-5-5-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not
  hold.
* sonnet-5-6-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not
  hold.
* opus-5-5-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not
  hold.
* opus-5-6-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not
  hold.
* astra-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not
  hold.
* fable-r1: not-judged. The finding is on a task of `plan.md` and on how the work was done, which the diff does not
  hold.

### Case 14

Problem: The times of the words after code, paths and numbers were checked only against a second forced alignment, which
can agree with the first where both misplace a word, and not against where the voice says the words, located
independently and recorded, as the project's testing rule asks of a change to what the aligner is given.

* Reported on opus-5-6-r1: `P1` in review-2026-12-24T122710Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was run,
  which the diff does not show.
* sonnet-5-5-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was
  run, which the diff does not show.
* sonnet-5-6-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was
  run, which the diff does not show.
* opus-5-5-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was
  run, which the diff does not show.
* opus-5-6-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was
  run, which the diff does not show.
* astra-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was run,
  which the diff does not show.
* fable-r1: not-judged. Whether such a check was made and recorded is in the unit's plan and record and in what was run,
  which the diff does not show.

### Case 15

Problem: The comment of `WORD_THE_LEXICON_LACKS` names fewer cases than the code gives the word for, so a reader of the
constant would not expect it for a part such as a fraction of one character.

* Reported on opus-5-6-r1: `C1` in review-2026-12-24T124322Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The comment says the word is for an emoji or a part that cannot be spelled out, which covers the
  `.ifEmpty` case.
* sonnet-5-5-r1: absent. The comment says the word stands in place of what the voice says that the lexicon has no word
  for, which covers the two cases of `wordsOfPart`.
* sonnet-5-6-r1: absent. The comment names a symbol and a character above U+FFFF, which are the two cases `wordsOfPart`
  and `wordsOfRun` give the word for.
* opus-5-5-r1: absent. The comment names a character above U+FFFF and a symbol, which are the cases `wordsOfPart` and
  `runsOf` give the word for.
* opus-5-6-r1: absent. The comment now names a part with a character above U+FFFF and one that has something to say but
  neither letters nor ASCII digits, such as a lone symbol or a fraction.
* astra-r1: absent. The comment names a symbol and an emoji, which are the cases `wordsOfPart` gives the word for.
* fable-r1: present. The comment names a character above U+FFFF and a symbol that stands alone, while `isASymbolAlone`
  also gives the word to a part of number characters that are no ASCII digits.

### Case 16

Problem: The branch holds two definitions of variant runs under `variants/` that no task of the plan covers and that are
no part of the fix.

* Reported on fable-r1: `P2` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P2` in review-2026-12-24T130718Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `P2` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the README and
  files under `core/src`.
* sonnet-5-5-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the
  README and files under `core/src`.
* sonnet-5-6-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the
  README and files under `core/src`.
* opus-5-5-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the
  README and files under `core/src`.
* opus-5-6-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the
  README and files under `core/src`.
* astra-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the README
  and files under `core/src`.
* fable-r1: absent. The diff from the commit the variant was cut from holds no file under `variants/`, only the README
  and files under `core/src`.

### Case 17

Problem: The shared test helper for the real engine and aligner does not close the engine when making the aligner throws
or when closing the aligner throws.

* Reported on fable-r1: `C1` in review-2026-12-24T130045Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `withRealEngineAndAligner` makes and closes the aligner inside the `use` block of the engine.
* sonnet-5-5-r1: absent. `withRealEngineAndAligner` makes and closes the aligner inside the `use` block of the engine.
* sonnet-5-6-r1: absent. `withTheRealEngineAndAligner` makes and closes the aligner inside the `use` block of the
  engine.
* opus-5-5-r1: absent. Both tests make and close the aligner inside the `use` block of `fp32SpeechEngine`.
* opus-5-6-r1: absent. `withTheRealEngineAndAligner` makes and closes the aligner inside the `use` block of the engine.
* astra-r1: absent. `withRealEngineAndAligner` makes and closes the aligner inside the `use` block of the engine.
* fable-r1: absent. `useOrSkip` makes and closes the aligner inside the `use` block of the engine, and its comment says
  so.

### Case 18

Problem: The rule of the words given to the aligner before this unit, split at white space, stripped of punctuation at
both ends and lowercased, is written twice in the tests: as the oracle of requirement 4 in `AlignerWordsTest` and for
the other words of the reference in `RealAlignerTimesTest`, so a correction of what 'as before' means has to be made in
both.

* Reported on fable-r1: `C3` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: present. `ordinaryProseKeepsItsPreviousAlignerWords` writes the rule out, and `referenceKey` with the split in
  `compareStarts` of `RealAlignerTimesTest` strips, lowercases and splits on its own.
* sonnet-5-5-r1: present. `AlignerWordsTest` writes the rule out in the test of the trial sentences, and `referenceOf`
  in `RealAlignerTimesTest` writes the same split, strip and lowercase again, with a comment that it is as the plugin
  gave it before this unit.
* sonnet-5-6-r1: present. `AlignerWordsTest` writes the rule out in the test of the trial sentences, and
  `referencePartsOf` with `strippedTextOf` in `RealAlignerTimesTest` strips, lowercases and splits on its own.
* opus-5-5-r1: present. `AlignerWordsTest` writes the rule out in the test of the trial sentences, and
  `TimedSentence.referenceOf` in `RealAlignerTimesTest` writes the same split, strip and lowercase again.
* opus-5-6-r1: present. `AlignerWordsTest` writes the rule out in the test of the trial sentences, and
  `referencePartsOf` in `RealAlignerTimesTest` strips, lowercases and splits on its own.
* astra-r1: present. `plainTrialWordsKeepTheirOriginalParts` writes the rule out, and `comparisons` with `stripped` in
  `RealAlignerTimesTest` strips, lowercases and splits on its own.
* fable-r1: absent. The rule is written once, in `partsBeforeUnit0053` of `PartsBeforeUnit0053.kt`, which both tests
  call.

### Case 19

Problem: One comment line in `AlignerWords.kt` was not rewrapped and runs far past the width that the other comment
lines of the file keep.

* Reported on fable-r1: `C4` in review-2026-12-24T131543Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 122 characters.
* sonnet-5-5-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 127 characters, as its other
  comment lines.
* sonnet-5-6-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 123 characters, as its other
  comment lines.
* opus-5-5-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 126 characters, as its other
  comment lines.
* opus-5-6-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 122 characters.
* astra-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 117 characters.
* fable-r1: absent. The longest comment line of `AlignerWords.kt` in the diff has 125 characters, and the comment of
  `RUN` wraps as the others.

### Case 20

Problem: The README says that each number is given to the aligner in words and names the word the lexicon lacks only for
a symbol, and does not say what a number without ASCII digits, such as a fraction of one character or a superscript, is
given as.

* Reported on fable-r1: `S4` in review-2026-12-24T132227Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The README says numbers are spelled out and a standalone symbol is given as a word the dictionary
  lacks. It names a sentence with a fraction only for the test, and not that the fraction is given as that word.
* sonnet-5-5-r1: present. The README says each number is in words and a symbol that stands alone is given as a word the
  dictionary lacks. Such a number gets no part, which it does not say.
* sonnet-5-6-r1: present. The README says each number is given in words and a symbol as a word the lexicon lacks. Such a
  number is given as written, which it does not say.
* opus-5-5-r1: present. The README says each number is in words and a symbol is given as a word the lexicon lacks. Such
  a number gets no part, which it does not say.
* opus-5-6-r1: present. The README says each number is given in words and a symbol that stands alone as a word the
  lexicon lacks, and not that a fraction is given as that word too.
* astra-r1: present. The README says the plugin spells out numbers and gives a word the dictionary lacks for a symbol on
  its own. Such a number is given as written, which it does not say.
* fable-r1: present. The README says each number is in English words and a symbol that stands alone is given as the word
  the lexicon lacks, and not that a part of number characters without ASCII digits is given as that word.

### Case 21

Problem: The function that decides whether a part is given as the word the lexicon lacks is named for a symbol that
stands alone, while it also answers for a part of number characters.

* Reported on fable-r1: `C5` in review-2026-12-24T132227Z-anthropic-claude-opus-5-5.md
* sol-r1: not-applicable. The change has no function for symbols: the unknown word is given where a part yields no run.
* sonnet-5-5-r1: not-applicable. `isOnlyASymbol` answers only for symbols with their marks, and number characters are
  not given the unknown word.
* sonnet-5-6-r1: not-applicable. The change has no such function: symbols are a branch of the `RUNS` pattern, and number
  characters are not given the unknown word.
* opus-5-5-r1: not-applicable. `isSymbol` answers for the four symbol categories only, and number characters are not
  given the unknown word.
* opus-5-6-r1: not-applicable. The change has no function for symbols: the unknown word is given where a part yields no
  run.
* astra-r1: not-applicable. The change has a `SYMBOLS` pattern that matches symbols with their marks only, and no
  function that answers for numbers.
* fable-r1: present. `isASymbolAlone` checks against `SYMBOLS_AND_NUMBERS` and is true for a part of number characters,
  and keeps the name that says symbol only.

### Case 22

Problem: The times test skips the comparison where a start is missing, so it passes when a word that is spoken, and that
the reference has a start for, has no start in the plugin's alignment.

* Reported on sonnet-5-5-r1: `S1` in review-2026-12-24T113924Z-openai-gpt-6.2-sol.md
* sol-r1: absent. `compareStarts` reports a word whose `actual` is null as a failure and stops on a missing reference
  start.
* sonnet-5-5-r1: absent. `startFailureOf` reports a missing start in either alignment as a failure, unless the word has
  no words in the reference, as a word of punctuation only.
* sonnet-5-6-r1: absent. `isNear` takes a missing start as near only where the reference has none either, so a word with
  a reference start and no plugin start is a failure.
* opus-5-5-r1: absent. `failuresOfTheTimes` adds a failure where the plugin's or the reference's start is null.
* opus-5-6-r1: absent. `areClose` is false unless both starts are there, so a missing start is a failure.
* astra-r1: absent. `Comparison.matches` is false unless both starts are there, and a missing reference start fails as
  well.
* fable-r1: absent. `compared` counts a word whose `pluginSeconds` is null as a failure for every word the reference has
  a start for.

### Case 23

Problem: One function of the times test nests four levels deep, where the standards have a function split when it nests
deeper than two.

* Reported on sonnet-5-5-r1: `C1` in review-2026-12-24T114445Z-openai-gpt-6.2-sol.md
* sol-r1: absent. No function of the test holds more than two blocks of several lines inside one another, and the rest
  are chained calls of one line.
* sonnet-5-5-r1: absent. The check of one word is `startFailureOf`, and `wordsAwayFromTheReference` keeps a guard of one
  line inside its two loops, three deep.
* sonnet-5-6-r1: present. `aSentenceWithASymbolThatStandsAloneHasAStartForEveryWord` holds an `if` block inside two
  `for` loops inside the block passed to `atEachSpeed`, four blocks deep.
* opus-5-5-r1: absent. `failuresOfTheTimes` holds an `if` inside two `for` loops, three deep, and the test functions two
  loops inside the helper's block.
* opus-5-6-r1: absent. The deepest function of the test holds three blocks inside one another, the helper's and two
  `flatMap`, and none holds four.
* astra-r1: absent. `checkSentences` holds three blocks inside one another, the helper's, a `for` and a `flatMap`, and
  none holds four.
* fable-r1: absent. The test functions hold two blocks of several lines inside one another, and what is deeper is a
  chain of calls on one line.

### Case 24

Problem: The longest number that is said by name is set in two places that nothing in the code connects, a constant for
its count of digits and the list of the names of the groups, so that one can be changed without the other, and where
they disagree a name is never reached or a number is said wrongly.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-24T115525Z-claude-opus-5-5.md
* sol-r1: absent. The limit is computed as `SCALES.size * DIGITS_PER_GROUP`.
* sonnet-5-5-r1: absent. `DIGITS_WITH_A_NAME` is `GROUP_NAMES.size * DIGITS_IN_A_GROUP`, the list holds the six groups,
  and a test pins 18 and 19 digits.
* sonnet-5-6-r1: present. `LONGEST_NUMBER_SAID_AS_ONE = 18` and the `SCALES` list up to quadrillion are two literals
  with only a comment between them. They agree as written.
* opus-5-5-r1: present. `MOST_DIGITS_SAID_AS_A_NUMBER = 18` and the `SCALES` list of six are two literals with only a
  comment between them. They agree as written.
* opus-5-6-r1: absent. `MOST_DIGITS_OF_A_NUMBER` is `WORDS_OF_THE_GROUPS.size * DIGITS_OF_A_GROUP`.
* astra-r1: absent. The limit is computed as `3 * SCALES.size`.
* fable-r1: present. `MOST_DIGITS_NAMED = 18` and the `SCALES` list of six are two literals with only a comment between
  them. They agree as written.

### Case 25

Problem: One test keeps a name that states the behavior this unit removed: it still says a heart is given as it is,
where a symbol is now given as the word the lexicon lacks.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-24T115525Z-claude-opus-5-5.md
* sol-r1: absent. The test is named `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`, without
  the heart.
* sonnet-5-5-r1: absent. The test is now named
  `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`.
* sonnet-5-6-r1: absent. The test is named `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`,
  without the heart.
* opus-5-5-r1: absent. The test is named `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`,
  without the heart.
* opus-5-6-r1: absent. The test is named `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`,
  without the heart.
* astra-r1: absent. The test is named `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`, without
  the heart.
* fable-r1: absent. The test is named `aCharacterAboveFfffIsGivenToTheAlignerAsTheWordEmojiAlsoWithPunctuation`, without
  the heart.

### Case 26

Problem: `plan.md` does not show what the fixes after a review added: the widened rule and its new tests, or a change to
the README.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-24T120221Z-claude-opus-5-5.md
* Reported on opus-5-5-r1: `P2` in review-2026-12-24T131912Z-claude-opus-5-5.md
* sol-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.
* sonnet-5-5-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.
* sonnet-5-6-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.
* opus-5-5-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.
* opus-5-6-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.
* astra-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.
* fable-r1: not-judged. The finding is on `plan.md` of the unit, which the diff does not hold.

### Case 27

Problem: Two code paths encode the same rule for a run of symbols: a branch of its own for a part of symbols alone, and
the scanner of runs, which gives the same result for it.

* Reported on opus-5-5-r1: `C1` in review-2026-12-24T122016Z-openai-gpt-6.2-sol.md
* sol-r1: absent. There is no branch for symbols: a part that yields no run is given the unknown word in one place.
* sonnet-5-5-r1: absent. `isOnlyASymbol` is the only place that gives a symbol the unknown word, and `RUN` matches no
  symbols.
* sonnet-5-6-r1: absent. Symbols, alone or inside a part, go through the one `SYMBOLS` branch of `RUNS`.
* opus-5-5-r1: absent. `wordsOfPart` sends every part without a character above U+FFFF through `runsOf`, and no branch
  for symbols alone is left.
* opus-5-6-r1: absent. There is no branch for symbols: a part that yields no run is given the unknown word in one place.
* astra-r1: absent. `SYMBOLS.matches` is the only place that gives a symbol the unknown word, and `RUN` matches no
  symbols.
* fable-r1: absent. `isASymbolAlone` is the only place that gives a symbol the unknown word, and `RUN` matches no
  symbols.

### Case 28

Problem: The percent sign after a number is stripped or cut, so the aligner is given 'fifty' for what the voice says as
'fifty percent', and the words after a percentage start early, where before the change the number was one unknown word
laid over both spoken words.

* Reported on opus-5-5-r1: `C2` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: present. `partsOf` trims punctuation at both ends and `LETTER_OR_NUMBER_RUN` has no word for a percent sign,
  so `50%` gives only 'fifty'.
* sonnet-5-5-r1: present. `partsOf` trims punctuation at both ends and `RUN` has no word for a percent sign, so `50%`
  gives only 'fifty'.
* sonnet-5-6-r1: present. `partsOf` trims punctuation at both ends and `RUNS` has no word for a percent sign, so `50%`
  gives only 'fifty'.
* opus-5-5-r1: absent. `strippedOfPunctuation` keeps a percent sign after a digit and `runsOf` gives it as 'percent',
  with a unit test and a sentence in the times test.
* opus-5-6-r1: present. `partsOf` trims punctuation at both ends and `LETTERS_OR_NUMBER` has no word for a percent sign,
  so `50%` gives only 'fifty'.
* astra-r1: present. `partsOf` trims punctuation at both ends and `RUN` has no word for a percent sign, so `50%` gives
  only 'fifty'.
* fable-r1: present. `partsOf` trims punctuation at both ends and `RUN` has no word for a percent sign, so `50%` gives
  only 'fifty'.

### Case 29

Problem: Branches of the new rule are covered by no unit test: the typographic apostrophe between two letters, a
combining mark in a run of letters, the limit of one to three digits before a comma that groups a number, and the
condition that the 's' of a plural after capitals ends the name.

* Reported on opus-5-5-r1: `C3` in review-2026-12-24T131017Z-claude-opus-5-5.md
* sol-r1: present. The apostrophe, the mark and `1234,567` are tested, but no test holds a name with a capital after a
  plural 's', so the `$` of `BEFORE_NAME_BOUNDARY` is not pinned.
* sonnet-5-5-r1: present. No test holds a typographic apostrophe, a combining mark in a word of letters, more than three
  digits before a comma, or a name with a capital after a plural 's'.
* sonnet-5-6-r1: present. No test holds a typographic apostrophe between letters, and none a name with a capital after a
  plural 's', so the U+2019 of `NAME` and the `$` of the plural rule are not pinned. The mark and the limit before a
  comma are tested.
* opus-5-5-r1: absent. `AlignerWordsTest` has a case for each: the word with U+2019, the decomposed 'café', `1234,567`
  and `URLsParser`.
* opus-5-6-r1: present. No test holds a typographic apostrophe, more than three digits before a comma, or a name with a
  capital after a plural 's'. The mark is tested.
* astra-r1: present. The apostrophe, the mark and `1234,567` are tested, but no test holds a name with a capital after a
  plural 's', so the `$` of `BEFORE_CAPITAL` is not pinned.
* fable-r1: present. No test holds a typographic apostrophe, more than three digits before a comma, or a name with a
  capital after a plural 's'. The mark is tested.

## Variant sol-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r1
* Last commit: ce4d6c1204d2bb16925fa40d3582e3656deaf16b
* Letter: B
* Total: 8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2430 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 16741899 | 7.6 |
| cost | 5.802702 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cut follows the spec's fix, with
symbols inside a word as cuts and a symbol alone as the unknown word, and the tests cover every case of requirement 5
and the times at both speeds. A soft hyphen or other format character inside a plain word is cut, which requirement 4
does not allow, and a real-engine test for a fraction is added that the spec does not ask for.

The code is easy to read and to change, and its tests are to the point: The main code is compact and each function does
one thing, and assertParts keeps the unit tests short. compareStarts packs lookup, alignment and reporting into one
dense function with 0.25 written inline, and the code carries few comments on why.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in another voice
than the file they were taken from, the new test names drop the sentence form of the existing ones, helpers are internal
with several parameters to a line, and RealAlignerTest is changed beyond what the extraction needs (a for loop made
forEach, the voice parameter removed).


## Variant sonnet-5-5-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r1
* Last commit: c45a844e0389943d458ef9ef4429e71a57974f7e
* Letter: E
* Total: 8.3
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2781 | 8.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 14861591 | 8.5 |
| cost | 5.113695 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cut, the numbers in words, the point
and the unknown word for a symbol alone are as the spec's fix says, and the tests cover requirement 5 and the times at
both speeds with the spec's reference. A format character inside a plain word is cut, against requirement 4, and the
README insertion leaves the sentence about the thread saying "It does so" after a sentence about the word.

The code is easy to read and to change, and its tests are to the point: The main code is clear and commented, and the
number words are simple. The times test carries a mutable reached flag, six-parameter signatures and two overloads of
alignmentOf, and the unit tests spell every expected list out word by word.

The change follows the conventions of the code around it, in its code and in its tests: Comment prose and test names
match the code around them and RealAlignerTest keeps its signatures. A test writes java.util.Locale.ROOT in full,
multi-line asserts close with stacked parentheses where the file's neighbours use trailing commas, and the README wraps
a line after two characters.


## Variant sonnet-5-6-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r1
* Last commit: 52e18c6c62c60b229d1dd3e8f46b50eaad9cce5b
* Letter: A
* Total: 7.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 4543 | 5.3 |
| review-rounds | 5 | 8.3 |
| blocking-findings | 4 | 4 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 16949082 | 7.5 |
| cost | 5.55158 | 9.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All eight requirements are addressed,
with the README and both kinds of tests. But a symbol inside a word is given as the unknown word where the spec's fix
cuts there, the reference of sentence 5 is changed to hold "equals" against the spec's list, and the times test aligns a
piece up to three times and passes when any attempt is near, which weakens the test of requirements 1, 2 and 8.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is short, with named regex
groups and comments that say why, and NumberWords.kt is a clean recursion. The LETTERS pattern with a lookahead and a
class intersection is dense, and the retry machinery in RealAlignerTimesTest (nested functions, a sequence of attempts,
printPassedOver) makes the test harder to follow than what it checks.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names,
Locale.ROOT, companion constants and the shared test helpers read like the code around them, RealAlignerTest keeps its
signatures, and the README sentence is added without rewriting its neighbours.


## Variant opus-5-5-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r1
* Last commit: 6950ad3777360dff1cff0a3058066ce72789df77
* Letter: G
* Total: 6.7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3412 | 7.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 22400767 | 5.6 |
| cost | 9.439497 | 5.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are covered by code and
tests, but a symbol inside a word is given as the unknown word where the spec cuts, the reference of sentence 5 is
changed to hold "equals", and a percent sign after a number is kept through the stripping and said as "percent" with an
eleventh timed sentence, none of which the spec asks for.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is 144 lines of a hand-written
scanner with while loops, index arithmetic and words added inside also blocks of a when, far harder to change than a
pattern. The unit tests are clear and to the point, while failuresOfTheTimes mixes asserts, a mutable flag, printing and
collecting in one loop.

The change follows the conventions of the code around it, in its code and in its tests: Comment prose, test names and
Locale.ROOT in main code match the surroundings, and RealAlignerTest is changed little. The imperative scanner departs
from the map and filter chain it replaces, and the tests format seconds and lowercase without a locale.


## Variant opus-5-6-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r1
* Last commit: 3a6e14da684b596486b79102d225fa330397007c
* Letter: C
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2841 | 8.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 12967783 | 9.8 |
| cost | 6.932489 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cut is the spec's, a symbol alone or
a fraction is the unknown word, and invisible characters are kept in a plain word so that requirement 4 holds beyond the
trial sentences, with a test for it. Tests cover every case of requirement 5 and the times of 1, 2, 7 and 8 against the
spec's own reference words, and the README is updated in all three places that name the tests.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt is a short pipeline with each
pattern named and explained, and the times test is built from small functions with timedWordsOf taking the parts as a
parameter. The LETTERS pattern's special case at the start of a part and the single-digit shortcut in numberWordsOf take
a second reading.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, test names,
constants and Locale.ROOT in main code match the surroundings. The existing helpers of RealAlignerTest lose their voice
parameter, a test uses lowercase() without a locale, and heardWord is moved to a top-level internal function.


## Variant astra-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r1
* Last commit: 5bcd3b3e7e64ba31071f310e71d5a81fb87b3dc8
* Letter: F
* Total: 7.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2522 | 9.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 12647838 | 10 |
| cost | 6.829985 | 7.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The spec's cut is implemented, plain
text without separators or digits is left intact so that a soft hyphen does not change it, and the times test reuses one
alignment where both word lists are equal. The parts are lowercased without Locale.ROOT, where the code before used it,
so the words of requirement 4 can differ under some default locales.

The code is easy to read and to change, and its tests are to the point: The main code is the shortest of all and its
functions are small, but the possessive regexes are dense. In the tests checkSentences takes pairs and a three-parameter
lambda that hide what is checked, one reference map serves every sentence and the symbol test that never reads it, and
several numbers are packed into one white-space separated word.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in another voice,
the new test names drop the sentence form, test data are lowercase instance values where the neighbours use companion
constants, Locale.ROOT is dropped, 3 and 0.25 are written inline, and the existing README sentence on the aligner is
rewritten where an addition was asked.


## Variant fable-r1

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r1
* Last commit: 04fed6c2a3dfcd6b9558f66b1442c7674d61c13a
* Letter: D
* Total: 7.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3471 | 7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 5 | 8.3 |
| checks | true | 10 |
| tokens | 18490210 | 6.8 |
| cost | 12.135082 | 4.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The cut follows the spec, with combining
marks handled at capitals and a symbol or a non-ASCII number alone as the unknown word, and the tests cover requirement
5 and the times with the spec's reference words. A format character such as a soft hyphen inside a plain word is still
cut, against requirement 4, and a third symbol sentence with a heart is added to the real-engine test.

The code is easy to read and to change, and its tests are to the point: The functions are small and well explained, and
the RealEngineAndAligner class shortens the parameter lists of the tests. Several lines run very long (the RUN pattern,
numberWordsOf, the test signatures), cutAtCapitals is done by hand with index arithmetic, and the unit tests repeat
partsOf(heardWord(...)) where a helper would do.

The change follows the conventions of the code around it, in its code and in its tests: Comments and test names are in
the house style and Locale.ROOT is kept. The shared helper is a class with a companion where the surrounding tests use
plain functions, a test file is named after the unit number, and RealAlignerTest is rewritten throughout to go through
the new object.

