# Punctuation in inline code cuts the sentence

## Context

The plugin cuts the words that are read in two ways. It cuts them into pieces, each of which is one call of the speech
engine, at the end of a sentence, at a comma, colon or semicolon once the piece is long enough, and where a piece
would grow past the limit of the engine. And it cuts the words of a block into sentences, which give the light
highlight in the editor and the preview, and the sentence a reading from the caret starts at. Both cuts look at the
characters of inline code as they look at those of prose, so a full stop, question mark, exclamation mark, comma,
colon or semicolon inside the code counts as the end of a sentence or a clause.

The developer noticed it while listening to specs, which hold much inline code, and found it annoying already before
this unit. It came up again while discussing how inline code of one word is read, which is to be a unit of its own
after this one.

## Observed behavior

On 2026-12-15, on `master` at `825e6bf`, the agent passed these sentences through the plugin's own cut into segments,
in a test class added for the run and removed afterwards, and printed the pieces given to the engine and the sentences
of the words:

- "Call `isReady?` and then wait for the answer before you go on." gives the sentences "Call `isReady?" and "and then
  wait for the answer before you go on."
- "Use `a.b. c` here and then go on with the rest of the sentence." gives the pieces "a.b. " and "c" for the code, and
  the sentences "Use `a.b." and "c` here and then go on with the rest of the sentence."
- "Write `foo(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t)` in the file and go on." gives the pieces
  "foo(a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, " and "t)" for the code, cut at the last comma inside
  it once the piece was long enough

## Expected behavior

A character inside inline code never ends a sentence or a clause. The sentence runs through the code as if the code
were a word, and the engine is given the code whole, unless the limit of the engine requires a cut.

## Steps to reproduce

1. Open a Markdown file that holds the line "Call `isReady?` and then wait for the answer before you go on."
2. Press "Read Aloud" with the highlights on: the light highlight covers "Call isReady?" first, and then the rest of
   the line as a second sentence
3. Place the caret in "wait", with no selection, and press "Read Aloud": the reading starts at "and then wait" and
   not at "Call"

Steps 2 and 3 follow from the cut that the agent printed and from the code that both use, and were not tried in the
IDE.

## Root cause

The pieces come from the cut into pieces applied to the text of each part of the words, and inline code is a part of
its own, so its text is cut like any other. The sentences come from the cut into sentences applied to the text of all
the parts of a block joined, the code included, and the start of a reading from the caret takes its sentence from that
same cut. Neither cut knows which characters belong to inline code.

## Fix

The cuts at the end of a sentence and at a clause pass over every character inside inline code. Cuts in the text
around the code stay as they are.

## Requirements

1. No character inside inline code ends a sentence: the sentence that the light highlight covers, in the editor and in
   the preview, and the sentence that a reading from the caret starts at, run through the code to the end of the
   sentence that holds it.
2. No piece given to the engine is cut inside inline code at a full stop, question mark, exclamation mark, comma, colon
   or semicolon of the code. A piece is cut inside the code only where the code would otherwise take it past the
   limit of the engine.
3. The text around inline code is cut as before: a sentence end or a clause end directly after the closing backtick, as
   in "Open `README.md`. Then", still ends the sentence or the clause, and the pieces and sentences of text without
   inline code are as before.
4. Regression tests fail before the fix and pass after it, for the three sentences under "Observed behavior": for the
   pieces given to the engine, for the sentences of the highlight and for the start of a reading from the caret.
5. The description of how the plugin cuts sentences, in `README.md`, and the section on inline code in
   `docs/reading-markdown.md`, say that a character inside inline code ends no sentence and no clause.

## Decisions

- The usage this unit supports is a listener reading a Markdown file aloud in the IDE, with inline code as the Markdown
  parser finds it, between one or more backticks. A code block is read as "code example" and holds no sentence, so it
  is not affected.
- The cut at the limit of the engine stays, also inside code. One call of the engine with more than about 1,500
  characters ends the IDE's process, so a long code span is still cut where it has to be. The cut then falls at white
  space within the code where there is any, as it does now.
- Code that holds its own sentence end at its very end, as "run `make test.` Then", ends no sentence there after the
  fix. The writer put the full stop in the code, and treating it as prose would bring back the cut this unit removes.
  Such a sentence then runs on to the next sentence end outside the code.
- The rule is on every character of the code, not on a list of the characters that end a sentence or a clause, so that
  a closing mark inside the code, such as a quote or a bracket, does not let a sentence end through either.

## Non-goals

- Abbreviations such as "e.g.", "i.e." and "etc." still end a sentence where none ends. The developer decided to leave
  them out of this unit, as they are a separate problem with a list of words of their own.
- The full stop or comma directly after inline code is still given to the engine as a piece of its own, apart from the
  words before the code, since the silence around inline code separates them. How inline code is read, its silences
  included, is the subject of the next unit.
- What the engine itself does with punctuation inside the one piece it is given, such as a pause at a question mark in
  the code, is not changed.

## Beyond the request

None
