# Changelog: 0.4.0

**Released:** 2026-12-24

MCIdentityProfessionExamples can tell you when a newer version exists.

## Added

- `/mcidentityprofessionexamples version check` tells you whether a newer version of
  MCIdentityProfessionExamples exists. It needs
  `mcoriax.mcidentityprofessionexamples.command.version`, which operators have by default.
- MCIdentityProfessionExamples makes the same check once after every server start and writes the
  result to the server log.

## Changed

- Needs MCLibs 0.5.0 or newer.

## Upgrading

Update MCLibs to 0.5.0 or newer together with MCIdentityProfessionExamples, then restart. Data and
existing commands and permissions did not change. `config.yml` did not change.
