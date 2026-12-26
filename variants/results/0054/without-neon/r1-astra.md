# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sol-r1, sonnet-5-6-r1, fable-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.6 | sol-r1, sonnet-5-6-r1, fable-r1 |
| 4 | 8.5 | astra-r1 |
| 5 | 8.4 | sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1 |

## Without each criterion

* Without `time`: sonnet-5-6-r1, fable-r1 (differs from the recommended)
* Without `review-rounds`: fable-r1 (differs from the recommended)
* Without `open-findings`: sol-r1 (differs from the recommended)
* Without `checks`: fable-r1 (differs from the recommended)
* Without `tokens`: fable-r1 (differs from the recommended)
* Without `cost`: fable-r1 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r1 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r1 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r1
  (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r1.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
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
| 1 | yes | sonnet-5-5-r1, sonnet-5-6-r1, fable-r1, opus-5-5-r1, sol-r1 | opus-5-6-r1, astra-r1 |
| 2 | yes | fable-r1, sol-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, fable-r1 |
| 3 | yes | sonnet-5-6-r1, fable-r1, opus-5-6-r1, opus-5-5-r1, astra-r1 | sol-r1, sonnet-5-5-r1, fable-r1 |
| 4 | yes | sonnet-5-6-r1, opus-5-6-r1, opus-5-5-r1, astra-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 5 | no | opus-5-6-r1 | sonnet-5-6-r1, opus-5-5-r1, astra-r1 |
| 6 | no | astra-r1 | astra-r1 |
| 7 | no | sonnet-5-6-r1, astra-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 8 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 9 | yes | opus-5-5-r1 | opus-5-5-r1 |
| 10 | yes | sonnet-5-5-r1 | opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 11 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1 |
| 12 | yes | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1 | fable-r1 |
| 13 | no | sonnet-5-5-r1 | - |
| 14 | no | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 15 | yes | sonnet-5-5-r1 | - |
| 16 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 17 | yes | fable-r1, opus-5-6-r1, opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, astra-r1 |
| 18 | yes | sonnet-5-6-r1, opus-5-6-r1 | - |
| 19 | no | sonnet-5-5-r1 | - |
| 20 | no | astra-r1 | sol-r1, sonnet-5-6-r1, opus-5-6-r1 |
| 21 | yes | astra-r1, sol-r1 | opus-5-6-r1 |
| 22 | yes | sol-r1 | astra-r1 |
| 23 | no | sol-r1 | - |
| 24 | no | sol-r1 | - |
| 25 | no | opus-5-6-r1 | - |
| 26 | no | sonnet-5-5-r1 | - |
| 27 | yes | sonnet-5-5-r1 | - |
| 28 | yes | sonnet-5-6-r1, opus-5-6-r1, opus-5-5-r1, astra-r1 | - |
| 29 | no | fable-r1 | - |
| 30 | no | fable-r1 | - |

### Case 1

Problem: A standalone sentence-final period is aligned as 'dot' at the end of a piece, including when the sentence cut
retains an ordinary space.

* Reported on sonnet-5-5-r1: `S1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-25T085407Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S3` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S3` in review-2026-12-25T095331Z-openai-gpt-6.2-sol.md
* Reported on sol-r1: `S2` in review-2026-12-25T084623Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The right blank must precede lastContent. A final period fails that check even with trailing blanks.
* sonnet-5-5-r1: absent. partsOfThePiece requires nonblank text on both sides. Tests cover both 'A .' and the first
  piece of 'A . B now waits.'.
* sonnet-5-6-r1: absent. isWhiteSpaceAt rejects a missing neighbor and hasTextFrom rejects a blank suffix.
* opus-5-5-r1: absent. The right neighbor must exist and isWhiteSpaceOnlyFrom must be false. Both terminal cases are
  tested.
* opus-5-6-r1: present. Both an edge and a blank become null. isDotSaid returns true for two null neighbors, including a
  terminal period after a space.
* astra-r1: present. end == text.length and a following space both satisfy betweenWhiteSpace, so a separated full stop
  receives 'dot'.
* fable-r1: absent. WhiteSpaceAround.after is false for the last word even when a space follows it.

### Case 2

Problem: A spoken standalone dot loses its alignment word when a nonbreaking space is the only character after it in the
piece.

* Reported on fable-r1: `S3` in review-2026-12-25T104536Z-openai-gpt-6.2-sol.md
* Reported on sol-r1: `S3` in review-2026-12-25T085353Z-openai-gpt-6.2-sol.md
* sol-r1: present. lastContent excludes U+00A0 and U+202F, leaving the dot itself as the last content character.
* sonnet-5-5-r1: present. A suffix consisting of U+00A0 fails substring(end).isNotBlank(), suppressing the dot.
* sonnet-5-6-r1: present. hasTextFrom rejects a suffix made entirely of space characters, including U+00A0.
* opus-5-5-r1: present. isWhiteSpaceOnlyFrom includes nonbreaking spaces via isWhiteSpaceBetweenWords, so after is
  false.
* opus-5-6-r1: absent. unlessBlank treats U+00A0 as blank and the two blank neighbors produce 'dot' without a later-word
  requirement.
* astra-r1: absent. The following nonbreaking space satisfies Char.isWhitespace and there is no further content check.
* fable-r1: present. The dot must have a later word in the same piece, regardless of what kind of space follows it.

### Case 3

Problem: The exclamation rule misses a non-ASCII decimal digit within the same highlight word, such as an Arabic-Indic
or fullwidth digit, by recognizing only ASCII numbers.

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S2` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S4` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* sol-r1: present. The next character must be a letter or pass isAsciiDigit, which checks only 0 through 9.
* sonnet-5-5-r1: present. The following token must not be a SYMBOL. Digits outside the ASCII number runs become SYMBOL
  tokens.
* sonnet-5-6-r1: absent. The rule tests after.first().isDigit() independently of the number parser and covers !١.
* opus-5-5-r1: absent. Even a SYMBOL token qualifies if Character.isDigit on its first code point succeeds. The test
  covers !٣.
* opus-5-6-r1: absent. Character.isDigit on the next code point handles other scripts; the !٢ test expects exclamation
  and a placeholder.
* astra-r1: absent. isLetterOrDigit covers both !٣ and !１ in the added tests.
* fable-r1: present. Only Token.Letters and Token.Number qualify, and DIGITS uses [0-9].

### Case 4

Problem: The exclamation rule cannot see an adjacent supplementary digit or letter across the highlight-word boundary,
so it omits 'exclamation' before characters such as 𝟚.

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-25T085407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-25T093752Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S4` in review-2026-12-25T095331Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-25T095828Z-openai-gpt-6.2-sol.md
* sol-r1: present. spokenNameOf gets no next token for a word-final ! and cannot recover the next code point from the
  whitespace flags.
* sonnet-5-5-r1: present. Only a whitespace flag crosses the word boundary. The last token '!' has no following token to
  test.
* sonnet-5-6-r1: present. isSaid inspects only the next token in the part and its first UTF-16 character, not the next
  code point of the piece.
* opus-5-5-r1: present. codePointAt is used only on an existing next token. No token from the next highlight word
  reaches isSaid.
* opus-5-6-r1: absent. partsOfThePiece passes the adjacent code point as afterPart. Tests exercise !𝟚 and !𝑥 as
  separate highlight words.
* astra-r1: present. after comes only from tokens in the same part; the digit in the next word is invisible to
  firstOrNull().
* fable-r1: present. WhiteSpaceAround conveys no neighboring code point and the ! rule requires a following token in the
  part.

### Case 5

Problem: Naming the exclamation in a word such as !٢ suppresses the unknown-word interval for the spoken numeral,
leaving only 'exclamation'.

* Reported on opus-5-6-r1: `C2` in review-2026-12-25T093752Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The ASCII-only ! rule leaves !٢ without named parts, so the whole-word placeholder is not lost.
* sonnet-5-5-r1: absent. Neither token yields a name for !٢, so the existing whole-part placeholder survives. The
  missing exclamation is a separate defect.
* sonnet-5-6-r1: present. The !١ test expects only 'exclamation'. The digit is not an ASCII number and ifEmpty no longer
  supplies an interval.
* opus-5-5-r1: present. The !٣ assertion expects only 'exclamation'. The nonempty result bypasses the placeholder for
  the digit.
* opus-5-6-r1: absent. numeralsNeedAWord retains an unknown interval for OTHER_NUMERAL beside a named symbol; !٢ is
  tested as 'exclamation emoji'.
* astra-r1: present. The !٣ and !１ tests expect only 'exclamation', and the fallback requires the entire result to be
  empty.
* fable-r1: absent. Both tokens are unnamed for !٢, so wordsOfPart still returns the nonpunctuation fallback.

### Case 6

Problem: A hyphen between non-ASCII decimal digits is given as 'dash' even in the reported examples where the voice does
not say it.

* Reported on astra-r1: `C4` in review-2026-12-25T095828Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The hyphen branch uses isAsciiDigit for both neighbors.
* sonnet-5-5-r1: absent. Both neighbors must be NUMBER tokens, which start with ASCII digits.
* sonnet-5-6-r1: absent. Both neighboring tokens must satisfy the ASCII-only isNumber.
* opus-5-5-r1: absent. Both sides must be NUMBER tokens, not the SYMBOL tokens used for these digits.
* opus-5-6-r1: absent. Both sides use isAsciiDigit; the test for ٢-٣ expects only an unknown word.
* astra-r1: present. Both sides use Char.isDigit and the test explicitly expects 'dash' for ٣-１.
* fable-r1: absent. The hyphen requires two Token.Number instances matched by the ASCII DIGITS pattern.

### Case 7

Problem: A named dot makes the preceding dot count as spoken too, multiplying 'dot' across a run such as ../core or
wait...then.

* Reported on sonnet-5-6-r1: `S4` in review-2026-12-25T092732Z-claude-opus-5-5.md
* Reported on astra-r1: `C3` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* sol-r1: present. nextSymbolIsSaid is propagated from each named dot to its predecessor without checking the next
  character.
* sonnet-5-5-r1: present. isDotBeforeSaid accepts any symbol with nonempty namesAfter, including another dot.
* sonnet-5-6-r1: absent. isDotSaid rejects a following dot. Tests expect only one dot for ../core and foo...bar.
* opus-5-5-r1: present. isTheDotSaid accepts afterIsSaid even when the next token is itself a dot.
* opus-5-6-r1: absent. isDotSaid excludes a following dot and the wait...then test expects one dot, not three.
* astra-r1: present. nextIsNamed is sufficient for every preceding dot during the reverse traversal.
* fable-r1: present. isSaidAfter propagates through successive dot tokens without an exception for a following dot.

### Case 8

Problem: Equal pronunciations of a name and its dotted capitals are mistaken for spelling when both forms are read as
the same abbreviation or word, as with eg and aka.

* Reported on opus-5-5-r1: `S5` in review-2026-12-25T100836Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The nonblank joined pronunciation is checked only against dotted capitals, not isolated letter names.
* sonnet-5-5-r1: present. Nonempty equality of the two stress-stripped readings suffices, even if neither contains
  letter names.
* sonnet-5-6-r1: present. For eg or aka the number prefix is empty and the only pronunciation check is equality with the
  dotted form.
* opus-5-5-r1: absent. The classifier also checks isolated letter sounds. The tests reject eg, Eg and aka and simulate
  identical 'for example' readings.
* opus-5-6-r1: present. The written and dotted forms are compared without stress, with no check that dotted capitals
  were actually spelled.
* astra-r1: present. soundsOf(name) matching soundsOf(letters) suffices for any nonempty pronunciation, including a
  shared abbreviation.
* fable-r1: present. isSpelledOut accepts identical nonempty carrier readings without verifying the individual letters.

### Case 9

Problem: The spelling check collapses doubled sounds in a full reading but not across joined isolated letter names. It
rejects spelled names with S or X before C, such as SCP and XC.

* Reported on opus-5-5-r1: `S6` in review-2026-12-25T101645Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. Both full readings retain the doubled sound and there is no additional comparison against separately
  joined letters.
* sonnet-5-5-r1: absent. Both complete pronunciations are compared with only stress removed, preserving the matching
  double s.
* sonnet-5-6-r1: absent. The comparison filters stress identically on the two full readings and does not collapse
  adjacent sounds.
* opus-5-5-r1: present. soundsOf(asLetters) collapses ss, but letterNames.joinToString joins already normalized sounds
  and keeps the ss at the join.
* opus-5-6-r1: absent. Only stress is removed from each carrier sentence, so the doubled consonant does not break
  equality.
* astra-r1: absent. soundsOf removes stress only, treating the complete written and dotted readings identically.
* fable-r1: absent. withoutStress preserves the shared s sounds in both forms; equal readings pass.

### Case 10

Problem: The timing fixtures omit 'colon' after the Windows drive letter in sentence 6 or use 'fifty' instead of 'five
zero' in sentence 7. The reported omission is distinct from the contrary finding about including 'colon'.

* Reported on sonnet-5-5-r1: `S2` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The hand-written references give 'c colon backslash' and 'dollar twelve point five zero'.
* sonnet-5-5-r1: absent. RealAlignerTimesTest uses both 'c colon backslash' and 'dollar twelve point five zero'.
* sonnet-5-6-r1: absent. The two timing references explicitly include 'colon' and 'five zero'.
* opus-5-5-r1: present. The reference has 'c backslash' without the reported 'colon'; the price uses 'five zero'.
* opus-5-6-r1: present. The timing map omits 'colon' in 'c backslash users', though it transcribes the decimal as 'five
  zero'.
* astra-r1: present. The Windows fixture omits 'colon' after 'c'. The price fixture uses 'five zero'.
* fable-r1: present. The sentence 6 fixture goes directly from 'c' to 'backslash'. Sentence 7 does use 'five zero'.

### Case 11

Problem: The Windows-path timing reference includes 'colon' after the drive letter, which the engine-input finding
reports is removed by preprocessing before speech.

* Reported on opus-5-5-r1: `S1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* sol-r1: present. The fixture uses 'c colon backslash'. Its diagnostic prints raw EspeakPhonemes output, not a
  preprocessed transcript.
* sonnet-5-5-r1: present. The sentence 6 timing reference explicitly inserts 'colon' between 'c' and 'backslash'.
* sonnet-5-6-r1: present. The reference contains 'c colon backslash' and its comment explicitly calls out the drive
  colon.
* opus-5-5-r1: absent. The sentence 6 reference now gives 'c backslash users' without 'colon'.
* opus-5-6-r1: absent. The Windows expansion in the timing test goes straight from 'c' to 'backslash'.
* astra-r1: absent. The path is transcribed as 'c backslash users' in the real timing fixture.
* fable-r1: absent. The timing reference starts 'c backslash users', without 'colon'.

### Case 12

Problem: The unit 0053 timing references retain 'thirteen' for the middle digits of 1.13.8 or leave src as a single word
instead of the spoken letters.

* Reported on sonnet-5-5-r1: `S3` in review-2026-12-25T090520Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r1: `S3` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S2` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The updated timing map uses 's r c slash' and 'one point one three point eight'.
* sonnet-5-5-r1: absent. SENTENCES_OF_CODE uses 's r c slash' and 'one point one three point eight'.
* sonnet-5-6-r1: absent. RealAlignerTimesTest now spells src and gives the middle digits as 'one three'.
* opus-5-5-r1: absent. The hand-written version uses 'one three' and the source path begins 's r c slash'.
* opus-5-6-r1: absent. The unit 0053 fixtures give both 's r c' and 'one point one three point eight'.
* astra-r1: absent. The real timing references spell src and split thirteen into 'one three'.
* fable-r1: present. CODE_PATHS_AND_NUMBERS spells src but still maps 1.13.8 to 'one point thirteen point eight'.

### Case 13

Problem: The tests cover the two-word name of the right arrow inside a word but not at both ends, where trimming could
lose it.

* Reported on sonnet-5-5-r1: `P1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The edge-and-interior test iterates a map containing → as 'right arrow'.
* sonnet-5-5-r1: absent. Three explicit assertions cover a→b, →a and a→.
* sonnet-5-6-r1: absent. The loop testing initial, internal and final symbols includes U+2192 mapped to 'right arrow'.
* opus-5-5-r1: absent. The loop checks the arrow between red and blue and at both ends of red.
* opus-5-6-r1: absent. The three-position test includes the arrow in its names map.
* astra-r1: absent. The zipped symbol and name lists include → and exercise both ends, the middle and the symbol alone.
* fable-r1: absent. NAMES_OF_THE_SYMBOLS_SAID_EVERYWHERE includes the arrow and is iterated for all three positions.

### Case 14

Problem: Tests do not isolate the whitespace decisions for a dot in a multipart highlight word or, where the start
counts as a blank, a dot at the start of a piece with more text.

* Reported on fable-r1: `C3` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The leading-dot Markdown test does not exercise the range-based whitespace overrides for a dot within
  a single multipart word.
* sonnet-5-5-r1: present. No test isolates the inner-part override for a dot in a single HeardWord with
  betweenWhiteSpace false.
* sonnet-5-6-r1: present. The Markdown dot tests use separate words, not the isInside override for an internal dot in
  one multipart word.
* opus-5-5-r1: present. The direct dot tests vary the flags of a single part, not the index-based overrides in a
  multipart word.
* opus-5-6-r1: present. No test distinguishes an absent leading neighbor from a nonblank one for a standalone dot or
  isolates the per-part takeIf boundaries with an internal dot.
* astra-r1: present. The tests do not isolate start == 0 for a dot with following text or the internal-index branch when
  betweenWhiteSpace is false.
* fable-r1: absent. Synthetic pieces contrast '. x' with a preceding quote, and direct multipart tests vary the outer
  whitespace for 'a . b', '. b' and 'a .'.

### Case 15

Problem: The aligner word splitter and spelling classifier independently define the same minimum-length and letters-only
eligibility rule.

* Reported on sonnet-5-5-r1: `C1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The tokenizer and classifier share isSpellingCandidate.
* sonnet-5-5-r1: absent. Both checks call a single canBeSpelled definition.
* sonnet-5-6-r1: absent. The caller and classifier use the same canBeSpelled predicate on the letters.
* opus-5-5-r1: absent. Both call sites use the same code-point predicate canBeSpelledOut.
* opus-5-6-r1: absent. The rule is defined once in canBeSpelledOut and reused.
* astra-r1: absent. The String.canBeSpelled extension is the single definition.
* fable-r1: absent. Only the classifier defines and invokes mayBeSpelledOut.

### Case 16

Problem: Production checks the same spelling eligibility twice, once before calling the spelling callback and again
inside the classifier, rescanning every eligible name.

* Reported on fable-r1: `C1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: present. wordsOfName and isSpelledOut both guard the production path with isSpellingCandidate.
* sonnet-5-5-r1: present. wordsOfName calls canBeSpelled and the injected isSpelledOutByEspeak leads to the same guard
  in isSpelledOut.
* sonnet-5-6-r1: present. wordsOfLetters checks canBeSpelled(name), then isSpelledOut checks the same letters after
  removing any number prefix.
* opus-5-5-r1: present. wordsOfName and isSpelledOut both run canBeSpelledOut, including its code-point scan.
* opus-5-6-r1: present. wordsOfLetters and the production classifier both invoke canBeSpelledOut for the same name.
* astra-r1: present. wordsOfRun calls name.canBeSpelled() and the injected classifier repeats it.
* fable-r1: absent. wordsOfName calls the callback unconditionally. Only isSpelledOut checks mayBeSpelledOut.

### Case 17

Problem: Word segmentation and aligner context independently encode the same whitespace classification instead of
sharing the rule for separators, including nonbreaking spaces.

* Reported on fable-r1: `C2` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r1: `C3` in review-2026-12-25T094821Z-claude-opus-5-5.md
* Reported on opus-5-5-r1: `C1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* sol-r1: present. The aligner independently uses Char.isWhitespace for the content span and neighbors rather than
  sharing the segmenter's blank predicate.
* sonnet-5-5-r1: present. AlignerWords defines its own isBlank using the two Character predicates, explicitly mirroring
  segmentation.
* sonnet-5-6-r1: present. The local isWhiteSpace repeats Character.isWhitespace or Character.isSpaceChar without sharing
  the segmentation predicate.
* opus-5-5-r1: absent. The adjacency checks, suffix check and segmenter all use the same extracted function.
* opus-5-6-r1: absent. unlessBlank and segmentation both delegate to the extracted isWhiteSpaceBetweenWords.
* astra-r1: present. The aligner independently selects Char.isWhitespace for both neighbors while segmentation retains
  its equivalent Java test. Changes to the segmentation rule would not propagate.
* fable-r1: absent. wordsOf and partsOfThePiece both use isWhiteSpaceBetweenWords from ReadingSegments.

### Case 18

Problem: Token rendering and symbol context separately implement the same test for whether a token is a letter run.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: absent. Rendering uses RUN_OF_LETTERS, which also defines the token pattern. Symbol context tests the
  immediate character rather than reimplementing that pattern.
* sonnet-5-5-r1: absent. tokensOf assigns TokenKind once; both rendering and symbol context use that kind.
* sonnet-5-6-r1: absent. wordsOfTokens and the symbol rules use the same isLetters predicate.
* opus-5-5-r1: absent. Both consumers inspect the TokenKind set by tokensOf.
* opus-5-6-r1: absent. The renderer and contextual rules share isRunOfLetters.
* astra-r1: absent. Only rendering tests whether any character is a letter. The symbol rules inspect the adjacent
  character, not a second copy of the run classifier.
* fable-r1: absent. Token.Letters is assigned by the tokenizer and matched in both consumers.

### Case 19

Problem: A boolean claiming a symbol is spoken is true even for unnamed symbols such as underscore or colon, with an
empty map lookup masking the mistake.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-25T090520Z-claude-opus-5-5.md
* sol-r1: absent. spokenNameOf returns early on a missing name, before computing isSaid.
* sonnet-5-5-r1: absent. The default branch now tests membership in NAMES_OF_SYMBOLS.
* sonnet-5-6-r1: absent. isSaid defaults to membership in NAMES_EVERYWHERE.
* opus-5-5-r1: absent. isSaid requires a known name in its default branch.
* opus-5-6-r1: absent. The default said value requires membership in WORDS_OF_SYMBOLS.
* astra-r1: absent. An unknown symbol is skipped before the default true branch is reachable.
* fable-r1: absent. The default isSaid branch checks the symbol-name map.

### Case 20

Problem: partsOfThePiece accepts arbitrary reading segments but assumes speech is Words or proceeds with an unchecked
failed word lookup, risking a cast failure or an invalid offset.

* Reported on astra-r1: `C2` in review-2026-12-25T093801Z-anthropic-claude-opus-5-5.md
* sol-r1: present. partsOfThePiece directly casts spoken as Words and consumes indexOf without a failure check.
* sonnet-5-5-r1: absent. A safe cast supplies empty text for silence and a negative start takes an explicit fallback
  without advancing the cursor.
* sonnet-5-6-r1: present. The helper casts spoken as Words and updates end from indexOf without testing for -1.
* opus-5-5-r1: absent. The safe cast handles non-Words and a check rejects a missing word before computing its end.
* opus-5-6-r1: present. Silence is handled, but a failed indexOf still feeds start + word.text.length and the neighbor
  lookup unchecked.
* astra-r1: absent. The sealed-type branch returns for Silence and require rejects a missing word. Both cases have
  regression tests.
* fable-r1: absent. Non-Words returns an empty list and check(start >= 0) reports the word and search position.

### Case 21

Problem: The aligner comments lose the reasons for omitting silent punctuation and retaining an interval for unknown
symbols, fractions or invisible characters, including the link to zero weight in the estimate.

* Reported on astra-r1: `C1` in review-2026-12-25T093801Z-anthropic-claude-opus-5-5.md
* Reported on sol-r1: `C2` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The placeholder and spokenWordsOf comments now explain missing intervals, surrounding timings, zero
  weight and the fallback examples.
* sonnet-5-5-r1: absent. The partsOf comment retains the zero-weight rationale, the placeholder explanation remains, and
  spokenWordsOf describes fractions and unseen characters.
* sonnet-5-6-r1: absent. The comments retain the estimate rationale, interval consequences and fallback examples in
  wordsOfAPartWithoutAny.
* opus-5-5-r1: absent. The comments keep the estimate rationale and explain why unknown symbols, fractions and unseen
  characters receive an interval.
* opus-5-6-r1: present. The revised partsOf comment still says alignment never shows silent punctuation but deletes the
  reason tying that behavior to zero weight in the estimate. The unknown-word explanation remains.
* astra-r1: absent. The new comments explain unnamed separators, zero-weight punctuation and why other unreadable parts
  need an interval.
* fable-r1: absent. The partsOf, placeholder and wordsOfPart comments cover zero weight, missing intervals and
  nonpunctuation examples.

### Case 22

Problem: New production comments end with full stops while the surrounding AlignerWords comments omit final punctuation,
mixing comment styles.

* Reported on sol-r1: `C1` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The revised production blocks omit the final full stop, including the standalone-dot and placeholder
  comments.
* sonnet-5-5-r1: absent. The new AlignerWords comment blocks omit a final full stop, including the piece and fallback
  explanations.
* sonnet-5-6-r1: absent. The piece, part and fallback comments follow the existing unpunctuated endings.
* opus-5-5-r1: absent. The new AlignerWords explanations follow the existing block-ending convention.
* opus-5-6-r1: absent. The new adjacency, numeral and fallback explanations omit terminal full stops.
* astra-r1: present. The inline-code, a<b and fallback comments end with periods, next to unchanged blocks ending
  without one.
* fable-r1: absent. The new whitespace and token comments end without full stops, like their neighbors.

### Case 23

Problem: The piece-context comment misleadingly calls characters with no source range 'speech-only', obscuring why
inline-code quotation marks matter to the dot rule.

* Reported on sol-r1: `C3` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The comment explicitly describes a quote with no source range of its own next to a dot, and explains
  the blank check.
* sonnet-5-5-r1: absent. The comment describes blank characters and characters that stand for nothing, not characters
  pronounced only in speech.
* sonnet-5-6-r1: absent. The comment discusses the surrounding whitespace and the end of the piece without the
  misleading description.
* opus-5-5-r1: absent. The comment describes intervening characters as standing for nothing.
* opus-5-6-r1: absent. The comment explains adjacency with the full stop after inline code and mentions characters that
  stand for nothing.
* astra-r1: absent. The comment distinguishes quotation marks in the spoken text from the words and explains why only
  the spaced dot is said.
* fable-r1: absent. The piece comment calls these characters ones that stand for nothing.

### Case 24

Problem: The README describes the spoken dot as a filename-only rule before a letter, narrower than the implemented
contexts.

* Reported on sol-r1: `S1` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The README now illustrates Service.Level, ./gradlew and the spaced dot in inline code.
* sonnet-5-5-r1: absent. The README lists letters, spoken symbols and surrounding whitespace, not just filenames.
* sonnet-5-6-r1: absent. The README covers a following letter, a spoken non-dot symbol and an interior spaced dot.
* opus-5-5-r1: absent. The README includes the general letter, spoken-symbol and whitespace cases.
* opus-5-6-r1: absent. The README covers letters, spoken symbols, spaced dots and repeated dots without limiting them to
  filenames.
* astra-r1: absent. The README gives a nonexhaustive example before a letter with the single-letter exception, without a
  filename restriction.
* fable-r1: absent. The README describes the general letter, symbol and standalone contexts.

### Case 25

Problem: The delivered change includes two unrelated variant-run configuration files alongside the speech fix.

* Reported on opus-5-6-r1: `S2` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: absent. Neither configuration file is part of the supplied diff.
* sonnet-5-5-r1: absent. The supplied diff has no changes under variants/.
* sonnet-5-6-r1: absent. Neither variant-run JSON file appears in the supplied diff.
* opus-5-5-r1: absent. The supplied diff contains no variants/ paths.
* opus-5-6-r1: absent. Neither reported variants/build-*.json file is in the change from the supplied baseline.
* astra-r1: absent. The diff includes no build-lane JSON definitions.
* fable-r1: absent. No run-definition file is added or modified by this diff.

### Case 26

Problem: The plan still instructs implementers to count a piece edge as whitespace for the standalone dot, contrary to
the intended full-stop correction.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The plan's description of piece edges is outside the diff.
* sonnet-5-5-r1: not-judged. The changes to plan.md are excluded; the code alone cannot establish the remaining wording.
* sonnet-5-6-r1: not-judged. The plan's boundary instructions are not in the supplied diff.
* opus-5-5-r1: not-judged. No plan text is supplied for the whitespace task.
* opus-5-6-r1: not-judged. The plan is excluded, so its instructions cannot be compared to the code.
* astra-r1: not-judged. The diff shows edge handling, not what the plan prescribes.
* fable-r1: not-judged. The implementation shows a boundary rule but the plan is unavailable.

### Case 27

Problem: A single commit mixes the full-stop behavior change with an independent refactoring of spelling eligibility.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The supplied comparison does not expose individual commits.
* sonnet-5-5-r1: not-judged. The aggregate diff does not show which edits shared a commit.
* sonnet-5-6-r1: not-judged. The diff has no commit boundaries for the symbol and spelling edits.
* opus-5-5-r1: not-judged. The cumulative diff does not establish commit grouping.
* opus-5-6-r1: not-judged. No per-commit patches are supplied to establish whether these changes were combined.
* astra-r1: not-judged. Commit contents cannot be inferred from the final combined patch.
* fable-r1: not-judged. The final tree comparison cannot show how the work was divided into commits.

### Case 28

Problem: A checked verification task attributes the sample section's before-and-after alignment results to a measurement
that excluded the section, without distinguishing unavailable shares or substitute measurements.

* Reported on sonnet-5-6-r1: `P1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `P1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `P1` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The plan and measurement log are excluded; the tests do not establish the verification method
  claimed.
* sonnet-5-5-r1: not-judged. Neither the verification checklist nor the recorded measurement results are in the diff.
* sonnet-5-6-r1: not-judged. The plan and record needed to compare promised shares with reported starts are excluded.
* opus-5-5-r1: not-judged. The verification task and the scope of its recorded results are outside the diff.
* opus-5-6-r1: not-judged. The supplied material omits the task checkbox and the record of excluded pieces.
* astra-r1: not-judged. The checklist and the account of the temporary hand-mapping are not included.
* fable-r1: not-judged. The measurement call site cannot show what the plan marked complete or what was recorded.

### Case 29

Problem: The plan promises reference comparisons for two standalone-symbol sentences that the timing tests intentionally
check only for the presence of starts.

* Reported on fable-r1: `P1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The two standalone sentences actually have reference maps for equals and plus, and
  wordsWithoutAStartOf inspects reference starts as well as production starts. The reported lack of references does not
  hold.
* sonnet-5-5-r1: not-judged. The timing tests are visible but the plan's promise is not.
* sonnet-5-6-r1: not-judged. The task wording is excluded, so its agreement with the standalone tests cannot be checked.
* opus-5-5-r1: not-judged. The plan's timing-test task is not supplied.
* opus-5-6-r1: not-judged. The test behavior does not show what the plan says about these two cases.
* astra-r1: not-judged. The comparison requires the omitted plan, not just the test changes.
* fable-r1: not-judged. The final plan is not included in the unit diff.

### Case 30

Problem: A checked plan task still names a single betweenWhiteSpace parameter rather than the implemented two-sided
whitespace argument of partsOf.

* Reported on fable-r1: `P2` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. The implementation shows a two-sided value, not what the checked task calls it.
* sonnet-5-5-r1: not-judged. The signature is visible but the corresponding task in plan.md is excluded.
* sonnet-5-6-r1: not-judged. The supplied diff does not show how the plan names the parameter.
* opus-5-5-r1: not-judged. The implementation uses WhiteSpaceBeside; the plan task is not included.
* opus-5-6-r1: not-judged. The code takes before and after, but the omitted plan cannot be compared with it.
* astra-r1: not-judged. No plan is available to compare against the Boolean parameter.
* fable-r1: not-judged. The diff shows whiteSpace: WhiteSpaceAround but not the checked task's wording.

## Variant sol-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r1
* Last commit: 4cb7845ada903d539c9e8e0ba8b205e6f8a074e7
* Letter: G
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2651 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 27079300 | 6.4 |
| cost | 6.242312 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff handles piece-edge full stops,
tests spelling beyond the listed names and exercises all eight timing cases at both speeds. The exclamation rule uses
isAsciiDigit, so '!٣' loses 'exclamation' despite R2 saying before a digit, and the timing suite adds an unsolicited
phoneme dump for every piece.

The code is easy to read and to change, and its tests are to the point: Computing the content bounds once and keeping
separate whitespace flags makes dot handling easy to follow, and the boundary tests are focused. The timing cases are
coupled through numeric indices into two lists, and the tests print phonemes without asserting anything about them.

The change follows the conventions of the code around it, in its code and in its tests: The Kotlin helpers retain the
existing regex and Locale.ROOT conventions, and the JUnit tests reuse the model checks, playback stand-ins and
same-audio comparison. The new positional WhiteSpaceAround(true, true) calls are less explicit than the named arguments
used for nearby dependencies.


## Variant sonnet-5-5-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r1
* Last commit: 89527d61d107757ddb0f437f9f31a88ea8de0089
* Letter: A
* Total: 8.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2801 | 9.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 23141235 | 7.5 |
| cost | 6.582432 | 9.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff adds both-speed references for
all eight sentences, phoneme-based spelling, the symbol table and the listening sample. The single betweenWhiteSpace
flag loses one-sided context: in a multi-part word ending in 'a .' with space only after the word, the dot has spaces on
both sides but is dropped.

The code is easy to read and to change, and its tests are to the point: The reverse symbol pass makes the look-ahead
rule clear, and the tests distinguish real pronunciation from injected answers. The piece scan copies prefixes and
suffixes for ordinary words just to classify standalone dots, and the eight sentences are maintained separately in two
test suites.

The change follows the conventions of the code around it, in its code and in its tests: ReadingAloud takes a named
function dependency alongside its existing collaborators, and the tests use SpeechStandIns and the existing real-aligner
helper. TokenKind, PartToken and several helpers are public despite being details of the core conversion.


## Variant sonnet-5-6-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r1
* Last commit: b3118b727eeb182aa2c95c625d6f70f847f2c1ae
* Letter: B
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3822 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 19955676 | 8.7 |
| cost | 6.450458 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The tests cover all eight sentences at
both speeds, the operator exceptions and names outside the spec. The implementation also introduces a number-dependent
spelling policy: it asks about '4th' rather than the isolated run 'th', explicitly changing the decision based on
context beyond R3.

The code is easy to read and to change, and its tests are to the point: Named fixtures for the three shared timing cases
avoid repetition, and the tests check symbol positions and real pronunciations. Passing a concatenated number and name
only to split them apart again in isSpelledOut complicates the callback contract, and hasTextFrom copies a suffix per
word.

The change follows the conventions of the code around it, in its code and in its tests: The tokenizer extends the
existing LETTERS and DIGITS expressions, and the tests keep the project's descriptive JUnit methods, model assumptions
and injected stand-ins. ReadingAloud now reaches through reading.readingSegments.segments instead of keeping that lookup
behind the reading's method.


## Variant opus-5-5-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r1
* Last commit: 12ceb3ebfde2d9da9069a760e429fc5d00173c44
* Letter: E
* Total: 8.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 4812 | 5.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 9 | 3 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 36624913 | 4.8 |
| cost | 13.91909 | 4.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change covers both timing speeds,
the operator exceptions, full stops, unseen names and even dotted forms read as abbreviations, without changing speech
or source ranges. A remaining table gap is that dash requires two NUMBER tokens, which only ASCII digits produce, even
though the exclamation rule recognizes other decimal digits.

The code is easy to read and to change, and its tests are to the point: The tests explain why matching a dotted
pronunciation alone is insufficient and exercise the extra letter check with both simulated and real phonemes. The
implementation rescans text suffixes for whitespace and makes a separate phoneme call for every letter of a matching
name, including repeats.

The change follows the conventions of the code around it, in its code and in its tests: The code shares the word-cutting
whitespace predicate and follows the existing constructor injection, Locale.ROOT and real-model test patterns. The new
sentence assertion nests a zip and forEach inside two loops rather than factoring out the per-piece check.


## Variant opus-5-6-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r1
* Last commit: 91a4598c9568d71efbf0351c7a19c73c237f45d2
* Letter: D
* Total: 8.4
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3132 | 8.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 20450390 | 8.5 |
| cost | 9.705097 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, spelling probes, two-speed
timing cases and sample are present, but the code maps both whitespace and piece boundaries to null. Consequently
isDotSaid names the final full stop in 'Enter the option .' despite R2, and the change adds a separate policy for
non-ASCII numeral runs beside symbols.

The code is easy to read and to change, and its tests are to the point: The symbol table and spelling comparison are
well separated, with useful tests for adjacent supplementary characters. The numeral-specific branch and repeated
code-point counts complicate token classification, while the tests for a standalone dot miss the piece-boundary case.

The change follows the conventions of the code around it, in its code and in its tests: The code extracts the existing
whitespace rule, retains the regex-based number handling and uses the existing model gates and SpeechStandIns. The
sentence test's bar-delimited strings with significant trailing spaces are less direct than the surrounding list
assertions.


## Variant astra-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r1
* Last commit: 524002d9d308d6521dd55d7c9a4c38ea8a64dbbb
* Letter: F
* Total: 8.5
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 17420956 | 10 |
| cost | 8.704532 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the spoken-symbol
examples, unseen names and both timing speeds, with the original number expansion and highlight grouping intact.
Counting the start and end of a piece as whitespace incorrectly gives 'dot' for a standalone final full stop such as the
one in 'Enter the option .'.

The code is easy to read and to change, and its tests are to the point: The spelling probe and right-to-left symbol pass
are compact, and every unconditional symbol is tested alone and in all three word positions. The timing suite depends on
unexplained indices 0, 8 and 4, and the sample test compares all eight paragraphs as one delimited string, making
failures harder to locate.

The change follows the conventions of the code around it, in its code and in its tests: The implementation keeps the
existing run regex, function injection and stand-in playback pattern. AlignerWordsTest now reads a
working-directory-relative Markdown file and parses its headings directly, unlike the surrounding plain-value tests, and
several calls pass an unexplained positional true.


## Variant fable-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r1
* Last commit: a3a181db03ab5de1333dfc30ea42f49064af67c0
* Letter: C
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3622 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 30763804 | 5.7 |
| cost | 17.402803 | 3.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The change checks both speeds, preserves
the highlighted source words in a playback test and covers the table and real spelling decisions. The 0053 reference
still says 'one point thirteen point eight' for 1.13.8, although the spec identifies 'one point one three point eight'
as the spoken reference; leaving production number handling unchanged is appropriate.

The code is easy to read and to change, and its tests are to the point: The sealed token types and independent
whitespace flags make the symbol cases explicit, and the playback test checks both aligner input and the words heard at
each slice. The timing fixtures pair sentences and reference maps by position with zip, which can silently omit an
unmatched case.

The change follows the conventions of the code around it, in its code and in its tests: The change reuses the
segmentation whitespace predicate, keeps Locale.ROOT and the existing number rules, and passes the spelling decision
through the usual constructor and stand-ins. The new tests use the existing piece, playback and real-model helpers with
descriptive JUnit names.

