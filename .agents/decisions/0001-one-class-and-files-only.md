---
name: 0001 One Class and Files Only
description: The add-on has one plugin class and hands its files to the core instead of parsing them.
tags:
  - agents/decision
date: 2026-12-23
status: accepted
related:
  - "[[core-contract]]"
---

# 0001 One Class and Files Only

> [!note]
> The files became settings: [[0005-professions-are-settings]].

## Context

The professions had to leave the core jar. The core already has a reader for profession files.

## Decision

The core offers `registerProfessions(File)`, and this add-on calls it with its own `professions/` folder. It has only the modules `bukkit` and `platforms/engine`.

## Consequences

- The file format has one owner, the core. A new key needs a core release first.
- The owner of a server edits the files in this add-on's data folder.
