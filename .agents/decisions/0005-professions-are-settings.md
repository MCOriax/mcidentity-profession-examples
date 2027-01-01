---
name: 0005 Professions Are Settings
description: The 21 professions are a block of the setting defaults, and MCLibs keeps the changes of the server owner in its database.
tags:
  - agents/decision
date: 2026-12-26
status: accepted
related:
  - "[[core-contract]]"
---

# 0005 Professions Are Settings

## Context

The owner wants no plugin to use files on the disk, only memory and the database.

## Decision

`DefaultSettings` holds the professions under `professions`. `PluginSettings` of MCLibs merges them with the changes in the database, and the add-on hands the block to `MCIdentityProvider#registerProfessions(Map)`.

## Consequences

- Only what a server owner changed is stored, so a better example in a new version reaches every server that did not change it.
- A profession is removed with `/mclibs settings remove` and comes back with `reset`.
- The add-on needs MCIdentity 8.0.0 and MCLibs 0.10.0.
