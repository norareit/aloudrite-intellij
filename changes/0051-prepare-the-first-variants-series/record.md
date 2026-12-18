---
kind: task
status: draft
timestamp: 2026-12-18T16:45:07Z
---

# 0051 Prepare the first variants series

The developer wants the approved bug unit 0049 built in four variants with the AgentRite extension agentrite-variants,
and the variants scored. This task prepares the project for that series. It starts no series, builds nothing of 0049
and leaves unit 0050 as it is.

It is a task: every file it adds is named below with what it holds, most of it taken over as it stands from the
extension's repository, and the one choice in it, what the scoring file weighs, is decided and stated in full.

The work is done on the host and not in the sandbox, since the tarball is made in the developer's checkout of the
extension, `/home/stef/projects/agentrite-variants`, which the sandbox does not hold, and the homes of the variants
are directories of the host. What is committed is on `master` before the series starts: the scoring role must be named
at the commit the variants are cut from, and the set file and the definitions must be on the unit's branch of 0049,
which is cut from `master`.

When the task is done, this is true, each item being `R` and its number:

1. **The extension is installed**, as "Installing it" of its README says
    * `vendor/agentrite-variants-1.0.0.tgz` is the tarball of version 1.0.0, made from the checkout's `master` at
      `c986f61` with its tree clean. `npm pack --pack-destination <this project>/vendor`, run in the checkout, writes
      it here and leaves nothing behind there. The record names the commit it was made from
    * `package.json` holds it as a devDependency, by `npm install --save-dev ./vendor/agentrite-variants-1.0.0.tgz`,
      and `package-lock.json` follows
    * `extensions` of `agentrite.json` is `{ "agentrite-variants": {} }`
2. **The scoring role is named**: `roles` of `agentrite.json` holds
   `"scorer": "node_modules/agentrite-variants/roles/scorer.md"` after its six roles
3. **`npx agentrite refresh` has run** after both changes to `agentrite.json`, and what it wrote is committed with them
4. **The definitions and the set file** are in `variants/`, each with the content of the file of the same name in
   `variants/` of the extension's repository at `c986f61`
    * `variants/plan.json`: the planner on `claude` with `claude-opus-5-5` at `medium`
    * `variants/build.json`: up to 3 rounds, until a review has no findings, of the implementer and then the reviewer
      on `opencode` with `openai/gpt-6.2-sol` at `high`
    * `variants/set.json`: a step of `before` that plans with `variants/plan.json`, and the four variants the developer
      chose, each running `variants/build.json` with its own `--role implementer=`: `sonnet` with
      `claude/claude-sonnet-5-5,medium`, `opus` with `claude/claude-opus-5-5,medium`, `sol` with
      `opencode/openai/gpt-6.2-sol,medium` and `neon` with `junie/gemini-4-neon,medium`. It has no lane and no step of
      `after`
5. **The project has a scoring file of its own**, `variants/scoring.json`, with the content of
   `variants/first-series-scoring.json` of the extension's repository at `c986f61` but for `checks`, which is
   `./gradlew test`, as this project has no `npm test`:

   ```json
   {
     "scorer": { "harness": "opencode", "model": "openai/gpt-6.3-astra", "effort": "high" },
     "checks": "./gradlew test",
     "measured": {
       "time": 1,
       "review-rounds": 1,
       "blocking-findings": 1,
       "checks": 2,
       "tokens": 1,
       "cost": 2
     },
     "judged": [
       { "criterion": "Every requirement of the spec is met, and nothing it does not ask for is built", "weight": 4 },
       { "criterion": "The code is easy to read and to change, and its tests are to the point", "weight": 3 },
       { "criterion": "The change follows the conventions of the code around it, in its code and in its tests", "weight": 2 }
     ]
   }
   ```

   The developer decided that the weights and the criteria are those they scored the first series with, in
   agentrite-variants, so that the two series are scored alike. The alternative was the extension's
   `scoring/default.json`, which weighs neither `tokens` nor `cost` and has two judged criteria
6. **`AGENTS.md` says how the extension is installed**, in a short paragraph after the one on the kit as a
   dependency: agentrite-variants is not on the npm registry and is installed from the tarball committed in `vendor/`,
   and the project moves to a newer one by a tarball with a raised version in `vendor/` in place of the old one,
   `npm install --save-dev` of it, `npx agentrite refresh` and one commit of the tarball, `package.json`,
   `package-lock.json` and what `refresh` wrote. For the rest it points to the extension's README (was BTR4)
7. **Each of the four variants has the speech models and the Gradle caches in its home** before the `variants` command
   is given, so that none downloads them and none skips the tests with the real engine (was BTR1)
    * A variant's home is `<data>/agentrite/aloudrite-intellij/variants/<branch>` on the host, `<data>` being
      `$XDG_DATA_HOME` or else `~/.local/share`. The four are those of the branches
      `bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet`, `--opus`, `--sol` and `--neon`
    * Each holds `.local/share/aloudrite/` with the three folders `kokoro-int8-multi-lang-v1_0`,
      `kokoro-multi-lang-v1_0` and `english-mfa-v3.1.0`, and `.gradle/caches/` and `.gradle/wrapper/`, each a copy of
      what the home volume `aloudrite-intellij-sandbox_agent-home` holds at the same path, with the same number of
      files and the same size, and owned by the developer, whose uid is the agent's in the sandbox
    * The copy is made while no run of the sandbox of this project is under way, so that Gradle writes to neither side
      during it, and with Docker directly, in a container without network that mounts the volume read-only and the
      home, since the kit has no command that fills a home
    * Nothing of this is committed. The record says what was copied and how large each home is
    * The kit allows it without naming it as a use: the wrapper makes a variant's home only when it is not there and
      mounts the directory it finds, `SANDBOX.md` says under "A variant's home" that a variant made again of the same
      name finds the earlier one's home, and the copy of the logins and settings at each start leaves what the project
      never had as the variant has it. So a home filled beforehand is taken as it is
    * It takes about 23 GB for each home, 22 GB of it the Gradle caches, so about 90 GB in all, of the 692 GB free on
      the host's disk. The homes stay after the series until they are removed as `SANDBOX.md` says
    * Should the developer rather have each variant download what it needs, this item is taken out at the approval
8. **`npm run check-changes` passes.** The task changes no code of the plugin, so no suite of Gradle is run

What follows from this for the series, which the developer runs after this task:

* With weights on `tokens` and `cost`, the scoring is refused without `--usage`, so it is given by hand once the
  variants have ended and not as a step of `after`:
  `harness-usage units > <file>` and then
  `npx agentrite score-variants 0049 variants/set.json variants/scoring.json --usage <file>`
* The series is started with `npx agentrite variants 0049 variants/set.json`

Checked on 2026-12-18, before writing:

* The kit here is 9.7.0, which `--role` needs, and the extension's peer dependency is `agentrite ^9.6.0`
* `harnesses` of `agentrite.json` holds `claude`, `opencode` and `junie`, the three the set and the scoring file use
* `.gitignore` ignores neither `vendor/` nor `variants/`, and neither exists yet
* The image `aloudrite-intellij-sandbox` was built today, after the move to the kit 9.7.0, so the task builds none
* The sandbox gives each container 8 GB and 6 CPUs, and the host has 91 GB and 32 threads, so four variants side by
  side fit and the set needs no lane
* `harness-usage` is on the host
* A variant has a home of its own on the host, in place of the home volume, as "A variant's home" of the kit's
  `SANDBOX.md` says. So each of the four starts with no Gradle user home and no speech model. The home volume holds
  both: a Gradle user home of 22 GB, and the int8, fp32 and aligner models. The run of `checks`, with
  `./sandbox.sh --workdir`, has the home volume
* `AGENTS.md` has a unit that changes the text handed to the engine run the tests with the real engine with the model
  in place, and 0049 is such a unit. Without the model in its home, a variant's implementer has to put it there, as
  the README says under "The speech model", or its run of those tests is skipped. R7 is about this
* Of the home volume, read with no network and read-only: `.gradle/caches` is 22 GB, `.gradle/wrapper` 165 MB with
  Gradle 9.8.1, which the wrapper of the project asks for, and the three model folders 183 MB, 384 MB and 50 MB

Not checked: what `refresh` writes for the extension and the role, that `npm ci` installs the tarball in a clone in
the sandbox, that `./gradlew test` passes in the temporary clone that `checks` runs in, which holds no
`.intellijPlatform/`, that each of the three harnesses is logged in in the sandbox and reaches its model there, and,
for R7, that a build in a variant's home filled so downloads nothing: no sandbox was started to try it.

## Beyond the request

1. BTR1: taken, now R7
2. Run `checks` once by hand before the series, as `./sandbox.sh --workdir <a new clone of master> ./gradlew test`,
   to learn that it passes in a clone without `.intellijPlatform/`. It costs one run of the suite and what it
   downloads. Without it a fault of the command shows at the scoring, as a `checks` of 0 for every variant with the
   reason in `checks-<name>.log`, and the scoring is given again after the scoring file is corrected, which runs the
   scoring role a second time
3. A second scoring file without weights on `tokens` and `cost`, and a step of `after` in the set that scores with
   it, so that a first ranking is there when the series ends. It costs a second file whose criteria have to stay
   those of the first, and a run of the scoring role that the scoring by hand repeats. Without it the developer gives
   the two commands above after the series
4. BTR4: taken, now R6

## Log

- 2026-12-18T16:45:39Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, wrote the record of the task. The
  status is `draft`
- 2026-12-18T16:48:05Z [human] took items 1 and 4 of "Beyond the request" into the task: each variant has the speech
  models and the Gradle caches before the series, and `AGENTS.md` says how the extension is installed and moved to a
  newer tarball. Items 2 and 3 and the weights of the scoring file are not decided. The status stays `draft`
- 2026-12-18T16:48:05Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, moved the two items into the record
  as R6 and R7, after reading in the kit's `SANDBOX.md` and its `container/sandbox.sh` that a variant's home that is
  there before the first run is taken as it is, and in the home volume what there is to copy. The status is `draft`
- 2026-12-18T16:54:45Z [human] decided that the scoring file holds the weights and the criteria of the first series, and
  left items 2 and 3 of "Beyond the request" out of the task. The status stays `draft`
- 2026-12-18T16:54:45Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, wrote the weights and the criteria of
  R5 as the developer's decision. Items 2 and 3 of "Beyond the request" stay as they were written. The status is `draft`

## Amendments
