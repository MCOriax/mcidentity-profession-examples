---
name: 2026-12-23 Example Professions
description: Task record for creating the add-on with the 21 professions that MCIdentity shipped before; closes with release 0.1.0.
tags:
  - agents/history
date: 2026-12-23
---

# Example Professions

**Status:** done, merged through release 0.1.0

## Goal

The owner wants MCIdentity to hold only the profession system, and an extension to bring the professions.

## Tasks

| # | Title | Branch |
|---|---|---|
| 1 | Build the add-on | `feat/example-professions` |
| 2 | Release 0.1.0 | `release/0.1.0` |

## Progress

### Task 1: feat/example-professions

- The 21 files are byte for byte those of MCIdentity 6.0.0.
- One plugin class writes them and calls the core: [[0001-one-class-and-files-only]].
- `./gradlew build` passes against MCIdentity 6.1.0.

### Task 2: release/0.1.0

- First release. Not run on a live server.
