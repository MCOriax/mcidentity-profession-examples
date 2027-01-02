---
name: Project Status
description: Current state of the repository, with implemented capabilities, build and test health, and versions.
tags:
  - agents/state
updated: 2027-01-02
---

# Project Status

> [!abstract] Snapshot
> MCIdentityProfessionExamples is at version 0.10.1. It gives MCIdentityProfessions 21 professions. It has not been run on a live server.

## Implemented Capabilities

- 21 professions as settings, registered with MCIdentityProfessions: complete, see [[core-contract]]
- Three published skills under `skills/`: complete
- `/mcidentityprofessionexamples version check` and one check after every server start, through `PluginVersions` of MCLibs.
- `/mcidentityprofessionexamples ask` and `/mcidentityprofessionexamples chat`: complete, see [[0004-ask-and-chat-from-mclibs]]
- `/mcidentityprofessionexamples log`, and every change in the event and audit log of MCLibs: complete, see [[2026-12-28-event-and-audit-log]]

## Build and Test Health

| Check | Command | Last Result | Verified |
|-------|---------|-------------|----------|
| Build and tests | `./gradlew build` | not run with Gradle since the move to MCIdentityProfessions | 2027-01-01 |

`ProfessionExamplesTest` proves that there are 21 professions and that every action key exists in MCIdentityProfessions.

## Versions and Environment

- `project-version` 0.10.1, compiled against MCIdentityProfessions 0.1.0: `gradle.properties`.
- MCLibs compiled against, 0.15.0: `bukkit/build.gradle`.

## Last Change

- [[2027-01-02-plugin-description|Plugin Description]]
- [[2027-01-01-professions-add-on|Depend on MCIdentityProfessions]]
- 2026-12-28: [[2026-12-28-event-and-audit-log|Event and Audit Log]]
