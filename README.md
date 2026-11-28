# Delightful

<a href="https://www.curseforge.com/minecraft/mc-mods/delightful">
  <img src="https://cf.way2muchnoise.eu/637529.svg" alt="CurseForge Downloads">
</a>
<br>
<img src="https://i.imgur.com/sC7sSiQ.png" width="50%">

### **[Farmer's Delight](https://github.com/vectorwing/FarmersDelight)** addon with immersive new content.

Unofficial NeoForge 1.21.1 port of [brnbrd's Delightful](https://github.com/brnbrd/Delightful/tree/1.20.1).

Requires Java 21, NeoForge 21.1.257, and Farmer's Delight 1.3.4.

Build with `./gradlew build`. The jar is written to `build/libs`.
To also copy each built jar to a folder of your choice, set `delightful_latest_build_dir` in your user-level `~/.gradle/gradle.properties`. Older Delightful jars in that folder are removed; other files are kept.
Run `./gradlew runData` before rebuilding after changes to the data generators.

Development:

- `./gradlew runGameTestServer` runs the server tests.
- Recipe tests compare against the installed Farmer's Delight dependency, check every enabled production recipe, retain native tag members, and cook and serve every enabled addon cooking-pot recipe. Add `-PrecipeTagTest` to run only the recipe tests.
- `./gradlew runGameTestServer -PrecipeTagTest -PfdSubstitutionTest` also loads test-only bun, tortilla, ice-cube, cheese and chocolate tags to check optional alternatives alongside the original recipes. These fixtures are excluded from release JARs.
- `./gradlew runGameTestServer -PrecipeTagTest -PhearthHarvestTest` additionally checks real Hearth and Harvest basins: red/green grapes produce juice and genuine seeds still produce oil. Supply `hearthandharvest-1.21.1-1.4.1.jar` in `validation/mods` first; it is a test dependency and is not bundled.
- Add `-PcompatTest` to load the mods in `gradle/compatibility.gradle`, or `-PbotaniaTest` for Botania alone.
- `./gradlew runClient -PclientSmoke` checks startup and cabinet block entities, then exits at the title screen. Either compatibility profile can be added to this command.
- `./gradlew runGameTestServer -PconditionTest` tests optional condition handling without Quark in `run/conditions-absent`.
- Add `-PquarkTest` to use the exact local JARs listed in `build.gradle` from `validation/mods`, in `run/conditions-quark`. Supply Quark 4.1-486, Zeta 1.1-40, Supplementaries 3.9.9 and Moonlight 3.7.0 there before using this profile. These JARs are test dependencies and are not bundled in Delightful.
- `./gradlew runClient -PconditionClient -PquarkTest` creates a new uniquely named single-player world in `run/conditions-client`, checks integrated-server recipe loading, saves, and exits. This test never opens an existing world.
- `pwsh -File validation/audit-conditions.ps1` (PowerShell 7) audits production condition types and optional guards and compares Quark flags against the local Quark JAR.

See `CHANGELOG.md` and `validation/VALIDATION-3.8.5.md` for this patch's changes and validation scope.

Botania compatibility uses the NeoForge 1.21.1 snapshot
`457-20260922.100929-7` from [Botania's Maven repository](https://maven.blamejared.com/vazkii/botania/botania-neoforge-1.21.1/457-SNAPSHOT/).
The test profiles load it with Patchouli and Curios.

MythicBotany, Spirit, Let Fish Love, and Aether Redux integrations are not
ported. Their 1.20.1 sources are kept in `src/unsupported/java` and excluded from
the build. Content IDs are retained, but dependency-specific behavior is unavailable.
The compatibility profile covers only the mods listed in `gradle/compatibility.gradle`.

The Aether client test profile currently fails in a bundled Accessories mixin
against the development classes. That client combination remains unverified.
