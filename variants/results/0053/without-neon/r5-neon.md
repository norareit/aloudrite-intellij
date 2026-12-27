# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | opus-5-6-r5 |
| 2 | 8.7 | astra-r5 |
| 3 | 8.5 | opus-5-5-r5 |
| 4 | 8.4 | sonnet-5-5-r5 |
| 5 | 8.3 | fable-r5 |
| 6 | 8.2 | sol-r5 |
| 7 | 7.8 | sonnet-5-6-r5 |

## Without each criterion

* Without `time`: opus-5-6-r5
* Without `review-rounds`: opus-5-6-r5
* Without `open-findings`: sonnet-5-5-r5, opus-5-6-r5 (differs from the recommended)
* Without `checks`: opus-5-6-r5
* Without `tokens`: opus-5-5-r5, opus-5-6-r5, astra-r5 (differs from the recommended)
* Without `cost`: opus-5-6-r5, astra-r5 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r5
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r5
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r5 (differs
  from the recommended)

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r5.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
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
| 1 | yes | opus-5-6-r5, sonnet-5-6-r5 | sonnet-5-5-r5, opus-5-6-r5, fable-r5 |
| 2 | yes | sol-r5, fable-r5 | sonnet-5-5-r5, fable-r5 |
| 3 | yes | opus-5-5-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-6-r5, fable-r5 |
| 4 | no | sol-r5, fable-r5, sonnet-5-6-r5 | sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5 |
| 5 | no | sonnet-5-6-r5 | sonnet-5-6-r5 |
| 6 | no | sol-r5, fable-r5 | sonnet-5-5-r5, opus-5-5-r5, fable-r5 |
| 7 | no | opus-5-5-r5, astra-r5 | fable-r5 |
| 8 | yes | sonnet-5-5-r5 | - |
| 9 | yes | sonnet-5-5-r5 | - |
| 10 | yes | opus-5-6-r5 | sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, fable-r5 |
| 11 | yes | sol-r5, astra-r5 | - |
| 12 | yes | opus-5-5-r5 | sonnet-5-5-r5, astra-r5 |
| 13 | yes | opus-5-6-r5, sol-r5, fable-r5, astra-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 14 | yes | sonnet-5-6-r5, sonnet-5-5-r5 | - |
| 15 | no | sonnet-5-5-r5 | - |
| 16 | yes | fable-r5, sonnet-5-6-r5, sonnet-5-5-r5 | opus-5-5-r5, opus-5-6-r5 |
| 17 | yes | sonnet-5-6-r5 | - |
| 18 | no | fable-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 19 | no | sonnet-5-6-r5 | sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, fable-r5 |
| 20 | no | astra-r5 | opus-5-6-r5 |
| 21 | no | astra-r5 | sol-r5, sonnet-5-5-r5, sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, fable-r5 |
| 22 | no | sonnet-5-5-r5 | sonnet-5-5-r5, astra-r5 |
| 23 | no | sol-r5 | - |
| 24 | yes | opus-5-5-r5, sonnet-5-5-r5 | - |
| 25 | no | sonnet-5-6-r5, sonnet-5-5-r5 | - |

### Case 1

Problem: Leading format characters or nonspacing marks are dropped from ordinary prose words because a letter run
requires a letter at the start, violating R4.

* Reported on opus-5-6-r5: `S1` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: absent. LETTER_TEXT is [\p{L}\p{M}\p{Cf}]+, so leading format characters and nonspacing marks stay attached to
  their words.
* sonnet-5-5-r5: present. RUN_OF_LETTERS_OR_DIGITS matches [\p{L}\p{M}]+ so leading combining marks are kept, but
  leading format characters such as U+200B and U+200E are still dropped.
* sonnet-5-6-r5: absent. LETTER opens with (?:^[\p{M}\p{C}]+|\p{C}*), and RUN also matches ^[\p{M}\p{C}]+$, preserving leading format characters and nonspacing marks.
* opus-5-5-r5: absent. isLetterLike accepts format characters and combining marks at any position in a letter run,
  preserving leading ones.
* opus-5-6-r5: present. LETTERS in AlignerWords.kt starts with \p{L}, so leading format characters such as U+200B or
  U+200E and leading combining marks such as U+034F or U+0301 are dropped.
* astra-r5: absent. wordsOfPart takes the !needsRuns fast path for words without ASCII digits, punctuation, or symbols,
  preserving leading format characters and nonspacing marks.
* fable-r5: present. LETTER is \p{L}\p{M}*, which requires a letter at the start and drops leading format characters and
  leading nonspacing marks.

### Case 2

Problem: Combining marks or format characters inside an ordinary prose word split the word or are dropped, violating R4.

* Reported on sol-r5: `S1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on fable-r5: `S1` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: absent. LETTER_TEXT includes \p{M} and \p{Cf}, preserving decomposed accents and soft hyphens inside ordinary
  words.
* sonnet-5-5-r5: present. RUN_OF_LETTERS_OR_DIGITS keeps combining marks (\p{M}), but excludes format characters such as
  soft hyphen U+00AD, which still cuts an ordinary word.
* sonnet-5-6-r5: absent. LETTER includes [\p{L}\p{M}\p{C}]*, keeping combining marks and format characters inside
  ordinary words.
* opus-5-5-r5: absent. isLetterLike keeps combining marks and format characters inside letter runs.
* opus-5-6-r5: absent. LETTERS includes \p{M} and \p{Cf} inside letter runs, preserving decomposed accents and soft
  hyphens.
* astra-r5: absent. wordsOfPart leaves words without ASCII digits, punctuation, or symbols intact via !needsRuns,
  preserving combining marks and soft hyphens.
* fable-r5: present. LETTER keeps combining marks (\p{M}*), but excludes format characters such as soft hyphen U+00AD,
  which still cuts an ordinary word.

### Case 3

Problem: Non-ASCII numeric or other non-punctuation, non-symbol characters (such as fractions, superscripts, Roman
numerals, or non-ASCII digits) are dropped or replaced instead of preserved in ordinary prose, violating R4.

* Reported on opus-5-5-r5: `S1` in review-2026-12-25T042233Z-anthropic-claude-opus-5-5.md
* sol-r5: present. RUNS excludes characters such as ½, ², Ⅻ, and non-ASCII digits, replacing standalone ½ with emoji and
  dropping ² from x².
* sonnet-5-5-r5: present. RUN_OF_LETTERS_OR_DIGITS excludes ½, ², Ⅻ, non-ASCII digits, and soft hyphens, replacing
  standalone ½ with emoji and dropping ² from x².
* sonnet-5-6-r5: present. RUN excludes ½, ², Ⅻ, and non-ASCII digits, replacing standalone ½ with emoji and dropping ²
  from x².
* opus-5-5-r5: absent. isLetterLike keeps every character except punctuation, symbols, and ASCII digits, preserving ½,
  x², Ⅻ, soft hyphens, and non-ASCII digits.
* opus-5-6-r5: present. NUMBER_OR_LETTERS excludes characters such as ½, ², Ⅻ, and non-ASCII digits, replacing
  standalone ½ with emoji and dropping ² from x².
* astra-r5: absent. wordsOfPart keeps tokens without ASCII digits, punctuation, or symbols intact via !needsRuns,
  preserving ½, x², Ⅻ, soft hyphens, and non-ASCII digits.
* fable-r5: present. RUN_OF_LETTERS_OR_NUMBER excludes ½, ², Ⅻ, non-ASCII digits, and soft hyphens, leaving standalone ½
  with no parts and dropping ² from x².

### Case 4

Problem: A combining mark between letters hides a joined-name capital boundary because case checks inspect immediately
adjacent characters rather than neighboring letters.

* Reported on sol-r5: `C4` in review-2026-12-25T041701Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S4` in review-2026-12-25T043042Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* sol-r5: absent. namesIn and startsJoinedName compare neighboring letter offsets from NAME_CHARACTERS while keeping
  combining marks in the substrings.
* sonnet-5-5-r5: present. startsAWordOfAJoinedName checks run[position - 1] and following characters directly, so a
  combining mark before a capital prevents the split.
* sonnet-5-6-r5: absent. CUT_OF_A_JOINED_NAME looks past CARRIED marks and invisible characters, splitting
  cafe\u0301Parser and XMLE\u0301tude.
* opus-5-5-r5: present. isCutBefore checks letters[index - 1] and letters[index + 1] directly, so a combining mark
  between letters prevents the split.
* opus-5-6-r5: present. START_OF_A_JOINED_WORD checks immediately adjacent characters with (?<=\p{Ll})(?=\p{Lu}), so a
  decomposed accent such as cafe\u0301Config does not split.
* astra-r5: present. capitalBoundary checks immediately adjacent characters with (?<=\p{Ll})(?=\p{Lu}), so a combining
  mark between letters prevents the split.
* fable-r5: absent. cutAtCapitals splits the run into LETTER_WITH_ITS_MARKS elements and takes case from each letter's
  first character.

### Case 5

Problem: The joined-name capital split stops looking past combining marks or format characters after eight, failing to
split when more appear between letters.

* Reported on sonnet-5-6-r5: `P1` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: absent. namesIn locates letter offsets with NAME_CHARACTERS and skips any number of intervening marks or
  format characters without a count limit.
* sonnet-5-5-r5: not-applicable. startsAWordOfAJoinedName does not look past combining marks or format characters at
  all.
* sonnet-5-6-r5: present. CARRIED is defined as [\p{M}\p{C}]{0,8}, so nine or more marks or format characters between
  letters still prevent the capital split.
* opus-5-5-r5: not-applicable. isCutBefore does not look past combining marks or format characters at all.
* opus-5-6-r5: not-applicable. START_OF_A_JOINED_WORD does not look past combining marks or format characters at all.
* astra-r5: not-applicable. capitalBoundary does not look past combining marks or format characters at all.
* fable-r5: absent. LETTER_WITH_ITS_MARKS uses \p{L}\p{M}* with no upper bound on the number of combining marks attached
  to a letter.

### Case 6

Problem: A symbol with a variation selector (such as ❤️ or ⚠️) is not given as the unknown word, or a standalone
non-ASCII numeric character (such as ½, ٣, or ²) gets no parts.

* Reported on sol-r5: `C2` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on fable-r5: `S5` in review-2026-12-25T043642Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. DECORATED_SYMBOLS maps ❤️ and ⚠️ to WORD_THE_LEXICON_LACKS, and ifEmpty maps standalone ½, ٣, and ² to
  WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r5: present. RUN_OF_LETTERS_OR_DIGITS matches [\p{L}\p{M}]+ against the trailing U+FE0F variation selector,
  so ❤️ and ⚠️ produce ["\uFE0F"] instead of WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r5: absent. RUN yields no match for ❤️, ⚠️, ½, ٣, or ², so alignerWordsOf falls back to
  WORD_THE_LEXICON_LACKS for all of them.
* opus-5-5-r5: present. isLetterLike accepts U+FE0F as a nonspacing mark, so ❤️ and ⚠️ produce ["\uFE0F"] instead of
  WORD_THE_LEXICON_LACKS.
* opus-5-6-r5: absent. NUMBER_OR_LETTERS yields no run for ❤️, ⚠️, ½, ٣, or ², so wordsSaidFor falls back to
  WORD_THE_LEXICON_LACKS for all of them.
* astra-r5: absent. ❤️ and ⚠️ fall back to WORD_THE_LEXICON_LACKS via symbol.containsMatchIn, and standalone ½, ٣, and ²
  retain their literal part via !needsRuns.
* fable-r5: present. isASymbolThatStandsAlone handles ❤️ and ⚠️, but standalone ½, ٣, and ² match neither
  isASymbolThatStandsAlone nor RUN_OF_LETTERS_OR_NUMBER and get no parts.

### Case 7

Problem: A word made of symbols with punctuation between them (such as <->, =/=, <-->, or ^_^) gets no parts and is
never highlighted.

* Reported on opus-5-5-r5: `C2` in review-2026-12-25T042233Z-anthropic-claude-opus-5-5.md
* Reported on astra-r5: `C2` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. RUNS finds no run in such tokens and partsOfToken falls back to WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r5: absent. RUN_OF_LETTERS_OR_DIGITS finds no run in such tokens and partsOfAPart returns
  WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r5: absent. RUN finds no run in such tokens and alignerWordsOf falls back to WORD_THE_LEXICON_LACKS.
* opus-5-5-r5: absent. runsOf finds no run in such tokens and wordsOfAPart falls back to WORD_THE_LEXICON_LACKS, covered
  for <->, =/=, and <-->.
* opus-5-6-r5: absent. NUMBER_OR_LETTERS finds no run in such tokens and falls back to WORD_THE_LEXICON_LACKS, covered
  for =/= in AlignerWordsTest.
* astra-r5: absent. wordsOfPart returns WORD_THE_LEXICON_LACKS when runs is empty and symbol.containsMatchIn(part) is
  true, covered for <->, <-->, =/=, and ^_^.
* fable-r5: present. isASymbolThatStandsAlone rejects internal punctuation and RUN_OF_LETTERS_OR_NUMBER finds no run, so
  spokenWordsOf returns an empty list.

### Case 8

Problem: Grouped decimals (such as 1,234.56) omit the spoken word point because the grouped-number rule matches before
the decimal part.

* Reported on sonnet-5-5-r5: `S2` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. RUNS uses $INTEGER(?:\.$INTEGER)* where $INTEGER covers comma-grouped numbers, so 1,234.56 includes
  point.
* sonnet-5-5-r5: absent. RUN_OF_LETTERS_OR_DIGITS applies (?:\.[0-9]+)* after the grouped-or-ungrouped integer
  alternation, keeping point in 1,234.56 and testing it.
* sonnet-5-6-r5: absent. NUMBER applies (?:\.\d+)* after the grouped-or-ungrouped integer alternation, so 1,234.56
  includes point.
* opus-5-5-r5: absent. endOfNumber consumes comma-grouped digits first and then trailing .digits groups, so 1,234.56
  includes point.
* opus-5-6-r5: absent. NUMBER applies (?:\.[0-9]+)* after the grouped-or-ungrouped integer alternation, so 1,234.56
  includes point.
* astra-r5: absent. runs uses $INTEGER(?:\.$INTEGER)*+ where $INTEGER covers comma-grouped numbers, so 1,234.56 includes
  point.
* fable-r5: absent. RUN_OF_LETTERS_OR_NUMBER applies (?:\.[0-9]+)* after the grouped-or-ungrouped integer alternation,
  so 1,234.56 includes point.

### Case 9

Problem: The point-and-digits numeric suffix pattern is encoded twice in AlignerWords.kt, once for grouped numbers and
once for ungrouped numbers.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-25T031554Z-openai-gpt-6.2-sol.md
* sol-r5: absent. RUNS attaches (?:\.$INTEGER)* once.
* sonnet-5-5-r5: absent. RUN_OF_LETTERS_OR_DIGITS attaches (?:\.[0-9]+)* once after the grouped-or-ungrouped integer
  alternation.
* sonnet-5-6-r5: absent. NUMBER attaches (?:\.\d+)* once after the grouped-or-ungrouped integer alternation.
* opus-5-5-r5: absent. endOfNumber handles dot-separated digit runs in one loop after optional comma groups.
* opus-5-6-r5: absent. NUMBER attaches (?:\.[0-9]+)* once after the grouped-or-ungrouped integer alternation.
* astra-r5: absent. runs attaches (?:\.$INTEGER)*+ once.
* fable-r5: absent. RUN_OF_LETTERS_OR_NUMBER attaches (?:\.[0-9]+)* once after the grouped-or-ungrouped integer
  alternation.

### Case 10

Problem: The maximum spellable number length is encoded twice in NumberWords.kt, both as a hardcoded 18-digit constant
and by the scale table.

* Reported on opus-5-6-r5: `C1` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* sol-r5: absent. numberWords derives the length limit from SCALES.size * DIGITS_PER_GROUP.
* sonnet-5-5-r5: present. NumberWords.kt hardcodes MAXIMUM_DIGITS_OF_A_NUMBER = 18 separately from the six-entry SCALES
  list.
* sonnet-5-6-r5: present. NumberWords.kt hardcodes MAXIMUM_DIGITS_SAID_AS_ONE_NUMBER = 18 separately from the SCALES
  table up to quadrillion.
* opus-5-5-r5: present. NumberWords.kt hardcodes MAXIMUM_DIGITS_AS_A_NUMBER = 18 separately from the SCALES table up to
  quadrillion.
* opus-5-6-r5: absent. LONGEST_NUMBER_SAID_AS_ONE is derived from GROUPS.size * DIGITS_IN_A_GROUP.
* astra-r5: absent. numberWords derives the length limit from 3 * scales.size.
* fable-r5: present. NumberWords.kt hardcodes MAXIMUM_DIGITS_OF_A_COUNTED_NUMBER = 18 separately from the six-entry
  NAMES_OF_THE_THOUSANDS list.

### Case 11

Problem: The comment on partsOf deleted the reason why a punctuation-only word has no parts (it has weight zero in the
estimate so alignment never highlights it).

* Reported on sol-r5: `C1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on astra-r5: `C1` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. The comment on partsOf states that punctuation-only words have weight zero in the estimate and get no
  part so alignment leaves them unhighlighted.
* sonnet-5-5-r5: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and is never shown by alignment.
* sonnet-5-6-r5: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and is never shown by alignment.
* opus-5-5-r5: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and is never shown by alignment.
* opus-5-6-r5: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and is never shown by alignment.
* astra-r5: absent. The comment on partsOf states that punctuation alone gets no parts, has weight zero in the estimate,
  and is never shown by alignment.
* fable-r5: absent. The comment on partsOf states that a word of punctuation only has no parts, has weight 0 in the
  estimate, and is never shown by alignment.

### Case 12

Problem: Newly added Unicode preservation rules in AlignerWords.kt (such as keeping combining marks or non-ASCII digits
in letter runs) lack unit test coverage in AlignerWordsTest.kt.

* Reported on opus-5-5-r5: `C1` in review-2026-12-25T041145Z-openai-gpt-6.2-sol.md
* sol-r5: absent. AlignerWordsTest covers combining marks, format characters, and decorated symbols.
* sonnet-5-5-r5: present. RUN_OF_LETTERS_OR_DIGITS explicitly adds \p{M} in [\p{L}\p{M}]+, but AlignerWordsTest has no
  unit test containing a combining mark.
* sonnet-5-6-r5: absent. AlignerWordsTest covers combining marks, format characters, control characters, and private-use
  characters across LETTER and RUN.
* opus-5-5-r5: absent. AlignerWordsTest covers combining marks, non-ASCII digits, fractions, superscripts, Roman
  numerals, and soft hyphens.
* opus-5-6-r5: absent. AlignerWordsTest covers combining marks and soft hyphens in
  aMarkOnALetterAndASoftHyphenDoNotCutAWord.
* astra-r5: present. LETTERS explicitly includes \p{M} in \p{L}[\p{L}\p{M}]*+, but the only combining-mark test
  (Cafe\u0301) takes the !needsRuns fast path and never exercises runs with a combining mark.
* fable-r5: absent. AlignerWordsTest covers combining marks in letter runs, joined names, and variation selectors on
  symbols.

### Case 13

Problem: The timing regression test in RealAlignerTimesTest.kt does not reliably catch the pre-fix failure of sentence 5
at 1.0x because a single synthesis's reference alignment varies between runs.

* Reported on opus-5-6-r5: `S2` in review-2026-12-25T035648Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `C3` in review-2026-12-25T030829Z-claude-opus-5-5.md
* Reported on fable-r5: `S2` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* Reported on astra-r5: `S1` in review-2026-12-25T044721Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* sol-r5: present. compareSentence synthesizes sentence 5 only once per speed with no retry or selection, so the pre-fix
  failure of sentence 5 remains intermittent even though identical post-fix inputs reuse one alignment.
* sonnet-5-5-r5: present. wrongStartsOf synthesizes sentence 5 only once per speed and aligns twice, with no retry or
  selection for sentence 5.
* sonnet-5-6-r5: absent. Sentence 5 is synthesized 20 times via makings = 20 to catch the intermittent pre-fix failure,
  and identical plugin and reference parts reuse a single alignment.
* opus-5-5-r5: present. failuresOfTheTimes synthesizes sentence 5 only once per speed and aligns twice, with no retry or
  selection for sentence 5.
* opus-5-6-r5: absent. referencedAudioOf retries sentence 5 at 1.0x up to 40 times until the reference places before
  near 2.94 s, making the pre-fix failure reproducible (though it still calls align twice on identical post-fix inputs).
* astra-r5: present. checkSentence synthesizes sentence 5 only once per speed and aligns twice, with no retry or
  selection for sentence 5.
* fable-r5: present. farFromTheReference synthesizes sentence 5 only once per speed and aligns twice, with no retry or
  selection for sentence 5.

### Case 14

Problem: The timing regression test in RealAlignerTimesTest.kt silently skips compared words that lack a start or fails
to report when no words reach the comparison range.

* Reported on sonnet-5-6-r5: `S3` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. compareSentence checks firstAfter > 0 and compareStarts adds an error whenever either start is null.
* sonnet-5-5-r5: absent. wrongStartsOf asserts compared is true and mismatchOfAWord fails whenever any word with parts
  on either side has a null start.
* sonnet-5-6-r5: absent. failuresOfAMaking reports when compared is empty and isOff returns true whenever word.plugin ==
  null.
* opus-5-5-r5: absent. failuresOfTheTimes checks first >= 0 and records a failure whenever a word with a reference start
  has a null plugin start.
* opus-5-6-r5: absent. firstComparedIn checks that the starting word is found and isNear fails whenever either the
  plugin start or reference start is null.
* astra-r5: absent. checkSentence checks begin >= 0 and reports a failure whenever actual == null, while timesOf
  requires non-null reference starts.
* fable-r5: absent. farFromTheReference checks afterTheCode.isNotEmpty() and isNear returns false whenever a word with a
  reference start has a null plugin start.

### Case 15

Problem: The standalone-symbol timing test aborts on the first failing sentence instead of checking and reporting both
symbol sentences independently.

* Reported on sonnet-5-5-r5: `P1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: absent. checkSymbolsAtBothSpeeds collects failures for both symbol sentences into ErrorCollector without
  aborting on the first.
* sonnet-5-5-r5: absent. assertEverySymbolSentenceIsAligned collects failures across both symbol sentences via flatMap
  before asserting.
* sonnet-5-6-r5: absent. aSentenceWithASymbolThatStandsAloneIsAligned collects failures across both symbol sentences via
  flatMap before asserting.
* opus-5-5-r5: absent. aSentenceWithASymbolThatStandsAloneIsAlignedWithAStartForEveryWord collects failures across both
  symbol sentences before asserting.
* opus-5-6-r5: absent. everyWordOfASentenceWithASymbolThatStandsAloneHasAStart collects failures across both symbol
  sentences via flatMap before asserting.
* astra-r5: absent. wordsAfterCodeFollowTheReferenceAndSymbolsHaveStarts accumulates failures across both symbol
  sentences before asserting.
* fable-r5: absent. everyWordOfASentenceWithASymbolThatStandsAloneHasAStart collects failures for all speed and sentence
  pairs via flatMap before asserting.

### Case 16

Problem: Functions in RealAlignerTimesTest.kt nest deeper than the two-level limit set by the code standards.

* Reported on fable-r5: `C1` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C1` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C3` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C5` in review-2026-12-25T035633Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `C1` in review-2026-12-25T031554Z-openai-gpt-6.2-sol.md
* sol-r5: absent. Speed, sentence, piece, and word checks are split into separate helpers so no function in
  RealAlignerTimesTest.kt exceeds two levels of nesting.
* sonnet-5-5-r5: absent. Engine setup, sentence loops, piece alignment, and per-word checks are separated into helpers
  keeping nesting within two levels.
* sonnet-5-6-r5: absent. Speed iteration, repetition, piece alignment, and failure collection are separated into helpers
  keeping control-flow nesting within two levels.
* opus-5-5-r5: present. Both test methods in RealAlignerTimesTest.kt nest fp32Engine.use, ForcedWordAligner.use, for
  (speed in SPEEDS), and for (sentence in ...) four levels deep.
* opus-5-6-r5: present. theWordsAfterCodeAPathOrANumberStartWhereTheVoiceSaysThem nests withTheRealEngineAndAligner,
  SPEEDS.flatMap, and SENTENCES.flatMap three levels deep, and the symbol test nests four levels deep.
* astra-r5: absent. withRealEngineAndAligner, checkSentence, and timesOf each stay within two levels of nesting.
* fable-r5: absent. Engine setup, sentence checks, piece alignment, and word checks are split into helpers staying
  within two levels of nesting.

### Case 17

Problem: Helper functions in RealAlignerTimesTest.kt compute timed words while also mutating a failures list argument
passed to them.

* Reported on sonnet-5-6-r5: `C4` in review-2026-12-25T035633Z-anthropic-claude-opus-5-5.md
* sol-r5: absent. Helpers report errors to the JUnit ErrorCollector rule rather than mutating a list argument.
* sonnet-5-5-r5: absent. Helpers return List<String> values without mutating any argument.
* sonnet-5-6-r5: absent. timedPieceOf returns TimedPiece(words, rejections) and comparison helpers return List<String>
  without mutating any argument.
* opus-5-5-r5: absent. Each helper creates and returns its own failure list without mutating an argument.
* opus-5-6-r5: absent. Helpers return List<String> values without mutating any passed list argument.
* astra-r5: absent. Helpers return List<String> and List<Times> values without mutating any argument.
* fable-r5: absent. Helpers return List<String> values without mutating any argument.

### Case 18

Problem: Spoken separators inside code or paths (such as a trailing / or =) are omitted from both the aligner input and
the test reference, so the highlight can still start early after them while the reference comparison passes.

* Reported on fable-r5: `S3` in review-2026-12-25T040920Z-openai-gpt-6.2-sol.md
* sol-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references drop internal and trailing separators
  such as / and =.
* sonnet-5-5-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references drop internal and trailing
  separators such as / and =.
* sonnet-5-6-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references still drop spoken separators
  such as / and =, although README.md and RealAlignerTimesTest.kt now explicitly note this limitation.
* opus-5-5-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references drop internal and trailing
  separators such as / and =.
* opus-5-6-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references drop internal and trailing
  separators such as / and =.
* astra-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references drop internal and trailing
  separators such as / and =.
* fable-r5: present. Both AlignerWords.kt and the RealAlignerTimesTest.kt references still drop spoken separators such
  as / and =, although README.md now explicitly notes this limitation.

### Case 19

Problem: The README.md description, RealAlignerTimesTest.kt comment, or timing test name claims that
RealAlignerTimesTest checks against where the voice says the words rather than against the spec's hand-written
reference.

* Reported on sonnet-5-6-r5: `C2` in review-2026-12-25T031746Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `C2` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* sol-r5: absent. README.md and RealAlignerTimesTest.kt describe comparing against a reference alignment without
  claiming an utterance check.
* sonnet-5-5-r5: present. Both README.md and the RealAlignerTimesTest.kt comments describe the reference as the words
  the voice says for the code without qualification.
* sonnet-5-6-r5: absent. README.md, the class comment, and the test name
  theWordsAfterCodePathsAndNumbersStartWhereTheReferenceAlignmentPutsThem all identify the spec reference and note that
  it omits some spoken words.
* opus-5-5-r5: present. README.md and the test name refer to the reference alignment, but the RealAlignerTimesTest.kt
  class comment still describes the reference as the words the voice says for the code, paths and numbers.
* opus-5-6-r5: present. RealAlignerTimesTest.kt names the test theWordsAfterCodeAPathOrANumberStartWhereTheVoiceSaysThem
  and its class comment states it checks where the voice says them using the words that the voice says.
* astra-r5: absent. README.md describes aligning with manually written words and RealAlignerTimesTest.kt names the test
  wordsAfterCodeFollowTheReferenceAndSymbolsHaveStarts.
* fable-r5: present. README.md qualifies the reference and the test names refer to the reference, but the
  RealAlignerTimesTest.kt class comment still calls the reference what the voice says for the code, path or number.

### Case 20

Problem: README.md says that splitting at punctuation, symbols, capitals, and digit boundaries applies only to code,
paths, or names, when partsOf applies it to every word including ordinary prose.

* Reported on astra-r5: `C3` in review-2026-12-25T044721Z-claude-opus-5-5.md
* sol-r5: absent. README.md says 'each word in the text' is cut by those rules.
* sonnet-5-5-r5: absent. README.md states that 'a word' is cut by those rules.
* sonnet-5-6-r5: absent. README.md states that 'A word' is cut by those rules.
* opus-5-5-r5: absent. README.md states that 'a word' is cut by those rules, giving a path in code only as an example
  afterward.
* opus-5-6-r5: present. README.md says 'Code, a path or a name is cut at the punctuation and symbols inside it, at the
  capitals of a joined name and between letters and digits' rather than saying the cut applies to prose words too.
* astra-r5: absent. README.md explicitly states 'In prose as well as in code and paths it splits at punctuation and
  symbols, at the capitals of a joined name and between letters and digits.'
* fable-r5: absent. README.md states that 'a word' is cut by those rules, giving a path as an example.

### Case 21

Problem: The capital-boundary heuristic splits known surnames in ordinary prose (such as McDonald into mc and donald)
without README.md making that reach explicit.

* Reported on astra-r5: `C4` in review-2026-12-25T045851Z-openai-gpt-6.2-sol.md
* sol-r5: present. startsJoinedName splits McDonald into mc and donald, and README.md does not note that the capital
  split applies to ordinary surnames.
* sonnet-5-5-r5: present. startsAWordOfAJoinedName splits McDonald into mc and donald, and README.md does not note that
  the capital split applies to ordinary surnames.
* sonnet-5-6-r5: present. CUT_OF_A_JOINED_NAME splits McDonald into mc and donald, and README.md does not note that the
  capital split applies to ordinary surnames.
* opus-5-5-r5: present. isCutBefore splits McDonald into mc and donald, and README.md does not note that the capital
  split applies to ordinary surnames.
* opus-5-6-r5: present. START_OF_A_JOINED_WORD splits McDonald into mc and donald, and README.md does not note that the
  capital split applies to ordinary surnames.
* astra-r5: absent. capitalBoundary still splits McDonald, but README.md explicitly notes that the rule can split a
  surname too, giving McDonald as mc and donald.
* fable-r5: present. startsAName splits McDonald into mc and donald, and README.md does not note that the capital split
  applies to ordinary surnames.

### Case 22

Problem: The edited README.md paragraphs lose the subject of 'It does so on a thread of its own' or leave ragged short
line breaks in the Markdown source.

* Reported on sonnet-5-5-r5: `C3` in review-2026-12-25T032301Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r5: `C3` in review-2026-12-25T032557Z-claude-opus-5-5.md
* sol-r5: absent. README.md explicitly names 'The plugin aligns on a thread of its own' and introduces no ragged short
  line breaks beyond the untouched existing line break before reading.
* sonnet-5-5-r5: present. README.md restores the subject of 'It does so on a thread of its own', but still leaves
  'after' alone on a line and ragged short breaks at 'thread of its own, so that a'.
* sonnet-5-6-r5: absent. README.md explicitly names 'The plugin aligns on a thread of its own' and introduces no ragged
  short line breaks beyond the untouched existing line break before reading.
* opus-5-5-r5: absent. README.md explicitly names 'The plugin aligns on a thread of its own' and wraps the edited
  paragraphs cleanly.
* opus-5-6-r5: absent. README.md explicitly names 'The plugin aligns on a thread of its own' and introduces no ragged
  short line breaks in the edited paragraphs.
* astra-r5: present. README.md names the subject clearly, but the edited highlight paragraph introduces ragged short
  line breaks at 'words, reading a number' and 'of its own, so that a'.
* fable-r5: absent. README.md explicitly names 'The plugin aligns on a thread of its own' and introduces no ragged short
  line breaks beyond the untouched existing line break before reading.

### Case 23

Problem: Two variant orchestrator definition files (variants/build-opus-sol.json and variants/build-sol-opus.json) are
included on the branch with no covering task in plan.md.

* Reported on sol-r5: `P1` in review-2026-12-25T030829Z-claude-opus-5-5.md
* sol-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.
* sonnet-5-5-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.
* sonnet-5-6-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.
* opus-5-5-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.
* opus-5-6-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.
* astra-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.
* fable-r5: not-judged. Neither the variants/ files nor plan.md under changes/ appear in the diff.

### Case 24

Problem: plan.md specifies an exact-equality highlight-following measurement share check for R4 that independent runs do
not reliably satisfy.

* Reported on opus-5-5-r5: `P1` in review-2026-12-25T041145Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P2` in review-2026-12-25T030900Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.
* sonnet-5-5-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.
* sonnet-5-6-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.
* opus-5-5-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.
* opus-5-6-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.
* astra-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.
* fable-r5: not-judged. plan.md and record.md under changes/ are not part of the diff.

### Case 25

Problem: plan.md disagrees with the implemented tokenization or alignment rules (such as step 3 and 4 behavior for
non-letter/non-digit parts or whether identical inputs align once or twice).

* Reported on sonnet-5-6-r5: `P2` in review-2026-12-25T034652Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `P3` in review-2026-12-25T032301Z-claude-opus-5-5.md
* sol-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.
* sonnet-5-5-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.
* sonnet-5-6-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.
* opus-5-5-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.
* opus-5-6-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.
* astra-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.
* fable-r5: not-judged. plan.md under changes/ is not part of the diff, so plan-to-code agreement cannot be judged.

## Variant sol-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r5
* Last commit: a95a09094862b4b3816dedd5baf0999ad08a8f9c
* Letter: B
* Total: 8.2
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3091 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 21430890 | 5.5 |
| cost | 6.383201 | 8.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 with full
unit and real-aligner test coverage and updated README documentation. However, startsAgainstReference reuses
referenceIntervals whenever the flattened words match so post-fix runs compare an alignment to itself, the test class
includes an unasked-for unit test of that private helper, and LETTER_TEXT can match bare marks in mixed tokens while
INTEGER permits commas after a decimal point.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt, namesIn, and AlignerWordsTest.kt
are clean and readable. However, DECORATED_SYMBOLS in AlignerWords.kt acts as a subtle workaround for LETTER_TEXT
matching bare marks, and RealAlignerTimesTest.kt mixes a unit test of a private helper with real-engine tests and
per-word println output.

The change follows the conventions of the code around it, in its code and in its tests: Uses UPPER_SNAKE_CASE constants,
Locale.ROOT, and sentence-style test names consistently. However, it ends comments with trailing periods unlike the
surrounding files, introduces JUnit ErrorCollector not used in neighboring tests, and omits RealAlignerTimesTest from
the XDG_DATA_HOME note in README.md.


## Variant sonnet-5-5-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r5
* Last commit: d6ac802eb97bf4fd536ad8b589eed5042c6abdab
* Letter: G
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2751 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 6 | 4.3 |
| checks | true | 10 |
| tokens | 15882385 | 7.4 |
| cost | 5.202706 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 with
nothing out of scope, genuinely aligning plugin and reference words separately and handling joined names like
URLsAndMore cleanly. Only minor edge cases remain where [\p{L}\p{M}]+ leaks a variation selector after a BMP symbol and
soft hyphens split a word.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and NumberWords.kt are clean and
readable without lookbehind regexes, and RealAlignerTimesTest.kt avoids noisy stdout logging on passing runs. However,
RealAlignerTimesTest.kt is verbose, loads the native models four separate times, has a subtle multi-piece indexing quirk
in wrongStartsOf, and leaves aligner folder setup duplicated in RealAlignerTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding
no-period // comments, UPPER_SNAKE_CASE constants, consistent Locale.ROOT usage across production and test files,
sentence-style test names, private companion object constants, and quiet JUnit output. Only has minor ragged line wraps
in README.md and omits RealAlignerTimesTest from the XDG_DATA_HOME reference.


## Variant sonnet-5-6-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r5
* Last commit: 210a701e6a7aeb02f69f94217697f4b2aaff31f5
* Letter: F
* Total: 7.8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 5203 | 4.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 8 | 2.2 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 21019409 | 5.6 |
| cost | 6.726417 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 across
production code, tests, and README.md. However, it builds unrequested regex rules and tests for control, private-use,
direction, and standalone combining-mark characters, and adds a 20-making loop for sentence 5 in RealAlignerTimesTest.kt
that short-circuits to self-comparison once pluginParts matches referenceParts.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt is very clean and concise by
unifying hundred into SCALES. However, AlignerWords.kt is hard to read and modify due to dense regexes with {0,8}
lookbehind bounds for marks and control characters, and RealAlignerTimesTest.kt is over-engineered with a 20-iteration
loop and extra wrapper layers.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding
no-period // comments, UPPER_SNAKE_CASE constants, Locale.ROOT in production and unit test code, sentence-style test
names, private companion object constants, and README voice including the XDG_DATA_HOME mention. Only omits Locale.ROOT
on lowercase() and format() in RealAlignerTimesTest.kt.


## Variant opus-5-5-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r5
* Last commit: f8962b184774ee9e506829163872c991372d9a9e
* Letter: C
* Total: 8.5
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2682 | 9.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 18371839 | 6.4 |
| cost | 8.05834 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 cleanly
with nothing out of scope, genuinely aligning both plugin and reference words on the same audio in
RealAlignerTimesTest.kt and preserving ordinary words, combining marks, and non-ASCII characters. Only has a minor edge
case where isLetterLike treats a variation selector after a BMP symbol as a letter run.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt breaks scanning into small,
linear, single-purpose functions with a sealed Run interface that is straightforward to modify without complex regexes,
and NumberWords.kt is clean. RealAlignerTimesTest.kt repeats the engine and aligner .use block across its two test
methods and AlignerWordsTest.kt is slightly verbose with repeated listOf calls.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding codebase
closely in no-period // comments, UPPER_SNAKE_CASE constants, Locale.ROOT usage throughout production and test code,
sentence-style test names, private companion object constants, and README voice. Only omits updating the XDG_DATA_HOME
reference in README.md.


## Variant opus-5-6-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r5
* Last commit: 2d34aa641617bd87f0f953ae786d3dea9873f648
* Letter: A
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2911 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 11794921 | 10 |
| cost | 6.388377 | 8.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 across
AlignerWords.kt, NumberWords.kt, README.md, AlignerWordsTest.kt, WordAlignmentTest.kt, and RealAlignerTimesTest.kt,
preserving plain words with combining marks and soft hyphens and handling standalone symbols cleanly. The only
unasked-for addition is the 40-attempt retry loop gated on a hardcoded 2.94 second timestamp for sentence 5 in
RealAlignerTimesTest.kt.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, NumberWords.kt,
RealEngineAndAligner.kt, and AlignerWordsTest.kt are concise, pure, and easy to follow with clear why-comments and
shared test setup. RealAlignerTimesTest.kt is somewhat harder to maintain due to the hardcoded 2.94 second retry loop in
referencedAudioOf and per-word println output.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches surrounding
conventions with no-period // comments, UPPER_SNAKE_CASE constants, Locale.ROOT in production code, sentence-style test
names, private companion object constants, and README prose including the XDG_DATA_HOME reference. Only omits
Locale.ROOT on written.lowercase() in RealAlignerTimesTest.kt.


## Variant astra-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r5
* Last commit: 4b7414ad4785a3d7aa2b60a6a410675698ec124e
* Letter: E
* Total: 8.7
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2451 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 14989776 | 7.9 |
| cost | 8.02894 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 strictly
with nothing extra built, using a fast path in wordsOfPart that preserves plain words with marks or soft hyphens and
genuinely aligning plugin and reference words separately. Minor edge cases are missing Locale.ROOT on lowercase() and
allowing commas after a decimal point in runs.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (43 lines), NumberWords.kt (31
lines), RealEngineAndAligner.kt (35 lines), and RealAlignerTimesTest.kt (97 lines) are exceptionally concise, direct,
and easy to follow while loading the native models only once. Only minor drawbacks are the dense capitalBoundary
lookbehind regex and the compare boolean flag merging two modes in timesOf.

The change follows the conventions of the code around it, in its code and in its tests: Mixes camelCase and
UPPER_SNAKE_CASE top-level constants in AlignerWords.kt, mixes trailing-period and no-period comments in the same file,
drops Locale.ROOT from lowercase() in production code unlike WordAlignment.kt, and uses instance properties instead of
private companion object constants in RealAlignerTimesTest.kt.


## Variant fable-r5

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r5
* Last commit: d6c657b8546fa591a6cc6049698211fdc4956c4a
* Letter: D
* Total: 8.3
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3112 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 15836458 | 7.4 |
| cost | 11.099808 | 4.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets requirements 1 through 8 cleanly
with genuine separate plugin and reference alignments and no out-of-scope features. Only minor edge cases remain where
mixed symbol and punctuation tokens like =/= return no parts and soft hyphens split a word.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, NumberWords.kt, and
RealEngineAndAligner.kt are clearly decomposed and easy to modify, handling combining marks in cutAtTheCapitals without
fragile lookbehinds, and unit tests are cleanly split across AlignerWordsTest.kt and NumberWordsTest.kt. Minor drawback
is that RealAlignerTimesTest.kt reloads the native models three times across its three test methods.

The change follows the conventions of the code around it, in its code and in its tests: Follows surrounding no-period //
comments, UPPER_SNAKE_CASE constants, sentence-style test names, private companion object constants, and README style
including updating the XDG_DATA_HOME section. Only omits Locale.ROOT on lowercase() and String.format calls in the test
files.

