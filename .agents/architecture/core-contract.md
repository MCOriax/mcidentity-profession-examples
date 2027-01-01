---
name: Core Contract
description: How the add-on hands its professions to MCIdentityProfessions, and which behavior belongs to MCIdentityProfessions.
tags:
  - agents/domain
related:
  - "[[repository-rules]]"
source-paths:
  - bukkit/src/main/java/
updated: 2027-01-01
---

# Core Contract

| Step | Who |
|---|---|
| Load `DefaultSettings` and the changes of the server owner with `PluginSettings` of MCLibs | this add-on |
| Take `MCIdentityProfessionsProvider` from the services manager and call `registerProfessions(Map)` in `onEnable` | this add-on |
| Read each profession, skip a code that already exists, store the rest on the first tick | MCIdentityProfessions |

- `depend` makes MCIdentityProfessions enable first. The add-on stops when the services manager has no `MCIdentityProfessionsProvider`: MCIdentityProfessions is disabled.
- A profession in the settings of MCIdentityProfessions wins over one here.
- The keys of a profession are MCIdentityProfessions': the fields `system_code` (the key of the block when missing), `display_name`, `level`, `stats_random`, `stats`, `skins`, and one key per action in MCIdentityProfessions' `ExpAction`.
