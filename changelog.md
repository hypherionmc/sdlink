- REQUIRES [CraterLib](https://www.curseforge.com/minecraft/mc-mods/craterlib) - [Modrinth](https://modrinth.com/mod/craterlib)
- [Online Config Editor](https://editor.firstdark.dev)
- [Documentation](https://sdlink.fdd-docs.com)
- This single jar works on 1.18.2-26.3

*Requires CraterLib 3.1.4 or newer*

### If you find a bug please report it. If nobody reports issues, they can't be fixed

**Changes**:

- Added `largeServer` config toggle, that enables additional features for bots that require verification. This encrypts the databases
- Added `dontLogMessages` config toggle to stop discord messages from showing up in the console and logs. Optional for bots that require verification
- Disable GUILD_MEMBERS intent for servers that don't use Access Control or Mentions from chat

**Bug Fixes**:

- Disconnect access control users from server after they get banned, kicked or unverified