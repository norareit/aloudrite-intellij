---
kind: task
status: draft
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

## Amendments
