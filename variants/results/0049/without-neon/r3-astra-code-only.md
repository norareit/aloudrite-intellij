# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sonnet-5-6-r3, fable-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.8 | sonnet-5-6-r3, fable-r3 |
| 3 | 9 | opus-5-6-r3 |
| 4 | 8.8 | sol-r3 |
| 5 | 8.7 | sonnet-5-5-r3 |
| 6 | 8.4 | opus-5-5-r3 |
| 7 | 8 | astra-r3 |

## Without each criterion

* Without `open-findings`: sonnet-5-6-r3, fable-r3
* Without `checks`: sonnet-5-6-r3, fable-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sonnet-5-6-r3, fable-r3
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3, fable-r3
* Without `The change follows the conventions of the code around it, in its code and in its tests`: sonnet-5-6-r3,
  fable-r3

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-code-only.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
* Re-weighted from the report:
  .variants/0049-punctuation-in-inline-code-cuts-the-sentence/scores-2026-12-24T031052.543Z.json
* The variants were cut from: eb18c88a9e7c63c90c9d2fcb184ad30dd181fb02

## Weights

* time: 0
* review-rounds: 0
* blocking-findings: 0
* open-findings: 2
* checks: 2
* tokens: 0
* cost: 0
* Every requirement of the spec is met, and nothing it does not ask for is built: 4
* The code is easy to read and to change, and its tests are to the point: 3
* The change follows the conventions of the code around it, in its code and in its tests: 2

## Cases

| case | blocks | reported on | present in |
| --- | --- | --- | --- |
| 1 | yes | opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 2 | yes | opus-5-5-r3 | - |
| 3 | yes | opus-5-5-r3, sonnet-5-6-r3 | sol-r3, sonnet-5-5-r3, opus-5-6-r3, astra-r3 |
| 4 | yes | opus-5-5-r3, sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 5 | yes | opus-5-6-r3, sonnet-5-6-r3, fable-r3, sonnet-5-5-r3, sol-r3 | opus-5-5-r3, astra-r3 |
| 6 | no | opus-5-6-r3 | sonnet-5-5-r3 |
| 7 | yes | opus-5-6-r3, sonnet-5-6-r3, fable-r3, sonnet-5-5-r3 | opus-5-5-r3 |
| 8 | no | opus-5-6-r3 | sonnet-5-6-r3, opus-5-6-r3 |
| 9 | no | sonnet-5-6-r3 | - |
| 10 | no | sonnet-5-6-r3 | sonnet-5-6-r3, opus-5-5-r3 |
| 11 | no | fable-r3 | - |
| 12 | no | fable-r3 | - |
| 13 | no | sonnet-5-5-r3 | - |
| 14 | no | sonnet-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, fable-r3 |
| 15 | no | sonnet-5-5-r3 | - |
| 16 | yes | sonnet-5-5-r3 | - |
| 17 | no | sonnet-5-5-r3 | - |
| 18 | no | sonnet-5-5-r3 | sonnet-5-5-r3 |
| 19 | yes | astra-r3, sol-r3 | opus-5-5-r3, astra-r3 |
| 20 | no | astra-r3 | - |
| 21 | yes | astra-r3 | sol-r3 |
| 22 | no | astra-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, fable-r3 |
| 23 | no | sol-r3 | - |

### Case 1

Problem: When adjacent inline code spans leave two consecutive silences, the caret's block walk stops between them and
omits the beginning of the highlighted sentence.

* Reported on opus-5-5-r3: `S1` in review-2026-12-24T022043Z-openai-gpt-6.2-sol.md
* sol-r3: present. The changed whitespace scan cannot restore parts excluded by the unchanged single-silence block walk.
  Both spans retain their surrounding pauses.
* sonnet-5-5-r3: present. SpokenMarkdown keeps the pauses on both sides of each span and partsOfTheBlock still only
  crosses a single silence.
* sonnet-5-6-r3: present. wordsOfInlineCode adds marks but leaves both pauses. The block walk still cannot reach the
  first span across two silences.
* opus-5-5-r3: absent. nextWordsOfTheBlock crosses the run when codeMeetsCode holds. The linked second span is covered
  by a caret test starting at Use.
* opus-5-6-r3: present. Each Code still emits two surrounding pauses. Only sentenceStartsOf changes in Sentences.kt,
  leaving the single-silence walk intact.
* astra-r3: present. The new marks are collected from already selected block parts. Nothing bridges the adjacent spans'
  consecutive raw silences.
* fable-r3: present. The sentence calculation changes only after block collection. Adjacent spans still put two pauses
  between words, beyond the original walk's reach.

### Case 2

Problem: Crossing arbitrary runs of silences lets a caret after a thematic break reach back to an empty numbered item
sharing the paragraph's block ID.

* Reported on opus-5-5-r3: `S2` in review-2026-12-24T022721Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The single-silence traversal is retained, so an empty item across the break is not brought into the
  block.
* sonnet-5-5-r3: absent. The existing block walk still stops at the multiple silences around a thematic break.
* sonnet-5-6-r3: absent. The diff changes mark collection, not the block walk that stops at consecutive structural
  silences.
* opus-5-5-r3: absent. Crossing more than one silence requires code on both sides. A test expects only Then wait. after
  the break.
* opus-5-6-r3: absent. The original one-silence limit in partsOfTheBlock is unchanged.
* astra-r3: absent. Only sentenceStartsOf changes in Sentences.kt. The caret cannot cross multiple structural silences.
* fable-r3: absent. No change allows partsOfTheBlock to skip a run of pauses on the strength of the block ID alone.

### Case 3

Problem: No test detects omission of the offset applied to the second operand's code marks in PlacedWords.plus when a
list number precedes code.

* Reported on opus-5-5-r3: `C1` in review-2026-12-24T023431Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-6-r3: `C3` in review-2026-12-24T020448Z-anthropic-claude-opus-5-5.md
* sol-r3: present. Both ordered-item checks use foo? bar. Neither checks the mark coordinates or punctuation outside the
  unshifted mark.
* sonnet-5-5-r3: present. The only numbered code example is foo? bar, whose question mark remains masked even if the
  offset is dropped.
* sonnet-5-6-r3: absent. The additional foo bar? x case puts the question mark beyond the unshifted mark and asserts
  both cuts.
* opus-5-5-r3: absent. The numbered a.b. c case checks pieces and sentences. Its second period is at joined index 6,
  outside an unshifted [0,6) mark.
* opus-5-6-r3: present. Both numbered-item tests use foo? bar. The question mark and space at joined indices 6 and 7
  remain inside an unshifted [0,8) mark.
* astra-r3: present. The piece and sentence tests both use foo? bar after the number, so the unshifted eight-character
  mark still covers the boundary.
* fable-r3: absent. PlacedPartsTest directly expects CodeMark(3, 9) for the numbered a.b. c item, not CodeMark(0, 6).

### Case 4

Problem: New Kotlin lines exceed the project's 120-character width.

* Reported on opus-5-5-r3: `C2` in review-2026-12-24T023431Z-anthropic-claude-opus-5-5.md
* Reported on sonnet-5-5-r3: `C3` in review-2026-12-24T023152Z-claude-opus-5-5.md
* sol-r3: present. Added assertions in PartOfTheFileTest and ReadingSegmentsTest reach 134 and 133 characters
  respectively.
* sonnet-5-5-r3: present. TextPieces.kt is now within the limit, but the new wait and then assertions in
  PartOfTheFileTest are 130 and 131 characters.
* sonnet-5-6-r3: present. The clause condition in TextPieces.kt is 133 characters, and the slice comment and several
  test lines also exceed the limit.
* opus-5-5-r3: absent. The clause check, block comment and test assertions are wrapped. No added Kotlin line exceeds 120
  characters.
* opus-5-6-r3: present. The clause condition in TextPieces.kt is 130 characters. Several comments and test lines also
  exceed 120.
* astra-r3: present. The caret assertions reach 131 characters and two ReadingSegmentsTest assertions are 128
  characters.
* fable-r3: present. The clause condition is 133 characters and the slice mapping is 134. There are also overlong test
  lines.

### Case 5

Problem: Masking a code span's leading whitespace hides the only separator after a prose period, merging highlight
sentences and moving the caret start backward.

* Reported on opus-5-6-r3: `S1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `S1` in review-2026-12-24T014648Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-24T015938Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The first whitespace cue comes from the original text. The scanner can cut before a masked space, with
  tests for both blank and nonblank following spans.
* sonnet-5-5-r3: absent. The scanner finds whitespace in text and the fill preserves the leading run. The period between
  README.md and the next span is tested.
* sonnet-5-6-r3: absent. standInFor preserves whitespace and the loop finds it in the original text. The Stop. example
  tests both the range and the caret.
* opus-5-5-r3: present. withCodeAsLetters replaces every character from mark.start, and the scanner looks for whitespace
  only in marks. The prose period loses its separator.
* opus-5-6-r3: absent. The fill starts at the first non-whitespace character or the mark end. Both leading-space and
  blank spans have sentence and caret tests.
* astra-r3: present. textForCuts fills the whole span with letters and both whitespace checks read forCuts, so the
  initial space cannot trigger a check of the prose period.
* fable-r3: absent. The mask skips leading whitespace and leaves all-blank spans alone. Both Done. examples check the
  range and caret.

### Case 6

Problem: A failing pre-fix piece assertion prevents the sentence assertion from reporting its own outcome for a.b. c and
the long comma example.

* Reported on opus-5-6-r3: `P1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* sol-r3: absent. The full-stop and comma examples each have separate LeavesTheCodeWhole and DoesNotEndTheSentence
  checks.
* sonnet-5-5-r3: present. Both the useLine and writeLine tests assert pieces before sentences in the same method. A
  piece failure skips the second assertion.
* sonnet-5-6-r3: absent. The one-piece tests and the sentence-runs-through tests are separate for both inputs.
* opus-5-5-r3: absent. Separate test methods check the pieces and sentences of fullStopAndWhiteSpaceInCode and
  longCodeWithCommasInASentence.
* opus-5-6-r3: absent. The full-stop and long-comma cases each have distinct EndsNoPiece and EndsNoSentence tests.
* astra-r3: absent. The piece and sentence expectations for use and write are in four separate tests.
* fable-r3: absent. Each example has an independent one-piece test and sentence test.

### Case 7

Problem: PlacedWords.plus and sentenceStartsOf independently implement the same addition of a preceding text length to
both CodeMark endpoints.

* Reported on opus-5-6-r3: `C1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-6-r3: `C1` in review-2026-12-24T014648Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: absent. Both places use the same internal CodeMark.shiftedBy implementation.
* sonnet-5-5-r3: absent. plus and sentenceStartsOf both call the single shiftedBy method.
* sonnet-5-6-r3: absent. Both joins call CodeMark.shiftedBy with the preceding length.
* opus-5-5-r3: present. plus constructs a CodeMark adding text.length twice, while sentenceStartsOf constructs another
  adding passed to both endpoints.
* opus-5-6-r3: absent. Both joins delegate endpoint translation to CodeMark.after.
* astra-r3: absent. The map and mapTo operations both delegate to CodeMark.shiftedBy.
* fable-r3: absent. CodeMark.shifted owns the arithmetic for both joins.

### Case 8

Problem: Masking copies the entire text even when the code-mark list is empty.

* Reported on opus-5-6-r3: `C2` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* sol-r3: absent. withCodeMasked checks code.isEmpty() before allocating the copy.
* sonnet-5-5-r3: absent. withCodeAsLetters returns the original text immediately when code.isEmpty().
* sonnet-5-6-r3: present. withCodeAsLetters unconditionally creates the character array and constructs a string from it.
* opus-5-5-r3: absent. withCodeAsLetters returns text before constructing the StringBuilder for an empty list.
* opus-5-6-r3: present. withTheCodeAsLetters always calls toCharArray and String(characters), even when the loop has no
  marks.
* astra-r3: absent. textForCuts bypasses both array creation and concatToString for prose.
* fable-r3: absent. The empty-list check returns text before toCharArray.

### Case 9

Problem: Masking materializes a collection of all code character indices and a second filtered index collection on each
scan.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-24T015722Z-openai-gpt-6.2-sol.md
* sol-r3: absent. withCodeMasked calls fill for each mark without materializing character indices.
* sonnet-5-5-r3: absent. Each mark uses firstOrNull and an array fill, not flatMap and filterNot.
* sonnet-5-6-r3: absent. The inner loop applies standInFor directly to each character in the array.
* opus-5-5-r3: absent. Nested loops write directly to the StringBuilder without collecting indices.
* opus-5-6-r3: absent. firstOrNull finds the fill start for each mark without building index lists.
* astra-r3: absent. textForCuts fills the array directly over each mark's bounds.
* fable-r3: absent. A range search followed by array fill replaces any need for index lists.

### Case 10

Problem: The comment explaining the numbered-item regression gives a condition that also holds without detecting a
missing shift, rather than locating the punctuation beyond the unshifted mark.

* Reported on sonnet-5-6-r3: `C4` in review-2026-12-24T021142Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. There is no comment on a targeted shift regression to make this claim.
* sonnet-5-5-r3: not-applicable. There is no added comment explaining a shift-sensitive test input.
* sonnet-5-6-r3: present. The comment says the code ends farther from the item start than its length. That is true for
  any prefix and does not explain why the question mark escapes an unshifted mark.
* opus-5-5-r3: present. The comment compares the punctuation position with the number's length. The question mark and
  space in foo? bar are also past that prefix. The relevant bound is the unshifted code length.
* opus-5-6-r3: not-applicable. There is no explanatory comment on a shift-sensitive numbered-item regression.
* astra-r3: not-applicable. The numbered-item tests contain no explanation of a special punctuation position.
* fable-r3: not-applicable. The test asserts the exact mark coordinates directly and has no comment explaining a choice
  of punctuation.

### Case 11

Problem: The bugfix diff includes the unrelated variant-run definitions variants/build-opus-sol.json and
variants/build-sol-opus.json.

* Reported on fable-r3: `P1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T030140Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T030524Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `P1` in review-2026-12-24T030946Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. Only Kotlin files and the two Markdown documents appear in the diff.
* sonnet-5-5-r3: absent. The diff contains no variant-run configuration files.
* sonnet-5-6-r3: absent. No files under variants/ are changed relative to the supplied base.
* opus-5-5-r3: absent. The supplied diff contains only Kotlin and documentation changes, not the run definitions.
* opus-5-6-r3: absent. Neither variants JSON path appears in the supplied diff.
* astra-r3: absent. The supplied file changes do not include either JSON definition.
* fable-r3: absent. The supplied diff from the cut point contains neither definition, unlike the branch-wide comparison
  described in the reviews.

### Case 12

Problem: A test name puts a sentence end after a closer although the input places the question mark inside code before
the closing parenthesis.

* Reported on fable-r3: `C2` in review-2026-12-24T030524Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The name aCloserAfterCodeDoesNotExposePunctuationInTheCode puts the closer after the code.
* sonnet-5-5-r3: absent. The grouped closing-mark test does not claim the question mark comes after the parenthesis.
* sonnet-5-6-r3: absent. The test covering the parenthesis case names the sentence end before the closer.
* opus-5-5-r3: absent. The grouped test describes a sentence end at the end of code or before a closer, not after it.
* opus-5-6-r3: absent. The grouped test containing Run (`x?`) more. says BeforeACloser.
* astra-r3: absent. The test correctly names a closer after code containing a question mark.
* fable-r3: absent. TextPiecesTest and ReadingSegmentsTest both now say AtTheEndOfCodeBeforeACloserOutsideIt.

### Case 13

Problem: The checked selection task in the plan omits the trailing comma in the expected piece two. three, contrary to
the test.

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The test expectation is visible but the checked plan entry is not.
* sonnet-5-5-r3: not-judged. The test includes the comma. The final plan is excluded, so its expected value cannot be
  verified.
* sonnet-5-6-r3: not-judged. The test expects the comma but the plan text is unavailable for comparison.
* opus-5-5-r3: not-judged. The selection test includes the comma, but the checked task is not in the material.
* opus-5-6-r3: not-judged. The expected piece is visible in the test, not the excluded plan.
* astra-r3: not-judged. The comma is in the assertion, but no plan is supplied to compare with it.
* fable-r3: not-judged. The diff shows the selection assertion only, not the checked task.

### Case 14

Problem: The documentation changes rewrap unrelated prose outside the requested sentence-cutting and inline-code
descriptions.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: present. The diff changes unrelated README line breaks and splits off 1.6.1 and of in the guide's Unicode
  discussion.
* sonnet-5-5-r3: present. The README has 22 hunks and the guide separately rewraps the section about Unicode and emoji.
* sonnet-5-6-r3: present. Numerous README paragraphs and the guide's piper-phonemize discussion have unrelated
  line-break changes.
* opus-5-5-r3: absent. Each document has a single hunk confined to the requested description.
* opus-5-6-r3: present. The diff also reflows the README's audio-output discussion and the guide's Unicode paragraph.
* astra-r3: absent. The README and guide changes are limited to the two requested passages.
* fable-r3: present. The documentation hunks include reflow of audio playback prose and the guide's non-BMP character
  explanation.

### Case 15

Problem: The plan fails to describe the revised treatment of leading code whitespace and its sentence-range and caret
regression tests.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-24T021950Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The original-text cue and new regression tests are visible, but the diff omits the plan.
* sonnet-5-5-r3: not-judged. The implementation and both tests are present. The final approach and R3 tasks in plan.md
  cannot be checked.
* sonnet-5-6-r3: not-judged. The diff preserves whitespace and adds the Stop. tests, but does not show whether the plan
  records them.
* opus-5-5-r3: not-applicable. The mask still covers all whitespace. There is no leading-space revision or associated
  regression pair to document.
* opus-5-6-r3: not-judged. The leading-space fix and tests are visible, but the plan describing them is excluded.
* astra-r3: not-applicable. The fill still masks the entire span and there is no leading-space follow-up to describe.
* fable-r3: not-judged. The code and tests show the change, but the corresponding plan tasks are unavailable.

### Case 16

Problem: A single commit combines the prose-boundary behavior fix with the independent code-mark translation refactor.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-24T021950Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The diff shows the whitespace cue and shift helper but contains no per-commit history.
* sonnet-5-5-r3: not-judged. Both changes are in the final tree, but an aggregate diff cannot show whether a single
  commit combined them.
* sonnet-5-6-r3: not-judged. The whitespace rule and shiftedBy are visible only as an aggregate change.
* opus-5-5-r3: not-applicable. The diff neither preserves leading whitespace nor extracts the duplicated shift.
* opus-5-6-r3: not-judged. The diff shows leading-space preservation and CodeMark.after, but not their commit
  boundaries.
* astra-r3: not-applicable. The boundary fix is absent, so it cannot be combined with the shift helper in this change.
* fable-r3: not-judged. The supplied diff cannot establish which commits introduced the leading-space fix and shifted.

### Case 17

Problem: In piecesAtSentencesAndBlocks the name text refers to the masked copy, obscuring which string is actually
measured and cut.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-24T023152Z-claude-opus-5-5.md
* sol-r3: absent. prose holds the mask and text holds the original characters.
* sonnet-5-5-r3: absent. text is the original parameter and withCodeAsWords is the masked copy.
* sonnet-5-6-r3: absent. searched holds the mask, while text remains the input.
* opus-5-5-r3: absent. text is the original input and marks is the masked view.
* opus-5-6-r3: absent. The function names the masked string prose and the original text.
* astra-r3: absent. The masked copy is named forCuts and the original remains text.
* fable-r3: absent. The search copy is named searched, distinct from text.

### Case 18

Problem: The whitespace loop consumes runs and checks for blank lines in the original text instead of the masked copy,
allowing whitespace hidden by the mask to enter the cut logic.

* Reported on sonnet-5-5-r3: `P4` in review-2026-12-24T023610Z-claude-opus-5-5.md
* sol-r3: absent. The original character is only a cue. The run is consumed and the blank-line substring taken from
  prose, with a separate advance for a masked cue.
* sonnet-5-5-r3: present. The run and substring use text even where withCodeAsWords hides internal whitespace. Only
  punctuation checks use the mask, leaving blank-line handling dependent on parser normalization.
* sonnet-5-6-r3: absent. The loop reads text, but standInFor preserves every whitespace character, so there is no
  whitespace hidden by this mask.
* opus-5-5-r3: absent. Both whitespace checks and the substring for holdsABlankLine use marks.
* opus-5-6-r3: absent. prose determines the start and end of the run. The original substring spans only whitespace
  visible in prose.
* astra-r3: absent. The loop and blank-line substring both use forCuts.
* fable-r3: absent. The run and its substring both come from searched, the masked copy.

### Case 19

Problem: The README and Markdown guide retain overlong prose that the required Markdown wrapper would split.

* Reported on astra-r3: `C1` in review-2026-12-24T022419Z-claude-opus-5-5.md
* Reported on sol-r3: `C1` in review-2026-12-24T015111Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The diff contains the README-wide line splits and the guide's separate Unicode rewrap, not just the
  new inline-code wording.
* sonnet-5-5-r3: absent. The broad README reflow and guide's Unicode hunk split the previously overlong prose.
* sonnet-5-6-r3: absent. The README and guide include the full set of prose line splits, including the preview and
  Unicode passages.
* opus-5-5-r3: present. The README hunk retains the overlong preview sentence and neither file includes the other prose
  splits visible against the common base.
* opus-5-6-r3: absent. The diff splits the long README prose and both overlong lines of the guide's Unicode section.
* astra-r3: present. Only the two inline-code passages change. The overlong README context and the guide's long Unicode
  lines from the common base remain unsplit.
* fable-r3: absent. The README's long paragraphs and the guide's piper-phonemize and emoji lines are rewrapped.

### Case 20

Problem: The PlacedWords.slice comment describes number marks but omits why a partially selected code mark must be
clipped and retained.

* Reported on astra-r3: `C2` in review-2026-12-24T022419Z-claude-opus-5-5.md
* sol-r3: absent. The comment explicitly describes clipping to retain a partial code selection.
* sonnet-5-5-r3: absent. The comment says the included parts of code marks survive because a part may start or end
  inside code.
* sonnet-5-6-r3: absent. The comment contrasts contained number marks with code marks cut to the selection.
* opus-5-5-r3: absent. The comment explains that the overlapping part is kept because selections can start or end inside
  code.
* opus-5-6-r3: absent. The comment says a slice can begin or end inside inline code and the mark is cut to fit.
* astra-r3: absent. The comment now explains why the portion of a code mark within the slice still counts as code.
* fable-r3: absent. The overlap rule and the reason involving a selection inside code are documented.

### Case 21

Problem: A new Kotlin comment ends its final line with a full stop, contrary to the surrounding comment style.

* Reported on astra-r3: `C3` in review-2026-12-24T023153Z-claude-opus-5-5.md
* sol-r3: present. The slice comment follows the convention, but the new two-line comment in TextPieces.kt ends with
  'keep the code whole.' unlike surrounding comments.
* sonnet-5-5-r3: absent. The added slice and masking comment blocks have no terminal full stop.
* sonnet-5-6-r3: absent. The slice explanation and other added comments omit a final full stop.
* opus-5-5-r3: absent. The slice comment ends with code without a terminal period, as do the other new comment blocks.
* opus-5-6-r3: absent. The period after them is between sentences of the slice comment. Its final line has no period.
* astra-r3: absent. The final line of the corrected slice comment ends in still counts as code without a period.
* fable-r3: absent. The new comment blocks, including the slice explanation, end without a period.

### Case 22

Problem: The legacy segmentation comparison still uses the mutable Markdown listening sample with a code-unaware
splitter as its oracle, so adding punctuated code can fail a correct implementation.

* Reported on astra-r3: `C4` in review-2026-12-24T023703Z-openai-gpt-6.2-sol.md
* sol-r3: present. The new tests are inserted around the common comparison without replacing its sample or supplying
  code marks to the legacy oracle.
* sonnet-5-5-r3: present. ReadingSegmentsTest only appends tests, leaving the original sample comparison and its
  code-unaware expectations intact.
* sonnet-5-6-r3: present. The existing sample oracle is untouched and piecesOf defaults to an empty code list.
* opus-5-5-r3: present. ReadingSegmentsTest adds a helper and later regressions but leaves the common sample-based
  legacy comparison unchanged. The one-argument splitter has no marks.
* opus-5-6-r3: present. The common legacy test still reads the sample. The new marked cases are separate and do not
  change the unmarked expected pieces.
* astra-r3: absent. theSegmentsAreTheOnesTheServiceCutBefore replaces the file read with a fixed logbook fixture
  containing only cases where the cuts should agree.
* fable-r3: present. The added segmentation and direct cutter tests do not replace the sample in the existing legacy
  comparison.

### Case 23

Problem: The slice comment suggests that cut number marks are retained whole and omits that the end offset is exclusive.

* Reported on sol-r3: `C2` in review-2026-12-24T015111Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The revised comment explicitly excludes end and says only number marks wholly inside the slice are
  kept.
* sonnet-5-5-r3: absent. The slice description says the end is excluded and the number marks lie within the slice.
* sonnet-5-6-r3: absent. The comment specifies up to and not including end and keeps the number marks that lie within
  those characters.
* opus-5-5-r3: absent. The comment states that end is excluded and number marks must lie within the slice.
* opus-5-6-r3: absent. The original half-open range and contained-number description are retained.
* astra-r3: absent. The comment says the slice excludes end and keeps only whole number marks.
* fable-r3: absent. The comment retains the exclusive end and the containment rule for numbers.

## Variant sol-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r3
* Last commit: c56d52c45ca3de01b3959573029a9d8cebac7fc8
* Letter: G
* Total: 8.8
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1731 | 9.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 9685814 | 9.9 |
| cost | 3.309248 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The scanner lets leading code whitespace
confirm an outside sentence end without consuming the code, masks internal punctuation and keeps the original byte
limiter. The three regressions cover pieces, highlights and caret starts, and both documents state the rule.

The code is easy to read and to change, and its tests are to the point: CodeMark.within and shiftedBy encapsulate the
range arithmetic well. The scanner enters a whitespace run on the original text but advances on the masked text,
requiring a separate zero-progress check, and the between-spans caret test trims and filters the output rather than
checking it exactly.

The change follows the conventions of the code around it, in its code and in its tests: The mark propagation follows the
number-mark loop, and the main regressions use the existing JUnit and segment helpers. The between-spans caret case
instead extracts and normalizes Words directly from whatToRead, unlike the nearby heard assertions.


## Variant sonnet-5-5-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r3
* Last commit: 71fd415ab03ffc3d84d637eb3a601cec25878cd6
* Letter: E
* Total: 8.7
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1851 | 9 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13172845 | 7.3 |
| cost | 4.263982 | 7.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts consult code marks, preserve
outside punctuation and the byte limit, and both documents describe the change. The three example tests filter the
engine output to matching fragments, and the failing piece assertion for a.b. c would prevent its highlight assertion
from independently demonstrating the pre-fix failure.

The code is easy to read and to change, and its tests are to the point: The shared shift helper and no-code fast path
are clear. The tests repeatedly search pieces by substring instead of asserting the short output lists, and the
selection's hard-coded + 5 depends on the spelling of the fixture.

The change follows the conventions of the code around it, in its code and in its tests: The code follows the existing
mark and block-offset patterns, and the caret cases use heard and caretIn. The new piecesIn helper rebuilds segments
from Markdown rather than taking the segments already passed to sentencesIn, so paired assertions use different setup
paths.


## Variant sonnet-5-6-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r3
* Last commit: b1dc9efa8eff5c15c298252aca88388f4d3a9f35
* Letter: C
* Total: 9.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2141 | 7.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11385295 | 8.5 |
| cost | 3.935106 | 8.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The parser marks code, both scans ignore
its punctuation and closers, and the original whitespace and byte counts remain available for prose boundaries and the
engine limit. Separate tests cover each reported cut, including caret starts, and the README and guide explain the rule.

The code is easy to read and to change, and its tests are to the point: wordsOfInlineCode and shiftedBy make the mark's
origin and movement clear, and the second numbered-item example specifically detects a missed shift. withCodeAsLetters
allocates a character array and a new string even when there are no marks.

The change follows the conventions of the code around it, in its code and in its tests: The half-open marks and
filter/map slicing mirror the existing number handling. The descriptive JUnit methods use the existing placeOf,
segmentsOf, sentencesIn and heard helpers and keep the expected outputs explicit.


## Variant opus-5-5-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r3
* Last commit: 7714382b727c4270898df90529aae5f0c0e93539
* Letter: A
* Total: 8.4
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2141 | 7.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 3 | 7.5 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 13448372 | 7.2 |
| cost | 6.057468 | 5.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The marks protect both cuts, and the
diff covers all three examples, the byte limit and both documents. But withCodeAsLetters also hides leading spaces, so
in Done.` next` here. the joined sentence scan loses the previously visible space after the prose full stop, changing
the highlight and caret start.

The code is easy to read and to change, and its tests are to the point: The tests isolate the reported cuts and check
shifted marks, selections and adjacent spans. The new block walk makes readers reason about index distance, silence runs
and code endpoints together, and the offset arithmetic for moving a CodeMark is repeated in two places.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open range convention, and the new JUnit cases use the existing heard, caretIn and sentencesIn helpers. The grouped
closer check is less direct than the surrounding single-example assertions.


## Variant opus-5-6-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r3
* Last commit: 91cc581586cba6990fdf1e7ba36fe5005cde5817
* Letter: B
* Total: 9
* Rank: 3

| criterion | value | score |
| --- | --- | --- |
| time | 1801 | 9.2 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9630696 | 10 |
| cost | 4.690519 | 7.1 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use shifted and clipped code
marks, retain leading whitespace for preceding prose punctuation and measure bytes on the original text. The tests cover
all three examples across pieces, highlights and caret starts, plus the limit and outside punctuation, and both
documents state the rule.

The code is easy to read and to change, and its tests are to the point: CodeMark.after centralizes shifting, and the
tests make the leading-whitespace exception concrete. The masking helper copies even plain prose, and slice constructs
out-of-range marks for nonintersecting spans before filtering them out.

The change follows the conventions of the code around it, in its code and in its tests: The code parallels number marks
in PlacedWords and sentenceStartsOf, and the tests use the established JUnit names and caret helpers. Comparing whole
maps of expected and computed sentences is less direct than the adjacent list assertions.


## Variant astra-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r3
* Last commit: e4637e3bf25b43426aaa73352ef145ba190665b1
* Letter: F
* Total: 8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 1662 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 5 | 5 |
| checks | true | 10 |
| tokens | 10105324 | 9.5 |
| cost | 5.133612 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The code protects internal punctuation,
preserves byte-based cuts and supplies the requested tests and documentation. But textForCuts masks leading whitespace
too, so in Done.` next` here. the joined scan no longer recognizes the prose full stop before the code, changing the
sentence and caret behavior.

The code is easy to read and to change, and its tests are to the point: The clipping logic names both intersection
endpoints, and separate tests isolate the three examples' pieces and highlights. Replacing the existing
markdown-features.md comparison with a short hand-written example narrows regression coverage beyond the cases where the
old cutter should disagree.

The change follows the conventions of the code around it, in its code and in its tests: The mark type, shared scanner
and descriptive JUnit cases fit the surrounding code, and the selection test reuses placeOf. The existing sample-based
compatibility test now embeds a separate Markdown fixture instead of using the project's sample.


## Variant fable-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r3
* Last commit: f128fdb5c52c711a5e29d6742a73d385c77e4f20
* Letter: D
* Total: 9.8
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1690 | 9.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 11174661 | 8.6 |
| cost | 7.676605 | 4.3 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The shared scan masks code while
preserving whitespace needed by preceding prose, and the original text still supplies the bytes and pieces. All nine
reported outcomes and both documentation updates are present, with additional checks for selections, list numbers,
outside punctuation and the limit.

The code is easy to read and to change, and its tests are to the point: The mask has a no-code fast path and explains
the leading-space exception, while focused tests check clipping and multibyte clause lengths. The single-line filter/map
for clipping and the long clause condition make those two decisions harder to scan.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark sits alongside
NumberMark and follows its offset convention, and CODE_LETTER is grouped with the other character constants. The tests
use the existing suites, descriptive method names and direct assertions at both the cutter and Markdown levels.

