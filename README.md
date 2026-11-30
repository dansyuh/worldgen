## Setup

Put the jar in `plugins`, and then update to the correct world name `bukkit.yml`:

```yaml
worlds:
  world_setup:
    generator: WorldGen
```

Name has to match `level-name` from `server.properties`.

## Config

`plugins/WorldGen/config.yml`

```yaml
biome: PLAINS
biome-radius: 500
flat-radius: 150
blend-radius: 100
surface-y: 64
```

Pretty self explanatory. Blending starts after `flat-radius`.

## Build

You will need Java 21+ (Built with Java 25) to compile this plugin.

```bat
gradlew.bat shadowJar
```

or

```bash
./gradlew shadowJar
```

You will find the compiled jar in `build/libs`. If you have any issues please create an issue on this repository, thanks!