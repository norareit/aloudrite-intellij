# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: opus-5-6-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.5 | opus-5-6-r3 |
| 2 | 8.4 | sonnet-5-6-r3 |
| 3 | 8.3 | astra-r3, fable-r3 |
| 5 | 8.1 | sonnet-5-5-r3, opus-5-5-r3 |
| 7 | 8 | sol-r3 |

## Without each criterion

* Without `time`: sonnet-5-6-r3, opus-5-6-r3 (differs from the recommended)
* Without `review-rounds`: opus-5-6-r3
* Without `open-findings`: sonnet-5-6-r3 (differs from the recommended)
* Without `checks`: opus-5-6-r3
* Without `tokens`: opus-5-6-r3
* Without `cost`: opus-5-6-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r3, opus-5-6-r3
  (differs from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: opus-5-6-r3
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r3,
  opus-5-6-r3 (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r3.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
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
| 2 | yes | sonnet-5-5-r3, sonnet-5-6-r3, fable-r3, opus-5-6-r3, opus-5-5-r3, astra-r3, sol-r3 | sol-r3, opus-5-5-r3, astra-r3 |
| 3 | yes | sonnet-5-5-r3 | opus-5-5-r3, fable-r3 |
| 4 | yes | sonnet-5-5-r3, sonnet-5-6-r3, fable-r3, opus-5-6-r3, opus-5-5-r3 | - |
| 5 | no | sonnet-5-5-r3 | - |
| 6 | yes | sonnet-5-5-r3, fable-r3, opus-5-5-r3 | sonnet-5-6-r3 |
| 7 | no | sonnet-5-5-r3, opus-5-6-r3 | - |
| 8 | no | sonnet-5-5-r3 | - |
| 9 | no | sonnet-5-5-r3 | - |
| 10 | yes | sonnet-5-5-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 11 | no | sonnet-5-5-r3 | - |
| 12 | yes | sonnet-5-6-r3, fable-r3 | sonnet-5-5-r3, opus-5-5-r3 |
| 13 | no | sonnet-5-6-r3, opus-5-6-r3, sol-r3 | - |
| 14 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3 |
| 15 | yes | fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3 |
| 16 | no | fable-r3, opus-5-6-r3 | - |
| 17 | no | fable-r3 | fable-r3 |
| 18 | yes | fable-r3, opus-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 19 | no | fable-r3, sol-r3 | - |
| 20 | yes | fable-r3, opus-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 21 | yes | opus-5-5-r3, sol-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 22 | no | opus-5-5-r3 | fable-r3 |
| 23 | no | opus-5-5-r3 | - |
| 24 | no | opus-5-5-r3, sol-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 25 | yes | astra-r3, sol-r3 | - |
| 26 | no | astra-r3 | - |
| 27 | yes | sol-r3 | astra-r3 |
| 28 | no | sol-r3 | sol-r3 |

### Case 1

Problem: Splitting a joined name at capitals before checking its pronunciation misses names spelled as a whole, such as
NVMe.

* Reported on sonnet-5-5-r3: `S1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: present. wordsOfToken splits before wordsOfName, and the test explicitly checks pronunciation after splitting.
* sonnet-5-5-r3: absent. wordsOfLetters probes the whole run before falling back to its pieces. The real pronunciation
  test expects n v m e for NVMe.
* sonnet-5-6-r3: present. wordsOfToken splits at CAPITAL_OF_A_JOINED_NAME before wordsOfName probes each piece, so it
  never probes NVMe.
* opus-5-5-r3: present. wordsOfLetters calls the pronunciation check only on the pieces returned by the capital split.
* opus-5-6-r3: present. wordsOfLetters splits before calling spelledLettersOf. The number prefix and plural handling do
  not restore the whole joined name.
* astra-r3: present. wordsOfLetters splits first and asks only about each resulting name, not NVMe as written.
* fable-r3: present. wordsOfLetters splits the run before calling isSpelledOut, asking about NV and Me independently.

### Case 2

Problem: A standalone full stop at the end of a spoken piece is given as dot when the boundary itself or only trailing
separator space supplies the apparent right-hand white space.

* Reported on sonnet-5-5-r3: `S2` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S2` in review-2026-12-25T164751Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-25T172236Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-25T172848Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* sol-r3: present. The immediate neighbors in 'use . ' are both whitespace. The end-of-piece test covers a missing
  neighbor but not a retained separator.
* sonnet-5-5-r3: absent. isBlankAfter requires an actual blank and nonblank text beyond it. Tests cover both The result
  . and a following sentence.
* sonnet-5-6-r3: absent. isSpacedFromMore rejects an empty suffix and an all-white-space suffix, preserving the interior
  dot only.
* opus-5-5-r3: present. WhiteSpaceAround rejects a missing neighbor but checks only the adjacent character. A piece
  ending in 'Use . ' still supplies two true flags.
* opus-5-6-r3: absent. isBetweenWhiteSpace requires an adjacent space and a later nonblank character in the same piece.
* astra-r3: present. Both getOrNull checks succeed in a piece ending in 'name . '. There is no test for content beyond
  the trailing space.
* fable-r3: absent. partsOfThePiece requires index < piece.words.lastIndex, so the final word cannot qualify even when
  the cutter keeps a space.

### Case 3

Problem: The hand-written timing reference for the Windows path in sentence 6 inserts colon between the drive letter and
backslash even though the symbol table treats the colon as silent.

* Reported on sonnet-5-5-r3: `S3` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The shared sentence fixture places backslash directly after c.
* sonnet-5-5-r3: absent. The sentence 6 timing mapping starts with c backslash users.
* sonnet-5-6-r3: absent. RealAlignerTimesTest maps the drive directly to c backslash, without colon.
* opus-5-5-r3: present. RealAlignerTimesTest explicitly adds colon after c, although the parts test expects c backslash.
* opus-5-6-r3: absent. The Windows-path reference starts with c backslash users and has no colon token.
* astra-r3: absent. The raw-string path in SYMBOL_REFERENCES maps to c backslash users.
* fable-r3: present. The timing mapping starts with c colon backslash users, unlike the expected production parts in
  AlignerWordsTest.

### Case 4

Problem: The plan marks the before-and-after alignment shares for the new sample section complete although the
measurement excluded its sentences and the reported checks did not supply those shares.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P1` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `P1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The timing tests do not establish which shares were required, measured or logged.
* sonnet-5-5-r3: not-judged. The diff excludes the verification checklist and the record of measured shares.
* sonnet-5-6-r3: not-judged. Neither the checked task nor the measurement results are in the diff.
* opus-5-5-r3: not-judged. Changes to the measurement caller do not show the plan or which section shares were recorded.
* opus-5-6-r3: not-judged. The diff does not show the final verification task or the output of the measurement.
* astra-r3: not-judged. The diff contains neither the checklist nor the results of any separate measurement run.
* fable-r3: not-judged. The plan and record needed to compare promised and reported shares are excluded.

### Case 5

Problem: The first listening example and its real timing fixture end with a period instead of the comma in the approved
sentence.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The listening example and the shared research-path reference both end in a comma.
* sonnet-5-5-r3: absent. Both the sample and SYMBOL_SENTENCES end in '16 projects,'. A separate parts-only example ends
  in a period.
* sonnet-5-6-r3: absent. The sample and the first spoken-symbol timing sentence both retain the comma.
* opus-5-5-r3: absent. The first sample paragraph and SENTENCES_WITH_SPOKEN_SYMBOLS both keep the comma.
* opus-5-6-r3: absent. The sample and RealAlignerTimesTest both use '16 projects,'.
* astra-r3: absent. The sample has the comma and SYMBOL_REFERENCES reuses REFERENCED_SENTENCES[0], which also has it.
* fable-r3: absent. The sample and the shared SpokenSymbolSentences text both end in 'projects,'.

### Case 6

Problem: Alignment maintains a second copy of the Unicode white-space classification used to cut words, so the two
definitions can diverge.

* Reported on sonnet-5-5-r3: `C1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C4` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* sol-r3: absent. WhiteSpaceAround is populated with standard isWhitespace calls, not a local copy of the two
  classification tests.
* sonnet-5-5-r3: absent. ReadingSegments and the before/after checks all call the extracted isBlankCharacter.
* sonnet-5-6-r3: present. AlignerWords defines its own isWhiteSpace as Character.isWhitespace || Character.isSpaceChar, the same predicate shown in the common ReadingSegments base. It does not share it.
* opus-5-5-r3: absent. The word cutter and alignment both use the extracted isWhiteSpaceBetweenWords predicate.
* opus-5-6-r3: absent. isBetweenWhiteSpace uses Kotlin Char.isWhitespace rather than maintaining another copy of the two
  Java classification tests.
* astra-r3: absent. The neighbor checks use the standard Char.isWhitespace operation without defining another Unicode
  predicate.
* fable-r3: absent. Both segmentation and isBlank call isWhiteSpaceBetweenWords in ReadingSegments.

### Case 7

Problem: The plan still describes a piece edge as white space after the rule changed, and where whole-name probing was
added it still describes splitting first.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-25T164751Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `P2` in review-2026-12-25T175335Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The final plan's definition of white space is not in the material.
* sonnet-5-5-r3: not-judged. The implementation shows both rules, but the final approach in plan.md is excluded.
* sonnet-5-6-r3: not-judged. The edge predicate is visible but the plan describing it is not.
* opus-5-5-r3: not-judged. The actual neighbor tests do not show what the final plan says.
* opus-5-6-r3: not-judged. The code rejects terminal spaces, but the plan's description is outside the diff.
* astra-r3: not-judged. No plan is supplied for comparison with the edge checks.
* fable-r3: not-judged. The diff omits the plan text needed to check the boundary description.

### Case 8

Problem: The checked plan puts the test for skipping one-letter and nonletter names in SpelledNamesTest although the
check is exercised in AlignerWordsTest.

* Reported on sonnet-5-5-r3: `P4` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The unit's checklist is outside the diff, so its account of the tests cannot be checked.
* sonnet-5-5-r3: not-judged. The test is visible in AlignerWordsTest, but the final task describing its location is
  omitted.
* sonnet-5-6-r3: not-judged. The test files are shown but the checked plan is not.
* opus-5-5-r3: not-judged. The test locations are visible but the plan's file assignments are not.
* opus-5-6-r3: not-judged. No plan is available to compare with the spelling eligibility tests.
* astra-r3: not-judged. The test code does not establish what the plan promised for each file.
* fable-r3: not-judged. The diff shows coverage in both test files but not the wording of the plan.

### Case 9

Problem: The comment on the white-space context type says a piece boundary counts as white space, contradicting the
neighbor checks.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. WhiteSpaceAround has no comment claiming that missing neighbors count as spaces.
* sonnet-5-5-r3: absent. BetweenWhiteSpace now explicitly says the start and end are not white space.
* sonnet-5-6-r3: absent. WhiteSpaceAround says white space at a piece edge does not count.
* opus-5-5-r3: absent. WhiteSpaceAround explicitly excludes the start and end of the piece.
* opus-5-6-r3: not-applicable. The code passes a Boolean from isBetweenWhiteSpace rather than defining a context class.
* astra-r3: not-applicable. The implementation computes a local Boolean and has no white-space context class.
* fable-r3: not-applicable. There is no before/after context type. A Boolean and isBlank supply the rule.

### Case 10

Problem: The production partsOfThePiece accepts a segment that can contain silence and checks for Words at runtime,
risking a cast failure or adding a fallback for an impossible alignment input.

* Reported on sonnet-5-5-r3: `C3` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-25T171004Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C3` in review-2026-12-25T173505Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The helper accepts ReadingSegment and uses as? Words with an empty-list fallback instead of requiring
  word text at the call boundary.
* sonnet-5-5-r3: present. The safe cast still takes ReadingSegment and maps words with both flags false on silence. A
  test constructs silence with a word to exercise this branch.
* sonnet-5-6-r3: present. partsOfThePiece accepts ReadingSegment and immediately reads (piece.spoken as Words).text.
* opus-5-5-r3: absent. Production passes the matched Words through alignThePiece and supplies text and List<HeardWord>
  to partsOfThePiece. Only a test adapter casts.
* opus-5-6-r3: present. The empty-list guard is followed by a runtime cast from the unrestricted segment to Words.
* astra-r3: present. The production helper accepts any ReadingSegment and casts its spoken part to Words without a type
  guarantee.
* fable-r3: present. Returning early for empty words does not narrow the spoken type. The function still casts
  piece.spoken as Words.

### Case 11

Problem: The RealAlignerTimesTest header has a single unwrapped line far longer than the surrounding comment.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The updated header stays within 122 characters per line.
* sonnet-5-5-r3: absent. The expanded header is reflowed, with a longest line of 125 characters rather than 194.
* sonnet-5-6-r3: absent. The wrapped header lines are at most 123 characters.
* opus-5-5-r3: absent. The header keeps the existing line lengths, with a maximum of 125 characters.
* opus-5-6-r3: absent. The timing-test header is wrapped to at most 125 characters.
* astra-r3: absent. The short replacement line fits the surrounding header, whose longest line is 122 characters.
* fable-r3: absent. The new header spans several lines of at most 127 characters.

### Case 12

Problem: The retained unit 0053 timing reference for 1.13.8 uses thirteen instead of the spoken digits one three,
duplicating the production number expansion.

* Reported on sonnet-5-6-r3: `S2` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S3` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The changed 0053 reference reads one point one three point eight.
* sonnet-5-5-r3: present. The timing diff skips the version mapping at base lines 142-148. The common base shown in the
  other diffs uses one point thirteen point eight.
* sonnet-5-6-r3: absent. The timing reference changes thirteen to one three while the production parts test retains
  thirteen.
* opus-5-5-r3: present. The timing edits jump from the agentrite.json example to base line 149, leaving the common
  base's thirteen mapping untouched.
* opus-5-6-r3: absent. The unit 0053 mapping explicitly replaces thirteen with one three.
* astra-r3: absent. The reference for version 1.13.8 now spells the middle digits separately.
* fable-r3: absent. RealAlignerTimesTest now maps 1.13.8 to one point one three point eight.

### Case 13

Problem: The change includes two variant-run configuration files unrelated to the speech fix or any spec requirement.

* Reported on sonnet-5-6-r3: `S3` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S4` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: absent. The diff shows no variant-run definitions, irrespective of how earlier setup was logged.
* sonnet-5-5-r3: absent. The supplied diff includes no files under variants/.
* sonnet-5-6-r3: absent. Neither reported build definition appears in the supplied diff from the cut point.
* opus-5-5-r3: absent. The diff has no changes under variants/.
* opus-5-6-r3: absent. The supplied change contains neither of the two runner JSON files.
* astra-r3: absent. Neither runner definition is part of the supplied change.
* fable-r3: absent. No variant configurations are added or modified by this diff.

### Case 14

Problem: The sentence 6 timing reference omits the word colon after the drive letter, which the omission finding
expected from the direct pronunciation probe.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-25T175441Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The shared timing reference starts with c backslash users and leaves out colon.
* sonnet-5-5-r3: present. The timing reference says c backslash users, omitting colon as in the spec table.
* sonnet-5-6-r3: present. The reference still goes directly from c to backslash. This is the reported omission,
  regardless of whether the probe matched engine input.
* opus-5-5-r3: absent. The hand-written reference includes colon immediately after the drive letter.
* opus-5-6-r3: present. The reference contains c backslash, with no colon token between them.
* astra-r3: present. The path mapping in SYMBOL_REFERENCES omits colon between c and backslash.
* fable-r3: absent. The timing reference explicitly says c colon backslash users.

### Case 15

Problem: The exclamation mark before a non-ASCII digit such as fullwidth １ is dropped because the digit check is
ASCII-only.

* Reported on fable-r3: `S2` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: present. spokenSymbolAt uses isLetter or the explicit ASCII range '0'..'9' after !.
* sonnet-5-5-r3: present. The ! rule accepts only LETTERS or NUMBER, and DIGITS recognizes only [0-9]. Fullwidth １
  becomes a symbol.
* sonnet-5-6-r3: present. The ! rule calls isNumber, which tests the first character against '0'..'9'.
* opus-5-5-r3: present. The ! rule requires Token.Letters or Token.Number, and only a run starting in '0'..'9' becomes
  Token.Number.
* opus-5-6-r3: present. The ! rule requires a letter or number token. The number regex only admits ASCII digits.
* astra-r3: present. wordsOfSymbol tests next in '0'..'9' for nonletters after !.
* fable-r3: absent. The ! rule uses isLetterOrDigit and the regression explicitly expects exclamation before U+FF11.

### Case 16

Problem: The README groups all three comparison operators under greater or equal, misdescribing the pronunciation of !=.

* Reported on fable-r3: `C1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The README does not say that the three pairs are pronounced greater or equal.
* sonnet-5-5-r3: absent. The README says the pairs are spoken in one breath without assigning them a common
  pronunciation.
* sonnet-5-6-r3: absent. The README groups their lexicon treatment and breath, not their spoken words.
* opus-5-5-r3: absent. The README states the shared one-breath treatment without claiming identical pronunciations.
* opus-5-6-r3: absent. The README now identifies not equals separately from greater or equal.
* astra-r3: absent. The README groups only the standalone pairs' unknown-word treatment.
* fable-r3: absent. The README explicitly gives greater or equal for >= and not equals for !=.

### Case 17

Problem: Naming ! before a non-ASCII digit suppresses the previous unknown-word fallback, leaving only exclamation and
no alignment part for the spoken digit.

* Reported on fable-r3: `C2` in review-2026-12-25T182528Z-openai-gpt-6.2-sol.md
* sol-r3: absent. No exclamation part is emitted for !１ and words.ifEmpty retains the unknown word for the whole part.
* sonnet-5-5-r3: absent. Neither token in !１ is named, so the nonpunctuation digit triggers the whole-part unknown-word
  fallback.
* sonnet-5-6-r3: absent. The ASCII-only ! rule leaves the words empty for !１, preserving the placeholder rather than
  replacing it with exclamation.
* opus-5-5-r3: absent. The two symbols in !１ produce no names. The part is not all punctuation, so it still receives the
  placeholder.
* opus-5-6-r3: absent. The fullwidth digit does not trigger the ! rule, so words.ifEmpty keeps the unknown-word part.
* astra-r3: absent. The ! rule does not name this mark before a fullwidth digit, so the empty-words fallback still
  applies.
* fable-r3: present. The test expects only exclamation for !１. The digit is not an ASCII number and wordsOfPart returns
  the nonempty list before the fallback.

### Case 18

Problem: A spelled initialism with a plural ending is treated as one word or given an extra letter s because the
comparison does not distinguish inflection or a silent ending from the spoken letter, including in lowercase names.

* Reported on fable-r3: `S4` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-25T175335Z-openai-gpt-6.2-sol.md
* sol-r3: present. The doubled-stop probe includes the final S, with no way to match an inflected or silent ending and
  emit only the stem.
* sonnet-5-5-r3: present. The comparison includes every letter of PDFs, including S. Neither the whole-name check nor
  the split handles a plural ending.
* sonnet-5-6-r3: present. The capital split keeps plural s attached and the comparison requires the pronunciation of
  every dotted letter, including S.
* opus-5-5-r3: present. Spacing the letters prevents abbreviation expansion but still requires a spoken S for PDFs.
  There is no stem or ending comparison.
* opus-5-6-r3: absent. spelledLettersOf tries the whole spelling and then the stem with s, z, ɪz or no sound, without an
  uppercase guard. Tests check PDFs, IDs, ids and pdfs.
* astra-r3: present. The probe appends a dot to every character of the plural, and wordsOfLetters can only emit all
  letters or the intact name.
* fable-r3: present. The comparison for APIs or URLs still includes a final S. There is no comparison against the
  spelled stem with an inflection.

### Case 19

Problem: Implementation-time plan changes, including adding the shared SpokenSymbolSentences fixture, lack a logged
explanation of the work and its reason.

* Reported on fable-r3: `P2` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `P1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: not-judged. The fixture and WhiteSpaceAround appear in the diff, but the README commit point and the reasons
  logged for plan changes do not.
* sonnet-5-5-r3: not-judged. The change history of the plan and the log of its amendments are not supplied.
* sonnet-5-6-r3: not-judged. The diff cannot show whether implementation-time plan changes were logged.
* opus-5-5-r3: not-judged. The code shows the files built, not whether any plan revisions were explained.
* opus-5-6-r3: not-judged. The plan and the required record of changes are not in the supplied diff.
* astra-r3: not-judged. Neither the plan revisions nor the log entries are available for inspection.
* fable-r3: not-judged. SpokenSymbolSentences is added, but the plan and the record explaining the addition are
  excluded.

### Case 20

Problem: Ordinal suffixes such as nd, rd and th are probed without their numbers and newly split into letter names
instead of retaining the earlier parts.

* Reported on fable-r3: `C3` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r3: `S3` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* sol-r3: present. wordsOfToken invokes wordsOfName on each letter run with no previous-number context.
* sonnet-5-5-r3: present. wordsOfToken passes just the letters to wordsOfLetters. The eligible nd token in 2nd is probed
  on its own.
* sonnet-5-6-r3: present. The number and its suffix are separate tokens and wordsOfName asks about the suffix without
  the preceding number.
* opus-5-5-r3: present. Token.Letters is checked without the preceding Token.Number, so the pronunciation is for nd
  alone rather than 2nd.
* opus-5-6-r3: absent. numberBefore is included in both phoneme probes. Tests preserve two nd, three rd and twenty four
  th while still spelling a unit.
* astra-r3: present. The numeric token is expanded independently and the following suffix goes through canBeSpelled and
  isSpelledOut without its digits.
* fable-r3: present. wordsOfLetters gets only token.text, so 2nd still asks how nd is said between lowercase words.

### Case 21

Problem: The spelling probe can expand a dotted abbreviation instead of pronouncing individual letters, missing spelled
EG or EGP and potentially classifying the expansion of lowercase eg as spelling.

* Reported on opus-5-5-r3: `S2` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-25T172133Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S2` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The comparison joins letters with double stops and no trailing stop, giving E..G rather than E.G. A
  real Markdown test expects e g.
* sonnet-5-5-r3: present. lettersOf concatenates uppercase letters each followed by a single stop, making E.G. the sole
  comparison for EG and eg.
* sonnet-5-6-r3: present. The uppercase map appends a stop per letter and joins without spaces. The detector trusts
  equality to E.G. alone.
* opus-5-5-r3: absent. The only comparison uses separated letters such as E. G. Is here. Real pronunciation tests cover
  both EG and EGP as spelled and eg as unspelled.
* opus-5-6-r3: present. asLetters produces E.G. and the only additional comparison is for plurals, not abbreviation
  expansions.
* astra-r3: present. The builder appends a single period to each uppercase character without spaces, and pronunciation
  equality is the sole test.
* fable-r3: present. The comparison uses consecutive uppercase letters with one stop after each, so the reference for EG
  is the abbreviation E.G.

### Case 22

Problem: The alignment comment says punctuation-only words never receive parts or highlights, although named punctuation
such as a standalone slash can now receive both.

* Reported on opus-5-5-r3: `C2` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The fallback comment describes only unspoken punctuation as left without parts.
* sonnet-5-5-r3: absent. The comment qualifies punctuation-only words with 'that is not said'.
* sonnet-5-6-r3: absent. The no-parts statement is restricted to punctuation that is not said.
* opus-5-5-r3: absent. The updated comment explicitly contrasts silent punctuation with a spoken slash that has a part
  despite zero estimate weight.
* opus-5-6-r3: absent. The comment limits the zero-part statement to punctuation that is not said.
* astra-r3: absent. The comment specifies silent punctuation alone, not all punctuation.
* fable-r3: present. The partsOf comment still says 'A word of punctuation only has none' and that alignment never shows
  it, despite the named-symbol branch.

### Case 23

Problem: The plan describes the old pronunciation-probe cost and claims ReadingSegments is untouched despite changes to
the probe and white-space predicate.

* Reported on opus-5-5-r3: `P2` in review-2026-12-25T172133Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The changed comparison text does not show how the final plan describes its cost or scope.
* sonnet-5-5-r3: not-judged. ReadingSegments changes are visible, but the plan's scope and benchmark claims are not.
* sonnet-5-6-r3: not-judged. The final cost and scope statements in the plan are not supplied.
* opus-5-5-r3: not-judged. The separated-letter probe and shared predicate are visible, but the plan's benchmark caveat
  and file list are not.
* opus-5-6-r3: not-judged. The possible extra plural probe is visible, but the plan's cost description is excluded.
* astra-r3: not-judged. The diff does not include the plan or any statement of its measured cost.
* fable-r3: not-judged. The predicate extraction is shown, but not how the plan describes it or the cost of the probe.

### Case 24

Problem: The table-driven dot rule propagates speech through a run of dots, adding extra dots in ../ or an ellipsis, and
omits the spoken dot before a digit in .5 or v.2.

* Reported on opus-5-5-r3: `S3` in review-2026-12-25T173505Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `S4` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* sol-r3: present. namesOfSymbols carries nextIsSpoken through the entire dot run, while isDotSpoken accepts a following
  letter but not a digit.
* sonnet-5-5-r3: present. isDotSaid accepts any following spoken symbol, including a named dot, but not a NUMBER. The
  reverse pass names both dots of ../.
* sonnet-5-6-r3: present. isNextSaid propagates from slash through both preceding dots. A following digit is neither a
  spoken symbol nor a letter.
* opus-5-5-r3: present. isTheDotSaid accepts another spoken Token.Symbol without collapsing a run and rejects a
  following Token.Number.
* opus-5-6-r3: present. isNextSaid propagates across successive dots, and isDotBeforeAName requires LETTERS, excluding
  .5.
* astra-r3: present. The reverse loop passes nextSymbolIsSaid from dot to dot. A digit alone satisfies neither branch
  for a spoken dot.
* fable-r3: present. isBeforeASaidSymbol includes a preceding dot's named successor. isDotSaid has no positive case for
  a following digit.

### Case 25

Problem: The aligner rewrite drops still-relevant explanations of why silent punctuation has no parts, why an unknown
word keeps a place, and why paths cannot be aligned whole.

* Reported on astra-r3: `C1` in review-2026-12-25T171126Z-anthropic-claude-opus-5-5.md
* Reported on sol-r3: `C1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: absent. The heading states the plain-value contract. Comments explain short unknown intervals, reserving a
  place and zero-weight silent punctuation.
* sonnet-5-5-r3: absent. The comments retain the short unknown interval, zero estimate weight and fallback examples
  including a fraction and an unseen character.
* sonnet-5-6-r3: absent. The plain-values heading and comments explain short path intervals, zero-weight punctuation and
  reserving unknown speech.
* opus-5-5-r3: absent. The comments explain short intervals, the estimate versus aligned punctuation and the placeholder
  for unrecognized speech.
* opus-5-6-r3: absent. The heading and comments retain the unknown-word interval, estimate weight and fallback examples.
* astra-r3: absent. partsOf explains zero weight and short path intervals. The fallback comment explains why a fraction,
  symbol or invisible character keeps a place.
* fable-r3: absent. The comments retain the path, estimate-weight and fallback rationales. The overly broad punctuation
  wording is a separate issue.

### Case 26

Problem: The explanation for evaluating symbols backwards is attached to the single-symbol rule instead of the reverse
traversal it explains.

* Reported on astra-r3: `C2` in review-2026-12-25T171126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. namesOfSymbols explains the order directly before the reverse traversal.
* sonnet-5-5-r3: absent. The comment above saidSymbolsOf explains the last-to-first loop inside that function.
* sonnet-5-6-r3: absent. The explanation is on spokenSymbolsOf, which iterates tokens in reverse.
* opus-5-5-r3: absent. The last-to-first explanation is on symbolsSaidOf, the function with the reversed loop.
* opus-5-6-r3: absent. saidSymbolsOf explains the dot's dependency on the following symbol beside the traversal.
* astra-r3: absent. The comment now sits immediately above tokens.indices.reversed() in spokenSymbolsOf, not on
  wordsOfSymbol.
* fable-r3: absent. The reason for the reverse order is directly above saidSymbolsOf and its loop.

### Case 27

Problem: New Kotlin comments end in full stops where the surrounding file leaves off final punctuation, mixing comment
styles.

* Reported on sol-r3: `C2` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: absent. The final plain-values, traversal, spelling-probe and fixture comments all omit terminal periods.
* sonnet-5-5-r3: absent. The added comment blocks in AlignerWords and SpelledNames omit final full stops.
* sonnet-5-6-r3: absent. The new white-space, token and pronunciation comments follow the existing open-ended style.
* opus-5-5-r3: absent. The new comments in the alignment and spelling files end without a full stop.
* opus-5-6-r3: absent. The new comments use full stops internally but not at the ends of comment blocks.
* astra-r3: present. The new inline-code, silent-punctuation, fallback and backwards-loop comments in AlignerWords end
  in periods, unlike the retained lexicon comment.
* fable-r3: absent. The added Kotlin comment blocks, including the shared fixture heading, omit terminal periods.

### Case 28

Problem: The real timing test fixture reconstructs the engine's PhonemeRows wiring solely for a diagnostic print, which
can drift from actual engine input without failing a test.

* Reported on sol-r3: `C3` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: present. RealEngineAndAligner reads TOKENS_FILE_NAME, converts the tokens and constructs PhonemeRows with
  EspeakPhonemes::sentencesOf for the timing test's printed rows.
* sonnet-5-5-r3: not-applicable. The diff adds no diagnostic phoneme-row builder or RealEngineAndAligner wiring.
* sonnet-5-6-r3: not-applicable. There is no separate token-file and PhonemeRows diagnostic in the timing fixture.
* opus-5-5-r3: not-applicable. RealEngineAndAligner only adds a helper passing text and words to partsOfThePiece, not a
  diagnostic phoneme pipeline.
* opus-5-6-r3: not-applicable. The timing changes do not construct a second PhonemeRows instance.
* astra-r3: not-applicable. No phoneme-row diagnostic or duplicated engine initialization is in the supplied change.
* fable-r3: not-applicable. The shared sentence fixture contains test text, not a diagnostic engine-row builder.

## Variant sol-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r3
* Last commit: 19dc2ad0f82f3615baa8aa1c8334884558be1304
* Letter: G
* Total: 8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2802 | 8.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 30750869 | 5.9 |
| cost | 7.050198 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the two timing speeds
and comparison exceptions and tests the double-stop spelling probe against EG without a name list. A full stop followed
only by trailing whitespace can still be named, and the real fixture now loads token data and prints phonemes for every
comparison beyond the requested checks.

The code is easy to read and to change, and its tests are to the point: The symbol table and focused pronunciation tests
are clear. The timing fixture selects the price case by index 6, and the nested per-word test uses zip without checking
lengths, so a missing final group would escape that assertion.

The change follows the conventions of the code around it, in its code and in its tests: The wiring follows
ReadingAloud's injected functions and the existing JUnit and stand-in patterns. The three nested loops in
AlignerWordsTest and the extra phoneme-generation dependency in the shared real-engine fixture depart from the
surrounding focused helpers.


## Variant sonnet-5-5-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r3
* Last commit: 37ca71d28c1fe6895791ae5b257b9abdf91f2cae
* Letter: A
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3682 | 6.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 25814255 | 7 |
| cost | 6.860917 | 9.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers both speeds, the eight
examples, the earlier references and even a joined name spelled as a whole, without a production name list. The spelling
comparison assumes a dotted string such as E.G. is always pronounced as letters, and the exclamation rule misses digits
outside the ASCII number token, such as in !１.

The code is easy to read and to change, and its tests are to the point: The reverse scan makes dependencies between
adjacent symbols clear, and the real and simulated spelling tests complement each other. The piece lookup silently
substitutes searchFrom for a missing word, and the eight flattened sentence assertions cannot detect parts moving
between highlights.

The change follows the conventions of the code around it, in its code and in its tests: The change shares the existing
reading code's whitespace definition, injects spelling alongside the other ReadingAloud dependencies and extends the
JUnit stand-ins. WordAlignmentTest departs slightly from its fixed expected starts by calculating the last one from the
parts under test.


## Variant sonnet-5-6-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r3
* Last commit: 1d18c7ad9b705bec91a84a056e04a5f2342afbb6
* Letter: B
* Total: 8.4
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3262 | 7.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 7 | 6.3 |
| checks | true | 10 |
| tokens | 19562168 | 9.3 |
| cost | 6.257435 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbol table, comparison exceptions,
model-backed name checks, two-speed timing cases and sample section cover the main requirements. Splitting at capitals
before asking eSpeak prevents checking a mixed-case name pronounced as a whole, and the single-stop letter probe can
itself be an abbreviation such as E.G.

The code is easy to read and to change, and its tests are to the point: The symbol rules are compact, and the timing
failures identify the unit, sentence and speed. Computing whitespace by copying and reversing the entire prefix and
copying the suffix for every word adds quadratic work to answer a local question.

The change follows the conventions of the code around it, in its code and in its tests: It retains the existing number
and joined-name routines, adds a function dependency with a matching SpeechStandIns implementation and uses the existing
real-engine test structure. The new isWhiteSpace helper separately encodes the word cutter's whitespace rule.


## Variant opus-5-5-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r3
* Last commit: b7bbcdf39f7211f401556bd0e7dc141bee83a484
* Letter: E
* Total: 8.1
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3891 | 6.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 7 | 6.3 |
| checks | true | 10 |
| tokens | 33061597 | 5.5 |
| cost | 12.971465 | 4.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The two-speed tests use hand-written
references, and the pronunciation tests cover abbreviation collisions, final A and names outside the spec without a
production list. The dot check uses only the immediate whitespace, so a sentence-ending full stop in a piece ending in '
. ' is given as dot even when nothing follows the trailing space.

The code is easy to read and to change, and its tests are to the point: The sealed tokens distinguish letters, numbers
and symbols clearly, and the tests check individual highlight groups and explain the phoneme normalization. The manual
matchAt loop and separate flags passed to isSaid add moving parts, and canBeSpelledOut runs twice on the real spelling
path.

The change follows the conventions of the code around it, in its code and in its tests: The change reuses the existing
run regex, extracts the segmenter's whitespace predicate and follows the SpeechStandIns and model-assumption patterns.
The real tests need an extra partsOfThePieceOfWords adapter because the production call passes text and words
separately.


## Variant opus-5-6-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r3
* Last commit: 43db5d8eb7913f6ebcd050f533e5c47cdabb8a98
* Letter: D
* Total: 8.5
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3061 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 20361442 | 8.9 |
| cost | 9.70491 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff supplies the symbol rules,
per-word regressions, real pronunciation tests, both timing speeds and the requested documentation and sample. It also
introduces a separate policy for number-prefixed names and plural endings: the tests explicitly ask about 2nd rather
than nd and allow a final s to be discarded, beyond the specified letters-or-word decision.

The code is easy to read and to change, and its tests are to the point: The symbol table and word-to-parts assertions
are easy to inspect. The spelling path joins numbers to names only to parse them apart again, and withEnding assumes the
number of whitespace-separated phoneme groups after the name matches the number of words in the carrier phrase.

The change follows the conventions of the code around it, in its code and in its tests: The implementation keeps the
existing number conversion, locale-aware lowercasing, injected reading dependencies and model-gated JUnit tests. The
stand-in maps every character of a matched name to a letter, unlike the digit-filtering helper in AlignerWordsTest for
the same callback.


## Variant astra-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r3
* Last commit: 6e408cd9295f901edac6b47272351754964e1e2a
* Letter: F
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2421 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 8 | 5.6 |
| checks | true | 10 |
| tokens | 18139452 | 10 |
| cost | 8.828824 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the eight sentences at
both speeds, checks the parts of each highlighted word, and exercises every unconditional symbol in all positions. The
single whitespace flag misses a leading dot in a final multi-part word like '. cd' preceded by a space, and the spelling
probe assumes dotted abbreviations are always read letter by letter.

The code is easy to read and to change, and its tests are to the point: The symbol lookup and pronunciation comparison
are short, with focused tests for missing phonemes and punctuation. The new suite picks cases by positions 0, 8 and 4 in
another suite, and the unit tests depend on RealAlignerTimesTest's companion object for their inputs.

The change follows the conventions of the code around it, in its code and in its tests: The change uses the existing
alignment callback, stand-ins, JUnit assertions and model checks. Exposing the previously private test companion and
introducing a slash-and-hyphen notation for expected parts depart from the local private fixtures and explicit list
assertions.


## Variant fable-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r3
* Last commit: e706598246f86f99616879cda304dcef4f8017b5
* Letter: C
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3792 | 6.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 30285275 | 6 |
| cost | 16.253574 | 3.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff checks per-word grouping, both
speeds, standalone punctuation, comparison pairs and additional names, and keeps the spoken reference separate from the
plugin's symbol table. The single betweenWhiteSpace flag loses one-sided context: a final multi-part word starting with
'. cd' after a space loses the dot despite whitespace on both sides of it.

The code is easy to read and to change, and its tests are to the point: SymbolPlace makes the character rules explicit,
and the shared sentences and per-word expectations expose grouping errors. The test references are coupled to eight
numeric list positions, and spelling eligibility is checked in both wordsOfLetters and isSpelledOut.

The change follows the conventions of the code around it, in its code and in its tests: The change reuses the
segmenter's whitespace rule, keeps token details private and wires the pronunciation function through ReadingAloud and
its stand-ins. The descriptive JUnit methods, model assumptions and same-audio assertions follow the surrounding tests.

