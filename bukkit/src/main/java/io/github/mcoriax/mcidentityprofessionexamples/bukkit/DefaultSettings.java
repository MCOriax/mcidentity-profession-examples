package io.github.mcoriax.mcidentityprofessionexamples.bukkit;

/** Every setting of this plugin with its default. The database of MCLibs holds what differs. */
public final class DefaultSettings {

    /** YAML with a comment above each setting, which the AI reads. */
    public static final String YAML = """
        # The professions this add-on gives MCIdentity. The key of a block is the code of the profession: the level and EXP of
        # the players are stored under it, so do not change it.
        #
        # Change one part with a command, such as
        #   /mclibs settings set MCIdentityProfessionExamples professions.miner.level.exp_up 200
        # and remove a profession with
        #   /mclibs settings remove MCIdentityProfessionExamples professions.miner
        # A profession with the same code in the settings of MCIdentity wins. A change counts after a restart.
        professions:
          acrobat:
            display_name: "Acrobat"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 140
              health: 80
              food: 120
              strength: 20
              defense: 10
              wisdom: 10
              luck: 25
              agility: 70
              resilience: 15

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Acrobatics & Movement ---
            survive_fall:
              "1-5": 5
              "6-15": 20
              "16-100": 40~70

            glide_elytra: 10~15
            dodge_action: 20

          archaeologist:
            display_name: "Archaeologist"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 160
              health: 90
              food: 140
              strength: 20
              defense: 15
              wisdom: 40
              luck: 55
              agility: 25
              resilience: 20

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Discovery ---
            discover_structure: 80~150
            open_loot_chest: 50~80
            explore_biome: 30

            # --- Excavation ---
            brush_archaeology:
              suspicious_sand: 40~60
              suspicious_gravel: 50~70
            sniff_sniffer_egg:
              torchflower_seeds: 80
              pitcher_pod: 90

          archer:
            display_name: "Archer"

            level:
              max: 100
              exp_up: 150

            stats_random: "0"
            stats:
              energy: 120
              health: 70
              food: 100
              strength: 30
              defense: 15
              wisdom: 10
              luck: 15
              agility: 60
              resilience: 10

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Ranged Combat Only ---
            deal_ranged_damage:
              "1-10": 3~6
              "11-50": 12~22
              "51-100": 35~55

          builder:
            display_name: "Builder"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 200
              health: 110
              food: 180
              strength: 30
              defense: 20
              wisdom: 10
              luck: 10
              agility: 10
              resilience: 40

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Building & Survival ---
            place_block: 1~2
            shear_entity:
              sheep: 4
              mooshroom: 8
            consume_food: 2~4

            # --- Supporting Craft ---
            craft_item: 3

            # --- Decoration & Art ---
            dye_item: 2~4
            carve_pumpkin: 5~8
            play_music_disc: 10~15

            # --- Atmosphere & Decoration ---
            ignite_campfire:
              campfire: 5
              soul_campfire: 8
            plant_flower: 2~4

          chef:
            display_name: "Chef"

            level:
              max: 100
              exp_up: 110

            stats_random: "0"
            stats:
              energy: 160
              health: 100
              food: 220
              strength: 15
              defense: 15
              wisdom: 40
              luck: 25
              agility: 15
              resilience: 20

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Cooking ---
            smelt_furnace: 3
            consume_food: 2~4

            # --- Dairy ---
            milk_entity: 3~5

          crafter:
            display_name: "Crafter"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 150
              health: 80
              food: 100
              strength: 10
              defense: 10
              wisdom: 50
              luck: 20
              agility: 10
              resilience: 10

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Crafting & Processing ---
            craft_item: 2
            smelt_furnace: 3
            brew_potion: 12

            # --- Stonecutting & Smithing ---
            sculpt_chiseled_block: 4~6
            use_smithing_template: 10~15

          enchanter:
            display_name: "Enchanter"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 180
              health: 80
              food: 100
              strength: 10
              defense: 10
              wisdom: 60
              luck: 40
              agility: 10
              resilience: 10

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Magic & Economy ---
            enchant_item: 20~35
            repair_item: 8~15

            # --- Supporting Craft ---
            brew_potion: 12

            # --- Alchemy ---
            consume_potion: 5~10

            # --- Gear Mastery ---
            repair_trident: 12~20
            clean_armor_trim: 8~12

          engineer:
            display_name: "Engineer"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 180
              health: 90
              food: 130
              strength: 20
              defense: 20
              wisdom: 60
              luck: 20
              agility: 15
              resilience: 25

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Engineering & Mechanics ---
            place_redstone: 1~3
            activate_conduit: 30~50

            # --- Construction ---
            create_golem:
              iron_golem: 40~60
              snow_golem: 15~25

          explorer:
            display_name: "Explorer"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 160
              health: 90
              food: 140
              strength: 20
              defense: 15
              wisdom: 20
              luck: 50
              agility: 60
              resilience: 20

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Advanced Exploration & Movement ---
            open_loot_chest: 50~80

            # --- Supporting Exploration ---
            explore_biome: 30

            # --- Travel & Survival ---
            ride_vehicle: 3~5
            ignite_fire: 2~4
            enter_portal:
              nether: 15~25
              the_end: 40~60

            # --- Rest ---
            sleep_in_bed: 5~10

            # --- Cartography & Strongholds ---
            complete_map_fill: 25~40
            use_ender_eye_portal: 30~50

          farmer:
            display_name: "Farmer"

            level:
              max: 100
              exp_up: 110

            stats_random: "0"
            stats:
              energy: 150
              health: 100
              food: 200
              strength: 20
              defense: 10
              wisdom: 10
              luck: 30
              agility: 20
              resilience: 20

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Agriculture ---
            harvest_crop: 1~3
            plant_crop: 1~2

            # --- Ranching ---
            milk_entity: 3~5

            # --- Poultry ---
            hatch_egg: 5~10

            # --- Wool & Ranching ---
            shear_sheep_color:
              pink: 25
              brown: 15
              light_blue: 18
            shear_mushroom_cow: 20~30

          fighter:
            display_name: "Fighter"

            level:
              max: 100
              exp_up: 150

            stats_random: "0"
            stats:
              energy: 100
              health: 80
              food: 150
              strength: 50
              defense: 25
              wisdom: 0
              luck: 0
              agility: 0
              resilience: 0

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Combat (Melee Only) ---
            deal_damage:
              "1-10": 2~5
              "11-50": 10~20
              "51-100": 30~50

            kill_mob:
              zombie: 20~30
              skeleton: 25~35
              creeper: 40~60
              spider: 20~30
              enderman: 100~150

            critical_hit: 15~25

            # --- Offensive Utility ---
            apply_debuff: 10~18

            # --- Boss Challenge ---
            summon_boss:
              wither: 200~400

          fisher:
            display_name: "Fisher"

            level:
              max: 100
              exp_up: 100

            stats_random: "0"
            stats:
              energy: 100
              health: 90
              food: 120
              strength: 20
              defense: 10
              wisdom: 30
              luck: 60
              agility: 10
              resilience: 20

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Fishing ---
            fish_caught: 4~8

            # --- Aquatic Capture ---
            catch_entity_bucket:
              cod: 5
              salmon: 5
              pufferfish: 8
              tropical_fish: 12
              axolotl: 25
              tadpole: 8

            # --- Aquatic Release ---
            spawn_axolotl_bucket: 15~25

          gatherer:
            display_name: "Gatherer"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 200
              health: 100
              food: 150
              strength: 40
              defense: 20
              wisdom: 0
              luck: 10
              agility: 20
              resilience: 30

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Foraging ---
            strip_log: 2~3
            collect_honey: 5~10

            # --- Foraging Bounty ---
            harvest_sweet_berries: 3~5

          guard:
            display_name: "Guard"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 130
              health: 200
              food: 150
              strength: 40
              defense: 50
              wisdom: 10
              luck: 10
              agility: 15
              resilience: 45

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Raid Defense ---
            trigger_raid: 20~40
            win_raid: 150~300

            # --- Protection ---
            use_totem: 50~100
            extinguish_fire: 3~6

          lumberjack:
            display_name: "Lumberjack"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 190
              health: 110
              food: 160
              strength: 50
              defense: 20
              wisdom: 5
              luck: 10
              agility: 20
              resilience: 30

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Woodcutting ---
            chop_tree: 2~4
            strip_log: 2~3

          mariner:
            display_name: "Mariner"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 170
              health: 100
              food: 150
              strength: 25
              defense: 15
              wisdom: 25
              luck: 30
              agility: 50
              resilience: 25

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Aquatic Travel ---
            swim_distance: 2~4
            ride_vehicle: 3~5

            # --- Aquatic Capture ---
            catch_entity_bucket:
              cod: 5
              salmon: 5
              pufferfish: 8
              tropical_fish: 12
              axolotl: 25

          merchant:
            display_name: "Merchant"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 150
              health: 80
              food: 120
              strength: 10
              defense: 10
              wisdom: 45
              luck: 60
              agility: 15
              resilience: 10

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Economy ---
            villager_trade:
              enchanted_book: 30
              experience_bottle: 12
              emerald: 4

            # --- Recruitment ---
            cure_zombie_villager: 100~150

            # --- Wandering Trade ---
            trade_special_wandering:
              emerald: 8
              experience_bottle: 20
              enchanted_book: 40

          miner:
            display_name: "Miner"

            level:
              max: 100
              exp_up: 130

            stats_random: "0"
            stats:
              energy: 200
              health: 110
              food: 150
              strength: 45
              defense: 25
              wisdom: 5
              luck: 15
              agility: 15
              resilience: 35

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Resource Gathering ---
            break_ore:
              coal_ore: 2
              iron_ore: 4
              gold_ore: 6
              diamond_ore: 20
              emerald_ore: 25
              ancient_debris: 50

            # --- Cave Hazards ---
            survive_explosion:
              "1-5": 10
              "6-15": 30
              "16-100": 60~100

          supporter:
            display_name: "Supporter"

            level:
              max: 100
              exp_up: 120

            stats_random: "0"
            stats:
              energy: 180
              health: 100
              food: 160
              strength: 10
              defense: 20
              wisdom: 50
              luck: 20
              agility: 20
              resilience: 30

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Team & Support ---
            apply_buff: 15~25
            heal_target: 20

            # --- Community Aid ---
            ring_bell: 3~5
            cure_zombie_villager: 100~150

          tamer:
            display_name: "Tamer"

            level:
              max: 100
              exp_up: 100

            stats_random: "0"
            stats:
              energy: 120
              health: 100
              food: 120
              strength: 10
              defense: 20
              wisdom: 40
              luck: 20
              agility: 30
              resilience: 10

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTEwY2E3MTcwOTE2ZmFkZDMzMWYwMDYyN2JhMmU0MzNmN2JkZmZlN2IzMzNmZGE2ZjEyMTc3N2U3ZDAyOTRjYiJ9fX0="

            # --- Animal Handling ---
            tame_animal: 25~40
            breed_animal: 8~12
            leash_entity: 5~8

            # --- Pet Care ---
            feed_pet: 2~4

          tanker:
            display_name: "Tanker"

            level:
              max: 100
              exp_up: 100

            stats_random: "100~120"
            stats:
              energy: 100
              health: 250
              food: 120
              strength: 0
              defense: 50
              wisdom: 0
              luck: 0
              agility: 0
              resilience: 50

            skins:
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTEzNWExMzUwMjc4MDNiZGMzMmUyNDFjZmNkOTNhZWJjNzNjZTBhZWViZjEzY2ZlODI2ZDk2NGY2ZTcyZTQ3In19fQ=="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjE3OTJlYWQ4MzE0OWQ3MTI5YjBmNmFhZGQ4OWMxMmUwZTc3OWNmZmY0YWFiMTI2YTZhMzhiY2FjZDQ2YTljNiJ9fX0="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODMxMGZlMjRlNDUyZDI3MTI5ZGQzMjFkYTFjZTk2MWNhODkxMDMwMTlmYzQ2N2JlNzZjMGZiZjg1YzEyMTc2OSJ9fX0="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmQ4NmUxMjNhMGEzODAzYmQ0ZDYyOTQ1MGZmMDY2YjUwOTAxOGZmMWZlN2IzZGI2MjA0N2VjYTcyOTc3MTk1MCJ9fX0="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjI0NzgxNGJmNzg4Mzg1YmUwOGU2YzRmMTg1MjRiMTVmZGYxNTNmM2MzMzg5ZDcwZDA2ZDc3ODU4MWRkZDIwOCJ9fX0="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGNjY2E0ZjAyMjdiYTJkMjcyMDcwMTM4MmQ2MzZmOGZkZDkzOTEzMWQ1YjU2YTVlNzNhNmZkYmIyNGZkOThhYSJ9fX0="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMjQyMmMwMmZlMThkMjllZDJlMzU1NGZlYmFiN2VmNGUzZjE3Yzg1YTZjYzM3OWFlYzVkODlhZWMyMzNiNzhjYiJ9fX0="
              - "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTljNTg4YThiNjJhZmZkNzQ2NDNlMGQ2NjQxYmRhM2EwNzg0YTMwNGM1NzljMDY3ZmE0OTVlMmM0M2VjOTQ2MiJ9fX0="

            # --- Defense & Mitigation ---
            receive_damage:
              "1-10": 5~10
              "11-50": 20~40
              "51-100": 60~100

            shield_block: 10~18
            dodge_action: 20
        """;

    private DefaultSettings() {
    }
}
