# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

Fabric mod (`carpetaquariumaddons`) that extends [Carpet](https://github.com/gnembon/fabric-carpet) for Minecraft 1.20.1. `README.md` (in Spanish) documents the rules for users. Java 17, Yarn mappings, Fabric Loom. Fabric API is not a dependency.

## Commands

- `./gradlew build`: compiles and writes the remapped jar to `build/libs/<archives_base_name>-<minecraft_version>-<mod_version>.jar`
- `./gradlew runServer`: currently fails with `missing fabric.dli.main property` (Loom 0.11 with Gradle 8.8), because the task does not pass the launch properties. `runClient` is untested. Dev runs use `run/` (gitignored).
- `./gradlew genSources`: decompiles Minecraft with Yarn names
- `./gradlew test --tests aquarium.PacketErrorFilterTest.hidesRealMinecraftError`: runs a single test

CI (`.github/workflows/build.yml`) runs `./gradlew build` on every push and pull request. Tests run without Fabric Loader: mixins are not applied, and `Bootstrap.initialize()` fails with `IllegalAccessError`, so tests cannot use the registries (`Blocks`, etc.). There is no linter. The many `[removal]` warnings during a build are expected (see below).

## Architecture

Startup: `fabric.mod.json` → `AquariumMod.onInitialize()` → `AquariumAddons.noop()`. That call does nothing itself; it triggers the static initializer in `AquariumAddons`, which registers the extension with `CarpetServer.manageExtension`. After that, Carpet drives the mod through the `CarpetExtension` callbacks.

Rules are static `@Rule` fields in `AquariumSettings`. `onGameStarted()` registers them with Carpet's own manager, so they appear under `/carpet` and are saved in `carpet.conf`. The mod has no settings manager of its own.

`NetworkThreadUtilsMixin` (configured in `carpetaquariumaddons.mixins.json`) redirects the error log call for failed packets. With `suppressSculkSensorPacketError` on (default `false`), it uses `PacketErrorFilter` to skip only the `sculk_sensor_phase` "Cannot get property" error. The filter checks the whole cause chain because other mods can wrap the error (Carpet TIS Addition does with `yeetUpdateSuppressionCrash` on). It only hides the log entry; the packet still fails. Its target, `method_11072`, is a lambda with no Yarn name, so recheck it when changing Minecraft version.

## Gotchas

- The code uses Carpet's `carpet.settings.*` API (`Rule`), which is deprecated for removal. Check it first when upgrading Carpet or Minecraft.
- Minecraft, Yarn, loader, Carpet and mod versions are set in `gradle.properties`. When changing Minecraft version, also update `depends` in `fabric.mod.json`, which is hardcoded.
- `processResources` fills in `${version}` in `fabric.mod.json` from `mod_version`.
