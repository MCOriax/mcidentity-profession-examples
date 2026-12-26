---
name: 0004 Ask and Chat From MCLibs
description: The command gets ask and chat from MCLibs.
tags:
  - agents/decision
date: 2026-12-26
status: accepted
---

# 0004 Ask and Chat From MCLibs

## Context

The owner wants every plugin to have `ask` and `chat`, which send the AI only the tools of that plugin.

## Decision

`AgentCommands.enable` of MCLibs adds both to the command. This add-on has no tool and no setting, so the AI only gets the question and the name of the plugin.

## Consequences

- MCLibs 0.10.0 is needed. MCAgents and MCAgentsChat stay optional.
