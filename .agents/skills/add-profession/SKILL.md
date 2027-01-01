---
name: add-profession
description: Add, change or remove an example profession in this repository. Use when a block under professions in bukkit/src/main/java/io/github/mcoriax/mcidentityprofessionexamples/bukkit/DefaultSettings.java changes.
metadata:
  tags: agents/skill
  updated: "2026-12-26"
---

# Add an Example Profession

1. Add or edit the block `professions.{code}` in `DefaultSettings` in `bukkit`, in alphabetical order. The code is one lowercase word and has no dot. Copy a block with a similar theme as the start.
2. A block has `display_name`, `level.max`, `level.exp_up`, `stats_random`, `stats`, `skins` and one key per EXP action. Give all nine stats (`energy`, `health`, `food`, `strength`, `defense`, `wisdom`, `luck`, `agility`, `resilience`) and keep the total near the other blocks. Use only action keys that are constants of the core's `io.github.mcoriax.mcidentity.bukkit.util.ExpAction`.
3. Update its row in `wiki/information/professions.md`. When the number or the list changes, also update `ProfessionExamplesTest`, `README.md`, `AGENTS.md`, `plugin.yml`, and the list in `skills/mcidentityprofessionexamples-copy-profession/SKILL.md`.
4. Run `./gradlew build` with `GITHUB_ACTOR` and `GITHUB_TOKEN` set. `ProfessionExamplesTest` fails on an unknown action.
