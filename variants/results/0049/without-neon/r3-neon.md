# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: fable-r3

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.6 | fable-r3 |
| 2 | 9.2 | sonnet-5-6-r3, opus-5-6-r3 |
| 4 | 9.1 | sol-r3 |
| 5 | 8.9 | sonnet-5-5-r3 |
| 6 | 8.2 | opus-5-5-r3, astra-r3 |

## Without each criterion

* Without `time`: fable-r3
* Without `review-rounds`: fable-r3
* Without `open-findings`: fable-r3
* Without `checks`: fable-r3
* Without `tokens`: fable-r3
* Without `cost`: fable-r3
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: fable-r3
* Without `The code is easy to read and to change, and its tests are to the point`: sonnet-5-6-r3, fable-r3 (differs
  from the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: fable-r3

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r3.json
* Scoring file: .variants/scoring-neon.json
* Scorer: agy, gemini-4-neon, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r3.json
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
| 1 | yes | sonnet-5-6-r3, sol-r3, sonnet-5-5-r3, opus-5-6-r3, fable-r3 | opus-5-5-r3, astra-r3 |
| 2 | yes | sonnet-5-6-r3, sonnet-5-5-r3, opus-5-6-r3, fable-r3 | opus-5-5-r3 |
| 3 | no | sonnet-5-6-r3 | - |
| 4 | yes | sonnet-5-6-r3, opus-5-5-r3 | sol-r3, sonnet-5-5-r3, opus-5-6-r3, astra-r3 |
| 5 | no | sonnet-5-6-r3 | sonnet-5-6-r3, opus-5-5-r3 |
| 6 | yes | sol-r3, astra-r3 | opus-5-5-r3, astra-r3 |
| 7 | no | sol-r3 | - |
| 8 | no | astra-r3 | - |
| 9 | yes | astra-r3 | sol-r3 |
| 10 | no | sonnet-5-5-r3 | - |
| 11 | no | sonnet-5-5-r3 | - |
| 12 | no | sonnet-5-5-r3 | - |
| 13 | yes | sonnet-5-5-r3 | - |
| 14 | yes | sonnet-5-5-r3, opus-5-5-r3 | sonnet-5-6-r3, opus-5-6-r3, fable-r3 |
| 15 | no | sonnet-5-5-r3 | - |
| 16 | no | sonnet-5-5-r3 | sonnet-5-5-r3, sonnet-5-6-r3 |
| 17 | no | opus-5-6-r3 | sonnet-5-5-r3 |
| 18 | no | opus-5-6-r3 | sonnet-5-6-r3, opus-5-6-r3 |
| 19 | no | fable-r3 | - |
| 20 | no | fable-r3 | - |
| 21 | no | astra-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-5-r3, opus-5-6-r3, fable-r3 |
| 22 | yes | opus-5-5-r3 | sol-r3, sonnet-5-5-r3, sonnet-5-6-r3, opus-5-6-r3, astra-r3, fable-r3 |
| 23 | yes | opus-5-5-r3 | - |

### Case 1

Problem: Masking leading white space inside inline code hides the white space cue after prose punctuation immediately
before the opening backtick, causing a prose sentence end outside inline code to stop ending the sentence.

* Reported on sonnet-5-6-r3: `S1` in review-2026-12-24T014648Z-openai-gpt-6.2-sol.md
* Reported on sol-r3: `S1` in review-2026-12-24T015938Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `S1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `S1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `S1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* sol-r3: absent. piecesAtSentencesAndBlocks in TextPieces.kt triggers boundary checks on text[index].isWhitespace()
  while checking endsASentence on the masked prose string, preserving prose sentence ends before code that starts with
  white space.
* sonnet-5-5-r3: absent. withCodeAsLetters in TextPieces.kt skips leading white space in each CodeMark before filling
  with 'a', keeping the white space cue after a preceding prose sentence end.
* sonnet-5-6-r3: absent. withCodeAsLetters in TextPieces.kt leaves white space inside code unmasked via standInFor, so a
  prose sentence end immediately before code starting with white space still ends the sentence.
* opus-5-5-r3: present. withCodeAsLetters in TextPieces.kt overwrites every character of each CodeMark with CODE_LETTER,
  including leading white space, and piecesAtSentencesAndBlocks scans white space only in marks, losing a prose sentence
  end immediately before code starting with white space.
* opus-5-6-r3: absent. withTheCodeAsLetters in TextPieces.kt starts filling after leading white space in each CodeMark,
  so prose punctuation directly before code starting with white space still ends the sentence.
* astra-r3: present. textForCuts in TextPieces.kt fills every character of each CodeMark with 'a', including leading
  white space, and piecesAtSentencesAndBlocks scans white space only in forCuts, hiding a prose sentence end immediately
  before code starting with white space.
* fable-r3: absent. withCodeAsLetters in TextPieces.kt starts filling at the first non-whitespace character of each
  CodeMark and leaves whitespace-only spans unmasked, preserving prose sentence ends before code.

### Case 2

Problem: Translating a CodeMark from part-local offsets into joined-text coordinates is duplicated in PlacedWords.plus
and sentenceStartsOf instead of living in one shared operation on CodeMark.

* Reported on sonnet-5-6-r3: `C1` in review-2026-12-24T014648Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r3: `C1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r3: `C1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `C1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* sol-r3: absent. CodeMark.shiftedBy in PlacedPart.kt owns the offset translation and is called by both PlacedWords.plus
  and sentenceStartsOf in Sentences.kt.
* sonnet-5-5-r3: absent. CodeMark.shiftedBy in PlacedPart.kt owns the offset translation and is called by both
  PlacedWords.plus and sentenceStartsOf in Sentences.kt.
* sonnet-5-6-r3: absent. CodeMark.shiftedBy in PlacedPart.kt owns the offset translation and is called by both
  PlacedWords.plus and sentenceStartsOf in Sentences.kt.
* opus-5-5-r3: present. CodeMark in PlacedPart.kt has no shift method; PlacedWords.plus constructs CodeMark(it.start +
  text.length, it.end + text.length) and sentenceStartsOf in Sentences.kt separately constructs CodeMark(passed +
  it.start, passed + it.end).
* opus-5-6-r3: absent. CodeMark.after in PlacedPart.kt owns the offset translation and is called by both
  PlacedWords.plus and sentenceStartsOf in Sentences.kt.
* astra-r3: absent. CodeMark.shiftedBy in PlacedPart.kt owns the offset translation and is called by both
  PlacedWords.plus and sentenceStartsOf in Sentences.kt.
* fable-r3: absent. CodeMark.shifted in PlacedPart.kt owns the offset translation and is called by both PlacedWords.plus
  and sentenceStartsOf in Sentences.kt.

### Case 3

Problem: Masking inline code allocates intermediate collections of character indices per scan instead of mutating a
character buffer directly.

* Reported on sonnet-5-6-r3: `C2` in review-2026-12-24T015722Z-openai-gpt-6.2-sol.md
* sol-r3: absent. withCodeMasked in TextPieces.kt fills text.toCharArray() directly per mark without allocating index
  collections.
* sonnet-5-5-r3: absent. withCodeAsLetters in TextPieces.kt finds the first non-whitespace index and calls
  characters.fill directly without allocating index collections.
* sonnet-5-6-r3: absent. withCodeAsLetters in TextPieces.kt mutates text.toCharArray() directly in loops over each mark
  without allocating index collections.
* opus-5-5-r3: absent. withCodeAsLetters in TextPieces.kt mutates a StringBuilder in place with setCharAt without
  allocating index collections.
* opus-5-6-r3: absent. withTheCodeAsLetters in TextPieces.kt finds the first non-whitespace index and calls
  characters.fill directly without allocating index collections.
* astra-r3: absent. textForCuts in TextPieces.kt fills text.toCharArray() directly per mark without allocating index
  collections.
* fable-r3: absent. withCodeAsLetters in TextPieces.kt finds the first non-whitespace index and calls characters.fill
  directly without allocating index collections.

### Case 4

Problem: No test fails if the offset shift of code marks in PlacedWords.plus is removed, because the only numbered-item
tests with inline code have punctuation still covered by an unshifted mark.

* Reported on sonnet-5-6-r3: `C3` in review-2026-12-24T020448Z-anthropic-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C1` in review-2026-12-24T023431Z-anthropic-claude-opus-5-5.md
* sol-r3: present. The only tests joining a list number with inline code use "1. `foo? bar` is it. Next.", where an
  unshifted [0, 8) mark on "1, foo? bar" still covers '?' at index 6 and the space at index 7; no other test asserts
  shifted marks from PlacedWords.plus.
* sonnet-5-5-r3: present. The only test joining a list number with inline code uses "1. `foo? bar` is it. Next.", where
  an unshifted [0, 8) mark on "1, foo? bar" still covers '?' at index 6 and the space at index 7; no other test asserts
  shifted marks from PlacedWords.plus.
* sonnet-5-6-r3: absent. ReadingSegmentsTest.theEndOfInlineCodeThatBeginsANumberedItemEndsNeitherAPieceNorASentence
  tests "1. `foo bar? x` is it. Next.", where '?' sits at index 10 in "1, foo bar? x" past the unshifted [0, 10) range,
  so dropping the shift fails the test.
* opus-5-5-r3: absent. ReadingSegmentsTest.inlineCodeThatStartsANumberedItemIsMarkedAfterTheNumber tests "1. `a.b. c` is
  it.", where the second '.' sits at index 6 in "1, a.b. c" past the unshifted [0, 6) range, so dropping the shift fails
  the test.
* opus-5-6-r3: present. The only tests joining a list number with inline code use "1. `foo? bar` is it. Next.", where an
  unshifted [0, 8) mark on "1, foo? bar" still covers '?' at index 6 and the space at index 7; no other test asserts
  shifted marks from PlacedWords.plus.
* astra-r3: present. The only tests joining a list number with inline code use "1. `foo? bar` is it. Next.", where an
  unshifted [0, 8) mark on "1, foo? bar" still covers '?' at index 6 and the space at index 7; no other test asserts
  shifted marks from PlacedWords.plus.
* fable-r3: absent. PlacedPartsTest.theCodeMarkOfAnItemLiesAfterItsNumberAndBeforeItsFullStop directly asserts
  words.code == listOf(CodeMark(3, 9)) for "1. `a.b. c`", which fails immediately if PlacedWords.plus omits the shift.

### Case 5

Problem: The comment on the regression test for the PlacedWords.plus code-mark shift states a condition that also holds
for the earlier "1. `foo? bar`" test that fails to catch a missing shift.

* Reported on sonnet-5-6-r3: `C4` in review-2026-12-24T021142Z-anthropic-claude-opus-5-5.md
* sol-r3: not-applicable. This diff does not include a regression test or comment for the PlacedWords.plus code-mark
  shift.
* sonnet-5-5-r3: not-applicable. This diff does not include a regression test or comment for the PlacedWords.plus
  code-mark shift.
* sonnet-5-6-r3: present. The comment on theEndOfInlineCodeThatBeginsANumberedItemEndsNeitherAPieceNorASentence says the
  code "ends further from the start of the item than it is long", which is true of any code after a number including "1.
  `foo? bar`".
* opus-5-5-r3: present. The comment on inlineCodeThatStartsANumberedItemIsMarkedAfterTheNumber says the full stop and
  space "lie past the length of the number", which is also true of '?' and space at indices 6 and 7 in "1. `foo? bar`"
  (past the 3-character "1, ") even though the unshifted mark [0, 8) still covers them; the punctuation must lie at or
  past the length of the code itself.
* opus-5-6-r3: not-applicable. This diff does not include a regression test or comment for the PlacedWords.plus
  code-mark shift.
* astra-r3: not-applicable. This diff does not include a regression test or comment for the PlacedWords.plus code-mark
  shift.
* fable-r3: not-applicable. This diff checks the shifted CodeMark coordinates directly in PlacedPartsTest without a
  comment on an indirect punctuation-based shift test.

### Case 6

Problem: README.md and docs/reading-markdown.md were committed without running npx agentrite wrap, leaving overlong
lines unwrapped in the touched Markdown files.

* Reported on sol-r3: `C1` in review-2026-12-24T015111Z-anthropic-claude-opus-5-5.md
* Reported on astra-r3: `C1` in review-2026-12-24T022419Z-claude-opus-5-5.md
* sol-r3: absent. Both README.md (22 hunks) and docs/reading-markdown.md (2 hunks) are wrapped with npx agentrite wrap.
* sonnet-5-5-r3: absent. Both README.md (22 hunks) and docs/reading-markdown.md (2 hunks) are wrapped with npx agentrite
  wrap.
* sonnet-5-6-r3: absent. Both README.md (22 hunks wrapping pre-existing overlong lines) and docs/reading-markdown.md (2
  hunks wrapping the pre-existing overlong lines at lines 161 and 164) are wrapped.
* opus-5-5-r3: present. The diff touches only one hunk in README.md and one hunk in docs/reading-markdown.md, leaving
  pre-existing overlong lines (such as the 121-character and 125-character context lines in the edited README paragraph)
  unwrapped.
* opus-5-6-r3: absent. Both README.md (22 hunks) and docs/reading-markdown.md (2 hunks) are wrapped with npx agentrite
  wrap.
* astra-r3: present. The diff touches only one hunk in README.md and one hunk in docs/reading-markdown.md, leaving
  pre-existing overlong lines (such as the 121-character and 125-character context lines in the edited README paragraph)
  unwrapped.
* fable-r3: absent. Both README.md (22 hunks) and docs/reading-markdown.md (2 hunks) are wrapped with npx agentrite
  wrap.

### Case 7

Problem: The comment on PlacedWords.slice misstates how number marks are kept when a slice cuts them and omits that the
slice range runs up to and not including end.

* Reported on sol-r3: `C2` in review-2026-12-24T015111Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. The comment on PlacedWords.slice states "from start up to and not including end" and "Only number
  marks wholly inside the slice are kept".
* sonnet-5-5-r3: absent. The comment on PlacedWords.slice states that the slice runs from start up to and not including
  end and keeps number marks that lie within it.
* sonnet-5-6-r3: absent. The comment on PlacedWords.slice states that the slice runs from start up to and not including
  end and keeps number marks that lie within it.
* opus-5-5-r3: absent. The comment on PlacedWords.slice states that the slice runs from start up to and not including
  end and keeps number marks that lie within it.
* opus-5-6-r3: absent. The comment on PlacedWords.slice states that the slice runs from start up to and not including
  end and keeps number marks that lie within it.
* astra-r3: absent. The comment on PlacedWords.slice states "from start up to and not including end keeps only whole
  number marks".
* fable-r3: absent. The comment on PlacedWords.slice states that the slice runs from start up to and not including end
  and keeps number marks that lie within it.

### Case 8

Problem: The comment on PlacedWords.slice mentions only number marks and omits that code marks are clipped to the slice.

* Reported on astra-r3: `C2` in review-2026-12-24T022419Z-claude-opus-5-5.md
* sol-r3: absent. The comment on PlacedWords.slice explains that a code mark is clipped to the slice so a partial
  selection of code stays marked.
* sonnet-5-5-r3: absent. The comment on PlacedWords.slice explains that code marks keep the parts that lie within the
  slice.
* sonnet-5-6-r3: absent. The comment on PlacedWords.slice explains that code marks are cut to the slice because a
  selection may start or end inside inline code.
* opus-5-5-r3: absent. The comment on PlacedWords.slice explains that a code mark is kept for the part of it that lies
  within the slice.
* opus-5-6-r3: absent. The comment on PlacedWords.slice explains that a code mark is cut to the part that lies within
  the slice.
* astra-r3: absent. The comment on PlacedWords.slice explains that the part of each code mark within the slice still
  counts as code.
* fable-r3: absent. The comment on PlacedWords.slice explains that a code mark keeps the part of it that lies within the
  slice.

### Case 9

Problem: A new comment in production Kotlin code ends its final line with a full stop, breaking the codebase convention
where comments end without a trailing full stop.

* Reported on astra-r3: `C3` in review-2026-12-24T023153Z-claude-opus-5-5.md
* sol-r3: present. The added comment in TextPieces.kt ends its final line with a full stop: "// stop before that white
  space to keep the code whole.".
* sonnet-5-5-r3: absent. No added or modified Kotlin comment block in the diff ends its final line with a full stop.
* sonnet-5-6-r3: absent. No added or modified Kotlin comment block in the diff ends its final line with a full stop.
* opus-5-5-r3: absent. No added or modified Kotlin comment block in the diff ends its final line with a full stop.
* opus-5-6-r3: absent. No added or modified Kotlin comment block in the diff ends its final line with a full stop (the
  period in PlacedPart.kt is on the first line of a two-line comment).
* astra-r3: absent. The trailing full stop on the PlacedWords.slice comment was removed, and no other added or modified
  Kotlin comment block ends with a full stop.
* fable-r3: absent. No added or modified Kotlin comment block in the diff ends its final line with a full stop.

### Case 10

Problem: The checked selection-test task in plan.md still names the wrong expected piece ("two. three" instead of "two.
three,").

* Reported on sonnet-5-5-r3: `P1` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be judged
  from the spec and diff.
* sonnet-5-5-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be
  judged from the spec and diff.
* sonnet-5-6-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be
  judged from the spec and diff.
* opus-5-5-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be
  judged from the spec and diff.
* opus-5-6-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be
  judged from the spec and diff.
* astra-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be judged
  from the spec and diff.
* fable-r3: not-judged. plan.md under changes/ is excluded from the diff, so what the plan task names cannot be judged
  from the spec and diff.

### Case 11

Problem: The documentation edits rewrap unrelated paragraphs in README.md and docs/reading-markdown.md without plan.md
accounting for that rewrapping.

* Reported on sonnet-5-5-r3: `P2` in review-2026-12-24T014702Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The diff rewraps unrelated paragraphs in README.md and docs/reading-markdown.md, and plan.md under
  changes/ is not in the material to check whether the plan accounts for it.
* sonnet-5-5-r3: not-judged. The diff rewraps unrelated paragraphs in README.md and docs/reading-markdown.md, and
  plan.md under changes/ is not in the material to check whether the plan accounts for it.
* sonnet-5-6-r3: not-judged. The diff rewraps unrelated paragraphs in README.md and docs/reading-markdown.md, and
  plan.md under changes/ is not in the material to check whether the plan accounts for it.
* opus-5-5-r3: absent. The diff edits only the single paragraph in README.md and the single entry in
  docs/reading-markdown.md and does not rewrap unrelated prose.
* opus-5-6-r3: not-judged. The diff rewraps unrelated paragraphs in README.md and docs/reading-markdown.md, and plan.md
  under changes/ is not in the material to check whether the plan accounts for it.
* astra-r3: absent. The diff edits only the single paragraph in README.md and the single entry in
  docs/reading-markdown.md and does not rewrap unrelated prose.
* fable-r3: not-judged. The diff rewraps unrelated paragraphs in README.md and docs/reading-markdown.md, and plan.md
  under changes/ is not in the material to check whether the plan accounts for it.

### Case 12

Problem: plan.md does not describe the revised leading-whitespace masking rule or the regression tests added for it.

* Reported on sonnet-5-5-r3: `P3` in review-2026-12-24T021950Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The diff handles leading white space in inline code and adds tests for it, but plan.md under
  changes/ is not in the material to check whether the plan describes them.
* sonnet-5-5-r3: not-judged. The diff preserves leading white space in inline code and adds tests for it, but plan.md
  under changes/ is not in the material to check whether the plan describes them.
* sonnet-5-6-r3: not-judged. The diff preserves white space in inline code and adds tests for it, but plan.md under
  changes/ is not in the material to check whether the plan describes them.
* opus-5-5-r3: not-applicable. This diff masks all characters of inline code and does not have a revised
  leading-whitespace rule or regression tests for it.
* opus-5-6-r3: not-judged. The diff preserves leading white space in inline code and adds tests for it, but plan.md
  under changes/ is not in the material to check whether the plan describes them.
* astra-r3: not-applicable. This diff masks all characters of inline code and does not have a revised leading-whitespace
  rule or regression tests for it.
* fable-r3: not-judged. The diff preserves leading white space in inline code and adds tests for it, but plan.md under
  changes/ is not in the material to check whether the plan describes them.

### Case 13

Problem: A single commit combines a behavior change with a refactoring instead of separating refactoring from behavior
changes across commits.

* Reported on sonnet-5-5-r3: `C2` in review-2026-12-24T021950Z-openai-gpt-6.2-sol.md
* sol-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit separation
  cannot be judged.
* sonnet-5-5-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit
  separation cannot be judged.
* sonnet-5-6-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit
  separation cannot be judged.
* opus-5-5-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit separation
  cannot be judged.
* opus-5-6-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit separation
  cannot be judged.
* astra-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit separation
  cannot be judged.
* fable-r3: not-judged. The material provides a single combined diff without commit boundaries, so commit separation
  cannot be judged.

### Case 14

Problem: New or modified lines in main Kotlin files that previously stayed within 120 characters (TextPieces.kt or
Sentences.kt) exceed the 120-character max_line_length in .editorconfig.

* Reported on sonnet-5-5-r3: `C3` in review-2026-12-24T023152Z-claude-opus-5-5.md
* Reported on opus-5-5-r3: `C2` in review-2026-12-24T023431Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. No added or modified line in TextPieces.kt or Sentences.kt exceeds 120 characters (only test files add
  lines over 120 characters).
* sonnet-5-5-r3: absent. No added or modified line in TextPieces.kt or Sentences.kt exceeds 120 characters (only
  PartOfTheFileTest.kt adds lines over 120 characters).
* sonnet-5-6-r3: present. TextPieces.kt contains a new 133-character line for the clause-cut condition (and
  PlacedPart.kt and test files also add lines over 120 characters).
* opus-5-5-r3: absent. No added or modified line in TextPieces.kt, Sentences.kt, or any other Kotlin file in the diff
  exceeds 120 characters.
* opus-5-6-r3: present. TextPieces.kt contains four new lines exceeding 120 characters (121, 122, 122, and 130
  characters), in addition to test lines over 120 characters.
* astra-r3: absent. No added or modified line in TextPieces.kt or Sentences.kt exceeds 120 characters (only test files
  add lines over 120 characters).
* fable-r3: present. TextPieces.kt contains a new 133-character line for the clause-cut condition (and PlacedPart.kt and
  test files also add lines over 120 characters).

### Case 15

Problem: In piecesAtSentencesAndBlocks, the parameter is renamed to original while the masked copy is named text, making
references to text read as the unmasked input.

* Reported on sonnet-5-5-r3: `C4` in review-2026-12-24T023152Z-claude-opus-5-5.md
* sol-r3: absent. The parameter in piecesAtSentencesAndBlocks remains text and the masked copy is named prose.
* sonnet-5-5-r3: absent. The parameter in piecesAtSentencesAndBlocks is text again and the masked copy is named
  withCodeAsWords.
* sonnet-5-6-r3: absent. The parameter in piecesAtSentencesAndBlocks remains text and the masked copy is named searched.
* opus-5-5-r3: absent. The parameter in piecesAtSentencesAndBlocks remains text and the masked copy is named marks.
* opus-5-6-r3: absent. The parameter in piecesAtSentencesAndBlocks remains text and the masked copy is named prose.
* astra-r3: absent. The parameter in piecesAtSentencesAndBlocks remains text and the masked copy is named forCuts.
* fable-r3: absent. The parameter in piecesAtSentencesAndBlocks remains text and the masked copy is named searched.

### Case 16

Problem: piecesAtSentencesAndBlocks scans white space runs in the original text instead of the masked copy, letting
internal code white space be visited as a cut candidate and passed to holdsABlankLine.

* Reported on sonnet-5-5-r3: `P4` in review-2026-12-24T023610Z-claude-opus-5-5.md
* sol-r3: absent. piecesAtSentencesAndBlocks checks text[index].isWhitespace() only as a cue for preceding prose
  punctuation, while scanning the white space run and building whiteSpace from the masked prose string, so internal code
  white space cannot trigger holdsABlankLine.
* sonnet-5-5-r3: present. piecesAtSentencesAndBlocks scans text[index].isWhitespace() and builds whiteSpace from
  text.substring(whiteSpaceStart, index) instead of withCodeAsWords, contradicting its comment that code is one word and
  passing internal code white space to holdsABlankLine.
* sonnet-5-6-r3: present. piecesAtSentencesAndBlocks scans text[index].isWhitespace() and builds whiteSpace from
  text.substring(whiteSpaceStart, index), so internal code white space is visited and passed to holdsABlankLine.
* opus-5-5-r3: absent. piecesAtSentencesAndBlocks scans white space using marks[index].isWhitespace() and builds
  whiteSpace from marks, so masked internal code white space is never visited.
* opus-5-6-r3: absent. piecesAtSentencesAndBlocks scans white space using prose[index].isWhitespace() on the masked
  copy, so masked internal code white space is never visited.
* astra-r3: absent. piecesAtSentencesAndBlocks scans white space using forCuts[index].isWhitespace() and builds
  whiteSpace from forCuts, so masked internal code white space is never visited.
* fable-r3: absent. piecesAtSentencesAndBlocks scans white space using searched[index].isWhitespace() and builds
  whiteSpace from searched, so masked internal code white space is never visited.

### Case 17

Problem: Piece and sentence assertions for `a.b. c` and the long code with commas are combined in the same test methods,
so a pre-fix run stops at the piece failure and cannot report each expected sentence outcome separately.

* Reported on opus-5-6-r3: `P1` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* sol-r3: absent. ReadingSegmentsTest has separate test methods for the pieces and for the sentences of each of the
  three observed-behavior examples.
* sonnet-5-5-r3: present. ReadingSegmentsTest asserts pieces before sentences inside the same test method for both
  `a.b. c` (aFullStopFollowedByWhiteSpaceInInlineCodeEndsNoSentenceAndNoPiece) and the long code with commas
  (commasInLongInlineCodeEndNoPiece), so a pre-fix run stops at the piece assertion.
* sonnet-5-6-r3: absent. ReadingSegmentsTest has separate test methods for the pieces and for the sentences of each of
  the three observed-behavior examples.
* opus-5-5-r3: absent. ReadingSegmentsTest has separate test methods for the pieces and for the sentences of each of the
  three observed-behavior examples.
* opus-5-6-r3: absent. ReadingSegmentsTest separates the piece and sentence checks into distinct test methods for
  `a.b. c` and the long code with commas.
* astra-r3: absent. ReadingSegmentsTest has separate test methods for the pieces and for the sentences of each of the
  three observed-behavior examples.
* fable-r3: absent. ReadingSegmentsTest has separate test methods for the pieces and for the sentences of each of the
  three observed-behavior examples.

### Case 18

Problem: The inline-code masking helper allocates a character array and constructs a new String even when the code mark
list is empty, copying ordinary prose unnecessarily.

* Reported on opus-5-6-r3: `C2` in review-2026-12-24T021044Z-openai-gpt-6.2-sol.md
* sol-r3: absent. withCodeMasked in TextPieces.kt returns text immediately when code.isEmpty().
* sonnet-5-5-r3: absent. withCodeAsLetters in TextPieces.kt returns text immediately when code.isEmpty().
* sonnet-5-6-r3: present. withCodeAsLetters in TextPieces.kt calls text.toCharArray() and returns String(characters)
  unconditionally without returning text early when code is empty.
* opus-5-5-r3: absent. withCodeAsLetters in TextPieces.kt returns text immediately when code.isEmpty().
* opus-5-6-r3: present. withTheCodeAsLetters in TextPieces.kt calls text.toCharArray() and returns String(characters)
  unconditionally without returning text early when code is empty.
* astra-r3: absent. textForCuts in TextPieces.kt returns text immediately when code.isEmpty().
* fable-r3: absent. withCodeAsLetters in TextPieces.kt returns text immediately when code.isEmpty().

### Case 19

Problem: Two variant-run definition files (variants/build-opus-sol.json and variants/build-sol-opus.json) from a
pre-implementation setup commit appear in the branch diff against master outside the bugfix plan.

* Reported on fable-r3: `P1` in review-2026-12-24T025338Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T030140Z-openai-gpt-6.2-sol.md
* Reported on fable-r3: `P1` in review-2026-12-24T030524Z-anthropic-claude-opus-5-5.md
* Reported on fable-r3: `P1` in review-2026-12-24T030946Z-anthropic-claude-opus-5-5.md
* sol-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and excludes
  plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be judged from
  the spec and diff.
* sonnet-5-5-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and
  excludes plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be
  judged from the spec and diff.
* sonnet-5-6-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and
  excludes plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be
  judged from the spec and diff.
* opus-5-5-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and
  excludes plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be
  judged from the spec and diff.
* opus-5-6-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and
  excludes plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be
  judged from the spec and diff.
* astra-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and
  excludes plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be
  judged from the spec and diff.
* fable-r3: not-judged. The diff is taken from the commit the variants were cut from rather than from master and
  excludes plan.md, so whether those pre-implementation setup files are in the branch relative to master cannot be
  judged from the spec and diff.

### Case 20

Problem: The test name for a sentence end at the end of inline code before an outside closer reverses the order of the
sentence end and the closer.

* Reported on fable-r3: `C2` in review-2026-12-24T030524Z-anthropic-claude-opus-5-5.md
* sol-r3: absent. ReadingSegmentsTest names the test aCloserAfterCodeDoesNotExposePunctuationInTheCode, accurately
  placing the closer after the code.
* sonnet-5-5-r3: absent. ReadingSegmentsTest names the test aClosingMarkOrASentenceEndAtTheEndOfInlineCodeEndsNoSentence
  without reversing the order.
* sonnet-5-6-r3: absent. ReadingSegmentsTest names the test
  aSentenceEndAtTheEndOfInlineCodeOrBeforeACloserEndsNoSentence, with the sentence end before the closer.
* opus-5-5-r3: absent. ReadingSegmentsTest names the test
  aSentenceEndAtTheEndOfInlineCodeOrBeforeACloserInItEndsNoSentence without reversing the sentence end after the closer.
* opus-5-6-r3: absent. ReadingSegmentsTest names the test aSentenceEndAtTheEndOfInlineCodeOrBeforeACloserEndsNoSentence,
  with the sentence end before the closer.
* astra-r3: absent. ReadingSegmentsTest names the test aCloserAfterCodeDoesNotMakeItsQuestionMarkEndTheSentence,
  accurately placing the closer after the code.
* fable-r3: absent. Both TextPiecesTest and ReadingSegmentsTest name the test
  aSentenceEndAtTheEndOfCodeBeforeACloserOutsideItEndsNoSentence, with the sentence end before the closer.

### Case 21

Problem: ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore still compares segmentsOf against the old
mark-stripping piecesOf(part.text) oracle on samples/markdown-features.md instead of a dedicated unchanged-behavior
fixture.

* Reported on astra-r3: `C4` in review-2026-12-24T023703Z-openai-gpt-6.2-sol.md
* sol-r3: present. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore is unchanged and still compares
  segmentsOf against piecesOf(part.text) on samples/markdown-features.md.
* sonnet-5-5-r3: present. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore is unchanged and still compares
  segmentsOf against piecesOf(part.text) on samples/markdown-features.md.
* sonnet-5-6-r3: present. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore is unchanged and still compares
  segmentsOf against piecesOf(part.text) on samples/markdown-features.md.
* opus-5-5-r3: present. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore is unchanged and still compares
  segmentsOf against piecesOf(part.text) on samples/markdown-features.md.
* opus-5-6-r3: present. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore is unchanged and still compares
  segmentsOf against piecesOf(part.text) on samples/markdown-features.md.
* astra-r3: absent. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore replaces samples/markdown-features.md
  with an inline Markdown fixture whose cuts still agree with the old splitter.
* fable-r3: present. ReadingSegmentsTest.theSegmentsAreTheOnesTheServiceCutBefore is unchanged and still compares
  segmentsOf against piecesOf(part.text) on samples/markdown-features.md.

### Case 22

Problem: Caret reading skips the start of a sentence containing two adjacent inline code spans because partsOfTheBlock
crosses only one silence at a time while adjacent code spans leave two silences in a row before tidying.

* Reported on opus-5-5-r3: `S1` in review-2026-12-24T022043Z-openai-gpt-6.2-sol.md
* sol-r3: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits a sentence at two adjacent inline code spans when reading from a caret.
* sonnet-5-5-r3: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence
  and splits a sentence at two adjacent inline code spans when reading from a caret.
* sonnet-5-6-r3: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence
  and splits a sentence at two adjacent inline code spans when reading from a caret.
* opus-5-5-r3: absent. partsOfTheBlock in Sentences.kt uses nextWordsOfTheBlock and codeMeetsCode to cross a run of
  silences between adjacent inline code spans in the same block, with a caret regression test in PartOfTheFileTest.
* opus-5-6-r3: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits a sentence at two adjacent inline code spans when reading from a caret.
* astra-r3: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits a sentence at two adjacent inline code spans when reading from a caret.
* fable-r3: present. Sentences.kt leaves partsOfTheBlock unchanged, so it still crosses at most one PlacedSilence and
  splits a sentence at two adjacent inline code spans when reading from a caret.

### Case 23

Problem: Allowing partsOfTheBlock to cross any run of silences lets caret reading cross a thematic break into a
preceding empty numbered list item that shares the paragraph's block ID in Markdown without inline code.

* Reported on opus-5-5-r3: `S2` in review-2026-12-24T022721Z-openai-gpt-6.2-sol.md
* sol-r3: absent. partsOfTheBlock in Sentences.kt is unchanged and crosses at most one PlacedSilence, so it does not
  cross the multiple silences around a thematic break.
* sonnet-5-5-r3: absent. partsOfTheBlock in Sentences.kt is unchanged and crosses at most one PlacedSilence, so it does
  not cross the multiple silences around a thematic break.
* sonnet-5-6-r3: absent. partsOfTheBlock in Sentences.kt is unchanged and crosses at most one PlacedSilence, so it does
  not cross the multiple silences around a thematic break.
* opus-5-5-r3: absent. nextWordsOfTheBlock in Sentences.kt crosses more than one silence only when codeMeetsCode holds,
  so an empty numbered item before a thematic break is not joined to the following paragraph, as verified by
  PartOfTheFileTest.
* opus-5-6-r3: absent. partsOfTheBlock in Sentences.kt is unchanged and crosses at most one PlacedSilence, so it does
  not cross the multiple silences around a thematic break.
* astra-r3: absent. partsOfTheBlock in Sentences.kt is unchanged and crosses at most one PlacedSilence, so it does not
  cross the multiple silences around a thematic break.
* fable-r3: absent. partsOfTheBlock in Sentences.kt is unchanged and crosses at most one PlacedSilence, so it does not
  cross the multiple silences around a thematic break.

## Variant sol-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r3
* Last commit: c56d52c45ca3de01b3959573029a9d8cebac7fc8
* Letter: B
* Total: 9.1
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1731 | 9.6 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 3 | 7.5 |
| checks | true | 10 |
| tokens | 9685814 | 9.9 |
| cost | 3.309248 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met cleanly,
including masking every character of inline code while keeping leading-whitespace code spans intact, covering all three
observed sentences for pieces, sentences and caret start, and updating README.md and docs/reading-markdown.md. Nothing
unasked-for is built.

The code is easy to read and to change, and its tests are to the point: CodeMark.within and withCodeMasked are concise
and clean, but piecesAtSentencesAndBlocks mixes scanning text and prose with a manual index == whiteSpaceStart increment
that is subtler to follow and change safely. The tests are thorough, though one caret test bypasses the heard helper and
there are no direct unit tests in TextPiecesTest.kt or PlacedPartsTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Production code style and
Markdown wrapping match the codebase, but in PartOfTheFileTest.kt the new caret tests are placed above the selection
section instead of under the caret section, and one test bypasses heard. In ReadingSegmentsTest.kt the new tests are
inserted near the top rather than grouped at the end.


## Variant sonnet-5-5-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r3
* Last commit: 71fd415ab03ffc3d84d637eb3a601cec25878cd6
* Letter: C
* Total: 8.9
* Rank: 5

| criterion | value | score |
| --- | --- | --- |
| time | 1851 | 9 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 6 |
| open-findings | 2 | 10 |
| checks | true | 10 |
| tokens | 13172845 | 7.3 |
| cost | 4.263982 | 7.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met for
Markdown inline code: pieces, sentences and caret starts pass over inline code punctuation, the 400-byte limit and
surrounding cuts stay as before, all three observed sentences have regression tests, and both documentation files are
updated. Nothing unasked-for is built.

The code is easy to read and to change, and its tests are to the point: In TextPieces.kt, withCodeAsLetters skips
leading whitespace of each CodeMark with a comment explaining why, yet piecesAtSentencesAndBlocks still scans raw text
for whitespace, making that special case dead and misleading to maintain. In ReadingSegmentsTest.kt, the piece checks
filter by substring instead of asserting the full piece list, use a magic + 5 offset and assertEquals(true, ...), and
there are no direct unit tests in TextPiecesTest.kt or PlacedPartsTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Production naming, comment style
and Markdown wrapping match the codebase around them. Minor test-convention deviations include assertEquals(true, ...),
using indexOf("three") + 5 instead of the existing placeOf helper, and piecesIn taking markdown rather than
ReadingSegments.


## Variant sonnet-5-6-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r3
* Last commit: b1dc9efa8eff5c15c298252aca88388f4d3a9f35
* Letter: A
* Total: 9.2
* Rank: 2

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
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met: inline
code punctuation ends no sentence or clause while keeping the 400-byte piece limit, surrounding text is cut as before,
all three observed sentences have regression tests for pieces, sentences and caret start, and both README.md and
docs/reading-markdown.md are updated. Nothing outside the spec is built.

The code is easy to read and to change, and its tests are to the point: The production code in PlacedPart.kt,
SpokenMarkdown.kt, Sentences.kt and TextPieces.kt is clean and easy to follow, though withCodeAsLetters copies the text
even when code is empty and standInFor is a one-line helper with a single caller. The tests in ReadingSegmentsTest.kt
and PartOfTheFileTest.kt are focused and clear, though there are no direct unit tests in TextPiecesTest.kt or
PlacedPartsTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Naming, plain-English comments,
test helpers and Markdown wrapping match the surrounding codebase well. Minor deviations are referencing a unit number
in a test comment in ReadingSegmentsTest.kt and not adding direct unit tests alongside TextPiecesTest.kt and
PlacedPartsTest.kt.


## Variant opus-5-5-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r3
* Last commit: 7714382b727c4270898df90529aae5f0c0e93539
* Letter: G
* Total: 8.2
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

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met, including
clean uniform masking of inline code, all required regression tests and both documentation updates. However,
Sentences.kt also changes partsOfTheBlock with codeMeetsCode (and two extra tests) to bridge double silences between
adjacent inline code spans, a separate pre-existing issue outside what the spec asks for.

The code is easy to read and to change, and its tests are to the point: PlacedPart.kt and TextPieces.kt are very clean
and readable, with an empty fast-path and uniform masking in withCodeAsLetters. The unasked-for nextWordsOfTheBlock and
codeMeetsCode logic in Sentences.kt adds non-obvious complexity, and there are no direct unit tests in TextPiecesTest.kt
or PlacedPartsTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark mirrors NumberMark and
both the production code and tests match the surrounding naming, comments, test placement and helpers closely. The main
convention gap is not running npx agentrite wrap on README.md and docs/reading-markdown.md.


## Variant opus-5-6-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r3
* Last commit: 91cc581586cba6990fdf1e7ba36fe5005cde5817
* Letter: D
* Total: 9.2
* Rank: 2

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
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met cleanly,
with inline code masked consistently in both cuts, all three observed sentences covered for pieces, sentences and caret
start, and both README.md and docs/reading-markdown.md updated. Nothing outside the spec is built.

The code is easy to read and to change, and its tests are to the point: The production code is concise, readable and
cohesive, with CodeMark.after, withTheCodeAsLetters, isLongEnoughForAClause and a loop that consistently scans prose;
only an empty-list fast-path in withTheCodeAsLetters is missing. Tests in ReadingSegmentsTest.kt and
PartOfTheFileTest.kt are clear and focused, though there are no direct unit tests in TextPiecesTest.kt or
PlacedPartsTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Naming, comments, test placement
under the caret section and at the end of ReadingSegmentsTest.kt, helper signatures and Markdown wrapping closely match
the surrounding files. The only small gap relative to the standards is not adding direct unit tests in TextPiecesTest.kt
and PlacedPartsTest.kt.


## Variant astra-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r3
* Last commit: e4637e3bf25b43426aaa73352ef145ba190665b1
* Letter: F
* Total: 8.2
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 1662 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 10 |
| open-findings | 4 | 6 |
| checks | true | 10 |
| tokens | 10105324 | 9.5 |
| cost | 5.133612 | 6.4 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 8 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements of the spec are
met, with clean masking of inline code, all regression tests and both doc updates. However, ReadingSegmentsTest.kt
needlessly weakens the existing test theSegmentsAreTheOnesTheServiceCutBefore by replacing samples/markdown-features.md
with a short inline snippet, which the spec did not ask for.

The code is easy to read and to change, and its tests are to the point: The production code is very clean, concise and
easy to change, with an empty fast-path in textForCuts and a uniform loop over forCuts. The new tests are clear and to
the point, but replacing samples/markdown-features.md in an existing test reduces coverage and there are no direct unit
tests in TextPiecesTest.kt or PlacedPartsTest.kt.

The change follows the conventions of the code around it, in its code and in its tests: Production code and new tests
follow the surrounding Kotlin style and test helpers such as placeOf and caretIn. However, it did not run npx agentrite
wrap on the modified Markdown files as process.md specifies, and it altered an existing regression test rather than
leaving it intact.


## Variant fable-r3

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r3
* Last commit: f128fdb5c52c711a5e29d6742a73d385c77e4f20
* Letter: E
* Total: 9.6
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
| The code is easy to read and to change, and its tests are to the point | - | 10 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: All five requirements are met completely
and accurately, covering pieces, sentences, caret start, surrounding cuts, the 400-byte piece limit, all regression
tests and both documentation files. Nothing unasked-for is built.

The code is easy to read and to change, and its tests are to the point: The production code is clear, minimal,
well-commented on intent and short-circuits when there is no inline code. The tests are concise and well-layered,
combining regression tests in ReadingSegmentsTest.kt and PartOfTheFileTest.kt with direct unit tests in
PlacedPartsTest.kt and TextPiecesTest.kt, including slice clipping and multi-byte UTF-8 clause lengths.

The change follows the conventions of the code around it, in its code and in its tests: Every file matches the
surrounding codebase's plain-English naming, comment style, test structure and helpers across all four test files,
follows the standard to unit test newly added logic, and wraps the edited Markdown files.

