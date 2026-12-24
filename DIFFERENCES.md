# sjw_client — отличия и разделение (Round 12, 2026-12-25)

Репозиторий: https://github.com/SaSOS3x/sjw_client — `main` (baseline/default) + `dev`
(разработка); ветки `mamoru` здесь нет.

## Разделение sjw_client 0.8.1 → sjw_client 0.9.0 + sj_mamoru_addon

`sjw_client` 0.8.1 содержал две несвязанные части, смешанные в одном моде. В Round 12 они
разделены:

### Осталось в `sjw_client` 0.9.0 (только Distant Horizons + Chunky)

- `SjwClient` (mod main), `ClientSetup`, `SjwClientConfig` (ключи `detailMode`, `naturalHorizon`);
- `modes/DhModes`, `modes/ModesEntryButton`, `modes/ModesScreen` — экран «SJW: режимы» и два
  режима DH;
- `mixin/DhCurvedQuadMergeMixin` — слияние изогнутых квадов DH для стволов/бамбука;
- `mixin/MinecraftRenderMixin` — скрытие мира во время прогрузки Chunky;
- `pregen/ChunkyHook`, `pregen/ExtremePregen`, `pregen/ExtremePregenScreen` — экран
  extreme-прогрузки Chunky;
- `neoforge.mods.toml` — удалены зависимости `sjw_fixes` и `sengoku`; остались `neoforge`,
  `minecraft`, опциональные `chunky` и `distanthorizons`; версия `0.9.0`;
- `sjw_client.mixins.json` — только `DhCurvedQuadMergeMixin`, `MinecraftRenderMixin`;
- `assets/sjw_client/lang/{en_us,ru_ru}.json` — только ключи `pregen.*` и `modes.*`;
- **удалены** `posture/*`, `combat/PostureDamageTooltip`, `combat/TantoTooltip`,
  `mixin/SengokuPoiseMeterMixin`, `mixin/SengokuPostureTooltipMixin`,
  `assets/sjw_client/textures/gui/posture_bar.png` и ключи `sjw_client.tooltip.*`.

### Перенесено в `sj_mamoru_addon` (`dev`, R8-8)

Всё, что относилось к Sengoku Jidai, теперь в аддоне (на физическом клиенте):

- `io.github.ialexvoss.sjwfixes.client.posture.*` (PostureBridge, PostureClientState, PostureHud,
  PostureStyle, MobPostureRenderer, SengokuPose);
- `io.github.ialexvoss.sjwfixes.client.combat.{PostureDamageTooltip,TantoTooltip}`;
- миксины `io.github.ialexvoss.sjwfixes.mixin.SengokuPoiseMeterMixin` и
  `SengokuPostureTooltipMixin` (в `sjw_fixes.mixins.json`, секция `client`);
- конфиг `config/sjw_fixes-client.toml`: `postureBars`, `mobPostureBars`;
- ресурс `assets/sjw_fixes/textures/gui/posture_bar.png` и lang-ключи `sjw_fixes.tooltip.tanto.*`;
- регистрация HUD-слоя (`sjw_fixes:posture_bar`) и событий — `sjwfixes.client.ClientSetup`,
  вызывается из `SjwFixes` при `dist.isClient()`.

### Что это меняет для сборки/пользователя

- В `mods/` должны стоять **`sjw_client-0.9.0.jar`** (DH + Chunky) и обновлённый
  **`sjw_fixes-0.20.0-patched.jar`** (аддон с backstab + posture HUD). Старый
  `sjw_client-0.8.1.jar` надо удалить: иначе будут дублирующиеся миксины/события/ключи.
- Настройки posture переехали из `config/sjw_client-client.toml` в `config/sjw_fixes-client.toml`
  (`postureBars`, `mobPostureBars`); DH-настройки остались в `sjw_client-client.toml`.
- После R8-5 (переименование аддона) пути `sjw_fixes` → `sj_mamoru_addon`.
- Jar: `dist/sjw_client-0.9.0.jar`, SHA-256
  `3140768003b205947e4e154a7be5cb8fe0276959e43fd13866a8edb191322681` (24 291 байт).

## Исходники

`src/main/java/io/github/ialexvoss/sjwclient/` — 11 java-файлов; `src/main/resources/` — toml,
mixin config, lang. Собрано JDK 21 против Minecraft 1.21.1 / NeoForge 21.1 + optional
Distant Horizons / Chunky APIs. Исходный дизайн — `sengoku_jidai_world`, модуль `client`.
