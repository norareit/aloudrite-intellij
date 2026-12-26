# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-6-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.7 | sonnet-5-6-r3 |
| 2 | 8.5 | opus-5-6-r3, fable-r3 |
| 4 | 8.1 | opus-5-5-r3 |
| 5 | 7.6 | sonnet-5-5-r3 |
| 6 | 7.3 | sol-r3 |
| 7 | 7.2 | astra-r3 |

## Without each criterion

* Without `time`: sonnet-5-6-r3
* Without `review-rounds`: sonnet-5-6-r3
* Without `open-findings`: sonnet-5-6-r3
* Without `checks`: sonnet-5-6-r3
* Without `tokens`: sonnet-5-6-r3
* Without `cost`: fable-r3 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r3, opus-5-6-r3
  (differs from the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3, opus-5-6-r3 (differs
  from the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r3

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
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
| 1 | yes | opus-5-6-r3, sol-r3, opus-5-5-r3, sonnet-5-5-r3, fable-r3, sonnet-5-6-r3, astra-r3 | sol-r3, opus-5-5-r3, astra-r3 |
| 2 | yes | sol-r3, opus-5-5-r3 | sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 3 | yes | opus-5-6-r3, fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 4 | yes | opus-5-6-r3, fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, astra-r3, fable-r3 |
| 5 | yes | sonnet-5-5-r3 | sol-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 6 | yes | fable-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3 |
| 7 | no | fable-r3 | fable-r3 |
| 8 | yes | fable-r3, sonnet-5-6-r3 | sonnet-5-5-r3, opus-5-5-r3 |
| 9 | yes | sonnet-5-5-r3 | opus-5-5-r3, fable-r3 |
| 10 | no | sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3 |
| 11 | no | sol-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 12 | no | opus-5-6-r3, sol-r3, sonnet-5-6-r3 | - |
| 13 | yes | opus-5-6-r3, opus-5-5-r3, sonnet-5-5-r3, fable-r3, sonnet-5-6-r3 | - |
| 14 | no | opus-5-6-r3, opus-5-5-r3, sonnet-5-5-r3 | - |
| 15 | no | sol-r3, fable-r3 | - |
| 16 | no | sonnet-5-5-r3 | - |
| 17 | no | opus-5-6-r3, fable-r3 | - |
| 18 | yes | sol-r3, astra-r3 | - |
| 19 | yes | sol-r3 | astra-r3 |
| 20 | no | sol-r3 | sol-r3 |
| 21 | yes | opus-5-5-r3, sonnet-5-5-r3, fable-r3 | sol-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3 |
| 22 | no | opus-5-5-r3 | fable-r3 |
| 23 | yes | opus-5-5-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 24 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 25 | no | sonnet-5-5-r3 | - |
| 26 | no | sonnet-5-5-r3 | - |
| 27 | no | astra-r3 | - |

### Case 1

Problem: A full stop that is a word of its own at an edge of its piece is given to the aligner as "dot", which the voice
does not say there: where nothing of the piece lies beyond it, or where only the white space that the cut of a sentence
leaves at the end of the piece follows it. The table of the spec asks for white space on both sides and excludes a full
stop.

* Reported on opus-5-6-r3: `S1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S3` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S2` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S2` in review-2026-12-25T164751Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-25T172236Z-openai-gpt-6.2-sol.md
* Reported on astra-r3: `S1` in review-2026-12-25T172848Z-openai-gpt-6.2-sol.md
* sol-r3: present. partsOfThePiece takes text.getOrNull(end)?.isWhitespace() as the white space after the word and does
  not ask whether text follows it. An edge with no character is handled, but a full stop before the white space that
  ends its piece is still given as "dot". The tests cover only a piece that ends at the dot.
* sonnet-5-5-r3: absent. isBlankBefore and isBlankAfter count white space only where the rest of the text on that side
  is not all blank, so the start, the end and trailing white space of a piece are no white space for the dot.
* sonnet-5-6-r3: absent. isSpacedFromMore asks that the text on each side of the word starts with white space and holds
  more than white space, so a dot at the start or the end of a piece, also before trailing white space, is not said.
* opus-5-5-r3: present. partsOfThePiece sets after from isWhiteSpaceBetweenWords(text.codePointAt(from)) alone. A dot
  that ends the text of the piece gets none, but one followed only by trailing white space of the piece is still between
  white space and given as "dot". The test aDotAloneAtTheEndOfItsPieceIsNotSaid has only "Use .".
* opus-5-6-r3: absent. isBetweenWhiteSpace in AlignerWords.kt asks for a white-space character before the word and after
  it, and for a character that is not white space further on in the piece, so neither an edge nor trailing white space
  makes the dot said. aDotAtAnEdgeOfThePieceIsAFullStopAndIsNotGiven covers it.
* astra-r3: present. partsOfThePiece takes betweenWhiteSpace from text.getOrNull(start - 1)?.isWhitespace() and
  text.getOrNull(end)?.isWhitespace() alone. The piece that ends at the dot is handled, but a full stop followed by the
  white space that ends its piece is still given as "dot". No test puts a second sentence after the full stop.
* fable-r3: absent. partsOfThePiece gives betweenWhiteSpace only for index < piece.words.lastIndex and takes an edge of
  the text as not blank, so the last word of a piece is never a said dot, with or without a space after it.
  aDotThatIsTheLastWordOfItsPieceIsNotSaid covers both.

### Case 2

Problem: The text that a name is compared with to tell whether the voice spells it, its capital letters joined by full
stops as "E.G.", can be read by eSpeak NG as an abbreviation and not as letters. A name the voice spells, as "EG" or
"EGP", is then given as one word, and a name the voice reads as that abbreviation, as "eg", is given as letters.

* Reported on sol-r3: `S2` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S2` in review-2026-12-25T172133Z-openai-gpt-6.2-sol.md
* sol-r3: absent. isSpelledOut joins the capitals by two full stops with none at the end, as "E..G", and its comment and
  the test aSpelledNameIsNotComparedWithAnExpandedDottedAbbreviation name the case of "E.G.".
* sonnet-5-5-r3: present. lettersOf in SpelledNames.kt joins each capital with a full stop and nothing between, as
  "E.G.", and isSpelledOut compares the name with that text only.
* sonnet-5-6-r3: present. isSpelledOut builds the letters as each capital followed by a full stop with nothing between,
  as "E.G.", and compares the name with that text only.
* opus-5-5-r3: absent. lettersOf puts the letters apart, each with a full stop and a space, as "E. G.", and the name is
  compared with that text only. Its comment and the tests on "EG", "EGP" and "eg" name the case.
* opus-5-6-r3: present. asLetters in SpelledNames.kt joins each capital with a full stop and nothing between, as "E.G.",
  and spelledLettersOf compares the name with that text only.
* astra-r3: present. isSpelledOut appends a full stop to each capital with nothing between, as "E.G.", and compares the
  name with that text only.
* fable-r3: present. isSpelledOut builds the letters with joinToString("") of each capital and a full stop, as "E.G.",
  and compares the name with that text only.

### Case 3

Problem: The plural of a name that the voice spells, as "PDFs", "URLs", "IDs" or "ids", is given to the aligner as one
word, or with an "s" as a letter that the voice does not say as one. The name is asked about with its "s" and compared
with letters that end in the name of the letter S, so it is not found to be spelled.

* Reported on opus-5-6-r3: `S2` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S2` in review-2026-12-25T175335Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S4` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: present. wordsOfName asks isSpelledOut about the whole piece, and CAPITAL_OF_A_JOINED_NAME keeps the "s" of a
  plural in it. Nothing in SpelledNames.kt tries the name without its "s" or with a plural ending.
* sonnet-5-5-r3: present. wordsOfLetters asks about the run and its pieces as written, with the "s" of a plural, and
  isSpelledOut compares only with all the letters. No plural ending is tried.
* sonnet-5-6-r3: present. wordsOfName asks isSpelledOut about the name with its plural "s", and isSpelledOut compares it
  only with all its letters joined by full stops.
* opus-5-5-r3: present. wordsOfLetters asks about each piece whole, with the "s" of a plural, and isSpelledOut compares
  it only with all its letters apart. No plural ending is tried.
* opus-5-6-r3: absent. spelledLettersOf tries the name without a final "s" in any case, by SINGULAR_OF_A_PLURAL, against
  the phonemes of the letters with each of PLURAL_ENDINGS, and gives the letters without the "s".
* astra-r3: present. wordsOfLetters asks isSpelledOut about the name with its plural "s", and isSpelledOut compares it
  only with all its letters joined by full stops.
* fable-r3: present. wordsOfLetters asks isSpelledOut about the name with its plural "s", and isSpelledOut compares it
  only with all its letters joined by full stops.

### Case 4

Problem: The letters after the digits of an ordinal, as the "nd" of "2nd", are asked about as a name on their own and
given as letters, "two n d", where the plugin gave "two nd" before and the voice says "second". No symbol or name of the
sentence changed, so the words given should have stayed.

* Reported on opus-5-6-r3: `S3` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C3` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: present. wordsOfToken hands each run of letters to wordsOfName on its own, so the suffix after a number is
  asked about without its number, as any name of two letters.
* sonnet-5-5-r3: present. wordsOfToken hands a LETTERS token to wordsOfLetters with nothing of the number before it, so
  the suffix of an ordinal is asked about alone.
* sonnet-5-6-r3: present. wordsOfToken hands a run of letters to wordsOfName with nothing of the number before it, so
  the suffix of an ordinal is asked about alone.
* opus-5-5-r3: present. wordsOfToken hands Token.Letters to wordsOfLetters with nothing of the number before it, so the
  suffix of an ordinal is asked about alone.
* opus-5-6-r3: absent. wordsOfLetters hands the number right before the letters to spelledLettersOf, which asks about
  "2nd" with its number in both texts, so the suffix is not judged alone. Its comment and the tests name "2nd" and
  "10ms".
* astra-r3: present. spokenWordsOf hands a run of letters to wordsOfLetters with nothing of the number before it, so the
  suffix of an ordinal is asked about alone.
* fable-r3: present. wordsOfToken hands a LETTERS token to wordsOfLetters with nothing of the number before it, so "nd",
  "rd" and "th" are asked about alone.

### Case 5

Problem: A joined name is cut at its capitals before the voice is asked, so a name that the voice spells whole, as
"NVMe", is asked about only in its pieces "NV" and "Me" and given as "n v me" in place of "n v m e".

* Reported on sonnet-5-5-r3: `S1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: present. wordsOfToken splits the token at CAPITAL_OF_A_JOINED_NAME and asks about each piece only.
* sonnet-5-5-r3: absent. wordsOfLetters asks about the whole run first where it has more than one piece, and gives its
  letters where the voice spells it, before it falls back to the pieces.
* sonnet-5-6-r3: present. wordsOfToken splits the token at CAPITAL_OF_A_JOINED_NAME and asks wordsOfName about each
  piece only.
* opus-5-5-r3: present. wordsOfLetters splits the run at CAPITAL_OF_A_JOINED_NAME and asks about each piece only, as its
  comment says.
* opus-5-6-r3: present. wordsOfLetters splits the run at CAPITAL_OF_A_JOINED_NAME and asks spelledLettersOf about each
  piece only, never about the whole run.
* astra-r3: present. wordsOfLetters splits the run at CAPITAL_OF_A_JOINED_NAME and asks about each piece only.
* fable-r3: present. wordsOfLetters splits the run at CAPITAL_OF_A_JOINED_NAME and asks about each piece only.

### Case 6

Problem: An exclamation mark is given as "exclamation" only before a letter or an ASCII digit. Before another digit, as
the fullwidth "１", the voice says it and the plugin gives no name for it.

* Reported on fable-r3: `S2` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: present. spokenSymbolAt says '!' only where the next character isLetter() or is in '0'..'9'.
* sonnet-5-5-r3: present. isSaid says '!' only before a LETTERS or NUMBER token, and the number group of TOKEN holds the
  digits 0 to 9 only.
* sonnet-5-6-r3: present. isSaid says "!" only before a token for which isRunOfLetters or isNumber holds, and isNumber
  asks for a first character in '0'..'9'.
* opus-5-5-r3: present. isSaid says '!' only before Token.Letters or Token.Number, and a number token starts with one of
  0 to 9.
* opus-5-6-r3: present. isSaidByName says "!" only before a LETTERS or NUMBER token, and a NUMBER token is of the digits
  0 to 9 only, so a fullwidth digit after it is a symbol.
* astra-r3: present. wordsOfSymbol says '!' only where next?.isLetter() is true or next is in '0'..'9'.
* fable-r3: absent. isSaid says '!' where place.after?.isLetterOrDigit() is true, which holds for any digit, and the
  test asserts "exclamation" for "!\uFF11".

### Case 7

Problem: Where an exclamation mark stands before a digit that is not an ASCII digit, the part is given as "exclamation"
alone and the digit as no word. The speech of the digit then has no word, and the word after it is placed earlier than
with the word the lexicon lacks, which the part was given before.

* Reported on fable-r3: `C2` in review-2026-12-25T182528Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The '!' before such a digit is not named, so the part gives no word and falls back whole to the word
  the lexicon lacks, as before the unit.
* sonnet-5-5-r3: absent. The '!' before such a digit is not named, so the part gives no word and falls back whole to the
  word the lexicon lacks, as before the unit.
* sonnet-5-6-r3: absent. The "!" before such a digit is not named, so the part gives no word and falls back whole to the
  word the lexicon lacks, as before the unit.
* opus-5-5-r3: absent. The '!' before such a digit is not named, so the part gives no word and falls back whole to the
  word the lexicon lacks, as before the unit.
* opus-5-6-r3: absent. The "!" before such a digit is not named, so the part gives no word and falls back whole to the
  word the lexicon lacks, as before the unit.
* astra-r3: absent. The '!' before such a digit is not named, so the part gives no word and falls back whole to the word
  the lexicon lacks, as before the unit.
* fable-r3: present. isSaid names '!' before any digit, the fullwidth digit is a SYMBOL token with no name, and
  wordsOfPart falls back to the word the lexicon lacks only where the part gives no word at all. AlignerWordsTest
  asserts just "exclamation" for "!\uFF11".

### Case 8

Problem: The hand-written reference of the version `1.13.8` in a sentence of unit 0053 in RealAlignerTimesTest is still
"one point thirteen point eight", where the voice says "one point one three point eight". The spec asks that the
references of unit 0053 be brought to the words that the voice says.

* Reported on fable-r3: `S3` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S2` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The diff changes the reference in RealAlignerTimesTest.kt to "one point one three point eight".
* sonnet-5-5-r3: present. The diff of RealAlignerTimesTest.kt does not touch the line "1.13.8" to "one point thirteen
  point eight", which the diffs that change it show in the file before the unit, so the reference stays.
* sonnet-5-6-r3: absent. The diff changes the reference in RealAlignerTimesTest.kt to "one point one three point eight".
* opus-5-5-r3: present. The diff of RealAlignerTimesTest.kt does not touch the line "1.13.8" to "one point thirteen
  point eight", which the diffs that change it show in the file before the unit, so the reference stays.
* opus-5-6-r3: absent. The diff changes the reference in RealAlignerTimesTest.kt to "one point one three point eight".
* astra-r3: absent. The diff changes the reference in RealAlignerTimesTest.kt to "one point one three point eight".
* fable-r3: absent. The diff changes the reference in RealAlignerTimesTest.kt to "one point one three point eight".

### Case 9

Problem: The hand-written reference of sentence 6 in the test of the times gives `C:\Users\stef\AppData` with a "colon"
after the letter of the drive. The plugin replaces a colon before the text of a piece reaches eSpeak NG, so the engine
is handed none and the voice says none, and the reference is not the words the voice says.

* Reported on sonnet-5-5-r3: `S3` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The reference in SpokenSymbolSentences.kt is "c backslash users backslash stef backslash app data",
  with no "colon".
* sonnet-5-5-r3: absent. The reference in RealAlignerTimesTest.kt is "c backslash users backslash stef backslash app
  data", with no "colon".
* sonnet-5-6-r3: absent. The reference in RealAlignerTimesTest.kt is "c backslash users backslash stef backslash app
  data", with no "colon".
* opus-5-5-r3: present. The reference in RealAlignerTimesTest.kt is "c colon backslash users backslash stef backslash
  app data", under a comment that the voice says the colon after the letter of the drive.
* opus-5-6-r3: absent. The reference in RealAlignerTimesTest.kt is "c backslash users backslash stef backslash app
  data", with no "colon".
* astra-r3: absent. The reference in RealAlignerTimesTest.kt is "c backslash users backslash stef backslash app data",
  with no "colon".
* fable-r3: present. The reference in RealAlignerTimesTest.kt is "c colon backslash users backslash stef backslash app
  data", under a comment that the voice says the colon before a backslash, and the README says the same of `C:\Users`.

### Case 10

Problem: The hand-written reference of sentence 6 in the test of the times gives `C:\Users\stef\AppData` without a
"colon" after the letter of the drive, which eSpeak NG says when it is asked about the text directly, so the reference
is reported as not the words the voice says. This is the reverse of the case on a reference that holds the "colon".

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-25T175441Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The reference is "c backslash users backslash stef backslash app data", so it holds what the finding
  reports. Whether the voice says the colon is the question of the reverse case, and the diff does not show it.
* sonnet-5-5-r3: present. The reference is "c backslash users backslash stef backslash app data", so it holds what the
  finding reports. Whether the voice says the colon is the question of the reverse case, and the diff does not show it.
* sonnet-5-6-r3: present. The reference is "c backslash users backslash stef backslash app data", so it holds what the
  finding reports. Whether the voice says the colon is the question of the reverse case, and the diff does not show it.
* opus-5-5-r3: absent. The reference holds the "colon": "c colon backslash users backslash stef backslash app data".
* opus-5-6-r3: present. The reference is "c backslash users backslash stef backslash app data", so it holds what the
  finding reports. Whether the voice says the colon is the question of the reverse case, and the diff does not show it.
* astra-r3: present. The reference is "c backslash users backslash stef backslash app data", so it holds what the
  finding reports. Whether the voice says the colon is the question of the reverse case, and the diff does not show it.
* fable-r3: absent. The reference holds the "colon": "c colon backslash users backslash stef backslash app data".

### Case 11

Problem: The rule for the dot follows the table of the spec where the table does not match the voice. A dot before a dot
or another symbol that is said is itself said, so each dot of a run is named, as in `../gradlew`, `../../docs` and
"Wait...what", where the voice says one dot or none. A dot before a digit, as in `.5` and `v.2`, is given no name where
the voice says "dot".

* Reported on sol-r3: `S4` in review-2026-12-25T173837Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `S3` in review-2026-12-25T173505Z-anthropic-claude-opus-5-5.md
* sol-r3: present. isDotSpoken says a dot where nextSymbolIsSpoken holds or a letter follows, so each dot of a run
  before a said symbol is named and a dot before a digit is not.
* sonnet-5-5-r3: present. isDotSaid says a dot before LETTERS or before a SYMBOL that is said, so each dot of a run is
  named and a dot before a number is not.
* sonnet-5-6-r3: present. isDotSaid returns true where isNextSaid holds and otherwise only before a run of letters, so
  each dot of a run is named and a dot before a number is not.
* opus-5-5-r3: present. isTheDotSaid says a dot before Token.Letters or before a symbol that is said, so each dot of a
  run is named and a dot before a number is not.
* opus-5-6-r3: present. isSaidByName says a dot where isNextSaid holds, with no limit on a dot that follows, and before
  letters only otherwise, so a run of dots is named dot by dot and a dot before a number is not.
* astra-r3: present. wordsOfSymbol says a dot where a letter follows or nextSymbolIsSaid holds, so each dot of a run is
  named and a dot before a digit is not.
* fable-r3: present. isDotSaid says a dot where a letter follows or place.isBeforeASaidSymbol holds, so each dot of a
  run is named and a dot before a digit is not.

### Case 12

Problem: Two definitions of variant runs, `variants/build-opus-sol.json` and `variants/build-sol-opus.json`, are in the
branch under the prefix of the unit. They match no requirement of the spec and are no part of the fix.

* Reported on opus-5-6-r3: `S4` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `S3` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The diff holds no file under variants/.
* sonnet-5-5-r3: absent. The diff holds no file under variants/.
* sonnet-5-6-r3: absent. The diff holds no file under variants/.
* opus-5-5-r3: absent. The diff holds no file under variants/.
* opus-5-6-r3: absent. The diff holds no file under variants/.
* astra-r3: absent. The diff holds no file under variants/.
* fable-r3: absent. The diff holds no file under variants/.

### Case 13

Problem: A ticked task of the verification in plan.md asks for the share by alignment of the new sample section before
and after the fix, which the measurement did not produce, as it left out every piece of that section. The plan and the
record do not say what was measured in its place.

* Reported on opus-5-6-r3: `P1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `P1` in review-2026-12-25T164523Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* sonnet-5-6-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* opus-5-5-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* opus-5-6-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* astra-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves out.
* fable-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves out.

### Case 14

Problem: The approach of plan.md still describes the work as it was before the fixes of a review: that an edge of a
piece counts as white space for a dot, that a joined name is cut at its capitals before it is asked about, that a name
costs two calls of eSpeak NG, or that ReadingSegments is not touched.

* Reported on opus-5-6-r3: `P2` in review-2026-12-25T175335Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r3: `P2` in review-2026-12-25T172133Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `P3` in review-2026-12-25T164751Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* sonnet-5-6-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* opus-5-5-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* opus-5-6-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* astra-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* fable-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.

### Case 15

Problem: plan.md was changed during the work with no entry in record.md that gives the reason: a file of test sentences
added to a task, a type in the approach replaced by another, or a commit point removed in place of ticked.

* Reported on sol-r3: `P1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* Reported on fable-r3: `P2` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* sonnet-5-6-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* opus-5-5-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* opus-5-6-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves
  out.
* astra-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves out.
* fable-r3: not-judged. The finding is on plan.md and record.md of the unit under changes/, which the diff leaves out.

### Case 16

Problem: A ticked task of plan.md says that a test file holds a test, of names that are not asked about, which is in
another test file, so the plan no longer says where the work is.

* Reported on sonnet-5-5-r3: `P4` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* sonnet-5-5-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* sonnet-5-6-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* opus-5-5-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* opus-5-6-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* astra-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.
* fable-r3: not-judged. The finding is on plan.md of the unit under changes/, which the diff leaves out.

### Case 17

Problem: The README names `>=`, `<=` and `!=` together and gives "greater or equal" as how the voice says them, where
the voice says `!=` as "not equals".

* Reported on opus-5-6-r3: `C1` in review-2026-12-25T173538Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C1` in review-2026-12-25T181636Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The README says only that the pairs are given as a word the lexicon lacks, and gives no pronunciation
  for them.
* sonnet-5-5-r3: absent. The README says only that the voice says the pairs in one breath, and gives no pronunciation
  for them.
* sonnet-5-6-r3: absent. The README says only that the voice says the pairs in one breath, and gives no pronunciation
  for them.
* opus-5-5-r3: absent. The README says only that the voice says the pairs in one breath, and gives no pronunciation for
  them.
* opus-5-6-r3: absent. The README gives "greater or equal" for `>=` and "not equals" for `!=`, each by its pair.
* astra-r3: absent. The README says only that the pairs standing alone are given as a word the lexicon lacks, and gives
  no pronunciation for them.
* fable-r3: absent. The README gives `>=` as "greater or equal" and `!=` as "not equals", each by its pair.

### Case 18

Problem: The rewrite of AlignerWords.kt drops parts of its old comments that still hold and that the code cannot show:
that a word of punctuation alone gets no part because it also has weight 0 in the estimate, why a path given whole goes
wrong, the heading that says the file computes on plain values, or why a part with no letter and no digit falls back to
the word the lexicon lacks.

* Reported on sol-r3: `C1` in review-2026-12-25T163313Z-claude-opus-5-5.md
* Reported on astra-r3: `C1` in review-2026-12-25T171126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The heading again says the words are computed from plain values, the comment of partsOf gives the
  short stretch of speech for an unknown word, a comment in spokenWordsOf ties a part without parts to its weight 0 in
  the estimate, and the comment of WORD_THE_LEXICON_LACKS says why the word keeps a place. The examples of the fraction
  and the character that is not seen are gone, the reasons are not.
* sonnet-5-5-r3: absent. The heading stays, and the comments of partsOf, WORD_THE_LEXICON_LACKS and spokenWordsOf keep
  the short stretch of speech, the weight 0 in the estimate and the fallback with the fraction and the character that is
  not seen.
* sonnet-5-6-r3: absent. The heading stays, and the comments of partsOf, WORD_THE_LEXICON_LACKS and spokenWordsOf keep
  the short stretch of speech, the weight 0 in the estimate and the fallback with the fraction and the character that is
  not seen.
* opus-5-5-r3: absent. The heading stays, and the comments of partsOf, WORD_THE_LEXICON_LACKS and spokenWordsOf keep the
  short stretch of speech, the weight 0 in the estimate and the fallback with the fraction and the character that is not
  seen.
* opus-5-6-r3: absent. The heading stays, and the comments of partsOf, WORD_THE_LEXICON_LACKS and spokenWordsOf keep the
  short stretch of speech, the weight 0 in the estimate and the fallback with the fraction and the character that is not
  seen, in words fitted to the new rule.
* astra-r3: absent. The comment of partsOf says that a word of silent punctuation alone has weight zero in the estimate
  and gets no part so that the alignment skips it, and a comment at the fallback in spokenWordsOf says that a symbol, a
  fraction or a lone zero-width space has weight in the estimate and keeps a place.
* fable-r3: absent. The heading stays, and the comments of partsOf, WORD_THE_LEXICON_LACKS and wordsOfPart keep the
  short stretch of speech, the weight 0 in the estimate and the fallback with the fraction and the character that is not
  seen.

### Case 19

Problem: New comments end in a full stop in files whose comments end in none, so that AlignerWords.kt and the files
beside it hold two comment styles, against the rule that a change follows the conventions of the file it touches.

* Reported on sol-r3: `C2` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: absent. No comment the diff adds ends in a full stop.
* sonnet-5-5-r3: absent. No comment the diff adds ends in a full stop.
* sonnet-5-6-r3: absent. No comment the diff adds ends in a full stop. The one line that does is in the middle of a
  comment.
* opus-5-5-r3: absent. No comment the diff adds ends in a full stop. The one line that does is in the middle of a
  comment.
* opus-5-6-r3: absent. No comment the diff adds ends in a full stop. The one line that does is in the middle of a
  comment.
* astra-r3: present. Comments the diff adds end in a full stop: on partsOfThePiece, at the end of the comment of
  partsOf, at the fallback and at the loop of spokenSymbolsOf in AlignerWords.kt, and in isSpelledOut in
  SpelledNames.kt. The comments of AlignerWords.kt that the diff leaves end in none.
* fable-r3: absent. No comment the diff adds ends in a full stop.

### Case 20

Problem: The test fixture RealEngineAndAligner.kt builds the phoneme rows from the tokens file and eSpeak NG as the
engine does, for a print in the test of the times. If the wiring of the engine changes, the print shows rows the engine
no longer uses, and nothing fails.

* Reported on sol-r3: `C3` in review-2026-12-25T163313Z-claude-opus-5-5.md
* sol-r3: present. RealEngineAndAligner.kt gains a phonemeRows property built as
  PhonemeRows(tokenCodePointsOf(...TOKENS_FILE_NAME...), EspeakPhonemes::sentencesOf).
* sonnet-5-5-r3: absent. The diff does not touch RealEngineAndAligner.kt, and no test of it builds PhonemeRows.
* sonnet-5-6-r3: absent. The diff does not touch RealEngineAndAligner.kt, and no test of it builds PhonemeRows.
* opus-5-5-r3: absent. The diff adds only partsOfThePieceOfWords to RealEngineAndAligner.kt, and no test of it builds
  PhonemeRows.
* opus-5-6-r3: absent. The diff does not touch RealEngineAndAligner.kt, and no test of it builds PhonemeRows.
* astra-r3: absent. The diff does not touch RealEngineAndAligner.kt, and no test of it builds PhonemeRows.
* fable-r3: absent. The diff does not touch RealEngineAndAligner.kt, and no test of it builds PhonemeRows.

### Case 21

Problem: What counts as white space between the words of a piece is decided a second time in AlignerWords.kt, apart from
the predicate by which ReadingSegments.kt cuts the words. The dot rule depends on the two being the same, and a change
to one leaves the other behind with nothing to show it.

* Reported on opus-5-5-r3: `C1` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C4` in review-2026-12-25T183705Z-anthropic-claude-opus-5-5.md
* sol-r3: present. partsOfThePiece judges the characters beside a word by Kotlin's Char.isWhitespace, and the diff does
  not touch ReadingSegments.kt, whose own expression cuts the words. It is a call of the standard library and no copied
  expression, but the two places share no function.
* sonnet-5-5-r3: absent. The diff moves the predicate into isBlankCharacter in ReadingSegments.kt, and wordsOf,
  isBlankBefore and isBlankAfter all call it.
* sonnet-5-6-r3: present. AlignerWords.kt holds a private isWhiteSpace with Character.isWhitespace(character) || Character.isSpaceChar(character), the expression of ReadingSegments.kt, under a comment that it is white space as the words of a piece are cut at it. The diff does not touch ReadingSegments.kt.
* opus-5-5-r3: absent. The diff moves the predicate into isWhiteSpaceBetweenWords in ReadingSegments.kt, and wordsOf and
  partsOfThePiece both call it.
* opus-5-6-r3: present. isBetweenWhiteSpace judges the characters beside a word by Kotlin's Char.isWhitespace, and the
  diff does not touch ReadingSegments.kt, whose own expression cuts the words. It is a call of the standard library and
  no copied expression, but the two places share no function.
* astra-r3: present. partsOfThePiece judges the characters beside a word by Kotlin's Char.isWhitespace, and the diff
  does not touch ReadingSegments.kt, whose own expression cuts the words. It is a call of the standard library and no
  copied expression, but the two places share no function.
* fable-r3: absent. The diff moves the predicate into isWhiteSpaceBetweenWords in ReadingSegments.kt, and wordsOf and
  isBlank of AlignerWords.kt both call it.

### Case 22

Problem: The comment of partsOf still says that a word of punctuation only has no parts, so that the alignment never
shows it. A symbol alone that the voice says, as a slash or a percent sign, now gets the name of the symbol as a part
and can get a start, though its weight in the estimate is 0.

* Reported on opus-5-5-r3: `C2` in review-2026-12-25T170944Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The comment in spokenWordsOf says it of unspoken punctuation.
* sonnet-5-5-r3: absent. The comment says it of a word of punctuation only that is not said.
* sonnet-5-6-r3: absent. The comment says it of a word of punctuation that is not said.
* opus-5-5-r3: absent. The comment says it of punctuation that the voice does not say, and adds that one it says, as a
  slash alone, has the name of its symbol though its weight in the estimate is 0.
* opus-5-6-r3: absent. The comment says it of a word of punctuation that is not said.
* astra-r3: absent. The comment says it of a word of silent punctuation alone.
* fable-r3: present. The comment of partsOf keeps the sentence as it was: a word of punctuation only has none, which is
  also a word of weight 0 in the estimate, so that the alignment never shows it. wordsOfPart gives a slash alone the
  part "slash".

### Case 23

Problem: partsOfThePiece takes a ReadingSegment, a wider type than it needs, and gets the text of the piece by a cast of
its spoken part to Words at runtime, as a cast that throws for a silence or as a safe cast with a branch for a piece
that never occurs. The standards ask for no wider type than the caller needs and for no check at runtime that the
compiler can make: the function could take the text and the words.

* Reported on opus-5-5-r3: `C3` in review-2026-12-25T173505Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-25T171004Z-anthropic-claude-opus-5-5.md
* sol-r3: present. partsOfThePiece(piece: ReadingSegment, ...) reads (piece.spoken as? Words)?.text and returns an empty
  list for a piece that is not of words, so the type is still checked at runtime.
* sonnet-5-5-r3: present. partsOfThePiece(piece: ReadingSegment, ...) reads (piece.spoken as? Words)?.text and, for a
  piece that is not of words, gives the parts of its words with no white space around. A test builds a silence with a
  word to pin that branch.
* sonnet-5-6-r3: present. partsOfThePiece(piece: ReadingSegment, ...) reads (piece.spoken as Words).text.
* opus-5-5-r3: absent. partsOfThePiece takes text: String and words: List<HeardWord>, and alignThePiece is handed the
  Words that makeTheAudioOf matched. The one cast left is in a helper of the tests.
* opus-5-6-r3: present. partsOfThePiece(piece: ReadingSegment, ...) reads (piece.spoken as Words).text.
* astra-r3: present. partsOfThePiece(piece: ReadingSegment, ...) reads (piece.spoken as Words).text.
* fable-r3: present. partsOfThePiece(piece: ReadingSegment, ...) reads (piece.spoken as Words).text.

### Case 24

Problem: Sentence 1 of the spec is reproduced with a full stop at its end, where the spec ends it with a comma.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-25T164007Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The sample file and SpokenSymbolSentences.kt end the sentence in "16 projects,".
* sonnet-5-5-r3: present. The sample file and RealAlignerTimesTest.kt now end the sentence in the comma, but the test of
  the sentences of the spec in AlignerWordsTest.kt still writes it as "... in 16 projects.".
* sonnet-5-6-r3: absent. The sample file, RealAlignerTimesTest.kt and AlignerWordsTest.kt all end the sentence in "16
  projects,".
* opus-5-5-r3: absent. The sample file, RealAlignerTimesTest.kt and AlignerWordsTest.kt all end the sentence in "16
  projects,".
* opus-5-6-r3: absent. The sample file, RealAlignerTimesTest.kt and AlignerWordsTest.kt all end the sentence in "16
  projects,".
* astra-r3: absent. The sample file ends the sentence in "16 projects,", and the test of the times takes it from the
  sentence of unit 0053, which ends in the comma too.
* fable-r3: absent. The sample file and SpokenSymbolSentences.kt end the sentence in "16 projects,".

### Case 25

Problem: The comment of the class that tells the white space around a word still says that the start and the end of a
piece count as white space, which the code no longer does, so it contradicts the comments of the functions beside it.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. WhiteSpaceAround has no comment, and no comment of AlignerWords.kt counts an edge of a piece as white
  space.
* sonnet-5-5-r3: absent. The comment of BetweenWhiteSpace says that the start and the end of the piece are not white
  space, and points to partsOfThePiece.
* sonnet-5-6-r3: absent. The comment of WhiteSpaceAround says that white space at an edge of a piece does not count.
* opus-5-5-r3: absent. The comment of WhiteSpaceAround says that the start and the end of the piece are not white space.
* opus-5-6-r3: absent. It has no such class, and the comments of partsOfThePiece and isBetweenWhiteSpace say that a dot
  at an edge, or with only white space after it, is not said, as the code has it.
* astra-r3: absent. It has no such class, and no comment of AlignerWords.kt counts an edge of a piece as white space.
* fable-r3: absent. It has no such class, and the comments of partsOfThePiece and isBlank say that the last word of a
  piece is not between white space and that an edge of the text is not blank.

### Case 26

Problem: A line of the header comment of RealAlignerTimesTest.kt is far longer than the lines around it, 194 characters
where the comments of the file are wrapped at about 120, as text was added in its middle and the comment was not wrapped
again.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-25T170236Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. No comment line the diff adds is longer than 140 characters.
* sonnet-5-5-r3: absent. No comment line the diff adds is longer than 140 characters, in RealAlignerTimesTest.kt or
  elsewhere.
* sonnet-5-6-r3: absent. No comment line the diff adds is longer than 140 characters.
* opus-5-5-r3: absent. No comment line the diff adds is longer than 140 characters.
* opus-5-6-r3: absent. No comment line the diff adds is longer than 140 characters.
* astra-r3: absent. No comment line the diff adds is longer than 140 characters.
* fable-r3: absent. No comment line the diff adds is longer than 140 characters.

### Case 27

Problem: The comment that says why the symbols are judged from the last token to the first stands on the function that
judges one symbol, and not on the loop that goes backwards, which is in another file and has no comment.

* Reported on astra-r3: `C2` in review-2026-12-25T171126Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The comment stands in namesOfSymbols in AlignerWords.kt, directly above the reversed loop.
* sonnet-5-5-r3: absent. The comment stands on saidSymbolsOf in SpokenSymbols.kt, which holds the reversed loop.
* sonnet-5-6-r3: absent. The comment stands on spokenSymbolsOf in SpokenSymbols.kt, which holds the reversed loop.
* opus-5-5-r3: absent. The comment stands on symbolsSaidOf in AlignerWords.kt, which holds the reversed loop.
* opus-5-6-r3: absent. The comment stands on saidSymbolsOf in AlignerWords.kt, which holds the reversed loop.
* astra-r3: absent. The comment now stands directly above the reversed loop in spokenSymbolsOf in AlignerWords.kt, and
  wordsOfSymbol carries none.
* fable-r3: absent. The comment stands on saidSymbolsOf in AlignerWords.kt, which holds the reversed loop.

## Variant sol-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r3
* Last commit: 19dc2ad0f82f3615baa8aa1c8334884558be1304
* Letter: B
* Total: 7.3
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2802 | 8.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 30750869 | 5.9 |
| cost | 7.050198 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the spelling by
phonemes, the sample and the tests of all eight sentences are there, but the README names only slash, dot and dash, and
a dot alone before the trailing space of a cut piece is still given as "dot". It adds a phoneme printout and a
PhonemeRows member to the shared test helper and reworks the symbol-alone test, none of which was asked.

The code is easy to read and to change, and its tests are to the point: The production code is short and clear, but the
tests lean on a magic `index == 6` override for sentence 7, `trimEnd('.', ',', ')')` key hacks and unit 0053 sentences
picked from SYMBOL_REFERENCES by index. namesOfSymbols mutates a var inside a map over reversed indices.

The change follows the conventions of the code around it, in its code and in its tests: The existing explanatory
comments of AlignerWords.kt are replaced by shorter ones in another voice, the new files carry almost no comments,
lambda parameters lose their names and symbols are written as literal characters where the code uses \u escapes. Test
names and the stand-in property without a comment also differ from their neighbours.


## Variant sonnet-5-5-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r3
* Last commit: 37ca71d28c1fe6895791ae5b257b9abdf91f2cae
* Letter: D
* Total: 7.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3682 | 6.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 5 | 5 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 25814255 | 7 |
| cost | 6.860917 | 9.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are covered, with a
README that also states the limits and a dot at the edge of a piece handled. It builds beyond the spec: a joined name
such as "NVMe" is asked about whole before its pieces, a piece that is not of words gets a fallback path, and partsOf
gets a default argument only tests use.

The code is easy to read and to change, and its tests are to the point: The structure is sound, but defensive paths
(`takeIf { it >= 0 } ?: searchFrom`, the Silence fallback) and the default parameter that forces
`partsOf(it, { false })` blur it. The tests hold a pass-through `spelled` wrapper, an expected start computed from the
parts under test and reference keys with trailing punctuation.

The change follows the conventions of the code around it, in its code and in its tests: Comments and test names follow
the house style and the blank-character test is shared with ReadingSegments. Lambdas passed inside parentheses,
semicolons in lambdas and a default parameter are not how the surrounding code is written.


## Variant sonnet-5-6-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r3
* Last commit: 1d18c7ad9b705bec91a84a056e04a5f2342afbb6
* Letter: F
* Total: 8.7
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the dot at either
edge of a piece, spelling by phonemes with no list, the README, the sample section and both kinds of tests for all eight
sentences are there, and the 0053 references are updated. Nothing beyond the spec is built.

The code is easy to read and to change, and its tests are to the point: Short and clear, with comments that say why and
tests that take one rule each. Tokens are bare strings whose kind is found again by isNumber and isRunOfLetters, and the
white space test of ReadingSegments is written a second time in AlignerWords.kt.

The change follows the conventions of the code around it, in its code and in its tests: Comment style, names, test names
and \u escapes match the code around them. The import in SpeechService.kt is out of order, an existing comment's
character is turned into an escape, and some loops are written on one line unlike their neighbours.


## Variant opus-5-5-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r3
* Last commit: b7bbcdf39f7211f401556bd0e7dc141bee83a484
* Letter: C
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

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is covered: table,
pairs, spelling by phonemes with no list, README, sample section, tests without the aligner and with it for the eight
sentences at both speeds, and the 0053 references brought to slash, equals and dot. Nothing extra is built, but a dot
alone before the trailing space of a cut piece is still given as "dot".

The code is easy to read and to change, and its tests are to the point: A sealed Token type, isSaid on tokens and a
partsOfThePiece that takes the text and the words, with no cast in production, make each rule easy to find and change.
The tests name one rule each and give the eight sentences word by word.

The change follows the conventions of the code around it, in its code and in its tests: Comments explain why in the
prose style of the file, names, \u escapes, test names and companion constants match, and the white space test is shared
with ReadingSegments instead of copied. Two lambdas with a semicolon on one line are the only slip.


## Variant opus-5-6-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r3
* Last commit: 43db5d8eb7913f6ebcd050f533e5c47cdabb8a98
* Letter: A
* Total: 8.5
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3061 | 7.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 20361442 | 8.9 |
| cost | 9.70491 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the dot at an edge
of a piece, the phoneme comparison without a list, the README, the sample section and tests for all eight sentences at
both speeds are there. It also builds what the spec does not ask for: the endings of plurals such as "PDFs" and asking
about a name with the number before it.

The code is easy to read and to change, and its tests are to the point: Tokens, the symbol table and the spelling
decision are in modules of their own and the tests cover each rule of the table by name. SpelledNames.kt is harder to
change, with plural endings spliced into phoneme strings by word position, and partsOfThePiece casts piece.spoken to
Words.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names, test names, \u
escapes and the companion constants read as the code around them, and the stand-in gets a commented property like its
neighbours. Only a few very long lines stand out.


## Variant astra-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r3
* Last commit: 6e408cd9295f901edac6b47272351754964e1e2a
* Letter: G
* Total: 7.2
* Rank: 7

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
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 4 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the spelling by
phonemes, the sample section and both kinds of tests are there and nothing extra is built. The README says what is given
only by three examples, and a dot alone before the trailing space of a cut piece is still given as "dot".

The code is easy to read and to change, and its tests are to the point: The code is the shortest, but wordsOfSymbol
takes five positional arguments with two booleans, `partsOf(word, true) { false }` hides what true means, and the new
files explain little. Tests encode expectations with "/" and "-", reach into the companion of RealAlignerTimesTest and
reuse its sentences by index.

The change follows the conventions of the code around it, in its code and in its tests: Existing comments are cut or
rewritten with trailing full stops, new files have no header comments, String extensions, unnamed lambda parameters,
literal symbol characters and raw strings appear where the code uses none. Test classes drop the blank line and the
sentence-style names, and a private companion is opened with a lower-case constant.


## Variant fable-r3

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r3
* Last commit: e706598246f86f99616879cda304dcef4f8017b5
* Letter: E
* Total: 8.5
* Rank: 2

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

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is covered: table with
the pairs, the dot as last word of a piece, spelling by phonemes with no list, both kinds of tests for all eight
sentences, 0053 references updated, and a README that states what is given, the limits and the new sample section.
Extras are slight: a fullwidth digit after an exclamation mark and a wrapper class for failure messages.

The code is easy to read and to change, and its tests are to the point: SymbolPlace hands isSaid only what it needs, the
table and the spelling decision sit in files of their own, and comments say why. The tests take one rule each, share the
eight sentences from one file and also assert that the text made for the voice is unchanged.

The change follows the conventions of the code around it, in its code and in its tests: Comments, naming, \u escapes,
named lambda parameters, test names and the commented stand-in property match the code around them, and the white space
test is extracted from ReadingSegments. Nothing in it reads as foreign to the files it touches.

