# AutoEat

A small client-side Fabric mod for Minecraft Java 26.3 that automatically eats and respawns.

## Features
- Starts eating when hunger is 17 or lower.
- Searches the hotbar (slots 1-9) for edible food.
- Selects the food and holds the use action while eating.
- Restores the previous hotbar slot afterwards.
- Stops if you open a screen or manually change hotbar slots.
- Automatically requests respawn after the death screen has been open for 1 second.

## Requirements
- Minecraft Java Edition 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API for Minecraft 26.3
- Java JDK 25 for building

## Build
Install Gradle 9.9.4 or newer and run:

```bash
gradle build
```

The built mod JAR will be in:

```text
build/libs/autoeat-1.0.0.jar
```

Put that JAR into your Minecraft `mods` folder. Install Fabric API for 26.3 as well.

## Notes
Auto-respawn works where the server allows the player to respawn. The project must be built with the configured Minecraft and Fabric versions.
