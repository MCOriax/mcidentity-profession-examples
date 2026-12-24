---
name: mcidentityprofessionexamples-change-profession
description: Lets a server owner change, remove or restore one of the professions that MCIdentityProfessionExamples adds to MCIdentity. Use it when an example profession gives too much or too little EXP, has the wrong name or levels, or should go away.
metadata:
  tags: agents/skill plugin/mcidentityprofessionexamples
  updated: "2026-12-24"
---

# Change an Example Profession

Edits a profession that the add-on already provides, and keeps its code.

## When to Use

- An example gives too much or too little EXP, or has the wrong name, levels or head.
- A server does not want one of the examples.

## Prerequisites

- MCIdentity 7.0.0 or newer, its required plugin MCLibs and MCIdentityProfessionExamples in `plugins/`.
- `enable: true` in `plugins/MCIdentity/config.yml` and in `plugins/MCIdentityProfessionExamples/config.yml`.
- One start with both enabled, so that `plugins/MCIdentityProfessionExamples/professions/` exists.

## Steps

1. Open `plugins/MCIdentityProfessionExamples/professions/miner.yml`. These files are yours: an update never overwrites them.
2. Change it. Do not change `system_code`: the level and EXP of players are stored under it.
3. To remove a profession, delete its file. It does not come back. To get all examples back, delete the whole `professions` folder, which also loses your edits.
4. Restart the server.

A file in `plugins/MCIdentity/professions/` with the same `system_code` wins over the add-on's file. Look there if your change has no effect.

## The File

| Key | Meaning |
|---|---|
| `system_code` | The unique code, lowercase letters, digits and `_`. Player progress is stored under it. |
| `display_name` | The name players see. |
| `level.max` | The highest level, at least 1. |
| `level.exp_up` | The EXP that each level costs, at least 0. With 0 nobody levels up. |
| `stats`, `stats_random` | Values that MCIdentity only keeps for other plugins. A player does not get them. |
| `skins` | List of Base64 head textures. The menu shows the first. |
| any other key | An action that gives EXP while the profession is worn. |

An EXP reward is a number (`20`), a random range with `~` (`10~15`), or a map by target such as `zombie: 20`. A target that is not in the map gives nothing. Actions that are counted in an amount, such as damage, take quoted ranges as keys: `"1-5": 10`. Write `10~15`, never `10-15`, for a random reward. Indent with spaces, never tabs.

The examples use action keys such as `break_ore`, `kill_mob`, `harvest_crop`, `fish_caught`, `craft_item` and `deal_damage`. Keep a key as the example spells it: a misspelled key is read as an unknown action and gives nothing.

## Verification

1. The console shows `Loaded profession config for: Miner (miner)` and no `Skipped` line for your file.
2. With the permission `mcoriax.mcidentity.profession.miner`, run `/identity wear miner`, do the rewarded action and check the EXP with `/identity check`.
