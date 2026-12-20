# RailCraft-FakePlayers

RailCraft **v9.18.2-GTNH-v25** for Minecraft 1.7.10 / Forge 10.13.4.1614, based on **GTNewHorizons Railcraft 9.18.2**. The fork retains its EventHelper-backed fake-player ownership, protection checks, and server integrations. It also carries forward the existing configuration and compatibility fixes.

## Distributions

The build produces two JARs in `build/libs/`:

- `Railcraft-v9.18.2-GTNH-v25-server.jar` — server build. It links against and requires the separate **EventHelper 1.13.8** mod; EventHelper is not bundled.
- `Railcraft-v9.18.2-GTNH-v25-client.jar` — standalone client build. EventHelper protection/config hooks are no-ops, and the JAR includes compatibility shims. Do not install this client artifact on a dedicated server or combine it with EventHelper in a client instance.

Both artifacts target Minecraft 1.7.10 and Java 8 bytecode. On the server, RailCraft asynchronously checks the latest GitHub release once after server startup (or on the first player login as a fallback). Disable it with `checkForUpdates=false` in the RailCraft configuration if desired.

## Build

Requirements: Java 8 JDK, `curl`, `sha256sum`, and the checked-in Gradle 2.14.1 wrapper (ForgeGradle 1.2 is retained for the Minecraft 1.7.10 binary-patch pipeline).

Fetch the pinned upstream build libraries, then build:

```sh
./scripts/download-upstream-jars.sh
./gradlew clean build
```

The fetch script downloads the GTNH Railcraft 9.18.2 dev/runtime JARs and EventHelper 1.13.8 dev JAR into the ignored `.upstream-libs/` directory and verifies their SHA-256 checksums. The release workflow runs this script automatically before building.

## Releases

Push a `v*` tag to build both distributions on GitHub Actions and publish them as GitHub Release assets. CI uses Java 8 and the checked-in Gradle wrapper.

Upstream projects: [GTNewHorizons/Railcraft](https://github.com/GTNewHorizons/Railcraft) · [Max-Haswell/EventHelper](https://github.com/Max-Haswell/EventHelper).
