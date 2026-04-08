# Paraglider

A Minecraft Fabric mod that adds a Paraglider item inspired by The Legend of Zelda: Breath of the Wild. Glide through the air with style and manage your stamina wisely!

## Features

- **Craftable Paraglider**: Craft with 3 leather, 3 string, 2 sticks, and 1 feather
- **Intuitive Controls**: Hold right-click while falling to deploy the paraglider
- **Smooth Gliding**: Slow descent with forward movement at walking speed
- **Stamina System**: 10 seconds of flight time before needing to land
- **Sprint Boost**: Hold sprint while gliding for extra speed (drains stamina faster)
- **Visual Feedback**: HUD displays stamina bar and gliding status

## Screenshots

![Screenshot](screenshot-1.png)

![Screenshot](screenshot-2.png)

![Screenshot](screenshot-3.png)

## Crafting Recipe

```
S L S
L F L
  I  

S = String
L = Leather
F = Feather
I = Stick
```

## Requirements

- Minecraft 1.21.1
- Fabric Loader 0.16.0+
- Fabric API

## Installation

1. Install Fabric Loader for Minecraft 1.21.1
2. Download the mod JAR from the releases
3. Place the JAR file in your `mods` folder
4. Launch Minecraft with the Fabric profile

## Building from Source

```bash
git clone https://github.com/Simplifine-gamedev/paraglider.git
cd paraglider
./gradlew build
```

The built JAR will be in `build/libs/`.

## Usage

1. Craft a Paraglider at the crafting table
2. Hold the Paraglider in your hand
3. Jump from a high place
4. Right-click while falling to deploy the glider
5. Hold sprint for a speed boost (uses more stamina)
6. Land to regenerate stamina

## License

MIT License
