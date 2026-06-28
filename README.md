# Coral Client

A performance-focused, utility/cosmetic (non-cheat) Minecraft client for
**Minecraft 1.20.1** built on the **Fabric** loader. Coral Client ships a custom
main menu, a modular HUD, quality-of-life features, and a client-side cape
system, all wrapped in a coral (`#FF7F50`) and black (`#0F0F0F`) theme.

## Features

### Custom main menu
- Matte black background with animated drifting coral particles.
- Gradient "CORAL CLIENT" wordmark (bright coral → deep red-coral).
- Custom rounded buttons with hover glow + text shift: Singleplayer,
  Multiplayer, Options, Coral Settings, Quit.

### HUD & performance metrics
- **FPS counter** — `FPS: 144`
- **CPS tracker** — separate left/right clicks per second
- **Keystrokes** — `W A S D SPACE LMB RMB` grid that fades to coral when held
- **Coordinates & direction** — `XYZ: 240, 64, -1120 (North)`

### Gameplay / quality of life
- **Toggle sprint / toggle sneak** with `[Sprinting - Toggled]` indicators
- **Armor status** with exact durability numbers
- **Potion status** with icons, names and timers
- **Custom crosshair** — coral dot or precise ring, adjustable scale
- **Smooth zoom** — hold `C`, smooth-step FOV interpolation

### Cosmetic
- **Client-side cape** — local resource cape applied to the local player, no
  premium Mojang API required.

## Key binds
| Action | Default |
| --- | --- |
| Zoom | `C` |
| Toggle Sprint | `J` |
| Toggle Sneak | `K` |
| Open Coral Settings | `O` |

## Configuration
All options live in the **Coral Settings** screen (Cloth Config), reachable from
the main menu, the `O` key, or Mod Menu. Settings persist to
`.minecraft/config/coralclient.json`.

## Building
```bash
./gradlew build
```
The built mod jar is written to `build/libs/`.

### Requirements
- Java 17
- Fabric Loader, Fabric API
- [Cloth Config](https://modrinth.com/mod/cloth-config) (required)
- [Mod Menu](https://modrinth.com/mod/modmenu) (optional)

## Regenerating textures
The cape and icon are generated procedurally:
```bash
python3 scripts/generate_textures.py
```

## License
MIT — see [LICENSE](LICENSE).
