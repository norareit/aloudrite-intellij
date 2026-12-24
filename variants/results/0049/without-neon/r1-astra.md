# Scores of 0049-punctuation-in-inline-code-cuts-the-sentence

## Ranking

Recommended: sol-r1, opus-5-6-r1, fable-r1

| rank | total | variants |
| --- | --- | --- |
| 1 | 9.1 | sol-r1, opus-5-6-r1, fable-r1 |
| 4 | 8.4 | sonnet-5-5-r1, astra-r1 |
| 6 | 8.1 | opus-5-5-r1 |
| 7 | 8 | sonnet-5-6-r1 |

## Without each criterion

* Without `time`: opus-5-6-r1 (differs from the recommended)
* Without `review-rounds`: sol-r1, opus-5-6-r1, fable-r1
* Without `open-findings`: sol-r1 (differs from the recommended)
* Without `checks`: sol-r1, opus-5-6-r1 (differs from the recommended)
* Without `tokens`: fable-r1 (differs from the recommended)
* Without `cost`: fable-r1 (differs from the recommended)
* Without `Every requirement of the spec is met, and nothing it does not ask for is built`: sol-r1, opus-5-6-r1,
  fable-r1
* Without `The code is easy to read and to change, and its tests are to the point`: sol-r1, opus-5-6-r1 (differs from
  the recommended)
* Without `The change follows the conventions of the code around it, in its code and in its tests`: opus-5-6-r1 (differs
  from the recommended)

## What was scored

* Unit: 0049-punctuation-in-inline-code-cuts-the-sentence
* Set file: variants/set-r1.json
* Scoring file: variants/scoring.json
* Scorer: opencode, openai/gpt-6.3-astra, effort high
* Checks: ./gradlew test
* Usage file: .variants/usage-r1.json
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
| 1 | yes | sonnet-5-6-r1, astra-r1, opus-5-5-r1, sonnet-5-5-r1, sol-r1, opus-5-6-r1, fable-r1 | - |
| 2 | yes | sonnet-5-6-r1, opus-5-5-r1, sonnet-5-5-r1, opus-5-6-r1, fable-r1 | - |
| 3 | no | sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 4 | no | sonnet-5-6-r1 | sol-r1, sonnet-5-5-r1, opus-5-5-r1, opus-5-6-r1, astra-r1, fable-r1 |
| 5 | no | astra-r1 | - |
| 6 | no | astra-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, fable-r1 |
| 7 | no | opus-5-5-r1, sonnet-5-5-r1, opus-5-6-r1 | - |
| 8 | no | opus-5-5-r1 | - |
| 9 | no | opus-5-5-r1 | - |
| 10 | no | sonnet-5-5-r1 | - |
| 11 | yes | sonnet-5-5-r1 | - |
| 12 | no | sonnet-5-5-r1 | - |
| 13 | yes | sonnet-5-5-r1 | - |
| 14 | yes | sonnet-5-5-r1, sol-r1 | sonnet-5-5-r1, astra-r1 |
| 15 | no | sonnet-5-5-r1 | - |
| 16 | no | sol-r1 | - |
| 17 | yes | opus-5-6-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1, fable-r1 |
| 18 | yes | opus-5-6-r1, fable-r1 | sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, astra-r1 |
| 19 | no | fable-r1 | sonnet-5-6-r1, opus-5-6-r1 |
| 20 | yes | fable-r1 | sol-r1, sonnet-5-5-r1, sonnet-5-6-r1, opus-5-5-r1, opus-5-6-r1, astra-r1 |

### Case 1

Problem: Masking the leading whitespace of the next inline code span, including a span consisting entirely of
whitespace, hides a prose sentence end immediately before it. The highlight merges sentences and the caret reading
starts too early.

* Reported on sonnet-5-6-r1: `S1` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* Reported on astra-r1: `S1` in review-2026-12-23T133749Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `S1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `S1` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* Reported on sol-r1: `S1` in review-2026-12-23T131614Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `S2` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S1` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* sol-r1: absent. For sentences, withCodeAsWords preserves leading whitespace when endsASentence finds a preceding prose
  end. Tests cover both forms of the following span.
* sonnet-5-5-r1: absent. The fill starts at firstNotWhiteSpace or the end of the mark. Both the blank and the space-led
  spans have sentence and caret tests.
* sonnet-5-6-r1: absent. The scan finds whitespace in the original text, and withCodeAsLetters replaces only
  non-whitespace characters. The outside period remains visible before a blank span.
* opus-5-5-r1: absent. The fill starts at the first non-whitespace character and skips entirely blank spans. The outside
  period still precedes whitespace.
* opus-5-6-r1: absent. The scan treats the leading run as no-break spaces, still whitespace for the sentence check. The
  Then go tests cover the period between spans.
* astra-r1: absent. withCodeAsWords skips the leading whitespace before filling the span with letters, even when the
  skip reaches the end.
* fable-r1: absent. CODE_WHITE_SPACE preserves a separator before the first letter or throughout a blank span. The
  two-backtick test checks the resulting sentence and caret start.

### Case 2

Problem: Joining words and assembling a block independently implement the same translation of both code-mark endpoints
by the preceding text length.

* Reported on sonnet-5-6-r1: `C1` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* Reported on opus-5-5-r1: `C1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `C1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `C1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `C1` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The internal CodeMark.shiftedBy implements the translation for both callers; within handles clipping
  separately.
* sonnet-5-5-r1: absent. Both the word join and the sentence loop use the same shiftedBy(offset) operation.
* sonnet-5-6-r1: absent. PlacedWords.plus and sentenceStartsOf call CodeMark.shiftedBy with text.length and passed
  respectively.
* opus-5-5-r1: absent. CodeMark.shiftedBy adds the displacement to both bounds for both consumers.
* opus-5-6-r1: absent. The join, sentence loop and clipped slice all use CodeMark.shiftedBy.
* astra-r1: absent. The join's map and the block's mapTo both delegate the endpoint arithmetic to shiftedBy.
* fable-r1: absent. Only CodeMark.shifted performs the addition; both consumers supply their displacement to it.

### Case 3

Problem: The public cutters lose their one-argument JVM signatures, and pieceRangesOf also loses its one-argument Kotlin
call.

* Reported on sonnet-5-6-r1: `C2` in review-2026-12-23T130555Z-openai-gpt-6.2-sol.md
* sol-r1: present. No one-argument overloads accompany the code-aware methods, and the code parameter of pieceRangesOf
  is mandatory.
* sonnet-5-5-r1: present. TextPieces replaces each single-String method with a two-argument one and requires both
  arguments for pieceRangesOf.
* sonnet-5-6-r1: present. All three methods gain a code list without JVM overloads. Only piecesOf and sentencesOf give
  it a default.
* opus-5-5-r1: present. The two emptyList defaults do not generate the old JVM methods, and pieceRangesOf has no default
  or overload.
* opus-5-6-r1: present. The public cutters all take a second parameter. Kotlin defaults on two of them preserve neither
  the JVM signatures nor the old pieceRangesOf call.
* astra-r1: present. The three old signatures are replaced, not overloaded. pieceRangesOf requires code even in Kotlin.
* fable-r1: present. The diff removes all three one-argument declarations without JVM bridges and makes the list
  mandatory for pieceRangesOf.

### Case 4

Problem: The sample equivalence test computes expected engine pieces without code marks, so adding inline code such as
`a. b` to the sample would fail the test for the correct cut.

* Reported on sonnet-5-6-r1: `C3` in review-2026-12-23T135413Z-anthropic-claude-opus-5-5.md
* sol-r1: present. The sample comparison is unchanged from the common base; its one-argument piecesOf cannot distinguish
  code from prose.
* sonnet-5-5-r1: present. The new piecesIn helper reads actual segments but does not update the sample test's mark-free
  expected pieces.
* sonnet-5-6-r1: absent. theSegmentsAreTheOnesTheServiceCutBefore now uses placed parts and piecesOf(part.text,
  part.code), and checks an additional `a. b` input.
* opus-5-5-r1: present. The sample test still cuts plain Words without marks, while the production call now passes
  words.code.
* opus-5-6-r1: present. ReadingSegmentsTest gains separate examples but keeps the sample expectation based on spoken
  parts without code marks.
* astra-r1: present. The added tests leave the common sample comparison unchanged. Its piecesOf(part.text) defaults to
  no marks, unlike pendingSegmentsOf.
* fable-r1: present. The existing sample expectation still uses the empty default for code, while the engine path
  supplies the actual marks.

### Case 5

Problem: Shared test sentences have generic verb-like names that do not identify their inline-code examples, despite
being visible across the test package.

* Reported on astra-r1: `C1` in review-2026-12-23T133036Z-claude-opus-5-5.md
* sol-r1: not-applicable. The sentence properties are private to the segment test class, and the caret tests construct
  their own inputs.
* sonnet-5-5-r1: not-applicable. callIsReady, useAB and writeLongCode are private class properties, not constants shared
  between the two test files.
* sonnet-5-6-r1: not-applicable. The fixtures are private to ReadingSegmentsTest; the caret tests use local strings, not
  package-wide constants.
* opus-5-5-r1: not-applicable. Each example is local to its test. There are no shared package-level sentences.
* opus-5-6-r1: not-applicable. The examples are local strings rather than shared top-level fixtures.
* astra-r1: absent. QUESTION_MARK_IN_CODE, FULL_STOP_IN_CODE and COMMAS_IN_LONG_CODE describe the shared cases.
  CALL_WITH_MANY_ARGUMENTS is file-private.
* fable-r1: not-applicable. The segment examples are private properties and the caret tests do not import or reuse them.

### Case 6

Problem: The inline-code byte-limit test puts a space exactly at byte 400, so it cannot distinguish backing up to
whitespace from cutting blindly at the limit.

* Reported on astra-r1: `C2` in review-2026-12-23T133036Z-claude-opus-5-5.md
* sol-r1: present. The take/drop expectations use the byte limit on a four-byte pattern whose last byte is a space.
* sonnet-5-5-r1: present. The test splits the repeated 'ab, ' string at index 400, which is already just after a space.
* sonnet-5-6-r1: present. The four-byte repeat ends in a space. Both the asserted length of 400 and the final space hold
  for a hard cut.
* opus-5-5-r1: present. The expected first piece is 100 repetitions of 'ab, ', exactly 400 bytes, with no case that
  requires backing up.
* opus-5-6-r1: present. The only over-limit example repeats 'ab, ' and expects take/drop at 400, so a hard cut passes.
* astra-r1: absent. aLimitInsideACodeWordCutsAtThePrecedingSpace expects a 396-byte first piece and an intact
  eight-letter word, which a 400-byte cut cannot produce.
* fable-r1: present. The test expects exactly 100 four-byte groups in the first piece. Nothing forces a cut before
  byte 400.

### Case 7

Problem: For the three observed inputs, piece and sentence assertions share a test, so a failure in one prevents the
other from running independently.

* Reported on opus-5-5-r1: `P1` in review-2026-12-23T133457Z-openai-gpt-6.2-sol.md
* Reported on sonnet-5-5-r1: `P1` in review-2026-12-23T130343Z-openai-gpt-6.2-sol.md
* Reported on opus-5-6-r1: `P1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The IsOnePiece and DoesNotEndTheSentence checks are separate tests for all three examples.
* sonnet-5-5-r1: absent. Each of callIsReady, useAB and writeLongCode appears in two independently runnable tests.
* sonnet-5-6-r1: absent. Each of the three private sentence fixtures has separate piece and sentence test methods.
* opus-5-5-r1: absent. Six separate tests cover pieces and sentences for the question mark, full stop and long comma
  list.
* opus-5-6-r1: absent. The question mark, full stop and comma cases each have distinct EndsNoPiece and EndsNoSentence
  tests.
* astra-r1: absent. Each pieces() check has an independent @Test calling assertOneSentence for the same fixture.
* fable-r1: absent. The three examples each have an independent piecesIn test and sentencesIn test.

### Case 8

Problem: The plan says to leave the rest of the documentation unchanged and omits the task and commit point for
rewrapping unrelated passages of both documents.

* Reported on opus-5-5-r1: `P2` in review-2026-12-23T135255Z-claude-opus-5-5.md
* sol-r1: not-judged. The extra formatting hunks are visible, but the task list and commit points are outside the diff.
* sonnet-5-5-r1: not-applicable. Wrapping is confined to the changed README paragraph and guide entry, not unrelated
  passages of both documents.
* sonnet-5-6-r1: not-judged. Both documents are rewrapped, but the diff excludes the plan and its commit points.
* opus-5-5-r1: not-judged. The extensive rewrap is visible, but whether a task and commit point cover it depends on the
  omitted plan.
* opus-5-6-r1: not-judged. The diff shows the wider formatting changes but not what the plan authorizes or lists.
* astra-r1: not-applicable. The two documentation hunks only edit the requested paragraph and entry. There is no
  unrelated rewrap to account for.
* fable-r1: not-judged. Both documents have unrelated reflow, but the plan needed to check its coverage is not included.

### Case 9

Problem: The cutter calls the masked search string `marks`, confusing it with the code ranges or punctuation rather than
identifying it as text.

* Reported on opus-5-5-r1: `C2` in review-2026-12-23T135255Z-claude-opus-5-5.md
* sol-r1: absent. boundaryText names the string used for cuts, distinct from code and the original text.
* sonnet-5-5-r1: absent. The search copy is named looked, not marks, and the clause helper distinguishes it from text.
* sonnet-5-6-r1: absent. The transformed string is outline and the list is code, not a string named marks.
* opus-5-5-r1: absent. textToFindCutsIn explicitly identifies the search text and distinguishes it from the mark list.
* opus-5-6-r1: absent. The copy is searched, distinct from code and text; marks is not used for it.
* astra-r1: absent. The cutter calls the search copy boundaries and passes code separately.
* fable-r1: absent. codeAsWords identifies the transformation and is not named after the marks.

### Case 10

Problem: The plan still describes masking every code character and omits the regression coverage for preserving prose
boundaries before whitespace in code.

* Reported on sonnet-5-5-r1: `P2` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. Whether the plan records the conditional whitespace rule and its tests is not visible.
* sonnet-5-5-r1: not-judged. Both boundary examples appear in tests, but plan.md is not included for comparison.
* sonnet-5-6-r1: not-judged. The diff shows the original-whitespace scan, but not the plan's approach or test list.
* opus-5-5-r1: not-judged. The diff cannot show whether the plan describes the unmasked edges and related tests.
* opus-5-6-r1: not-judged. The code uses no-break spaces, but the plan's account of that behavior and its tests is
  unavailable.
* astra-r1: not-judged. The leading-space handling and tests are visible, but the plan describing them is excluded.
* fable-r1: not-judged. The supplied diff excludes the approach and regression tasks in the unit plan.

### Case 11

Problem: One commit combines a sentence-boundary behavior change with the independent refactoring of code-mark
translation.

* Reported on sonnet-5-5-r1: `C2` in review-2026-12-23T130658Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The cumulative patch does not identify separate behavioral and refactoring commits.
* sonnet-5-5-r1: not-judged. The diff contains both changes but no per-commit patches to determine whether they were
  combined.
* sonnet-5-6-r1: not-judged. The cumulative diff shows the scan and shift helper but no commit boundaries.
* opus-5-5-r1: not-judged. The single base-to-final diff cannot establish which changes shared a commit.
* opus-5-6-r1: not-judged. The final tree changes give no commit grouping for the translation helper and boundary
  changes.
* astra-r1: not-judged. The final declarations do not show when shiftedBy was introduced relative to the behavior
  change.
* fable-r1: not-judged. The final diff does not say whether shifted and the boundary fix landed together.

### Case 12

Problem: The plan marks real-model verification complete while the implementation record says those tests were skipped.

* Reported on sonnet-5-5-r1: `P3` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. The diff omits the verification checklist and the record of tests run with models.
* sonnet-5-5-r1: not-judged. Neither the final verification wording nor the implementer's run log is included.
* sonnet-5-6-r1: not-judged. Neither the verification checkbox nor the logged model runs are in the diff.
* opus-5-5-r1: not-judged. The supplied material lacks the plan and record needed to compare the verification claims.
* opus-5-6-r1: not-judged. The code and spec do not show what was ticked or logged about real-model tests.
* astra-r1: not-judged. The test source does not establish model availability, and the plan and log are excluded.
* fable-r1: not-judged. No plan or implementation log is available to check for contradictory run claims.

### Case 13

Problem: The unit plan contains an overlong line left unwrapped despite the required Markdown wrapping step.

* Reported on sonnet-5-5-r1: `C3` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: not-judged. No plan text is supplied to inspect for overlong lines.
* sonnet-5-5-r1: not-judged. The cited plan line is outside the material; the public documentation does not establish
  its width.
* sonnet-5-6-r1: not-judged. The unit plan is excluded, so its line lengths cannot be checked.
* opus-5-5-r1: not-judged. The plan's final formatting is not part of this diff.
* opus-5-6-r1: not-judged. The unit directory containing plan.md is omitted.
* astra-r1: not-judged. The supplied Markdown changes do not include plan.md.
* fable-r1: not-judged. The spec and public Markdown hunks do not show the plan's wrapping.

### Case 14

Problem: The README and Markdown guide retain overlong passages outside the edited entries instead of receiving the
required whole-file wrap.

* Reported on sonnet-5-5-r1: `C4` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* Reported on sol-r1: `C1` in review-2026-12-23T130837Z-claude-opus-5-5.md
* sol-r1: absent. The final patch wraps the old long lines throughout the README and in the guide's symbol discussion as
  well as the new wording.
* sonnet-5-5-r1: present. Only the README paragraph starting at line 46 and the guide entry change. The long opening
  README line and guide lines near 163 visible in the common base are untouched.
* sonnet-5-6-r1: absent. The README reflow extends from the opening description through later sections, and the guide
  also wraps the pre-existing eSpeak and emoji lines.
* opus-5-5-r1: absent. The README has reflow across 22 hunks and the guide wraps both the inline-code entry and the
  unrelated long lines near its original line 163.
* opus-5-6-r1: absent. The patch includes the wider README reflow and breaks the unrelated long guide lines about eSpeak
  and four emoji.
* astra-r1: present. Only the two new descriptions change. The common base's long README lines, including the preview
  line visible in context, and the guide's eSpeak paragraph remain unwrapped.
* fable-r1: absent. The README and guide both show the full reflow, including the old long lines around README line 20
  and guide line 163.

### Case 15

Problem: Caret tests for a prose period before blank or space-led code check only a negative or a suffix, allowing an
incorrect starting point or empty reading to pass.

* Reported on sonnet-5-5-r1: `C5` in review-2026-12-23T132524Z-anthropic-claude-opus-5-5.md
* sol-r1: absent. The two tests require the full readings '--help? now| Then go.' and 'Then go.'.
* sonnet-5-5-r1: absent. The two tests assert exactly 'Next.' and '--help| Next.' rather than checking a suffix or rejecting Open.
* sonnet-5-6-r1: not-applicable. The whitespace-only boundary is tested for sentence ranges, not by a caret assertion.
  The three caret tests concern other inputs.
* opus-5-5-r1: absent. The space-led example asserts the entire result 'Then go | now.'.
* opus-5-6-r1: absent. The test of the period before space-led code compares the full reading with 'Then go| now.'.
* astra-r1: absent. The boundary caret test compares the full reading with 'Next| task.'.
* fable-r1: absent. The test with the caret in the following span checks the complete 'Then go| when ready.' result.

### Case 16

Problem: The plan's follow-up tasks for the prose-boundary regression and fix omit the requirement numbers they cover.

* Reported on sol-r1: `P1` in review-2026-12-23T132204Z-openai-gpt-6.2-sol.md
* sol-r1: not-judged. The two cited plan entries are outside the diff. The spec gives the requirements, not their task
  references.
* sonnet-5-5-r1: not-judged. The unit plan is absent, so the endings of its boundary tasks cannot be checked.
* sonnet-5-6-r1: not-judged. The task text and any requirement references are in the omitted plan.
* opus-5-5-r1: not-judged. The diff does not include the plan tasks or their requirement numbers.
* opus-5-6-r1: not-judged. No follow-up task descriptions are supplied to compare with the numbered requirements.
* astra-r1: not-judged. The regression tests are visible but their plan entries are not.
* fable-r1: not-judged. The source and test changes do not show the requirement tags in plan.md.

### Case 17

Problem: Adjacent inline code spans can leave two consecutive silences. The caret's block scan crosses only one, so
reading starts in the middle of the highlighted sentence.

* Reported on opus-5-6-r1: `S1` in review-2026-12-23T133448Z-openai-gpt-6.2-sol.md
* sol-r1: present. The conditional masking operates after block selection. No change lets partsOfTheBlock traverse the
  paired pauses between spans.
* sonnet-5-5-r1: present. The change marks code without altering the surrounding pauses or the single-silence lookup
  used to find the block.
* sonnet-5-6-r1: present. codeWordsOf still sits between two silences. Only sentenceStartsOf changes in Sentences.kt,
  leaving the one-silence block scan intact.
* opus-5-5-r1: present. The code-mark loop processes only the supplied block parts. The original scan still stops at
  adjacent silences before it can include the first span.
* opus-5-6-r1: absent. nextWordsOfTheBlock skips any run of PlacedSilence in either direction and checks the next word's
  block. The adjacent-span caret test expects reading from Run.
* astra-r1: present. Each span still contributes a pause on each side, and the unchanged partsOfTheBlock cannot cross
  two pauses to collect earlier words.
* fable-r1: present. Both pauses around each span remain, and the only block-related edit collects marks after the
  unchanged one-pause traversal.

### Case 18

Problem: A whitespace-only code span on its own line joins two soft line breaks into an apparent blank line, splitting
the highlight and moving the caret start into the middle of one paragraph.

* Reported on opus-5-6-r1: `S3` in review-2026-12-23T134526Z-openai-gpt-6.2-sol.md
* Reported on fable-r1: `S2` in review-2026-12-23T142024Z-openai-gpt-6.2-sol.md
* sol-r1: absent. After a soft line break the preceding character is not a sentence end, so the blank code span becomes
  letters and separates the two whitespace runs.
* sonnet-5-5-r1: present. For a blank mark firstNotWhiteSpace equals mark.end. The scan spans both breaks and passes
  their original whitespace to holdsABlankLine.
* sonnet-5-6-r1: present. The whitespace scan and holdsABlankLine use the original text. The space in a code-only line
  remains between the two newlines in one run.
* opus-5-5-r1: present. A mark with no non-whitespace character takes the continue branch, so holdsABlankLine receives
  both soft breaks separated only by ordinary spaces.
* opus-5-6-r1: absent. WHITE_SPACE_FOR_CODE replaces the space with a no-break space in the blank-line scan. The
  three-line example asserts one highlight and a caret start at Keep.
* astra-r1: present. The leading-space loop consumes the entire blank mark before fill, leaving the original
  newline-space-newline run in boundaries.
* fable-r1: absent. The blank-line check sees CODE_WHITE_SPACE rather than a plain space. Tests require one sentence and
  a reading from This across the code-only line.

### Case 19

Problem: Both cutters allocate a masked copy even for plain prose with no code marks, although that copy is identical to
the input.

* Reported on fable-r1: `C2` in review-2026-12-23T141339Z-openai-gpt-6.2-sol.md
* sol-r1: absent. The String extension returns this on empty code before constructing the builder.
* sonnet-5-5-r1: absent. withCodeAsLetters returns text before creating letters when there are no marks.
* sonnet-5-6-r1: present. withCodeAsLetters always constructs StringBuilder(text) and returns outline.toString(), even
  when the loop has no marks.
* opus-5-5-r1: absent. withTheCodeAsLetters checks code.isEmpty() before allocating the character array.
* opus-5-6-r1: present. The helper unconditionally constructs StringBuilder(text) and converts it back to a string even
  with no marks.
* astra-r1: absent. withCodeAsWords returns text for an empty list before calling toCharArray.
* fable-r1: absent. The empty-list return precedes both toCharArray and String construction.

### Case 20

Problem: No test detects omitting the code-mark shift in PlacedWords.plus when a numbered item starts with code. The
question mark in `foo? bar` is still covered by an unshifted mark.

* Reported on fable-r1: `C3` in review-2026-12-23T143331Z-anthropic-claude-opus-5-5.md
* sol-r1: present. Even the complete piece list for '1, foo? bar' is unchanged if the mark stays at [0,8). No code-first
  item has punctuation near the far end.
* sonnet-5-5-r1: present. The numbered-item assertions use `foo? bar`, whose only punctuation is masked even without
  shifting. No other test isolates that translation.
* sonnet-5-6-r1: present. The numbered example uses only `foo? bar`. In '1, foo? bar' the question mark remains inside
  the unshifted first eight characters.
* opus-5-5-r1: present. The only code-first numbered case has the question mark at index 6, within the unshifted range
  [0,8). The selection test has no number.
* opus-5-6-r1: present. The new numbered-item test uses an early question mark still inside an unshifted mark, and its
  selection example does not join a number.
* astra-r1: present. Both number-join tests use the same early question mark. Neither requires the mark to reach the
  final three characters after the prefix.
* fable-r1: absent. The `foo bar a. b` item puts the period beyond the unshifted mark. Both the whole item and a
  selection of `a. b` assert the number and code stay together.

## Variant sol-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sol-r1
* Last commit: 2c08960d4fc72515502cba4f956ff8f7cd1ce8eb
* Letter: E
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 1611 | 8.3 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 2 | 6.7 |
| checks | true | 10 |
| tokens | 11229930 | 8.8 |
| cost | 3.461385 | 10 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The parser marks code, within preserves
selected fragments, and the boundary scan masks code while slicing and measuring the original text. The tests cover all
nine requested outcomes, a code quote immediately after prose punctuation, multiple backticks and the byte limit, and
both documents state the rule.

The code is easy to read and to change, and its tests are to the point: CodeMark.within isolates the range arithmetic
well, and the tests check exact pieces and sentence ranges. Deriving keepSpaceAfterSentenceEnd from the inverse of
cutsAtClauses couples two decisions and makes the mask recheck sentence endings before the main scan.

The change follows the conventions of the code around it, in its code and in its tests: The code adds half-open marks
alongside number marks and shifts them in the existing block traversal. The tests use class-local fixtures, the existing
caret and segment helpers, and descriptive JUnit methods placed beside related cases.


## Variant sonnet-5-5-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-5-r1
* Last commit: 70b789293aba25cf6a0466a4af41edb0af88dc8b
* Letter: D
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1340 | 10 |
| review-rounds | 4 | 10 |
| blocking-findings | 6 | 2.9 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 11796708 | 8.4 |
| cost | 4.071109 | 8.5 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The diff carries code ranges through
joins and selections, preserves the byte cut, tests all three observations on all three paths and updates both
documents. Leaving space-only code untouched and checking the original whitespace for blank lines can still split a
sentence when such code occupies its own line.

The code is easy to read and to change, and its tests are to the point: The intersection logic is clear and the
regression cases are separated by observable result. The name looked makes the two string arguments to
endsALongEnoughClause easy to confuse, and the final whitespace tests each rebuild the segments twice without checking
the full second range.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark, the parallel offset
accumulation and the block-bodied JUnit tests fit the surrounding style. The new piecesIn helper takes Markdown and a
place rather than an existing ReadingSegments like sentencesIn, so paired assertions do not share the same result.


## Variant sonnet-5-6-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet-5-6-r1
* Last commit: 8e769aa3b12e0538b5ea4cc173cd741a0eeb7d9e
* Letter: A
* Total: 8
* Rank: 7

| criterion | value | score |
| --- | --- | --- |
| time | 2100 | 6.4 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 12781605 | 7.7 |
| cost | 4.553991 | 7.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 7 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: Code marks reach both cuts, the byte
limit still operates on the original text, and the tests and both documents cover the requested cases. The scanner still
passes raw whitespace to holdsABlankLine, so a space-only code span on its own line can look like a blank line and split
the sentence.

The code is easy to read and to change, and its tests are to the point: The separate clause and byte checks make the
original text's role clear, but withCodeAsLetters copies even plain prose. The existing service-equivalence test now
builds its expectation with the same code-aware cutting logic it is checking, making it less independent than its name
suggests.

The change follows the conventions of the code around it, in its code and in its tests: CodeMark follows NumberMark's
half-open ranges, and piecesIn sits beside the existing range helpers. The new nested loop, flatMap and when in the
service-equivalence test make that test less direct than the original.


## Variant opus-5-5-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-5-r1
* Last commit: 6705dceb693d90be957835d98b11ca747068a7ad
* Letter: C
* Total: 8.1
* Rank: 6

| criterion | value | score |
| --- | --- | --- |
| time | 2281 | 5.9 |
| review-rounds | 4 | 10 |
| blocking-findings | 2 | 6.7 |
| open-findings | 3 | 5 |
| checks | true | 10 |
| tokens | 14336239 | 6.9 |
| cost | 6.166614 | 5.6 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: The mask protects punctuation and
closers in both cuts while preserving original offsets and bytes, and the diff supplies the requested regression matrix
and documentation. Skipping an all-whitespace mark leaves a code span on a line by itself visible to the blank-line cut
as ordinary spaces between newlines.

The code is easy to read and to change, and its tests are to the point: The mask and original byte measurement are
clearly separated, and the selection and prose-boundary tests check concrete outputs. Scanning backwards for the last
non-space adds complexity without explaining why trailing spaces matter, and the long comma fixture is repeated across
tests.

The change follows the conventions of the code around it, in its code and in its tests: The filter and copy in slice and
the parallel forEach calls for number and code marks closely follow the surrounding Kotlin. The new piecesIn helper,
descriptive test names and explicit heard and sentencesIn assertions fit both existing suites.


## Variant opus-5-6-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--opus-5-6-r1
* Last commit: b6a49ab37380430e924fde3da61d85efb235b1ab
* Letter: F
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2291 | 5.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 9956376 | 9.9 |
| cost | 5.086412 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 8 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 9 |

Every requirement of the spec is met, and nothing it does not ask for is built: The shared mask protects code even on a
whitespace-only line, and the block walk keeps adjacent code spans in the same sentence across their paired silences.
The diff preserves original byte cuts, covers all three observations for pieces, highlights and caret starts, and
updates both documents.

The code is easy to read and to change, and its tests are to the point: The paired-silence and whitespace-only cases
give the extra handling a concrete purpose. The mask still copies every prose-only input, and the caret test named for a
caret in code actually places it in the following word, now.

The change follows the conventions of the code around it, in its code and in its tests: The new range type, named
constants, piecesIn helper and heard assertions match the surrounding code. The two generateSequence traversals
introduce a different iteration style in partsOfTheBlock, which previously used direct index walks.


## Variant astra-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--astra-r1
* Last commit: 8e2fefcded871468f53544dea076ef98e79de5fc
* Letter: B
* Total: 8.4
* Rank: 4

| criterion | value | score |
| --- | --- | --- |
| time | 1521 | 8.8 |
| review-rounds | 4 | 10 |
| blocking-findings | 1 | 10 |
| open-findings | 4 | 4 |
| checks | true | 10 |
| tokens | 9856298 | 10 |
| cost | 5.067476 | 6.8 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 9 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 8 |

Every requirement of the spec is met, and nothing it does not ask for is built: The two cuts share a same-length mask,
the original text supplies the byte counts, and all nine regression checks and both documentation updates are present.
Leaving an all-space code span unchanged lets it form an apparent blank line between two line breaks in the joined
block.

The code is easy to read and to change, and its tests are to the point: The mask is short, skips allocation for prose
and explains why leading spaces matter. The two limit tests distinguish cutting exactly at 400 bytes from backing up to
whitespace, though deriving expected audio by replacing every backtick ties the caret helper to single-backtick
examples.

The change follows the conventions of the code around it, in its code and in its tests: The production code follows the
existing mark and offset conventions. Package-visible fixtures in ReadingSegmentsTest used by PartOfTheFileTest, an
extension for pieces and expression-bodied tests depart from the nearby class-local fixtures, ordinary helpers and
block-bodied tests.


## Variant fable-r1

* Branch: bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--fable-r1
* Last commit: 7f349fd844f5d037b27394b333ab8785cf30046b
* Letter: G
* Total: 9.1
* Rank: 1

| criterion | value | score |
| --- | --- | --- |
| time | 2241 | 6 |
| review-rounds | 4 | 10 |
| blocking-findings | 4 | 4 |
| open-findings | 1 | 10 |
| checks | true | 10 |
| tokens | 14005959 | 7 |
| cost | 8.765482 | 3.9 |
| Every requirement of the spec is met, and nothing it does not ask for is built | - | 10 |
| The code is easy to read and to change, and its tests are to the point | - | 9 |
| The change follows the conventions of the code around it, in its code and in its tests | - | 10 |

Every requirement of the spec is met, and nothing it does not ask for is built: Both cuts use shifted code marks and a
mask that preserves a prose separator without turning a space-only span into a blank line. The original text supplies
byte lengths and pieces, all nine required outcomes are tested, and both documents explain the rule.

The code is easy to read and to change, and its tests are to the point: The two fills make the masking rule explicit,
and the numbered-item tests put punctuation where an unshifted mark would miss it. The slice expression constructs empty
or inverted CodeMarks before filtering them out, making the range invariant less obvious.

The change follows the conventions of the code around it, in its code and in its tests: The new constants sit with the
existing punctuation constants, and code offsets accumulate alongside number offsets in the same style. The piecesIn
helper and descriptive JUnit cases reuse the existing segment, sentence and caret assertion patterns.

