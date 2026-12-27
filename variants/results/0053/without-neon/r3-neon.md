# Scores of 0053-the-word-highlight-runs-ahead-after-code

## Ranking

Recommended: sonnet-5-5-r3, fable-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.6 | sonnet-5-5-r3, fable-r3 |
| 3 | 8.4 | opus-5-5-r3 |
| 4 | 8.2 | sol-r3 |
| 5 | 8 | astra-r3 |
| 6 | 7.8 | sonnet-5-6-r3 |
| 7 | 7.6 | opus-5-6-r3 |

## Without each criterion

* Without `time`: sonnet-5-5-r3 (differs from the recommended)
* Without `review-rounds`: sonnet-5-5-r3, fable-r3
* Without `open-findings`: sol-r3, sonnet-5-5-r3 (differs from the recommended)
* Without `checks`: sonnet-5-5-r3, fable-r3
* Without `tokens`: sonnet-5-5-r3, fable-r3
* Without `cost`: fable-r3 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: fable-r3 (differs from the
  recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-5-r3, fable-r3 (differs from
  the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r3
  (differs from the recommended)

## What was scored

* Unit: 0053-the-word-highlight-runs-ahead-after-code
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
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
| 1 | yes | astra-r3, sol-r3, opus-5-5-r3, sonnet-5-5-r3 | - |
| 2 | yes | opus-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3 |
| 3 | no | astra-r3, opus-5-6-r3, opus-5-5-r3, sonnet-5-5-r3 | sonnet-5-6-r3, astra-r3, fable-r3 |
| 4 | no | sonnet-5-5-r3 | sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 5 | no | sol-r3 | sol-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 6 | yes | astra-r3, sonnet-5-6-r3, sol-r3, opus-5-5-r3 | sol-r3, astra-r3 |
| 7 | no | astra-r3, opus-5-6-r3, fable-r3, sol-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 8 | yes | sol-r3, sonnet-5-5-r3 | opus-5-6-r3 |
| 9 | no | fable-r3 | fable-r3 |
| 10 | no | opus-5-6-r3, sonnet-5-6-r3, fable-r3, opus-5-5-r3 | - |
| 11 | yes | astra-r3, sol-r3 | sol-r3 |
| 12 | yes | opus-5-6-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-6-r3 |
| 13 | yes | sonnet-5-5-r3 | sonnet-5-6-r3 |
| 14 | no | opus-5-6-r3 | sonnet-5-5-r3, sonnet-5-6-r3, fable-r3 |
| 15 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 16 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 17 | no | sonnet-5-6-r3 | - |
| 18 | no | fable-r3 | opus-5-6-r3 |
| 19 | no | sol-r3 | astra-r3 |
| 20 | yes | opus-5-5-r3 | - |
| 21 | no | sonnet-5-5-r3 | - |
| 22 | no | sonnet-5-6-r3, opus-5-5-r3, sonnet-5-5-r3 | - |
| 23 | no | sol-r3 | - |
| 24 | no | sol-r3 | - |
| 25 | no | opus-5-5-r3, sonnet-5-5-r3 | - |

### Case 1

Problem: Decomposed combining accents in ordinary prose are dropped or split their word, changing the aligner words
contrary to R4.

* Reported on astra-r3: `S1` in review-2026-12-24T212416Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-24T212608Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. AlignerWords.kt matches letter runs with \p{L}[\p{L}\p{M}]*, preserving decomposed accents in ordinary
  prose.
* sonnet-5-5-r3: absent. AlignerWords.kt matches letter runs with \p{L}[\p{L}\p{M}]*, keeping combining marks in their
  word.
* sonnet-5-6-r3: absent. AlignerWords.kt matches letter runs with [\p{L}\p{M}]+, keeping combining marks in ordinary
  words.
* opus-5-5-r3: absent. lettersEnd in AlignerWords.kt includes isCombiningMark(part[end]), keeping combining marks
  attached to letters.
* opus-5-6-r3: absent. AlignerWords.kt matches letter runs with \p{Cf}*\p{L}[\p{L}\p{M}\p{Cf}]*, keeping combining marks
  in the word.
* astra-r3: absent. AlignerWords.kt matches letter runs with \p{L}[\p{L}\p{M}]*+, keeping combining marks attached to
  their letters.
* fable-r3: absent. AlignerWords.kt defines LETTER as [^\p{P}\p{S}0-9], which retains combining marks inside letter
  runs.

### Case 2

Problem: Ordinary words lose leading Unicode format characters such as a left-to-right mark or soft hyphen, changing the
aligner words contrary to R4.

* Reported on opus-5-6-r3: `S1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* sol-r3: present. LETTER_RUN in AlignerWords.kt is \p{L}[\p{L}\p{M}]*, which drops leading Unicode format characters
  (\p{Cf}).
* sonnet-5-5-r3: present. RUN in AlignerWords.kt starts letter runs with \p{L}[\p{L}\p{M}]*, dropping leading Unicode
  format characters (\p{Cf}).
* sonnet-5-6-r3: present. RUNS in AlignerWords.kt matches [\p{L}\p{M}]+, which drops leading Unicode format characters
  (\p{Cf}) from ordinary words.
* opus-5-5-r3: present. runAt in AlignerWords.kt starts a letter run only on part[start].isLetter(), treating leading
  format characters as cuts and dropping them.
* opus-5-6-r3: absent. NUMBER_OR_LETTERS in AlignerWords.kt explicitly retains leading and internal format characters
  via \p{Cf}*\p{L}[\p{L}\p{M}\p{Cf}]*.
* astra-r3: present. LETTERS in AlignerWords.kt starts with \p{L} and allows only \p{L} and \p{M}, so leading format
  characters (\p{Cf}) such as U+200E or U+00AD are dropped.
* fable-r3: absent. LETTER in AlignerWords.kt is [^\p{P}\p{S}0-9], which includes Unicode format characters (\p{Cf}) so
  leading U+200E and U+00AD stay in the word.

### Case 3

Problem: A combining mark before a capital letter hides the word boundary in a joined name.

* Reported on astra-r3: `C4` in review-2026-12-24T220137Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C2` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C2` in review-2026-12-24T221228Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C2` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-24T203603Z-openai-gpt-6.2-sol.md
* sol-r3: absent. isNameBoundary in AlignerWords.kt scans backward past all combining marks with first {
  !run[it].isCombiningMark() } to inspect the preceding base letter.
* sonnet-5-5-r3: absent. startsAJoinedWord in AlignerWords.kt finds the preceding letter with last {
  !isCombiningMark(it) }, skipping any number of combining marks before a capital.
* sonnet-5-6-r3: present. CAPITALS_OF_A_JOINED_NAME in AlignerWords.kt uses (?<=\p{Ll})(?=\p{Lu}) without skipping
  combining marks, so a decomposed accent before a capital hides the boundary.
* opus-5-5-r3: absent. isCutBefore in AlignerWords.kt finds the preceding letter with lastOrNull { !isCombiningMark(it)
  }, skipping any number of combining marks before a capital.
* opus-5-6-r3: absent. LETTER_BEFORE_A_CUT in AlignerWords.kt matches \p{Ll}\p{M}*(?=\p{Lu}) and \p{Lu}\p{M}*(?=...),
  skipping any number of combining marks before a capital.
* astra-r3: present. startsNamePart in AlignerWords.kt inspects name[index - 1] directly without skipping combining
  marks, so a decomposed accent before a capital prevents splitting.
* fable-r3: present. startsAWordAt in AlignerWords.kt checks name[place - 1] directly without skipping combining marks,
  hiding the boundary after a decomposed accented letter.

### Case 4

Problem: A combining mark on a capital letter hides the boundary between an acronym and the following word in a joined
name.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-24T205126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. isNameBoundary in AlignerWords.kt finds the next base letter via firstOrNull {
  !run[it].isCombiningMark() }, skipping combining marks after the capital.
* sonnet-5-5-r3: absent. startsAJoinedWord in AlignerWords.kt skips combining marks after the capital using
  indexOfLetterFrom(letters, index + 1).
* sonnet-5-6-r3: present. CAPITALS_OF_A_JOINED_NAME in AlignerWords.kt uses (?=\p{Lu}\p{Ll}) without \p{M}*, so a
  combining mark after the capital prevents splitting.
* opus-5-5-r3: present. isCutBefore in AlignerWords.kt reads letters.getOrNull(place + 1) without skipping combining
  marks, so a mark after the capital hides the split.
* opus-5-6-r3: absent. LETTER_BEFORE_A_CUT in AlignerWords.kt uses (?=\p{Lu}\p{M}*\p{Ll}), skipping combining marks
  after the capital before checking for a lowercase letter.
* astra-r3: present. startsNamePart in AlignerWords.kt checks name.getOrNull(index + 1)?.isLowerCase() without skipping
  combining marks, so a mark after the capital hides the split.
* fable-r3: present. startsAWordAt in AlignerWords.kt reads name.getOrNull(place + 1) without skipping combining marks,
  so a mark after the capital hides the split.

### Case 5

Problem: A combining mark on the trailing s of a plural acronym causes the acronym to be split instead of staying one
word.

* Reported on sol-r3: `C4` in review-2026-12-24T213323Z-openai-gpt-6.2-sol.md
* sol-r3: present. isNameBoundary checks run[next] == 's' && next == run.lastIndex, which is false when a combining mark
  follows the final s.
* sonnet-5-5-r3: absent. startsAJoinedWord checks afterNext via indexOfLetterFrom(letters, nextIndex + 1), skipping
  combining marks after s so a marked plural acronym stays one word.
* sonnet-5-6-r3: present. CAPITALS_OF_A_JOINED_NAME uses (?!\p{Lu}s$), which does not match when a combining mark
  follows s before the end of the run.
* opus-5-5-r3: present. isCutBefore checks after == 's' && place + 2 == letters.length, which is false when a combining
  mark follows the final s.
* opus-5-6-r3: present. LETTER_BEFORE_A_CUT uses the negative lookahead (?!\p{Lu}s$), which does not match when a
  combining mark follows s before the end of the run.
* astra-r3: present. startsNamePart checks index + 1 == name.lastIndex && name.last() == 's', which fails when a
  combining mark follows the final s.
* fable-r3: present. startsAWordAt checks after == 's' && place + 2 == name.length, which is false when a combining mark
  follows the final s.

### Case 6

Problem: A non-punctuation part with no letters or ASCII digits that is not made solely of symbols (such as a symbol
with a variation selector, symbols mixed with inner punctuation, or a standalone non-ASCII number like a fraction) gets
no aligner parts and is never highlighted.

* Reported on astra-r3: `C1` in review-2026-12-24T211237Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S2` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C3` in review-2026-12-24T215340Z-anthropic-claude-opus-5-5.md
* sol-r3: present. isStandaloneSymbol handles variation selectors and inner punctuation on symbols, but wordsOfPart
  still returns an empty list for standalone non-ASCII numbers such as ½, ², and ٣.
* sonnet-5-5-r3: absent. wordsOfPart falls back to listOf(WORD_THE_LEXICON_LACKS) via ifEmpty for any non-empty trimmed
  part with no run of letters or ASCII digits.
* sonnet-5-6-r3: absent. alignerWordsOf returns the lowercased part for standalone non-ASCII numbers, falls back to
  WORD_THE_LEXICON_LACKS for symbols with inner punctuation, and returns a non-empty part for a symbol with a variation
  selector.
* opus-5-5-r3: absent. wordsOfAPart falls back to listOf(WORD_THE_LEXICON_LACKS) via ifEmpty for any non-empty trimmed
  part with no run of letters or ASCII digits.
* opus-5-6-r3: absent. wordsOfPart falls back to listOf(WORD_THE_LEXICON_LACKS) via ifEmpty for every non-empty trimmed
  part that yields no number or letter run.
* astra-r3: present. SYMBOLS handles variation selectors on symbols, but wordsOfPart still returns an empty list for
  symbols mixed with inner punctuation (such as <->) and standalone non-ASCII numbers (such as ½).
* fable-r3: absent. RUN maps symbol runs to WORD_THE_LEXICON_LACKS and matches non-ASCII numbers and variation selectors
  in LETTER, so none of these parts returns an empty list.

### Case 7

Problem: Both partsOf and the timing test reference omit spoken punctuation such as the trailing slash of a path, so the
highlight still advances early onto the following word and the reference test cannot detect that lead.

* Reported on astra-r3: `C3` in review-2026-12-24T212416Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sol-r3: `S2` in review-2026-12-24T203013Z-claude-opus-5-5.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: present. Both partsOf and RealAlignerTimesTest's reference for the research path omit the spoken trailing
  slash.
* sonnet-5-5-r3: present. Both partsOf and RealAlignerTimesTest's reference for the research path omit the spoken
  trailing slash.
* sonnet-5-6-r3: present. Both partsOf and RealAlignerTimesTest's reference for the research path omit the spoken
  trailing slash.
* opus-5-5-r3: present. Both partsOf and RealAlignerTimesTest's reference for the research path omit the spoken trailing
  slash.
* opus-5-6-r3: present. Although README.md and RealAlignerTimesTest.kt document the limitation, both partsOf and the
  test's path reference still omit the spoken trailing slash.
* astra-r3: present. Both partsOf and RealAlignerTimesTest's reference for the research path omit the spoken trailing
  slash.
* fable-r3: present. Although README.md documents the limitation, both partsOf and RealAlignerTimesTest's path reference
  still omit the spoken trailing slash.

### Case 8

Problem: At 1.0x, the timing test does not reliably fail before the fix for sentence 5 as R5 requires.

* Reported on sol-r3: `S1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* Reported on sol-r3: `S1` in review-2026-12-24T203013Z-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `S3` in review-2026-12-24T205126Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. RealAlignerTimesTest.kt includes sentence 5 at 1.0x, and whether it reliably fails before the fix
  can only be shown by running the real engine and aligner.
* sonnet-5-5-r3: not-judged. RealAlignerTimesTest.kt includes sentence 5 at 1.0x, and whether it reliably fails before
  the fix can only be shown by running the real engine and aligner.
* sonnet-5-6-r3: not-judged. RealAlignerTimesTest.kt includes sentence 5 at 1.0x, and whether it reliably fails before
  the fix can only be shown by running the real engine and aligner.
* opus-5-5-r3: not-judged. RealAlignerTimesTest.kt includes sentence 5 at 1.0x, and whether it reliably fails before the
  fix can only be shown by running the real engine and aligner.
* opus-5-6-r3: present. RealAlignerTimesTest.kt restricts sentence 5 to speeds = listOf(FASTER_SPEED), so it is never
  tested at 1.0x and cannot fail there before the fix.
* astra-r3: not-judged. RealAlignerTimesTest.kt includes sentence 5 at 1.0x, and whether it reliably fails before the
  fix can only be shown by running the real engine and aligner.
* fable-r3: not-judged. RealAlignerTimesTest.kt includes sentence 5 at 1.0x with "equals" in its reference, and whether
  it reliably fails before the fix can only be shown by running the real engine and aligner.

### Case 9

Problem: The timing test's reference for sentence 5 adds "equals", disagreeing with the reference word list written in
spec.md.

* Reported on fable-r3: `S2` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S2` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S2` in review-2026-12-24T214521Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `S2` in review-2026-12-24T214916Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one", matching the reference word
  list in spec.md.
* sonnet-5-5-r3: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one", matching the
  reference word list in spec.md.
* sonnet-5-6-r3: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one", matching the
  reference word list in spec.md.
* opus-5-5-r3: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one", matching the reference
  word list in spec.md.
* opus-5-6-r3: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one", matching the reference
  word list in spec.md.
* astra-r3: absent. RealAlignerTimesTest.kt uses "aloudrite measure highlight following one", matching the reference
  word list in spec.md.
* fable-r3: present. RealAlignerTimesTest.kt uses "aloudrite measure highlight following equals one", adding "equals"
  contrary to spec.md's reference word list.

### Case 10

Problem: Two variant-run definition files under variants/ appear in the branch diff against the default branch outside
the unit's spec and plan.

* Reported on opus-5-6-r3: `P1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P2` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T213157Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T214521Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `P1` in review-2026-12-24T214916Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `S3` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes changes/, so
  neither earlier commits on the branch nor plan.md can be inspected.
* sonnet-5-5-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes
  changes/, so neither earlier commits on the branch nor plan.md can be inspected.
* sonnet-5-6-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes
  changes/, so neither earlier commits on the branch nor plan.md can be inspected.
* opus-5-5-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes changes/,
  so neither earlier commits on the branch nor plan.md can be inspected.
* opus-5-6-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes changes/,
  so neither earlier commits on the branch nor plan.md can be inspected.
* astra-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes changes/, so
  neither earlier commits on the branch nor plan.md can be inspected.
* fable-r3: not-judged. The provided diff is taken from the commit the variants were cut from and excludes changes/, so
  neither earlier commits on the branch nor plan.md can be inspected.

### Case 11

Problem: Constants and fixture values in RealAlignerTimesTest.kt depart from the codebase's upper snake case convention
and mix naming styles.

* Reported on astra-r3: `C2` in review-2026-12-24T211237Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C3` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: present. Although the const vals were renamed to upper snake case and printing now uses the sentence number,
  RealAlignerTimesTest.kt's companion object still mixes upper snake case constants (PATH, PATH_WORDS, etc.) with lower
  camel case values (speeds, examples, sentencesWithSymbols).
* sonnet-5-5-r3: absent. All companion constants and fixture values in RealAlignerTimesTest.kt use upper snake case.
* sonnet-5-6-r3: absent. All companion constants and fixture values in RealAlignerTimesTest.kt use upper snake case.
* opus-5-5-r3: absent. All companion constants and fixture values in RealAlignerTimesTest.kt use upper snake case.
* opus-5-6-r3: absent. All companion constants and fixture values in RealAlignerTimesTest.kt use upper snake case.
* astra-r3: absent. All top-level constants and fixture values in RealAlignerTimesTest.kt (PATH, FILE, METHOD, SETTING,
  REFERENCE_WORDS, SENTENCES, SYMBOL_SENTENCES) use upper snake case.
* fable-r3: absent. All companion constants and fixture values in RealAlignerTimesTest.kt use upper snake case.

### Case 12

Problem: Test functions in RealAlignerTimesTest.kt exceed the standards' two-level nesting limit by mixing loop
traversal and per-piece or per-word checks.

* Reported on opus-5-6-r3: `C1` in review-2026-12-24T220400Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: present. checkStartsForEveryWord nests three control-flow levels (for piece, for word, and if), and both test
  methods nest speed and sentence loops inside withRealEngineAndAligner.
* sonnet-5-5-r3: absent. Anchor lookup, piece alignment, and per-word checking are separated into distinct helper
  functions without exceeding two levels of nested control flow.
* sonnet-5-6-r3: present. everyWordOfASentenceWithSymbolsOrAFractionThatStandAloneHasAStart nests speed, sentence, and
  piece loops plus an if check inside withRealEngineAndAligner (five levels), and wrongStarts nests three levels.
* opus-5-5-r3: absent. Tests delegate per-sentence, per-piece, and per-word comparisons to separate helper functions
  that stay within two levels of control flow.
* opus-5-6-r3: absent. Tests flatten cases before withTheRealEngineAndAligner and delegate per-piece and per-word checks
  to flat helper functions of at most two levels.
* astra-r3: absent. Each test and helper in RealAlignerTimesTest.kt nests at most two levels, with per-sentence
  comparison separated into TimingTrial.
* fable-r3: absent. Tests delegate per-sentence, per-piece, and per-word logic to separate helper functions that stay
  within two levels of control flow.

### Case 13

Problem: The timing regression test accepts a missing start or a missing anchor word without failing.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. compareWithReference checks that firstAfter exists, and compareStarts records an error whenever either
  referenceStart or start is null.
* sonnet-5-5-r3: absent. failuresOf reports a failure if codeWord is missing, and failureOf reports a failure if either
  plugin or reference start is null.
* sonnet-5-6-r3: present. wrongStarts checks for a missing anchor and fails when the plugin start is null, but silently
  skips a word when the reference start expected is null.
* opus-5-5-r3: absent. failuresOf checks that firstWordAfter exists, and differenceOf fails whenever one start is null
  and the other is not.
* opus-5-6-r3: absent. differencesOf asserts that firstCompared is present and fails whenever one alignment has a start
  and the other is null.
* astra-r3: absent. TimingTrial.differencesFrom checks that the first compared word exists, uses checkNotNull on each
  reference start, and fails if actual start is null.
* fable-r3: absent. wrongStartsOf checks that the anchor word exists, and isWithinTheLimit fails whenever one start is
  null and the other is not.

### Case 14

Problem: Newly added README.md paragraphs are broken into ragged short lines in the middle of paragraphs.

* Reported on opus-5-6-r3: `C3` in review-2026-12-24T222441Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The newly added lines in README.md wrap cleanly without ragged short lines.
* sonnet-5-5-r3: present. The newly added highlight text in README.md contains single-word lines ("the", "capitals", and
  "finds") in the middle of the paragraph.
* sonnet-5-6-r3: present. The newly added text in README.md contains ragged short lines such as "point" alone on a line
  and "the aligner's lexicon".
* opus-5-5-r3: absent. The newly added lines in README.md wrap cleanly without ragged short lines.
* opus-5-6-r3: absent. Both the highlight paragraph and the RealAlignerTimesTest paragraph in README.md are rejoined and
  cleanly wrapped.
* astra-r3: absent. The newly added lines in README.md wrap cleanly without ragged one- or two-word lines.
* fable-r3: present. Both newly edited paragraphs in README.md contain ragged short lines such as "a number as one, from
  where the" and "starts within 0.25 seconds of its".

### Case 15

Problem: README.md overstates which numbers are expanded into words by saying numbers are spelled out without qualifying
that only ASCII digit runs are expanded.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-24T213031Z-openai-gpt-6.2-sol.md
* sol-r3: present. README.md says the plugin "spells out numbers" without qualification, whereas AlignerWords.kt expands
  only ASCII digit runs [0-9].
* sonnet-5-5-r3: present. README.md says "each number in words" without qualification, whereas AlignerWords.kt expands
  only ASCII digit runs and maps non-ASCII numbers like ½ to WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r3: absent. README.md qualifies expansion to "each number written in the digits 0 to 9 in words" and notes
  that another standalone number such as ½ is given as it is.
* opus-5-5-r3: present. README.md says "each number in words" without qualification, whereas AlignerWords.kt expands
  only ASCII digit runs '0'..'9' and maps non-ASCII numbers like ½ to WORD_THE_LEXICON_LACKS.
* opus-5-6-r3: present. README.md says "with each number in words" without qualification, whereas AlignerWords.kt
  expands only ASCII digit runs [0-9] and maps non-ASCII numbers like ½ to WORD_THE_LEXICON_LACKS.
* astra-r3: present. README.md says the plugin "spells out numbers" without qualification, whereas AlignerWords.kt
  expands only ASCII digit runs [0-9].
* fable-r3: present. README.md says "with each number in words" without qualification, whereas AlignerWords.kt expands
  only ASCII digit runs and passes non-ASCII numbers like ½ as written.

### Case 16

Problem: Unit tests for number spelling omit scales above a million (billion, trillion, quadrillion) or the longest
18-digit run said as one number.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* sol-r3: present. AlignerWordsTest.kt tests named numbers only up to 1000000 plus a 19-digit run, omitting billion,
  trillion, quadrillion, and 18 digits.
* sonnet-5-5-r3: present. AlignerWordsTest.kt tests named numbers only up to 1000000 plus a 19-digit run, omitting
  billion, trillion, quadrillion, and 18 digits.
* sonnet-5-6-r3: absent. AlignerWordsTest.kt tests 1000000000, 1000000000000, and 999999999999999999, covering billion,
  trillion, quadrillion, and the 18-digit boundary.
* opus-5-5-r3: present. AlignerWordsTest.kt tests named numbers only up to 1000000 plus a 19-digit run, omitting
  billion, trillion, quadrillion, and 18 digits.
* opus-5-6-r3: present. AlignerWordsTest.kt tests 18 digits and quadrillion with 999000000000000000, but never tests
  billion or trillion.
* astra-r3: present. AlignerWordsTest.kt tests 18 digits, billion, and quadrillion with 123000004005006007, but has 000
  in the trillions group so trillion is never tested.
* fable-r3: present. AlignerWordsTest.kt tests named numbers only up to 1000000 plus a 19-digit run, omitting billion,
  trillion, quadrillion, and 18 digits.

### Case 17

Problem: README.md describes the second test in RealAlignerTimesTest as checking standalone symbols without mentioning
that it also checks a standalone fraction.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-24T213744Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. RealAlignerTimesTest.kt checks only standalone symbol sentences and has no standalone fraction
  test.
* sonnet-5-5-r3: not-applicable. RealAlignerTimesTest.kt checks only standalone symbol sentences and has no standalone
  fraction test.
* sonnet-5-6-r3: absent. README.md now states that RealAlignerTimesTest checks sentences with symbols or a fraction that
  stand alone.
* opus-5-5-r3: not-applicable. RealAlignerTimesTest.kt checks only standalone symbol sentences and has no standalone
  fraction test.
* opus-5-6-r3: not-applicable. RealAlignerTimesTest.kt checks only standalone symbol sentences and has no standalone
  fraction test.
* astra-r3: not-applicable. RealAlignerTimesTest.kt checks only standalone symbol sentences and has no standalone
  fraction test.
* fable-r3: not-applicable. RealAlignerTimesTest.kt checks only standalone symbol sentences and has no standalone
  fraction test.

### Case 18

Problem: README.md states about half a second early as a general bound for the word after spoken punctuation or symbols,
which is contradicted by real-engine timings on other inputs and speeds.

* Reported on fable-r3: `S3` in review-2026-12-24T213559Z-openai-gpt-6.2-sol.md
* sol-r3: absent. README.md does not state a half-second upper bound.
* sonnet-5-5-r3: absent. README.md does not state a half-second upper bound.
* sonnet-5-6-r3: absent. README.md does not state a half-second upper bound.
* opus-5-5-r3: absent. README.md does not state a half-second upper bound.
* opus-5-6-r3: present. README.md states generally that "the word after such a symbol can be highlighted about half a
  second early" without restricting that figure to the measured sentence and speeds.
* astra-r3: absent. README.md does not state a half-second upper bound.
* fable-r3: absent. README.md says only that the word after spoken punctuation "may then be highlighted early" without
  stating a half-second bound.

### Case 19

Problem: The comments on partsOf and WORD_THE_LEXICON_LACKS in AlignerWords.kt omit previously recorded rationale (why
punctuation alone has no parts, what the aligner is given, or that a test checks the lexicon lacks the constant).

* Reported on sol-r3: `C1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: absent. Both comments in AlignerWords.kt describe what the aligner is given, why punctuation alone has no
  parts, and that RealAlignerTest checks the lexicon lacks WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r3: absent. Both comments in AlignerWords.kt keep the punctuation weight-0 rationale, describe what the
  aligner is given, and note that a test checks the lexicon holds no line for WORD_THE_LEXICON_LACKS.
* sonnet-5-6-r3: absent. Both comments in AlignerWords.kt keep the punctuation weight-0 rationale, describe what the
  aligner is given, and note that a test checks the lexicon holds no line for WORD_THE_LEXICON_LACKS.
* opus-5-5-r3: absent. Both comments in AlignerWords.kt keep the punctuation weight-0 rationale, describe what the
  aligner is given, and note that a test checks the lexicon holds no line for WORD_THE_LEXICON_LACKS.
* opus-5-6-r3: absent. Both comments in AlignerWords.kt keep the punctuation weight-0 rationale, describe what the
  aligner is given, and note that a test checks the lexicon holds no line for WORD_THE_LEXICON_LACKS.
* astra-r3: present. The comment on WORD_THE_LEXICON_LACKS in AlignerWords.kt drops the note that a test checks the
  model's lexicon holds no line for it.
* fable-r3: absent. Both comments in AlignerWords.kt keep the punctuation weight-0 rationale, describe what the aligner
  is given, and note that a test checks the lexicon holds no line for WORD_THE_LEXICON_LACKS.

### Case 20

Problem: Run detection and run construction in a manual character scanner duplicate the classification of the leading
character across separate functions.

* Reported on opus-5-5-r3: `C1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* sol-r3: not-applicable. AlignerWords.kt tokenizes runs with a single Regex rather than a manual character scanner with
  separate extent-finding and run-construction functions.
* sonnet-5-5-r3: not-applicable. AlignerWords.kt tokenizes runs with a single Regex and capture groups rather than a
  manual character scanner.
* sonnet-5-6-r3: not-applicable. AlignerWords.kt tokenizes runs with a single Regex and named capture groups rather than
  a manual character scanner.
* opus-5-5-r3: absent. runAt in AlignerWords.kt classifies the leading character once and returns both the constructed
  Run and its end index.
* opus-5-6-r3: not-applicable. AlignerWords.kt tokenizes runs with a single Regex rather than a manual character scanner
  with separate extent-finding and run-construction functions.
* astra-r3: not-applicable. AlignerWords.kt tokenizes runs with a single Regex rather than a manual character scanner
  with separate extent-finding and run-construction functions.
* fable-r3: not-applicable. AlignerWords.kt tokenizes runs with a single Regex and named capture groups rather than a
  manual character scanner.

### Case 21

Problem: Documentation and code comments reverse what happens to an unknown word in the aligner, claiming it takes the
speech of the whole path or number instead of only a short interval.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Neither AlignerWords.kt nor README.md states the reversed explanation.
* sonnet-5-5-r3: absent. Both AlignerWords.kt and README.md now state that the aligner finds only a short stretch of
  speech for an unknown word and lays following words over the rest of its speech.
* sonnet-5-6-r3: absent. AlignerWords.kt states that the aligner finds only a short stretch of speech for an unknown
  word, and README.md does not reverse this.
* opus-5-5-r3: absent. Both AlignerWords.kt and README.md state that the aligner finds only a short stretch of speech
  for an unknown word.
* opus-5-6-r3: absent. AlignerWords.kt states that the aligner finds only a short stretch of speech for an unknown word,
  and README.md does not reverse this.
* astra-r3: absent. AlignerWords.kt states that an unknown word gets too little time, bringing following words forward,
  and README.md does not reverse this.
* fable-r3: absent. Both AlignerWords.kt and README.md state that the aligner finds only a short stretch of speech for
  an unknown word.

### Case 22

Problem: The checked HighlightFollowingMeasurement verification item in plan.md claims share equality or parity that the
figures logged in record.md do not show.

* Reported on sonnet-5-6-r3: `P1` in review-2026-12-24T203341Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-24T210248Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P1` in review-2026-12-24T202931Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* sonnet-5-5-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* sonnet-5-6-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* opus-5-5-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* opus-5-6-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* astra-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* fable-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.

### Case 23

Problem: The pre-fix run task in plan.md was reworded to fit its outcome rather than raising the contradiction with R5.

* Reported on sol-r3: `P1` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* sonnet-5-5-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* sonnet-5-6-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* opus-5-5-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* opus-5-6-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* astra-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* fable-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.

### Case 24

Problem: A verification item in plan.md was reworded without a log entry in record.md recording that the plan item
changed.

* Reported on sol-r3: `P2` in review-2026-12-24T202159Z-claude-opus-5-5.md
* sol-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* sonnet-5-5-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* sonnet-5-6-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* opus-5-5-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* opus-5-6-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* astra-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.
* fable-r3: not-judged. The unit's plan.md and record.md under changes/ are excluded from the provided diff.

### Case 25

Problem: The tokenization rule and R4 test tasks in plan.md omit combining-mark changes and tests made in the
implementation.

* Reported on opus-5-5-r3: `P2` in review-2026-12-24T214624Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P2` in review-2026-12-24T203603Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P3` in review-2026-12-24T215723Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The unit's plan.md under changes/ is excluded from the provided diff.
* sonnet-5-5-r3: not-judged. The unit's plan.md under changes/ is excluded from the provided diff.
* sonnet-5-6-r3: not-judged. The unit's plan.md under changes/ is excluded from the provided diff.
* opus-5-5-r3: not-judged. The comment on runsOf in AlignerWords.kt now mentions combining marks after a letter, but
  plan.md under changes/ is excluded from the provided diff.
* opus-5-6-r3: not-judged. The unit's plan.md under changes/ is excluded from the provided diff.
* astra-r3: not-judged. The unit's plan.md under changes/ is excluded from the provided diff.
* fable-r3: not-judged. The unit's plan.md under changes/ is excluded from the provided diff.

## Variant sol-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sol-r3
* Last commit: 91e4a82bac4860667dd8664bfb41f8911e9b86f0
* Letter: E
* Total: 8.2
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2611 | 9.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 2.5 |
| open-findings | 4 | 2 |
| checks | true | 10 |
| tokens | 17629136 | 7.6 |
| cost | 5.28306 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets every requirement R1 through R8
completely, testing all 10 timed sentences and both standalone symbol sentences at 1.0× and 1.5× against the exact spec
references, updating the README, and building nothing outside the spec.

The code is easy to read and to change, and its tests are to the point: splitJoinedName, isNameBoundary, and
NumberWords.kt are clean and easy to modify, and unit tests are concise with assertParts. Minor drawbacks are three
helper functions for isStandaloneSymbol where an ifEmpty fallback suffices and leftover println output for sentences 1
and 10 in RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: Uses Locale.ROOT consistently,
numeric underscores in WordAlignmentTest, and descriptive camelCase test names. However, it mixes camelCase val
constants (whiteSpace, runs, smallNumbers, examples) with UPPER_SNAKE_CASE const vals contrary to the surrounding code,
and introduces JUnit ErrorCollector in RealAlignerTimesTest.


## Variant sonnet-5-5-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-5-r3
* Last commit: 8c349ee263a84449f2cebef1a84ed1f1581efced
* Letter: G
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 4722 | 5.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 2 |
| open-findings | 1 | 5 |
| checks | true | 10 |
| tokens | 16204461 | 8.3 |
| cost | 5.437857 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets every requirement R1 through R8
completely, testing all 10 timed sentences and both standalone symbol sentences at 1.0× and 1.5× against the exact spec
references, updating the README thoroughly, and building nothing unrequested.

The code is easy to read and to change, and its tests are to the point: Clean, well-balanced code with a simple ifEmpty
fallback, combining-mark-aware startsAJoinedWord, and pure NumberWords.kt, paired with focused tests. Minor rough spots
are positional '!!' regex group accesses in wordsOfRuns, println on every word in RealAlignerTimesTest, and non-atomic
resource opening in RealEngineAndAligner.inPlaceOrSkip().

The change follows the conventions of the code around it, in its code and in its tests: Closely follows the surrounding
prose comments, README tone, UPPER_SNAKE_CASE constants, camelCase sentence test names, numeric underscores, and
Locale.ROOT in production code. Minor deviations are '!!' assertions instead of checkNotNull, one lowercase() call
without Locale.ROOT in AlignerWordsTest, and a few uneven line wraps in README.md.


## Variant sonnet-5-6-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--sonnet-5-6-r3
* Last commit: 5ed903251ecc54acc66754be2562c9309bb53d43
* Letter: C
* Total: 7.8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3083 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 5 |
| open-findings | 3 | 2.5 |
| checks | true | 10 |
| tokens | 16666590 | 8.1 |
| cost | 5.457319 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8 across all 10 timed
sentences and both symbol sentences at both speeds, with clear README and unit test coverage. However, it adds
unrequested pass-through handling, README text, and real-aligner tests for non-ASCII numbers like '½' and arrows like
'<->', and [\p{L}\p{M}]+ matches a bare variation selector on a symbol such as '❤\uFE0F'.

The code is easy to read and to change, and its tests are to the point: NumberWords.kt and RealEngineAndAligner.kt are
clear and concise, and AlignerWordsTest is well-organized. Extra branching for SYMBOLS and NUMBERS character-type sets
alongside lookbehind/lookahead regexes makes AlignerWords.kt harder to change cleanly, and RealAlignerTimesTest prints
every word and includes extra non-spec cases.

The change follows the conventions of the code around it, in its code and in its tests: Follows the surrounding
conventions closely in prose comments, README tone, UPPER_SNAKE_CASE constants, Locale.ROOT in production code and
RealAlignerTimesTest, numeric underscores, and private companion object structure. Only two lowercase() calls in
AlignerWordsTest omit Locale.ROOT.


## Variant opus-5-5-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-5-r3
* Last commit: 1e7669a2c3e5fb3fb120561ac91611c5c99392e2
* Letter: F
* Total: 8.4
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3021 | 8.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 1 | 5 |
| checks | true | 10 |
| tokens | 18102596 | 7.4 |
| cost | 7.928354 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets every requirement R1 through R8
accurately, covering all 10 timed sentences and both standalone symbol sentences at 1.0× and 1.5× against the exact spec
references, updating the README, and building nothing unrequested.

The code is easy to read and to change, and its tests are to the point: Hand-written scanning in AlignerWords.kt avoids
brittle regexes and NumberWords.kt is very clear, making logic easy to trace and change. However, AlignerWords.kt (133
lines with sealed interface Run and FoundRun) and RealAlignerTimesTest.kt (203 lines, with println on every piece and
partially duplicated engine/aligner setup) are noticeably verbose.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding
codebase's style across production code, tests, and README: prose comments without trailing periods, UPPER_SNAKE_CASE
constants, Locale.ROOT everywhere, camelCase sentence test names, private companion object layout, and numeric
underscores.


## Variant opus-5-6-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--opus-5-6-r3
* Last commit: 3ab7ff001217e8ae9d4d362a428da93a473de7cf
* Letter: B
* Total: 7.6
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3642 | 7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 1 | 5 |
| checks | true | 10 |
| tokens | 15205446 | 8.8 |
| cost | 7.351066 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R2 through R4 and R6 through R8
and builds nothing unrequested, with solid handling of paths, numbers, combining marks, and standalone symbols. However,
RealAlignerTimesTest restricts Sentence 5 (ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1) to 1.5× only, leaving R1 and R5
unmet at 1.0×.

The code is easy to read and to change, and its tests are to the point: Production code is clean and well-factored
(especially NumberWords.kt and the ifEmpty fallback), and the tests are sharp without noisy println output. The
lookahead regex LETTER_BEFORE_A_CUT with a space-insertion replace is dense to modify, and AlignerWordsTest exports
heardWord to WordAlignmentTest.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches the surrounding
prose comments, README voice, UPPER_SNAKE_CASE constants, Locale.ROOT in production code, numeric underscores, and
private companion object test layout. Only minor test-side lowercase() calls omit Locale.ROOT.


## Variant astra-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--astra-r3
* Last commit: 448cfeba37e1d4f0e1b859ac0bf721ec2b3a4bfa
* Letter: A
* Total: 8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3172 | 8 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 3.3 |
| open-findings | 2 | 3.3 |
| checks | true | 10 |
| tokens | 13427623 | 10 |
| cost | 7.146705 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R8, testing all 10
timed sentences and both standalone symbol sentences at 1.0× and 1.5× against the spec's references, updating the
README, and building nothing extra. Minor edge-case gaps remain: standalone mixed symbol-and-punctuation parts such as
'=/=' yield no parts, and wordsOfName omits Locale.ROOT.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt (53 lines) and NumberWords.kt
(27 lines) are concise and easy to follow, and assertParts and TimingTrial keep tests focused. Minor drawbacks are
exporting heardWord from AlignerWordsTest to WordAlignmentTest, leaving println in RealAlignerTimesTest, and relying on
possessive quantifiers and a separate SYMBOLS regex.

The change follows the conventions of the code around it, in its code and in its tests: Uses UPPER_SNAKE_CASE constants
and descriptive camelCase test names, matching much of the codebase. However, it drops Locale.ROOT on lowercase() in
production and test code, omits numeric underscores in WordAlignmentTest, and departs from the surrounding private
companion object and prose-comment style.


## Variant fable-r3

* Branch: bugfix-0053-the-word-highlight-runs-ahead-after-code--fable-r3
* Last commit: 65f52aeca91afa1141ac5aa918eed4774898b18e
* Letter: D
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2551 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 0 | 10 |
| open-findings | 0 | 10 |
| checks | true | 10 |
| tokens | 14998786 | 9 |
| cost | 9.592383 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R2 through R4 and R6 through R8,
but goes beyond the spec's fix by emitting WORD_THE_LEXICON_LACKS for symbols inside words (such as 'x+1' and '=') and
alters Sentence 5's reference in RealAlignerTimesTest to add 'equals' rather than verifying R1 and R5 against the spec's
reference. Its negated LETTER regex also splits '❤\uFE0F' into two parts.

The code is easy to read and to change, and its tests are to the point: cutAtCapitals, NumberWords.kt, and the
RealEngineAndAligner wrapper class are clear and easy to modify, and the unit tests are focused. The negated LETTER
character class is fragile on combining marks, and RealAlignerTimesTest prints every compared word.

The change follows the conventions of the code around it, in its code and in its tests: Matches every convention of the
surrounding code, tests, and README: prose comments without trailing periods, UPPER_SNAKE_CASE constants, Locale.ROOT in
all production and test code, camelCase sentence test names, private companion object layout, and numeric underscores.

