---
name: mcidentityprofessionexamples-ship-professions
description: Lets another plugin ship its own profession files in its jar and add them to MCIdentity. Use it when you build an add-on like MCIdentityProfessionExamples with your own professions.
metadata:
  tags: agents/skill plugin/mcidentityprofessionexamples
  updated: "2026-12-24"
---

# Ship Profession Files in an Add-on

Builds a small plugin whose jar holds `.yml` profession files and registers them with MCIdentity. MCIdentityProfessionExamples is not needed for it, and has no API of its own.

## When to Use

- You distribute professions as one jar that server owners drop into `plugins/`.

## Prerequisites

- On the server: MCIdentity 7.0.0 or newer and its required plugin MCLibs, with `enable: true` in `plugins/MCIdentity/config.yml`.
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
       maven {
           url = 'https://maven.pkg.github.com/MCOriax/mcidentity'
           credentials {
               username = System.getenv('GITHUB_ACTOR')
               password = System.getenv('GITHUB_TOKEN')
           }
       }
   }

   dependencies {
       compileOnly 'org.spigotmc:spigot-api:26.4-R0.1-SNAPSHOT'
       compileOnly 'io.github.mcoriax:mcidentity-api:7.2.0'
       compileOnly 'io.github.mcoriax:mcidentity-common:7.2.0'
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
   depend: [MCIdentity]
   ```

3. Create one file per profession, such as `src/main/resources/professions/gem_miner.yml`:

   ```yaml
   system_code: gem_miner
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

   import io.github.mcoriax.mcidentity.common.MCIdentityProvider;
   import org.bukkit.plugin.java.JavaPlugin;

   import java.io.File;
   import java.util.List;

   public final class MyProfessionsPlugin extends JavaPlugin {

       /** The files in src/main/resources/professions. */
       private static final List<String> FILES = List.of("gem_miner.yml");

       @Override
       public void onEnable() {
           MCIdentityProvider provider = getServer().getServicesManager().load(MCIdentityProvider.class);
           if (provider == null) {
               getLogger().warning("MCIdentity is disabled or older than 7.0.0. Disabling...");
               getServer().getPluginManager().disablePlugin(this);
               return;
           }

           File folder = new File(getDataFolder(), "professions");
           if (!folder.exists()) {
               FILES.forEach(file -> saveResource("professions/" + file, false));
           }
           provider.registerProfessions(folder);
       }
   }
   ```

   The files are written only when the folder does not exist, so the server owner can edit and delete them.

5. Build with `gradle build` and put `build/libs/*.jar` into `plugins/`.

## The Call

`void MCIdentityProvider#registerProfessions(File folder)` reads every `.yml` file directly in the folder, at once, so call it on the server thread in `onEnable`. A missing folder holds no professions. A file that is broken, or whose code already exists, is skipped with a line in the console. Files of the server owner in `plugins/MCIdentity/professions/` are read first and win. The code `player` belongs to MCIdentity. Never change a code after release.

## Verification

1. The console shows `Loaded profession config for: Gem Miner (gem_miner)`.
2. With the permission `mcoriax.mcidentity.profession.gem_miner`, `/identity wear gem_miner` works.
