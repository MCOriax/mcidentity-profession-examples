---
name: Core Contract
description: How the add-on hands its professions to MCIdentity, and which behavior belongs to the core.
tags:
  - agents/domain
related:
  - "[[repository-rules]]"
source-paths:
  - bukkit/src/main/java/
updated: 2026-12-26
---

# Core Contract

| Step | Who |
|---|---|
| Load `settings.yml` and the changes of the server owner with `PluginSettings` of MCLibs | this add-on |
| Take `MCIdentityProvider` from the services manager and call `registerProfessions(Map)` in `onEnable` | this add-on |
| Read each profession, skip a code that already exists, store the rest on the first tick | MCIdentity |

- `depend` makes MCIdentity enable first. The add-on stops when the services manager has no `MCIdentityProvider`: MCIdentity is disabled.
- A profession in the settings of MCIdentity wins over one here.
- The keys of a profession are the core's: the fields `system_code` (the key of the block when missing), `display_name`, `level`, `stats_random`, `stats`, `skins`, and one key per action in the core's `ExpAction`.
