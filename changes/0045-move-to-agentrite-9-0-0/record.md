---
kind: task
status: implemented
timestamp: 2026-12-07T01:03:26Z
---

# 0045 Move to AgentRite 9.0.0

## Log

- 2026-12-07T01:03:26Z [human] asked for every AgentRite project to move to 9.0.0, the release that supports OpenCode 2
  only, as the host moves to OpenCode 2
- 2026-12-07T01:03:26Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, wrote this record. A task: the release
  is named and its "Worth knowing when you update" sections say what a project does. The project is on 8.4.0, so the
  move also takes in the sections of 8.5.0 and 9.0.0. The work is:
    - `npm install --save-dev agentrite@9.0.0`, which moves the devDependency from 8.4.0 to 9.0.0 (with a caret, as now)
      and changes `package-lock.json`
    - `agentrite.json` gains `"modelServer": false,` after `bell`, as "Worth knowing" of 8.5.0 gives it. Every command
      that reads the file refuses it without the key. `false` is decided here: this project does not use a local model
      server through its sandbox, as none of the projects already on 8.5.0 do. Should it, the human says so at approval
      and the value is `true`
    - `npx agentrite refresh`, committing what it rewrites with the move. In 9.0.0 it also writes the `pre-commit` hook
      in `.git/hooks/`, which is not tracked
    - `npm run check-changes`, after the move
    - A start of the sandbox, which the human runs: the first start after the update builds the image again, now on
      Debian 13. OpenCode 2 in this project's sandbox is logged in to once, at that first start, since each project's
      sandbox keeps its own login
  What the release changes for this project, as read from `agentrite.json`, `sandbox/` and `changes/` before writing:
    - `agentrite.json` names `opencode`, so 9.0.0 needs OpenCode 2 on the host. The host runs OpenCode 2.4.5 since its
      change 0013. `sandbox/compose.project.yml` gives no `OPENCODE_VERSION`, so no version of 1 is refused
    - The host's local model providers stay in OpenCode 1's shape, which 9.0.0 still reads
    - `sandbox/Dockerfile` copies Amazon Corretto 25 from the `amazoncorretto:25-jdk` image and installs no package with
      apt, so Debian 13 lacking a package does not concern it. It sets no `ENV PATH`
    - Every role `agentrite.json` names is the kit's own, so no role of the project's own has a name 9.0.0 reserves or a
      `parallelizable` it refuses
    - No unit is `in-progress`, so no review or proposed decline in the old words waits for `npx agentrite complete`
    - From the refresh on, a commit that stages a Markdown file with a line of prose over 120 characters is refused
      until `npx agentrite wrap` has wrapped it
    - `./sandbox.sh <unit>` refuses a unit that is `draft` on the default branch, so this unit is approved before it is
      run in the sandbox
  Not checked: what the refresh of 9.0.0 rewrites here, the image build on Debian 13, and the OpenCode 2 login in the
  sandbox. Status left at `draft` for the human's approval
- 2026-12-07T12:09:29Z [human] asked for the local model server to be available in every project, `"modelServer": true`,
  and for every project to support every harness of the kit, adding Codex, `codex`, Junie, `junie`, and Antigravity CLI,
  `agy`, to `harnesses`, as part of this move
- 2026-12-07T12:09:29Z [Claude Code, anthropic/claude-opus-5-5] as the specifier, widened the work to the request.
  agentrite-gui took in Junie and Antigravity CLI the same way in its unit 0001. The work gains:
    - `agentrite.json` gains `"modelServer": true,` after `bell`, in place of the `false` decided above
    - `harnesses` in `agentrite.json` becomes `["claude", "opencode", "codex", "junie", "agy"]`, the five harnesses
      9.0.0 knows, and `npx agentrite init` of 9.0.0 writes the `.codex/config.toml`, `.junie/AGENTS.md` and
      `.agents/AGENTS.md` that go with them. The refresh writes the role wrappers in `.codex/agents/`, `.junie/agents/`
      and `.agents/agents/`. None of `.codex/`, `.junie/` and `.agents/` exists here yet
    - `.codex/agents/`, `.junie/agents/` and `.agents/agents/` added to the list of wrapper directories in `AGENTS.md`,
      after `.opencode/agents/` on line 23
  What this changes for the project, as read from `agentrite.json`, `AGENTS.md`, the kit's `SETUP.md` and `SANDBOX.md`
  of 9.0.0 and the host before writing:
    - Each start admits the local model server at `host.docker.internal:11434`, and gives OpenCode in the sandbox the
      host's local providers: `llamacpp`, from `~/.config/opencode/opencode.jsonc`, in OpenCode 1's shape. The server
      listens on `0.0.0.0:11434`. The container reaches the server's whole API, as any program on the host does
    - Codex is logged in once per log directory, with `codex login --device-auth` in the sandbox for a ChatGPT account,
      which the human runs. On the host, Codex reads `.codex/config.toml` and `.codex/agents/` only once the developer
      has marked the project trusted in Codex; in the sandbox it is trusted for every run. The host has Codex 0.167.0
    - Junie is given the token of `~/.config/agentrite/junie-token`, which exists with mode 600, at each start, so there
      is no login in the sandbox. A run of Junie rings no bell
    - Antigravity CLI is logged in once per log directory, with `./sandbox.sh --in-place agy`, which the human runs. Its
      telemetry is turned off in the account, with `/config` in an interactive `agy`
    - The image holds the harnesses `harnesses` names, so the first start after the move also installs Codex, Junie and
      Antigravity CLI
    - Every role `agentrite.json` names is the kit's own, so none has a name 9.0.0 reserves for an agent of Codex, Junie
      or Antigravity CLI
  Not checked: whether the host's firewall lets the networks Compose makes reach port 11434, and a run of Codex, Junie
  or Antigravity CLI, on the host or in the sandbox. Status left at `draft` for the human's approval
- 2026-12-07T12:28:37Z [human] approved the record. The status is `approved`
- 2026-12-07T12:28:53Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, began the work. The status is
  `in-progress`
- 2026-12-07T12:31:22Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, moved to AgentRite 9.0.0 in
  `5df24e1`: the devDependency and lockfile, `modelServer` and the five harnesses in `agentrite.json`, and the three
  wrapper directories in `AGENTS.md`. `npx agentrite init` wrote the wrappers in `.codex/agents/`, `.junie/agents/` and
  `.agents/agents/`, `.codex/config.toml`, `.junie/AGENTS.md`, `.agents/AGENTS.md` and the untracked `pre-commit` hook,
  and `npx agentrite refresh` after it reported every file it lists up to date. On `5df24e1`, `npm run check-changes`
  passed, `./gradlew buildPlugin` succeeded, and `./gradlew :test --rerun :core:test --rerun` reported no failures or
  errors: 537 tests with 1 skipped in the plugin, 609 with 7 skipped in the core. The skipped ones are the real model
  download test and measurements. The model server listens on `0.0.0.0:11434` on the host. Not checked: the sandbox
  image build, a request to the model server from the sandbox, and a run or login of any harness, which wait for the
  human's start of the sandbox
- 2026-12-07T12:39:12Z [human] asked for the review-merger role to be installed as part of this unit, and for it to be
  implemented
- 2026-12-07T12:39:13Z [Claude Code, anthropic/claude-sonnet-5-5] as the specifier, widened the work to the request,
  which stays `in-progress`: `roles` in `agentrite.json` gains
  `"review-merger": "node_modules/agentrite/roles/review-merger.md"` after the four, as `SETUP.md` of 9.0.0 gives it,
  `npx agentrite refresh` writes its wrappers for the five harnesses, and `AGENTS.md` no longer says there are four
  roles. The orchestrator stays on the kit's default definition, which has no merge step
- 2026-12-07T12:40:39Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, installed the review-merger in
  `7e2add3`: its line in `roles`, the five wrappers and the list in `.agentrite/instructions.md` that
  `npx agentrite refresh` wrote, and the wording of `AGENTS.md`. On `7e2add3`, `npm run check-changes` passed,
  `./gradlew buildPlugin` succeeded, and `./gradlew :test --rerun :core:test --rerun` reported no failures or errors:
  537 tests with 1 skipped in the plugin, 609 with 7 skipped in the core. Not checked: a run of the review-merger in any
  harness
- 2026-12-07T13:33:03Z [Codex, openai/gpt-6] as the reviewer, reviewed the unit at
  `fa183ddaea4907a3453e5fac5f8a4033b65a3cd0` for merging as a full review. Returned no findings. The review is in
  `.reviews/0045-move-to-agentrite-9-0-0/review-2026-12-07T133302Z-openai-gpt-6.md`. The plugin build, both test suites
  and the change check passed. Did not verify the sandbox rebuild, model-server connectivity, harness login or runtime
  behavior, or a run of the review-merger
- 2026-12-07T13:38:55Z [Junie, google/gemini-4-neon] as the reviewer, reviewed the unit at
  `20f0704d56f118c619b25e78f4a2f200e543a8a7` for merging as a full review. Returned no findings. The findings are in
  `.reviews/0045-move-to-agentrite-9-0-0/review-2026-12-07T133832Z-google-gemini-4-neon.md`. Did not verify the sandbox
  image rebuild on Debian 13, model-server connectivity from the sandbox, harness login or runtime behavior, or a run of
  the review-merger
- 2026-12-07T13:39:43Z [Claude Code, anthropic/claude-sonnet-5-5] as the review-merger, merged the reviews of the unit
  at `20f0704d56f118c619b25e78f4a2f200e543a8a7` into one. Returned no findings. Blocking findings: none. The merged
  review is `.reviews/0045-move-to-agentrite-9-0-0/merged-2026-12-07T133943Z-anthropic-claude-sonnet-5-5.md`, of the
  source reviews `review-2026-12-07T133302Z-openai-gpt-6.md` and `review-2026-12-07T133832Z-google-gemini-4-neon.md`.
  Left out none
- 2026-12-07T13:40:27Z [human] reported the sandbox started, the logins to OpenCode, Codex and Antigravity CLI done,
  Antigravity CLI's telemetry turned off, and all of it working
- 2026-12-07T13:40:27Z [Claude Code, anthropic/claude-sonnet-5-5] as the implementer, ran `./sandbox.sh --in-place curl`
  on `http://host.docker.internal:11434/v1/models` from the host: the entrypoint admitted the model server and the
  request returned HTTP 200 with the list of llama.cpp's models, so the host's firewall needs no new rule. A request
  that runs a model was not made
- 2026-12-07T13:42:31Z [human] set the unit to implemented, on the review at `20f0704d56f118c619b25e78f4a2f200e543a8a7`.
  The status is `implemented`

## Amendments
