# AutoEat

A small client-side Fabric mod for Minecraft Java 26.3.

## Features
- Starts eating when hunger is 17 or lower.
- Searches the hotbar (slots 1-9) for edible food.
- Selects the food and holds the use action while eating.
- Restores the previous hotbar slot afterwards.
- Stops if you open a screen or manually change hotbar slots.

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

## GitHub
Create a new GitHub repository named `AutoEat`, then upload the contents of this folder.

## Notes
This is a first implementation and has not been compiled or tested in a live Minecraft 26.3 client in this environment. If the Minecraft/Fabric APIs change or Gradle reports an error, share the complete error output so the project can be adjusted.
