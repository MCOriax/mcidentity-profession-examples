---
name: mcidentityprofessionexamples-copy-profession
description: Lets a server owner start a new MCIdentity profession from one of the 21 example professions of MCIdentityProfessionExamples. Use it when a server needs its own profession that resembles an example, with or without the add-on installed.
metadata:
  tags: agents/skill plugin/mcidentityprofessionexamples
  updated: "2026-12-24"
---

# Copy an Example Profession

Makes one new profession of your server from one example file.

## When to Use

- You want your own profession that starts from an example, such as a `gem_miner` from `miner`.

The examples are: acrobat, archaeologist, archer, builder, chef, crafter, enchanter, engineer, explorer, farmer, fighter, fisher, gatherer, guard, lumberjack, mariner, merchant, miner, supporter, tamer and tanker.

## Prerequisites

- MCIdentity 7.0.0 or newer and its required plugin MCLibs in `plugins/`, with `enable: true` in `plugins/MCIdentity/config.yml`.
- You can restart the server.

## Steps

1. Get the example file `miner.yml` (or another one):
   - With MCIdentityProfessionExamples installed and enabled: take it from `plugins/MCIdentityProfessionExamples/professions/`.
   - Without it: download `MCIdentityProfessionExamples-<version>.jar` from the releases of `MCOriax/mcidentity-profession-examples` on GitHub and run `unzip -j MCIdentityProfessionExamples-<version>.jar professions/miner.yml`.
2. Copy it to `plugins/MCIdentity/professions/gem_miner.yml`. The name ends with `.yml` in lower case.
3. In the copy, set `system_code: gem_miner` and `display_name: "Gem Miner"`. With the old code the copy would replace the example `miner` instead of adding a profession.
4. Change the rewards you want, then restart the server.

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

1. The console shows `Loaded profession config for: Gem Miner (gem_miner)`.
2. Give a player the permission `mcoriax.mcidentity.profession.gem_miner`, run `/identity wear gem_miner`, do one rewarded action and check the EXP with `/identity check`.
