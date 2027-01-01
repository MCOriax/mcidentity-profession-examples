---
name: Repository Rules
description: Standing rules for any change in this repository, with its build and CI facts.
tags:
  - agents/domain
updated: 2026-12-26
---

# Repository Rules

- `bukkit` is the only module: it holds the code and the resources, and builds the server jar. No `api`, `common` or `tools` module exists, because the add-on offers no API, storage or AI tool.
- The plugin never reads a profession itself: [[core-contract]].
- `plugin.yml` uses `${name}` and `${version}`, filled at build time. `DefaultSettings` holds the professions, and MCLibs keeps the changes in its database. No file is written.
- `project-version` in `gradle.properties` is the only version carrier; `AGENTS.md` and [[project-status]] repeat it. `mcidentity-professions-version` beside it is the MCIdentityProfessions version compiled against.
- The build needs `GITHUB_ACTOR` and `GITHUB_TOKEN` to read MCIdentityProfessions and the core from GitHub Packages.
- Nothing builds a pull request in CI. Publish runs when a `release/{version}` pull request merges, then Release attaches the jar.
- The profession table in `wiki/information/professions.md` changes together with `DefaultSettings`.
