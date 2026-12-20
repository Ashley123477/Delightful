# Delightful

<a href="https://www.curseforge.com/minecraft/mc-mods/delightful">
  <img src="https://cf.way2muchnoise.eu/637529.svg" alt="CurseForge Downloads">
</a>
<br>
<img src="https://i.imgur.com/sC7sSiQ.png" width="50%">

### **[Farmer's Delight](https://github.com/vectorwing/FarmersDelight)** addon with immersive new content.

Unofficial NeoForge 26.1.2 port of [brnbrd's Delightful](https://github.com/brnbrd/Delightful/tree/1.20.1).

Requires Java 25, NeoForge 26.1.2.130 or newer, and Farmer's Delight 26.1.2-1.3.4.

Build with `./gradlew build`, the jar ends up in `build/libs`.

Farmer's Delight comes from CurseForge when `farmers_delight_file_id` is set in `gradle.properties`. While it is empty, the build uses the local jar set by `farmers_delight_jar`.

Code integrations for mods that have no 26.1.2 release yet are switched off and their
sources are excluded from the build in `build.gradle` (the `sourceSets` block). Recipes
and tags for those mods are kept behind mod-loaded conditions. See `CHANGELOG.md` for
the current list.

MythicBotany, Spirit, Let Fish Love, and Aether Redux integrations are not
ported. Their 1.20.1 sources are kept in `src/unsupported/java` and excluded from
the build. Content IDs are retained, but dependency-specific behavior is unavailable.
