# SJW Client

Client-only module for the **Sengoku Jidai World** pack: everything client-side that is **not**
part of the Sengoku Jidai mod itself and is not specific to it. It contains only the
**Distant Horizons** and **Chunky** integrations.

Russian version: [README.ru.md](README.ru.md).

## What is here (0.9.0)

- **Chunky extreme pre-generation screen** (`pregen/`, `MinecraftRenderMixin`): while a Chunky
  task runs in single player, the game shows a progress/rate/ETA screen with a cancel button and
  hides the world so chunks generate faster. Optional: without Chunky the part is off.
- **"SJW modes" screen** (`modes/`): an options entry and config screen with two Distant Horizons
  modes — *increased detail* (LOD vertical/horizontal quality HIGH) and *natural horizon*
  (earth curvature 100, LOD radius 160). Optional: without DH the screen says it is not installed.
- **Distant Horizons curved-quad merge** (`mixin/DhCurvedQuadMergeMixin`): face merging for tree
  trunks and bamboo LOD data.

## What is NOT here anymore

Sengoku Jidai gameplay client logic was moved to **`sj_mamoru_addon`** (`dev`) in Round 12
(R8-8): Sekiro-style posture bar above the hotbar, mob posture bars with the 破 / 止 marks,
hiding of Sengoku's own poise meter, the posture/tanto tooltips, the `postureBars` /
`mobPostureBars` config, the posture bar texture and its lang keys. `sjw_client` 0.8.1 had them
mixed together with the DH/Chunky modules; 0.9.0 is the DH + Chunky-only split.

Other repositories:

| Repository | What lives there |
|---|---|
| `sengoku-jidai-neoforge` (`mamoru`) | fixes to the original Sengoku Jidai mod (Umi Bōzu, Keneo, iron durability, attachments, tests) |
| `sj_mamoru_addon` (`dev`) | rebalance/addon logic for Sengoku Jidai, backstab/stealth, **posture HUD and other client parts related to the mod** |
| `limbdamage` (`dev`) | limb health system |
| `sjw_skills` (`dev`) | martial-arts / skills system |
| `sjw_client` (`dev`) | Distant Horizons + Chunky client module (this repo) |

## Requirements

- Minecraft **1.21.1**, NeoForge **21.1+**, Java 21
- Client only (install in the client `mods/` folder; it does nothing useful on a dedicated server)
- Optional: **Chunky** 1.4+ and **Distant Horizons** 3.3+ (parts without the mod are simply off)

## Config / properties

`config/sjw_client-client.toml` (also editable from the "SJW modes" screen):

- `detailMode` (default `false`) — DH increased detail;
- `naturalHorizon` (default `false`) — DH natural horizon.

Session overrides: `-Dsjw_client.modes=none|detail|horizon|detail,horizon`;
`-Dsjw_client.extremePregen=false` disables the Chunky pre-generation screen.

## Branches

| Branch | Purpose |
|---|---|
| `main` | Baseline/release snapshot (split 0.9.0). |
| `dev` | Active development. |

There is no `mamoru` branch in this repository.

## Build

The prebuilt jar is in `dist/sjw_client-0.9.0.jar` (SHA-256
`3140768003b205947e4e154a7be5cb8fe0276959e43fd13866a8edb191322681`). Sources are in
`src/main/java` and `src/main/resources`; compiled with JDK 21 against Minecraft 1.21.1 /
NeoForge 21.1 and the optional DH/Chunky APIs (like the original module). See
`DIFFERENCES.md` for what changed relative to `sjw_client` 0.8.1.

Original design: the `sengoku_jidai_world` repository, module `client`. Split in Round 12
(2026-12-25): DH + Chunky stay here, Sengoku Jidai logic goes to `sj_mamoru_addon`.
