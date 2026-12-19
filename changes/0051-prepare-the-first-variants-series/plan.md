# Prepare the first variants series

## Approach

The plan was written against `feature-0051-prepare-the-first-variants-series` at `73c4b0b`, with the kit 9.7.0.

All of it is done on the host, in the developer's checkout of this project with the unit's branch checked out, as the
spec decides. The planner ran in the sandbox, so what the plan says of the extension's checkout, of Docker and of the
host's directories comes from `spec.md` and `record.md` and was not seen. Where one of these turns out otherwise, log it
in `record.md`, and stop where it makes a requirement unreachable.

* **Extension**: the checkout is `/home/stef/projects/agentrite-variants`, called `<extension>` below. The tarball is
  `vendor/agentrite-variants-1.0.0.tgz`
* **Series files**: `variants/set.json`, `variants/plan.json`, `variants/build.json` and `variants/scoring.json`. The
  first three have the same paths as in the extension, so they are expected to be byte for byte its files at `c986f61`
* **Homes**: `<data>/agentrite/aloudrite-intellij/variants/<branch>`, where `<data>` is `$XDG_DATA_HOME` or else
  `~/.local/share`, and `<branch>` is `bugfix-0049-punctuation-in-inline-code-cuts-the-sentence--<name>` for `sonnet`,
  `opus`, `sol` and `neon`. `aloudrite-intellij` is the name of the project root's directory, from which the kit's
  `sandbox.sh` takes it
* **What is copied**: five directories, each to the same path in the home as it has in the home volume
  `aloudrite-intellij-sandbox_agent-home`:
    * `.local/share/aloudrite/kokoro-int8-multi-lang-v1_0`
    * `.local/share/aloudrite/kokoro-multi-lang-v1_0`
    * `.local/share/aloudrite/english-mfa-v3.1.0`
    * `.gradle/caches`
    * `.gradle/wrapper`

  Nothing else of the volume is copied, the logins and settings least of all, since the kit copies those itself at the
  start of a variant's run

The unit adds no code, so there is no test to write and no commit point for tests. The checks under "Verification" prove
the requirements.

## Files

- `vendor/agentrite-variants-1.0.0.tgz`: the tarball of the extension, new
- `package.json`, `package-lock.json`: the development dependency on the tarball
- `agentrite.json`: the extension and the role `scorer`
- `.agentrite/instructions.md` and the wrappers of `scorer` in `.claude/agents/`, `.opencode/agents/`, `.codex/agents/`,
  `.junie/agents/` and `.agents/agents/`: written by the refresh. Which files it writes exactly was not verified
- `variants/set.json`, `variants/plan.json`, `variants/build.json`, `variants/scoring.json`: new
- `AGENTS.md`: the paragraph on the extension

## Tasks

- [x] Check that `git -C <extension> rev-parse master` gives a commit that is or descends from `c986f61`, and stop where
  it does not. Run `mkdir vendor`, and make the tarball with `npm pack --pack-destination <project>/vendor`, run in
  `<extension>` where its `HEAD` is `c986f61` and `git status --porcelain` is empty, and otherwise in a new clone of it
  in a temporary directory, checked out at `c986f61`. Check that the one file made is `agentrite-variants-1.0.0.tgz`,
  that its `package.json` gives version 1.0.0, and that `git -C <extension> status --porcelain` is as it was before (R1)
- [x] Run `npm install --save-dev ./vendor/agentrite-variants-1.0.0.tgz`, and check that `package.json` and
  `package-lock.json` name the tarball under `vendor/` by a relative path, and that the kit is still at 9.7.0 (R1)
- [x] In `agentrite.json`, set `extensions` to hold `"agentrite-variants": {}`, and add
  `"scorer": "node_modules/agentrite-variants/roles/scorer.md"` after the six roles of `roles` (R1, R2)
- [x] Run `npx agentrite refresh`, read what it changed and any notice it prints, and log in `record.md` which files it
  wrote (R3)
- [x] In `AGENTS.md`, add a short paragraph directly after the one that opens with "The kit is a dependency". It says
  that `agentrite-variants` is not on the npm registry and is installed from the tarball committed in `vendor/`, that
  moving to a newer one is a tarball with a raised version in place of the old one, the install of it,
  `npx agentrite refresh` and one commit of the tarball, `package.json`, `package-lock.json` and what the refresh wrote,
  and that the rest is in the extension's README, linked at `node_modules/agentrite-variants/README.md` (R6)
- [x] Log in `record.md` the full hash of the commit the tarball was made from, and whether it was made in the checkout
  or in a clone (R1)
- [x] Commit the above as the first commit point
- [x] Write `variants/set.json`, `variants/plan.json` and `variants/build.json` from
  `git -C <extension> show c986f61:variants/<file>`. Change a path in `set.json` only where it does not lead to the file
  here. Check the three against every value the bullets of R4 give, and stop and log it where one differs, since R4 then
  contradicts itself (R4)
- [x] Write `variants/scoring.json` with exactly the content R5 gives, without the indentation of the list it stands in
  there (R5)
- [x] Commit the four files as the second commit point
- [ ] Prepare the copy. Check that `docker volume inspect aloudrite-intellij-sandbox_agent-home` finds the volume, since
  Docker makes an empty one for a name it does not know, that
  `docker ps --filter volume=aloudrite-intellij-sandbox_agent-home` lists no container, that the disk of `<data>` has at
  least 100 GB free, and that none of the four homes holds one of the five directories. Where a container runs, wait for
  it or ask the developer, and stop none. Where a home holds one of the directories, ask the developer before removing
  anything (R7)
- [ ] Fill the four homes, one after the other, with no run of this project's sandbox started meanwhile. Make each home
  with `mkdir -p` as the developer first, since Docker would make it as root. Then copy with the script below (R7)

  ```bash
  docker run --rm --network none --cap-drop ALL --security-opt no-new-privileges \
    --user "$(id -u):$(id -g)" \
    --volume aloudrite-intellij-sandbox_agent-home:/source:ro --volume "$home:/target" \
    --entrypoint bash aloudrite-intellij-sandbox -c '
      set -euo pipefail
      for path in .local/share/aloudrite/{kokoro-int8-multi-lang-v1_0,kokoro-multi-lang-v1_0,english-mfa-v3.1.0} \
          .gradle/{caches,wrapper}; do
        mkdir -p "/target/$(dirname "$path")"
        cp -a "/source/$path" "/target/$path"
        for root in /source /target; do
          find "$root/$path" -type f -printf "%s\n" |
            awk -v name="$root/$path" "{ count++; size += \$1 } END { printf \"%s %d %.0f\n\", name, count, size }"
        done
      done'
  ```

- [ ] Compare the printed lines: for each of the five directories of each home, the number of files and the bytes of
  `/target` are those of `/source`. Check that `find "$home" ! -uid "$(id -u)"` prints nothing. Where a copy differs,
  remove that directory of that home alone and copy it again (R7)
- [ ] Log in `record.md` the five directories copied, with the number of files and the bytes of each, and the size of
  each home as `du -sh` gives it (R7)
- [ ] Log in `record.md` which of the points the spec lists as not verified were settled by the work, and how, and that
  the others stay open
- [ ] Run the checks under "Verification", log what they reported, and commit the documents as the last commit point
  (R8)

## Verification

- [ ] `npm ci` ends with 0 and leaves `git status --porcelain` empty, and `node_modules/agentrite-variants/package.json`
  gives version 1.0.0 (R1)
- [ ] `git log -1 --format=%H -- vendor/agentrite-variants-1.0.0.tgz` gives a commit of this branch, and `record.md`
  names the commit of the extension (R1)
- [ ] `npx agentrite roles` lists `scorer` beside the six roles (R2)
- [ ] After the first two commit points, `npx agentrite refresh` ends with 0, which it does not for an extension at
  fault, and leaves `git status --porcelain` empty (R1, R3)
- [ ] `diff <(git -C <extension> show c986f61:variants/<file>) variants/<file>` prints nothing for `plan.json` and
  `build.json`, and for `set.json` nothing but paths (R4)
- [ ] `variants/scoring.json` is the JSON block of R5 line for line, and parses as JSON (R5)
- [ ] The paragraph in `AGENTS.md` says each thing R6 lists, and `npx agentrite wrap --check` passes on the Markdown
  files the unit changed (R6)
- [ ] The counts, bytes and owner of the copies are as the tasks compare them, in all four homes, and
  `git status --porcelain` shows nothing of them (R7)
- [ ] `npm run check-changes` passes on the final commit (R8)

No suite of Gradle is run, as the spec decides. The `variants` and `score-variants` commands are not given either, since
the series is the developer's.

## Commit Points

- [x] The extension installed and named, the role, what the refresh wrote, the paragraph in `AGENTS.md` and the record's
  entries on them, in one commit
- [x] The set file, the two definitions and the scoring file
- [ ] The record of the copies and of the checks, with the plan ticked
