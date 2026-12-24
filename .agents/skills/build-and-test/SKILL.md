---
name: build-and-test
description: Build the add-on and run its tests. Use before every commit that changes code or a profession file.
metadata:
  tags: agents/skill
  updated: "2026-12-24"
---

# Build and Test

1. Export `GITHUB_ACTOR` and a `GITHUB_TOKEN` with `read:packages`: the build reads MCIdentity from GitHub Packages. Its version is `mcidentity-core-version` in `gradle.properties`.
2. Run `./gradlew build`. Gradle downloads its own JDK 25.
3. Check that `platforms/engine/build/libs/MCIdentityProfessionExamples-{version}.jar` holds `plugin.yml`, `config.yml`, every file of `professions/` and the plugin class.
