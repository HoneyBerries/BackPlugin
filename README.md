# BackPlugin

A tiny `/back` command for [Paper](https://papermc.io) 26.3. Run it to teleport to the last position the plugin recorded for you.

| Command | Description                                      |
|---------|--------------------------------------------------|
| `/back` | Teleport to your last recorded location (players only). |

There is no configuration and no permission node: every player can use `/back`.

## How it works

- Whenever you move or turn your head, BackPlugin saves your new position. `/back` teleports you to the most recent one.
- Only the single latest position is kept, and it is overwritten on every step. So `/back` is not a history of earlier places: once you move after being teleported, the old spot is gone.
- Locations are kept in memory only, keyed by player name, so they are lost on restart (and a player who changes their name starts fresh).
- Folia is not supported. The plugin uses the global Bukkit scheduler and synchronous teleports, and it does not declare Folia support.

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
