# Read inline code within its sentence

## Context

Since unit 0010, inline code is read with a quarter of a second of silence before and after it. Each silence cuts the
words in two, so a sentence with inline code reaches the speech engine as several calls: "Run", the code, and the rest
of the sentence. The engine voices each call as a whole utterance, with its own start and its own falling end, so the
listener hears several short sentences and not one with a pause in it. A short word left at the end of a call is
voiced as one that ends an utterance, as the article "a" in "Each unit has a" before inline code, and a full stop
directly after inline code is a call of its own.

The developer found this awkward while listening to a spec, which holds much inline code. They first asked for inline
code of one word to be read differently from other inline code, with a short pause before and after it, as a reader
would make for a word in quotes. Before anything was decided, they listened to samples made with the real engine,
described under "Decisions", and preferred the sentence read in one call with quotation marks around the code, for
code of one word and for code with spaces alike.

This unit is built after unit 0049, which makes the punctuation inside inline code end no sentence and no clause. With
the code read within its sentence, that punctuation would otherwise cut the sentence in more places than it does now.

## Requirements

1. No silence is added before or after inline code, and inline code is read in the same call of the engine as the words
   before and after it, which the usual cuts into pieces still apply to: at the end of a sentence, at a long enough
   clause and at the limit of a piece.
2. The engine is given the characters of inline code as they are, between a left double quotation mark, U+201C, and a
   right double quotation mark, U+201D, which the plugin adds. Neither mark is added to the file or to the preview.
3. A full stop, comma or other punctuation directly after inline code is in the same piece as the code, and is not a
   call of the engine of its own, except where the limit of a piece falls directly after the code.
4. The highlights are as before: the strong highlight on inline code covers the characters of the code without its
   backticks, and the light highlight covers the whole sentence that holds the code, in the editor and in the preview.
   The quotation marks the plugin adds are no word of their own, are never highlighted and count for nothing in the
   estimate of which word is heard.
5. Inline code of white space only is read as one space, without quotation marks, so that the words on either side of it
   stay apart, as in "one` `two", which is read as "one two".
6. The README says that inline code is read within its sentence, between quotation marks that the plugin adds, and no
   longer that a quarter of a second of silence comes before and after it. In the guide to how each kind of Markdown is
   read, the section on inline code and the table of the pauses say the same, and the section on inline code records
   what the developer heard in the samples of this unit and why the silence of unit 0010 was dropped.
7. The sample file of every kind of Markdown, which the guide names for listening, holds the ten sentences of the
   samples of this unit, so that a later change to how inline code is read can be checked by ear against them: those
   with code of one word in its section "Inline code", and those with code with spaces in its section "Inline code that
   is code". The sentences with code of one word are:
    - Run `npm` to install the kit, then open `README.md` in the editor.
    - The function `parseConfig` returns null when the file is missing.
    - Set `defaultBranch` in the configuration file and commit it.
    - Pass `--dry-run` to see what would change.
    - Each unit has a `record.md`, and a feature also has a `spec.md` and a `plan.md`.

   The sentences with code with spaces are:
    - Run `npm ci` before you build the plugin.
    - Commit with `git commit -m` and a short message.
    - The check is `npm run check-changes`, which runs the script of the kit.
    - Call `readFile(path, encoding)` to get the text of the file.
    - Set `max_threads = 6` in the file and start it again.

   (was BTR2)

## Decisions

- The usage this unit supports is a listener reading a Markdown file aloud in the IDE, with inline code as the Markdown
  parser finds it, between one or more backticks, in English with the voices the plugin offers.
- The way inline code is read was chosen by ear. On 2026-12-15 the agent rendered, with the fp32 model, the default
  voice and the speed of 1.0×, the same sentences in several ways, and the developer listened to them. Five sentences
  held code of one word, such as `npm`, `parseConfig`, `--dry-run` and `record.md`, and five others code with spaces,
  such as `npm ci`, `git commit -m` and `max_threads = 6`. The ways and what the developer heard:
    - As now, with the silences: awkward, worst in a sentence with several code spans, where the "a" before each sounded
      wrong. Rejected
    - The sentence in one call, the code as plain text: much smoother, and the "a" sounded right
    - The sentence in one call, the code between straight quotes: hard to tell from plain text, and a little more
      natural
    - The sentence in one call, the code between curly quotes: sounded the same as with straight quotes, and the
      developer found these two the best. Chosen
    - The sentence in one call, with 80 or 160 milliseconds of silence cut into the audio at the edges of the code that
      the aligner found: wrong wherever the code holds a dot, and worse at 160. Rejected. The aligner also does not know
      words such as `record.md`, which put the cuts in the wrong place, it is a download of its own, and it would have
      to align each piece before it plays
- The quotation marks add no pause that the developer heard: the quoted sentences lasted about as long as the plain
  ones, and they change the melody only slightly, which is the more natural sound the developer heard. Whether they add
  a short pause within the sentence was not measured: the length of a whole sentence cannot show one, and the spec
  review of this unit found repeated renders of one sentence to differ by about 43 milliseconds without quotes.
- Curly quotes are chosen over straight ones, which sounded the same. A straight double quote closes a sentence in the
  cut of the plugin, and a straight quote often stands in code itself, as in `"x"`. Curly quotes have neither role.
- The rule is the same for all inline code. The developer first asked for code of one word to be read differently, and
  the samples of code with spaces showed that it sounds better read within its sentence as well. A rule on the length or
  the characters of the code would add a case that the samples gave no reason for.
- The symbols of code are still read as the engine reads them, and not named, as unit 0010 decided.
- Code that holds a curly quote itself is handed to the engine as it is, inside the marks the plugin adds.
- A selection that starts or ends inside inline code reads the part of the code it covers between the quotation marks,
  as it would read the whole code. A selection that covers none of the code, as "based" in "Use `npm`-based tools.",
  reads no quotation mark, since a selection reads what it covers and nothing else.
- A limitation: where the code and the quotation marks fill a piece up to its limit, as code of about 394 characters
  without white space followed by a full stop, the limit cuts the piece directly after the code, and the full stop is a
  call of the engine of its own. Nobody writes inline code that long, and moving the cut earlier inside the code would
  be a rule for a case nobody has.

## Non-goals

- A code block is still read as "code example", followed by one second of silence.
- The silences of unit 0010 between two blocks, in place of a horizontal rule and between two items of a list stay as
  they are.
- Abbreviations such as "e.g." that end a sentence where none ends, which the developer left out of unit 0049, are not
  covered here either.
- How the engine pronounces code, such as file names and symbols, is not changed.

## Beyond the request

1. Inline code longer than a set number of characters keeps the silences before and after it, as a block of real code
   might need. It costs a length to choose, which nobody has listened for, and a second way of reading inline code to
   test and document. Without it, a long code span runs on within its sentence, which the listener hears and which is
   cheap to add later if it bothers them.
2. BTR2: taken, now R7
