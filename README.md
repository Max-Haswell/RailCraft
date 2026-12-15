# RailCraft-FakePlayers

RailCraft 9.12.2.3 for Minecraft 1.7.10 / Forge 10.13.4.1614. This fork adds EventHelper-backed fake-player protection and server-side integrations.

## Build requirements

- Java 8 (JDK)
- Gradle wrapper 2.14.1
- ForgeGradle 2.3 and the checked-in RailCraft/EventHelper development libraries in `lib/`

Run `./gradlew clean build` (or `bash gradlew clean build` on systems where the wrapper is not executable). The build produces two artifacts in `build/libs/`:

- `Railcraft-1.7.10-9.12.2.3-server.jar` — server distribution, requires the separate EventHelper mod.
- `Railcraft-1.7.10-9.12.2.3-client.jar` — standalone client distribution; the client compatibility layer disables EventHelper protection/config hooks and preserves vanilla fake-player/explosion behavior. Do not install this client artifact on a dedicated server; use the server artifact there.

The client artifact includes compatibility shim classes under EventHelper's package names. Do not combine it with the EventHelper mod in the same client instance.

## Releases

Push a `v*` version tag to build both distributions on GitHub Actions and publish them as GitHub Release assets. The release workflow uses Java 8 and the checked-in Gradle wrapper.

EventHelper source/development library: https://github.com/gamerforEA/EventHelper
