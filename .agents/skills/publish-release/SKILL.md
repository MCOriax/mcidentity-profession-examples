---
name: publish-release
description: Publish the add-on through a release branch. Use only when the owner approves a release.
metadata:
  tags: agents/skill
  updated: "2026-12-23"
---

# Publish a Release

1. Branch from `master` as `release/{version}`.
2. Set `project-version` in `gradle.properties`, and the version in `AGENTS.md` and `.agents/state/project-status.md`.
3. Add `wiki/logs/{Major}/{Minor}/{Patch}/CHANGELOG.md`.
4. Commit as `release: {version}`, open the pull request `Release {version}` into `master` and merge it after the owner's yes.
5. Check that Publish and then Release succeed, and that the release `v{version}` has the jar.
