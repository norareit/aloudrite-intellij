# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-5-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.4 | sonnet-5-5-r1 |
| 2 | 8.1 | sonnet-5-6-r1 |
| 3 | 8 | fable-r1 |
| 4 | 7.7 | opus-5-5-r1, opus-5-6-r1 |
| 6 | 7.1 | sol-r1, astra-r1 |

## Without each criterion

* Without `time`: sonnet-5-5-r1
* Without `review-rounds`: sonnet-5-5-r1
* Without `open-findings`: sonnet-5-5-r1
* Without `checks`: sonnet-5-5-r1
* Without `tokens`: sonnet-5-5-r1
* Without `cost`: sonnet-5-5-r1, fable-r1 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r1 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-5-r1
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-5-r1

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r1.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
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
| 1 | yes | sonnet-5-6-r1, sonnet-5-5-r1, opus-5-5-r1, sol-r1, fable-r1 | opus-5-6-r1, astra-r1 |
| 2 | yes | sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 | sol-r1, sonnet-5-5-r1, fable-r1 |
| 3 | yes | sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 4 | yes | sonnet-5-6-r1, sonnet-5-5-r1, opus-5-5-r1 | fable-r1 |
| 5 | yes | sonnet-5-5-r1 | opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 6 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1 |
| 7 | yes | sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 | - |
| 8 | yes | sonnet-5-6-r1, opus-5-6-r1 | sol-r1, astra-r1 |
| 9 | yes | sonnet-5-5-r1 | - |
| 10 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |
| 11 | yes | opus-5-5-r1, opus-5-6-r1, fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, astra-r1 |
| 12 | no | sonnet-5-5-r1 | - |
| 13 | no | sonnet-5-5-r1 | - |
| 14 | yes | sonnet-5-5-r1 | - |
| 15 | no | sonnet-5-5-r1 | - |
| 16 | yes | opus-5-5-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 17 | yes | opus-5-5-r1 | opus-5-5-r1 |
| 18 | no | opus-5-6-r1 | - |
| 19 | no | opus-5-6-r1 | sonnet-5-6-r1, opus-5-5-r1, astra-r1 |
| 20 | no | sol-r1 | astra-r1 |
| 21 | yes | sol-r1 | astra-r1 |
| 22 | yes | sol-r1, astra-r1 | opus-5-6-r1 |
| 23 | no | sol-r1 | - |
| 24 | yes | sol-r1, fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, fable-r1 |
| 25 | no | astra-r1 | sol-r1, sonnet-5-6-r1, opus-5-6-r1 |
| 26 | no | sonnet-5-6-r1, astra-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 27 | no | astra-r1 | astra-r1 |
| 28 | no | fable-r1 | - |
| 29 | no | fable-r1 | - |
| 30 | no | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |

### Case 1

Problem: A full stop that is a word of its own and ends its piece, directly or before the white space that the sentence
cut leaves after it, is given to the aligner as "dot", because the edge of the piece or that trailing white space counts
as white space after the dot. The voice says no "dot" there (R2, R4).

* Reported on sonnet-5-6-r1: `S1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r1: `S1` in review-2026-12-25T085407Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S3` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S3` in review-2026-12-25T095331Z-openai-gpt-6.2-sol.md
* Reported on sol-r1: `S2` in review-2026-12-25T084623Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: absent. A dot alone needs white space on both sides inside the content of the piece (firstContent,
  lastContent), and three tests pin the full stop at the end, the one before trailing white space and the dot before any
  text as not named.
* sonnet-5-5-r1: absent. betweenWhiteSpace needs a blank character on both sides and text that is not blank before and
  after the word, and two tests pin `A .` and `A . B now waits.` as giving only "a".
* sonnet-5-6-r1: absent. partsOfThePiece says a word stands inside a sentence only with white space on both sides and
  more text of the piece after it (hasTextFrom), and AlignerWordsTest pins `The result is .` and the piece that keeps
  its trailing space as giving no "dot".
* opus-5-5-r1: absent. WhiteSpaceBeside.after is false at the end of the piece and where only white space follows
  (isWhiteSpaceOnlyFrom), and the test covers `Enter the option .` and `Enter the option . Then continue.`.
* opus-5-6-r1: present. partsOfThePiece gives null for white space and for an end of the piece alike, and isDotSaid
  returns `before == null` when nothing follows, so a dot alone after a space at the end of a piece, with or without
  trailing white space, is given as "dot". No test covers a full stop that ends a piece after a space.
* astra-r1: present. betweenWhiteSpace is
  `(start == 0 || white space before) && (end == text.length || white space after)`, so the edge of the piece and a
  trailing space both count, and a dot alone that ends a piece is given as "dot". The only piece test is for the dot
  inside inline code and the full stop directly after it.
* fable-r1: absent. WhiteSpaceAround.after needs another word of the piece after the dot, and
  aDotThatIsTheLastWordOfItsPieceIsAFullStopAndIsNotSaid pins `Keep the original file .` and the first piece of
  `red . blue here.`.

### Case 2

Problem: An exclamation mark directly before a decimal digit that is not ASCII, in the same word, as an Arabic-Indic or
a fullwidth digit, is given no "exclamation", because the rule recognises only ASCII numbers after it (R2).

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S4` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S2` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: present. spokenNameOf has `after?.isLetter() == true || after.isAsciiDigit()`, which is false before a digit
  outside 0 to 9. No test has such a digit.
* sonnet-5-5-r1: present. The rule is `after.kind != TokenKind.SYMBOL`, and a digit outside 0 to 9 is a SYMBOL token,
  since only ASCII runs are NUMBER. The word is then given only as the word the lexicon lacks. No test has such a digit.
* sonnet-5-6-r1: absent. isSaid has `after.first().isDigit() || isLetters(after)` for the exclamation mark, and the test
  expects "exclamation" for it before U+0661.
* opus-5-5-r1: absent. isSaid has `Character.isDigit(after.text.codePointAt(0))` for a symbol token after the
  exclamation mark, and the test expects "exclamation" before U+0663.
* opus-5-6-r1: absent. saidSymbolsOf has `Character.isDigit(after.codePointAt(0))`, and the test expects "exclamation
  emoji" for the mark before U+0662.
* astra-r1: absent. symbolNamesOf has `after.firstOrNull()?.isLetterOrDigit()`, and the test expects "exclamation"
  before an Arabic-Indic and a fullwidth digit.
* fable-r1: present. isSaid has `after is Token.Letters || after is Token.Number`, and Token.Number is made only of
  ASCII digits, so the mark before another digit gets no name.

### Case 3

Problem: An exclamation mark directly before a digit or a letter above U+FFFF, which the plugin makes a word of its own,
is given no "exclamation", because the rule looks only inside the word of the mark and not at the character next to it
in the piece (R2, R4).

* Reported on sonnet-5-6-r1: `S2` in review-2026-12-25T085407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S4` in review-2026-12-25T095331Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S1` in review-2026-12-25T093752Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-25T095828Z-openai-gpt-6.2-sol.md
* sol-r1: present. spokenNameOf sees the tokens of the part and two flags for white space, not the character after the
  word, and it does not name the mark before any digit outside 0 to 9.
* sonnet-5-5-r1: present. nameOfSymbolAt sees only the tokens of the part, and partsOfThePiece hands over one flag for
  white space, so the mark before a word of its own above U+FFFF gets no name.
* sonnet-5-6-r1: present. isSaid takes `after` from the tokens of the part alone, and partsOfThePiece hands a word only
  whether it stands inside a sentence. A mark whose digit is the next word has no token after it and gets no name.
* opus-5-5-r1: present. isSaid gets the tokens beside the symbol in its part and a flag for white space. Nothing carries
  the code point after the word, so `after` is null for a mark before a digit above U+FFFF.
* opus-5-6-r1: absent. partsOfThePiece hands each word the code point directly before and after it, saidSymbolsOf falls
  back on them at the ends of the part, and aSymbolIsSaidBeforeALetterOrADigitAboveFfff pins "exclamation" before
  U+1D7DA and U+1D465.
* astra-r1: present. symbolNamesOf takes `after` from the tokens of the part and partsOfThePiece hands over one flag, so
  the mark before a digit that is the next word is not named. The tests cover only digits of the Basic Multilingual
  Plane.
* fable-r1: present. isSaid sees the tokens of the part and the white space around it, never the next word, and it names
  the mark only before letters and ASCII numbers.

### Case 4

Problem: A reference of the sentences of unit 0053 in the timing test with the real aligner is not the words the voice
says: `src` given as one word where the voice spells it, or `1.13.8` given as "one point thirteen point eight" where the
voice says "one point one three point eight" (R8).

* Reported on sonnet-5-6-r1: `S3` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S3` in review-2026-12-25T090520Z-claude-opus-5-5.md
* Reported on opus-5-5-r1: `S2` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The reference of the path starts with "s r c slash" and that of `1.13.8` is "one point one three point
  eight".
* sonnet-5-5-r1: absent. The reference of the path starts with "s r c slash" and that of `1.13.8` is "one point one
  three point eight".
* sonnet-5-6-r1: absent. RealAlignerTimesTest has "s r c slash main ... dot k t" for the path and "one point one three
  point eight" for the version.
* opus-5-5-r1: absent. The reference of the path starts with "s r c slash" and that of `1.13.8` is "one point one three
  point eight".
* opus-5-6-r1: absent. The reference of the path starts with "s r c slash" and that of `1.13.8` is "one point one three
  point eight".
* astra-r1: absent. The reference of the path starts with "s r c slash" and that of `1.13.8` is "one point one three
  point eight".
* fable-r1: present. The path is given as "s r c slash ...", but the reference of `1.13.8` in the sentences of unit 0053
  is still "one point thirteen point eight", which is also what the plugin gives, so that sentence is compared with
  itself.

### Case 5

Problem: The hand-written references of sentences 6 and 7 of this unit in the timing test leave out words the voice was
found to say: the "colon" after the drive letter in sentence 6, and "five zero" for `$12.50` in sentence 7, which is
written as "twelve point fifty" (R1, R7).

* Reported on sonnet-5-5-r1: `S2` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The references are "c colon backslash users ..." and "dollar twelve point five zero".
* sonnet-5-5-r1: absent. The references are "c colon backslash users ..." and "dollar twelve point five zero".
* sonnet-5-6-r1: absent. The references are "c colon backslash users ..." and "dollar twelve point five zero".
* opus-5-5-r1: present. Sentence 7 has "dollar twelve point five zero", but the reference of sentence 6 is "c backslash
  users ..." with no "colon". The diff cannot show which of the two the engine says, and the case that reports the
  opposite is absent here.
* opus-5-6-r1: present. Sentence 7 has "five zero", but the reference of sentence 6 is "c backslash users backslash stef
  backslash app data", without "colon".
* astra-r1: present. Sentence 7 has "five zero", but the reference of sentence 6 is "c backslash users backslash stef
  backslash app data", without "colon".
* fable-r1: present. Sentence 7 has "five zero", but the reference of sentence 6 is "c backslash users backslash stef
  backslash app data", without "colon".

### Case 6

Problem: The hand-written reference of sentence 6 in the timing test holds a "colon" after the drive letter, which the
engine was found not to be given, since the phoneme rows replace an ASCII colon with a comma before eSpeak NG reads the
text (R1, R7).

* Reported on opus-5-5-r1: `S1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* sol-r1: present. The reference of sentence 6 is "c colon backslash users backslash stef backslash app data".
* sonnet-5-5-r1: present. The reference of sentence 6 is "c colon backslash users backslash stef backslash app data".
* sonnet-5-6-r1: present. The reference of sentence 6 is "c colon backslash users backslash stef backslash app data",
  and the comment above the list names the "colon" of a drive as a word of the phonemes.
* opus-5-5-r1: absent. The reference of sentence 6 is "c backslash users backslash stef backslash app data", with no
  "colon".
* opus-5-6-r1: absent. The reference of sentence 6 holds no "colon".
* astra-r1: absent. The reference of sentence 6 holds no "colon".
* fable-r1: absent. The reference of sentence 6 holds no "colon".

### Case 7

Problem: The plan ticks the verification task that records the before and after results of the highlight measurement for
the new sample section, though that measurement left out every piece of the section and the recorded numbers came from
another, temporary method.

* Reported on sonnet-5-6-r1: `P1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `P1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `P1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `P1` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.
* sonnet-5-5-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.
* sonnet-5-6-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.
* opus-5-5-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.
* opus-5-6-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.
* astra-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.
* fable-r1: not-judged. The finding is on plan.md and record.md of the unit's directory, which the diff leaves out.

### Case 8

Problem: What kind of token a run is, a run of letters or a number, is decided in two modules: once where the tokens are
turned into words, and again in the rules for when a symbol beside it is said. The two must agree and share no single
decision.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-25T084659Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C1` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: present. AlignerWords.kt tells a number by `run.first() in '0'..'9'` and letters by RUN_OF_LETTERS.matches,
  while spokenNameOf in SpokenSymbols.kt judges the tokens beside a symbol on its own, by isLetter and isAsciiDigit of
  their first or last character.
* sonnet-5-5-r1: absent. tokensOf gives each token a TokenKind once, and both wordsOfToken and nameOfSymbolAt read that
  kind.
* sonnet-5-6-r1: absent. AlignerWords.kt and the symbol rules both call isLetters and isNumber, which SpokenSymbols.kt
  defines once.
* opus-5-5-r1: absent. tokensOf gives each token a TokenKind once, and both wordsOfToken and isSaid read that kind.
* opus-5-6-r1: absent. spokenWordsOf and saidSymbolsOf both use isRunOfLetters and isAsciiDigit, defined once in
  SpokenSymbols.kt.
* astra-r1: present. spokenWordsOf tells letters by `token.any { it.isLetter() }` and a number by its first digit, while
  symbolNamesOf judges the neighbouring tokens on its own, by isLetter, isDigit and isLetterOrDigit of their first or
  last character.
* fable-r1: absent. tokensOf makes a sealed Token of Letters, Number or Symbol once, and both wordsOfToken and isSaid
  match on that type.

### Case 9

Problem: Two modules each hold a copy of their own of the rule for which names are asked about spelling, two letters or
more and nothing but letters, so the copies can drift apart.

* Reported on sonnet-5-5-r1: `C1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. isSpellingCandidate is defined once in SpelledNames.kt and wordsOfName calls it.
* sonnet-5-5-r1: absent. canBeSpelled is defined once in SpelledNames.kt, and wordsOfName in AlignerWords.kt calls it.
* sonnet-5-6-r1: absent. canBeSpelled is defined once in SpelledNames.kt and AlignerWords.kt calls it.
* opus-5-5-r1: absent. canBeSpelledOut is defined once in SpelledNames.kt and wordsOfName calls it.
* opus-5-6-r1: absent. canBeSpelledOut is defined once in SpelledNames.kt and wordsOfLetters calls it.
* astra-r1: absent. canBeSpelled is one extension function in SpelledNames.kt, which wordsOfRun calls.
* fable-r1: absent. mayBeSpelledOut is private to SpelledNames.kt and is the only statement of the rule. AlignerWords.kt
  asks isSpelledOut for every run of letters.

### Case 10

Problem: The check of whether a name can be asked about spelling runs twice for every candidate in production: the code
that cuts the tokens makes it before it calls the spelling callback, and the callback makes the same check again before
it asks eSpeak NG. Input is checked again past the boundary that checked it.

* Reported on fable-r1: `C1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: present. wordsOfName tests isSpellingCandidate(name) before isSpelledOut(name), and isSpelledOut tests
  isSpellingCandidate(name) again.
* sonnet-5-5-r1: present. wordsOfName has `canBeSpelled(name) && isSpelledOut(name)`, and isSpelledOut starts with
  `if (!canBeSpelled(name)) return false`.
* sonnet-5-6-r1: present. wordsOfLetters has `canBeSpelled(name) && isSpelledOut(number + name)`, and isSpelledOut
  starts with `if (!canBeSpelled(letters)) return false` on the same letters.
* opus-5-5-r1: present. wordsOfName tests canBeSpelledOut(name) before isSpelledOut(name), and isSpelledOut tests
  canBeSpelledOut(name) again.
* opus-5-6-r1: present. wordsOfLetters has `canBeSpelledOut(name) && isSpelledOut(name)`, and isSpelledOut starts with
  `if (!canBeSpelledOut(name)) return false`.
* astra-r1: present. wordsOfRun has `name.canBeSpelled() && isSpelledOut(name)`, and isSpelledOut starts with
  `if (!name.canBeSpelled()) return false`.
* fable-r1: absent. wordsOfName calls isSpelledOut(name) with no check of its own, and only isSpelledOut in
  SpelledNames.kt tests mayBeSpelledOut.

### Case 11

Problem: Which characters count as white space between words is decided in AlignerWords.kt apart from the rule by which
ReadingSegments cuts the words, though the plan has them be the same rule and the dot rule depends on the two agreeing.

* Reported on opus-5-5-r1: `C1` in review-2026-12-25T094407Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C3` in review-2026-12-25T094821Z-claude-opus-5-5.md
* Reported on fable-r1: `C2` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: present. partsOfThePiece decides the white space beside a word by Kotlin's Char.isWhitespace, written in
  AlignerWords.kt, and shares nothing with the rule in ReadingSegments.kt, which the diff does not touch. It is no copy
  of the two Java tests, but the decision stands in two places.
* sonnet-5-5-r1: present. AlignerWords.kt has a private isBlank with the two Java tests, under a comment that says it
  counts as the cut of the words does, and ReadingSegments.kt is not in the diff.
* sonnet-5-6-r1: present. AlignerWords.kt has a private isWhiteSpace of its own,
  `Character.isWhitespace(character) || Character.isSpaceChar(character)`, and the diff does not touch
  ReadingSegments.kt, which holds the same two tests.
* opus-5-5-r1: absent. isWhiteSpaceBetweenWords was moved out of wordsOf in ReadingSegments.kt, and both wordsOf and
  partsOfThePiece call it.
* opus-5-6-r1: absent. isWhiteSpaceBetweenWords in ReadingSegments.kt is used by wordsOf and by unlessBlank in
  AlignerWords.kt.
* astra-r1: present. partsOfThePiece decides the white space beside a word by `text[start - 1].isWhitespace()` and
  `text[end].isWhitespace()` in AlignerWords.kt, apart from the rule in ReadingSegments.kt, which the diff does not
  touch.
* fable-r1: absent. isWhiteSpaceBetweenWords in ReadingSegments.kt is the one statement of the rule, used by wordsOf and
  by partsOfThePiece.

### Case 12

Problem: The right arrow, the only symbol whose name has two words, is tested only inside a word and not at the start
and the end of one, where the other symbols that are said everywhere are tested.

* Reported on sonnet-5-5-r1: `P1` in review-2026-12-25T083449Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The map of the test holds the arrow, and each entry is asserted at either edge and inside a word.
* sonnet-5-5-r1: absent. The test asserts "a right arrow b", "right arrow a" and "a right arrow".
* sonnet-5-6-r1: absent. The list of the test for the symbols said everywhere holds U+2192, and each entry is asserted
  inside a word and at both ends.
* opus-5-5-r1: absent. The map of the test holds U+2192, and each entry is asserted inside a word, at its start and at
  its end.
* opus-5-6-r1: absent. The map of the test holds U+2192, and each entry is asserted at the start, inside and at the end
  of a word.
* astra-r1: absent. symbolsAreNamedAlsoAtEitherEndAndAlone runs over all eighteen symbols, the arrow among them, alone,
  at both ends and inside a word.
* fable-r1: absent. NAMES_OF_THE_SYMBOLS_SAID_EVERYWHERE holds U+2192, and the test asserts each entry inside a word, at
  its start and at its end.

### Case 13

Problem: The plan still says that an edge of a piece counts as white space for a dot that stands alone, after the code
stopped doing so, so the plan would lead a reader to undo the fix.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.
* sonnet-5-5-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.
* sonnet-5-6-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.
* opus-5-5-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.
* opus-5-6-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.
* astra-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.
* fable-r1: not-judged. The finding is on plan.md of the unit's directory, which the diff leaves out.

### Case 14

Problem: One commit changes the behavior of the dot rule and also extracts the unchanged rule of which names are asked
about spelling, against the rule of the standards that a commit changes behavior or structure and not both.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-25T084117Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at its end.
* sonnet-5-5-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at
  its end.
* sonnet-5-6-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at
  its end.
* opus-5-5-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at its
  end.
* opus-5-6-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at its
  end.
* astra-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at its
  end.
* fable-r1: not-judged. The finding is on how the work was cut into commits, and the diff shows only the tree at its
  end.

### Case 15

Problem: The value that says whether a symbol is said is true for symbols outside the table, such as `_`, `<` and `:`,
which get no name only because the lookup of the name comes back empty. The name of the value says the opposite of what
it holds for them.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-25T090520Z-claude-opus-5-5.md
* sol-r1: absent. spokenNameOf returns for a symbol without a name before isSaid is computed, so its `else -> true` is
  reached only for symbols of the table.
* sonnet-5-5-r1: absent. The last branch of isSaid in nameOfSymbolAt is `symbol in NAMES_OF_SYMBOLS`, which is false for
  a symbol outside the table.
* sonnet-5-6-r1: absent. The last branch of isSaid is `tokens[place] in NAMES_EVERYWHERE`, which is false for a symbol
  outside the table.
* opus-5-5-r1: absent. The last branch of isSaid is `symbol in WORDS_OF_THE_SYMBOLS`.
* opus-5-6-r1: absent. The last branch of saidSymbolsOf is `tokens[index] in WORDS_OF_SYMBOLS`.
* astra-r1: absent. symbolNamesOf skips a symbol without a name before `said` is computed, so its `else -> true` is
  reached only for symbols of the table.
* fable-r1: absent. The last branch of isSaid is `symbol in NAMES_OF_SYMBOLS`, and its comment says a symbol without a
  name is said nowhere.

### Case 16

Problem: A name is found spelled wherever eSpeak NG gives the same phonemes for the name and for its letters joined by
full stops, without a check that the dotted form is read as the names of the letters. Where eSpeak NG reads both as an
abbreviation or a word, as "eg" read as "for example" and "aka", the name is given as letters the voice does not say
(R3).

* Reported on opus-5-5-r1: `S5` in review-2026-12-25T100836Z-anthropic-claude-opus-5-5.md
* sol-r1: present. isSpelledOut compares only the two phoneme strings without stress.
* sonnet-5-5-r1: present. isSpelledOut compares only the phonemes of `the <name> is here` and of the letters with full
  stops, without stress.
* sonnet-5-6-r1: present. isSpelledOut returns `asWritten.isNotEmpty() && asWritten == asLetters`, the phonemes of the
  name against those of the letters with full stops, and nothing checks that these are the names of the letters.
* opus-5-5-r1: absent. isSpelledOut also asks for each letter alone and needs the sounds of those letter names to follow
  one another in the phonemes of the dotted form. SpelledNamesTest and EspeakSpelledNamesTest cover a name read as an
  abbreviation.
* opus-5-6-r1: present. isSpelledOut returns `asWritten.isNotEmpty() && asWritten == asLetters` and makes no other
  check.
* astra-r1: present. isSpelledOut returns `sounds.isNotEmpty() && sounds == soundsOf(letters)` and makes no other check.
* fable-r1: present. isSpelledOut returns `asWritten.isNotEmpty() && asWritten == asLetters` and makes no other check.

### Case 17

Problem: The check that the names of the letters follow one another merges a doubled sound in the phonemes of the joined
letters, but joins the letter names after each was merged alone. Where one letter name ends in the sound the next starts
with, as "S" or "X" before "C" in "MSc" and "SCP", the two sides differ and a name the voice spells is no longer found
spelled (R3).

* Reported on opus-5-5-r1: `S6` in review-2026-12-25T101645Z-anthropic-claude-opus-5-5.md
* sol-r1: not-applicable. isSpelledOut compares the two phoneme strings alone. It has no check of letter names and
  merges no doubled sound.
* sonnet-5-5-r1: not-applicable. isSpelledOut compares the two phoneme strings alone. It has no check of letter names
  and merges no doubled sound.
* sonnet-5-6-r1: not-applicable. isSpelledOut compares the two phoneme strings alone. It has no check of letter names
  and merges no doubled sound.
* opus-5-5-r1: present. soundsOf replaces a doubled sound by one in `soundsOf(asLetters)`, while the letter names are
  each passed through soundsOf and then joined by `joinToString("")`, so a sound doubled by the join itself is kept on
  that side only. No test has a name with "S" or "X" before "C".
* opus-5-6-r1: not-applicable. isSpelledOut compares the two phoneme strings alone. It has no check of letter names and
  merges no doubled sound.
* astra-r1: not-applicable. isSpelledOut compares the two phoneme strings alone. It has no check of letter names and
  merges no doubled sound.
* fable-r1: not-applicable. isSpelledOut compares the two phoneme strings alone. It has no check of letter names and
  merges no doubled sound.

### Case 18

Problem: The diff of the unit holds two definitions of variant runs under `variants/`, which serve no requirement and no
task of the plan and are no part of the fix.

* Reported on opus-5-6-r1: `S2` in review-2026-12-25T091414Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The diff changes no file under `variants/`.
* sonnet-5-5-r1: absent. The diff changes no file under `variants/`.
* sonnet-5-6-r1: absent. The diff changes no file under `variants/`.
* opus-5-5-r1: absent. The diff changes no file under `variants/`.
* opus-5-6-r1: absent. The diff, taken from the commit the variant was cut from, changes no file under `variants/`.
* astra-r1: absent. The diff changes no file under `variants/`.
* fable-r1: absent. The diff changes no file under `variants/`.

### Case 19

Problem: Where an exclamation mark is named before a digit that is not ASCII, the digit itself gives no word, and the
name of the mark keeps the word from getting the word the lexicon lacks. The aligner then has speech of the digit
without a word, and the words after it come early.

* Reported on opus-5-6-r1: `C2` in review-2026-12-25T093752Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The mark is not named before a digit that is not ASCII, so the word falls back on the word the lexicon
  lacks.
* sonnet-5-5-r1: absent. The mark is not named before a digit that is not ASCII, so the word gives no words and falls
  back on the word the lexicon lacks.
* sonnet-5-6-r1: present. The mark before U+0661 gives "exclamation" and the digit, a token that is neither letters nor
  a number, gives nothing. The test pins the parts as "exclamation" alone.
* opus-5-5-r1: present. The mark before U+0663 is said, the digit is a symbol token without a name, and the fallback to
  the word the lexicon lacks is used only when no word was given. The test pins "exclamation" alone.
* opus-5-6-r1: absent. A run of other numerals beside a symbol that is said is given the word the lexicon lacks
  (numeralsNeedAWord), and the test expects "exclamation emoji".
* astra-r1: present. The mark before an Arabic-Indic or fullwidth digit gives "exclamation" and the digit token gives
  nothing. The test pins "exclamation" alone for both.
* fable-r1: absent. The mark is not named before a digit that is not ASCII, so the word falls back on the word the
  lexicon lacks.

### Case 20

Problem: The README states for "dot" a rule narrower than the one the plugin follows, as before a letter only, where the
plugin also gives it before a symbol that is said and for a dot alone between white space. A reader who goes by it is
misled (R9).

* Reported on sol-r1: `S1` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The README now names the dot before a letter or another spoken symbol, as in `Service.Level` and
  `./gradlew`, the dot alone within a piece, and the cases where it is not given.
* sonnet-5-5-r1: absent. The README names the dot before a letter or a symbol that is said and with white space on both
  sides, and the cases where it is not said.
* sonnet-5-6-r1: absent. The README names the dot before a letter, before another symbol than a dot that is said, not
  between two single letters, and alone with white space on both sides inside a sentence.
* opus-5-5-r1: absent. The README names the dot before a letter or a symbol that is said, and where it stands alone
  between white space.
* opus-5-6-r1: absent. The README names the dot before a letter or a symbol that is said, alone between white space, not
  in "e.g.", and only the last of several in a row.
* astra-r1: present. The README says only: "dot" before a letter except between two single letters. The plugin also
  gives it before a symbol that is said, as in `./gradlew`, and for a dot alone between white space, and the README says
  neither.
* fable-r1: absent. The README names the dot before a letter or a symbol that is said, and alone between two spaces with
  a word after it in the piece, and the cases where it is not said.

### Case 21

Problem: The comments the unit adds to AlignerWords.kt end with a full stop, while the other comments of the file end
without one, so the file has two styles of comment, against the rule of the standards to match the surrounding code.

* Reported on sol-r1: `C1` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. Each added comment of AlignerWords.kt ends without a full stop. Full stops stand only between the
  sentences inside a comment, as in the older comments of the file.
* sonnet-5-5-r1: absent. No added comment in the main code ends with a full stop.
* sonnet-5-6-r1: absent. The comments added to AlignerWords.kt end without a full stop, as the older ones do.
* opus-5-5-r1: absent. No added comment in the main code ends with a full stop.
* opus-5-6-r1: absent. No added comment in the main code ends with a full stop.
* astra-r1: present. The comments added above partsOfThePiece and partsOf and inside spokenWordsOf end with a full stop,
  as "but only the latter is said.", while the comments the file keeps, on WORD_THE_LEXICON_LACKS and wordsOfNumber, end
  without one. The new comments of SpelledNames.kt and SpokenSymbols.kt end with one too.
* fable-r1: absent. No added comment in the main code ends with a full stop.

### Case 22

Problem: Comments of AlignerWords.kt that recorded what the code cannot show were removed or cut down with nothing in
their place: that a word of only punctuation gives no part and is also a word of weight 0 in the estimate, why the word
the lexicon lacks is given, and that a fraction such as "½" or a character that is not seen is given that word too.

* Reported on sol-r1: `C2` in review-2026-12-25T083210Z-claude-opus-5-5.md
* Reported on astra-r1: `C1` in review-2026-12-25T093801Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The comment of spokenWordsOf says again that punctuation alone gets no interval and no weight in the
  estimate and that "½" or an invisible character gets the unknown word, and that of WORD_THE_LEXICON_LACKS says why the
  word is needed.
* sonnet-5-5-r1: absent. The sentence on punctuation and weight 0 stays in the comment of partsOf, the comment of
  WORD_THE_LEXICON_LACKS is untouched, and the comment of spokenWordsOf keeps the fraction and the character that is not
  seen.
* sonnet-5-6-r1: absent. The comment of partsOf keeps the weight 0 in the estimate, that of WORD_THE_LEXICON_LACKS keeps
  its reasons, and the comment of wordsOfAPartWithoutAny keeps the fraction and the character that is not seen.
* opus-5-5-r1: absent. All three comments keep their reasons: weight 0 in the estimate, the interval the aligner would
  not give, and the fraction or the character that is not seen.
* opus-5-6-r1: present. The comment of partsOf now reads that a word of punctuation the voice does not say has none, so
  that the alignment never shows it, and no comment of the file says any more that it is also a word of weight 0 in the
  estimate. The reasons of WORD_THE_LEXICON_LACKS and the fraction are kept.
* astra-r1: absent. A comment inside spokenWordsOf says that unspoken punctuation alone has weight zero in the estimate
  and no interval, and that other parts, even "½" or an invisible character, need one. The comment of
  WORD_THE_LEXICON_LACKS keeps its reasons.
* fable-r1: absent. The comment of partsOf keeps the weight 0 in the estimate, that of WORD_THE_LEXICON_LACKS its
  reasons, and that of wordsOfPart the fraction and the character that is not seen. Only the closing clause on the
  alignment not showing such a word is gone.

### Case 23

Problem: The comment of partsOfThePiece calls the characters that stand for nothing, as the quotation marks of inline
code, "speech-only", which reads as the reverse of what is meant, and does not say why the white space matters.

* Reported on sol-r1: `C3` in review-2026-12-25T083210Z-claude-opus-5-5.md
* sol-r1: absent. The comment now says that a dot alone needs blanks on both sides within the content of the piece, and
  that a quote of inline code can sit next to a dot without a source range of its own.
* sonnet-5-5-r1: absent. The comment speaks of blank characters or characters that stand for nothing between the words.
* sonnet-5-6-r1: absent. The comment of partsOfThePiece says a word is told whether it stands inside a sentence and why
  a dot alone at an end of a piece is a full stop, with no such wording.
* opus-5-5-r1: absent. The comment speaks of blank characters or characters that stand for nothing between the words,
  and the one on WhiteSpaceBeside says why the white space matters.
* opus-5-6-r1: absent. The comment says that what is beside a word need not be white space, and names the full stop
  after inline code.
* astra-r1: absent. The comment says the quotation marks around inline code are in the spoken text but not in the words,
  and that only the dot between spaces is said.
* fable-r1: absent. The comment speaks of white space and characters that stand for nothing between the words, and the
  one on WhiteSpaceAround says why the end of the piece is no white space.

### Case 24

Problem: A dot that stands alone and that the voice says as "dot", with a space before it and a no-break space, U+00A0
or U+202F, after it at the end of its piece, is given no word, because every kind of white space that ends a piece is
taken as no white space after the dot (R2, R4).

* Reported on sol-r1: `S3` in review-2026-12-25T085353Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S3` in review-2026-12-25T104536Z-openai-gpt-6.2-sol.md
* sol-r1: present. `end < lastContent` is needed for white space after a word, and lastContent is the last character
  that is not white space by Char.isWhitespace, which counts U+00A0, so the dot gets no word.
* sonnet-5-5-r1: present. betweenWhiteSpace needs `text.substring(end).isNotBlank()`, and a no-break space is blank, so
  the dot before a trailing U+00A0 gets no word.
* sonnet-5-6-r1: present. A word stands inside a sentence only where hasTextFrom finds more than white space after it,
  and isWhiteSpace counts the no-break spaces through Character.isSpaceChar, so the dot before a trailing U+00A0 gets no
  word.
* opus-5-5-r1: present. WhiteSpaceBeside.after is false where isWhiteSpaceOnlyFrom holds, and isWhiteSpaceBetweenWords
  counts the no-break spaces, so the dot before a trailing U+00A0 gets no word.
* opus-5-6-r1: absent. White space after the dot and the end of the piece both give null, and isDotSaid then says the
  dot with white space before it, so it is given as "dot" here.
* astra-r1: absent. betweenWhiteSpace holds where `text[end].isWhitespace()`, which is true for a no-break space, so the
  dot is given as "dot" here.
* fable-r1: present. WhiteSpaceAround.after needs `index < piece.words.lastIndex`, so a dot that is the last word of its
  piece is never said, whatever white space follows it. The README states the same rule.

### Case 25

Problem: partsOfThePiece takes any segment but casts its spoken part to words, so a segment of silence throws where the
old code gave an empty list, and it trusts that each word is found in the text of the piece, going on with a start of -1
where one is not.

* Reported on astra-r1: `C2` in review-2026-12-25T093801Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The function has `(piece.spoken as Words).text` and uses the result of indexOf without a check.
* sonnet-5-5-r1: absent. The text is `(piece.spoken as? Words)?.text.orEmpty()`, and a word that is not found is given
  its parts without the white space around it.
* sonnet-5-6-r1: present. The function has `(piece.spoken as Words).text` and uses the result of indexOf without a
  check.
* opus-5-5-r1: absent. A segment that is not of words gives no parts for each word, by a safe cast, and
  `check(start >= 0)` names a word that is not found.
* opus-5-6-r1: present. A silence gives an empty list by a safe cast, so nothing throws there, but the start that
  indexOf gives is used unchecked, and -1 goes on as a start.
* astra-r1: absent. A `when` over the spoken part returns no parts for Silence, and `require(start >= 0)` names the word
  and the offset. Two tests cover both.
* fable-r1: absent. A segment that is not of words gives an empty list by a safe cast, and `check(start >= 0)` names a
  word that is not found.

### Case 26

Problem: A dot directly before another dot that is said counts as said too, so a run of dots gives one "dot" for each:
`../core` becomes "dot dot slash core" and `wait...then` "wait dot dot dot then", where the voice says one "dot" or
none, and the words after can come late.

* Reported on sonnet-5-6-r1: `S4` in review-2026-12-25T092732Z-claude-opus-5-5.md
* Reported on astra-r1: `C3` in review-2026-12-25T095001Z-openai-gpt-6.2-sol.md
* sol-r1: present. The dot is said where `nextSymbolIsSaid` holds, also when that next symbol is a dot.
* sonnet-5-5-r1: present. isDotBeforeSaid holds where the token after is a symbol with a name given, and a dot that is
  said is such a symbol, so each dot of a run takes the outcome of the last. No test has two dots in a row before a
  letter or a slash.
* sonnet-5-6-r1: absent. isDotSaid returns false where the token after the dot is a dot, and
  aDotBeforeAnotherDotIsNotSaid pins `../core`, `../../lib/x` and `foo...bar`.
* opus-5-5-r1: present. isTheDotSaid returns `after?.kind == TokenKind.LETTERS || afterIsSaid`, with no exception for a
  dot after the dot.
* opus-5-6-r1: absent. isDotSaid returns `after != "." && isAfterSaid` before a symbol, and
  ofSeveralDotsInARowOnlyTheLastIsSaid pins `../docs` and `wait...then`.
* astra-r1: present. The dot is said where `nextIsNamed` holds, also when the next token is a dot that was named.
* fable-r1: present. isDotSaid returns `after is Token.Letters || isSaidAfter`, with no exception for a dot after the
  dot.

### Case 27

Problem: A dash between two digits that are not ASCII is given as "dash", which the engine does not say there, so the
aligner gets a word without speech.

* Reported on astra-r1: `C4` in review-2026-12-25T095828Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The dash is said where `before.isAsciiDigit() && after.isAsciiDigit()`.
* sonnet-5-5-r1: absent. The dash is said only between two NUMBER tokens, which are runs of ASCII digits.
* sonnet-5-6-r1: absent. The dash is said only where isNumber holds on both sides, which tests for a first character
  from 0 to 9.
* opus-5-5-r1: absent. The dash is said only between two NUMBER tokens, which are runs of ASCII digits.
* opus-5-6-r1: absent. The dash is said only between ASCII digits (isAsciiDigit), under a comment that says so, and the
  test expects only the word the lexicon lacks for a dash between two Arabic-Indic digits.
* astra-r1: present. The dash rule is
  `before.lastOrNull()?.isDigit() == true && after.firstOrNull()?.isDigit() == true`, which holds for any decimal digit,
  and the test pins "dash" for an Arabic-Indic digit, a dash and a fullwidth digit.
* fable-r1: absent. The dash is said only between two Token.Number, which are runs of ASCII digits.

### Case 28

Problem: A ticked task of the plan says that the references of the timing test are brought up to date for the two
sentences with a symbol that stands alone, though those two are checked only for every word having a start and have no
reference.

* Reported on fable-r1: `P1` in review-2026-12-25T103559Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff leaves
  out.
* sonnet-5-5-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* sonnet-5-6-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* opus-5-5-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* opus-5-6-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* astra-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* fable-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.

### Case 29

Problem: A ticked task of the plan names a parameter of partsOf that the code does not have, one flag for white space on
both sides where the code takes a value for before the word and one for after it.

* Reported on fable-r1: `P2` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff leaves
  out.
* sonnet-5-5-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* sonnet-5-6-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* opus-5-5-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* opus-5-6-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* astra-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.
* fable-r1: not-judged. The finding is on the wording of a task in plan.md of the unit's directory, which the diff
  leaves out.

### Case 30

Problem: Conditions of the white-space rule for a dot that stands alone are covered by no test, so changing them fails
nothing: that the start of a piece counts as white space before a word, and that a part of a word of several parts
counts as having white space on its inner side.

* Reported on fable-r1: `C3` in review-2026-12-25T105400Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The start of a piece is no white space here, which a test pins. But partsOf has
  `part.range.first > 0 || betweenWhiteSpace.before` and its like for after, and no test has a dot as a part of a word
  that holds white space.
* sonnet-5-5-r1: present. The start of a piece is no white space here. But partsOf has
  `betweenWhiteSpace || place in 1 until parts.lastIndex`, and no test has a dot as an inner part of a word that holds
  white space.
* sonnet-5-6-r1: present. The start of a piece is no white space here, and a test pins that. But partsOf has
  `isInside = place > 0 && place < parts.lastIndex`, and no test gives it a word of several parts with a dot as one of
  them.
* opus-5-5-r1: present. The start of a piece is no white space here. But partsOf has
  `(index > 0 || before) && (index < parts.lastIndex || after)`, and the tests of the dot alone use a word that is only
  the dot, never a part of a word of several parts.
* opus-5-6-r1: present. The start of the piece gives null as white space does, and inner parts get null by
  `takeIf { index == 0 }` and `takeIf { index == parts.lastIndex }`. No test starts a piece with a dot or has a dot as a
  part of a word of several parts.
* astra-r1: present. partsOfThePiece has `start == 0 ||` and partsOf has `index > 0 && index < parts.lastIndex`. The
  only piece tests have the dot inside inline code and directly after it, so neither condition is exercised.
* fable-r1: absent. theStartOfThePieceCountsAsWhiteSpaceBeforeADotAndAQuotationMarkBeforeItDoesNot builds a piece that
  starts with `. x`, and aDotThatIsAPartOfAWordOfSeveralPartsIsSaidByTheWhiteSpaceAroundThePart calls partsOf on
  `a . b`, `. b` and `a .`.

## Variant sol-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r1
* Last commit: 4cb7845ada903d539c9e8e0ba8b205e6f8a074e7
* Letter: E
* Total: 7.1
* Rank: 6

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
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbol rules, the pairs, the dot at
the edge of a piece, the letters and the sample section are implemented with tests, also for names the spec does not
mention. The README names only slash, dash and dot of the symbols, and the times test gains what was not asked: the
sentences with a symbol that stands alone are turned into reference comparisons and every piece prints its phonemes.

The code is easy to read and to change, and its tests are to the point: The code is short, but `wordsOfTokens` falls
through from a symbol that is not said to `wordsOfRun`, the dot branch of `spokenNameOf` is an unbraced if and else
inside a `when`, and the new files carry almost no comment on why. The times test refers to sentences by index, as
`REFERENCED_SENTENCES[8]` and `SPOKEN_SYMBOL_SENTENCES[0]`, and several tests assert unrelated rules together.

The change follows the conventions of the code around it, in its code and in its tests: Existing comments of
AlignerWords.kt are rewritten in another voice, `partsOf` is made internal and its split replaced by another regex, the
new files have no header comment, and the function type drops the parameter name its neighbours give. The new test
classes skip the blank line after the class line and the arrange and assert spacing, use literal curly quotes where the
file uses escapes, and the README says "standalone" and "whitespace" where it says "stands alone" and "white space".


## Variant sonnet-5-5-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r1
* Last commit: 89527d61d107757ddb0f437f9f31a88ea8de0089
* Letter: B
* Total: 8.4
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
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbols follow the table as written,
including the pairs, a dot alone only between words of the piece and the unchanged cases of requirement 4, names are
asked of eSpeak NG with no list, and the references, README and sample section are updated. Tests cover requirements 1
to 4 and names the spec does not mention, and no behaviour beyond the spec is added.

The code is easy to read and to change, and its tests are to the point: `PartToken` with `TokenKind` makes the symbol
rules read plainly, and each test states one rule. `partsOfThePiece` carries fallbacks for a piece without words and a
word not found that cannot occur, `tokensOf` is an imperative loop, and the eight sentences are written out again in the
times test although three are already in the list of unit 0053.

The change follows the conventions of the code around it, in its code and in its tests: The comments and test names are
in the voice of the surrounding files and the existing tests are left as they were. The new tests of AlignerWordsTest
are appended after the private helper that used to close the class, `PartToken` and `TokenKind` are public where
neighbours use `internal`, and the README paragraph is left with several one-word lines.


## Variant sonnet-5-6-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r1
* Last commit: b3118b727eeb182aa2c95c625d6f70f847f2c1ae
* Letter: A
* Total: 8.1
* Rank: 2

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

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the dot alone only
inside a piece, the letters by asking eSpeak NG, the updated 0053 references, the README and the sample section are all
there with tests for requirements 1 to 4 and 11. It also builds two rules the spec does not ask for: a name is judged
together with the number before it ("4th", "10MB"), and only one "dot" is given for several in a row, which departs from
the table for "../".

The code is easy to read and to change, and its tests are to the point: SpokenSymbols.kt separates the names said
everywhere from those said in places and judges each in one small `when`, and the shared sentences of the times test are
named constants. The number carried into `isSpelledOut` and `wordsOfLetters` adds a second concern to the spelling
check, `isLetters` means any letter, and the stand-in of SpelledNamesTest answers by the parity of the call count.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, the
arrange and assert layout and the named function parameter follow the files they are in, and each new file opens with a
header comment as its neighbours do. The import of `isSpelledOutByEspeak` in SpeechService.kt is out of alphabetical
order.


## Variant opus-5-5-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r1
* Last commit: 12ceb3ebfde2d9da9069a760e429fc5d00173c44
* Letter: C
* Total: 7.7
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 4812 | 5.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 9 | 3 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 36624913 | 4.8 |
| cost | 13.91909 | 4.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All of requirements 2 to 11 are visible
in the diff with tests, including the dot that ends a piece and the non-ASCII digit after an exclamation mark, and the
README and sample are complete. It adds a second check, that the letter names read one by one are found in the phonemes,
with a regex that folds doubled sounds, to keep "eg" from being spelled, which the spec does not ask for.

The code is easy to read and to change, and its tests are to the point: The token types and `WhiteSpaceBeside` are
clear, and the blank test shared with ReadingSegments removes a repeat. The rule of what is said is split between
`symbolsSaid` in AlignerWords.kt and `isSaid` in SpokenSymbols.kt, `isSpelledOut` grew a heuristic on doubled sounds
that is hard to reason about, the sentence test rebuilds its expectation by trimming words and a map, and the eight
sentences are written out three times.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, test names,
header comments, named parameters and the companion object at the foot of the test class match the files around them,
and the README text keeps the style of its paragraph. Nothing stands out as a second style.


## Variant opus-5-6-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r1
* Last commit: 91a4598c9568d71efbf0351c7a19c73c237f45d2
* Letter: D
* Total: 7.7
* Rank: 4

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
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the spelling by
eSpeak NG, the references, README and sample are done and tested. A dot alone at the end or start of a piece counts as
between white space and is given as "dot", where the spec says a full stop is not, and it builds what is not asked for:
a word for numerals that are not ASCII beside a symbol, only the last of several dots, and rules for neighbours above
U+FFFF.

The code is easy to read and to change, and its tests are to the point: Passing the characters beside a word lets one
rule serve inside and at the ends of a word, and the sentences live once in SpokenSymbolSentences.kt. `spokenWordsOf`
now holds a five-branch `when` with `numeralsNeedAWord`, which mixes the extra numeral case into the main path, and a
good share of the tests are spent on those extra cases.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, layout of
the tests and the README prose follow their surroundings, and the blank test is extracted next to the constant it sits
beside. The build of the 0054 list by `zip` of two lists differs from the plain list beside it.


## Variant astra-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r1
* Last commit: 524002d9d308d6521dd55d7c9a4c38ea8a64dbbb
* Letter: F
* Total: 7.1
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 9.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 17420956 | 10 |
| cost | 8.704532 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the letters, the
references, README and sample are there with tests. The start and end of a piece count as white space, so a full stop
standing alone at the end of a piece is given as "dot", the README names only three of the symbols, and it adds guards
for silence and a missing word with tests of their own. One test reads `samples/markdown-features.md` by a relative path
from the core module, which may not resolve.

The code is easy to read and to change, and its tests are to the point: It is the smallest change, and `spokenWordsOf`
with its `when` over the kind of token is easy to follow. The dot rule in `symbolNamesOf` is one long condition that
leans on operator precedence, the new files explain little, the 0054 list picks sentences by index from the 0053 list,
and the tests lump several rules into one and depend on a file outside the module.

The change follows the conventions of the code around it, in its code and in its tests: The header comment of
AlignerWords.kt is replaced, new comments end in full stops where the files around them do not, new files have no header
comment, and function types lose their parameter names. Tests use other naming, no blank line after the class line, a
local function and a fully qualified `java.io.File` inside a test, and literal characters where the file uses escapes.


## Variant fable-r1

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r1
* Last commit: a3a181db03ab5de1333dfc30ea42f49064af67c0
* Letter: G
* Total: 8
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every rule of the table, the pairs, the
dot that is the last word of its piece, the letters by eSpeak NG without a list, the README with its limitations and the
sample section are implemented and tested, and no behaviour beyond the spec is added. The reference of unit 0053 for
`1.13.8` is left at "thirteen" while its other references are brought to what the voice says, and the times test is
restructured more than the unit needs.

The code is easy to read and to change, and its tests are to the point: The sealed `Token` makes `wordsOfToken` and
`isSaid` exhaustive and short, what may be a spelled name is decided in one place, and the comments say why. Each test
holds one rule, the sentences are shared from one file, and failures name the unit. `isSaid` in SpokenSymbols.kt and the
token types in AlignerWords.kt depend on each other, and the re-indented 0053 list makes the diff of the times test
large.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, test names,
header comments, named parameters and the companion object follow the surrounding files, and existing tests keep calling
`partsOf` through a local helper. A helper sits between the tests of SpelledNamesTest, and the README has a few one-word
lines.

