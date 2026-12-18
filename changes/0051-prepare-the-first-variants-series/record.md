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
extension's repository, and the one choice in it, what the scoring file weighs, is stated in full for the approval.

The work is done on the host and not in the sandbox, since the tarball is made in the developer's checkout of the
extension, `/home/stef/projects/agentrite-variants`, which the sandbox does not hold. All of it is on `master` before
the series starts: the scoring role must be named at the commit the variants are cut from, and the set file and the
definitions must be on the unit's branch of 0049, which is cut from `master`.

When the task is done, this is true:

* **The extension is installed**, as "Installing it" of its README says
    * `vendor/agentrite-variants-1.0.0.tgz` is the tarball of version 1.0.0, made from the checkout's `master` at
      `c986f61` with its tree clean. `npm pack --pack-destination <this project>/vendor`, run in the checkout, writes
      it here and leaves nothing behind there. The record names the commit it was made from
    * `package.json` holds it as a devDependency, by `npm install --save-dev ./vendor/agentrite-variants-1.0.0.tgz`,
      and `package-lock.json` follows
    * `extensions` of `agentrite.json` is `{ "agentrite-variants": {} }`
* **The scoring role is named**: `roles` of `agentrite.json` holds
  `"scorer": "node_modules/agentrite-variants/roles/scorer.md"` after its six roles
* **`npx agentrite refresh` has run** after both changes to `agentrite.json`, and what it wrote is committed with them
* **The definitions and the set file** are in `variants/`, each with the content of the file of the same name in
  `variants/` of the extension's repository at `c986f61`
    * `variants/plan.json`: the planner on `claude` with `claude-opus-5-5` at `medium`
    * `variants/build.json`: up to 3 rounds, until a review has no findings, of the implementer and then the reviewer
      on `opencode` with `openai/gpt-6.2-sol` at `high`
    * `variants/set.json`: a step of `before` that plans with `variants/plan.json`, and the four variants the developer
      chose, each running `variants/build.json` with its own `--role implementer=`: `sonnet` with
      `claude/claude-sonnet-5-5,medium`, `opus` with `claude/claude-opus-5-5,medium`, `sol` with
      `opencode/openai/gpt-6.2-sol,medium` and `neon` with `junie/gemini-4-neon,medium`. It has no lane and no step of
      `after`
* **The project has a scoring file of its own**, `variants/scoring.json`, with the content of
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

  The weights and the criteria are those the developer scored the first series with, in agentrite-variants, so that
  the two series are scored alike. The alternative is the extension's `scoring/default.json`, which weighs neither
  `tokens` nor `cost` and has two judged criteria. Should the developer want other weights or criteria, they say so at
  the approval
* **`npm run check-changes` passes.** The task changes no code of the plugin, so no suite of Gradle is run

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
  in place, and 0049 is such a unit. Each variant's implementer therefore has to put the model in its home, as the
  README says under "The speech model", or its run of those tests is skipped. Item 1 below is about this

Not checked: what `refresh` writes for the extension and the role, that `npm ci` installs the tarball in a clone in
the sandbox, that `./gradlew test` passes in the temporary clone that `checks` runs in, which holds no
`.intellijPlatform/`, and that each of the three harnesses is logged in in the sandbox and reaches its model there.

## Beyond the request

1. Give each variant the speech models and the Gradle user home before the series, so that no variant downloads
   IntelliJ IDEA, about 1.5 GB, and the models, 190 MB or more, and none skips the tests with the real engine. It
   costs finding out how: the homes are directories of the host that the sandbox makes at a variant's first run, and
   whether it takes one that was filled beforehand is not known, nor is a setting that points Gradle and the tests at
   a shared folder. Without it each variant downloads what it needs on its first build, which the allowlist admits,
   and its time counts in `time` for all four alike. A variant that leaves the model out reports the tests as skipped,
   which the reviewer of its round sees
2. Run `checks` once by hand before the series, as `./sandbox.sh --workdir <a new clone of master> ./gradlew test`,
   to learn that it passes in a clone without `.intellijPlatform/`. It costs one run of the suite and what it
   downloads. Without it a fault of the command shows at the scoring, as a `checks` of 0 for every variant with the
   reason in `checks-<name>.log`, and the scoring is given again after the scoring file is corrected, which runs the
   scoring role a second time
3. A second scoring file without weights on `tokens` and `cost`, and a step of `after` in the set that scores with
   it, so that a first ranking is there when the series ends. It costs a second file whose criteria have to stay
   those of the first, and a run of the scoring role that the scoring by hand repeats. Without it the developer gives
   the two commands above after the series
4. Say in `AGENTS.md` that the extension is installed from the tarball in `vendor/`, and how the project moves to a
   newer one: a new tarball with a raised version, the install, the refresh and one commit. It costs a short
   paragraph. Without it the README of the extension, in `node_modules/agentrite-variants/`, is where that is read

## Log

- 2026-12-18T16:45:39Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, wrote the record of the task. The
  status is `draft`

## Amendments
