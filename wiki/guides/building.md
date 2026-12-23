# Build From Source

[← Back to README](../../README.md)

```bash
./gradlew build
```

The jar is `platforms/engine/build/libs/MCIdentityProfessionExamples-<version>.jar`. Gradle
downloads its own JDK 25.

The build uses the published MCIdentity library from GitHub Packages, so set `GITHUB_ACTOR`
and `GITHUB_TOKEN` in the environment, with a token that has `read:packages`.
