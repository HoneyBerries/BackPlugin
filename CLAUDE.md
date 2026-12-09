# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build

Paper plugin (Paper API 26.3, JDK 25, Gradle Kotlin DSL with the Gradle wrapper). No tests or linter are configured.

```
./gradlew build        # jar -> build/libs/BackPlugin-<version>.jar
./gradlew runServer    # local Paper test server (run-paper)
```

No runtime dependencies, so it is a plain jar (no Shadow). `plugin.yml` uses `${project.version}` and `${project.description}`, which `processResources` fills from `plugin_version` in `gradle.properties` and `description` in `build.gradle.kts`. Versions of Paper, Minecraft and run-paper live in `gradle/libs.versions.toml`. CI is in `.github/workflows/` (`build.yml`, `publish.yml`).

## Architecture

Everything is in one class, `me.pepmon270.backPlugin.BackPlugin`:

- `/back` is declared in `plugin.yml` and its executor is a lambda set in `onEnable`. It is player-only and has no permission node.
- A `HashMap<String, Location>` keyed by **player name** holds the last location. It is in memory only and not thread-safe.
- A `PlayerMoveEvent` listener (registered inside a `runTask`) overwrites that location on every move where `from != to`, so the stored location is simply the player's most recent position.
- Not Folia-safe (global scheduler, synchronous `teleport`), and `plugin.yml` deliberately omits `folia-supported`.

## Releases

Bump `plugin_version` in `gradle.properties` to release. The publish workflow reads it, skips if a GitHub release `v<version>` already exists, otherwise publishes to Modrinth (project `A8p3cVkM`, loaders paper and purpur) with `Kir-Antipov/mc-publish@v3`, then creates the GitHub release. The Modrinth step needs a `MODRINTH_TOKEN` repo secret; without it Modrinth is skipped with a notice. Licensed GPL-3.0.
