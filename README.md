<img width="3550" height="1722" alt="AnyVersion banner" src="https://github.com/user-attachments/assets/1e99b107-6661-41e8-a15a-f67dedfbb5fc" />

# AnyVersion

**Let players join your PowerNukkitX server with older Bedrock clients, down to 1.20.60.**

[![Build and Release](https://github.com/PowerNukkitX-Bundle/AnyVersion/actions/workflows/build.yml/badge.svg)](https://github.com/PowerNukkitX-Bundle/AnyVersion/actions/workflows/build.yml)
[![CodeQL](https://github.com/PowerNukkitX-Bundle/AnyVersion/actions/workflows/codeql.yml/badge.svg)](https://github.com/PowerNukkitX-Bundle/AnyVersion/actions/workflows/codeql.yml)
[![Latest release](https://img.shields.io/github/v/release/PowerNukkitX-Bundle/AnyVersion)](https://github.com/PowerNukkitX-Bundle/AnyVersion/releases/latest)

AnyVersion is more than a protocol version bypass. It translates packets between the server's
protocol and the client's, so older clients see blocks, items, entities, inventories, forms and
commands the way their own version expects them, and their packets reach the server in a form it understands.

## Features

* Joins from every supported client version on a single server, no proxy needed
* Block state downgrading, including legacy palettes for old clients
* Item downgrading with legacy damage values, so flattened items show up correctly
* Entity, inventory, crafting, command, form and chunk translation
* RakNet fallback listener, so clients older than 1.26.60 can still join while the server uses NetherNet
* Lenient login for older clients whose login data the current server would reject

## Supported versions

| | Version |
|---|---|
| Server | The PowerNukkitX version the release was built against |
| Oldest client | 1.20.60 (protocol 649) |
| Newest client | The server's own version |

Clients below 1.20.60 are not supported and are not expected to work.
AnyVersion has to be updated for every new Minecraft release, so always use the build that matches your PowerNukkitX version.

## Installation

1. Download AnyVersion.jar from the [latest release](https://github.com/PowerNukkitX-Bundle/AnyVersion/releases/latest).
2. Drop it into your server's plugins folder.
3. Start the server once to generate plugins/AnyVersion/config.yml.

## Configuration

```yaml
lowestVersion: 649          # lowest protocol allowed to join, 649 is 1.20.60
raknetFallback: true        # bind RakNet next to NetherNet for clients older than 1.26.60
raknetFallbackPort: 0       # UDP port for that listener, 0 reuses the server port
configVersion: 1.1.0        # do not change
```

When raknetFallbackPort is 0, the RakNet listener shares the server port. That needs query
turned off and nethernet.udpPort set to a port of its own in the PowerNukkitX settings.

## Proxies

AnyVersion works behind plain WaterdogPE, though the proxy console may log warnings you can ignore.
For a cleaner setup, use [SyodogPE](https://github.com/Syodo-Development/SyodogPE).

## Project layout

| Module | What it holds |
|---|---|
| anyversion-api | The platform independent translation core: protocol versions, block and item tables, transformers, palettes and the packet handlers that need no server internals |
| anyversion-pnx | The PowerNukkitX plugin: the platform adapter, login handling, RakNet fallback and the handlers that talk to PNX directly. Builds the shaded AnyVersion.jar |

The core reaches the server only through the Platform class, so supporting another server software means writing a new adapter module.

## Building

You need JDK 25. The build targets Java 21 bytecode.

```bash
./gradlew build
```

The plugin jar ends up in anyversion-pnx/build/libs/AnyVersion.jar.

## Contributing

Bug reports, version updates and pull requests are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) before you start,
and follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Credits

Created by [Buddelbubi](https://github.com/Buddelbubi) and maintained by the PowerNukkitX community.
Built on the [CloudburstMC Bedrock protocol library](https://github.com/CloudburstMC/Protocol).
