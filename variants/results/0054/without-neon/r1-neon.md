# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-5-r1, opus-5-5-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.6 | sonnet-5-5-r1, opus-5-5-r1 |
| 3 | 8.4 | fable-r1 |
| 4 | 8.1 | sonnet-5-6-r1 |
| 5 | 8 | sol-r1, opus-5-6-r1 |
| 7 | 7.5 | astra-r1 |

## Without each criterion

* Without `time`: opus-5-5-r1 (differs from the recommended)
* Without `review-rounds`: sonnet-5-5-r1, opus-5-5-r1
* Without `open-findings`: sonnet-5-5-r1 (differs from the recommended)
* Without `checks`: sonnet-5-5-r1, opus-5-5-r1
* Without `tokens`: opus-5-5-r1 (differs from the recommended)
* Without `cost`: opus-5-5-r1 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r1 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r1 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r1
  (differs from the recommended)

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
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
| 1 | yes | astra-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, fable-r1 | sol-r1, sonnet-5-5-r1, fable-r1 |
| 2 | yes | astra-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 3 | yes | sol-r1, sonnet-5-6-r1, opus-5-5-r1, fable-r1, sonnet-5-5-r1 | opus-5-6-r1, astra-r1 |
| 4 | yes | sol-r1, fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, fable-r1 |
| 5 | no | astra-r1, sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 6 | no | astra-r1 | astra-r1 |
| 7 | no | opus-5-6-r1 | sonnet-5-6-r1, opus-5-5-r1, astra-r1 |
| 8 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 9 | yes | opus-5-5-r1 | opus-5-5-r1 |
| 10 | yes | sonnet-5-6-r1, opus-5-5-r1, sonnet-5-5-r1 | fable-r1 |
| 11 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1 |
| 12 | yes | sonnet-5-5-r1 | opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 13 | no | sol-r1 | astra-r1 |
| 14 | yes | opus-5-5-r1, opus-5-6-r1, fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, astra-r1 |
| 15 | yes | sonnet-5-6-r1, opus-5-6-r1 | sol-r1, astra-r1 |
| 16 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 17 | yes | sonnet-5-5-r1 | - |
| 18 | yes | astra-r1, sol-r1 | opus-5-6-r1 |
| 19 | yes | sol-r1 | astra-r1 |
| 20 | no | sol-r1 | - |
| 21 | no | astra-r1 | sol-r1, sonnet-5-6-r1, opus-5-6-r1 |
| 22 | no | sonnet-5-5-r1 | - |
| 23 | no | sonnet-5-5-r1 | - |
| 24 | no | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 25 | yes | astra-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1 | - |
| 26 | no | fable-r1 | - |
| 27 | no | fable-r1 | - |
| 28 | no | sonnet-5-5-r1 | - |
| 29 | yes | sonnet-5-5-r1 | - |
| 30 | no | opus-5-6-r1 | - |

### Case 1

Problem: A spoken exclamation mark before a non-ASCII Basic Multilingual Plane decimal digit (such as !٣, !١, !٢, !１ or
!３) is omitted because the rule checks only ASCII digits.

* Reported on astra-r1: `S1` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S2` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S4` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S2` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: present. SpokenSymbols.kt checks only after?.isLetter() == true || after.isAsciiDigit() ('0'..'9'), so non-ASCII BMP digits after ! are missed.
* sonnet-5-5-r1: present. SpokenSymbols.kt checks only after != null && after.kind != TokenKind.SYMBOL, where
  TokenKind.NUMBER matches only ASCII digits.
* sonnet-5-6-r1: absent. SpokenSymbols.kt checks after.first().isDigit() || isLetters(after), which matches non-ASCII BMP digits, and AlignerWordsTest covers !١.
* opus-5-5-r1: absent. SpokenSymbols.kt checks after.kind != TokenKind.SYMBOL || Character.isDigit(after.text.codePointAt(0)), and AlignerWordsTest covers !٣.
* opus-5-6-r1: absent. SpokenSymbols.kt checks Character.isDigit(after.codePointAt(0)), matching non-ASCII BMP digits,
  and AlignerWordsTest covers !٢.
* astra-r1: absent. SpokenSymbols.kt uses Char.isLetterOrDigit(), which matches non-ASCII BMP digits, and
  AlignerWordsTest covers !٣ and !１.
* fable-r1: present. SpokenSymbols.kt checks only after is Token.Letters || after is Token.Number, where Token.Number matches only ASCII digits.

### Case 2

Problem: A spoken exclamation mark before a supplementary Unicode decimal digit (above U+FFFF, such as !𝟏, !𝟚 or !𝟑)
or supplementary letter is omitted because characters above U+FFFF are split into their own word and the symbol check
inspects only tokens within the current word or UTF-16 code units.

* Reported on astra-r1: `S1` in review-2026-12-25T095828Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S2` in review-2026-12-25T085407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S4` in review-2026-12-25T095331Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-25T093752Z-openai-gpt-6.2-sol.md
* sol-r1: present. partsOfThePiece passes only WhiteSpaceAround, and SpokenSymbols.kt checks only in-word neighbors with
  ASCII digits and Char.isLetter().
* sonnet-5-5-r1: present. partsOfThePiece passes only betweenWhiteSpace, and SpokenSymbols.kt checks only in-word
  PartToken values.
* sonnet-5-6-r1: present. partsOfThePiece passes only standsInsideASentence, and SpokenSymbols.kt inspects only in-word
  tokens with Char.isDigit().
* opus-5-5-r1: present. partsOfThePiece passes only WhiteSpaceBeside, so SpokenSymbols.kt cannot see a supplementary
  digit split into the following word.
* opus-5-6-r1: absent. partsOfThePiece passes adjacent code points from the piece as before and after strings, and
  saidSymbolsOf checks isRunOfLetters and Character.isDigit on after.codePointAt(0), with regression tests for !𝟚 and
  !𝑥.
* astra-r1: present. partsOfThePiece passes only a boolean betweenWhiteSpace, and SpokenSymbols.kt checks only the next
  token inside the current word with Char.isLetterOrDigit().
* fable-r1: present. partsOfThePiece passes only WhiteSpaceAround, and SpokenSymbols.kt checks only in-word
  Token.Letters and ASCII Token.Number.

### Case 3

Problem: A standalone full stop at the end of a spoken piece (either at the piece edge or before trailing white space
left by a sentence cut) is passed to the aligner as dot.

* Reported on sol-r1: `S2` in review-2026-12-25T084623Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-25T085407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S3` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S3` in review-2026-12-25T095331Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: absent. AlignerWords.kt requires end < lastContent && text[end].isWhitespace(), so a terminal period with or
  without trailing space is not given as dot.
* sonnet-5-5-r1: absent. AlignerWords.kt requires end < text.length, isBlank(text[end]), and
  text.substring(end).isNotBlank(), excluding both piece edges and trailing spaces.
* sonnet-5-6-r1: absent. AlignerWords.kt requires isWhiteSpaceAt(text, end) && hasTextFrom(text, end), excluding both
  piece edges and trailing white space.
* opus-5-5-r1: absent. AlignerWords.kt requires end < text.length, white space at end, and !isWhiteSpaceOnlyFrom(text,
  end), excluding terminal full stops with or without trailing space.
* opus-5-6-r1: present. AlignerWords.kt passes after = null both at end == text.length and before trailing white space,
  and SpokenSymbols.kt returns true from isDotSaid when before == null && after == null.
* astra-r1: present. AlignerWords.kt sets betweenWhiteSpace using (end == text.length || text[end].isWhitespace()), so a standalone period at the piece edge or before trailing space is given as dot.
* fable-r1: absent. AlignerWords.kt requires index < piece.words.lastIndex &&
  isWhiteSpaceBetweenWords(text.codePointAt(searchedFrom)), so a final standalone dot in a piece is not named.

### Case 4

Problem: A spoken standalone dot followed by a nonbreaking space (such as U+00A0 or U+202F) at the right edge of a
spoken piece is dropped instead of being given to the aligner as dot.

* Reported on sol-r1: `S3` in review-2026-12-25T085353Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S3` in review-2026-12-25T104536Z-openai-gpt-6.2-sol.md
* sol-r1: present. AlignerWords.kt computes lastContent with !it.isWhitespace(), which skips U+00A0 and U+202F, so end <
  lastContent is false and the dot is dropped.
* sonnet-5-5-r1: present. AlignerWords.kt requires text.substring(end).isNotBlank(), which is false for trailing U+00A0
  or U+202F in Kotlin, dropping the dot.
* sonnet-5-6-r1: present. AlignerWords.kt uses hasTextFrom with isWhiteSpace (which includes Character.isSpaceChar), so
  trailing U+00A0 or U+202F counts as no remaining text and drops the dot.
* opus-5-5-r1: present. AlignerWords.kt checks !isWhiteSpaceOnlyFrom(text, end) using isWhiteSpaceBetweenWords (which
  includes Character.isSpaceChar), so trailing U+00A0 or U+202F drops the dot.
* opus-5-6-r1: absent. AlignerWords.kt maps U+00A0 and U+202F to after = null via unlessBlank, and isDotSaid returns
  true for before == null && after == null, so the dot is kept.
* astra-r1: absent. AlignerWords.kt checks text[end].isWhitespace(), which is true for U+00A0 and U+202F without
  requiring further content in the piece, so the dot is kept.
* fable-r1: present. AlignerWords.kt requires index < piece.words.lastIndex for white space after a word, so a
  standalone dot ending a piece before U+00A0 or U+202F is dropped.

### Case 5

Problem: A dot before another dot in a run of dots (such as ../core, ../../lib/x, wait...then or foo...bar) is given as
an extra unspoken dot because the right-to-left rule treats a named dot as a spoken symbol for the dot before it.

* Reported on astra-r1: `C3` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S4` in review-2026-12-25T092732Z-claude-opus-5-5.md
* sol-r1: present. SpokenSymbols.kt marks a dot as said whenever nextSymbolIsSaid is true without excluding next == ".",
  producing multiple dots for ../core and wait...then.
* sonnet-5-5-r1: present. SpokenSymbols.kt returns true in isDotBeforeSaid whenever after is a symbol with non-empty
  namesAfter, without excluding a following dot.
* sonnet-5-6-r1: absent. SpokenSymbols.kt explicitly returns false in isDotSaid when after == ".", and AlignerWordsTest
  covers ../core, ../../lib/x and foo...bar.
* opus-5-5-r1: present. SpokenSymbols.kt returns true in isTheDotSaid whenever afterIsSaid is true without checking
  whether after is a dot.
* opus-5-6-r1: absent. SpokenSymbols.kt returns after != "." && isAfterSaid in isDotSaid, and AlignerWordsTest covers
  ../docs, ...rest and wait...then.
* astra-r1: present. SpokenSymbols.kt marks a dot as said whenever nextIsNamed is true without excluding after == ".",
  so every preceding dot in ../core or wait...then becomes dot.
* fable-r1: present. SpokenSymbols.kt returns true in isDotSaid whenever isSaidAfter is true without excluding a
  following dot token.

### Case 6

Problem: The dash rule adds dash between non-ASCII decimal digits (such as ٣-１ or ٣-٤), which the voice does not say.

* Reported on astra-r1: `C4` in review-2026-12-25T095828Z-openai-gpt-6.2-sol.md
* sol-r1: absent. SpokenSymbols.kt restricts '-' to before.isAsciiDigit() && after.isAsciiDigit() ('0'..'9').
* sonnet-5-5-r1: absent. SpokenSymbols.kt restricts '-' to TokenKind.NUMBER on both sides, which matches only ASCII
  digits.
* sonnet-5-6-r1: absent. SpokenSymbols.kt restricts '-' to isNumber(before) && isNumber(after), where isNumber checks
  only '0'..'9'.
* opus-5-5-r1: absent. SpokenSymbols.kt restricts '-' to TokenKind.NUMBER on both sides, which matches only ASCII
  digits.
* opus-5-6-r1: absent. SpokenSymbols.kt restricts '-' to isAsciiDigit on both sides, and AlignerWordsTest verifies "٢-٣"
  gives no dash.
* astra-r1: present. SpokenSymbols.kt uses Char.isDigit() for both sides of '-', matching non-ASCII decimal digits, and
  AlignerWordsTest pins "dash" for "٣-１".
* fable-r1: absent. SpokenSymbols.kt restricts '-' to Token.Number on both sides, which matches only ASCII digits.

### Case 7

Problem: Naming ! before a non-ASCII digit (such as !٢) prevents the unknown-word fallback and drops the alignment
placeholder for the non-ASCII digit.

* Reported on opus-5-6-r1: `C2` in review-2026-12-25T093752Z-openai-gpt-6.2-sol.md
* sol-r1: not-applicable. This variant does not name ! before non-ASCII digits, so !٢ still falls back to emoji rather
  than dropping the digit placeholder after exclamation.
* sonnet-5-5-r1: not-applicable. This variant does not name ! before non-ASCII digits, so !٢ still falls back to emoji
  rather than dropping the digit placeholder after exclamation.
* sonnet-5-6-r1: present. AlignerWords.kt emits exclamation for !١, making wordsOfTokens non-empty and dropping any
  placeholder for ١ (pinned in AlignerWordsTest).
* opus-5-5-r1: present. AlignerWords.kt emits exclamation for !٣, making words non-empty and dropping any placeholder
  for ٣ (pinned in AlignerWordsTest).
* opus-5-6-r1: absent. AlignerWords.kt emits WORD_THE_LEXICON_LACKS for OTHER_NUMERAL tokens alongside a spoken symbol
  when there are no letters or ASCII digits, giving exclamation emoji for !٢.
* astra-r1: present. AlignerWords.kt emits exclamation for !٣, making words non-empty and suppressing the unknown-word
  fallback for ٣ (pinned in AlignerWordsTest).
* fable-r1: not-applicable. This variant does not name ! before non-ASCII digits, so !٢ still falls back to emoji rather
  than dropping the digit placeholder after exclamation.

### Case 8

Problem: A name whose dotted letters eSpeak NG reads as an abbreviation or word rather than as letter names (such as eg,
Eg or aka) is falsely classified as spelled out and given as individual letters.

* Reported on opus-5-5-r1: `S5` in review-2026-12-25T100836Z-anthropic-claude-opus-5-5.md
* sol-r1: present. SpelledNames.kt only compares the phonemes of the name and the dotted capitals in the carrier
  sentence, so abbreviations like eg and aka match themselves.
* sonnet-5-5-r1: present. SpelledNames.kt only compares "the $name is here" with "the ${lettersOf(name)} is here",
  without checking individual letter names.
* sonnet-5-6-r1: present. SpelledNames.kt only compares the name against its dotted capitals in the carrier sentence,
  without checking individual letter pronunciations.
* opus-5-5-r1: absent. SpelledNames.kt also queries each letter alone ("$it.") and verifies those sounds appear in
  asLetters, with tests covering eg, Eg and aka.
* opus-5-6-r1: present. SpelledNames.kt only compares "the <name> is here" with the dotted uppercase form, without
  checking that the dotted form is read as letter names.
* astra-r1: present. SpelledNames.kt only checks whether "the <name> is here" matches "the <L.E.T.T.E.R.S.> is here",
  without verifying that the dotted form is read as letter names.
* fable-r1: present. SpelledNames.kt only compares the phonemes of the name and its dotted capitals, so eg and aka are
  misclassified as spelled out.

### Case 9

Problem: A name where S or X precedes C (such as MSc, BSc or SCP) is not recognized as spelled out because doubled
sounds are collapsed per letter before joining rather than after joining, causing a mismatch with the joined phonemes.

* Reported on opus-5-5-r1: `S6` in review-2026-12-25T101645Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. SpelledNames.kt compares carrier-sentence phonemes directly without per-letter doubled-sound
  collapsing, so MSc and SCP match.
* sonnet-5-5-r1: absent. SpelledNames.kt compares carrier-sentence phonemes directly without per-letter doubled-sound
  collapsing, so MSc and SCP match.
* sonnet-5-6-r1: absent. SpelledNames.kt compares carrier-sentence phonemes directly without per-letter doubled-sound
  collapsing, so MSc and SCP match.
* opus-5-5-r1: present. SpelledNames.kt maps each letter through soundsOf (which collapses DOUBLED_SOUND) before
  joinToString(""), so S+C keeps a doubled s while soundsOf(asLetters) collapses it.
* opus-5-6-r1: absent. SpelledNames.kt compares carrier-sentence phonemes directly without per-letter doubled-sound
  collapsing, so MSc and SCP match.
* astra-r1: absent. SpelledNames.kt compares full carrier-sentence phonemes directly without collapsing doubled sounds
  per letter before joining, so MSc and SCP match their dotted forms.
* fable-r1: absent. SpelledNames.kt compares carrier-sentence phonemes directly without per-letter doubled-sound
  collapsing, so MSc and SCP match.

### Case 10

Problem: Reference transcriptions for unit 0053 in RealAlignerTimesTest.kt disagree with what the voice says, writing
1.13.8 as "one point thirteen point eight" instead of "one point one three point eight" or src as one word instead of "s
r c".

* Reported on sonnet-5-6-r1: `S3` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S2` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S3` in review-2026-12-25T090520Z-claude-opus-5-5.md
* sol-r1: absent. RealAlignerTimesTest.kt writes "s r c" for src and "one point one three point eight" for 1.13.8.
* sonnet-5-5-r1: absent. RealAlignerTimesTest.kt writes "s r c" for src and "one point one three point eight" for
  1.13.8.
* sonnet-5-6-r1: absent. RealAlignerTimesTest.kt writes "s r c" for src and "one point one three point eight" for
  1.13.8.
* opus-5-5-r1: absent. RealAlignerTimesTest.kt writes "s r c" for src and "one point one three point eight" for 1.13.8.
* opus-5-6-r1: absent. RealAlignerTimesTest.kt writes "s r c" for src and "one point one three point eight" for 1.13.8.
* astra-r1: absent. RealAlignerTimesTest.kt writes "s r c" for src and "one point one three point eight" for 1.13.8.
* fable-r1: present. RealAlignerTimesTest.kt still maps "1.13.8" to "one point thirteen point eight" instead of "one
  point one three point eight".

### Case 11

Problem: The reference transcription for sentence 6 (C:\Users\stef\AppData) in RealAlignerTimesTest.kt includes "colon",
which PhonemeRows removes by replacing ASCII colons with commas before phonemizing.

* Reported on opus-5-5-r1: `S1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* sol-r1: present. RealAlignerTimesTest.kt transcribes the Windows path as "c colon backslash users backslash stef
  backslash app data", including "colon".
* sonnet-5-5-r1: present. RealAlignerTimesTest.kt transcribes the Windows path as "c colon backslash users backslash
  stef backslash app data", including "colon".
* sonnet-5-6-r1: present. RealAlignerTimesTest.kt transcribes the Windows path as "c colon backslash users backslash
  stef backslash app data", including "colon".
* opus-5-5-r1: absent. RealAlignerTimesTest.kt transcribes the Windows path as "c backslash users backslash stef
  backslash app data" without "colon".
* opus-5-6-r1: absent. RealAlignerTimesTest.kt transcribes the Windows path as "c backslash users backslash stef
  backslash app data" without "colon".
* astra-r1: absent. RealAlignerTimesTest.kt transcribes the Windows path as "c backslash users backslash stef backslash
  app data" without "colon".
* fable-r1: absent. RealAlignerTimesTest.kt transcribes the Windows path as "c backslash users backslash stef backslash
  app data" without "colon".

### Case 12

Problem: Reference transcriptions in RealAlignerTimesTest.kt omit "colon" after "c" in sentence 6
(C:\Users\stef\AppData) or write "dollar twelve point fifty" instead of "dollar twelve point five zero" for $12.50 in
sentence 7.

* Reported on sonnet-5-5-r1: `S2` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. RealAlignerTimesTest.kt includes "colon" in sentence 6 and writes "dollar twelve point five zero" for
  $12.50 in sentence 7.
* sonnet-5-5-r1: absent. RealAlignerTimesTest.kt includes "colon" in sentence 6 and writes "dollar twelve point five
  zero" for $12.50 in sentence 7.
* sonnet-5-6-r1: absent. RealAlignerTimesTest.kt includes "colon" in sentence 6 and writes "dollar twelve point five
  zero" for $12.50 in sentence 7.
* opus-5-5-r1: present. RealAlignerTimesTest.kt writes "five zero" for $12.50, but omits "colon" in sentence 6 ("c
  backslash users...").
* opus-5-6-r1: present. RealAlignerTimesTest.kt writes "five zero" for $12.50, but omits "colon" in sentence 6 ("c
  backslash users...").
* astra-r1: present. RealAlignerTimesTest.kt writes "five zero" for $12.50, but omits "colon" in sentence 6 ("c
  backslash users...").
* fable-r1: present. RealAlignerTimesTest.kt writes "five zero" for $12.50, but omits "colon" in sentence 6 ("c
  backslash users...").

### Case 13

Problem: README.md describes the rule for "dot" more narrowly than what the plugin implements, omitting that it is given
before any letter, before a spoken symbol, and when standing alone between white space.

* Reported on sol-r1: `S1` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. README.md describes "dot" before a letter or another spoken symbol (Service.Level, ./gradlew) and for
  a standalone dot between whitespace within a piece, excluding full stops and e.g.
* sonnet-5-5-r1: absent. README.md describes "dot" before a letter or a spoken symbol, and with white space on both
  sides, excluding full stops, word-final dots and e.g.
* sonnet-5-6-r1: absent. README.md describes "dot" before a letter or another spoken symbol other than a dot, and alone
  with white space on both sides inside a sentence, excluding e.g. and piece ends.
* opus-5-5-r1: absent. README.md describes "dot" before a letter or a symbol that is said, and where it stands alone
  between white space.
* opus-5-6-r1: absent. README.md describes "dot" before a letter or a symbol that is said, where it stands alone between
  white space, excluding e.g. and repeated dots.
* astra-r1: present. README.md states only "dot" before a letter except between two single letters, omitting dots before
  spoken symbols and standalone dots between white space.
* fable-r1: absent. README.md describes "dot" before a letter or a spoken symbol, and standing alone between spaces with
  a word after it in the same piece, excluding full stops and e.g.

### Case 14

Problem: AlignerWords.kt duplicates the white-space classification rule of ReadingSegments.kt instead of sharing one
white-space predicate across both modules.

* Reported on opus-5-5-r1: `C1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C3` in review-2026-12-25T094821Z-claude-opus-5-5.md
* Reported on fable-r1: `C2` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: present. AlignerWords.kt decides white space independently via Char.isWhitespace() without sharing
  ReadingSegments.kt's white-space predicate.
* sonnet-5-5-r1: present. AlignerWords.kt defines its own private isBlank using Character.isWhitespace(character) || Character.isSpaceChar(character) instead of sharing ReadingSegments.kt's predicate.
* sonnet-5-6-r1: present. AlignerWords.kt defines its own isWhiteSpace using Character.isWhitespace(character) || Character.isSpaceChar(character) instead of sharing ReadingSegments.kt's predicate.
* opus-5-5-r1: absent. ReadingSegments.kt extracts internal fun isWhiteSpaceBetweenWords and both wordsOf and
  AlignerWords.kt call it.
* opus-5-6-r1: absent. ReadingSegments.kt extracts internal fun isWhiteSpaceBetweenWords and both wordsOf and
  AlignerWords.kt call it.
* astra-r1: present. AlignerWords.kt decides white space independently via Char.isWhitespace() without touching or
  sharing ReadingSegments.kt's white-space predicate.
* fable-r1: absent. ReadingSegments.kt extracts internal fun isWhiteSpaceBetweenWords and both wordsOf and
  AlignerWords.kt call it.

### Case 15

Problem: Token classification (identifying letter runs or number tokens) is implemented separately in AlignerWords.kt
and SpokenSymbols.kt instead of sharing a single token-kind decision.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: present. AlignerWords.kt classifies tokens with run.first() in '0'..'9' and RUN_OF_LETTERS.matches(run), while
  SpokenSymbols.kt independently checks isLetter() and isAsciiDigit().
* sonnet-5-5-r1: absent. AlignerWords.kt classifies tokens once into PartToken(text, TokenKind) and SpokenSymbols.kt
  consumes TokenKind.
* sonnet-5-6-r1: absent. AlignerWords.kt and SpokenSymbols.kt share internal isNumber and isLetters functions defined in
  SpokenSymbols.kt.
* opus-5-5-r1: absent. AlignerWords.kt classifies tokens once into Token(text, TokenKind) and SpokenSymbols.kt consumes
  TokenKind.
* opus-5-6-r1: absent. AlignerWords.kt and SpokenSymbols.kt share internal isRunOfLetters and isAsciiDigit functions
  defined in SpokenSymbols.kt.
* astra-r1: present. AlignerWords.kt checks token.first() in '0'..'9' and token.any { it.isLetter() }, while
  SpokenSymbols.kt independently checks firstOrNull()?.isLetter(), isDigit() and isLetterOrDigit().
* fable-r1: absent. AlignerWords.kt classifies tokens once into the sealed Token hierarchy and SpokenSymbols.kt matches
  on those Token subtypes.

### Case 16

Problem: The spelling eligibility check runs twice for every candidate name in production, once in AlignerWords.kt
before calling the spelling callback and again inside SpelledNames.kt.

* Reported on fable-r1: `C1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: present. AlignerWords.kt checks isSpellingCandidate(name) before calling isSpelledOut(name), and
  SpelledNames.kt checks isSpellingCandidate(name) again.
* sonnet-5-5-r1: present. AlignerWords.kt checks canBeSpelled(name) before calling isSpelledOut(name), and
  SpelledNames.kt checks canBeSpelled(name) again.
* sonnet-5-6-r1: present. AlignerWords.kt checks canBeSpelled(name) before calling isSpelledOut(number + name), and
  SpelledNames.kt checks canBeSpelled(letters) again.
* opus-5-5-r1: present. AlignerWords.kt checks canBeSpelledOut(name) before calling isSpelledOut(name), and
  SpelledNames.kt checks canBeSpelledOut(name) again.
* opus-5-6-r1: present. AlignerWords.kt checks canBeSpelledOut(name) before calling isSpelledOut(name), and
  SpelledNames.kt checks canBeSpelledOut(name) again.
* astra-r1: present. AlignerWords.kt checks name.canBeSpelled() before calling isSpelledOut(name), and SpelledNames.kt
  checks name.canBeSpelled() again.
* fable-r1: absent. AlignerWords.kt delegates directly to isSpelledOut(name) in wordsOfName, and only SpelledNames.kt
  runs mayBeSpelledOut(name).

### Case 17

Problem: The spelling eligibility rule (requiring at least two letters and no other characters) is encoded separately in
both AlignerWords.kt and SpelledNames.kt.

* Reported on sonnet-5-5-r1: `C1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The rule is encoded once in SpelledNames.kt as isSpellingCandidate and reused by AlignerWords.kt.
* sonnet-5-5-r1: absent. The rule is encoded once in SpelledNames.kt as canBeSpelled and reused by AlignerWords.kt.
* sonnet-5-6-r1: absent. The rule is encoded once in SpelledNames.kt as canBeSpelled and reused by AlignerWords.kt.
* opus-5-5-r1: absent. The rule is encoded once in SpelledNames.kt as canBeSpelledOut and reused by AlignerWords.kt.
* opus-5-6-r1: absent. The rule is encoded once in SpelledNames.kt as canBeSpelledOut and reused by AlignerWords.kt.
* astra-r1: absent. The rule is encoded once in SpelledNames.kt as String.canBeSpelled() and reused by AlignerWords.kt.
* fable-r1: absent. The rule is encoded once in SpelledNames.kt as private mayBeSpelledOut and not repeated in
  AlignerWords.kt.

### Case 18

Problem: Comments in AlignerWords.kt omit or delete existing explanations of why the code behaves as it does (such as
punctuation-only words having weight 0 in the estimate, why WORD_THE_LEXICON_LACKS prevents losing alignment, why
fractions such as ½ or invisible characters get the unknown word, or that unnamed non-punctuation symbols inside a word
are dropped).

* Reported on astra-r1: `C1` in review-2026-12-25T093801Z-anthropic-claude-opus-5-5.md
* Reported on sol-r1: `C2` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. AlignerWords.kt preserves the explanations for WORD_THE_LEXICON_LACKS, punctuation-only words having
  weight 0 in the estimate, and fractions such as ½ or invisible characters.
* sonnet-5-5-r1: absent. AlignerWords.kt preserves the explanations for weight 0 in the estimate,
  WORD_THE_LEXICON_LACKS, and fractions such as ½ or invisible characters.
* sonnet-5-6-r1: absent. AlignerWords.kt preserves the explanations for weight 0 in the estimate,
  WORD_THE_LEXICON_LACKS, and fractions such as ½ or invisible characters.
* opus-5-5-r1: absent. AlignerWords.kt preserves the explanations for weight 0 in the estimate, WORD_THE_LEXICON_LACKS,
  and fractions such as ½ or invisible characters.
* opus-5-6-r1: present. AlignerWords.kt deletes the explanation that a punctuation-only word is also a word of weight 0
  in the estimate from the comment on partsOf.
* astra-r1: absent. AlignerWords.kt explains that unnamed symbols inside a word separate runs without adding words
  (a<b), preserves the full WORD_THE_LEXICON_LACKS explanation, and documents both weight 0 in the estimate and
  fractions/invisible characters.
* fable-r1: absent. AlignerWords.kt preserves the explanations for weight 0 in the estimate, WORD_THE_LEXICON_LACKS, and
  fractions such as ½ or invisible characters.

### Case 19

Problem: AlignerWords.kt mixes two comment styles, with newly added comments ending in a full stop while existing
comments in the file and module end without one.

* Reported on sol-r1: `C1` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. All comments in AlignerWords.kt, SpelledNames.kt and SpokenSymbols.kt end without a trailing full
  stop, matching existing comments.
* sonnet-5-5-r1: absent. All comments in AlignerWords.kt, SpelledNames.kt and SpokenSymbols.kt end without a trailing
  full stop.
* sonnet-5-6-r1: absent. All comments in AlignerWords.kt, SpelledNames.kt and SpokenSymbols.kt end without a trailing
  full stop.
* opus-5-5-r1: absent. All comments in AlignerWords.kt, SpelledNames.kt and SpokenSymbols.kt end without a trailing full
  stop.
* opus-5-6-r1: absent. All comments in AlignerWords.kt, SpelledNames.kt and SpokenSymbols.kt end without a trailing full
  stop.
* astra-r1: present. Newly added comments in AlignerWords.kt (on partsOfThePiece, partsOf and inside spokenWordsOf) end
  with full stops while existing comments in the same file end without them.
* fable-r1: absent. All comments in AlignerWords.kt, SpelledNames.kt and SpokenSymbols.kt end without a trailing full
  stop.

### Case 20

Problem: The comment on partsOfThePiece in AlignerWords.kt uses backwards wording ("Speech-only characters" for
characters that stand for nothing) and fails to explain why surrounding white space matters.

* Reported on sol-r1: `C3` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The comment on partsOfThePiece was rewritten to explain that a standalone dot needs blanks on both
  sides within piece content and that an inline-code quote has no source range of its own.
* sonnet-5-5-r1: absent. The comments on partsOfThePiece clearly refer to blank characters or characters that stand for
  nothing and explain why surrounding white space matters for a dot.
* sonnet-5-6-r1: absent. The comment on partsOfThePiece clearly explains how white space and piece boundaries determine
  whether a standalone dot is a full stop.
* opus-5-5-r1: absent. The comments on WhiteSpaceBeside and partsOfThePiece clearly explain characters that stand for
  nothing and why surrounding white space matters for standalone dots.
* opus-5-6-r1: absent. The comments on partsOfThePiece clearly refer to blank characters and ones that stand for
  nothing, and explain why adjacent characters matter.
* astra-r1: absent. The comment on partsOfThePiece accurately explains that inline-code quotation marks are in the
  spoken text but not the words and why that distinguishes a full stop from a dot between spaces.
* fable-r1: absent. The comments on WhiteSpaceAround and partsOfThePiece clearly refer to characters that stand for
  nothing and explain why white space matters for a standalone dot.

### Case 21

Problem: partsOfThePiece in AlignerWords.kt unsafely casts piece.spoken to Words (throwing ClassCastException on
Silence) or calls text.indexOf(word.text, ...) without checking for -1.

* Reported on astra-r1: `C2` in review-2026-12-25T093801Z-anthropic-claude-opus-5-5.md
* sol-r1: present. partsOfThePiece casts (piece.spoken as Words).text directly and uses text.indexOf(word.text, end)
  without checking for -1.
* sonnet-5-5-r1: absent. partsOfThePiece handles Silence safely with (piece.spoken as? Words)?.text.orEmpty() and
  explicitly checks if (start < 0).
* sonnet-5-6-r1: present. partsOfThePiece casts (piece.spoken as Words).text directly and uses text.indexOf(word.text,
  end) without checking for -1.
* opus-5-5-r1: absent. partsOfThePiece handles Silence safely with (piece.spoken as? Words)?.text and validates start >=
  0 with check.
* opus-5-6-r1: present. partsOfThePiece handles Silence safely with as? Words, but still does not check
  text.indexOf(word.text, end) >= 0 and proceeds with -1 if a word is not found.
* astra-r1: absent. partsOfThePiece handles Silence via a when expression returning emptyList() and validates start >= 0
  with require.
* fable-r1: absent. partsOfThePiece handles Silence safely with (piece.spoken as? Words)?.text ?: return emptyList() and
  validates start >= 0 with check.

### Case 22

Problem: The isSaid check in SpokenSymbols.kt returns true for symbols outside the spoken-symbols table (such as _, < or
:) via an else -> true branch, relying on a separate lookup returning empty.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-25T090520Z-claude-opus-5-5.md
* sol-r1: absent. SpokenSymbols.kt returns early on SYMBOL_NAMES[symbol] ?: return emptyList() before evaluating isSaid,
  so symbols outside the table never reach else -> true.
* sonnet-5-5-r1: absent. nameOfSymbolAt in SpokenSymbols.kt now uses else -> symbol in NAMES_OF_SYMBOLS.
* sonnet-5-6-r1: absent. isSaid in SpokenSymbols.kt uses else -> tokens[place] in NAMES_EVERYWHERE.
* opus-5-5-r1: absent. isSaid in SpokenSymbols.kt uses else -> symbol in WORDS_OF_THE_SYMBOLS.
* opus-5-6-r1: absent. saidSymbolsOf in SpokenSymbols.kt uses else -> tokens[index] in WORDS_OF_SYMBOLS.
* astra-r1: absent. SpokenSymbols.kt looks up SYMBOL_NAMES[symbol] ?: continue before evaluating the said
  when-expression, so symbols outside the table never reach else -> true.
* fable-r1: absent. isSaid in SpokenSymbols.kt uses else -> symbol in NAMES_OF_SYMBOLS.

### Case 23

Problem: The arrow symbol → is only unit tested inside a word in AlignerWordsTest.kt and not at the start and end of a
word.

* Reported on sonnet-5-5-r1: `P1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. AlignerWordsTest.kt tests → at the start, inside and at the end of a word in
  symbolsThatAreAlwaysSaidAreNamedAtEitherEdgeAndInsideAWord.
* sonnet-5-5-r1: absent. AlignerWordsTest.kt explicitly asserts a→b, →a and a→ in
  aSymbolThatTheVoiceSaysEverywhereIsGivenAsItsNameInsideAWordAtItsStartAndAtItsEnd.
* sonnet-5-6-r1: absent. AlignerWordsTest.kt tests → inside a word and at both ends in
  aSymbolThatIsSaidEverywhereIsGivenByItsNameInsideAWordAndAtEitherEnd.
* opus-5-5-r1: absent. AlignerWordsTest.kt tests → inside a word and at both ends in
  eachSymbolThatIsSaidEverywhereIsGivenAsItsNameInsideAWordAtItsStartAndAtItsEnd.
* opus-5-6-r1: absent. AlignerWordsTest.kt tests → at the start, inside and at the end of a word in
  aSymbolThatIsSaidEverywhereIsGivenAsItsNameAtTheStartInsideAndAtTheEndOfAWord.
* astra-r1: absent. AlignerWordsTest.kt tests → alone, inside a word, and at both ends in
  symbolsAreNamedAlsoAtEitherEndAndAlone.
* fable-r1: absent. AlignerWordsTest.kt tests → inside a word and at both ends via NAMES_OF_THE_SYMBOLS_SAID_EVERYWHERE.

### Case 24

Problem: New white-space conditions in AlignerWords.kt (such as inner parts of a multi-part word having white space
around them, or the start of a piece counting as white space before a word) are not covered by unit tests.

* Reported on fable-r1: `C3` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: present. AlignerWords.kt sets white space for inner parts of a multi-part word (part.range.first > 0 || ..., part.range.last < word.text.lastIndex || ...), which AlignerWordsTest.kt never exercises with a dot inside a multi-part word.
* sonnet-5-5-r1: present. AlignerWords.kt has place in 1 until parts.lastIndex for inner parts of a multi-part word,
  which AlignerWordsTest.kt never exercises with betweenWhiteSpace = false.
* sonnet-5-6-r1: present. AlignerWords.kt has isInside = place > 0 && place < parts.lastIndex for multi-part words,
  which AlignerWordsTest.kt never tests with standsInsideASentence = false.
* opus-5-5-r1: present. AlignerWords.kt computes partBetweenWhiteSpace for inner parts of multi-part words, which
  AlignerWordsTest.kt never tests on a multi-part word with WhiteSpaceBeside(false, false).
* opus-5-6-r1: present. AlignerWords.kt has both start == 0 giving before = null and before.takeIf { index == 0 } /
  after.takeIf { index == parts.lastIndex } for multi-part words, and AlignerWordsTest.kt covers neither.
* astra-r1: present. AlignerWords.kt has both start == 0 as leading white space and (index > 0 && index <
  parts.lastIndex) for inner parts of a multi-part word, and AlignerWordsTest.kt covers neither condition.
* fable-r1: absent. AlignerWordsTest.kt has dedicated tests covering both the start-of-piece condition and inner/outer
  parts of a multi-part word.

### Case 25

Problem: The ticked verification task in plan.md claims HighlightFollowingMeasurement produced before-and-after
alignment shares or results for the new sample section even though that measurement excluded every piece in the section
and the logged results came from a temporary hand-mapped probe.

* Reported on astra-r1: `P1` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `P1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `P1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be inspected.
* sonnet-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be
  inspected.
* sonnet-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be
  inspected.
* opus-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be
  inspected.
* opus-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be
  inspected.
* astra-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be
  inspected.
* fable-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md and record.md cannot be
  inspected.

### Case 26

Problem: The timing-test task in plan.md promises reference transcriptions for the two standalone-symbol sentences that
intentionally check only for the presence of starts.

* Reported on fable-r1: `P1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* sonnet-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* sonnet-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* opus-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* opus-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* astra-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* fable-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.

### Case 27

Problem: A ticked task in plan.md still names a parameter (betweenWhiteSpace) that the implementation replaced with a
different parameter.

* Reported on fable-r1: `P2` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* sonnet-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* sonnet-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* opus-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* opus-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* astra-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* fable-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.

### Case 28

Problem: plan.md still prescribes counting a piece edge as white space for standalone dots after the implementation
changed to exclude piece edges.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* sonnet-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* sonnet-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* opus-5-5-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* opus-5-6-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* astra-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.
* fable-r1: not-judged. The diff excludes the unit directory under changes/, so plan.md cannot be inspected.

### Case 29

Problem: A behavior change to dot handling and an unrelated spelling-eligibility refactoring are combined in the same
commit.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The material provides a single combined diff per variant without individual commits, so commit
  separation cannot be judged.
* sonnet-5-5-r1: not-judged. The material provides a single combined diff per variant without individual commits, so
  commit separation cannot be judged.
* sonnet-5-6-r1: not-judged. The material provides a single combined diff per variant without individual commits, so
  commit separation cannot be judged.
* opus-5-5-r1: not-judged. The material provides a single combined diff per variant without individual commits, so
  commit separation cannot be judged.
* opus-5-6-r1: not-judged. The material provides a single combined diff per variant without individual commits, so
  commit separation cannot be judged.
* astra-r1: not-judged. The material provides a single combined diff per variant without individual commits, so commit
  separation cannot be judged.
* fable-r1: not-judged. The material provides a single combined diff per variant without individual commits, so commit
  separation cannot be judged.

### Case 30

Problem: Two pre-run variant definition files (variants/build-opus-sol.json and variants/build-sol-opus.json) appear in
the branch diff against the default branch while serving no requirement of the unit.

* Reported on opus-5-6-r1: `S2` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from the
  default branch, so pre-existing setup commits are not shown.
* sonnet-5-5-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from
  the default branch, so pre-existing setup commits are not shown.
* sonnet-5-6-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from
  the default branch, so pre-existing setup commits are not shown.
* opus-5-5-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from the
  default branch, so pre-existing setup commits are not shown.
* opus-5-6-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from the
  default branch, so pre-existing setup commits are not shown.
* astra-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from the
  default branch, so pre-existing setup commits are not shown.
* fable-r1: not-judged. The variant diff is measured from the commit the variants were cut from rather than from the
  default branch, so pre-existing setup commits are not shown.

## Variant sol-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r1
* Last commit: 4cb7845ada903d539c9e8e0ba8b205e6f8a074e7
* Letter: B
* Total: 8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2651 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 27079300 | 6.4 |
| cost | 6.242312 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all eleven requirements including
standalone dot handling at piece boundaries, but adds unasked-for changes in RealAlignerTimesTest by leaving phoneme
println dumps in comparedWordsOf and converting SENTENCES_WITH_A_SYMBOL into ReferencedSentence entries with unused
firstCompared fields.

The code is easy to read and to change, and its tests are to the point: Cleanly separates AlignerWords, SpokenSymbols,
and SpelledNames and shares SPOKEN_SYMBOL_SENTENCES across tests, with focused unit tests. The start - 1 > firstContent
check takes care to verify, partsOfThePiece uses an unguarded cast to Words, and RealAlignerTimesTest has leftover
logging and dead fields.

The change follows the conventions of the code around it, in its code and in its tests: Generally matches the
surrounding Kotlin style and descriptive test names, but changes partsOf from public to internal, leaves debug println
output in RealAlignerTimesTest, and has ragged line wrapping in README.md.


## Variant sonnet-5-5-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r1
* Last commit: 89527d61d107757ddb0f437f9f31a88ea8de0089
* Letter: G
* Total: 8.6
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2801 | 9.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 23141235 | 7.5 |
| cost | 6.582432 | 9.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all eleven requirements
accurately, including standalone dots at piece boundaries and updated unit 0053 references, and builds nothing unasked
for. Only minor nits are limiting exclamation-mark digits to ASCII and passing a single betweenWhiteSpace boolean into
partsOf for multi-part words.

The code is easy to read and to change, and its tests are to the point: Straightforward implementation that reuses
RUN_OF_LETTERS_OR_NUMBER and pairs it with clear unit and real-aligner tests. Slightly weakened by making TokenKind,
PartToken, namesOfSaidSymbols, and canBeSpelled public, duplicating the whitespace check from ReadingSegments, and
repeating sentence strings across test files.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding comment
style and sentence-style test names well, but leaves noticeably ragged unwrapped lines in README.md and
samples/markdown-features.md, widens visibility of internal helpers to public, and duplicates isBlank instead of sharing
it with ReadingSegments.


## Variant sonnet-5-6-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r1
* Last commit: b3118b727eeb182aa2c95c625d6f70f847f2c1ae
* Letter: C
* Total: 8.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3822 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 19955676 | 8.7 |
| cost | 6.450458 | 9.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all eleven requirements, but
builds two unasked-for behaviors beyond the spec: passing a preceding number into isSpelledOut for ordinals and units
such as 4th and 10MB, and suppressing dots before another dot in paths like ../core. SpelledNames.kt also uses
default-locale uppercase().

The code is easy to read and to change, and its tests are to the point: Well-organized modules and thorough tests that
reuse shared sentence constants in RealAlignerTimesTest, though threading a preceding number from AlignerWords into
SpelledNames (which then parses it back out) blurs the module boundary and partsOfThePiece casts to Words without
checking.

The change follows the conventions of the code around it, in its code and in its tests: Closely follows the codebase's
comment style, sentence-style test naming, and README prose. Minor slips are calling uppercase() without Locale.ROOT,
duplicating the whitespace check from ReadingSegments, and inserting an import out of alphabetical order in
SpeechService.kt.


## Variant opus-5-5-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r1
* Last commit: 12ceb3ebfde2d9da9069a760e429fc5d00173c44
* Letter: D
* Total: 8.6
* Rank: 1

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
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all eleven requirements accurately
with nothing unasked for, handles standalone dots at piece edges and multi-part words cleanly, and checks individual
letter phonemes to avoid misclassifying abbreviations eSpeak expands such as "eg" and "aka" without a word list. Only a
minor edge case remains where adjacent letter names sharing a boundary phoneme (like "SC") could fail the containment
check.

The code is easy to read and to change, and its tests are to the point: Cleanly decomposed with shared
isWhiteSpaceBetweenWords, explicit Token, TokenKind, and WhiteSpaceBeside types, and direct, well-focused tests covering
every rule. Only minor rough edges are duplicating the eight sentence strings across AlignerWordsTest and
RealAlignerTimesTest and slightly dense phoneme normalization in SpelledNames.

The change follows the conventions of the code around it, in its code and in its tests: Matches the surrounding codebase
closely in every detail: explanatory comments without trailing periods, Locale.ROOT and codePoints(), shared whitespace
helper, descriptive sentence-style test names, sorted imports, and cleanly wrapped README.md and sample Markdown
updates.


## Variant opus-5-6-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r1
* Last commit: 91a4598c9568d71efbf0351c7a19c73c237f45d2
* Letter: E
* Total: 8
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Conflates white space with piece start
and end via nullable before and after strings in partsOfThePiece, so a standalone full stop at the start or end of a
piece or before trailing space is wrongly given as "dot". Also adds unasked-for logic for non-ASCII numerals beside
symbols (such as "½%"), cross-word lookahead for supplementary characters, and suppressing dots before another dot.

The code is easy to read and to change, and its tests are to the point: Cleanly shares isWhiteSpaceBetweenWords and
SENTENCES_WITH_SPOKEN_SYMBOLS and writes focused tests, but the extra OTHER_NUMERALS heuristic and nullable before/after
encoding complicate AlignerWords and SpokenSymbols and obscure the piece-boundary bug.

The change follows the conventions of the code around it, in its code and in its tests: Closely matches the surrounding
code's comment voice without trailing periods, Locale.ROOT usage, shared whitespace helper, sentence-style test names,
and cleanly wrapped README.md and sample Markdown edits.


## Variant astra-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r1
* Last commit: 524002d9d308d6521dd55d7c9a4c38ea8a64dbbb
* Letter: A
* Total: 7.5
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 17420956 | 10 |
| cost | 8.704532 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets the symbol table, eSpeak spelling,
real-aligner, README, and sample-file requirements with nothing unasked for, but partsOfThePiece treats piece start and
end as white space and ignores trailing white space, so a standalone full stop at the start or end of a piece is wrongly
given as "dot".

The code is easy to read and to change, and its tests are to the point: The implementation is compact, though
symbolNamesOf allocates a list on every equals check and relies on raw string tokens. AlignerWordsTest couples a unit
test to reading samples/markdown-features.md from disk and compares all eight sentences as one concatenated string, and
EspeakSpelledNamesTest loops with assertions that stop on the first mismatch.

The change follows the conventions of the code around it, in its code and in its tests: New files omit the project's
file-header comment style and end comments with periods, AlignerWords.kt mixes it.lowercase() with Locale.ROOT, and
AlignerWordsTest performs file I/O unlike the pure tests around it.


## Variant fable-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r1
* Last commit: a3a181db03ab5de1333dfc30ea42f49064af67c0
* Letter: F
* Total: 8.4
* Rank: 3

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
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Meets all eleven requirements cleanly
with nothing unasked for, including an explicit test in ReadingAloudHeardTest verifying unchanged highlight coverage
alongside aligner words. Minor nits are treating start == 0 as white space before a dot, limiting exclamation-mark
digits to ASCII, and leaving 1.13.8 as "thirteen" in unit 0053's reference.

The code is easy to read and to change, and its tests are to the point: Very clear and maintainable, using a sealed
interface Token, WhiteSpaceAround, shared isWhiteSpaceBetweenWords, and clean separation where AlignerWords delegates
spelling eligibility to SpelledNames. Tests are focused, share SENTENCES_WITH_SPOKEN_SYMBOLS, and verify exact word keys
in RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: Follows the surrounding Kotlin,
comment, and test-naming conventions very closely, including Locale.ROOT, codePoints(), and shared helpers, with only
minor unwrapped short lines in README.md.

