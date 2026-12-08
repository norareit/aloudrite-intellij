# Getting started with AloudRite

## Before you start

Speech works on Linux x64 and on macOS on Apple Silicon. On another platform the plugin loads and says that speech is
not supported there.

## The first reading

1. Open a Markdown file.
2. Press **Read Aloud**, the button with a person speaking in the editor tab row, beside the icons that switch between
   editor and preview.
3. The first time, the plugin asks whether to download the speech model, with its size and where it goes. Nothing is
   downloaded before you agree.
4. When the download is done, the reading starts by itself. The speech is made on your machine.

The plugin offers two Kokoro models. **fp32**, 401 MB, is the one in use until you choose another, as it is the faster
of the two. **int8**, 190 MB, is the smaller download. To start with int8, choose it under Settings › Tools › AloudRite
before your first reading. The aligner model of 48 MB, which the highlight of the word needs, comes with the first
model. The models are downloaded from Hugging Face, and these downloads are the only network requests the plugin
makes.

## What is read

* **Nothing selected:** the file is read from the sentence the caret is in to its end
* **A selection:** only the selection is read
* **The caret at the very start or end of the file:** the whole file is read

The Markdown markers, such as the `#` of a heading or the asterisks of bold text, are left out. A code block is read as
"code example" and a table as "see table".

## Pausing, resuming and stopping

* While a file is read, **Read Aloud** turns into a pause button. Press it again to resume
* **Stop Reading**, the red stop button beside it, ends the reading
* The sentence and the word being read are highlighted, in the editor and in the Markdown preview

## The tool window

The tool window **AloudRite** is docked on the right, closed until you open it. It is also under View › Tool Windows.
It shows the file being read, the progress with the time left, the speed, the model and the voice, and its title bar
has a pause and a stop button.

## Settings

Under **Settings › Tools › AloudRite** you choose:

* the reading speed, from 0.75× to 2.0×, which you can also type in the tool window
* the speech model, which you can also download or remove there
* the voice, one of 13 in American or British English
* what is highlighted, in the editor and the preview, the sentence and the word

## Shortcuts

| Action                      | Linux                 | macOS     |
|-----------------------------|-----------------------|-----------|
| Read Aloud, Pause or Resume | Ctrl+Alt+Shift+Space  | ⌘⌥⇧Space  |
| Stop Reading                | Ctrl+Alt+Shift+O      | ⌘⌥⇧O      |
| Read Slower                 | Ctrl+Alt+Shift+Comma  | ⌘⌥⇧,      |
| Read Faster                 | Ctrl+Alt+Shift+Period | ⌘⌥⇧.      |
