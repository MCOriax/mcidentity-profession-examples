---
name: add-profession
description: Add, change or remove an example profession in this repository. Use when a file under platforms/engine/src/main/resources/professions/ changes.
metadata:
  tags: agents/skill
  updated: "2026-12-24"
---

# Add an Example Profession

1. Add or edit `platforms/engine/src/main/resources/professions/{code}.yml`. The file name and `system_code` are the same lowercase word. Copy a file with a similar theme as the start.
2. A file has `system_code`, `display_name`, `level.max`, `level.exp_up`, `stats_random`, `stats`, `skins` and one key per EXP action. Give all nine stats (`energy`, `health`, `food`, `strength`, `defense`, `wisdom`, `luck`, `agility`, `resilience`) and keep the total near the other files. Use only action keys that are constants of the core's `io.github.mcoriax.mcidentity.bukkit.util.ExpAction`.
3. Keep `PROFESSIONS` in `bukkit/src/main/java/io/github/mcoriax/mcidentityprofessionexamples/bukkit/MCIdentityProfessionExamplesLifecycle.java` in step, in alphabetical order. Remove the file and the entry together.
4. Update its row in `wiki/information/professions.md`. When the number or the list changes, also update `README.md`, `AGENTS.md`, `plugin.yml`, and the list in `skills/mcidentityprofessionexamples-copy-profession/SKILL.md`.
5. Run `./gradlew build` with `GITHUB_ACTOR` and `GITHUB_TOKEN` set. `ProfessionExamplesTest` fails on a missing list entry, a wrong code or an unknown action.
