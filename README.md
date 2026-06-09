# Horror Cam

Horror Cam is a client-side Fabric mod for Minecraft 1.21.11 that turns first-person view into a found-footage horror camera.

## Features

- Strong handheld camera sway and shake
- Fixed 60-degree first-person FOV
- Smooth left/right camera lean while strafing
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
