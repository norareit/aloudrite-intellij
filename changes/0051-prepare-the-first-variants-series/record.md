---
kind: feature
status: implemented
timestamp: 2026-12-18T16:45:07Z
---

# 0051 Prepare the first variants series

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
- 2026-12-18T16:56:40Z [human] decided that the unit is a feature and not a task, since it took decisions, has numbered
  requirements, and filling the homes of the variants is no single obvious edit. The status stays `draft`
- 2026-12-18T16:56:40Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, made the unit a feature in place: the
  kind in the frontmatter, and `spec.md` with what the record held as its description, the requirements under their
  numbers R1 to R8, the decisions made so far, what was not verified, and "Beyond the request" with its numbers. The
  record keeps its log alone. Left out of the spec, for the plan: the tarball goes in `vendor/`, as the extension's
  README gives it, written there by `npm pack --pack-destination` run in the checkout
  `/home/stef/projects/agentrite-variants`, which leaves nothing behind in it, and installed with
  `npm install --save-dev ./vendor/agentrite-variants-1.0.0.tgz`. The role's line is
  `"scorer": "node_modules/agentrite-variants/roles/scorer.md"`. The set file, the definitions and the scoring file were
  meant for `variants/`, as `set.json`, `plan.json`, `build.json` and `scoring.json`, and neither `vendor/` nor
  `variants/` exists or is ignored. A variant's home is `<data>/agentrite/aloudrite-intellij/variants/<branch>` on the
  host, `<data>` being `$XDG_DATA_HOME` or else `~/.local/share`, for the branches
  `bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--sonnet`, `--opus`, `--sol` and `--neon`. The home volume is
  `aloudrite-intellij-sandbox_agent-home`, and holds `.local/share/aloudrite/` with `kokoro-int8-multi-lang-v1_0`, 183
  MB, `kokoro-multi-lang-v1_0`, 384 MB, and `english-mfa-v3.1.0`, 50 MB, `.gradle/caches`, 22 GB, and `.gradle/wrapper`,
  165 MB with Gradle 9.8.1. The copy is made with Docker directly, in a container without network that mounts the volume
  read-only and the home, as the developer's uid, while no run of the sandbox of this project is under way. The series
  is then started with `npx agentrite variants 0049 variants/set.json`, and scored with `harness-usage units > <file>`
  and `npx agentrite score-variants 0049 variants/set.json variants/scoring.json --usage <file>`. The status is `draft`
- 2026-12-19T00:51:11Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` in full
  at `14cbb314efd2ce14b1d70db47cabf732f76c131f`. Findings F1, F2, F3 and F4 are in
  `.reviews/0051-prepare-the-first-variants-series/spec-review-2026-12-19T005043Z-openai-gpt-6.3-astra.md`. The
  installation, refresh, series and scoring were not run. I could not check live logins and model access, the planner’s
  exit without a plan, downloads and model discovery in a filled home, the scoring clone’s Gradle run or future usage
  rows for 0049.
- 2026-12-19T00:57:39Z [Claude Code, anthropic/claude-fable-5-2] as the specifier, checked the four findings of the spec
  review of `14cbb31` against the extension at `c986f61` and the host, found each to hold, and fixed them in `spec.md`,
  asked by the developer to process them. F1: the usage is exported with `harness-usage units --since <time>`, for a
  time at or before the start of the series, since without `--since` the command prints its help and ends with 2. The
  decision on the scoring by hand says so, and the two commands at the end of the entry of 2026-12-18T16:56:40Z are read
  with it. The README of the extension gives the command without `--since`, which is left to the extension. F2: the
  decision on the variants says that they are those of the set file of the extension at `c986f61`, the four cloud models
  of a first series that ran with seven, and names the three left out. F3: BTR3 no longer points to commands the spec
  does not hold, and keeps its number. F4: R4 names no path. The counterparts are the one set file of the extension and
  the two definitions it names, `variants/set.json`, `variants/plan.json` and `variants/build.json` there, for the plan.
  The spec has 2029 words, against 1958 before. The status is `draft`
- 2026-12-19T00:58:39Z [OpenCode, openai/gpt-6.3-astra] as the spec-reviewer, reviewed `spec.md` and `record.md` at
  `7a4efbf510b088517bff21d36fa8a5c4cf965018` as a delta from `14cbb314efd2ce14b1d70db47cabf732f76c131f`. No findings.
  The review is in
  `.reviews/0051-prepare-the-first-variants-series/spec-review-2026-12-19T005822Z-openai-gpt-6.3-astra.md`.
- 2026-12-19T01:02:06Z [human] approved the spec. The status is `approved`
- 2026-12-19T11:50:44Z [Claude Code, anthropic/claude-opus-5-5] as the planner, wrote `plan.md` against `73c4b0b`. Every
  task traces to a requirement and R1 to R8 each have a task. The plan schedules no tests, since the unit adds no code.
  It was written in the sandbox, where neither the checkout of the extension nor Docker nor the homes of the variants
  can be reached, so what it says of them is taken from the spec and this record and was not checked, and its commands
  for them were not run. Blocker for a run of the orchestrator in the sandbox: the spec has the work done on the host,
  so the step of the implementer cannot do it there. The human is asked to have the implementer run on the host. The
  status stays `approved`
- 2026-12-19T11:53:59Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, began the work, on the host in the
  developer's checkout with the unit's branch checked out at `c2fc40d`, as the planner asked. The status is
  `in-progress`
- 2026-12-19T11:54:31Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, made the tarball
  `vendor/agentrite-variants-1.0.0.tgz` with `npm pack --pack-destination` in the developer's checkout
  `/home/stef/projects/agentrite-variants` itself and not in a clone, from the commit
  `c986f61974d371c6b5cce063e6268d1b6649909e`, which both its `master` and its `HEAD` gave, with `git status --porcelain`
  empty there before and after. The tarball holds 30 files, its `package.json` gives version 1.0.0, and npm reported the
  shasum `c30a7afe2331aeb48aca62f33bb21d78ad3c1420`. `npm install --save-dev ./vendor/agentrite-variants-1.0.0.tgz`
  wrote the dependency in `package.json` and `package-lock.json` as `file:vendor/agentrite-variants-1.0.0.tgz`, and the
  kit stayed at 9.7.0
- 2026-12-19T11:54:31Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, named the extension and the role
  `scorer` in `agentrite.json` and ran `npx agentrite refresh`, which ended with 0 and printed no notice. It wrote the
  five wrappers `.claude/agents/scorer.md`, `.opencode/agents/scorer.md`, `.codex/agents/scorer.toml`,
  `.junie/agents/scorer.md` and `.agents/agents/scorer.md`, added the line of `scorer` to `.agentrite/instructions.md`,
  and reported every other file it checks as up to date. This settles what the spec lists as not verified on what a
  refresh writes. Added the paragraph of R6 to `AGENTS.md`, after the one on the kit as a dependency
- 2026-12-19T11:54:45Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, wrote `variants/set.json`,
  `variants/plan.json` and `variants/build.json` from `git show c986f61:variants/<file>` in the extension's checkout,
  with no path changed, since the set file names `variants/plan.json` and `variants/build.json`, which are the paths
  here. `diff` against the extension's files at `c986f61` printed nothing for the three, and read against the bullets of
  R4 every value is as R4 gives it. Wrote `variants/scoring.json` with the content of the JSON block of R5, taken from
  `spec.md` without its indentation. The four files parse as JSON
- 2026-12-19T11:56:23Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, prepared the copy of R7:
  `docker volume inspect` found the volume `aloudrite-intellij-sandbox_agent-home`, `docker ps --filter volume=` of it
  listed no container, the disk of `/home/stef/.local/share` had 687 GB free, and
  `/home/stef/.local/share/agentrite/aloudrite-intellij/variants` did not exist, so none of the four homes held
  anything. The kit's `container/sandbox.sh` gives a variant's home as `variants/<branch>` in `<data>/agentrite/<name>`,
  as the plan has it
- 2026-12-19T11:56:23Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, filled the homes of `sonnet`,
  `opus`, `sol` and `neon` of 0049, one after the other, each made with `mkdir -p` first and filled by the plan's
  script, with no run of this project's sandbox started meanwhile. Copied to each, at the path it has in the volume:
  `.local/share/aloudrite/kokoro-int8-multi-lang-v1_0`, 377 files and 189882497 bytes,
  `.local/share/aloudrite/kokoro-multi-lang-v1_0`, 377 files and 401239297 bytes,
  `.local/share/aloudrite/english-mfa-v3.1.0`, 8 files and 51887069 bytes, `.gradle/caches`, 16768 files and 23110077047
  bytes, and `.gradle/wrapper`, 719 files and 170459142 bytes. In all four homes the script printed the same number of
  files and the same bytes for the copy as for its source, for each of the five directories, so no copy was made again.
  `find <home> ! -uid 1000` printed nothing for each home, and `du -sh` gave 23G for each. The disk had 598 GB free
  afterwards. The homes are outside the checkout, and `git status --porcelain` shows nothing of them
- 2026-12-19T11:56:23Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, of what the spec lists as not
  verified, the work settled two points. What a refresh writes is in the entry on the refresh. The agent's uid in the
  container is the developer's: `id` in a container of the image `aloudrite-intellij-sandbox` run as `1000:1000`, the
  developer's uid and gid, gave `uid=1000(agent) gid=1000(agent)`. That `npm ci` installs the tarball was seen on the
  host only, in the checkout, and not in a clone in the sandbox. The other points stay open, as no sandbox was started
  and no suite of Gradle was run: that a build in a filled home downloads nothing, that the tests find the models there,
  that `./gradlew test` passes in the clone of `checks`, that the three harnesses are logged in and reach their models,
  and that the step that plans ends with 0 for a bug that needs no plan
- 2026-12-19T11:56:23Z [Claude Code, anthropic/claude-fable-5-2] as the implementer, ran the checks of the plan's
  "Verification" on the tree of `5eb21d4` with the plan ticked and these entries not yet committed. `npm ci` ended with
  0, left `git status --porcelain` empty and installed agentrite-variants 1.0.0. The tarball was added in `44cf0d2` of
  this branch. `npx agentrite roles` listed `scorer` after the six roles. `npx agentrite refresh` ended with 0 and left
  `git status --porcelain` empty. `diff` of `variants/set.json`, `variants/plan.json` and `variants/build.json` against
  the extension at `c986f61` printed nothing. `variants/scoring.json` was read line for line against the block of R5 and
  parses as JSON. `npx agentrite wrap --check` passed on `AGENTS.md` and the unit's three documents.
  `npm run check-changes` passed. No suite of Gradle was run, as the spec decides, and neither `variants` nor
  `score-variants` was given. The unit is ready for review, which the human runs
- 2026-12-19T12:30:06Z [OpenCode, openai/gpt-6.2-sol] as the reviewer, reviewed the unit at `db62b2a` as a full review.
  Returned no findings. Blocking findings: none. The findings are in
  `.reviews/0051-prepare-the-first-variants-series/review-2026-12-19T122947Z-openai-gpt-6.2-sol.md`. Did not run Gradle,
  the live series or scoring, or verify sandbox installation, cache reuse, model discovery, harness access, the no-plan
  planner exit or future usage rows
- 2026-12-19T12:32:20Z [human] set the unit to implemented, on the review at `db62b2a`. The status is `implemented`

## Amendments
