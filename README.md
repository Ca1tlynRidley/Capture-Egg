# Capture Egg

A Fabric mod for Minecraft 1.20.1. Right click a mob to suck it into a reusable
Capture Egg, then right click again to release it. Villagers keep their
profession and every trade they've already made. Only the Ender Dragon can't
be captured (configurable via a data pack tag).

## Features
- One mob per egg, fully reusable
- Works on any mob, including modded ones, out of the box
- Villagers/Wandering Traders: shift + right click to capture (bypasses the trade GUI)
- Enchantment glint while the egg is full
- Tooltip shows the captured mob's name and profession

## Building
```
./gradlew build
```
The built jar will be in `build/libs/`.

## Running in a dev environment
```
./gradlew runClient
```

## License
[MIT](LICENSE)
