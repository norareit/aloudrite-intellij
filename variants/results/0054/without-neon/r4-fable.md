# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-6-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 9 | sonnet-5-6-r4 |
| 2 | 8.5 | opus-5-6-r4 |
| 3 | 8.3 | sonnet-5-5-r4 |
| 4 | 8.2 | opus-5-5-r4 |
| 5 | 7.7 | astra-r4 |
| 6 | 7.4 | fable-r4 |
| 7 | 6.9 | sol-r4 |

## Without each criterion

* Without `time`: sonnet-5-6-r4
* Without `review-rounds`: sonnet-5-6-r4
* Without `open-findings`: sonnet-5-6-r4
* Without `checks`: sonnet-5-6-r4
* Without `tokens`: sonnet-5-6-r4
* Without `cost`: sonnet-5-6-r4
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r4
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r4
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r4

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r4.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r4.json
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
| 1 | yes | opus-5-5-r4, opus-5-6-r4, fable-r4, sol-r4, sonnet-5-6-r4, sonnet-5-5-r4 | sonnet-5-5-r4, astra-r4 |
| 2 | yes | opus-5-5-r4, opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, astra-r4, fable-r4 |
| 3 | yes | opus-5-5-r4, opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 4 | yes | opus-5-5-r4, sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 5 | yes | sonnet-5-5-r4 | sol-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 6 | yes | opus-5-5-r4 | - |
| 7 | no | opus-5-5-r4, opus-5-6-r4, sonnet-5-5-r4 | - |
| 8 | no | opus-5-5-r4, sonnet-5-5-r4 | - |
| 9 | yes | opus-5-5-r4 | opus-5-6-r4 |
| 10 | yes | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, fable-r4 |
| 11 | yes | opus-5-5-r4 | - |
| 12 | no | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 13 | yes | opus-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4 |
| 14 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 15 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 16 | no | opus-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, fable-r4 |
| 17 | no | astra-r4 | sol-r4, opus-5-6-r4, astra-r4 |
| 18 | no | astra-r4 | - |
| 19 | yes | astra-r4, sol-r4 | sol-r4, opus-5-6-r4 |
| 20 | yes | astra-r4, sonnet-5-6-r4 | sol-r4, opus-5-6-r4 |
| 21 | yes | astra-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 22 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 23 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 24 | no | fable-r4, sol-r4 | - |
| 25 | no | fable-r4 | - |
| 26 | yes | fable-r4 | - |
| 27 | no | fable-r4 | - |
| 28 | no | sol-r4 | - |
| 29 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 30 | no | sol-r4 | - |
| 31 | no | sol-r4 | - |
| 32 | no | sol-r4 | - |
| 33 | no | sonnet-5-6-r4 | - |
| 34 | yes | sonnet-5-5-r4 | - |
| 35 | no | sonnet-5-5-r4 | - |
| 36 | no | sonnet-5-5-r4 | - |
| 37 | no | sonnet-5-5-r4 | opus-5-5-r4, fable-r4 |

### Case 1

Problem: A dot that stands alone as a word and ends its piece, or opens it, is given to the aligner as 'dot', although
the voice reads it as a full stop and says nothing: the edge of a piece, or the white space that ends it, is counted as
white space beside the dot.

* Reported on opus-5-5-r4: `S2` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S2` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S2` in review-2026-12-25T205752Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: absent. partsOfWord asks for white space on both sides within the first and the last character of the piece
  that is not white space, and tests cover a spaced full stop before the next sentence and a dot at the start of a
  piece.
* sonnet-5-5-r4: present. isBlankBefore and isBlankAt leave out only the edge of the text itself. The white space that a
  sentence cut leaves at the end of a piece still counts, so a spaced full stop before the next sentence is given 'dot'.
  The tests of the edge hold only `Use .` and `. now`, where no character follows or goes before the dot.
* sonnet-5-6-r4: absent. partsOfThePiece counts white space only between the first and the last character of the text
  that is not blank, and a test covers `The trailing token is .`, `The token is . Then we go.` and `. Blue is here.`.
* opus-5-5-r4: absent. partsOfThePiece counts white space after a word only where a word of the piece follows it, so a
  dot that ends its piece gets no part, and a test covers `Use red . blue here.`.
* opus-5-6-r4: absent. isBetweenWhiteSpace asks for a character of white space on both sides and for text that is not
  blank after the word, and a test covers a spaced dot at the end of a paragraph, of a sentence and of a list item.
* astra-r4: present. partsOfThePiece counts a missing neighbour as white space
  (`getOrNull(...)?.isWhitespace() != false`), and the white space that ends a piece too, so the dot of `It is ready .`
  is given 'dot'. Only the full stop after inline code is tested.
* fable-r4: absent. A word is between white space only with a blank character on both sides and a word of the piece
  after it, and tests cover `The suffix is .` and `. blue is next.`.

### Case 2

Problem: An exclamation mark directly before a digit that is not an ASCII digit, such as an Arabic-Indic digit, is not
given as 'exclamation', although the voice says it: the rule of the exclamation mark knows only the ASCII digits that a
number is cut from.

* Reported on opus-5-5-r4: `S3` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* sol-r4: present. spokenSymbolAt says `!` only where the next character is a letter or in '0'..'9'.
* sonnet-5-5-r4: present. isSaid says `!` only before a Token.Number or letters, and numbers are cut from ASCII digits,
  so any other digit is a Token.Symbol.
* sonnet-5-6-r4: present. isSaidSymbol says `!` only before a run of letters or a token for which isNumber holds, which
  asks for a first character in '0'..'9'.
* opus-5-5-r4: absent. symbolIsSaid also says `!` before a symbol whose character `isDigit()`, and a test covers `!`
  before U+0663.
* opus-5-6-r4: absent. isSaid says `!` before any token whose first character `isDigit()`, and a test covers `!` before
  U+0664.
* astra-r4: present. isSaid says `!` only where the next character is a letter or in '0'..'9'.
* fable-r4: present. isSaid says `!` only before a letter or where `isAsciiDigit(place.after)` holds.

### Case 3

Problem: An exclamation mark directly before a digit above U+FFFF, such as the mathematical double-struck digits, is not
given as 'exclamation': that digit is a word of its own for the plugin, and the rule looks for what follows the mark
only within the mark's own word.

* Reported on opus-5-5-r4: `S3` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `S2` in review-2026-12-25T215532Z-openai-gpt-6.2-sol.md
* sol-r4: present. spokenSymbolAt reads `part.getOrNull(index + 1)`, never the next word of the piece.
* sonnet-5-5-r4: present. isSaid is given the token after the symbol within its part, which is null for a `!` that is a
  word alone.
* sonnet-5-6-r4: present. isSaidSymbol reads the tokens of the part only, so a `!` that is a word alone has no token
  after it.
* opus-5-5-r4: present. The `!` is then a part of its own, and symbolIsSaid sees only the tokens of that part: with no
  token after it the mark is not said.
* opus-5-6-r4: present. isSaid reads `tokens.getOrNull(place + 1)` of the part only, so a `!` whose digit is the next
  word has nothing after it and is not said.
* astra-r4: present. isSaid looks at the next token of the same part only, and knows only ASCII digits besides.
* fable-r4: present. SymbolInItsPart holds the characters beside the symbol within its part only, so a `!` that is a
  word alone has no `after`.

### Case 4

Problem: The check of a spelled name takes a name for spelled where eSpeak NG reads the name and its dotted letters
alike as the words they abbreviate, as `eg` and `E.G.` as 'for example', so the aligner is given the letters 'e', 'g',
which the voice does not say.

* Reported on opus-5-5-r4: `S1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S2` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. isSpelledOut returns `spoken == spelled` for the name and its dotted letters between the same words,
  with no check of the letters themselves.
* sonnet-5-5-r4: present. isSpelledOut still returns true where the name and its dotted letters give the same phonemes,
  which holds for lower-case `eg`. The hyphenated letters are only a second way of being found spelled.
* sonnet-5-6-r4: absent. isSpelledOut asks for the dotted letters alone and looks for their phonemes in those of the
  name, and EspeakSpelledNamesTest expects `eg` and `aka` not to be spelled.
* opus-5-5-r4: absent. isSpelledOut also asks that the phonemes of the name hold those of each letter said alone, within
  a few edits, and EspeakSpelledNamesTest expects `eg` not to be spelled.
* opus-5-6-r4: present. isSpelledOut returns true wherever the phonemes of `the <name> is here` equal those of the
  dotted letters between the same words, with nothing that checks that these are the names of the letters.
* astra-r4: present. isSpelledOut returns true wherever the name and its dotted capitals sound alike between the same
  words, which they do for `eg`.
* fable-r4: present. isSpelledOut compares the name only with its dotted letters between the same words, so two equal
  expansions count as a spelling.

### Case 5

Problem: A name that the voice spells between words in lower case is given as one word where eSpeak NG reads its dotted
letters as an abbreviation: `the EG is here` is spelled as 'E G', `the E.G. is here` is read as 'for example', and the
check compares the name with the dotted letters only.

* Reported on sonnet-5-5-r4: `S1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: present. isSpelledOut compares the name with its dotted letters between the same words only.
* sonnet-5-5-r4: absent. isSpelledOut also tries the letters joined by hyphens, and EspeakSpelledNamesTest expects `EG`
  to be spelled.
* sonnet-5-6-r4: absent. The dotted letters are asked for alone, where eSpeak NG reads them by their names as the
  comment of isSpelledOut says, and are looked for in the phonemes of the name.
* opus-5-5-r4: present. isSpelledOut returns false as soon as the phonemes of the name differ from those of the dotted
  letters in the sentence, before the letters said alone are looked at, so `EG` stays one word.
* opus-5-6-r4: present. isSpelledOut compares the name with `the E.G. is here` only, and has no other form of the
  letters.
* astra-r4: present. isSpelledOut compares the name with its dotted capitals between the same words only.
* fable-r4: present. isSpelledOut compares the name with its dotted letters between the same words only.

### Case 6

Problem: A name that the voice spells is not found to be spelled where the sounds of its letters differ at the places
where they meet, as `SCSS`, whose letters share an 's', and `NK`, whose 'N' becomes another sound before 'K': the check
against the phonemes of the letters said alone allows for no such difference.

* Reported on opus-5-5-r4: `S4` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The name is compared with its dotted letters within the same sentence only, with no comparison with
  letters said alone.
* sonnet-5-5-r4: absent. The name is compared with its dotted letters, and then its hyphenated letters, within the same
  sentence, with no comparison with letters said alone.
* sonnet-5-6-r4: not-judged. isSpelledOut looks for the phonemes of the dotted letters, said alone as one text, within
  those of the name. Whether eSpeak NG joins the letters there as it does in the name only a run shows, and no test of
  the diff covers such a name.
* opus-5-5-r4: absent. isSpelledOut allows one edit for each place where two letters meet (fewestEditsToAPartOf), and
  EspeakSpelledNamesTest expects `SCSS` and `NK` to be spelled.
* opus-5-6-r4: absent. The name is compared with its dotted letters within the same sentence only. No step compares it
  with letters said alone, which could differ where they meet.
* astra-r4: absent. The name is compared with its dotted letters within the same sentence only, with no comparison with
  letters said alone.
* fable-r4: absent. The name is compared with its dotted letters within the same sentence only, with no comparison with
  letters said alone.

### Case 7

Problem: A ticked verification task of the plan says that the alignment shares before and after were reported for the
pieces of the section 'Spoken symbols', while the record says that the measurement left those pieces out and reports
other figures.

* Reported on opus-5-5-r4: `P1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r4: `P1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* sonnet-5-5-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* sonnet-5-6-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* opus-5-5-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* opus-5-6-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* astra-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* fable-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.

### Case 8

Problem: After the corrections of a review the plan still describes what they replaced: the edge of a piece as white
space for a dot, the ASCII digit after an exclamation mark, the comparison with dotted letters only, and the cost of the
check of a name in calls of eSpeak NG.

* Reported on opus-5-5-r4: `P2` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P2` in review-2026-12-25T210256Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P2` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* opus-5-5-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* opus-5-6-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* astra-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* fable-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.

### Case 9

Problem: The function that decides whether a symbol is said takes the whole list of tokens and a place in it and relies
on a condition that only its caller checks, casting the token at that place to a symbol unchecked, where it needs only
the symbol and what stands beside it.

* Reported on opus-5-5-r4: `C1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: absent. spokenSymbolAt takes the part and an index, but needs no condition of its caller: it returns no words
  for a character without a name, and casts nothing.
* sonnet-5-5-r4: absent. isSaid takes the code point and the tokens before and after it, and its caller reaches it
  through a safe cast (`as? Token.Symbol ?: continue`).
* sonnet-5-6-r4: absent. isSaidSymbol takes the tokens and a place, but needs no condition of its caller: a token that
  is no named symbol falls to `in NAMES_OF_THE_SYMBOLS`, and nothing is cast.
* opus-5-5-r4: absent. symbolIsSaid takes the character and a SymbolPlace with the tokens beside it, and no token is
  cast unchecked.
* opus-5-6-r4: present. isSaid(tokens, place, ...) takes the whole list and a place, and its `else -> true` is right
  only because placesOfTheSaidSymbols first checks that the token is in WORDS_OF_THE_SYMBOLS. Tokens are strings, so
  nothing is cast, but the condition is still held by the caller alone.
* astra-r4: absent. isSaid takes the character, the tokens before and after it and two booleans.
* fable-r4: absent. isSaid takes a SymbolInItsPart, which holds the symbol and what stands beside it.

### Case 10

Problem: The code that looks for white space beside a word writes out again the rule by which the segmentation counts a
character as white space, `Character.isWhitespace` or `Character.isSpaceChar`, so that a change to one copy makes the
two disagree.

* Reported on opus-5-5-r4: `C2` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: present. The lookups use `isWhitespace()`, but the new NON_WHITE_SPACE pattern, the complement of
  `\p{javaWhitespace}` and `\p{Z}`, writes the same two classes out again as a rule of its own.
* sonnet-5-5-r4: present. AlignerWords.kt adds
  `isBlank(codePoint) = Character.isWhitespace(codePoint) || Character.isSpaceChar(codePoint)`, commented as what the
  cut of the words of a piece does.
* sonnet-5-6-r4: present. AlignerWords.kt adds
  `isBlank(character) = Character.isWhitespace(character) || Character.isSpaceChar(character)`, commented as what
  ReadingSegments counts as white space.
* opus-5-5-r4: absent. partsOfThePiece uses Kotlin's `Char.isWhitespace()`.
* opus-5-6-r4: absent. isWhiteSpaceAt uses Kotlin's `Char.isWhitespace()`.
* astra-r4: absent. partsOfThePiece uses Kotlin's `Char.isWhitespace()`.
* fable-r4: present. AlignerWords.kt adds
  `isBlank(codePoint) = Character.isWhitespace(codePoint) || Character.isSpaceChar(codePoint)`, with a comment that it
  is as ReadingSegments counts a blank character.

### Case 11

Problem: A commit of corrections after a review holds changes of behavior together with refactorings that change none,
against the rule that a commit changes what the code does or how it is written and not both.

* Reported on opus-5-5-r4: `C3` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The diff shows the change as a whole and no commit.
* sonnet-5-5-r4: not-judged. The diff shows the change as a whole and no commit.
* sonnet-5-6-r4: not-judged. The diff shows the change as a whole and no commit.
* opus-5-5-r4: not-judged. The diff shows the change as a whole and no commit.
* opus-5-6-r4: not-judged. The diff shows the change as a whole and no commit.
* astra-r4: not-judged. The diff shows the change as a whole and no commit.
* fable-r4: not-judged. The diff shows the change as a whole and no commit.

### Case 12

Problem: The plural of a name that the voice spells, such as `APIs` or `URLs`, is given as one word, although the voice
says the letters and then a 'z': the name is asked about with its plural 's', and its phonemes then differ from those of
its letters.

* Reported on opus-5-5-r4: `S5` in review-2026-12-25T220703Z-claude-opus-5-5.md
* sol-r4: present. wordsOfJoinedName asks about the name with its plural 's', which the cut at the capitals keeps on it.
* sonnet-5-5-r4: present. wordsOfLetters asks about the name with its plural 's', and neither the dotted nor the
  hyphenated letters sound like the plural.
* sonnet-5-6-r4: present. wordsOfName asks about the name with its plural 's', and the letters 'A.P.I.S.' said alone are
  not held by the phonemes of the plural.
* opus-5-5-r4: present. wordsOfLetters asks about `URLs` whole, since the cut at the capitals keeps the plural 's', and
  nothing asks about the name without it.
* opus-5-6-r4: present. wordsOfLetters asks about the name with its plural 's', which the cut at the capitals keeps on
  it.
* astra-r4: present. wordsOfLetters asks about the whole run and its pieces, each time with the plural 's' on the name.
* fable-r4: present. wordsOfName asks about the name with its plural 's', which the cut at the capitals keeps on it.

### Case 13

Problem: The test of the times writes the reference of the same sentence twice, once among the sentences of unit 0053
and once among those of this unit: the two sentences with the path and the sentence with the setting, each with its
first compared word and its words, so that a correction of one copy can leave the other.

* Reported on opus-5-6-r4: `C1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* sol-r4: absent. SYMBOL_SENTENCES takes REFERENCED_SENTENCES[0], [8] and [4].
* sonnet-5-5-r4: present. SENTENCES_OF_UNIT_0054 writes the three sentences again, with their words, beside
  SENTENCES_OF_UNIT_0053.
* sonnet-5-6-r4: present. SENTENCES_OF_UNIT_0054 writes the three sentences again, with their words, beside
  SENTENCES_OF_UNIT_0053.
* opus-5-5-r4: present. SENTENCES_WITH_SPOKEN_SYMBOLS writes the three sentences again beside REFERENCED_SENTENCES. Only
  PATH and WORDS_OF_THE_PATH are shared.
* opus-5-6-r4: absent. REFERENCED_SENTENCES takes the three sentences from REFERENCED_SENTENCES_WITH_SPOKEN_SYMBOLS by
  their place.
* astra-r4: absent. SPOKEN_SYMBOLS takes REFERENCED_SENTENCES[0], [8] and [4].
* fable-r4: absent. Both lists hold SENTENCE_WITH_THE_PATH_IN_CODE, SENTENCE_WITH_THE_PATH_IN_PROSE and
  SENTENCE_WITH_THE_SETTING.

### Case 14

Problem: The voice says 'colon' for a colon between two characters that are not white space, as in
`https://example.com`, `1:2`, `foo:bar` and `C:\Users`, and the aligner is given nothing for it, as the table of the
spec has it.

* Reported on opus-5-6-r4: `S3` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r4: `S3` in review-2026-12-25T221928Z-anthropic-claude-opus-5-5.md
* sol-r4: present. SPOKEN_SYMBOLS holds no colon, so a colon inside a word is given nothing.
* sonnet-5-5-r4: present. NAMES_OF_THE_SYMBOLS holds no colon, while the reference of sentence 6 holds 'c colon
  backslash'.
* sonnet-5-6-r4: present. NAMES_OF_THE_SYMBOLS holds no colon, so a colon inside a word is given nothing.
* opus-5-5-r4: present. NAMES_OF_SYMBOLS holds no colon, and the README says that `:` is given no word.
* opus-5-6-r4: present. WORDS_OF_THE_SYMBOLS holds no colon. The reference of sentence 6 holds 'colon', with a comment
  that the plugin does not give it.
* astra-r4: present. SYMBOL_NAMES holds no colon, so a colon inside a word is given nothing.
* fable-r4: present. NAMES_OF_SYMBOLS holds no colon, and the README says that `:` is given as nothing.

### Case 15

Problem: An ellipsis joined to the next word, as in `Wait...what`, is given 'dot' words that the voice does not say,
since a dot before a letter is said and a dot before a dot that is said with it.

* Reported on opus-5-6-r4: `S4` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r4: `S4` in review-2026-12-25T221928Z-anthropic-claude-opus-5-5.md
* sol-r4: present. spokenSymbolAt says a dot before a letter or where `nextSymbolIsSpoken`, so all three dots are given.
* sonnet-5-5-r4: present. isSaidDot says a dot before letters or before a symbol that is said, so all three dots are
  given.
* sonnet-5-6-r4: present. isSaidDot says a dot before a run of letters or where `isNextSaid`, so all three dots are
  given.
* opus-5-5-r4: present. The last dot stands before letters and each dot before it before a symbol that is said, so
  isADotThatIsSaid says all three.
* opus-5-6-r4: present. isSaid says a dot before a letter and wherever the next symbol is said, so all three dots are
  given.
* astra-r4: present. isSaid says a dot where the next character is a letter or `nextIsSaid`, so all three dots are
  given.
* fable-r4: present. isDotSaid says no dot before another dot, but the last one stands before a letter, so `Wait...what`
  still gets one 'dot' that the voice does not say.

### Case 16

Problem: The reference of the sentence of unit 0053 that holds `1.13.8` gives the version as 'one point thirteen point
eight', the words of the plugin, where the voice says 'one point one three point eight', so both alignments get the same
wrong words and the test cannot show whether the word after the version comes early.

* Reported on opus-5-6-r4: `S5` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The diff changes the reference to 'one point one three point eight'.
* sonnet-5-5-r4: present. The line of that reference is not in the diff, so it stays as it was, with 'thirteen'.
* sonnet-5-6-r4: absent. The diff changes the reference to 'one point one three point eight'.
* opus-5-5-r4: present. The line of that reference is not in the diff, so it stays as it was, with 'thirteen'.
* opus-5-6-r4: absent. The diff changes the reference to 'one point one three point eight'.
* astra-r4: absent. The diff changes the reference to 'one point one three point eight'.
* fable-r4: present. The line of that reference is not in the diff, so it stays as it was, with 'thirteen'.

### Case 17

Problem: No test pins that a number that ends in a full stop, as `1.13.8.`, is given no dot at its end, a case that a
plan listed: the dot after a number takes another path than the dot after a word, which `index.` covers.

* Reported on astra-r4: `P1` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: present. The tests of the dot hold `index.` and no number that ends in a full stop. Whether its plan listed
  the case the material does not show.
* sonnet-5-5-r4: absent. AlignerWordsTest asserts that `1.13.8.` gives 'one point thirteen point eight'.
* sonnet-5-6-r4: absent. AlignerWordsTest asserts that `1.13.8.` gives 'one point thirteen point eight'.
* opus-5-5-r4: absent. AlignerWordsTest asserts that `1.13.8.` gives 'one point thirteen point eight'.
* opus-5-6-r4: present. The tests of the dot hold `index.` and `e.g.` and no number that ends in a full stop. Whether
  its plan listed the case the material does not show.
* astra-r4: present. dotsDependOnTheNextSoundAndSingleLetters holds `index.` and no number that ends in a full stop.
* fable-r4: absent. AlignerWordsTest asserts that `1.13.8.` gives 'one point thirteen point eight'.

### Case 18

Problem: A dot that stands alone in the middle of a word that holds white space is given the white space of the whole
word and not its own, so it is dropped where the word touches a character that stands for nothing, such as a quotation
mark.

* Reported on astra-r4: `P2` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: absent. partsOfWord looks at the characters beside each part in the text of the piece, not beside the word.
* sonnet-5-5-r4: absent. partsOf passes `betweenWhiteSpace || isInTheMiddle`, and a test expects 'red dot blue' for
  `red . blue` that is not between white space.
* sonnet-5-6-r4: absent. partsOf gives each part white space before it after the first and after it before the last.
* opus-5-5-r4: absent. partsOf counts white space before every part after the first and after every part before the
  last.
* opus-5-6-r4: absent. partsOf passes `insideTheWord || betweenWhiteSpace` for each part.
* astra-r4: absent. partsOf passes `insideWord || betweenWhiteSpace`, and a test covers a dot inside a word that touches
  quotation marks.
* fable-r4: absent. partsOf passes `betweenWhiteSpace || !isAtAnEndOfTheWord`, and a test expects 'a dot b' for `a . b`
  that is not between white space.

### Case 19

Problem: The rewritten comments of AlignerWords.kt dropped reasons that still hold and that the code cannot show: that a
word of punctuation only is also a word of weight 0 in the estimate, why a path or a number is not given whole, how the
aligner places the word its lexicon lacks, and that a fraction or a character that is not seen is given as that word.

* Reported on astra-r4: `C1` in review-2026-12-25T214420Z-claude-opus-5-5.md
* Reported on sol-r4: `C1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: present. The weight of zero is back at the `ifEmpty`, but the comment on a path or a number given whole went
  with partsOf, the comment of WORD_THE_LEXICON_LACKS no longer says that the aligner places the speech of the name
  there and keeps the words around it, and the comment on a fraction and a character that is not seen is deleted.
* sonnet-5-5-r4: absent. The comments of partsOf, WORD_THE_LEXICON_LACKS and spokenWordsOf keep all four reasons.
* sonnet-5-6-r4: absent. The comments of partsOf, WORD_THE_LEXICON_LACKS and spokenWordsOf keep all four reasons.
* opus-5-5-r4: absent. The comments of partsOf, WORD_THE_LEXICON_LACKS and wordsOfPart keep the weight of 0, the reason
  for several words, how the aligner places the word, and the fraction.
* opus-5-6-r4: present. The comment of partsOf no longer says that a word of punctuation only is a word of weight 0 in
  the estimate, only that the alignment never shows it. The other reasons are kept.
* astra-r4: absent. The header, the weight of 0, the reason for several words, how the aligner places the word and the
  fraction are all in the comments, which fill their lines as the file does.
* fable-r4: absent. The comments of partsOf, WORD_THE_LEXICON_LACKS and wordsOfPart keep all four reasons.

### Case 20

Problem: The function that gives the parts of each word of a piece takes any reading segment and casts its spoken
content to words unchecked, so that a silence fails with a ClassCastException where the signature or a message could
carry the rule. One finding adds that it takes each word to be found in the text of the piece without checking.

* Reported on astra-r4: `C2` in review-2026-12-25T214420Z-claude-opus-5-5.md
* Reported on sonnet-5-6-r4: `C1` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. partsOfThePiece casts `piece.spoken as Words` after only a return for a piece without words, and does
  not check the result of `indexOf`.
* sonnet-5-5-r4: absent. partsOfThePiece uses `as? Words` with `.orEmpty()`, and a word that is not found is given as
  not between white space.
* sonnet-5-6-r4: absent. partsOfThePiece takes the text and the words, so the production code casts nothing. The result
  of `indexOf` is still not checked.
* opus-5-5-r4: absent. partsOfThePiece uses the safe cast `as? Words` and returns no parts for a silence. The result of
  `indexOf` is still not checked.
* opus-5-6-r4: present. partsOfThePiece casts `piece.spoken as Words` after only a return for a piece without words, and
  does not check the result of `indexOf`.
* astra-r4: absent. partsOfThePiece has `require(piece.spoken is Words)` and `require(start >= 0)`, each with a message,
  and tests cover both.
* fable-r4: absent. partsOfThePiece uses `as? Words` with a return of no parts, and `check(start >= 0)` with a message.

### Case 21

Problem: A name is cut at its capitals before it is asked about, so a name of mixed case that the voice spells as a
whole, such as `NVMe`, is asked about as `NV` and `Me` and given as 'n', 'v', 'me'.

* Reported on astra-r4: `S1` in review-2026-12-25T215803Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfJoinedName splits the run at the capitals and asks about each piece only.
* sonnet-5-5-r4: present. wordsOfLetters splits the run at the capitals and asks about each piece only.
* sonnet-5-6-r4: present. wordsOfRun splits the run at the capitals and asks about each piece only.
* opus-5-5-r4: present. wordsOfLetters splits the run at CAPITAL_OF_A_JOINED_NAME and asks about each piece only, as its
  test of `XMLParser` shows.
* opus-5-6-r4: present. wordsOfLetters splits the run at the capitals and asks about each piece only.
* astra-r4: absent. wordsOfLetters asks about the whole run first where the cut gives more than one name, and tests
  cover `NVMe` with a stand-in and with the real eSpeak NG.
* fable-r4: present. wordsOfToken splits the run at the capitals and asks about each piece only.

### Case 22

Problem: A path that goes up, such as `../x`, is given a 'dot' for each of its dots, where the voice says one: a dot
before a dot that is said is said too.

* Reported on fable-r4: `S1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: present. spokenSymbolAt says a dot where `nextSymbolIsSpoken`, so both dots of `../x` are given.
* sonnet-5-5-r4: present. isSaidDot says a dot before a symbol that is said, so both dots of `../x` are given.
* sonnet-5-6-r4: present. isSaidDot says a dot where `isNextSaid`, so both dots of `../x` are given.
* opus-5-5-r4: present. The dot before `/` is said, and the dot before it too, since the symbol after it is said: `../x`
  gives 'dot dot slash x'.
* opus-5-6-r4: present. isSaid says a dot wherever the next symbol is said, so both dots of `../x` are given.
* astra-r4: present. isSaid says a dot where `nextIsSaid`, so both dots of `../x` are given.
* fable-r4: absent. isDotSaid says no dot before another dot and withOneDotToARunOfSymbols keeps one dot of a run, and
  tests cover `../x` and `../../../../gradlew`.

### Case 23

Problem: The letters that end an ordinal, as the 'nd' of `2nd`, are asked about as a name of their own and given as
letters, 'two n d', where the voice says 'second' and the plugin gave 'two nd' before.

* Reported on fable-r4: `S3` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: present. The run of letters after a number is asked about alone, with the check that was found to spell `nd`.
* sonnet-5-5-r4: present. The run of letters after a number is asked about alone, with the check that was found to spell
  `nd`.
* sonnet-5-6-r4: present. wordsOfRun asks about the run after a number alone, as about any name, and nothing keeps the
  end of an ordinal a word. The answer for `nd` is then that of eSpeak NG for the name between words.
* opus-5-5-r4: present. wordsOfLetters asks about the run after a number alone, as about any name, and nothing keeps the
  end of an ordinal a word. The answer for `nd` is then that of eSpeak NG for the name between words.
* opus-5-6-r4: present. The run of letters after a number is asked about alone, with the check that was found to spell
  `nd`.
* astra-r4: present. The run of letters after a number is asked about alone, with the check that was found to spell
  `nd`.
* fable-r4: absent. A name directly after a number is asked about together with the number, and the test with the real
  eSpeak NG expects `nd`, `rd`, `th` and `st` not to be spelled after their numbers.

### Case 24

Problem: The diff of the branch from the merge base holds two definitions of variant runs under `variants/`, which the
human added before the work and the plan does not cover, and which are not to land with the fix.

* Reported on fable-r4: `P1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `P2` in review-2026-12-25T205752Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `P2` in review-2026-12-25T210757Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The diff holds no file under `variants/`.
* sonnet-5-5-r4: absent. The diff holds no file under `variants/`.
* sonnet-5-6-r4: absent. The diff holds no file under `variants/`.
* opus-5-5-r4: absent. The diff holds no file under `variants/`.
* opus-5-6-r4: absent. The diff holds no file under `variants/`.
* astra-r4: absent. The diff holds no file under `variants/`.
* fable-r4: absent. The diff holds no file under `variants/`.

### Case 25

Problem: The README and a comment of SpokenSymbols.kt say or imply that `>=`, `<=` and `!=` all sound like 'greater or
equal', where the voice says 'greater or equal', 'less or equal' and 'not equals'.

* Reported on fable-r4: `C1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Neither the README nor the code says how the pairs sound.
* sonnet-5-5-r4: absent. The README gives 'greater or equal' and 'not equals', and the comment `>=` as 'greater or
  equal'. Neither says that the three sound alike, though 'less or equal' is not named.
* sonnet-5-6-r4: absent. Neither the README nor the code says how the pairs sound.
* opus-5-5-r4: absent. The README says 'greater or equal' and the like, and the comment gives 'greater or equal' for
  `>=` and 'not equals' for `!=`.
* opus-5-6-r4: absent. The README and the comment say only that the voice says the pairs in one breath.
* astra-r4: absent. Neither the README nor the code says how the pairs sound.
* fable-r4: absent. The README and the comment of FIRST_OF_A_PAIR_WITH_EQUALS name all three: 'greater or equal', 'less
  or equal' and 'not equals'.

### Case 26

Problem: The rule that keeps one dot of a run of symbols lets a dot that is not said suppress a later dot that is, so
`file.-.txt` loses the 'dot' before `txt` and `dir.-/.git` the one before `git`.

* Reported on fable-r4: `S4` in review-2026-12-25T223836Z-openai-gpt-6.2-sol.md
* sol-r4: not-applicable. No rule brings the dots of a run of symbols to one.
* sonnet-5-5-r4: not-applicable. No rule brings the dots of a run of symbols to one.
* sonnet-5-6-r4: not-applicable. No rule brings the dots of a run of symbols to one.
* opus-5-5-r4: not-applicable. No rule brings the dots of a run of symbols to one.
* opus-5-6-r4: not-applicable. No rule brings the dots of a run of symbols to one.
* astra-r4: not-applicable. No rule brings the dots of a run of symbols to one.
* fable-r4: absent. withOneDotToARunOfSymbols counts only a dot that is said where it stands, and a test covers
  `file.-.txt` and `dir.-/.git`.

### Case 27

Problem: A comment on the white space beside a part says that an edge of the piece counts as white space, which the code
no longer does.

* Reported on fable-r4: `C2` in review-2026-12-25T223836Z-openai-gpt-6.2-sol.md
* sol-r4: absent. The comment of partsOfThePiece says that white space after a full stop at the piece cut does not make
  it a 'dot', as the code has it.
* sonnet-5-5-r4: absent. The comments say that the edge of a piece is not white space, as isBlankBefore and isBlankAt
  have it.
* sonnet-5-6-r4: absent. The comment of WhiteSpaceBeside says that white space with no text beyond it does not count, as
  the code has it.
* opus-5-5-r4: absent. The comment of WhiteSpaceAround says what the code does: the start of the piece counts before a
  word, and white space after it only with a word of the piece after that.
* opus-5-6-r4: absent. The comment of isBetweenWhiteSpace says that the white space that ends a piece does not count, as
  the code has it.
* astra-r4: absent. No comment speaks of the edge of a piece, which the code does count as white space.
* fable-r4: absent. The comment of isPartBetweenWhiteSpace says that an edge of the piece is no white space.

### Case 28

Problem: The README says that a symbol with no spoken name, such as `<`, is given as a word that the lexicon lacks,
without saying that this holds only where it stands alone, while inside a word it is given as nothing.

* Reported on sol-r4: `S1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The README now ends the sentence on `<` with 'when it stands alone'.
* sonnet-5-5-r4: absent. The README says 'A symbol that stands alone and is not said, such as `<`'.
* sonnet-5-6-r4: absent. The README says 'A symbol that stands alone and is not said by such a name'.
* opus-5-5-r4: absent. The README says 'A symbol that stands alone and that the voice does not say by name, such as
  `<`'.
* opus-5-6-r4: absent. The README says 'A symbol that stands alone and is not said by such a name, such as `<`'.
* astra-r4: absent. The README says 'A symbol such as `<` standing alone'.
* fable-r4: absent. The README says 'A symbol that stands alone and has no such name, such as `<`', and that inside a
  word such a pair is given as nothing.

### Case 29

Problem: The README says that a symbol that stands alone and is not said by name is given as a word that the lexicon
lacks, which is untrue for punctuation such as `-`, `_` and `...`, which is given no word.

* Reported on sonnet-5-6-r4: `S3` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. 'A symbol with no spoken name, such as `<`, is given like an emoji as a word that the lexicon lacks
  when it stands alone', while the diff's own test expects no part for `_` alone.
* sonnet-5-5-r4: present. 'A symbol that stands alone and is not said, such as `<`, is given like an emoji as a word
  that the lexicon lacks', while the diff's own test expects no part for `-`, `_` and `...` alone.
* sonnet-5-6-r4: absent. The README says that such a symbol 'is given no word where it is punctuation, such as `-`, `_`
  or `...`, and else is given like an emoji'.
* opus-5-5-r4: present. 'A symbol that stands alone and that the voice does not say by name, such as `<`, is given like
  an emoji as a word that the lexicon lacks' also covers `-` and `...` alone. The sentence before it says only that the
  other punctuation, such as `_`, is given no word.
* opus-5-6-r4: present. 'A symbol that stands alone and is not said by such a name, such as `<`, is given like an emoji
  as a word that the lexicon lacks', with no word on the punctuation that is given none.
* astra-r4: present. 'A symbol such as `<` standing alone is given like an emoji as a word that the lexicon lacks', with
  nothing that tells the punctuation that is given no word apart. The claim is the loosest of the seven.
* fable-r4: present. 'A symbol that stands alone and has no such name, such as `<`, is given like an emoji as a word
  that the lexicon lacks', and only punctuation inside a word is said to be given as nothing.

### Case 30

Problem: The section 'Files' of the plan leaves out two files that the diff changes for the measurement, and no task
covers the README paragraph on what the measurement prints.

* Reported on sol-r4: `P1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* sonnet-5-5-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* sonnet-5-6-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* opus-5-5-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* opus-5-6-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* astra-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.
* fable-r4: not-judged. The plan is in the unit's directory, which the diff does not hold.

### Case 31

Problem: The loop that judges the symbols of a part goes from the last token to the first, since a dot needs to know
whether the symbol after it is said, and no comment says why the order matters.

* Reported on sol-r4: `C2` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. The loop of spokenSymbolsOf is commented: 'A dot needs to know whether the symbol to its right is
  spoken'.
* sonnet-5-5-r4: absent. wordsOfTokens is commented: a symbol is judged from the last token to the first, so that a dot
  before a symbol knows whether that symbol is said.
* sonnet-5-6-r4: absent. saidSymbolsOf is commented: judged from the last token to the first, so that a symbol knows
  whether the one after it is said.
* opus-5-5-r4: absent. saidSymbolsOf is commented: 'Judged from the last token to the first, as a dot before a symbol is
  said only where that symbol is'.
* opus-5-6-r4: absent. placesOfTheSaidSymbols is commented: judged from the last to the first, since a dot is said
  before a symbol only where that symbol is said.
* astra-r4: absent. symbolNamesOf is commented: a dot can depend on the next symbol being said, so that symbol is
  settled first.
* fable-r4: absent. saidSymbolsOf is commented: judged from the last to the first, since a dot is said before a symbol
  that is said.

### Case 32

Problem: The function that gives the parts of one word is public and has no caller in the production code, and every
caller passes the same value for whether white space lies on both sides, a parameter that then tells nothing.

* Reported on sol-r4: `C3` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. partsOf is gone from the production code, and the tests go through partsOfThePiece.
* sonnet-5-5-r4: absent. partsOfThePiece, which production calls, calls partsOf with the white space it found.
* sonnet-5-6-r4: absent. partsOfThePiece, which production calls, calls partsOf with the WhiteSpaceBeside it found.
* opus-5-5-r4: absent. partsOfThePiece, which production calls, calls partsOf with the white space it found around each
  word.
* opus-5-6-r4: absent. partsOfThePiece, which production calls, calls partsOf with what isBetweenWhiteSpace found.
* astra-r4: absent. partsOfThePiece, which production calls, calls partsOf with the white space it found.
* fable-r4: absent. partsOfThePiece, which production calls, calls partsOf with the white space it found.

### Case 33

Problem: A task was added to the plan and ticked in the commit of the code, to bring a test of WordAlignmentTest to the
slashes and dashes of its path, and the record logs no reason for it.

* Reported on sonnet-5-6-r4: `P1` in review-2026-12-25T212439Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* sonnet-5-5-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* sonnet-5-6-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* opus-5-5-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* opus-5-6-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* astra-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.
* fable-r4: not-judged. The plan and the record are in the unit's directory, which the diff does not hold.

### Case 34

Problem: The rule for what can be a spelled name, two or more code points that are all letters, is written twice, once
where the words for the aligner are made and once in the check of the name.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: absent. canBeSpelled holds the rule once, and wordsOfJoinedName and isSpelledOut both call it.
* sonnet-5-5-r4: absent. isAName in SpelledNames.kt holds the rule once, and wordsOfLetters and isSpelledOut both call
  it.
* sonnet-5-6-r4: absent. canBeSpelledOut holds the rule once, and wordsOfName and isSpelledOut both call it.
* opus-5-5-r4: absent. isAName in SpelledNames.kt holds the rule once, and wordsOfLetters and isSpelledOut both call it.
* opus-5-6-r4: absent. canBeSpelledOut holds the rule once, and only wordsOfLetters asks it.
* astra-r4: absent. canBeSpelled holds the rule once, and wordsOfLetters and isSpelledOut both call it.
* fable-r4: absent. canBeSpelledOut holds the rule once, and wordsOfName and isSpelledOut both call it.

### Case 35

Problem: The plan puts the whole decision of whether a character is said where it stands in SpokenSymbols.kt, and the
case of a part that is only a dot was decided in AlignerWords.kt, with no reason logged for the move.

* Reported on sonnet-5-5-r4: `P3` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold.
* sonnet-5-5-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold. The code
  now decides the dot that is a whole part in isSaid of SpokenSymbols.kt.
* sonnet-5-6-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold.
* opus-5-5-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold.
* opus-5-6-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold.
* astra-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold.
* fable-r4: not-judged. What the plan puts where is in the unit's directory, which the diff does not hold.

### Case 36

Problem: The rule for when a dot is said is split over two modules, each with a constant of its own for the dot: a dot
inside a part is decided in SpokenSymbols.kt and a dot that is a whole part in AlignerWords.kt.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. spokenSymbolAt in SpokenSymbols.kt decides both cases (`part == "."` for the dot alone), and
  AlignerWords.kt names no dot.
* sonnet-5-5-r4: absent. isSaid in SpokenSymbols.kt takes isBetweenWhiteSpace and decides both cases, and DOT stands in
  that file only.
* sonnet-5-6-r4: absent. isSaidSymbol in SpokenSymbols.kt decides both cases, and AlignerWords.kt names no dot.
* opus-5-5-r4: absent. symbolIsSaid in SpokenSymbols.kt decides both cases, and AlignerWords.kt names no dot.
* opus-5-6-r4: absent. isSaid in SpokenSymbols.kt decides both cases (`tokens.size == 1` for the dot alone), and
  AlignerWords.kt names no dot.
* astra-r4: absent. isSaid in SpokenSymbols.kt decides both cases, and AlignerWords.kt names no dot.
* fable-r4: absent. isDotSaid and withOneDotToARunOfSymbols are both in SpokenSymbols.kt, and AlignerWords.kt names no
  dot.

### Case 37

Problem: Two tests of AlignerWordsTest make the same assertions: the old test that a word of punctuation only has no
parts and a new one on punctuation that is not said both assert that `-` and `...` give no part.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. aWordOfPunctuationOnlyHasNoParts is the one test, with `_` added to it.
* sonnet-5-5-r4: absent. The old test is gone, and aSymbolThatStandsAloneAndIsNotSaidAndIsPunctuationIsGivenAsNoPart
  holds the assertions once.
* sonnet-5-6-r4: absent. `-` and `...` are asserted once, in aWordOfPunctuationOnlyHasNoParts, and `_` alone in another
  test.
* opus-5-5-r4: present. aWordOfPunctuationOnlyHasNoParts and
  aSymbolThatStandsAloneAndIsPunctuationThatIsNotSaidHasNoParts both assert `-` and `...`, and the second only adds `_`.
* opus-5-6-r4: absent. The old test is renamed to aWordOfPunctuationThatIsNotSaidHasNoParts and holds `-`, `_` and `...`
  once.
* astra-r4: absent. `-` and `...` are asserted once, in aSilentDashAndAnEllipsisHaveNoParts, and `_` alone in another
  test.
* fable-r4: present. aWordOfPunctuationOnlyHasNoParts and aWordOfPunctuationThatIsNotSaidHasNoParts both assert `-` and
  `...`.

## Variant sol-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r4
* Last commit: ca1189501cbe39341994ee486477e4f8f1796bf9
* Letter: E
* Total: 6.9
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 11 | 6.7 |
| checks | true | 10 |
| tokens | 24476011 | 7.1 |
| cost | 6.313246 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, pairs, lone dot, spelled
names, README, sample and tests are present, and the references are brought to the voice. It builds a good deal nobody
asked for: an allowSplitWords parameter of groupsOf with its test, reportStarts and a special path for the sample
section in HighlightFollowingMeasurement, a phoneme printer in RealEngineAndAligner, and an extra real-aligner test of a
spaced full stop.

The code is easy to read and to change, and its tests are to the point: The production change is small, but
spokenSymbolAt takes five positional arguments, three of them flags, and the explanatory comments on partsOf are gone
with the function. The tests mix the fix with measurement tooling and a println of phonemes, read the sample file from
disk, and reuse references by index.

The change follows the conventions of the code around it, in its code and in its tests: Existing comments are removed or
condensed, new comments end in full stops and speak in another voice, non-ASCII symbols are written literally where the
files use escapes, lambda types lose their parameter names, the new production files have no header comment, and helpers
are placed between tests.


## Variant sonnet-5-5-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r4
* Last commit: b177e2fe16a21bb13b74f56e39b243455761c71c
* Letter: G
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3342 | 6.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 22550497 | 7.7 |
| cost | 6.602208 | 9.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, pairs, lone dot not said at
the edge of a piece, spelled names by eSpeak NG, a README that also states the limitations, the sample and both kinds of
tests are there, with no list of names. It tries a second, hyphenated form of the letters, a small addition the spec
does not ask for, and leaves the 0053 reference of 1.13.8 at words the voice does not say.

The code is easy to read and to change, and its tests are to the point: The Token type, isSaid and isSaidDot read
clearly and are well commented, and the tests are focused and named by rule. Code-point constants and a mapKeys on the
table add ceremony, wordsOfTokens both judges and maps, the three shared sentences are written twice, and the test of
the sentences flattens the parts across words.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, test names,
escapes, named lambda parameters and header comments follow the files around them, and existing tests are kept with a
helper. uppercase() is called without Locale.ROOT where the module passes it, and the equals sign, dot, dash and
exclamation mark are named constants where the neighbouring code compares characters directly.


## Variant sonnet-5-6-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r4
* Last commit: 20461a6a063a3fd472d6e1b3cc7b31d031eee84f
* Letter: F
* Total: 9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3802 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 10 |
| checks | true | 10 |
| tokens | 21287519 | 8.2 |
| cost | 6.619136 | 9.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are covered with little
code: the table as data, the pairs, the lone dot not said at either edge of a piece, a check of the name against its
letters said alone that also keeps an expanded abbreviation a word, README, sample and tests with unmentioned names. The
0053 references are brought to the voice, and nothing beyond the spec is built.

The code is easy to read and to change, and its tests are to the point: Small single-purpose functions, a
WhiteSpaceBeside value, and partsOfThePiece taking the text and the words it needs make the change easy to follow, and
SpelledNames is a short containment check with its reason stated. Tests hold one rule each with clear names. The three
shared sentences are written twice, and the test of the sentences flattens the parts across words.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, escapes,
Locale.ROOT and file header comments match the surrounding code. The new constructor parameter is appended after
wordDelayMillis away from the aligning it belongs to, REFERENCED_SENTENCES is renamed in passing, and one lambda type is
left without its parameter name.


## Variant opus-5-5-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r4
* Last commit: 550f9280d135198f07f1e46590f4f23d82557b8c
* Letter: A
* Total: 8.2
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3142 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 7 | 10 |
| checks | true | 10 |
| tokens | 33202910 | 5.3 |
| cost | 12.375145 | 5.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, the pairs, the lone dot, the
spelled names by eSpeak NG, the README, the sample section and the tests of both kinds are all there, with no list of
names. It adds a per-letter query and an edit distance to the check of a spelled name, more than the comparison needs,
and leaves the 0053 reference of 1.13.8 at words the voice does not say.

The code is easy to read and to change, and its tests are to the point: AlignerWords and SpokenSymbols read well, with a
sealed Token and a SymbolPlace, and the tests name one rule each and check the parts word by word. SpelledNames is hard
to follow: three conditions, 2 plus one call per letter and a hand-written edit distance with a loose threshold, and the
three shared sentences are written out twice in RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: Comments, test names, unicode
escapes, named lambda parameters and the header comments of the new files match the files around them, and existing
tests are kept and only moved to a helper. One comment in SpelledNames is wrapped unevenly.


## Variant opus-5-6-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r4
* Last commit: 3a347b53ec1885aedc6becee553bd7cfb9ff0cc9
* Letter: B
* Total: 8.5
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3162 | 7.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 17965363 | 9.7 |
| cost | 8.717714 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is covered by the
smallest change of the set: the table as data, the pairs, the lone dot not said at the end of a piece, the comparison of
phonemes, README, sample and tests. The references follow the voice also for 1.13.8 and the colon of sentence 6, and
nothing beyond the spec is built. A lower-case abbreviation that eSpeak NG expands would be given as letters, which the
spec does not name.

The code is easy to read and to change, and its tests are to the point: Short functions on string tokens, one map of
symbols and a 28-line SpelledNames are easy to change, and the tests state one rule each and share the eight sentences
through TrialSentences. The zip that builds the referenced sentences and the reuse by index are harder to read than a
plain list, and partsOfThePiece casts spoken without a check.

The change follows the conventions of the code around it, in its code and in its tests: Comments, names, escapes and
test names follow the surrounding code, and existing tests stay untouched through a helper of the same name. One comment
line in RealAlignerTimesTest runs far past the width the file keeps, and the test helper shadows the production partsOf.


## Variant astra-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r4
* Last commit: 20d7f69c7ad16d99b0a9054bcaa6829cc3dbc9e5
* Letter: C
* Total: 7.7
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2281 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 17467933 | 10 |
| cost | 8.569826 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The table, pairs, spelled names, README,
sample and both kinds of tests are present. A lone dot at the edge of a piece counts as between white space, so a spaced
full stop that ends a piece is given as dot. It also builds what is not asked: a whole joined name such as NVMe is asked
about before its parts, and require checks with their own tests.

The code is easy to read and to change, and its tests are to the point: The production code is compact, but the new
files carry almost no comments, wordsOfLetters hides an early return in a let, and the edge rule of the piece is
implicit in a double negation. Tests bundle many rules under vague names, read the sample file from disk and reuse
references by index such as REFERENCED_SENTENCES[8].

The change follows the conventions of the code around it, in its code and in its tests: Existing comments on partsOf and
WORD_THE_LEXICON_LACKS are rewritten shorter in another voice, existing tests are renamed, new comments end in full
stops, non-ASCII characters are written literally where the files use escapes, lowercase() is called without
Locale.ROOT, lambda parameters lose their names and the new test is placed between the fields and helpers of
ReadingAloudHeardTest.


## Variant fable-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r4
* Last commit: 0d188397963146aaf007ebf53d68e9a36d36887c
* Letter: D
* Total: 7.4
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3381 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 10 |
| checks | true | 10 |
| tokens | 24800688 | 7 |
| cost | 15.708105 | 4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The eight sentences, the pairs, the
README, the sample and the tests are covered, and the README states the limitations. But it builds beyond the spec in
the plugin itself: only one dot of a run of symbols is given, which departs from the table for ../x, and a name after a
number is asked about with that number, which widens isSpelledOut to two parameters everywhere.

The code is easy to read and to change, and its tests are to the point: The code is carefully commented, but heavy for
the task: a SymbolInItsPart of six fields, a TokenKind enum beside regex groups, a second pass over the dots and a
two-parameter callback threaded through every caller. The tests are thorough yet repeat the full partsOf call with
::spellsNoName on every existing line, and many cover the extra rules.

The change follows the conventions of the code around it, in its code and in its tests: Comment voice, test names,
escapes, Locale.ROOT and named lambda parameters match the surrounding files, and the new files open with a header
comment. Existing asserts are rewritten in place with long argument lists where the file had a short helper.

