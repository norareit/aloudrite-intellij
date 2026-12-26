# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: astra-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | astra-r2 |
| 2 | 8.3 | fable-r2 |
| 3 | 8.2 | opus-5-5-r2 |
| 4 | 8.1 | sonnet-5-6-r2 |
| 5 | 7.7 | opus-5-6-r2 |
| 6 | 7.5 | sol-r2 |
| 7 | 7 | sonnet-5-5-r2 |

## Without each criterion

* Without `open-findings`: sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 (differs from the recommended)
* Without `checks`: astra-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: astra-r2
* Without `The code is easy to read and to change, and its tests are to the point`: astra-r2
* Without `The change follows the conventions of the code around it, in its code and in its tests`: astra-r2

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
* Re-weighted from the report:
  .variants/0054-the-word-after-a-spoken-symbol-comes-early/scores-2026-12-25T144204.739Z.json
* The variants were cut from: 58d6c12a807c7e22f6f2f3e9920788cc8c9a16fb

## Weights

* time: 0
* review-rounds: 0
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 0
* cost: 0
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | astra-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 2 | yes | astra-r2, sol-r2 | opus-5-6-r2 |
| 3 | yes | astra-r2 | - |
| 4 | no | astra-r2 | - |
| 5 | yes | astra-r2, sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 6 | yes | astra-r2, fable-r2, sonnet-5-5-r2, sol-r2, sonnet-5-6-r2, opus-5-6-r2, opus-5-5-r2 | sol-r2 |
| 7 | yes | astra-r2, sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 8 | yes | astra-r2, sonnet-5-5-r2, sol-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 9 | no | astra-r2 | sol-r2, astra-r2 |
| 10 | yes | fable-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 11 | yes | sonnet-5-6-r2 | - |
| 12 | yes | fable-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-6-r2, opus-5-5-r2 | - |
| 13 | no | fable-r2 | - |
| 14 | no | fable-r2 | - |
| 15 | no | fable-r2, opus-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 16 | yes | fable-r2, opus-5-5-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 17 | yes | fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2 |
| 18 | yes | sonnet-5-5-r2 | sol-r2, astra-r2 |
| 19 | no | sonnet-5-5-r2 | - |
| 20 | yes | sonnet-5-5-r2 | - |
| 21 | no | sonnet-5-5-r2 | - |
| 22 | yes | sonnet-5-5-r2 | - |
| 23 | no | sonnet-5-5-r2 | - |
| 24 | no | sonnet-5-5-r2 | - |
| 25 | no | sol-r2 | sol-r2, opus-5-6-r2, astra-r2 |
| 26 | yes | sol-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 27 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 28 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 29 | no | opus-5-5-r2 | - |
| 30 | no | opus-5-5-r2 | sonnet-5-5-r2 |

### Case 1

Problem: A spelled initialism with a plural ending, such as APIs or URLs, is given to the aligner as one word because
the ending does not sound like the letter S.

* Reported on astra-r2: `S1` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* sol-r2: present. The plural stays intact and pronounced must equal spelled with a full letter name for S.
* sonnet-5-5-r2: present. lettersOf includes the final S in the sole spelling comparison. Stress removal does not remove
  a plural ending.
* sonnet-5-6-r2: present. The probe compares the written name only with every letter followed by a period, not the stem
  with its plural sound.
* opus-5-5-r2: present. lettersOf dots every code point, including the plural s, and there is no stem comparison.
* opus-5-6-r2: present. wordsOfName relies on exact unstressed equality to the full dotted name, so a plural pronounced
  with a final z fails.
* astra-r2: absent. isSpelledOut also compares the dotted stem with a silent or spoken plural ending. The real eSpeak
  test checks APIs, URLs and PRs.
* fable-r2: present. The capital split preserves URLs, and isSpelledOut requires equality with all dotted capitals,
  including S.

### Case 2

Problem: The AlignerWords comments lose the connection to zero weight in the estimate, the lexicon check that makes the
placeholder safe, or the fallback for fractions and invisible characters.

* Reported on astra-r2: `C1` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* Reported on sol-r2: `C1` in review-2026-12-25T122735Z-claude-opus-5-5.md
* sol-r2: absent. The comments name ReadingSegments, WordAlignment and RealAlignerTest and explain the fraction and
  zero-width space cases.
* sonnet-5-5-r2: absent. The weight, lexicon test and fallback examples remain documented, although the punctuation
  wording is too broad.
* sonnet-5-6-r2: absent. The comments retain weight zero for silent punctuation, the lexicon check and both other
  fallback examples.
* opus-5-5-r2: absent. The comments retain the estimate weight, the check for a missing lexicon entry and the fraction
  and invisible-character cases.
* opus-5-6-r2: present. The replacement partsOf comment explains silent punctuation but deletes the link to weight zero
  in the estimate. The other fallback facts remain.
* astra-r2: absent. The module header, ReadingSegments weight, RealAlignerTest check and fraction and
  invisible-character examples are all present.
* fable-r2: absent. The comments on partsOf, the placeholder and spokenWordsOf retain the estimate, lexicon test and
  fallback examples.

### Case 3

Problem: The letter and whole-name paths in AlignerWords mix bare lowercase() with lowercase(Locale.ROOT).

* Reported on astra-r2: `C2` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. wordsOfRun passes Locale.ROOT for the whole name and individual characters.
* sonnet-5-5-r2: absent. Both branches in wordsOfLetters use Locale.ROOT.
* sonnet-5-6-r2: absent. wordsOfName and lettersOf both explicitly supply Locale.ROOT.
* opus-5-5-r2: absent. lettersOf and the unsplit word conversion both use Locale.ROOT.
* opus-5-6-r2: absent. The letter list is taken from the same Locale.ROOT lowercase string as the word.
* astra-r2: absent. Both spelledLetters and the unsplit and split word paths pass Locale.ROOT.
* fable-r2: absent. wordsOfName lowercases once with Locale.ROOT before choosing letters or a word.

### Case 4

Problem: The plural spelling probe lacks tests for which stems qualify for a third call and for too few phoneme words to
locate the suffix.

* Reported on astra-r2: `C3` in review-2026-12-25T133214Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. No stem or suffix placement is computed.
* sonnet-5-5-r2: not-applicable. The spelling comparison has no plural guards.
* sonnet-5-6-r2: not-applicable. Only the original and dotted name are probed.
* opus-5-5-r2: not-applicable. No extra request for a plural stem is made.
* opus-5-6-r2: not-applicable. isSpelledOut has no plural-specific branch.
* astra-r2: absent. SpelledNamesTest limits calls to two for urls, Urls, Is, URL and URLS, and rejects short and empty
  stem responses.
* fable-r2: not-applicable. There is no plural stem probe or third call.

### Case 5

Problem: Splitting a mixed-case name at capitals before probing the intact name loses letters in a name spelled in full,
such as NVMe.

* Reported on astra-r2: `S2` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* sol-r2: present. wordsOfRun asks isSpelledOut only inside the flatMap over capital-split names.
* sonnet-5-5-r2: present. wordsOfLetters splits first, so the spelling check sees NV and Me rather than NVMe.
* sonnet-5-6-r2: absent. For multiple candidate pieces, wordsOfLetters checks isSpelled(run) before using them. The NVMe
  assertion covers this.
* opus-5-5-r2: present. wordsOfLetters checks spelling only after splitting the run at capitals.
* opus-5-6-r2: present. The Letters branch splits the token before wordsOfName can probe the entire name.
* astra-r2: absent. wordsOfLetters returns spelledLetters(run) before splitting, and the real NVMe test expects four
  letters.
* fable-r2: present. wordsOfToken splits on CAPITAL_OF_A_JOINED_NAME and calls wordsOfName only on the pieces.

### Case 6

Problem: A silent standalone full stop at the end of a speech piece is supplied as dot, including when the splitter
retains ordinary trailing whitespace before the next sentence.

* Reported on astra-r2: `S3` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-25T132202Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-25T131941Z-openai-gpt-6.2-sol.md
* sol-r2: present. blankAfter checks only the immediate character. A retained space in 'Update the configuration . '
  still qualifies, though a bare edge no longer does.
* sonnet-5-5-r2: absent. The right-side flag requires text before the last nonblank boundary to remain. Both terminal
  cases have tests.
* sonnet-5-6-r2: absent. isFollowedByMoreText requires a nonblank after the whitespace, excluding both forms of the full
  stop.
* opus-5-5-r2: absent. isWhiteSpaceWithMoreBeyond skips trailing blanks and rejects the edge. Tests cover both forms of
  'Run this .'.
* opus-5-6-r2: absent. For the final word only a no-break space qualifies, not an ordinary trailing blank or a missing
  character.
* astra-r2: absent. end must precede lastNonblank. Tests cover both the bare end and a retained space before another
  sentence.
* fable-r2: absent. The last word cannot satisfy number < piece.words.lastIndex, even with a trailing space.

### Case 7

Problem: An ASCII-only digit test suppresses exclamation before non-ASCII decimal digits in the same word, such as
Arabic-Indic and fullwidth digits.

* Reported on astra-r2: `S4` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S3` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The next character is tested with isLetterOrDigit and the Arabic-Indic example is covered.
* sonnet-5-5-r2: present. isADigit is defined as membership in '0'..'9' and is used for exclamation.
* sonnet-5-6-r2: present. The non-letter alternative for ! is isNumber, which accepts only an ASCII leading digit.
* opus-5-5-r2: present. The digit condition after ! explicitly checks '0'..'9'.
* opus-5-6-r2: present. Only ASCII digits become PartToken.Digits, the only non-letter token that triggers exclamation.
* astra-r2: absent. isLetterOrDigit recognizes the adjacent BMP digit, and tests assert exclamation for !١ and !４.
* fable-r2: present. The exclamation rule accepts letters or isAsciiDigit, excluding Arabic-Indic digits.

### Case 8

Problem: The exclamation rule cannot see an adjacent supplementary letter or decimal digit placed in its own highlight
word, so the aligner loses exclamation.

* Reported on astra-r2: `S4` in review-2026-12-25T134735Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S2` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S3` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* sol-r2: present. spokenSymbolWordsAt reads the next Char of part, which ends at ! in this case.
* sonnet-5-5-r2: present. surroundingsOf gets after from tokens[index + 1] within the part, not the adjacent code point
  in the piece.
* sonnet-5-6-r2: present. Only whitespace information crosses word boundaries. isSaid cannot see a following
  supplementary letter or digit.
* opus-5-5-r2: present. Although the letter predicate uses codePointAt, symbolsSaid supplies no after token across the
  supplementary character's word boundary.
* opus-5-6-r2: present. saidSymbolsOf is confined to tokensOf(part), with no next-word token for the exclamation test.
* astra-r2: present. spokenSymbols sees only the next token of this part. The following word's supplementary digit is
  not passed in.
* fable-r2: present. ReadingSegments isolates supplementary characters and saidOf takes its next token solely from the
  current part.

### Case 9

Problem: For !١, replacing the unknown-word interval with only exclamation leaves the spoken digit unrepresented and can
pull the following word early.

* Reported on astra-r2: `C4` in review-2026-12-25T134735Z-openai-gpt-6.2-sol.md
* sol-r2: present. The test for !٢ expects only exclamation. The same rule handles !١, and words.ifEmpty cannot reserve
  a digit interval once exclamation is present.
* sonnet-5-5-r2: absent. The ASCII digit rule leaves the token list without spoken words for !١, preserving the
  placeholder.
* sonnet-5-6-r2: absent. The exclamation rule does not recognize this digit and wordsOfPart retains the whole-part
  fallback.
* opus-5-5-r2: absent. The ASCII-only digit check leaves !١ with the unknown-word part, not the reported replacement.
* opus-5-6-r2: absent. The digit is not a Digits token, so !١ still reaches wordsOfAPartWithoutWords rather than
  yielding exclamation alone.
* astra-r2: present. The test explicitly expects just exclamation for !١. That nonempty result bypasses the placeholder,
  leaving no part for the digit.
* fable-r2: absent. Neither token is named for !١, so the non-punctuation fallback still produces the unknown word
  rather than exclamation alone.

### Case 10

Problem: The unit 0053 timing reference for 1.13.8 uses thirteen rather than the spoken digits one three.

* Reported on fable-r2: `S2` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The version reference now spells out one three.
* sonnet-5-5-r2: present. The version sentence remains in the unit 0053 list, but the diff leaves the shared base's
  thirteen mapping untouched.
* sonnet-5-6-r2: present. The edits to the unit 0053 references skip the version mapping. The common base shown in the
  other diffs uses thirteen.
* opus-5-5-r2: absent. The reference for 1.13.8 explicitly contains one point one three point eight.
* opus-5-6-r2: absent. The timing test replaces thirteen with one three, independently of production number conversion.
* astra-r2: absent. RealAlignerTimesTest changes the reference to one point one three point eight.
* fable-r2: absent. The version map explicitly replaces thirteen with one three.

### Case 11

Problem: The unit 0053 timing reference for the source path gives src as one word instead of the spoken letters s r c.

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The timing reference has separate s, r and c words before the first slash.
* sonnet-5-5-r2: absent. The hand-written path reference replaces src main with s r c slash main.
* sonnet-5-6-r2: absent. The updated unit 0053 path now starts with s r c slash, not src slash.
* opus-5-5-r2: absent. The source path starts with separate s r c letters in the timing test's reference map.
* opus-5-6-r2: absent. RealAlignerTimesTest uses s r c slash at the start of the path.
* astra-r2: absent. The WordAlignment.kt path reference begins with s r c slash main.
* fable-r2: absent. The source path mapping in RealAlignerTimesTest spells all three initial letters.

### Case 12

Problem: A checked verification task promises before-and-after alignment shares or voice timing evidence for the
spoken-symbol examples that the measurement and record do not supply.

* Reported on fable-r2: `P1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-25T132202Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `P1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The measurement adds section reporting, but the diff does not show the checked task or what the
  runs produced and logged.
* sonnet-5-5-r2: not-judged. Neither the final verification wording nor the recorded starts and exclusions are visible.
* sonnet-5-6-r2: not-judged. The timing tests cannot establish what the separate measurement task promised or recorded.
* opus-5-5-r2: not-judged. The checked plan and actual before-and-after evidence are not in the supplied tree changes.
* opus-5-6-r2: not-judged. The plan, record and section measurement results are outside the diff.
* astra-r2: not-judged. The final checked task, measurement output and record are not supplied.
* fable-r2: not-judged. The diff excludes the plan and the recorded scope of the measurements.

### Case 13

Problem: The speech fix diff includes two unrelated review-run definitions, variants/build-opus-sol.json and
variants/build-sol-opus.json.

* Reported on fable-r2: `P2` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The diff changes measurement and speech files but no run definitions.
* sonnet-5-5-r2: absent. No review-run JSON file appears in the diff.
* sonnet-5-6-r2: absent. Neither variants/build file is added or modified.
* opus-5-5-r2: absent. The supplied file list contains neither review definition.
* opus-5-6-r2: absent. There are no variants/ changes in the supplied diff.
* astra-r2: absent. Neither run definition is among the supplied file changes.
* fable-r2: absent. The supplied diff includes no files under variants/, regardless of the earlier merge-base
  comparison.

### Case 14

Problem: The README describes the comparison pairs together as pronounced greater or equal, without distinguishing not
equals for !=.

* Reported on fable-r2: `C1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. It describes how the pairs are aligned without attributing a common pronunciation to them.
* sonnet-5-5-r2: absent. The paragraph gives both greater or equal and not equals rather than a single pronunciation for
  the group.
* sonnet-5-6-r2: absent. The pairs are examples of lexicon fallback, not examples of one spoken phrase.
* opus-5-5-r2: absent. The one-breath description assigns no particular phrase to all three operators.
* opus-5-6-r2: absent. The README says the pairs are spoken in one breath but supplies no common wording.
* astra-r2: absent. The README groups the pairs by their placeholder treatment only, not pronunciation.
* fable-r2: absent. The text explicitly assigns greater or equal to >= and not equals to !=.

### Case 15

Problem: An ellipsis joined to the following word, as in Wait...what, contributes spoken dot parts even though the voice
says none.

* Reported on fable-r2: `S3` in review-2026-12-25T143010Z-claude-opus-5-5.md
* Reported on opus-5-6-r2: `S3` in review-2026-12-25T134000Z-anthropic-claude-opus-5-5.md
* sol-r2: present. next != '.' eliminates earlier dots in the run but the last one still qualifies before the next
  letter.
* sonnet-5-5-r2: present. The after == dot exception suppresses the first two periods, but the last still precedes a
  letter and produces a spurious dot.
* sonnet-5-6-r2: present. isRunOfLetters triggers the last dot and isSymbolAfterSaid propagates through the run.
* opus-5-5-r2: present. Each period is a separate symbol. The letter following the last one and afterIsSaid cause all
  three to be named.
* opus-5-6-r2: absent. The tokenizer groups three or more periods into PartToken.Ellipsis, which emits no words. Tests
  cover joined ellipses.
* astra-r2: present. The final period precedes a letter and nextIsSaid propagates its name to both preceding periods.
* fable-r2: present. saidOf passes the next spoken symbol back to isDotSaid, naming all three periods.

### Case 16

Problem: The alignment code reimplements the word splitter's whitespace predicate instead of sharing the definition of
which characters count as whitespace.

* Reported on fable-r2: `C2` in review-2026-12-25T143010Z-claude-opus-5-5.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-25T132925Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The adjacent-character checks delegate to Kotlin isWhitespace without another definition combining the
  Java tests.
* sonnet-5-5-r2: present. isBlank repeats Character.isWhitespace || Character.isSpaceChar and explicitly identifies this as the ReadingSegments rule.
* sonnet-5-6-r2: present. The local isBlank duplicates both Java predicates under a comment identifying the splitter's
  decision.
* opus-5-5-r2: absent. The diff extracts isWhiteSpace in ReadingSegments and uses it from both the word cut and
  AlignerWords.isBlank.
* opus-5-6-r2: absent. isBlank uses the Kotlin library predicate. The separate Java check distinguishes no-break spaces,
  a different decision.
* astra-r2: absent. The alignment code uses Kotlin Char.isWhitespace directly rather than writing another combined Java
  predicate.
* fable-r2: absent. ReadingSegments defines isWhiteSpace once and both wordsOf and isWhiteSpaceAt call it.

### Case 17

Problem: No test isolates the rule that a dot inside one multi-part highlight word has whitespace on both sides even
when the word itself does not.

* Reported on fable-r2: `C3` in review-2026-12-25T143010Z-claude-opus-5-5.md
* sol-r2: present. The part range changes separated independently of the outer flags. The dot tests use separate words
  and do not isolate that logic.
* sonnet-5-5-r2: present. partsOf derives before and after from part indices, but the direct tests use both flags true
  and the inline sentence tests use separate words.
* sonnet-5-6-r2: present. isInside is ORed with isBetweenWords, but direct multi-part tests do not check an interior dot
  with the outer flag false.
* opus-5-5-r2: present. The index conditions in aloneBetweenWhiteSpace are not exercised with an interior dot in one
  word and false outer flags.
* opus-5-6-r2: present. The place in 1 until parts.lastIndex branch is not isolated. partsOfText sets the outer flag
  true and the sentence tests split words.
* astra-r2: not-applicable. partsOf forwards the same outer flag to every part. There is no separate interior-part rule
  to exercise.
* fable-r2: absent. A test passes red . blue as one HeardWord with betweenWhiteSpace false and checks first and last
  parts with both flag values.

### Case 18

Problem: The README omits the rule that an exclamation mark is named before a letter or digit.

* Reported on sonnet-5-5-r2: `S3` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: present. The symbol examples stop at dash between digits and omit the exclamation condition.
* sonnet-5-5-r2: absent. The rule now appears before the list of dropped symbols, with !important as an example.
* sonnet-5-6-r2: absent. The symbol paragraph names exclamation before a letter or a digit.
* opus-5-5-r2: absent. The conditional symbol list explicitly includes exclamation before a letter or a digit.
* opus-5-6-r2: absent. The README specifies both the letter and digit contexts for exclamation.
* astra-r2: present. The README gives slash, dot and dash examples but never describes when ! receives a name.
* fable-r2: absent. The list includes exclamation before a letter or a digit.

### Case 19

Problem: The plan omits the missing-word lookup fallback and the associated missing-word and silence tests.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. There is no explicit fallback for a word not found in the piece.
* sonnet-5-5-r2: not-judged. The fallback and tests appear in the diff, but the plan that should describe them is
  excluded.
* sonnet-5-6-r2: not-applicable. The search assumes ordered substrings without the reported missing-word branch and
  tests.
* opus-5-5-r2: not-applicable. The search checks start >= 0 rather than taking an unfound word to be surrounded by
  blanks.
* opus-5-6-r2: not-applicable. No missing-word fallback with the reported test pair is added.
* astra-r2: not-applicable. There is no missing-word branch that assumes whitespace on both sides.
* fable-r2: not-applicable. The code handles a non-Words piece but has no corresponding missing-word fallback or test
  pair.

### Case 20

Problem: The reverse token traversal also performs token dispatch and builds symbol context inside a deeply nested
branch, mixing levels of abstraction.

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The reverse loop skips non-symbols and calls spokenSymbolWordsAt. It does not nest a token conversion
  switch.
* sonnet-5-5-r2: absent. wordsOfTokens manages traversal, wordsOfToken dispatches, and surroundingsOf constructs
  context.
* sonnet-5-6-r2: absent. saidSymbolsOf delegates to isSaid and a separate wordsOfToken performs token conversion.
* opus-5-5-r2: absent. symbolsSaid scans in reverse and the separate spokenWordsOf mapping dispatches by token type.
* opus-5-6-r2: absent. The reverse fold computes symbol flags only. wordsOf dispatches outside the fold.
* astra-r2: absent. spokenSymbols scans symbols separately from the token dispatch in spokenWordsOf and delegates the
  decision to isSaid.
* fable-r2: absent. saidOf computes flags in reverse and wordsOfToken handles conversion separately.

### Case 21

Problem: The plan gives conflicting rules for whether the end of a piece counts as whitespace after a standalone dot.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P3` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. The implementation does not show whether plan sections agree.
* sonnet-5-5-r2: not-judged. The two sections of the final plan cannot be compared from the supplied material.
* sonnet-5-6-r2: not-judged. The supplied changes omit plan.md.
* opus-5-5-r2: not-judged. The code shows a boundary rule but not the wording of the plan.
* opus-5-6-r2: not-judged. Neither the plan's edge rule nor any later amendment to it is shown.
* astra-r2: not-judged. The plan's approach and task descriptions are not in the diff.
* fable-r2: not-judged. The last-word check is visible but the plan's descriptions are not.

### Case 22

Problem: A single commit combines a change to dot behavior with an independent refactoring of token dispatch and context
construction.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The order and grouping of edits into commits are not shown.
* sonnet-5-5-r2: not-judged. The final helper structure is visible, but the cumulative diff cannot establish which
  changes shared a commit.
* sonnet-5-6-r2: not-judged. The aggregate changes do not identify an independent extraction or its commit.
* opus-5-5-r2: not-judged. The supplied final diff contains no commit-level history.
* opus-5-6-r2: not-judged. The diff cannot distinguish code introduced with a behavior change from a later refactoring.
* astra-r2: not-judged. The cumulative diff does not separate behavioral and structural commits.
* fable-r2: not-judged. The supplied changes have no per-commit boundaries.

### Case 23

Problem: The README understates the largest observed early start as 1.3 seconds when the recorded gap is 1.37 seconds.

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. The symbol description makes no numerical early-start claim.
* sonnet-5-5-r2: absent. The README now says up to 1.4 seconds, matching 3.67 minus 2.30 rounded to tenths.
* sonnet-5-6-r2: not-applicable. There is no maximum early-start measurement in the README additions.
* opus-5-5-r2: not-applicable. The README does not quantify the original worst early start.
* opus-5-6-r2: not-applicable. The README states the test tolerance, not a measured maximum lead.
* astra-r2: not-applicable. The new README text gives no measured maximum for early starts.
* fable-r2: not-applicable. The README warns about early highlights without quantifying a maximum.

### Case 24

Problem: A comment describing American phoneme extraction and sentence joining sits above the spelling predicate rather
than the phoneme helper it describes.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. There is no separate extraction helper or displaced helper comment.
* sonnet-5-5-r2: absent. The sentence-joining comment now immediately precedes americanPhonemesOf.
* sonnet-5-6-r2: not-applicable. The binding performs the join directly in its lambda.
* opus-5-5-r2: not-applicable. The American-language comment belongs to the binding that actually performs the phoneme
  join.
* opus-5-6-r2: not-applicable. The eSpeak wrapper contains the extraction rather than delegating to a separate phoneme
  helper.
* astra-r2: not-applicable. Phoneme extraction is inline in isSpelledOutByEspeak, not a separate documented helper.
* fable-r2: not-applicable. The binding joins phonemes inline and has no separate americanPhonemesOf function.

### Case 25

Problem: The dot regression tests omit a version ending a sentence, specifically 1.13.8. with a final full stop after
the number token.

* Reported on sol-r2: `P1` in review-2026-12-25T122735Z-claude-opus-5-5.md
* sol-r2: present. The test includes index. but not the terminal version, and the version in the timing test is followed
  by to.
* sonnet-5-5-r2: absent. The dot test checks the five expected words for heardWord("1.13.8.").
* sonnet-5-6-r2: absent. The dot test includes 1.13.8. and expects no terminal dot.
* opus-5-5-r2: absent. The dot test explicitly checks 1.13.8. alongside index.
* opus-5-6-r2: present. The tests include a decimal price with a final stop, but not the reported multi-point version
  1.13.8.
* astra-r2: present. The dot tests check index. and e.g. but not 1.13.8. The timing sentence has no full stop after that
  version.
* fable-r2: absent. An explicit assertParts checks 1.13.8. without an extra dot part.

### Case 26

Problem: A parent-directory path receives more dot parts than the voice says, either within ../ or across successive
parent components in ../../.

* Reported on sol-r2: `S2` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S2` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* sol-r2: present. next != '.' fixes the single parent case, but ../../gradlew still yields dot slash dot slash because
  each slash triggers its own dot.
* sonnet-5-5-r2: present. The adjacent-dot exception fixes ../config, but each slash in ../../ still independently
  triggers a dot, giving two instead of one.
* sonnet-5-6-r2: present. isSymbolAfterSaid makes both dots before a slash spoken, even in a single parent component.
* opus-5-5-r2: present. afterIsSaid propagates the spoken slash through both periods of a parent component.
* opus-5-6-r2: present. Ellipsis requires at least three periods. A pair remains two symbols and isTheNextSaid names
  both before slash.
* astra-r2: present. The spoken slash names the preceding dot and nextIsSaid propagates to the first dot of each ../.
* fable-r2: present. isAfterSaid propagates from slash through both periods in ../, with no exception for parent paths.

### Case 27

Problem: A standalone dot inside inline text is named solely because it is surrounded by spaces, even in commands such
as cp . /tmp or spaced initials such as a . b where the voice omits it.

* Reported on sonnet-5-6-r2: `S4` in review-2026-12-25T130226Z-anthropic-claude-opus-5-5.md
* sol-r2: present. A one-character dot part uses only the separated flag, so the command dot is named.
* sonnet-5-5-r2: present. An isolated token returns isBetweenWhiteSpace before the single-letter exception can inspect
  anything outside the part.
* sonnet-5-6-r2: present. For one token isSaid returns isBetweenWords. The later /tmp satisfies the more-text check.
* opus-5-5-r2: present. The whitespace checks find text on both sides, and isDotSaid returns that flag for an isolated
  dot regardless of the words.
* opus-5-6-r2: present. A lone DOT between blanks returns its name immediately. The inline agent.sh a . b test
  explicitly expects dot between the initials.
* astra-r2: present. A lone dot with whitespace and later nonblank text receives a name without considering the
  surrounding words.
* fable-r2: present. Both spaces and a later word suffice for isDotSaid; cp . /tmp meets those conditions.

### Case 28

Problem: A spoken standalone dot between nonbreaking spaces is suppressed when it is the piece's last word, as in The
stop is&nbsp;.&nbsp;next.

* Reported on opus-5-6-r2: `S2` in review-2026-12-25T133041Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Both immediate no-break spaces pass Kotlin isWhitespace, and there is no last-word exclusion.
* sonnet-5-5-r2: present. isBlank includes space characters, so the trailing no-break space is outside endOfTheWords and
  after is false.
* sonnet-5-6-r2: present. isFollowedByMoreText requires a nonblank in the same piece after the dot. A trailing no-break
  space alone fails.
* opus-5-5-r2: present. isWhiteSpaceWithMoreBeyond skips the trailing no-break space and reaches the piece edge,
  rejecting the dot.
* opus-5-6-r2: absent. isNoBreakSpace explicitly permits the last-word case. The tests cover the Markdown entities and
  three no-break characters.
* astra-r2: present. The trailing no-break space is whitespace for lastNonblank, leaving the dot at the last nonblank
  position and disqualifying it.
* fable-r2: present. The last-word exclusion applies even if the next character is a no-break space.

### Case 29

Problem: The plan's file list omits the changed test fixture file that holds the eight shared example sentences.

* Reported on opus-5-5-r2: `P2` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The tokenizer test reads the Markdown sample and no shared Kotlin sentence fixture file is
  added or changed.
* sonnet-5-5-r2: not-applicable. The two test classes contain their own examples, with no shared fixture file change.
* sonnet-5-6-r2: not-judged. SpokenSymbolSentences.kt is added, but whether it appears in the final plan cannot be
  checked.
* opus-5-5-r2: not-judged. TrialSentences.kt gains the shared list, but plan.md is not included in the material.
* opus-5-6-r2: not-applicable. The examples are defined in the individual test classes rather than a shared fixture
  file.
* astra-r2: not-judged. The shared list is in AlignerWordsTest.kt, but the plan's file list is excluded.
* fable-r2: not-applicable. The tests define their examples locally rather than adding a shared sentence fixture file.

### Case 30

Problem: The AlignerWords comment still says all punctuation-only words have no alignment parts and can never be
highlighted, even though named punctuation can be.

* Reported on opus-5-5-r2: `C1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The comment distinguishes zero estimate weight from no aligned start if the voice does not name the
  mark.
* sonnet-5-5-r2: present. The partsOf comment still says a word of punctuation only has none and the alignment never
  shows it, without a spoken-symbol exception.
* sonnet-5-6-r2: absent. The no-parts statement is restricted to punctuation that is not said.
* opus-5-5-r2: absent. The comment explicitly contrasts silent punctuation with a spoken symbol that alignment can show.
* opus-5-6-r2: absent. The comment qualifies punctuation with 'that is not said'.
* astra-r2: absent. The comment limits the no-interval statement to silent punctuation.
* fable-r2: absent. The comment says punctuation that is not said has no parts.

## Variant sol-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r2
* Last commit: 83c9add04e606f0151f334be81b4f9122c3509b9
* Letter: D
* Total: 7.5
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2992 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 7 | 3.8 |
| open-findings | 7 | 6.3 |
| checks | true | 10 |
| tokens | 25231104 | 7.5 |
| cost | 7.706389 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests cover all eight references at
both speeds and explicitly check that speech text is unchanged. The dot rule counts trailing whitespace after a
piece-final full stop as sufficient for a spoken dot, and wordsOfRun never asks whether the voice spells a mixed-case
name before cutting it.

The code is easy to read and to change, and its tests are to the point: The named regex group and focused symbol cases
are clear, and the reference lookup handles punctuation at the edges. The measurement changes add sample-heading
parsing, a grouping mode, extra reports and phoneme logging, with the same Markdown section independently parsed in
AlignerWordsTest.

The change follows the conventions of the code around it, in its code and in its tests: The callback and stand-in
wiring, test names and real-model assumptions fit the existing code. The new file-dependent case in the otherwise
plain-value AlignerWordsTest and opaque true to true arguments depart from the surrounding self-contained examples.


## Variant sonnet-5-5-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r2
* Last commit: 4c1ae89dec2e299ede9efb9ce6b83eee49cbccdf
* Letter: C
* Total: 7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3873 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 9 | 5 |
| checks | true | 10 |
| tokens | 29523902 | 6.4 |
| cost | 8.52896 | 7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The timing test keys the annotation by
@Service(Service.Level.APP) without changing the punctuation-stripping lookup, so sentence 8 does not use the intended
hand-written A P P reference. Sentence 6 adds a colon contrary to the table, and the spelling check only sees fragments
after the capital split.

The code is easy to read and to change, and its tests are to the point: Token types and separate whitespace flags make
the boundaries explicit, but the reverse deque, SymbolSurroundings and several forwarding helpers complicate a small set
of rules. The long flattened sentence assertions cannot detect parts assigned to the wrong highlight, and no assertion
catches an unused reference key.

The change follows the conventions of the code around it, in its code and in its tests: The implementation keeps the
existing run regex, locale-aware lowercasing, injected speech dependencies and model-gated JUnit tests. It also exposes
several context types and helpers publicly and introduces a defaulted group string with whitespace cleanup into the
existing timing helper.


## Variant sonnet-5-6-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r2
* Last commit: 8f2ad3e49fcf706a5cfd98e543c6dd05338375c0
* Letter: E
* Total: 8.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3732 | 7.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 8 | 5.6 |
| checks | true | 10 |
| tokens | 19817760 | 9.6 |
| cost | 5.970093 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The implementation probes whole joined
names as well as their parts and supplies the symbol cases, two-speed regressions, README and sample. It treats the
beginning of a piece as whitespace for a lone dot, and the 0053 reference for 1.13.8 still uses thirteen rather than the
voice's one three.

The code is easy to read and to change, and its tests are to the point: The spelling and symbol rules are compact, and
the shared sentence fixture checks the grouping of parts, including empty punctuation slots. Calling text.drop(place)
for each whitespace-delimited word repeatedly copies the remaining text, and the timing maps depend on positional
sentence numbers.

The change follows the conventions of the code around it, in its code and in its tests: The change preserves the
existing regex and Locale.ROOT approach, uses an injected predicate in both production and SpeechStandIns, and extends
the existing JUnit and real-aligner helpers. The unrelated whitespace edit in the sample's link section is a small
departure from the focused changes elsewhere.


## Variant opus-5-5-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r2
* Last commit: d089558b708f7fc3b30dd356c35d2a08357116b3
* Letter: G
* Total: 8.2
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3922 | 6.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 6.3 |
| checks | true | 10 |
| tokens | 33328277 | 5.7 |
| cost | 12.212803 | 4.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff implements the symbol table and
standalone fallbacks, adds both speeds and updates the sample and README. It only probes names after the capital split,
and the Windows path timing reference inserts colon even though the spec's table and the unit test both omit it.

The code is easy to read and to change, and its tests are to the point: The typed tokens, linear reverse pass and
exact-text reference lookup make the symbol logic and edge punctuation easy to follow. Both the unit and timing tests
zip separate positional lists without checking their lengths, so a missing entry could silently drop coverage.

The change follows the conventions of the code around it, in its code and in its tests: The diff reuses ReadingSegments'
whitespace definition and the existing run matcher, places shared inputs in TrialSentences and extends SpeechStandIns.
The model assumptions and descriptive JUnit methods follow the surrounding testing style.


## Variant opus-5-6-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r2
* Last commit: ae2063d9594802d2f4b5645ee279cfeb58ae3dce
* Letter: F
* Total: 7.7
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3622 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 7 | 6.3 |
| checks | true | 10 |
| tokens | 20626980 | 9.2 |
| cost | 9.601909 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the eight timing cases,
revised 0053 references, model-backed spelling tests and documentation. It adds a blanket exception for three or more
dots even before letters or spoken symbols, as its ...args test shows, and checks spelling only after splitting
mixed-case names.

The code is easy to read and to change, and its tests are to the point: The typed tokens and focused tests for
whitespace, silent punctuation and word ownership are useful. The reverse fold in saidSymbolsOf copies the accumulated
list at every token, and the same long sentence inputs recur in separate unit and timing fixtures.

The change follows the conventions of the code around it, in its code and in its tests: The code retains the existing
numeric and joined-name logic, uses the same injected-function style as ReadingAloud and keeps real-model tests separate
from stand-in tests. The JUnit names, companion constants and timing assertions closely follow the existing examples.


## Variant astra-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r2
* Last commit: 71829d481d055cce9440280cc30ee669b9f82f2a
* Letter: A
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2661 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 7 | 3.8 |
| open-findings | 4 | 10 |
| checks | true | 10 |
| tokens | 19035323 | 10 |
| cost | 9.724548 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers all eight timing cases
at both speeds, checks whole mixed-case names before splitting, and updates the README and sample. However,
partsOfThePiece counts the start of the piece as whitespace, and the plural rule emits a separate s even when its own
comment says the voice leaves it silent.

The code is easy to read and to change, and its tests are to the point: The reverse symbol pass makes the dependency on
the following symbol clear, and the tests check both per-word grouping and real pronunciations. The plural check depends
on locating the last two spaces in the phoneme string, and the timing fixtures use unexplained indices such as
REFERENCED_SENTENCES[8].

The change follows the conventions of the code around it, in its code and in its tests: The spelling callback follows
ReadingAloud's existing injected functions, and the tests use SpeechStandIns, JUnit assumptions and the existing
same-audio comparison. The positional true in several partsOf calls is less descriptive than the named arguments used
elsewhere in the diff.


## Variant fable-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r2
* Last commit: ba2c111859c244dcf870892c03f15fb6513b0957
* Letter: B
* Total: 8.3
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3652 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 6 | 7.1 |
| checks | true | 10 |
| tokens | 30489595 | 6.2 |
| cost | 16.58256 | 3.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbol table, comparison exceptions,
model-backed name tests, two-speed timing references and sample cover the specified examples. However, wordsOfToken
splits at capitals before asking the voice, so it cannot detect a mixed-case name spelled as a whole when its fragments
are read differently.

The code is easy to read and to change, and its tests are to the point: The shared path and setting references and the
tests for dots at piece boundaries make the intended behavior easy to verify. The code classifies tokens repeatedly
across saidOf and wordsOfToken, and the long sentence inputs are maintained separately in the unit and timing tests.

The change follows the conventions of the code around it, in its code and in its tests: The diff extracts
ReadingSegments' existing whitespace rule for reuse, retains the number and joined-name machinery, and wires the new
function through the service and stand-ins. The descriptive JUnit methods and model checks fit the surrounding tests.

