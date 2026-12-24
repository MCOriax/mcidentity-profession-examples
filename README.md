# MCIdentityProfessionExamples

21 ready-made professions for [MCIdentity](https://github.com/MCOriax/mcidentity), such as
`miner`, `farmer` and `archer`. One universal jar runs on **SpigotMC**, **PaperMC** and
**Folia**.

MCIdentity holds the profession system. This add-on only brings profession files, so you can
use them as they are, edit them, or copy one as the start of your own.

## Quick start

1. Put MCLibs, MCIdentity 7.0.0 or newer and `MCIdentityProfessionExamples-<version>.jar`
   into `plugins/`, and start the server once.
2. Set `enable: true` in `plugins/MCIdentityProfessionExamples/config.yml`, and in
   MCIdentity's own `config.yml`.
3. Restart. `/identity` lists the professions.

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
