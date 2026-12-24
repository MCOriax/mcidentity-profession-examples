# MCIdentityProfessionExamples

21 ready-made professions for [MCIdentity](https://github.com/MCOriax/mcidentity), such as
`miner`, `farmer` and `archer`. One universal jar runs on **SpigotMC**, **PaperMC** and
**Folia**.

MCIdentity holds the profession system. This add-on only brings profession files, so you can
use them as they are, edit them, or copy one as the start of your own.

## Quick start

1. Put MCLibs 0.5.0 or newer, MCIdentity 7.0.0 or newer and `MCIdentityProfessionExamples-<version>.jar`
   into `plugins/`, and start the server once.
2. Set `enable: true` in `plugins/MCIdentityProfessionExamples/config.yml`, and in
   MCIdentity's own `config.yml`.
3. Restart. `/identity` lists the professions.

## Version check

`/mcidentityprofessionexamples version check`, or `/professionexamples version check`, compares the running version with the newest `v{version}` tag of
[MCOriax/mcidentity-profession-examples](https://github.com/MCOriax/mcidentity-profession-examples) and tells you the result. The plugin does the same
once after every server start, and writes the result to the server log. A `/reload` does not
repeat it. The command needs `mcoriax.mcidentityprofessionexamples.command.version`, which operators have by default.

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
