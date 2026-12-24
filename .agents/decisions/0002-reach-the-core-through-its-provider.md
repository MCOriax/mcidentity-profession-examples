---
name: 0002 Reach The Core Through Its Provider
description: The add-on takes MCIdentityProvider from the services manager instead of calling the core's plugin class.
tags:
  - agents/decision
date: 2026-12-24
status: accepted
related:
  - "[[core-contract]]"
  - "[[0001-one-class-and-files-only]]"
---

# 0002 Reach The Core Through Its Provider

## Context

MCIdentity 7.0.0 puts its whole API in one file, `MCIdentityProvider`, and removes `MCIdentityPlugin#registerProfessions(File)`.

## Decision

The add-on loads `MCIdentityProvider` from Bukkit's services manager and calls `registerProfessions(File)` on it. It gets no provider of its own: it offers no API.

## Consequences

- MCIdentity 7.0.0 is the oldest core the add-on runs on.
- A missing service covers both a disabled core and an old one, with one message.
