---
name: 2026-12-24 Provider API
description: Task record for moving to the MCIdentityProvider of MCIdentity 7.0.0 and for making the skills stand alone; planned version 0.2.0.
tags:
  - agents/history
date: 2026-12-24
---

# Provider API

**Status:** local branches, not merged

## Goal

The add-on works with MCIdentity 7.0.0, and its skills can be followed on their own.

## Tasks

| # | Title | Branch |
|---|---|---|
| 1 | Call the core's provider | `refactor/provider-api` |
| 2 | Skills | `docs/agent-skill` |

## Progress

### Task 1: refactor/provider-api

- `registerProfessions` is called on `MCIdentityProvider` from the services manager: [[0002-reach-the-core-through-its-provider]].
- Compiled against MCIdentity 7.0.0.

### Task 2: docs/agent-skill

- Three published skills under `skills/`, and the repository skills stand alone.
- The example of `ship-professions` compiles against MCIdentity 7.0.0.
