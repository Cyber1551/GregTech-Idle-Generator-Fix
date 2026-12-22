<img src="docs/logo.png" alt="Gas turbine face" width="128">

# GregTech Idle Generator Fix

[![MCVersion](https://img.shields.io/badge/Available%20for-MC%201.7%20-informational)](https://www.curseforge.com/minecraft/mc-mods/gregtech-idle-generator-fix) [![License](https://img.shields.io/badge/License-LGPLv3-orange.svg?style=flat-square)](LICENSE)
---

GregTech for Minecraft 1.7.10 (GT5-Unofficial) shows a single-block generator as active (animated) whenever its internal buffer
holds some power, even when nothing is drawing from it. A full generator with no cables attached looks like it is
running forever. 

**FIX:** With this mod a generator only looks active while it is actually generating and outputting power.

| Before | After |
| --- | --- |
| <img src="docs/before.gif" alt="Idle gas turbine still animating without the fix" width="300"> | <img src="docs/after.gif" alt="Idle gas turbine standing still with the fix" width="300"> |

## Affected machines

- Steam Turbine
- Gas Turbine
- Combustion Generator
- Naquadah Reactor
- Plasma Generator
- Magic Energy Converter
- Addon generators built on the same base, such as the GT++ Semifluid, Geothermal and Rocket Fuel generators and the
  Bartworks Acid Generator

Multiblock generators are not changed.

## Requirements

- Minecraft 1.7.10 and Forge
- GT5-Unofficial, the GregTech used by GT New Horizons. Built against 5.09.54.279 (GTNH 2.9.3).
- UniMixins. GT5-Unofficial already requires it, so you will have it.

## Install

Put the jar in the `mods` folder of the server, or of your game for single player. Clients on a server do not need it,
and a client that has it can still join a server that does not.

If the installed GregTech version is not supported, the mod says so in the log and in chat when you join (on a
dedicated server, only operators see the chat message).

## How it works

A mixin runs after GregTech's own tick on each generator and sets it active only when it is allowed to work and its
average output is above zero.

## Credits

The logo is the gas turbine texture from [GT5-Unofficial](https://github.com/GTNewHorizons/GT5-Unofficial), which is also LGPL-3.0.

## License

LGPL-3.0. See [LICENSE](LICENSE).
