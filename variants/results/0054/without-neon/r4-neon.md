# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: sonnet-5-6-r4

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.5 | sonnet-5-6-r4 |
| 2 | 9 | opus-5-6-r4 |
| 3 | 8.3 | sonnet-5-5-r4 |
| 4 | 8.2 | opus-5-5-r4 |
| 5 | 7.9 | sol-r4 |
| 6 | 7.8 | fable-r4 |
| 7 | 7.7 | astra-r4 |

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
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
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
| 1 | yes | opus-5-6-r4, fable-r4, sol-r4, sonnet-5-6-r4, sonnet-5-5-r4, opus-5-5-r4 | sonnet-5-5-r4, astra-r4 |
| 2 | yes | opus-5-6-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, astra-r4, fable-r4 |
| 3 | yes | opus-5-6-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 4 | yes | sonnet-5-6-r4, opus-5-5-r4 | sol-r4, sonnet-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 5 | yes | sonnet-5-5-r4 | sol-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 6 | yes | opus-5-5-r4 | - |
| 7 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 8 | yes | fable-r4 | - |
| 9 | yes | fable-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4 |
| 10 | yes | astra-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, fable-r4 |
| 11 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 12 | no | opus-5-6-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 13 | no | opus-5-5-r4 | sol-r4, sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 14 | no | opus-5-6-r4 | sonnet-5-5-r4, opus-5-5-r4, fable-r4 |
| 15 | no | sol-r4 | - |
| 16 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 17 | no | fable-r4 | - |
| 18 | yes | opus-5-6-r4 | sonnet-5-5-r4, sonnet-5-6-r4, opus-5-5-r4 |
| 19 | no | fable-r4 | - |
| 20 | yes | sol-r4, astra-r4 | sol-r4, opus-5-6-r4 |
| 21 | no | sol-r4 | - |
| 22 | no | sol-r4 | - |
| 23 | yes | sonnet-5-6-r4 | sol-r4, sonnet-5-5-r4, opus-5-5-r4, opus-5-6-r4, astra-r4, fable-r4 |
| 24 | no | astra-r4 | sol-r4, sonnet-5-6-r4, opus-5-5-r4, opus-5-6-r4 |
| 25 | yes | sonnet-5-5-r4 | - |
| 26 | no | sonnet-5-5-r4 | - |
| 27 | no | sonnet-5-5-r4 | opus-5-5-r4, fable-r4 |
| 28 | yes | opus-5-5-r4 | - |
| 29 | yes | opus-5-5-r4 | sonnet-5-5-r4, sonnet-5-6-r4, fable-r4 |
| 30 | yes | opus-5-5-r4 | - |
| 31 | no | astra-r4 | - |
| 32 | no | astra-r4 | sol-r4, opus-5-6-r4, astra-r4 |
| 33 | no | opus-5-6-r4, sonnet-5-5-r4, opus-5-5-r4 | - |
| 34 | no | fable-r4, sol-r4 | - |
| 35 | no | sol-r4 | - |
| 36 | no | sonnet-5-6-r4 | - |
| 37 | no | sonnet-5-5-r4, opus-5-5-r4 | - |
| 38 | no | sonnet-5-5-r4 | - |

### Case 1

Problem: A detached full stop at the edge of a speech piece (or followed only by trailing white space at the end of a
piece) is treated as lying between white space and given to the aligner as "dot".

* Reported on opus-5-6-r4: `S1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on fable-r4: `S2` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `S2` in review-2026-12-25T205752Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r4: `S1` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `S2` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S2` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: absent. partsOfWord restricts betweenWhiteSpace to start > spokenExtent.first and end < spokenExtent.last with
  adjacent white space, excluding both piece edges and trailing space after a full stop.
* sonnet-5-5-r4: present. partsOfThePiece rejects the exact ends of the string via place > 0 and place < text.length,
  but does not check for nonblank text after end, so a spaced sentence-ending full stop followed by trailing white space
  at the end of a piece (such as "Use red . ") still gets betweenWhiteSpace = true and yields "dot".
* sonnet-5-6-r4: absent. partsOfThePiece restricts white-space checks to indices within the nonblank span
  fromFirstToLast, so piece edges and trailing space after a full stop do not count.
* opus-5-5-r4: absent. partsOfThePiece requires index < piece.words.lastIndex and trailing whitespace for after, so
  terminal full stops (with or without trailing space) and single-word leading-dot pieces never yield "dot", even though
  before still accepts start == 0.
* opus-5-6-r4: absent. isBetweenWhiteSpace requires actual white space on both sides and
  text.substring(end).isNotBlank(), so piece edges and trailing spaces after a full stop do not yield "dot".
* astra-r4: present. partsOfThePiece computes text.getOrNull(start - 1)?.isWhitespace() != false &&
  text.getOrNull(end)?.isWhitespace() != false, which treats both piece edges and trailing white space after a full stop
  as white space.
* fable-r4: absent. partsOfThePiece requires start > 0, blank before, end < text.length, blank after, and number <
  piece.words.lastIndex, so neither piece edge nor trailing space produces "dot".

### Case 2

Problem: An exclamation mark before a non-ASCII BMP digit inside a word (such as "!٤" or "!٣") is not given as
"exclamation" because the rule checks only ASCII digits.

* Reported on opus-5-6-r4: `S2` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: present. SpokenSymbols.kt checks after in '0'..'9' for '!', excluding non-ASCII BMP digits.
* sonnet-5-5-r4: present. SpokenSymbols.kt checks after is Token.Number for '!', and AlignerWords.kt tokenizes only
  ASCII [0-9] digits as Token.Number.
* sonnet-5-6-r4: present. SpokenSymbols.kt checks isNumber(after) for '!', and isNumber checks only token.first() in
  '0'..'9', excluding non-ASCII BMP digits.
* opus-5-5-r4: absent. SpokenSymbols.kt checks (after as? Token.Symbol)?.character?.isDigit() == true for '!',
  recognizing BMP non-ASCII digits, and AlignerWordsTest covers "!\u0663".
* opus-5-6-r4: absent. SpokenSymbols.kt checks after.first().isDigit() for '!', which recognizes BMP non-ASCII digits
  and is covered by the test for "!\u0664".
* astra-r4: present. SpokenSymbols.kt checks next in '0'..'9' for '!', excluding non-ASCII BMP digits.
* fable-r4: present. SpokenSymbols.kt checks isAsciiDigit(place.after) for '!', which accepts only '0'..'9' and misses
  non-ASCII BMP digits.

### Case 3

Problem: An exclamation mark before a supplementary Unicode digit (above U+FFFF, such as "!𝟜" or "!𝟛", which
segmentation isolates as its own word) is not given as "exclamation".

* Reported on opus-5-6-r4: `S2` in review-2026-12-25T215532Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S3` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt checks only ASCII digits in
  the same part, missing supplementary digits across the word boundary.
* sonnet-5-5-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt checks only ASCII
  Token.Number in the same part, missing supplementary digits across the word boundary.
* sonnet-5-6-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt checks only ASCII
  number tokens in the same part, missing supplementary digits across the word boundary.
* opus-5-5-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt inspects only tokens in
  the same word as BMP Char values, missing supplementary digits in the next word.
* opus-5-6-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt inspects only the next
  token within the same word, so an exclamation mark before a supplementary digit in the next word gets no name.
* astra-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt checks only ASCII digits in
  the same part, missing supplementary digits across the word boundary.
* fable-r4: present. AlignerWords.kt evaluates each word independently and SpokenSymbols.kt checks only ASCII digits in
  the same part, missing supplementary digits across the word boundary.

### Case 4

Problem: The spelled-name probe mistakes an abbreviation expanded to words (such as lowercase "eg", where both "the eg
is here" and "the E.G. is here" expand to "for example") for a spelled name.

* Reported on sonnet-5-6-r4: `S2` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `S1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: present. SpelledNames.kt compares "the $name is here" directly with "the $letters is here" using dotted
  capitals, so both expand "eg" and "E.G." to "for example" and match.
* sonnet-5-5-r4: present. SpelledNames.kt tries dotted capitals ("the E.G. is here") first in joinedLetters.any, which
  still matches "the eg is here" when both expand to "for example".
* sonnet-5-6-r4: absent. SpelledNames.kt probes the dotted capitals on their own via phonemesOf(letters) rather than
  before "is here", avoiding the abbreviation expansion, and tests "eg" and "aka" with real eSpeak NG.
* opus-5-5-r4: absent. SpelledNames.kt checks the matched phonemes against the phonemes of each letter spoken alone via
  edit distance, rejecting "eg", and EspeakSpelledNamesTest covers "eg".
* opus-5-6-r4: present. SpelledNames.kt compares "the $name is here" directly with "the $letters is here" using dotted
  capitals, so both expand "eg" and "E.G." to the same phonemes and return true.
* astra-r4: present. SpelledNames.kt compares "the $name is here" directly with "the $letters is here" using dotted
  capitals, so "eg" matches "E.G." as "for example".
* fable-r4: present. SpelledNames.kt compares "the $name is here" directly with "the $letters is here" using dotted
  capitals, with no check that the dotted form actually spells letter names.

### Case 5

Problem: The spelled-name probe misses a spelled name whose dotted-capital form expands to an abbreviation in context
(such as uppercase "EG", where "the EG is here" is spelled while "the E.G. is here" expands to "for example").

* Reported on sonnet-5-5-r4: `S1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: present. SpelledNames.kt compares "the $name is here" only against "the $letters is here" with dotted
  capitals, so uppercase "EG" fails to match "the E.G. is here".
* sonnet-5-5-r4: absent. SpelledNames.kt falls back to hyphenated letters ("the E-G is here") when dotted letters do not
  match, and EspeakSpelledNamesTest covers "EG".
* sonnet-5-6-r4: absent. SpelledNames.kt probes the dotted capitals alone via phonemesOf(letters), where "E.G." is
  spoken as letter names rather than expanded to "for example".
* opus-5-5-r4: present. SpelledNames.kt returns false as soon as asWritten != asLetters for dotted capitals in "the E.G.
  is here", before checking individual letters, so uppercase "EG" is missed.
* opus-5-6-r4: present. SpelledNames.kt compares "the $name is here" only against "the $letters is here" with dotted
  capitals, so uppercase "EG" fails to match "the E.G. is here".
* astra-r4: present. SpelledNames.kt compares "the $name is here" only against "the $letters is here" with dotted
  capitals, so uppercase "EG" fails to match "the E.G. is here".
* fable-r4: present. SpelledNames.kt compares "the $name is here" only against "the $letters is here" with dotted
  capitals, so uppercase "EG" fails to match "the E.G. is here".

### Case 6

Problem: The abbreviation-expansion guard stops detecting genuinely spelled names whose adjacent letters merge or
assimilate sounds (such as "SCSS" or "NK").

* Reported on opus-5-5-r4: `S4` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: absent. SpelledNames.kt compares the name and its dotted capitals in the same sentence context without a
  per-letter concatenation check.
* sonnet-5-5-r4: absent. SpelledNames.kt compares the name against dotted or hyphenated letters in the same sentence
  context without a per-letter concatenation check.
* sonnet-5-6-r4: absent. SpelledNames.kt probes all dotted letters together in a single string rather than concatenating
  isolated single-letter calls.
* opus-5-5-r4: absent. SpelledNames.kt allows up to letters.size - 1 edits between the contextual phonemes and the
  joined single-letter phonemes, and EspeakSpelledNamesTest covers "SCSS" and "NK".
* opus-5-6-r4: absent. SpelledNames.kt compares the name and its dotted capitals in the same sentence context without a
  per-letter concatenation check that loses boundary assimilation.
* astra-r4: absent. SpelledNames.kt compares the name and its dotted capitals in the same sentence context without a
  per-letter concatenation check.
* fable-r4: absent. SpelledNames.kt compares the name and its dotted capitals in the same sentence context without a
  per-letter concatenation check.

### Case 7

Problem: Relative parent paths (such as "../x" or "../../../../gradlew") produce extra "dot" words that the voice does
not say because every dot before a spoken symbol or spoken dot is said.

* Reported on fable-r4: `S1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: present. spokenSymbolAt marks every dot before a spoken symbol as spoken in a right-to-left scan, so "../x"
  yields "dot dot slash x".
* sonnet-5-5-r4: present. isSaidDot marks every dot before a said symbol as said in a right-to-left scan, so "../x"
  yields "dot dot slash x".
* sonnet-5-6-r4: present. isSaidDot marks every dot before a said symbol as said in a right-to-left scan, so "../x"
  yields "dot dot slash x".
* opus-5-5-r4: present. isADotThatIsSaid marks every dot before a said symbol as said in a right-to-left scan, so "../x"
  yields "dot dot slash x".
* opus-5-6-r4: present. placesOfTheSaidSymbols scans right to left and marks every dot before a said symbol as said, so
  "../x" yields "dot dot slash x".
* astra-r4: present. SpokenSymbols.isSaid marks every dot before a said symbol as said in a right-to-left scan, so
  "../x" yields "dot dot slash x".
* fable-r4: absent. isDotSaid suppresses a dot followed by '.' and withOneDotToARunOfSymbols keeps at most one spoken
  dot per symbol run, tested on "../x" and "../../../../gradlew".

### Case 8

Problem: An unspoken earlier dot in a symbol run suppresses a later spoken dot before a letter or file extension (such
as "file.-.txt" or "dir.-/.git").

* Reported on fable-r4: `S4` in review-2026-12-25T223836Z-openai-gpt-6.2-sol.md
* sol-r4: absent. SpokenSymbols.kt has no symbol-run dot suppression, so an earlier unspoken dot does not suppress a
  later dot before a letter.
* sonnet-5-5-r4: absent. SpokenSymbols.kt has no symbol-run dot suppression, so an earlier unspoken dot does not
  suppress a later dot before a letter.
* sonnet-5-6-r4: absent. SpokenSymbols.kt has no symbol-run dot suppression, so an earlier unspoken dot does not
  suppress a later dot before a letter.
* opus-5-5-r4: absent. SpokenSymbols.kt has no symbol-run dot suppression, so an earlier unspoken dot does not suppress
  a later dot before a letter.
* opus-5-6-r4: absent. SpokenSymbols.kt has no symbol-run dot suppression, so an earlier unspoken dot does not suppress
  a later dot before a letter.
* astra-r4: absent. SpokenSymbols.kt has no symbol-run dot suppression, so an earlier unspoken dot does not suppress a
  later dot before a letter.
* fable-r4: absent. withOneDotToARunOfSymbols only marks a dot as seen in the run when said[place] is true, and
  AlignerWordsTest covers "file.-.txt" and "dir.-/.git".

### Case 9

Problem: Ordinal suffixes after digits (such as "nd" in "2nd", "rd" in "3rd", and "th" in "4th") are asked about in
isolation and split into spelled letters instead of keeping their previous word parts.

* Reported on fable-r4: `S3` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfJoinedName passes every letter run to isSpelledOut(name) without preceding-number context.
* sonnet-5-5-r4: present. wordsOfLetters passes every letter run to isSpelledOut(piece) without preceding-number
  context.
* sonnet-5-6-r4: present. wordsOfName passes every letter run to isSpelledOut(name) without preceding-number context.
* opus-5-5-r4: present. wordsOfLetters passes every letter run to isSpelledOut(name) without preceding-number context.
* opus-5-6-r4: present. wordsOfLetters passes every letter run to isSpelledOut(name) without preceding-number context,
  so ordinal suffixes are checked in isolation.
* astra-r4: present. wordsOfLetters passes every letter run to isSpelledOut(name) without preceding-number context.
* fable-r4: absent. AlignerWords.kt passes numberBefore to isSpelledOut(name, numberBefore), probing "the 4th is here"
  against "the 4 T.H. is here", and EspeakSpelledNamesTest verifies "2nd", "3rd", "4th", and "21st".

### Case 10

Problem: Splitting a letter run at capital boundaries before asking whether it is spelled hides mixed-case names that
the voice spells as a whole (such as "NVMe").

* Reported on astra-r4: `S1` in review-2026-12-25T215803Z-openai-gpt-6.2-sol.md
* sol-r4: present. wordsOfJoinedName splits on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, splitting "NVMe"
  into "NV" and "Me".
* sonnet-5-5-r4: present. wordsOfLetters splits on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, splitting
  "NVMe" into "NV" and "Me".
* sonnet-5-6-r4: present. wordsOfRun splits on CAPITAL_OF_A_JOINED_NAME before calling wordsOfName, splitting "NVMe"
  into "NV" and "Me".
* opus-5-5-r4: present. wordsOfLetters splits on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, splitting "NVMe"
  into "NV" and "Me".
* opus-5-6-r4: present. wordsOfLetters splits on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, splitting "NVMe"
  into "NV" and "Me".
* astra-r4: absent. wordsOfLetters checks isSpelledOut on the whole run before falling back to the
  CAPITAL_OF_A_JOINED_NAME split, and EspeakSpelledNamesTest covers "NVMe".
* fable-r4: present. wordsOfToken splits on CAPITAL_OF_A_JOINED_NAME before calling wordsOfName, splitting "NVMe" into
  "NV" and "Me".

### Case 11

Problem: A colon inside a word (such as in "https://example.com", "1:2", "foo:bar", or "C:\Users") is spoken as "colon"
by the voice, while the symbol table and code give nothing for it.

* Reported on opus-5-6-r4: `S3` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r4: `S3` in review-2026-12-25T221928Z-anthropic-claude-opus-5-5.md
* sol-r4: present. SPOKEN_SYMBOLS in SpokenSymbols.kt omits ':', so a colon inside a word produces no aligner word.
* sonnet-5-5-r4: present. NAMES_OF_THE_SYMBOLS in SpokenSymbols.kt omits ':', so a colon inside a word produces no
  aligner word.
* sonnet-5-6-r4: present. NAMES_OF_THE_SYMBOLS in SpokenSymbols.kt omits ':', so a colon inside a word produces no
  aligner word.
* opus-5-5-r4: present. NAMES_OF_SYMBOLS in SpokenSymbols.kt omits ':', so a colon inside a word produces no aligner
  word.
* opus-5-6-r4: present. WORDS_OF_THE_SYMBOLS in SpokenSymbols.kt omits ':', following the spec table, so a colon inside
  a word produces no aligner word.
* astra-r4: present. SYMBOL_NAMES in SpokenSymbols.kt omits ':', so a colon inside a word produces no aligner word.
* fable-r4: present. NAMES_OF_SYMBOLS in SpokenSymbols.kt omits ':', so a colon inside a word produces no aligner word.

### Case 12

Problem: An ellipsis joined to the next word (such as "Wait...what") produces spoken "dot" words that the voice does not
say.

* Reported on opus-5-6-r4: `S4` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-6-r4: `S4` in review-2026-12-25T221928Z-anthropic-claude-opus-5-5.md
* sol-r4: present. spokenSymbolAt marks every dot before a letter or spoken symbol as spoken, giving three "dot" words
  for "Wait...what".
* sonnet-5-5-r4: present. isSaidDot marks every dot before a letter or said symbol as said, giving three "dot" words for
  "Wait...what".
* sonnet-5-6-r4: present. isSaidDot marks every dot before a letter or said symbol as said, giving three "dot" words for
  "Wait...what".
* opus-5-5-r4: present. isADotThatIsSaid marks every dot before a letter or said symbol as said, giving three "dot"
  words for "Wait...what".
* opus-5-6-r4: present. placesOfTheSaidSymbols marks every dot before a letter or said symbol as said, giving three
  "dot" words for "Wait...what".
* astra-r4: present. SpokenSymbols.isSaid marks every dot before a letter or said symbol as said, giving three "dot"
  words for "Wait...what".
* fable-r4: present. isDotSaid suppresses only dots followed by '.', so the third dot directly before "what" in
  "Wait...what" still yields one unspoken "dot" (rather than three).

### Case 13

Problem: Plurals of spelled names (such as "APIs", "URLs", and "PRs") keep their trailing "s" when asked about, so they
are given to the aligner as one word instead of letters.

* Reported on opus-5-5-r4: `S5` in review-2026-12-25T220703Z-claude-opus-5-5.md
* sol-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfJoinedName asks isSpelledOut about
  the whole plural.
* sonnet-5-5-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfLetters asks isSpelledOut
  about the whole plural.
* sonnet-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfRun asks isSpelledOut about
  the whole plural.
* opus-5-5-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfLetters asks isSpelledOut
  about the whole plural.
* opus-5-6-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfLetters asks isSpelledOut
  about the whole plural (such as "URLs"), which does not match "U.R.L.S.".
* astra-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfLetters asks isSpelledOut about
  the whole plural.
* fable-r4: present. CAPITAL_OF_A_JOINED_NAME keeps the plural "s" attached and wordsOfToken asks isSpelledOut about the
  whole plural without handling plural suffixes.

### Case 14

Problem: The reference for "1.13.8" in RealAlignerTimesTest.kt still says "one point thirteen point eight" instead of
"one point one three point eight" as the voice pronounces it.

* Reported on opus-5-6-r4: `S5` in review-2026-12-25T221231Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. RealAlignerTimesTest.kt updates the reference for "1.13.8" to "one point one three point eight".
* sonnet-5-5-r4: present. RealAlignerTimesTest.kt leaves the reference for "1.13.8" unchanged as "one point thirteen
  point eight".
* sonnet-5-6-r4: absent. RealAlignerTimesTest.kt updates the reference for "1.13.8" to "one point one three point
  eight".
* opus-5-5-r4: present. RealAlignerTimesTest.kt leaves the reference for "1.13.8" unchanged as "one point thirteen point
  eight".
* opus-5-6-r4: absent. RealAlignerTimesTest.kt updates the reference for "1.13.8" to "one point one three point eight".
* astra-r4: absent. RealAlignerTimesTest.kt updates the reference for "1.13.8" to "one point one three point eight".
* fable-r4: present. RealAlignerTimesTest.kt leaves the reference for "1.13.8" unchanged as "one point thirteen point
  eight".

### Case 15

Problem: README.md says a symbol such as "<" is given as a word the lexicon lacks without clearly attaching the "when it
stands alone" condition to it.

* Reported on sol-r4: `S1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. README.md now says "A symbol with no spoken name, such as `<`, is given like an emoji as a word that
  the lexicon lacks when it stands alone."
* sonnet-5-5-r4: absent. README.md explicitly says "A symbol that stands alone and is not said, such as `<`".
* sonnet-5-6-r4: absent. README.md explicitly says "A symbol that stands alone and is not said by such a name ... such
  as `<`".
* opus-5-5-r4: absent. README.md explicitly says "A symbol that stands alone and that the voice does not say by name,
  such as `<`".
* opus-5-6-r4: absent. README.md explicitly says "A symbol that stands alone and is not said by such a name, such as
  `<`".
* astra-r4: absent. README.md explicitly says "A symbol such as `<` standing alone is given like an emoji as a word that
  the lexicon lacks".
* fable-r4: absent. README.md explicitly says "A symbol that stands alone and has no such name, such as `<`".

### Case 16

Problem: README.md states that a standalone unnamed symbol is given as an unknown word without distinguishing silent
standalone punctuation (such as "-", "_", and "..."), which gets no word.

* Reported on sonnet-5-6-r4: `S3` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. README.md says a symbol with no spoken name is given as a word the lexicon lacks when it stands
  alone, without explaining that silent standalone punctuation gets no word.
* sonnet-5-5-r4: present. README.md states without exception that a standalone symbol that is not said is given as a
  word the lexicon lacks, failing to distinguish silent standalone punctuation.
* sonnet-5-6-r4: absent. README.md explicitly states that a standalone unnamed symbol "is given no word where it is
  punctuation, such as `-`, `_` or `...`, and else is given like an emoji as a word that the lexicon lacks, such as
  `<`".
* opus-5-5-r4: present. Although README.md says other punctuation such as "_", ":" and brackets gets no word, its
  standalone-symbol sentence states without excluding punctuation that a standalone symbol not said by name gets the
  unknown word, leaving "-" and "..." misdescribed.
* opus-5-6-r4: present. README.md says a symbol that stands alone and is not said by name is given as a word the lexicon
  lacks, without distinguishing silent standalone punctuation such as "-", "_", or "...".
* astra-r4: present. README.md states that a standalone symbol such as "<" gets the unknown word without explaining that
  silent standalone punctuation like "-", "_", or "..." gets no word.
* fable-r4: present. README.md states that other punctuation or symbols "inside a word" are given as nothing, while a
  standalone symbol without a spoken name is given as a word the lexicon lacks, omitting silent standalone punctuation.

### Case 17

Problem: README.md and SpokenSymbols.kt misdocument the pronunciations of ">=", "<=", and "!=" as if all three sounded
like "greater or equal".

* Reported on fable-r4: `C1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* sol-r4: absent. Neither README.md nor SpokenSymbols.kt misstates the pronunciations of the comparison pairs.
* sonnet-5-5-r4: absent. README.md mentions "greater or equal" and "not equals" and SpokenSymbols.kt cites ">=" as
  "greater or equal" as an example, without claiming all three sound like "greater or equal".
* sonnet-5-6-r4: absent. Neither README.md nor SpokenSymbols.kt misstates the pronunciations of the comparison pairs.
* opus-5-5-r4: absent. README.md writes "as 'greater or equal' and the like" and SpokenSymbols.kt accurately pairs ">="
  with "greater or equal" and "!=" with "not equals".
* opus-5-6-r4: absent. README.md and SpokenSymbols.kt say only that the pairs are spoken in one breath without
  misstating their pronunciations.
* astra-r4: absent. Neither README.md nor SpokenSymbols.kt misstates the pronunciations of the comparison pairs.
* fable-r4: absent. README.md and SpokenSymbols.kt accurately distinguish "greater or equal", "less or equal", and "not
  equals".

### Case 18

Problem: RealAlignerTimesTest.kt duplicates the reference definitions for the three sentences shared between unit 0053
and unit 0054 instead of reusing them.

* Reported on opus-5-6-r4: `C1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* sol-r4: absent. SYMBOL_SENTENCES reuses REFERENCED_SENTENCES[0], [8], and [4].
* sonnet-5-5-r4: present. SENTENCES_OF_UNIT_0053 and SENTENCES_OF_UNIT_0054 separately construct the three identical
  ReferencedSentence entries and their reference word maps.
* sonnet-5-6-r4: present. SENTENCES_OF_UNIT_0053 and SENTENCES_OF_UNIT_0054 separately construct the three identical
  ReferencedSentence entries and their reference word maps.
* opus-5-5-r4: present. REFERENCED_SENTENCES and SENTENCES_WITH_SPOKEN_SYMBOLS separately construct the three identical
  ReferencedSentence entries and their reference word maps.
* opus-5-6-r4: absent. REFERENCED_SENTENCES reuses REFERENCED_SENTENCES_WITH_SPOKEN_SYMBOLS[0], [2], and [1] rather than
  duplicating them.
* astra-r4: absent. SPOKEN_SYMBOLS reuses REFERENCED_SENTENCES[0], [8], and [4].
* fable-r4: absent. Both sentence lists share the constants SENTENCE_WITH_THE_PATH_IN_CODE,
  SENTENCE_WITH_THE_PATH_IN_PROSE, and SENTENCE_WITH_THE_SETTING.

### Case 19

Problem: A comment in SpokenSymbols.kt still documents piece edges as white space, contradicting the caller's rule in
AlignerWords.kt.

* Reported on fable-r4: `C2` in review-2026-12-25T223836Z-openai-gpt-6.2-sol.md
* sol-r4: absent. SpokenSymbols.kt has no piece-edge comment contradicting AlignerWords.kt.
* sonnet-5-5-r4: absent. SpokenSymbols.kt has no piece-edge comment contradicting AlignerWords.kt.
* sonnet-5-6-r4: absent. SpokenSymbols.kt and AlignerWords.kt comments consistently exclude piece edges from white
  space.
* opus-5-5-r4: absent. SpokenSymbols.kt has no piece-edge comment contradicting AlignerWords.kt.
* opus-5-6-r4: absent. SpokenSymbols.kt has no piece-edge comment contradicting AlignerWords.kt.
* astra-r4: absent. SpokenSymbols.kt has no piece-edge comment contradicting AlignerWords.kt.
* fable-r4: absent. The comment on SymbolInItsPart.isPartBetweenWhiteSpace in SpokenSymbols.kt now states that an edge
  of the piece is no white space.

### Case 20

Problem: Rewritten or removed comments in AlignerWords.kt drop existing explanations of why the code works as it does
(such as the tie of silent punctuation-only words to weight 0 in the estimate, why paths and numbers are split, or why
fractions like "½" and unseen characters receive WORD_THE_LEXICON_LACKS).

* Reported on sol-r4: `C1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* Reported on astra-r4: `C1` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: present. AlignerWords.kt restored the weight-0 estimate tie at ifEmpty, but still removed the comments
  explaining why paths and numbers are split and why fractions like "½" and unseen characters get
  WORD_THE_LEXICON_LACKS.
* sonnet-5-5-r4: absent. AlignerWords.kt preserves all of those why-comments.
* sonnet-5-6-r4: absent. AlignerWords.kt preserves the plain-values header, the path/number explanation, the weight-0
  estimate tie, the WORD_THE_LEXICON_LACKS comment, and the fraction/unseen-character comment.
* opus-5-5-r4: absent. AlignerWords.kt preserves all of those why-comments.
* opus-5-6-r4: present. AlignerWords.kt dropped the explanation that a punctuation-only word with no parts is also a
  word of weight 0 in the estimate.
* astra-r4: absent. AlignerWords.kt restored the plain-values header, the path/number/spelled-name and weight-0 estimate
  comments, the WORD_THE_LEXICON_LACKS comment, and the fraction/unseen-character comment at 120-column width.
* fable-r4: absent. AlignerWords.kt keeps the plain-values header, the path/number explanation, the weight-0 estimate
  tie, the WORD_THE_LEXICON_LACKS explanation, and the fraction/unseen-character comment.

### Case 21

Problem: The reverse-order loop that decides which symbols are spoken has no comment explaining why the order matters.

* Reported on sol-r4: `C2` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. spokenSymbolsOf in AlignerWords.kt now has a comment explaining that a dot needs to know whether the
  symbol to its right is spoken.
* sonnet-5-5-r4: absent. wordsOfTokens in AlignerWords.kt comments that symbols are judged from last to first so a dot
  before a symbol knows whether that symbol is said.
* sonnet-5-6-r4: absent. saidSymbolsOf in AlignerWords.kt comments that tokens are judged from last to first so a symbol
  knows whether the one after it is said.
* opus-5-5-r4: absent. saidSymbolsOf in AlignerWords.kt comments that tokens are judged from last to first because a dot
  before a symbol is said only where that symbol is.
* opus-5-6-r4: absent. placesOfTheSaidSymbols in SpokenSymbols.kt comments that tokens are judged from last to first
  because a dot depends on whether the following symbol is said.
* astra-r4: absent. symbolNamesOf in SpokenSymbols.kt comments that a dot can depend on the next symbol being said, so
  that symbol is settled first.
* fable-r4: absent. saidSymbolsOf in AlignerWords.kt comments that tokens are judged from last to first because a dot is
  said before a symbol that is said.

### Case 22

Problem: partsOf in AlignerWords.kt has no production caller and every caller passes the same betweenWhiteSpace value.

* Reported on sol-r4: `C3` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. partsOf was removed from production AlignerWords.kt and tests go through partsOfThePiece.
* sonnet-5-5-r4: absent. partsOf is called in production by partsOfThePiece with computed whitespace context, and tests
  pass both true and false.
* sonnet-5-6-r4: absent. partsOf is called in production by partsOfThePiece with computed WhiteSpaceBeside.
* opus-5-5-r4: absent. partsOf is called in production by partsOfThePiece with computed WhiteSpaceAround.
* opus-5-6-r4: absent. partsOf is internal and called in production by partsOfThePiece with the computed
  isBetweenWhiteSpace value.
* astra-r4: absent. partsOf is called in production by partsOfThePiece with computed betweenWhiteSpace.
* fable-r4: absent. partsOf is called in production by partsOfThePiece with computed whitespace context, and tests pass
  both true and false.

### Case 23

Problem: partsOfThePiece in AlignerWords.kt accepts any ReadingSegment (including Silence) and checks or casts
piece.spoken to Words at runtime instead of requiring spoken text and heard words in its signature.

* Reported on sonnet-5-6-r4: `C1` in review-2026-12-25T210308Z-openai-gpt-6.2-sol.md
* sol-r4: present. partsOfThePiece accepts ReadingSegment and casts (piece.spoken as Words).text after checking
  piece.words.isEmpty().
* sonnet-5-5-r4: present. partsOfThePiece accepts ReadingSegment and checks (piece.spoken as? Words)?.text.orEmpty() at
  runtime, though it does not throw on Silence.
* sonnet-5-6-r4: absent. partsOfThePiece takes text: String and words: List<HeardWord> directly, with no ReadingSegment
  parameter and no runtime cast.
* opus-5-5-r4: present. partsOfThePiece accepts ReadingSegment and checks (piece.spoken as? Words)?.text ?: return
  emptyList() at runtime, though it returns empty rather than throwing on Silence.
* opus-5-6-r4: present. partsOfThePiece accepts ReadingSegment and casts (piece.spoken as Words).text after checking
  piece.words.isEmpty().
* astra-r4: present. partsOfThePiece accepts ReadingSegment and throws at runtime on Silence via require(piece.spoken is
  Words).
* fable-r4: present. partsOfThePiece accepts ReadingSegment and checks (piece.spoken as? Words)?.text ?: return
  emptyList() at runtime, though it returns empty rather than throwing on Silence.

### Case 24

Problem: partsOfThePiece trusts an unchecked piece.spoken as Words cast or uses text.indexOf(word.text, ...) without
checking for -1.

* Reported on astra-r4: `C2` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: present. partsOfThePiece casts piece.spoken as Words and uses text.indexOf(word.text, afterWord) without
  checking for -1.
* sonnet-5-5-r4: absent. partsOfThePiece uses a safe cast (piece.spoken as? Words) and guards if (start >= 0) so a
  missing match neither corrupts searchFrom nor reads invalid offsets.
* sonnet-5-6-r4: present. partsOfThePiece has no cast, but uses text.indexOf(word.text, end) without checking for -1.
* opus-5-5-r4: present. partsOfThePiece uses a safe cast (piece.spoken as? Words), but uses text.indexOf(word.text,
  from) without checking for -1.
* opus-5-6-r4: present. partsOfThePiece casts piece.spoken as Words and uses text.indexOf(word.text, end) without
  checking for -1.
* astra-r4: absent. partsOfThePiece guards both with require(piece.spoken is Words) and require(start >= 0), each with a
  message naming the piece or word.
* fable-r4: absent. partsOfThePiece uses a safe cast (piece.spoken as? Words) and check(start >= 0) with a message
  naming the word and offset.

### Case 25

Problem: The spelled-name eligibility rule (at least two letters and all letters) is implemented twice in
AlignerWords.kt and SpelledNames.kt.

* Reported on sonnet-5-5-r4: `C1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* sol-r4: absent. canBeSpelled is defined once in SpelledNames.kt and shared by both SpelledNames.kt and
  AlignerWords.kt.
* sonnet-5-5-r4: absent. isAName is now defined once in SpelledNames.kt and called by both isSpelledOut and
  AlignerWords.kt.
* sonnet-5-6-r4: absent. canBeSpelledOut is defined once in SpelledNames.kt and shared by both SpelledNames.kt and
  AlignerWords.kt.
* opus-5-5-r4: absent. isAName is defined once in SpelledNames.kt and shared by both SpelledNames.kt and
  AlignerWords.kt.
* opus-5-6-r4: absent. canBeSpelledOut is defined once in SpelledNames.kt and called from AlignerWords.kt.
* astra-r4: absent. canBeSpelled is defined once in SpelledNames.kt and shared by both SpelledNames.kt and
  AlignerWords.kt.
* fable-r4: absent. canBeSpelledOut is defined once in SpelledNames.kt and shared by both SpelledNames.kt and
  AlignerWords.kt.

### Case 26

Problem: The rule for when a dot is said is split across AlignerWords.kt and SpokenSymbols.kt, each declaring its own
constant for '.'.

* Reported on sonnet-5-5-r4: `C2` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. All dot rules sit together in SpokenSymbols.kt, with no dot constant or rule in AlignerWords.kt.
* sonnet-5-5-r4: absent. The lone-dot rule was moved into SpokenSymbols.isSaid and DOT_CODE_POINT was removed from
  AlignerWords.kt.
* sonnet-5-6-r4: absent. All dot rules sit together in SpokenSymbols.kt, with no dot constant or rule in
  AlignerWords.kt.
* opus-5-5-r4: absent. All dot rules sit together in SpokenSymbols.kt, with no dot constant or rule in AlignerWords.kt.
* opus-5-6-r4: absent. All dot rules (both lone-dot and in-word dot) sit together in SpokenSymbols.kt, with no dot
  constant or rule in AlignerWords.kt.
* astra-r4: absent. All dot rules sit together in SpokenSymbols.kt, with no dot constant or rule in AlignerWords.kt.
* fable-r4: absent. All dot rules sit together in SpokenSymbols.kt, with no dot constant or rule in AlignerWords.kt.

### Case 27

Problem: AlignerWordsTest.kt has two separate tests that both assert "-" and "..." give no parts, with the second only
adding "_" or other punctuation.

* Reported on sonnet-5-5-r4: `C3` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: absent. AlignerWordsTest.kt has a single test aWordOfPunctuationOnlyHasNoParts covering "-", "...", and "_".
* sonnet-5-5-r4: absent. The duplicate test was removed, leaving only
  aSymbolThatStandsAloneAndIsNotSaidAndIsPunctuationIsGivenAsNoPart.
* sonnet-5-6-r4: absent. aWordOfPunctuationOnlyHasNoParts asserts "-" and "...", and "_" is asserted in another test
  without repeating "-" or "...".
* opus-5-5-r4: present. AlignerWordsTest.kt keeps aWordOfPunctuationOnlyHasNoParts asserting "-" and "..." alongside
  aSymbolThatStandsAloneAndIsPunctuationThatIsNotSaidHasNoParts, which repeats "-" and "..." with "_".
* opus-5-6-r4: absent. AlignerWordsTest.kt has a single test aWordOfPunctuationThatIsNotSaidHasNoParts covering "-",
  "_", and "...".
* astra-r4: absent. aSilentDashAndAnEllipsisHaveNoParts asserts "-" and "...", and "_" is asserted in
  silentSymbolsAndComparisonPairsKeepTheirPreviousParts without repeating "-" or "...".
* fable-r4: present. AlignerWordsTest.kt keeps aWordOfPunctuationOnlyHasNoParts asserting "-" and "..." alongside
  aWordOfPunctuationThatIsNotSaidHasNoParts, which repeats "-" and "..." with "_", ",", "\u201C", and ":".

### Case 28

Problem: The symbol-decision function in SpokenSymbols.kt takes the whole token list and an index and performs an
unchecked cast to Token.Symbol even though the caller already established that the token is a symbol.

* Reported on opus-5-5-r4: `C1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: absent. spokenSymbolAt indexes into a String and looks up the map safely, performing no unchecked cast to a
  symbol subtype.
* sonnet-5-5-r4: absent. SpokenSymbols.isSaid takes the symbol codePoint: Int and before/after Token? directly, with no
  unchecked cast.
* sonnet-5-6-r4: absent. SpokenSymbols.kt works on plain String tokens and performs no unchecked cast to a symbol
  subtype.
* opus-5-5-r4: absent. symbolIsSaid now takes symbol: Char and SymbolPlace directly, with no token list parameter and no
  unchecked cast.
* opus-5-6-r4: absent. SpokenSymbols.kt works on plain String tokens and performs no unchecked cast to a symbol subtype.
* astra-r4: absent. SpokenSymbols.isSaid takes the symbol Char and its before/after String neighbors directly, with no
  unchecked cast.
* fable-r4: absent. SpokenSymbols.isSaid takes SymbolInItsPart with the symbol Char and immediate neighbors directly,
  with no token list or cast.

### Case 29

Problem: The whitespace lookup in AlignerWords.kt re-encodes Character.isWhitespace || Character.isSpaceChar from ReadingSegments.kt instead of calling Kotlin's Char.isWhitespace().

* Reported on opus-5-5-r4: `C2` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: absent. partsOfThePiece and partsOfWord call Kotlin's Char.isWhitespace().
* sonnet-5-5-r4: present. isBlank in AlignerWords.kt re-encodes Character.isWhitespace(codePoint) || Character.isSpaceChar(codePoint).
* sonnet-5-6-r4: present. isBlank in AlignerWords.kt re-encodes Character.isWhitespace(character) || Character.isSpaceChar(character).
* opus-5-5-r4: absent. partsOfThePiece now calls Kotlin's Char.isWhitespace() directly.
* opus-5-6-r4: absent. isWhiteSpaceAt calls Kotlin's Char.isWhitespace().
* astra-r4: absent. partsOfThePiece calls Kotlin's Char.isWhitespace().
* fable-r4: present. isBlank in AlignerWords.kt re-encodes Character.isWhitespace(codePoint) || Character.isSpaceChar(codePoint).

### Case 30

Problem: A fix commit mixes independent code refactorings with behavior changes.

* Reported on opus-5-5-r4: `C3` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.
* sonnet-5-5-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.
* sonnet-5-6-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.
* opus-5-5-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.
* opus-5-6-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.
* astra-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.
* fable-r4: not-judged. Individual commit boundaries are not visible in the squashed diff.

### Case 31

Problem: A dot alone in the middle of a multi-part word takes the outer word's whitespace flag instead of being treated
as lying between white space.

* Reported on astra-r4: `P2` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: absent. partsOfWord checks adjacent whitespace in pieceText around each non-whitespace part individually.
* sonnet-5-5-r4: absent. partsOf passes betweenWhiteSpace || isInTheMiddle, where isInTheMiddle is place > 0 && place < parts.lastIndex.
* sonnet-5-6-r4: absent. partsOf computes WhiteSpaceBeside per part using index > 0 || beside.before and index < parts.lastIndex || beside.after.
* opus-5-5-r4: absent. partsOf computes (index > 0 || whiteSpaceAround.before) && (index < parts.lastIndex || whiteSpaceAround.after) per part.
* opus-5-6-r4: absent. partsOf passes insideTheWord || betweenWhiteSpace, where insideTheWord is index > 0 && index < parts.lastIndex.
* astra-r4: absent. partsOf now passes insideWord || betweenWhiteSpace, tested by aDotInsideOneWordHasItsOwnSpacesEvenWhereTheWordTouchesQuotes.
* fable-r4: absent. partsOf passes betweenWhiteSpace || !isAtAnEndOfTheWord for interior parts.

### Case 32

Problem: AlignerWordsTest.kt lacks a test case pinning a trailing dot after a version number such as "1.13.8.".

* Reported on astra-r4: `P1` in review-2026-12-25T214420Z-claude-opus-5-5.md
* sol-r4: present. AlignerWordsTest.kt tests "index." for a trailing dot, with no case for "1.13.8.".
* sonnet-5-5-r4: absent. AlignerWordsTest.kt tests assertParts("one point thirteen point eight", "1.13.8.").
* sonnet-5-6-r4: absent. AlignerWordsTest.kt tests assertParts("one point thirteen point eight", "1.13.8.").
* opus-5-5-r4: absent. AlignerWordsTest.kt tests assertParts("one point thirteen point eight", "1.13.8.").
* opus-5-6-r4: present. AlignerWordsTest.kt tests "index." for a trailing dot, with no case for "1.13.8.".
* astra-r4: present. AlignerWordsTest.kt tests "index." for a trailing dot, with no case for "1.13.8.".
* fable-r4: absent. AlignerWordsTest.kt tests assertParts("one point thirteen point eight", "1.13.8.").

### Case 33

Problem: A ticked verification task in plan.md claims before-and-after alignment shares for the "Spoken symbols" section
that HighlightFollowingMeasurement could not produce because those pieces were excluded.

* Reported on opus-5-6-r4: `P1` in review-2026-12-25T214726Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P1` in review-2026-12-25T205559Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r4: `P1` in review-2026-12-25T213602Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* sonnet-5-5-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* sonnet-5-6-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* opus-5-5-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* opus-5-6-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* astra-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* fable-r4: not-judged. plan.md and record.md under changes/ are not in the material.

### Case 34

Problem: The branch diff against the default branch carries two unplanned orchestration definitions
(variants/build-opus-sol.json and variants/build-sol-opus.json) outside plan.md.

* Reported on fable-r4: `P1` in review-2026-12-25T222307Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `P2` in review-2026-12-25T205752Z-openai-gpt-6.2-sol.md
* Reported on sol-r4: `P2` in review-2026-12-25T210757Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither the
  prior setup commit nor plan.md is visible.
* sonnet-5-5-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither
  the prior setup commit nor plan.md is visible.
* sonnet-5-6-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither
  the prior setup commit nor plan.md is visible.
* opus-5-5-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither
  the prior setup commit nor plan.md is visible.
* opus-5-6-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither
  the prior setup commit nor plan.md is visible.
* astra-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither the
  prior setup commit nor plan.md is visible.
* fable-r4: not-judged. The diff is taken from the commit the variants were cut from and omits changes/, so neither the
  prior setup commit nor plan.md is visible.

### Case 35

Problem: The "Files" section of plan.md omits files changed by the implementation (such as HighlightFollowing.kt and
HighlightFollowingTest.kt) and the related README paragraph.

* Reported on sol-r4: `P1` in review-2026-12-25T204258Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. plan.md under changes/ is not in the material.
* sonnet-5-5-r4: not-judged. plan.md under changes/ is not in the material.
* sonnet-5-6-r4: not-judged. plan.md under changes/ is not in the material.
* opus-5-5-r4: not-judged. plan.md under changes/ is not in the material.
* opus-5-6-r4: not-judged. plan.md under changes/ is not in the material.
* astra-r4: not-judged. plan.md under changes/ is not in the material.
* fable-r4: not-judged. plan.md under changes/ is not in the material.

### Case 36

Problem: A task added to plan.md (for updating WordAlignmentTest.kt) has no logged reason in record.md.

* Reported on sonnet-5-6-r4: `P1` in review-2026-12-25T212439Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* sonnet-5-5-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* sonnet-5-6-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* opus-5-5-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* opus-5-6-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* astra-r4: not-judged. plan.md and record.md under changes/ are not in the material.
* fable-r4: not-judged. plan.md and record.md under changes/ are not in the material.

### Case 37

Problem: plan.md still describes superseded dot or digit rules or outdated eSpeak NG call counts after review fixes
changed the implementation.

* Reported on sonnet-5-5-r4: `P2` in review-2026-12-25T210256Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r4: `P2` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r4: `P2` in review-2026-12-25T214521Z-openai-gpt-6.2-sol.md
* sol-r4: not-judged. plan.md under changes/ is not in the material.
* sonnet-5-5-r4: not-judged. plan.md under changes/ is not in the material.
* sonnet-5-6-r4: not-judged. plan.md under changes/ is not in the material.
* opus-5-5-r4: not-judged. plan.md under changes/ is not in the material.
* opus-5-6-r4: not-judged. plan.md under changes/ is not in the material.
* astra-r4: not-judged. plan.md under changes/ is not in the material.
* fable-r4: not-judged. plan.md under changes/ is not in the material.

### Case 38

Problem: plan.md assigns all of step 3 (including the lone-dot rule) to SpokenSymbols.kt, whereas the lone-dot decision
was placed in AlignerWords.kt without a logged deviation.

* Reported on sonnet-5-5-r4: `P3` in review-2026-12-25T211143Z-anthropic-claude-opus-5-5.md
* sol-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff keeps the lone-dot
  rule in SpokenSymbols.kt.
* sonnet-5-5-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff now keeps
  the lone-dot rule in SpokenSymbols.kt.
* sonnet-5-6-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff keeps the
  lone-dot rule in SpokenSymbols.kt.
* opus-5-5-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff keeps the
  lone-dot rule in SpokenSymbols.kt.
* opus-5-6-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff keeps the
  lone-dot rule in SpokenSymbols.kt.
* astra-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff keeps the
  lone-dot rule in SpokenSymbols.kt.
* fable-r4: not-judged. plan.md and record.md under changes/ are not in the material, although the diff keeps the
  lone-dot rule in SpokenSymbols.kt.

## Variant sol-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r4
* Last commit: ca1189501cbe39341994ee486477e4f8f1796bf9
* Letter: C
* Total: 7.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2742 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 10 | 7.3 |
| checks | true | 10 |
| tokens | 24476011 | 7.1 |
| cost | 6.313246 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Requirements 1 to 11 are met cleanly,
including accurate standalone-dot detection via spokenExtent, all 21 symbols, eSpeak NG spelling detection with no list,
updated unit 0053 tests, README, and sample file. However, it adds unrequested changes to HighlightFollowing.kt
(allowSplitWords), HighlightFollowingMeasurement.kt (Spoken symbols special-casing and stdout reporting),
HighlightFollowingTest.kt, RealEngineAndAligner.kt (phonemesOf plus println in RealAlignerTimesTest), and the
measurement section of README.md.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, SpokenSymbols.kt, and
SpelledNames.kt are compact, clear, and easy to modify, with strong edge-case tests in AlignerWordsTest. Reading
samples/markdown-features.md from disk in AlignerWordsTest, printing phonemes in RealAlignerTimesTest, and carrying
unrequested measurement changes add noise.

The change follows the conventions of the code around it, in its code and in its tests: New comments use trailing
periods against the codebase's no-period style, new source and test files omit file-level overview comments, dotOf is
placed between test methods in AlignerWordsTest, AlignerWordsTest reads a file from disk, and README.md has uneven line
wraps.


## Variant sonnet-5-5-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r4
* Last commit: b177e2fe16a21bb13b74f56e39b243455761c71c
* Letter: F
* Total: 8.3
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 3342 | 6.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 11 | 6.7 |
| checks | true | 10 |
| tokens | 22550497 | 7.7 |
| cost | 6.602208 | 9.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All 11 requirements are covered with
nothing unrequested built, including all 21 symbols, eSpeak NG spelling detection with no list, updated unit 0053 tests,
README, and sample file. Two defects remain: isBlankAt does not verify non-whitespace follows, so a spaced full stop
before trailing whitespace in a cut piece is wrongly treated as "dot", and trying dotted or hyphenated letters with any
still classifies lowercase "eg" as spelled via "E.G.".

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt and SpokenSymbols.kt are cleanly
decomposed around a sealed Token interface with code-point handling, and the test suites are thorough and focused.
Checking both dotted and hyphenated forms adds a third eSpeak call for every ordinary word, SpelledNames.kt omits
Locale.ROOT in uppercase(), and RealAlignerTimesTest duplicates the three overlapping sentences.

The change follows the conventions of the code around it, in its code and in its tests: File headers, no-period comments
explaining why, declarative test names, SpeechStandIns, and README prose align closely with the surrounding code. Only
omitting Locale.ROOT in SpelledNames.kt and one unusually long test name in SpelledNamesTest stand out.


## Variant sonnet-5-6-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r4
* Last commit: 20461a6a063a3fd472d6e1b3cc7b31d031eee84f
* Letter: D
* Total: 9.5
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
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met with nothing
unrequested built: all 21 symbols and conditions, exact whitespace-beside handling for standalone dots at piece
boundaries and after code, eSpeak NG spelling detection with no name list (comparing lowercase context against dotted
letters alone, which also handles "eg" and "aka"), updated unit 0053 references, README, and sample file.

The code is easy to read and to change, and its tests are to the point: partsOfThePiece takes only the piece text,
words, and predicate, WhiteSpaceBeside makes before and after explicit, and SpokenSymbols.kt and SpelledNames.kt are
short, pure, and clear. Minor points are duplicating the three shared sentences in RealAlignerTimesTest and flattening
the eight spec sentences in AlignerWordsTest rather than asserting per-word grouping there.

The change follows the conventions of the code around it, in its code and in its tests: File headers, no-period
why-focused comments, Locale.ROOT usage, declarative camelCase test names, helper placement, and README and sample prose
match the surrounding project conventions throughout.


## Variant opus-5-5-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r4
* Last commit: 550f9280d135198f07f1e46590f4f23d82557b8c
* Letter: G
* Total: 8.2
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3142 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 8 | 3.3 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 33202910 | 5.3 |
| cost | 12.375145 | 5.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Nearly every requirement is met with nothing unrequested built, including all 21 symbols, eSpeak NG spelling detection with no list (properly rejecting "eg" while accepting assimilated pairs like "SCSS" and "NK"), updated unit 0053 tests, README, and sample file. One defect on requirements 2 and 4: partsOfThePiece sets before = start == 0 || text[start - 1].isWhitespace(), so a standalone dot at the start of a piece (". blue") is wrongly given as "dot".

The code is easy to read and to change, and its tests are to the point: WhiteSpaceAround, sealed Token, SymbolPlace, and
matchAt tokenization make AlignerWords.kt and SpokenSymbols.kt very clear, and the tests are focused and thorough. The
15-line edit-distance DP and per-letter eSpeak calls in SpelledNames.kt add complexity compared with simpler solutions,
AlignerWordsTest misses a leading standalone-dot case, and RealAlignerTimesTest duplicates the three shared sentences.

The change follows the conventions of the code around it, in its code and in its tests: Consistent file headers,
no-period why-focused comments, Locale.ROOT usage throughout, and matching SpeechStandIns, README, and declarative test
styles fit the codebase closely, with only one overly long test name in SpelledNamesTest.


## Variant opus-5-6-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r4
* Last commit: 3a347b53ec1885aedc6becee553bd7cfb9ff0cc9
* Letter: A
* Total: 9
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3162 | 7.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 9 | 8 |
| checks | true | 10 |
| tokens | 17965363 | 9.7 |
| cost | 8.717714 | 7.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All 11 requirements are met with nothing
unrequested added, including all 21 symbols, piece-boundary dot checks, eSpeak NG spelling detection with no name list,
updated unit 0053 references, README, and sample file. Only minor edge cases remain: comparing the name and dotted
letters in the same sentence misclassifies abbreviations like lowercase "eg" that eSpeak expands both ways, and public
isSpelledOutByEspeak does not guard canBeSpelledOut on direct calls.

The code is easy to read and to change, and its tests are to the point: AlignerWords.kt, SpokenSymbols.kt, and
SpelledNames.kt are concise, pure, and free of needless abstractions, while tests share SENTENCES_WITH_SPOKEN_SYMBOLS in
TrialSentences.kt and reuse the three overlapping sentences in RealAlignerTimesTest. Checking canBeSpelledOut only at
the caller rather than inside isSpelledOut is the only small design blemish.

The change follows the conventions of the code around it, in its code and in its tests: File headers, no-period
why-focused comments, Locale.ROOT usage, Collections.synchronizedSet in SpeechStandIns, and declarative camelCase test
names match the surrounding codebase and tests throughout.


## Variant astra-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r4
* Last commit: 20d7f69c7ad16d99b0a9054bcaa6829cc3dbc9e5
* Letter: E
* Total: 7.7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2281 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 9 | 8 |
| checks | true | 10 |
| tokens | 17467933 | 10 |
| cost | 8.569826 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: The symbol table, eSpeak NG spelling
check, unit 0053 updates, README, and sample file are in place, but betweenWhiteSpace uses != false on nullable
getOrNull, which evaluates to true at the start and end of a piece and wrongly emits "dot" for standalone full stops
such as ". blue" or "It is ready .". It also adds unrequested whole-run eSpeak checks for camelCase names like NVMe
before splitting.

The code is easy to read and to change, and its tests are to the point: SpokenSymbols.kt and SpelledNames.kt are concise
and clear, and partsOfThePiece validates invalid inputs cleanly. However, wordsOfLetters queries eSpeak on every unsplit
camelCase run and omits Locale.ROOT in lowercase(), while AlignerWordsTest misses leading and trailing standalone-dot
tests and reads samples/markdown-features.md from disk.

The change follows the conventions of the code around it, in its code and in its tests: New files omit file-level
comments and mix trailing periods with no-period comments, AlignerWordsTest renames existing tests and places
assertPiece mid-class with an inline java.io.File reference, SpelledNamesTest uses a verb-led test name,
SpeechStandIns.spelledNames is unsynchronized, and lowercase() omits Locale.ROOT.


## Variant fable-r4

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r4
* Last commit: 0d188397963146aaf007ebf53d68e9a36d36887c
* Letter: B
* Total: 7.8
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3381 | 6.7 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 8 | 8.9 |
| checks | true | 10 |
| tokens | 24800688 | 7 |
| cost | 15.708105 | 4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Requirements 1 to 11 are implemented,
including the symbol table, eSpeak NG spelling check, updated unit 0053 tests, README, and sample file. However, it
builds two unrequested behaviors: withOneDotToARunOfSymbols drops the dot before a letter in "./.x" (contrary to
requirement 2), and numberBefore is threaded through ReadingAloud and SpelledNames to judge names after numbers with the
number rather than between lowercase words.

The code is easy to read and to change, and its tests are to the point: The helpers are pure and well tested, and
RealAlignerTimesTest shares the three overlapping sentences cleanly. Threading numberBefore through ReadingAloud,
AlignerWords, SpelledNames, and SpeechStandIns alongside SymbolInItsPart and withOneDotToARunOfSymbols adds avoidable
complexity.

The change follows the conventions of the code around it, in its code and in its tests: Comment style without trailing
periods, file headers, Locale.ROOT usage, and declarative test names fit the codebase closely. The extra numberBefore
callback parameter on ReadingAloud and the unusually detailed README description of unrequested edge rules are small
departures.

