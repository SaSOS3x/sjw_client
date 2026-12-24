# SJW Client

Клиентский модуль для сборки **Sengoku Jidai World**: всё, что относится к клиентской части,
но **не входит** в сам мод Sengoku Jidai и не специфично для него. Здесь только интеграции
**Distant Horizons** и **Chunky**.

English version: [README.md](README.md).

## Что здесь есть (0.9.0)

- **Экран экстремальной прогрузки Chunky** (`pregen/`, `MinecraftRenderMixin`): пока в одиночной игре
  идёт задача Chunky, показывается экран прогресса/скорости/ETA с кнопкой отмены, а мир не
  рисуется — чанки генерируются быстрее. Опционально: без Chunky часть выключена.
- **Экран «SJW: режимы»** (`modes/`): кнопка в настройках и экран с двумя режимами Distant
  Horizons — *повышенная чёткость* (LOD vertical/horizontal quality HIGH) и *естественный
  горизонт* (кривизна земли 100, радиус LOD 160). Опционально: без DH экран пишет, что мод не
  установлен.
- **Слияние изогнутых квадов Distant Horizons** (`mixin/DhCurvedQuadMergeMixin`): слияние
  граней для LOD стволов деревьев и бамбука.

## Чего здесь больше нет

Клиентская игровая логика Sengoku Jidai в Round 12 (R8-8) перенесена в **`sj_mamoru_addon`**
(`dev`): шкала стойкости над хотбаром в стиле Sekiro, шкалы стойкости мобов с метками 破 / 止,
скрытие собственной шкалы poise Sengoku, тултипы стойкости/танто, конфиг `postureBars` /
`mobPostureBars`, текстура шкалы и её lang-ключи. В `sjw_client` 0.8.1 они были смешаны с
DH/Chunky; 0.9.0 — раздельная версия только с DH + Chunky.

Другие репозитории:

| Репозиторий | Что там |
|---|---|
| `sengoku-jidai-neoforge` (`mamoru`) | фиксы оригинального мода Sengoku Jidai (Umi Bōzu, Keneo, прочность железа, вложения, тесты) |
| `sj_mamoru_addon` (`dev`) | ребаланс/аддон-логика Sengoku Jidai, backstab/stealth, **HUD стойкости и другие клиентские части, относящиеся к моду** |
| `limbdamage` (`dev`) | система конечностей |
| `sjw_skills` (`dev`) | боевые искусства/навыки |
| `sjw_client` (`dev`) | клиентский модуль Distant Horizons + Chunky (этот репозиторий) |

## Требования

- Minecraft **1.21.1**, NeoForge **21.1+**, Java 21
- Только клиент (кладётся в `mods/` клиента; на выделенном сервере бесполезен)
- Опционально: **Chunky** 1.4+ и **Distant Horizons** 3.3+ (части без мода просто выключены)

## Конфиг / свойства

`config/sjw_client-client.toml` (также редактируется с экрана «SJW: режимы»):

- `detailMode` (по умолчанию `false`) — повышенная чёткость DH;
- `naturalHorizon` (по умолчанию `false`) — естественный горизонт DH.

Свойства сессии: `-Dsjw_client.modes=none|detail|horizon|detail,horizon`;
`-Dsjw_client.extremePregen=false` отключает экран прогрузки Chunky.

## Ветки

| Ветка | Назначение |
|---|---|
| `main` | Baseline/релизный снимок (раздельная версия 0.9.0). |
| `dev` | Активная разработка. |

Ветки `mamoru` в этом репозитории нет.

## Сборка

Готовый jar — `dist/sjw_client-0.9.0.jar` (SHA-256
`3140768003b205947e4e154a7be5cb8fe0276959e43fd13866a8edb191322681`). Исходники — в
`src/main/java` и `src/main/resources`; собраны JDK 21 против Minecraft 1.21.1 / NeoForge 21.1 и
опциональных API DH/Chunky (как и исходный модуль). Отличия от `sjw_client` 0.8.1 — в
`DIFFERENCES.md`.

Исходный дизайн: репозиторий `sengoku_jidai_world`, модуль `client`. Разделено в Round 12
(2026-12-25): DH + Chunky остаются здесь, логика Sengoku Jidai переехала в `sj_mamoru_addon`.
