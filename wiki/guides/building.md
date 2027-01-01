# Build From Source

[← Back to README](../../README.md)

```bash
./gradlew build
```

The jar is `build/libs/MCIdentityProfessionExamples-<version>.jar`. Gradle
downloads its own JDK 25.

The build uses the published MCIdentityProfessions and MCIdentity libraries from GitHub Packages, so set `GITHUB_ACTOR`
and `GITHUB_TOKEN` in the environment, with a token that has `read:packages`.
