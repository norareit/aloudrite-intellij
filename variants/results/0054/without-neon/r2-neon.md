# Scores of 0054-the-word-after-a-spoken-symbol-comes-early

## Ranking

Recommended: fable-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.9 | fable-r2 |
| 2 | 8.8 | opus-5-5-r2, opus-5-6-r2 |
| 4 | 8.6 | sonnet-5-6-r2 |
| 5 | 7.8 | astra-r2 |
| 6 | 7.4 | sonnet-5-5-r2 |
| 7 | 7 | sol-r2 |

## Without each criterion

* Without `time`: opus-5-5-r2, fable-r2 (differs from the recommended)
* Without `review-rounds`: fable-r2
* Without `open-findings`: opus-5-5-r2, opus-5-6-r2 (differs from the recommended)
* Without `checks`: fable-r2
* Without `tokens`: fable-r2
* Without `cost`: fable-r2
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: opus-5-6-r2 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: fable-r2
* Without `The change follows the conventions of the code around it, in its code and in its tests`: fable-r2

## What was scored

* Unit: 0054-the-word-after-a-spoken-symbol-comes-early
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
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
| 1 | yes | opus-5-6-r2, fable-r2, astra-r2, opus-5-5-r2, sol-r2, sonnet-5-6-r2, sonnet-5-5-r2 | sol-r2 |
| 2 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 3 | no | opus-5-6-r2, fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, astra-r2, fable-r2 |
| 4 | yes | sol-r2 | sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 5 | yes | sol-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 6 | yes | astra-r2, sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 7 | yes | astra-r2, sol-r2, sonnet-5-5-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 8 | yes | astra-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 9 | yes | astra-r2, sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, fable-r2 |
| 10 | yes | fable-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 11 | yes | sonnet-5-6-r2 | - |
| 12 | no | sonnet-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, astra-r2, fable-r2 |
| 13 | yes | sonnet-5-5-r2 | sol-r2, astra-r2 |
| 14 | yes | opus-5-6-r2, fable-r2, opus-5-5-r2, sonnet-5-6-r2, sonnet-5-5-r2 | - |
| 15 | no | fable-r2 | - |
| 16 | no | opus-5-5-r2 | - |
| 17 | no | sol-r2 | - |
| 18 | no | sonnet-5-5-r2 | - |
| 19 | no | sonnet-5-5-r2 | - |
| 20 | no | fable-r2 | - |
| 21 | yes | fable-r2, opus-5-5-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-6-r2, astra-r2 |
| 22 | yes | fable-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2 |
| 23 | yes | astra-r2, sol-r2 | opus-5-6-r2 |
| 24 | no | opus-5-5-r2 | sonnet-5-5-r2 |
| 25 | yes | astra-r2 | - |
| 26 | no | astra-r2 | - |
| 27 | no | astra-r2 | sol-r2, astra-r2 |
| 28 | yes | sonnet-5-5-r2 | - |
| 29 | yes | sonnet-5-5-r2 | - |
| 30 | no | sonnet-5-5-r2 | - |
| 31 | no | sonnet-5-5-r2 | - |

### Case 1

Problem: A spaced sentence-ending full stop at the end of a piece, with or without trailing white space, is given to the
aligner as "dot".

* Reported on opus-5-6-r2: `S1` in review-2026-12-25T132202Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `S1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* Reported on astra-r2: `S3` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-25T131941Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* sol-r2: present. partsOfThePiece checks only text.getOrNull(end)?.isWhitespace() == true; while a bare piece edge is
  rejected, a spaced full stop followed by another sentence leaves trailing white space in the first piece and still
  gets "dot".
* sonnet-5-5-r2: absent. partsOfThePiece requires from < endOfTheWords && isBlank(text[from]), where endOfTheWords
  excludes trailing blanks, so a terminal full stop gets no part.
* sonnet-5-6-r2: absent. partsOfThePiece uses isFollowedByMoreText(text, end), which requires a non-blank character
  after the trailing white space, so a terminal full stop gets no part.
* opus-5-5-r2: absent. partsOfThePiece uses isWhiteSpaceWithMoreBeyond(text, end, step = 1), which returns false when
  only white space or the end of the piece follows the full stop.
* opus-5-6-r2: absent. partsOfThePiece suppresses a standalone dot when it is the last word of the piece unless followed
  by a no-break space, so terminal full stops with or without trailing ordinary white space get no part.
* astra-r2: absent. partsOfThePiece requires end < lastNonblank and text[end].isWhitespace(), so a standalone full stop
  at the end of a piece gets no part even when trailing white space remains.
* fable-r2: absent. partsOfThePiece requires real white space on both sides and number < piece.words.lastIndex, so a
  standalone full stop at the end of a piece gets no part with or without trailing white space.

### Case 2

Problem: A spoken standalone dot between non-breaking spaces at the end of a piece (as in
`The stop is&nbsp;.&nbsp;next.`) is dropped instead of given as "dot".

* Reported on opus-5-6-r2: `S2` in review-2026-12-25T133041Z-openai-gpt-6.2-sol.md
* sol-r2: absent. partsOfThePiece checks text.getOrNull(start - 1)?.isWhitespace() == true and
  text.getOrNull(end)?.isWhitespace() == true, both of which are true for no-break spaces, so the dot still gets "dot".
* sonnet-5-5-r2: present. endOfTheWords skips no-break spaces via isBlank and requires from < endOfTheWords, so a dot
  followed only by a no-break space at the end of a piece gets no part.
* sonnet-5-6-r2: present. isFollowedByMoreText counts no-break space as blank via Character.isSpaceChar and requires a
  non-blank character after it, so a dot at the end of a piece before a no-break space gets no part.
* opus-5-5-r2: present. isWhiteSpaceWithMoreBeyond treats no-break space as blank via isWhiteSpace and requires a
  non-blank character beyond it, so a dot followed only by a no-break space at the end of a piece gets no part.
* opus-5-6-r2: absent. partsOfThePiece uses isNoBreakSpace(text, end) for the last word of a piece, keeping "dot" when a
  no-break space follows it.
* astra-r2: present. partsOfThePiece treats no-break space as white space in lastNonblank and requires end <
  lastNonblank, so a standalone dot followed only by a no-break space at the end of a piece gets no part.
* fable-r2: present. partsOfThePiece unconditionally requires number < piece.words.lastIndex, so a standalone dot that
  is the last word of its piece before a trailing no-break space gets no part.

### Case 3

Problem: An ellipsis joined to the next word (such as `Well...maybe` or `Wait...what`) is given spoken "dot" word(s)
that the voice does not say.

* Reported on opus-5-6-r2: `S3` in review-2026-12-25T134000Z-anthropic-claude-opus-5-5.md
* Reported on fable-r2: `S3` in review-2026-12-25T143010Z-claude-opus-5-5.md
* sol-r2: present. next != '.' suppresses the first two dots of an ellipsis, but the final dot before a letter still
  produces "dot" (`well dot maybe`) when the voice says none.
* sonnet-5-5-r2: present. after == "." -> false suppresses the first two dots of an ellipsis, but the final dot before a
  letter still produces "dot" (`well dot maybe`) when the voice says none.
* sonnet-5-6-r2: present. TOKEN splits each dot separately and isSaid propagates isSymbolAfterSaid through all three
  dots before a letter, giving three "dot" words.
* opus-5-5-r2: present. tokensOf splits each dot into its own symbol token and isDotSaid propagates afterIsSaid through
  all three dots before a letter, giving three "dot" words.
* opus-5-6-r2: absent. TOKEN matches runs of three or more dots as PartToken.Ellipsis, which produces no words.
* astra-r2: present. TOKEN splits each dot separately and spokenSymbols propagates nextIsSaid through all three dots
  before a letter, giving three "dot" words.
* fable-r2: present. TOKEN splits each dot separately and isDotSaid marks a dot said before a letter or another said
  symbol, giving three "dot" words for `Well...maybe`.

### Case 4

Problem: A dot before another dot in a relative path such as `../` is given an extra "dot" word that the voice does not
say.

* Reported on sol-r2: `S2` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* sol-r2: absent. spokenSymbolWordsAt checks next != '.' for dots, so `../` gives only one "dot" (`dot slash`).
* sonnet-5-5-r2: absent. isADotSaid returns false when after == ".", so `../` gives only one "dot" (`dot slash`).
* sonnet-5-6-r2: present. isSaid returns true whenever isSymbolAfterSaid is true, so both dots of `../` are given as
  "dot", producing `dot dot slash`.
* opus-5-5-r2: present. isDotSaid returns true whenever afterIsSaid is true, so both dots of `../` are given as "dot",
  producing `dot dot slash`.
* opus-5-6-r2: present. Ellipsis matches only three or more dots, so `..` in `../` becomes two dot tokens and
  isTheNextSaid marks both as said, giving `dot dot slash`.
* astra-r2: present. isSaid returns true whenever nextIsSaid is true, so both dots of `../` are given as "dot",
  producing `dot dot slash`.
* fable-r2: present. isDotSaid returns true whenever isAfterSaid is true, so both dots of `../` are given as "dot",
  producing `dot dot slash`.

### Case 5

Problem: Consecutive parent-directory components such as `../../` are given more than one "dot" when the voice says only
one "dot" and two slashes.

* Reported on sol-r2: `S2` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* sol-r2: present. next != '.' collapses only adjacent dots within a single component, so `../../` still produces two
  "dot" words (`dot slash dot slash`).
* sonnet-5-5-r2: present. after == "." -> false collapses only adjacent dots within a single component, so `../../`
  still produces two "dot" words (`dot slash dot slash`).
* sonnet-5-6-r2: present. Both dots of each `../` component are marked said, giving four "dot" words for `../../`.
* opus-5-5-r2: present. Both dots of each `../` component are marked said, giving four "dot" words for `../../`.
* opus-5-6-r2: present. Both dots of each `../` component are marked said, giving four "dot" words for `../../`.
* astra-r2: present. Both dots of each `../` component are marked said, giving four "dot" words for `../../`.
* fable-r2: present. Both dots of each `../` component are marked said, giving four "dot" words for `../../`.

### Case 6

Problem: An exclamation mark before a non-ASCII decimal digit in the Basic Multilingual Plane (such as `!١`, `!٢`, or
`!４`) loses its spoken name "exclamation".

* Reported on astra-r2: `S4` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S3` in review-2026-12-25T135713Z-openai-gpt-6.2-sol.md
* sol-r2: absent. spokenSymbolWordsAt checks next?.isLetterOrDigit() == true, which matches BMP non-ASCII decimal digits
  and emits "exclamation".
* sonnet-5-5-r2: present. isSaid checks it.isLetter() || it.isADigit() where isADigit only accepts ASCII '0'..'9', dropping `!` before non-ASCII digits.
* sonnet-5-6-r2: present. isSaid checks isRunOfLetters(after) || isNumber(after) where isNumber only accepts ASCII '0'..'9', dropping `!` before non-ASCII digits.
* opus-5-5-r2: present. isSaid checks Character.isLetter(after.codePointAt(0)) || after.first() in '0'..'9', excluding non-ASCII decimal digits.
* opus-5-6-r2: present. TOKEN only classifies ASCII [0-9] as PartToken.Digits and isSaid checks after is PartToken.Letters || after is PartToken.Digits, dropping `!` before non-ASCII digits.
* astra-r2: absent. isSaid checks after.firstOrNull()?.isLetterOrDigit() == true, which matches BMP non-ASCII decimal
  digits and emits "exclamation".
* fable-r2: present. isSymbolSaid checks after.first().isLetter() || isAsciiDigit(after.first()) with only '0'..'9', dropping `!` before non-ASCII digits.

### Case 7

Problem: An exclamation mark before a supplementary-plane letter or decimal digit (above U+FFFF, such as `!𝟜`, `!𝟚`,
or `!𝐀`) loses its spoken name "exclamation" because the segmenter places that character in its own word.

* Reported on astra-r2: `S4` in review-2026-12-25T134735Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S3` in review-2026-12-25T140540Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S2` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: present. partsOfThePiece only checks white space around a word and spokenSymbolWordsAt only sees characters
  inside one word, so `!` is dropped before a supplementary letter or digit.
* sonnet-5-5-r2: present. partsOfThePiece passes only BetweenWhiteSpace, not the following code point in the piece, so
  `!` sees after == null and is dropped before a supplementary letter or digit.
* sonnet-5-6-r2: present. partsOfThePiece does not pass the next code point across word boundaries, so `!` sees no
  following token within its own word and is dropped before a supplementary letter or digit.
* opus-5-5-r2: present. partsOfThePiece does not pass the next code point in the piece across word boundaries, so `!`
  sees after == null and is dropped before a supplementary letter or digit.
* opus-5-6-r2: present. partsOfThePiece does not pass the next code point in the piece across word boundaries, so `!`
  only inspects tokens within its own word and is dropped before a supplementary letter or digit.
* astra-r2: present. partsOfThePiece only inspects tokens within the current HeardWord, so `!` never sees an adjacent
  supplementary-plane letter or digit placed in the next word.
* fable-r2: present. partsOfThePiece does not pass the next code point in the piece across word boundaries, so `!` only
  inspects tokens within its own word and is dropped before a supplementary letter or digit.

### Case 8

Problem: The plural of a spelled name (such as `APIs`, `URLs`, `PRs`, `CPUs`, `SDKs`, or `PDFs`) is given as a single
word instead of its letters.

* Reported on astra-r2: `S1` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* sol-r2: present. isSpelledOut compares only the full name against all its dotted letters (ending in `S.`), with no
  plural-ending check, so plurals of spelled names return false.
* sonnet-5-5-r2: present. isSpelledOut compares only the full name against all its dotted letters (ending in `S.`), with
  no plural-ending check, so plurals of spelled names return false.
* sonnet-5-6-r2: present. isSpelledOut compares only the full name against all its dotted letters (ending in `S.`), with
  no plural-ending check, so plurals of spelled names return false.
* opus-5-5-r2: present. isSpelledOut compares only the full name against all its dotted letters (ending in `S.`), with
  no plural-ending check, so plurals of spelled names return false.
* opus-5-6-r2: present. isSpelledOut compares only the full name against all its dotted letters (ending in `S.`), with
  no plural-ending check, so plurals of spelled names return false.
* astra-r2: absent. isSpelledOut checks uppercase stems followed by lowercase `s` against the dotted stem with plural
  endings (`s`, `z`, `ɪz`, `ᵻz`) or silent `s`, giving plurals of spelled names as their letters.
* fable-r2: present. isSpelledOut compares only the full name against all its dotted letters (ending in `S.`), with no
  plural-ending check, so plurals of spelled names return false.

### Case 9

Problem: A mixed-case name that the voice spells in full (such as `NVMe`) is split at its capital boundary before the
spelling check, so it is not given as all its letters.

* Reported on astra-r2: `S2` in review-2026-12-25T133940Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* sol-r2: present. wordsOfRun splits run on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so `NVMe` is checked
  only as its pieces.
* sonnet-5-5-r2: present. wordsOfLetters splits run on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so `NVMe`
  is checked only as its pieces.
* sonnet-5-6-r2: absent. wordsOfLetters checks if (isSpelled(run, isSpelledOut)) return lettersOf(run) before checking
  the split pieces.
* opus-5-5-r2: present. wordsOfLetters splits run on CAPITAL_OF_A_JOINED_NAME before calling isSpelledOut, so `NVMe` is
  checked only as its pieces.
* opus-5-6-r2: present. wordsOf splits a letter token on CAPITAL_OF_A_JOINED_NAME before calling wordsOfName, so `NVMe`
  is checked as `NV` and `Me` instead of as a whole.
* astra-r2: absent. wordsOfLetters checks spelledLetters(run) on the intact letter run before falling back to
  run.split(CAPITAL_OF_A_JOINED_NAME).
* fable-r2: present. wordsOfToken splits a letter token on CAPITAL_OF_A_JOINED_NAME before calling wordsOfName, so
  `NVMe` is checked as `NV` and `Me` instead of as a whole.

### Case 10

Problem: The unit 0053 reference for version `1.13.8` in `RealAlignerTimesTest.kt` uses "one point thirteen point eight"
instead of "one point one three point eight" as the voice says it.

* Reported on fable-r2: `S2` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. RealAlignerTimesTest.kt maps `1.13.8` to "one point one three point eight".
* sonnet-5-5-r2: present. RealAlignerTimesTest.kt does not update the `1.13.8` reference entry, leaving "one point
  thirteen point eight".
* sonnet-5-6-r2: present. RealAlignerTimesTest.kt does not update the `1.13.8` reference entry, leaving "one point
  thirteen point eight".
* opus-5-5-r2: absent. RealAlignerTimesTest.kt maps `1.13.8` to "one point one three point eight".
* opus-5-6-r2: absent. RealAlignerTimesTest.kt maps `1.13.8` to "one point one three point eight".
* astra-r2: absent. RealAlignerTimesTest.kt maps `1.13.8` to "one point one three point eight".
* fable-r2: absent. RealAlignerTimesTest.kt maps `1.13.8` to "one point one three point eight".

### Case 11

Problem: The unit 0053 reference for sentence 2 (`src/main/kotlin/com/ritenoar/aloudrite/core/WordAlignment.kt`) in
`RealAlignerTimesTest.kt` leaves `src` as one word instead of spelling it as "s r c".

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* sol-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".
* sonnet-5-5-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".
* sonnet-5-6-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".
* opus-5-5-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".
* opus-5-6-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".
* astra-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".
* fable-r2: absent. RealAlignerTimesTest.kt starts the sentence 2 reference with "s r c slash".

### Case 12

Problem: A dot standing alone between spaces inside inline code (such as `a . b`, `cp . /tmp`, or `git add . && go`) is
given as "dot" even where the voice does not say it.

* Reported on sonnet-5-6-r2: `S4` in review-2026-12-25T130226Z-anthropic-claude-opus-5-5.md
* sol-r2: present. spokenSymbolWordsAt gives "dot" for any standalone dot between white space, including inline commands
  like `cp . /tmp` and `a . b`.
* sonnet-5-5-r2: present. isADotSaid gives "dot" for any standalone dot between white space before endOfTheWords,
  including inline commands like `cp . /tmp` and `a . b`.
* sonnet-5-6-r2: present. isSaid gives "dot" for any standalone dot between white space with more text after it,
  including inline commands like `cp . /tmp` and `a . b`.
* opus-5-5-r2: present. isDotSaid gives "dot" for any standalone dot between white space with more text beyond it,
  including inline commands like `cp . /tmp` and `a . b`.
* opus-5-6-r2: present. spokenWordsOf gives "dot" for any standalone dot with white space on both sides and another word
  after it, including inline commands like `cp . /tmp` and `a . b`.
* astra-r2: present. isSaid gives "dot" for any standalone dot between white space before the last non-blank character,
  including inline commands like `cp . /tmp` and `a . b`.
* fable-r2: present. isDotSaid gives "dot" for any standalone dot between white space with another word after it,
  including inline commands like `cp . /tmp` and `a . b`.

### Case 13

Problem: The README omits the rule that an exclamation mark is given as "exclamation" before a letter or a digit.

* Reported on sonnet-5-5-r2: `S3` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: present. README.md only lists examples for slash, dot, and dash ('such as ...') and omits the exclamation mark
  rule.
* sonnet-5-5-r2: absent. README.md explicitly states '"exclamation" before a letter or a digit, as in `!important`'.
* sonnet-5-6-r2: absent. README.md explicitly states '"exclamation" before a letter or a digit'.
* opus-5-5-r2: absent. README.md explicitly states '"exclamation" before a letter or a digit'.
* opus-5-6-r2: absent. README.md explicitly states '"exclamation" before a letter or a digit'.
* astra-r2: present. README.md only lists examples for slash, dot, and dash ('such as ...') and omits the exclamation
  mark rule.
* fable-r2: absent. README.md explicitly states '"exclamation" before a letter or a digit'.

### Case 14

Problem: The checked verification task in `plan.md` promises alignment shares or voice-timing measurements for the new
sample section that `record.md` did not produce.

* Reported on opus-5-6-r2: `P1` in review-2026-12-25T132202Z-openai-gpt-6.2-sol.md
* Reported on fable-r2: `P1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `P1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-25T124927Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-5-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.
* sonnet-5-6-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.
* opus-5-5-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.
* opus-5-6-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.
* astra-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.
* fable-r2: not-judged. The unit's plan.md and record.md under changes/ are not included in the diff.

### Case 15

Problem: The diff includes two unplanned variant-definition files (`variants/build-opus-sol.json` and
`variants/build-sol-opus.json`) not covered by the plan.

* Reported on fable-r2: `P2` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The diff does not touch any files under variants/.
* sonnet-5-5-r2: absent. The diff does not touch any files under variants/.
* sonnet-5-6-r2: absent. The diff does not touch any files under variants/.
* opus-5-5-r2: absent. The diff does not touch any files under variants/.
* opus-5-6-r2: absent. The diff does not touch any files under variants/.
* astra-r2: absent. The diff does not touch any files under variants/.
* fable-r2: absent. The diff does not touch any files under variants/.

### Case 16

Problem: A changed test fixture file (`TrialSentences.kt`) is missing from the file list in `plan.md`.

* Reported on opus-5-5-r2: `P2` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The diff does not modify TrialSentences.kt.
* sonnet-5-5-r2: not-applicable. The diff does not modify TrialSentences.kt.
* sonnet-5-6-r2: not-applicable. The diff does not modify TrialSentences.kt.
* opus-5-5-r2: not-judged. The diff modifies TrialSentences.kt, but plan.md under changes/ is not included in the diff.
* opus-5-6-r2: not-applicable. The diff does not modify TrialSentences.kt.
* astra-r2: not-applicable. The diff does not modify TrialSentences.kt.
* fable-r2: not-applicable. The diff does not modify TrialSentences.kt.

### Case 17

Problem: The ticked dot-test task in `plan.md` lists `1.13.8.` as a case, which is missing from the dot test in
`AlignerWordsTest.kt`.

* Reported on sol-r2: `P1` in review-2026-12-25T122735Z-claude-opus-5-5.md
* sol-r2: not-judged. AlignerWordsTest.kt does not include `1.13.8.` in its dot test, and plan.md under changes/ is not
  in the diff to show whether the ticked task still lists it.
* sonnet-5-5-r2: absent. AlignerWordsTest.kt includes the `1.13.8.` test case in its dot test.
* sonnet-5-6-r2: absent. AlignerWordsTest.kt includes the `1.13.8.` test case in its dot test.
* opus-5-5-r2: absent. AlignerWordsTest.kt includes the `1.13.8.` test case in its dot test.
* opus-5-6-r2: not-judged. AlignerWordsTest.kt tests `$12.50.` rather than `1.13.8.`, and plan.md under changes/ is not
  in the diff to show whether `1.13.8.` was listed in a ticked task.
* astra-r2: not-judged. AlignerWordsTest.kt does not include `1.13.8.` in its dot test, and plan.md under changes/ is
  not in the diff to show whether it was listed in a ticked task.
* fable-r2: absent. AlignerWordsTest.kt includes the `1.13.8.` test case in its dot test.

### Case 18

Problem: The missing-word fallback in `partsOfThePiece` and its tests for a missing word and a silence are not reflected
in `plan.md`.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. This implementation does not have a missing-word fallback in partsOfThePiece or tests for a
  missing word and a silence.
* sonnet-5-5-r2: not-judged. The diff contains the missing-word fallback and its tests, but plan.md under changes/ is
  not included in the diff.
* sonnet-5-6-r2: not-applicable. This implementation does not have a missing-word fallback in partsOfThePiece or tests
  for a missing word and a silence.
* opus-5-5-r2: not-applicable. This implementation does not have a missing-word fallback in partsOfThePiece or tests for
  a missing word and a silence.
* opus-5-6-r2: not-applicable. This implementation does not have a missing-word fallback in partsOfThePiece or tests for
  a missing word and a silence.
* astra-r2: not-applicable. This implementation does not have a missing-word fallback in partsOfThePiece or tests for a
  missing word and a silence.
* fable-r2: not-applicable. This implementation does not have a missing-word fallback in partsOfThePiece or tests for a
  missing word and a silence.

### Case 19

Problem: The approach description in `plan.md` contradicts the implementation and the added-work section by still saying
that the end of a piece counts as white space after a word.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `P3` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-5-r2: not-judged. plan.md under changes/ is not included in the diff.
* sonnet-5-6-r2: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-5-r2: not-judged. plan.md under changes/ is not included in the diff.
* opus-5-6-r2: not-judged. plan.md under changes/ is not included in the diff.
* astra-r2: not-judged. plan.md under changes/ is not included in the diff.
* fable-r2: not-judged. plan.md under changes/ is not included in the diff.

### Case 20

Problem: The README conflates the pronunciation of `!=` with `>=` and `<=` as "greater or equal" instead of
distinguishing "not equals".

* Reported on fable-r2: `C1` in review-2026-12-25T140944Z-openai-gpt-6.2-sol.md
* sol-r2: absent. README.md mentions `>=`, `<=` and `!=` without misstating the pronunciation of `!=`.
* sonnet-5-5-r2: absent. README.md explicitly distinguishes "greater or equal" and "not equals".
* sonnet-5-6-r2: absent. README.md mentions `>=`, `<=` and `!=` without misstating the pronunciation of `!=`.
* opus-5-5-r2: absent. README.md mentions `>=`, `<=` and `!=` as said in one breath without misstating the pronunciation
  of `!=`.
* opus-5-6-r2: absent. README.md mentions `>=`, `<=` and `!=` as said in one breath without misstating the pronunciation
  of `!=`.
* astra-r2: absent. README.md mentions `>=`, `<=` and `!=` without misstating the pronunciation of `!=`.
* fable-r2: absent. README.md explicitly distinguishes `>=` as "greater or equal" and `!=` as "not equals".

### Case 21

Problem: What counts as white space around a word in `AlignerWords.kt` duplicates the white-space decision of
`ReadingSegments.kt` instead of sharing one function.

* Reported on fable-r2: `C2` in review-2026-12-25T143010Z-claude-opus-5-5.md
* Reported on opus-5-5-r2: `C2` in review-2026-12-25T132925Z-anthropic-claude-opus-5-5.md
* sol-r2: present. AlignerWords.kt checks Char.isWhitespace() directly without sharing a white-space helper with
  ReadingSegments.kt.
* sonnet-5-5-r2: present. AlignerWords.kt defines isBlank with Character.isWhitespace(character) || Character.isSpaceChar(character) and a comment citing ReadingSegments, duplicating ReadingSegments.wordsOf verbatim.
* sonnet-5-6-r2: present. AlignerWords.kt defines isBlank with Character.isWhitespace(character) || Character.isSpaceChar(character) and a comment citing ReadingSegments, duplicating ReadingSegments.wordsOf verbatim.
* opus-5-5-r2: absent. ReadingSegments.kt extracts internal fun isWhiteSpace(codePoint: Int), which both wordsOf and
  AlignerWords.isBlank call.
* opus-5-6-r2: present. AlignerWords.kt defines its own isBlank using Char.isWhitespace() without sharing a white-space
  helper with ReadingSegments.kt.
* astra-r2: present. AlignerWords.kt checks Char.isWhitespace() directly without sharing a white-space helper with
  ReadingSegments.kt.
* fable-r2: absent. ReadingSegments.kt extracts internal fun isWhiteSpace(codePoint: Int), which both wordsOf and
  AlignerWords.isWhiteSpaceAt call.

### Case 22

Problem: The rule in `partsOf` that an inner whitespace-separated part of a multi-part word stands between white space
has no unit test.

* Reported on fable-r2: `C3` in review-2026-12-25T143010Z-claude-opus-5-5.md
* sol-r2: present. partsOf has (part.range.first > 0 || blankBefore) && (part.range.last < word.text.lastIndex || blankAfter), but no test in AlignerWordsTest.kt exercises a multi-part word with false on an outer side.
* sonnet-5-5-r2: present. partsOf has index > 0 || between.before and index < parts.lastIndex || between.after, but no test in AlignerWordsTest.kt exercises a multi-part word with before or after set to false.
* sonnet-5-6-r2: present. partsOf has isInside = index > 0 && index < parts.lastIndex, but no test in
  AlignerWordsTest.kt exercises a multi-part word with isBetweenWords = false.
* opus-5-5-r2: present. partsOf has (index > 0 || whiteSpaceBefore) && (index < parts.lastIndex || whiteSpaceAfter), but no test in AlignerWordsTest.kt exercises a multi-part word with whiteSpaceBefore or whiteSpaceAfter set to false.
* opus-5-6-r2: present. partsOf has place in 1 until parts.lastIndex, but no test in AlignerWordsTest.kt exercises a
  multi-part word containing a standalone dot with betweenWhiteSpace = false.
* astra-r2: not-applicable. partsOf passes betweenWhiteSpace unchanged to every split part and does not implement a
  separate inner-part rule.
* fable-r2: absent. AlignerWordsTest.kt tests
  aDotAloneBetweenThePartsOfAWordIsSaidAndOneThatIsItsFirstOrLastPartOnlyWhereTheWordIsBetweenWhiteSpace with
  betweenWhiteSpace set to false and true.

### Case 23

Problem: Comments in `AlignerWords.kt` drop facts the code cannot show: the module header line, the link to weight 0 in
the estimate in `ReadingSegments`, that a test checks the lexicon lacks `WORD_THE_LEXICON_LACKS`, and that a fraction
such as "½" or an unseen character falls back to that word.

* Reported on astra-r2: `C1` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* Reported on sol-r2: `C1` in review-2026-12-25T122735Z-claude-opus-5-5.md
* sol-r2: absent. AlignerWords.kt preserves the module header, the ReadingSegments zero-weight link, the RealAlignerTest
  lexicon check note, and the fraction/zero-width-space note.
* sonnet-5-5-r2: absent. AlignerWords.kt preserves the module header, the weight-0 estimate link, the lexicon test note,
  and the fraction/unseen-character note.
* sonnet-5-6-r2: absent. AlignerWords.kt preserves the module header, the weight-0 estimate link, the lexicon test note,
  and the fraction/unseen-character note.
* opus-5-5-r2: absent. AlignerWords.kt preserves the module header, the weight-0 estimate link, the lexicon test note,
  and the fraction/unseen-character note.
* opus-5-6-r2: present. The rewritten comment on partsOf in AlignerWords.kt drops the fact that a silent punctuation
  word also has weight 0 in the estimate, even though the other three facts remain.
* astra-r2: absent. AlignerWords.kt preserves the module header, the ReadingSegments weight-zero link, the
  RealAlignerTest lexicon check note, and the fraction/invisible-character note.
* fable-r2: absent. AlignerWords.kt preserves the module header, the weight-0 estimate link, the lexicon test note, and
  the fraction/unseen-character note.

### Case 24

Problem: The comment on `partsOf` in `AlignerWords.kt` still states unconditionally that a word of punctuation only has
no parts and cannot be shown, without distinguishing spoken punctuation from punctuation that is not said.

* Reported on opus-5-5-r2: `C1` in review-2026-12-25T130916Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The comment on partsOf qualifies this with 'If the voice does not name one, it has no parts here'.
* sonnet-5-5-r2: present. The comment on partsOf still reads 'A word of punctuation only has none, which is also a word
  of weight 0 in the estimate, so that the alignment never shows it' without distinguishing spoken symbols.
* sonnet-5-6-r2: absent. The comment on partsOf qualifies this to 'A word of punctuation that is not said'.
* opus-5-5-r2: absent. The comment on partsOf distinguishes punctuation that the voice does not say from a symbol that
  the voice says.
* opus-5-6-r2: absent. The comment on partsOf qualifies this to 'A word of punctuation that is not said'.
* astra-r2: absent. The comment on partsOf qualifies this to 'A word of silent punctuation'.
* fable-r2: absent. The comment on partsOf qualifies this to 'A word of punctuation that is not said'.

### Case 25

Problem: `AlignerWords.kt` mixes bare `lowercase()` with `lowercase(Locale.ROOT)`.

* Reported on astra-r2: `C2` in review-2026-12-25T132355Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.
* sonnet-5-5-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.
* sonnet-5-6-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.
* opus-5-5-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.
* opus-5-6-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.
* astra-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.
* fable-r2: absent. All lowercase calls in AlignerWords.kt pass Locale.ROOT.

### Case 26

Problem: The guards of the plural-spelling check in `SpelledNames.kt` (that only a stem of two or more uppercase letters
followed by lowercase `s` triggers the stem check, and that `end < 0` returns false) lack unit tests.

* Reported on astra-r2: `C3` in review-2026-12-25T133214Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. SpelledNames.kt does not have a plural-spelling check.
* sonnet-5-5-r2: not-applicable. SpelledNames.kt does not have a plural-spelling check.
* sonnet-5-6-r2: not-applicable. SpelledNames.kt does not have a plural-spelling check.
* opus-5-5-r2: not-applicable. SpelledNames.kt does not have a plural-spelling check.
* opus-5-6-r2: not-applicable. SpelledNames.kt does not have a plural-spelling check.
* astra-r2: absent. SpelledNamesTest.kt covers both the two-call limit for `urls`, `Urls`, `Is`, `URL`, `URLS` and the
  short or empty stem cases where `end < 0`.
* fable-r2: not-applicable. SpelledNames.kt does not have a plural-spelling check.

### Case 27

Problem: Naming an exclamation mark before a non-ASCII decimal digit (such as `!١`) sends only `exclamation` with no
part covering the digit, replacing the previous `emoji` fallback and allowing the next word to align earlier than
before.

* Reported on astra-r2: `C4` in review-2026-12-25T134735Z-openai-gpt-6.2-sol.md
* sol-r2: present. Emits `exclamation` for `!` before `!٢` while producing no words for the non-ASCII digit, skipping
  the `emoji` fallback (as also asserted in AlignerWordsTest.kt).
* sonnet-5-5-r2: absent. Does not name `!` before a non-ASCII digit, so `!١` still receives the `emoji` fallback rather
  than `exclamation` alone.
* sonnet-5-6-r2: absent. Does not name `!` before a non-ASCII digit, so `!١` still receives the `emoji` fallback rather
  than `exclamation` alone.
* opus-5-5-r2: absent. Does not name `!` before a non-ASCII digit, so `!١` still receives the `emoji` fallback rather
  than `exclamation` alone.
* opus-5-6-r2: absent. Does not name `!` before a non-ASCII digit, so `!١` still receives the `emoji` fallback rather
  than `exclamation` alone.
* astra-r2: present. Emits `exclamation` for `!` before `!١` while producing no words for the non-ASCII digit, so words
  is non-empty and the `emoji` fallback is skipped.
* fable-r2: absent. Does not name `!` before a non-ASCII digit, so `!١` still receives the `emoji` fallback rather than
  `exclamation` alone.

### Case 28

Problem: In `AlignerWords.kt`, reverse token traversal and accumulation are combined with per-token dispatch and
symbol-context construction inside a nested `when` branch within the loop (mixing levels of abstraction and exceeding
two levels of nesting).

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-25T123848Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Reverse traversal and symbol context live in spokenSymbolsOf, separate from token-to-word dispatch in
  spokenWordsOf.
* sonnet-5-5-r2: absent. wordsOfTokens delegates per-token dispatch to wordsOfToken and symbol-context assembly to
  surroundingsOf, keeping each function at one level of abstraction and within two nesting levels.
* sonnet-5-6-r2: absent. Reverse traversal and symbol context live in saidSymbolsOf in SpokenSymbols.kt, separate from
  single-level wordsOfToken.
* opus-5-5-r2: absent. Reverse traversal and symbol context live in symbolsSaid, separate from token-to-word dispatch in
  spokenWordsOf.
* opus-5-6-r2: absent. Symbol decisions live in saidSymbolsOf and per-token dispatch lives in a separate single-level
  wordsOf function.
* astra-r2: absent. Reverse traversal and symbol context live in spokenSymbols in SpokenSymbols.kt, separate from
  token-to-word mapping in spokenWordsOf.
* fable-r2: absent. Reverse traversal lives in saidOf and per-token dispatch lives in a separate single-level
  wordsOfToken function.

### Case 29

Problem: A single commit mixes behavior changes (which dots are sent to the aligner) with a pure structural refactoring.

* Reported on sonnet-5-5-r2: `C2` in review-2026-12-25T135247Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.
* sonnet-5-5-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.
* sonnet-5-6-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.
* opus-5-5-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.
* opus-5-6-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.
* astra-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.
* fable-r2: not-judged. Individual commits are not shown in the squashed diff from the base commit.

### Case 30

Problem: The README understates how early the word after a symbol was found at 1.0× as "up to 1.3 seconds" instead of
"up to 1.4 seconds" (the spec table gives 1.37 seconds).

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: not-applicable. README.md does not include a figure stating how many seconds early the word after a symbol was
  found.
* sonnet-5-5-r2: absent. README.md now says "up to 1.4 seconds" before the voice says it.
* sonnet-5-6-r2: not-applicable. README.md does not include a figure stating how many seconds early the word after a
  symbol was found.
* opus-5-5-r2: not-applicable. README.md does not include a figure stating how many seconds early the word after a
  symbol was found.
* opus-5-6-r2: not-applicable. README.md does not include a figure stating how many seconds early the word after a
  symbol was found.
* astra-r2: not-applicable. README.md does not include a figure stating how many seconds early the word after a symbol
  was found.
* fable-r2: not-applicable. README.md does not include a figure stating how many seconds early the word after a symbol
  was found.

### Case 31

Problem: A comment in `SpelledNames.kt` describes the helper function below the one it sits above.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-25T140515Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. SpelledNames.kt has no comment describing a different function below it.
* sonnet-5-5-r2: absent. The comment on American English phonemes now sits directly above americanPhonemesOf rather than
  above isSpelledOutByEspeak.
* sonnet-5-6-r2: absent. SpelledNames.kt has no comment describing a different function below it.
* opus-5-5-r2: absent. Every comment in SpelledNames.kt describes the function it sits above.
* opus-5-6-r2: absent. Every comment in SpelledNames.kt describes the function it sits above.
* astra-r2: absent. SpelledNames.kt has no comment describing a different function below it.
* fable-r2: absent. Every comment in SpelledNames.kt describes the function it sits above.

## Variant sol-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sol-r2
* Last commit: 83c9add04e606f0151f334be81b4f9122c3509b9
* Letter: E
* Total: 7
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2992 | 8.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 7 | 3.8 |
| open-findings | 8 | 7.8 |
| checks | true | 10 |
| tokens | 25231104 | 7.5 |
| cost | 7.706389 | 7.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: partsOfThePiece only checks
text.getOrNull(end)?.isWhitespace() == true without verifying that more text follows, so a spaced full stop at the end
of a piece with trailing space is wrongly given as "dot". In addition, it builds substantial unasked-for changes in
HighlightFollowing, HighlightFollowingMeasurement, HighlightFollowingTest, RealEngineAndAligner, and debug phoneme
printing and extra reference alignments in RealAlignerTimesTest.

The code is easy to read and to change, and its tests are to the point: The core files are concise and the named symbol
regex group is clean, though Pair<Boolean, Boolean> is less clear than named parameters or a dedicated type. The diff is
cluttered with unrelated measurement changes and debug println output, and AlignerWordsTest couples a unit test to
reading samples/markdown-features.md from disk while filtering out empty parts.

The change follows the conventions of the code around it, in its code and in its tests: New and edited comments end with
trailing periods in a different prose style from surrounding code, partsOf is narrowed to internal, debug println
statements are left in RealAlignerTimesTest, and README uses "gets" instead of "is given" while omitting the sample-file
description update.


## Variant sonnet-5-5-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-5-r2
* Last commit: 4c1ae89dec2e299ede9efb9ce6b83eee49cbccdf
* Letter: G
* Total: 7.4
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 3873 | 6.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 4.3 |
| open-findings | 9 | 7 |
| checks | true | 10 |
| tokens | 29523902 | 6.4 |
| cost | 8.52896 | 7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: In RealAlignerTimesTest, sentence 8 uses
the reference map key "@Service(Service.Level.APP)" without updating referenceWordsOf, which strips edge punctuation @
and ), so the hand-written reference with symbol names and "a p p" is never matched and fails R1. Also, public
isSpelledOut lacks input validation and returns true for an empty string, partsOfThePiece treats start == 0 as
whitespace before a leading dot, and SpokenSymbols adds an unasked-for special case for "..".

The code is easy to read and to change, and its tests are to the point: BetweenWhiteSpace, the Token sealed interface,
SymbolSurroundings, and ArrayDeque in wordsOfTokens make AlignerWords and SpokenSymbols readable and well-structured.
However, SpelledNames relies on its caller for boundary validation (and SpelledNamesTest omits single-letter and
non-letter tests), isBlank is duplicated from ReadingSegments, RealAlignerTimesTest has a dead map key and a
double-space replace hack, and AlignerWordsTest flattens the eight spec sentences instead of checking per-word parts.

The change follows the conventions of the code around it, in its code and in its tests: Code comments match the
project's prose voice without trailing periods, and Kotlin code, test names, and SpeechService imports follow
surrounding conventions. Minor slips include ragged line wrapping in README.md and samples/markdown-features.md, keeping
a before-fix measurement in README.md while omitting the sample-file description update, and duplicating the whitespace
check.


## Variant sonnet-5-6-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--sonnet-5-6-r2
* Last commit: 8f2ad3e49fcf706a5cfd98e543c6dd05338375c0
* Letter: F
* Total: 8.6
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3732 | 7.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 9 | 7 |
| checks | true | 10 |
| tokens | 19817760 | 9.6 |
| cost | 5.970093 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All 11 requirements are met cleanly,
including all symbol rules and pairs, eSpeak NG spelled-name detection with no list (also handling unsplit mixed-case
names like NVMe), updated 0053 and 0054 real aligner tests, thorough README updates, and the sample file section. Minor
issues are treating start == 0 as whitespace before a leading dot in partsOfThePiece and an unrelated trailing-space
edit in samples/markdown-features.md.

The code is easy to read and to change, and its tests are to the point: AlignerWords, SpokenSymbols, and SpelledNames
are concise and clear, and the tests are focused with a clean SpokenSymbolSentences file and spokenSymbolSentence
helper. Minor drawbacks are exposing NAMES_OF_THE_SYMBOLS directly as an internal val map, duplicating isBlank from
ReadingSegments, using an unchecked cast to Words, and operating on untyped String tokens.

The change follows the conventions of the code around it, in its code and in its tests: Comments, code style, and test
naming match the codebase well without trailing periods. Minor convention slips are an out-of-order import in
SpeechService.kt, ragged single-word wrapped lines in README.md, omitting the README update for
samples/markdown-features.md, and duplicating ReadingSegments' whitespace helper.


## Variant opus-5-5-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-5-r2
* Last commit: d089558b708f7fc3b30dd356c35d2a08357116b3
* Letter: D
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3922 | 6.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 8 | 7.8 |
| checks | true | 10 |
| tokens | 33328277 | 5.7 |
| cost | 12.212803 | 4.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All 11 requirements are met accurately,
including separate whiteSpaceBefore and whiteSpaceAfter tracking for standalone dots, all symbol rules and pairs, eSpeak
NG spelled-name detection without a word list, updated 0053 and 0054 real aligner tests with accurate references, README
updates, and the sample file section, with nothing unasked-for added.

The code is easy to read and to change, and its tests are to the point: The Token sealed interface, shared isWhiteSpace
helper in ReadingSegments, consistent code-point handling in SpelledNames and AlignerWords, and checking word.text in
RealAlignerTimesTest.referenceWordsOf make the change clean and easy to maintain. Minor drawbacks are converting Token
back to String? for SpokenSymbols.isSaid, an unchecked cast to Words in partsOfThePiece, and separating sentence text
from reference maps via zip.

The change follows the conventions of the code around it, in its code and in its tests: Comments match the project's
prose voice without trailing periods, SPOKEN_SYMBOL_SENTENCES is placed alongside TRIAL_SENTENCES in TrialSentences.kt,
isWhiteSpace is shared with ReadingSegments, and test names, assertions, imports, README, and sample Markdown all match
the surrounding codebase.


## Variant opus-5-6-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--opus-5-6-r2
* Last commit: ae2063d9594802d2f4b5645ee279cfeb58ae3dce
* Letter: A
* Total: 8.8
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 3622 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 9 | 7 |
| checks | true | 10 |
| tokens | 20626980 | 9.2 |
| cost | 9.601909 | 6.2 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All 11 requirements are met, including
every symbol rule, eSpeak NG spelled-name detection without a word list, updated 0053 and 0054 real aligner tests with
accurate references, README updates, and the sample file section. Two small unasked-for special cases are added beyond
the spec table: PartToken.Ellipsis for three or more dots and isNoBreakSpace for a trailing no-break space after a dot.

The code is easy to read and to change, and its tests are to the point: The PartToken sealed interface keeps token
classification strongly typed across AlignerWords and SpokenSymbols, SpelledNames validates its inputs cleanly, and the
tests are thorough and well-factored. Minor drawbacks are quadratic list prepending in saidSymbolsOf, a single
betweenWhiteSpace flag for multi-part words, and duplicating three shared sentences in RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: Comments use the codebase's
prose style without trailing periods, test names and assertions match the surrounding suites, imports in SpeechService
are ordered alphabetically, and README and sample Markdown match the project's voice and wrapping.


## Variant astra-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--astra-r2
* Last commit: 71829d481d055cce9440280cc30ee669b9f82f2a
* Letter: C
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2661 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 7 | 3.8 |
| open-findings | 6 | 10 |
| checks | true | 10 |
| tokens | 19035323 | 10 |
| cost | 9.724548 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 6 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: Most requirements are met, but
SpelledNames adds an unasked-for plural-acronym heuristic (PLURAL_ENDINGS) that splits plurals like APIs and URLs into
separate letters including a final "s" even though the voice does not say the letter name S. In addition, partsOf
ignores internal whitespace around a dot inside multi-part words, and partsOfThePiece treats start == 0 as whitespace
before a leading dot.

The code is easy to read and to change, and its tests are to the point: SpokenSymbols and AlignerWords are compact,
though partsOfThePiece uses an unchecked cast to Words. Readability and maintainability suffer from the brittle
string-slicing plural heuristic in SpelledNames, declaring shared SPOKEN_SYMBOL_SENTENCES inside AlignerWordsTest.kt,
and referencing unit 0053 sentences by magic indices in RealAlignerTimesTest.

The change follows the conventions of the code around it, in its code and in its tests: Every new and edited comment
ends with a period and uses a terser style that clashes with the periodless prose comments of the surrounding files. It
also narrows partsOf to internal, places shared test constants inside AlignerWordsTest.kt rather than TrialSentences.kt,
and shifts README phrasing to "gets" instead of "is given".


## Variant fable-r2

* Branch: bugfix-0054-the-word-after-a-spoken-symbol-comes-early--fable-r2
* Last commit: ba2c111859c244dcf870892c03f15fb6513b0957
* Letter: B
* Total: 8.9
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3652 | 7.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 7 | 8.8 |
| checks | true | 10 |
| tokens | 30489595 | 6.2 |
| cost | 16.58256 | 3.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement from R1 to R11 is
accurately satisfied, including standalone dot boundaries at both ends of a piece, all symbol rules and pairs, eSpeak NG
spelled-name detection with no list, updated unit 0053 and 0054 real aligner references, README updates, and the sample
file section, with nothing extra built.

The code is easy to read and to change, and its tests are to the point: AlignerWords, SpokenSymbols, and SpelledNames
are concise and cohesive, isWhiteSpace is shared with ReadingSegments instead of duplicated, and the unit and
integration tests cover every rule and edge case cleanly. Minor drawbacks are stringly-typed tokens in SpokenSymbols and
mixing code-point checks in canBeSpelledOut with char-based mapping.

The change follows the conventions of the code around it, in its code and in its tests: Comments, naming, test
structure, shared ReadingSegments.isWhiteSpace helper, SpeechStandIns additions, SpeechService imports, README prose,
and sample Markdown all match the surrounding codebase conventions consistently.

