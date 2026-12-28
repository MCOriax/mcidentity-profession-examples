---
name: Event and Audit Log
description: MCIdentityProfessionExamples writes its changes to the event and audit log of MCLibs.
tags:
  - agents/history
date: 2026-12-28
---

# Event and Audit Log

The owner asked for a detailed log in every plugin, as MCMultiverse and MCRealm have one.

- `PluginLogs.enable` of MCLibs 0.14.0 records commands, menus, warnings, the start and the stop, and adds `/mcidentityprofessionexamples log`, behind `mcoriax.mcidentityprofessionexamples.command.log`.
- The lifecycle writes how many professions it registered.
- MCLibs 0.14.0 is needed now.

## Tests

- The build covers the start.
- The descriptor tests know the new node.

## Verification

- `./gradlew build` passed on 2026-12-28. Not run on a live server.
