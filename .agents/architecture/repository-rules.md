---
name: Repository Rules
description: Standing rules for any change in this repository, with its build and CI facts.
tags:
  - agents/domain
updated: 2026-12-26
---

# Repository Rules

- `bukkit` is the only module: it holds the code and the resources, and builds the server jar. No `api`, `common` or `tools` module exists, because the add-on offers no API, storage or AI tool.
- The plugin never reads a profession file itself: [[core-contract]].
- `plugin.yml` uses `${name}` and `${version}`, filled at build time. The plugin has no `settings.yml`: it has no setting.
- `project-version` in `gradle.properties` is the only version carrier; `AGENTS.md` and [[project-status]] repeat it. `mcidentity-core-version` beside it is the core version compiled against.
- The build needs `GITHUB_ACTOR` and `GITHUB_TOKEN` to read the core from GitHub Packages.
- Nothing builds a pull request in CI. Publish runs when a `release/{version}` pull request merges, then Release attaches the jar.
- The profession table in `wiki/information/professions.md` changes together with the files.
