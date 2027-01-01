---
name: maintain-agent-docs
description: How the agent docs of this repository are organized and kept current. Use at the start and end of any task that changes this repository.
metadata:
  tags: agents/skill
  updated: "2026-12-24"
---

# Maintain Agent Docs

## Folder Map

| Folder | Content |
|---|---|
| `.agents/architecture/` | Repository rules and the contract with the core. |
| `.agents/skills/{skill-name}/SKILL.md` | Procedures for changing this repository, one folder per skill. |
| `skills/{skill-id}/SKILL.md` | Published procedures for users of the add-on. Public facts only. |
| `.agents/state/` | `project-status.md`, `open-work.md`, `known-issues.md`. |
| `.agents/history/` | `history-index.md` and `{YYYY}/{MM}/{YYYY-MM-DD}-{slug}.md`. |
| `.agents/decisions/` | `decisions-index.md` and `{NNNN}-{slug}.md`. |

## Steps

1. Read `AGENTS.md` and the state files before the work.
2. Update every doc the change makes wrong, in the same commit. Each skill must work with only its own file. When the profession list, the file format or the MCIdentityProfessions version changes, change the `skills/` files that show it in the same commit.
3. Add a history entry and list it in the index. Record a significant choice as a decision.
4. Update the project status and the `updated` dates.

## Verification

Both commands print nothing:

```bash
find .agents -name '*.md' -not -name SKILL.md -exec basename {} \; | sort | uniq -d
for f in AGENTS.md $(find .agents skills -name '*.md'); do head -n1 "$f" | grep -qx -- '---' || echo "$f"; done
```
