# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-6-r3, fable-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.5 | sonnet-5-6-r3, fable-r3 |
| 3 | 8.3 | sonnet-5-5-r3 |
| 4 | 8.1 | opus-5-5-r3 |
| 5 | 7.9 | opus-5-6-r3 |
| 6 | 7.5 | astra-r3 |
| 7 | 7.3 | sol-r3 |

## Without each criterion

* Without `time`: fable-r3 (differs from the recommended)
* Without `review-rounds`: sonnet-5-6-r3, fable-r3
* Without `open-findings`: sonnet-5-6-r3 (differs from the recommended)
* Without `checks`: fable-r3 (differs from the recommended)
* Without `tokens`: fable-r3 (differs from the recommended)
* Without `cost`: fable-r3 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r3 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r3
  (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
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
| 1 | yes | sonnet-5-5-r3 | sol-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 2 | yes | sonnet-5-5-r3, opus-5-5-r3, sonnet-5-6-r3, astra-r3, opus-5-6-r3, fable-r3, sol-r3 | sol-r3, opus-5-5-r3, astra-r3 |
| 3 | yes | sonnet-5-5-r3 | opus-5-5-r3, fable-r3 |
| 4 | no | sonnet-5-6-r3 | - |
| 5 | yes | sonnet-5-5-r3, opus-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, fable-r3 | - |
| 6 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 7 | yes | sonnet-5-5-r3, opus-5-5-r3, fable-r3 | sol-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3 |
| 8 | no | sonnet-5-5-r3, opus-5-5-r3, opus-5-6-r3 | - |
| 9 | no | sonnet-5-5-r3 | - |
| 10 | no | sonnet-5-5-r3 | - |
| 11 | yes | sonnet-5-5-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 12 | no | sonnet-5-5-r3 | - |
| 13 | yes | opus-5-5-r3, sol-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 14 | no | opus-5-5-r3 | fable-r3 |
| 15 | no | opus-5-5-r3, sol-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 16 | yes | sonnet-5-6-r3, fable-r3 | sonnet-5-5-r3, opus-5-5-r3 |
| 17 | no | sonnet-5-6-r3, opus-5-6-r3, sol-r3 | - |
| 18 | yes | astra-r3, sol-r3 | sol-r3 |
| 19 | no | astra-r3 | - |
| 20 | yes | opus-5-6-r3, fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 21 | yes | opus-5-6-r3, fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 22 | no | opus-5-6-r3, fable-r3 | - |
| 23 | yes | fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3 |
| 24 | no | fable-r3 | fable-r3 |
| 25 | no | fable-r3, sol-r3 | - |
| 26 | yes | sol-r3 | astra-r3 |
| 27 | no | sol-r3 | sol-r3 |

### Case 1

Problem: Checking a joined name only after splitting it at capital letters misses joined names that the voice spells
whole, such as NVMe.

* Reported on sonnet-5-5-r3: `S1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: present. wordsOfToken in AlignerWords.kt immediately splits a letter token at CAPITAL_OF_A_JOINED_NAME before
  calling wordsOfName, never checking the whole joined name.
* sonnet-5-5-r3: absent. wordsOfLetters in AlignerWords.kt checks isAskedAbout(run) and isSpelledOut(run) on the whole
  joined name before splitting at CAPITAL_OF_A_JOINED_NAME, and EspeakSpelledNamesTest covers NVMe.
* sonnet-5-6-r3: present. wordsOfToken in AlignerWords.kt immediately splits a letter token at CAPITAL_OF_A_JOINED_NAME
  before calling wordsOfName, never checking the whole joined name.
* opus-5-5-r3: present. wordsOfLetters in AlignerWords.kt immediately splits run at CAPITAL_OF_A_JOINED_NAME and never
  asks isSpelledOut about the whole joined name.
* opus-5-6-r3: present. wordsOfLetters in AlignerWords.kt immediately splits run at CAPITAL_OF_A_JOINED_NAME and never
  checks spelledLettersOf on the whole joined name.
* astra-r3: present. wordsOfLetters in AlignerWords.kt immediately splits run at CAPITAL_OF_A_JOINED_NAME and never
  checks isSpelledOut on the whole joined name.
* fable-r3: present. wordsOfLetters in AlignerWords.kt immediately splits run at CAPITAL_OF_A_JOINED_NAME and never
  checks isSpelledOut on the whole joined name.

### Case 2

Problem: A silent full stop standing alone at the end of a piece is sent to the aligner as "dot", either because a piece
edge counts as white space or because trailing white space left by sentence splitting counts as following white space.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S2` in review-2026-12-25T164751Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-25T172236Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-25T172848Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* sol-r3: present. partsOfThePiece in AlignerWords.kt checks only text.getOrNull(end)?.isWhitespace() == true; it
  excludes a bare piece edge but still sends "dot" when a sentence piece ends with trailing white space after a full
  stop.
* sonnet-5-5-r3: absent. isBlankBefore and isBlankAfter in AlignerWords.kt require both adjacent white space and
  non-blank text beyond it, handling both bare piece edges and trailing white space after a full stop.
* sonnet-5-6-r3: absent. isSpacedFromMore in AlignerWords.kt requires leading white space and at least one
  non-white-space character beyond it on both sides, excluding both bare piece edges and trailing white space.
* opus-5-5-r3: present. partsOfThePiece in AlignerWords.kt checks only whether text.codePointAt(from) is white space; it
  excludes a bare piece edge but still treats a full stop followed by trailing white space at the end of a sentence
  piece as "dot".
* opus-5-6-r3: absent. isBetweenWhiteSpace in AlignerWords.kt requires adjacent white space on both sides and a
  non-white-space character after end, excluding both bare piece edges and trailing white space.
* astra-r3: present. partsOfThePiece in AlignerWords.kt checks only text.getOrNull(end)?.isWhitespace() == true; it
  excludes a bare piece edge but still sends "dot" when sentence splitting keeps trailing white space after a terminal
  full stop.
* fable-r3: absent. partsOfThePiece in AlignerWords.kt requires index < piece.words.lastIndex as well as adjacent blank
  characters on both sides, so a dot at the end of a piece is never named even with trailing white space.

### Case 3

Problem: The regression reference for sentence 6 (Windows path with drive letter) in RealAlignerTimesTest.kt includes
the word "colon", which the engine does not receive.

* Reported on sonnet-5-5-r3: `S3` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: absent. SpokenSymbolSentences.kt gives the reference for sentence 6 as "c backslash users backslash stef
  backslash app data" without "colon".
* sonnet-5-5-r3: absent. RealAlignerTimesTest.kt gives the reference for sentence 6 as "c backslash users backslash stef
  backslash app data" without "colon".
* sonnet-5-6-r3: absent. RealAlignerTimesTest.kt gives the reference for sentence 6 as "c backslash users backslash stef
  backslash app data" without "colon".
* opus-5-5-r3: present. RealAlignerTimesTest.kt gives the reference for sentence 6 as "c colon backslash users backslash
  stef backslash app data", including "colon".
* opus-5-6-r3: absent. RealAlignerTimesTest.kt gives the reference for sentence 6 as "c backslash users backslash stef
  backslash app data" without "colon".
* astra-r3: absent. RealAlignerTimesTest.kt gives the reference for sentence 6 as "c backslash users backslash stef
  backslash app data" without "colon".
* fable-r3: present. RealAlignerTimesTest.kt gives the reference for sentence 6 as "c colon backslash users backslash
  stef backslash app data", including "colon".

### Case 4

Problem: The regression reference for sentence 6 (Windows path with drive letter) in RealAlignerTimesTest.kt omits a
spoken "colon" that the voice says.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-25T175441Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The spec symbol table states that ":" is said as nothing everywhere in the phonemes handed to the
  engine, so omitting "colon" from the sentence 6 reference does not omit a spoken word.
* sonnet-5-5-r3: absent. The spec symbol table states that ":" is said as nothing everywhere in the phonemes handed to
  the engine, so omitting "colon" from the sentence 6 reference does not omit a spoken word.
* sonnet-5-6-r3: absent. The spec symbol table states that ":" is said as nothing everywhere in the phonemes handed to
  the engine, so omitting "colon" from the sentence 6 reference does not omit a spoken word.
* opus-5-5-r3: absent. RealAlignerTimesTest.kt includes "colon" in the sentence 6 reference, and the spec symbol table
  states that ":" is said as nothing everywhere.
* opus-5-6-r3: absent. The spec symbol table states that ":" is said as nothing everywhere in the phonemes handed to the
  engine, so omitting "colon" from the sentence 6 reference does not omit a spoken word.
* astra-r3: absent. The spec symbol table states that ":" is said as nothing everywhere in the phonemes handed to the
  engine, so omitting "colon" from the sentence 6 reference does not omit a spoken word.
* fable-r3: absent. RealAlignerTimesTest.kt includes "colon" in the sentence 6 reference, and the spec symbol table
  states that ":" is said as nothing everywhere.

### Case 5

Problem: The checked measurement verification task in plan.md asks for before-and-after alignment shares for the "Spoken
symbols" section that the measurement run did not produce.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P1` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* astra-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* fable-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.

### Case 6

Problem: The first example sentence from the spec ends with a period instead of the spec's trailing comma.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Sentence 1 ends with a comma in samples/markdown-features.md and SpokenSymbolSentences.kt (which both
  test files reuse).
* sonnet-5-5-r3: present. samples/markdown-features.md and RealAlignerTimesTest.kt end sentence 1 with a comma, but
  AlignerWordsTest.kt still ends the first spec sentence with a period ("... in 16 projects.").
* sonnet-5-6-r3: absent. Sentence 1 ends with a comma in samples/markdown-features.md, RealAlignerTimesTest.kt, and
  AlignerWordsTest.kt.
* opus-5-5-r3: absent. Sentence 1 ends with a comma in samples/markdown-features.md, RealAlignerTimesTest.kt, and
  AlignerWordsTest.kt.
* opus-5-6-r3: absent. Sentence 1 ends with a comma in samples/markdown-features.md, RealAlignerTimesTest.kt, and
  AlignerWordsTest.kt.
* astra-r3: absent. Sentence 1 ends with a comma in samples/markdown-features.md and RealAlignerTimesTest.kt (which
  AlignerWordsTest.kt reuses).
* fable-r3: absent. Sentence 1 ends with a comma in samples/markdown-features.md and SpokenSymbolSentences.kt (which
  both test files reuse).

### Case 7

Problem: What counts as white space around words is maintained separately in AlignerWords.kt instead of sharing one
predicate with ReadingSegments.kt.

* Reported on sonnet-5-5-r3: `C1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `C1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C4` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: present. ReadingSegments.kt is untouched and AlignerWords.kt independently checks Char.isWhitespace() instead
  of sharing the white-space predicate in ReadingSegments.kt.
* sonnet-5-5-r3: absent. ReadingSegments.kt extracts internal fun isBlankCharacter(codePoint: Int) and both
  ReadingSegments.kt and AlignerWords.kt call it.
* sonnet-5-6-r3: present. ReadingSegments.kt is untouched and AlignerWords.kt defines a separate isWhiteSpace function duplicating Character.isWhitespace || Character.isSpaceChar.
* opus-5-5-r3: absent. ReadingSegments.kt extracts internal fun isWhiteSpaceBetweenWords(codePoint: Int) and both
  ReadingSegments.kt and AlignerWords.kt call it.
* opus-5-6-r3: present. ReadingSegments.kt is untouched and AlignerWords.kt independently checks Char.isWhitespace()
  instead of sharing the white-space predicate in ReadingSegments.kt.
* astra-r3: present. ReadingSegments.kt is untouched and AlignerWords.kt independently checks Char.isWhitespace()
  instead of sharing the white-space predicate in ReadingSegments.kt.
* fable-r3: absent. ReadingSegments.kt extracts internal fun isWhiteSpaceBetweenWords(codePoint: Int) and both
  ReadingSegments.kt and AlignerWords.kt call it.

### Case 8

Problem: The approach in plan.md still describes outdated rules, eSpeak call cost, or file scope from before review
fixes.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-25T164751Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P2` in review-2026-12-25T172133Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `P2` in review-2026-12-25T175335Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r3: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r3: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r3: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r3: not-judged. plan.md under changes/ is not included in the diff.
* astra-r3: not-judged. plan.md under changes/ is not included in the diff.
* fable-r3: not-judged. plan.md under changes/ is not included in the diff.

### Case 9

Problem: A ticked task in plan.md for SpelledNamesTest.kt lists a test that actually lives in AlignerWordsTest.kt.

* Reported on sonnet-5-5-r3: `P4` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r3: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r3: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r3: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r3: not-judged. plan.md under changes/ is not included in the diff.
* astra-r3: not-judged. plan.md under changes/ is not included in the diff.
* fable-r3: not-judged. plan.md under changes/ is not included in the diff.

### Case 10

Problem: A comment on white-space boundaries in AlignerWords.kt still states that the start and end of a piece count as
white space, contradicting the implementation.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. AlignerWords.kt has no comment claiming that the start or end of a piece counts as white space.
* sonnet-5-5-r3: absent. The comment on BetweenWhiteSpace in AlignerWords.kt states that the start and end of the piece
  are not white space, matching isBlankBefore and isBlankAfter.
* sonnet-5-6-r3: absent. The comment on WhiteSpaceAround in AlignerWords.kt states that white space at an edge of a
  piece does not count.
* opus-5-5-r3: absent. The comment on WhiteSpaceAround in AlignerWords.kt states that the start and end of the piece are
  not white space.
* opus-5-6-r3: absent. The comments on partsOfThePiece and isBetweenWhiteSpace in AlignerWords.kt explicitly exclude
  piece edges and trailing white space.
* astra-r3: absent. AlignerWords.kt has no comment claiming that the start or end of a piece counts as white space.
* fable-r3: absent. The comments on partsOfThePiece and isBlank in AlignerWords.kt state that an edge of the text is not
  blank.

### Case 11

Problem: partsOfThePiece takes a wider ReadingSegment parameter than it needs and casts piece.spoken to Words at runtime
(either unchecked or with an unreachable fallback branch) instead of letting the types carry the rule.

* Reported on sonnet-5-5-r3: `C3` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-25T171004Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C3` in review-2026-12-25T173505Z-anthropic-claude-opus-5-5.md
* sol-r3: present. partsOfThePiece in AlignerWords.kt takes ReadingSegment and checks (piece.spoken as? Words)?.text ?:
  return emptyList() at runtime.
* sonnet-5-5-r3: present. partsOfThePiece in AlignerWords.kt takes ReadingSegment and checks (piece.spoken as?
  Words)?.text at runtime with a fallback branch and test for a silence segment holding words.
* sonnet-5-6-r3: present. partsOfThePiece in AlignerWords.kt takes ReadingSegment and performs an unchecked runtime cast
  (piece.spoken as Words).text.
* opus-5-5-r3: absent. partsOfThePiece in AlignerWords.kt takes text: String and words: List<HeardWord>, and
  ReadingAloud passes the already-matched Words without any runtime cast in production code.
* opus-5-6-r3: present. partsOfThePiece in AlignerWords.kt takes ReadingSegment and performs an unchecked runtime cast
  (piece.spoken as Words).text.
* astra-r3: present. partsOfThePiece in AlignerWords.kt takes ReadingSegment and performs an unchecked runtime cast
  (piece.spoken as Words).text.
* fable-r3: present. partsOfThePiece in AlignerWords.kt takes ReadingSegment and performs an unchecked runtime cast
  (piece.spoken as Words).text.

### Case 12

Problem: A line in the header comment of RealAlignerTimesTest.kt was not re-wrapped after editing and exceeds the file's
~120-character comment width.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped within 121 characters.
* sonnet-5-5-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped at around 120 to 125
  characters.
* sonnet-5-6-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped at around 120 to 124
  characters.
* opus-5-5-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped at around 120 to 125
  characters.
* opus-5-6-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped at around 120 to 124
  characters.
* astra-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped within 116 characters.
* fable-r3: absent. All lines of the header comment in RealAlignerTimesTest.kt are wrapped at around 120 to 125
  characters.

### Case 13

Problem: The spelling probe in SpelledNames.kt joins letters with single full stops without spaces (such as E.G. or
E.G.P.), which eSpeak NG expands as an abbreviation ("for example") instead of pronouncing the letters, missing spelled
names like EG or EGP and falsely marking abbreviations like eg as spelled.

* Reported on opus-5-5-r3: `S2` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-25T172133Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* sol-r3: absent. SpelledNames.kt joins uppercase letters with doubled stops and no trailing stop ("the E..G is here"),
  avoiding the E.G. abbreviation expansion, and tests EG.
* sonnet-5-5-r3: present. SpelledNames.kt builds the probe by joining uppercase letters with single full stops and no
  spaces ("the E.G. is here").
* sonnet-5-6-r3: present. SpelledNames.kt builds the probe by joining uppercase letters with single full stops and no
  spaces ("the E.G. is here").
* opus-5-5-r3: absent. SpelledNames.kt separates dotted uppercase letters with spaces and capitalizes the following word
  ("the E. G. Is here"), avoiding the E.G. abbreviation expansion, and tests EG, EGP, and eg.
* opus-5-6-r3: present. SpelledNames.kt builds the probe by joining uppercase letters with single full stops and no
  spaces ("the E.G. is here").
* astra-r3: present. SpelledNames.kt builds the probe by appending a single full stop to each uppercase letter with no
  spaces ("the E.G. is here").
* fable-r3: present. SpelledNames.kt builds the probe by joining uppercase letters with single full stops and no spaces
  ("the E.G. is here").

### Case 14

Problem: The alignment comment in AlignerWords.kt states unconditionally that a word of punctuation only gets no parts
and is never shown, even though spoken standalone punctuation such as a slash or percent sign now gets a named part.

* Reported on opus-5-5-r3: `C2` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The comment in spokenWordsOf in AlignerWords.kt qualifies this as "Unspoken punctuation has weight 0
  in the estimate".
* sonnet-5-5-r3: absent. The comment on partsOf in AlignerWords.kt qualifies this as "A word of punctuation only that is
  not said has none".
* sonnet-5-6-r3: absent. The comment on partsOf in AlignerWords.kt qualifies this as "A word of punctuation that is not
  said has none".
* opus-5-5-r3: absent. The comment on partsOf in AlignerWords.kt distinguishes unspoken punctuation from spoken
  punctuation like a slash alone, which gets the name of its symbol.
* opus-5-6-r3: absent. The comment on partsOf in AlignerWords.kt qualifies this as "A word of punctuation that is not
  said has none".
* astra-r3: absent. The comment on partsOf in AlignerWords.kt qualifies this as "A word of silent punctuation alone".
* fable-r3: present. The comment on partsOf in AlignerWords.kt still states unconditionally "A word of punctuation only
  has none, which is also a word of weight 0 in the estimate, so that the alignment never shows it".

### Case 15

Problem: The dot rule names consecutive dots that the voice does not say (such as in "..." or "../") because a spoken
dot causes a preceding dot to be marked spoken, and omits a dot before a digit (such as ".5" or "v.2") that the voice
says.

* Reported on opus-5-5-r3: `S3` in review-2026-12-25T173505Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `S4` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* sol-r3: present. isDotSpoken in SpokenSymbols.kt propagates through nextSymbolIsSpoken for consecutive dots and
  returns false before a digit.
* sonnet-5-5-r3: present. isDotSaid in SpokenSymbols.kt returns true whenever nextIsSaid is true (emitting multiple
  "dot" words for consecutive dots like "a..b" or "../") and returns false before a number token.
* sonnet-5-6-r3: present. isDotSaid in SpokenSymbols.kt returns true whenever isNextSaid is true for consecutive dots
  and returns false when after is a number.
* opus-5-5-r3: present. isTheDotSaid in SpokenSymbols.kt propagates through isTheSymbolAfterSaid for consecutive dots
  and returns false when after is Token.Number.
* opus-5-6-r3: present. isSaidByName in SpokenSymbols.kt propagates through isNextSaid (asserting "dot dot slash
  gradlew" for "../gradlew") and returns false before a number token.
* astra-r3: present. wordsOfSymbol in SpokenSymbols.kt propagates through nextSymbolIsSaid for consecutive dots and
  returns false before a digit.
* fable-r3: present. isDotSaid in SpokenSymbols.kt propagates through isBeforeASaidSymbol (asserting "dot dot slash
  gradlew" for "../gradlew") and returns false before a digit (asserting "five" for ".5").

### Case 16

Problem: The retained unit 0053 timing test in RealAlignerTimesTest.kt still transcribes "1.13.8" as "one point thirteen
point eight" instead of "one point one three point eight".

* Reported on sonnet-5-6-r3: `S2` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S3` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: absent. RealAlignerTimesTest.kt updates the "1.13.8" reference to "one point one three point eight".
* sonnet-5-5-r3: present. RealAlignerTimesTest.kt leaves the "1.13.8" entry in REFERENCED_SENTENCES unchanged as "one
  point thirteen point eight".
* sonnet-5-6-r3: absent. RealAlignerTimesTest.kt updates the "1.13.8" reference to "one point one three point eight".
* opus-5-5-r3: present. RealAlignerTimesTest.kt leaves the "1.13.8" entry in REFERENCED_SENTENCES unchanged as "one
  point thirteen point eight".
* opus-5-6-r3: absent. RealAlignerTimesTest.kt updates the "1.13.8" reference to "one point one three point eight".
* astra-r3: absent. RealAlignerTimesTest.kt updates the "1.13.8" reference to "one point one three point eight".
* fable-r3: absent. RealAlignerTimesTest.kt updates the "1.13.8" reference to "one point one three point eight".

### Case 17

Problem: Two orchestration definitions (variants/build-opus-sol.json and variants/build-sol-opus.json) are present on
the branch outside the requirements of the unit.

* Reported on sonnet-5-6-r3: `S3` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S4` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch commit
  history.
* sonnet-5-5-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch
  commit history.
* sonnet-5-6-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch
  commit history.
* opus-5-5-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch commit
  history.
* opus-5-6-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch commit
  history.
* astra-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch commit
  history.
* fable-r3: not-judged. The diff is taken from the variant cut point and includes no variants/ files or branch commit
  history.

### Case 18

Problem: The rewrite of AlignerWords.kt deletes still-true comments explaining why the code works as it does and what
depends on other parts of the codebase (such as the file heading, why unknown words cause early alignment, why silent
punctuation gets no parts due to weight 0 in the estimate, and why non-punctuation characters such as "½" or invisible
characters fall back to WORD_THE_LEXICON_LACKS).

* Reported on astra-r3: `C1` in review-2026-12-25T171126Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: present. AlignerWords.kt restores the file heading, the unknown-word short-stretch reason, and the weight-0
  estimate comment, but still deletes the comment on spokenWordsOf explaining why non-punctuation characters such as "½"
  or an invisible character fall back to WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r3: absent. AlignerWords.kt retains the file heading, the unknown-word short-stretch reason, the weight-0
  estimate link, and the spokenWordsOf comment covering "½" and unseen characters.
* sonnet-5-6-r3: absent. AlignerWords.kt retains the file heading, the unknown-word short-stretch reason, the weight-0
  estimate link, and the spokenWordsOf comment covering "\u00BD" and unseen characters.
* opus-5-5-r3: absent. AlignerWords.kt retains the file heading, the unknown-word short-stretch reason, the weight-0
  estimate link, and the spokenWordsOf comment covering "½" and unseen characters.
* opus-5-6-r3: absent. AlignerWords.kt retains the file heading, the unknown-word short-stretch reason, the weight-0
  estimate link, and the spokenWordsOf comment covering "½" and unseen characters.
* astra-r3: absent. AlignerWords.kt retains the file heading, the unknown-word short-stretch reason, the weight-0
  estimate link, and the spokenWordsOf comment explaining why <, "½", and zero-width space keep a place.
* fable-r3: absent. AlignerWords.kt retains the file heading, the unknown-word short-stretch reason, the weight-0
  estimate link, and the wordsOfPart comment covering "½" and unseen characters.

### Case 19

Problem: The comment explaining why symbols are judged backwards sits on the single-symbol function in SpokenSymbols.kt
instead of on the reversed loop that performs the traversal.

* Reported on astra-r3: `C2` in review-2026-12-25T171126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The reverse-order comment sits directly above the reversed traversal in namesOfSymbols in
  AlignerWords.kt.
* sonnet-5-5-r3: absent. The reverse-order comment sits directly on saidSymbolsOf in SpokenSymbols.kt, which contains
  the reversed loop.
* sonnet-5-6-r3: absent. The reverse-order comment sits directly on spokenSymbolsOf in SpokenSymbols.kt, which contains
  the reversed loop.
* opus-5-5-r3: absent. The reverse-order comment sits directly on symbolsSaidOf in AlignerWords.kt, which contains the
  reversed loop.
* opus-5-6-r3: absent. The reverse-order comment sits directly on saidSymbolsOf in AlignerWords.kt, which contains the
  reversed loop.
* astra-r3: absent. The reverse-order comment sits directly above the reversed loop in spokenSymbolsOf in
  AlignerWords.kt.
* fable-r3: absent. The reverse-order comment sits directly on saidSymbolsOf in AlignerWords.kt, which contains the
  reversed loop.

### Case 20

Problem: Plurals of spelled names (such as PDFs, URLs, APIs, CPUs, IDs, IDEs, or lowercase ids) are given as one
unspelled word instead of their spelled letters without an inflected or unspoken plural "s".

* Reported on opus-5-6-r3: `S2` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-25T175335Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S4` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: present. SpelledNames.kt compares a plural directly with all letters including S and has no plural-ending
  handling, leaving spelled plurals unspelled.
* sonnet-5-5-r3: present. SpelledNames.kt compares a plural directly with all letters including S. and has no
  plural-ending handling, leaving spelled plurals unspelled.
* sonnet-5-6-r3: present. SpelledNames.kt compares a plural directly with all letters including S. and has no
  plural-ending handling, leaving spelled plurals unspelled.
* opus-5-5-r3: present. SpelledNames.kt compares a plural directly with all letters including S. and has no
  plural-ending handling, leaving spelled plurals unspelled.
* opus-5-6-r3: absent. SpelledNames.kt matches SINGULAR_OF_A_PLURAL regardless of case against PLURAL_ENDINGS and
  returns only the singular stem's letters, omitting an inflected or unspoken "s".
* astra-r3: present. SpelledNames.kt compares a plural directly with all letters including S. and has no plural-ending
  handling, leaving spelled plurals unspelled.
* fable-r3: present. SpelledNames.kt compares a plural directly with all letters including S. and has no plural-ending
  handling, leaving spelled plurals unspelled.

### Case 21

Problem: Ordinal suffixes after numbers (such as nd, rd, and th in 2nd, 3rd, and 4th) are probed alone as names and
newly spelled as separate letters instead of keeping their previous parts.

* Reported on opus-5-6-r3: `S3` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C3` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: present. AlignerWords.kt tokenizes a number and its following letters separately and probes the letter token
  alone without the preceding number, spelling ordinal suffixes such as nd, rd, and th.
* sonnet-5-5-r3: present. AlignerWords.kt tokenizes a number and its following letters separately and probes the letter
  token alone without the preceding number, spelling ordinal suffixes such as nd, rd, and th.
* sonnet-5-6-r3: present. AlignerWords.kt tokenizes a number and its following letters separately and probes the letter
  token alone without the preceding number, spelling ordinal suffixes such as nd, rd, and th.
* opus-5-5-r3: present. AlignerWords.kt tokenizes a number and its following letters separately and probes the letter
  token alone without the preceding number, spelling ordinal suffixes such as nd, rd, and th.
* opus-5-6-r3: absent. AlignerWords.kt passes the preceding number token to wordsOfLetters and SpelledNames.kt probes
  the number together with the letters, keeping ordinal suffixes unspelled while still spelling units like 10ms.
* astra-r3: present. AlignerWords.kt tokenizes a number and its following letters separately and probes the letter token
  alone without the preceding number, spelling ordinal suffixes such as nd, rd, and th.
* fable-r3: present. AlignerWords.kt tokenizes a number and its following letters separately and probes the letter token
  alone without the preceding number, spelling ordinal suffixes such as nd, rd, and th.

### Case 22

Problem: README.md groups != with >= and <= and gives the wrong pronunciation ("greater or equal") for !=.

* Reported on opus-5-6-r3: `C1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: absent. README.md mentions >=, <= and != standing alone without assigning "greater or equal" to !=.
* sonnet-5-5-r3: absent. README.md says >=, <= and != are said in one breath without assigning "greater or equal" to !=.
* sonnet-5-6-r3: absent. README.md says >=, <= and != are said in one breath without assigning "greater or equal" to !=.
* opus-5-5-r3: absent. README.md says >=, <= and != are said in one breath without assigning "greater or equal" to !=.
* opus-5-6-r3: absent. README.md separately gives "greater or equal" for >= and "not equals" for !=.
* astra-r3: absent. README.md mentions >=, <= and != standing alone without assigning "greater or equal" to !=.
* fable-r3: absent. README.md separately gives "greater or equal" for >= and "not equals" for !=.

### Case 23

Problem: An exclamation mark before a non-ASCII digit (such as fullwidth !１) is dropped instead of being given as
"exclamation".

* Reported on fable-r3: `S2` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: present. SpokenSymbols.kt checks it in '0'..'9', so ! before a non-ASCII digit is not said.
* sonnet-5-5-r3: present. SpokenSymbols.kt checks after?.kind == TokenKind.NUMBER, and TOKEN matches only ASCII digits
  0-9, so ! before a non-ASCII digit is not said.
* sonnet-5-6-r3: present. SpokenSymbols.kt checks isNumber(after) which tests only ASCII digits '0'..'9', so ! before a
  non-ASCII digit is not said.
* opus-5-5-r3: present. SpokenSymbols.kt checks after is Token.Number, and RUN_OF_LETTERS_OR_NUMBER matches only ASCII
  digits 0-9, so ! before a non-ASCII digit is not said.
* opus-5-6-r3: present. SpokenSymbols.kt checks after?.kind == TokenKind.NUMBER, and TOKEN matches only ASCII digits
  0-9, so ! before a non-ASCII digit is not said.
* astra-r3: present. SpokenSymbols.kt checks next in '0'..'9', so ! before a non-ASCII digit is not said.
* fable-r3: absent. SpokenSymbols.kt checks place.after?.isLetterOrDigit() == true, which matches Unicode non-ASCII
  digits such as U+FF11, and AlignerWordsTest covers !\uFF11.

### Case 24

Problem: For an exclamation mark followed by a non-ASCII digit (such as !１), emitting "exclamation" while dropping the
non-ASCII digit leaves the digit's speech unrepresented instead of keeping the unknown-word placeholder, making the next
word align earlier.

* Reported on fable-r3: `C2` in review-2026-12-25T182528Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Because ! is not named before a non-ASCII digit, the part produces no words and falls back to
  WORD_THE_LEXICON_LACKS instead of emitting only "exclamation".
* sonnet-5-5-r3: absent. Because ! is not named before a non-ASCII digit, the part produces no words and falls back to
  WORD_THE_LEXICON_LACKS instead of emitting only "exclamation".
* sonnet-5-6-r3: absent. Because ! is not named before a non-ASCII digit, the part produces no words and falls back to
  WORD_THE_LEXICON_LACKS instead of emitting only "exclamation".
* opus-5-5-r3: absent. Because ! is not named before a non-ASCII digit, the part produces no words and falls back to
  WORD_THE_LEXICON_LACKS instead of emitting only "exclamation".
* opus-5-6-r3: absent. Because ! is not named before a non-ASCII digit, the part produces no words and falls back to
  WORD_THE_LEXICON_LACKS instead of emitting only "exclamation".
* astra-r3: absent. Because ! is not named before a non-ASCII digit, the part produces no words and falls back to
  WORD_THE_LEXICON_LACKS instead of emitting only "exclamation".
* fable-r3: present. wordsOfPart in AlignerWords.kt emits only ["exclamation"] for !\uFF11 and drops the non-ASCII digit
  because words is non-empty, as asserted in AlignerWordsTest.kt.

### Case 25

Problem: Changes or additions made to plan.md during implementation (such as adding SpokenSymbolSentences.kt or altering
planned items) have no logged reason in record.md.

* Reported on fable-r3: `P2` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `P1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* astra-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.
* fable-r3: not-judged. plan.md and record.md under changes/ are not included in the diff.

### Case 26

Problem: New comments in Kotlin source files end with a trailing full stop, introducing a second comment style in files
whose existing comments omit trailing full stops.

* Reported on sol-r3: `C2` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: absent. None of the new comments in AlignerWords.kt, SpelledNames.kt, or SpokenSymbolSentences.kt end with a
  trailing full stop.
* sonnet-5-5-r3: absent. None of the new comments in AlignerWords.kt, ReadingSegments.kt, SpelledNames.kt, or
  SpokenSymbols.kt end with a trailing full stop.
* sonnet-5-6-r3: absent. None of the new comments in AlignerWords.kt, SpelledNames.kt, or SpokenSymbols.kt end with a
  trailing full stop.
* opus-5-5-r3: absent. None of the new comments in AlignerWords.kt, ReadingSegments.kt, SpelledNames.kt, or
  SpokenSymbols.kt end with a trailing full stop.
* opus-5-6-r3: absent. None of the new comments in AlignerWords.kt, SpelledNames.kt, or SpokenSymbols.kt end with a
  trailing full stop.
* astra-r3: present. New comments in AlignerWords.kt and SpelledNames.kt end with trailing full stops, mixing two
  comment styles in AlignerWords.kt where existing comments omit them.
* fable-r3: absent. None of the new comments in AlignerWords.kt, ReadingSegments.kt, SpelledNames.kt, or
  SpokenSymbols.kt end with a trailing full stop.

### Case 27

Problem: The test fixture RealEngineAndAligner.kt duplicates how KokoroSpeechEngine constructs PhonemeRows solely for
diagnostic printing.

* Reported on sol-r3: `C3` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: present. RealEngineAndAligner.kt constructs
  PhonemeRows(tokenCodePointsOf(Files.readAllLines(speechFolder.resolve(TOKENS_FILE_NAME))),
  EspeakPhonemes::sentencesOf) for diagnostic printing in RealAlignerTimesTest.kt.
* sonnet-5-5-r3: not-applicable. RealEngineAndAligner.kt is unchanged and does not add diagnostic phoneme-row printing.
* sonnet-5-6-r3: not-applicable. RealEngineAndAligner.kt is unchanged and does not add diagnostic phoneme-row printing.
* opus-5-5-r3: not-applicable. RealEngineAndAligner.kt adds only partsOfThePieceOfWords and does not add diagnostic
  phoneme-row printing.
* opus-5-6-r3: not-applicable. RealEngineAndAligner.kt is unchanged and does not add diagnostic phoneme-row printing.
* astra-r3: not-applicable. RealEngineAndAligner.kt is unchanged and does not add diagnostic phoneme-row printing.
* fable-r3: not-applicable. RealEngineAndAligner.kt is unchanged and does not add diagnostic phoneme-row printing.

## Variant sol-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r3
* Last commit: 19dc2ad0f82f3615baa8aa1c8334884558be1304
* Letter: G
* Total: 7.3
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2802 | 8.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 30750869 | 5.9 |
| cost | 7.050198 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R11 and avoids the E.G.
expansion issue via double stops, but partsOfThePiece mishandles a lone full stop followed by trailing white space at a
piece boundary and double stops omit a trailing dot for names ending in A. It also adds unasked-for phoneme-printing
diagnostics to RealEngineAndAligner and RealAlignerTimesTest.

The code is easy to read and to change, and its tests are to the point: Core logic is fairly compact, but readability
and maintainability are hurt by leftover debug plumbing (phonemeRows and println in comparedWordsOf, plus unused
reference alignments in wordsWithoutAStartOf), a brittle index == 6 override coupling SPOKEN_SYMBOL_SENTENCES to
SYMBOL_REFERENCES, and untyped string tokens.

The change follows the conventions of the code around it, in its code and in its tests: Matches comment punctuation,
test naming, sorted imports and Markdown wrapping, but omits top-of-file comments on SpelledNames.kt and
SpokenSymbols.kt, uses unnamed function types, mixes raw Unicode literals with Unicode escapes, places spelledNames
under an unrelated comment in SpeechStandIns.kt and leaves debug println calls in tests.


## Variant sonnet-5-5-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r3
* Last commit: 37ca71d28c1fe6895791ae5b257b9abdf91f2cae
* Letter: A
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3682 | 6.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 25814255 | 7 |
| cost | 6.860917 | 9.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R11 with all symbol
rules, pair exceptions, eSpeak spelling (including whole joined names such as NVMe), README updates, sample sentences
and tests. Minor gaps are that isSpelledOut does not guard empty or single-letter inputs itself, joining letters
directly with dots (E.G.) misclassifies abbreviations in eSpeak, and partsOfThePiece adds unasked-for handling and a
test for non-Words segments holding words.

The code is easy to read and to change, and its tests are to the point: Cleanly splits AlignerWords, SpokenSymbols and
SpelledNames with typed TokenKind, named regex groups and shared isBlankCharacter. Minor drawbacks are substring
allocations in isBlankBefore and isBlankAfter, flattened word boundaries in the 8-sentence unit test, and ragged line
wrapping in README.md and samples/markdown-features.md.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding Kotlin
style closely in top-of-file comments, comments without trailing full stops, named function-type parameters, Unicode
escapes, Locale.ROOT, sorted imports and test naming. The main lapse is ragged Markdown line wrapping with single-word
orphan lines in README.md and samples/markdown-features.md.


## Variant sonnet-5-6-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r3
* Last commit: 1d18c7ad9b705bec91a84a056e04a5f2342afbb6
* Letter: C
* Total: 8.5
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3262 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 19562168 | 9.3 |
| cost | 6.257435 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R11 cleanly with
nothing unasked-for built, including handling trailing white space after a lone full stop at a piece boundary. Minor
gaps are that isSpelledOut lacks its own guard for single-letter or empty inputs, joining letters directly with dots
(E.G.) misclassifies abbreviations in eSpeak, and partsOf filters empty split parts before computing edge white space.

The code is easy to read and to change, and its tests are to the point: Concise, readable separation into AlignerWords,
SpokenSymbols and SpelledNames with focused tests covering piece-boundary dots, symbols, pairs and eSpeak names. Minor
weaknesses are reversed-prefix substring allocations per word, duplicated white-space checking, stringly-typed token
classification, and flattened word boundaries in the 8-sentence unit test.

The change follows the conventions of the code around it, in its code and in its tests: Follows the repo's comment
style, file headers, named function-type parameters, Unicode escapes, Locale.ROOT and test structure well. Only small
slips appear: an unsorted import in SpeechService.kt, stray double parentheses in AlignerWordsTest.kt and one ragged
wrapped line in README.md.


## Variant opus-5-5-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r3
* Last commit: b7bbcdf39f7211f401556bd0e7dc141bee83a484
* Letter: B
* Total: 8.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3891 | 6.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 33061597 | 5.5 |
| cost | 12.971465 | 4.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R11 with nothing
unasked-for built and the strongest SpelledNames logic, handling RAM, SHA, MFA, URL, EG and eg accurately. However,
partsOfThePiece checks only for a space after a word without checking whether text follows, so a standalone full stop
followed by trailing white space at a piece end (as in "Use red . blue here.") is wrongly given as "dot".

The code is easy to read and to change, and its tests are to the point: Well-factored design using a sealed Token
hierarchy, narrow parameters on partsOfThePiece and shared isWhiteSpaceBetweenWords. Tests are focused and thorough,
verifying per-word parts on all eight spec sentences and real eSpeak edge cases in EspeakSpelledNamesTest and
SpelledNamesTest.

The change follows the conventions of the code around it, in its code and in its tests: Consistently matches the
codebase's comment style without trailing periods, top-of-file descriptions, prose voice, named function-type
parameters, sorted imports, test class structure and cleanly wrapped Markdown in README.md and
samples/markdown-features.md.


## Variant opus-5-6-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r3
* Last commit: 43db5d8eb7913f6ebcd050f533e5c47cdabb8a98
* Letter: E
* Total: 7.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3061 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 20361442 | 8.9 |
| cost | 9.70491 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Covers R1 through R11 including
piece-end trailing white space for lone dots, but builds two substantial features the spec does not ask for:
plural-ending stripping (changing URLs from unit 0053 by dropping its s) and number-prefixed name lookup (10ms, 2nd),
expanding the callback contract across ReadingAloud, SpeechService and SpeechStandIns.

The code is easy to read and to change, and its tests are to the point: Cleanly structured with TokenKind, clear naming
and thorough per-word unit tests, but harder to read and maintain than needed because of the extra plural-matching and
number-prefix machinery, numeric regex group indices and ragged Markdown wrapping in README.md.

The change follows the conventions of the code around it, in its code and in its tests: Follows the surrounding comment
style without trailing periods, file headers, named function-type parameters, Locale.ROOT and test structure well. Minor
lapses are ragged wrapping in README.md, an unsorted import in SpeechService.kt and mixing raw Unicode characters in
main code with Unicode escapes in tests.


## Variant astra-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r3
* Last commit: 6e408cd9295f901edac6b47272351754964e1e2a
* Letter: D
* Total: 7.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2421 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 9 | 6 |
| checks | true | 10 |
| tokens | 18139452 | 10 |
| cost | 8.828824 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R11 with nothing
unasked-for built, but has two concrete defects: wordsOfLetters calls it.lowercase() without Locale.ROOT (breaking I in
Turkish locale), and partsOfThePiece treats trailing white space at a piece end as white space after a lone full stop.
Joining letters directly with dots (E.G.) also misclassifies eSpeak abbreviations.

The code is easy to read and to change, and its tests are to the point: Production code is short and direct and unit
tests check per-word outputs on all eight spec sentences. Readability and modularity are weakened by stringly-typed
token checks, coupling AlignerWordsTest to RealAlignerTimesTest.spokenSymbolSentences, and reusing REFERENCED_SENTENCES
by numeric index in SYMBOL_REFERENCES.

The change follows the conventions of the code around it, in its code and in its tests: Diverges noticeably from the
surrounding style: comments end with periods, SpelledNames.kt and SpokenSymbols.kt lack top-of-file comments, function
types omit parameter names, raw Unicode literals and triple-quoted strings mix with existing escapes, new test classes
omit the blank line after the opening brace, and RealAlignerTimesTest exposes a camelCase companion property.


## Variant fable-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r3
* Last commit: e706598246f86f99616879cda304dcef4f8017b5
* Letter: F
* Total: 8.5
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3792 | 6.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 30285275 | 6 |
| cost | 16.253574 | 3.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets R1 through R11 thoroughly with
nothing unasked-for built, guarding isSpelledOut, checking piece-end dots with index < piece.words.lastIndex, using
Locale.ROOT everywhere and verifying textsMade in ReadingAloudHeardTest. Only minor edge cases remain: eSpeak expanding
joined E.G. as an abbreviation and a single betweenWhiteSpace flag for asymmetric multi-part words.

The code is easy to read and to change, and its tests are to the point: Very clear, modular code with SymbolPlace making
symbol-context rules explicit, named regex groups, a boundary check in partsOfThePiece, shared isWhiteSpaceBetweenWords
and a dedicated SpokenSymbolSentences file for tests. Tests are crisp, focused and verify per-word parts across all
eight spec sentences.

The change follows the conventions of the code around it, in its code and in its tests: Consistently follows the
codebase's conventions across every Kotlin file: top-of-file comments, no trailing periods on comments, matching prose
voice, named function-type parameters, Unicode escapes throughout, sorted imports and standard test layout, with only
two minor ragged wraps in README.md.

