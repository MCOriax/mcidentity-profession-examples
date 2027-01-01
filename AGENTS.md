---
name: Agent Entry File
description: Entry point for AI agents working in the mcidentity-profession-examples repository. Summarizes the repository and links to detailed docs in .agents/.
tags:
  - agents/entry
updated: 2026-12-24
---

# Agent Entry File

> [!info] Audience
> This file and everything under `.agents/` are written for AI agents working in this repository. Human-facing documentation lives in `README.md` and `wiki/`.

`mcidentity-profession-examples` builds MCIdentityProfessionExamples, an add-on that gives the MCIdentityProfessions add-on of MCIdentity 21 ready-made professions on SpigotMC, PaperMC and Folia from one universal jar. It holds professions as settings and one plugin class, and stores nothing itself.

## Tech Stack

- Java 25 toolchain, Gradle multi-project with the committed wrapper (`gradlew`, `settings.gradle`)
- Shared build logic from `io.github.mcengine.build-logic` 0.6.0 (`build.gradle`)
- Version 0.10.0 in `project-version` of `gradle.properties`, group `io.github.mcoriax`

## Repository Map

| Path | Purpose |
|------|---------|
| `bukkit/` | The plugin class and its tests. Published. Holds `plugin.yml` and the setting defaults (`DefaultSettings`), with the professions, and builds the server jar. |
| `skills/` | Published skills for users of the add-on. |
| `.github/workflows/` | `publish.yml` and `release.yml`. |
| `wiki/` | Human documentation and release logs. |

## Key Boundaries

- Reading, storing and rewarding professions belongs to MCIdentityProfessions. This repository only brings settings, and reaches it only through `MCIdentityProfessionsProvider`. See [Repository Rules](.agents/architecture/repository-rules.md).
- `MCIdentityProfessionExamplesPlugin` holds only what the server calls and hands it to `MCIdentityProfessionExamplesLifecycle`. This add-on has no API of its own.
- Never change `project-version` without the owner's approval. See [Repository Rules](.agents/architecture/repository-rules.md).
- The plugin writes to the log of MCLibs, through `PluginLogs`.

## External Integrations

- MCIdentityProfessions, hard dependency (0.1.0 or newer, brings the MCIdentity core): `MCIdentityProfessionsProvider#registerProfessions`, taken from the services manager, reads the professions. See [Core Contract](.agents/architecture/core-contract.md).
- MCLibs, hard dependency (0.15.0 or newer): the settings, the version check, `ask` and `chat`.
- MCMultiverse and MCRealm, soft dependencies for load order only.

## Documentation

- [Repository Rules](.agents/architecture/repository-rules.md): standing rules, build and CI facts
- [Core Contract](.agents/architecture/core-contract.md): what the add-on hands to MCIdentityProfessions

## Skills

For changing this repository:

- [Build and Test](.agents/skills/build-and-test/SKILL.md): before every commit that changes code or a profession
- [Add an Example Profession](.agents/skills/add-profession/SKILL.md): a new or changed profession
- [Publish a Release](.agents/skills/publish-release/SKILL.md): ship an approved version
- [Maintain Agent Docs](.agents/skills/maintain-agent-docs/SKILL.md): keep these docs current

For users of the add-on (published):

- [Copy an Example Profession](skills/mcidentityprofessionexamples-copy-profession/SKILL.md): own profession from an example
- [Change an Example Profession](skills/mcidentityprofessionexamples-change-profession/SKILL.md): edit, remove or restore one
- [Ship Professions](skills/mcidentityprofessionexamples-ship-professions/SKILL.md): own add-on jar

## State and History

- [Project Status](.agents/state/project-status.md): current state of the repository
- [Open Work](.agents/state/open-work.md): in-progress and planned work
- [Known Issues](.agents/state/known-issues.md): known bugs and limitations
- [History Index](.agents/history/history-index.md): chronological record of changes
- [Decisions Index](.agents/decisions/decisions-index.md): significant technical decisions

## Working Rules

- Before starting a task, read Project Status and Open Work.
- After changing the repository, update the affected `.agents/` files and add a history entry, as described in [Maintain Agent Docs](.agents/skills/maintain-agent-docs/SKILL.md).
