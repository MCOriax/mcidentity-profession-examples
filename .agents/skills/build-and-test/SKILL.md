---
name: build-and-test
description: Build the add-on and run its tests. Use before every commit that changes code or a profession.
metadata:
  tags: agents/skill
  updated: "2026-12-24"
---

# Build and Test

1. Export `GITHUB_ACTOR` and a `GITHUB_TOKEN` with `read:packages`: the build reads MCIdentityProfessions and MCIdentity from GitHub Packages. The version is `mcidentity-professions-version` in `gradle.properties`.
2. Run `./gradlew build`. Gradle downloads its own JDK 25.
3. Check that `build/libs/MCIdentityProfessionExamples-{version}.jar` holds `plugin.yml`, `settings.yml`, the LICENSE and the plugin class.
