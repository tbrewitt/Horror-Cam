# Horror Cam

Horror Cam is a client-side Fabric mod for Minecraft 1.21.11 that turns first-person view into a found-footage horror camera.

## Features

- Gentle breathing drift while idle and step-driven handheld motion while moving
- Fixed 60-degree first-person FOV
- Smooth strafe and turning inertia shared by the world, main hand, and offhand
- Slowly shifting VHS color cast, scanlines, color bleed, and occasional tracking glitches
- Dark vignette and desaturated tint
- Animated VHS scanlines, noise, and tracking glitches
- Blinking `REC` light and camcorder timestamp
- Press `H` to toggle the effect
- Automatically disables in third person

## Build

```powershell
./gradlew build
```

The release jar is created in `build/libs`.

Every successful build also copies the latest release jar to:

```text
%APPDATA%\PrismLauncher\instances\Modrinth Mods\minecraft\mods
```
