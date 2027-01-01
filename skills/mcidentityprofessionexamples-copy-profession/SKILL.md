---
name: mcidentityprofessionexamples-copy-profession
description: Lets a server owner start a new profession from one of the 21 example professions of MCIdentityProfessionsProfessionExamples. Use it when a server needs its own profession that resembles an example, with or without the add-on installed.
metadata:
  tags: agents/skill plugin/mcidentityprofessionexamples
  updated: "2027-01-01"
---

# Copy an Example Profession

Makes one new profession of your server from one example.

## When to Use

- You want your own profession that starts from an example, such as a `gem_miner` from `miner`.

The examples are: acrobat, archaeologist, archer, builder, chef, crafter, enchanter, engineer, explorer, farmer, fighter, fisher, gatherer, guard, lumberjack, mariner, merchant, miner, supporter, tamer and tanker.

## Prerequisites

- MCIdentityProfessions 0.1.0 or newer and its required plugins MCIdentity and MCLibs in `plugins/`.
- You can restart the server.

## Steps

1. Read the example. With the add-on installed, run `/mclibs settings get MCIdentityProfessionExamples professions.miner`. Without it, look at `bukkit/src/main/resources/settings.yml` of `MCOriax/mcidentity-profession-examples` on GitHub.
2. Choose a new code, such as `gem_miner`. With the old code your profession would replace the example `miner` instead of adding one.
3. Save the copy as the setting `professions.gem_miner` of MCIdentityProfessions, in one line in the console. A block goes into `{ }`, a list into `[ ]`:

   ```text
   mclibs settings set MCIdentityProfessions professions.gem_miner {display_name: Gem Miner, level: {max: 50, exp_up: 500}, break_ore: {diamond_ore: 20~30, emerald_ore: 25}}
   ```

   Or save it part by part, such as `/mclibs settings set MCIdentityProfessions professions.gem_miner.level.max 50`. The command needs the permission `mcengine.mclibs.command.settings`, which operators have.

4. Restart the server.

## The Keys

| Key | Meaning |
|---|---|
| `display_name` | The name players see. |
| `level.max` | The highest level, at least 1. |
| `level.exp_up` | The EXP that each level costs, at least 0. With 0 nobody levels up. |
| `stats`, `stats_random` | Values that MCIdentityProfessions only keeps for other plugins. A player does not get them. |
| `skins` | List of Base64 head textures. The menu shows the first. |
| any other key | An action that gives EXP while the profession is worn. |

An EXP reward is a number (`20`), a random range with `~` (`10~15`), or a map by target such as `zombie: 20`. A target that is not in the map gives nothing. Actions that are counted in an amount, such as damage, take ranges as keys: `1-5: 10`. Write `10~15`, never `10-15`, for a random reward.

The examples use action keys such as `break_ore`, `kill_mob`, `harvest_crop`, `fish_caught`, `craft_item` and `deal_damage`. Keep a key as the example spells it: a misspelled key is read as an unknown action and gives nothing.

## Verification

1. The console shows `Loaded profession config for: Gem Miner (gem_miner)`.
2. Give a player the permission `mcoriax.mcidentity.profession.gem_miner`, run `/profession wear gem_miner`, do one rewarded action and check the EXP with `/profession check`.
