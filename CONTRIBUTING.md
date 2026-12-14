# Contributing to AnyVersion

Thanks for helping out! This guide covers how the project is laid out, how to build it and what we look for in a pull request.

By taking part you agree to follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Reporting issues

* Use the issue forms. They ask for the versions we need to reproduce the problem.
* Check whether the problem also happens on a client that matches the server version. If it does, it belongs to [PowerNukkitX](https://github.com/PowerNukkitX/PowerNukkitX/issues).
* Report security vulnerabilities privately through [GitHub security advisories](https://github.com/PowerNukkitX-Bundle/AnyVersion/security/advisories/new), never in a public issue.

## Project layout

| Module | Contents |
|---|---|
| anyversion-api | Translation core with no server dependency: ProtocolVersion, block state and item tables, transformers, palettes, registries and the packet handlers that need no server internals |
| anyversion-pnx | PowerNukkitX plugin: PnxPlatform, ProtocolManager (login), RakNetFallback, config and the handlers that use PNX classes. Produces the shaded AnyVersion.jar |

The core only talks to the server through org.powernukkitx.anyversion.platform.Platform.
Blocks are represented by the core's own BlockState class, whose hash matches the network hash the server uses.
Code in anyversion-api must never import PowerNukkitX classes. If the core needs something new from the server, add it to Platform and implement it in PnxPlatform.

## Building

Requirements: JDK 25 (the build compiles to Java 21 bytecode).

```bash
./gradlew build
```

This runs the tests and writes the plugin to anyversion-pnx/build/libs/AnyVersion.jar.

PowerNukkitX is pulled as a nightly snapshot. If the build fails with missing PNX classes, an outdated
PNX snapshot in your local Maven repository (~/.m2) is the usual cause, since mavenLocal is checked first.
Delete org/powernukkitx/server there, or run the build with --refresh-dependencies.

## Adding support for a new Minecraft version

1. Bump the server and bedrock-connection versions in gradle/libs.versions.toml if needed.
2. Add the version to ProtocolVersion with its protocol number and codec, in release order.
3. For blocks that are new or changed in that version, add a BlockStateTable_x_y_z with a BlockStateDefinition per block and register it in BlockStateRegistry. Put transformers for changed states in utils/transformer/blocks/_x_y_z.
4. Do the same for items (ItemDataTable_x_y_z, ItemRegistry, utils/transformer/items/_x_y_z) and entities (EntityTable_x_y_z, EntityRegistry).
5. If packet formats changed, adjust the packet handlers.
6. Join with the oldest and the newest supported clients and check blocks, items, inventories and forms.

When a transformer turns a flattened block or item back into a legacy one with a damage value,
use the lists in LegacyDamage instead of server enums, so the core stays server independent.

## Code style

* Match the surrounding code: naming, formatting and the existing patterns.
* Every new class gets a short Javadoc description with @author and @since set to the current project version.
* Add comments only where the code is not obvious, for example a protocol quirk or a workaround. Don't restate the code.
* Keep a change focused. Refactors and formatting changes go in their own pull request.
* Keep things backward compatible unless the change is about removing something.
* Use Locale independent string handling (for example toUpperCase(Locale.ROOT)). Server locales like Turkish break plain toUpperCase().

## Commits and pull requests

* One purpose per commit. Write the title as a short imperative sentence, for example "Fix chest contents for 1.21 clients".
* Open the pull request against main and fill in the template, including the client versions you tested with.
* CI must pass before a pull request is merged.
* Never commit server logs, worlds or other generated files.
