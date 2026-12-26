# MCIdentityProfessionExamples

21 ready-made professions for [MCIdentity](https://github.com/MCOriax/mcidentity), such as
`miner`, `farmer` and `archer`. One universal jar runs on **SpigotMC**, **PaperMC** and
**Folia**.

MCIdentity holds the profession system. This add-on only brings profession files, so you can
use them as they are, edit them, or copy one as the start of your own.

## Quick start

1. Put MCLibs 0.9.0 or newer, MCIdentity 7.0.0 or newer and `MCIdentityProfessionExamples-<version>.jar`
   into `plugins/`.
2. Restart the server. `/identity` lists the professions.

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

These need MCAgents and MCAgentsChat. This add-on has no AI tools, so the AI only answers. To change your
profession or read your stats, use `/identity ask`. Everyone has both permissions.

## Documentation

- [Professions](wiki/information/professions.md): the 21 professions and what gives them EXP
- [Change the professions](wiki/guides/change-professions.md): edit, remove or replace one
- [Build from source](wiki/guides/building.md)
- [Release notes](wiki/logs)

## Skills

Step by step guides that a person or an agent can follow on their own are in [`skills/`](skills):
copy an example, change an example, and ship your own profession files in an add-on.

## Working with agents

Agents start at [`AGENTS.md`](AGENTS.md).
