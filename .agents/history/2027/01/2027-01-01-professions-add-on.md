---
name: Depend on MCIdentityProfessions
description: The profession system left the core, so the examples register with MCIdentityProfessions.
tags:
  - agents/history
date: 2027-01-01
---

# Depend on MCIdentityProfessions

MCIdentity 9.0.0 holds only the identity system. Professions are in MCIdentityProfessions.

- The one dependency is `mcidentity-professions-bukkit` 0.1.0; `plugin.yml` depends on MCIdentityProfessions.
- The professions are registered with `MCIdentityProfessionsProvider#registerProfessions`.
- Version 0.9.0.

## Verification

- Not built with Gradle on Java 25 and not run on a live server.
