---
name: add-profession
description: Add, change or remove an example profession. Use when a file under platforms/engine/src/main/resources/professions/ changes.
metadata:
  tags: agents/skill
  updated: "2026-12-23"
---

# Add an Example Profession

1. Add `platforms/engine/src/main/resources/professions/{code}.yml`. The file name and `system_code` are the same lowercase word. Copy a file with a similar theme as the start.
2. Give all nine stats and keep the total near the other files. Use only action keys that exist in the core's `ExpAction`.
3. Add the code to `PROFESSIONS` in `MCIdentityProfessionExamplesPlugin`, in alphabetical order.
4. Add its row to `wiki/information/professions.md`, and correct the count of professions in `README.md`, `AGENTS.md` and `plugin.yml`.
5. Run the tests. `ProfessionExamplesTest` fails on a missing list entry, a wrong code or an unknown action.
