# Capture Egg

<p align="center">
  <img src="images/egg.png" alt="Capture Egg" width="350">
</p>

Capture mobs, carry them safely, and release them anywhere.

A reusable mob-capturing item for **Minecraft 1.20.1 Fabric**.

Capture mobs, carry them safely, and release them whenever you need them. Each Capture Egg can hold one mob at a time and becomes reusable after the mob is released.

## Features

- Capture one mob per egg
- Release the captured mob with right-click
- Reuse the egg after releasing the mob
- Preserve the captured mob's data
- Preserve villager professions and trades
- Display the captured mob's name in the tooltip
- Display a villager's profession in the tooltip
- Add an enchantment glint while a mob is stored
- Support vanilla and modded living entities
- Prevent the Ender Dragon from being captured by default

## How to Use

1. Craft a **Capture Egg**.
2. Hold the empty egg in your hand.
3. Right-click a mob to capture it.
4. Right-click a block to release the stored mob.

For villagers and wandering traders, use **Shift + Right Click** to capture them.

## Tooltip Information

An empty Capture Egg displays:

> Empty — right-click a mob to capture it

After capturing a mob, the tooltip displays the mob's name. If the captured mob is a villager, its profession is also shown.

## Crafting Recipe

The Capture Egg is crafted using:

- 2 Glass
- 1 Eye of Ender
- 2 Ender Pearls
- 1 Nether Star
- 2 Netherite Ingots
- 1 Cobweb
- 
<p align="center">
  <img src="images/craft.png" alt="Capture Egg crafting recipe" width="500">
</p>

## Requirements

- Minecraft **1.20.1**
- Fabric Loader **0.19.3 or newer**
- Fabric API
- Java **17**

## Installation

1. Install Fabric Loader for Minecraft 1.20.1.
2. Install Fabric API.
3. Download `capture-egg-1.0.0.jar`.
4. Place the file inside your Minecraft `mods` folder.
5. Start the game.

For multiplayer, install the mod on both the server and every player's client.

## Building from Source

Clone the repository:

```bash
git clone https://github.com/Ca1tlynRidley/Capture-Egg.git
cd Capture-Egg
```

Build on Windows:

```powershell
.\gradlew.bat clean build
```

Build on Linux or macOS:

```bash
./gradlew clean build
```

The compiled JAR will be created inside:

```text
build/libs/
```

## Project Information

- **Mod ID:** `capture-egg`
- **Java package:** `com.caitlyn.capture`
- **Minecraft version:** `1.20.1`
- **Mod loader:** Fabric
- **Current version:** `1.0.0`

## Reporting Issues

When reporting a problem, include:

- Minecraft version
- Fabric Loader version
- Fabric API version
- Capture Egg version
- Relevant logs or crash reports
- Steps to reproduce the issue

Issues can be reported through the repository's **Issues** tab.

## License

This project is licensed under the [MIT License](LICENSE).
