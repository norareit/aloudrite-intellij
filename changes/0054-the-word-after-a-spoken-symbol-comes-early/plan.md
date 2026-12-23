# The word after a spoken symbol comes early

## Approach

Only the words given to the aligner change, as in unit 0053. `HeardWord`, `ReadingSegments`, the spoken text, the
phonemes handed to the engine and the estimate are not touched, so the highlight keeps its words and their characters
and the voice hears what it heard before (R5). Two things are added to what `partsOf` in `AlignerWords.kt` gives for a
word: the names of the symbols that the voice says, and the letters of a name that the voice spells.

The crash correction requested after the review is the exception to unchanged speech input. In the shared
`EspeakPhonemes.sentencesOf` call, cut an overlong run after each 20 dotted Unicode letters or marks. Between matches,
start the count over only at an undotted word of two or more letters surrounded by white space. Keep the text on each
side and concatenate the native sentence lists in order. Other input still goes through one native call, unchanged.

### What a word needs that it lacks today

`partsOf` takes a `HeardWord` alone. Two of the new rules need more:

* A dot that is a word of its own is said only with white space on both sides, and the full stop after inline code is
  a word "." of its own too, between the closing quotation mark that stands for nothing and the next space. So a word
  is given with whether white space lies directly before it and directly after it inside the nonblank extent of
  its piece. Blanks left at the edge by a sentence cut do not give a full stop another word of context.
  `partsOfThePiece`
  finds this. It walks the text of the piece, which is the `Words` of `piece.spoken`, and finds each word of
  `piece.words` with `indexOf` from the end of the word before, since the words are substrings of that text in its
  order with only blank characters or characters that stand for nothing between them. White space is what
  `ReadingSegments.wordsOf` counts as blank, `Character.isWhitespace` or `Character.isSpaceChar`. Every caller of
  `partsOf` that has a piece calls `partsOfThePiece` instead
* Whether a name is spelled needs eSpeak NG, which `partsOf` must not call itself, so that it stays a computation on
  plain values. It is handed `nameWords`, a function that receives the name as written plus its capital-based pieces
  and returns the words for the aligner. `ReadingAloud` takes it from its caller next to `pieceAligning`. The plugin,
  measurements and tests with the real engine supply `wordsOfNameByEspeak`; the stand-ins use their own spelling rule

`ReadingAloud.alignThePiece` computes the parts on the thread of the engine, as today, after the engine made the audio
of the piece. eSpeak NG is therefore initialized by then, since `KokoroSpeechEngine` points it at the data of its model
when it is made. A check of a name costs two calls of eSpeak NG, about 0.13 milliseconds for both, as the planner
measured over 1,000 words of the README, so the answers are not kept. Joined names can require more calls, as below.

### Whether a name is spelled

A new module, `SpelledNames.kt`, holds the one decision of R3 and R11. Its pure function `isSpelledOut(name,
phonemesOf)` asks for the phonemes of two texts in which the name stands between words in lower case:

* `the <name> is here`, with the name as it is written
* `the <letters> is here`, where `<letters>` is each letter of the name in capitals followed by a full stop, so that
  `npm` gives `the N.P.M. is here`

The name is spelled where both give the same phonemes once the stress marks `ˈ` and `ˌ` are removed, and neither is
empty, which is what eSpeak NG gives where its call failed. eSpeak NG reads letters joined by full stops as their names,
also an `A` in the middle, which letters joined by hyphens or spaces do not: there it reads `A` as the article, and
`RAM` would not be found to be spelled. `isSpelledOutByEspeak(name)` binds it to `EspeakPhonemes.sentencesOf` in
`Accent.AMERICAN.espeakLanguage`, as the names are those of American English, with the phonemes of the sentences joined
by a space.

If the whole joined name is spelled, give its letters. Otherwise, when any piece would be spelled in isolation,
`wordsOfNameByEspeak` compares the original name and the pieces separated by spaces in the same context, ignoring
stress marks and spaces in the phonemes. If they differ, keep the whole name as a word. When no piece would be
spelled, keep the old capital-based cut.

The planner tried this rule with eSpeak NG on the data of the int8 model. It finds that "APP", "API", "URL", "HTTP",
"SET", "md", "kt" and "npm" are spelled and that "JSON", "README" and "PATH" are not, as R3 lists them. It also gives
the voice's reading of names the spec does not mention, among them spelled "SQL", "CPU", "RAM", "XML", "jdk", "src",
"txt", "www", "id", "ok" and "FFFF", and as words "NASA", "gradle", "kotlin", "lib", "yaml", "git", "sherpa", "onnx" and
"ca". Over the 1,000 words of the README it found no ordinary word spelled. No list of names is held anywhere (R11).

### The rule of `partsOf`

For each part of the word, split at white space, in this order:

1. A part that holds a character above U+FFFF is the word the lexicon lacks, as today
2. The part is cut into tokens in order: a run of letters, a number and any other character, each such character a
   token of its own. Runs of letters and numbers are found as today, with the marks, the characters that are not seen
   and the apostrophes between letters in the run, and the points and the grouping commas in the number. The part is
   no longer stripped of punctuation at its ends first, since a symbol at an end, as the slash that ends a path, can be
   said
3. Each other character is said or dropped, as the table of the spec has it, judged from the last token of the part to
   the first, so that a dot before a symbol knows whether that symbol is said:
    * `/` `\` `@` `=` `+` `*` `#` `%` `&` `~` `$` `£` `€` `°` `§` `×` `©` `→` are said everywhere, but for a `=` right
      after `<`, `>` or `!`, which is the second character of a pair that is given as today (R2)
    * `.` is said where the character after it is a letter, or a symbol that is said there, but not where the tokens
      on both its sides are runs of one letter, as in "e.g.". A part that is only `.` is said where there is white
      space on both sides within the piece. For a part in the middle of a word both sides are blank, and for the
      first and last part the outer boundary is what `partsOfThePiece` found for the word (R2, R4)
    * `-` is said where both characters beside it are ASCII digits
    * `!` is said where the character after it is a letter or a Unicode digit
    * every other character is dropped, as today
4. The words of the part, in the order of its tokens:
    * a run of letters and its capital-based pieces go to `nameWords` before any lowercasing. Spelling is checked
      as above for candidates of two or more code points that are all letters. A spelled candidate becomes its
      individual letters in lower case, as "a", "p", "p"; other words are lowercased as before. A candidate holding
      a mark, a character that is not seen or an apostrophe is not asked about (R3)
    * a number becomes its words, as today
    * a symbol that is said becomes its name in American English as the table of the spec gives it: "slash",
      "backslash", "at", "equals", "plus", "asterisk", "hash", "percent", "and", "tilde", "dollar", "pound", "euros",
      "degrees", "section", "times", "copyright", "right" "arrow" as two words, "dot", "dash" and "exclamation"
5. A part that gives no word is the word the lexicon lacks where it holds a character that is not punctuation, as
   `isPunctuation` tells, and else gives none. This is what today's rule gives for such a part, so that `<`, `<=`,
   `>=`, `!=` and ❤ alone are still the word the lexicon lacks, and `-`, `_` and `...` alone still give none (R4)

A part with no symbol of the table and no name that `isSpelledOut` finds gives what the rule of unit 0053 gives, since
steps 2 and 5 only restate its stripping and its check for a part without letters or numbers (R6).

The names of the symbols are data, a map from the character to its words, in a new module `SpokenSymbols.kt`, which
also holds the decision of step 3 of whether a character is said where it stands. `AlignerWords.kt` keeps the cut into
tokens and the words of each token, and `NumberWords.kt` stays as it is.

### The times with the real engine and aligner

`RealAlignerTimesTest` gets the sentences 1 to 8 of this spec as a second list, compared at 1.0× and at 1.5× from
the first word after the word that holds the first symbol of the table that is said: "covers" in 1 and 2, "before" in
3, "nor" in 4, "pull" in 5, "is" in 6, "a" in 7 and "an" in 8 (R1). Their references, and those of the sentences of
unit 0053 (R8), are the words the voice says, read from the phonemes that the plugin hands the engine for the piece,
and are written by hand, never taken from `partsOf`. For the sentences of unit 0053 that are the slash that ends the
paths of 1 and 9, the slashes, the dot and the spelled "src" and "kt" of 2, "equals" in 5, "dot" in 7, and the dashes
between the digits of the dates in 1 and 9, as far as the phonemes show the voice saying them. The two sentences with a
symbol that stands alone keep their test that every word has a start.

## Files

- `core/src/main/kotlin/com/ritenoar/aloudrite/core/SpelledNames.kt`: new. The spelling comparison and
  `wordsOfNameByEspeak`
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/SpokenSymbols.kt`: new. The names of the symbols and where each is
  said
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/AlignerWords.kt`: `partsOfThePiece`, and `partsOf` with the rule
  above
- `core/src/main/kotlin/com/ritenoar/aloudrite/core/ReadingAloud.kt`: the parameter `nameWords`, handed to
  `partsOfThePiece` for each piece that is aligned
- `src/main/kotlin/com/ritenoar/aloudrite/SpeechService.kt`: hands `ReadingAloud` the function
  `wordsOfNameByEspeak`
- `core/src/testFixtures/kotlin/com/ritenoar/aloudrite/core/SpeechStandIns.kt`: a set of names that the stand-in
  spells, empty by default, used by the `nameWords` function handed to `ReadingAloud`
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/FirstAudioMeasurement.kt`: hands `ReadingAloud` the function
  `wordsOfNameByEspeak`
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/HighlightFollowingMeasurement.kt`,
  `core/src/test/kotlin/com/ritenoar/aloudrite/core/RealAlignerTest.kt` and
  `core/src/test/kotlin/com/ritenoar/aloudrite/core/WordAlignmentTest.kt`: the new signatures
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/AlignerWordsTest.kt`: the cases of R2, R3, R4 and R6
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/SpelledNamesTest.kt`: new. `isSpelledOut` with phonemes of its own
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/EspeakSpelledNamesTest.kt`: new. `isSpelledOutByEspeak` with the
  real eSpeak NG, skipped where the model is not in its folder, as `EspeakPhonemesTest` is
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/ReadingAloudHeardTest.kt`: the parts that a reading hands the
  aligner
- `core/src/test/kotlin/com/ritenoar/aloudrite/core/RealAlignerTimesTest.kt`: the sentences of R1, the references
  of R8 and diagnostics of the normalized rows, using `PhonemeRows` from `RealEngineAndAligner.kt`
- `samples/markdown-features.md`: the section of R10
- `README.md`: the description of what the aligner is given (R9) and of `RealAlignerTimesTest`

## Tasks

- [x] In `samples/markdown-features.md`, add a section headed "Spoken symbols" after "HTML comments" and before
  "Chapter 1: The tower", holding the sentences 1 to 8 of "Observed behavior" in the spec, in that order, each as a
  paragraph of its own and written as the spec writes it. Add a sentence to the opening paragraph of the file saying
  that a section of sentences with symbols and names that the voice says comes before the two chapters (R10)
- [x] Add the new signatures with today's behavior: `isSpelledOut(name, phonemesOf)` in the new `SpelledNames.kt`
  answering false for every name, with a comment that says so, and `isSpelledOutByEspeak`; `partsOfThePiece` in
  `AlignerWords.kt`, and `partsOf(word, betweenWhiteSpace, isSpelledOut)` which does not use its new parameters yet; the
  parameter `isSpelledOut` of `ReadingAloud`, handed to `partsOfThePiece` in `alignThePiece`, with
  `Reading.partsOfThePiece` gone; and every caller listed under "Files" brought to them. No test changes its
  assertions (R5, R6)
- [x] In `AlignerWordsTest.kt`, through `partsOf` and `partsOfThePiece`, with a function of the test as
  `isSpelledOut` that spells only the names a test gives it (R2, R3, R4, R6, R7):
    * each symbol of the table that is said everywhere, inside a word, at its start and at its end, given as its name,
      and `→` as "right", "arrow"
    * the dot: `agent.sh` and `./gradlew` with a dot, `.gitignore` with one, `index.` and `1.13.8.` without one at
      the end, `e.g.` as "e", "g", and `Mr.Smith` with one, as the decision on it records
    * the dot as a word of its own, through `partsOfThePiece` on pieces from `piecesOfWordsOf`: "dot" for the dot of
      ``Use `red . blue` here.``, and no part for the full stop of ``It is `Disposable`.``
    * the dash in `2026-12-21`, said twice, and not in `well-known`, `run-outs`, `21-declines` or `-5`
    * the exclamation mark in `!important` and `!1`, and not in `now!`
    * the pairs: `>=`, `<=` and `!=` alone as the word the lexicon lacks, and `a>=b` and `a!=b` as "a", "b"
    * the symbols that are not said, `_` `:` `;` `,` `<` `>` `|` `^`, brackets and quotation marks, dropped inside a
      word
    * a symbol as a word of its own: `=`, `+`, `/`, `$`, `&` and `“=”` as their names, `-`, `_` and `...` as no
      part, and `<`, `<-` and ❤ as the word the lexicon lacks. `=-=` gives "equals", "equals", as the table says of
      `=`. These replace the assertions of `aSymbolThatStandsAloneIsGivenAsTheWordTheLexiconLacks` for
      the symbols that are now said
    * spelled names: with "APP" spelled, `@Service(Service.Level.APP)` as "at", "service", "service", "dot", "level",
      "dot", "a", "p", "p"; with "kt" spelled, `SpeechService.kt` as "speech", "service", "dot", "k", "t"; the name is
      asked as it is written, `APP` and not `app`, and after the cut at the capitals, as `XML` of `XMLParser`; a run of
      one letter, a run with an apostrophe and a run with a combining mark are not asked
    * the sentences 1 to 8 of the spec as the plugin cuts them, with "APP", "kt", "sh", "FFFF" and "NG" spelled, each
      word
      given the parts the table and R3 give, which the test lists
    * the paths, names and symbols of the tests of unit 0053 brought to the table, as an assertion updated for a
      changed behavior: the slash, the dashes between digits and the dot of its paths, "equals" in
      `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1` and "slash" in `rock/'n'`
    * `theWordsOfPlainSentencesAreGivenAsTheyWereBeforeTheCuts` kept, with a function that spells no name
- [x] Write `SpelledNamesTest.kt`, with phonemes of its own: that the two texts asked for are `the <name> is here`
  and `the <letters> is here` with the letters in capitals each followed by a full stop, that a name is spelled where
  the phonemes differ only in their stress marks, that it is not where they differ otherwise or where either is
  empty, and that a name of one letter or with a character that is not a letter is not asked about (R3, R7)
- [x] Write `EspeakSpelledNamesTest.kt`, which skips where the model is not in its folder: "APP", "API", "URL",
  "HTTP", "SET", "md", "kt" and "npm" spelled, "JSON", "README" and "PATH" not; and names the spec does not mention,
  spelled "SQL", "CPU", "XML", "jdk", "txt" and "www", and not "NASA", "gradle", "kotlin", "lib", "yaml" and "git"
  (R3, R7, R11)
- [x] In `ReadingAloudHeardTest.kt`, add a test that a reading of a sentence holding `` `APP` `` and `` `a/b` ``, with
  "APP" among the names that the stand-in spells, hands the aligner "a", "p", "p" and "a", "slash", "b" for them (R3,
  R5)
- [x] In `RealAlignerTimesTest.kt`, call `partsOfThePiece` with `isSpelledOutByEspeak`, add the sentences 1 to 8 of
  the spec with their references and first compared words as the approach gives them, with a test at 1.0× and one at
  1.5×, and bring the references of the sentences of unit 0053 and of the two sentences with a symbol to the words
  the voice says. Each failure names the sentence, the speed, the word and both starts, as today (R1, R7, R8)
- [x] In `WordAlignmentTest.kt`, update the expected start after the path to account for the four additional
  symbol intervals. The path itself still starts at the same interval (R5)
- [x] Run `AlignerWordsTest`, `SpelledNamesTest`, `EspeakSpelledNamesTest`, `ReadingAloudHeardTest` and, with both
  models in place, `RealAlignerTimesTest` at the commit of the tests. Confirm that at 1.0× the times fail for the
  sentences 1, 2, 4, 7 and 8 of the spec, that the tests that pin existing behavior pass, and that those that fail are
  those that the tasks above add or change. Record the outcome in `record.md` (R7)
- [x] Write `SpokenSymbols.kt`: the names of the symbols of the table as a map from the character to its words, and a
  function that tells whether the character at a place of a part is said, given the tokens around it and whether a
  symbol after it is said, by step 3 of the rule (R2, R4)
- [x] Write `isSpelledOut` in `SpelledNames.kt` by the approach, with a comment that says why the letters are joined
  by full stops (R3, R11)
- [x] Rewrite `partsOf` in `AlignerWords.kt` to the rule above, with the cut into tokens, the words of a run of
  letters and the words of a part as separate functions, each at one level. Update the comments of `partsOf`, of
  `partsOfThePiece` and of `WORD_THE_LEXICON_LACKS`, which now stands for a symbol that is not said by name and that
  the lexicon has no word for (R2, R3, R4, R6)
- [x] In the section of the highlight in `README.md`, replace the sentences that say that the names the voice says
  for punctuation are not given, and what that does to the word after a path, by what is given: the name of each
  symbol where the voice says it, as "slash" everywhere, "dot" before a letter, "dash" between digits, and a name that
  the voice spells as its letters, which the plugin tells by asking eSpeak NG how the voice says it between words in
  lower case. Bring the examples to the new rule, `core/WordAlignment.kt` as "core slash word alignment dot k t" and
  `<` in place of `=` as the symbol given as a word the lexicon lacks, and say that `>=`, `<=` and `!=` are given so
  too. In the paragraph on the tests with the real aligner, add the sentences of this unit to what
  `RealAlignerTimesTest` compares and `EspeakSpelledNamesTest` to the tests that run only where the model is in place
  (R9)

- [x] Address C1 and C2 of the review of `af65c28`: match the Kotlin convention for closing comment punctuation
  and explain the link between unnamed punctuation with no parts and its zero weight in the estimate. Change comments
  only

- [x] Address C3 of the review of `0a648a7`: remove the closing full stop from the new reference comment in
  `RealAlignerTimesTest.kt` to match the surrounding comments

- [x] Address S1 of the review of `6ce31c7`: verify that the Windows path reference has no unspoken drive colon and
  print the normalized phoneme rows the model receives rather than raw eSpeak output (R7)
- [x] Address S2 and S3: test and require actual blanks on both sides of an isolated dot, and recognize a Unicode
  digit after an exclamation without changing number conversion (R2, R4)
- [x] Address S4: test mixed-case names with real eSpeak data. Before spelling pieces of a joined name, compare
  the reading of the whole name with the reading of the pieces separated by spaces. Preserve the whole as a word
  where splitting it would introduce letters the voice does not spell, while preserving the previous cuts when no
  spelling changes them. Pin the original cut and the whole-name spelling branch without eSpeak. Use the same
  lower-case context and no name list (R3, R6, R11)

- [x] Add four regressions for the long mixed-case name from unit 0009, a Markdown document with a long run of
  dotted letters, a run across spaces and a run of non-ASCII dotted letters. Run each separately on the test-only
  commit and record the result, since a native crash stops the worker before it can run another test
- [x] Guard only the overlong dotted-letter runs at `EspeakPhonemes.sentencesOf`. Count Unicode letters across
  white space, cut well below the native crash threshold and keep the sentence results in order. Verify name
  classification, the phoneme rows and real engine audio, and run both full suites and the plugin build with all
  three models in place
- [ ] Address C4, C5 and C6 of the review of `e1a44e5`: test the pure cut before changing its behavior, including
  dotted marks, runs joined by punctuation, the cut boundary and ordinary prose with repeated abbreviations. Use
  one conservative reset rule, check that the repository's Markdown still reaches eSpeak NG unchanged, and run both
  suites and the plugin build with the real models

## Verification

- [x] `./gradlew :core:test --tests '*AlignerWordsTest' --tests '*SpelledNamesTest' --tests '*WordAlignmentTest'
  --tests '*ReadingAloudHeardTest'` passes
- [x] With the fp32 model, the int8 model and the aligner model in place, `./gradlew :core:cleanTest :core:test
  --tests '*RealAlignerTimesTest' --tests '*RealAlignerTest' --tests '*EspeakSpelledNamesTest' --tests
  '*EspeakPhonemesTest'` passes and none of it is reported as skipped, at both speeds
- [x] Look at the starts that `RealAlignerTimesTest` prints for the sentences 1 to 8 of the spec, and check the
  references against the phonemes of each piece, as `AGENTS.md` asks of a unit that changes the text handed to the
  aligner
- [x] `ALOUDRITE_MEASURE_HIGHLIGHT_FOLLOWING=1 ./gradlew :core:cleanTest :core:test --tests
  com.ritenoar.aloudrite.core.HighlightFollowingMeasurement`, run after the sample file holds the new section, once on
  the commit of the tests and once on the fix, which compares the starts with the voice's own times. For the pieces of
  the section "Spoken symbols", record in `record.md` the share by the alignment before and after, and the start and
  the voice's time of the words of the table of "Observed behavior"
- [x] In temporary worktrees, instrument the measurement for the "Spoken symbols" paragraphs to report individual
  starts. Use the existing grouping's chosen splits as well as joins, keeping the whole source word across each of
  its phoneme spans, so that a path spoken as several phoneme words can be counted. Run this probe the same way
  before and after the fix, and record its results separately from the unmodified measurement
- [x] Before the separately requested crash correction, `git diff` from the head of the default branch touched no file
  of `ReadingSegments`, `SpokenMarkdown`, `PhonemeRows`, `EspeakPhonemes`, the estimate or the engine (R5). The crash
  correction changes only `EspeakPhonemes` in production code
- [x] `grep` of the new and changed code shows no list of names or words other than the table of symbols and the words
  of numbers (R11)
- [x] `./gradlew test` and `./gradlew buildPlugin` pass on the final tree
- [x] `npm run check-changes` passes

## Commit Points

- [x] The section "Spoken symbols" of the sample file
- [x] The new signatures and their callers, with no change of behavior
- [x] The tests of `AlignerWordsTest.kt`, `SpelledNamesTest.kt`, `EspeakSpelledNamesTest.kt`,
  `ReadingAloudHeardTest.kt` and `RealAlignerTimesTest.kt`, before the code they cover, with the outcome of their run
  in `record.md`
- [x] `SpokenSymbols.kt`, `isSpelledOut` and the new `partsOf`, with which every test passes
- [x] The README
