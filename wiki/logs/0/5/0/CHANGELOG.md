# Changelog: 0.5.0

**Released:** 2026-12-24

MCIdentityProfessionExamples runs as soon as it is installed. Nothing has to be switched on.

## Changed

- The `enable` key is gone from `config.yml`. The plugin always runs.
- It has no `config.yml` anymore, because `enable` was its only key.

## Upgrading

Replace the jar and restart. An `enable` key in an old `config.yml` is ignored. **A server that had
`enable: false` now runs the plugin.** Remove the jar to keep it off.
