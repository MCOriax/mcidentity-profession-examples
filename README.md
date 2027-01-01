# MCIdentityProfessionExamples

21 ready-made professions for [MCIdentityProfessions](https://github.com/MCOriax/mcidentity-professions), such as
`miner`, `farmer` and `archer`. One universal jar runs on **SpigotMC**, **PaperMC** and
**Folia**.

MCIdentityProfessions holds the profession system. This add-on only brings professions, so you can
use them as they are, change them, or copy one as the start of your own.

## Quick start

1. Put MCLibs 0.14.0 or newer, MCIdentity 9.0.0 or newer, MCIdentityProfessions 0.1.0 or newer and `MCIdentityProfessionExamples-<version>.jar`
   into `plugins/`.
2. Restart the server. `/profession` lists the professions.

## Version check

`/mcidentityprofessionexamples version check`, or `/mcidentityprofessionexamples version check`, compares the running version with the newest `v{version}` tag of
[MCOriax/mcidentity-profession-examples](https://github.com/MCOriax/mcidentity-profession-examples) and tells you the result. The plugin does the same
once after every server start, and writes the result to the server log. A `/reload` does not
repeat it. The command needs `mcoriax.mcidentityprofessionexamples.command.version`, which operators have by default.

## Ask the AI

| Command | Permission | What it does |
| --- | --- | --- |
| `/mcidentityprofessionexamples ask <text>` | `mcoriax.mcidentityprofessionexamples.command.ask` | Asks the AI one question or gives it one task. |
| `/mcidentityprofessionexamples chat [text]` | `mcoriax.mcidentityprofessionexamples.command.chat` | Starts a conversation. Write in the chat, and type `exit` to end it. |

These need MCAgents and MCAgentsChat. The AI can change the professions of this add-on for you, if you
have `mcoriax.mcidentityprofessionexamples.command.settings`, as operators do. To change your
own profession or read your stats, use `/profession ask`. Everyone has the two permissions above.

## Event and audit log

MCIdentityProfessionExamples writes what happens to the log of MCLibs. `/mcidentityprofessionexamples log events` shows it, and `/mcidentityprofessionexamples log audit` shows who changed what.
Both need `mcoriax.mcidentityprofessionexamples.command.log`, which operators have. Whoever has it can also ask the AI, with `/mcidentityprofessionexamples ask`.

| Entry | Log | What it says |
| --- | --- | --- |
| `professions.registered` | event | How many professions the add-on handed to MCIdentityProfessions at the start. |

Every use of a command, every menu a player opens, every use of an AI tool, each changed setting, failed and slow
database calls, warnings, the start and the stop are written too. The log never holds chat, passwords, tokens, keys,
addresses, coordinates or items. [The log of every plugin](https://github.com/MCEngine/mclibs/blob/master/wiki/guides/logs.md)
explains the filters and how long entries are kept.

## Documentation

- [Professions](wiki/information/professions.md): the 21 professions and what gives them EXP
- [Change the professions](wiki/guides/change-professions.md): edit, remove or replace one
- [Build from source](wiki/guides/building.md)
- [Release notes](wiki/logs)

## Skills

Step by step guides that a person or an agent can follow on their own are in [`skills/`](skills):
copy an example, change an example, and ship your own professions in an add-on.

## License

The [MCOriax Open Core License](LICENSE): the MIT License with one added condition. If you build on this add-on, fork it,
distribute it or sell it, say where the original comes from and link to
<https://github.com/MCOriax/mcidentity-profession-examples>.

## Working with agents

Agents start at [`AGENTS.md`](AGENTS.md).
