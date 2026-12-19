# Prepare the first variants series

## Context

The developer wants the approved bug unit 0049 built in four variants with the AgentRite extension agentrite-variants,
each by another model, and the variants scored. The extension adds two commands to the kit: `variants`, which runs a
step that plans and then the variants, each in the sandbox on a branch of its own, and `score-variants`, which
measures and has a role judge what the variants left. This unit makes the project ready for that series. It was
written as a task first, and the developer made it a feature once it held decisions.

On 2026-12-18 the project is not ready:

- The extension is not installed. It is not on the npm registry, and its README has a project install it from a
  tarball that the project commits, since the sandbox installs a clone's dependencies from the registry and from what
  the clone holds
- The project's `agentrite.json` names no extension and no scoring role. `score-variants` refuses variants cut from a
  commit at which the role is not named
- The project has no set file, no definitions of the orchestrator for a series and no scoring file. The scoring files
  of the extension give `npm test` as the command of `checks`, and this project's tests run with `./gradlew test`
- A variant has a home of its own on the host in place of the sandbox's home volume, as "A variant's home" of the
  kit's `SANDBOX.md` says, and no cache is shared. So each of the four would start with no Gradle caches and no speech
  model, download Gradle and IntelliJ IDEA, about 1.5 GB, and skip the tests with the real engine. The project's
  `AGENTS.md` has a unit that changes the text handed to the engine run those tests with the model in place, and 0049
  is such a unit. The home volume holds the caches and the models

## Requirements

1. The extension is installed: the project commits the tarball of agentrite-variants 1.0.0, made from the `master` of
   the developer's checkout of the extension at `c986f61` with its tree clean, has the package as a development
   dependency installed from that tarball, with the lock file in step, and names it in `extensions` of
   `agentrite.json` as `"agentrite-variants": {}`. The record names the commit the tarball was made from.
2. The scoring role is named: `roles` of `agentrite.json` holds `scorer` with the role file the extension ships,
   beside the six roles it has.
3. What `npx agentrite refresh` writes for R1 and R2 is committed with them: after a refresh the project has no
   change that is not committed.
4. The project commits a set file and the two definitions of the orchestrator it names, each with the content of its
   counterpart in the extension's repository at `c986f61`, its one set file and the two definitions that set file
   names, but for the paths the set file names where they differ here:
    - The definition that plans has the planner on `claude` with `claude-opus-5-5` at `medium`
    - The definition that builds has up to 3 rounds, until a review has no findings, of the implementer and then the
      reviewer on `opencode` with `openai/gpt-6.2-sol` at `high`
    - The set file has one step of `before`, which plans with the first definition, and four variants, each running
      the second with its own `--role implementer=`: `sonnet` with `claude/claude-sonnet-5-5,medium`, `opus` with
      `claude/claude-opus-5-5,medium`, `sol` with `opencode/openai/gpt-6.2-sol,medium` and `neon` with
      `junie/gemini-4-neon,medium`. It has no lane and no step of `after`
5. The project commits a scoring file of its own with exactly this content:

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

6. `AGENTS.md` says, in a short paragraph beside the one on the kit as a dependency, that agentrite-variants is not on
   the npm registry and is installed from the tarball committed in the project, naming where it is, and that the
   project moves to a newer one by a tarball with a raised version in place of the old one, the install of it, a
   refresh and one commit of the tarball, the package files and what the refresh wrote. For the rest it points to the
   extension's README. (was BTR4)
7. Before the `variants` command is given for 0049, the home of each of the four variants `sonnet`, `opus`, `sol` and
   `neon` of unit 0049 holds, at the place the home volume of the project's sandbox holds them, a copy of that
   volume's three speech model folders, the int8 model, the fp32 model and the aligner model, and of its Gradle caches
   and its Gradle distribution. Each copy has the number of files and the size of its source, and is owned by the
   developer. Nothing of it is committed, and the record says what was copied and how large each home is. (was BTR1)
8. The change check passes.

## Decisions

- The usage this unit supports is the developer, on their own Linux x64 machine with the project's sandbox, giving the
  `variants` command once for unit 0049 with the set file of R4, and scoring with the scoring file of R5 afterwards.
  The requirements hold for that series. R7 holds for those four variants of 0049 on that machine at the moment the
  command is given: a variant of another name or of another unit has another home, which this unit does not fill.
- The four variants are those of the extension's set file at `c986f61`, by the developer's decision: the four cloud
  models of the first series in agentrite-variants, which ran with seven variants. The other three, `inkling-2-mini`,
  `qwen-4-35b` and `qwen-3-8-27b`, are not in that set file and not in this series. The harnesses `claude`, `opencode`
  and `junie`, which the set and the scoring file use, are in `harnesses` of `agentrite.json` already.
- The weights and the criteria of R5 are those the developer scored the first series with, by the developer's
  decision, so that the two series are scored alike. Only `checks` differs, as this project has no `npm test`.
  Rejected was the extension's default scoring file, which weighs neither `tokens` nor `cost` and has two judged
  criteria.
- With weights on `tokens` and `cost`, a scoring without `--usage` is refused, so the set has no step of `after` that
  scores. The developer gives the scoring by hand once the variants have ended, with the output of
  `harness-usage units --since <time>` as the file of `--usage`, for a time at or before the start of the series.
  Without `--since` that command prints its help and ends with 2, though the extension's README gives it so.
  `harness-usage` is on the host.
- The set has no lane. The sandbox gives each container 8 GB and 6 CPUs, and the host has 91 GB and 32 threads, so
  four variants run side by side.
- Everything this unit commits is on `master` before the series starts. The scoring role must be named at the commit
  the variants are cut from, and the set file and the definitions must be on the branch of 0049, which is cut from
  `master`.
- R7 copies and does not share, because the kit shares no cache with a variant. The kit has no command that fills a
  variant's home and does not name this as a use, and it allows it: its wrapper makes a variant's home only when the
  directory is not there and mounts the one it finds, `SANDBOX.md` says that a variant made again of the same name
  finds the earlier one's home, and the copy of logins and settings at each start leaves what the project never had as
  the variant has it. Rejected was to let each variant download what it needs, which the allowlist admits: its time
  would count in `time` for all four, and a variant that left the model out would skip the tests with the real engine.
- R7 takes about 23 GB for each home, 22 GB of it the Gradle caches, so about 90 GB in all, of 692 GB free on the
  host's disk. The homes stay after the series until the developer removes them.
- R7 is a requirement on what the homes hold. That a variant then downloads nothing and runs the tests with the real
  engine is its purpose and not a requirement, since it rests on what was not verified, below.
- The work is done on the host and not in the sandbox, which holds neither the developer's checkout of the extension
  nor the homes of the variants. The unit changes no code of the plugin, so no suite of Gradle is run for it.
- Not verified when this spec was written, since no sandbox was started for it. A requirement does not fail by one of
  these turning out otherwise, and what is found is logged in the record:
    - That a build in a home filled as R7 says downloads nothing. The IntelliJ Platform's folder in the project is
      ignored by git and so is not in a clone, and that Gradle makes it again from its caches is assumed
    - That the tests find the models in a variant's home. They look in the folder `XDG_DATA_HOME` names, and the home
      volume holds the models where an unset `XDG_DATA_HOME` puts them
    - That the agent's uid in the container is the developer's on the host, as a comment in the kit's Compose file
      says
    - What a refresh writes for the extension and the role
    - That `npm ci` installs the tarball in a clone in the sandbox
    - That `./gradlew test` passes in the temporary clone that `checks` runs in, which has the home volume
    - That each of the three harnesses is logged in in the sandbox and reaches its model there
    - That the step that plans ends with 0 for a bug whose planner finds that it needs no plan

## Non-goals

- The series itself, its scoring and the choice of a variant. The developer gives those commands after this unit.
- Anything of unit 0049 or of unit 0050, which is built after 0049.
- Building the sandbox's image. It was built on 2026-12-18, after the project moved to the kit 9.7.0.
- Logging in the harnesses in the sandbox, which the developer does where one is not.
- Removing the homes of the variants after the series.
- The branches and clones the first series left in agentrite-variants, which the developer decided to leave.
- A change to the extension, or bringing it to the npm registry.

## Beyond the request

1. BTR1: taken, now R7
2. Run `checks` once by hand before the series, as `./sandbox.sh --workdir <a new clone of master> ./gradlew test`,
   to learn that it passes in a clone without `.intellijPlatform/`. It costs one run of the suite and what it
   downloads. Without it a fault of the command shows at the scoring, as a `checks` of 0 for every variant with the
   reason in `checks-<name>.log`, and the scoring is given again after the scoring file is corrected, which runs the
   scoring role a second time
3. A second scoring file without weights on `tokens` and `cost`, and a step of `after` in the set that scores with
   it, so that a first ranking is there when the series ends. It costs a second file whose criteria have to stay
   those of the first, and a run of the scoring role that the scoring by hand repeats. Without it the developer exports
   the usage and gives the scoring by hand after the series, as the decisions say
4. BTR4: taken, now R6
