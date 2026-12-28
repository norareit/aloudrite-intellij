# Dots that the voice does not say

## Approach

Only the words given to the aligner change, as in units 0053 and 0054. `HeardWord`, `ReadingSegments`, the spoken text,
the phonemes handed to the engine and the estimate are not touched, so the highlight keeps its words and their
characters and the voice is given what it was given before (R5). The change is in what `partsOf` in `AlignerWords.kt`
gives for the dots of a word.

### Where the dot rule lives

Today `wordsOfSymbol` in `SpokenSymbols.kt` judges each dot on its own, from the last token of a part to the first, with
`followedBySpokenSymbol` telling a dot whether the token after it is named. That is what gives every dot of `..` and of
`../../lib`. The new rule needs to look at a run of dots as one, and at the dots before it in the same path, so it is
judged from the first token to the last. It is one decision with its own reasons, so it goes into a new module,
`SpokenDots.kt`. `wordsOfSymbol` keeps the other symbols and loses its `'.'` branch and its two parameters
`followedBySpokenSymbol` and `aloneBetweenBlanks`, which only the dot uses. The entry `'.' to listOf("dot")` leaves
`SYMBOL_NAMES`, and `SpokenDots.kt` gives the word "dot" itself.

`namedSymbolsIn` in `AlignerWords.kt` first names every symbol but the dot, as today and in any order, since none of
them depends on a dot. It then asks `SpokenDots.kt` which runs of dots are said, and puts `listOf("dot")` at the index
of
the first dot of each such run. The other dots of a run get nothing.

### The rule of `SpokenDots.kt`

An internal pure function, `saidDotRuns(tokens, namedSymbols, context)`, takes the tokens of one part (`Token` and
`TokenKind` become internal in `AlignerWords.kt`),
the indices of the symbols other than dots that are named, and a `DotContext`, and returns the indices of the first dot
of each run that is said. A run is a maximal sequence of tokens that are each `.`. `DotContext` holds
`betweenWhiteSpace`, `wordBefore` and `wordAfter`, described below. In this order, the first case that fits decides:

1. The part is exactly `.` and `betweenWhiteSpace` holds: said, as today, also between two single letters (R4)
2. The part is exactly `..` and `wordAfter` is not null, with nothing needed before it, so that it also opens inline
   code: said where the first character of `wordAfter` is a lowercase letter (`Char.isLowerCase`), unless `wordBefore`
   is exactly a single letter and `wordAfter` is a single letter once punctuation at its edges is trimmed. So
   `cp -r .. dest`, `cp .. x` and `.. dest` at the start of inline code give "dot", and `a .. b, c` and `a .. b`,
   `cd .. && ls`, `mv .. Backup` and `cp .. /tmp` give
   nothing (R1)
3. Otherwise the tokens are walked from the first to the last, with a flag `chained` that starts false:
    * A run of three or more dots is not said, and sets `chained` to false, since an ellipsis is not said and a dot
      after it is (`.../../lib`, `../.../../lib`)
    * A run of one or two dots where `chained` is true is not said, and `chained` stays true (`../../lib`,
      `..\..\..\bin`, `../.env`, `cp -r ../.. dest`)
    * A run of one or two dots where `chained` is false is said where a token follows it that is a run of letters or
      a symbol in `namedSymbols`, unless the token before the run and the token after it are each a single letter
      (`e.g.`, `a..z`). Where it is said, `chained` becomes true. A run before a number, as in `.5`, `v.2` and `1..5`,
      or at the end of the part, as in `index.` and `cd ..` where the inline code ends, is not said, as today (R4)
    * A `/` or a `\` leaves `chained` as it is
    * Any other token, a run of letters, a number or another symbol, sets `chained` to false, so that `.git/../.github`
      gives "dot git slash dot slash github", and `ls ../*.kt` gives the "dot" before `kt` of the limitation in the
      spec

Since every run of dots is judged as one, `foo..bar`, `0..n`, `./gradlew` and `../lib` give one "dot", and `...args`,
`main...dev`, `Wait...what` and `.../lib` give none. A one-letter token is a token of exactly one letter, as
`isOneLetter` in `SpokenSymbols.kt` has it today; that function moves to `SpokenDots.kt`, its only user. Cases 1 and 2
look at the whole part, so a dot inside a longer part never takes them.

### The words on either side

Case 2 needs the words on either side of a pair that is a word of its own, which `partsOf` does not have today: it gets
only whether white space lies directly before and after the word. `WordBoundaries` gains two fields, `wordBefore` and
`wordAfter`, each the text of the neighbouring word of `piece.words`, and null where there is none or where anything but
white space lies between the two words in the text of the piece. A closing quotation mark of inline code stands for
nothing and is not white space, so in "`cd ..` now" the pair has no `wordAfter` and is not said. `partsOfThePiece` finds
them with the positions it already computes for each word: it keeps the start and end of every word in a first pass,
then builds the boundaries of each word from its own positions and those of its neighbours. `beforeIsBlank` and
`afterIsBlank` keep their meaning, including the edges of the nonblank extent.

In `partsOf`, a word that holds white space is split into parts as today. For each part, `wordBefore` is the part
before it, or `boundaries.wordBefore` for the first, and `wordAfter` is the part after it, or `boundaries.wordAfter` for
the last. `spokenWordsOf` and `namedSymbolsIn` take a `DotContext` built from these and from `betweenWhiteSpace` in
place
of the boolean they take today.

### Tests with the real engine and aligner

`RealAlignerTimesTest` gets the six sentences of "Observed behavior" of the spec as a new list, `DOT_SENTENCES`, each
with the words that the voice says, as the column "Voice says" of the spec gives them, with "c p r" for `cp -r`, and
"test" and the plain words as their own text. The first compared word is the word after the one that holds the first
dot: `is`, `test`, `is`, `to`, `shows` and `dest`. Two new tests run them through
`assertTheStartsAreThoseOfTheReference` at 1.0× and at 1.5× (R3).

`referenceWordsOf` looks a word up by its bare text, which trims the punctuation at both ends, so that `../../../bin`
would be looked up as `bin` and `..` as an empty string. It first looks the word up by its text as written, and then by
its bare text as today, so that the existing keys still match and the new ones are written as the word is.

A third new test, at 1.5×, checks for each piece of the first three sentences that `startsOf` with
`partsOfThePiece(piece, ::wordsOfNameByEspeak)` is not null, and names every piece for which the alignment failed (R2).

The speech model is not in its folder in the home volume of this sandbox, where the planner looked: only the aligner
model is. The real tests then skip, and a skipped run does not count as a pass. The implementer puts the fp32 model in
place by hand as the README says under "The speech model" before running them.

## Files

- `core/src/main/kotlin/com/ritenoar/aloudrite/core/SpokenDots.kt`: new, `DotContext`, `saidDotRuns` and `isOneLetter`
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/SpokenSymbols.kt`: the dot leaves `SYMBOL_NAMES` and
  `wordsOfSymbol`, which loses `followedBySpokenSymbol` and `aloneBetweenBlanks`; `isOneLetter` moves out
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/AlignerWords.kt`: `WordBoundaries` gains `wordBefore` and
  `wordAfter`, `partsOfThePiece` fills them, `partsOf` passes a `DotContext` per part, and `namedSymbolsIn` names the
  other symbols first and then the runs of dots that `saidDotRuns` returns
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/AlignerWordsTest.kt`: the tests of R1 and R4 without the aligner
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/RealAlignerTimesTest.kt`: `DOT_SENTENCES`, the tests of R2 and R3,
  and the lookup of `referenceWordsOf`
- `README.md`: how often a run of dots is given

## Tasks

- [x] In `AlignerWordsTest`, add a helper `partsOfTheWordIn(markdown, word)` that returns the parts that
  `partsOfThePiece` with `::namesWithoutSpelling` gives for the first word of the pieces of `markdown` whose text is
  `word`, so that a pair that is a word of its own is tested with its neighbours (R6)
- [x] In `AlignerWordsTest`, add a test that every example of the table under "Root cause" of the spec, and the three of
  the paragraph under it, gives the words the table says, as the stand-in spells names, which spells none: `./gradlew`
  "dot slash gradlew", `../lib` "dot slash lib", `foo..bar` "foo dot bar", `0..n` "zero dot n", `...args` "args",
  `main...dev` "main dev", `.../lib` "slash lib", `../../lib` "dot slash slash lib", `../../../bin`
  "dot slash slash slash bin", `..\..\..\bin` "dot backslash backslash backslash bin", `../.env` "dot slash env",
  `e.g.` "e g", `a..z` "a z", `.../../lib` "slash dot slash lib", `../.../../lib` "dot slash slash dot slash lib" and
  `.git/../.github` "dot git slash dot slash github", each through `assertParts` (R1, R6)
- [x] In the same test, through `partsOfTheWordIn` on a sentence in which the example is inline code, check that the
  word `..` gives `["dot"]` in `cp -r .. dest` and `cp .. x`, and nothing in `a .. b`, `cd .. && ls`, `mv .. Backup`,
  `cp .. /tmp` and `cd ..` where the inline code ends, and that `../..` in `cp -r ../.. dest` gives "dot slash" (R1,
  R6). Later tests of the review findings cover `.. dest` opening inline code, `a .. b, c`, and `a/ .. b`, `(a) .. b`
  where punctuation before the first letter keeps "dot"
- [x] In `AlignerWordsTest`, add a test that pins what R4 keeps: `.5` "five", `v.2` "v two" and `1..5` "one five"
  through `assertParts`, and "dot" for the one dot that stands alone in "Use `a . b` here." and in
  "Run `git add . && git commit` now." through `partsOfTheWordIn`. The existing tests of plain sentences, numbers,
  points and other symbols stay as they are and also cover R4 (R4, R6)
- [x] Commit point 1: the tests without the aligner. The test of the table fails, and the test of R4 passes
- [x] In `RealAlignerTimesTest`, make `referenceWordsOf` look a word up by its text as written and then by its bare text
  (R3)
- [x] In `RealAlignerTimesTest`, add `DOT_SENTENCES` with the six sentences of "Observed behavior", their reference
  words and first compared words as the approach gives them, and the tests at 1.0× and at 1.5× that run them through
  `assertTheStartsAreThoseOfTheReference` (R3, R6)
- [x] In `RealAlignerTimesTest`, add the test at 1.5× that the alignment of each piece of the first three sentences of
  `DOT_SENTENCES` does not fail, naming each piece whose alignment failed (R2, R6)
- [x] With the fp32 model in place, run `RealAlignerTimesTest` and confirm that the test of R2 fails before the fix and
  that none of the new tests is skipped (R6)
- [x] Commit point 2: the tests with the real engine and aligner
- [x] Add `SpokenDots.kt` with `DotContext`, `saidDotRuns` and `isOneLetter`, by the rule of the approach (R1, R4)
- [x] In `SpokenSymbols.kt`, remove the dot from `SYMBOL_NAMES` and from `wordsOfSymbol`, remove the parameters
  `followedBySpokenSymbol` and `aloneBetweenBlanks` and the function `isOneLetter` (R1)
- [x] In `AlignerWords.kt`, add `wordBefore` and `wordAfter` to `WordBoundaries`, fill them in `partsOfThePiece`, build
  a
  `DotContext` for each part in `partsOf`, and make `namedSymbolsIn` name the other symbols and then the runs that
  `saidDotRuns` returns. Update the callers of `WordBoundaries` in the tests, as the helper `partsOf` of
  `AlignerWordsTest`, with null for both words (R1, R4, R5)
- [x] Run `./gradlew :core:test` and confirm that the tests of commit point 1 pass (R1, R4)
- [x] With the fp32 model in place, run `RealAlignerTimesTest` and `RealAlignerTest` and confirm that all pass and none
  is skipped (R2, R3, R7)
- [x] Commit point 3: the fix
- [x] In `README.md`, in the paragraph on the words given to the aligner, after the sentence that names "slash", "dot"
  and "dash", add that a run of dots is given as often as the voice says it: one or two dots in a row before a letter
  or a named symbol as one "dot", three or more as nothing, and a dot that follows a said dot in a path, with only
  slashes, backslashes and runs of one or two dots between, as nothing, so that `../../lib` is given as
  "dot slash slash lib"; and that two dots that are a word of their own are given as "dot" only before white space and
  a lowercase letter, as in `cp -r .. dest` (R8)
- [x] Commit point 4: the README

## Verification

- [x] `./gradlew :core:test` passes, with the fp32 model and the aligner model in place and the real tests not skipped
- [x] `./gradlew test` passes on the final tree
- [x] `git diff` against the head of the default branch touches no file of `HeardWord`, `ReadingSegments`,
  `SpokenMarkdown`, the phonemes or the estimate (R5)
- [x] The output of the R3 tests shows, for each of the six sentences at both speeds, the start of every compared word
  within 0.25 seconds of the reference (R3)
- [x] `npm run check-changes` passes

## Commit Points

- [x] `bugfix-0056 Test the words given for runs of dots without the aligner`: the tests of R1 and R4 in
  `AlignerWordsTest`. The test of the table fails here, the test of R4 passes
- [x] `bugfix-0056 Test the alignment of sentences with runs of dots`: the tests of R2 and R3 and the lookup of
  `referenceWordsOf` in `RealAlignerTimesTest`. The tests of R2 and R3 fail here where the dots are given too often
- [x] `bugfix-0056 Give a run of dots as often as the voice says it`: `SpokenDots.kt`, `SpokenSymbols.kt` and
  `AlignerWords.kt`
- [x] `bugfix-0056 Say in the README how often a run of dots is given`: `README.md`
