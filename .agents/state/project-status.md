---
name: Project Status
description: Current state of the repository, with implemented capabilities, build and test health, and versions.
tags:
  - agents/state
updated: 2026-12-26
---

# Project Status

> [!abstract] Snapshot
> MCIdentityProfessionExamples is at version 0.6.0. It gives MCIdentity 21 professions. It has not been run on a live server.

## Implemented Capabilities

- 21 profession files, registered with the core: complete, see [[core-contract]]
- Three published skills under `skills/`: complete
- `/mcidentityprofessionexamples version check` and one check after every server start, through `PluginVersions` of MCLibs.
- `/mcidentityprofessionexamples ask` and `/mcidentityprofessionexamples chat`: complete, see [[0004-ask-and-chat-from-mclibs]]

## Build and Test Health

| Check | Command | Last Result | Verified |
|-------|---------|-------------|----------|
| Build and tests | `./gradlew build` | passed | 2026-12-26 |

`ProfessionExamplesTest` proves that the jar's files match the plugin's list, that each file is named after its `system_code`, and that every action key exists in the core.

## Versions and Environment

- `project-version` 0.6.0, compiled against MCIdentity 7.4.1: `gradle.properties`.
- MCLibs compiled against, 0.9.0: `bukkit/build.gradle`.

## Last Change

- [[2026-12-26-ask-and-chat|Ask and Chat]]
