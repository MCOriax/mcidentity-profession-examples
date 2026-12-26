# Changelog: 0.7.0

**Released:** 2026-12-26

The 21 professions are settings in the database now, not files.

## Changed

- Change a profession with a command, such as `/mclibs settings set MCIdentityProfessionExamples professions.miner.level.max 60`, or tell the AI with `/mcidentityprofessionexamples chat`. Read [Change the Professions](../../../../guides/change-professions.md).
- Remove a profession with `/mclibs settings remove`, and get it back with `/mclibs settings reset`.
- The jar contains the license, the MCOriax Open Core License.

## Removed

- The folder `plugins/MCIdentityProfessionExamples/professions/` is not read any more.

## Upgrading

Update MCLibs to 0.10.0 and MCIdentity to 8.0.0 first. If you changed the old files, make the same changes with the command. Players keep their level and EXP.

The node `mcoriax.mcidentityprofessionexamples.command.settings` belongs to operators.
