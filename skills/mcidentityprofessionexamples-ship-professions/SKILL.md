---
name: mcidentityprofessionexamples-ship-professions
description: Lets another plugin ship its own professions in its jar and add them to MCIdentity. Use it when you build an add-on like MCIdentityProfessionExamples with your own professions.
metadata:
  tags: agents/skill plugin/mcidentityprofessionexamples
  updated: "2026-12-26"
---

# Ship Professions in an Add-on

Builds a small plugin whose settings hold professions, and registers them with MCIdentity. MCIdentityProfessionExamples is not needed for it, and has no API of its own.

## When to Use

- You distribute professions as one jar that server owners drop into `plugins/`.

## Prerequisites

- On the server: MCIdentity 8.0.0 or newer and its required plugin MCLibs, 0.10.0 or newer.
- Java 25.
- `GITHUB_ACTOR` and a `GITHUB_TOKEN` with `read:packages` in the environment, for GitHub Packages.

## Steps

1. Create `build.gradle`:

   ```groovy
   plugins {
       id 'java'
   }

   java.toolchain.languageVersion = JavaLanguageVersion.of(25)

   repositories {
       mavenCentral()
       maven { url = 'https://hub.spigotmc.org/nexus/content/repositories/snapshots/' }
       for (repository in ['MCOriax/mcidentity', 'MCEngine/mclibs']) {
           maven {
               url = "https://maven.pkg.github.com/${repository}"
               credentials {
                   username = System.getenv('GITHUB_ACTOR')
                   password = System.getenv('GITHUB_TOKEN')
               }
           }
       }
   }

   dependencies {
       compileOnly 'org.spigotmc:spigot-api:26.4-R0.1-SNAPSHOT'
       compileOnly 'io.github.mcoriax:mcidentity-api:8.0.0'
       compileOnly 'io.github.mcoriax:mcidentity-common:8.0.0'
       compileOnly 'io.github.mcengine:mclibs-bukkit:0.10.0'
   }
   ```

   Never shade MCIdentity into your jar.

2. Create `src/main/resources/plugin.yml`:

   ```yaml
   name: MyProfessions
   version: 1.0.0
   main: com.example.myprofessions.MyProfessionsPlugin
   api-version: '1.20'
   folia-supported: true
   depend: [MCLibs, MCIdentity]
   ```

3. Create `src/main/resources/settings.yml`. The key of each block is the code of a profession:

   ```yaml
   professions:
     gem_miner:
       display_name: "Gem Miner"
       level:
         max: 50
         exp_up: 500
       break_ore:
         diamond_ore: 20~30
         emerald_ore: 25
   ```

4. Create `src/main/java/com/example/myprofessions/MyProfessionsPlugin.java`:

   ```java
   package com.example.myprofessions;

   import io.github.mcengine.mclibs.bukkit.settings.PluginSettings;
   import io.github.mcoriax.mcidentity.common.MCIdentityProvider;
   import org.bukkit.configuration.ConfigurationSection;
   import org.bukkit.plugin.java.JavaPlugin;

   public final class MyProfessionsPlugin extends JavaPlugin {

       @Override
       public void onEnable() {
           PluginSettings.load(this);
           MCIdentityProvider provider = getServer().getServicesManager().load(MCIdentityProvider.class);
           if (provider == null) {
               getLogger().warning("MCIdentity is disabled. Disabling...");
               getServer().getPluginManager().disablePlugin(this);
               return;
           }

           ConfigurationSection professions = getConfig().getConfigurationSection("professions");
           if (professions != null) {
               provider.registerProfessions(professions.getValues(false));
           }
       }
   }
   ```

   `PluginSettings` of MCLibs fills `getConfig()` from your `settings.yml` and from the changes in the database. The server owner changes a profession with `/mclibs settings set MyProfessions professions.gem_miner.level.max 60`.

5. Build with `gradle build` and put `build/libs/*.jar` into `plugins/`.

## The Call

`void MCIdentityProvider#registerProfessions(Map<String, ?> professions)` reads each entry as a profession, with the key as its code. Call it on the server thread in `onEnable`. A profession that is broken, or whose code already exists, is skipped with a line in the console. The settings of MCIdentity are read first and win. The code `player` belongs to MCIdentity. Never change a code after release.

## Verification

1. The console shows `Loaded profession config for: Gem Miner (gem_miner)`.
2. With the permission `mcoriax.mcidentity.profession.gem_miner`, `/identity wear gem_miner` works.
