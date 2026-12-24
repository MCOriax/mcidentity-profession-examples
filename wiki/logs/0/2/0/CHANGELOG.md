# Changelog — 0.2.0

**Released:** 2026-12-24

The add-on now works with MCIdentity 7.0.0, which puts its whole API in `MCIdentityProvider`.

## Added

- Skills in `skills/` for copying an example profession, changing one, and shipping profession
  files in your own add-on.

## Changed

- The professions are registered through `MCIdentityProvider` from Bukkit's services manager.
  The profession files did not change.

## Requirements

- MCIdentity 7.0.0 or newer, which needs MCLibs.
- `enable: true` in `config.yml`.
