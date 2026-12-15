# RailCraft-FakePlayers

RailCraft 9.12.2.8 for Minecraft 1.7.10 / Forge 10.13.4.1614. This fork adds EventHelper-backed fake-player protection and server-side integrations.

## Build requirements

- Java 8 (JDK)
- Gradle wrapper 2.14.1
- ForgeGradle 1.2, required for this 1.7.10 Forge binary-patch set
- The checked-in RailCraft and EventHelper development libraries in `lib/`

Run `./gradlew clean build`. The build is intended to produce two artifacts in `build/libs/`:

- `Railcraft-1.7.10-9.12.2.8-server.jar` — server distribution; requires the separate EventHelper mod.
- `Railcraft-1.7.10-9.12.2.8-client.jar` — standalone client distribution; EventHelper protection/config hooks are disabled. Do not install this client artifact on a dedicated server.

The client artifact includes compatibility shim classes under EventHelper's package names. Do not combine it with the EventHelper mod in the same client instance.

## Releases

Push a `v*` version tag to build both distributions on GitHub Actions and publish them as GitHub Release assets. The release workflow uses Java 8 and the checked-in Gradle wrapper.

EventHelper source/development library: https://github.com/gamerforEA/EventHelper
