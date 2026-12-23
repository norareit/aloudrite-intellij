# Scores of 0050-read-inline-code-within-its-sentence

## Ranking

Recommended: neon-junie-r2

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.2 | neon-junie-r2 |
| 2 | 8.1 | opus-5-5-r2 |
| 3 | 8 | sol-r2 |
| 4 | 7.9 | sonnet-5-6-r2 |
| 5 | 7.8 | sonnet-5-5-r2 |
| 6 | 7.2 | opus-5-6-r2 |
| 7 | 6.4 | neon-agy-r2 |

## Without each criterion

* Without `time`: neon-junie-r2
* Without `review-rounds`: neon-junie-r2
* Without `open-findings`: opus-5-5-r2 (differs from the recommended)
* Without `checks`: neon-junie-r2
* Without `tokens`: opus-5-5-r2, neon-junie-r2 (differs from the recommended)
* Without `cost`: opus-5-5-r2, neon-junie-r2 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: neon-junie-r2
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r2, neon-junie-r2 (differs from
  the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r2 (differs from
  the recommended)

## What was scored

* Unit: 0050-read-inline-code-within-its-sentence
* Set file: variants/set-r2.json
* Scoring file: .variants/scoring-fable.json
* Scorer: claude, claude-fable-5-2, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r2.json
* The variants were cut from: c0354387123a4b2c95023ab55e17550033aaeb32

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
| 1 | yes | neon-junie-r2, sonnet-5-6-r2, sonnet-5-5-r2, sol-r2, opus-5-5-r2, neon-agy-r2 | sonnet-5-5-r2, opus-5-5-r2 |
| 2 | yes | neon-junie-r2, sonnet-5-6-r2, opus-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2 |
| 3 | yes | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2 |
| 4 | yes | neon-junie-r2, sonnet-5-6-r2, sonnet-5-5-r2, neon-agy-r2 | sol-r2, opus-5-5-r2, opus-5-6-r2 |
| 5 | yes | sonnet-5-6-r2, sonnet-5-5-r2 | sol-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 6 | yes | neon-junie-r2, opus-5-5-r2, opus-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, neon-agy-r2 |
| 7 | yes | neon-junie-r2, opus-5-6-r2, neon-agy-r2 | - |
| 8 | yes | neon-junie-r2, opus-5-6-r2, neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, neon-agy-r2 |
| 9 | no | neon-junie-r2, sonnet-5-6-r2, neon-agy-r2 | - |
| 10 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 11 | yes | sonnet-5-5-r2 | - |
| 12 | no | opus-5-5-r2 | - |
| 13 | yes | sonnet-5-5-r2 | sonnet-5-6-r2, opus-5-5-r2, neon-junie-r2, neon-agy-r2 |
| 14 | no | sonnet-5-6-r2, sonnet-5-5-r2 | - |
| 15 | no | opus-5-5-r2, opus-5-6-r2 | - |
| 16 | yes | sonnet-5-6-r2, sonnet-5-5-r2 | - |
| 17 | yes | sonnet-5-5-r2, neon-agy-r2 | - |
| 18 | yes | sonnet-5-5-r2, opus-5-6-r2 | - |
| 19 | yes | sonnet-5-5-r2 | - |
| 20 | yes | sonnet-5-6-r2 | - |
| 21 | no | sonnet-5-5-r2 | - |
| 22 | yes | sonnet-5-5-r2 | - |
| 23 | no | sonnet-5-5-r2 | - |
| 24 | no | sol-r2 | - |
| 25 | no | sol-r2 | opus-5-5-r2 |
| 26 | no | sol-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 27 | no | opus-5-5-r2 | - |
| 28 | no | opus-5-5-r2, neon-agy-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2 |
| 29 | yes | opus-5-5-r2 | sol-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 30 | yes | opus-5-6-r2 | opus-5-5-r2 |
| 31 | yes | opus-5-6-r2 | sonnet-5-5-r2, sonnet-5-6-r2, neon-junie-r2 |
| 32 | yes | opus-5-6-r2, neon-agy-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, neon-junie-r2 |
| 33 | no | opus-5-6-r2 | - |
| 34 | no | opus-5-6-r2 | sol-r2, sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2 |
| 35 | yes | neon-agy-r2 | sonnet-5-5-r2, sonnet-5-6-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2 |
| 36 | yes | neon-agy-r2 | - |
| 37 | yes | neon-agy-r2 | - |
| 38 | no | neon-agy-r2 | opus-5-6-r2, neon-junie-r2 |
| 39 | no | neon-agy-r2 | neon-agy-r2 |
| 40 | yes | neon-agy-r2 | - |
| 41 | yes | neon-agy-r2 | - |
| 42 | yes | neon-agy-r2 | opus-5-6-r2 |
| 43 | no | sonnet-5-6-r2 | sonnet-5-5-r2, opus-5-5-r2, opus-5-6-r2, neon-junie-r2, neon-agy-r2 |
| 44 | no | opus-5-5-r2 | - |

### Case 1

Problem: Inline code that starts with white space and comes directly after a sentence end has its left quotation mark
put after that white space. The engine then gets the space outside the marks, in the call before, and not the characters
of the code as they are between the marks (R2).

* Reported on neon-junie-r2: `S2` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S1` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S1` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on sol-r2: `S1` in review-2026-12-22T131906Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `quotedLiteral` quotes the whole literal and the cut falls before the added mark.
  `aSentenceCutBeforeInlineCodeKeepsTheLeadingSpaceInsideTheQuotes` expects `“ Then” go.`.
* sonnet-5-5-r2: present. `quoted` in `QuotedCode.kt` slices the leading white space out before the left mark where the
  text before ends a sentence, and `ReadingSegmentsTest` expects `Open “README.md”. ` and `“Then” go.`.
* sonnet-5-6-r2: absent. `between` keeps the literal whole between the marks and puts a space that stands for nothing
  before the left mark. The test expects `“ Then” go.` as the second piece.
* opus-5-5-r2: present. `quotedCode` takes the `lead` characters of white space out before the left mark after a
  sentence end, and `theLeftQuotationMarkOfCodeThatStartsWithASpaceAfterASentenceEndGoesAfterTheSpace` expects
  `“Then” go.`.
* opus-5-6-r2: absent. `quotedCode` adds the marks around the whole code, and the test expects `Open “README.md”.` and
  `“ Then” go.`.
* neon-junie-r2: absent. `quotedSpan` puts the marks around the whole literal, and
  `inlineCodeStartingWithASpaceAfterASentenceEndKeepsTheSpaceInsideItsMarks` expects `Open “README.md”.` and
  `“ Then” go.`.
* neon-agy-r2: absent. `appendQuotedCode` copies the whole literal between the marks, and
  `inlineCodeStartingWithASpaceAfterASentenceEndKeepsItsSpaceInsideTheMarks` expects `“ Then” go.`.

### Case 2

Problem: Where inline code that starts with white space follows a comma, colon or semicolon that ends a long enough
clause, the added left quotation mark stands between the punctuation and the white space. The cut no longer sees the end
of the clause, and the engine gets one piece where the usual cut gives two (R1).

* Reported on neon-junie-r2: `S1` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S2` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S2` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `leadingCodeEdges` makes the place before the added mark a possible cut, and
  `aLongClauseCutsBeforeInlineCodeStartingWithSpacesWithoutSplittingTheSentence` expects two pieces.
* sonnet-5-5-r2: present. The left mark is moved behind the white space only where `endsWithASentenceEnd` holds. After a
  clause it stands directly behind the punctuation, and `TextPieces.kt` is unchanged, so the cut does not see the clause
  end.
* sonnet-5-6-r2: absent. `between` puts a space before the left mark where the mark would hide the white space, and
  `aClauseStillEndsBeforeInlineCodeThatStartsWithWhiteSpace` expects the cut at the colon.
* opus-5-5-r2: present. `quotedCode` moves the left mark behind the white space only after a sentence end. After a
  clause it stands directly behind the punctuation, and the diff leaves `TextPieces.kt` as it was.
* opus-5-6-r2: absent. `maskedForCuts` masks the added mark as white space before code that starts with white space, and
  `aLongEnoughClauseBeforeInlineCodeStartingWithASpaceIsAPieceOfItsOwn` expects two pieces.
* neon-junie-r2: absent. `openingQuoteBeforeCode` in `TextPieces.kt` cuts before the added mark after a long clause, and
  `aLongClauseBeforeInlineCodeStartingWithASpaceStillCutsAtTheComma` expects two pieces.
* neon-agy-r2: absent. `punctuationEndBefore` looks before the added mark, and
  `inlineCodeStartingWithASpaceAfterALongClauseStillCutsAtTheClause` expects two pieces.

### Case 3

Problem: The full stop added to a list item is put after the trimmed text of the item, which cuts off white space at the
end of inline code that ends the item. An item `Call` followed by code whose literal is `x ` reaches the engine as
`Call “x”.` and not as `Call “x ”.` (R2).

* Reported on sonnet-5-5-r2: `S2` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `S2` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S1` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S3` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `endedAsASentence` keeps the words up to the end of the last code, and
  `trailingWhiteSpaceInsideCodeIsKeptBeforeTheListItemsAddedFullStop` expects `Call “x ”.`.
* sonnet-5-5-r2: present. The diff leaves `endedAsASentence` as it was, so it still slices the words at `trimEnd()`, and
  the code is now joined into those words.
* sonnet-5-6-r2: present. The diff leaves `endedAsASentence` as it was, so it still slices the words at `trimEnd()`, and
  the code is now joined into those words.
* opus-5-5-r2: absent. `kept` reaches the end of the last code, and
  `theFullStopAddedToAListItemKeepsTheWhiteSpaceAtTheEndOfItsCode` expects `Run “x ”.`.
* opus-5-6-r2: absent. `endedAsASentence` keeps the code that starts before the trimmed end, and the test expects
  `Run “x ”.` for a list item.
* neon-junie-r2: absent. `endedAsASentence` keeps the words up to the end of the last non-blank code, and
  `inlineCodeEndingWithASpaceAtTheEndOfAListItemKeepsTheSpaceInsideItsMarks` expects `Call “x ”.`.
* neon-agy-r2: absent. `endedAsASentence` trims no further back than the end of the code, and
  `aListItemEndingWithInlineCodeKeepsTrailingWhiteSpaceInsideTheCode` expects `Call “x ”.`.

### Case 4

Problem: The offsets of inline code are searched from the start of its node, the opening delimiter included. A literal
that starts with a backtick, in a span delimited by two backticks, is matched to the opening delimiter, so the word of
the code reaches over delimiter backticks and the strong highlight covers them (R4).

* Reported on neon-junie-r2: `S3` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `S3` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S3` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S4` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. `addInline` still calls `wordsOf(inline.literal, inline)`, whose search starts at the opening
  delimiter. Nothing in the diff narrows the range of code.
* sonnet-5-5-r2: absent. `withoutBackticks` takes both delimiters out of the range searched, and
  `theWordOfInlineCodeWithBackticksInItCoversTheLiteralAndNotTheDelimiters` covers the case.
* sonnet-5-6-r2: absent. `offsetsOfCode` takes the offsets from the lines the parser gives, without the delimiters and
  without a search, and two tests cover the word and a selection of the delimiter.
* opus-5-5-r2: present. `addInline` still calls `wordsOf(inline.literal, inline)`, whose search starts at the opening
  delimiter. Nothing in the diff narrows the range of code.
* opus-5-6-r2: present. `addInline` still calls `wordsOf(inline.literal, inline)`, whose search starts at the opening
  delimiter. Nothing in the diff narrows the range of code.
* neon-junie-r2: absent. `codeWordsOf` narrows the range to what stands between the delimiters, and
  `inlineCodeStartingWithABacktickOmitsItsDelimitersFromTheStrongHighlight` covers the case.
* neon-agy-r2: absent. `codeContentRangeOf` leaves both delimiters out of the range, and
  `inlineCodeDelimitedByMultipleBackticksExcludesOpeningDelimitersFromWordPlaces` covers the case.

### Case 5

Problem: In inline code that breaks over lines, the parser turns the line break into a space, and the search for the
characters of the literal passes over the line break to a later space of the source. The words after it are then placed
on the wrong characters, such as the padding or the closing delimiter, so the strong highlight is wrong and a selection
of those characters reads code it does not cover (R4).

* Reported on sonnet-5-6-r2: `S3` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `S5` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: present. The diff leaves the search of `offsetsOf` as it was for code, so the space of a line break is matched
  to a later space of the source.
* sonnet-5-5-r2: absent. `isTheSourceOf` matches the space of the literal to a line break of the source in code, and
  `theWordsOfInlineCodeOverTwoLinesCoverTheirOwnCharactersAndNotThePadding` covers the case.
* sonnet-5-6-r2: absent. `offsetsOfCode` takes the offsets from the lines the parser gives, with the line ending as the
  place of the space, and two tests cover code over lines and the closing delimiter.
* opus-5-5-r2: present. The diff leaves the search of `offsetsOf` as it was for code, so the space of a line break is
  matched to a later space of the source.
* opus-5-6-r2: present. The diff leaves the search of `offsetsOf` as it was for code, so the space of a line break is
  matched to a later space of the source.
* neon-junie-r2: present. `codeWordsOf` narrows the range to between the delimiters, but `offsetsIn` still matches each
  character only to an equal one of the source, so the space of a line break is matched to a later space.
* neon-agy-r2: present. `codeContentRangeOf` only narrows the range to between the delimiters. The search in `offsetsOf`
  still matches each character only to an equal one, so the space of a line break is matched to a later space.

### Case 6

Problem: No end-to-end test drives a reading of Markdown with inline code through the Read Aloud action and checks the
text the engine is given and the highlights in the editor and the preview, though the stand-in harness of the plugin's
tests allows it (standards, Testing).

* Reported on neon-junie-r2: `C1` in review-2026-12-22T135153Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r2: `C1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `C1` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* sol-r2: present. The diff changes tests under `core/src/test` only. No test of the plugin reads inline code through
  the action.
* sonnet-5-5-r2: present. The diff changes tests under `core/src/test` only. No test of the plugin reads inline code
  through the action.
* sonnet-5-6-r2: present. The diff changes tests under `core/src/test` only. No test of the plugin reads inline code
  through the action.
* opus-5-5-r2: absent. `ReadAlongPreviewTest` gets
  `inlineCodeIsReadWithinItsSentenceBetweenQuotationMarksAndHighlightedWithoutThem`, which checks the engine's texts and
  the words highlighted in the editor and the preview.
* opus-5-6-r2: absent. `ReadAlongHighlighterTest` and `ReadAlongPreviewTest` each get a test that reads `Use `npm` now.`
  through the action and checks the engine's text and the highlights.
* neon-junie-r2: absent. `ReadAlongPreviewTest` gets a test that reads `Run `npm` now.` through the action and checks
  the engine's text, the editor text and the highlights of both views.
* neon-agy-r2: present. The diff changes tests under `core/src/test` only. No test of the plugin reads inline code
  through the action.

### Case 7

Problem: The cut tells the added left quotation mark by its character alone, so a U+201C that is in the file directly
before inline code is taken for an added one. A reading of the whole file then cuts a sentence there, or a reading from
the caret skips the start of the sentence, where plain text with the same mark is one sentence (R1).

* Reported on neon-junie-r2: `S4` in review-2026-12-22T140206Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S4` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S5` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `openingCodeQuotes` takes a mark for an added one only where `standsForNothing` holds, which is false
  for a mark of the file.
* sonnet-5-5-r2: not-applicable. `TextPieces.kt` is unchanged and nowhere looks for the added mark. The mark is put
  behind the white space instead.
* sonnet-5-6-r2: not-applicable. Its cut is unchanged and nowhere looks for the added mark. It keeps the sentence end by
  a space added before the mark.
* opus-5-5-r2: not-applicable. `TextPieces.kt` is unchanged and nowhere looks for the added mark. The mark is put behind
  the white space instead.
* opus-5-6-r2: absent. `CodeMark.isQuoted` tells the added mark, and
  `aQuotationMarkOfTheFileBeforeInlineCodeStartingWithASpaceEndsNoSentence` covers the whole file and the caret.
* neon-junie-r2: absent. `CodeMark.quoted` is set only by `withQuotedCode`, `openingQuoteBeforeCode` asks for it, and
  two tests cover the whole file and the caret.
* neon-agy-r2: absent. `CodeMark.quoted` tells the added mark, and tests cover both forms in the whole file and from the
  caret.

### Case 8

Problem: A reading from the caret finds the start of the sentence on the words before the quotation marks are added.
There the white space that ends a sentence runs on into the white space that the code starts with, the cut falls inside
the code, and the engine gets the code without its leading white space, as `“Then” go.` for the literal ` Then` (R2). It
was reported for code directly after the sentence end, after white space outside the code, after inline code of white
space only, and after code that ends in white space with a blank line between.

* Reported on neon-junie-r2: `S5` in review-2026-12-22T142239Z-google-gemini-4-neon.md
* Reported on opus-5-6-r2: `S7` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S2` in review-2026-12-22T142035Z-claude-opus-5-5.md
* Reported on neon-agy-r2: `S7` in review-2026-12-22T144140Z-google-gemini-4-neon.md
* Reported on neon-agy-r2: `S8` in review-2026-12-22T145117Z-google-gemini-4-neon.md
* sol-r2: absent. `leadingCodeEdges` ends the run of white space at the start of every non-blank code that starts with
  white space, on the words without marks too, which holds for all four reported forms. The caret test expects
  `“ Then” go.`.
* sonnet-5-5-r2: present. The caret test expects `“Then” go.`: the white space the code starts with is not read, and
  nothing in the diff moves the start of the sentence to the start of the code.
* sonnet-5-6-r2: present. `PartOfTheFileTest` expects `“Then” go.` from a caret on `Then`, while the whole file gives
  `“ Then” go.`. Nothing in the diff changes where the sentence of the caret starts.
* opus-5-5-r2: present. The caret test expects `“Then” go.`: the white space the code starts with is not read, and
  nothing in the diff moves the start of the sentence to the start of the code.
* opus-5-6-r2: absent. The cut falls at the first place of `startsOfCodeWithWhiteSpaceFirst` within the run of white
  space, which holds for all four reported forms.
  `aCaretInASentenceThatBeginsWithInlineCodeReadsTheWhiteSpaceAtTheStartOfTheCode` covers the caret.
* neon-junie-r2: absent. `nonBlankCodeStartIn` stops the cut at the start of any non-blank code that starts within the
  run of white space, which holds for all four reported forms. Two caret tests expect the white space inside the marks.
* neon-agy-r2: present. `isPassedOrBlankCode` passes a mark only when `mark.end <= whiteSpaceStart`. Code that ends in
  white space at the start of the run keeps `nextCode`, and the cut at a blank line falls behind the leading white space
  of the next code, the form of the last review.

### Case 9

Problem: plan.md still states what a later change replaced: the checked test task, or the approach, says that the
leading white space of the code goes outside the left quotation mark, while the tests and the code keep it inside.

* Reported on neon-junie-r2: `P1` in review-2026-12-22T140206Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r2: `P1` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `P1` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-junie-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-agy-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.

### Case 10

Problem: The guide says that inline code is handed over whole unless it is too long for one piece. The limit is on the
whole piece, so code that would fit a piece of its own is still cut where the words before it fill the piece (R6).

* Reported on sonnet-5-6-r2: `S4` in review-2026-12-22T125132Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The entry `Now` says 'The usual piece limit still applies', and the sentence on code handed over whole
  stands only under what held until unit 0050.
* sonnet-5-5-r2: present. The new entry `Now` of the guide says 'the code is handed over whole unless it is too long for
  one piece'.
* sonnet-5-6-r2: absent. The guide says 'the code is cut only at the limit of a piece, as any words are'.
* opus-5-5-r2: present. The new entry `Now` of the guide says 'the code is handed over whole unless it is too long for
  one piece'.
* opus-5-6-r2: present. The new entry `Now` of the guide ends with 'the code is handed over whole unless it is too long
  for one piece'.
* neon-junie-r2: present. The new entry `Now` of the guide ends with 'the code is handed over whole unless it is too
  long for one piece'.
* neon-agy-r2: present. The new entry `Now` of the guide ends with 'the code is handed over whole unless it is too long
  for one piece'.

### Case 11

Problem: The row on inline code in the guide's table of the pauses says that there is no silence and that the code is
read within its sentence, but not that the plugin adds quotation marks, which R6 asks of the table.

* Reported on sonnet-5-5-r2: `S4` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The row reads 'none; the code stays in its sentence, with added quotes'.
* sonnet-5-5-r2: absent. The row reads 'none, within its sentence between added quotation marks'.
* sonnet-5-6-r2: absent. The row reads 'none: read within its sentence between added quotes'.
* opus-5-5-r2: absent. The row reads 'none, the code is read in its sentence between added quotation marks'.
* opus-5-6-r2: absent. The row reads 'none: read within its sentence, in added quotation marks'.
* neon-junie-r2: absent. The row reads 'none, since the code is read within its sentence between added quotation marks'.
* neon-agy-r2: absent. The row reads 'none; read within its sentence between added quotation marks'.

### Case 12

Problem: The guide says that a full stop or comma directly after inline code stays in the piece of the code, without the
exception of R3 where the limit of a piece falls directly after the code.

* Reported on opus-5-5-r2: `C2` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The guide says nothing on the punctuation after the code, so it promises nothing the limit breaks.
* sonnet-5-5-r2: absent. The guide adds 'except where the limit of a piece falls directly after the code'.
* sonnet-5-6-r2: absent. The guide says nothing on the punctuation after the code, so it promises nothing the limit
  breaks.
* opus-5-5-r2: absent. The guide gives the exception, with code of about 394 characters without white space as its
  example.
* opus-5-6-r2: absent. The guide says nothing on the punctuation after the code, so it promises nothing the limit
  breaks.
* neon-junie-r2: absent. The guide says nothing on the punctuation after the code, so it promises nothing the limit
  breaks.
* neon-agy-r2: absent. The guide says nothing on the punctuation after the code, so it promises nothing the limit
  breaks.

### Case 13

Problem: The two scans of a selection, back to the start of a word and on to its end, each repeat the same test of white
space and of the edge of inline code, so one decision is written twice (standards, do not repeat knowledge).

* Reported on sonnet-5-5-r2: `C1` in review-2026-12-22T125529Z-openai-gpt-6.2-sol.md
* sol-r2: absent. Both scans call the one predicate `isWordBoundary`.
* sonnet-5-5-r2: absent. Both scans call the one predicate `isInOneWordWithTheOneBefore`.
* sonnet-5-6-r2: present. `wordStart` and `wordEnd` in `PartOfTheFile.kt` each got `!words.isAtAnEdgeOfCode(...)` beside
  their two tests of white space.
* opus-5-5-r2: present. `wordStart` and `wordEnd` in `PartOfTheFile.kt` each got `!words.isAtAnEdgeOfCode(...)` beside
  their two tests of white space.
* opus-5-6-r2: absent. Both scans call the one predicate `isWithinAWord`.
* neon-junie-r2: present. `wordStart` and `wordEnd` in `PartOfTheFile.kt` each got `!words.isAtAnEdgeOfCode(...)` beside
  their two tests of white space.
* neon-agy-r2: present. `wordStart` and `wordEnd` in `PartOfTheFile.kt` each got `!words.isAtAnEdgeOfCode(...)` beside
  their two tests of white space.

### Case 14

Problem: plan.md has no task for work that was done after a review, a fix and its regression test, so the plan is no
true map of what was built.

* Reported on sonnet-5-6-r2: `P3` in review-2026-12-22T133508Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r2: `P1` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-junie-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-agy-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.

### Case 15

Problem: The list of files in plan.md leaves out a test file that the unit changed after a review.

* Reported on opus-5-5-r2: `P2` in review-2026-12-22T144651Z-google-gemini-4-neon.md
* Reported on opus-5-6-r2: `P1` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* sol-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-junie-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-agy-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.

### Case 16

Problem: To count the backticks of the opening delimiter, the code copies the rest of the document for every code span,
as `source.drop(range.start)` does, so the memory taken grows with the square of the size of the document.

* Reported on sonnet-5-6-r2: `C1` in review-2026-12-22T125935Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r2: `C2` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The change counts no delimiter: it leaves the offsets of code as they were found before.
* sonnet-5-5-r2: absent. `withoutBackticks` counts the backticks with `source.getOrNull` and copies nothing.
* sonnet-5-6-r2: absent. `offsetsOfCode` counts the backticks by index in `source`, and what it builds is as long as the
  span.
* opus-5-5-r2: not-applicable. The change counts no delimiter: it leaves the offsets of code as they were found before.
* opus-5-6-r2: not-applicable. The change counts no delimiter: it leaves the offsets of code as they were found before.
* neon-junie-r2: absent. `codeWordsOf` counts the backticks by index in `source` and copies nothing.
* neon-agy-r2: absent. `codeContentRangeOf` counts the backticks by index in `source` and copies nothing.

### Case 17

Problem: A commit changes what the code does and how it is written at once, a fix of behavior together with a
refactoring, which the standards forbid.

* Reported on sonnet-5-5-r2: `C3` in review-2026-12-22T142824Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `C7` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show its
  commits.
* sonnet-5-5-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show
  its commits.
* sonnet-5-6-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show
  its commits.
* opus-5-5-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show
  its commits.
* opus-5-6-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show
  its commits.
* neon-junie-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show
  its commits.
* neon-agy-r2: not-judged. The finding is on what single commits hold, and the diff of the whole change does not show
  its commits.

### Case 18

Problem: A line of README.md that the unit wrote is wider than the wrap width of 120 characters, so the paragraph is not
as `npx agentrite wrap` leaves it.

* Reported on sonnet-5-5-r2: `P2` in review-2026-12-22T144136Z-google-gemini-4-neon.md
* Reported on opus-5-6-r2: `C4` in review-2026-12-22T140154Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. No line that the diff adds to README.md is longer than 120 characters.
* sonnet-5-5-r2: absent. No line that the diff adds to README.md is longer than 120 characters: the word `speed.` stands
  on a line of its own.
* sonnet-5-6-r2: absent. No line that the diff adds to README.md is longer than 120 characters.
* opus-5-5-r2: absent. No line that the diff adds to README.md is longer than 120 characters.
* opus-5-6-r2: absent. No line that the diff adds to README.md is longer than 120 characters: the paragraph on the
  estimate breaks after 'The audio'.
* neon-junie-r2: absent. No line that the diff adds to README.md is longer than 120 characters.
* neon-agy-r2: absent. No line that the diff adds to README.md is longer than 120 characters.

### Case 19

Problem: README.md was wrapped by hand in one commit and its length corrected in a later one, and record.md named the
first commit as the fix and held no entry for the second.

* Reported on sonnet-5-5-r2: `P3` in review-2026-12-22T144744Z-google-gemini-4-neon.md
* sol-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.
* sonnet-5-5-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.
* sonnet-5-6-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.
* opus-5-5-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.
* opus-5-6-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.
* neon-junie-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.
* neon-agy-r2: not-judged. The finding is on the order of commits and on record.md, and the diff shows neither.

### Case 20

Problem: A line of plan.md is longer than the wrap width, so `npx agentrite wrap --check` fails on the file.

* Reported on sonnet-5-6-r2: `P2` in review-2026-12-22T131833Z-google-gemini-4-neon.md
* sol-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-junie-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.
* neon-agy-r2: not-judged. The finding is on plan.md under `changes/`, which the diff leaves out.

### Case 21

Problem: A test name says the opposite of what the test asserts: it says that inline code starting with a space is read
between quotation marks without the space, while the test expects the space between the marks in the piece and leaves it
out only of the highlighted words.

* Reported on sonnet-5-5-r2: `C4` in review-2026-12-22T144136Z-google-gemini-4-neon.md
* sol-r2: absent. The test is `leadingWhiteSpaceInInlineCodeWithinASentenceStaysInsideItsQuotes`, which is what it
  asserts.
* sonnet-5-5-r2: absent. The test is
  `inlineCodeStartingWithASpaceIsReadWithItBetweenQuotationMarksAndHighlightedWithoutIt`, which is what it asserts.
* sonnet-5-6-r2: absent. The test is `theQuotationMarksAroundInlineCodeAreNoWords`, which is what it asserts.
* opus-5-5-r2: absent. The test is `theQuotationMarksAreNoWordOfTheirOwnAroundCodeThatStartsWithASpace`, which is what
  it asserts.
* opus-5-6-r2: absent. The test is `inlineCodeStartingWithASpaceKeepsItInsideTheQuotationMarks`, which is what it
  asserts.
* neon-junie-r2: absent. The test is `inlineCodeStartingWithASpaceKeepsTheSpaceInsideItsMarksWithoutAddingAWord`, which
  is what it asserts.
* neon-agy-r2: absent. The test is
  `inlineCodeStartingWithASpaceKeepsItsSpaceInsideTheMarksAndLeavesTheMarksOutOfTheWords`, which is what it asserts.

### Case 22

Problem: The full suites were not run and logged on the final tree: record.md logs one test class on an earlier commit,
and nothing after the last commit (standards, Testing).

* Reported on sonnet-5-5-r2: `C5` in review-2026-12-22T144744Z-google-gemini-4-neon.md
* sol-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor the diff
  shows.
* sonnet-5-5-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor
  the diff shows.
* sonnet-5-6-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor
  the diff shows.
* opus-5-5-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor the
  diff shows.
* opus-5-6-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor the
  diff shows.
* neon-junie-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor
  the diff shows.
* neon-agy-r2: not-judged. The finding is on what was run and what record.md logs of it, which neither the spec nor the
  diff shows.

### Case 23

Problem: The comments on the offsets and ends of `PlacedWords` in `PlacedPart.kt` do not say that an added quotation
mark ends at its own offset, which `standsForNothing` and the words rest on, though the plan named those comments to
update. A reader learns of that third case only from the comment on `standsForNothing`.

* Reported on sonnet-5-5-r2: `P4` in review-2026-12-22T145505Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. The comment on the class says that added quotation marks have an empty source range because their end
  equals their offset. The comment on `endOf` is unchanged.
* sonnet-5-5-r2: absent. The comment on `endOf` names 'the offset itself for a character that stands for none of the
  file'.
* sonnet-5-6-r2: absent. The comment on the class says that a quotation mark added around inline code ends at its
  offset. The comment on `endOf` is unchanged.
* opus-5-5-r2: absent. The comment on the class says that a quotation mark the plugin adds reaches no further than its
  offset. The comment on `endOf` is unchanged.
* opus-5-6-r2: absent. The comment on the class says that an added quotation mark ends where it starts. The comment on
  `endOf` is unchanged.
* neon-junie-r2: absent. Both the comment on the class and the one on `endOf` name the end equal to the offset for an
  added character that stands for nothing.
* neon-agy-r2: absent. The comment on the class names an end equal to the offset for an added character. The comment on
  `endOf` is unchanged.

### Case 24

Problem: In the guide, a line of a filled paragraph that the unit wrote breaks after one word, and the new row of the
table of the pauses is wider than the padded column, both as a wrap and a restore by hand leave them.

* Reported on sol-r2: `C1` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The new row fits the padded column, and the bullet on the silences at the edges of the code is filled,
  with no word alone on a line.
* sonnet-5-5-r2: absent. The new row fits the padded column, and the new bullets are filled to the width.
* sonnet-5-6-r2: absent. The new row fits the padded column, and the new bullets are filled to the width.
* opus-5-5-r2: absent. The whole table is padded again to the width of the new row, and the new bullets are filled to
  the width.
* opus-5-6-r2: absent. The new row fits the padded column, and the new bullets are filled to the width.
* neon-junie-r2: absent. The whole table is padded again to the width of the new row, and the new bullets are filled to
  the width.
* neon-agy-r2: absent. The whole table is padded again to the width of the new row, and the new bullets are filled to
  the width.

### Case 25

Problem: A comment that got a new sentence was left with a far shorter line in its middle, where the rest of the file
fills its comments to the width.

* Reported on sol-r2: `C2` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The comment on `PlacedWords` is filled to the width, with no short line in its middle.
* sonnet-5-5-r2: absent. The comment on `PlacedWords` is unchanged, and the one on `endOf` is filled to the width.
* sonnet-5-6-r2: absent. The comments on `PlacedWords` and on `wordsOf` are filled again to the width after the added
  words.
* opus-5-5-r2: present. In `PlacedPart.kt` the line 'that it stands for nothing of the file. The block is that of the
  paragraph, heading, code' and in `ReadingSegments.kt` the line 'from what touches it. Each character above U+FFFF is a
  word of its' stand short in the middle of their comments.
* opus-5-6-r2: absent. The comments on `PlacedWords` and on `wordsOf` are filled again after the added sentences.
* neon-junie-r2: absent. The comment on `PlacedWords` is filled again to the width after the added sentence.
* neon-agy-r2: absent. The lines of the comment on `PlacedWords` around the added sentence are of about the same length.

### Case 26

Problem: The test that compares the segments of the sample file with the cut made before computes its expectation with
the calls the code under test makes, `whatToRead` and `pieceRangesOf` on the same parts. A wrong cut of the sample file
or a wrong place of the quotation marks gives the same wrong answer on both sides and passes, under a name that says the
test checks the cut.

* Reported on sol-r2: `C3` in review-2026-12-22T125539Z-claude-opus-5-5.md
* sol-r2: absent. The test is renamed to `theSegmentsKeepThePiecesAndSilencesOfTheSampleFileInOrder`, and
  `theTenListeningSamplesInTheFileEachReachTheEngineInOnePiece` compares the sample file with pieces written out.
* sonnet-5-5-r2: present. `theSegmentsAreTheOnesTheServiceCutBefore` keeps its name and now builds its expectation from
  `whatToRead(...).placedParts` and `pieceRangesOf(part.text, part.code)`.
* sonnet-5-6-r2: present. `theSegmentsAreTheOnesTheServiceCutBefore` keeps its name and now builds its expectation from
  `whatToRead(...).placedParts` and `pieceRangesOf(part.text, part.code)`.
* opus-5-5-r2: present. `theSegmentsAreTheOnesTheServiceCutBefore` keeps its name and now builds its expectation from
  `whatToRead(...).placedParts` and `pieceRangesOf(part.text, part.code)`.
* opus-5-6-r2: present. `theSegmentsAreTheOnesTheServiceCutBefore` keeps its name and now builds its expectation from
  `whatToRead(...).placedParts` and `pieceRangesOf(part.text, part.code)`.
* neon-junie-r2: present. `theSegmentsAreTheOnesTheServiceCutBefore` keeps its name and now builds its expectation from
  `whatToRead(...).placedParts` and `pieceRangesOf(part.text, part.code)`.
* neon-agy-r2: present. `theSegmentsAreTheOnesTheServiceCutBefore` keeps its name and now builds its expectation from
  `whatToRead(...).placedParts` and `pieceRangesOf(part.text, part.code)`.

### Case 27

Problem: record.md logs the final verification only, and not the commit and the result of the run in which the new tests
failed before the implementation.

* Reported on opus-5-5-r2: `P1` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* sol-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.
* sonnet-5-5-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.
* sonnet-5-6-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.
* opus-5-5-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.
* opus-5-6-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.
* neon-junie-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.
* neon-agy-r2: not-judged. The finding is on record.md under `changes/`, which the diff leaves out.

### Case 28

Problem: Quoting the code builds the words span by span, with a `slice` and a `plus` for each code span that copy the
growing text, offsets, ends and marks. A paragraph with very many code spans then takes quadratic time in the reading
action, before the reading starts.

* Reported on opus-5-5-r2: `C3` in review-2026-12-22T134023Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `C1` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. `withQuotedCode` adds to `quoted` with `+=` and `words.slice` twice for each code mark.
* sonnet-5-5-r2: present. `withQuotedCode` adds to `result` with `+=` and `words.slice` twice for each code mark.
* sonnet-5-6-r2: present. `withQuotedCode` adds to `quoted` with `+=` and `words.slice` twice for each code mark.
* opus-5-5-r2: present. `withQuotedCode` adds to `quoted` with `+=` and `words.slice` twice for each code mark.
* opus-5-6-r2: present. `withQuotedCode` builds `quoted + words.slice(...) + quotedCode(...)` anew for each code mark.
* neon-junie-r2: present. `withQuotedCode` adds to `result` with `+=` and `words.slice` once or twice for each code
  mark.
* neon-agy-r2: absent. `QuotedCodeBuilder` and `joinPlacedWords` each build the words in one pass.

### Case 29

Problem: The full stop added to a list item takes the offset of the last character kept before it, which can be white
space inside the inline code that ends the item. A selection of only that white space then reads the full stop, where a
selection of white space reads nothing.

* Reported on opus-5-5-r2: `S3` in review-2026-12-22T143443Z-openai-gpt-6.2-sol.md
* sol-r2: present. `end` is the end of the last code and the full stop takes `offsets[end - 1]`. An item that ends in
  code of white space only gives `Call .`, with the stop on the last space of the code.
* sonnet-5-5-r2: absent. The white space at the end of the code is trimmed off before the full stop is added, so no
  character is left at its offset.
* sonnet-5-6-r2: absent. The white space at the end of the code is trimmed off before the full stop is added, so no
  character is left at its offset.
* opus-5-5-r2: absent. The full stop takes the offset of the last character that is no white space, and
  `aSelectionOfOnlyTheWhiteSpaceOfCodeAtTheEndOfAListItemReadsNothing` covers both forms.
* opus-5-6-r2: present. `end` reaches the end of code that starts before the trimmed end, and the full stop takes
  `offsets[end - 1]`, the space at the end of `x `. The diff's test reads `“x ”.` for a selection of `x ` and has none
  for the space alone.
* neon-junie-r2: present. `endedAsASentence` gives the full stop `words.offsets[end - 1]`, and `end` is the end of the
  last non-blank code, so for code `x ` the stop stands on the space at the end of the code.
* neon-agy-r2: present. `end` stops at `endOfCode` and the full stop takes `offsets[end - 1]`, which is white space of
  the code where the code ends in it.

### Case 30

Problem: The full stop added to a list item takes the offset of the last character that is no white space, while the
white space at the end of the code is kept between that character and the stop. A selection of only the other characters
of the code then reads the white space too, as `“x ”.` for a selection of `x`, where a selection reads the part of the
code it covers.

* Reported on opus-5-6-r2: `S5` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. The full stop stands on the last character kept, so a selection of `x` reaches neither the space nor
  the stop.
* sonnet-5-5-r2: absent. The white space at the end of the code is trimmed off, so a selection of `x` reads `“x”.`.
* sonnet-5-6-r2: absent. The white space at the end of the code is trimmed off, so a selection of `x` reads `“x”.`.
* opus-5-5-r2: present. The full stop takes `offsets[text.length - 1]` and `kept` reaches the end of the code.
  `aSelectionOfTheCodeAtTheEndOfAListItemKeepsTheFullStopOfTheItem` expects `“x ”.` for a selection of `x`.
* opus-5-6-r2: absent. `aSelectionOfInlineCodeWithoutTheSpaceAtItsEndDoesNotReadThatSpace` expects `“x”` for a selection
  of `x`.
* neon-junie-r2: absent. The full stop stands on the last character kept, so a selection of `x` reaches neither the
  space nor the stop.
* neon-agy-r2: absent. The full stop stands on the last character kept, so a selection of `x` reaches neither the space
  nor the stop.

### Case 31

Problem: Inline code of white space only at the end of a list item is cut off before the full stop is added, so the
engine gets `Run.` without the one space that R5 asks for.

* Reported on opus-5-6-r2: `S6` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `whiteSpaceOnlyCodeAtTheEndOfAListItemBecomesOneSpaceBeforeItsFullStop` expects `Call .`, with the one
  space.
* sonnet-5-5-r2: present. `endedAsASentence` is unchanged and slices the words at `trimEnd()`, which takes the code of
  white space only with it.
* sonnet-5-6-r2: present. `endedAsASentence` is unchanged and slices the words at `trimEnd()`, which takes the code of
  white space only with it.
* opus-5-5-r2: absent. `kept` reaches the end of the last code, blank or not, so the space is kept before the full stop.
* opus-5-6-r2: absent. `inlineCodeOfWhiteSpaceOnlyAtTheEndOfAListItemIsOneSpaceAfterTheAddedFullStop` expects `Run. `,
  with the one space.
* neon-junie-r2: present. Only non-blank code counts for `lastCodeEnd` in `endedAsASentence`, so code of white space
  only is sliced off with the trimmed white space.
* neon-agy-r2: absent. `endOfCode` counts blank code too, so the space is kept before the full stop.

### Case 32

Problem: Inline code of punctuation only, such as `#` or `@`, which the voice says by name, keeps the weight 0 of
punctuation. Read in one piece with the words around it, it is passed over by the estimate and left out of the words
given to the aligner, so it never gets the strong highlight (R4). It was reported again for such code with a no-break
space in it.

* Reported on opus-5-6-r2: `S3` in review-2026-12-22T131246Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r2: `S3` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* Reported on neon-agy-r2: `S1` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: present. The diff joins the code into the piece of its sentence and changes nothing in how a word is weighed,
  so code of punctuation only has the weight 0.
* sonnet-5-5-r2: present. The diff joins the code into the piece of its sentence and changes nothing in how a word is
  weighed, so code of punctuation only has the weight 0.
* sonnet-5-6-r2: present. The diff joins the code into the piece of its sentence and changes nothing in how a word is
  weighed, so code of punctuation only has the weight 0.
* opus-5-5-r2: present. The diff joins the code into the piece of its sentence and changes nothing in how a word is
  weighed, so code of punctuation only has the weight 0.
* opus-5-6-r2: absent. `isInCodeOfPunctuationOnly` gives such code the weight of its characters, `weightOf` counts a
  no-break space as white space, `partsOf` gives the aligner a word, and tests cover `#` and `#` with a no-break space.
* neon-junie-r2: present. The diff joins the code into the piece of its sentence and changes nothing in how a word is
  weighed, so code of punctuation only has the weight 0.
* neon-agy-r2: absent. `weightOfWord` gives a word of weight 0 that lies in code the weight 1, word by word, and
  `punctuationOnlyInlineCodeStillGetsHighlightedByTheEstimate` covers `@`.

### Case 33

Problem: The cut reads the first character of a code mark without checking that the mark holds one, so an empty mark at
the end of the text, which `CodeMark` allows, throws, as in `piecesOf` of the text `a` with `CodeMark(1, 1)`.

* Reported on opus-5-6-r2: `C2` in review-2026-12-22T132618Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `leadingCodeEdges` asks `it.start < it.end` before it reads `text[it.start]`.
* sonnet-5-5-r2: not-applicable. The diff does not change `TextPieces.kt`, so the cut reads no character of a code mark
  for the quotation marks.
* sonnet-5-6-r2: not-applicable. The diff does not change `TextPieces.kt`, so the cut reads no character of a code mark
  for the quotation marks.
* opus-5-5-r2: not-applicable. The diff does not change `TextPieces.kt`, so the cut reads no character of a code mark
  for the quotation marks.
* opus-5-6-r2: absent. A quoted mark must hold a character, the literal is tested with `isNotBlank` before its first
  character is read, and `anEmptyCodeMarkAtTheEndOfTheTextChangesNoCut` covers the case.
* neon-junie-r2: absent. The helpers added to `TextPieces.kt` compare the places of the marks and take
  `substring(mark.start, mark.end)`, which is empty and reads no character.
* neon-agy-r2: absent. `isPassedOrBlankCode` and `isNonBlankCodeStartingIn` go over `mark.start until mark.end`, which
  is empty for such a mark, and read no character of it.

### Case 34

Problem: `placedPartsForTheEngine` throws on words with an empty code mark, which `CodeMark` allows: the empty slice
counts as blank, and is then sliced or read at its first character.

* Reported on opus-5-6-r2: `C3` in review-2026-12-22T134806Z-google-gemini-4-neon.md
* sol-r2: present. An empty slice is blank, and `quotedLiteral` then calls `literal.slice(0, 1)` on it.
* sonnet-5-5-r2: present. An empty slice is blank, and `quoted` then reads `code.offsets.first()` of it.
* sonnet-5-6-r2: present. An empty slice is blank, and `asOneSpace` then calls `code.slice(0, 1)` on it.
* opus-5-5-r2: present. An empty slice is blank, and `quotedCode` then reads `code.offsets.first()` of it.
* opus-5-6-r2: absent. `quotedCode` returns code with an empty text unchanged, and `anEmptyCodeMarkGetsNoQuotationMarks`
  covers the case.
* neon-junie-r2: absent. `quotedSpan` returns code with an empty text unchanged.
* neon-agy-r2: absent. `QuotedCodeBuilder.build` passes over a mark whose start is its end.

### Case 35

Problem: New comments restate the code under them: one repeats the two branches of `withQuotedCode`, and one the name
and the test of `isAtAnEdgeOfCode` (standards, comment why and not what).

* Reported on neon-agy-r2: `C2` in review-2026-12-22T140217Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `standsForNothing`, `isAtAnEdgeOfCode` and `withQuotedCode` have no comment, and the comments added
  elsewhere give reasons.
* sonnet-5-5-r2: present. The comment on `isAtAnEdgeOfCode` reads 'Whether the character is the first of a code mark or
  the first after it', which is its test.
* sonnet-5-6-r2: present. The comment on `isAtAnEdgeOfCode` reads 'Whether inline code starts or ends between this
  character and the one before it', which is its name and its test.
* opus-5-5-r2: present. The comment on `isAtAnEdgeOfCode` reads 'Whether inline code starts or ends directly before the
  character', which is its name and its test.
* opus-5-6-r2: present. The comment on `isAtAnEdgeOfCode` reads 'Whether inline code starts at the character or ends
  directly before it', which is its test.
* neon-junie-r2: present. The comment on `withQuotedCode` reads 'Puts curly quotation marks around each inline code
  span, and turns inline code of white space only into one space', which is its two branches.
* neon-agy-r2: absent. `isAtAnEdgeOfCode` has no comment, and the comment on `withQuotedCode` says why the marks are
  left out of words, highlights and weights.

### Case 36

Problem: For a list item that ends in a full stop followed by inline code of white space only, the check for a sentence
end looks at text that ends in the white space of the code. A second full stop is added behind the code, and it reaches
the engine as a call of its own, far from the limit of a piece (R3).

* Reported on neon-agy-r2: `S6` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `endedAsASentence` checks `trimmed` for a sentence end before it looks at the code.
* sonnet-5-5-r2: absent. `endedAsASentence` is unchanged and checks the trimmed text, which ends in the full stop.
* sonnet-5-6-r2: absent. `endedAsASentence` is unchanged and checks the trimmed text, which ends in the full stop.
* opus-5-5-r2: absent. `endedAsASentence` checks the trimmed text for a sentence end before it looks at the code.
* opus-5-6-r2: absent. `endedAsASentence` checks the trimmed text for a sentence end before it looks at the code.
* neon-junie-r2: absent. Only non-blank code moves `end` past the trimmed text, so the check sees the full stop of the
  item and adds none.
* neon-agy-r2: absent. `endedAsASentence` checks `words.text.trimEnd()`, and
  `aListItemEndingWithAFullStopAndWhiteSpaceInlineCodeAddsNoSecondFullStop` expects `Call “x”. `.

### Case 37

Problem: Joining placed words is written twice, in `PlacedWords.plus` and in the joining of a run of words in
`SpokenMarkdown.kt`. Each holds the same rules on the block the words stand for, the ends and the shift of the number
and code marks, so a change to them is made in two places (standards, do not repeat knowledge).

* Reported on neon-agy-r2: `C3` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: not-applicable. The change adds no second way to join words: `PartsInARow` still joins with `plus`.
* sonnet-5-5-r2: not-applicable. The change adds no second way to join words: `PartsInARow` still joins with `plus`.
* sonnet-5-6-r2: not-applicable. The change adds no second way to join words: `PartsInARow` still joins with `plus`.
* opus-5-5-r2: not-applicable. The change adds no second way to join words: `PartsInARow` still joins with `plus`.
* opus-5-6-r2: not-applicable. The change adds no second way to join words: `PartsInARow` still joins with `plus`.
* neon-junie-r2: not-applicable. The change adds no second way to join words: `PartsInARow` still joins with `plus`.
* neon-agy-r2: absent. `joinPlacedWords` in `PlacedPart.kt` is the one join, called by `PlacedWords.plus` and by
  `PartsInARow`.

### Case 38

Problem: New checks go over the whole list of code marks again and again: the weight of code of punctuation only for
every word, and the cut for every run of white space or every code span that starts with white space. The work grows
with the square of the number of code spans.

* Reported on neon-agy-r2: `C4` in review-2026-12-22T141155Z-openai-gpt-6.2-sol.md
* sol-r2: absent. `leadingCodeEdges` is made once for a text as a set, and the cut only looks places up in it. No code
  is weighed anew.
* sonnet-5-5-r2: not-applicable. The change has neither a weight for code of punctuation only nor a new check in the
  cut.
* sonnet-5-6-r2: not-applicable. The change has neither a weight for code of punctuation only nor a new check in the
  cut.
* opus-5-5-r2: not-applicable. The change has neither a weight for code of punctuation only nor a new check in the cut.
* opus-5-6-r2: present. `isInCodeOfPunctuationOnly` goes over `words.code` with `any` for every word, and weighs the
  text of each mark it passes.
* neon-junie-r2: present. It weighs no code anew, but in `TextPieces.kt` `nonBlankCodeStartIn` filters every code mark
  at each cut, and `openingQuoteBeforeCode` goes over them with `any`.
* neon-agy-r2: absent. `CodeCursor` and `nextCode` each move forward once over the code marks.

### Case 39

Problem: `isPassedOrBlankCode` in the cut keeps the same code mark for every run of white space inside code that starts
with white space, and scans the leading white space of that mark again each time, which is quadratic in one code span.

* Reported on neon-agy-r2: `C9` in review-2026-12-22T145117Z-google-gemini-4-neon.md
* sol-r2: not-applicable. The change has no `isPassedOrBlankCode` and no cursor over the code marks in the cut.
* sonnet-5-5-r2: not-applicable. The change has no `isPassedOrBlankCode` and no cursor over the code marks in the cut.
* sonnet-5-6-r2: not-applicable. The change has no `isPassedOrBlankCode` and no cursor over the code marks in the cut.
* opus-5-5-r2: not-applicable. The change has no `isPassedOrBlankCode` and no cursor over the code marks in the cut.
* opus-5-6-r2: not-applicable. The change has no `isPassedOrBlankCode` and no cursor over the code marks in the cut.
* neon-junie-r2: not-applicable. The change has no `isPassedOrBlankCode` and no cursor over the code marks in the cut.
* neon-agy-r2: present. `isPassedOrBlankCode` still passes a mark only when `mark.end <= whiteSpaceStart`, and otherwise
  tests every character of the mark for white space.

### Case 40

Problem: New code nests deeper than two levels, a loop in a branch in a loop, where the standards say to split the
function.

* Reported on neon-agy-r2: `C5` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: absent. The changed loop of `piecesAtSentencesAndBlocks` and the loop of `sentenceStartsOf` hold at most a
  branch or a loop in a loop.
* sonnet-5-5-r2: absent. `withQuotedCode`, `quoted` and `withoutBackticks` hold at most one loop with no block inside.
* sonnet-5-6-r2: absent. `withQuotedCode` and `offsetsOfCode` hold at most a branch in a loop.
* opus-5-5-r2: absent. `withQuotedCode` and `quotedCode` hold at most one loop with no block inside.
* opus-5-6-r2: absent. The added code holds at most a branch in a loop. In `pendingSegmentsOf` the weight is chosen by a
  conditional expression with no block of its own.
* neon-junie-r2: absent. `withQuotedCode`, `codeWordsOf` and the changed loop of `piecesAtSentencesAndBlocks` hold at
  most a branch in a loop.
* neon-agy-r2: absent. The weight is in `weightOfWord` with `CodeCursor`, the quoting in the methods of
  `QuotedCodeBuilder`, and `joinPlacedWords` calls `appendEnds`.

### Case 41

Problem: `piecesAtSentencesAndBlocks` holds a block under a comment that says what the block does, the choice of where
to cut before code that starts with white space, where the standards say to split such a function.

* Reported on neon-agy-r2: `C6` in review-2026-12-22T142035Z-claude-opus-5-5.md
* sol-r2: absent. The edges are found in the named helper `leadingCodeEdges`, and the one comment in the loop gives the
  reason for stepping past an edge.
* sonnet-5-5-r2: not-applicable. The diff does not change `TextPieces.kt`.
* sonnet-5-6-r2: not-applicable. The diff does not change `TextPieces.kt`.
* opus-5-5-r2: not-applicable. The diff does not change `TextPieces.kt`.
* opus-5-6-r2: absent. The starts are found in the named helper `startsOfCodeWithWhiteSpaceFirst`. The comment added in
  the function stands over one expression and states the rule for it, not over a block.
* neon-junie-r2: absent. The choice of the cut is in the named helpers `nonBlankCodeStartIn` and
  `openingQuoteBeforeCode`, and the function holds no comment.
* neon-agy-r2: absent. The function calls `cutAfterWhiteSpace`, which is built from named helpers, and holds no comment
  on a block.

### Case 42

Problem: Lines added to `TextPieces.kt` are longer than the 120 characters that `.editorconfig` sets, in a file that
held no such line before the unit, so the file has two styles (standards, match the surrounding code).

* Reported on neon-agy-r2: `C8` in review-2026-12-22T143005Z-claude-opus-5-5.md
* sol-r2: absent. No line that the diff adds to `TextPieces.kt` is longer than 120 characters.
* sonnet-5-5-r2: not-applicable. The diff does not change `TextPieces.kt`.
* sonnet-5-6-r2: not-applicable. The diff does not change `TextPieces.kt`.
* opus-5-5-r2: not-applicable. The diff does not change `TextPieces.kt`.
* opus-5-6-r2: present. Two comment lines added to `TextPieces.kt` are 123 and 121 characters long: the one on the white
  space that code starts with, and the one on the added quotation mark in `maskedForCuts`.
* neon-junie-r2: absent. No line that the diff adds to `TextPieces.kt` is longer than 120 characters.
* neon-agy-r2: absent. No line that the diff adds to `TextPieces.kt` is longer than 120 characters.

### Case 43

Problem: Kotlin lines that the unit added to files other than `TextPieces.kt` are longer than 120 characters, among them
a comment that got words without being wrapped again, and a comment stands above an expression whose first test it does
not describe. The files held such lines before, so it is a matter of matching the surrounding code.

* Reported on sonnet-5-6-r2: `C2` in review-2026-12-22T132910Z-anthropic-claude-opus-5-5.md
* sol-r2: absent. No Kotlin line that the diff adds is longer than 120 characters.
* sonnet-5-5-r2: present. The diff adds lines of 121 to 124 characters to `PartOfTheFile.kt`, `PlacedPart.kt` and
  `QuotedCode.kt`, and three to `ReadingSegmentsTest.kt`.
* sonnet-5-6-r2: absent. No Kotlin line that the diff adds is longer than 120 characters, and the one comment above
  `blank` names the added quotation mark first, as the expression does.
* opus-5-5-r2: present. The diff adds lines of 121 to 133 characters to `PlacedPart.kt`, `QuotedCode.kt` and
  `SpokenMarkdown.kt`, and three to `ReadingSegmentsTest.kt`.
* opus-5-6-r2: present. The diff adds lines of 121 to 140 characters to `PartOfTheFile.kt`, `PlacedPart.kt`,
  `QuotedCode.kt`, `ReadingSegments.kt`, `SpokenMarkdown.kt` and `WordAlignment.kt`, and to two test files.
* neon-junie-r2: present. The diff adds a line of 129 characters to `SpokenMarkdown.kt`, in `codeWordsOf`, and eight
  lines of 121 to 130 characters to `ReadingSegmentsTest.kt`.
* neon-agy-r2: present. The diff adds a line of 143 characters to `ReadingSegments.kt`, the one of `blank`, and three
  lines of 121 to 123 characters to `ReadingSegmentsTest.kt`.

### Case 44

Problem: The end-to-end test of inline code checks that a word of the code was highlighted in the editor, and for the
preview only that some word was. It passes when the preview highlights no word of the code.

* Reported on opus-5-5-r2: `C4` in review-2026-12-22T144651Z-google-gemini-4-neon.md
* sol-r2: not-applicable. The change has no end-to-end test of inline code.
* sonnet-5-5-r2: not-applicable. The change has no end-to-end test of inline code.
* sonnet-5-6-r2: not-applicable. The change has no end-to-end test of inline code.
* opus-5-5-r2: absent. The test asserts `inThePreview.any { it == "npm" || it == "ci" }` beside the same check for the
  editor.
* opus-5-6-r2: absent. Its preview test expects the exact list of words drawn, with `npm` in it.
* neon-junie-r2: absent. Its test expects exactly `Run`, `npm` and `now.` as the words drawn in the preview.
* neon-agy-r2: not-applicable. The change has no end-to-end test of inline code.

## Variant sol-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sol-r2
* Last commit: 7131c8872d291dcb74de6b7a7474e155db98cddc
* Letter: D
* Total: 8
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2761 | 10 |
| review-rounds | 6 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 25334643 | 8.3 |
| cost | 7.487565 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 5 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: Every requirement is met, leading white
space stays inside the marks at a sentence or clause cut, and a test reads the ten sentences from the sample file itself
and checks each is one piece. Nothing beyond the spec is built; what is missing is a plugin test that the marks reach
neither the editor nor the preview.

The code is easy to read and to change, and its tests are to the point: A set of opening quote positions is threaded
through new overloads of pieceRangesOf, piecesOf and sentencesOf and into Sentences.kt, and the scan loop gains an edge
state that is hard to follow, all for code that starts with white space. QuotedCode.kt has no comments and finds its own
marks again by character and empty range; the tests are to the point, though the sample test parses the file with a
chain of substring calls.

The change follows the conventions of the code around it, in its code and in its tests: Existing comments on PlacedWords
and CODE_WHITE_SPACE are rewritten in a different, clipped voice with closing full stops, existing tests are renamed,
and the right mark is a bare literal next to a constant for the left one. The guide's new bullets are also written in a
different style from the bullets around them.


## Variant sonnet-5-5-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-5-r2
* Last commit: f0f275698eb7ade42765353b4bada7a28533ca1a
* Letter: C
* Total: 7.8
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 3071 | 9 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 1.8 |
| open-findings | 8 | 6.7 |
| checks | true | 10 |
| tokens | 23097588 | 9.1 |
| cost | 8.467049 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are met in core tests,
with README, table, guide section and both sample paragraphs updated. Where code starting with white space follows a
sentence end the left mark is put after that white space, so the code is not wholly between the marks there, and no
plugin test shows the marks absent from the editor and the preview.

The code is easy to read and to change, and its tests are to the point: The change is small: one quoting file, a shared
isInOneWordWithTheOneBefore for both word scans and no change to the cutter. offsetsOf now asks whether its node is Code
in two helpers instead of having a code path of its own, and the tests are short and aimed at the spec's cases, with one
oddly formatted local helper.

The change follows the conventions of the code around it, in its code and in its tests: Comments read like the
surrounding ones and the tests follow the existing naming and helpers. The Code branch and a test helper end in awkward
stacked closing brackets, a comment line runs past the width the file keeps, and there is no end to end test.


## Variant sonnet-5-6-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--sonnet-5-6-r2
* Last commit: e1b59f890b7eba7d370882c59f7f81e659e66012
* Letter: B
* Total: 7.9
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 3352 | 8.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 5 | 3.3 |
| open-findings | 7 | 7.5 |
| checks | true | 10 |
| tokens | 25120949 | 8.4 |
| cost | 8.428319 | 8.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 7 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 7 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements on the call, the marks,
the punctuation, the highlights, white space only, the documents and the samples are all met in core tests. It hands the
engine an added space before the left mark where code starting with white space follows a sentence end, reworks the
offsets of code over several lines beyond what the spec names, and has no plugin test that the marks stay out of the
editor and the preview.

The code is easy to read and to change, and its tests are to the point: The quoting is one small file and the cutter in
TextPieces.kt is untouched, which keeps the change local; offsetsOfCode is dense, with a size comparison that strips one
space at each end and a comment that is hard to follow. The tests are compact tables that state one rule each, with a
block of line break cases that goes past the unit.

The change follows the conventions of the code around it, in its code and in its tests: Comments and test names match
the house voice and the tests sit in the existing classes. The README paragraph is left with a ragged short line, the
tests hold literal curly quotes and one \u0020 where the file uses escapes only for invisible characters, and no end to
end test is added though the standards ask for one.


## Variant opus-5-5-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-5-r2
* Last commit: e3bf4b74e6104a3e92a157b952d20727e6e7927c
* Letter: E
* Total: 8.1
* Rank: 2

| criterion | value | score |
| --- | --- | --- |
| time | 2931 | 9.4 |
| review-rounds | 6 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 9 | 6 |
| checks | true | 10 |
| tokens | 28365889 | 7.4 |
| cost | 11.086074 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All requirements are met, the guide
records the samples, the reasons and the limit case in full, and a plugin test shows the quoted text reaching the engine
while editor and preview highlight only the words of the file. The left mark goes after leading white space where code
follows a sentence end, a small departure from the code standing wholly between the marks, and nothing unasked is built.

The code is easy to read and to change, and its tests are to the point: The smallest change of behaviour: one 35 line
quoting file, two small predicates on PlacedWords and a two line change to the list item full stop, with the cutter left
alone. The tests share small helpers, each names one rule, and the list item cases cover exactly the code touched.

The change follows the conventions of the code around it, in its code and in its tests: Comments are in the voice of the
file, the marks are written as escapes as the tests already do for U+00A0, and an end to end test is added beside the
existing preview tests. The README paragraph keeps a ragged short line, and a property and helpers are declared in the
middle of the test class instead of with the helpers at its top.


## Variant opus-5-6-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--opus-5-6-r2
* Last commit: a8fb1d6dd0f6410e5628ea844a52027a721fffde
* Letter: F
* Total: 7.2
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 4052 | 6.8 |
| review-rounds | 6 | 10 |
| blocking-findings | 10 | 1.8 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 23300594 | 9 |
| cost | 11.13976 | 6.7 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 5 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 6 |

Every requirement of the spec is met, and nothing it does not ask for is built: The seven requirements are met and
tested, also end to end. But it builds a behaviour the spec does not ask for: inline code of punctuation only gets a
weight in the estimate, the aligner is given a stand-in word for it, WORD_FOR_AN_EMOJI is renamed, the README gains a
sentence on it and the real aligner test a new sentence.

The code is easy to read and to change, and its tests are to the point: The quoting file is short and the cut change is
contained in one helper and a mask tweak, but the unit now also touches weights, WordAlignment.kt and an isQuoted flag
with its own require. Many tests are precise tables, while others test the unasked punctuation rule or empty code marks
that the parser cannot produce.

The change follows the conventions of the code around it, in its code and in its tests: Comments and test names keep the
house voice and the plugin tests follow the existing ones. It mixes a rename of a shared constant and a second behaviour
into the unit, leaves blank lines before closing braces, adds a test after the private helper at the end of
TextPiecesTest and leaves the README paragraph unevenly wrapped.


## Variant neon-junie-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-junie-r2
* Last commit: acf9029085cd1319611410c810cf32e6f1cb89c7
* Letter: A
* Total: 8.2
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 3342 | 8.3 |
| review-rounds | 6 | 10 |
| blocking-findings | 6 | 2.9 |
| open-findings | 6 | 8.6 |
| checks | true | 10 |
| tokens | 21003161 | 10 |
| cost | 10.052732 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 6 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All seven requirements are covered: the
silences are gone, the code is quoted with U+201C and U+201D in the same piece, white space only becomes one space,
README, guide table, guide section and both sample paragraphs are updated, and a plugin test shows the marks reach
neither the editor nor the preview. Leading white space stays inside the marks even after a sentence end; the only
additions are edge handling (a quoted flag, authored curly quote cases, backtick delimiters) and no new behaviour.

The code is easy to read and to change, and its tests are to the point: QuotedCode.kt is short and clear, but the cut in
TextPieces.kt gains a when with the sentence and clause checks written twice, two helpers and a quoted flag on CodeMark
that exists only for code starting with white space. The tests are named for one behaviour each and cover the spec's
cases, though several repeat long selection arithmetic and one asserts a bare 399.

The change follows the conventions of the code around it, in its code and in its tests: Comments keep the voice of the
surrounding ones, the tests extend the existing classes with the same naming and use escapes for the marks as the file
does for U+00A0, and the guide keeps its Until, Heard and Now bullets. Small departures only, such as the braced
multi-line while loops next to one-line ones.


## Variant neon-agy-r2

* Branch: feature-0050-read-inline-code-within-its-sentence--neon-agy-r2
* Last commit: 0439c9cc02bc1503aa6d0daa8537a4284f61822d
* Letter: G
* Total: 6.4
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 3812 | 7.2 |
| review-rounds | 6 | 10 |
| blocking-findings | 16 | 1.2 |
| open-findings | 5 | 10 |
| checks | true | 10 |
| tokens | 31228100 | 6.7 |
| cost | 12.195811 | 6.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 4 |
| The code is easy to read and to change, and its tests are to the point | - | 4 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 5 |

Every requirement of the spec is met, and nothing it does not ask for is built: The requirements are met in core tests,
but much is built that the spec does not ask for: PartsInARow is rewritten to join words in one pass, plus gets a
joinPlacedWords with builders, and punctuation only code is given a weight of 1, which the README's account of the
estimate now contradicts. There is no plugin test of the editor and the preview.

The code is easy to read and to change, and its tests are to the point: The quoting is a 78 line mutable builder class
with a shift array, the cutter is split over a seven parameter function and four helpers, and CodeCursor and a parts
getter that flushes carry hidden state. The tests cover the cases but are long, with repeated selection arithmetic and
several cases for inputs far from the unit.

The change follows the conventions of the code around it, in its code and in its tests: The surrounding code is top
level pure functions over immutable data, and this adds stateful classes and a performance refactoring in the same
change as the behaviour. New comments use a different voice from the file's, while the tests and the guide do follow the
existing naming and bullets.

