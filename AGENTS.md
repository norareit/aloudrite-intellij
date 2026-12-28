# Development Guidelines

How work is done here is not specific to this project. It lives in AgentRite, installed as the npm package
`agentrite`, and the files [`.agentrite/instructions.md`](.agentrite/instructions.md) names are **required reading**
before any change: the kit's `process.md`, the project's standards, and the file of each role. `process.md` holds the
changes process in `changes/`, the status progression and the freeze, and the commit prefixes; the standards hold the
rules on text, documentation, commits, code and tests. The kit writes the list from `agentrite.json`. This file holds
only what is specific to this project, and nothing is stated in both places.

Read [README.md](README.md) before making changes. It is the source of truth for the project itself.

The kit is a dependency: `npm ci` installs it, on the host or inside the sandbox, and moving to a newer release is a
change to `package.json` and `package-lock.json`. An improvement to it is made in the kit repository, never under
`node_modules/`.

The extension `agentrite-variants` is not on the npm registry, and is installed from the tarball committed in `vendor/`.
Moving to a newer one is a tarball with a raised version in place of the old one, `npm install --save-dev` of it,
`npx agentrite refresh` and one commit of the tarball, `package.json`, `package-lock.json` and what the refresh wrote.
The rest is in [its README](node_modules/agentrite-variants/README.md).

## Roles

[`.agentrite/instructions.md`](.agentrite/instructions.md) names the file of each of the roles that do the work
in `changes/`. The harnesses reach them through the role wrappers in these directories. Each wrapper is a pointer to
one role file and holds no instructions of its own:

* `.claude/agents/`
* `.opencode/agents/`
* `.codex/agents/`
* `.junie/agents/`
* `.agents/agents/`

## Changes in this project

The change check is `npm run check-changes`, which runs the kit's script.

A version is released by a unit of its own, whose spec, or record for a task, lists the units implemented since the tag
of the version before and says of each whether it changes the plugin archive. The section of the version in
[CHANGELOG.md](CHANGELOG.md) covers each unit that does. The changelog is written in that unit only, for users, without
numbers of units and without a date. The steps after the unit are in [docs/publishing.md](docs/publishing.md).

## Specific to this project

<!--
What is specific to this project goes here, under headings of its own: for example its house style, the rules its
code follows, and how its tests are run. Everything that holds for every project is in the kit's process.md already.
-->

### Building, running and testing

* The commands that build the plugin, start the sandbox IDE and run the tests are in [README.md](README.md)
* In the sandbox, `./gradlew buildPlugin` and `./gradlew test` run as on the host, and `./gradlew runIde` does not,
  as it opens a window. [README.md](README.md) says why
* The tests with the real engine are skipped where the model is not in its folder. A unit that changes the speech
  engine, sherpa-onnx or the text handed to the engine runs them with the model in place, and does not count a skipped
  run as a pass. Where the model is missing, as in a new home volume of the sandbox, put it in place by hand as
  [README.md](README.md) says under "The speech model"
* A unit that changes how the text is cut into pieces, or the text handed to the engine or to the aligner, also checks
  the times of the words with the real engine and aligner, on sentences that hold code, paths and numbers, and against
  where the voice says the words. That the starts are in order and within the audio does not show that they are right
* A developer's check on macOS on Apple Silicon is asked for only when a unit touches native code, the audio output,
  the model download or anything else that differs between the platforms. Otherwise the check on Linux x64 is enough,
  because the user interface of the IntelliJ Platform behaves the same on both, and moving a branch to a second machine
  for it costs the developer more than it finds
* Before a change to the user interface is handed to the developer, look at it in the sandbox IDE: start it with
  `./gradlew runIde`, capture only its own window, as `xwd -id <window id>` with the id that `xwininfo -root -tree`
  gives for the window whose title ends in `[aloudrite-intellij]`, and look at the part that changed. Never capture the
  whole screen, which holds the developer's other windows. The tests run without the look and feel of the IDE, so a
  passing test says nothing about how a control looks, and what the developer would otherwise find first is what
  the capture shows
* `xwininfo` and `xwd` see only X11 windows, so that capture works only where the IDE runs as one. In a Wayland
  session, which `XDG_SESSION_TYPE` tells, the IDE is a native Wayland window that neither finds: ask the developer,
  once they have said the IDE may come to the front, for a screenshot of only the part that changed, and look at that
* Ask the developer before starting the sandbox IDE on their display, raising a window, sending it keys or capturing
  it, as they may be using that screen. `xwd` of a window that another covers captures the one on top, so a capture is
  made only after the developer has said that the window may come to the front. Where they decline, hand them the look
  to check

## Markdown

Before a commit, run `npx rumdl fmt` on the Markdown files of the commit. It wraps them at 120 characters, as
`.rumdl.toml` configures it.

`pre-commit.sh` is this repository's own `pre-commit` hook. On the host it refuses a commit while rumdl reports a staged
Markdown file. Git copies no hooks, so each clone links it once, after `npm ci`, from the root of its main work tree:

```sh
ln -sf "$(git rev-parse --show-toplevel)/pre-commit.sh" "$(git rev-parse --git-path hooks)/pre-commit"
```
