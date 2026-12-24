# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-r5, sonnet-5-5-r5

| rank | total | variants |
| --- | --- | --- |
| 1 | 8.8 | sol-r5, sonnet-5-5-r5 |
| 3 | 8.7 | opus-5-6-r5, astra-r5 |
| 5 | 8.6 | sonnet-5-6-r5 |
| 6 | 8.3 | fable-r5 |
| 7 | 8.1 | opus-5-5-r5 |

## Without each criterion

* Without `time`: sol-r5 (differs from the recommended)
* Without `review-rounds`: sol-r5, sonnet-5-5-r5
* Without `open-findings`: sonnet-5-5-r5, opus-5-6-r5 (differs from the recommended)
* Without `checks`: sol-r5, sonnet-5-5-r5
* Without `tokens`: sol-r5 (differs from the recommended)
* Without `cost`: opus-5-6-r5 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-5-r5 (differs from
  the recommended)
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r5 (differs from the
  recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sol-r5 (differs from
  the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r5.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r5.json
* The variants were cut from: eb18c88a9e7c63c90c9d2fcb184ad30dd181fb02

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
| 1 | yes | astra-r5, sol-r5 | - |
| 2 | no | astra-r5 | - |
| 3 | yes | astra-r5, sonnet-5-5-r5, opus-5-6-r5, sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, fable-r5 |
| 4 | yes | astra-r5, opus-5-5-r5, sol-r5, sonnet-5-6-r5, fable-r5 | sonnet-5-5-r5, opus-5-6-r5 |
| 5 | yes | sonnet-5-5-r5, sonnet-5-6-r5 | opus-5-5-r5 |
| 6 | yes | sonnet-5-5-r5, opus-5-6-r5, fable-r5 | opus-5-5-r5 |
| 7 | yes | sonnet-5-5-r5 | sonnet-5-6-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |
| 8 | no | opus-5-6-r5 | sol-r5, sonnet-5-6-r5, opus-5-5-r5, astra-r5, fable-r5 |
| 9 | no | opus-5-5-r5 | - |
| 10 | yes | opus-5-5-r5 | sonnet-5-6-r5, astra-r5, fable-r5 |
| 11 | yes | opus-5-5-r5 | - |
| 12 | no | sol-r5 | - |
| 13 | no | sol-r5 | fable-r5 |
| 14 | no | sol-r5 | - |
| 15 | no | sol-r5, fable-r5 | - |
| 16 | no | sonnet-5-6-r5, fable-r5 | - |
| 17 | yes | sonnet-5-6-r5 | sol-r5, sonnet-5-5-r5, opus-5-5-r5, opus-5-6-r5, astra-r5, fable-r5 |

### Case 1

Problem: The documentation was wrapped by hand instead of running the required Markdown wrapper before the commit.

* Reported on astra-r5: `C1` in review-2026-12-24T073239Z-claude-opus-5-5.md
* Reported on sol-r5: `C1` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: not-judged. The README line breaks do not prove that the edits were made by hand or that the wrapper was
  skipped.
* sonnet-5-5-r5: not-judged. The documentation reflow does not establish which command ran before the commit.
* sonnet-5-6-r5: not-judged. The rewrapped lines do not show whether the required tool ran before committing.
* opus-5-5-r5: not-judged. The diff shows reflow in both documents, not the pre-commit procedure.
* opus-5-6-r5: not-judged. Only the edited passages change, which does not establish how the files were wrapped.
* astra-r5: not-judged. The short README line is visible, but the diff cannot establish how it was wrapped before
  committing.
* fable-r5: not-judged. The final Markdown layout is visible, but the commands used to produce it are not.

### Case 2

Problem: The masking code does not explain why a letter is a suitable replacement for inline-code characters during
boundary detection.

* Reported on astra-r5: `C2` in review-2026-12-24T073239Z-claude-opus-5-5.md
* sol-r5: absent. The textWithCodeAsLetters comment says that letters preserve offsets while hiding whitespace,
  punctuation and closers.
* sonnet-5-5-r5: absent. The comment above piecesAtSentencesAndBlocks explains why letters prevent cuts and stop the
  scan past closers.
* sonnet-5-6-r5: absent. The withCodeAsAWord comment explains the effect on cuts and closer scanning, including the
  leading-space exception.
* opus-5-5-r5: absent. The scanner comment explains how letters suppress punctuation and stop the closer scan, and
  separately explains the whitespace treatment.
* opus-5-6-r5: absent. LETTER_IN_PLACE_OF_CODE and withCodeAsAWord have comments explaining the exclusion of whitespace,
  end marks and closers.
* astra-r5: absent. The textForCuts comment explains that a letter is neither whitespace, an end mark nor a closer, and
  stops backward scanning.
* fable-r5: absent. The CODE_LETTER comment explicitly excludes whitespace and marks that end or close anything.

### Case 3

Problem: Consecutive silences between adjacent spoken code spans stop the caret's block search, so reading can skip the
beginning of the sentence shown by the highlight.

* Reported on astra-r5: `S1` in review-2026-12-24T074417Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r5: `S1` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `S1` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S1` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* sol-r5: present. SpokenMarkdown keeps both pauses around each span and partsOfTheBlock is unchanged, so the caret
  cannot cross the pair between spans.
* sonnet-5-5-r5: present. Each Code still emits two surrounding pauses, and only sentenceStartsOf changes in
  Sentences.kt. The one-silence block search still stops between adjacent spans.
* sonnet-5-6-r5: absent. wordsBeyond finds the next words across any number of pauses, and ofTheBlockFrom stops on a
  different block. The adjacent-span caret test starts at Run.
* opus-5-5-r5: present. The changes to sentenceStartsOf operate on already selected block parts. Neither the
  single-silence walk nor the unmerged pauses on the caret path change.
* opus-5-6-r5: absent. nextOfTheBlock skips the entire run of PlacedSilence values before checking the next word's block
  in either direction.
* astra-r5: absent. canCross accepts each silence and only words of the same block. Tests cover emphasis and ignored
  text between spans.
* fable-r5: present. The diff shifts marks only after block selection. It leaves the single-silence traversal and the
  two pauses between adjacent spans intact.

### Case 4

Problem: Masking a code span's leading whitespace hides a preceding prose sentence end, merging highlight sentences and
moving the caret start backward.

* Reported on astra-r5: `S2` in review-2026-12-24T074417Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r5: `S1` in review-2026-12-24T065627Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `S1` in review-2026-12-24T071907Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `S2` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `S1` in review-2026-12-24T073423Z-openai-gpt-6.2-sol.md
* sol-r5: absent. codeStartsWithWhiteSpace triggers a boundary check at the start of the mark even though scanText masks
  the space.
* sonnet-5-5-r5: present. lookedAt fills the entire mark with letters. The whitespace scan therefore passes the start of
  the span without checking the preceding prose period.
* sonnet-5-6-r5: absent. withCodeAsAWord advances past initial whitespace before filling, leaving the preceding period
  detectable in the joined text.
* opus-5-5-r5: absent. standInForCode maps whitespace to an en space, which remains whitespace for detecting the
  preceding prose full stop.
* opus-5-6-r5: present. withCodeAsAWord replaces every character from mark.start, including the only space after a prose
  period. The scan considers whitespace only in that copy.
* astra-r5: absent. The sentence scan sets keepLeadingSpace, so textForCuts starts filling after the leading whitespace.
  The test checks both highlight and caret.
* fable-r5: absent. withCodeAsLetters starts replacement at the first non-whitespace character. The First. example has
  separate highlight and caret regressions.

### Case 5

Problem: A failing piece assertion prevents the before-fix tests from reaching the sentence assertion for a.b. c and the
passing sentence control for the long comma example.

* Reported on sonnet-5-5-r5: `S2` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r5: `P1` in review-2026-12-24T064832Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The piece and sentence assertions for codeWithStops and lineWithCommas are in separate tests.
* sonnet-5-5-r5: absent. The full-stop and comma cases each have separate tests for piecesIn and sentenceTextsIn.
* sonnet-5-6-r5: absent. The three examples have six distinct tests, so failures in piecesIn cannot suppress sentencesIn
  checks.
* opus-5-5-r5: present. Both aFullStopBeforeWhiteSpaceInInlineCodeEndsNoSentenceAndCutsNoPiece and
  aCommaInLongInlineCodeCutsNoPiece assert piecesIn before sentencesIn in the same test.
* opus-5-6-r5: absent. The one-piece tests and the sentence tests run independently for all three examples.
* astra-r5: absent. Each of call, use and write has independent piece and sentence test methods.
* fable-r5: absent. Separate test methods check the pieces and highlight ranges of both the full-stop and long comma
  examples.

### Case 6

Problem: PlacedWords.plus and sentenceStartsOf independently implement the same translation of both code-mark endpoints
into joined-text coordinates.

* Reported on sonnet-5-5-r5: `C1` in review-2026-12-24T063605Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r5: `C1` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `C1` in review-2026-12-24T073423Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The internal CodeMark.shiftedBy method performs the translation for both joins.
* sonnet-5-5-r5: absent. CodeMark.shiftedBy owns both additions and both joins call it.
* sonnet-5-6-r5: absent. The maps over more.code and part.code both delegate to shiftedBy.
* opus-5-5-r5: present. plus builds a CodeMark by adding text.length to both bounds; sentenceStartsOf builds another by
  adding passed to both bounds. CodeMark has no shared operation.
* opus-5-6-r5: absent. plus, sentenceStartsOf and the clipped range in slice all share shiftedBy.
* astra-r5: absent. Both joins use CodeMark.shiftedBy, passing text.length and passed respectively.
* fable-r5: absent. The prefix conversion is defined once on CodeMark and used with text.length and passed.

### Case 7

Problem: New comments in Sentences.kt or TextPieces.kt exceed the surrounding files' 120-character line limit.

* Reported on sonnet-5-5-r5: `C2` in review-2026-12-24T071846Z-claude-opus-5-5.md
* sol-r5: absent. The new TextPieces.kt comments fit within 120 characters, and Sentences.kt adds no overlong comment.
* sonnet-5-5-r5: absent. The updated sentence and piece comments are split across lines within 120 characters in both
  files.
* sonnet-5-6-r5: present. The first comment lines above piecesOf and withCodeAsAWord each have 122 characters.
* opus-5-5-r5: present. The first two added comment lines above piecesOf have 122 and 121 characters.
* opus-5-6-r5: present. The partsOfTheBlock comment reaches 123 characters and the piecesOf comment has lines of 122
  and 121.
* astra-r5: present. The added TextPieces.kt comment beginning 'cuts pass over inline code' is 132 characters long.
* fable-r5: present. The new sentencesOf comment line ending in 'as one word,' has 121 characters.

### Case 8

Problem: The inline-code length-limit fixture places a space at byte 400, so it cannot distinguish backing up to
whitespace from cutting exactly at the byte limit.

* Reported on opus-5-6-r5: `C2` in review-2026-12-24T065310Z-openai-gpt-6.2-sol.md
* sol-r5: present. firstPiece is built from 100 four-byte groups ending in spaces. A hard 400-byte cut yields the
  asserted pair.
* sonnet-5-5-r5: absent. The quoted six-byte repetition puts a comma at byte 400, and every nonfinal piece must end in a
  space. A hard cut would fail.
* sonnet-5-6-r5: present. The repeated four-byte group puts a space at the limit, satisfying both the length and
  trailing-space assertions without backing up.
* opus-5-5-r5: present. The expected first piece is 100 repetitions of the four-byte string ending in a space, exactly
  400 bytes.
* opus-5-6-r5: absent. The seven-byte repetition puts the last space at byte 399, and the test explicitly checks for a
  399-character first piece.
* astra-r5: present. The four-byte repetition ends in a space and the test expects take(400) and drop(400).
* fable-r5: present. The test expects a substring cut at MAXIMUM_PIECE_BYTES, which coincides with a space in the
  four-byte pattern.

### Case 9

Problem: The plan's selection task omits the trailing comma in the expected piece even though the test reads the final
word whole.

* Reported on opus-5-5-r5: `P1` in review-2026-12-24T065627Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The selection test shows the expected comma, not what the plan says.
* sonnet-5-5-r5: not-judged. The test explains why the comma is read, but the plan is not supplied.
* sonnet-5-6-r5: not-judged. The plan is excluded, so its expected piece cannot be compared to the assertion.
* opus-5-5-r5: not-judged. The assertion includes the comma, but no final plan is available to compare with it.
* opus-5-6-r5: not-judged. The selected piece includes the comma in the test. The plan's wording is unavailable.
* astra-r5: not-judged. The test expects the comma, but the plan's selection task is excluded from the diff.
* fable-r5: not-judged. The test includes the comma, but neither the diff nor the spec contains the plan task.

### Case 10

Problem: A whitespace-only code span between two soft line breaks makes the scanner treat them as a blank line and split
one sentence.

* Reported on opus-5-5-r5: `S2` in review-2026-12-24T070609Z-openai-gpt-6.2-sol.md
* sol-r5: absent. scanText masks the whole span. The separate code-start check does not consume masked spaces, so each
  line break is scanned separately.
* sonnet-5-5-r5: absent. lookedAt replaces even an all-space mark with letters, separating the two whitespace runs.
* sonnet-5-6-r5: present. The initial whitespace loop reaches mark.end for an all-space literal, leaving both breaks in
  the same whitespace substring passed to holdsABlankLine.
* opus-5-5-r5: absent. SPACE_FOR_CODE is an en space that holdsABlankLine does not skip. Both the caret and highlight
  tests cover a single-space span between breaks.
* opus-5-6-r5: absent. withCodeAsAWord sets every marked character to a letter, so the scanner cannot group the
  surrounding line breaks.
* astra-r5: present. For sentences, keepLeadingSpace skips the entire all-space mark. The two line breaks and
  intervening space reach holdsABlankLine as one run.
* fable-r5: present. For an all-space mark firstOfTheCode defaults to mark.end, so no letter interrupts the whitespace
  run containing both breaks.

### Case 11

Problem: The code mask nests a whitespace conditional inside both the mark loop and the character loop, exceeding two
levels of nesting.

* Reported on opus-5-5-r5: `C1` in review-2026-12-24T070609Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The code-start whitespace check is separate from the bulk fill in textWithCodeAsLetters.
* sonnet-5-5-r5: absent. lookedAt fills each mark in one operation without a nested character test.
* sonnet-5-6-r5: absent. The mark iteration contains a whitespace loop and then a fill, with no conditional inside the
  loop.
* opus-5-5-r5: absent. The two loops call standInForCode, which makes the whitespace decision in a separate function.
* opus-5-6-r5: absent. The two loops in withCodeAsAWord directly set the character, without an inner conditional.
* astra-r5: absent. textForCuts uses a leading-space while loop inside the mark loop, then a bulk fill. There is no
  third-level branch.
* fable-r5: absent. The firstOrNull search and the character replacement loop are sequential inside the mark loop, not
  nested in one another.

### Case 12

Problem: The PlacedWords.slice comment loses the half-open return range and describes only selection behavior rather
than the general operation.

* Reported on sol-r5: `C2` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: absent. The revised comment states both the exclusive end and the general rules for whole number marks and
  clipped code marks.
* sonnet-5-5-r5: absent. The comment retains the half-open range and explains partial code marks, using selection only
  as motivation.
* sonnet-5-6-r5: absent. The comment still describes the returned characters and exclusive end, followed by both mark
  rules.
* opus-5-5-r5: absent. The comment defines the returned range before discussing why partial code marks survive.
* opus-5-6-r5: absent. The first sentence defines the half-open result and the second explains clipping code marks.
* astra-r5: absent. The original comment still describes the characters from start up to but not including end.
* fable-r5: absent. The comment keeps the half-open range and explains what part of each code mark is kept.

### Case 13

Problem: The local name for the masked scan text suggests it holds boundaries or marks rather than the full string being
searched.

* Reported on sol-r5: `C3` in review-2026-12-24T064040Z-claude-opus-5-5.md
* sol-r5: absent. The value is called scanText, explicitly identifying the text used for boundary detection.
* sonnet-5-5-r5: absent. looked is the copy returned by lookedAt and is not named as a collection of boundaries.
* sonnet-5-6-r5: absent. withCodeAsAWord describes the transformed input rather than a collection of boundaries.
* opus-5-5-r5: absent. seen names what the scanner sees and is distinguished from the original text, not described as a
  set of marks.
* opus-5-6-r5: absent. searched identifies what is searched rather than what the search finds.
* astra-r5: absent. forCuts is the result of textForCuts and refers to the input for scanning, not a set of detected
  boundaries.
* fable-r5: present. The local marks holds the complete String returned by withCodeAsLetters, not just marks. The
  scanner indexes it and takes whitespace substrings from it.

### Case 14

Problem: The product diff includes two unrelated experimental review-run definitions under variants/.

* Reported on sol-r5: `P1` in review-2026-12-24T071907Z-openai-gpt-6.2-sol.md
* Reported on sol-r5: `P1` in review-2026-12-24T072437Z-openai-gpt-6.2-sol.md
* sol-r5: absent. The supplied diff includes neither variants/build-opus-sol.json nor variants/build-sol-opus.json.
* sonnet-5-5-r5: absent. No variants/ file appears among the changed paths.
* sonnet-5-6-r5: absent. The documentation and core changes include no variants/ definitions.
* opus-5-5-r5: absent. The changed paths contain no runner configuration files.
* opus-5-6-r5: absent. Neither experimental JSON definition appears in the supplied diff.
* astra-r5: absent. The supplied diff changes only the two Markdown documents and core Kotlin sources and tests.
* fable-r5: absent. Neither of the two experimental runner files is in the diff.

### Case 15

Problem: The plan's file list omits TextPiecesTest.kt even though the change adds a direct cutter regression there.

* Reported on sol-r5: `P2` in review-2026-12-24T072437Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `P2` in review-2026-12-24T074827Z-anthropic-claude-opus-5-5.md
* sol-r5: not-judged. The diff adds a clause-boundary test in TextPiecesTest.kt, but the plan's file list is excluded.
* sonnet-5-5-r5: not-applicable. The diff adds no test to TextPiecesTest.kt.
* sonnet-5-6-r5: not-applicable. There is no TextPiecesTest.kt change for the file list to cover.
* opus-5-5-r5: not-applicable. All new regressions are in the caret and segment test files, not TextPiecesTest.kt.
* opus-5-6-r5: not-applicable. TextPiecesTest.kt is not among the changed files.
* astra-r5: not-applicable. The change adds tests only in PartOfTheFileTest.kt and ReadingSegmentsTest.kt.
* fable-r5: not-judged. The byte-count regression changes TextPiecesTest.kt, but the final plan's file list is not
  supplied.

### Case 16

Problem: The plan's approach still says all code whitespace is masked despite a change preserving leading whitespace for
boundary detection.

* Reported on sonnet-5-6-r5: `P2` in review-2026-12-24T065648Z-openai-gpt-6.2-sol.md
* Reported on fable-r5: `P1` in review-2026-12-24T074147Z-openai-gpt-6.2-sol.md
* sol-r5: not-judged. The scanner checks leading whitespace separately from the mask. The plan is unavailable to verify
  how it describes that exception.
* sonnet-5-5-r5: not-applicable. lookedAt masks every marked character. There is no leading-space exception for the
  approach to omit.
* sonnet-5-6-r5: not-judged. The diff preserves leading whitespace but does not include the approach section of the
  plan.
* opus-5-5-r5: not-judged. The code preserves whitespace as en spaces, but the plan's explanation is not in the
  material.
* opus-5-6-r5: not-applicable. withCodeAsAWord masks all whitespace, with no leading-space exception.
* astra-r5: not-judged. The sentence path preserves leading whitespace, but the plan's description of that path is
  excluded.
* fable-r5: not-judged. The first non-whitespace character starts the fill. The plan is excluded, so the description
  cannot be compared with the code.

### Case 17

Problem: The tests do not detect a missing code-mark shift in PlacedWords.plus when a list number precedes inline code.

* Reported on sonnet-5-6-r5: `C1` in review-2026-12-24T070644Z-claude-opus-5-5.md
* sol-r5: present. The list-number test uses foo? bar, with the question mark inside both ranges. The direct clause test
  supplies its mark without calling plus.
* sonnet-5-5-r5: present. The sole numbered code example checks foo? bar, whose question mark remains covered even if
  the three-character prefix is ignored.
* sonnet-5-6-r5: absent. The additional numbered a b. c test places the period at index 6, outside the unshifted
  six-character mark, and asserts both intact pieces and one sentence.
* opus-5-5-r5: present. The only numbered code test uses foo? bar. Its punctuation remains inside the unshifted mark,
  and no assertion inspects the translated endpoints.
* opus-5-6-r5: present. The numbered-item fixture puts the question mark within the first eight joined characters, so
  the original mark would still mask it without shifting.
* astra-r5: present. codeJoinedToAnItemNumberStaysWhole uses foo? bar. The question mark is at index 6 of the numbered
  text, still inside the unshifted range [0,8).
* fable-r5: present. The only numbered code fixture uses foo? bar, whose question mark stays masked without the shift.
  The direct byte-count test does not join PlacedWords.

## Variant sol-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r5
* Last commit: ca0ce67581ed6a251abf510884ecf40b5c8b3124
* Letter: E
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1661 | 6.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 14436237 | 6.4 |
| cost | 3.841857 | 8.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the three regressions,
preserves the byte limit, updates both documents and keeps leading code whitespace with the code. It leaves block
collection unchanged when two Code nodes produce consecutive pauses, so the caret can still miss the start of a sentence
spanning adjacent code.

The code is easy to read and to change, and its tests are to the point: The overlap variables make slicing clear, and a
direct clause test complements the Markdown regressions. The scanner must coordinate a masked string, a separate set of
whitespace starts and a special zero-width progress check, making its index handling harder to change.

The change follows the conventions of the code around it, in its code and in its tests: The mark type and shared offset
loop match the existing number handling, and the caret tests use the surrounding fixtures and assertion style. The large
group of new segment tests separates piecesIn and sentencesIn from the existing placeOf helper.


## Variant sonnet-5-5-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r5
* Last commit: 791c9d2e285c619e22a76eeb07846dc7c4a94632
* Letter: B
* Total: 8.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1040 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9255103 | 10 |
| cost | 3.399233 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff covers the three examples
across all three outputs, retains the byte limiter and updates both documents. Filling every code character with a
letter also hides leading space in a span immediately after a prose full stop, so the joined scan loses a previously
valid sentence boundary.

The code is easy to read and to change, and its tests are to the point: The shared mask and separate regression
assertions keep the fix focused, including checks for selections and numbered items. The names looked and lookedAt
obscure the distinction between the masked and original strings passed together to endsALongEnoughClause.

The change follows the conventions of the code around it, in its code and in its tests: The range type, default empty
list and offset translation follow the surrounding number-mark code, and the tests reuse heard and sentencesIn. The
additional sentenceTextsIn wrapper introduces a second way to express the same sentence assertion in
ReadingSegmentsTest.


## Variant sonnet-5-6-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r5
* Last commit: b97e92d6946fc9efa4669cf51a14ecd699c289a6
* Letter: F
* Total: 8.6
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 2691 | 3.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13338793 | 6.9 |
| cost | 4.595188 | 7.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff handles adjacent spans, shifted
list marks and the required examples while retaining the original byte limiter and documenting both cuts.
withCodeAsAWord leaves a whitespace-only span untouched, so between two line breaks it can still trigger a blank-line
sentence cut.

The code is easy to read and to change, and its tests are to the point: The numbered-item test deliberately puts
punctuation where a missing offset shift would expose it, and the observed cuts have independent assertions. The nested
sequences, reversed list and dropped duplicate in partsOfTheBlock make a two-direction walk harder to trace, and the
mask copies even plain prose.

The change follows the conventions of the code around it, in its code and in its tests: wordsOfCode fits beside wordsOf,
and the new tests use the same pieces, sentence and caret helpers as their surroundings. The sequence pipelines in
partsOfTheBlock depart from the local index-loop style used for scanning.


## Variant opus-5-5-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r5
* Last commit: b2c4edb84aaae010481d8af86c0544f5bc47d9ed
* Letter: D
* Total: 8.1
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2302 | 4.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 11863434 | 7.8 |
| cost | 5.132386 | 6.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The mask preserves prose separators
without letting whitespace-only code form a blank line, and both documents and all three examples are covered. Each Code
node still emits a pause on both sides, with no change to block collection to let the caret cross consecutive pauses
between adjacent spans.

The code is easy to read and to change, and its tests are to the point: The whitespace edge tests explain why the mask
needs special treatment, but the en-space sentinel depends on the precise whitespace rules of holdsABlankLine. In the
full-stop regression, a failed piece assertion prevents the highlight assertion from running independently.

The change follows the conventions of the code around it, in its code and in its tests: The range fields, offset
arithmetic, local test fixtures and piecesIn helper fit the neighboring code. The two nested for loops and assignment
compressed onto one line in withCodeAsLetters are denser than the surrounding scan.


## Variant opus-5-6-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r5
* Last commit: b8b688ea2e6d2644660b4bf0c3ed4682f5784974
* Letter: C
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 2051 | 5.1 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 10885722 | 8.5 |
| cost | 5.200391 | 6.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts respect marked ranges,
including adjacent spans and partial selections, and the examples, byte limit and documentation are covered.
withCodeAsAWord also replaces the first space in a span like ` next` immediately following a prose full stop, removing
the separator needed to preserve that prose cut.

The code is easy to read and to change, and its tests are to the point: The named stand-in and separate clause-length
check make it clear which text supplies the bytes, and the limit test deliberately forces a retreat to whitespace.
withCodeAsAWord unnecessarily builds and copies a string even when there are no code marks.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors the nearby
NumberMark representation and the joined scan shifts both in the same loop. The piecesIn helper sits beside sentencesIn,
and the caret cases follow the neighboring heard and caretIn assertions.


## Variant astra-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r5
* Last commit: 904d0c173165fe6080ead0817784da98924a884c
* Letter: A
* Total: 8.7
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1741 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 10619444 | 8.7 |
| cost | 5.144308 | 6.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: CodeMark reaches both cuts, the byte
limit still uses the original text, and the tests and both documents cover the requested behavior. One edge remains:
keeping all leading space for sentences leaves a space-only code span between two line breaks visible to
holdsABlankLine, so it can split a sentence.

The code is easy to read and to change, and its tests are to the point: The overlap calculation and canCross make
selection and adjacent-span behavior easy to follow, and the tests isolate each observed cut. Deriving keepLeadingSpace
from the negation of cutsAtClauses couples two distinct decisions.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open offsets, and the tests use the existing JUnit assertions, caretIn and sentencesIn. The new caret cases sit
before the selection section rather than with the other caret cases.


## Variant fable-r5

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r5
* Last commit: 6a331bb560d1944fe75cdffbf784d88fb00b1579
* Letter: G
* Total: 8.3
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 1590 | 6.5 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10946500 | 8.5 |
| cost | 6.829203 | 5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The three examples, prose punctuation,
original UTF-8 lengths and both documentation updates are covered. A space-only span between line breaks is left visible
to holdsABlankLine, and block collection is unchanged for consecutive pauses between adjacent code spans.

The code is easy to read and to change, and its tests are to the point: The separate punctuation and byte checks are
clear, and the multibyte clause test would catch measuring the replacement letters instead of the original text. The
long-piece fixture puts whitespace exactly at the limit, so it cannot distinguish whitespace fallback from a hard cut.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks, named
constant and small predicate functions match the surrounding Kotlin. The new piecesIn helper sits with the existing
helpers, and the JUnit cases follow the same descriptive naming and expected-first assertions.

