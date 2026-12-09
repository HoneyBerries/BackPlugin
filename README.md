# BackPlugin

A tiny `/back` command for [Paper](https://papermc.io) 26.3. Run it to teleport to the last position the plugin recorded for you.

| Command | Description                                      |
|---------|--------------------------------------------------|
| `/back` | Teleport to your last recorded location (players only). |

There is no configuration and no permission node: every player can use `/back`.

## How it works

- While you move, BackPlugin remembers your position (updated on every `PlayerMoveEvent`). `/back` teleports you to the most recent one.
- Locations are kept in memory only, keyed by player name, so they are lost on restart.
- Folia is not supported (it uses the global Bukkit scheduler and synchronous teleports).

## Build

Requires JDK 25. The Gradle wrapper is included:

```
./gradlew build
```

The jar is written to `build/libs/BackPlugin-<version>.jar`. The version comes from `plugin_version` in `gradle.properties`.
Use `./gradlew runServer` to start a local Paper test server.

## Releasing

Bump `plugin_version` in `gradle.properties` and push to `main`. The publish workflow uploads the jar to [Modrinth](https://modrinth.com/plugin/back-plugin) and creates a GitHub release. It needs a `MODRINTH_TOKEN` repository secret.

## Links

- [Modrinth](https://modrinth.com/plugin/back-plugin)
- [Report an issue](https://github.com/HoneyBerries/BackPlugin/issues)

Licensed under the GPL-3.0.
