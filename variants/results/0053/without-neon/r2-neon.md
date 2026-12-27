# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: opus-5-6-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.6 | opus-5-6-r2 |
| 2 | 8.5 | sonnet-5-6-r2 |
| 3 | 8.2 | fable-r2 |
| 4 | 7.9 | opus-5-5-r2, astra-r2 |
| 6 | 7.8 | sol-r2 |
| 7 | 7.2 | sonnet-5-5-r2 |

## Without each criterion

* Without `time`: sonnet-5-6-r2, opus-5-6-r2 (differs from the recommended)
* Without `review-rounds`: opus-5-6-r2
* Without `open-findings`: opus-5-6-r2
* Without `checks`: opus-5-6-r2
* Without `tokens`: sonnet-5-6-r2 (differs from the recommended)
* Without `cost`: opus-5-6-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r2 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r2
  (differs from the recommended)

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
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
| 1 | yes | sonnet-5-5-r2, sol-r2, astra-r2 | - |
| 2 | yes | sonnet-5-5-r2, sol-r2, opus-5-5-r2, fable-r2, sonnet-5-6-r2 | astra-r2 |
| 3 | yes | sonnet-5-5-r2, opus-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, astra-r2 |
| 4 | yes | astra-r2 | astra-r2 |
| 5 | yes | sonnet-5-6-r2 | opus-5-6-r2, fable-r2 |
| 6 | yes | sonnet-5-5-r2, sol-r2, opus-5-5-r2, fable-r2, opus-5-6-r2, sonnet-5-6-r2 | - |
| 7 | no | sonnet-5-6-r2 | sonnet-5-6-r2, opus-5-6-r2, fable-r2 |
| 8 | no | sol-r2, astra-r2 | - |
| 9 | no | fable-r2 | sol-r2 |
| 10 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 11 | yes | opus-5-5-r2 | sol-r2, astra-r2 |
| 12 | no | sonnet-5-5-r2 | - |
| 13 | yes | sonnet-5-5-r2, opus-5-5-r2, sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 14 | yes | sonnet-5-5-r2, opus-5-5-r2, fable-r2 | sonnet-5-5-r2 |
| 15 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 16 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, astra-r2, fable-r2 |
| 17 | no | sonnet-5-5-r2 | sonnet-5-5-r2 |
| 18 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 19 | no | sol-r2 | - |
| 20 | no | sonnet-5-5-r2 | fable-r2 |
| 21 | no | astra-r2 | sol-r2, opus-5-6-r2 |
| 22 | no | sonnet-5-6-r2 | sonnet-5-5-r2, astra-r2, fable-r2 |
| 23 | no | sonnet-5-5-r2, opus-5-5-r2, fable-r2, opus-5-6-r2 | - |
| 24 | no | sonnet-5-5-r2 | - |
| 25 | no | sonnet-5-5-r2 | - |
| 26 | no | opus-5-5-r2 | - |
| 27 | no | fable-r2 | - |
| 28 | no | opus-5-6-r2 | - |

### Case 1

Problem: Combining marks in ordinary prose words are dropped or split the word instead of staying attached to their
letters for the aligner.

* Reported on sonnet-5-5-r2: `S1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `C1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* Reported on astra-r2: `S2` in review-2026-12-24T162832Z-openai-gpt-6.2-sol.md
* sol-r2: absent. LETTER_RUN in AlignerWords.kt includes \p{M}, keeping combining marks attached to their letters.
* sonnet-5-5-r2: absent. LETTERS in AlignerWords.kt includes \p{M} after each letter, keeping combining marks inside
  plain words.
* sonnet-5-6-r2: absent. WITH_A_LETTER in AlignerWords.kt includes \p{M}, keeping combining marks inside letter runs.
* opus-5-5-r2: absent. isOfALetter in AlignerWords.kt includes MARK_TYPES, so combining marks stay inside letter runs.
* opus-5-6-r2: absent. WRITTEN_AFTER_A_LETTER in AlignerWords.kt includes \p{M}, so combining marks stay attached to
  their letters.
* astra-r2: absent. LETTER_RUN in AlignerWords.kt is \p{L}[\p{L}\p{M}]*+, keeping combining marks attached to their
  letters.
* fable-r2: absent. OF_A_WORD in AlignerWords.kt is [^\p{P}\p{S}0-9], which retains combining marks inside words.

### Case 2

Problem: An invisible format character inside an ordinary word, such as a soft hyphen, zero-width space or word joiner,
splits the word instead of keeping it whole for the aligner.

* Reported on sonnet-5-5-r2: `S3` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* Reported on sol-r2: `S2` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* sol-r2: absent. LETTER_RUN includes \p{Cf}, so internal format characters stay inside the word.
* sonnet-5-5-r2: absent. LETTERS includes \p{Cf} after a letter, so internal format characters stay inside the word.
* sonnet-5-6-r2: absent. WITH_A_LETTER includes \p{Cf}, keeping internal format characters inside the word.
* opus-5-5-r2: absent. formattingBeforeALetterEnd keeps format characters between letters inside the letter run.
* opus-5-6-r2: absent. WRITTEN_AFTER_A_LETTER includes \p{Cf}, keeping internal format characters attached to the
  preceding letter.
* astra-r2: present. LETTER_RUN is \p{L}[\p{L}\p{M}]*+, which excludes \p{Cf}, so a soft hyphen, zero-width space or
  word joiner splits the word.
* fable-r2: absent. OF_A_WORD is [^\p{P}\p{S}0-9], which includes format characters so they do not split a word.

### Case 3

Problem: A leading invisible format character at the start of an ordinary word is dropped instead of kept in the word
given to the aligner.

* Reported on sonnet-5-5-r2: `S3` in review-2026-12-24T154810Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* sol-r2: present. LETTER_RUN starts with \p{L}, so a leading format character is outside the match and is dropped.
* sonnet-5-5-r2: present. LETTERS requires a run to start with \p{L}, so a format character before the first letter
  falls outside every match and is dropped.
* sonnet-5-6-r2: absent. RUN prefixes the letter run with \p{Cf}*, preserving leading format characters, and
  AlignerWordsTest covers a leading zero-width space.
* opus-5-5-r2: present. runsOf begins a letter run only when isOfALetter is true, which excludes Character.FORMAT, so a
  leading format character is skipped.
* opus-5-6-r2: present. LETTER starts with \p{L}, so a format character before the first letter is outside every match
  and is dropped.
* astra-r2: present. LETTER_RUN starts with \p{L} and excludes \p{Cf}, so a leading format character is dropped.
* fable-r2: absent. OF_A_WORD is [^\p{P}\p{S}0-9], which matches leading format characters and keeps them at the start
  of the run.

### Case 4

Problem: A decomposed combining accent on the final capital before a plural lowercase s splits an uppercase word instead
of keeping it whole.

* Reported on astra-r2: `S2` in review-2026-12-24T163420Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf checks isNameBoundary on base letters only, so a decomposed accent before the plural s stays
  whole.
* sonnet-5-5-r2: absent. textsCutAtCapitals strips combining marks before checking isPluralOfAcronym, so a decomposed
  accent before the plural s stays whole.
* sonnet-5-6-r2: absent. CAPITAL_OF_A_JOINED_NAME uses (?!${WITH_A_LETTER}s$WITH_A_LETTER$), allowing combining marks
  between the final capital and s.
* opus-5-5-r2: absent. isCutBeforeACapital skips marks via letterBefore and letterAfter, so a decomposed accent before
  the plural s stays whole.
* opus-5-6-r2: absent. CAPITAL_OF_A_JOINED_NAME places (?!s$) after $BETWEEN_LETTERS, so combining marks on the final
  capital before s do not trigger a cut.
* astra-r2: present. BEFORE_CAPITAL uses (?!\p{Lu}s$), which does not allow combining marks before s, so a word like
  RE\u0301SUME\u0301s is split.
* fable-r2: absent. CAPITAL_OF_A_JOINED_NAME uses (?!\p{Lu}\p{M}*s\z), allowing combining marks between the final
  capital and s.

### Case 5

Problem: A trailing invisible format character on a plural initialism such as URLs followed by a zero-width space causes
the initialism to be split into two parts.

* Reported on sonnet-5-6-r2: `S2` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf keeps only letters and apostrophes in its base list, so URLs with a trailing zero-width space
  stays one part.
* sonnet-5-5-r2: absent. textsCutAtCapitals strips Character.FORMAT when forming base letters, so URLs with a trailing
  zero-width space stays one part.
* sonnet-5-6-r2: absent. CAPITAL_OF_A_JOINED_NAME allows $WITH_A_LETTER after s in the plural negative lookahead, and
  AlignerWordsTest pins URLs\u200B.
* opus-5-5-r2: absent. lettersAt stops before a trailing format character not followed by a letter, so URLs is not split
  into two parts.
* opus-5-6-r2: present. LETTER retains the trailing format character in the run, while (?!s$) requires s to be the last
  character, splitting URLs\u200B into ur and ls\u200B.
* astra-r2: absent. LETTER_RUN excludes \p{Cf}, so the trailing format character is dropped rather than splitting URLs
  into two parts.
* fable-r2: present. OF_A_WORD retains the trailing format character in the run, while (?!\p{Lu}\p{M}*s\z) requires s to
  be at string end, splitting URLs\u200B into ur and ls\u200B.

### Case 6

Problem: A combining mark on a letter hides a capital boundary in a joined name or acronym-to-word split, or the
combining-mark handling lacks unit tests.

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-24T153717Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `C2` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-24T160204Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `C1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf checks case on base letters only and slices original offsets, with tests for cafe\u0301Parser
  and XMLP\u0301arser.
* sonnet-5-5-r2: absent. textsCutAtCapitals checks case on base letters only, skipping marks on both sides, and
  AlignerWordsTest covers decomposed accents at capital boundaries.
* sonnet-5-6-r2: absent. CAPITAL_OF_A_JOINED_NAME skips marks on both sides of the boundary, with tests for
  Cafe\u0301Client and XMLE\u0301tude.
* opus-5-5-r2: absent. isCutBeforeACapital uses letterBefore and letterAfter to skip marks on both sides, with tests for
  cafe\u0301Config and APIE\u0301tat.
* opus-5-6-r2: absent. CAPITAL_OF_A_JOINED_NAME allows $BETWEEN_LETTERS on both sides of the boundary, with tests for
  cafe\u0301Client and CAFE\u0301E\u0301tat.
* astra-r2: absent. BEFORE_CAPITAL allows \p{M}*+ after both the preceding letter and the following capital, with tests
  for combining accents and cafe\u0301Logs.
* fable-r2: absent. CAPITAL_OF_A_JOINED_NAME allows combining marks on both sides of the boundary, with tests for
  cafe\u0301Config and XMLE\u0301Parser.

### Case 7

Problem: The capital-splitting regex uses a bounded lookbehind on combining marks or format characters, so a letter
carrying more marks than that fixed bound hides the following capital boundary.

* Reported on sonnet-5-6-r2: `P1` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: absent. namesOf filters base letters and apostrophes programmatically with no fixed count limit.
* sonnet-5-5-r2: absent. textsCutAtCapitals filters all marks and format characters into a base-letter index list with
  no fixed count limit.
* sonnet-5-6-r2: present. CAPITAL_OF_A_JOINED_NAME bounds lookbehind marks and format characters to {0,8}, so nine or
  more hide the capital boundary.
* opus-5-5-r2: absent. letterBefore and letterAfter scan past arbitrarily many marks and format characters in a loop
  with no fixed limit.
* opus-5-6-r2: present. BETWEEN_LETTERS bounds marks and format characters to {0,9}, so ten or more hide the capital
  boundary.
* astra-r2: absent. BEFORE_CAPITAL matches \p{M}*+ in the main pattern rather than a lookbehind, so it has no fixed
  count limit.
* fable-r2: present. MARKS_OF_THE_LETTER_BEFORE bounds lookbehind marks to {0,4}, so five or more marks before a capital
  hide the boundary.

### Case 8

Problem: An emoji written with a variation selector (such as a warning sign or heart with U+FE0F) is left out with no
aligner parts rather than given as an unknown word.

* Reported on sol-r2: `S1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* Reported on astra-r2: `S1` in review-2026-12-24T161756Z-claude-opus-5-5.md
* sol-r2: absent. STANDALONE_SYMBOL allows U+FE0E, U+FE0F, U+20E3 and U+200D after a symbol, so symbols with U+FE0F
  yield emoji.
* sonnet-5-5-r2: absent. wordsOfPart falls back to WORD_THE_LEXICON_LACKS when RUNS finds no match, so symbols with
  U+FE0F yield emoji.
* sonnet-5-6-r2: absent. wordsOfAPart falls back to WORD_THE_LEXICON_LACKS when RUN finds no match, so symbols with
  U+FE0F yield emoji.
* opus-5-5-r2: absent. isOfALetter includes MARK_TYPES, so symbols with U+FE0F yield a non-empty unknown part containing
  U+FE0F rather than being left out.
* opus-5-6-r2: absent. alignerWordsOf falls back to WORD_THE_LEXICON_LACKS when RUN finds no match, so symbols with
  U+FE0F yield emoji.
* astra-r2: absent. wordsOfPart returns WORD_THE_LEXICON_LACKS when RUN yields no words and SYMBOL matches part of the
  token, so symbols with U+FE0F yield emoji.
* fable-r2: absent. OF_A_WORD includes nonspacing marks, so symbols with U+FE0F yield a non-empty unknown part
  containing U+FE0F rather than being left out.

### Case 9

Problem: A standalone operator combining symbols and punctuation (such as =/=) is omitted with no aligner parts rather
than given as the unknown word.

* Reported on fable-r2: `S3` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* sol-r2: present. STANDALONE_SYMBOL matches only \p{S} and presentation controls, rejecting the punctuation / in =/=,
  and WORD_RUN finds nothing, so partsOf returns an empty list.
* sonnet-5-5-r2: absent. RUNS finds no letters or digits in =/= and wordsOfPart falls back to WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r2: absent. RUN finds nothing in =/= and wordsOfAPart falls back to WORD_THE_LEXICON_LACKS.
* opus-5-5-r2: absent. runsOf finds no letters or digits in =/= and wordsOfAPart falls back to WORD_THE_LEXICON_LACKS.
* opus-5-6-r2: absent. RUN finds nothing in =/= and alignerWordsOf falls back to WORD_THE_LEXICON_LACKS, with a test
  covering </>.
* astra-r2: absent. RUN finds nothing in =/= and SYMBOL.containsMatchIn matches =, returning WORD_THE_LEXICON_LACKS,
  covered by a test for =/=.
* fable-r2: absent. RUN finds nothing in =/= and wordsSaidFor falls back to WORD_THE_LEXICON_LACKS, covered by a test
  for =/=.

### Case 10

Problem: Standalone keycap emoji sequences (such as #\uFE0F\u20E3 or 1\uFE0F\u20E3) bypass the unknown word, being
dropped or read as a plain digit.

* Reported on sol-r2: `S3` in review-2026-12-24T150959Z-openai-gpt-6.2-sol.md
* sol-r2: absent. isStandaloneKeycap detects [#*0-9]\uFE0F?\u20E3 before trimming or digit expansion and returns
  WORD_THE_LEXICON_LACKS, with tests for #, 1 and * keycaps.
* sonnet-5-5-r2: present. Although #\uFE0F\u20E3 falls back to WORD_THE_LEXICON_LACKS after trimming #, digit keycap
  1\uFE0F\u20E3 matches RUNS on 1 and is returned as one rather than the unknown word.
* sonnet-5-6-r2: present. Although #\uFE0F\u20E3 falls back to WORD_THE_LEXICON_LACKS, digit keycap 1\uFE0F\u20E3
  matches RUN on 1 and is returned as one rather than the unknown word.
* opus-5-5-r2: present. There is no keycap check: #\uFE0F\u20E3 yields the marks alone and 1\uFE0F\u20E3 yields one
  followed by the marks instead of WORD_THE_LEXICON_LACKS.
* opus-5-6-r2: present. Although #\uFE0F\u20E3 falls back to WORD_THE_LEXICON_LACKS, digit keycap 1\uFE0F\u20E3 matches
  RUN on 1 and is returned as one rather than the unknown word.
* astra-r2: present. After trimming #, \uFE0F\u20E3 has no \p{S} character so #\uFE0F\u20E3 returns an empty list, and
  1\uFE0F\u20E3 returns one.
* fable-r2: present. There is no keycap check: #\uFE0F\u20E3 yields the marks alone and 1\uFE0F\u20E3 yields one
  followed by the marks instead of WORD_THE_LEXICON_LACKS.

### Case 11

Problem: A word made only of non-ASCII Unicode number characters (such as \u00BD or \u216B) is left out with no aligner
parts instead of keeping a part for the aligner.

* Reported on opus-5-5-r2: `S3` in review-2026-12-24T160937Z-claude-opus-5-5.md
* sol-r2: present. \u00BD and \u216B are neither \p{S}, \p{L} nor ASCII digits, so STANDALONE_SYMBOL and WORD_RUN both
  miss them and partsOf returns an empty list.
* sonnet-5-5-r2: absent. RUNS finds no match in \u00BD or \u216B and wordsOfPart falls back to WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r2: absent. RUN finds no match in \u00BD or \u216B and wordsOfAPart falls back to WORD_THE_LEXICON_LACKS,
  with a test for \u00BD.
* opus-5-5-r2: absent. runsOf finds no match in \u00BD or \u216B and wordsOfAPart falls back to WORD_THE_LEXICON_LACKS,
  with a test for both.
* opus-5-6-r2: absent. RUN finds no match in \u00BD or \u216B and alignerWordsOf falls back to WORD_THE_LEXICON_LACKS.
* astra-r2: present. \u00BD and \u216B match neither RUN nor SYMBOL, so wordsOfPart returns an empty list.
* fable-r2: absent. OF_A_WORD matches \u00BD and \u216B, keeping them as non-empty parts for the aligner.

### Case 12

Problem: A comma-grouped number with a decimal point (such as 1,234.56) loses the spoken word point.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* sol-r2: absent. WORD_RUN allows dot-separated NUMBER_GROUP terms and wordsOfRun inserts point between them.
* sonnet-5-5-r2: absent. RUNS allows (?:\.[0-9]+)* after a grouped number and wordsOfRun inserts point between
  dot-separated parts, with a test for 1,234.56.
* sonnet-5-6-r2: absent. RUN allows (?:\.\d+)* after a grouped number and wordsOfANumber inserts point, with a test for
  1,234.5.
* opus-5-5-r2: absent. numberAt parses grouped digits before looping over dot-separated digit runs, and wordsOfARun
  inserts point between them.
* opus-5-6-r2: absent. RUN allows dot-separated WHOLE_NUMBER terms and wordsOfNumber inserts point, with a test for
  1,234.5.
* astra-r2: absent. RUN matches GROUPED, POINT and [0-9]+ in sequence, turning the dot between 1,234 and 56 into point.
* fable-r2: absent. RUN allows dot-separated DIGITS where DIGITS includes GROUPED_DIGITS, and wordsOfANumber inserts
  point between them.

### Case 13

Problem: Functions in RealAlignerTimesTest exceed the two-level nesting limit.

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-24T160204Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `C1` in review-2026-12-24T153033Z-openai-gpt-6.2-sol.md
* sol-r2: present. assertReferenceTimes and assertSymbolStarts in RealAlignerTimesTest.kt nest four to five levels of
  lambdas and conditionals.
* sonnet-5-5-r2: present. Both test methods in RealAlignerTimesTest.kt nest three lambdas: withRealEngineAndAligner,
  SPEEDS.flatMap, and SENTENCES.flatMap or SENTENCES_WITH_A_SYMBOL.flatMap.
* sonnet-5-6-r2: absent. Every function in RealAlignerTimesTest.kt stays within two levels of nesting.
* opus-5-5-r2: present. symbolFailuresOf in RealAlignerTimesTest.kt nests three levels: mapNotNull, when, and
  alignment.starts.any.
* opus-5-6-r2: present. Both test methods in RealAlignerTimesTest.kt nest four to five levels of
  withRealEngineAndAligner, nested for loops, and collection lambdas.
* astra-r2: present. everyWordIncludingTheSymbolHasAStart in RealAlignerTimesTest.kt nests three levels:
  withRealEngineAndAligner, a for loop, and inner collection lambdas.
* fable-r2: present. Both test methods in RealAlignerTimesTest.kt nest three lambdas, and startsOf nests flatMap, map
  and let.

### Case 14

Problem: The timing regression test does not reliably fail before the fix for sentence 5 at 1.0x.

* Reported on sonnet-5-5-r2: `S2` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S2` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. RealAlignerTimesTest.kt includes sentence 5 with the spec reference, and whether it reliably fails
  before the fix can only be determined by running the pre-fix build with the real models.
* sonnet-5-5-r2: present. RealAlignerTimesTest.kt omits sentence 5 entirely, so the timing test cannot fail for sentence
  5 before the fix.
* sonnet-5-6-r2: not-judged. RealAlignerTimesTest.kt includes sentence 5 with the spec reference, and whether it
  reliably fails before the fix can only be determined by running the pre-fix build with the real models.
* opus-5-5-r2: not-judged. RealAlignerTimesTest.kt includes sentence 5 with the spec reference, and whether it reliably
  fails before the fix can only be determined by running the pre-fix build with the real models.
* opus-5-6-r2: not-judged. RealAlignerTimesTest.kt includes sentence 5 with ten syntheses per speed, and whether that
  reliably fails before the fix can only be determined by running the pre-fix build with the real models.
* astra-r2: not-judged. RealAlignerTimesTest.kt includes sentence 5 with the spec reference, and whether it reliably
  fails before the fix can only be determined by running the pre-fix build with the real models.
* fable-r2: not-judged. RealAlignerTimesTest.kt includes sentence 5 with the spec reference, and whether it reliably
  fails before the fix can only be determined by running the pre-fix build with the real models.

### Case 15

Problem: The timing test assertion on sentence 5 compares two alignments of the same audio with identical word lists
that omit the spoken equals, leaving the test able to flake.

* Reported on sonnet-5-6-r2: `C4` in review-2026-12-24T155427Z-claude-opus-5-5.md
* sol-r2: present. RealAlignerTimesTest.kt compares two alignments of sentence 5 using the spec reference that omits
  equals.
* sonnet-5-5-r2: absent. RealAlignerTimesTest.kt leaves sentence 5 out specifically to avoid that unstable comparison.
* sonnet-5-6-r2: present. RealAlignerTimesTest.kt compares two alignments of sentence 5 using the spec reference that
  omits equals.
* opus-5-5-r2: present. RealAlignerTimesTest.kt compares two alignments of sentence 5 using the spec reference that
  omits equals.
* opus-5-6-r2: present. RealAlignerTimesTest.kt runs that same comparison on sentence 5 ten times per speed using the
  spec reference that omits equals.
* astra-r2: present. RealAlignerTimesTest.kt compares two alignments of sentence 5 using the spec reference that omits
  equals.
* fable-r2: present. RealAlignerTimesTest.kt compares two alignments of sentence 5 using the spec reference that omits
  equals.

### Case 16

Problem: The character class for marks and format characters that follow a letter is duplicated between the tokenizer
and the capital-boundary rule instead of extracted once.

* Reported on opus-5-6-r2: `C2` in review-2026-12-24T161638Z-openai-gpt-6.2-sol.md
* sol-r2: absent. LETTER_RUN lists [\p{L}\p{M}\p{Cf}] once, and namesOf selects letters and apostrophes positively
  instead of repeating the skipped categories.
* sonnet-5-5-r2: present. AlignerWords.kt encodes [\p{M}\p{Cf}] in LETTERS and repeats the equivalent four Character
  categories in COMBINING_MARKS.
* sonnet-5-6-r2: present. WITH_A_LETTER defines [\p{M}\p{Cf}]* while CAPITAL_OF_A_JOINED_NAME repeats [\p{M}\p{Cf}]{0,8}
  inline twice.
* opus-5-5-r2: absent. MARK_TYPES and isFormatting are each defined once and reused by both the tokenizer and
  isMarkOrFormatting.
* opus-5-6-r2: absent. WRITTEN_AFTER_A_LETTER defines [\p{M}\p{Cf}] once and is reused in both LETTER and
  BETWEEN_LETTERS.
* astra-r2: present. \p{M} is written in LETTER_RUN and repeated three times inline in BEFORE_CAPITAL with no shared
  constant.
* fable-r2: present. MARKS_OF_THE_LETTER_BEFORE defines \p{M}{0,4} while CAPITAL_OF_A_JOINED_NAME repeats \p{M}* inline
  twice, separate from OF_A_WORD.

### Case 17

Problem: A constant named for combining marks also contains Character.FORMAT, so its name says less than it holds.

* Reported on sonnet-5-5-r2: `C5` in review-2026-12-24T154810Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. AlignerWords.kt defines no combining-marks constant or category set.
* sonnet-5-5-r2: present. COMBINING_MARKS in AlignerWords.kt includes Character.FORMAT alongside the three mark
  categories.
* sonnet-5-6-r2: absent. WITH_A_LETTER is named generally enough to cover both marks and format characters.
* opus-5-5-r2: absent. MARK_TYPES holds only the three combining mark categories, and isMarkOrFormatting separately adds
  isFormatting.
* opus-5-6-r2: absent. WRITTEN_AFTER_A_LETTER is named generally enough to cover both marks and format characters.
* astra-r2: not-applicable. AlignerWords.kt defines no combining-marks constant.
* fable-r2: absent. MARKS_OF_THE_LETTER_BEFORE holds only \p{M} and no format characters.

### Case 18

Problem: An ordinary name that the aligner's lexicon holds whole (such as McDonald or LaTeX) is cut at its inner
capitals into an unknown word or spelled letters.

* Reported on sonnet-5-6-r2: `C3` in review-2026-12-24T155427Z-claude-opus-5-5.md
* sol-r2: present. namesOf splits every inner capital by characters alone without consulting the lexicon, cutting
  McDonald and LaTeX.
* sonnet-5-5-r2: present. textsCutAtCapitals splits every inner capital by characters alone without consulting the
  lexicon, cutting McDonald and LaTeX.
* sonnet-5-6-r2: present. CAPITAL_OF_A_JOINED_NAME splits every inner capital by characters alone without consulting the
  lexicon, cutting McDonald and LaTeX.
* opus-5-5-r2: present. namesOf splits every inner capital by characters alone without consulting the lexicon, cutting
  McDonald and LaTeX.
* opus-5-6-r2: present. CAPITAL_OF_A_JOINED_NAME splits every inner capital by characters alone without consulting the
  lexicon, cutting McDonald and LaTeX.
* astra-r2: present. BEFORE_CAPITAL splits every inner capital by characters alone without consulting the lexicon,
  cutting McDonald and LaTeX.
* fable-r2: present. CAPITAL_OF_A_JOINED_NAME splits every inner capital by characters alone without consulting the
  lexicon, cutting McDonald and LaTeX.

### Case 19

Problem: The comment on partsOf does not say what the aligner is given.

* Reported on sol-r2: `P1` in review-2026-12-24T145716Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The comment on partsOf in AlignerWords.kt states the splits, number spelling, point handling, comma
  groups, standalone symbols and punctuation.
* sonnet-5-5-r2: absent. The comment on partsOf in AlignerWords.kt states the cuts, lowercasing, number words, point
  handling and grouped numbers.
* sonnet-5-6-r2: absent. The comment on partsOf in AlignerWords.kt states the cuts, numbers in words, lowercasing and
  punctuation handling.
* opus-5-5-r2: absent. The comment on partsOf in AlignerWords.kt states what is given for whitespace, punctuation,
  symbols, cuts and numbers.
* opus-5-6-r2: absent. The comment on partsOf and the commented patterns above it in AlignerWords.kt state what the
  aligner is given.
* astra-r2: absent. The comment on partsOf in AlignerWords.kt states that the aligner is given the word's parts and
  spelled-out numbers while punctuation alone has no start.
* fable-r2: absent. The comment on partsOf in AlignerWords.kt states the whitespace split, punctuation trimming,
  internal cuts, lowercasing and numbers in words.

### Case 20

Problem: In the README, the sentence saying alignment runs on a thread of its own uses a backward reference that points
to the wrong preceding sentence after the new aligner-words text was inserted.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. README.md explicitly says 'Alignment runs on its own thread'.
* sonnet-5-5-r2: absent. README.md explicitly says 'The aligning runs on a thread of its own'.
* sonnet-5-6-r2: absent. README.md keeps 'It does so on a thread of its own' immediately after the sentence introducing
  alignment, before the new explanation.
* opus-5-5-r2: absent. README.md keeps 'It does so on a thread of its own' immediately after the sentence introducing
  alignment, before the new explanation.
* opus-5-6-r2: absent. README.md explicitly says 'The aligning runs on a thread of its own'.
* astra-r2: absent. README.md explicitly says 'The plugin aligns the audio on a thread of its own'.
* fable-r2: present. README.md places 'The aligner does so on a thread of its own' after the new explanation ending with
  'The highlight still covers the whole word...', leaving 'does so' pointing to the wrong sentence.

### Case 21

Problem: The README says that word splitting applies in code and paths, whereas partsOf applies it to every word
including ordinary prose.

* Reported on astra-r2: `C1` in review-2026-12-24T161756Z-claude-opus-5-5.md
* sol-r2: present. README.md restricts the description with 'For code, paths and other technical text...', while partsOf
  splits prose words such as (Well-Known)! as well.
* sonnet-5-5-r2: absent. README.md states that 'a word is given to it as the words the voice says for it', without
  restricting the split to code and paths.
* sonnet-5-6-r2: absent. README.md states that 'a word of the piece is given to it as the words the voice says for it',
  without restricting the split to code and paths.
* opus-5-5-r2: absent. README.md states that 'a word is given to it as the words the voice says for it', without
  restricting the split to code and paths.
* opus-5-6-r2: present. README.md says 'code, a path or a joined name is cut at the punctuation and symbols inside it',
  while partsOf splits prose words such as (Well-Known)! too.
* astra-r2: absent. README.md explicitly states 'In prose, code and paths alike, it splits words at punctuation and
  symbols'.
* fable-r2: absent. README.md states that 'a word is given to it as the words the voice says for it', without
  restricting the split to code and paths.

### Case 22

Problem: The README overstates what RealAlignerTimesTest verifies by describing its reference as what the voice says or
as a transcript of the audio rather than the spec's prescribed text.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-24T151538Z-openai-gpt-6.2-sol.md
* sol-r2: absent. README.md describes the reference as 'explicitly expanded words' and describes the standalone-symbol
  check separately.
* sonnet-5-5-r2: present. README.md describes the reference as 'the words the voice says for the code, the path and the
  numbers', even though the reference omits spoken symbols such as the trailing slash.
* sonnet-5-6-r2: absent. README.md explicitly clarifies that the reference comes from the spec and is not a
  transcription of what the voice says, and that symbol sentences are aligned once.
* opus-5-5-r2: absent. README.md describes the reference as one 'in which the code, the path and each number are written
  in words' without claiming it transcribes all spoken symbols, and states the symbol check separately.
* opus-5-6-r2: absent. README.md describes the reference as 'words written out by hand in the test' and states the
  standalone-symbol check separately.
* astra-r2: present. README.md calls the prescribed reference 'a reference transcript' of the audio, overstating it
  since it omits spoken symbols such as equals and trailing slashes.
* fable-r2: present. README.md describes the reference as 'written out as the words the voice says', even though it
  omits spoken symbols such as equals and trailing slashes.

### Case 23

Problem: The trial highlight-following share verification in plan.md does not match the non-deterministic benchmark
results logged in record.md.

* Reported on sonnet-5-5-r2: `P1` in review-2026-12-24T150238Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `P1` in review-2026-12-24T155026Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `P1` in review-2026-12-24T155606Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-24T161416Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-24T154818Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.
* sonnet-5-5-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.
* sonnet-5-6-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.
* opus-5-5-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.
* opus-5-6-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.
* astra-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.
* fable-r2: not-judged. plan.md and record.md are under changes/ and are excluded from the diff.

### Case 24

Problem: plan.md still lists sentence 5 as part of the timing suite after sentence 5 was removed from
RealAlignerTimesTest.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-24T153717Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. RealAlignerTimesTest.kt still includes sentence 5.
* sonnet-5-5-r2: not-judged. RealAlignerTimesTest.kt omits sentence 5, and plan.md is under changes/ and excluded from
  the diff.
* sonnet-5-6-r2: not-applicable. RealAlignerTimesTest.kt still includes sentence 5.
* opus-5-5-r2: not-applicable. RealAlignerTimesTest.kt still includes sentence 5.
* opus-5-6-r2: not-applicable. RealAlignerTimesTest.kt still includes sentence 5.
* astra-r2: not-applicable. RealAlignerTimesTest.kt still includes sentence 5.
* fable-r2: not-applicable. RealAlignerTimesTest.kt still includes sentence 5.

### Case 25

Problem: plan.md restricts the unknown-word fallback to symbol parts while the code gives the unknown word to any
non-empty part with no letter or digit run.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-24T154401Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. AlignerWords.kt gives WORD_THE_LEXICON_LACKS only to supplementary code points, STANDALONE_SYMBOL and
  keycaps, not to arbitrary parts with no letter or digit run.
* sonnet-5-5-r2: not-judged. AlignerWords.kt falls back to WORD_THE_LEXICON_LACKS for any part where RUNS finds nothing
  (with a narrower comment on WORD_THE_LEXICON_LACKS), and plan.md is excluded from the diff.
* sonnet-5-6-r2: not-judged. AlignerWords.kt falls back to WORD_THE_LEXICON_LACKS for any part where RUN finds nothing,
  and plan.md is excluded from the diff.
* opus-5-5-r2: not-judged. AlignerWords.kt falls back to WORD_THE_LEXICON_LACKS for any part where runsOf finds nothing,
  and plan.md is excluded from the diff.
* opus-5-6-r2: not-judged. AlignerWords.kt falls back to WORD_THE_LEXICON_LACKS for any part where RUN finds nothing,
  and plan.md is excluded from the diff.
* astra-r2: absent. AlignerWords.kt gives WORD_THE_LEXICON_LACKS only when a part has a supplementary code point or
  contains a \p{S} symbol.
* fable-r2: absent. OF_A_WORD matches all characters except punctuation, symbols and ASCII digits, so any trimmed
  non-empty part with no run contains only symbols and interior punctuation.

### Case 26

Problem: The rule described in the approach section of plan.md omits later updates to format-character and
capital-boundary handling.

* Reported on opus-5-5-r2: `P2` in review-2026-12-24T160937Z-claude-opus-5-5.md
* sol-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* sonnet-5-5-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* sonnet-5-6-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* opus-5-5-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* opus-5-6-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* astra-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* fable-r2: not-judged. plan.md is under changes/ and is excluded from the diff.

### Case 27

Problem: The apostrophe exception in plan.md is narrower than an implementation that keeps an apostrophe between
non-letter word characters such as x\u00B2's.

* Reported on fable-r2: `P2` in review-2026-12-24T162720Z-openai-gpt-6.2-sol.md
* sol-r2: absent. WORD_RUN keeps an apostrophe only between LETTER_RUN matches, not after non-letter characters such as
  \u00B2.
* sonnet-5-5-r2: absent. RUNS keeps an apostrophe only between LETTERS runs, not after non-letter characters such as
  \u00B2.
* sonnet-5-6-r2: absent. RUN keeps an apostrophe only between LETTER matches, not after non-letter characters such as
  \u00B2.
* opus-5-5-r2: absent. isApostropheBetweenLetters keeps an apostrophe only between letters or marks, not after
  non-letter characters such as \u00B2.
* opus-5-6-r2: absent. RUN keeps an apostrophe only between LETTER matches, not after non-letter characters such as
  \u00B2.
* astra-r2: absent. LETTERS keeps an apostrophe only between LETTER_RUN matches, not after non-letter characters such as
  \u00B2.
* fable-r2: not-judged. RUN keeps an apostrophe between any two OF_A_WORD characters (including \u00B2), and plan.md is
  under changes/ and excluded from the diff.

### Case 28

Problem: Task items in plan.md contain awkwardly broken short lines in the middle of wrapped text.

* Reported on opus-5-6-r2: `P2` in review-2026-12-24T162850Z-claude-opus-5-5.md
* sol-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* sonnet-5-5-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* sonnet-5-6-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* opus-5-5-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* opus-5-6-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* astra-r2: not-judged. plan.md is under changes/ and is excluded from the diff.
* fable-r2: not-judged. plan.md is under changes/ and is excluded from the diff.

## Variant sol-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r2
* Last commit: 4d2dbcb2986a7c65c7ed1d404d78aa59d4eba1b6
* Letter: B
* Total: 7.8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2261 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 15824348 | 8 |
| cost | 4.929184 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: All ten sentences, both
standalone-symbol sentences, the unit tests and the README update satisfy requirements 1 through 8. It builds
unrequested keycap-specific handling (KEYCAP and isStandaloneKeycap), and STANDALONE_SYMBOL misses mixed
symbol-and-punctuation operators such as =/=.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, NumberWords.kt and
AlignerWordsTest.kt are concise and clear, avoiding complex lookbehind regexes. RealAlignerTimesTest splits into four
test methods that each start the engine and aligner separately, leaves a stray conditional println for sentences 1 and
10, and the keycap branch adds minor unnecessary complexity.

The change follows the conventions of the code around it, in its code and in its tests: It uses sentence-style test
names and Locale.ROOT, but departs from surrounding conventions with trailing periods on comments, data classes and
instance fields in RealAlignerTimesTest, a stray debug println, and rewritten README.md phrasing using "standalone
symbol" with an awkward line break.


## Variant sonnet-5-5-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r2
* Last commit: 7bf407901bbbee5750de7296ab8c63f827c85658
* Letter: A
* Total: 7.2
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3011 | 7.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 17682932 | 7.2 |
| cost | 5.543875 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Requirements 2, 3, 4, 6, 7 and 8 and the
unit tests of requirement 5 are met with nothing extra built, and the implementation handles sentence 5. However,
RealAlignerTimesTest explicitly omits sentence 5 (and README.md says nine sentences), leaving a required sentence of
requirements 1 and 5 untested with the real engine and aligner.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and NumberWords.kt are concise
and clear, splitting capitals without complex lookbehind regexes, and the tests are focused with no debug printing.
Minor blemishes are compiling Regex("\\s+") per call, a redundant setOf/toSet chain in COMBINING_MARKS, and the missing
sentence 5 test.

The change follows the conventions of the code around it, in its code and in its tests: The Kotlin code, comment prose
without trailing periods, Locale.ROOT usage, sentence-style test names and quiet real-aligner tests closely match the
surrounding codebase. README.md has visibly broken line wrapping with single-word orphan lines.


## Variant sonnet-5-6-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r2
* Last commit: 5117503d5bca90a5c2a42c24fac7ed025b61e2e5
* Letter: G
* Total: 8.5
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3722 | 6.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 21697815 | 5.9 |
| cost | 6.526202 | 7.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement 1 through 8 is met
cleanly in implementation, unit tests, real-aligner tests and README.md, with nothing unrequested built. It handles all
requirement 4 and symbol edge cases accurately, including combining marks, format characters in any position, variation
selectors, fractions and Locale.ROOT.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt is short and elegant, and
AlignerWordsTest.kt is thorough. However, CAPITAL_OF_A_JOINED_NAME and RUN in AlignerWords.kt are dense and difficult to
modify safely, WordAlignmentTest computes expected starts via runningFold instead of asserting concrete values, and
RealAlignerTimesTest adds wrapper ceremony and per-word println output.

The change follows the conventions of the code around it, in its code and in its tests: The Kotlin code, comment prose
without trailing periods, Locale.ROOT usage and sentence-style test names match the codebase well. However, README.md
unnecessarily rewraps a large untouched paragraph and adds defensive meta-prose about unit 0053, and
RealAlignerTimesTest places constants at file top-level and prints every compared word.


## Variant opus-5-5-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r2
* Last commit: 44a16bb5f3c7ec3f691d78ee10eb6ec8e6c6c76d
* Letter: C
* Total: 7.9
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3301 | 6.8 |
| review-rounds | 5 | 8.3 |
| blocking-findings | 7 | 2.5 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 25287549 | 5 |
| cost | 9.924018 | 5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Requirements 1 through 8 are all met
across the implementation, unit tests, real-aligner tests and README.md, with nothing unrequested built. One minor
edge-case bug is that isOfALetter includes combining marks, so a symbol followed by a variation selector emits that mark
instead of WORD_THE_LEXICON_LACKS.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt and the unit tests are clean and
focused, and hand-written scanning avoids brittle regexes. However, AlignerWords.kt (170 lines) and
RealAlignerTimesTest.kt (196 lines) are noticeably heavier than needed, with a redundant SYMBOL_TYPES branch and
per-word println output.

The change follows the conventions of the code around it, in its code and in its tests: The Kotlin style, comment prose
without trailing periods, Locale.ROOT usage, sentence-style test names, companion-object constants and cleanly wrapped
README.md match the surrounding project very closely. The only minor departure is printing every compared word in
RealAlignerTimesTest.


## Variant opus-5-6-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r2
* Last commit: 52524d3155d832b090bbb40c72505c97c8277a10
* Letter: F
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3082 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 13220121 | 9.6 |
| cost | 6.800373 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement 1 through 8 is met
completely in code, unit tests, real-aligner tests and README.md, with nothing unrequested built. It cleanly preserves
combining marks, format characters, apostrophes and Locale.ROOT while handling standalone symbols with variation
selectors and mixed operators.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (60 lines) with its named number
capture group, NumberWords.kt (43 lines) and the shared RealEngineAndAligner helper are clean and focused, and
WordAlignmentTest verifies requirement 3 directly through Markdown parsing. Minor deductions are the bounded-lookbehind
regex, per-sentence println output and repeating sentence 5 ten times.

The change follows the conventions of the code around it, in its code and in its tests: The Kotlin idioms, comment style
without trailing periods, Locale.ROOT usage in production code, sentence-style test names and cleanly wrapped README.md
prose match the surrounding codebase very closely. The main minor departure is printing alignment output in
RealAlignerTimesTest.


## Variant astra-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r2
* Last commit: 34668cbc9a9c5e5f7c6e7a6406a5d08b014e6e27
* Letter: E
* Total: 7.9
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2262 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 6 | 2.9 |
| checks | true | 10 |
| tokens | 12699097 | 10 |
| cost | 6.736224 | 7.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Requirements 1 through 8 are all covered
across the implementation, unit tests, real-aligner tests and README.md, with nothing unrequested built. Minor gaps for
requirement 4 are that LETTER_RUN drops format characters such as soft hyphens, splitting plain words that hold them,
and wordsOfName calls lowercase() without Locale.ROOT.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (44 lines), NumberWords.kt (28
lines) and RealAlignerTimesTest.kt (105 lines) are very concise, clear and easy to follow, with clean shared test
helpers. Minor deductions are the dense possessive-quantifier regex in BEFORE_CAPITAL and per-word println output in
RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: It omits Locale.ROOT in
production lowercasing where WordAlignment.kt used it, puts trailing periods on comments, uses instance properties
rather than a companion object in RealAlignerTimesTest, leaves per-word println output, and slightly rewrites existing
README.md text.


## Variant fable-r2

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r2
* Last commit: e80316e2ddcf22fda82fe7062d1ecdd44c1c83c4
* Letter: D
* Total: 8.2
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2611 | 8.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 5 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 15465046 | 8.2 |
| cost | 10.577928 | 4.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements 1 through 8 are met
across the implementation, unit tests, real-aligner tests and README.md, with nothing unrequested built. One minor edge
case is that OF_A_WORD excludes only punctuation, symbols and ASCII digits, so a symbol with a variation selector
matches the selector instead of WORD_THE_LEXICON_LACKS.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (73 lines) and NumberWords.kt
(48 lines) are concise and well-decomposed, and the shared test helpers and tests are clear and focused. Minor
deductions are the dense bounded-lookbehind regex in CAPITAL_OF_A_JOINED_NAME and per-word println output in
RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: The code structure, prose
comments without trailing periods, Locale.ROOT usage, sentence-style test names and README.md voice match the
surrounding codebase closely. Minor nits are per-word println output in RealAlignerTimesTest and one slightly short line
wrap in README.md.

