---
name: Core Contract
description: How the add-on hands its profession files to MCIdentity, and which behavior belongs to the core.
tags:
  - agents/domain
related:
  - "[[repository-rules]]"
source-paths:
  - bukkit/src/main/java/
updated: 2026-12-24
---

# Core Contract

| Step | Who |
|---|---|
| Write `professions/*.yml` into the data folder when the folder is missing | this add-on |
| Take `MCIdentityProvider` from the services manager and call `registerProfessions(File)` in `onEnable` | this add-on |
| Read each file, skip a code that already exists, store the rest on the first tick | MCIdentity |

- `depend` makes MCIdentity enable first. The add-on stops when the services manager has no `MCIdentityProvider`: MCIdentity is disabled or older than 7.0.0.
- Files in `plugins/MCIdentity/professions/` win over the files here.
- The keys of a file are the core's: the fields `system_code`, `display_name`, `level`, `stats_random`, `stats`, `skins`, and one key per action in the core's `ExpAction`.
