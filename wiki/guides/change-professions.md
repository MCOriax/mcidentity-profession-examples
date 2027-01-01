# Change the Professions

[← Back to README](../../README.md)

The professions are settings of this add-on. MCLibs keeps your changes in its database, and an update never overwrites
them. Use the commands in the game or in the console, and restart the server after a change.

| You want to | Do this |
|---|---|
| See a profession | `/mclibs settings get MCIdentityProfessionExamples professions.miner` |
| Change a part of it | `/mclibs settings set MCIdentityProfessionExamples professions.miner.level.max 60` |
| Remove it | `/mclibs settings remove MCIdentityProfessionExamples professions.miner` |
| Get the example back | `/mclibs settings reset MCIdentityProfessionExamples professions.miner` |
| Add your own profession | Save it as `professions.{code}` of **MCIdentityProfessions**, see [Custom Profession EXP Gain](https://github.com/MCOriax/mcidentity-professions/blob/master/wiki/guides/custom-exp.md). |
| Replace an example | Save one with the same code in MCIdentityProfessions. That one wins. |

You can also tell the AI, with `/mcidentityprofessionexamples chat`. It needs MCAgents and MCAgentsChat.

Do not change the code of a profession that players already wear. Their level and EXP are stored under it.
