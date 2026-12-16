# Perched Parrots

A small server-side Fabric mod for Minecraft 26.3 that keeps parrots on your shoulders.

In vanilla, parrots jump off as soon as you fall a little, touch water, fly, sleep or take any damage. With this mod they stay put until you want them off.

## How it works

Parrots leave your shoulders only when:

- you **sneak and jump** at the same time,
- you are **fully under water**,
- you take damage of a type listed in the `#perched_parrots:drops_shoulder_entities` damage type tag (fire, lava, explosions, lightning, falling blocks, suffocation, drowning, freezing, starving, the void and a few more), or
- you die or change game mode, so a parrot is never lost.

It only needs to be installed on the server. Players don't need it.

## Changing which damage drops parrots

Override the tag in a data pack at `data/perched_parrots/tags/damage_type/drops_shoulder_entities.json`. Use `"replace": true` to replace the list instead of adding to it.

## Installing

1. Download `perched-parrots-<version>.jar` from the [latest release](https://github.com/SamuelSpringer/perched-parrots/releases/latest).
2. Drop it into your server's `mods` folder.
3. Restart the server.

That's it. Players don't need to install anything.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.17 or newer
- Java 25

Fabric API is not required.

## Building from source

You only need this if you want to change the code. Releases are built automatically by GitHub Actions.

Minecraft 26.x is unobfuscated, so the mod compiles directly against the game's classes. `build.sh` builds the jar with `javac`, using a Fabric 26.3 server that has been started once:

```sh
./build.sh /path/to/fabric-26.3-server
```

The jar ends up in `build/`.

## Made with Claude

This mod was written with the help of [Claude](https://claude.ai), an AI assistant by Anthropic. Claude wrote the code. It was tested on a Fabric 26.3 server.

## Credits

Perched Parrots is an independent mod, written from scratch. It's inspired by the behavior of [Persistent Parrots](https://modrinth.com/mod/persistent-parrots), which doesn't support 26.x yet. It isn't affiliated with that mod and contains none of its code.

## License

MIT. See [LICENSE](LICENSE).
