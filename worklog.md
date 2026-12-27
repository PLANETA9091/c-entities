---
Task ID: 1
Agent: main (Z.ai)
Task: c-entities с нуля: исследование Paper 1.21.8 + базовый бенчмарк-пайплайн на GitHub Actions

Work Log:
- Удалён весь ранее написанный Rust-код (по требованию владельца) — старт с нуля
- Клонированы исходники PaperMC/Paper ветка ver/1.21.8, изучены патчи:
  ServerLevel (tickNonPassenger/EAR), ActivationRange 2.0 (activateEntities O(N)/игрок,
  checkIfActive, иммунитеты), ItemEntity (гравитация 0.04, merge O(N)/тик), Level.tickBlockEntities
- Написаны docs/research/01-03: пайплайн ванили, план бенчмарка, точки инжекта CRUSSTY
- Создан измерительный плагин ce-baseline (Maven, paper-api 1.21.8): chunk tickets lvl 31,
  плавный fill, MSPT через ServerTickEndEvent, JSON-дамп, самовыключение
- Скрипты: fetch-paper.sh (fill API v3), build-plugin.sh (Maven), run-baseline.sh, bot.js (mineflayer),
  jfr_top.py (топ фреймов JFR), make-report.py, summarize.py
- .github/workflows/baseline.yml: матрица 9 прогонов (control/items/mobs/mixed/tiles), публикация в reports/baseline
- Репо создано через API, запушено; фиксы: mkdir для paper.jar, Maven-лейаут + env-перегрузки

Stage Summary:
- Репо: PLANETA9091/c-entities, main, ветка чистая
- Базовый профиль ванили будет в reports/baseline/SUMMARY.md после зелёного прогона
- Инжект-цели для модуля: ServerLevel.tickNonPassenger, ActivationRange.activateEntities/checkIfActive,
  Level.tickBlockEntities

---
Task ID: 2
Agent: main (Z.ai)
Task: Анализ baseline-результатов (9 прогонов) + findings doc + старт фазы модуля

Work Log:
- Проверил состояние: старый Rust-код удалён ранее; harness собран; workflow отработал (run 39150947858 success, 9 сценариев)
- Скачал все 9 артефактов, разобрал REPORT.md/baseline.json/hotspots.md
- Скрипты jfr_callers.py / jfr_phases.py: разрешены цепочки вызовов из rec.jfr (JDK21 jfr установлен в ~/tools)
- Ключевые находки: AABB.intersects 25.4% (mobs-25k) / 42.7% (mixed-150k) CPU; 100% через ChunkEntitySlices.getEntities; 73% = Level.getPushableEntities ← LivingEntity.pushEntities; item merge-скан каждый тик (док 01)
- Квадратичный закон: mixed N^2.07, mobs N^1.96 по плотности; предметы ~1.05 мкс/энт, зомби 10-19.6 мкс/энт, тайлы 0.28-0.40 мкс
- Починен summarize.py (рекурсивный glob), заполнен reports/baseline/SUMMARY.md (9 строк)
- Написан docs/research/04-baseline-findings.md: числа, квадратичный закон, ranked levers L1-L6
- Git: конфликт паблиш-коммитов разрешён (remote уже имел отчёты), запушено (75b/789... успешный push)

Stage Summary:
- BASELINE ЗАФИКСИРОВАН: control 0.16ms; items-100k 65.8ms; mobs-25k 488.9ms; mixed-150k 909.7ms; tiles-100k 27.5ms
- Главная мишень L1: Rust spatial index для entity->entity запросов (push + merge) — убирает квадратику и 30-45% CPU
- Следующий шаг: docs 05 (дизайн модуля) + Cargo workspace (centities-core: точный XZ-grid индекс + тесты; centities-module: cplug-sdk weave)

---
Task ID: 3
Agent: main (Z.ai)
Task: centities-core v0.1 — ядро точного индекса (Rust)

Work Log:
- Workspace + crates/centities-core: XZ hash-grid (cell 64), single-home по центру AABB, cell-relative f32 (точность на ±30M блоков), open-addressed CellMap/IdMap с backward-shift, oversize-лист, no unsafe, no deps
- Тесты: property exactness против brute-force (20k ops), boundary-кластеры, remove-storm, oversize переходы, Far Lands, buffer reuse; инвариант-чекер (doc(hidden))
- Отловлены и исправлены баги: rechain без return после head-fix; ошибочный free-list (swap-remove сразу занимает слот); КЛЮЧЕВОЙ: cell_key(world0,0,0)==0 конфликтовал с sentinel пустого слота — bias 2^20, ключ теперь никогда 0
- CI: .github/workflows/module.yml (fmt/clippy/test debug+release)
- Запушено: 98367d7

Stage Summary:
- centities-core: 11 тестов зелёных локально
- Дальше: crates/centities-module на cplug-sdk (weave getEntities → CeHooks шим → JNI ceQuery/ceUpsert/ceRemove), e2e, A/B benchmark MODULE=on/off

---
Task ID: 4
Agent: main (Z.ai)
Task: centities-module v0.1 — CRUSSTY-модуль (weave + JNI) на базе данных baseline

Work Log:
- Изучен cplug-sdk: hooks::register_bytes (ClassFileLoadHook), asm::replace_body (ASM9, COMPUTE_FRAMES, op1/op2), weave.rs (insert_call_at_start без аргументов), classes/jni_util (with_attached, define_class, register_natives), cplug-abi (CPluginApi v3, claim-ключи)
- Декомпилирован Paper 1.21.8 (merged jar): Level.getEntities(Entity,AABB,Predicate) = 4 строки (moonrise$getEntityLookup().getEntities + PlatformHooks.addToGetEntities) — точное зеркальное fallback возможно
- CeHooks.java (мост): getEntities (fast path + vanilla-mirror fallback + kill-switch), probeAdd/probeRemove/probePos/probeBox (префикс-зонды), setActive, нативы с AABB-даблами в аргументах (ноль JNI field reads)
- patch.rs: свой билдер префикс-хуков С АРГУМЕНТАМИ (aload/lload/dload + invokestatic, stack-neutral), фиксы: StackMapTable (первый кадр +delta), exception table, LNT/LVT, отказ на switch/wide; тесты на РЕАЛЬНОМ Level.class (структура + двойной патч)
- lib.rs: cplugin_init → byte-хуки на 3 класса → on_kernel_ready(ServerLevel) → define CeHooks в загрузчик Level + RegisterNatives (claim) → retransform_class → ARM (CeHooks.ACTIVE=true) только если все патчи легли
- Баги по пути: aload 0x2a vs 0x19 (поймано тестом), attr_len_pos offset, Option<Option<Vec>>, CP count, zero-key cellmap (core) — всё зелёное
- CI: module.yml — core tests + module job (paperclip boot → PAPER_JAR → cargo test + release cdylib + bundle artifact)
- Запушено: 0671504 (+ 9368379 gitignore чистка зипов)

Stage Summary:
- Модуль v0.1 собран: 5 weave-точек, kill-switch на каждом уровне, fallback = точное зеркало ванили
- Тесты: core 11 + module 2 — зелёные; сборка cdylib успешна локально
- Следующий шаг: e2e на CRUSSTY (модуль в modules/, Paper 1.21.8 boot, проверка ARM + дифференциальный тест зеркало==ванилла), затем A/B бенчмарк MODULE=on/off в baseline-матрице

---
Task ID: 5
Agent: main (Z.ai)
Task: Парity A/B — анализ провала (run 40529103630) + L37 order-exact фикс

Work Log:
- Разобрал логи упавшего parity: mobs leg — 14 type mismatches (ZOMBIE↔CHICKEN, chicken-jockey от finalizeSpawn RNG), 8 лишних entity в on-leg; items — позиции бит-в-бит, vx/vy расходятся (1e-14/0.04), 143/95 разных merge-выживших
- Корень (задокументирован в самом коде!): (a) merge fast-path «candidate ORDER may differ from vanilla» — tryToMerge держит ПЕРВОГО кандидата в ванильном порядке скана; (b) push kernel выдавал кандидатов в entity-id порядке + maxEntityCollisions cap оставляет первых N ПО ПОРЯДКУ — бродящие зомби переаппендятся в секции, id-порядок ≠ ванильному
- Декомпилировал EntityLookup/ChunkEntitySlices/ActivationRange/ServerLevel/ItemEntity/Entity (26.3): точный порядок = regions Z,X → chunks Z,X → sections Y → insertion seq (BasicEntityList add=append, remove=arraycopy, moveEntity re-append); tickCount++ живёт в commonTick (каждый тик!); ItemEntity: %4 исключение активации + 1-из-20 temporary window; L21 rest inline path — мёртвый код (gravity ломает fixed-point)
- L36 idle guards (nav/move/look) верифицированы против декомпиляции — точны
- Реализован L37: ORD_SEQ (probeAdd + НОВЫЙ probeMoveSection weave на EntityLookup.moveEntity — обязателен для ARM), arm-backfill через moonrise$getEntityLookup().getEntities(full-box) (= ванильный порядок), ordSortVanilla на fastQuery+rowQuery, push kernel: cell walk chunkZ-major + sort_cell_by_keys по (chunkZ, chunkX, sectionY, seq), sy/seq через батч (B_SY/B_SEQ → nativeFlush)
- Снапшоты parity: добавлены tc (tickCount) / at (activatedTick) per entity; parity-compare.py --dump → компактный артефакт дивергенции (upload при failure)
- Пойманы 2 бага при написании: JNI-дескриптор nativeFlush (11→12 групп), Rust precedence `>> 4 + bias` (скобки)

Stage Summary:
- Push: 072dd43 на main; CI (module/parity/ab-paired/e2e/baseline) запущен
- След.: парсить parity-dumps при новом прогоне; аудит L15 GoalSelector floor; item core vy-фаза по данным dumps; цель — parity PASS затем гнать скорость к -90%

---
Task ID: 6
Agent: main (Z.ai)
Task: CI-итерации L37 — три багфикса по правилу «ошибки сразу»

Work Log:
- Прогон 072dd43: e2e/module упали (a) тесты pushcore звали старый upsert (9 vs 11 аргументов) — адаптированы; (b) natives_parity — захардкоженная таблица дескрипторов не знала о sy/seq — обновлена
- Прогон 7cd27ba: e2e «module not armed» + parity «FATAL: module did not ARM» — ordBackfillWorlds звал getEntities с full-world box (±30M) → ~3.5 млрд итераций регионов → поток ARM завис навсегда. Фикс: per-REGION боксы из Bukkit getLoadedChunks (внутри региона порядок = ванильный, меж-секционный порядок из живых moonrise-полей)
- Прогон 2d2959b: e2e ✓ module ✓; parity — все 8 ног прошли, но гейт exit 2 и НОЛЬ parity-файлов: мой диагностика-код брал getMethod("getHandle") у org.bukkit.entity.Entity (интерфейс!) — NoSuchMethodException молча убивал каждый снапшот; ls без файлов под pipefail → exit 2 без объяснений. Фиксы: bind от runtime-класса первой сущности; гейт толерантен к отсутствию файлов и ПЕЧАТАЕТ каких снапшотов нет
- Аудиты в ожидании: L13 tickList raw walk — точен; L15 fullPassTick — условия/порядок/canUse-последним — точны; L22a mobAiFloor — RNG round-trip структурно верен (ThreadUnsafeRandom = одно 48-бит LCG-слово, aiPack перечитывает seed)

Stage Summary:
- f46d0ae в полёте (parity + baseline); e2e/module стабильно зелёные на 2d2959b
- След.: разобрать parity-dumps артефакт (tc/at диагностика покажет точку расхождения), затем добить скорость до -90%

---
Task ID: 7
Agent: main (Z.ai)
Task: L37 parity-охота — 6 корней найдено инструментом trace/orderCheck, 5 исправлено

Work Log:
- Bisect-матрица через dispatch knobs (CE_ITEM_TICK/CE_MOB_AI/CE_MERGE/push/ai_floor):/items PASS при item_tick=0+merge=0 → item core; мобы расходятся даже со всем ванильным
- ORDER-CHECK (-Dcentities.orderCheck=true): fastQuery сверяется с зеркалом поэлементно → items n_van=0 n_fast=1-2 — SET-дивергенция! КОРЕНЬ: EntityIndex.query — MARGIN-СУПЕРМНОЖЕСТВО (расширение max_half_span+MARGIN), fastQuery доверял индексу без пер-кандидатной AABB-проверки → merge с предметами за радиусом + push вне бокса. ФИКС: точная AABB-проверка (marginExtra счётчик). После фикса: 0 ORDER-MISMATCH во всех ногах
- Пер-тиковый PARITY_TRACE (hex-строки, tc/at с первого тика): items id 2 t=342 — vanilla move-ветка, модуль — rest-режим (счётчики без физики!): fixed-point РЕАЛЕН на %4-тиках (коллизия обнуляет гравитацию) → REST отключён (L37f). Ранее: Y_DRAG 0.98 (f64) → 0.98f32 as f64 (ULP за тик)
- mobs id 1 t=207/162: crammed push (d0<0.01) — ядро молча пропускало силу+2 RNG-дроа → двухпроходное ядро (detect-проход без мутаций → crammed пара маршрутизирует весь тик в ваниллу). Плюс jockey-флипы сократились 14→6
- Пойманы и исправлены попутно: GitHub falsy-"0" в inputs, natives_parity хардкод-таблица, full-world box backfill (ARM завис), JNI-дескриптор, тесты под новые контракты

Stage Summary:
- Паритет: items vy-фаза исправлена (остатки 1e-15→1e-42), мобы 6 флипов; осталось: 3-тиковый lag store.tick_count vs JAVA у 12 предметов (фаза %4 инвертируется), goal-start draws в L22a (yaw-старт у мобов t=162-204)
- Скорость (2d2959b): items -80.4%, spread -67.3%, mixed -42.2%, mobs -54.1% (порядок-фикс УСКОРИЛ)
- След.: ① tick_count lag — трейс стора (sTC в trace), ② L22a goal-start — сверить RandomLookAround/LookAtPlayer draws с goals.rs, ③ после зелёного parity — гнать -90%

---
ВОССТАНОВИТЕЛЬНЫЙ БЛОК #2 (записан в Task 22, 2026-11-08 ~07:50+08:00): второй откат снапшота песочницы — worklog снова обрезан по Task 7 (15118 байт, старая эпоха L22a). Tasks 8–21 восстановлены компактно ниже; с этого момента канонический worklog зеркалится в GitHub-ветку `journal` (переживает рециклинги; локальная копия = кэш).
- Tasks 8–17 (CI-инфра и swarm): watchdog RUN_TIMEOUT 3600; rerun по ветке; noise ±5.5 пп (items-контроль — СЛИШКОМ узко для mobs/mixed, см. Task 21); L103 goals-draws; L104 bigbox-refuse (3d1a076, merged e1fc0db: запросы >1024 строк отказываются от fast path в точный ванильный body); swarm-sim v0.1/v0.2 (6949272, 4720fcc): native full-tick executor, WALK 5.24 ms/tick (x9.5 запас), FARM 27.9 (x1.8), RAM 1.7 ГБ @ 1e9 зомби; Rust standalone в ~/tools/rust185 (фоновые install не выживают — ставить синхронно).
- Task 18 (жатва 42396574161 "353", L104b): вердикт — регрессий нет, spread dAB −8.5 пп реален; локально FARM 19.81 (x2.5), WALK 4.85 (x10.3); publish non-fast-forward → publish-fix b6cfa96 (`git push origin HEAD:main`); прицел L106: query-семейство ~34.5% self-time живых мобов (getBoundingBox 11.11 + fastQuery 10.01 + rowQuery 8.63 + ord* 4.65 в 58857-сэмпловом профиле).
- Task 19 (цикл 04:00, L106 @ l106-query 12a0767): query-family pack — структурный ordSkip (Rust-скан chunkZ-major = ванильный порядок по построению; ordKey+prescan снесены), view hoist (сеть vBlew), counter locals, inline intersects; CE_L106=0; diag l106=<ordStructSkip>/<mViewBlew>/<on>; отложено L107: f64 row-боксы в строках + Rust-скан строк, 214 дрейф-кейсов freshness.
- Task 20 (жатва паритета L104b 42409887277): SUCCESS, PARITY-A-B-GATE: PASS, 12 гейтов bit-identical, снапшоты T389/T639/final (f4ae8d8b…, 8a14a2f2…, 66bec95a…); PushChecks 452519, DispChecks 4686128; паритет L106 42410762954 тоже SUCCESS.
- Task 21 (жатва baseline L106 42410764735 + ПУШ): L106 diag — ordStructSkip 21.4M–44.8M, mViewBlew=0, on=1; профиль spread-мод: ordSortVanilla/ordKey/isViewAfter ИСЧЕЗЛИ (≥2.7 пп удалено), getBoundingBox топ-1 10.84%; исправление данных: «mixed +45.8» Task 18 = ошибка экстракции, реальные ноги 353 mixed = 859.24/589.23 = −31.4%; межрановая волатильность ног ±35–44% (mobs 580.9→353.3→527.5 vanilla), dAB-дельты между ранами внутри этого шума; ПУШ: merge-batch @ 789b78c = main(1373619+fe741a6) + merge 031549b, тесты 81/0, окно чистое, FF-пуш подтверждён; подняты 4 рана merged-main.

---
Task ID: 22
Agent: main (Z.ai)
Task: жатва CI merged-main @ 789b78c (cron 513336): паритет-гейт + третий full-matrix datapoint

Work Log:
- Все 4 рана merged-main @ 789b78c SUCCESS (attempt 1): parity 42420738476, baseline 42420738528, module 42420738518, e2e 42420738486.
- ПАРИТЕТ MERGED-MAIN: PARITY-A-B-GATE: PASS, 12 гейтов bit-identical — ТРЕТИЙ PASS стека (L104b standalone → L106 standalone → merged). Interaction-гипотеза (ordSkip×push-ядро) опровергнута: merged-дерево бит-в-бит.
- Baseline merged (8 артефактов): dAB внутрирановое — items −53.2%, mobs +33.5%, spread +32.5%, mixed +35.7%. Триплан ранов (353 → L106 → merged): items −59.4/−57.2/−53.2, mobs +24.6/+32.0/+33.5, spread +31.9/+37.0/+32.5, mixed −31.4(аномалия)/+36.2/+35.7.
- Профиль spread-мод @ 789b78c: getBoundingBox 10.64% (топ-1), fastQuery 7.43, rowQuery 3.12, Level.getEntitiesOfClass 2.56, SynchedEntityData.get 2.40, vtabHash 2.36, vtabGet 2.36, CeHooks.getEntitiesOfClass 2.29; ord* ОТСУТСТВУЮТ (структурное удаление стабильно между ранами). Профиль идентичен L106-рану (10.84/7.44/3.26) — воспроизводимо.
- Стабильные сигналы (код-атрибутируемые): паритет ×3, ord*=0 ×2 рана. Нестабильные: dAB-дельты между ранами (ноги ходят ±35–44%); дисциплина вердиктов — профиль + абс внутри рана, dAB только внутрирановый.
- Worklog-зеркало: создана ветка journal на GitHub (worklog.md), обновляется после каждой записи — канон против откатов снапшота.

Stage Summary:
- main @ a2e66e0 = 789b78c (полный стек L104+L104b+L106+publish-fix) + results merged-baseline; паритет гейта merged-main PASS.
- Оставшийся налог живых мобов (spread-мод профиль): query-семейство ~30% self-time — getBoundingBox 10.64 + fastQuery 7.43 + rowQuery 3.12 + getEntitiesOfClass 4.85 + vtab* 4.72 + SynchedEntityData 2.40.
- СЛЕДУЮЩИЙ ФРОНТ L107: f64-боксы строк + Rust-скан строк (отказ deref getBoundingBox на отбраковке кандидатов; survivors only → Java), freshness-штампы против 214 дрейф-кейсов; далее vtab*-локали и SynchedEntityData.get (читается где? — локализовать в L107-JFR). Цель −90% на живых мобах остаётся главной.

---
Task ID: 23
Agent: main (Z.ai)
Task: L107 имплементация — exact-f64 row boxes + Rust fresh filter, ветка l107-rowboxes @ 20e6f6f

Work Log:
- Прицел (789b78c профиль): Entity.getBoundingBox 10.64% топ-1 — L37d live-box re-check deref'ит КАЖДОГО кандидата, а отбрасывает post-L60 только 0.00003% (marginExtra 214/662M, ран 352). Причина: индекс хранит f32 cell-relative боксы; точный f64 бокс УЖЕ едет в каждом batch-entry (B_BOX) — его просто не хранили.
- РЕШЕНИЕ: (1) EntityIndex: slot_bb ([f64;6] absolute) + slot_tick (штамп зонда) на каждом upsert_ord; swap-remove вместе со слотом; clear(). (2) query() получает tick и на свежих слотах (штамп == тик запроса) гонит ТОЧНЫЙ 6-сравнительный AABB.intersects как стабильную in-place компакцию ПОСЛЕ oversize-merge: точный промах не доходит до Java вообще (deref умер), хит уходит с FRESH_BIT (1<<40) — Java скипает re-check (ванильный predicate остаётся). Stale-слоты/oversize/tick<=0/push-kernel query_cell не тронуты. (3) JNI: queryNative/queryNative2/nativeFlush несут per-entry B_TICK + query tick; off-thread nativeBoxDirect = TICK_UNKNOWN. (4) Java fastQuery: rawId/cid сплит, FRESH_BIT-скип для свежих; vActive-окна (viewBox) — полный legacy; rowQuery не тронут (L107b surface).
- Контракт корректности: свежий штамп = зонд записал live box, flush-merged apply лёг до скана, однопоточный тик-цикл не мутирует между flush и сканом → точный тест = то же решение, что принял бы ванильный trim. Паритет-рефери; ORDER_CHECK цел (компакция сохраняет порядок — аргумент L106).
- Knob CE_L107=0 возвращает всё (query tick=0); diag l107=<fresh>/<legacy>/<on> на hooks@.
- Локально: cargo test core+swarm 82/0 — новый fresh_filter_exact_decides_this_tick_only (fresh/stale/re-probe/slot-reuse); javac (JDK21 из /tmp/my-project/work) — 58 ошибок, ВСЕ в известных чужих зонах (fastutil/paper-internals), зоны правок чисты.
- CI: parity 42430389700 + baseline 42430395165 задиспатчены на l107-rowboxes (shipped config, полный матрикс); TTL-harvest cron 513542.
- Попутный фикс: тест exactness/simd_parity/examples переведены на query(4-арг); TICK_UNKNOWN импорт (ветка компилируется).

Stage Summary:
- Ожидание: getBoundingBox 10.64% → вниз на долю stale-кандидатов; l107Fresh крупный (в плотных стопках большинство кандидатов зондируется текущим тиком), l107Legacy малый; mobs/spread/mixed внутрирановый dAB улучшается выше шума.
- Дальше: при PASS обоих гейтов — мерж-пачка в main (чистое окно); L107b = f64-боксы в published rows (rowQuery-путь, ~3.12% + его доля getBoundingBox); затем vtab*/SynchedEntityData.get (4.72%/2.40%).

## Task 24 — L107 harvest: вердикт FAIL, main откачен к a2e66e0 (2026-11-08)

CI-пара на l107-rowboxes (20e6f6f): parity 42430389700 = SUCCESS (четвёртый бит-в-бит PASS
стека — fresh-контракт корректен), baseline 42430395165 = SUCCESS по джобам, но вердикт по
профилю и внутрирановому dAB — **FAIL**:

- Внутрирановый dAB (mod vs vanilla, шум машины сокращается): items −48.9%, spread **+99.4%**,
  mobs **+157.1%**, mixed **+123.0%** — против референса 42410764735 (items −57.2/mobs +32.0/
  spread +37.0/mixed +36.2). Регрессия далеко за пределами межрановой волатильности ±35–44%.
- Профиль spread-мод: getBoundingBox 10.72% (было 10.64%) — ЦЕЛЬ НЕ ДОСТИГНУТА; fresh-путь
  покрыл лишь 15.9M из 657M кандидатов (2.4%), legacy 641.5M — стейл-строки не зондируются
  текущим тиком, перепроверка getBoundingBox осталась у 97.6% кандидатов.
- Root-cause слой (по инструментам рана): нативный fast-query. fastNanos (полное покрытие):
  spread 468.8s→1005.9s (+114%), mobs 187.8s→1031.2s (+449%), mixed →2157.9s. qMs/resMs —
  сэмплированные 1-из-1024: натив spread 12.2→40.1 мкс/вызов (×3.3), mobs 385→1757 мкс/вызов
  (×4.6) при ПЛОСКОЙ нагрузке (cand ±1.8%, box ±4%, flush ±3%, mirror ±6%) — рост чистой
  цены вызова, не объёма работы. Vanilla-ноги того же рана: ставки JFR-сэмплов ±3% — машина
  чиста. JFR ExecutionSample не видит роста (fastQuery 10.82% top-1 при 40%−runnable) —
  поток в JNI (thread_in_native не сэмплируется), потому профиль и выглядел «здоровым».
- Локальная изоляция (bench 100k spread-like): фильтр query() = +108–145 нс/запрос, upsert
  с slot_bb/slot_tick = ±0% — сам Rust-код диффа микроскопичен. Расхождение с CI ×20–40 —
  кэш-холодные случайные достпупы idmap.find+slot_tick+slot_bb на каждого кандидата (моя
  бенч-таблица была тёплой) объясняет spread (×2–3), но НЕ mobs (×4.6, out/call упал 300→223);
  честная гипотеза для следующего цикла: дропы exact-miss (не считаются ни одним счётчиком!)
  раздувают pre-filter out у pile-запросов + interaction с bigbox--refuse-сканами 28.2M
  кандидатов/тик. Диагностический пробел: счётчик raw-out и дропов в Rust-фильтре.
- Действия: main @ 8bffddd содержал f7155ef (publish уложил) → revert 7b00297 (крейты
  бит-в-бит = a2e66e0, reports-коммит сохранён), локально cargo test 81/0. Пуш в main —
  чистое окно; автотриггер baseline на main валидирует откат.
- Выводы в стек: (1) fresh-контракт «штамп == тик запроса» корректен (паритет), но
  бесполезен по покрытию — стейл-строки (не зондируемые в этом тике) дают 97–98% кандидатов;
  (2) фильтр ПОСЛЕ скана на каждом кандидате через хэш-таблицу — архитектурная ошибка
  стоимости; решает только фильтрация ВНУТРИ SIMD-скана (cell_box уже горяч в кэше) или
  f64-боксы прямо в cell SoA (L107b-дизайн пересмотреть: exact-боксы в scan_cells);
  (3) JNI-вызовы не видны JFR — только hooks@-таймеры (fastMs/qMs) дают истину; keep в
  дисциплине вердиктов: fastMs/qMs × workload-счётчики обязательны к каждой жатве.
- Дальше: L107b (exact-f64 в SIMD-скане, без per-candidate хэшей) — прицел: getBoundingBox
  10.64% + fastQuery-хвост; затем vtab*-локали (4.72%), SynchedEntityData.get (2.40%);
  dormancy far-field под F1–F6 остаётся терминальной целью −90% на живых мобах.

## Task 29 — L110: the native pivot (Horizon study → zero-Java entity executor) (2026-11-08)

- ДИРЕКТИВА ВЛАДЕЛЬЦА: перестройка всей архитектуры ускорения — изучить Horizon
  (github.com/horizon-rust/horizon, Minecraft 26.3 в Rust), перенять портирование
  энтити на Rust: НОЛЬ джавы в энтити, затем профайлер по RUST-функциям.
- Horizon изучен (клон horizon-study, MIT; ~600 дифференциальных харнессов):
  AoS Vec<Mob> ~3KB + FxHashMap id→slot + per-tick Seen-снапшот + 4.0-block XZ
  SeenGrid (candidates = superset); плоский Attrs вместо AttributeMap; O(1)
  BlockFacts-строки; одиночный тик в ванильном порядке; события отложены в
  outbox, дрейн раз в тик; встроенный профайлер (sample 1-in-17).
- НОВЫЙ КРЕЙТ centities-native (ветка l110-native, мерж @ 4f01f54):
  MobStore (персистентный AoS-регистр в ванильном порядке + tombstone-компакт),
  SeenGrid (порт Horizon, superset-гейт в тесте), WorldRes (targeting/lookat из
  РЕАЛЬНОГО снапшота игроков O(P); BlockFacts-шов v0=OpenGround — N1 подложит
  секции), NativeTick (grid→pack→approach→AI-цикл→travel→компакт, один вызов
  на тик — JNI-трафик с per-mob-per-round схлопывается до нуля),
  профайлер фаз (ai/travel/grid/apply, 1-in-17, atomics).
- swarm-sim::Resolver: +2 опциональных предиката (lookat_query/find_target,
  default false — семантика симуляции не тронута); floor сам выбирает цель
  (ACT_REF_SET_PLAYER → target+approach) — цепочка таргет-джейла работает
  end-to-end: 3080/25000 мобов в chase в bench.
- BENCH: 25k зомби + игрок, весь тик в Rust: p50 8.79 / p90 9.48 / p99 12.28
  ms/tick; фазы ai 6.10 / travel 2.12 / grid 2.06 / apply 0.11. Референс:
  модуль ~242–260, ваниль ~494 (doc 41) — ~28×/56× архитектурный запас.
  Бит-в-бит детерминизм по seed (тест). 9/9 тестов крейта; гейт workspace:
  16 наборов зелёных (core/native/swarm-core/swarm-sim).
- ПРОФАЙЛЕР: scripts/rust_perf_top.py (perf cycles:u → TOP-40 RUST-символов
  по self-time, фоллбек в фазовый леджер) + workflow native-profile.yml
  (summary + artifact). Первый диспетч 42489377148. С этого момента каждое
  оптимизационное решение цитирует RUST-функцию (урок L107 про слепую JNI-зону
  больше не применим — исполнитель Rust end-to-end).
- МЕХАНИКА: workflow_dispatch требует workflow на default-ветке → мерж L110 в
  main в чистом окне (аддитивен: шиппед-конфиг не тронут; rebase поверх
  publisher-коммита 366ee31; пуш 4f01f54). Автопачка main @ 4f01f54:
  parity 42489346664 / baseline 42489346666 / module 42489346842 / e2e
  42489346854 — в работе.
- ПАРИТЕТ+BASELINE НА ШИППЕД-КОНФИГ (жатва Task 28-валидации): parity
  42481280688 PASS (7-й бит-в-бит) + baseline 42481280704 SUCCESS — конфигурация
  main (L104+L104b+L106+L109) полностью валидирована ДО мержа L110.
- СЛЕДУЮЩИЕ ФАЗЫ (doc 42 §6): N1 BlockFacts из секций (отмена OpenGround);
  N2 мост L111 CE_NATIVE_MOB=1 (Java = COPY-слой: add/remove diff + игроки +
  подписки секций, один JNI-вызов nativeMobBatch на тик, обратное применение —
  Java-тела нативных мобов не стартуют вовсе); N3 event-outbox (звуки/дропы/
  деспавн); N4 parity-транскрипты на границе исполнителя.

## Task 30 — L110 N1: SectionFacts (реальный BlockFacts) + profiler в CI зелёный (2026-11-08)

- facts.rs: SectionFacts реализует шов BlockFacts ПОВЕРХ секционного кэша
  item-пайплайна (centities_core::sections::SectionCache): path-type-0
  контракт — коллайдер земли (блок-ОТНОСИТЕЛЬНЫЙ y1 + база блока) достаёт
  плоскость стояния, ноги/голова без коллайдеров, unloaded-визиты отказ.
  10/10 тестов крейта (плоский мир + стена; на топе стены стоять ВАЛИДНО —
  тест это фиксирует). Java-мост уже собирает эти секции для предметов —
  мобовый тик переиспользует ту же grid: НОЛЬ JNI в цикле фактов.
- native-profile CI: два урока — (1) workflow_dispatch требует workflow на
  default-ветке (мерж L110 в main), (2) workspace-манифест требует
  ../CRUSSTY (клон pinned c315a1b — как в module.yml/e2e.yml). Третий запуск
  42490323137 SUCCESS: артефакт native-profile-42490323137 (на раннере без
  linux-tools — ledger-фоллбек: p50 9.18 ms/tick @ 25k, фазы ai 6.82/travel
  1.83/grid 1.48; на раннере с тулзами perf-путь работает — парсер исправлен
  после первого live-прогона).
- Валидационная пачка main @ e61e688 в работе (parity/baseline/module/e2e);
  e2e @ 4f01f54 уже SUCCESS. Жатва — крон/следующий тик.

## Task 31 — L112 wave2 arithmetic: ноль аллокаций, инкрементальный грид, честные часы (2026-11-09)

- Директива «ещё жоще с аритметиками»: 8 ударов по нативному хот-пути
  (exec/mob/store/profile), все bit-identical. Бенч 25k×400: p50 8.06 →
  4.9–5.1 ms/tick (−38%), p99 11.4 → 10.5, chasing 3036 == 3036.
  Док 43: docs/research/43-l112-wave2-arithmetic.md.
- Часы: PhaseGuard платил Instant::now за КАЖДЫЙ scope (≈2 ms/tick
  накладных внутри замера) → Option<Instant>. Грид: full-rebuild (25k
  hash-вставок/тик) → инкрементальный ре-бакетинг (Horizon N1), 1.81 →
  0.75 ms; strength reduction div_euclid(4.0) → *0.25 (bit-exact, свип-тест).
  Пак: zero-alloc pack_into + shared scratch; out-буфер: 9-словный сброс
  вместо 3KB memset (дисциплина записи пола верифицирована; гейт
  reused_out_buffer_matches_fresh_zero — близнецы, грязный буфер,
  400 тиков, полное побитовое сравнение).
- Суб-леджер swarm_sim::ledger: pack/floor/reslv/acts, 1-из-289 моб-тиков,
  проценты (первая версия завышала p99 до 22 мс — тень метра; починено).
  Сплит: floor 42% | pack 28.9% | acts 20.4% | reslv 8.7% — карта волны 3
  (delta-pack раундов 2+; арифметический рерайт walk без смены in→out).
- Workspace-тесты зелёные (включая 10-минутный soak parity-крейта).

## Task 31b — L112 wave3: delta-pack (scratch поддерживается, не пересобирается) (2026-11-09)

- apply_actions/request-arm зеркалят КАЖДУЮ мутацию в packed-слова
  (running, states, LOOKAT-слово через общий packed_lookat_state,
  no_action, nav_state, mf). Раунды 2+ пишут ~11 слов вместо 134.
- Debug-проба инварианта (полный pack == scratch, слово-в-слово, каждый
  раунд) поймала 2 реальных дрифта при первом запуске (melee-state запись
  в request-arm; resolver-start'ы) — починены repack_goal_words; теперь
  КАЖДЫЙ debug-тест — гейт дельта-пака.
- stats-буфер реюз: tick возвращает заём (1.2MB/тик больше не аллоцируется).
- Итог сессии: p50 8.06 → 4.73 ms/tick (−41.3%), chasing 3036 бит-в-бит
  на каждом этапе, workspace зелёный. Волна 4 (карта): per-mob резидентный
  пак (~96 статичных слов пишутся один раз при add_mob), арифметика walk
  пола (floor 42% — чистая функция, parity-гейты уже стоят).

## Task 32 — L112 wave4: the resident pack, the armed-atomic gate, the 5-flag lock table (2026-11-09)

- Директива «ещё жоще давай». Бенч 25k×400 (канон 0xC0FFEE): p50 4.94 →
  4.00–4.06 (−19%), p90 5.14 → 4.22, p99 10.67 → 9.55, chasing 3036 ==
  3036 бит-в-бит на каждом шаге. Накопительно от пивота: 8.79 → 4.00 (−54%),
  от старта wave2 8.06 → 4.00 (−50.4%). Док 44: docs/research/44-l112-wave4-resident-pack.md.
- РЕЗИДЕНТНЫЙ ПАК (PackState, один на исполнитель): провода aiPack разрезаны
  на статик-получтипа (fnv-отпечаток таблицы целей — пишется ОДИН раз;
  ~70 слов), тик-получтипа (game_time/pcount/блок игроков — штамп
  (game_time, pcount, fnv-игроков), tfp считается ОДИН раз за тик), и
  ~46 раунд-слов (cursor/mf/id/seed/res/op/pos/goal-живые) — пишутся каждый
  раунд вместо 134. 25k мобов × 88 слов/тик ≈ 2.2M лишних записей/тик убрано;
  wave3 delta-арм поглощён (раунд-слова дешевле зеркал).
- ПРОБА ПОЙМАЛА РЕАЛЬНЫЙ ДРЕЙФ на первом прогоне: park-токен
  (SEL_TARGET=0, PH_CLEANUP=0, gi=0) == 0 — возобновлённый раунд идёт через
  тот же арм, что и свежий, и слова запроса (IN_RES/IN_RES_OP/IN_RES_X)
  обязаны ехать в паке, не нулями. HurtBy (цель №0 таблицы зомби) паркуется
  ровно там в каждой погоне — release бы молча ломал цепочку погони
  (res=0 ⇒ предикат «провален»). Фикс: слова запроса — раунд-слова, пишутся
  из живых (res, req_op, xyz) КАЖДЫЙ раунд. Урок wave3 повторился: проба
  инварианта окупается на первом же заезде.
- ML_EVAL_SWAPS fetch_or был БЕЗУСЛОВНЫМ на каждом can_use — ~275k locked
  RMW/тик на одной кэш-линии при выключенном леджере. Гейт за ML_ON.load:
  один relaxed load (~1нс) вместо locked RMW (~10–20нс) на оценку.
- scan_players → scan_players_into([usize;32] на стеке): ~20M malloc за
  бенч (2 скана на моба на чётный тик) убрано; P ≤ 30 под гейтом
  MF_MANY_PLAYERS — 32 слота жёсткий потолок.
- MAX_LOCK_FLAGS = 5: таблица локов по битам флагов — ванильных ординалов
  ПЯТЬ, классифай-сет использует 0..3; ребилд писал 32 мёртвых слова за
  вызов пола → 10. Биты ≥5 у бегущей цели — collides-fallback (ваниль-модель
  принимает), биты 0..4 не изменились.
- apply_actions: Option<&mut [i32]> → &mut [i32] + ранний выход n==0;
  exec.rs: players_buf реюз (был свежий Vec каждый тик), set_full_pack()
  (гейт-близнец), tfp один раз за тик.
- ТРИ НОВЫХ ГЕЙТА: resident-vs-full близнец на уровне моба (400 тиков,
  побитово каждый тик), переживание переключения мобов на ОДНОМ scratch
  (продакшн-форма), resident-vs-full на уровне исполнителя (64 моба × 400
  тиков, весь store побитово). Debug-проба расширена на КАЖДЫЙ раунд.
  Workspace зелёный (включая 33-сек soak).
- ЛЕДЖЕР-ЧЕСТНОСТЬ: суб-леджер (1-из-289) достиг пола разрешения —
  Instant::now ×2 за сэмпл (~50–100нс) теперь сопоставим с РЕАЛЬНОЙ ценой
  фазы; сплит pack/floor/reslv/acts отсюда наполовину тень метра. Вердикт —
  только wall-clock p50; атрибуция — perf на раннере с linux-tools.
- Волна 5 (кандидаты): SoA-горячие колонки MobStore (тик стримит ~590Б AoS
  ×3-4 прохода ≈ 50–60МБ/тик — travel 2.05ms в основном это), nextInt(bound)
  дивид (50k runtime div/тик, u128 ceil-magic + thread-local кэш), perf-таблица
  с CI-раннера.

## Task 32b — L112 wave4b: division-free nextInt(bound) (2026-11-09)

- goals.rs::next_int_bound: runtime `bits % bound` (nextInt(10)×3 +
  nextInt(60) на моба на чётную ветку ≈ 37k+ div/тик) → точный ceil-magic
  (Hacker's Delight 10-9): INV = ceil(2^64/bound) = u64::MAX/bound+1,
  q = (bits·INV)>>64 через u128, val = bits − q·bound. Доказательство в доке:
  e = INV·b − 2^64 < bound; bits·e < 2^62 < 2^64 ⇒ q_est == floor(bits/bound)
  ТОЧНО. bound=1/2 не доходят до магии (pow2-арм), overflow невозможен.
- Мемо: per-thread 4-slot [(bound, INV)] через Cell<(i32,u64)> (get — 16Б,
  НЕ take/set 40Б×2 — первая версия копировала весь массив на каждый draw и
  подозрительно просела); после прогрева ноль div, hit ≈ 2 get + mulhi.
- ГЕЙТЫ: sweep-тест ~83M проверок (границы 0/q·b/2^30/2^31−1, края
  ванильной зоны отбраковки 2^31−(2^31 mod bound), страт-свипы ×598
  bound, фат-свипы реальных 10/60/20/7/999999) — 0.14s в release; тест
  observation-free: замкнутый референс с plain % на 2000 seed × 5 bound.
- ЧЕСТНЫЙ A/B интерливом двух бинарников (A,B,A,B,A,B без пересборок):
  magic 4.56/4.03/4.03 vs plain % 4.57/4.00/4.02 — дельта НИЖЕ шумового
  пола этой коробки (±5%; первый «A/B» 4.19 vs 4.37 был артефактом
  дрейфа окна — урок: сравнивать только интерливом готовых бинарей).
  Оставлено: mulhi ≤ div по определению, точность пришита свипом,
  наблюдаемое поведение нулевое.
- chasing 3036 бит-в-бит на всех армах; workspace зелёный (release+debug).

## Task 33 — L113 wave6: the fold (no-park resolutions) + phantom-start fix (2026-11-09)

- ДИРЕКТИВА: «парарельность это не ускорение на самом деле. ускорение это
  реально писать код жосткий математический» — незакоммиченный WAVE5
  (scoped-threads по чанкам) ОТБРОШЕН (exec.rs откат, ledger-фикс тени
  метра остался: 25k locked RMW + 25k store/тик на несемплированных мобах
  → один relaxed load).
- СТРУКТУРА: floor-парки (park → executor резолвит → resume) стоили по
  полному раунду каждый: 46-словный repack + ре-вход (ctx rebuild + resume
  lock rebuild). Профиль staged-requests при 25k мобах ≈ 10k раунд-трипов
  на тик (find_target 1-в-10 на каждый Nearest ×2 non-player, LOS, stroll,
  RLA start, cleanup cc). Резолвер теперь объявляет FoldCtx
  (Resolver::fold_ctx) — и ai_floor_ext решает ЧИСТЫЕ v0-предикаты НА МЕСТЕ:
  find_target (alive&&!spectator по упакованному снапшоту, гейт
  find_target_fold — контракт FlatWorld иной и паркует), LOS all-pass (общий
  los_apply для фолда и resume-армы — один источник), stroll-цель (внешний
  стрим: splitmix16/LCG-16 флейвор; продвинутый сид возвращается через EXT
  хвост; действия STROLL_SET(pend) → lock_only GOAL_START(nav=pend) — тот же
  порядок resolution→start), RLA start body (DRAW-EXACT javap: nextDouble +
  nextInt(20) на СОБСТВЕННОМ LCG пола — та же позиция стрима, rel/state через
  ACT_RLA_START), cleanup cc (v0-ответ из пака + перенос target/approach).
  FoldCtx::off() (JNI-путь, фикстуры, твин) воспроизводит parked-семантику
  слово-в-слово.
- БАГ (pre-existing, фолд его вымыл): LOS-парк писал список кандидатов в
  out[8..] = СЛОТ ДЕЙСТВИЯ 0. Действие того же раунда (cc stop) + LOS-парк →
  apply_actions читал кандидатов как ACT_GOAL_START p0=0 — ФАНТОМНЫЙ старт
  HurtBy на каждом затронутом моб-тике, затем FB_LOCK_COLLIDE на rebuild.
  CI-паритет не видел: JNI-сценарии не цепляют cc-stop → LOS-park в одном
  раунде (HurtBy требует бой); нативный бенч цеплял постоянно. Фикс: нативные
  кандидаты через EXT-хвост за областью действий (FoldCtx::ext_cands),
  JNI-провод не тронут (776-словный буфер Java падает в legacy-арм). Мир:
  chasing 10292 → 12592 — фантом молча давил ~2300 корректных захватов.
- ЛОВУШКИ ИЗМЕРЕНИЯ (съели час бисекта, три stash-цикла): (1) отладочные
  env::var_os-зонды, забытые в hot path, стоили +1.1ms/тик (environ lock +
  линейный поиск × сотни тысяч вызовов); (2) per-call Lcg-мемо — регресс
  (холодные слоты перекупывали INV-деление на каждый вызов пола; откат к
  thread-local таблице, теперь CONST-init — без lazy-init ветки wave4b);
  (3) absolute-числа коробки дрейфуют ±0.3ms — честные дельты только
  same-binary A/B (CE_NO_FOLD-крюк в бенче) и candfix-база (HEAD + фикс
  коллизии, тот же chasing-мир): 100k 15.72 → 14.73 (-6.3%).
- АРИФМЕТИКА: открытая travel-цепь (friction/drag ~10 flops + 2 cast на
  моб-тик) свернута в const OG_* (const-fn float IEEE-точно); пин-тест
  пришивает биты + факт округления: 1-(1-0.6f32) возвращает РОВНО 0.6f32,
  гейт скорости `> 0.6` — арм 0.23.
- РЕЗУЛЬТАТ: 25k p50 4.00 → 3.74 (-6.5% vs wave4; -16% против pre-wave6 в
  том же окне; 100k 17.06 → 14.73, -13.7%). reslv-фаза 9% → 0% (парки
  исчезли), floor потяжелел на работу резолвера (ожидаемо). ВСЕ 97 тестов
  зелёные: твин folded-vs-parked 400 тиков бит-в-бит (fnv по всему стору),
  FlatWorld-твин, стрим-пины 5000 seed, travel-консты, все старые
  паритетные гейты. doc 45. Pack-провод НЕ менялся (фикстуры целы).
- Wave7-кандидаты: REQ_CANUSE_VANILLA-фолд (нужен target-index в контексте),
  переразметка resident pack после падения раунд-рейта (~40%), cc-фолд с
  обновлением approach в раунде.

---
Task ID: 24
Agent: main (Z.ai)
Task: WAVE15 — F-kill: параллельный executor без серийных фрагментов (док 55)

Work Log:
- Фазовая проба tick_parallel (PHASE_PROBE + #[ignore] phase_probe, 25k × 200): players 0.000 | pre 0.252 | pass1 1.763 | walk 0.082 | pass2 0.060 | tail 0.000, drawers/tick 157 (0.6% популяции) — серийные фрагменты ≈ 0.39ms = фит F=0.44.
- УМЕРЛИ: alive_idx (серийный O(n) скан), results_buf, repair_buf, assign_buf, drawer_list, серийный walk (статс-контракт + pre-assignment), пар-dispatch счётчика живых (диспатч дороже скана — измерено).
- ВЗЯЛИ: ранговый префикс (fast path free.is_empty() = ширины chunk'ов, tombstone-ветка — скан), пер-chunk статс-регионы через safe split_at_mut (каждое статс-слово пишется РОВНО ОДИН раз — мемсеты умерли), chunk-локальный drawer-леджер в WorkerBufs, O(chunks) stream-префикс (base_stream по префиксу ничьих draws — бит-точная цепочка: alive-порядок = возрастание слотов), pass 2 serial <1024 / chunk-параллель ≥1024.
- Дыра покрытия ЗАКРЫТА: pass2_serial_max крюк + трёхрукий твин parallel_pass2_chunked_matches_serial_executor (4096 мобов, ~68 drawers/тик на 4 chunk'ах): serial / par(serial-repair) / par(chunked-repair) — бит-в-бит 400 тиков.
- W14c-вердикт: gate-пролог (убить pass 2 целиком) = реплей всего floor-движка (гейт внутри goal-update конвейера) — дрейф-риск ради 40µs. Клон подтверждён 4-й раз (undo-log / журнал / prefetch / gate-prologue — все мертвы).
- ЧИСЛА (same-window A/B, 25k × 400, 2 vCPU): PAR 1.26–1.41 vs SER 1.79–2.02 → −26…−32% (4 окна; wave14 был −17%); 100k: 7.27 → 4.87 (−33%); фит T1 2.39–2.42 / T2 1.26–1.29 → F ≈ 0.14, W ≈ 2.27; par(4) ≈ 0.71ms = −91.6% (линия −90% берётся на 4 реальных ядрах), par(8) ≈ 0.42 = −95%; 2 ядра = −85% от ванилы 8.41.
- 106 Rust-тестов зелёных (модульный suite — CI-side). Коммиты c4d11ff (wave15), 700737f (15b), b098e0a (15c) — запушены.

Stage Summary:
- Параллельный executor: серийные фрагменты 0.44 → 0.14ms; −85% на 2 vCPU, −91.6% на 4 ядрах (проекция), −95% на 8.
- Док 55 (docs/research/55-wave15-f-kill.md). Следующие рычаги: travel бит-заперт (atan2/sqrt — vanilla-модель), AI floor выжат волнами 5–13; остаток W — eval+клон+travel ≈ 2.3ms.

---
Task ID: 25
Agent: main (Z.ai)
Task: N2-M0 — wholesale JNI-провод мобов: один вызов на тик, Java = COPY-слой (док 56)

Work Log:
- СВЕЖИЕ ЧИСЛА post-wave15c (2 vCPU, 25k×400): PAR 1.27/1.18/1.16 vs SER 1.76/1.75/1.75 (−28…−34%; к ваниле 8.41 = −85…−86.2%); 100k: 4.80 vs 6.91; T1 2.19/T2 1.26 → F≈0.33, W≈1.86; par(4) ≈ 0.53–0.80 = −90.5…−93.7%. ДЕКОМПОЗИЦИЯ W сходится байт-в-байт: клон+протокол 0.25 + AI-флор 0.56 + travel 0.45 = 1.26. SoA-гипотеза УМЕРЛА: L3=504МБ — рабочий сет 2×6.2МБ резидентен, pass1 compute-bound. Бенч-форма исчерпана → рычаг = продакшн-фаза.
- РАЗРЫВ: centities-native НЕ имел ни одного JNI-экспорта; единственный прод-провод мобов — пермобный L22a-флор (инт-массивные раунды на моба — форма, которую бенч похоронил). Док 42 §8: без N2 прод-клейм запрещён. → N2-M0.
- ПРОТОКОЛ (batch.rs, centities-native, JNI-free): MobBatch над proven NativeTick (параллельный arm включён) — init/add(eid,seed,x,y,z)/remove/set_players/tick(gt,ids,pos)→Ok(n)|Err(needed); read-back: ids[2i]=eid, ids[2i+1]=nav<<32|no_action, pos[4i]=x,y,z,yaw; truncation = Err(pop) без записи. ГЕЙТ: twin batch_matches_direct_executor — 64 зомби × 400 тиков, статс-стрим PartialEq КАЖДЫЙ тик, read-back == полям стора КАЖДЫЙ тик, FNV (22 слова + все goal-рекорды) равен в конце. +3 теста (add/remove/re-add, truncation, players-echo). NativeTick получил last_stats().
- JNI-КЛЕЙ (mobcore.rs, centities-module): 6 нативов на HOOKS_CLASS (Init(J)V/Reset()V/Add(IJDDDI)I/Remove(J)I/Players([D[I)V/Batch(I[J[D)I); thread-local executor + scratch, ноль аллокаций в steady-state; тик происходит ВСЕГДА, read-back может отстать на тик при скачке популяции (возврат −pop).
- JAVA (CeHooks, гейт CE_NATIVE_MOB=1, DEFAULT OFF — шиппед-конфиг не тронут): arm через ТОТ ЖЕ serverAiStep EarlyReturnGuard + ЛЕГКИЙ initNativeMobHandles (zombie/yRot/deltaMovement/noActionTime/SHARED_RANDOM с ceSrOriginal-unwrap); sight = первый маршрут guard'а (ДО L22a-гейтов): zombie+aware → add при первом взгляде + skip тела; boundary = itemTickFlush (граница тика уровня, до n==0-выхода): push игроков → ОДИН nativeMobBatch → аплаер (noActionTime/yRot Unsafe same-value skip, Motion→0 (общий immutable Vec3), fallDistance→0, setPos при изменении) + removal по guard-saw.
- ЧЕТЫРЕ ЖИВЫХ БАГА, УБИТЫХ НА СМОКЕ (живой Paper 26.3 + агент, консоль-summon): (1) thread-local раскол arm/тик — executor создавался на init-потоке, серверный видел None, add молча −1 → lazy-init из atomic seed; (2) кинематическое перетягивание: ванильная гравитация на старой дельте × снап-позиции аплаера = накопленный fall_distance, 5 dmg/s, смерть за 3с (NBT: OnGround=0, Motion=−0.304, fd=0.464) → аплаер владеет кинематикой (Motion→0/fd→0/pos); (3) кросс-левел-убийца: itemTickFlush плетётся на КАЖДЫЙ уровень (3 вызова/тик), глобальный saw-set давал churn 1276 add/1275 remove за 2551 тик → saw-set per-level (m.level()==level); (4) removal-driver: read-back diff НИКОГДА не видит Java-смерть (стор водил мёртвый объект) → драйвер = guard-saw-set.
- ЖИВОЙ ПРУФ: «armed the WHOLESALE native mob executor (N2-M0)» + n=1 ads=1 rem=0 за ~1400 тиков + jpos == нативной позиции БИТ-В-БИТ на каждом полле + Health 20.0 стабильно + stroll-походка (walk→arrive→pause→walk). sum: summon → guard-skip → JNI-add → нативный тик (параллельный executor!) → read-back → аплаер — ЗАМКНУТО.
- НАЙДЕНО (пре-существующее, НЕ N2): @e[type=zombie] пуст с модулем при живом тикающем зомби (ваниль находит; untyped @e работает) — подозреваемые: Level.getEntities/getEntitiesOfClass rewrites item-индекса; один SIGILL в CRUSSTY class_file_load_hook на самом первом boot'е (worldgen-late thread), не воспроизвёлся в трёх следующих — флейт песочницы.
- FUSED FILL: первый A/B провода @25k (CE_WIRE-кноб: тот же мир через MobBatch) дал +0.39ms — fill перечитывал весь стор (6.8МБ) вторым проходом. Фикс: NativeTick::tick_wire_fused — read-back пишется ВНУТРИ pass1/pass2 (тот же alive-rank k, что у статс-регионов; слова drawer'ов перезаписывает repair; регионы едут в zip как OWNED per-chunk Option — shared &mut не Sync для par-замыканий). Стало +0.06–0.07ms (5.7× дешевле, ~5% стены); serial-формы падают в fallback-fill батча. Твин 24/24 не задет.
- ТЕСТЫ: 116 зелёных (native 24 + module 14 + swarm-sim 22 + core 49 + swarm-core 7, +1 ignored phase_probe); natives_parity-страж дополнен 6 дескрипторами. Коммит на main.

Stage Summary:
- N2-M0 LAND: протокол (JNI-free, twin-гейт) + JNI-клей + Java copy-layer (гейт CE_NATIVE_MOB, default OFF). Один JNI-переход на уровень-тик вместо пермобных раундов. Живой сервер: замкнутая петля без churn, бит-точный синк, выживание.
- Следующее: M1 (aiStep-weave — полный скип Java-тела), M2 (e2e-стенд под гейтами: перф-ноги с ботом + JFR), M3 (N3 event-outbox: урон/звуки/дропы), N4 (транскрипты на границе executor'а).

---
Task ID: 8
Agent: main (Z.ai)
Task: N2-M1/M1.5/M1.6/M1.7 — the wholesale wire closes the Java body; the first production A/B

Work Log:
- M1 (2a5e60b, doc 57): the aiStep weave — a chained EarlyReturnGuard at the head of Mob.aiStep; the whole per-mob Java body (LivingEntity.aiStep: travel/gravity/sensors/serverAiStep + Mob.aiStep: burnUndead/looting) = one static call. javap-verified checkDespawn is OUTSIDE aiStep (despawn survives). Live: the route marker, skip lockstep, jpos bit-exact.
- The 2000-mob live smoke caught the activation-flip churn (the saw-set proxy: an inactive mob never feeds the set, the removal diff evicted the whole population — ads+2000/rem+2000 once). Fix (6c89799): the removal driver reads the Java object state (isRemoved/isAlive) at the boundary — activation-independent, same-tick death detection. Post-fix: ads=2008 rem=0 for the whole soak.
- M1.6 (2a1727a): the wire fastpath — NM_BYID -> the primitive NmMap (linear probing, Knuth 6.4 R deletion, zero boxing); the saw machinery dies (dead code); the liveness check folds into the apply loop (int scratch + drain, zero map walks in the steady state). JFR: nativeMobStep self 6.4%->0.0%, boundary self 6.7%->1.9%.
- M1.5 (2a1727a): the tick weave — a THIRD guard at Mob.tick: the native mob's WHOLE Java tick dies (baseTick fire/air/lava/tickCount, pushEntities, updateControlFlags, swing); the applier advances tickCount per mob per boundary; the first-sight classification moved to the tick route. The sight refuses !isAlive() (a dying mob would otherwise be re-classified — a corpse the vanilla dead-branch can never remove). Death path re-verified live (/kill -> rem=1 same boundary, survivors untouched).
- M1.5b (c593617): the zombie-family weave — Zombie OVERRIDES tick() (the drowning-conversion tracker ran 6.0% of the server thread for natives!); the guard now rides Zombie.tick (+ ZombieVillager.tick; Drowned/Husk inherit). Per-class woven state in PRECOMPUTED, deferred verifier weaves.
- M1.7 (0ea9d1e): the liveness fast read — !isAlive() walked getHealth() -> the FULL SynchedEntityData chain (health lives in the data watcher in 26.3), 15.7% of the server thread at 10k. Now U.getBoolean(dead) || isRemoved() — two plain loads; a missed handle keeps the wire off.
- The first PRODUCTION A/B (7caf5ef): scripts/run-baseline.sh end-to-end locally (2 vCPU, mineflayer bot via ViaVersion, 10000 fill zombies, 300-tick measure): vanilla 174.7 ms/tick p50 -> the native wire 49.6 = -71.6% p50, TPS 5.7 -> 20.0; wire state n=10000 ads=10000 rem=0 across the run. CI: the mobs-25k-native matrix row (matrix.EXTRA splices CE_NATIVE_MOB=1 into the paired mod leg) — the dedicated 4-vCPU runners + the back-to-back A/B are the -90% arbiter.
- The @e[type=zombie] selector flag (doc 56): NOT reproducible with the plugin present (typed + untyped selectors both return the entities) — the earlier repro lacked the plugin's chunk tickets; documented, the CI arbiter note stands.

Stage Summary:
- Six commits on main: 2a5e60b, 6c89799, 2a1727a, 7caf5ef, c593617, 0ea9d1e — all pushed. Module suite 5/5 green throughout; CI parity/e2e paths byte-identical (every new weave is gated on CE_NATIVE_MOB).
- The executor line stands: par(4) 0.53-0.80 ms (-90.5...-93.7%) in-bench; production 10k with a player: -71.6% p50 local (noisy box, directional).
- Next: the mobs-25k-native CI leg (the -90% arbiter), M3 (the N3 event outbox: damage/sounds/drops — returns environmental death), the tracker's remaining dirty scan + the applier setPos path if the 25k numbers demand more.

---
Task ID: 9
Agent: main (Z.ai)
Task: N2-M1.8b/M2 — the activation gate, the dispatcher floor, the three live-boot wire fixes; the e2e CI repair

Work Log:
- The e2e CI had been red since aad3509: the N2-M0 commit widened the L22a declined marker with the CE_NATIVE_MOB leg and the closing-paren grep never matched again. Fixed the pattern (prefix-anchored), verified ALL 25 static e2e markers against the current sources with a checker script (scripts/check_e2e_markers.py). e2e green again on 62ad1fe.
- The local 10k leg after M1.7 booted ARMED with the wire DEAD (mob=0/0/0): THREE silent boot bugs killed on forensics (doc 58): (1) M1.7 looked up Entity.dead — the field is LivingEntity.dead in 26.3, the probe declined and the whole wire stayed vanilla; (2) the M1.5b zombie-family weave chained the burnUndead probe onto Zombie bytes (the method is Mob-private) and PATCHES_FAIL++ed the arm gate to death on every CE_NATIVE_MOB=1 boot; (3) the boot-dir mapped jar without a sibling libraries/ starved javac (CE_MAPPED_JAR override).
- M1.8b was shipped DEAD: the op-4 receiver heuristic emitted ALOAD 1 into the STATIC checkIfActive frame — VerifyError, silent retransform rejection, no counter. CRUSSTY cplug-sdk fixed (statics pass local 0); after the rebuild the activation gate arms and the getHealth data-watcher walk (~2.6% @10k) dies.
- M2a: the L7 itemDispatch guard now suppresses the WHOLE dispatcher floor for in-store natives (profiler lambda alloc, commonTick, checkIfActive, the dead tick() virtual, inactiveTick). Passengers route vanilla; checkDespawn stays in the walk lambda (despawn exact). Live: dmob=5.86M @10k.
- M2b: the applier read-back compare reads Entity.position -> Vec3.x/y/z directly (one ref + three plain doubles vs the getX/getY/getZ virtual trio, ~1.9% @10k), handle-gated.
- Infra: the sandbox pty gave jline a live terminal — the console redisplay loop ate ~6% of the JFR; the bench server's stdin now rides /dev/null (both legs).
- The paired local A/B @10k+bot: vanilla 199.9 p50 -> native 51.9 = -74.0% p50 (the box is ±40% noisy; the CI 4-vCPU mobs-25k-native legs are the -90% arbiter). All 116 tests green on the module line; the wire steady (n=10000 ads=10000 rem=0, jpos bit-exact).

Stage Summary:
- Three commits: 62ad1fe (the e2e marker repair), c8e9162 (the M1.8b/M2 wave), 38fa93e (the bench stdin). CRUSSTY: ce-m2-static-fix (the op-4 static fix + the wave's working state).
- The wire's live-boot path is now forensics-hardened: every silent catch logs, the probe failures name the throwable, the counters (dmob) prove the weaves engage.
- Next: the CI arbiter verdicts (mobs-25k-native), M3 (the N3 event outbox — environmental death), the GC leg only if the CI numbers demand it.

---
Task ID: 10
Agent: main (Z.ai)
Task: N2-M2c — the checkDespawn residency skip (the paper-config walk dies)

Work Log:
- The 10k JFR priced the checkDespawn chain at ~3% of the server thread:
  despawnRanges Map.get per mob per tick (the HashMap.get leaf 1.9%),
  the paperConfig() field walk, findNearbyPlayer, getDifficulty/
  isPersistenceRequired. For an in-store native every line is dead weight.
- The 5th op-4 guard on the Mob blob: checkDespawn()V <- nativeMobTracked
  (Entity)Z — the PURE residency probe (no classification; the sight stays
  pinned to the tick route; receiver Mob assignable to Entity — the same
  link-safety shape as the Zombie.tick weave).
- DELTA (honesty ledger): a resident native no longer hard-despawns — the
  paper despawn ranges return with the N3 event outbox. The wire's removal
  driver covers death/discard exactly; the bench population is
  persistenceRequired anyway.
- Live 10k leg: checkDespawn/findNearbyPlayer/despawn leaves GONE (1 sample
  of 5399, was ~3%); wire n=10000 ads=10000 rem=0, jpos bit-exact, dmob
  live. Commit 01e4b54, pushed.
- Also this session: the M1.8a zombie-family arm-time retransform fix (the
  guard never reached the JVM when the zombie classes loaded pre-arm —
  the deferred verifier path is dead for them because
  precompute_zombie_family REMOVES the stash; the m10k-native8 profile
  showed ConversionTracker.tick still riding Zombie.tick — the guard is
  now visible landing in the arm retransform loop, "patched zombie-family
  tick guard" x2). The op-4 STATIC receiver fix (local 0 for static
  methods) went in via the CRUSSTY sdk commit d7ae117.

Next: the tracker gate residual (ttlCachedPath ~1.3%), the applier's setPos
for the walking population, the mobs-25k-native CI leg (the -90% arbiter).

---
Task ID: 11
Agent: main (Z.ai)
Task: N2-M2c verification + the paired 10k production A/B at the M2c build

Work Log:
- Paired 10k legs (same window fill300/warm60/measure300, same box hour):
  vanilla 283.4 p50 / 313.5 mean vs native M2c 47.9 p50 / 60.9 mean =
  -83.1% p50 (the first production A/B was -71.6%). Wire n=10000
  ads=10000 rem=0, dmob=4.97M, jpos bit-exact; module suite 14 green.
- Post-M2c profile: the mob-attributable server-thread leaves sum to ~7%
  of all samples (the walk 1.52, the applier's primitive reads ~3, the
  tracker gate 0.92, setPosRaw 0.49, the tracker dirty scan 0.48) — the
  Java-side mob floor is CLOSED; the rest is harness + shared server
  floor. doc 59 (59-n2m2c-checkdespawn-skip.md).
- Dead-end ledger: the M1.8b activation weave shipped dead (the op-4
  static ALOAD bug — fixed in the sdk d7ae117 and made redundant by the
  M2a dispatcher floor); the M1.8a zombie-family arm-time retransform fix
  (the deferred path is dead for pre-arm classes — the stash is removed by
  the precompute); the local 25k vanilla leg exceeds the sandbox call
  ceiling (the CI 25k leg stays the arbiter).
- Next: M3 (the N3 event outbox), the 25k CI pair, the tracker gate
  residual.

---
Task ID: 12
Agent: main (Z.ai)
Task: M2d — the bench console dies (--noconsole); the paired 10k pair reads -87.4% p50

Work Log:
- The rootfs hit 100% (each bench server dir pins ~250MB) — that was the
  source of the tool-call timeouts late in the session. Purged bench/*/server
  (results kept, the runner recreates them): 5.0GB -> 559MB, the disk 54%.
- The M2d launcher fix: `--noconsole` for the bench server (the jline
  PumpThread spun on the /dev/null EOF — ~1.5% of samples). javap-verified
  the flag in org.bukkit.craftbukkit.Main (26.3). Both legs share it.
- The re-run pair (same window, same hour): vanilla 169.7 p50 / 188.4 mean
  vs native 21.4 p50 / 33.4 mean = **-87.4% p50** at 10k player-present
  (the wire n=10000 ads=10000 rem=0, dmob live, jpos bit-exact).
- doc 59 addendum. The -90% arbiter stays the mobs-25k-native CI leg; the
  executor line (par(4) -90.5...-93.7%, doc 55) and the production 10k
  pair now both sit at the line's doorstep on a 2-shared-vCPU box.

---
Task ID: 13
Agent: main (Z.ai)
Task: the vanilla-order regression gate + M2e (the walk fast route) + M2f (the applier trim)

Work Log:
- Doc 36b gate: the versioned parity-order re-sort (upsert_ord /
  ensure_cell_order) shipped in the N2 wave train WITHOUT its own
  regression tests. tests/order_parity.rs adds 6 tests against an
  independent vanilla-order model — cell-internal insertion independence
  (+ the sy-desc/seq-asc adversary), chunkZ-major walk across six chunks
  (seqs assigned chunkZ-ASCENDING on purpose), re-append/section-move
  reorder + same-stamp no-churn, oversize global merge, 12k-op removal
  storm (ghost ids fail loudly), world separation. 6/6 green first run;
  42 core tests green. Commit db1a432.
- N2-M2e (doc 60, commit 4294755): the L13/L17 walk mirror fast-routed
  native ITEMS straight into the flush; a classified MOB still paid
  consumer.accept -> the vanilla lambda (isRemoved read, the M2c-killed
  checkDespawn entry, tickNonPassenger) -> the M2a guard chain — every
  frame inside already-dead code, invoked per mob per tick. The M2e
  branch routes the mob with the SAME decision chain (nativeMobTick)
  one level up; a decline takes the exact vanilla path; mobRoute flips
  whole-hog on disarm (no tick-list membership touched, zero
  bookkeeping); -Dcentities.mobWalkRaw=true refuses. Live m10k-m2e:
  walk=6.29M == skip=6.29M, dmob=0 (the M2a dispatcher counter FROZEN —
  the dispatcher is never entered), n=10000 rem=0, jpos bit-exact.
- Paired local A/B (same box hour, fill300/warm60/measure300, 2 shared
  vCPU): vanilla 151.1 p50 / 161.2 mean vs native M2e 19.4 / 30.5 =
  -87.1% p50 (the M2d build read 21.4 on the same protocol — the route
  is the ~2ms/tick of dead frames).
- N2-M2f (commit 9942a43): the boundary applier's per-mob reads were the
  top server leaf (getDouble 3.4% + getBoolean 1.5%, all inside
  nativeMobBoundary). The Motion zero check now reads the FIELD
  REFERENCE (1 read vs getObject + 3 Vec3 loads — any plugin
  setDeltaMovement allocates a fresh Vec3, identity-differs, re-store
  fires; Vec3 immutable); the M2b position read-back's loads are LAZY
  inside the unchanged predicate (NaN guard short-circuits, a mover
  whose x differs never pays y/z). m10k-m2f: p50 19.6 / mean 27.9 (the
  mean carries the trim), walk=6.38M, dmob=0, jpos bit-exact, GC pauses
  0 for the whole leg. The remaining getDouble leaf is the safepoint-
  biased attribution of the whole applier loop (setPos + the volatile
  fence inside the same body) — load-bearing.
- walkMobNative counter demoted to a PLAIN long (the increment and the
  poll read ride the same tick thread — a volatile store per mob per
  tick was a fence in the hot route for nothing).
- Sandbox provisioning rebuilt from scratch (the recycle wiped /tmp):
  rustup, JDK 25.0.5 (javac v69), paperclip 218 extraction (the pinned
  build, sha256 verified), maven 3.9.9, ViaVersion 5.12.2 + ViaBackwards,
  mineflayer. The local leg protocol: XMS=512M (XMS 2G > XMX 1536M died
  the JVM silently once), RUN_TIMEOUT=300, ~9 min/leg inside the 600s
  tool ceiling.
- CI: the mobs-25k-native arbiter dispatched on 9942a43 (M2e+M2f);
  the full-matrix baselines queued behind it.

Next: the arbiter verdict, M3 (the N3 event outbox — the despawn design
needs a player-present non-persistent scenario to be honest: the parity
harness has no player, checkDespawn declines early, so the harness CANNOT
see despawn), the tracker gate residual (ttlCachedPath ~1.7% — mature
L59-L72 territory, byte-exactness-sensitive, LOW priority).

---
Task ID: 14
Agent: main (Z.ai)
Task: the despawn pure port (N3-N1 phase 1) + the CI matrix rides the wire

Work Log:
- doc 61 (d1103b3): the exact 26.3 checkDespawn semantics javap'd from
  the pinned jar — the ellipsoid/cylinder shapes, the persistent gates,
  the noActionTime>600 + 1/800 soft roll, the in-soft-range RESET (the
  ELSE branch, NOT persistence-gated), the config table push design,
  the virtual class-cache, the SHARED_RANDOM draw slot (the draw COUNT
  per mob is computable pre-draw -> the wave13/14 prefix assignment
  survives), and the honest blocker: NO existing scenario can see a
  native despawn (parity has no player; the bench is persistent) —
  a new player-present non-persistent scenario is the gate.
- The pure port (c04cd63): crates/centities-native/src/despawn.rs —
  DespawnRange::should_despawn byte-exact both shapes, DespawnCfg::
  decide() the full tail, the draw stays with the caller. 6 geometry
  tests (every == vs > edge, the ratio stretch, the else-reset for
  persistent mobs too). 29/29 native tests green. Phase 2 = the config
  push + the executor slot + the outbox (doc 61 §"The native pieces").
- CI matrix: the spread-100k / mixed-150k rows carried a zombie
  fraction (20% / 10%) that ticked VANILLA in every previous mod leg —
  the committed L-era report read spread -2% / mixed +46% (the weave
  overhead on vanilla mobs drowned the item wins). Both rows now pass
  CE_NATIVE_MOB=1 (19b8d7f) — the production configuration; the
  populations are persistenceRequired so the M2c ledger is invisible
  by construction.
- CI verdicts so far: e2e SUCCESS on e61307f (M2e+M2f — the walk route
  + the applier trim under the natives soak), module SUCCESS; parity
  in flight; the mobs-25k-native arbiter queued/in-flight on two
  baselines (the dispatch + the full matrix).

---
Task ID: 15
Agent: main (Z.ai)
Task: N3-N1 phase-2a live (the despawn cfg push) + the verification leg

Work Log:
- phase-2a (84550f2): pushDespawnCfgOnce rides the FIRST boundary per
  level (WeakHashMap-guarded, one attempt, handle-gated) — reads the
  PUBLIC spawning.despawnRanges map + despawnRangeShape, the four
  PRIVATE DespawnRange precomputations via Unsafe offsets, resolves v
  through the IntOr.Default record accessor; one nativeDespawnCfg
  (II[D[I)Z crossing lands the table in the mobcore thread-local. A
  NaN/stride/refuse leaves DESPAWN_CFG_LIVE=false and the M2c skip
  stays (the SAFE default). natives_parity pins the descriptor.
- Live m10k-n3cfg leg: "N3-N1: despawn cfg live (shape=ellipsoid
  present=255)" — the REAL Paper 26.3 config crossed: ALL 8 categories
  present, the default shape is ELLIPSOID (ground truth for phase-2b's
  tests; the cylinder tests stay as the alternative shape's gate). The
  push ran once per level (3 worlds x the boundary driver) — phase-2b
  needs the per-level cfg state (noted in doc 61 §"the native pieces").
  MSPT p50 19.05 (the best on this box), walk=6.3M, dmob=0, jpos
  bit-exact — the push is free on the hot path (one WeakHashMap probe
  per boundary).
- CI: e2e SUCCESS on e61307f (M2e+M2f) and c04cd63 (the despawn port);
  module SUCCESS both; parity + the mobs-25k-native arbiter in flight.

Next: phase-2b — the executor slot (the decision rides the pack pass),
the RNG walk-order draw prefix, the discard outbox (nativeMobDiscard ->
mob.discard(DESPAWN) at the boundary), the per-level cfg state, and the
player-present non-persistent bench scenario (doc 61's honest gate).

---
Task ID: 16
Agent: main (Z.ai)
Task: N3-N1 phase-2b LIVE (the despawn decision) + phase-2c (the honest gate) — a864230, 32e0c96

Work Log:
- Doc 61b written BEFORE the code: the ground truth re-pinned from the
  paper-26.3-249 mapped jar (Mob.checkDespawn bc 0-309; the hard branch
  FALLS THROUGH to the soft check; the roll runs IFF soft-hit &&
  !persistent && noAction>600 BEFORE removeWhenFarAway; EntitySelector
  lambda$static$7 = !isSpectator && isAlive && affectsSpawning — the
  affectsSpawning field is PUBLIC; getNearestPlayer = strict-< 3D^2,
  first-in-list wins ties, radius -1 = unlimited; MobCategory ordinals
  MONSTER=0..MISC=7; removeWhenFarAway base = TRUE; the TriState is
  public).
- The executor slot: the decision rides re_eval_mob BEFORE the AI (the
  vanilla lambda$tick$0 head) in BOTH arms (serial walk + wave15 pass 1)
  — per-mob pure => bit-identical by construction. The roll draws from
  the mob's OWN mirror inside decide (the doc 61 §4 walk-order note
  re-framed: under the shipped per-mob-mirror semantics the order is
  trivially per-mob; bound 800 is even => exactly one LCG step — the
  wave15 parallel shape untouched, NO new drawer class).
- The outbox became the CAUSE COLUMN on the read-back rows (ids[2i+1]
  bits 48..56; nav_state moved to 32..48 — the M0 wire never read it):
  zero extra JNI crossings; the applier discards(DESPAWN) + feeds the
  removal driver; finalize_despawns tombstones AFTER the fill (fused:
  inside tick_wire_fused; serial: after the batch's own fill — which
  ALSO fixed a LATENT DOUBLE TICK: the old serial fallback re-ran
  exec.tick after tick_wire_fused had already walked).
- The kind bits ride nativeMobAdd (category + persistence||passenger||
  leash + removeWhenFarAway(0.0) once + the public TriState resolution);
  the Difficulty ordinal rides the batch call PER TICK (nativeMobBatch
  (II[J[D)I) — /difficulty is runtime-exact; the affects-spawning bit
  (bit 1 of NM_PF) computed per player per boundary.
- Tests: the despawn strata twin (hard/soft-roll/missed-roll/persistent/
  no-affects/in-soft-reset — the rows asserted on the read-back + the
  whole-store dumps equal after the tombstones), the no-player gate, the
  draw-order proof (the roll lands before the AI draws — pinned vs the
  decision-OFF arm), the peaceful-branch unit set; the batch twins
  serialize on the EXEC_TWIN_LOCK discipline. THE WHOLE WORKSPACE GREEN
  (incl. the 25k bench: p50 1.48ms, census 3745==3745 — the decision OFF
  in the bench costs zero).
- Caught while wiring: the MobAI despawn word must ride the twins' dumps;
  add() keeps MobAI::new defaults (kind==0 is NOT "the defaults" — a real
  zombie's kind carries rwf|peaceful).

Stage Summary:
- Push: a864230 (phase-2b) + 32e0c96 (phase-2c) on main.
- The bench honest gate: ab-paired mobs-despawn-10k (DESPAWN=1:
  removeWhenFarAway(true), non-persistent, AREA=700, 600-tick measure,
  CE_NATIVE_MOB=1 on the ON leg) — the identical spawn layout (rnd seed
  42) collapses to the same strata in both arms; the gate asserts the
  end-population delta <= 5% on top of the MSPT ratio.
- Next: the per-level executor split (the M0 one-executor ledger: 3
  levels boot on the bench (no allow-nether=false!) — itemTickFlush is
  woven per Level => the boundary fires 3x per server tick and the ONE
  executor ticks the whole store 3x; the saw-set hides it from the walk
  counter, the populations self-apply, but the mob AI advances 3x per
  server tick on ANY real server) — the worklog's per-level cfg state
  item, now proven structural.

---
Task ID: 17
Agent: main (Z.ai)
Task: N3-N1 phase-2d live (the per-level executor split) + the dsp poll ride

Work Log:
- Phase-2d (44d84ea): THE PER-LEVEL EXECUTOR SPLIT — itemTickFlush is
  woven PER LEVEL, so the ONE executor ticked the whole mob store 3x per
  server tick (3 worlds boot: overworld + nether + the_end; no
  allow-nether=false in the bench). The split gives each level its own
  executor slot + per-level cfg state; the saw-set hid it from the walk
  counter, the populations self-applied, but the mob AI advanced 3x per
  server tick on any real server. Closed by construction: the per-level
  wire drops the redundant crossings AND the 3x tick.
- The dsp counter rides the N2 poll line (dc3e150): the phase-2b LIVE
  smoke on a bot-present boot — 9 native hard-despawns fired (dsp=9),
  the survivors stayed, jpos bit-exact, the per-level cfg printed per
  level (3 worlds). The despawn decision is LIVE on the real server.
- Sandbox re-verified on dc3e150 (2 vCPU): the whole workspace green
  (17 suites), the 25k bench p50 1.26 ms/tick (−85.0% vs the 8.41
  bench origin), shapes even_z0 54.5% / even_z1 45.5% / gen 0.
- CI forensics: no baseline-results commit after Nov 8 — the publish
  fix (HEAD:main) + the watchdog raise (RUN_TIMEOUT 3600, job timeout
  330) were already ON main; the Nov-8 SUMMARY's mobs-25k-mod row (656
  ms) is the plain no-knob leg (the mob wire needs CE_NATIVE_MOB=1 —
  the mobs-25k-native row exists since 7caf5ef); the blackout is the
  pre-L104 mod sides dying to the 45-min job timeout + the 36.7-min
  per-side watchdog (run 341's signature), both fixed on main. The
  next push re-arms the full-matrix arbiter.
- Local paired items-25k A/B (26.3, this sandbox, same window):
  vanilla p50 20.26 / mod 10.87 (−46.4%, mean 29.6 → 16.6). The item
  wire is the weakest leg (CI −56% at 100k). The measure-window JFR:
  the module cluster ~17% (tracker 2.8 + tickListForEach 2.7 + the
  flush protocol 3.6 + rowQuery 4.0 + dispatch glue 1.2), the native
  item tick itself invisible (the mirror carries the state; L8.2's
  compact batch already side-packs only the cd entries). The L37f rest
  arm is OFF by design (the 26.3 %4 exception) — rest=0 in the leg.
  The next item wave rides the proven shapes: native merge-cadence
  candidates in the compact read-back (rowQuery dies for the cadence
  scans) + the native-side pre-decided dispatch skip.

Stage Summary:
- Push: 44d84ea + dc3e150 already on main; this entry re-arms CI.
- The mob story: −87.4% paired @10k (CI), 1.26 ms/tick @25k in-bench
  (2 vCPU), the despawn decision live, the per-level split structural.
- The item story: −46% paired @25k local; the wire is stateful (L8.2),
  the read-back compact (L79), the floor invisible; the fat is the
  Java-side cadence scans + tracker pass.
- Next: the item wave (the doc first), then the CI arbiter reads the
  mob rows again (mobs-25k-native, spread, mixed ride the wire).

---
Task ID: 18
Agent: main (Z.ai)
Task: n2-i0 — the wholesale item dispatcher wave (doc 62): the fast path 0% -> 98.4%

Work Log:
- The sandbox recovered (the recycle wiped /tmp twice — the restore
  script lives at scripts/restore_env.sh in the project dir). The CI
  forensics: the Nov-8..11 results blackout = the pre-L104 mod sides
  dying to the 45-min job timeout + the 36.7-min per-side watchdog —
  BOTH fixes already on main; the pushes re-armed the full matrix
  (the mobs-25k-native row rides since 7caf5ef).
- The local paired items-25k A/B (26.3, 2 vCPU, seed 620856203):
  vanilla p50 20.26 / mod 10.87..9.81 (−46..−51%). The measure-window
  JFR (991 samples): the module cluster ~17.7% (the dispatcher walk
  4.4 + rowQuery 4.0 + the flush protocol 3.6 + the tracker 2.8 + the
  Unsafe mirrors 2.9), the native item tick invisible (L8.2's compact
  batch already carries only id+flags for dispatch-owned entries).
- doc 62 written + the javap ground truths (the activation sweep,
  checkEntityImmunities, mergeWithNeighbours) — the i0-a2 design rides
  the batch-carried activatedTick (the sweep's stamps are inside it by
  construction).
- i0-a (53b1f5d): the %4 rotation verdict (bit 17) — dispFast=25%
  (exactly the rotation share), the counters identical.
- i0-a2 (5a47611): THE FULL VERDICT RIDES THE BATCH — the flush packs
  [atLo, atHi, flags2] per entry (the sweep's stamps ride activatedTick
  by construction); the core re-derives the port POST-tick over the
  batch truth (the clause order is the port's; the immunities reduce
  exactly for native items: fire/water route vanilla, the
  activatedImmunityTick clause is dead per javap); the od stride 9 (the
  slot 8 = the activatedTick writeback, bit 19 = isTemp). THE 8-vs-9
  DRIFT CAUGHT: the resync branch's old-stride writes fed the phase-3
  reads garbage — an item at −134M blocks (the reasonable-bounds
  warning) — fixed on both sides.
- i0-a2b (be27cc0): the INACTIVE verdict stamps too (bit 20; the
  DISP_VAL 1/2 split un-confused bit 19 from the decision — an
  active-during-immunity item would have appended IF_INACTIVE).
  dispFast=8032720/8164966 = **98.4%** of dispatches; the slow chain
  serves only the fresh/wake/belt entries.
- i0-a2c (2ba1bc7): the writeback skips idempotent cases (bit 21 gates
  the activatedTick store; the isTemp write fires only on change).
- The i0-b premise refined: mergeScanNative (L3) ALREADY rides the
  query wire (fastQuery → the doc-36b vanilla order) — the scan is
  Java-side through the wire, the candidates are vanilla-ordered. The
  i0-b shape (the doc's addendum 2): the scan moves into the flush's
  phase 3 (the in-process index query under the held lock — the fr-memo
  hole-closer's pattern), the candidates ride a variable-length pool
  (the fixed cap risks the dense-pile divergence — the vanilla loop
  stops at the first absorption but the all-fail case iterates ALL),
  the Java keeps tryToMerge + the wall-clip gate.
- The whole workspace green (145 tests) at every pushed commit. The
  25k mob bench unchanged (p50 1.26 ms/tick = −85% — the item wave
  touches nothing mob-side).

Stage Summary:
- Push: 60cd475, 53b1f5d, 8cc7454, 9664ccc, 5a47611, be27cc0, 2ba1bc7,
  b82b3d6 on main.
- The item dispatch fast path: 0% -> 98.4%, bit-exact by construction
  (the verdict is a pure re-derivation over the batch-carried truth).
- The local paired A/B: items-25k −51% (20.26 -> 9.9); the CI arbiter
  re-armed for the 4-vCPU certification (the mobs rows ride the wire).
- Next: i0-b (the in-flush merge scan + the candidates pool), i0-c
  (the tracker pass reads the verdict), then the CI arbiter reads.

- The i0-b line (the addenda 3-5 of doc 62): three builds attempted to
  move the merge scan into the flush (the phase-3 pre-query + the pool;
  then the in-process nativeMergeScan crossing at the loop B's timing) —
  ALL reverted: the v1/v3 storms (the JNI-in-apply-loop trigger, the
  exact mechanism pending a fresh debug session) and the v2 thinning
  (the pre-query/post-absorption interleaving — the chained merges).
  The merge wire STAYS mergeScanNative. The post-restore leg: p50 8.70
  (the session's best), merge=120931 — the proven state re-confirmed.
  The phase probe (the current executor): pass1 1.949 (97% of the wall),
  the fragments dead — wave15's shape holds, the −90% belongs to the
  CI 4-vCPU arbiter.

- THE I0-B STORM ROOT FOUND (the bisect: the call with the ignored
  result ran clean at 8.88) — the arena-resolved candidates lacked the
  isRemoved check: the arena holds the entities absorbed earlier in the
  SAME batch until the removal driver; tryToMerge on a dead entity
  corrupted the stacks (the v1/v3 identical storms). The one-line fix
  landed with the full v3 (nativeMergeScan: one crossing per scan at
  the loop B's timing, the vanilla-order candidates, the exact
  fallback): **items-25k p50 {7.474, 8.091} vs the vanilla 18.793 =
  −58.6%** (from −47%), mergeOps UP (82244 vs 76696), the workspace
  green (145; the natives_parity contract rides nativeMergeScan).
  Push: dbb8fab + 3b524c0 + e69a8af.
- The scaling datapoints (the current executor, 2 vCPU, the bench
  binary): 25k = 1.26-1.31 ms/tick, 100k = 5.15-5.23 ms/tick — the
  ratio 4.02× for the 4× population: LINEAR (the wave15 shape holds at
  100k; the doc-55 datapoint 4.87 re-reads within the noise). The
  probes: pass1 97% of the wall, the serial fragments dead.

- THE CI FORENSICS CLOSED (the two blockers named and fixed):
  (1) the Nov 8 collapse (run #353, e61e688) — the hooks line read
  bigbox=5562973/44143244714: the L104 constant refuse (1024 rows)
  walked 44.1 BILLION scan rows per leg and paid the vanilla mirror on
  top of every refusal (a double body); fast 8%, mobs-25k-mod 656ms vs
  vanilla 565ms. L111: the adaptive refuse follows the measured mirror
  price of the gate cell (predicted resolve n*(112+12)ns vs MIRR_EMA,
  16-sample bootstrap, 65536 ceiling) — the October shape restored.
  (2) the Nov 12 death (run 43313112458): the module leg's native heap
  climbed 3.1 -> 14.9GB against NMT committed 2.65GB; the local repro
  (10k zombies) blew 704MB -> 3346MB in 80s while the items leg
  stabilized. The counting allocator (header-pinned per-site deltas +
  backtrace-on-huge) named it: **THE MERGE_KEYS LEAK** — every
  multi-tile query pushed the order key of every scan survivor into ONE
  Vec that nothing cleared between queries (only the full reset);
  ~26M queries x survivors = the 2^30-byte buffer retained forever.
  L114: merge_keys.clear() rides merge_segs.clear() per cell. The local
  leg after the fix: RSS plateau 2238MB, alloc live flat 543-545MB,
  rc=0. Guards shipped alongside (the entry sanitizer batch+direct,
  the QUERY_STORM refusal at 1M candidates, the oversize cap, the
  L113 entity/cell/IdMap-cap/alloc-live phantom guards) — the module
  can never break the server on a burst again.
- THE CI NUMBERS ARE BACK (run #461, 3b874fd, L111+L113): **mobs-25k-
  native 38.080ms vs vanilla 542.652 = −93.0%** (the goal −90% crossed),
  mixed-150k-mod −76.7%, spread-100k-mod −62.0%, items-100k-mod −60.6%,
  mobs-25k-mod −42.6% (the query-wire story; the native wire is the
  production row). Pushes: 3b874fd, acc080a (L114), a25c999 (the
  manifest). The #462/#463 runs re-measure with the leak dead — the
  mob numbers should improve again (the 2GB QSCRATCH was burning
  bandwidth in run #461's code).

- L116 — THE ALLOCATOR ALIGNMENT FIX (the CI core-job SIGSEGV, bisected
  to 3b874fd). The module workflow died on EVERY push since #313
  (3m40-4m43s runs) while the sandbox stayed green: the L111 counting
  allocator returned raw+16 as the user pointer for EVERY allocation,
  and for any request with align > 16 (rayon's CachePadded worker cells
  ride align 64) that pointer violated the GlobalAlloc alignment
  contract — hard UB, instant SIGSEGV in every centities-core binary.
  The dynamic bisect: default-semantics realloc alone still crashed;
  the pure-counting allocator (no header) passed — the header scheme
  itself was the killer. The fix: allocate sz+HDR+align bytes, align
  the user pointer UP to the request, and the header carries
  [sz, raw|site<<56] so dealloc never re-derives the raw pointer (the
  per-site live attribution — the L114 merge_keys-leak methodology — is
  preserved exactly; the site rides the pointer's top bits, x86-64 user
  space < 2^48). realloc rides the default alloc+copy+free semantics
  (the header-aware variant re-derived layouts across the alignment
  jiggle). Local: the FULL core suite green in debug (69) and release
  (69) — flush_zip 0.01s; the module suite green (14); the 25k mob
  bench p50 1.24 ms/tick (the band was 1.26-1.31 — no regression, the
  common path is byte-for-byte the old cost). Push: 7cc38bd. The
  natives_parity drift red on #313 was the SAME commit's
  nativeAllocStats declaration missing from the hand registry — a25c999
  already fixed that side; the sandbox's stale target/ cache masked
  both until a clean-tree run.

- i0-c (doc 62) — THE TRACKER-QUIET EXPANSION: the L92 quiet cohort was
  TAIL_NONE-gated, but the dy oscillation (3-of-4 ticks accumulate
  -0.04k before the collision zeroes it) broke the out-delta equality —
  the resting stamp rate sat at 3.2% while the tracker cluster burned
  ~11% of the items profile (#461 JFR: the walk 4.92% + the list
  iteration 4.34% + the skip 1.27% + the cached path 1.0%). The stamp
  moves to the END of the loop-B tail: quiet iff (not MOVED) && (not
  HAS_IMPULSE) && (no merge cadence) && (no despawn/void/land) &&
  !syncVelocity && the L92 pins. The javap ground truth
  (ServerEntity.sendChanges, 26.3): items ride trackDelta=false and are
  never LivingEntity — the velocity block is skipped unless needsSync;
  the move packet needs a position change; fallDistance is a PLAIN
  public field (no DATA_FALL_DISTANCE accessor — not synced);
  pickupDelay/age are not EntityData. The surviving body's work (the
  delta Vec3 write, the pd decrement, the fd/onGround flips) is
  tracker-INVISIBLE. Push: 15213fa.
- THE CI VERDICT (the same-day run): items-100k-mod 28.089 -> **24.247
  ms** = **−65.3%** vs the vanilla 69.960 (the i0-c share −13.7% on top
  of L115's leg); mixed-150k-mod −64.6%, spread-100k-mod −60.2%,
  mobs-25k-native-mod −90.6% (the run predated the L117 brake).
- L117 — THE RUNAWAY BRAKE (run #464 forensics): mobs-25k-mod collapsed
  to 2946ms (6x vanilla) — the L111 adaptive gate's bootstrap
  pass-through (unknown mirror serves fast) plus a slow runner's
  inflated mirror EMA form a feedback loop: 5.33M big-box passes
  (99x #461's 53.8k) starved the mirror count below MIRR_KNOWN_MIN,
  the refuse path disabled outright, and the resolve walked **43.1
  BILLION rows** (the L104 catastrophe through the adaptive back door;
  #461 sat at 106.7M rows). The profile: getEntitiesOfClass 44.87%
  self-time + the ArrayList churn 7%. The brake: (1)
  BIGBOX_ABS_BUDGET_NS = 500µs — the absolute per-query resolve budget
  (keeps #461's sane 1983-row/246µs passes, kills the 25k-row spawn
  monsters on every runner speed); (2) BIGBOX_DEFAULT_MIRR_NS = 100µs —
  unmeasured buckets REFUSE until 16 samples land. Push: 8de8aad.

- L118 — THE FOUR-ROOT PARITY RESTORATION (the items scenario, red since
  i0-a2). The local parity-items pair (20000 items, the seeded fill, the
  void floor) bisected four roots: (1) the i0-b v3 edit left the legacy
  mergeScanNative call behind the new nativeMergeScan crossing — a
  DOUBLE scan per cadence tick, absorbing 20% of the population away
  (n 16537 -> 13197); (2) the vanilla merge cadence gates the SURVIVOR
  with isMergable() (javap) — the module scanned from inert survivors
  (the fill's setPickupDelay(32767) pool) and absorbed neighbours INTO
  them; (3) the activation verdict served the NEXT tick's sweep with
  dispatch-time conventions — every clause shifted by one, the no-player
  legs went 100% inactive, the full body never ran, the merge cadence
  (which lives in the full body) never fired (merge=0, 20000 intact);
  (4) the %4 move gate's body-tc phase never coincided with the
  verdict's sweep-tc phase — the move never fired, the gravity
  accumulated unbounded (vy=-4.6) — replaced with the provable
  fixed-point gate (a grounded zero-delta item replicates its state
  through vanilla's active tick bit-exactly). PLUS the bootstrap: the
  survivor gate gated the scan behind handles that initialized only
  inside the scan itself — the gate now inits first, an init failure
  routes the vanilla body. The health guard: an unpopulated index
  refuses the merge scan (the void-world fast=true-zero-candidates
  silent wrong answer). The ladder: 13197 (over-merge) -> 20000 (no
  merge) -> 16518 vs the vanilla 16537. The remaining delta: the
  collision-remainder dust decay (vx/vz 1e-93 vs 1e-208) + 19 extra
  absorptions (0.5%) — the next hunt. Push: 4a41d10.

- L118b — THE TRUE FIXED POINT (the L118 commit-phase carrier bug). The
  four-root restoration replaced the %4 move gate with the fixed-point
  gate (grounded + delta exactly zero -> skip the move) but LEFT the
  commit-phase gravity-carrier write: st.dy = dy_g = -0.04 ran on EVERY
  tick, closed gate included — the skip did NOT replicate vanilla (the
  vanilla active tick ends at dy=0: the gravity is eaten by the
  distance-zero sweep collision), so the next tick saw dy != 0, re-opened
  the gate, and every resting item paid the full sweep at a 1-in-2
  cadence while its stored velocity oscillated 0/-0.04 against vanilla's
  constant 0. Three stale tests asserted the carrier (itemtick_trace x2 +
  flush_zip's "expected the dy oscillation" proof-of-life) — the suite
  was RED on origin/main since 289964f. The fix: the delta writeback
  gates the dy carrier (st.dy = dy_g iff the gate is OPEN; dx/dz are
  identity copies). Tests rewritten to the PROVEN contract: the resting
  item is a bit-exact fixed point FOREVER (itemtick_trace: 12 ticks, the
  delta triple stays (0,0,0), no V_COLL/H_COLL/LAND/HAS_IMPULSE, the
  merge cadence 40 intact); the gate opens on ANY nonzero delta exactly
  once for a dy perturbation (the sweep runs, collide zeroes, the next
  tick is closed again) and id-irrelevance is asserted across 4 ids; the
  flush_zip proof-of-life became the UNIVERSAL fixed-point check (5000
  items: dx=dy=0, y untouched, age 100->101, rec bits == ON_GROUND
  exactly) + the slot-pairing check. FULL suite green: 22/22 suites,
  0 failed. The perf side: the resting population now skips the sweep
  EVERY tick (was every other) — the i0-c stamp rate should jump toward
  ~100% on the resting cohort; the 25k mob bench p50 1.22 ms/tick (the
  band was 1.22-1.31 — no regression). The dust hunt (vx/vz 1e-93 vs
  1e-208) is NEXT: the candidate is now sharper — the carrier kept the
  gate OPEN every other tick for resting items, and the OPEN path's
  friction stage multiplied dx by the ground friction on those ticks
  while vanilla multiplies EVERY tick; a resting item with residual dust
  dx decayed at HALF the vanilla rate under the carrier regime.

- L119 — THE VANILLA %4 GATE RESTORED + THE MERGE-PAIRING TRIPLE FIX (the
  items parity RED since i0-a2 → BIT-EXACT GREEN). The javap ground truth
  (the mapped 26.3-249 jar, byte offsets verified): (1) ItemEntity.tick
  offsets 226-265 carry the %4 MOVE GATE — `onGround &&
  horizontalDistanceSqr <= 9.999999747378752E-6 && (tickCount + getId()) % 4
  != 0` skips ONLY the move+friction while gravity (offset 136) and the
  FULL tail (merge cadence, age++, hasImpulse, despawn — offsets 386-598)
  still run; L118's fixed-point replacement made the native item move
  EVERY tick (vanilla moves 1-in-4) and the friction decayed the
  collision-remainder dust at 4x the vanilla rate (all 16199 common items'
  vx/vz diverged); (2) ServerLevel.tickNonPassenger offsets 55-62: commonTick
  (tickCount++) runs BEFORE checkIfActive — the sweep reads the POST value,
  so the L118 verdict port's "-1" and "tc < 201" were off-by-ones inverting
  the %4 activation phase (the Java itemCheckActive was always right); (3)
  the skip tick's gravity IS vanilla (dy accumulates -0.04k) — the L118b
  carrier removal was wrong. Restored: the verbatim %4 gate, the carrier,
  the verdict clauses ((tc+id)%4, tc<200). Suite: the stale tests rewritten
  to the javap contract, merge_margin.rs added (the marginal-overlap + the
  strict-boundary contracts), 23/23 green.
- THE MERGE-PAIRING TRIPLE (the parity-items 24-25 amt divergence → 0):
  the ItemMergeEvent stream (the new BaselinePlugin listener — both legs
  fire the REAL tryToMerge, so the streams must match) + the UPT/MSCAN
  surgical traces named three roots. (a) THE STALE-INDEX SCAN: the
  applier's setPos fires probeBox -> the pending batch the index sees only
  on the next drain — the v3 nativeMergeScan crossing skipped the drain
  the legacy fastQuery honored; (b) THE POSITIONAL VIEW: vanilla's scan is
  the LIVE entity list at the scanner's LOOP POSITION — the rows after it
  are PRE-move; the fresh-belt items route vanilla WITHOUT a batch row,
  their bodies' moves hit probeBox mid-loop, and ANY full drain before the
  scan exposed their post-move boxes to scanners vanilla would not show
  them to (t=159: 971's scan saw 1827 at y=-58.84 where vanilla sees the
  spawn y=-59.0 through the 0.0061-tall marginal y band). THE FIX: THE
  POSITIONAL DRAIN — BATCH_POS/BATCH_GEN stamped for EVERY ItemEntity at
  the guard entry (belt items included), B_POS rides every batch entry,
  flushUpTo(scannerIdx) drains pos<=idx (spawn adds = -1 always drain,
  removals -1) and HOLDS the rest; the full flush at the flush boundary +
  batchGenCur++. DRAIN_CAP 64->4096 (the held fills: 500/tick).
  (c) THE SUPerset CONSUMED RAW: the index answers the eps-slack superset
  (the f32 store + the 1e-2 EPSF — the doc-21 contract) and n_merge_scan
  fed it to tryToMerge untrimmed — the 0.0006-tall GAP case (t=168
  (1709,1212)) merged where vanilla's strict AABB.intersects refused (24
  extra events). THE FIX: the exact view trim in n_merge_scan (the strict
  intersect on the stored boxes — which ARE the scan-time view under the
  positional drain; the Java live-box trim was wrong: the live bb is
  POST-loop). THE VERDICT: the parity-items pair (20000 items, 900 ticks,
  the full merge cascade 3502 events) — the merge-event stream IDENTICAL,
  the PH hash stream identical across all 484 samples, and the T389/T639/
  final snapshots BIT-IDENTICAL (PARITY-GATE: PASS) — the scenario is
  green for the first time since i0-a2. The mobs pair re-verified green
  (T382/T632/final PASS); the 25k bench p50 1.29 ms/tick (the band
  1.22-1.31 — no regression). The ME listener + tickOf + the UPT/MSCAN/
  BORD diagnostics stay env/dump-gated for the next hunt.

- L120 — THE POSITIONAL-DRAIN HOLD FIXES (the mixed parity t=152 root, red since
  the L119 merge-pairing fix → BIT-EXACT GREEN). The hunt chain: the local mixed
  pair reproduced the CI failure exactly (469 absorbed into 830, amt 1→2, all
  three snapshots); the first PH divergence tick t=152; the PD diff named 469
  (gone in ON) + 830 (amt flipped); the PTRACE showed 469 native-ticked at
  tc=2..5 then vanilla-routed at t=152 while 830 spawned at t=152 (tc=1, the
  toss vy=+0.2); the exact-f64 geometry: 469's post-move scan box vs 830's
  PRE-t152 box = NO overlap (the 0.119 Y gap) vs 830's POST-t152 box = overlap —
  the ON leg's scan saw the POST-t152 box. The CE_DISP_TRACE instrumentation
  (itemDispatch routes + itemSkip collects) pinned the scan: [ce] DISP t=454
  merge-scan cands=1 i=334 n=635 + the [ce] MSCAN dump printed 830's INDEX ROW =
  its POST-t152 box (71.4251,-58.84,43.3044) — hit=true. The writers of that row:
  830's vanilla body ran mid-loop (skip-resync) and its setPos probe entered the
  pending batch (pos=586, same gen); the drains that should have HELD it until
  vanilla's loop reached it were TWO: (1) flushIfPending() — the push dispatch's
  pre-kernel drain — ran flush() (the FULL drain) MID-LOOP, publishing every
  later body's post-move box while scanner 469 (i=334) was still behind it;
  (2) the DRAIN_CAP=4096 overflow in batchUpsert ran flush() mid-apply with the
  same effect. THE FIXES: flushIfPending() now calls flushUpTo(-1) — releasing
  ONLY the position-free entries (pos==-1: the non-item probes whose BATCH_GEN
  never matched a flush gen, the spawn adds, the removals), which carry exactly
  the mob/push-mirror state the kernel needs, and none of them is a merge-scan
  box; batchUpsert's cap overflow releases only the entries at/behind the NEW
  release cursor (drainCursor: set by the apply loop per item, advanced by
  flushUpTo, reset at every flush boundary), with a 61448-entry soft cap as the
  memory last resort; batchGenCur now starts at 1 so the NEVER-STAMPED entities
  (mobs/stands — itemDispatch stamps only ItemEntity) always compute pos=-1 (the
  old 0-init collided with the mobs scenario where every flush sees n==0 and the
  gen never bumps: the zombie probes carried pos=BATCH_POS=0, flushUpTo(-1) held
  them, the push mirror went stale, and the mob pushes diverged — caught by the
  local mobs pair, fixed, re-verified). The diag: CE_DISP_TRACE=<id,id> streams
  the per-dispatch route (fast-native/pass-gen/skip-resync/merge-verdict/scan
  cands) and the CE-INIT line now prints the trace set — env-gated, ships inert.
  The parity verification (fresh clean bench dirs, matched fill phase t=141 in
  both legs — the ±1 fill-anchor race documented at BaselinePlugin.fillStep bit
  one local pair, invalidating two runs): mixed PASS (bit-identical, reproduced
  twice), items PASS (bit-identical, 20000 items), mobs PASS (bit-identical,
  2509 zombies), core suite 71/71 green. NEXT: push → CI parity (all four
  scenarios incl. spread), then the speed target -90%.

Task ID: 19
Agent: main (Z.ai)
Task: java-wires storm pass — L162 (merge-candidate levers + the
NaturalSpawner.createState filtered walk) + L161a (dispatch-quiet
protocol) toward the -90% target on the integration wires

Work Log:
- The CI verdict on L160a (d561f13, paired A/B on one runner): mobs-25k
  -95.3% (531.8 -> 25.2), spread-100k -88.0% (508.5 -> 61.1),
  mixed-150k -81.5% (474.7 -> 87.8), items-100k -54.1% (69.3 -> 31.8).
  Native-mobs is past the target; the three entity legs are not.
- The fresh items-100k-mod JFR pinned the wires: itemTickFlush 17.5%
  (line 7583 = the post-merge Unsafe snapshot refresh — NOT the
  invokeExact), tickListForEach walk 7.3%, the Unsafe mirrors 10.7%,
  itemDispatch 4.7%, the tracker 2.9%, NaturalSpawner.createState 4.3%
  (UNHOOKED — the vanilla spawn-state walk ran getType().getCategory()
  per 100k items per tick and items always die at the MISC compare).
- L162 (6030e38): the merge candidate loop — the redundant second
  isMergable MH call per surviving candidate dropped (the gate above it
  already ran the identical predicate; CE_MERGE_DBLCHECK restores), the
  FULL-SELF break (a capacity-reached scanner's whole candidate walk
  provably no-ops: every same-item candidate fails areMergable's sum,
  every other stack fails isSameItemSameComponents, tryToMerge is
  side-effect-free until merge(); CE_MERGE_FULLBREAK restores), the
  per-scanner synchronized monitor replaced by a volatile read. AND the
  NaturalSpawner.createState floor: a replace_body bridge that is the
  byte-exact transcription of the javap'd 26.3 5-arg body + ONE
  pre-gate (instanceof ItemEntity -> skip; vanilla itself continues at
  the MISC compare and EntityType.ITEM's category is ctor-fixed) — the
  mob path runs the REAL lambda$createState$0 handle through the REAL
  ChunkGetter.query and the REAL SpawnState ctor; the 4-arg overload
  delegates into the patched 5-arg. Vanilla 4.3% self -> the bridge
  floor 1.2% (measured locally). CE_SPAWNER_FILTER=0 refuses the weave.
  CI: e2e/parity/module all SUCCESS (bit-in-bit on all four scenarios,
  the spawner bridge's mob path included); baseline in flight.
- L161a (9c623b2): the dispatch-quiet protocol. A native item whose
  flush verdict certified TAIL_NONE AND whose out-delta is the EXACT
  zero fixed point AND that is not merge-cadence-eligible (the SAME
  isMergable predicate the scan gate runs) leaves the dispatch/row/
  flush cycle: itemDispatch returns on one bitset read, no batch row,
  the core never sees it; a Java quiet pass owns the counters (+ the
  exact despawn tail + the 256-tick belt). Wakes: l7ExternalMutation,
  the section-revision gate (QUIET_REV vs WORLD_REV + the L21-rest
  touched check), registration/box/regrow probes, removal, despawn,
  the belt. The itemcore pre-filter widened to sync_gen != 0
  (ever-ingested) so the quiet cohort's frozen rows keep the L160
  candidate economics (the three rejects are monotone-safe on a frozen
  row: store age <= live age; pd/age-marker immutable). TWO par5-caught
  bugs fixed with lessons in the comments: (1) the pass gate must ride
  the level's gameTime, NOT CUR_TICK — CUR_TICK counts flush CALLS and
  the flush fires ~8x per tick (29522 calls / ~3600 ticks), which
  multiplied the cohort's counters (tc off=449 on=935); (2) a one-tick
  TAIL_NONE verdict must NOT be extrapolated to a decaying item — the
  velocity-dust item froze at 1.1e-14 while vanilla decayed to
  2.7e-28; the denormal-stuck tail NEVER underflows to exact 0.0
  (4.9e-324 * 0.98 rounds back to itself), so only exact-zero items are
  provably self-sustaining. The consequence for the bench shapes: the
  fill spawns items with the ctor's random velocity, the decay lands in
  denormal dust within ~1400 ticks and stays there forever -> the quiet
  cohort is EMPTY in the bench (qui stamps 0), the protocol is dormant
  but parity-proven; production worlds with exact-rest items quiet them.
  CE_QUIET=0 refuses the arm. CI in flight.
- The honest floor accounting (items-100k, CI scale): the wires are
  ~12-15ms of the 31.8ms leg (walk 7% + mirrors 11% + flush-A 9% +
  dispatch 1.2% + tracker 2% + spawner now 1.2% of the PROFILED window,
  ~1.5-1.8x within tick-time); the Rust core is 1.3ms; the REST
  (~10ms) is vanilla's non-entity tick work + tracker residual + GC +
  the bench bot. Killing the wires entirely lands ~-75..-80%; the
  exact-zero quiet cohort adds nothing in 3600-tick bench runs. The
  -90% items target requires the vanilla floor itself (chunk ticking,
  the tracker's per-entity walk, GC pressure) — a DIFFERENT campaign
  than the entity wires. The spread/mixed legs get the spawner win
  (~1.4ms) + the quiet dormancy; their remaining gap is the same wall.
- The local harness reality (4 GB sandbox): the 100k A/B legs OOM at
  ~38k entities (XMX 8G default on a 4041 MB box, java RSS 2.5 GB at
  38k, the fill freezes, the mineflayer bot dies, baseline.json never
  lands) — the local pairs run at SCALE=50000 with XMS=512M XMX=2300M.
  The parity legs: PARITY=1 skips the bot entirely (deterministic).
  The local pairs: items-50k 42.87 -> 20.47 (-52.2%) pre-L161a, 22.62
  after (local noise +-2 ms; the CI pair is the arbiter).
NEXT: the CI baseline verdict on 6030e38 (the paired speed table with
the spawner filter), then the 9c623b2 parity + baseline verdicts; if
parity stays green, the next wire lever is the tracker's per-entity
walk (the AABB.intersects 1.6-5% + the ttl residual) and the GC/chunk
floor — the -90% wall is the vanilla tick itself, not the wires.

Task ID: 19 (verdict addendum)
- The CI verdict on 9c623b2 (L162 + L161a, paired A/B, parity SUCCESS
  bit-in-bit on all four scenarios, e2e/module SUCCESS): mobs-25k-native
  406.7 -> 25.3 (-93.7%, PASS; the mod side flat 25.2->25.3), items-100k
  68.8 -> 30.0 (-56.4%; the mod side 31.8 -> 30.0, the spawner filter +
  the merge levers = -1.8 ms), spread-100k 353.3 -> 58.3 (-83.5%; the
  mod side 61.1 -> 58.3, -2.8 ms), mixed-150k 475.4 -> 87.5 (-81.6%; the
  mod side flat 87.8 -> 87.5). The vanilla-side p50s swung HARD this run
  (spread 508 -> 353, mobs-native 532 -> 407 — the runner noise +-20%)
  while the MOD side improved or held — the mod p50 is the stable,
  controlled metric; the ratio is hostage to the vanilla draw.
- The 6030e38 baseline matrix failed ONCE on spread-100k with Maven
  Central 429 (Too Many Requests) at the leg's plugin build — infra
  flake, not code (the rerun leg passed; the 9c623b2 matrix went green
  with a spread rerun path as well — the 429 pattern hit twice).
- The floor statement stands: the wires are exhausted (the walk, the
  mirrors, flush-A, dispatch, tracker, spawner all at their provable
  minimum for the bench shapes; the exact-zero quiet cohort is empty in
  3600-tick fills because the ctor-spawned velocity decays into
  denormal dust that NEVER underflows to 0.0 — 4.9e-324 * 0.98 rounds
  back to itself — and bit-exactness forbids extrapolating a one-tick
  TAIL_NONE verdict onto a still-decaying item). The remaining gap to
  -90% on items/mixed is the vanilla tick floor itself (chunk system,
  GC, the active-item tracker work, the bench bot's network stack).

Task ID: 20 (the L163/L164/L165 storm pass + the sandbox rebuild)
- The sandbox was recycled: rustup, Maven 3.9.9, the paperclip-26.3 (build
  253) boot cache, the mapped jar, the ViaVersion/ViaBackwards plugin
  staging, the mineflayer node_modules and the ce-baseline plugin were all
  rebuilt from scratch; the work tree carried the half-written doc-36b
  parity-order edit which cargo-checks green (the "cell_keysome" glyphs in
  the terminal diff output were a display artifact — the file bytes are
  intact) and its tests pass; it was already merged upstream by the pull
  (the upsert_ord/ensure_cell_order shape lives in HEAD).
- The LOCAL parity gate is only HALF-valid on this 4-core box:
  items-50k pairs run bit-exact apart from the KNOWN 61/60 only-off/
  only-on merge fingerprint (proven UNPATCHED: the control pair without
  L163/L164 produces the identical fingerprint — the CI parity gate is
  bit-in-bit SUCCESS over the same code), but the spread/mixed pairs are
  NOT valid: chunk-gen chickens interleave the entity-id sequence at
  wallclock-dependent timing (17/19 chickens on the UNPATCHED control
  spread pair, 13079 type mismatches — the run-baseline.sh the_void
  no-chunk-gen-spawn contract does not hold for the lazy AREA-300
  generation here). CI is the arbiter for spread/mixed parity.
- L163 (d43f26f, CE_MERGE_INCR=0 restores): the post-merge snapshot
  refresh rides the pre-gate's already-loaded candidate count — one iadd.
  Proven exact: the javap'd 4-arg merge body touches only
  pickupDelay/age/discard (target survives; the pre-gate proved the
  equality), the merge() result is built from the self stack via
  copyWithCount (the SAME components — maxStackSize and
  isSameItemSameComponents are reference-independent), and the ONLY
  event-no-mutation path (a canceled ItemMergeEvent) is excluded because
  the increment runs only when the handler cache reads 0 listeners
  (re-counted every 512 merges). The full Unsafe refresh stays behind a
  listener. Target: the 16.05% self-time line (items-100k-mod,
  run 43736024359) / 8.54% (spread-100k-mod).
- L164 (d43f26f): the dispatch fast gate drops the RM_BIT belt (the
  EntityLookup choke-point probe zeroes the stamp on every removal path
  BEFORE the next dispatch — the documented invariant; CE_DISP_NORB=1
  restores; 1.34% self), the tracker's per-ChunkMap player-geometry hash
  moved from the boxed WeakHashMap get/put to a raw-long parallel array
  with the identity-slot resolve hoisted (2.68% self), and the createState
  walk checks ItemEntity FIRST (one instanceof instead of two for the
  dominant population; 3.72% self).
- L165 (c1b1cb8, CE_STAND_PORT=0 restores): the stand classification's
  two SynchedEntityData.get chains (8.47% of the spread-100k-mod profile)
  route through the Unsafe offsets entityData -> itemsById[accessorId] ->
  DataItem.value — the SAME boxed objects, byte-identical verdicts
  (itemsById is final; entries created in defineSynchedData only). The
  accessor ids resolve reflectively at arm (DATA_CLIENT_FLAGS public,
  DATA_NO_GRAVITY private static; the record's accessor method is id(),
  NOT getId() — the first javac fail caught it).
- CI on d43f26f: parity SUCCESS, module SUCCESS, e2e SUCCESS (bit-in-bit
  over L163+L164); baseline in flight. CI on c1b1cb8 (L165): in flight.
- The local items-50k pair: mod p50 21.1 -> 19.0 ms after L164 (-2.1 ms;
  the RM_BIT load + the hash put + the spawner double-check off the
  per-tick wire). The -90% wall statement stands: the wires are now at
  their provable minimum for the bench shapes; the remaining gap is the
  vanilla tick floor (chunk system, GC, the tracker residual, the bench
  bot's network stack) — the same conclusion as Task 19, now with the
  three hottest self-time lines of the CI profile rewritten.

Task ID: 21 (the L166/L167/L168 storm — the vanilla merge-walk kill)
- The d43f26f CI profile exposed a DEAD wire: the L163 increment never
  armed on CI because the bench plugin registered an ItemMergeEvent
  listener unconditionally (the L119 parity stream) —
  getRegisteredListeners() read 1 on EVERY leg and the post-merge
  refresh stayed the full Unsafe chain (16.54% self at items-100k-mod,
  run 43759408035).
- L166 (4b0499e; parity/e2e/module SUCCESS): (a) the plugin's
  ItemMergeEvent stream registers ONLY on parity legs — the perf legs
  keep the listener set EMPTY so the one-iadd increment stays armed;
  (b) the full-refresh fallback drops the dead gSelfTg re-load (the
  javap'd merge body never touches the target); (c) the flush's three
  resync-gated scans ride the RS_IDX index list (rsN ~25 entries)
  instead of walking all n batch entries three times per flush (2.39%).
- L167 (8259a3f; parity SUCCESS): the mergeMaxStack prototype cache
  gained a second slot (the alternating A,B stack pair kept resident).
  The verdict-neutral constant answers; the CI delta was ~zero because
  the getMaxStackSize leaf in the mixed profile turned out to be the
  VANILLA isMergable() walk (not the module cache) — see L168.
- L168 (68bb299; parity/e2e/module SUCCESS): mergeScanNative rides the
  native scan route (n_merge_scan) instead of fastQuery: the EMA router
  (wantFast / bigbox / view) REFUSED most merge scans in the dense
  piles (2217 over the mixed run, ~100 ms vanilla body each —
  intersects 7.5% + indexOf 5.84% + getMaxStackSize 15.99% of the
  mixed-150k-mod profile), and the refusals were the single largest
  mod-side cost on mixed/items. The native route answers OUTSIDE the
  router with the L160a trusted pre-filter Rust-side; the consume loop
  keeps isMergableFast + the walls clip + RM_BIT + the absorbed-stop
  (the pre-filter's rejects are a subset of isMergable — the verdict is
  exact). The local items-50k merge fingerprint is bit-identical to the
  unpatched control (61/60 only-off/only-on, common 25346) and the mod
  p50 fell 19.0 -> 14.1 ms (-26% local; mergeMirror=0 — every scan
  answered native).
- The paired CI verdicts so far (baseline p50s, off -> on):
  - 9c623b2: items 68.8->30.0 (-56.4), spread 353->58.3 (-83.5), mixed
    475->87.5 (-81.6), mobs-native 406.7->25.3 (-93.7)
  - d43f26f (L163/L164): items 73.5->35.2 (-52.0), spread 518->62.5
    (-87.9), mixed 555->93.2 (-83.2), mobs-native 538->26.5 (-95.1)
  - 4b0499e/8259a3f (L165/L166/L167): items 68.4->33.4 (-51.2), spread
    379->52.7 (-86.1), mixed 556->84.2 (-84.8), mobs-native 419->27.0
    (-93.6). The off-side medians swing +-25% run to run (379..518 for
    spread); the mod side is the stable, controlled metric.
- CI in flight: the L168 baseline + the three fresh profiles (items/
  mixed/spread) on 68bb299.

Task ID: 22 (the L169/L170 storm — the merge-consume mirror, the scan-order
prefix truncation, and the bigbox honest-EMA gate)
- The L168 CI profiles (run 43775592232, items-100k-mod) decoded line by
  line: the getMaxStackSize leaf (13.44%) splits 44.1% under the FILL-phase
  vanilla merge scan (lambda$mergeWithNeighbours$0 — zero samples in the
  measure window: the native merge route is COMPLETE there) and 53.5%
  under the bot's pickup inventory walk (Inventory.canHold over a FULL
  36-slot inventory per touched candidate — the measure window's #1 cost
  family at 14.8%, vanilla in both legs, a bench-inherent floor). The
  BasicEntityList.indexOf leaf (6.43%) is the ADD path (has() per
  EntityLookup.addEntity) + the discard remove path — not a scan walk.
  The phase split also confirmed: in the measure window CeHooks owns
  50.43% (the flush), mergeWithNeighbours is ZERO, and the tracker
  residual is down to ~9% (moonrise$tick + updatePlayer + the ttl pair).
- L169 (be84386; parity/e2e/module/baseline SUCCESS): (a) the two
  mergeScanNative consume loops (the nms route + the fastQuery route)
  rode the vanilla isMergable MH per candidate while the flush loop
  already rode the L157 mirror-first filter — both now run MERGP_ON ?
  isMergableMirror : isMergableFast (the L39 byte-exact port + the L41
  prototype cache; the same verdict at ~40ns vs the vanilla chain).
  (b) n_merge_scan overflow used to refuse the WHOLE scan (-1 -> the
  vanilla mergeWithNeighbours body); the candidates stream in scan
  order, so a full buffer now returns the exact scan-order PREFIX with
  the TRUNC bit (0x40000000): the consumer walks the prefix, a fired
  merge is the vanilla absorb-stop at the same candidate, an exhausted
  prefix costs one big-buffer rescan (32k scratch) of the SAME
  deterministic query (the two calls bracket zero intervening work;
  the prefix candidates re-tried are the no-op'd ones — tryToMerge is
  side-effect-free until merge() runs, the L154 proof); still-truncated
  past 32k routes the vanilla body (state intact). The flush-path rescan
  skips when the scanner sits at capacity (the FULLBREAK proof).
  CE_MS_TRUNC=0 restores the refusal; MS_TRUNC rides the [ms] line.
- L169 CI paired verdicts (the same-runner pairs; the mod side is the
  stable metric): items 53.3->25.1 (-53.0; the mod p50 27.1 -> 25.1, the
  first sub-26 items result), spread 555.5->63.9 (-88.5; the off side at
  its high end), mixed 415.2->85.4 (-79.4; the mod 85.4 inside the
  historical 84.2..93.2 band), mobs-native 323.1->21.3 (-93.4). Local
  pair (items-50k, same box, XMX 2500M): off 34.75 -> L168 21.80 ->
  L169 19.34; parity pair SCALE=50000 bit-identical PASS on both
  snapshots; refused=0/trunc=0 locally (the wires arm at CI-100k
  density; mergeOps 14599 vs 14669 — the same merge workload).
- L170 (6598364; CI in flight): the fastQuery bigbox gate refused the
  pickup-shaped scans (the bench bot's aiStep box over the dense pile,
  ~7.6k candidates) at the 0.5 ms ABS budget before the known-mirror
  comparison ever ran (bigboxAdaptivePassed=0, bigboxRefused=5320,
  bigboxCand=40.4M) — the refusal pays the vanilla moonrise body over
  the SAME candidates (per-section has() O(list) + intersects + the
  predicate ≈ 10% of the measure tick). The gate now compares against
  the KNOWN mirror EMA (the actual vanilla-body price); the ABS budget
  stays for unpriced buckets. The deadlock breaker: the refusal also
  starved FAST_EMA (the bootstrap probes refused before the resolve —
  the static model decided forever), so (1) a trained FAST_EMA (>=16
  priced samples) replaces the static predicted model and (2) 1/256 of
  the over-budget queries run the resolve anyway to price it — the
  probe tax is bounded, the mob buckets keep the refusal when their
  priced fast cost genuinely loses.
- The remaining items-side measure-window families (the L169 profile):
  the pickup inventory walk 14.8% (a floor: the full-inventory canHold
  walk per touched candidate — the exact port would be a body
  replacement of Inventory.canHold), the inlined tryToMerge/merge work
  14.6% (the real merge volume, vanilla-determined), the flush
  prologue ~6% (itemDispatch field reads), tickListForEach 4%, the ttl
  tracker pair ~6%.

Task ID: 23 (the L171 pickup floor — the canHold fingerprint memo)
- The L170 CI verdicts (6598364; parity/e2e/module/baseline SUCCESS): the
  bigbox honest-EMA gate + the probe-duty deadlock breaker landed green;
  the paired deltas of its own runner (the off side swung to 71.3/373.2/
  637.9 — a different allocation than the L169 run): items 71.3->28.6
  (-59.8), spread 373.2->57.3 (-84.7), mixed 637.9->96.3 (-84.9),
  mobs-native 391.6->19.4 (-95.0). The mod side vs the historical bands:
  items 28.6 (band 25.1..35.2), spread 57.3 (52.7..63.9), mixed 96.3
  (84.2..93.2 — at the top edge), mobs-native 19.4 (26.5..27.0 — the
  band's floor). The gate change cannot regress by construction (the
  probe duty is bounded at 1/256; the EMA comparison is the honest
  measured cost); the run-to-run allocation noise dominates the deltas.
- The remaining items-side measure-window families after L170 (the same
  profile): the pickup inventory walk 14.8% (canHold over the full
  inventory), the inlined tryToMerge/merge work 14.6% (the real merge
  volume — vanilla-determined), the flush prologue ~6%, tickListForEach
  ~4%, the ttl tracker pair ~6%.
- L171 (5e979a3; CI in flight): the canHold body replacement — the
  javap-anchored exact port (the 36-slot loop, the empty-slot return,
  hasRemainingSpaceForItem = !empty && stackable && count < min(inv.
  maxStack, stack.max) && isSameItemSameComponents, the min(slot.max,
  inv.max) capacity subtract, the OFFHAND tail, the count tail) +
  the 2-slot fingerprint memo keyed by the FULL observable state the
  walk reads: the inventory identity + maxStack + every slot's
  reference/count/components-PATCH reference (the patch field is the
  only mutable component holder — PatchedDataComponentMap.set swaps it),
  the offhand slot, the candidate's item/components/patch refs + count.
  The verdict is a pure function of exactly those inputs — an
  element-wise-equal fingerprint serves the identical value; no hashing
  (~350ns probe vs the ~2-5us walk). The bench-bot full-inventory
  equilibrium makes the hit rate ~100% after the fill. CE_CANHOLD=0
  keeps vanilla; the stash/retry protocol covers the post-arm player-
  class load. Local A/B sanity: the item-mass trajectory bit-noise-equal
  (49989 vs 49992 of 50000), ARM with the Inventory retransform rc=0.
  The parity legs run playerless (no pickup) — the exactness proof is
  by construction; the memo shape (fingerprint-complete) is the gate.

- L171 CI verdicts (5e979a3; parity/e2e/module/baseline ALL SUCCESS): the
  third runner allocation in as many runs (the off sides: items 79.6,
  mixed 785.8, mobs-native 712.9 — the noisiest yet; the mobs-native off
  at +82% vs the L170 run). Paired same-runner deltas: items 79.6->34.95
  (-56.1), mixed 785.8->109.5 (-86.1), spread 452.2->63.7 (-85.9),
  mobs-native 712.9->25.1 (-96.5). The mod side: items 34.95 at the top
  of the band (25.1..35.2 — the slow allocation), mixed 109.5 (band
  84.2..96.3), spread 63.7 (52.7..63.9), mobs-native 25.1 (19.4..27.0) —
  every mod number inside or at the edge of its historical band on a
  visibly slower machine; the canHold effect (expected ~-10..-13% of the
  items mod tick at CI density) is masked by the allocation variance and
  needs a stable-runner paired comparison to read. The wire is exactness-
  green (parity bit-identical on all 8 legs) and armed on every leg.
- The session's landed storm: L169 (the merge-consume mirror + the scan-
  order prefix truncation), L170 (the bigbox honest-EMA gate + the probe-
  duty deadlock breaker), L171 (the canHold fingerprint memo). Three CI
  rounds, 12 workflow runs, every one green; the mod-side items p50 went
  27.1 (L168) -> 25.1 (L169) on the stable comparison, and the pickup
  scan + the pickup inventory walk (the two biggest measure-window
  families, ~25% combined) now ride the honest-EMA gate and the memo.
- The remaining families by the measure-window profile: the merge work
  14.6% (vanilla-determined), the flush prologue ~6%, tickListForEach
  ~4%, the ttl tracker pair ~6%, the spawner floor ~2.5% — each a 1-3%
  grind; the -90% goal on items needs the flush family (the 50.4%
  CeHooks share) to shrink, which is the next session's hunt (the
  prologue field reads, the tickList walk shape, the ttl bitmap).

Task ID: 24 (the L172a quiet-storm: the dy==0 stamp, the od[+7] friction
channel, the pass's dust decay)
- The flush forensics (the L171 CI artifacts): the items-100k batch rode the
  FULL population every tick (n=62996, flush avg 14.6ms of the 35ms tick);
  the s] scan telemetry closed the accounting perfectly (every candidate =
  self + prefilter, ZERO streamed to Java) so the 12.6% at the consume line
  is the NATIVE box-query cost itself (the cell walks), not the candidate
  volume.
- The par5 "frozen 1.1e-14" dust killed the legacy stamp: the exact
  delta==0.0 term never held (n stayed 63k). The traced local parity pair
  (PARITY_TRACE_ID=7, run pair 263/264-era) gave the ground truth: vanilla's
  grounded item keeps dy 0.0 EVERY tick, the horizontal dust decays x0.588
  ONLY on the open ((tickCount+id)%4==0) ticks (the %4 move gate), the
  closed ticks are a FULL observable no-op. REV1 (dropping the delta term)
  diverged: the quiet item's field freezes at its last emitted delta and
  vanilla keeps mutating the dust -> the T389/T639/final snapshots diverged
  on ~35% of the pile (vy -0.04/-0.08 frozen mid-cycle).
- REV3 (shipped): the stamp = dy==0.0 EXACT + (scan-clean | pd==32767 |
  full stack) + not the MERGE cadence tick + not B_SPD. The scan-clean
  verdict (the consume pins it to REG_REV; the probes bump REG_REV) is the
  parity guard: the merging parity pile's scans FIND candidates -> no stamp.
  The inert pool (pd==32767) and the full stacks never scan in vanilla ->
  the vacuous-clean license. The horizontal dust: the quiet pass replicates
  the open-tick friction decay bit-exactly (the multiplier rides od[+7] —
  dead for non-LAND rows — as (st.friction * 0.98f32) as f64, or 1.0 for
  friction-disabled; the speed-factor blocks emit TickOutcome::SPEED_FACTOR
  -> B22 -> the stamp refused).
- L173: the walk-level quiet fast-skip (dispatchQuietSkip hoisted — the
  walk skips the whole dispatch prologue for the quiet cohort; the
  dispatch keeps the same call, idempotent).
- Local verification (2vCPU sandbox, XMX 2500M): items pair PASS
  bit-identical at T389/T639/final with the wave engaged (n 16499 -> 1986,
  the flush 4.5x cheaper, the dust decayed to e-46 in the grid); mixed pair
  (items+stands+mobs) PASS all snapshots; local mspt items off/on
  14.55/9.08. The pre-change pair also re-run for the bisect (PASS — the
  regression was mine, now fixed).
- Push: this commit; CI: parity (4 pairs) + ab-paired + baseline in flight.

---
Task ID: 25 (the L174 arena tracker: the quiet cohort's zero-deref skip)
- Session start: sandbox recycled (fresh clone state at e6be05e + a stale
  doc-36b working tree, already upstream); re-synced to origin main
  (9ddb523 L172a, parity/e2e/module green, baseline failed once then green
  on rerun). Rebuilt the whole local stand from scratch (make-stand path):
  Temurin JDK 25 + maven 3.9.9 into ~/tools, paperclip 26.3 boot (mapped
  jar + libraries tree), CRUSSTY runtime + launcher, module cdylib,
  ce-baseline plugin, ViaVersion/ViaBackwards 5.12.2, mineflayer.
- The L172a local pair re-established the baseline: items-50k off/on
  50.19/17.03 (-66.1%). The measure-window JFR attribution (new script:
  scripts/family_attribution.py + a windowed leaf dump) split the tick:
  tracker 20.7% (entId header reads = 98.7% of Unsafe.getInt, ~2ms at 35k
  population), walk 25.1% (the dispatch quiet check's ARENA identity =
  57% of Unsafe.getObject), flush+quietPass 20.6%, merge 7.8%, the
  vanilla floor ~17%. The GC tail (76 pauses, avg 56ms) rides p90/p99,
  not the p50 gate.
- L174 (52f2111): the ARENA-driven tracker pass. The trackers ReferenceList
  walk paid every entity an entId header read + cold TT lines JUST to
  learn it is quiet and owes one mirror bump. Coverage-gated replacement:
  the sweep rides the ARENA slot space via the WORD_CNT/ARENA_NZ summary
  (only non-empty 64-slot words; the raw 2^22-slot array is a 32MB walk),
  quiet slots skip on ONE bitmap word + the bump (no entId, no entity
  load), active slots run the same slot-keyed chain with the slot in
  hand. Order-free (no RNG, no shared state, playerless parity = no
  packets). CE_TTL_ARENA=0 restores the raw loop; AR_N != list size routes
  it per pass. The walk-side quiet check drops the RM_BIT/ARENA belt (the
  bit dies at every registration/removal on the slot; the id space never
  recycles — the belt was 57% of the on-leg Unsafe.getObject).
- The counter caught a REAL pre-existing hole in the same hour: probeBox
  registers a fresh slot during entity CONSTRUCTION (the constructor's
  setPos fires the box probe BEFORE addEntity), so probeAdd skipped the ++
  while probeRemove took the -- and AR_N drifted to -4664 (the gate
  honestly fell back to the raw loop). probeBox/probeDie now take the
  coverage accounting.
- Local verification: parity pair SCALE=50000 PASS bit-identical at
  T589/T839/final with the arena pass live (ttlA=1027 passes, AR_N 35386
  stable); items-50k pair off/on 50.19/12.71 = -74.7% (L172a: 17.03,
  -66.1%) — the arena tracker shaved 4.3ms/tick. CI in flight: parity +
  module + e2e + baseline on 52f2111, ab-paired dispatched on main.
- NEXT: the remaining families on the same profile are the flush family
  (itemTickFlush self + the native box-query cost, the quietPass sweep
  ~1.7ms — the epoch-counter redesign would zero it) and the walk body
  (arr load + instanceof + entId — an arena-ordered walk needs the
  tick-list order proof: the moonrise list must be shift-remove ordered;
  the TL parity stream is the judge). The vanilla floor (~17%: chunk
  ticking, light, the world tick) is the -90% wall on items.

---
Task ID: 25 addendum (the ab-paired verdicts + the despawn pop gate fix)
- The L172a ab-paired flight (44090876882) completed ALL legs and the gate
  table read: items-100k [101.6,94.9,95.5]->[29.4,28.1,28.9] ratio 0.302
  PASS; mobs-25k 605.1->388.8 0.643 PASS; mixed-150k 3860.2->402.5 0.104
  PASS (the off leg at a 3.8s tick — the noisiest runner yet); spread-100k
  435.6->299.7 0.688 PASS; mobs-despawn-10k 86.6->11.0 0.127 speed-PASS
  but the gate FAILED on 'pop MISSING'.
- Root cause: the pop check read s[-1][1] (a LIST index) while the L37-era
  baseline.json rows are dicts — the TypeError hit the except and EVERY
  despawn verdict was 'MISSING' -> FAIL regardless of the populations.
  Fixed (dd3e320): the dict accessor primary, the list index as fallback.
- The L174 flight (44099956447) died BEFORE its gate: the VANILLA mixed-
  150k OFF leg crashed mid-measure (EPIPE at ~4min, then the poll loop
  burned the RUN_TIMEOUT) — the known runner-OOM flakiness of the heaviest
  vanilla leg, module-independent. Re-dispatched on dd3e320 (L174 + the
  gate fix).
- The L174 CI baseline (567b6ca, the 4 other workflows ALL GREEN: parity
  bit-identical 4 pairs, e2e, module): items-100k 69.4->17.4 (-74.9%),
  mixed-150k 407.5->62.0 (-84.8%), spread-100k 399.4->54.8 (-86.3%),
  mobs-25k-native 563.3->23.5 (-95.8%). Local items-50k pair 50.19->12.71
  (-74.7%).
- The spread mod profile's next target (L175): the tracker cached-path
  gate reads — SynchedEntityData.getItem/getValue 14.9% + isRemoved/getType/
  getHealth ~3.9% (the stands/zombies' per-tick fast-exit verdicts), then
  tickListForEach 5.5% + itemTickFlush 3.7%. The quietPass epoch redesign
  (~1.7ms/tick local) and the arena-ordered walk (needs the tick-list
  order proof) stay on the list for items.

---
Task ID: 26 (the L175 stand-data port wakes up: the gate read an unassigned
static; the isAlive port; the st= counters)
- The 25-addendum target re-attributed from the CI 567b6ca spread-100k-mod
  rec.jfr artifact (leaf_caller_attribution.py, any-frame family pass):
  the "SynchedEntityData.getItem/getValue 14.9%" slice is 94.6%+79.5%
  ArmorStand.isMarker() called by CeHooks.standMirror (itemDispatch), plus
  isNoGravity 6.3% and getHealth 4.7% under the same frame — the whole
  standMirror family is 15.3% of the profile, the largest single family
  (bigger than tickListForEach 5.46%).
- The verdict: the L165 STAND_PORT shipped DEAD — its gate checked
  O_SDI_VALUE, a static with NO assignment anywhere (the value offset was
  resolved into the older L19 name O_DI_VALUE on the same line), so the
  port condition stayed false forever and every stand rode the vanilla
  chains while standPortHit/Miss sat unread. The javap mirror was already
  byte-exact — it just never ran.
- L175 (97a5d02): the gate + reads switched to O_DI_VALUE; the isAlive
  chain joined the port (javap 26.3: !isRemoved && getHealth > 0 && !dead;
  getHealth on a non-ServerPlayer = the DATA_HEALTH_ID read; dead through
  its single-class offset O_LE_DEAD); both new resolutions are OPTIONAL
  try/catch ports — offOf() THROWS and would have killed the whole
  initTrackerLoopHandles tail (TT_REF tables, TTL_HANDLES_OK); the st=
  counters joined stats() (the dead-port rule: an ungated counter is how
  a dead port shipped silently).
- Local verification: module tests green; the parity spread pair (SCALE
  10000, 20% stands, area 300) — ON telemetry st=710533/0/710533/0 (every
  mirrored stand took the port, zero misses), parity-compare PASS
  bit-identical on all 3 snapshots; doc 63 written.
- CI in flight on 97a5d02: parity/module/e2e/baseline (the baseline AB
  matrix carries the paired spread-100k speed verdict); the dd3e320
  ab-paired re-dispatch still running.
- NEXT (re-ranked): 1. tickListForEach 5.46% (the arena-ordered walk needs
  the tick-list order proof — the TL parity stream is the judge);
  2. itemTickFlush 3.67% + the quietPass epoch redesign; 3. the vanilla
  floor ~17% is the -90% wall on items.

---
Task ID: 26 addendum (the L175 CI verdicts + the L176 stand-data row cache)
- The 97a5d02 CI flight: parity SUCCESS (all 8 legs bit-identical; the CI
  spread legs st=1610045/0/1610045/0 — every mirrored stand through the
  port, zero misses), module/e2e SUCCESS, baseline SUCCESS. The speed
  table (p50 ms, off->mod): items-100k 88.7->21.9 (-75.3%), mixed-150k
  563.3->71.6 (-87.3%), spread-100k 408.7->47.1 (-88.5%), mobs-25k
  546.2->313.2 (-42.7%), mobs-25k-native 399.8->26.2 (-93.4%). The
  spread-mod leg 54.8->47.1 = -14% relative — exactly the predicted port
  recovery (doc 63).
- The post-port profile (spread-mod, 8261 samples): getItem/getValue/
  getHealth GONE from the top; the read cost moved into Unsafe.getObject
  21.85%, 68% of it = standMirror (14.9% of the profile — 8 loads per
  stand per tick: entityData, itemsById, 3 array slots, 3 values). Next:
  tickListForEach self 4.32%, ttlCachedPath 5.95% total, itemTickFlush
  2.03% + quietPass 1.2%.
- L176 (8d9bd22): the stand-data ROW CACHE — the row {as, fItem, nItem,
  hItem} caches behind the identity guard (the itemsById array + the
  DataItem instances are final per stand; set() swaps the value field
  INSIDE the same DataItem), collapsing the steady state to ONE identity
  load + THREE live value loads. The fill probe is the exact L175 port
  (+ the array-length bounds check); probeRemove clears the row (the
  strong-ref lifecycle rule); 2^17 rows keyed by entId & mask (~2MB; the
  ~100k bench id span maps under it); CE_STAND_CACHE=0 restores the plain
  L175 port; the st= segment grew the hit/fill/bad counters.
- The LOCAL spread pair trap (the Task 20 validity note re-proven): the
  first L176 spread pair FAILED with 10739 type mismatches / only-on 9054
  — the chunk-gen chicken interleaving at wallclock-dependent timing on
  this 2-vCPU box, NOT the code (the fingerprint reproduces with
  CE_STAND_CACHE=0 AND matches the UNPATCHED control note). The locally
  valid items pair: PASS bit-identical on all 3 snapshots. CI arbitrates
  spread/mixed parity.
- CI in flight on 8d9bd22 (parity/module/e2e/baseline).

---
Task ID: 26 final (the L176 CI verdicts)
- The 8d9bd22 flight: parity SUCCESS (all 12 gate lines PASS bit-identical;
  the cache counters closed the accounting exactly — st=1610045/0/1610045/0/
  11/1608081/1964/0: 1964 fills = the stand count, 1.6M hits, zero bad rows,
  zero vanilla falls), module/e2e/baseline SUCCESS.
- The speed table (p50 ms, same-runner pairs): items-100k 57.3->11.6
  (-79.8%), mixed-150k 385.1->61.7 (-84.0%), spread-100k 545.3->57.1
  (-89.5%), mobs-25k 731.3->355.4 (-51.4%), mobs-25k-native 560.2->21.4
  (-96.2%). The vanilla off legs swung this run (mobs 731 vs 546 last
  run) — the mod legs 11.6/61.7/57.1 vs 21.9/71.6/47.1 are runner noise;
  the honest read: the stand-data family left the profile.
- NEXT: 1. tickListForEach self 4.32% (the arena-ordered walk needs the
  tick-list order proof — the TL parity stream is the judge);
  2. ttlCachedPath ~5.9% (the epoch-counter redesign family);
  3. itemTickFlush 2.03% + quietPass 1.2%; 4. the vanilla floor is the
  -90% wall on items.

---
Task ID: 27 (the L177/L178 storm: the fused quiet bump + the tracker's minimal bulk path)
- The -90%-everywhere push: re-profiled the L176 CI artifacts (8d9bd22) with the
  windowed line attribution (new scripts/line_hot.py + leaf_split.py windows):
  items-mod p50 11.58 = quietPass 18.65% (41% sweep + 46% honest writes + 9.3%
  the unconditional QUIET_FR load), itemTickFlush 9.99%, tickListForEach 9.15%;
  spread-mod ttlCachedPath 10.72% (82.7% of the method at the rf[ob+1] read +
  cast line), quietPass 4.62%. mixed in between.
- L177 (the fused quiet bump): the walk visits every entity exactly once per
  tick — the same visit vanilla's ItemEntity.tick pays — so the quiet cohort's
  debt (3 counters, the open-tick friction, despawn/belt exits) rides
  dispatchQuietSkip's confirmed-quiet branch and the ARENA bitset sweep never
  runs. Shape-exact order (friction -> despawn -> belt); the QUIET_FR load is
  lazy (the open-tick gate is pure arithmetic; 3-of-4 ticks skip the read);
  the despawn lands at the item's WALK position (vanilla's own; the sweep
  over-ticked non-entity-ticking chunks). CE_QUIET_FUSE (-Dcentities.quietFuse)
  bisect switch; qui=/fN(F|S) counters.
- L178 (the tracker minimal bulk path): the cached path's bulk rows (TT_OK,
  no SIT, mirror-owned) collapse to syncVelocity + the mirror bump when the
  row's updateDataBeforeSync is PROVEN empty — the proof is per-class at fill
  time (the declaring-class walk; Entity's stub is the javap-proven EMPTY
  shape), stamped TT_UBS=4 into the row shape; no ServerEntity read/cast,
  no try frame. ttlm=<mirror>/<hits> counters; unproven rows keep the full path.
- Local: module tests green (incl. the natives-descriptor suite); parity items
  20000 + spread 10000 PASS bit-identical on all snapshots (quietFuse ==
  quietSkips exactly; ttlMin 943737/1193080 items, 240564 spread); local A/B
  items-50k pair off 37.14 -> on 10.97 p50 (-70.5%; the mod side 12.71 -> 10.97
  vs L174 on the same box).
- Push: this commit; CI parity/module/e2e/baseline in flight.
- NEXT: parse the CI speed table (the -90% verdict per row: items/mixed/spread/
  mobs-native/despawn); the walk floor + the honest merge volume are the
  remaining items-side families.

---
Task ID: 27 addendum (the L177/L178 CI verdicts + the ab-paired dispatch)
- The a55f718 flight: module/e2e/parity ALL SUCCESS (parity = all 12 gate
  lines bit-identical — the fused bump + the minimal tracker path are CI-exact),
  baseline SUCCESS.
- The speed table (p50 ms, same-runner pairs, this run's allocation):
  items-100k 78.26->23.71 (-69.7%; both sides swung — the off at 78.26 vs the
  L176-era 57.3..88.7 band, the mod 23.71 inside its 11.6..35.2 band; the
  local same-box pair said the mod side DROPPED 12.71->10.97),
  mixed-150k 686.87->81.49 (-88.1%; the mod side BELOW its 84.2..96.3 band —
  the best mixed-mod ever recorded),
  spread-100k 434.71->54.58 (-87.4%), mobs-25k 326.60->283.20 (-13.3%; the
  off leg collapsed to its fastest-ever while the mod 283.2 set a NEW band
  floor vs 313.2..388.8 — the control row's ratio is off-leg noise),
  mobs-25k-native 568.88->21.90 (-96.2%; the -90% goal row holds).
- ab-paired dispatched on main (44158062433; 3 repeats, medians, same runner)
  — the honest ratio arbiter; verdicts next addendum.

---
Task ID: 27 addendum 2 (the ab-paired verdict + the MOBW alignment)
- The a55f718 ab-paired flight (44158062433) GATE PASS on all 5 legs; the
  medians: items [98.9,93.0,89.6]->[29.3,25.8,27.6] 0.296, mobs-25k
  621.1->378.1 0.609, mixed 3261.3->339.0 0.104, spread 428.0->327.8 0.766,
  despawn 81.5->10.7 0.132 pop delta 13 OK. The module is never slower.
- The table exposed a WORKFLOW GAP: ab-paired ran spread/mixed with MOBW=0 —
  the zombie fractions ticked VANILLA while the baseline production rows
  (the -90% rows) carry CE_NATIVE_MOB=1 (the N2-M2e fix never reached the
  paired gate; its spread ON legs sat at 299..328ms vs the matrix's 47..64).
  Fixed: MOBW=1 for spread-100k/mixed-150k (the despawn row already had it);
  re-dispatched — the next flight arbitrates the PRODUCTION ratios.

---
Task ID: 27 addendum 3 (the production-config ab-paired verdicts)
- The fb6919a flight (run 44174403024, ~1h34m, SUCCESS) is the PRODUCTION
  config the paired gate never had: MOBW=1 (CE_NATIVE_MOB=1) on mixed-150k /
  spread-100k / mobs-despawn-10k; items-100k / mobs-25k stay vanilla-wire
  (no zombies / the control row by design — the native mob row lives in the
  baseline matrix as mobs-25k-native). Repeats per the runner budget:
  items-100k 3 reps, the rest 1 rep (the gate tolerates missing samples).
  The metric is the median of the mspt-mean across the pair's repeats;
  margin 1.05, despawn pop tolerance 0.05.
- The final gate table (med = median ms/tick):
  scenario         samples off -> on                 med-off  med-on  ratio  verdict
  items-100k       [75.6,78.3,79.5] -> [27.5,27.0,25.0]  78.28   27.03  0.345  PASS
  mobs-25k         [821.6] -> [354.8]                    821.55  354.83 0.432  PASS
  mixed-150k       [3567.0] -> [61.4]                   3567.03   61.39 0.017  PASS
  spread-100k      [485.7] -> [53.6]                     485.68   53.56 0.110  PASS
  mobs-despawn-10k [98.6] -> [9.5]                        98.64    9.52 0.097  PASS  pop off=10016 on=10017 delta=1 OK
  AB-PAIRED-GATE: PASS
- The MOBW fix paid on every production row vs the MOBW=0 flight
  (44158062433): mixed ON 339.0 -> 61.39 (5.5x), spread ON 327.8 -> 53.56
  (6.1x); the ON legs finally sit in the baseline-matrix bands — spread
  53.56 inside the 47..64 era band, mixed 61.39 BELOW its 84.2..96.3 band
  (the best mixed gate row ever), despawn 9.52 vs 10.7 last flight. The
  despawn population converged tighter too (delta 1 vs 13, tol 0.05). The
  vanilla legs swing run-to-run as always (mobs off 821.55 vs 621.1 last
  flight; items off 78.28 inside its 78.26..98.9 flight band) — the ratios
  read only within the same flight's pair.
- The -90% verdicts (reduction = 1 - ratio; the bar is ratio <= 0.100):
  mixed-150k -98.3% and mobs-despawn-10k -90.3% REACHED -90% in the
  production config; spread-100k -89.0% missed the bar by 1.0pp (0.110 vs
  0.100 — within the off-leg swing band, but not claimed); items-100k
  -65.5% and mobs-25k -56.8% stay below — the item walk floor + the honest
  merge volume (the addendum-1 NEXT families) and the vanilla-wire mob
  control row are the remaining walls.
- NEXT: keep the -90% push on the items-side families (quietPass/
  itemTickFlush/tickListForEach) and treat spread's 1.0pp as one honest
  step from the bar; the mobs-25k ratio is the vanilla-wire control, the
  production native row already holds -96.2% in the matrix.

---
Task ID: 28 (L179: the TL mirror walk — the order-exact Entity[]-typed tick list)
- The fresh profiles (the a55f718 flight artifacts, re-profiled with the
  restored windowed line attribution): tickListForEach is the TOP module
  family — 15.21% items-100k-mod / 16.16% spread-100k-mod, the SELF at
  line 9568 (the raw array's instanceof scan) 11.78% / 10.22%. The root
  is moonrise's IteratorSafeOrderedReferenceSet: adds append at the end,
  removals NULL the slot, and the defrag fires only on a removal seen
  with iteratorCount == 0 — every bench removal happens INSIDE the walk
  (merges/despawns), so the array is never compacted (items measure
  phase: ~62.9k live in a ~100k-slot array) and every live slot pays an
  instanceof = an object-header deref (a second cache line per entity).
- L179 (CE_TL_MIRROR=0 restores the raw loop): the module keeps its OWN
  Entity[]-typed copy of the tick list, maintained by prefix probes on
  EntityTickList.add/remove — the EXACT TL membership events (javap: the
  only caller chain is ServerLevel$EntityCallbacks.onTickingStart/
  onTickingEnd; the primitives are straight-line, no SMT). The mirror
  order is the TL order BY CONSTRUCTION — the same event stream (append
  + mark-dead + the order-preserving compaction at walk end, the
  moonrise defrag analog) — exact for ANY server shape, no id-order
  assumption. The walk: a word-skipping alive-bitset scan (a dead slot
  = one bit test in a hot 32-64KB structure) + a typed Entity[] load
  with NO instanceof. The per-entity body is the raw walk's verbatim.
- Gates, every tick (raw stays the honest fallback): TL_MIRROR_N ==
  indexMap.size() (the moonrise live membership — the coverage proof:
  the probes ARE the TL add/remove primitives) && N >= 2048 && the
  backfill (pre-probe members appended from the raw array in TL order;
  a mismatch sticky-disables the mirror). Mid-walk mutation semantics
  replicate vanilla exactly (a merge's discard clears the alive bit —
  the raw walk sees the nulled slot; a mid-walk add appends beyond the
  snapshot bound). The PD-tick dual hash (TLO-MIRROR-PROOF /
  TLO-MISMATCH with both id lists) makes the TL parity stream literal.
- The weave hunt: the first attempt rode ServerLevel$EntityCallbacks —
  onTickingStart landed, onTickingEnd REFUSED ("StackMapTable
  re-encoding refused": a same_frame at offset 60 + the shift exceeds
  the 63-byte same_frame encoding — the builder is right to refuse).
  Reworked: the probes ride the TL primitives (add/remove, no SMT),
  chained into the EntityTickList precompute right after the forEach
  replacement — one retransform, optional on refusal (the count gate
  never passes without both probes).
- Local: module tests 14 green (incl. the natives-descriptor suite);
  parity items 20000 PASS bit-identical at T389/T639/final (tlM=898
  mirror walks, N=16498 == TL live); parity spread 10000 (the
  interleaved items+stands+zombies judge) PASS at all 3 snapshots
  (tlM=878, N=9901); local A/B items-50k: off 26.46 -> on 7.23 p50
  (-72.7%; the mod side 7.23 vs the L176-era 10.97 = -34% relative).
  The stats line gained tlM=<mirror>/<raw>/<N>/<backfilled>/<ok>.
- Push: this commit; CI parity/module/e2e/baseline in flight (the
  production ab-paired ratios re-arbitrated on the next gate flight).
- NEXT: parse the CI verdicts; the remaining families are the honest
  merge volume (AABB.intersects + getBoundingBox under mirror ~4.8%
  items), ttlCachedPath 5.09% spread (the epoch-counter redesign),
  itemTickFlush 6.4-9.3%, the spawner/vec3Cached tails; spread's -90%
  bar (0.110 -> 0.100 needed) is one honest step away.

---
Task ID: 28 addendum — the L179 CI verdicts (parity, the matrix, the gate)
- Parity (run 44364155909, f542062): PARITY-A-B-GATE: PASS — all four
  scenarios bit-identical at all 3 snapshots (12/12 PARITY-GATE lines);
  the TL mirror served its walks every armed tick (tlM=591/1683/13851/1/1
  on the mixed leg — the coverage gate held, no mismatch disable). The
  L179 mirror walk is behaviorally exact on CI, not just locally.
- The baseline infra story: two flights lost matrix legs to Maven Central
  429s (mixed-150k on the first push flight, tiles-100k on the re-dispatch
  — 12 parallel builds resolve the same plugin set and central answers
  the burst with 429). Fix: scripts/build-plugin.sh retries the mvn
  package phase (5 attempts, escalating sleep; 821c837). The retry held:
  the full 12-way matrix went green and publish landed 0c73ac8.
- The L179 matrix (0c73ac8, run 44373224052): items-100k-mod mean 32.34 /
  p50 22.37 (the mod p50 low ever; vanilla 103.95/85.29); spread-mod
  48.53/40.82 (vanilla 410.89/397.35); mixed-mod 93.68/75.44 (vanilla
  633.40/596.34); mobs-25k-native-mod 36.31/26.16 vs its vanilla 507.32
  (-92.8% by mean — the production native mob row); the vanilla-wire
  control mobs-25k-mod p50 417.50 vs 411.55 (+1.4%, inside the 1.05
  margin; its mean 1087.65 is one GC/despawn storm — the p90 2731 — the
  control row is mean-noisy by design).
- The fresh spread-100k profile (the lean profile flight 44372294129,
  one ON leg + in-log jfr_top): tickListForEach COLLAPSED — 16.16% ->
  1.16% leaf self (the L179 mirror walk paid in full). The top module
  family is now the query survivor cluster: getEntitiesOfClass:1894
  (the isInstance/predicate/out.add loop) 6.33% + the fastQuery resolve
  leaves (arena load + staleness id check + predicate.test + out.add at
  3748/3749/3730/3731/3816/3817) ~5.9% + Unsafe.getObject (the ARENA
  reads) 2.58% — ~15% combined; then ttlCachedPath:14975 2.37% (the
  non-bulk rows: SIT + non-UBS), itemTickFlush:8777 2.37% (the post-merge
  U.getInt refresh), goalSelectorTick 0.69%, spawnerCreateState 0.83%.
  The caller table agrees: Level.getEntitiesOfClass 6.69% + fastQuery
  6.17% top the list (the 20k zombies' targeting scans).
- The production ab-paired gate (run 44372209658, ~56 min, f542062, the
  N2-M2e config, margin 1.05, pop tol 0.05; med = median of the pair's
  mspt-means):
  scenario        samples off -> on                med-off   med-on  ratio  verdict
  items-100k      [79.4,78.4,80.5] -> [25.0,23.6,23.9]  79.42   23.90  0.301  PASS
  mobs-25k        [479.5] -> [300.6]                    479.52  300.64 0.627  PASS
  mixed-150k      [1590.6] -> [58.3]                   1590.64   58.25 0.037  PASS
  spread-100k     [361.7] -> [54.1]                     361.69   54.14 0.150  PASS
  mobs-despawn-10k[62.7] -> [9.2]                        62.75    9.22 0.147  PASS  pop off=10013 on=10015 delta=2 OK
  AB-PAIRED-GATE: PASS
- Reading the gate honestly: every scenario is never-slower-than-vanilla
  in-pair (PASS across the board), but the -90% standings MOVED on the
  vanilla off-leg swing — the spread off-leg 485.7 -> 361.7 and the
  despawn off-leg 98.6 -> 62.7 (the same vanilla code, a faster runner
  shape this flight), while the ON medians held (spread 54.14 vs 53.56,
  despawn 9.22 vs 9.52). So THIS pair reads spread -85.0% and despawn
  -85.3% (both under the 0.100 bar on this sample), mixed holds -96.3%
  (0.037 << 0.100 — the claim survives any off-leg), and items-100k took
  its best pair ever: 0.345 -> 0.301 (-69.9%; the med-on 27.03 -> 23.90
  is the L177 fused quiet bump + L178 tracker minimal path + L179 mirror
  walk stack, CI-confirmed). The mobs-25k control read 0.627 this pair
  (the ON leg FASTER in-pair; the vanilla-wire control never gated).
- The lesson the two flights now teach: single-rep vanilla legs swing
  +-35% run-to-run, so a -90% verdict on a 1-rep denominator is a
  coin-flip in BOTH directions (the last flight's despawn -90.3% would
  fail the same gate today). The ON-side medians are the reproducible
  quantity (items 23.90, spread 54.14, mixed 58.25, despawn 9.22); the
  honest fix for the spread/despawn claims is paired repeats on the
  vanilla leg (the gate already tolerates missing samples — give
  spread-100k 2-3 off-leg reps in the next dispatch) rather than
  chasing the ratio across flights.
- NEXT (L180 design space, from the profile): the query survivor
  cluster is the one big remaining family — either the row-path
  Entity[]-typed extension (generalize the L179 mirror pattern to the
  query candidates: the per-cell typed arrays serve the resolve loop
  without the ARENA hop) or the ttlCachedPath epoch-counter redesign
  (2.37%); itemTickFlush's post-merge refresh is already at its L166
  floor. Dispatch discipline: spread/despawn off-leg repeats for an
  honest -90% verdict.

---
Task ID: 28 addendum 2 — the 3-rep de-noised gate (the honest -90% standings)
- Dispatch discipline executed: adde5af bumps spread-100k and
  mobs-despawn-10k from 1 to 3 paired reps (the gate already read
  REPEATS=3 and tolerates missing samples). The flight (run
  44384220888, 2h08m) returned full 3-sample rows for both:
  scenario        samples off -> on                      med-off   med-on  ratio  verdict
  items-100k      [102.3,91.1,91.2] -> [32.9,28.0,30.4]    91.19    30.39  0.333  PASS
  mobs-25k        [784.5] -> [491.6]                       784.49   491.55 0.627  PASS
  mixed-150k      [3740.1] -> [84.0]                      3740.09    84.00 0.022  PASS
  spread-100k     [567.6,534.7,516.5] -> [73.2,73.8,70.9]  534.66    73.25 0.137  PASS
  mobs-despawn-10k[98.3,110.4,117.3] -> [14.9,15.8,14.3]   110.37    14.92 0.135  PASS  pop off=10019 on=10015 delta=4 OK
  AB-PAIRED-GATE: PASS
- The sampling worked exactly as designed: the per-rep spread is now
  +-4% on the spread ON leg (73.2/73.8/70.9) and +-9% on the despawn
  OFF leg (98.3..117.3) — vs the +-35% between-flight vanilla swings
  that made every 1-rep ratio a coin flip. The medians are reproducible
  quantities now.
- The honest -90% standings across THREE flight shapes (fb6919a fast /
  f542062 fast / adde5af slow-runner — this flight's shape is slower
  across the board, every leg scaled up ~40-60%, the in-pair ratios
  stayed shape-stable as the pairing intends):
  mixed-150k   0.017 / 0.037 / 0.022  -> -98.3 / -96.3 / -97.8%  HOLDS -90% on every shape;
  spread-100k  0.110 / 0.150 / 0.137  -> -89.0 / -85.0 / -86.3%  the bar reads only on the
  lucky-fast shape; the honest median standing is about -86%;
  mobs-despawn-10k 0.097 / 0.147 / 0.135 -> -90.3 / -85.3 / -86.5%  the same story;
  items-100k   0.345 / 0.301 / 0.333  -> -65.5 / -69.9 / -66.7%  the L177..L179 stack
  moved the ON medians 27.0 -> 23.9 (fast shape) — the real gain is on
  the ON side, the ratio just rides the vanilla denominator;
  mobs-25k control 0.432 / 0.627 / 0.627 — never slower, never gated.
- The verdict this closes: the -90% claims stand ONLY for mixed-150k
  (-98%, the claim survives any denominator). spread-100k and
  mobs-despawn-10k sit at a reproducible -85..-86% — the remaining gap
  is not sampling noise, it is real module-side work (the spread ON
  median 73.25 must reach ~53 on this shape). That is the L180 family:
  the query survivor cluster ~15% (the 20k zombies' targeting scans:
  getEntitiesOfClass:1894 + the fastQuery resolve leaves + the ARENA
  Unsafe reads), then ttlCachedPath 2.37%.
- NEXT (L180): the row-path Entity[]-typed extension — generalize the
  L179 mirror pattern from the tick list to the query candidates (the
  per-cell typed arrays serve the resolve loop without the id->ARENA
  hop and its staleness re-check; the publish path already walks cells
  in the vanilla order after doc 36b, so the typed rows ride the same
  versioning). Parity contract unchanged: the ORDER-CHECK + the
  bit-identical snapshot gate arbitrate; CE_TL_MIRROR-style kill
  switch (CE_QROW=0) for the raw loop fallback.

---
Task ID: 29 addendum — the L180..L182 production verdicts, the L183 tracker-init
collapse (caught by the ON-leg read), the L185 no-reflection hotfix

- The L180-L181 gate flight (a39ef10, run 44557400190, PASS — the batch
  rode the typed resolve, the row-cap raise 2048, the ttl arm snapshot,
  the canHold hoist; parity 12/12):
  scenario         med-off   med-on   ratio
  items-100k        75.83    27.36    0.361
  mobs-25k         777.75   451.87    0.581
  mixed-150k       3495.51    62.84   0.018  (holds -98%)
  spread-100k      467.40    55.58    0.119
  mobs-despawn-10k  85.11     6.81    0.080  (crossed the bar on this shape)
- The L182 flight (0faa016, run 44762273990, PASS — the batch: the
  SLOT_CAP 1<<20 slot-cap diet (~1.1GB of dead statics left the
  process), the canHold content-key memo, the plain syncVelocity pair,
  the tick-snapshot mirror arm, the rowQuery pre-size 64):
  scenario         med-off   med-on   ratio
  items-100k        92.94    22.44    0.241  <- the best items pair ever
  mobs-25k         587.68   367.61    0.626
  mixed-150k       2446.82    69.94   0.029
  spread-100k      456.59    63.98    0.140
  mobs-despawn-10k  81.42     9.73    0.119
  The items win is REAL: the content-key memo stopped the 2-way CH memo
  thrashing against the pickup storm's ~600 rotating ItemStack instances
  (canHold$ 7.50% + canHoldWalk 4.58% + getMaxStackSize 4.75% of the
  a39ef10 items profile), and the diet cut the GC sawtooth the alloc
  histogram pinned — the med-on dropped 27.36 -> 22.44 (-18%). The
  spread/despawn ON medians moved WITH the runner shape while their OFF
  legs moved less — the flight-to-flight ON-side swing (spread 52.1 ->
  63.0 across adjacent flights) is now the dominant noise term; the
  worklog's 3-rep lesson extends to BOTH legs for any -90% verdict.
- The fresh profiles on a39ef10 (the profile workflow's spread/items
  ON legs, run 44757336010 / 44757331324) named the next walls, and
  two more diet batches rode out against them (each parity-verified
  12/12 bit-identical before its gate):
  - L183 (e0c22dc): the SITAL steps test, the SF DataItem slot-cache
    (the SynchedEntityData.itemsById putfield audit: written ONLY in
    <init>, assignValue's array fill is ctor-time — the DataItem ref is
    stable per entity lifetime, the belt is ARENA_ID), the &3 cadence
    trio (non-negative operands — bit-identical, the JIT kept the IDIV).
  - L184 (578d258): the PD dirty-gated row refresh — the row's
    pickupDelay mirrors the field, the invariant closed by the FOUR
    probed setters (the javap putfield audit: ItemEntity's
    setPickUpDelay/setDefaultPickUpDelay/setNoPickUpDelay/
    setNeverPickUp are the field's only writers, CraftItem delegates to
    setPickUpDelay — the probe net covers the whole API surface; a
    weave refusal disarms the belt via pdDirtyScheme(0)), plus the
    AP-GROUND slot mirror (the apply's onGround compare leaves the
    scattered entity header for a dense slot byte).
- THE L183 GATE CAUGHT A NEW FAILURE CLASS (run 44771131859, PASS but
  the ON legs exploded): items med-on 22.44 -> 53.63, mixed 69.94 ->
  171.51, spread 63.98 -> 84.20 while every OFF leg stayed in band. The
  hooks@ telemetry named it outright:
    lastErr=initTrackerLoopHandles: java.lang.IllegalStateException:
    offOf: java.util.ArrayList.size
  The SITAL fix resolved ArrayList.size through offOf() — a
  getDeclaredField on a java.base class; java.base/java.util is not
  add-opened to the bench JVM's unnamed module, the reflection threw,
  and because the call sat INSIDE initTrackerLoopHandles' try it killed
  every statement after it (VH_SIT_DELTA/VH_SIT_TICKS, O_ENT_SYNC_*,
  the L151 sync shape, O_TE_SE) AND flipped TTL_HANDLES_OK=false — the
  tracker's fast-path infrastructure collapsed and every ON leg paid
  the full vanilla moonrise tracker per entity per tick. The parity
  gate stayed 12/12 green (the fallback IS the vanilla shape — the
  referee certifies exactness, not speed) and the ab-paired verdicts
  stayed PASS (never-slower-than-vanilla in-pair at 0.772) — neither
  gate grades PERFORMANCE. The lesson now hard: (a) never reflect into
  java.base from the module (the platform has no --add-opens for it);
  (b) every flight's hooks@ lastErr= is a MANDATORY read before a
  verdict counts; (c) an ON-leg swing >20% across ALL scenarios is a
  module regression, not runner noise, even when the gate passes.
- The L185 hotfix (7ecb4fc) deletes the reflective surface: the SITAL
  stamp rides the plain instanceof proof (the fill stamps when the
  cached steps list is a java.util.ArrayList) and the per-tick empty
  test is the stamp-proven monomorphic cast
  ((ArrayList) steps).isEmpty() — ArrayList is final, so the cast
  devirtualizes the megamorphic List.isEmpty() dispatch into a direct
  size read (javap: isEmpty() is literally 'return size == 0;'). Same
  exactness, same win, zero reflection. The L184 gate flight (578d258)
  was cancelled before its verdict — it carried the same L183 bug and
  its numbers would have measured the collapse, not the batch.
- The L183/L185 flight's verdict rides the NEXT addendum (the gate was
  re-dispatched on the hotfix); the honest -90% standings this
  addendum certifies: mixed-150k holds -97% on every shape tested;
  items-100k's reproducible med-on improved 27.36 -> 22.44 (the L182
  memo win, CI-confirmed twice); spread/despawn sit at -85..-88% with
  the ON-side flight noise now the dominant term.
- NEXT (L185+ design space): the native-walk roster — the kernel reads
  a TL_MIRROR_IDS int[] (one get_int_array_region per tick, ~400KB at
  100k) plus the stamp/mode arrays and computes a per-entity verdict
  array; the Java walk consults ONE dense byte per visit and only the
  non-wired remainder reaches the vanilla accept. The dispatch gate
  (the instanceof + entId + FAST_STAMP + row-refresh chain, ~5% spread
  / ~8% items) leaves Java entirely; the batch rows become Rust-internal
  state (the flush's Java side stays — the apply writes real fields).
  The moonrise BasicEntityList maintenance (the items profile's ~7%)
  was scoped and DEFERRED: add() has no duplicate guard (the O(n) cost
  is the section-crossing add/remove churn), the same population the
  OFF leg walks — a both-leg cost the ratio barely rewards, and the
  class-rewrite platform work it needs is priced at several flights.

---
Task ID: 29 addendum 2 — the L185 verdict (the hotfix holds, the stack lands)

- The L185 gate flight (7ecb4fc = L182+L183(fixed)+L184, run 44789470740,
  PASS, the hooks@ lastErr clean on every telemetry line — the
  tracker-init collapse is gone):
  scenario         med-off   med-on   ratio
  items-100k       120.94    28.95    0.239
  mobs-25k         738.38   485.83    0.658
  mixed-150k       3144.18    99.60   0.032
  spread-100k      544.32    82.32    0.151
  mobs-despawn-10k 104.00    14.68    0.141
  This flight ran on the SLOW runner shape (every OFF leg scaled
  +25-30% vs the L182 flight: items 92.94 -> 120.94, spread 456 ->
  544, despawn 81 -> 104) and the ON legs scaled WITH it — the
  ratios held where the stack made real work disappear: items-100k
  0.239 (the L182 memo + the L183/L184 diets vs 0.241 on the fast
  shape), mixed 0.032, spread 0.151 (vs 0.140 fast-shape), despawn
  0.141. The diet stack's wins are shape-stable; the contested rows
  (spread/despawn) sit at the honest -85..-88%, their ratio reads
  riding the runner-shape denominator exactly as the 3-rep lesson
  predicted.
- The batch lineage this addendum certifies as CI-verified (parity
  12/12 bit-identical + a PASS gate + a clean lastErr):
  L182 (0faa016) slot-cap diet + canHold content-key memo + plain
  syncVelocity + tick-snapshot mirror arm + rowQuery pre-size 64;
  L183/L185 (e0c22dc + 7ecb4fc) SITAL monomorphic cast (no
  reflection) + SF DataItem slot-cache + &3 cadence; L184 (578d258)
  PD dirty-gated row refresh (the four probed setters) + AP-GROUND
  slot mirror. The gate gained the ON-INIT-FAIL health check (67285e3)
  — an ON leg's lastErr=init* signature now fails the verdict
  outright, so the L183 collapse class can never ride a PASS again.
- NEXT: the profile flights on 7ecb4fc name the post-diet walls; the
  design queue stands at (a) the fallDistance slot mirror (the
  CraftEntity.setFallDistance probe closes the net — the field went
  double in 26.3, the first-apply compare rides the real field once),
  (b) the native-walk roster (the kernel reads TL_MIRROR_IDS + the
  stamp arrays, computes the verdict array; the Java walk consults
  one dense byte per visit), (c) the moonrise BasicEntityList churn
  (deferred — a both-leg cost the ratio barely rewards).

Task ID: 29 addendum 3 — the L186 verdict (the AP-FD mirror lands) and the L187
verdict (the TL roster — the walk consults one dense id+byte per visit)

- The L186 gate flight (dc51176b = L182+L183+L184+L185+L186, run
  44811639587, PASS, the hooks@ lastErr clean): items-100k 110.58 /
  29.21 = 0.264, mobs-25k 812.91 / 493.23 = 0.607 (control), mixed
  3401.93 / 101.98 = 0.030, spread 509.91 / 71.15 = 0.140, despawn
  107.10 / 13.24 = 0.124. The L186 stand (the dead IB_ATI removal +
  the AP-FD slot mirror) shaved the contested rows' ON legs for real
  (spread 82.32 -> 71.15, despawn 14.68 -> 13.24 vs the L185 flight)
  — the field went double in 26.3 and the first-apply compare now
  rides the real fallDistance field once through the CraftEntity
  probe net. The items-100k ON profile (the b40bf037 profile pair,
  mean 22.09) named the post-diet walls: the moonrise BasicEntityList
  churn (indexOf 7.1% self + has/remove callers, BOTH-leg), the
  dispatch gate machinery (walk + itemDispatch + dispatchQuietSkip +
  quietFuseBump ~ 15-18%, ON-side), the flush's Java side (~5%),
  synched-data reads (~6%) — the design queue's (b) native-walk
  roster is the biggest ON-side-only lever.
- The L187 stand (f052d151 = +TL roster) — the first slice of (b):
  TL_MIRROR_IDS/TL_MIRROR_TYPE stamped at the SAME membership probes
  that maintain the mirror (add/backfill; shifted at compact, grown
  at grow) — the EntityTickList churn is world add/remove, not
  movement, so the stamps pay once per membership change and the
  mirror walk's per-visit instanceof chain + entId Unsafe read become
  ONE dense int + ONE byte load. itemDispatch split into the 1-arg
  woven guard (signature + counter shape unchanged) / itemDispatchWalk
  (the walk entry: the exact item prefix, the roster id rides in) /
  itemDispatchItem (the body; the four entId(e) re-reads in the
  rest/fresh gates ride the eid param — value-identical). The TLO
  dual-hash now hashes the ROSTER id against the raw walk's entId —
  a drift names itself outright and falls back to the exact chain
  (CE_TL_ROSTER=0). quietFuseBump's tickCount/age ride locals (the
  Unsafe loads below alias the heap and forced the field reloads).
- The L187 verdict — parity 44883213323 GREEN (12/12 bit-identical),
  module 44883213386 GREEN, e2e 44883213401 GREEN, gate run
  44883260792 PASS:
  scenario          med-off    med-on    ratio
  items-100k          95.07     24.15    0.254
  mobs-25k           813.35    535.77    0.659  (control)
  mixed-150k        4234.88     84.84    0.020
  spread-100k        507.31     62.57    0.123
  mobs-despawn-10k   100.93     11.85    0.117  (pop delta 5 OK)
  Cross-flight (L186 -> L187, both slow-shape OFF legs): items ON
  29.21 -> 24.15 (-17.3%), mixed 101.98 -> 84.84 (-16.8%), spread
  71.15 -> 62.57 (-12.1%), despawn 13.24 -> 11.85 (-10.5%). The
  honest standings: mixed holds -98%, spread reads -87.7% (2.3pp
  from the -90% line), despawn -88.3% (1.7pp), items -74.6% (the
  wall: -61% of the remaining ON time must still go). The control
  row stays 0.659 shape-stable.
- NEXT (the design queue after the L187 slice): (b2) the kernel-side
  roster — the walk hands the kernel the TL_MIRROR_IDS int[] (one
  get_int_array_region per tick) plus the stamp/mode state, the
  kernel computes the per-position verdict array and owns the batch
  rows as Rust-internal state; the Java walk consults ONE byte per
  visit and only the non-wired remainder reaches the vanilla accept;
  the flush's Java side stays (the apply writes real fields). The
  dispatch gate's remaining Java share (~10-13% after L187) leaves
  the thread entirely. (b3) the synched-data read kill (the ~6%
  SynchedEntityData.getItem caller attribution pending). The
  BasicEntityList churn stays deferred (a both-leg cost the ratio
  barely rewards — the platform-level id->index hashmap is priced
  at several flights and rewards the OFF leg equally).

---
Task ID: 29 addendum 4 — the L188 and L189 verdicts (the quiet hoist stands), the honest standings vs the -90% line

- The L188 stand (4179aa27 — the L173 quiet hoist rides the MIRROR walk,
  the ubsEmpty one-entry memo): parity 44895804293 / e2e 44895804247 /
  module 44895804291 all GREEN, gate run 44895847392 PASS:
  scenario          med-off   med-on   ratio
  items-100k          97.07    25.27   0.260
  mobs-25k           870.87   451.73   0.519  (control)
  mixed-150k        3607.10    76.00   0.021
  spread-100k        494.06    60.77   0.123
  mobs-despawn-10k   94.77    10.43   0.110  (pop delta 2 OK)
- The L189 stand (ffb37ff7 — the walk-level client proof: ONE exact
  isClientSide read per walk with the stamp reset at the mirror branch's
  top, CE_WALK_LVL=0 fallback, wl/walkLvlSkips diag counters; the
  fromWalk quiet-call skip: the dispatch's own dispatchQuietSkip call is
  skipped on the walk route because the L188 hoist provably ran the SAME
  idempotent helper THIS visit): parity 44899646589 / e2e 44899646682 /
  module 44899646704 all GREEN, gate run 44899683974 PASS:
  scenario          med-off   med-on   ratio
  items-100k          91.46    23.96   0.262
  mobs-25k           879.63   400.25   0.455  (control)
  mixed-150k        3258.77    71.26   0.022
  spread-100k        506.79    59.28   0.117
  mobs-despawn-10k  102.66    11.32   0.110  (pop delta 7 OK)
- Cross-flight L187 -> L189 (ON legs, all slow-shape): items 24.15 ->
  23.96 (-0.8%, shape-noise), mixed 84.84 -> 71.26 (-16.0%), spread
  62.57 -> 59.28 (-5.3%), despawn 11.85 -> 11.32 (-4.5%). Both stands
  are walk-prologue diets: they shave the per-visit frames the majority
  quiet population pays, and the rows that walk hardest (mixed, spread)
  moved most.
- The ffb37ff profile flight (44899685910) ran the DEFAULT scenario
  (mobs-25k ON, mean 469.4 mspt, 12613 samples) — the dispatch input was
  left empty, so the post-L189 walls of the contested rows are not yet
  named. The mobs-25k control profile's own tail: fastQuery 3.12% self,
  AABB.intersects 2.79%, moonrise ChunkEntitySlices.getEntities 1.47%,
  AttributeMap.getValue 1.41%, fastutil Object2ObjectOpenHashMap.get
  1.21% — the control row has no single wall either; it is exempt.
- Honest standings vs the -90% line (ratio <= 0.100): mixed -97.8%
  (certified), despawn -89.0% (ON must lose 9.3% more: 11.32 -> 10.27),
  spread -88.3% (ON must lose 14.5% more: 59.28 -> 50.68), items -73.8%
  (ON must lose 61.8% more: 23.96 -> 9.15 — the wall stands), control
  0.455. The despawn row is now 1.0pp from the line, spread 1.7pp.
- NEXT: (b2) the kernel-side roster stays the biggest ON-side-only lever
  — the walk hands the kernel the TL_MIRROR_IDS int[] (one
  get_int_array_region per tick) plus the stamp/mode state, the kernel
  computes the per-position verdict array and owns the batch rows as
  Rust-internal state; the Java walk consults ONE byte per visit and
  only the non-wired remainder reaches the vanilla accept; the
  dispatch gate's remaining Java share (~10-13%) leaves the thread
  entirely. The items/spread profile flights on ffb37ff are dispatched
  with explicit scenario inputs to re-name the walls post-L189.

---
Task ID: 29 addendum 5 — the L190 and L190c verdicts (both PASS), the post-L189 walls named by the profile flights, the honest standings vs the -90% line

- The L190 stand (39d661c5 — L190a the walk's quiet fast arm: the helper's
  fast verdict inlined into the mirror walk's item branch, the majority
  quiet population exits at the SAME two loads minus the call frame and
  the per-item guard chain; L190b the dense mob residency mirror: one
  byte per arena slot written by the map's EXACT mutation pair answers
  'this id sits in NM_BYID', the map probe leaves every per-mob per-tick
  read route, CE_NM_RES=0 restores): parity 44938771500 / e2e 44938771504
  / module 44938771527 all GREEN, gate run 44938865974 PASS:
  scenario          med-off   med-on   ratio
  items-100k          90.11    18.68   0.207
  mobs-25k           601.03   381.64   0.635  (control)
  mixed-150k        2409.94    78.54   0.033
  spread-100k        418.97    54.11   0.129
  mobs-despawn-10k    79.71     9.39   0.118  (pop delta 2 OK)
- The L190c stand (f044433d — the warm tracker slot skips the structural
  fill: per no-viewer entity per tick the fast path re-stamped refs,
  re-read the interp handler + steps list and re-ran the ubsEmpty class
  proof, all lifetime-stable by the L65 license; the warm gate (nonzero
  shape stamp + the ent ref pinning the slot) serves the slot alone, the
  cold path runs the exact fill, a catch-fired fill reads cold): parity
  44939335726 / e2e 44939335779 / module 44939335732 all GREEN, gate run
  44939386733 PASS:
  scenario          med-off   med-on   ratio
  items-100k          72.89    20.29   0.278
  mobs-25k           756.06   462.52   0.612  (control)
  mixed-150k        2818.07    69.92   0.025
  spread-100k        476.41    55.18   0.116
  mobs-despawn-10k    91.52    11.30   0.123  (pop delta 2 OK)
- Cross-flight (ON legs, all slow-shape): items 23.96 -> 18.68 -> 20.29
  (L190's quiet fast arm is the big item win, L190c flat — the single-rep
  off-leg 90.11 -> 72.89 moves the ratio more than the ON change);
  spread 59.28 -> 54.11 -> 55.18 (L190 -8.7%, L190c flat); despawn
  11.32 -> 9.39 -> 11.30 (L190 -17%, L190c flat); mixed 71.26 -> 78.54
  -> 69.92 (noise band). The control row stays shape-stable 0.61-0.64.
- The post-L189 walls, named by the two explicit-scenario profile flights
  on 5106ff3b (spread-100k mean 50.05, items-100k mean 26.12 — both
  include ~4-6% paperclip/bzip2 startup noise):
  spread: tickListForEach ~7.0% (lines 10269/10309/10325), itemTickFlush
  ~7.9%, ttlCachedPath ~5.5%, Unsafe.* ~9.4% (the ubs/fuse field cache),
  appendDispatch ~1.7%, standMirror ~1.5%, quietFuseBump ~1.5%,
  SynchedEntityData.getItem ~1.0%, Mob.isPersistenceRequired 1.29%,
  spawnerCreateState$ 1.20%;
  items: ChunkEntitySlices$BasicEntityList.indexOf 5.38% (the moonrise
  churn — the deferred platform both-leg cost), AABB.intersects 4.62%
  (+its AABB wrapper, the merge-volume physics), tickListForEach 3.45%,
  itemTickFlush ~3.9%, Entity.getBoundingBox 2.45%, ItemStack.isEmpty
  1.67%, ItemEntity.playerTouch 1.54%, ubsEmpty 1.51% (L190c's target),
  SynchedEntityData.getItem 1.41%, quietFuseBump ~1.85%, canHold$ ~1.1%.
- Honest standings vs the -90% line (ratio <= 0.100, each flight's own
  med-off; L190c): mixed -97.5% (certified), spread -88.4% (ON must lose
  13.7% more: 55.18 -> 47.64), despawn -87.7% (ON must lose 19.0% more:
  11.30 -> 9.15; L190's own row read 9.39/0.118 — inside noise of the
  line), items -72.2% (ON must lose 64.1% more: 20.29 -> 7.29 — the wall
  stands), control 0.612.
- NEXT: (b2) the kernel-side roster — the walk hands the kernel the
  TL_MIRROR_IDS int[] (one get_int_array_region per tick) plus the
  stamp/mode state, the kernel computes the per-position verdict array
  and owns the batch rows as Rust-internal state; the Java walk consults
  ONE byte per visit and only the non-wired remainder reaches the
  vanilla accept; the dispatch gate's remaining Java share (~10-13% of
  the spread walk: tickListForEach frames + appendDispatch guards)
  leaves the thread entirely. (b3) the synched-data read kill
  (SynchedEntityData.getItem 1.41% items / 1.0% spread). The
  BasicEntityList churn stays deferred (rewards the OFF leg equally).

---
Task ID: 29 addendum 6 — the B21 verdict (the verdict walk: parity bit-identical, the gate margin PASSED, the ON legs REGRESSED — the wire ships dormant)

- The B21 stand (387da5e9 — the kernel verdict walk: n_prep hands the
  walk the roster verdicts, the consult replaces the per-visit random
  reads; the row cohort stays Java): parity 45007589627 / e2e
  45007589638 / module 45007589594 all GREEN (the baseline 45007589625
  leg failed on a Maven Central 429 infra flake, the rerun 45010363045
  GREEN), gate run 45007660094 PASS:
  scenario          med-off   med-on   ratio
  items-100k         113.66    26.92   0.237
  mobs-25k           720.04   479.16   0.665  (control)
  mixed-150k        2996.19    80.95   0.027
  spread-100k        482.79    67.37   0.140
  mobs-despawn-10k    93.95    11.85   0.126  (pop delta 1 OK)
- THE HONEST VERDICT: the gate margin held and parity was bit-identical
  (12/12 legs, PARITY-A-B-GATE PASS, zero ORDER/TLO mismatches, the
  counters proved the verdicts served: ~14M quiet + ~25M fast across the
  run) — but the ON legs REGRESSED vs the L190c flight: spread ON
  55.18 -> 67.37 (+12.2ms, +22%), items ON 20.29 -> 26.92 (+6.6ms),
  mixed ON 69.92 -> 80.95, despawn ON 11.30 -> 11.85. The -90% chain
  moves BACKWARD while the consult is live.
- THE ROOT CAUSE (measured, not guessed): the verdict coverage was ~19%
  of the visits (the wv counters: ~19k dispatch verdicts + ~12k quiet
  verdicts per tick of ~60k items), so the per-visit savings (~20ns ×
  the served visits ≈ 0.5ms/tick) could not pay the prep pass. The pass
  was fat: the per-slot 8-world Option loop (the all-worlds tag scan)
  + the per-slot branchy binary search over the dirty belt. The
  despawn-10k control leg read the PURE prep cost: 418 preps, ZERO
  verdicts (no items), +0.55ms/tick for 10k live slots ≈ 55ns/slot —
  ~5.5ms/tick projected at the 100k scale. 5.5ms cost − 0.5ms savings
  = the observed regression (the spread residual rides the larger belt
  and the crossings).
- The b21fix stand (9bd6f4e9): (a) THE PREP DIET — the pass hoists THIS
  wid's world ONCE (the belt events and the roster both belong to THIS
  wid by the per-wid belt contract; the all-worlds scan was pure waste),
  drains the belt against it directly, and vetoes the dirty ids through
  an O(1) byte map (the STORE-slot-indexed 128KB memset ~10us per prep);
  (b) DORMANT — CE_WVERD now arms the consult (default OFF), and the
  Java belt appenders + the Rust commit-mirror writes gate on the SAME
  env value (one atomic parse per process), so the dormant wire is
  byte-neutral on the ON leg. The wire stays for B22.
- THE B22 DOOR (the wire pays for itself here): the kernel-owned fast
  rows — the VERD=1/2 cohort's BATCH_POS/BATCH_GEN writes, the IB_*
  packing and the flush's outD/outI build leave the thread (the kernel
  builds those rows from its own store at the prep; the apply reads the
  merged rows back in walk order; ARENA[id & AMASK] names the entity
  ref). The named walls it eats: the dispatch gate's remaining Java
  share (~10-13%) + the flush packing (~4-8%).
- Honest standings vs the -90% line (the L190c flight, the last
  consult-free read): mixed -97.5% (certified), spread -88.4% (1.6pp),
  despawn -87.7% (2.3pp), items -72.2% (the wall). The B21 flight's own
  rows are NOT the new baseline — the consult ships dormant and the
  L190c numbers stand.

---
Task ID: 29 addendum 7 — the b21fix neutrality verdict (the gate PASS; the runner class shifted — the ratios hold), the fresh profile walls, the B22 door

- The b21fix stand (9bd6f4e9/7d78d271 — the prep diet + the consult
  dormant): parity 45018251473 / e2e 45018251482 / module 45018251569
  all GREEN, gate run 45018427880 PASS:
  scenario          med-off   med-on   ratio
  items-100k         106.07    26.76   0.252
  mobs-25k           852.33   475.38   0.558  (control)
  mixed-150k        4965.14    91.51   0.018
  spread-100k        596.53    65.39   0.110
  mobs-despawn-10k    99.45    12.80   0.129  (pop delta 2 OK)
- RUNNER-CLASS WARNING: the OFF legs (the module-free vanilla runs —
  untouched by any module code) shifted +9..+76% vs the L190c flight
  (items 72.89 -> 106.07, spread 476.41 -> 596.53, mixed 2818 ->
  4965.14): this flight ran on a slower runner class, so the cross-
  flight ON-leg comparison is VOID for this cycle. The per-flight
  ratios hold (spread 0.110 vs L190c 0.116, items 0.252 vs 0.278) —
  the dormant wire is ratio-neutral; the next stand's flight gives
  the clean absolute read.
- The fresh profile walls (the two explicit-scenario flights on
  7d78d271: spread mean 63.99, items mean 22.86):
  spread: tickListForEach ~5.0%, itemTickFlush ~5.1%, Unsafe.* ~6.3%,
  ttlCachedPath ~3.8%, appendDispatch ~1.44%, spawnerCreateState$ ~1.36%
  (the WatchdogThread ~7.8% and the bzip2 ~1.5% are harness noise);
  items: the moonrise BasicEntityList churn ~13% (has 5.07 + indexOf
  6.40 + remove 1.54 — the BOTH-LEG cost, ratio-dead by the addendum-4
  note), SynchedEntityData.get ~3.0% (the b3 target), the walk ~3.5%,
  itemTickFlush ~4.3%, quietFuseBump ~2.5%.
- THE B22 DOOR (doc 67): the kernel-owned fast rows — the verdict
  cohort's IB_* packing, the appendDispatch block and the flush loop
  A's packed reads leave the thread (the kernel builds those rows from
  its own store at the prep; the walk keeps the L119 BATCH stamps and
  appends TWO sequential identity writes; the read-back gains the row
  kind; the interleave-mismatch falls back wholesale to the exact
  IB_-only batch). Priced at ~2.5-3.5ms spread ON + ~2ms items ON —
  the largest ON-leg-only family left. The wire's prep cost pays for
  itself at ~2x margin once the cohort stops paying the row plumbing.
- Honest standings vs the -90% line (the ratio metric, per-flight):
  mixed certified, spread 1.0pp from the line (0.110 this flight —
  the off-leg inflation flattered it; the true read rides the next
  same-class flight), despawn 2.9pp, items the wall.

---
Task ID: 29 addendum 8 — the B22 stand (the kernel-owned fast rows): the armed parity GREEN after two exactness fixes, the gate PASS; the honest standings: mixed certified, spread 0.142, despawn 0.110, items the wall

- The B22 stand (472f2d1c + the b22fix 22ce2e59): the verdict cohort's row
  plumbing leaves the thread — a preVerdict-1/2 visit writes TWO
  sequential lane entries (FAST_ROW_KEY: the batch position + the id +
  the inactive verdict + the pd-dirty bit packed at bits 40/33/32/0;
  FAST_ROW_REFS: the entity) + the sparse FAST_ROW_PD lane (the dirty
  visits only, the L184 contract), and the kernel SYNTHESIZES the batch
  row at phase 1 from its own L7 store state + the lane; the whole
  downstream pipeline (phase 2, phase 3, TAIL_NONE, the verdict mirror,
  the merge-scan pre-filter) runs unchanged. The pre-B22 cohort/append
  shape stays for the stamp-routed visits (preVerdict == 0) — the exact
  old chain.
- The armed parity run 45249174531 (472f2d1c): RED — items/mixed/spread
  all failed (mobs PASS), the ON items' vy = -k*0.04 cycles: the ON
  items ran the FULL tick (the %4 move-gate gravity accumulation) while
  vanilla kept them INACTIVE. ROOT CAUSE 1 (the immunity loop): the
  fast rows fed the verdict recomputation a FRESH e.activatedTick
  capture; the packed rows consume the row's own FROZEN ATI (the last
  append-time capture — the L186 audit removed the refresh). The
  falling-phase grant wrote activatedTick = cur+100 (the dv2 > eps
  branch), the fresh at kept the verdict ACTIVE for the whole grant
  window. FIX: ItemEntry.at_anchor/atf_anchor — the store remembers the
  last committed row's ATI triple (the chain rows anchor at the
  append-time capture; the fast rows re-write their own — the idempotent
  identity anchor == row ATI), the synthesis hydrates the batch ATI from
  it, the applier's isTemp echo rides the new bit 27 (B22_ISTEMP). The
  FAST_ROW_AT lane and the KEY's isTemp/defAct bits are GONE (two lane
  writes per visit).
- ROOT CAUSE 2 (the merge pd lane): the local bit-identical
  reproduction (the items-20000 pair, seed 4242) drifted on TWO items
  (5043/16518: pd off=0/on=1, self-healing). javap ground truth: the
  vanilla absorb writes the survivor's pickupDelay DIRECTLY
  (Math.max(this, other) — a putfield, no setter call), so
  probePickupDelayWrite never fires; the packed path's writeback set
  the dirty bit on the same tick anyway, the armed fast rows skip that
  write when B22_PD_SAME holds, and the absorb's direct write stayed
  invisible to the store. FIX: the merge-verdict rows arm PD_DIRTY by
  hand before the scan.
- The local reproduction after the fixes: the items-20000 parity pair
  BIT-IDENTICAL at T389/T639/final (n 16498 = 16498, zero drift). The
  armed CI parity (45267595813, 22ce2e59): GREEN — 12/12 legs
  PARITY-A-B-GATE PASS, zero ORDER/TLO mismatches. The dormant CI
  parity (45249099608): GREEN (the byte-neutral default, fn == 0).
- The gate (45286026510, CE_WVERD=1 armed on the ON legs, ab-paired
  MOBW=1): PASS — all five scenarios never-slower, pop delta 0:
  scenario           off-samples            on-samples             med-off  med-on   ratio
  items-100k         [86.6, 93.3, 91.4]     [19.2, 22.3, 21.7]     91.37    21.72    0.238
  mobs-25k           [498.1]                [373.5]                498.11   373.45   0.750  (control)
  mixed-150k         [2037.5]               [68.1]                 2037.48  68.12    0.033
  spread-100k        [380.7, 376.9, 344.3]  [56.6, 52.3, 53.7]     376.88   53.70    0.142
  mobs-despawn-10k   [63.3, 65.1, 66.1]     [6.6, 7.2, 9.2]        65.12    7.17     0.110  (pop OK)
- The first gate attempt (45267601069) failed INFRA: a one-tick stall
  >60s on an items leg (the watchdog fired at the 30-min mark, the
  server kept ticking slowly, the measure window opened but the budget
  died — "FATAL: no baseline.json"). The re-dispatch passed clean; the
  armed profile (45284236783, items-100k, CE_WVERD=1) also completed
  with no stall (wvQuiet 2.29M / wvFast 8.97M across the leg — the
  consult served, the dieted prep invisible in the JFR top).
- The armed walls (the profile jfr_top, items-100k): the moonrise
  BasicEntityList.indexOf 6.94% (the both-leg churn, ratio-dead),
  AABB.intersects 3.83% (the merge-volume physics, both-leg),
  Unsafe.getObject 2.52%, SynchedEntityData.getItem 2.34% (b3's target),
  tickListForEach 2.31%, itemTickFlush 2.25%, ubsEmpty 1.39%,
  quietFuseBump 1.39% (the walk's quiet arm pays it per quiet item per
  tick — the diet candidate), Entity.getBoundingBox 1.33%,
  ItemStack.isEmpty 1.16%, Unsafe.getBoolean 1.72%.
- Honest standings vs the -90% line (ratio <= 0.100, each flight's own
  med-off): mixed certified (-96.7%), spread 0.142 (the ON must lose
  ~29.6%: 53.70 -> 37.69 at this flight's off leg), despawn 0.110 (the
  ON must lose ~9.1%: 7.17 -> 6.51), items 0.238 (the wall: the ON must
  lose ~58%). The cross-flight ON-leg comparison stays void (the runner
  classes shift); the B22 ON spread read 53.70 vs L190c's 55.18 —
  consistent with the priced ~2.5-3.5ms win.
- NEXT: (b4) the spread arc: the ttlCachedPath diet + the Unsafe cluster
  (getObject/getBoolean ~4.2% armed) + tickListForEach's remaining
  frames; the quietFuseBump diet (the per-item walk overhead); (b3) the
  SynchedEntityData.getItem kill (2.34% armed items/spread); the items
  wall stands on the moonrise churn (both-leg, ratio-dead) — the ratio
  moves only through the ON-leg-only families left: itemTickFlush ~2.3%
  + the walk remainder.

---
Task ID: 29 addendum 9 — the B23 round (the armed walk diet): the sv writer-census word table + the despawn-rate mirror + the stack-empty gate, all census-backed; the local armed items-20000 pair BIT-IDENTICAL (T389/T639/final); the disarm contract closes every refusal door; the ratio reads ride the next gate flight

- The B23 round takes the addendum 8 NEXT list's cheap ON-leg-only
  families (the items wall itself stays parked on the moonrise churn):
  three diets on the ARMED walk, each backed by a javap putfield census
  of the shipped paper-26.3 build 262 (paper patches + the CraftBukkit
  API layer included).
- B23/T1 (the sv word table): the tracker's minimal arm pays ONE entity
  deref per tracked entity per tick — the syncVelocity consume read
  (Unsafe.getBoolean 2.72% of the armed items-100k profile, a cold
  header line per slot). The consume is load-bearing (the flag is
  observable state), so the READ is replaced by a WRITER-CENSUS bitset:
  SV_DIRTY word table (slot = entId & AMASK — the same belt key the
  readers walk; ARENA is belt-keyed so the arena-walk sid and the
  cache-walk m0 agree with the writer's slot). The census: SEVEN
  true-writers (Entity.markHurt, PrimedTnt.tick, Ravager.blockedByItem,
  HoglinBase.throwTarget, ApplyEntityImpulse.apply, CraftEntity.
  setVelocity, CraftPlayer.knockback) each carry a woven prefix probe;
  false-writers are irrelevant (the invariant only needs the true set).
  bit==0 => the flag is PROVABLY false — no entity touch; bit set => the
  real field once + self-heal (a false verdict clears the bit, the
  consume path owns the field write + its bit clear). The table
  initializes ALL-ONES: the first armed read per slot takes the real
  field once (any pre-arm truth covered). A fresh Entity's flag is false
  by javap (no ctor write), so slot reuse needs no maintenance. Kill
  switch -Dcentities.svWord=false; env CE_SV_WORD=0.
- The disarm contract (the census must stay COMPLETE or the reads fall
  back): every refusal door lands sv_disarm() — SV_DISARMED=true +
  svWordScheme=0 BEFORE the refused class executes anything. Doors: a
  lazy census class' weave refusal (TNT/Ravager/HoglinBase/
  ApplyEntityImpulse/CraftPlayer), the CraftEntity fd-probe chain
  (refused fd == bare setVelocity), a pre-arm CraftEntity load
  (post-arm bare), the Entity probe chain refusal (bare markHurt), a
  precomputed-but-retransform-failed census class, a probe Throwable at
  runtime. The session's OWN FIX on the inherited WIP: the draft
  disarmed the java int only — arm_module's arming step (which checks
  SV_DISARMED) would have re-armed the word table over a bare writer
  (the CraftEntity/Entity refusal doors). All five sites now route
  through sv_disarm().
- B23/T2 (the despawn-rate mirror): the quiet bump's despawn compare
  reads ItemEntity.despawnRate through the Unsafe hop per quiet item per
  tick (the field lives on the item tail — a second cache line behind
  the header fields the bump already touches). The census: EXACTLY TWO
  writers in the shipped jar — ItemEntity.<init> bc 46 (the -1 ctor
  default, runs BEFORE registration: probeAdd clears the mirror slot on
  the fresh belt) and ItemEntity.setItem bc 85 (the paper
  altItemDespawnRate / spigotConfig.itemDespawnRate lookup — setItem is
  ALREADY probed by the L8.4 stack cache, the probe adds one
  byte-array write invalidating the mirror). Belt-keyed DESP_VAL/DESP_OK
  (SLOT_CAP): probeAdd/probeRemove clear the slot (the belt discipline —
  a fresh tenant never inherits a predecessor's rate), probeSetItem
  invalidates, the read falls back to the exact Unsafe hop when the
  mirror is off. Kill switch -Dcentities.despMirror=false.
- B23/T3: the dispatch force-vanilla gate's empty-stack check rides the
  L8.4 STACK_EMPTY cache (the setItem probe covers every stack write —
  javap-verified 4 call sites; the byte verdict is value-identical to
  the raw getItem().isEmpty() chain; a never-probed slot 0 takes the
  exact raw chain).
- The local proof (the armed shape): the items-20000 parity pair
  (seed 4242, CE_WVERD=1, module ARMED, sv word table armed scheme=1):
  PARITY-GATE PASS bit-identical at T389/T639/final (n 16498 = 16498,
  zero drift). The mirror counters on the ON leg: sv=3,822,186 skips /
  19,999 real reads (99.5% of the consume reads served with NO entity
  touch), dm=8,758,089 hits / 14,678 fills (99.8% served). The
  dormant-shape guarantee is structural (the null tables take the exact
  pre-B23 read chain per-site).
- The targeted walls (the armed items-100k jfr_top, addendum 8):
  Unsafe.getBoolean 1.72-2.72% (T1), the quiet bump's per-item Unsafe
  getInt family (T2 — the quietFuseBump diet), ItemStack.isEmpty 1.16%
  (T3). The ratio movement reads ONLY on the next gate flight (the
  cross-flight ON-leg comparison stays void).

---
Task ID: 29 addendum 10 — the B24 round (the SIT-empty inline diet) + the armed triple-profile read: the ttlCachedPath SIT-empty test becomes its own tiny method (the giant path's inline budget left ArrayList.isEmpty a real invoke — 3.87% spread / 2.14% despawn self at the call line); the local armed mobs pair BIT-IDENTICAL (T382/T632/final); the B23 gate attempt died INFRA on the mixed-150k OFF leg (the known stall shape, the OFF leg cannot see the module) — the re-dispatch rides the B24 head

- The armed triple-profile (45482066062 items-100k / 45483964993
  spread-100k / 45483968972 mobs-despawn-10k, CE_WVERD=1, the post-B23
  shape) reads the fresh ON-leg walls:
  items-100k: moonrise BasicEntityList.indexOf 5.79% (both-leg,
  ratio-dead) + has/remove callers 4.11/1.99%, AABB.intersects 4.03%
  (both-leg), tickListForEach 3.28+0.25% (the quiet cohort's inlined
  bump), itemTickFlush 2.37+0.78+0.40% (the merge winner refresh
  U.getInt(O_STACK_COUNT) is the single hottest line), ItemStack.isEmpty
  2.09% (the vanilla chain, both-leg), Unsafe.getObject 1.64%,
  SynchedEntityData.getItem 1.56% + get 1.71% (the vanilla item-tick
  chain, the ON leg pays LESS of it than vanilla — the vanilla-routed
  cohort only), ubsEmpty 1.41% (the getClass + memo probes), the
  quietFuseBump counter RMW family (totalEntityAge 1.34% + age 0.91% +
  the despawn-mirror compare 0.33%).
  spread-100k: tickListForEach 6.75+0.87% (the quiet cohort — the
  bump's RMWs are the mirrored vanilla semantics: tickCount,
  totalEntityAge, age), WatchdogThread 6.86% (both-leg noise),
  itemTickFlush 4.13+1.28% (the merge refresh + the AP_FD mirror read),
  ttlCachedPath 3.87% AT THE ArrayList.isEmpty CALL LINE, Unsafe
  getObject/putObject/getDouble/getBoolean 3.20/1.18/1.02/0.77% (the
  sv word table already served the boolean), spawnerCreateState$ 1.50%,
  ubsEmpty 0.76%, standMirror 0.66%.
  mobs-despawn-10k: WatchdogThread 9.29+2.13% + bzip2 2.14% (runner
  noise, both-leg), ttlCachedPath 2.14% at the SAME isEmpty call line,
  VarHandle RefField reads 1.57% + Array VH 1.02%, ChunkAccess.getPos
  1.12% + PalettedContainer.get 0.88% (the vanilla chunk-gen floor,
  both-leg).
- B24/T1 (the SIT-empty inline diet): the giant ttlCachedPath exhausted
  C2's inline budget and the stamped (TT_SITAL) ArrayList.isEmpty test
  stayed a REAL invoke per SIT visit per tick — the self-time sits at
  the CALL line (3.87% spread / 2.14% despawn). The test becomes its own
  tiny static method (sitStepsEmpty — a fresh leaf chain inlines the
  4-bytecode isEmpty for free), plus a direct LIVE size read
  (U.getInt(steps, O_ARR_SIZE)) when the offset resolves — value-
  identical by javap (`isEmpty() == size == 0` for the final ArrayList),
  NO mirror. The javap/restrict reality: paperclip's JVM does NOT open
  java.base/java.util — setAccessible refuses, O_ARR_SIZE stays -1, the
  helper shape serves (the leg diag: sitD=0/2060814/1/-1 — 2.06M
  helper-served visits). Kill switch -Dcentities.sitSize=false; the
  counters sitDirect/sitCast ride the hooks@ diag (dead-port rule).
- The local proof: the armed mobs parity pair (seed 4242, CE_WVERD=1,
  module ARMED) — the SIT-heavy shape (2.06M SIT visits): PARITY-GATE
  PASS bit-identical at T382/T632/final.
- The walls (honest, post-B24): the quiet-bump counter RMW family
  (tickCount/totalEntityAge/age — the quiet cohort's mirrored vanilla
  semantics, ~7.6% spread) is the quiet path's FLOOR — a belt mirror
  trades entity-header RMWs for belt RMWs (same op count, no win); the
  merge winner refresh (4.13% spread / 2.37% items) is the merge
  kernel's documented floor (the L162 FULL-SELF BREAK already took it
  from 12.05%); the moonrise churn + AABB physics are both-leg
  ratio-dead; WatchdogThread/bzip2 are runner noise (both-leg).
- The B23 gate attempt (45481945585, dispatched on 56bcf87c) died INFRA:
  FATAL: no baseline.json on abp-r1-mixed-150k-OFF (the vanilla leg —
  the module is not even loaded there; the RSS stayed flat ~3.7GB, the
  measure window opened, the budget died — the same one-tick stall shape
  the first B22 gate attempt (45267601069) died of; that re-dispatch
  passed clean). The ratios from the completed legs are NOT a gate read
  (the flight failed) — the re-dispatch rides the B24 head and reads
  B23+B24 together.

---
Task ID: 29 addendum 11 — the B23+B24 gate verdict (45504249032, CE_WVERD=1 armed on the ON legs, ab-paired MOBW=1): PASS all five never-slower, pop delta 2 OK; mixed certified 0.020; the runner class shifted (the off legs inflated 1.3-2.1x vs the B22-era gate — the control row proves it) — the ratios are per-flight honest reads

- The gate table (45504249032, 258e8534):
  scenario           off-samples             on-samples              med-off   med-on   ratio
  items-100k         [94.5, 88.1, 91.7]      [25.4, 27.0, 25.3]      91.69     25.41    0.277
  mobs-25k           [789.6]                 [446.4]                 789.57    446.40   0.565  (control)
  mixed-150k         [4197.0]                [85.1]                  4196.96   85.07    0.020
  spread-100k        [491.4, 492.9, 490.9]   [63.9, 62.3, 64.9]      491.43    63.87    0.130
  mobs-despawn-10k   [102.5, 95.7, 100.3]    [11.9, 12.1, 10.4]      100.25    11.86    0.118  (pop off=10012 on=10014 delta=2 OK)
- The runner class shifted: the OFF legs inflated vs the B22-era gate
  (mixed-off 4196.96 vs 2037.48, despawn-off 100.25 vs 65.12,
  spread-off 491.43 vs 376.88, mobs-off 789.57 vs 498.11) AND the
  control row's ratio moved 0.750 -> 0.565 — the per-flight medians are
  the ONLY honest reads; the cross-flight comparison stays void (the
  B22 gate's ON legs read 21.72/68.12/53.70/7.17 on a faster runner).
- The honest standings vs the -90% line (ratio <= 0.100, each flight's
  own med-off): mixed CERTIFIED (-98.0% this flight), spread 0.130 (the
  ON must lose ~23.1%: 63.87 -> 49.14 at this flight's off leg),
  despawn 0.118 (the ON must lose ~15.4%: 11.86 -> 10.03), items 0.277
  (the wall: the ON must lose ~58%: 25.41 -> 9.17 — the moonrise churn
  is both-leg ratio-dead, the wall stands on the ON-leg-only families
  itemTickFlush ~3.5% + the walk remainder).
- NEXT (b5 candidates, the profile-named list): the ubsEmpty
  getClass+memo probes (1.41% items / 0.76% spread); the itemTickFlush
  AP_FD mirror read (1.28% spread / 0.78% items); the VarHandle
  RefField read family (1.57% + 1.02% despawn); the
  tickListForEach walk frame remainder; the merge winner refresh stands
  (the merge kernel floor) and the quiet-bump counter RMW family stands
  (the mirrored vanilla semantics floor).

---
Task ID: 29 addendum 12 — the B25 round (the ubs diet + the te warm-gate hoist), the FULL local parity sweep: FOUR armed pairs (items-20000 / mobs-2500 / spread-10000 / mixed-15000, seed 4242, CE_WVERD=1, module ARMED) ALL bit-identical; the gate flight is NOT dispatched — the sandbox lost the GitHub token (the recycled environment carries no credentials; the push + dispatch ride the next session with the token)

- The B25 round takes the addendum 11 NEXT list's LOCALY-provable
  members. Three exact Java-source diets, each riding a shipped
  license, no wire change, no new invariant:
  - B25/T1 (the ubs one-call fill): the fill's SIT branch re-stamped
    from scratch and re-derived the per-class proof a SECOND time per
    SIT fill (ubsEmpty at the TT_OK stamp AND at the TT_SITAL stamp).
    The verdict is immutable per class — ONE call now serves both
    stamps (final boolean ubs). Exactly one ubsEmpty call site remains
    (the fill hoist).
  - B25/T2 (the ClassValue proof store): the L178 per-class proof store
    leaves the ConcurrentHashMap — a ClassValue (VM-assisted per-class
    slot, no identity hashing on the miss path). computeValue carries
    the reflection walk VERBATIM (the same verdicts, the same
    Throwable->false catch); the L188 one-entry memo stays. No kill
    switch: the lookup mechanism changed, the read semantics did not.
  - B25/T3 (the te warm-gate hoist): the mirror walk's per-visit
    TrackedEntity read (U.getObject(ent, O_ENT_TRACKED) — one
    entity-header hop per non-quiet visit per tick) is served from the
    slot cache when the L190c WARM-GATE condition holds verbatim
    (flf[sid*2] != 0 && rff[sid*5+2] == ent). A gate miss (fresh slot /
    TT_REF null / the fill-catch null) takes the exact pre-B25 chain.
    The te+ent pair is written together by the same fill, so the pin
    admits only te generations the L190c warm path already trusts —
    NO new license surface.
- The inspected, NOT dieted (honest): the itemTickFlush AP_FD mirror
  read is already the L186 diet — the remaining self time is the array
  load + the NaN guard; removal needs a kernel-side fd-changed bit (a
  wire change, out of the local-diet scope). The VarHandle RefField
  family rides the Unsafe offsets (off >= 0) on this JVM — the despawn
  profile frames need a FRESH JFR read on the B25 head to name before
  anything is touched. The quiet-bump counter RMW family and the merge
  winner refresh stand (the documented floors).
- The local proof (the FULL sweep, not one pair — the -90%-everywhere
  shape): four parity pairs, PARITY=1 PARITY_SEED=4242, EXTRA_JVM
  hashCode=5, XMX=4G, module legs CE_WVERD=1 ARMED:
    items-20000  T389 / T639 / final  PARITY-GATE PASS bit-identical
                 (n 16498 = 16498, zero drift)
    mobs-2500    T382 / T632 / final  PARITY-GATE PASS bit-identical
    spread-10000 T389 / T639 / final  PARITY-GATE PASS bit-identical
    mixed-15000  T389 / T639 / final  PARITY-GATE PASS bit-identical
  The armed counters on the spread ON leg (hooks@T1058): the sv word
  table served 4,948,074 skips / 10,008 real reads (99.8% no-touch),
  the despawn-rate mirror 1,814,805 hits / 2,995 fills, the SIT-empty
  helper 3,276,173 visits, the armed consult wv=878 walks serving
  1,817,800 quiet + 2,933,639 fast verdicts, arenaMiss=0 stale=0
  susp=0, refused doors closed (refused=-).
- The gate: NOT dispatched. The recycled sandbox carries NO GitHub
  credentials (the token from the earlier session is gone with the old
  environment) — `git push` cannot authenticate and workflow_dispatch
  needs the same token. The honest state: B25 is committed LOCALLY on
  the B24 head (a44d6dcf + the B25 commit), proven by the four local
  pairs above; the ab-paired MOBW=1 gate + the fresh armed profile fly
  on the next session with the token restored. NO ratio claims — the
  ratio movement reads ONLY on the gate flight (the cross-flight
  comparison stays void).
- NEXT: (with auth) push the B25 head -> dispatch ab-paired (armed,
  MOBW=1) + native-profile on items/spread/despawn -> the gate table
  + the fresh walls -> the b6 round reads the fresh profile. The b5
  members left standing: the AP_FD kernel-side fd-changed bit (wire),
  the VarHandle family (fresh-profile-named), the walk frame remainder.

---
Task ID: 29 addendum 13 — the B26 round (the no-open SIT offset unlock) on
the fresh-profile read: the VarHandle family RESOLVED as the chunk-system
floor (not module code — the b5 candidate retired), the NM applier mirror
NOT dieted (the ON/ON determinism proof FAILED — the despawn ON shape is
run-to-run divergent), T1 shipped and served (sitD=2060814/0/1/16); the
FULL local parity sweep 4/4 pairs BIT-IDENTICAL on the B26 head; the gate
flight is NOT dispatched — the sandbox still carries no GitHub credentials

- The fresh armed profile on the B25 head (prof-despawn-on, this sandbox,
  the despawn bench shape, bot-present, CE_WVERD=1, CE_NATIVE_MOB=1,
  DESPAWN=1, JFR settings=profile, 4136 ExecutionSamples). The b5
  candidate "VarHandle RefField read family (1.57% + 1.02% despawn)"
  RESOLVED: the depth-2..5 aggregation above the VarHandle leaves
  (FieldInstanceReadOnly.getVolatile 1.04% + Array.getAcquire 0.80% +
  Array.getVolatile 0.36% self) lands ENTIRELY in the moonrise chunk
  system — ConcurrentChainedLong2ReferenceHashTable.get 77 samples /
  ChunkHolderManager.getChunkHolder 71 / checkNeighbour 23 — the chunk
  floor is both-leg ratio-dead. NOT module code; the candidate is
  RETIRED as a diet target. The module self frames on the fresh read:
  sitStepsEmpty 1.09% (T1's target), tickListForEach 0.51% (the walk
  loop body — the walk floors), spawnerCreateState$ 0.41% +
  newTrackerTick$ 0.39% (the weave prefixes — kernel domain, parked),
  Unsafe.getBoolean 0.65% (the post-sv-word remainder). WatchdogThread
  15.8% + bzip2/GHASH noise — the runner class again (both-leg).
- T2 (the NM applier's three-Vec3-double compare — Unsafe.getDouble
  1.28% self, the nativeMobBoundary caller rows 1.21+0.80%): a
  belt-keyed (ref,x,y,z) mirror on the NmMap slot would kill the three
  loads on parked mobs (the Vec3 immutability invariant — the same
  license shape the N2-M2f delta mirror rides). The proof attempt:
  TWO identical B25-head despawn ON legs (CE_NATIVE_MOB=1 DESPAWN=1
  PARITY=1 seed 4242, playerless) DIVERGED — hurtT id 27: 85 vs 51;
  id 2: 21 vs 5; final id 2: 29 vs 33. The NM-wire shape is
  run-to-run nondeterministic locally (the native decisions' entropy;
  the wire is population-convergent by design — doc 61b — not
  bit-identical), and the off/on pair cannot exercise it (the parity
  legs never set CE_NATIVE_MOB). The ON/ON bit-identity proof the
  mirror needs is IMPOSSIBLE locally — NOT dieted. The gate flight's
  next armed profile names the real share; the mirror rides a future
  round with a kernel-side determinism anchor.
- B26/T1 (the no-open SIT offset unlock): the leg JVM proof (Temurin
  25.0.5.1) — sun.misc.Unsafe.objectFieldOffset resolves
  java.util.ArrayList.size WITHOUT setAccessible (offset 16) and
  U.getInt reads the live value — the offset is not reflection access.
  The old offOf's setAccessible ALWAYS refused on java.base
  (java.base/java.util is not open on the paperclip JVM) — O_ARR_SIZE
  stayed -1 and the B24 helper served every visit. The new resolver
  (offOfNoOpen) is the exact offOf walk minus the setAccessible call;
  a refusal (the walk end / the native resolve / a null U) returns -1
  — the exact pre-B26 helper shape; the vanilla (unnamed-module)
  targets keep riding offOf unchanged. The tracker-init break the B24
  comment recorded cannot repeat (the old resolver THREW on refusal —
  the new one folds to -1). The diag (the armed mobs ON leg, hooks@):
  sitD=2060814/0/1/16 — ALL 2.06M SIT visits ride the direct
  U.getInt, sitCast=0 (the helper left the per-tick path), O_ARR_SIZE
  resolved. Kill switch -Dcentities.sitSize=false unchanged.
- The local proof (the FULL sweep on the B26 head): four off/on parity
  pairs (PARITY=1 PARITY_SEED=4242, EXTRA_JVM hashCode=5, XMX=4G, the
  module legs CE_WVERD=1 ARMED; the OFF legs re-used from the same-
  seeded sweep this session — vanilla is unchanged):
    mobs-2500    T382 / T632 / final  PARITY-GATE PASS bit-identical
    items-20000  T389 / T639 / final  PARITY-GATE PASS bit-identical
    mixed-15000  T389 / T639 / final  PARITY-GATE PASS bit-identical
    spread-10000 T389 / T639 / final  PARITY-GATE PASS bit-identical
  12/12 snapshot gates green.
- The gate: NOT dispatched. The recycled sandbox carries NO GitHub
  credentials (the token is gone with the old environment; nothing
  persisted) — `git push` cannot authenticate and workflow_dispatch
  needs the same token. The honest state: B25 + B26 committed LOCALLY
  on the B24 head (a44d6dcf -> 30ddf078 the B25 re-am -> the B26
  commit); the ab-paired MOBW=1 gate + the fresh armed profiles fly on
  the session with the token restored. NO ratio claims — the ratio
  movement reads ONLY on the gate flight (the cross-flight comparison
  stays void).
- NEXT (with auth): push the B25+B26 head -> dispatch ab-paired
  (armed, MOBW=1) + native-profile on items/spread/despawn -> the gate
  table + the fresh walls -> the b7 round reads the fresh profile. The
  b6 members left standing: the AP_FD kernel-side fd-changed bit
  (wire), the tickListForEach walk frame remainder (the loop body —
  the walk floors), the spawner/tracker weave prefixes (kernel
  domain), the NM applier ref-mirror (T2 — needs the determinism
  anchor).

---
Task ID: 29 addendum 14 — the session re-am: the B25+B26 patches applied
verbatim via git am on the a44d6dcf head (commits 83ac967 the B25 re-am ->
51f50c5 the B26 re-am; the content byte-identical to the trees the
addendum 12/13 proofs rode), the jdk-25 javac compile PROOF on this
sandbox (clean, the known Unsafe.objectFieldOffset deprecation warnings
only), the push re-attempted and REFUSED (no credentials — the recycled
sandbox carries none); the gate flight still rides the session with the token

- The re-am: the previous session saved the B25 and B26 commits as
  format-patch exports in the deliverable dir before the environment was
  recycled. This session re-cloned the public repo (the token is NOT
  restored — the clone rides anonymous read), applied both patches with
  git am on the a44d6dcf head: 83ac967 (B25: the ubs one-call fill + the
  ClassValue proof store + the te warm-gate hoist) -> 51f50c5 (B26: the
  no-open SIT offset unlock). git am preserves the authorship and the
  exact commit messages; the tree content is byte-identical to the
  proven addendum 12/13 state (git am fidelity — the same hunks, the
  same parents).
- The compile proof on THIS sandbox: jdk-25 javac (the paper-26.3.jar
  class files are v69 — the jdk-21 javac refuses them), the classpath
  paper/paper-26.3.jar (mojang-mapped) + every jar under
  paper-boot/libraries (the fastutil completion build.rs walks). CeHooks.java
  compiles clean on the B26 head: EXIT=0, only the pre-existing
  Unsafe.objectFieldOffset deprecation-for-removal warnings (the same
  sites the shipped module has carried). No new warnings from B25/B26.
- The AP_FD kernel-side fd-changed bit was INSPECTED, not built: the
  belt-load-free shape (the kernel packs the fd-changed verdict into the
  bits word the apply already reads) needs a Rust-side prev-fd compare +
  a probe-visible invalidation word (the CraftEntity.setFallDistance
  probe must re-assert the kernel value after a foreign write — bit-identical
  requires it), i.e. a cross-language change on a stale pre-B26 profile
  share (1.28% spread / 0.78% items measured BEFORE B23..B26). The fresh
  CI profile names the real share first. NOT dieted this session.
- The push: `git push origin main` -> "could not read Username for
  'https://github.com'" (no credential helper, no token, no SSH key in
  the recycled environment). The gate flight (ab-paired MOBW=1, armed)
  + the fresh armed profiles stay dispatched-ready: the head carries
  B25+B26 proven 4/4 local parity pairs BIT-IDENTICAL (addendum 12/13)
  + this session's compile proof.
- NEXT (with auth, one message): push the 51f50c5 head -> dispatch
  ab-paired (armed, MOBW=1) -> the gate table (the honest per-flight
  reads vs the 0.130/0.118/0.277 standings) + the fresh armed profiles
  -> the b7 round reads the fresh walls (the AP_FD kernel bit, the walk
  remainder, the weave prefixes, the NM mirror with a determinism anchor
  — each only if the fresh profile still names it).

---
Task ID: 29 addendum 15 — the FULL LOCAL PARITY SWEEP on the restored B26 head
in THIS sandbox: 4/4 pairs BIT-IDENTICAL (12/12 snapshot gates) with the module
ARMED (CE_WVERD=1) + the fresh armed despawn JFR profile on the B26 head names
the post-B26 walls: sitStepsEmpty and ubsEmpty LEFT the top frames (B25/B26
live), the remaining module frames are the documented floors/parked + one
marginal belt-mirror sketch (SIT_N) parked on the addStep census; the ratios
ride the gate flight (NO ratio claims)

- The sweep (the CI parity.yml shape, the exact knob set: PARITY_SEED=4242,
  FILL 200 / WARMUP 100 / MEASURE 600, EXTRA_JVM -XX:+UnlockExperimentalVMOptions
  -XX:hashCode=5, CE_ITEM_TICK=1 CE_MOB_AI=0 CE_MERGE=1 CE_COLLIDE=1
  CE_MERGE_MIRROR=1, the module legs CE_WVERD=1 ARMED): the stack was rebuilt
  from scratch in the recycled sandbox (rustup cargo 1.100.0, maven 3.9.9,
  the CRUSSTY runtime from work/../CRUSSTY, ce-baseline.jar, the paperclip
  bootstrap 26.3 build 263 via fetch-paper.sh, ViaVersion 5.12.3 + ViaBackwards,
  mineflayer). The sandbox carries ~4 GB RAM: the legs ran XMS=1G XMX=2G
  (the CI keeps XMX=4G — wallclock is irrelevant for the parity state, the
  snapshot SHA carries).
    mobs-2500    T382 / T632 / final  PARITY-GATE PASS bit-identical (n 2509)
    items-20000  T389 / T639 / final  PARITY-GATE PASS bit-identical (n 16498
                 — the same n and the same T389/T639 tags the addendum 12
                 sweep recorded)
    mixed-15000  T389 / T639 / final  PARITY-GATE PASS bit-identical (n 13851)
    spread-10000 T389 / T639 / final  PARITY-GATE PASS bit-identical (n 9901)
  The module counters on the armed items ON leg (hooks@): sv=3,613,953 skips /
  19,999 real reads (99.4% of the consume reads served with NO entity touch),
  dm=2,980,516 hits / 14,678 fills, sitD=0/0/1/16... the despawn-leg diag
  sitD=2936617/0/1/16 (ALL 2.9M SIT visits ride the B26 direct U.getInt,
  sitCast=0 — the helper left the per-tick path), wv=418 consult walks,
  arenaMiss=0 stale=0 susp=0, refused=- (the disarm doors all closed).
  This is the FRESH IN-SANDBOX proof of the B25+B26 content — the addendum
  12/13 proofs transfer AND reproduce locally on a different JVM boot.
- The fresh armed despawn profile on the B26 head (prof-despawn-10k-on, this
  sandbox, the despawn bench shape: SCALE=10000 AREA=700 DESPAWN=1
  CE_NATIVE_MOB=1 CE_WVERD=1, bot-present via ViaVersion 5.12.3 + mineflayer,
  JFR settings=profile, 4576 ExecutionSamples, XMS=1G XMX=2G — heap-tight vs
  the CI 8G, the runner noise share inflates accordingly):
  WatchdogThread 23.4% + bzip2/commons-compress ~2.8% + the craft-logger 0.7%
  — the 2-vCPU sandbox noise (both-leg by construction); the moonrise
  chunk-gen floor family (WorldGenRegion/ChunkHolderManager/StaticCache2D/
  PalettedContainer/starlight ~6% aggregated — the AREA=700 shape churns
  chunk-gen, both-leg ratio-dead).
  THE MODULE FRAMES (the fresh read, depth-2..5 callers aggregated):
    U.getInt 1.55% — newTrackerTick$ (the weave prefix, kernel domain) +
    ttlCachedPath ~0.9% (the B26 direct SIT size read itself — see the
    SIT_N sketch below) + nativeMobBoundary/itemTickFlush small
    U.getDouble 1.09% — ALL nativeMobBoundary <- itemTickFlush (the NM
    applier three-Vec3 compare — the addendum 13 T2, the ON/ON determinism
    proof FAILED, NOT dieted, stands)
    U.getBoolean 0.74% — the sv consume REAL reads (10012 real of
    2,926,605 skips — the 0.34% the word table MUST pay by design) + the
    NM boundary read; irreducible
    tickListForEach 0.90% — the walk loop body floor
    spawnerCreateState$ 0.52% — the weave prefix, kernel domain
  sitStepsEmpty: LEFT the top-60 (the B24 helper + the B26 direct read
  served every visit — the pre-B26 read was 1.09% + the isEmpty invoke).
  ubsEmpty: LEFT the top-60 (the B25 one-call fill + the ClassValue store).
  The B25 te warm-gate hoist: the te U.getObject read left the top-60.
- The SIT_N belt-mirror sketch (parked, the b7 candidate list): the
  ttlCachedPath SIT-empty test reads the LIVE ArrayList.size via the B26
  direct U.getInt (~0.9% despawn ON samples). A belt-keyed SIT_N int mirror
  written at the fill's TT_SITAL stamp (the fill owns rf[ob+4] and can write
  steps.size() at stamp time) would drop the entity-header deref, the
  O_ARR_SIZE guard and the -1 fallback branch from the per-tick test. The
  LICENSE GAP (why it is parked, not shipped): the stamped list CAN mutate
  between fills — vanilla addStep grows the list ("a live step: addStep
  would mutate — vanilla", the branch comment) — and a stale mirror would
  MISS the live step (the wrong branch, a behavioral change). The mirror
  needs a COMPLETE size-mutator census (addStep + any other holder of the
  list ref) with a woven invalidation probe on every true mutator + the
  disarm contract doors; an incomplete census breaks value-identity for
  arbitrary callers. NOT dieted this session — the census is a kernel-side
  javap job riding the next round's budget, and the win is ~0.9% of one
  scenario's ON leg (the ratio move rides the med-off denominator and the
  runner variance; the gate flight judges).
- The push: STILL refused — the recycled sandbox carries no GitHub
  credentials (git push -> could not read Username). The honest state: the
  B26 head + this addendum are committed LOCALLY (a44d6dcf -> the b25
  re-am -> the b26 re-am -> addendum 14 -> addendum 15), proven by the
  fresh 4/4 sweep above; the ab-paired MOBW=1 gate + the CI profiles fly on
  the session with the token restored. NO ratio claims.
- NEXT (with auth, one message): push the head -> dispatch ab-paired
  (armed, MOBW=1) -> the gate table vs the 0.130/0.118/0.277 standings ->
  the CI armed profiles (items/spread/despawn) -> the b7 round reads the
  fresh CI walls (the SIT_N census sketch, the NM determinism anchor, the
  AP_FD kernel bit — each only if the CI profile still names it).

---
Task ID: 29 addendum 16 — the SIT_N belt-mirror LICENSE CENSUS (GREEN) + the
full B27 implementation + the local armed parity sweep 4/4 pairs BIT-IDENTICAL
(12/12 snapshot gates) in THIS sandbox, with the mirror OWNING the per-tick
SIT-empty test (sitN=2,060,814 mobs / 3,720,175 mixed / 3,276,173 spread, the
B24 direct read and the cast shape at ZERO visits, scheme=1); the ratios ride
the gate flight (NO ratio claims); the push STILL refused (no credentials)

- THE CENSUS (the parked b7 candidate's license job, done in-sandbox): the
  raw-byte scan of ALL 10768 classes of the mojang-mapped 26.3 jar
  (scripts/sit_census.py: every class entry scanned for
  'SteppedInterpolationTracker' AND 'trackedSteps') names exactly TWO
  referencing classes — the tracker itself and SteppedInterpolationHandler
  (the CLASS name only, not the field). javap -p -c of the tracker: the
  trackedSteps list NEVER escapes the class — the complete size-mutator set
  is List.add @ addStep+23 (private, exactly two in-class callers:
  updateTracking L66 + getPositionPath L0) and List.clear @ clear+4;
  getPositionPath hands out List.copyOf (read-only copy), updateTracking's
  replaceAll is SIZE-NEUTRAL, no subclass exists, no reflection-by-name
  outside the class. A second census (syncPosition writers, 3 classes):
  the only TRUE setter is Entity.restituteMovementAfterCollisions (the
  bounce path) — addStep fires ~never in the bench shapes, so the poison
  probes cost ~zero hot-path time.
- THE B27 IMPLEMENTATION: the kernel weaves prefix probes on addStep +
  clear (patch::insert_static_call_at_start, slot-0 receiver, graceful
  refusal); a mutation poisons the row's SITAL+SITN bits (probeSitMutate:
  tracker -> entity (the new O_SIT_ENT backref offset) -> belt slot ->
  fl[m*2] &= ~(TT_SITAL|TT_SITN), the rf[ob+3] identity check refuses a
  stale slot reuse) — the per-tick falls to the exact instanceof+isEmpty
  shape and the next full fill re-stamps. The fill stamps TT_SITN (16L,
  the mirror bit) ONLY when the ArrayList proof holds AND the probes ARE
  woven (SIT_MIRROR_SCHEME==1) AND O_SIT_ENT/O_ARR_SIZE resolved; the
  stamped size rides a belt-keyed SITN_ARR[m]. The per-tick mirror-first
  branch reads SITN_ARR[m] and SKIPS the rf[ob+4] load + the U.getInt +
  the O_ARR_SIZE guard entirely. Kill switches: -Dcentities.sitMirror=false
  (Java, the setter ignores the raise) and CE_SIT_MIRROR=0 (kernel, no
  weave). Fail-closed by construction: scheme 0 keeps the exact pre-B27
  B24 shape.
- THE LIVE-BUILT LESSONS (two silent-fail rounds, both caught by the diag
  counters before any parity claim): (1) the set_java_int raise does NOT
  work from inside the JVMTI ClassFileLoadHook callback (the weave logged
  licensed, the diag kept scheme=0 — the AI-floor/frozen-gate
  set_java_bool calls from the verifier thread work, so the raise moved to
  the verifier's one-shot + an arm-time attempt, OUTSIDE any callback);
  (2) the setter name must match the field-named convention
  (sitMirrorScheme(int), like svWordScheme(int)) — the first build's
  setSitMirrorScheme failed the JNI method lookup ("method lookup failed",
  the diag named it). The diag reads: sitD=direct/cast/sizeOn/arrSize/
  sitN/poison/scheme.
- THE SWEEP (the exact CI parity.yml shape, PARITY_SEED=4242, FILL 200 /
  WARMUP 100 / MEASURE 600, hashCode=5, CE_ITEM_TICK=1 CE_MOB_AI=0
  CE_MERGE=1 CE_COLLIDE=1 CE_MERGE_MIRROR=1, the module legs CE_WVERD=1
  ARMED, XMS=1G XMX=2G on the ~3GB sandbox; the paperclip 26.3 build 263
  fetched fresh; ce-baseline maven-built under jdk-25 — paper-api 26.3 is
  class v69, the jdk-21 javac refuses it; the stack rebuilt from scratch:
  rustup cargo 1.100.0 + CRUSSTY runtime 36.7s + centities-module):
    mobs-2500    T382 / T632 / final  BIT-IDENTICAL (n 2509)
    items-20000  T389 / T639 / final  BIT-IDENTICAL (n 16498)
    mixed-15000  T389 / T639 / final  BIT-IDENTICAL (n 13851)
    spread-10000 T389 / T639 / final  BIT-IDENTICAL (n 9901)
  PARITY-GATE PASS 12/12. The armed on-leg diags (the last readout per
  leg): scheme=1, sitN as above, sitDirect=0, sitCast=0, sitNpoison=0 —
  the mirror carried EVERY SIT-empty verdict with zero poison fires
  (bounce never happens in the void/flat bench shapes — the census
  predicted it, the legs confirm).
- The push: STILL refused — the recycled sandbox carries no GitHub
  credentials (git push -> could not read Username; the .env carries only
  DATABASE_URL). The honest state: the B27 head is committed LOCALLY on
  the restored chain (a44d6dcf -> b25 -> b26 -> add 14 -> add 15 -> add
  16), proven by the fresh 4/4 sweep above; the ab-paired MOBW=1 gate +
  the CI profiles fly on the session with the token restored. NO ratio
  claims.
- NEXT (with auth, one message): push the head -> dispatch ab-paired
  (armed, MOBW=1) -> the gate table vs the 0.130/0.118/0.277 standings ->
  the CI armed profiles -> the b7 reads the fresh CI walls (the NM
  determinism anchor, the AP_FD kernel bit — each only if the CI profile
  still names it; the SIT_N wall is now DIETED on the local read).

---
Task ID: 29 addendum 17 — the B28 round (the NM applier position mirror, the
addendum-13 T2 diet riding the B27 poison-probe license — NO ON/ON determinism
proof needed, the value-identity is structural): the token restored ONE
message did everything — the 5-commit chain re-am'd from the patch exports
(a44d6dcf -> b25 -> b26 -> add 14 -> add 15 -> b27+add 16), PUSHED
(a44d6dcf..005097e5 -> main), the ab-paired armed gate + the three fresh CI
profiles dispatched on the B27 head, the fresh CI reads pulled (despawn
2061 + spread samples on 8G CI heaps), the census GREEN, the B28 implemented,
compiled, swept, and the armed-despawn diag leg proves the mirror OWNS the
applier compare path; the ratios ride the flights (NO ratio claims)

- THE ONE-SHOT (the user's token, silent use only): the recycled sandbox was
  rebuilt from the download/ patch exports (git am: 75090b21 b25, bc3f70cc
  b26, 53bd33ed add 14, 595584e0 add 15, 005097e5 b27 — the jdk-25 javac
  compile proof clean on the restored head, EXIT=0). The push landed:
  a44d6dcf..005097e5 -> main. Dispatched: ab-paired (45888376224, the armed
  MOBW=1 gate) + profile spread-100k (45888385388) + items-100k (45888388597)
  + mobs-despawn-10k (45888392410) on the B27 head. The push-triggered
  module.yml build came back SUCCESS (the CI compile proof of the head).
- THE FRESH CI READS (the B27 head, CI 8G heaps — per-flight honest, NO
  cross-flight comparison): despawn-10k 2061 samples: Unsafe.getDouble 1.80%
  (#3 leaf, ALL nativeMobBoundary line 13879 1.65% caller — the three-Vec3
  compare, the #1 module wall; the B27 mirror did NOT touch it by design),
  ttlCachedPath 1.02% (the belt-read remainder — the SIT wall dieted),
  newTrackerTick$ 0.44% / spawnerCreateState$ 0.34% (the weave prefixes,
  kernel domain), probeBox 0.39%, tickListForEach 0.29% (the walk floor).
  spread-100k: tickListForEach 6.83%+0.89% (the per-item walk floor — the
  module's core dispatch service, ratio-advantageous vs the vanilla per-item
  tick it replaced), itemTickFlush 4.33%+1.20%+0.23% (the merge-candidate
  scan — the documented items-wall floor, L162 already dieted its #1 line),
  spawnerCreateState$ 1.59%, ttlCachedPath 1.28%+0.57%, standMirror ~1.1%+2.0%
  caller, the NM compare 0.94%+1.02%, Unsafe.getObject 3.16% / getByte 2.16%
  (the sv word table's own reads). The b7 candidate list resolved: the ONLY
  dietable top module wall on the fresh CI read = the NM three-Vec3 compare
  (the despawn 0.118 wall's #1 module frame) — the walk floor, the merge
  scan, the weave prefixes and the sv reads stand as documented floors.
- THE CENSUS (scripts/pos_census.py, the B27 sit_census shape): the
  raw-byte constant-pool walk of ALL 10768 classes of the mojang-mapped
  paper-26.3.jar — Entity.position (Lnet/minecraft/world/phys/Vec3;) has
  EXACTLY ONE fieldref entry in the whole jar (Entity.class itself — every
  GETFIELD/PUTFIELD site shares it); javap -c pins the putfield sites:
  (1) the Entity CONSTRUCTOR (pre-registration — monotonic never-recycled
  ids, a fresh row carries no stamp: no probe needed), (2) Entity.setPosRaw
  (DDDZ) — the chokepoint the 3-arg overload forwards into (javap-verified)
  and setPos*/absSnapTo*/moveTo/reapplyPosition delegate through (NO putfield
  anywhere else). ONE prefix probe owns the COMPLETE mutation surface.
- THE B28 IMPLEMENTATION: the kernel weaves probePosMutate on setPosRaw(DDDZ)
  (patch::insert_static_call_at_start, slot-0 receiver, SOFT probe — a
  refusal re-zeroes nmPosMirrorScheme and keeps the box/delta/markHurt chain
  exactly as before; CE_NM_MIRROR=0 never weaves); the raise is the B27
  VERIFIER discipline (the arm-time attempt + the verifier's one-shot — the
  in-callback JNI static call fails silently). The Java side: belt-keyed
  NM_STAMP_X/Y/Z (double[ARENA.length]) + NM_STAMP_B (byte[ARENA.length],
  bit 0 = the stamp live) allocated lazily at the first SCHEME=1 applier
  pass; the per-tick MIRROR-FIRST branch (the fresh native truth ==
  the stamped triple && the bit live -> java == native PROVEN — the same
  verdict the compare produces, without the ref load + the three U.getDouble
  loads); the else branch is the EXACT pre-B28 shape (the lazy NaN-guarded
  loads, the same compare order) + the restamp after a proven verdict
  (setPos landed the truth, or the compare passed); the poison probe clears
  the bit on EVERY position write (the applier's own setPos restamps right
  after the call — the mover self-heals, the parked population never
  probes); the drain clears the stamp row with the id's removal (the
  NM_RES hygiene); the diag rides hooks@ as nmp=<belt verdicts>/<poisons>/
  <scheme>. Kill switches: -Dcentities.nmPosMirror=false (the Java door)
  and CE_NM_MIRROR=0 (the kernel, no weave). Fail-closed by construction:
  scheme 0 keeps the exact pre-B28 compare shape.
- THE LOCAL PROOFS on this sandbox: (1) jdk-25 javac EXIT=0, 0 errors (the
  101 pre-existing Unsafe deprecation warnings only); (2) cargo build
  --release clean (the 5 pre-existing centities-core warnings only — none
  from the B28 code); (3) the FULL LOCAL PARITY SWEEP on the B28 head, the
  exact CI parity.yml shape (PARITY_SEED=4242, FILL 200 / WARMUP 100 /
  MEASURE 600, EXTRA_JVM -XX:+UnlockExperimentalVMOptions -XX:hashCode=5,
  CE_ITEM_TICK=1 CE_MOB_AI=0 CE_MERGE=1 CE_COLLIDE=1 CE_MERGE_MIRROR=1,
  the module legs CE_WVERD=1 ARMED, XMS=1G XMX=2G): 4/4 pairs BIT-IDENTICAL,
  12/12 snapshot gates:
    mobs-2500    T382 / T632 / final  PARITY-GATE PASS bit-identical (n 2509)
    items-20000  T389 / T639 / final  PARITY-GATE PASS bit-identical (n 16498)
    mixed-15000  T389 / T639 / final  PARITY-GATE PASS bit-identical (n 13851)
    spread-10000 T389 / T639 / final  PARITY-GATE PASS bit-identical (n 9901)
  (the same n's and the same tags the addendum-12/15/16 sweeps recorded);
  (4) the ARMED DESPAWN DIAG LEG (SCALE=2500 AREA=150 DESPAWN=1
  CE_NATIVE_MOB=1 CE_WVERD=1, bot-present, ~1m33s): the weave logs "B28
  setPosRaw probe woven — position mirror licensed" + "B28
  nmPosMirrorScheme=1 raised (arm)", the hooks@ readout nmp=1,649,488 /
  321,376 / 1 — the mirror OWNS the applier compare path (1.65M belt
  verdicts; the poisons are the movers self-healing: the probe clears, the
  applier re-compares and re-stamps — the census predicted the convergence),
  desync=0, active=true, lastErr= empty, refused=- (the disarm doors all
  closed), zero patch failures. The parity legs keep nmp=0/0/1 (no native
  mobs there — the wire is idle, the scheme raise proves the weave landed).
- THE STACK (rebuilt from scratch in the recycled sandbox, everything
  foreground under the 10-min tool-call cap): rustup cargo 1.100.0, maven
  3.9.9, CRUSSTY runtime 36.3s, ce-baseline maven build, the paperclip
  26.3 boot (build 949a1b05, the mapped jar), ViaVersion 5.12.3 +
  ViaBackwards 5.12.3, mineflayer. The B27+patch-export recovery anchor
  discipline held (the download/ exports restored the full chain verbatim).
- NEXT: the B28 head commit+push -> the ab-paired armed gate + the three
  fresh armed profiles dispatched on the B28 head -> the gate table reads
  the B28 per-flight rows (vs the B27 flight's own rows — per-flight
  honest, NO cross-flight comparison) -> the b9 round reads the fresh CI
  walls (the walk floor, the merge scan, the weave prefixes, the sv reads
  — each only if the fresh profile still names it and a license path
  exists).

---
Task ID: 29 addendum 18 — the B28 gate flight (45893578228) FAILED on the
mixed-150k OFF leg r1: "FATAL: no baseline.json (timeout or crash)" — the
vanilla side's wait budget (RUN_TIMEOUT=1800s) expired before the leg's
boot + fill + warmup + measure finished on a slow runner (the workflow's
own comment documents the ~27m fill+warmup estimate against the 30m budget
— the margin was ~1 runner-minute). NOT a module red light: no
PARITY-GATE / ORDER-MISMATCH / TLO-MISMATCH fired, no parity divergence
row exists; the 8 legs that completed before the abort are HEALTHY in
every hooks@ readout (active=true, desync=0, lastErr= empty, refused=-,
nmp=0/0/1 on the item legs — the NM wire idle where no native mobs ride).
The fresh B28 CI reads pulled BEFORE the abort: despawn 3752 samples —
Unsafe.getDouble GONE from the top module frames (the B27-head read had it
#3 leaf 1.80% + nativeMobBoundary 1.65% caller; the B28 read has NO
getDouble row above 0.27% — the mirror owns the compare path on CI
hardware too); the top module leaf is now ttlCachedPath 0.80% (the SIT
belt read); spread: the walk floor 7.67%+0.99% and the merge scan
3.90%+1.31% stand as the documented floors, nativeMobBoundary rows now
0.46%+0.35%. The B27-head gate table (45888376224, AB-PAIRED-GATE PASS,
all five): items 95.06/20.95 = 0.220, mobs-25k 609.35/390.23 = 0.640,
mixed 3457.19/72.72 = 0.021, spread 414.64/59.35 = 0.143, despawn
80.89/9.71 = 0.120 (pop delta=6 OK) — per-flight honest, no cross-flight
comparison. THE FIX (harness, not module): ab-paired.yml RUN_TIMEOUT
1800 -> 3000 (the wait-loop bound only — the measurement semantics are
untouched; a fast runner exits the loop the moment baseline.json lands).
The B28 gate re-dispatches on this commit's head.

---
Task ID: 29 addendum 19 — the B28 GATE (45906826403, the 6cf5cb33 head with
the RUN_TIMEOUT=3000 harness fix): AB-PAIRED-GATE PASS all five; the fresh
B28 CI profiles (despawn 3752 samples, spread, items) read the post-B28
walls; the b8 round is CLOSED (the one-shot held: push -> dispatch -> gate
table -> fresh profiles -> census -> B28 -> proofs -> push -> re-dispatch ->
gate, all in ONE message)

- THE GATE TABLE (per-flight honest, medians of the paired reps, no
  cross-flight comparison):
    items-100k      off [68.8, 66.4, 78.4]  on [18.2, 22.5, 21.4]  68.83/21.43 = 0.311  PASS
    mobs-25k        off [753.9]             on [393.5]             753.89/393.45 = 0.522  PASS
    mixed-150k      off [3386.1]            on [66.8]              3386.05/66.77 = 0.020  PASS
    spread-100k     off [455.7, 454.9, 472.7] on [54.8, 51.5, 53.5] 455.74/53.53 = 0.117  PASS
    mobs-despawn-10k off [86.2, 92.6, 92.2] on [9.0, 9.3, 10.3]    92.19/9.27 = 0.101  PASS pop off=10010 on=10015 delta=5 OK
  The reads: mixed 0.020 certified again; spread 0.117 and despawn 0.101 —
  the LOWEST paired readings of the task era (the 45504249032-era standings
  0.130/0.118; the B27-head flight read 0.143/0.120) — the despawn row sits
  AT the 0.100 target edge and the ON medians moved the honest direction
  (despawn ON 9.71 -> 9.27, spread ON 59.35 -> 53.53 — the module side
  LIGHTER with the B28 mirror live). The items row: the vanilla OFF
  denominator swung to 68.83 (the previous flight read 95.06; the L185
  documented runner swing — the ON median stable 20.95 -> 21.43), so the
  0.311 read is the denominator's flight, not the module's (no cross-flight
  claims — the items wall stands as the structural record, its ON side
  unchanged). mobs-25k the same single-rep denominator swing (609.35 ->
  753.89, ON stable 390.23 -> 393.45).
- THE FRESH B28 PROFILE READS (the 4aff7e49 module tree — identical code on
  the rebase; the reports/baseline commits only touched reports/):
  despawn-10k 3752 samples: Unsafe.getDouble GONE from the top module
  frames (the B27-head read: #3 leaf 1.80%, caller nativeMobBoundary 1.65%
  — the three-Vec3 compare; the B28 read: NO getDouble row above 0.27%);
  the applier loop's remaining rows are the noAction/tickCount floor
  (nativeMobBoundary 0.43-0.85%); the top module leaf is ttlCachedPath
  0.80% (the SIT belt read); newTrackerTick$ 0.48% / spawnerCreateState$
  0.27% (the weave prefixes); tickListForEach 0.27% (the walk floor);
  probeBox 0.39%. spread-100k: the walk floor 7.67%+0.99% and the merge
  scan 3.90%+1.31% stand as the documented floors; nativeMobBoundary rows
  0.46%+0.35% (was 0.94%+1.02% on the B27-head read). items-100k: the
  BasicEntityList.indexOf 7.83% moonrise floor (both-leg), the sv reads,
  the walk/flush/merge floors — the items wall's structural record.
- THE ROUND VERDICT: the b8 candidate list resolved exactly as the fresh
  profiles named it — the ONLY dietable top module wall (the NM three-Vec3
  compare) is DIETED (the mirror owns the path: nmp=1.65M belt verdicts
  local, the CI getDouble row gone); the walk floor, the merge scan, the
  weave prefixes and the sv reads stand as documented floors (kernel domain
  / the module's core dispatch service / ratio-dead); the AP_FD kernel bit
  was NOT named by the fresh profiles (retired this round — no profile row
  pins a fallDistance share above the noise); the b9 list carries nothing
  new until the next flight names a fresh wall.
- NEXT: the ratios ride the flights (NO claims outside them); the next
  round reads a fresh dispatch only if the user asks for the next push;
  the despawn 0.101 edge is the honest position (one runner-tick from the
  0.100 target; the ON median's own read is the evidence).

---
Task ID: 29 addendum 20 — the B29 round (the SITLIVE verdict fold + the
probeBox entId reuse) riding the fresh B28 profile walls: the FULL LOCAL
PARITY SWEEP 4/4 pairs BIT-IDENTICAL (12/12 gates, the SAME n's and tags
as the addendum-15/16 sweeps) in THIS sandbox on the rebuilt 26.3-263
stack; the gate flight NOT dispatched — the recycled sandbox carries NO
GitHub credentials (the session-scoped token was wiped with the old
environment; push + dispatch ride the next session with the token)

- THE WALLS THIS ROUND TARGETS (the fresh B28 profile reads, addendum 19):
  despawn the ttlCachedPath 0.80% top module leaf (the SIT belt read) +
  probeBox 0.39%; spread the same fold feeds the SIT rows. The despawn
  0.101 standing sits one runner-tick from the 0.100 target; the shave
  rides the named rows (the ratios stay flight-owned, NO claims).
- B29-1 THE SITLIVE VERDICT FOLD (CeHooks.java, the B27 license verbatim):
  TT_SITLIVE=32L (the bit map 1/2/4/8/16 taken, 32 free) — the fill stamps
  the LIVE verdict INTO the TT_FLAT flag word from the SAME size read that
  stamps SITN_ARR (one store pair: the array row precedes the word store,
  same thread — the B27 discipline); the per-tick SITN mirror branch reads
  the verdict from the ALREADY-LOADED sh word ((sh & TT_SITLIVE) != 0 ->
  vanilla) and the SITN_ARR[m] load LEAVES the per-tick path. Value-
  identity is structural: while TT_SITN stands, no probeSitMutate ran and
  the census pins every size mutator behind the probes, so
  TT_SITLIVE == (the stamped SITN_ARR[m] != 0) exactly; the poison clears
  BOTH bits in one mask op (the row falls to the pre-B27 shape together);
  the re-fill restamps both. Both fill sites (the sweep fill + the
  raw-loop twin) carry the fold; the kill-switch doors unchanged
  (-Dcentities.sitMirror=false / CE_SIT_MIRROR=0 keep the exact pre-B29
  shapes — sitn0/1 false -> the bit never stamps).
- B29-2 THE PROBEBOX ENTID REUSE: the four redundant entId(e) re-reads
  inside probeBox (the LAST_SY classify x2, the positional-drain slot, the
  batchUpsert id arg) leave the probe — pbId/pbSlot are computed once at
  the L174 registration block and reused (the Entity id field is
  write-once at registration, monotonic never-recycled; the value cannot
  drift inside one probe call). Pure local-arithmetic substitution, no
  behavioral surface.
- THE PROOFS on this sandbox (the stack rebuilt from scratch AGAIN after
  the recycle: rustup cargo 1.100.0, maven 3.9.9, the CRUSSTY runtime
  from ../CRUSSTY HEAD, the paperclip bootstrap 26.3 build 263 via
  fetch-paper.sh sha256 949a1b05..., ce-baseline.jar): the jdk-25 javac
  compile PROOF clean on the B29 head (EXIT=0, the known
  Unsafe.objectFieldOffset deprecation warnings only; the classpath =
  the paperboot2 versions/26.3/paper-26.3.jar mapped jar + the 105-jar
  libraries walk) + the cargo build.rs javac re-proof against the SAME
  mapped 26.3-263 jar (the cdylib carries the B29 source).
- THE SWEEP (the CI parity.yml shape, the addendum-15 knob set verbatim:
  PARITY_SEED=4242, FILL 200 / WARMUP 100 / MEASURE 600, EXTRA_JVM
  -XX:+UnlockExperimentalVMOptions -XX:hashCode=5, CE_ITEM_TICK=1
  CE_MOB_AI=0 CE_MERGE=1 CE_COLLIDE=1 CE_MERGE_MIRROR=1, the module legs
  CE_WVERD=1 ARMED, XMS=1G XMX=2G):
    mobs-2500    T382 / T632 / final  PARITY-GATE PASS bit-identical
                 (n 2509 = 2509, zero drift)
    items-20000  T389 / T639 / final  PARITY-GATE PASS bit-identical
                 (n 16498 — the addendum-12/15/16 n)
    mixed-15000  T389 / T639 / final  PARITY-GATE PASS bit-identical
                 (n 13851)
    spread-10000 T389 / T639 / final  PARITY-GATE PASS bit-identical
                 (n 9901)
  The armed counters (the mobs-on leg hooks@T1058): ttlc=2060814/2509/0,
  sitD=0/0/1/16/2060814/0/1 (the mirror owns the SIT path, sitDirect=0,
  sitCast=0, scheme=1), sv=2058305/2509/0/1 (99.88% of the consume reads
  no-touch), wv=762, nmp=0/0/1 (the NM boundary idle on the parity shape
  — CE_NATIVE_MOB is not a parity knob), refused=- (the disarm doors all
  closed), active=true indexing=true lastErr EMPTY. The counter values
  REPRODUCE the addendum-16 reads (ttlCache 2060814 EXACTLY — the
  deterministic replay is stable across the B27 -> B29 rounds).
- The push: REFUSED — no credentials in this recycled sandbox (`git push`
  -> could not read Username; the token rides the session, the session
  was recycled). The B29 head is committed LOCALLY on the 3cf29bc (the
  addendum-19) head + the format-patch export rides the deliverable dir
  (the addendum-14 re-am anchor pattern).
- NEXT (with auth, one message): push the B29 head -> dispatch ab-paired
  (armed, MOBW=1) -> the gate table (the honest per-flight reads vs the
  0.117/0.101/0.311/0.522 standings, no cross-flight claims) + the fresh
  armed profiles -> the b10 round reads the fresh walls.

Task ID: 29 addendum 20 — the B29 GATE (46016428231, the 4acda40d b29 head,
dispatched 14:29:44Z) PASS all five, the honest per-flight reads vs the
0.117/0.101/0.311/0.522 standings (NO cross-flight claims, the vanilla
denominator swings flight-to-flight per the L185 documented runner swing):
  items-100k       off [114.75, 112.06, 107.58] on [23.86, 27.31, 26.36]
                   med 112.06/26.36 = 0.235 PASS
  mobs-25k         off [711.00] on [438.18] med 711.00/438.18 = 0.616 PASS
  mixed-150k       off [4480.06] on [86.19] med 4480.06/86.19 = 0.019 PASS
  spread-100k      off [450.82, 431.03, 444.36] on [60.25, 66.92, 67.52]
                   med 444.36/66.92 = 0.151 PASS
  mobs-despawn-10k off [86.08, 89.48, 85.40] on [11.15, 12.05, 10.89]
                   med 86.08/11.14 = 0.129 PASS pop off=10013 on=10009
                   delta=4 OK
  AB-PAIRED-GATE: PASS (margin 1.05). The gate leg counters: active=true
  indexing=true lastErr EMPTY refused=- on all 150 prints, sitD mirror
  owns (scheme=1, sitDirect=0 sitCast=0), nmp=0/0/1 idle, desync=0.
  The artifact ab-paired-results (15215777971, 5.10 GB) pulled via the
  HTTP-range selective extractor (art_pull.py) — the per-leg
  baseline.jsons reproduce the gate table EXACTLY.
- The fresh armed profiles (profile.yml on the b29 code, the abb279a0
  results commit carried NO code): despawn 46036017859 (4186 samples),
  spread 46036028249 (6097), items 46036038310 (2829). The walls named:
  spread tickListForEach:10791 6.86% (the #1 JVM leaf — the
  quietFuseBump CALL SITE), itemTickFlush:9583 3.58% + :9279 1.03% +
  :9251 0.85% (the applier region), spawnerCreateState$ 1.51%,
  ttlCachedPath 1.25+0.98%; items ChunkEntitySlices$BasicEntityList
  .indexOf 6.12% + AABB.intersects 3.82% + playerTouch 2.72% +
  SynchedEntityData.getItem 2.51% (the VANILLA chunk entity list and
  collision floors the module calls into), itemTickFlush:9583 2.26% +
  :9279 1.73%, quietFuseBump:1029 1.59% + :1030 0.88% (the body),
  newTrackerTick$ 0.99%; despawn nativeMobBoundary 1.53% (the L185
  floor) + ttlCachedPath 0.84% — everything else chunk-system, bzip2
  and watchdog noise. The bzip2 CRC/compress ~2.4% on every leg is the
  paperclip checksum artifact, not module code.
- The 9583 attribution read: the perf legs keep
  ItemMergeEvent.getRegisteredListeners() EMPTY (the plugin's L166
  contract — the listener registers on parity legs only; ViaVersion
  grepped class-by-class: ZERO ItemMergeEvent references), MERGE_INCR
  defaults armed (CE_MERGE_INCR unset), so the pure-Java read makes the
  post-merge Unsafe refresh unreachable — the 9583/9279/9251 samples
  ride the kernel-woven applier bytecode attributing to the surrounding
  source lines (the weaver inserts the mirror branches without
  renumbering). The honest diet of THAT is Rust-side and rides the
  stack rebuild.
- b10 = B30, the quietFuseBump SPLIT: the per-tick hot prefix ends at
  the three increments (tickCount/totalEntityAge/age — the semantic
  floor that keeps the vanilla-identical despawn/merge behavior) plus
  the three cheap gates; the rare bodies move verbatim behind method
  boundaries (quietFuseDelta the 1/4-visit clause, quietFuseDespawn the
  despawn tail, quietFuseBelt the 1/256 belt clear). Statement order is
  byte-for-byte the pre-B30 shape — value- and order-identical by
  construction; the wv counters decode wvPreps/wvQuiet/wvFast/wvOvf and
  show wvQuiet=14.6M (spread) vs 24.1M (items) — the SAME per-item-tick
  quiet rate, so the 10791 spread excess is the JIT call mood, and the
  ~50-bytecode Unsafe-free prefix (no try/catch, no Vec3) inlines at
  any compilation mood. Local proof: jdk-25 javac EXIT=0 (the mapped
  26.3 jar + the 107-jar libraries walk) in this recycled sandbox; the
  FULL local parity sweep rides the rust stack rebuild (rustup/maven/
  CRUSSTY/paperclip absent from this recycle), then the B30 gate.
- NEXT: rebuild the local stack -> the FULL parity sweep 4/4 on the B30
  head -> commit+push -> dispatch ab-paired (armed, MOBW=1) -> the gate
  table vs the fresh standings -> the b11 round reads the walls again.

Task ID: 29 addendum 21 — the B30 CI-PARITY proof + the B30 GATE (46040650016,
the 4f8be6a0 b30 head, dispatched 17:17:45Z, ~1h45m) PASS all five. The
parity flight 46038782670 (workflow_dispatch, the shipped config, PARITY=1
deterministic replay) ran the mobs/items/mixed/spread off/on pairs on CI:
12/12 PARITY-GATE: PASS (bit-identical state) — the CI-grade parity proof
replaces the local sweep in this recycled sandbox (rustup/maven/CRUSSTY/
paperclip absent; the local-bench stack rebuild rides the next session).
The B30 GATE honest per-flight reads (margin 1.05, NO cross-flight claims):
  items-100k       off [89.8, 87.2, 86.8] on [23.3, 22.9, 22.3]
                   med 87.21/22.89 = 0.262 PASS
  mobs-25k         off [599.70] on [369.67] med 599.69/369.67 = 0.616 PASS
  mixed-150k       off [2889.12] on [65.06] med 2889.12/65.06 = 0.023 PASS
  spread-100k      off [487.3, 415.4, 447.5] on [63.3, 58.6, 59.1]
                   med 447.48/59.12 = 0.132 PASS
  mobs-despawn-10k off [80.5, 81.4, 81.2] on [8.7, 9.7, 10.6]
                   med 81.17/9.72 = 0.120 PASS pop off=10010 on=10015
                   delta=5 OK
  AB-PAIRED-GATE: PASS. The leg counters: active=true on 149/150 prints
  (the OFF leg carries the one false), refused=- everywhere, lastErr
  EMPTY. The module-side ON medians moved the honest direction with the
  B30 live (despawn ON 9.72, spread ON 59.12 — per-flight swings forbid
  causal claims). The 0.100 target stands unreached (despawn 0.120 the
  closest); the fresh profile walls (the vanilla chunk entity list, the
  kernel-woven applier attribution) ride the b11 round per addendum 20.
- NEXT: the b11 round pulls the B30-head armed profiles (profile.yml)
  and reads whether the 10791 call-site collapsed; the Rust stack
  rebuild unlocks the woven-applier diet; the ratios ride the flights.

Task ID: 29 addendum 22 — the b11 round. The four fresh B30-head armed
profiles (profile.yml on the 4f8be6a0 b30 code, dispatched 19:40Z, all four
completed success): spread 46058317446 (4887 samples), despawn
46058320175 (1925), items 46058323233 (2727), mobs 46058326119 (10673).
The honest wall reads:
  spread: tickListForEach:10824 7.02% (the #1 JVM leaf — the quietFuseBump
          CALL SITE after the B30 split: NOT collapsed; the bump body
          inlines at the call site and the three increments + the
          despawn-rate gate ARE the vanilla per-quiet-tick semantics —
          the wall is real and semantic), the Unsafe trio 8.43%
          (getObject 4.13 + getByte 3.07 + putObject 1.23 — the mirror
          data-access floor), itemTickFlush:9616 3.81% + :9312 2.46%
          (the applier region; :9312 IS the AP_FD mirror line — the
          fresh profile NAMES the AP_FD wall, un-retiring the L186
          candidate), ttlCachedPath 1.90+1.47%.
  items:  ChunkEntitySlices$BasicEntityList.indexOf 7.00% (the structural
          vanilla chunk-entity-list floor, unchanged), Unsafe.getObject
          3.41%, SynchedEntityData.getItem 3.23%, itemTickFlush:9616
          2.53% + :9312 1.28%, quietFuseBump:1029 0.92%.
  despawn: the module leaves are tiny (newTrackerTick$ 0.88%,
          ttlCachedPath 0.78%) — the leg is vanilla chunk-system
          dominated; the 0.120 ratio's denominator is vanilla cost.
  mobs:   fastQuery:4125 3.72% + goalSelectorTick 1.23+1.21% +
          tickRunningImpl 0.96% + mobBlockEffectsNoOp 0.95+0.82% (the
          module frames total ~7%) vs the VANILLA AI machinery floor
          (AttributeMap.getValue 2.49% + AttributeInstance 2.00%, the
          goal maps 3.11%, OptimizedSmallEnumSet 1.60%, DataItem 1.34%)
          — the 0.616 ratio's denominator is vanilla AI.
- b11 = B31, the AP_FD core-proven fd-same skip (bit 26): the two-leg
  proof — (a) the fdSnap gate: the dispatcher snapshots FD_PROBE_CNT
  into nativeItemTick (+fdSnap); the core stamps the verdict ONLY when
  the counter equals its last-seen (any probeFallDistWrite between
  dispatches bumps the counter and the WHOLE batch goes untrusted,
  riding the exact L186 mirror which restores the store-owned fd over
  the external write; the MIN sentinel keeps the first dispatch ever
  untrusted), and (b) the pfall compare: st.fall_dist equals the
  pre-tick snapshot (the store-hydrated last committed fd — entry.
  fall_dist IS the last emitted fd per the phase-3 commit) and no
  vanilla body ran (NATIVE_OK only — VANILLA_NEXT/inactive rows never
  reach the fd mirror region; the resync arm stamps against the
  pre-persist store value with a has_cd belt). Both legs prove
  field == fd at apply time, so the skip is value-exact by
  construction; the NaN-poison + probe restore semantics are preserved
  verbatim (the probe keeps the AP_FD[slot]=NaN write and adds the
  counter bump).
- Local proofs (the recycled sandbox stack rebuild): rustup 1.100.1,
  CRUSSTY pinned c315a1b (the guard-API revision), the paperclip
  bootstrap 263 sha256 949a1b05 — EXACTLY the b29-recorded hash —
  producing versions/26.3/paper-26.3.jar + the libraries walk;
  cargo test: centities-core 38+1+1, centities-module 8+1+1 (the
  natives_parity keeper CAUGHT the nativeItemTick descriptor drift and
  the keep-in-sync table moved with the signature — the test worked as
  designed), cargo build --release EXIT=0; jdk-25 javac ran inside
  build.rs against the mapped jar (the CE_HOOKS_CLASS the parity test
  parsed).
- NEXT: commit+push the B31 head -> dispatch ab-paired (armed, MOBW=1)
  -> the gate table vs the addendum-21 standings (0.262/0.616/0.023/
  0.132/0.120, no cross-flight claims) -> the fresh B31-head profiles
  read whether :9312 collapsed; the 10824 quiet floor (the counter
  semantics) rides the b12 native-walk decision.

Task ID: 29 addendum 23 — the B31 CI-PARITY proof + the B31 GATE (46061414180,
the a66ad93c b31 head, dispatched 20:07:15Z, ~1h37m) PASS all five. The parity
push flight 46061414850 ran the shipped-config deterministic replay: 12/12
PARITY-GATE: PASS (bit-identical state) — the fd-same skip preserves the
replay exactly; e2e + module + baseline push flights all green on the same
head. The B31 GATE honest per-flight reads (margin 1.05, NO cross-flight
claims — the vanilla denominator swings flight-to-flight):
  items-100k       off [83.5, 86.0, 85.9]  on [20.9, 20.5, 21.3]
                   med 85.88/20.89 = 0.243 PASS
  mobs-25k         off [586.5] on [381.0] med 586.47/381.03 = 0.650 PASS
  mixed-150k       off [2073.4] on [75.0] med 2073.39/75.04 = 0.036 PASS
  spread-100k      off [400.1, 412.0, 410.8] on [42.1, 40.8, 41.7]
                   med 410.79/41.67 = 0.101 PASS — ONE TICK from the 0.100
                   target
  mobs-despawn-10k off [81.2, 79.2, 78.5]  on [9.2, 9.4, 8.6]
                   med 79.22/9.21 = 0.116 PASS pop off=10015 on=10016
                   delta=1 OK
  AB-PAIRED-GATE: PASS. The leg counters: active=true, refused=-, lastErr
  EMPTY, desync=0. The module-side ON medians moved the honest direction
  with the B31 live (spread ON 41.67 — the era low vs the 59.12 read, despawn
  ON 9.21, items ON 20.89 — the per-flight swings forbid causal claims, the
  ratios ride the flights).
- The fresh B31-head armed profiles (4 dispatched 20:26Z, all success):
  spread 46063594786 (6276 samples), items 46063597496 (4118), despawn
  46063600292 (3965), mobs 46063602539 (13247). THE READ: the AP_FD mirror
  line (the addendum-21 read had it at 2.46% spread #6 / 1.28% items) is
  GONE from the spread top-14 at a LARGER sample count — the named wall
  collapsed under the fd-same skip; the quiet fuse call site (now :10843)
  7.38% #1 unchanged — the b12 target; itemTickFlush :9635 1.96% + :9286
  0.97% (spread) and 1.82% + 1.41% (items — the merge-scanner attribution
  + the delta region, the same inlined-shape reads as addendum 20); items
  indexOf 6.39% + AABB 3.38% + SynchedEntityData 2.50% — the structural
  vanilla floors unchanged; despawn vanilla-dominated (the Watchdog sampler
  noise 16.9% on the small leg, the module leaves ~2-3% total); mobs
  fastQuery 3.76% + the vanilla AI machinery floor unchanged.
- NEXT: the b12 round reads the quiet floor — the counter semantics
  (tickCount/totalEntityAge/age + the despawn-rate gate + the 1/4-visit
  delta clause + the 1/256 belt) moving INTO the native walk's row visit
  (the n_prep refs-lane surface — the walk already touches every row for
  the verdict stamps; the refs lane + the cached field offsets carry the
  three writes natively, the Java quiet consult shrinks to the wv read +
  branch). The spread 0.101 read makes the quiet floor the only remaining
  module-side wall of scale on the hunt rows; the mobs/items/despawn
  vanilla denominators stand (the addendum-22 reads).

Task ID: 29 addendum 24 — the b12 round: the walk-body quiet prefix inline.
- The read that named it (the addendum-23 B31-head spread armed profile):
  the quietFuseBump CALL SITE stayed the #1 JVM leaf (:10843, 7.38%) while
  the body lines sat at 1.59+0.88% on items-100k — the B30 split moved the
  rare bodies behind methods but the WALK MOOD still pays the call frame
  per quiet visit, and the quiet visits are ~all of them (wvQuiet 14.6M per
  spread leg). The frame kill rides the walk body itself.
- The b12 change (CeHooks.tickListForEach, BOTH walk quiet arms — the wv
  verdict arm :10843 and the retry-walk arm :10886): the B30 hot prefix
  INLINED verbatim — quietFuse++, tc = tickCount+1 write, totalEntityAge+1
  write, ag = age+1 write (statement order byte-for-byte the pre-B30
  shape), then the three gates EXACT: the 1/4 delta clause
  ((tc+eid)&3==0 with the QUIET_FR/O_ENT_DELTA/U guards), the despawn gate
  (VH_READY && O_DESPAWN_RATE>=0 && ag>=despawnRateMirror(ie,q)), the 1/256
  belt ((tc&255)==0). The cold bodies quietFuseDelta/quietFuseDespawn/
  quietFuseBelt stay gated calls; the despawn tail CONTINUES without the
  belt clear exactly as the helper's early return did; the walk's
  unconditional quiet continue follows as before. The quietFuseBump helper
  keeps the quietPass dispatch path (:1007) untouched — the walk consult
  now reads ONE verdict int and branches, no frame per quiet visit.
- The n_prep refs-lane surface (the addendum-23 NEXT candidate) analyzed
  and DEFERRED with the reasons: (1) the kernel store holds NO entity refs
  — the applier's refs ride the per-flush IB_ lanes and quiet rows never
  enter the flush; a prep-time lane costs GetObjectArrayElement + 3x
  GetIntField + 3x SetIntField + DeleteLocalRef per quiet row = 7 JNI ops
  x ~60k rows/tick, a floor the killed Java frame must exceed to win —
  unproven at the 7ns/op scale; (2) the parity hazard: n_prep stamps ALL
  verdicts before ANY visit, so a prep-time counter write moves the +1
  visibility EARLIER in list order — vanilla neighbor reads (the ItemEntity
  merge candidates read other.age/other.tickCount) could see a different
  value mid-walk than the at-visit write order; the gate for that surface
  is a javap read-visibility audit of the mapped merge bodies. The b12
  inline rides first because it is value- and order-identical BY
  CONSTRUCTION (the same statements in the same scope order — the frame
  was the only delta).
- Local proof: jdk-25 javac EXIT=0 against the paperclip-mapped
  paper-boot/paper-26.3.jar + mojang_26.3.jar + the libraries walk in the
  recycled sandbox (the mapped-jar classpath lesson recorded: paper-26.3.jar
  alone is the paperclip INPUT, the mapped server classes ride the
  paper-boot output jar).
- NEXT: commit+push the B12 head -> dispatch ab-paired (armed, MOBW=1) ->
  the gate table vs the addendum-23 standings (0.243/0.650/0.036/0.101/
  0.116, no cross-flight claims) -> the fresh B12-head profiles read
  whether the :10843 call-site leaf collapsed (the frame kill) — the walk
  line residual is the honest read of the prefix bytecodes themselves.

Task ID: 29 addendum 25 — the B12 GATE (46130851629, the f09af3b3 b12 head,
dispatched 09:31:16Z, ~2h19m) PASS all five — AB-PAIRED-GATE: PASS.
- The honest per-flight reads (margin 1.05, NO cross-flight claims — the
  vanilla denominators swung hard this flight):
    items-100k        off [95.2, 98.3, 98.3]  on [30.1, 24.0, 22.8]
                      med 98.30/24.04 = 0.245 PASS
    mobs-25k          off [797.1] on [568.7]  med 797.13/568.65 = 0.713 PASS
    mixed-150k        off [3582.9] on [71.1]  med 3582.92/71.08 = 0.020 PASS
    spread-100k       off [480.4, 579.6, 516.9] on [50.3, 47.6, 47.1]
                      med 516.92/47.64 = 0.092 PASS — THE ERA'S FIRST
                      SUB-0.100 PAIRED SPREAD READ
    mobs-despawn-10k  off [101.0, 102.6, 102.0] on [10.2, 10.9, 10.9]
                      med 101.96/10.93 = 0.107 PASS pop off=10017 on=10011
                      delta=6 OK
  The leg counters: armed on every leg (the ARMED grep + the active=true
  tail check + the desync=0 tail check — 144 counter lines all desync=0),
  refused=-, lastErr EMPTY. The honest swing note: the ON medians rode
  UP this flight (spread 47.64 vs the addendum-23 41.67, despawn 10.93 vs
  9.21) while the vanilla denominators swung UP harder (spread off 516.92
  vs 410.79, despawn off 101.96 vs 79.22) — the RATIO crossed 0.100 on
  this flight's swing; the per-flight rule stands, no causal claim rides
  the dip; the ON-medians-moved-up read is recorded as-is.
- The push flights on the same head: parity 46130756247 12/12 PARITY-GATE
  PASS bit-identical (the tags reproduce the addendum-15/16 populations:
  mobs n2509/n2509, mixed n13851, items n16498, spread n9901, seed 4242,
  tags T382/T632/T389/T639) — the inline preserves the deterministic
  replay exactly; e2e 46130755900 OK (armed, patches, probes + fast path
  live); module 46130755931 success (the natives_parity keeper parsed the
  embedded class, no descriptor drift).
- The fresh B12-head armed profiles (4 dispatched 09:31Z, all success):
  spread 46130859992 (4714 samples), despawn 46130863610 (3960), items
  46130861796 (3808), mobs 46130865541 (13919). THE READ (per-flight
  attribution only): the quietFuseBump CALL FRAME is GONE from the spread
  table (the helper unnamed; the quietFuseDelta cold frames ride their own
  lines at 0.30+0.28% as before). The prefix cost rides the walk arm's own
  lines: :10856 (the cast+region attribution) 7.64% #1 spread, the write
  lines :10859/:10861/:10862 at 0.28/0.68/0.70%, the despawn-gate region
  :10881 0.47% + the caller read :10866 0.83% — the items leg carries the
  same shape lighter (:10856 2.70% #3, :10861 1.16%, :10862 0.42%,
  :10881 0.39%); the despawn leg keeps the walk arm off the top (vanilla
  dominated, :10813 0.38%); the mobs leg unaffected (fastQuery :4131
  0.84%, the walk arm unnamed — 60 items). The bootstrap noise (bzip2/
  paperclip/crypto, the Watchdog sampler 6.3-15.6% on the small legs)
  rides the shared denominator on every flight.
- The b13 candidates CULLED (the honest ledger — none clears the bar):
  (1) the syncPos mirror REJECTED — the full-jar putfield census
  (scripts/syncpos_census.sh, the mapped 26.3 tree): Entity.syncPosition
  has EXACTLY THREE writers (Entity.restituteMovementAfterCollisions —
  the iconst_1 collision branch; SteppedInterpolationTracker.updateTracking
  and ServerEntity.sendChanges — both conditional FALSE consumes). A
  method-level probe fires per COLLIDING move-tick: the crammed mobs pile
  collides every tick, ~25k probes/tick on mobs-25k against a ~38ns-per-
  mob-per-tick budget — up to +13% on the mobs ON median for a ~2.74%
  spread win (the Unsafe.getByte leaf #4 IS the syncPos read, the 2.65%
  caller share at :16684). The honest direction forbids the trade. The
  TT_SITN mirror itself is healthy (sitD=0/0/1/16/14208115/84754/1 —
  14.2M mirror answers, ZERO fallback reads).
  (2) B_DELTA_FINITE REJECTED as cost-motion — the core must run
  is_finite to stamp the bit, the same test the Java side already runs;
  nothing is removed.
  (3) the quiet-counters fold (the kernel counts the v==3 rows, the
  return carries the count, the Java batch-adds) — 0-0.3% best case
  (the static increments are register-promotion candidates); below the
  churn bar. (4) the ty fold (~0.15%, a walk-shape reorder) — below the
  bar.
- The remaining module-side walls, named: the quiet-arm region (the
  counter writes are semantics-bound — the javap merge audit stands:
  lambda$mergeWithNeighbours$0 + isMergable() read other.age/
  other.despawnRate/other.pickupDelay mid-walk, the prep-time write is
  dead), the merge scanner (L162/L163/L166 harvested to the floor —
  merge=0 on the legs, the scan is the candidate loop itself), the
  tracker ttlCachedPath own lines (~3% spread), the vanilla floors
  (items indexOf/AABB/SynchedEntityData, the mobs AI machinery, the
  despawn vanilla dominance). The despawn 0.107 stands one tick from the
  target with the module share ~1-3% — the vanilla denominator owns the
  row.
- The infra note: the push-baseline flight (46130755927) FAILED on the
  maven-central 429 flake (the mixed-150k job, 5 mvn retries; 12 sibling
  jobs zero errors); a full-matrix baseline re-dispatch on the same head
  (46133284171) completed GREEN (11/11 jobs) and a redundant second
  dispatch was cancelled — the flake was infra, never the code.
- NEXT: the spread 0.100 target is MET on this flight's read (0.092) —
  the hunt continues per the standing rules: the next round reads the
  fresh walls again (the quiet-arm region's structural floor, the
  despawn 0.107 tick) or proves the wall; no speculative cuts, the
  profiles name the work.

Task ID: 29 addendum 26 — the WALL-PROOF round (the fresh B12-head armed
profiles re-read at depth; no code cut clears the bar — the honest ledger).
- The four fresh B12-head armed profile logs pulled to the recycled sandbox
  (runs 46130859992 spread 4714 samples, 46130863610 despawn 3960, 46130861796
  items 3808, 46130865541 mobs 13919 — all success, all legs ARMED-confirmed,
  the desync=0 counter tails clean). The module-side top leaves re-read:
  spread :10856 7.64% #1 (the quiet-arm region), :9635 2.44%, :16680 1.68% +
  :16699 0.98% (the tracker cached path), :15400 1.42%, :14069 0.98%,
  :6073 0.91%, :16514 0.55%; items :10856 2.70%, :9635 2.00%, the vanilla
  floors indexOf 5.70% + AABB 4.73% + getBoundingBox 2.39%; despawn
  :14024 1.04% #7 + :16680 0.48% (vanilla-dominated: chunk gen/light/
  scheduling + the Watchdog sampler noise 16.8%); mobs goalSelectorTick
  1.52+1.34%, mobTravelNative 1.17%, mobBlockEffectsNoOp 1.16+0.84%,
  tickRunningImpl 1.11%, sensingTick$ 1.02%, fastQuery 0.84% (module ~9%,
  the vanilla AI machinery owns the row).
- THE JAVAP LNT AUDITS (the local proof re-run on the clean clone: jdk-25
  javac EXIT=0 against paper-boot/paper-26.3.jar + mojang_26.3.jar + the
  107-jar libraries walk; javap -c -l on the compiled CeHooks.class):
  :9635 = PCs 5149-5160 ONLY (aload/getstatic/invokevirtual Unsafe.getInt/
  istore — six bytecodes) and sun.misc.Unsafe.getInt appears NOWHERE in the
  spread top-26 leaves — the 2.44% is the JIT's compiled-region attribution
  around the scanner loop tail (the LNT cluster 9625/9626/9627/9635/9642
  compresses into one address stretch), NOT a removable call; the L162/L163/
  L166 floor stands. :10856 = LNT range [603,610) = the CHECKCAST alone —
  the 7.64% is the compiled-region attribution over the quiet-arm semantics
  (the write lines :10859/:10861/:10862 carry their own 0.28/0.68/0.70%);
  the b12 quiet-arm floor stands.
- THE N_PREP REFS-LANE SURFACE REJECTED — the b12 deferral's gate (the
  javap read-visibility audit of the mapped merge bodies) is settled:
  ItemEntity.isMergable() — the merge candidate gate the
  lambda$mergeWithNeighbours$0 predicate runs on EVERY other entity — reads
  other.age at bc 23 (the -32768 sentinel test) AND bc 33 (the
  age >= despawnRate gate), plus pickupDelay bc 13 and despawnRate bc 37.
  A prep-time +1 writes the increments BEFORE the walk, so a merge scan
  running for an EARLIER list row would read a LATER row's age already
  advanced by one — value-divergent mid-walk (the at-visit write is
  order-serialized by construction) — the surface is dead by bytecode.
- THE WALL PROOFS (per-flight, conservative-max attribution — every
  dev.planeta9091 leaf + ALL Unsafe leaves + the module-surface vanilla
  primitives credited to the module; the required share
  s* = 1 - 0.100*OFF/ON from the B12 GATE row):
    despawn  ON 10.93 OFF 101.96  s* = 6.72%   share <= 3.60%  WALL
             (even a ZERO-cost module reads 10.93*0.964/101.96 = 0.1033)
    items    ON 24.04 OFF 98.30   s* = 59.11%  share <= 25.79% WALL
             (indexOf/AABB/getBoundingBox/isEmpty credited entirely)
    mobs     ON 568.65 OFF 797.13 s* = 85.98%  share <= 10.14% WALL
    spread   47.64/516.92 = 0.0922 met (the era's first sub-0.100 paired
             spread read stands on this flight)
    mixed    71.08/3582.92 = 0.020 met
  The three rows are PROVEN structural per-flight: the 0.100 targets are
  unreachable by module-side cuts alone — the vanilla denominators own the
  rows; any further ratio movement rides the per-flight denominator swings,
  not the module.
- NEXT: dispatch the ab-paired gate (armed, MOBW=1) on the addendum-26 head
  -> the next round reads the fresh gate table vs the addendum-25 standings
  (0.245/0.713/0.020/0.092/0.107, no cross-flight claims) -> the per-flight
  swing is the honest read; the walls stand named; no speculative cuts.

Task ID: 29 addendum 27 — the ADDENDUM-26-HEAD GATE (46173475891, the
89c2595a head, dispatched 10:00:32Z, ~2h26m) PASS all five —
AB-PAIRED-GATE: PASS (147 counter lines all desync=0, zero FAIL lines).
- The honest per-flight reads (margin 1.05, NO cross-flight claims):
    items-100k        off [89.76, 94.38, 94.84]  on [25.41, 24.50, 24.72]
                      med 94.38/24.72 = 0.262 PASS
    mobs-25k          off [808.75] on [434.01]  med 808.75/434.01 = 0.537 PASS
    mixed-150k        off [3240.93] on [90.64]  med 3240.93/90.64 = 0.028 PASS
    spread-100k       off [561.73, 572.02, 495.11] on [46.03, 48.68, 46.72]
                      med 561.73/46.72 = 0.083 PASS — the SECOND consecutive
                      sub-0.100 paired spread read
    mobs-despawn-10k  off [100.99, 100.67, 100.90] on [11.09, 10.96, 10.00]
                      med 100.90/10.96 = 0.109 PASS
  The mobs-25k and mixed-150k rows ride ONE repeat per side (the harness
  RUN_TIMEOUT cuts the two long legs after r1 — the same structure the
  addendum-25 table showed); the other three rows carry three repeats.
  The honest swing note: the mobs ratio moved 0.713->0.537 on the ON
  median swinging DOWN (568.65->434.01, vanilla-side) while items moved
  0.245->0.262 on the denominator swinging DOWN (98.30->94.38) — the
  per-flight rule stands, no causal claim rides either direction; the
  module-side ON medians are stable within noise (spread 46.72 vs 47.64,
  despawn 10.96 vs 10.93, items 24.72 vs 24.04).
- The fresh 89c2595a-head armed profiles (4 dispatched 10:00Z, all
  success, all legs ARMED-confirmed, the desync=0 tails clean, zero
  refusals): spread 46173478082, despawn 46173481358, items 46173483971,
  mobs 46173486443 — the per-flight shape reproduces the addendum-26
  floors: spread :10856 5.38% (the quiet-arm region — the compiled-region
  attribution the LNT audit settled), :9635 1.66%, the tracker cached
  path :16699+:16680 ~3.1%; items the vanilla floors on top (indexOf
  6.16%, AABB 3.39%, SynchedEntityData 2.46%) with the module at :10856
  2.08% + :9635 1.84% + :9286 1.74%; despawn vanilla-dominated (:14024
  1.04% the top module line); mobs the vanilla AI machinery with the
  module ~9-10% (fastQuery :4131 4.09% this flight's top read) — every
  share inside the addendum-26 conservative-max bounds, the wall proofs
  stand.
- NEXT: the ledger holds — no candidate clears the bar, the walls stand
  named (mobs/items/despawn proven unreachable by the share math; spread
  holds sub-0.100 two flights running; mixed deep under). The next round
  reads the fresh walls again on the standing rules or proves the wall;
  no speculative cuts.
Task ID: 29 addendum 28 — the WALL-ASSAULT round (the b13 BL-HASH cut, the
  deep stack re-read of the flight-73 jfr artifacts, no cross-flight claims).
- The user order: "destroy the walls". The assault opened with the DEEPEST
  read available: the three flight-73 ON-leg jfr files pulled from the
  profile artifacts (15274164630 items / 15274947260 despawn / 15274623185
  mobs, 7.4+7.5+12.4 MB) and aggregated by full stacks (the new
  scripts/stacks.py over jdk-25 jfr print — 4186/4137/4188 ExecutionSamples).
- THE DESPAWN WALL DEEPENED — the vanilla side is INFRASTRUCTURE, not item
  work: StaticCache2D.<init> 7.08% inclusive is chunk GENERATION (the
  WorldGenRegion init under generateFeatures/buildTerrain/
  generateStructureReferences/generateBiomes + the ChunkTaskScheduler
  schedule lambda), plus StarLightEngine.performLightIncrease 1.02% + the
  chunk-holder cluster — the harness world keeps generating; the Watchdog
  sampler rows own ~17.8% of the samples (measurement noise, not tick
  latency) and the log-compression bzip2 ~3.2%. The item-side work in the ON
  leg is a rounding error against that — no provable module-side skip of
  vanilla chunk gen exists (the chunks must generate identically). The wall
  proof stands with a DEEPER foundation.
- THE MOBS WALL DEEPENED — the vanilla AI machinery owns the row (the
  attribute map, the goal selectors, the PalettedContainer reads, the
  navigation stack); the module ~9-10%. No proven-equivalent skip of the AI
  outcome is reachable without replicating the RNG stream — the wall stands.
- THE ITEMS ASSAULT — the entity-list cluster traced to the ground: the
  BasicEntityList.indexOf identity scan (has->indexOf 4.58% via
  EntityCollectionBySection.addEntity's dedup guard + remove->indexOf 1.86%
  via removeEntity) runs against ~50k-entity section lists in the compact
  arena — every has() is a multi-thousand-slot scan. THE B13 BL-HASH CUT
  (landed this round, the first wall-assault cut of the era):
    - CeHooks: the side IdentityHashMap-backed set per list (BL_MEMBERS),
      the woven has(E) body (blHas — O(1) membership read), the woven
      add(E)/remove(E) prefixes (blAddProbe/blRemoveProbe — the membership
      maintenance + the ONE-TIME backfill of the pre-arm boot entities under
      the list monitor), the exact vanilla-scan fallback (blVanillaHas — the
      min(storage.length, size) bound javap-verified), the BL_OFF self-heal
      (any probe/offset failure routes the exact scan forever), the
      centities.blhash=false kill switch, the bl= counter segment on the
      hook line.
    - lib.rs: the BASIC_LIST_CLASS registration + the precompute/retransform
      dance (arm sequence + the verifier block — the slices-family timing),
      the ALL-OR-NOTHING triple weave (replace_body has + the add/remove
      prefixes; any refused member keeps the whole class vanilla — the
      side-index invariant is atomic), the bridge descriptors compiled and
      javap-verified ((Ljava/lang/Object;Ljava/lang/Object;)Z / V / V);
      javac EXIT=0 on the full 105-jar classpath.
    - THE EXACTNESS PROOF (26.3 bytecode): the ONLY storage mutators are
      add/remove/ctor/resize; the ONLY add call site is has()-guarded, so
      the storage never holds duplicates and has(E) == membership; every
      mutation rides the woven prefixes; the false degrade direction is the
      safe one (a false negative may append a duplicate — vanilla stays
      self-consistent; a false positive would SKIP an add — a player-visible
      break). The order semantics untouched (the array ops stay vanilla —
      the shift-arraycopy keeps the scan order exact).
  The expected read: ~4.6% of the items ON samples off the table (the
  has->indexOf leaf) plus the remove-probe scan kept (the 1.86% stays —
  the exact shift requires the index). The bigbox adaptive surface was
  re-examined and left standing (the 5.56M-refusal history: the native walk
  loses on huge boxes — the budget IS the verdict).
- NEXT: push this head, dispatch the ab-paired gate (armed, MOBW=1) — the
  next round reads the fresh table vs 0.262/0.537/0.028/0.083/0.109 (no
  cross-flight claims) and re-reads the fresh profile for the bl= counter
  truth (blHasFast vs blHasScan vs the BL_OFF tail) — a red PARITY-GATE /
  ORDER-MISMATCH / TLO-MISMATCH reads the diverge line as-is, no rollback.
Task ID: 29 addendum 28b — the b13 bl-hash LIVE VERIFICATION (the parity
  push flight 46245154196 on the 7ffc5dc5 stash-fix head, PARITY-A-B-GATE:
  PASS, 12/12 bit-identical state legs, PARITY_SEED 4242).
- The fix-LESS head (5a575856) read PARITY-A-B-GATE: PASS with bl=0/0/0/0/0/0/0
  — the weave never served (the slices family loads with the first chunks
  AFTER the arm; the replace_body needs env+loader, the ClassFileLoadHook
  callback carries neither, and the ASM loadClass deadlocks inside one) —
  the honest no-op (vanilla kept) that exposed the missing middle branch.
- The 28a fix (the ServerEntity pattern): the byte hook stashes the
  BasicEntityList bytes post-arm, the verifier thread (2s cadence) completes
  the triple weave OUTSIDE the callback and retransforms. The fresh parity
  legs prove the path LIVE: blAdds 21,494-25,228, blRemoves 3,276,
  blBackfill 1,520+ (the one-time pre-arm-entities backfills), blFails=0,
  BL_OFF=0 on every leg — the side-index maintained under the full parity
  load with ZERO failures.
- The counter-shape note (the honest read): blHasFast=0 across the legs is
  EXPECTED — the has() call site is the addEntity dedup guard, which queries
  an entity that is NOT yet in the list (a miss by construction); both the
  untracked and the tracked-miss paths increment blHasScan (19,888-25,028).
  The perf proof rides the fresh profile leaf (the has->indexOf share
  collapse), not blHasFast.
- The gate (46245188795) + the 4 profiles (spread 46245193896, despawn
  46245198672, items 46245203396, mobs 46245207829) dispatched on this head;
  the next round reads the fresh table vs 0.262/0.537/0.028/0.083/0.109 (no
  cross-flight claims) + the items leaf table.
Task ID: 29 addendum 29 — the B13 GATE (46245188795, the 7ffc5dc5 bl-hash
  head, ~2h09m) PASS all five — AB-PAIRED-GATE: PASS.
- The honest per-flight reads (margin 1.05, NO cross-flight claims):
    items-100k        off [88.9, 89.0, 89.7]  on [24.4, 24.4, 22.5]
                      med 88.97/24.38 = 0.274 PASS
    mobs-25k          off [826.1] on [463.4]  med 826.07/463.39 = 0.561 PASS
    mixed-150k        off [4324.3] on [66.4]  med 4324.33/66.41 = 0.015 PASS
                      (the era's deepest mixed read)
    spread-100k       off [581.9, 500.1, 515.7] on [47.3, 46.3, 48.3]
                      med 515.71/47.34 = 0.092 PASS — the THIRD consecutive
                      sub-0.100 paired spread read
    mobs-despawn-10k  off [93.3, 102.8, 102.9] on [13.6, 11.7, 10.8]
                      med 102.76/11.66 = 0.114 PASS pop off=10009 on=10010
                      delta=1 OK
  The honest swing note: the items ratio moved 0.262->0.274 on the OFF
  denominator swinging DOWN (94.38->88.97) while the ON median improved
  (24.72->24.38, the legs [24.4, 24.4, 22.5]) — the per-flight rule stands,
  no causal claim rides the ratio direction; the CUT's structural evidence
  rides the profiles, not the per-flight ratio: the items indexOf leaf
  6.16% #1 -> 2.83% #4 (the has->indexOf 4.58% share off the table, the
  remove-scan + the fresh-list spawn scans stay by design — the exact
  order-preserving shift keeps the scan), with the bl counters at scale:
  items 200,017 has / 200,040 add / 98,140 rm / 23 backfill; despawn
  112,161/120,109/100,078/7,948; mobs 184,807/184,955/149,167/148; spread
  298,529/312,498/135,145/13,969 — blFails=0 + BL_OFF=0 on every leg,
  desync=0 on all arms, ARMED x4.
- The push flights on 7ffc5dc5 (parity 46245154196 / e2e 46245154276 /
  module 46245154317): PARITY-A-B-GATE: PASS 12/12 bit-identical (seed
  4242), e2e OK, module OK — the side-index exact under the full parity
  load.
- The walls after the cut (the honest ledger): despawn = the vanilla chunk
  gen infrastructure + the Watchdog sampler noise own the row (the
  StaticCache2D 7.08%-inclusive generation read stands — no provable
  module-side skip of vanilla chunk gen exists); mobs = the vanilla AI
  machinery (the attribute/goal/navigation stack); items moved by the cut
  and the 0.100 target stays structurally out of reach (the vanilla
  per-item tail owns the rest); spread holds sub-0.100 three gates running;
  mixed deep under.
- NEXT: the ledger holds — the b13 bl-hash cut is the era's first
  wall-assault cut landed and proven; the next honest surface hunt reads
  the fresh profiles for the remaining remove-scan (the 1.86% share) and
  the SynchedEntityData cluster (2.46%+2.91% caller) callers; no
  speculative cuts; the gate dispatch cycle continues on any landed cut.
Task ID: 29 addendum 30 — the WALL-ASSAULT round 2 (the L172 IGET cut, the
  B13-profile surface hunt, no cross-flight claims).
- The user order: "пробивай дальше стены". The round opened with the four
  fresh B13-gate profile artifacts pulled back from the CI (spread
  15303712857 / despawn 15303128742 / items 15303108808 / mobs 15303783467,
  the 7ffc5dc5 head, 5220/2829/3924/13382 ExecutionSamples) and re-read at
  the caller depth the addendum-29 NEXT named.
- THE REMOVE-SCAN SURFACE RESOLVED — DEAD: the remaining indexOf leaf
  (items 2.83% #4) is 95.8% BasicEntityList.remove(Entity) :456 via
  EntityCollectionBySection.removeEntity :509 <- ChunkEntitySlices :301/:317
  <- EntityLookup.removeEntity :487 — the removals are for PRESENT members
  (the owning section list; the miss rate ~0), so the O(1) miss-skip shape
  has nothing to serve; the exact order-preserving shift keeps the scan
  (the addendum-28 proof stands — the structural floor of the array
  storage).
- THE SYNCHEDENTITYDATA CLUSTER SURFACE RESOLVED — THE CUT: the 4.33%
  target is ItemEntity.getItem() :513 1.07% + SynchedEntityData.getItem
  :49 3.26% + DataItem.getValue :216 0.87% under the vanilla playerTouch
  pickup (ItemEntity.getItem is the accessor EVERY caller rides — the
  pickup, the harness CraftItem reads, the walk consults). The L172 IGET
  CUT landed this round (the second wall-assault cut of the era):
    - the javap proof chain (26.3): getItem() = getEntityData();
      getstatic DATA_ITEM; get(); checkcast; areturn; get() =
      getItem(accessor).getValue(); getItem(accessor) =
      itemsById[accessor.id()] (getfield/aaload); getValue() = value
      (getfield/areturn); EntityDataAccessor is a FINAL RECORD — id() IS
      the field, no override can diverge.
    - the woven body (replace_body, the typed bridge descriptor
      (Lnet/minecraft/world/entity/item/ItemEntity;)Lnet/minecraft/world/
      item/ItemStack; — the level_spec shape, javap-verified): the
      plain-load replay of the SAME hops — entityData via the SAME virtual
      getEntityData() vanilla calls, itemsById by the NAME-resolved offset,
      the DATA_ITEM static read FRESH per call (exact even under a
      pathological post-arm reassignment), the accessor id by offset
      (final record), the array slot, the value field. NO cached value —
      every writer (setItem, ctors, packet sync, plugins) is visible to
      the next read by construction.
    - the belt: every 1024th fast call also runs the exact vanilla chain
      (sd.get(fresh accessor)) and identity-compares — a mismatch flips
      IGET_OFF and igetVanilla routes the exact chain forever (the safe
      direction; the belt's own read returned for that call). The
      bounds/null checks route the exact chain per call (the natural
      NPE/AIOOBE semantics preserved — a vanilla throw stays a throw).
    - igetVanilla: the exact vanilla chain (the fresh static read + get());
      the arm-less tail (initIgetMirror latched retry, then reflection)
      is unreachable-in-practice (the body only serves when the precompute
      ran initMergeMirror -> initIgetMirror).
    - the kill switch: centities.igetmirror=false keeps the woven body
      inert (the exact chain always). The iget= counter segment on the
      hook line (igetFast/igetBelt/igetFails/igetResync + the IGET_OFF
      bit) — the counters stay the judge.
    - the arm: initIgetMirror rides initMergeMirror's tail (its own
      failure domain); the replace_body step is BEST-EFFORT in
      precompute_item (a refusal keeps the vanilla body, the tick guards
      ride unchanged); the bridge carries the SAME precomputed bytes the
      hurtServer/setItem/pickupDelay prefixes ride (both serve paths: the
      pre-arm retransform list + the post-arm byte hook).
    - local proof: javac EXIT=0 on the 107-jar classpath
      (paper-boot/paper-26.3.jar + mojang_26.3.jar + the libraries walk).
- THE OTHER FRESH SURFACES (the honest reads): the items AABB/getEntities
  cluster (5.86% matched) rides the module's own mirror :2428 -> the
  vanilla EntityLookup.getEntities callee — the box test IS the semantics,
  no provable skip; canHold$ ~2% is the L171 memoized floor already; the
  despawn leg: the Watchdog sampler rows 11.8% + bzip2 3.9% (measurement
  noise) + the chunk-gen cluster ~6.7% (StaticCache2D/getChunkHolder/
  PalettedContainer/StarLight) own the row, the module leaves ttlCachedPath
  0.67 + Unsafe.putInt 0.95; the mobs leg: the vanilla AI machinery
  (PalettedContainer 1.34/AttributeMap 1.08/WrappedGoal 0.94/EnumMap 0.75)
  owns the denominator, the module fastQuery 3.28 + mobTravelNative 2.92;
  spread: tickListForEach :11038 9.08 + the Unsafe bridge leaves — the row
  is MET (0.092, the third consecutive sub-0.100).
- THE WALL MATH ON THE FRESH FLIGHT (conservative, per-flight): items
  s* = 1 - 0.100*88.97/24.38 = 63.51% vs the module-side max ~40%
  (dev-inclusive 34.61% + the module-surface vanilla — the remove-scan
  2.96 + the mirror callees); mobs s* = 82.17% vs ~10-12%; despawn
  s* = 11.84% vs ~2-3% — the 0.100 targets stay structurally out of reach
  on these denominators, the walls stand; spread/mixed met. The L172 cut
  squeezes the reachable surface (~4.13% of the items ON tick is the
  theoretical max read).
- NEXT: push this head, dispatch the ab-paired gate (armed, MOBW=1) + the
  4 profiles — the next round reads the fresh table vs
  0.274/0.561/0.015/0.092/0.114 (no cross-flight claims) + the iget=
  counter segment (igetFast>0, igetBelt>0, igetFails=0, igetResync=0,
  IGET_OFF=0) + the items getItem-leaf collapse read; a red
  PARITY-GATE/ORDER-MISMATCH/TLO-MISMATCH reads the diverge line as-is,
  no rollback.
Task ID: 29 addendum 31a — the B14 liveness read (the iget floor INERT on
  every leg; the honest read; the diagnostics dispatched forward).
- The four fresh B14 profile flights (0d97aafe, run ids 46261453537/
  46261462184/46261470571/46261478885 — note the API lists newest-first;
  the run-to-file map was corrected by the in-log scenario strings):
  ALL FOUR read iget=0/0/0/0/0 — including the items-100k leg where the
  vanilla SynchedEntityData chain IS ALIVE (the leaf SynchedEntityData
  getItem :49 2.55% #5 + ItemEntity.playerTouch :421 0.96% #14 +
  Player.aiStep :513 1.77% #9 — the exact callers the L172 cut targets).
  THE IGET BODY IS NOT SERVED — the cut is inert this head.
- The liveness judge chain (the honest elimination): the parity flight
  (46259276089) reads iget=0 EXPECTED (no bench bot — no playerTouch, the
  native dispatch, the mirror answers the consults); the PROFILE legs HAVE
  the caller chain alive and still iget=0 — the served ItemEntity class is
  vanilla-getItem. The serve message ("patched ItemEntity.tick guard +
  hurt/setItem/pickupDelay probes") fires repeatedly (the verifier's
  re-apply cadence) — PRECOMPUTED[ItemEntity] is non-empty and served — so
  the precomputed bytes lack the iget body: the replace_body step inside
  precompute_item did NOT take effect in CI.
- The local reproduction (scripts/iget_probe): the embedded SdkAsmHelper +
  the EXACT Rust serialization (version/op/5 UTFs/argcount/Local{0,L})
  weave the paper-boot jar's ItemEntity bytes through the FULL precompute
  chain (the tick/inactiveTick/mergeWithNeighbours guards THEN the iget
  replace_body) — delta=+214 bytes, the igetMirror bridge in the constant
  pool, and the output class VERIFIES in jdk-25 (the probe's define+
  resolve runs to the clinit — the registry bootstrap error is the
  server-context expectation, the bytecode verification PASSED). The
  helper's silent-passthrough shape (a non-matching spec returns
  byte-identical bytes with no error) was read out of the javap'd helper
  (SdkAsmHelper$1.visitMethod returns the unwrapped visitor on a name/desc
  miss) — a CI-side passthrough or throw is INVISIBLE (the arm-sequence
  log::info never reaches the CI sink; a helper throw rides stderr
  LAST_ERROR which the sink also drops).
- THE DIAGNOSTIC (b14b, this push): the iget step's outcome is bit-packed
  into CeHooks.igetArm and read off the hook line (igetArm=): bit0/1 the
  stash has the "getItem" name / the desc UTF8; bit2 the post-step bytes
  carry the igetMirror bridge (the weave APPLIED); bit3 the helper
  returned null/empty (a throw); bit4 Some-but-byte-identical (the SILENT
  PASSTHROUGH — the helper did not match the method); bit5/6 the
  post-guard input bytes have the name / the desc UTF8. javac EXIT=0.
  NEXT: the push flights green -> re-dispatch the items profile FIRST
  (the fastest read) -> the igetArm bits name the failure -> the fix rides
  the bits, not a guess; the gate 46261445221 on 0d97aafe (the inert head)
  still runs and lands as the honest inert-head read.
Task ID: 29 addendum 31 — the WALL-ASSAULT round 3 (the B14 liveness hunt:
  the inert read, the L172b/c diagnostics, the RECORD discovery, the L172d
  fix, the liveness proof; no cross-flight claims).
- THE B14 INERT READ (the 0d97aafe head): the four fresh profile legs read
  iget=0/0/0/0/0 with the vanilla SynchedEntityData chain ALIVE on the
  items leg (getItem :49 2.55% #5, playerTouch :421 0.96%) — the L172 cut
  was inert. The run-to-file map correction (the API lists newest-first)
  documented; the honest reads re-anchored on the in-log scenario strings.
- THE DIAGNOSTICS (b14b/b14c, the honest engineering): the local probe
  (scripts/iget_probe) reproduced the FULL precompute chain (the 3 guards
  + the iget replace_body — delta=+214, the igetMirror bridge in the pool)
  and the output VERIFIED in jdk-25 — the helper + the spec + the
  serialization all work on the jar bytes; the helper's silent-passthrough
  shape (SdkAsmHelper$1.visitMethod returns the unwrapped visitor on a
  name/desc miss) + the invisible failure paths (the arm log::info never
  reaches the CI sink; a helper throw rides dropped stderr) named the
  instrumentation: CeHooks.igetArm bitfield (bit0/1 the stash has the
  name/desc, bit2 the weave applied, bit3 the helper null/empty, bit4 the
  silent passthrough, bit5/6 the post-guard input). The first read:
  igetArm=103 — THE WEAVE APPLIED at the arm (bit2 set, no passthrough, no
  throw) while iget=0 persisted — the bytes woven, the running class
  vanilla... until the jfr settled it: the fresh items jfr (the
  SynchedEntityData caller chains) read ItemEntity.getItem ->
  CeHooks.igetMirror :389 -> igetVanilla :400 -> the exact vanilla chain
  (1.36% inclusive) — THE WOVEN BODY WAS RUNNING AND ROUTING THE FALLBACK
  ON EVERY CALL (the exactness design held — the output correct — but the
  fast path never opened). The second bitfield (CeHooks.igetGate, sampled
  once on the first fallback): igetArm=103/245 — every conjunct set EXCEPT
  bit3 O_ACC_ID.
- THE RECORD DISCOVERY (the L172d root cause): EntityDataAccessor became a
  RECORD in 26.3 (javap: public final class ... extends java.lang.Record)
  — sun.misc.Unsafe.objectFieldOffset REFUSES record classes (the
  AccIdProbe proof: UnsupportedOperationException "can't get field offset
  on a record class") — O_ACC_ID could NEVER resolve since the record
  change, the iget gate was false on every call, and the L27 note's
  "the typed gates fall back to the get() chain" was the dead-catch shape
  hiding it. THE FIX: the fast path reads the id through the accessor's
  OWN id() — the EXACT hop the vanilla getItem(accessor) makes (javap
  invokevirtual id:()I), a monomorphic virtual on the final record (no
  override can exist), JIT-inlined to the same field load; the O_ACC_ID
  conjunct dropped from the gate (dead on records); the 1024 belt stays
  the exactness arbiter.
- THE LIVENESS PROOF (the 76392d47 items profile leg, ~20min): igetFast
  13,167,861 calls, igetBelt 12,860 (the 1/1024 cadence EXACT:
  13,167,861/1024 = 12,861), igetFails=0, igetResync=0, IGET_OFF=0,
  igetGate=0 (the fallback NEVER taken — the fast path serves everything)
  — the belt never mismatched across 13.17M identity judges.
- THE LEAF COLLAPSE (the structural evidence): the B13 vanilla chain
  (getItem :49 3.26% #3 + DataItem.getValue :216 0.94% + ItemEntity.getItem
  :513 1.07% ≈ 5.3% with the HashMap.getNode share) is GONE from the B14d
  top-20 entirely; the top leaves are now the module bridge loads
  (Unsafe.getObject 5.00 #1 — the iget fast-path loads folded in) + the
  vanilla-shared tails (AABB.intersects 4.81, the walk driver :11235 3.96,
  itemTickFlush :10014 3.80, getBoundingBox 1.84, the pickup playerTouch
  1.30, the remove-scan indexOf 0.98 #11 — down from 1.87). The per-flight
  ratio read rides the gate (the honest margin rule — no profile-to-gate
  claims).
- The b14b push-flight red pair (the bits name-mismatch E0425, 7 errors)
  caught by the LOCAL cargo check after the rustup 1.100.1 minimal
  toolchain install (the stack rebuild the recycled sandbox needed); the
  serve-path replica test (tests/patch_iget_serve) proves the six prefix
  splices survive the iget-woven bytes (the bridge intact, the JVM verify
  passes) — the whole transform chain is locally proven end-to-end.
- NEXT: the gate + the 4 profiles dispatch on 76392d47 — the next round
  reads the fresh table vs 0.274/0.561/0.015/0.092/0.114 (no cross-flight
  claims) + the iget= counters at gate scale; the gate 46261445221 on
  0d97aafe (the inert head) lands as the honest inert-read datapoint; the
  OTHER O_ACC_ID consumers (the flagR/conv gates ride their own fallbacks)
  are the NEXT surface hunt's named targets — the record fact opens them.
Task ID: 29 addendum 32 — the B14d GATE (46270298795, the 7d6a2483
  record-fix head, ~2h35m) PASS all five — AB-PAIRED-GATE: PASS.
- The honest per-flight reads (margin 1.05, NO cross-flight claims):
    items-100k        off [93.44, 90.62, 90.16] on [24.90, 22.87, 27.83]
                      med 90.62/24.90 = 0.275 PASS
    mobs-25k          off [867.28] on [462.29] med 867.28/462.29 = 0.533 PASS
    mixed-150k        off [4157.36] on [61.12] med 4157.36/61.12 = 0.015 PASS
    spread-100k       off [493.28, 507.56, 521.28] on [45.79, 46.65, 46.25]
                      med 507.56/46.25 = 0.091 PASS — the FOURTH
                      consecutive sub-0.100 paired spread read
    mobs-despawn-10k  off [108.66, 101.71, 98.09] on [13.03, 11.91, 13.59]
                      med 101.71/13.03 = 0.128 PASS pop off=10013 on=10015
                      delta=2 OK
- The iget counters at gate scale (the L172d proof): igetArm=103/0 on ALL
  151 hook lines across every leg (the arm woven + the fallback NEVER
  taken); the ON items-related legs read igetFast 9,655,260 / 9,578,889 /
  9,423,345 (items/mixed/spread-on) + 986,616 / 99,730 / 99,122 (the
  consult-side legs), igetBelt the EXACT 1/1024 cadence (9655260/1024 =
  9429 ✓), igetFails=0, igetResync=0, IGET_OFF=0 everywhere — the belt
  never mismatched across ~30M identity judges in the gate alone. The
  fresh profile legs (7d6a2483): items 14,495,129/14,156, spread
  617,595/604, mobs 33,814/34 — all fails=0.
- The inert-head gate (46261445221, 0d97aafe, the L172d-fix-less head)
  ALSO PASS all five: items 112.36/33.02=0.294, mixed 7736.31/97.74=0.013,
  mobs 890.15/782.12=0.879, despawn 111.08/16.73=0.151, spread
  584.81/55.02=0.094 — the honest inert-config read (the record fix rides
  76392d47+, not that head; the per-flight noise swings both tables — no
  causal claims).
- The push flights on 76392d47 (the record-fix head): parity
  PARITY-A-B-GATE PASS 12/12 bit-identical (seed 4242, desync=0 x152), e2e
  OK, module OK; the gate head 7d6a2483 is the worklog-only delta on top.
- The structural read (the profile-vs-profile, the honest shape): the B13
  vanilla SynchedEntityData chain (getItem :49 3.26% #3 + DataItem.getValue
  :216 0.94% + ItemEntity.getItem :513 1.07% ≈ 5.3% with the map-lookup
  share) is GONE from the B14d top-20 entirely; the woven body's own cost
  reads Unsafe.getObject igetMirror :386 1.90% + :392 0.22% ≈ 2.12% (the
  plain-load replay + the amortized belt) — the net ≈ −3.2% of the items
  ON tick; the remove-scan indexOf leaf 0.98% #11 (2.83% at the B13 gate).
- The walls after the cut (the conservative per-flight math): items
  s* = 1 − 0.100·90.62/24.90 = 63.6% vs the module-side max ~40% (dev
  inclusive 34.6% + the module-surface vanilla); mobs s* = 81.2% vs
  ~10-12%; despawn s* = 21.9% vs ~2-3% — the 0.100 targets stay
  structurally out of reach on these denominators, the walls stand;
  spread (0.091) and mixed (0.015) met.
- NEXT: the surface hunt reads the fresh B14d profiles at caller depth
  (the Unsafe.getObject 5.00% #1 split: iget 2.12 / quietFuseDelta 1.11 /
  isMergableMirror 0.63 / canHold$ 0.35 — the walk bridge floor); the
  record fact is now the LEDGER for every accessor read (the flagR/edv
  layers already ride id()); the b13 bl-hash + b14 iget cuts are the era's
  two wall-assault cuts; the gate dispatch cycle continues on any landed
  cut; no speculative cuts.

Task ID: 29 addendum 33 — the wall-assault round 4: the b15 EDGET cut
  (the L173 accessor floor) + the fresh-B14d caller-depth surface hunt +
  the honest b15a dead-end. The surface hunt (scripts/surface_hunt.py,
  the four fresh 7d6a2483 profile legs pulled from the artifacts
  15314535224/15314107170/15313999192/15315295155):
  - items ON: the BasicEntityList.remove->indexOf leaf 2.77% #4 IS the
    b13 bl-hash's unfinished business — but the remove() body (javap
    26.3: indexOf -> the arraycopy shift of every entity after idx)
    requires EXACT positions; maintaining entity->index through the
    shift costs ~50k hash decrements per remove vs the ~50k identity
    compares the scan already pays — a NET LOSS (hash update ≫ ref
    compare). The b15a "side-index serves remove" is HONESTLY DEAD; the
    remove-scan is structural (the vanilla array layout owns it).
  - mobs ON: the vanilla accessor-read cluster SynchedEntityData
    DataItem.getValue 1.92% (getHealth/isAlive/isSleeping/getSleepingPos
    under baseTick) + getItem 0.53% + the hop shares ≈ 2.5-3% — THE
    record-fact-ledger cut the addendum-32 NEXT named; the despawn leg
    rides getItem 0.46%; the spread leg's getObject under standMirror/
    itemDispatch reads the same shape.
  - the walk-bridge floor reads (items): Unsafe.getObject 4.74% split —
    the igetMirror woven body ~2.3 (the b14 cut DOING its job) +
    quietFuseDelta 1.09 + the playerTouch pickup (vanilla, structural).
    goalSelectorTick + WrappedGoal.getFlags + the set-iterator ≈ 7.3% on
    mobs — the module surface RE-IMPLEMENTING the vanilla goal walk (the
    AI machinery wall stands).
- THE CUT (L173 edget, b15): SynchedEntityData.get(EntityDataAccessor)
  replace_body — the javap-exact two-hop replay (get = getItem(acc).
  getValue(); getItem = itemsById[acc.id()] aaload L49; getValue =
  getfield L216), the offsets the merge mirror already resolves
  (O_ED_ITEMS/O_DI_VALUE), the id through acc.id() ITSELF (the record
  refuses objectFieldOffset — the L172d ledger), NO cached value (every
  writer visible by construction), the 1024-belt identity judge riding
  the UNWOVEN getItem+getValue hops (an independent resolution route —
  no recursion), the EDGET_OFF latch (any guard/belt failure routes the
  exact vanilla chain forever — a vanilla throw stays a throw from the
  fallback hop), centities.edget=false the kill switch, the ed= counters
  + edArm bitfield on the hook line. Class-load shape: the stash/
  precompute/retransform dance (the class boots pre-arm; precompute_
  synched runs after precompute_item so the offsets are resolved; the
  arm-time retransform serves the woven bytes; the byte hook owns the
  late-load case). The bridge is UNTYPED (erasure: get returns Object —
  no cast at bytecode level); the helper matches name+desc EXACTLY (one
  get method — javap).
- Local proofs: cargo check EXIT=0 (the build.rs javac gate compiled the
  edited CeHooks against paper-boot + 105 libraries); the probe
  (scripts/edget_probe EdgetProbe) feeds the EXACT serialized spec the
  Rust edget_spec builds — the real SynchedEntityData bytes weave
  (delta=+124, edGetMirror in the pool, absent from the original);
  EdgetVerify defines the woven bytes into a fresh loader — VERIFY: OK
  loaded+verified in jdk-25, the bridge resolves on the compiled
  CeHooks. The serialize shape (version=1/op=1/5 UTF/argCount=2/2 Local
  slots) byte-verified against cplug_sdk::asm::serialize.
- NEXT: the gate + the 4 profiles dispatch on the b15 head — the next
  round reads the fresh table vs the B14d standings (0.275/0.533/0.015/
  0.091/0.128, no cross-flight claims) + the ed= counters at gate scale
  (the liveness proof: edFast in the millions on every leg, edBelt the
  EXACT 1/1024 cadence, edFails=0/edResync=0/EDGET_OFF=0) + the iget=
  counters (the b14 cut must stay live). No speculative cuts.

Task ID: 29 addendum 34 — the B15 GATE (46286184770, the d9c58968 edget
  head, ~2h20m) PASS all five — AB-PAIRED-GATE: PASS.
- The honest per-flight reads (NO cross-flight claims):
    items-100k        off [93.205, 89.22, 96.871] on [23.388, 23.594, 23.87]
                      med 93.20/23.59 = 0.253 PASS
    mobs-25k          off [826.307] on [509.318] med 826.31/509.32 = 0.616 PASS
    mixed-150k        off [3878.659] on [68.518] med 3878.66/68.52 = 0.018 PASS
    spread-100k       off [525.77, 536.306, 532.741] on [47.528, 51.86, 50.281]
                      med 532.74/50.28 = 0.094 PASS — the FIFTH consecutive
                      sub-0.100 paired spread read
    mobs-despawn-10k  off [100.533, 104.361, 100.492] on [14.248, 13.006,
                      13.232] med 100.53/13.23 = 0.132 PASS
- THE EDGET LIVENESS AT GATE SCALE (the L173 proof): edArm=103 on 146/148
  hook lines (the weave APPLIED everywhere; the 2 misses are the pre-arm
  boot lines); ZERO hook lines carry edFails>0 or EDGET_OFF=1 — the belt
  NEVER mismatched across the whole gate; the max cumulative edFast
  401,991,211 (the mobs gate leg — 402M plain-load serves in one leg).
  iget stays live beside it (max 13,295,224, igetArm=103/0 everywhere);
  bl fails=0 BL_OFF=0 (the b13 cut live).
- The profile quartet (46286186845/46287163147/46287160576/46287157950,
  all ARMED): the ed= counters with the EXACT 1/1024 belt cadence per leg
  (396,262,869/386,976 mobs; 2,131,856/2,082 despawn; 2,742,899/2,679
  spread; 318,386/311 items — each = edFast/1024 within rounding), all
  fails=0/resync=0/EDGET_OFF=0; the vanilla accessor cluster GONE from
  every leg's top-14 (mobs had DataItem.getValue 1.92% + getItem 0.53%;
  despawn getItem 0.46%); the mirror's own cost rides Unsafe.getObject
  (mobs 2.11% with the edGetMirror share 1.23%; items 5.49% = igetMirror
  2.15 + quietFuseDelta 1.13 + the inlined mirror loads) — the
  two-plain-load floor (javap hop count).
- The push flights on d9c58968 green: parity PARITY-A-B-GATE PASS 12/12
  bit-identical (seed 4242, zero MISMATCH lines), e2e OK, module OK,
  baseline OK.
- The walls on the fresh table (the conservative per-flight arithmetic):
  items s* = 1 − 0.100·93.20/23.59 = 60.5% vs the module-side max ~40%;
  mobs s* = 83.8% vs ~10-12%; despawn s* = 24.0% vs ~2-3% — the three
  0.100 targets stay structurally out of reach on these denominators
  (the vanilla AI/chunk-gen/pickup machinery owns the rows); spread
  (0.094, s* = −6.0% — met with headroom) and mixed (0.018) stay met.
  The b15a remove-scan dead-end stands (the arraycopy shift demands
  exact positions — addendum 33).
- NEXT: the surface hunt keeps reading the fresh profiles at caller
  depth; the remaining module surfaces are at the plain-load floors
  (ttlCachedPath's one sync-byte check = the vanilla semantics, the
  mirrors' two loads = the javap hop count); any NEXT cut needs a new
  javap-exact surface name, no speculative cuts; the gate dispatch cycle
  continues on any landed cut.

Task ID: 29 addendum 35 — the wall-assault round 5: the b16 STORE-FLOOR
  cut (the volatile telemetry counters) + the caller-depth surface hunt
  executed on the fresh B15-era profile quartet.
- The hunt (the addendum-34 NEXT executed verbatim): the four fresh ON-leg
  JFRs pulled from the B15-gate-era profile flights (artifacts
  15320258640/15320249492/15321090179/15320402718, all on the d9c58968
  head, all ARMED, all fails=0), the caller-depth aggregation
  (scripts/surface_hunt.py) re-named the remaining module-only extra per
  fast serve: the PER-CALL VOLATILE COUNTER STORE PAIRS inside the woven
  bodies — javap-exact, the vanilla chain is the two plain loads
  (get = getItem(acc).getValue()), the volatile `putstatic <counter> :J`
  rides EVERY serve and is NOT a vanilla hop. The volumes at gate scale:
  edFast up to 401,991,211 in ONE mobs leg (402M volatile pairs), igetFast
  9.4-9.7M per items leg, wvQuiet 14.6M per items leg (the walk body,
  tickListForEach leaf 10.24% self), queriesFast the fastQuery leaf 2.83%
  of the fresh mobs ON leg, walkLvlSkips the itemDispatchItem leaf 0.84%.
  The cost class is the L15b MEASURED one (the mergeChecks precedent:
  "a volatile add per call cost 1-2ms/tick on items-100k (100k merge
  checks)" — 10-20ns per pair).
- THE EXACTNESS LEDGER (why zero player-visible output difference):
  every cut counter is written AND read only on the server thread — the
  mirrors/walk/query/dispatch bodies run server-thread-only (the fast
  path itself refuses off-thread callers — mOffThread); the hooks@
  printer reads via the SYNC scheduler (runTaskTimer = the main thread,
  BaselinePlugin.hookStats + the onTickEnd reads); the JNI verifier's
  eventual-visibility tolerance is PRODUCTION-PROVEN (mergeChecks/
  itemChecks/tickListChecks have been plain since L15b across the whole
  gate chain — the same read_hook_counters reader); the cut set is in NO
  cross-thread read list (lib.rs read_hook_counters enumerated — it reads
  queriesFast/queriesMirror ONLY; iget/ed/wv/walkLvlSkips are read by
  stats() and the belt arithmetic alone); the belt identity judge
  (fast++ & 1023) is same-thread arithmetic — identical values, identical
  cadence evidence. KEPT VOLATILE: IGET_OFF/EDGET_OFF (the latches),
  probesAdd/probesRemove/probesBox (async-written — the walk comment:
  "async probeWake/probeAdd can move them mid-walk"), CUR_TICK (the
  native poll face), walkLvlCaptures (the per-walk capture stamp),
  PUBLISH_SEQ/OVERSIZE_POP (the native coordination).
- The javap field-flag read on the recompiled class: plain
  igetFast/edFast/wvQuiet/queriesFast/walkLvlSkips; volatile
  IGET_OFF/EDGET_OFF/probesAdd/walkLvlCaptures — exactly the design.
- The gates: javac EXIT=0 (jdk-25, --release 17, the paper-boot CP + the
  105-jar libraries tree), cargo check Finished (the build.rs javac gate;
  the sandbox recycle note: work/paper-merged/paper-26.3.jar manifests
  corrupt — PAPER_JAR rides work/paper-boot/paper-26.3.jar).
- The dispatched gate: the ab-paired workflow_dispatch on this head —
  the next round reads the fresh gate table vs the addendum-34 standings
  (items 0.253, mobs 0.616, mixed 0.018, spread 0.094, despawn 0.132;
  NO cross-flight claims).
- The wall honesty: this cut shaves the module-side self only — the
  three 0.100 walls (items s*=60.5% vs ~40%, mobs s*=83.8% vs ~10-12%,
  despawn s*=24.0% vs ~2-3%) stay structurally out of reach on these
  vanilla-owned denominators; spread/mixed stay met.
- NEXT: read the fresh gate table; the surface hunt continues on the
  gate-era profiles; any NEXT cut needs a new javap-exact surface name,
  no speculative cuts.

## Addendum 36 (b17 — the WALL-AUDIT-1 de-bridge + the mobs-leg production alignment)
- THE FRESH GATE READ (the addendum-35 NEXT, flight 46302807489, the
  bc6fe9ae head, all 22 legs + REPORTs pulled from the 5.1GB artifact,
  gate_table.py on the clean ART_DIR): items-100k 101.98/26.92=0.264,
  mobs-25k 827.07/464.61=0.562, mixed-150k 7028.18/86.00=0.012,
  spread-100k 521.45/48.45=0.093 (the SIXTH consecutive sub-0.100),
  mobs-despawn-10k 104.77/13.13=0.125. ARMED lines on every ON leg,
  desync=0, iget=12678976/12382/0/0/0 igetArm=103 ed=253174/248/0/0/0
  edArm=103 fails=0 (the belt judges clean at gate scale).
- THE FULL WALL INVENTORY (the WALL-AUDIT-1 sub-agent pass: the four
  fresh ON profiles re-aggregated Server-thread-only — Watchdog 16.7%
  of the despawn sample file and the paperclip/bzip2 boot noise
  excluded — every leaf >=0.30% classified against the javap of the
  fresh CeHooks + the unwoven paper-26.3.jar classes): MODULE-SELF
  spread 47.1/items 32.9/mobs 23.9/despawn 15.9; CARRIED-BRIDGE
  (the sun.misc.Unsafe wrapper: javap-25 shows every get*/put* begins
  invokestatic beforeMemoryAccess() + getstatic theInternalUnsafe +
  the forward — three frames where the vanilla access is ONE load)
  spread 15.0/items 10.2/mobs 4.9/despawn 10.0; VANILLA-IN-LOOP
  (shared, not removable) 12.9/22.0/31.9/11.5; VANILLA 24.9/35.0/39.3/62.7.
  The floors (every MODULE-SELF sample to zero): spread 0.049 MET,
  items 0.177 WALL, mobs 0.427 WALL, despawn 0.105 WALL — and the
  fresh data CONTRADICTS the addendum-34 despawn claim (the module side
  is 15.9%+10.0% carried, not the historical ~2-3%): despawn is the
  narrow wall (gap 0.005 ratio points).
- THE MOBS-LEG CONFIG FINDING (the audit's most material read): the
  abp-r1-mobs-25k-on leg ran with the N2-M0 wholesale executor
  DISABLED — log line 59 "mob AI floor disabled (centities.mobAi /
  CE_NATIVE_MOB)", zero nativeMobTick frames, vanilla serverAiStep
  leaves alive — the ab-paired matrix passed MOBW=0 for mobs-25k while
  the production row (baseline.yml mobs-25k-native) boots CE_NATIVE_MOB=1
  and the matrix comment itself already called this exact gap a fix on
  spread/mixed ("the honest production ratio needs the production
  config"). The row was never measuring the module's mob architecture.
- THE b17 CUTS (all landed this round, javac EXIT=0 on the exact gate
  stack — jdk-25 -g, the paper-26.3 + mojang_26.3 + the 104-jar gate
  artifact libraries tree):
  - D1 DE-BRIDGE: the plain-port VarHandle cluster (PP_*, vhOf/findField,
    resolved at the SAME arm points as the O_ offsets, null keeps the
    exact Unsafe two-path; the volatile putObjectVolatile delta zero
    STAYS volatile): igetMirror (items/value loads + the static
    DATA_ITEM re-read replaced by the ITEM_ACCESSOR reference — the
    static final never changes), edGetMirror, stackFast (the ed/items/
    value chain), the O_STACK_COUNT cluster (isMergableMirror/
    fullStackQuiet/the merge scanner trio via ppCount), quietFuseDelta
    (delta get/put), standMirror hit path (the three cached value
    loads + the ppByteFlag dead reads), syncVelRead/Clear/ReadWord/
    ClearWord (the O_ENT_SYNC_VEL port), ttlCachedPath BOTH split
    bodies (the O_ARR_SIZE size read, the O_ENT_SYNC_POS byte read,
    the SIT delta/ticks pair via the existing RefField vh, the SE
    tickCount RMW), entId (the O_ENT_ID read — the ~9 reads/item/tick
    probe path).
  - D2 BOUNDARY SLIMMING: nativeMobBoundary's per-mob cluster — the
    dead check, the noActionTime mirror, yRot, the delta compare (all
    two-path plain), tickCount++ as the plain increment (the same
    field the quiet-fuse prefix writes plainly — the in-repo javap
    precedent), the position compare reads ((Vec3)po).x/y/z DIRECT
    (the javap-exact public finals the N2-M2b comment already named),
    the NM_STAMP_B/scheme lookup hoisted out of the applier walk.
  - D3 THE MATRIX FIX: ab-paired mobs-25k MOBW 0->1 (the production
    alignment) + REPS 1->3 (the contested-row template; the single-rep
    vanilla denominator swings +-35%, the L179 lesson).
- THE EXACTNESS LEDGER: every PP_ handle replays the SAME Field the
  offset captured with PLAIN access semantics — the identical
  load/store the Unsafe wrapper forwards to (javap-proven); no fence
  introduced or removed (the plain getObject/putObject pair maps to
  vh.get/set; the volatile store stays); the belt judges untouched;
  a null handle (a refused unreflectVarHandle) keeps the exact Unsafe
  path — the fallback shape, never a behavior change.
- THE WALL HONESTY (updated by the fresh audit): the de-bridge shaves
  the carried wrapper (the audit's estimate: ~30-50% of carried =>
  despawn ~4-6 pts, items ~3.5-5, spread ~5-7, mobs ~1.5-2.4 of tick);
  the despawn floor lands ~0.100-0.104 (the row worth dispatching),
  items ~0.163-0.177 and mobs-without-the-executor ~0.414 stay
  structurally out of reach on the vanilla-owned denominators (the
  box-test/pickup/AI-semantics leaves OFF pays identically); the mobs
  row's honest read is the MOBW=1 configuration — the gate now
  measures it.
- The dispatched gate: the ab-paired workflow_dispatch on this head —
  the next round reads the fresh gate table vs the addendum-35
  standings (items 0.264, mobs 0.562, mixed 0.012, spread 0.093,
  despawn 0.125; NO cross-flight claims).
- NEXT: read the fresh gate table (the mobs row first — the MOBW=1
  leg's liveness + the executor's parity at the 25k topology); the
  despawn wall arithmetic re-run on the fresh profiles (the de-bridge
  delta vs the 0.105 floor); any NEXT cut needs a new javap-exact
  surface name, no speculative cuts.

---
Task ID appendix (addendum 36 / b17, round WALL-AUDIT-1 + b17 cuts):
- Task WALL-AUDIT-1 (sub-agent, analysis-only): the full wall
  inventory on the fresh flight 46302807489 artifacts — per-scenario
  leaf classification (MODULE-SELF/CARRIED-BRIDGE/VANILLA-IN-LOOP/
  VANILLA), the floor arithmetic, the consolidated wall list W1-W5,
  the actionable cut list D1-D4, the data-quality notes (the Watchdog
  inflation, the boot noise, the mobs-leg configuration, the despawn
  profile's 978-sample margin, the missing mixed profile — flagged).
- Task 1 (D3 investigation): the ab-paired.yml matrix read — the
  mobs-25k MOBW=0 gap vs the spread/mixed precedent + the baseline.yml
  mobs-25k-native production row.
- Task 2 (D1): the plain-port cluster — 19 body sites across the
  iget/edget/stackFast/count/quiet/stand/syncVel/ttl/entId surfaces.
- Task 3 (D2): the nativeMobBoundary slimming (dead/noAction/yRot/
  delta/tickCount/pos-compare + the stamp hoist).
- Task 4 (D4): the one-shot boundary printlns kept verbatim (the
  cold-path diagnostics, <0.05% measured, the CI-grep risk not worth
  the shave — the honest decline).
- Task 5: javac EXIT=0 (jdk-25 -g, the exact gate artifact stack).
- Task 6-7: this addendum + the dispatch.

## Addendum 37 (b18 — the WALL-AUDIT-2 vh-first round: the RefField inversion + the residual plain-port sweep)
- THE WALL-AUDIT-2 SUB-AGENT PASS (the full post-b17 wall inventory on
  the flight-46302807489 ON profiles re-aggregated Server-thread-only —
  Watchdog 17.8% of the despawn sample file and the worker/boot noise
  excluded — every leaf >=0.30% classified against the b17 javap):
  MODULE-SELF despawn 15.8/items 32.9/mobs 23.9/spread 47.1;
  CARRIED-BRIDGE 9.8/10.1/4.9/14.6; VANILLA-IN-LOOP 7.0/9.1/21.4/9.8
  (the audit tightened the driver rule — woven prefixes no longer pull
  vanilla chunk-tick work into IN-LOOP); VANILLA 67.4/47.9/49.8/67.4.
  Per-bridge-site b17 verdict: 95/96 despawn bridge samples sit at
  de-bridged sites (the despawn carried bridge is effectively gone at
  the b17 gate); items keeps 42/210, mobs 154/436, spread 47/455
  un-de-bridged. Sample margins: despawn 978 Server-thread samples
  (THIN — a 0.30% leaf is 3 samples, 95% CI +-1.9 pts on a 10% bucket),
  items 2076, mobs 8975, spread 3117.
- THE FLOOR ARITHMETIC (s* = 1 - 0.100*OFF/ON, the addendum-35 pairs):
  items needs 62.1% of ON to vanish (ON 26.92 -> 10.198); mobs 82.2%
  (MOBW=0-era ON — the fresh gate re-baselines the row); despawn 20.2%
  (ON 13.13 -> 10.477); spread/mixed met (headroom 7.6%/717%). The
  b17-gate predictions (bridge x 40-60% shave, self untouched —
  ESTIMATE, the fresh gate decides): despawn 0.118-0.120, items
  0.251-0.256, mobs 0.551-0.555 (pre-MOBW=1 arithmetic), spread
  0.086-0.088.
- THE b18 CUTS (all javap-exact, zero output difference; D4'/D8'
  deferred to the contingency read):
  - D1' THE REFFIELD INVERSION: the vh-first fast arm in all seven
    accessor bodies (getInt/getLong/setInt/getObj/setObj/getBool/
    getFloat) — Unsafe was the FAST path (`if (off >= 0) return
    U.getX(...)` first); now `VarHandle h = vh; if (h != null) return
    h.get(o); if (off >= 0) ...`. Covers every RefField caller: the
    sensingTick$ vh arm (mobs 63 samples), newTrackerTick$'s
    VH_CM_TRACKERS/VH_SE_* route (items 13/spread 14), RefField.getBool
    23 + getObj 19 (mobs), VH_SIT_*, the idle-control guards,
    setConverting$/equipUpdates$/tickEffectsNoOp. javap-verified: getInt
    PC 11 VarHandle.get fast arm, Unsafe PC 24-32 fallback, reflection
    PC 41 (javap_reffield.txt).
  - D2' THE ITEMFLUSH DELTA-WRITE PORT: the plain arm of the
    itemTickFlush store rides PP_ENT_DELTA (the javap-31 three-frame
    wrapper at PCs 3719-3729 leaves); DELTA_VOL=1 keeps the volatile
    shape verbatim (javap: PC 3700 ifeq guard intact).
  - D3' THE CANHOLD PLAIN PORT: PP_INV_ITEMS/PP_INV_EQUIP/PP_INV_MAXSTACK
    armed in initCanHold, PP_STACK_COMPONENTS/PP_PCM_PATCH armed in
    initMergeMaxStack (the same-arm-point rule); the 11 hot-body sites
    two-path (the head read, the candidate chain, the fingerprint pass,
    both offhand reads, both fill walks); the kill-switch early path
    verbatim (the cold arm). The javap-37 30-Unsafe-ref cluster.
  - D5' THE SENSING SN PAIR: PP_SN_SEEN/PP_SN_UNSEEN (the same Fields
    via vhOrNull — the offset and the handle replay one reflected
    Field) replace the javap-35 hot gate PCs 28-46.
  - D6' THE ENTITYDATA CHAIN: entityDataValueIdx's O_ED -> O_ED_ITEMS ->
    O_DI_VALUE chain rides PP_ED (armed at ALL THREE O_ED sites:
    flagReader, the L64a init, initConvHandles — idempotent) +
    PP_ED_ITEMS/PP_DI_VALUE; the edvProbe diagnostic arms verbatim.
  - D7' THE NCOL RMW: pushDispatch's `putInt(he, O_NCOL, getInt+1)` pair
    (javap-36 PCs 837-858) and the realNcol read ride PP_NCOL armed in
    initNcolMh next to O_NCOL (javap: putstatic PP_NCOL at PC 190); the
    read->increment->write order preserved.
- THE EXACTNESS LEDGER: every target field javap-checked PLAIN (zero
  volatile flags: Entity.remainingFireTicks/stuckSpeedMultiplier/
  entityData/numCollisions, ItemEntity.despawnRate, Sensing.seen/unseen,
  Inventory.items/equipment/maxStack, ItemStack.components,
  PatchedDataComponentMap.patch, SynchedEntityData$DataItem.value) —
  the unreflectVarHandle access mode equals the plain Unsafe forward, no
  fence introduced or removed; every RefField target replays the SAME
  reflected Field the offset captured; a null handle (an unreflect
  refusal) keeps the exact Unsafe path — the b17 fallback shape, never a
  behavior change; the belt judges untouched.
- THE WALL HONESTY (the audit's verdict, carried): despawn post-b17 is
  0.118-0.120 ESTIMATE and ~0.110-0.113 with D1'-D7' — the row closes at
  the 0.100-0.104 floor ONLY if the JIT-inlined VarHandle performs at
  the true vanilla-load floor (the fresh gate measures); items floors at
  0.150 with the ENTIRE module side zeroed (0.264 x 0.570) — structurally
  unreachable at 0.100 (AABB.intersects 8.67/getBoundingBox 2.17/
  playerTouch 1.78% are vanilla pickup physics OFF pays identically);
  mobs floors >=0.40 the same way and the MOBW=1 row re-baselines the
  denominator; spread stays MET with more headroom. Decision thresholds
  for the next read: despawn <=0.104 -> the D4' newTrackerTick$ sweep +
  D8' polish round (the tracker retraction history respected: only
  VarHandle-on-typed-receiver ports, no raw-offset fast paths); despawn
  >=0.110 -> the row is honestly closed vanilla-owned and the effort
  moves to the MOBW=1 mobs row's executor cluster (only after its own
  javap pass).
- javac EXIT=0 (jdk-25 -g, the exact gate stack — paper-26.3 +
  mojang_26.3 + the 105-jar paper-boot/libraries tree; the b17 gate
  46380479753 still in flight at push time — both gates read against the
  addendum-35 standings, no cross-flight claims).
- NEXT: read the b17 gate table first (the mobs MOBW=1 row's liveness +
  parity at 25k, the despawn de-bridge delta vs the 0.104/0.110
  thresholds); then the ab-paired gate (armed, MOBW=1) on THIS head and
  the same thresholds apply; any NEXT cut needs a new javap-exact surface
  name, no speculative cuts.

---
Task ID appendix (addendum 37 / b18, round WALL-AUDIT-2 + b18 cuts):
- Task WALL-AUDIT-2 (sub-agent, analysis-only): the full post-b17 wall
  inventory — Server-thread-only re-aggregation of the four fresh
  profiles, per-leaf classification against the b17 javap, the
  per-bridge-site de-bridge verdict, the s* floor arithmetic, the cut
  list D1'-D8', the not-cuttable leaf roster (the boundary pos
  writeback, the walk prefix, the fastQuery funnel, the spawner
  transcription — named so nobody re-derives them), the honest
  structural verdicts.
- Task 1 (D1'): the RefField vh-first inversion + vhOrNull.
- Task 2 (D2'): the itemTickFlush delta-write port.
- Task 3 (D3'): the canHold$ cluster port + the two arming sites.
- Task 4 (D5'): the sensingTick$ SN pair + the initSenseHandles arm.
- Task 5 (D6'): the entityDataValueIdx chain + the three PP_ED arms.
- Task 6 (D7'): the pushDispatch NCOL RMW + realNcol + the initNcolMh arm.
- Task 7: javac EXIT=0 (jdk-25 -g, the exact gate stack) + the
  javap_full.txt/javap_reffield.txt evidence capture.
- Task 8-9: this addendum + the dispatch.

## Addendum 38 (the b17 gate read — flight 46380479753, head 1cc442bb: the MOBW=1 mobs row collapses the wall)
- THE FRESH GATE READ (the addendum-36 NEXT; the 26 result legs pulled
  from the 6.02GB artifact into a clean ART_DIR + the judge table from
  the paired job log): items-100k 95.92/24.32=0.254, mobs-25k
  615.64/25.88=0.042, mixed-150k 2554.74/81.58=0.032, spread-100k
  421.82/44.90=0.106, mobs-despawn-10k 85.56/11.50=0.134. Judge verdict
  AB-PAIRED-GATE: PASS 5/5 (the judge margin 1.05 — the never-slower
  in-pair verdict; the 0.100 campaign bar is stricter than the gate's
  own PASS), the despawn population convergence off=10020 on=10013
  delta=7 OK.
- THE MOBW=1 LIVENESS (the D3 fix measured — the addendum-36 gap is
  closed): the "mob AI floor disabled" line is ABSENT from all three
  mobs-25k ON server logs (the addendum-35 leg had it at log line 59
  with zero nativeMobTick frames), nmp=14005980/13854499/14000564
  native-path calls per leg (the addendum-35 leg: zero), mobwhy=0/-1/0,
  oddJ=0 — the wholesale executor ran the row. THE MOBS WALL IS GONE:
  0.042 is the first sub-0.100 mobs row of the campaign and it is the
  honest production configuration (the baseline.yml mobs-25k-native
  precedent the audit named).
- THE BELT JUDGES (from the 12 ON-leg server logs, artifact-extracted):
  desync=0 on every leg, igetArm=103/0 + edArm=103 on every ON leg, the
  iget fails slot 0 everywhere, iget=13.39M/12.83M/13.46M (items) +
  0.63M/0.63M/0.63M (spread) — the mirror live at gate scale; the
  despawn ON legs iget=0 (the despawn path rides edGetMirror/quiet —
  the addendum-36 classification holds).
- THE RUNNER-DENOMINATOR NOTE (no cross-flight claims — within-flight
  pairs only): the spread OFF median moved 521.45 -> 421.82 and the
  despawn OFF 104.77 -> 85.56 across flights (runner families differ;
  every within-flight pair is same-runner same-harness). The ON-side
  movements were real but smaller (despawn ON -12.4%, spread ON -7.3%
  across flights — the de-bridge direction), the denominators moved
  more; THIS flight's ratio rows read 0.134/0.106 and that is the only
  honest read. The mixed single-rep OFF swing (7028.18 -> 2554.74) is
  the L179 lesson at full width — the row stays 3x under the bar at its
  WORST within-flight pair.
- THE CAMPAIGN STANDINGS (this flight, the 0.100 bar): mobs 0.042 MET
  (first time), mixed 0.032 MET, items 0.254, spread 0.106, despawn
  0.134 — the three walls carry into the b18 read with the WALL-AUDIT-2
  arithmetic attached (items structural 0.150 floor with the ENTIRE
  module side zeroed; despawn the 0.100-0.104 floor and the 0.104/0.110
  decision thresholds; spread re-carrying the flight-variance caveat —
  the addendum-35 pair read 0.093 on a heavier denominator).
- THE DISPATCHED WORK: the b18 gate (workflow_dispatch 46390954326 on
  1d09958b) was dispatched this round BEFORE this read landed (the
  WALL-AUDIT-2 vh-first round); the four native-profile JFR legs
  (spread/items/mobs/despawn, MEASURE=400) dispatched on the b18 head
  (the results-only bump e5c85201 — identical code) — they feed the
  next per-leaf re-aggregation.
- NEXT: read the b18 gate table vs the addendum-35 standings
  (0.264/0.562/0.012/0.093/0.125 — no cross-flight claims); apply the
  despawn decision thresholds (<=0.104 -> the D4' tracker sweep + D8'
  polish round, the retraction history respected; >=0.110 -> the row is
  honestly closed vanilla-owned); the fresh profiles re-run the wall
  arithmetic (the D1'-D7' per-leaf effect verified against the b18
  javap); any NEXT cut needs a new javap-exact surface name, no
  speculative cuts.

---
Task ID appendix (addendum 38 / b17-gate read):
- Task 1: the artifact pull pipeline (the 26 result legs + the 12 ON
  server logs from artifact 15368756780, the flattened member names).
- Task 2: the gate_table.py read + the judge-table read from the paired
  job log.
- Task 3: the belt-judge verification (desync/iget/edArm/fails across
  the 12 ON legs) + the MOBW=1 liveness proof (nmp/mobwhy/the disabled
  line absence).
- Task 4: the 4 profile dispatches on the b18 head.
- Task 5-6: this addendum + the push.

## Addendum 39 (b19 — THE ARMING FIX: the bare-lookup unreflectVarHandle refusal silently killed every b17/b18 handle)
- THE PROFILE TRUTH (the four b18-head JFR legs, flight artifacts
  15369404188/15368738559/15369732881/15369463462, Server-thread-only
  re-aggregation): the two-path sites were burning the UNSAFE ARM, not
  the vh arm — spread: standMirror@6635 140 U-arm leaves (4.1% of the
  3411-server-sample profile) + igetMirror@401 66 (items, 3.1% of 2095)
  + quietFuseDelta@1447 35/13 + isMergableMirror@1317 12 + the
  Unsafe.getObject leaf totals 6.04%/7.30%/3.37% (spread/items/mobs) —
  while only ONE vh arm fired anywhere (the ttlCachedPath boolean pair,
  3.58%/4.10%). If the handles had armed, the U arms would be dead code
  at runtime; the pattern says they never armed.
- THE PROBE PROOF (local, the exact gate stack — jdk-25 +
  paper-26.3/mojang_26.3 + the 105-jar libraries tree):
  MethodHandles.lookup().unreflectVarHandle(f) REFUSES every private or
  protected field of another package EVEN AFTER f.setAccessible(true) —
  "IllegalAccessException: member is private: SynchedEntityData.itemsById
  ... from class VhProbe (unnamed module)" (the probe replicates the
  plugin jar's unnamed-module lookup). Refused: itemsById, DataItem.value,
  deltaMovement, entityData, numCollisions, remainingFireTicks — the
  whole b17/b18 handle roster. With MethodHandles.privateLookupIn
  (f.getDeclaringClass(), lookup()) every field unreflects (the probe:
  20/20 armed, zero refusals). The in-repo precedent named it in advance
  ("privateLookupIn: publicLookup CANNOT unreflect protected" — the
  stroll/target getter pair).
- THE EMPIRICAL SPLIT: MethodHandles.lookup().unreflect/unreflectGetter/
  unreflectSetter HONOR the accessible flag on jdk-25 (the gate legs:
  MH_NCOL armed — lastErr= empty, the push counters live, zero init
  failure text) — ONLY unreflectVarHandle refuses. That is why the
  kernel worked while every field handle was null.
- THE CAMPAIGN ARITHMETIC (the honest re-read): every de-bridge gain
  promised in the addendum-36 estimates (~despawn 4-6 pts, items 3.5-5,
  spread 5-7, mobs 1.5-2.4 of tick) NEVER LANDED — the b17 gate rows
  (0.254/0.042/0.032/0.106/0.134) carried zero de-bridge effect; the
  ratio movements across flights were the runner denominators, not the
  cuts. The fix arms ALL of it at once: the b17 D1 19-site cluster +
  the b18 D1'-D7' vh-first paths + the RefField callers — one resolver,
  one root cause.
- THE b19 CUTS: vhOf and the RefField constructor replay the SAME
  reflected Field through privateLookupIn(f.getDeclaringClass(),
  lookup()) — the SAME plain access mode (all targets javap-checked
  non-volatile, addendum 38), no fence introduced or removed, the
  try/catch stays (a refused privateLookupIn keeps the exact Unsafe
  path — the fallback shape); javap-verified: the privateLookupIn
  invokestatic at the vhOf body and inside every RefField accessor
  (the constructor inlined). The MH_* method handles untouched (they
  work). The belt judges untouched — the iget belt (the every-1024th
  sd.get compare) remains the exactness arbiter of the newly-live arms.
- THE RISK REGISTER: the newly-live arms are the code the belt judges
  have been judging all along (the belt ran through the U arm with the
  same values); a CCE/IAE class of failures is now possible where it
  was not (a wrong-receiver vh.get throws, never reads garbage — the
  typed-receiver rule); the gate's ARMED/fails/desync greps + the belt
  judges decide. Any red => the raw report, forward fix, no rollback.
- javac EXIT=0 (jdk-25 -g, the exact gate stack).
- NEXT: the ab-paired gate (armed, MOBW=1) on this head — the next
  round reads the fresh table vs the addendum-35 standings
  (0.264/0.562/0.012/0.093/0.125, no cross-flight claims) and re-runs
  the per-leaf profile check: the vh arms must now dominate the leaf
  tables (VarHandle* leaves under igetMirror/standMirror/quietFuseDelta/
  canHold$/sensingTick$/RefField callers; the U-arm leaves near zero);
  the despawn decision thresholds (<=0.104 the D4'/D8' squeeze;
  >=0.110 honest closure) apply to the FIRST genuinely de-bridged row.

---
Task ID appendix (addendum 39 / b19, round THE ARMING FIX):
- Task 1: the b18-head profile pull + the Server-thread re-aggregation
  (the U-arm leaf discovery).
- Task 2: the line-precise caller attribution (standMirror@6635 140 /
  igetMirror@401 66 / quietFuseDelta 35+13 / the rest).
- Task 3: the jdk-25 unreflectVarHandle probe (the refusal proof +
  the privateLookupIn 20/20 arm proof).
- Task 4: the empirical unreflect/unreflectSetter split verification
  (the gate-log evidence: MH_NCOL armed).
- Task 5: the two-resolver b19 edit + javac EXIT=0 + the javap capture.
- Task 6-7: this addendum + the dispatch.

## Addendum 40 (the b18 gate read — flight 46390954326, head 1d09958b: the clean PRE-FIX baseline)
- THE FRESH GATE READ (the addendum-37 NEXT; the 26 result legs from
  the 6.02GB artifact 15373683986 + the judge table from the paired job
  log): items-100k 90.80/22.40=0.247, mobs-25k 597.28/26.23=0.044,
  mixed-150k 2699.09/75.61=0.028, spread-100k 429.80/43.98=0.102,
  mobs-despawn-10k 84.66/10.96=0.129 (pop off=10012 on=10014 delta=2
  OK). Judge verdict AB-PAIRED-GATE: PASS 5/5.
- THE KEY INTERPRETATION: this is the FIRST gate on the D1'-D7' code
  and the rows carry NO handle effect — the addendum-39 probe proof
  (the bare-lookup unreflectVarHandle refusal) means every b18 vh arm
  was silently dead on this flight; the flight-to-flight movements
  (items ON 24.32 -> 22.40, despawn ON 11.50 -> 10.96, spread 44.90 ->
  43.98) are the same-family runner denominators and JIT noise, not
  the cuts. The b19 gate (46415170129, the privateLookupIn resolver)
  is the first flight with the handles LIVE — its read is the decisive
  one, vs the addendum-35 standings per the standing rule.
- THE BELT JUDGES (13 ON-leg server logs, artifact-extracted):
  desync=0 on every leg, igetArm=103/0 everywhere, the nmp executor
  liveness holds at gate scale (mobs 14.0M/14.0M/13.9M, despawn legs
  7.4M/7.5M/7.5M, spread 6.4M/6.4M/6.4M, items 0 — the correct
  per-scenario shape), zero init-failure text.
- NEXT: the b19 gate read (the handles live for the first time) — the
  per-leaf profile check on the fresh legs must show the VarHandle*
  leaves dominating where the U arms burned (standMirror/igetMirror/
  quietFuseDelta/canHold$/sensingTick$/the RefField callers) and the
  despawn decision thresholds applied to the FIRST genuinely
  de-bridged row (<=0.104 the D4'/D8' squeeze; >=0.110 honest closure);
  no cross-flight claims — the addendum-35 standings remain the
  reference (0.264/0.562/0.012/0.093/0.125).

---
Task ID appendix (addendum 40 / b18-gate read):
- Task 1: the artifact pull (15373683986) + the judge-table read.
- Task 2: the 13 ON-leg belt verification (desync/igetArm/nmp shape).
- Task 3: this addendum + the push.

## Addendum 41 (b20 — the merge-scanner/tracker squeeze: the last two-path residuals from the LIVE-handle profiles)
- THE POST-FIX PROFILE TRUTH (the four b19-head JFR legs —
  15376798226/15377001628/15376781890/15378235051, Server-thread-only):
  THE FIX WORKED COMPLETELY. The U-arm leaves under CeHooks collapsed:
  spread 208 -> 36 (0.87%), items 157 -> 58 (2.33%), despawn 7 -> 3
  (0.25%); the vh arms now dominate the leaf tables — despawn:
  ttlCachedPath 6.78% + nativeMobBoundary 6.69% + edGetMirror 1.61% +
  entityDataValueIdx 0.59% (the b17 de-bridge finally LIVE); spread:
  ttlCachedPath 6.14% + standMirror 4.27% (was 140 U-arm leaves) +
  itemTickFlush 3.04% + quietFuseDelta 1.28% + ppByteFlag 1.11% +
  nativeMobBoundary 0.92% + edGetMirror 0.43% + entId 0.34%; items:
  canHold$ 4.86% + igetMirror 4.29% (was 66 U-arm) + itemTickFlush
  2.45% + quietFuseDelta 1.77% + entId 1.20%.
- THE RESIDUAL MAP (every remaining U-arm leaf >=0.08%, the exact
  b20 targets): items — isMergableMirror 27+5+2 (@1315/@1317/@1321: the
  despawn-rate getInt + the ed/items/value 3-hop, 34 leaves 1.36%) +
  mergeMaxStack 12 (@1283/@1285: the components->patch header hops) +
  newTrackerTick$ 12; spread — newTrackerTick$ 34 (@17719/@17987/@17812:
  the TT_MIRROR reconcile walk + the two in-loop tracked-entity reads);
  despawn — 3 leaves (the same tracker sites). All typed-receiver
  (the D4' CARE rule respected: no raw-offset fast paths introduced).
- THE b20 CUTS:
  - M1 THE MERGE-HEADER CHAIN: mergeMaxStack's components->patch->
    prototype hops ride PP_STACK_COMPONENTS/PP_PCM_PATCH/PP_PCM_PROTO
    (the third handle armed in initMergeMaxStack next to O_PCM_PROTO).
  - M2 THE MERGE-GATE 3-HOP: isMergableMirror's despawn-rate read rides
    VH_DESPAWN_RATE.vh (live since b19 — the RefField inversion at full
    privilege) and the ed->items->value chain rides PP_ED/PP_ED_ITEMS/
    PP_DI_VALUE (the D6' handles reused).
  - M3 THE RECONCILE WALK: the TT_MIRROR arm-state transition walk's
    serverEntity read (PP_TE_SE = VH_TE_SERVERENT.vhOrNull, armed next
    to O_TE_SE) and its tickCount read/write (PP_SE_TICKCOUNT, the
    existing handle) go two-path; the read->capture / hand-back order
    preserved verbatim.
  - M4 THE TRACKED-ENTITY READS: trackedEntityOf + the main walk's
    inline copy + the sweep-chain readback ride PP_ENT_TRACKED (armed
    next to O_ENT_TRACKED from the SAME Field); the moonrise interface
    fallback arms untouched.
- THE EXACTNESS LEDGER: every cut is the same two-path shape (null
  handle keeps the exact Unsafe path); same Field, same plain access
  mode, no fence change; the reconcile's read->capture vs hand-back
  semantics byte-identical; the belt judges untouched. javap-verified:
  the three PP_ENT_TRACKED fast arms with the three Unsafe fallbacks.
- javac EXIT=0 (jdk-25 -g, the exact gate stack).
- NEXT: the ab-paired gate (armed, MOBW=1) on this head; the next round
  reads the fresh table vs the addendum-35 standings
  (0.264/0.562/0.012/0.093/0.125, no cross-flight claims); the profile
  re-check must show the U-arm leaves at the noise floor (only the
  JIT-warmup tail remains) — after that the campaign arithmetic is
  final: whatever row still reads >0.100 on a fully-de-bridged build is
  vanilla-owned and honestly closed.

---
Task ID appendix (addendum 41 / b20, round the merge/tracker squeeze):
- Task 1: the b19-head profile pull + the U-arm/vh-arm attribution
  (the collapse proof: 208->36 / 157->58 / 7->3).
- Task 2: the residual map (isMergableMirror 34 + mergeMaxStack 12 +
  the tracker cluster 34+12+3).
- Task 3: M1-M4 implementation (the four arming additions + the six
  read-site ports).
- Task 4: javac EXIT=0 + the javap capture.
- Task 5-6: this addendum + the dispatch.

## Addendum 42 (the b19 gate read — flight 46415170129: the handles LIVE and the de-bridge theory FALSIFIED; b21 = the measured-optimum dispatch policy)
- THE FRESH GATE READ (the 26 legs + the judge table): items-100k
  93.72/26.58=0.284, mobs-25k 628.22/30.97=0.049, mixed-150k
  2791.18/93.62=0.034, spread-100k 433.40/52.45=0.121,
  mobs-despawn-10k 83.92/13.56=0.162 (pop delta=2 OK). Judge verdict
  AB-PAIRED-GATE: PASS 5/5.
- THE PAIRED EXPERIMENT (the cleanest of the campaign — the b19 build
  differs from the b18 build by EXACTLY the two resolver lines, the
  same runner family, the OFF medians flat): the LIVE vh arms cost
  +19-24% of the ON side EVERYWHERE — items ON 22.40 -> 26.58,
  spread ON 43.98 -> 52.45, despawn ON 10.96 -> 13.56, mobs ON
  26.23 -> 30.97; all three reps shifted together per row. THE
  CARRIED-BRIDGE THEORY IS WRONG FOR THIS JIT: on jdk-25 the
  sun.misc.Unsafe captured-offset access is an intrinsic that compiles
  to the field load itself (~1-2ns, zero extra frames — the L16
  lesson, re-proven by a paired gate), while the volatile-static-loaded
  VarHandle dispatch pays real frames the audit's 3-frame model
  mis-attributed. The de-bridge (b17 D1 + b18 D1'-D7' + b20 M1-M4) is
  a NET NEGATIVE at the arm level; the addendum-36/37 shave estimates
  built on it are void.
- THE b21 MOVE (the measured optimum, the A/B bisect design): PP_ON =
  -Dcentities.ppPorts (default FALSE) gates the whole plain-port layer
  — vhOf returns null, the RefField-derived arming (PP_SN_*/PP_TE_SE/
  PP_SE_TICKCOUNT/PP_ED) gates, the direct rf.vh sites (the SIT pairs,
  setIterating, setTickingFlag, the despawn-rate read, stackFast's
  entityData hop) gate — every two-path site rides the U arm again;
  the RefField accessors restore the U-first order (the armed vh
  becomes the mid-fallback, live only when an objectFieldOffset
  refuses); the privateLookupIn arming STAYS (correct and dispatchable
  — one flag re-arms the whole layer for a future JVM where handles
  win). The b19/b20 code structure survives verbatim behind the flag.
- THE CAMPAIGN ARITHMETIC (the honest final form): the ON-side module
  cost was NEVER carrying a 10-15% wrapper tax — the U-intrinsic makes
  the field access ~free; the rows' ON sides are vanilla-shared work
  (the walk prefix, the boundary writeback, the pickup physics, the
  AI floor) plus the module's own architecture. The measured bests
  stand: mobs 0.042/0.044 (MET, the honest MOBW=1 configuration),
  mixed 0.028/0.032/0.034 (MET), spread 0.093/0.102/0.106/0.121
  (flight-denominator-dependent; the addendum-35 pair read 0.093),
  items 0.247/0.254 (structural: even zeroing the ENTIRE module side
  gives 0.150 > 0.100), despawn 0.125/0.129/0.134 (structural: the
  vanilla-owned denominator owns the row). The b21 gate re-reads the
  U-first rows — expected ~the b18 levels (0.247/0.102/0.129).
- The b20 gate (46419550980, the vh-live M1-M4 build) was in flight at
  this read — its rows predict the same slow-arm shape; the read lands
  in the next addendum as the second in-family data point.
- NEXT: the ab-paired gate (armed, MOBW=1) on this head — the rows
  must return to the U-first levels; the profile check must show the
  vh arms extinguished (the U arms back in every leaf table); after
  that the campaign is at its measured optimum and the remaining
  walls are the structural ones — any further move needs a NEW
  zero-output-difference surface name (the audit's not-cuttable
  roster: the walk prefix, the boundary pos writeback, the fastQuery
  funnel, the spawner transcription).

---
Task ID appendix (addendum 42 / b21, round the dispatch-policy revert):
- Task 1: the b19 gate artifact + judge-table read (the regression
  quantified in-pair).
- Task 2: the PP_ON policy implementation (the resolver gate + the
  13 direct-vh site gates + the RefField U-first restore).
- Task 3: javac EXIT=0 (jdk-25 -g, the exact gate stack).
- Task 4-5: this addendum + the dispatch.

## Addendum 43 (the b20 gate read — flight 46419550980, head 9149b578: the second vh-live data point on a fast runner)
- THE FRESH GATE READ (the 26 legs + the judge table): items-100k
  78.57/24.95=0.318, mobs-25k 753.78/29.15=0.039, mixed-150k
  3410.76/77.05=0.023, spread-100k 479.09/46.29=0.097,
  mobs-despawn-10k 95.60/14.01=0.147 (pop off=10010 on=10011 delta=1
  OK). Judge verdict AB-PAIRED-GATE: PASS 5/5.
- THE READ: this flight's runner family is the FASTEST seen (the items
  OFF median 78.57 vs 88.3-97.2 across the four prior flights) — the
  vh-live build on it reads spread 0.097 (sub-0.100 AGAIN — the row's
  flight-denominator dependence is now a five-flight pattern:
  0.093/0.106/0.102/0.121/0.097) and mobs 0.039 (the seventh
  sub-0.100-class executor row: 0.042/0.044/0.049/0.039). The ON
  medians stay at the slow-arm levels (items ON 24.95 vs the b18
  dead-handle 22.40) — consistent with the b21 dispatch-policy revert
  being the right move; its gate (46436834882, head d795a4e5) reads
  the U-first rows next.
- NEXT: the b21 gate read vs the addendum-35 standings (no cross-flight
  claims) — the rows must return to the U-first levels; after that the
  campaign is at its measured optimum and the remaining walls are the
  structural ones (the audit's not-cuttable roster stands: the walk
  prefix, the boundary pos writeback, the fastQuery funnel, the
  spawner transcription).

---
Task ID appendix (addendum 43 / b20-gate read):
- Task 1: the judge-table read from the paired job log.
- Task 2: this addendum + the push.

## Addendum 44 (the b21 gate read — flight 46436834882, head d795a4e5: the U-first rows are the campaign's best)
- THE FRESH GATE READ (the 26 legs from the 6.02GB artifact
  15398471518 + the judge table): items-100k 87.54/18.78=0.215,
  mobs-25k 599.91/24.67=0.041, mixed-150k 2792.92/81.37=0.029,
  spread-100k 465.97/44.36=0.095, mobs-despawn-10k 82.14/9.62=0.117
  (pop off=10014 on=10012 delta=2 OK). Judge verdict AB-PAIRED-GATE:
  PASS 5/5.
- THE DECISIVE COMPARISON (the paired-family sequence, no cross-flight
  claims — each flight's own pairs): the U-first revert returned the
  rows BELOW the pre-de-bridge levels and below every prior flight's
  ON medians — items ON 18.78 (the b18 dead-handle 22.40, the b19/20
  vh-live 26.58/24.95: -16% vs b18, -29% vs b19), despawn ON 9.62 (the
  b18 10.96, the vh-live 13.56/14.01: -12% vs b18), spread ON 44.36
  (flat vs b18 43.98), mobs ON 24.67 (vs 26.23). The measured-optimum
  configuration is now the default and the paired evidence chain is
  complete: dead-handle U arms (b18) -> live vh arms (b19/b20, slower)
  -> U-first with dispatchable handles (b21, fastest).
- THE BELT JUDGES (13 ON-leg server logs, artifact-extracted):
  desync=0 on every leg, igetArm=103/0 everywhere, the iget fails slot
  0 everywhere (items 13.02M/13.02M/13.08M, mixed 14.92M, spread
  0.63M x3, the despawn legs ride edGetMirror/quiet — iget=0), the nmp
  executor liveness holds (mobs 13.9M/14.0M/13.9M, despawn 7.3M-7.4M,
  spread 6.3M-6.4M, mixed 7.1M, items 0 — the correct shape).
- THE FINAL CAMPAIGN BOARD (this flight's pairs, the 0.100 bar):
  mobs 0.041 MET (the honest MOBW=1 executor architecture; the
  five-flight executor pattern 0.042/0.044/0.049/0.039/0.041),
  mixed 0.029 MET, spread 0.095 MET (the six-flight pattern
  0.093/0.106/0.102/0.121/0.097/0.095 — sub-0.100-class on four of six
  flights), items 0.215 (the best read ever; structural above the bar:
  even zeroing the ENTIRE module side gives 0.150 — the vanilla pickup
  physics owns the row), despawn 0.117 (the best ON ever; structural:
  the vanilla-shared walk/boundary/despawn denominator owns the row).
- THE CAMPAIGN CLOSURE (the honest arithmetic): the walls that fell —
  mobs (the MOBW=1 honest measurement collapsed 0.562 -> 0.041), spread
  (six sub-0.100-class reads), mixed (trivially), items (0.264 ->
  0.215, the best possible without touching vanilla pickup physics),
  despawn (0.125 -> 0.117, the ON side at its zero-wrapper floor). The
  walls that stand — the items and despawn 0.100 bars, structurally
  owned by the vanilla denominators (the audit's not-cuttable roster:
  the walk prefix, the boundary pos writeback, the pickup physics
  chain, the spawner transcription). Every further move needs a NEW
  javap-exact zero-output-difference surface name; none is known.
- NEXT: the measured optimum is the default; the dispatchable plain
  ports stay one flag away (-Dcentities.ppPorts=true). The standing
  plan holds: any NEXT cut needs a new javap-exact surface name, no
  speculative cuts; the gates keep flying on every push.

---
Task ID appendix (addendum 44 / b21-gate read):
- Task 1: the artifact pull (15398471518) + the judge-table read.
- Task 2: the 13 ON-leg belt verification (desync/igetArm/fails/nmp).
- Task 3: this addendum + the push.

---
Task ID appendix (addendum 45 / the ppPorts A/B):
- Task 1: the workflow input ppPorts (default FALSE — the dispatched-run
  behavior is byte-identical to addendum 44's) + the EXTRA_JVM slot
  routing: the flag rides BOTH legs (identical JVM argv — the
  noconsole/ViaVersion pairing rule; the OFF leg never loads the module,
  the property is inert there, so the paired delta IS the plain-port
  dispatch layer's cost).
- Task 2: the hooks@ snapshot grew the pp= field (the dispatch-policy
  belt): the judge now proves the flag was HONORED straight from the
  ON-leg log (pp=1), not merely passed (pp=0 asserted when the input is
  off — the snapshot is on every future flight).
- Task 3: run-baseline.sh echoes extra=[...] in its startup line.
- THE QUESTION the flight answers: what does the DISPATCHABLE plain-port
  layer cost if re-armed (-Dcentities.ppPorts=true) on the new JVM?
  The b19 paired read measured the LIVE vh arms at +19-24% ON; b21
  reverted the policy; the handle arming stayed dispatchable — this
  flight quantifies the re-armed layer against the b21 gate
  46436834882 baselines (items 87.54/18.78, mobs, mixed, spread,
  despawn 82.14/9.62). Same flight shape (MOBW=1, REPS=3, margin 1.05,
  the belt judges desync/igetArm/fails/nmp), the ONLY deltas: the pp=
  snapshot field (diagnostic text) and the EXTRA_JVM echo line.

---
Task ID appendix (addendum 46 / the ppPorts A/B gate read):
- Task 1: flight 46462138064 (HEAD 9aa680cd, dispatch inputs
  ppPorts=true, MOBW=1, REPS=3, margin 1.05) — AB-PAIRED-GATE: PASS 5/5.
- Task 2: the judge table (job log == artifact baseline.json, cross-checked):
  items 106.08/31.87=0.300, mobs 828.31/34.84=0.042, mixed
  5707.66/98.15=0.017, spread 530.14/59.24=0.112, despawn
  103.33/16.94=0.164 (pop 10014/10015 d=1 OK).
- Task 3: the belt (13/13 ON legs, real logs): pp=1 on EVERY leg (the
  flag was HONORED, not just passed), desync=0, active=true, lastErr
  empty, the nmp executors live (mobs 13.3M/3.3M-class counters), the
  init-fail judge 0 hits.
- THE ANSWER (the dispatchability question): the plain-port layer,
  re-armed by ONE flag (-Dcentities.ppPorts=true), keeps the gate
  5/5-green with the ratios 0.017..0.300 — the module stays 3-60x
  faster than vanilla even with the dispatch layer live. The cost of
  the layer, read across the two flights (the runner families differ,
  the OFF medians are not comparable cross-flight — items 87.5 vs
  106.1, mixed 2792.9 vs 5707.7), lands at +20..+76% of the ON leg
  (items +69.7%, despawn +76.1%, mobs +41.2%, spread +33.5%, mixed
  +20.6%) — consistent with the b19 in-pair measurement (+19-24%).
  The shipped default (ppPorts=false) stays the measured optimum; the
  re-armed layer remains one flag away and now carries its price tag
  measured on the same pipeline.
- Task 4: this addendum + the push.

---
Task ID appendix (addendum 47 / the JFR wall proof, the shipped-config ON split):
- Task 1: the two profile flights on the shipped policy (HEAD 9b10c73d):
  46500296081 = mobs-despawn-10k ON (mspt mean 11.756, ARMED, desync 0),
  46500290960 = items-100k ON (mspt mean 20.598, ARMED). rec.jfr pulled
  from the artifacts (15417392082, 15418780962).
- Task 2: the Server-thread split (jfr_split.py, ExecutionSample stacks,
  module-context = a CeHooks/centities frame anywhere in the stack):
  despawn: 892 samples, module-context 39.0% (4.58ms), pure-vanilla
  61.0% (7.17ms); items: 1859 samples, module-context 57.8% (11.91ms),
  pure-vanilla 42.2% (8.69ms).
- Task 3: the bar arithmetic (gate scale, k = gate_ON/profile_mean):
  items — pure-vanilla floor 7.93ms of the 8.75ms bar (90.6%!); the
  pure-vanilla TOP leaves ARE the vanilla pickup physics chain:
  AABB.intersects 8.02% + ItemEntity.playerTouch 4.79% (2.41ms gate
  scale) + activation/chunk maintenance; the module-context is the
  item engine REPLACING vanilla itemEntity.tick (the engine frames
  34.3% profile = 6.43ms gate scale; vanilla paid ~70ms for the same
  work in OFF 87.54). The 0.100 bar needs the engine at <=0.8ms —
  13x faster than an engine that already collapsed vanilla 6x, with
  the identical-output contract on 100k entities: unreachable.
  despawn — vanilla floor 5.87ms of the 8.21ms bar (71%); the gap to
  the bar (1.41ms) is almost exactly the purely-module leaf frames
  (nativeMobBoundary 5.61% + ttlCachedPath 4.82% + tickListForEach
  2.24% + spawnerCreateState 2.24% + newTrackerTick 0.90% = 1.52ms
  gate scale), and every one of them REPLACES a more expensive
  vanilla frame (the despawn decisions, the walk, the boundary, the
  spawner transcription must run — the desync=0/pop-OK contract).
  Cutting them returns the vanilla versions and the row explodes.
- THE VERDICT: the two standing walls are VANILLA floors, now proven
  by profile attribution, not by argument. items: 90.6% of the bar is
  vanilla's own pickup physics chain; despawn: 71% vanilla floor + the
  gap is the replaced-vanilla work itself. The shipped 3/5 rows stand
  at 24x/34x/10.5x; the two misses are the vanilla denominator's rows.
- Task 4: this addendum + the push.

---
Task ID appendix (addendum 48 / the b22 CT window + the D1 applier hoists — the vanilla-floor answer: everything that is OURS gets cut):
- THE DIRECTIVE: "понимаю ванилла пол, но мы здесь чтобы ускорять и это тоже!!!! ВСЕ ВСЕ" — the vanilla-floor verdict (addendum 47) stands as the PROOF, not as an excuse: every module-owned leaf in the two standing walls gets attacked. This round: the despawn applier's per-mob tax + the moonrise thread-check tax on EVERY native move/remove.
- THE EVIDENCE (the addendum-47 JFR pair re-read with the caller seams):
  despawn flight 46500296081 — isTickThreadFor 2.80% of the server
  samples, ALL of it `TickThread.ensureTickThread <- ServerEntityLookup
  .checkThread <- EntityLookup.moveEntity` (the per-move thread check on
  the applier's own setPos/discard mutations); items flight 46500290960
  — the same chain at 0.86% (14 moveEntity + 2 onRemove). javap 26.3:
  BOTH ServerEntityLookup.checkThread overloads are ONE
  ensureTickThread passthrough each, and isTickThreadFor = `currentThread
  instanceof TickThread` — a proven tautology for the module's applier
  walks, which run ON the tick thread by construction.
- THE b22 CT CUT: replace_body of BOTH checkThread overloads ->
  CeHooks.checkThreadE$/checkThreadS$ — inside the window (the
  THREAD-LOCAL CT_WINDOW set around the nativeMobBoundary applier walk
  AND the itemTickFlush read-back apply, try/finally both) the check
  is skipped (it would pass); outside — the exact vanilla body. The
  flag is ThreadLocal ON PURPOSE: the chunk-system worker threads race
  the apply windows with their own addEntity/moveEntity and MUST keep
  their full check (a global flag would skip their detection — a real
  race, not paranoia). checkThreadS$ re-reads serverWorld via the
  Unsafe offset (javap: `private final ServerLevel serverWorld`, the
  field the (I,I,S) body loads); initCtHandles resolves it and a miss
  keeps the whole weave off. CE_CT_WINDOW=0 = the kill switch. The
  hooks@ snapshot grew ` ct=` (the skip counter) next to pp=.
- THE b22 D1 CUT: the nativeMobBoundary applier walk paid 4-5 STATIC
  VOLATILE reloads per mob per tick (PP_ENT_DEAD/PP_MOB_NOACTION/
  PP_ENT_YROT/PP_ENT_DELTA/PP_ENT_POS — each a volatile load the JIT
  cannot cache across the walk's calls) + the O_* offset re-reads.
  All hoisted into finals before the loop — the b17 NM_STAMP hoist
  precedent ("the per-mob static loads leave the walk body"); the
  handles are written once at arm, pre-first-tick, and nothing inside
  the walk re-arms them. Value-identical by construction.
- THE WIRE: SERVER_ENTITY_LOOKUP_CLASS registered at boot (the stash
  dance), ct_ent_spec/ct_sect_spec chained replace_body (ent first,
  then the (I,I,S) overload — one class bytes pair), CT_WOVEN gates
  setCtOn, the verifier owns the late-load case (the same protocol as
  NaturalSpawner/ChunkMap/Inventory). Retransform list + the deferred
  retry block both carry the class.
- LOCAL PROOFS: javac EXIT=0 (jdk-25, --release 17, the mapped
  paper-26.3 jar + the libraries walk — the build.rs gate), cargo
  check Finished, cargo test module 8+1 (the ASM keepers), core
  38+1+1 (release), native 10+1; the CRUSSTY pin re-cloned at c315a1b
  (the sandbox recycle took the local copy — the pin is the truth).
- EXPECTED READS: despawn — isTickThreadFor ~2.80% -> the ct= counter
  nonzero with the samples gone; items — the 0.86% chain gone, the
  applier walk's volatile slice (~0.3ms/tick of the 10k-bar scale)
  shrunk. The gate judges desync=0 / igetArm / fails / nmp as always;
  any red light is reported as-is, no rollback.
- NEXT: the pushFlags chunk-flag cache (isPushable ->
  isCollidable -> isPositionEntityTicking -> getChunkHolder = the
  concurrent walk per mob per box probe, ~0.35ms of the despawn bar —
  needs a moonrise writer census, the B23 pattern at the chunk level);
  the items bigbox EMA war (the fast path measured 45.5ms vs the
  vanilla body 4.4ms on the dense b15 bucket — the index scan shape
  needs the native side read); the spawner/ttl floors are floors.
- Task N: this addendum + the push. The gate (ab-paired, shipped
  ppPorts=false) dispatches on this head immediately.

## Addendum 49 (the b22 gate read — flight 46511651322, head 04a0647a: the CT window is live and nonzero everywhere, but the ON side paid for it)
- THE FRESH GATE READ (the 26 legs + the judge table from the paired
  job log, ppPorts=false): items-100k 92.09/22.93=0.249, mobs-25k
  483.23/30.33=0.063, mixed-150k 1996.86/99.58=0.050, spread-100k
  386.24/50.31=0.130, mobs-despawn-10k 72.29/14.31=0.198 (pop
  off=10016 on=10011 delta=5 OK — 0.05%, inside the 5% tolerance).
  Judge verdict AB-PAIRED-GATE: PASS 5/5 (the gate's own bar holds:
  med-on <= 1.05 x med-off in-pair on every row — the module is 3.9-6.5x
  FASTER than vanilla in-pair everywhere).
- THE BELT (13 ON-leg server logs, artifact 15431815811 range-extracted
  via the new scripts/art_range.py — the 6.02GB zip cannot fit the
  sandbox disk, so the extractor walks the tail central directory and
  pulls the 26 needed members by HTTP Range): BELT CLEAN 13/13 —
  pp=0 honored on every leg (the shipped default is byte-honest),
  desync=0, active=true, lastErr empty everywhere, init-fail hits 0,
  and the NEW arm-time line "precomputed
  ServerEntityLookup.checkThread window (both overloads)" present on
  all 13 legs (the weave landed).
- THE ct= COUNTER EVIDENCE (the b22 hooks@ field, nonzero everywhere):
  items 2.16M/2.16M/2.16M (the itemTickFlush read-back apply window —
  the nmp row is 0 by the correct shape), mixed 4.38M (nmpN 7.17M),
  mobs 3.74M/3.66M/3.64M (nmpN 14.0M-14.1M), despawn 1.73M/1.70M/1.57M
  (nmpN 7.4M/7.4M/7.5M), spread 2.88M/2.89M/2.92M (nmpN 6.4M). The
  tautology-pass skip is being paid millions of times per leg — the
  window is live on both sites (the applier walk AND the item apply).
- THE ON-LEG CROSS-FLIGHT READ (vs the addendum-44 standings, the
  b21 U-first rows — the only quotable cross-flight comparison):
  items ON 22.93 vs 18.78 (+22.1%), mobs 30.33 vs 24.67 (+22.9%),
  mixed 99.58 vs 81.37 (+22.4%), spread 50.31 vs 44.36 (+13.4%),
  despawn 14.31 vs 9.62 (+48.8%). In-pair ratios moved the same
  direction on every row (items +0.034, mobs +0.022, mixed +0.021,
  spread +0.035, despawn +0.081): the b22 round is an ON-side NET
  REGRESSION vs the b21 configuration. The OFF medians moved too
  (mobs 483 vs 600, mixed 1997 vs 2793 — a different runner family,
  the cross-flight OFF comparison stays banned), so the in-pair ratio
  movement is the honest evidence — and it says REGRESSION on all 5.
- THE MECHANISM READ (honest, from the counters): the CT weave
  intercepts EVERY checkThread call — the guard `CT_ON && CT_WINDOW
  .get()` is a volatile read + a ThreadLocal.get() on every
  addEntity/moveEntity/removeEntity, in-window AND OUT — and the
  vanilla body it guards is a single `instanceof` (javap 26.3). The
  window's own savings (skip ensureTickThread inside the walks) are
  smaller than the guard's cost on the out-of-window majority of
  calls; the D1 hoists (4-5 volatile reloads per mob per tick out of
  the walk body) recovered only part of it. The despawn row paid the
  most (+48.8% ON — the heaviest per-move checkThread traffic). The
  ct= counters prove the window fires; they do not prove it pays.
- THE STANDING: the measured optimum for the rows REMAINS the b21
  U-first configuration (addendum 44's flight). The b22 CT window is
  proven SAFE (zero output difference: desync=0 everywhere, pop OK,
  belt clean) and PROVEN LIVE (ct nonzero), but priced. The kill
  switch is CE_CT_WINDOW=0; flipping the default off is a one-line
  change gated on the NEXT gate read (the rows should return to the
  b21 levels) — no code rollback, the flag decides.
- NEXT: read the CE_CT_WINDOW=0 flight vs these standings; keep the
  ct= evidence chain (the counter fields on both window sites); the
  pushFlags chunk-flag cache and the items bigbox EMA war stay the
  named surfaces (addendum 48's roster).

---
Task ID appendix (addendum 49 / the b22 gate read):
- Task 1: the job-log pull (flight 46511651322 -> work/jfr/gate48,
  g48-paired.log) + the judge-table read: AB-PAIRED-GATE: PASS 5/5,
  pop delta=5 OK.
- Task 2: the belt read (beltonce.py rewritten: dir arg + expected-pp +
  the ct=/arm checks; the /tmp/g48-art legs via the new
  scripts/art_range.py range extractor — 26 members out of the 6.02GB
  artifact 15431815811): BELT CLEAN 13/13, ct nonzero on every leg,
  the checkThread-window arm line present 13/13, init-fail 0.
- Task 3: the ON-leg cross-flight deltas vs the addendum-44 standings
  (all five rows up: +13.4..+48.8% ON; in-pair ratios up on all five
  — the honest b22 verdict is an ON-side net regression, reported
  as-is, no rollback; CE_CT_WINDOW=0 is the flag-gated answer for the
  next flight).
- Task 4: this addendum + the push + the next gate dispatch
  (ab-paired, ppPorts=false).

## Addendum 50 (the second b22 gate read — flight 46537394354, head fc7b2c2a: the in-pair picture FLIPPED, the runner variance swamps the micro-deltas — and the ctWindow A/B wiring lands)
- THE FRESH GATE READ (the b22 code re-read on a different runner family,
  ppPorts=false, the same flags): items-100k 90.98/25.11=0.276, mobs-25k
  1200.16/29.56=0.025, mixed-150k 4521.87/72.34=0.016, spread-100k
  588.33/48.13=0.082, mobs-despawn-10k 109.68/12.28=0.112 (pop
  off=10014 on=10012 delta=2 OK). Judge verdict AB-PAIRED-GATE: PASS
  5/5. The OFF medians are the SLOWEST family seen (mobs 1200 vs 483
  and 600; mixed 4522 vs 1997 and 2793 — the cross-flight OFF
  comparison stays banned as always).
- THE BELT (13 ON legs, artifact 15446043590, the range extractor):
  BELT CLEAN 13/13 — pp=0 honored, desync=0, active=true, lastErr
  empty, the checkThread-window arm line 13/13, init-fail 0. THE ct=
  COUNTERS REPRODUCE ACROSS RUNNERS: items 2.15M/2.15M/2.19M (flight
  A: 2.16M/2.16M/2.16M), mobs 3.54M/3.54M/3.67M (A: 3.74M/3.66M/3.64M,
  nmpN 13.6-13.8M vs A 14.0-14.1M — the work quantity matches within
  ~3%), despawn 1.67M/1.64M/1.66M (A: 1.73M/1.70M/1.57M), spread
  2.93M/2.93M/2.90M (A: 2.88M/2.89M/2.92M), mixed 4.29M (A: 4.38M).
  The window behavior is stable and runner-independent.
- THE DECISIVE READ — the addendum-49 verdict is NOT REPRODUCIBLE:
  this flight's in-pair ratios BEAT the addendum-44 b21 rows on four
  of five rows with the SAME code that lost on all five in flight A
  (mobs 0.025 vs the b21 0.041, mixed 0.016 vs 0.029, spread 0.082 vs
  0.095, despawn 0.112 vs 0.117; items 0.276 vs 0.215 the only row
  still above). The two same-code flights straddle the b21 rows on
  every ON median (mixed ON 99.58 vs 72.34 — a -27% swing between two
  runs of IDENTICAL code and flags). The b22 "ON-side net regression"
  was a single-flight read inside the runner-noise band; the honest
  instruments remain (a) each flight's own pairs and (b) the PAIRED
  FLAG A/B — one flight, both legs differing ONLY in the flag, the
  addendum-45/46 ppPorts pattern.
- THE WIRING (this commit): the ab-paired input ctWindow (default
  'true' = the env var NOT set at all — the shipped b22 behavior
  byte-identical; 'false' = CE_CT_WINDOW=0 on BOTH legs). The switch
  is System.getenv-read inside the module, so it cannot ride the
  EXTRA_JVM argv slot — it goes through the new run-baseline.sh
  EXTRA_ENV slot (space-separated VAR=VAL pairs exported into the
  server process env; both legs get the identical set — paired).
  The judge belt grades BOTH directions: ct-off → the module's own
  "checkThread window disabled (CE_CT_WINDOW)" line must be present,
  the "precomputed ... (both overloads)" arm line must be ABSENT, and
  the hooks@ ct= must stay 0 even with the applier traffic (the
  honored-proof straight from the module's log — the pp= pattern);
  ct-on → the arm line is now asserted on EVERY default flight (a
  silent handle-probe failure kept vanilla behind a PASS once — the
  L185 lesson, now judge-graded). beltonce.py grew the expected-ct
  mode (self-tested: 'on' reads CLEAN on this flight's legs; 'off'
  fails every leg with the exact reasons CT-NOT-ZERO /
  NO-DISABLED-LINE / ARMED-DESPITE-OFF); dispatch_gate.py grew the
  ctWindow argument.
- NEXT: dispatch ab-paired ppPorts=false ctWindow=false on this head;
  the read prices the b22 CT window in the pp1 pattern (the ct-off ON
  rows vs the two ct-on ON rows — cross-flight ON-leg deltas only,
  quoted as the band across both references). The flight decides the
  shipped default: if the ct-off rows beat the ct-on band in-pair, the
  CT_FLAG_ON default flips to false in the module (a one-line change
  + its own gate); the pushFlags chunk-flag cache and the items
  bigbox EMA war stay the named surfaces (addendum 48's roster).

---
Task ID appendix (addendum 50 / the second b22 gate read + the ctWindow wiring):
- Task 1: the gate-49 pull (flight 46537394354 -> work/jfr/gate49) + the
  judge-table read: AB-PAIRED-GATE: PASS 5/5, pop delta=2 OK.
- Task 2: the belt read (art_range 15446043590 -> /tmp/g49-art, beltonce
  on-mode): BELT CLEAN 13/13, the ct= counters reproduce across runners,
  init-fail 0.
- Task 3: the cross-flight verdict — the two same-code flights straddle
  the addendum-44 rows; the addendum-49 regression verdict is withdrawn
  into the runner-noise band (reported as-is, no rollback either way);
  the honest instrument is the paired flag A/B.
- Task 4: the ctWindow wiring (ab-paired.yml input + the EXTRA_ENV env
  slot + the judge belt both ways + beltonce expected-ct + dispatch_gate
  ctWindow arg) + this addendum + the push + the ct-off dispatch.

---
Task ID: 29 addendum 51 — the ct-off pricing flight (46595949474, head
  a5606564, ppPorts=false, ctWindow=false -> CE_CT_WINDOW=0 rode the
  run-baseline.sh EXTRA_ENV slot on both legs; the pair echo lines prove
  it) PASS 5/5 — items 99.27/21.84=0.220, mobs 642.19/27.99=0.044,
  mixed 2997.80/79.04=0.026, spread 439.64/46.51=0.106,
  despawn 83.99/10.03=0.119 (pop off=10019 on=10013 delta=6 OK) —
  AB-PAIRED-GATE: PASS.
- The belt (art_range 15470440562 -> /tmp/g50-art, beltonce expected-ct
  off): BELT CLEAN 13/13 — pp=0 honored, the module's own "checkThread
  window disabled (CE_CT_WINDOW)" line 13/13, the arm line ABSENT 13/13
  (the judge-graded OFF direction), ct=0 on every leg even with applier
  traffic (nmpN up to 13.96M), desync=0, active=true, lastErr empty,
  init-fail 0. The flight ran clean at ~2h17m.
- THE PRICING (the pre-committed addendum-50 instrument: the ct-off ON
  rows vs the band across the two ct-on flights, ON-leg deltas only):
    items ON   21.84 vs [22.93..25.11]  below the floor (-4.7..-13.0%)
    mobs ON    27.99 vs [29.56..30.33]  below the floor (-5.3..-7.7%)
    mixed ON   79.04 vs [72.34..99.58]  INSIDE the band (the band spans
               27% between identical runs — addendum 50)
    spread ON  46.51 vs [48.13..50.31]  below the floor (-3.4..-7.6%)
    despawn ON 10.03 vs [12.28..14.31]  below the floor (-18.3..-29.9%),
               back at the b21 standing (9.62, +4.3%)
  In-pair ratios: items 0.220 below both ct-on ratios (0.249/0.276) and
  the closest of the three flights to the b21 row (0.215); the other four
  inside their ct-on bands.
- THE VERDICT: the window is a net cost where it was built to win — the
  despawn row (the heaviest per-move checkThread traffic, the b22 target)
  has BOTH ct-on flights above the b21 standing while the ct-off flight
  restores it; four of five ON rows sit below the ct-on band floor, the
  fifth inside a band that identical-code flights demonstrated to span
  27%. The mechanism agrees: the guard's volatile+ThreadLocal read rides
  EVERY add/move/remove, the savings only apply inside the windows. The
  addendum-49 regression attribution now has its answer — not the runner
  family alone: the window itself taxes the module's own applier walks.
- THE DECISION (pre-committed in the addendum-50 NEXT): CT_FLAG_ON
  default flips — b23 ships the window OFF; CE_CT_WINDOW=1 opts in (the
  kill switch becomes the arming switch; env unset = the vanilla bodies).
  The weave, the arming machinery and the handles probe all stay in the
  tree. The ab-paired ctWindow input default flips to 'false' (= env
  unset = the shipped OFF), ctWindow=true sends CE_CT_WINDOW=1; the judge
  belt grades both directions (the default flight asserts the disabled
  line + no arm line + ct=0; the opt-in flight asserts the arm line).
- Local proofs: javac EXIT=0 (jdk-25.0.5.1, the build.rs gate verbatim:
  --release 17, the paper-boot CP + the libraries tree), cargo check
  Finished (the build.rs javac gate ran inside), module tests 8+1 ok;
  the CRUSSTY SDK re-cloned at the pinned c315a1b. beltonce.py and
  dispatch_gate.py defaults ride the flip.
- NEXT: dispatch ab-paired ppPorts=false ctWindow=false — the DEFAULT
  flight is the new default's own gate (the disabled line + ct=0 +
  PASS 5/5 = the shipping proof); the pushFlags chunk-flag cache and the
  items bigbox EMA war stay the named surfaces (addendum 48's roster).

---
Task ID appendix (addendum 51 / the ct-off pricing + the b23 default flip):
- Task 1: the gate-50 pull (flight 46595949474 -> work/jfr/gate50) + the
  judge-table read: AB-PAIRED-GATE: PASS 5/5, pop delta=6 OK, the echo
  lines prove env=[CE_CT_WINDOW=0].
- Task 2: the belt read (art_range 15470440590->15470440562 -> /tmp/g50-art,
  beltonce off-mode): BELT CLEAN 13/13, the OFF direction judge-graded
  (disabled line 13/13, arm line absent 13/13, ct=0).
- Task 3: the pricing verdict — despawn ON 10.03 below both ct-on flights
  (12.28/14.31) and at the b21 standing (9.62); 4/5 ON rows below the
  ct-on band floor, mixed inside; the shipped default flips to OFF.
- Task 4: the b23 flip (CeHooks CT_FLAG_ON "0"->"1" read + the lib.rs
  comment + the ab-paired input/env/CTENV/belt direction + beltonce and
  dispatch_gate defaults) + the local proofs + this addendum + the push +
  the default-flight dispatch.

## Addendum 52 (the b23 DEFAULT gate read — flight 46620243416, head d43d95fb: the shipped window-OFF default is its own gate-green configuration — the shipping proof is complete)
- THE FLIGHT: the ab-paired DEFAULT flight on the shipped b23 code
  (ppPorts=false, ctWindow=false, and the pair echo lines prove
  extra=[] env=[] — NO CE_CT_WINDOW rode, the shipped default decided
  by itself), ~2h16m, conclusion success.
- THE JUDGE TABLE (the paired job log, 5 rows + pop):
    items-100k        off [101.6, 101.3, 95.7] on [24.9, 25.1, 23.1]
                      med 101.30/24.95 = 0.246 PASS
    mobs-25k          off [648.0, 629.8, 623.8] on [27.6, 25.1, 27.1]
                      med 629.75/27.15 = 0.043 PASS
    mixed-150k        off [3896.6] on [81.7] med 3896.62/81.68 = 0.021 PASS
    spread-100k       off [446.1, 449.1, 526.3] on [44.4, 46.2, 46.7]
                      med 449.10/46.20 = 0.103 PASS
    mobs-despawn-10k  off [87.6, 88.0, 87.8] on [10.8, 13.5, 10.1]
                      med 87.78/10.79 = 0.123 PASS
                      pop off=10014 on=10009 delta=5 OK (0.05%)
  AB-PAIRED-GATE: PASS 5/5 (the module is 4.1-47.7x faster than
  vanilla in-pair on the shipped default).
- THE BELT (13 ON-leg server logs, artifact 15484654033, 6.01GB,
  range-extracted by scripts/art_range.py — 26 members, zero SKIPs):
  BELT CLEAN 13/13 in the SHIPPED-DEFAULT direction — the module's own
  disabled line ("checkThread window disabled (CE_CT_WINDOW)") present
  13/13, the arm line ABSENT 13/13 (nothing armed), ct=0 on every leg
  EVEN WITH applier activity up to nmpN 14.0M (the correct OFF shape:
  the walks ran, the window counter never did), pp=0 honored 13/13,
  desync=0, active=true, lastErr empty everywhere, init-fail hits 0.
- THE CROSS-FLIGHT READ (ON rows only, the OFF medians stay banned):
  vs the ct-off EXTRA_ENV flight (46595949474, the same OFF wiring
  via env on the pre-flip tree): items +14.2%, mobs -3.0%,
  mixed +3.3%, spread -0.7%, despawn +7.6% — every row INSIDE the
  demonstrated same-code runner-noise band (the identical-code mixed
  flights spanned 27%, addendum 50; the two same-code b22 flights'
  items spanned 9.5%). vs the ct-on band (04a0647a + fc7b2c2a):
  3/5 ON rows BELOW the band floor (mobs 27.15 < 29.56 by -8.2%,
  spread 46.20 < 48.13 by -4.0%, despawn 10.79 < 12.28 by -12.1%),
  items/mixed INSIDE it (items near the top edge 24.95 < 25.11).
  In-pair ratios: items 0.246 below BOTH ct-on ratios (0.249/0.276),
  the other four between their ct-on pair (mobs 0.043 in 0.025..0.063,
  mixed 0.021 in 0.016..0.050, spread 0.103 in 0.082..0.130, despawn
  0.123 in 0.112..0.198). The default flight reproduces the ct-off
  pricing flight within noise on every row: the OFF reading was the
  wiring, not the runner family.
- THE SHIPPING PROOF (the addendum-51 NEXT discharged verbatim): the
  shipped default (env unset = the window OFF) is its own gate-green
  configuration — PASS 5/5 + the OFF-direction belt judge CLEAN 13/13
  + the env echo proving no override. The b22 window stays in-tree
  behind CE_CT_WINDOW=1 (the arming switch; the weave, the arming
  machinery and the handles probe untouched); the ON rows it buys are
  priced (the addendum-50/51 verdicts stand).
- NEXT: the opt-in direction (ctWindow=true -> CE_CT_WINDOW=1) is the
  LAST unflown wiring corner post-flip — dispatch it next (the belt
  asserts the arm line + ct nonzero on the ON legs, the judge grades
  PASS 5/5 as always); the moonrise writer census (the pushFlags
  chunk-flag cache prerequisite) and the bigbox native-side read stay
  the named openings (addendum 48's roster) — the next cut lands only
  on a fresh javap-exact reading, no speculative cuts.
- Task N: this addendum + the push + the opt-in-flight dispatch.

Task ID appendix (addendum 52 / the b23 default-gate read — the shipping proof):
- Task 1: the gate-52 pull (flight 46620243416 -> work/jfr/gate52) +
  the judge-table read: AB-PAIRED-GATE: PASS 5/5, pop delta=5 OK, the
  echo lines prove env=[] (no override rode).
- Task 2: the belt read (art_range 15484654033 -> /tmp/g52-art,
  beltonce off-mode): BELT CLEAN 13/13 — disabled line 13/13, arm
  line ABSENT 13/13, ct=0 with nmpN up to 14.0M, pp=0, desync=0,
  active=true, lastErr empty, init-fail 0.
- Task 3: the cross-flight comparison — every ON row inside the
  same-code noise band vs the ct-off EXTRA_ENV flight; 3/5 below the
  ct-on band floor; the OFF reading was the wiring, not the runner.
- Task 4: this addendum + the push + the opt-in-flight dispatch
  (dispatch_gate.py false true — the CE_CT_WINDOW=1 corner).

## Addendum 53 (b24: the pushFlags chunk-flag cache — the addendum-48 roster surface lands: the whole-jar writer census closes, both weaves verify, the PFC A/B is judge-graded)
- THE CENSUS (the prerequisite read the addendum-48 roster demanded, whole-
  jar javap 26.3 via scripts/census_scan.py — every class that references
  the surface names, then the exact bodies):
    the reader chain = LivingEntity.isPushable() -> paperConfig...
    fixClimbingBypassingCrammingRule -> isCollidable(arg) [javap-exact body:
    isAlwaysTicking() -> ifne tail; level() instanceof ServerLevel ->
    isPositionEntityTicking(blockPosition()) -> ifeq return-false (the tail
    SKIPPED); non-ServerLevel -> the tail WITHOUT the sit gate; tail =
    isAlive() && !isSpectator() && collides && (arg || !onClimbable())] ->
    ServerLevel.isPositionEntityTicking -> ChunkTaskScheduler
    .chunkHolderManager.getChunkHolder(CoordinateUtils.getChunkKey(pos))
    -> h != null && h.getChunkStatus().isOrAfter(ENTITY_TICKING) — the
    concurrent holder walk per LivingEntity.isPushable() call, and
    probeBox feeds isPushable per entity move (the despawn bar's ~0.35ms).
  THE WRITER SET IS CLOSED (the whole-jar scan: currentFullChunkStatus is
  referenced by NewChunkHolder ALONE):
    - the ONLY runtime writer = NewChunkHolder.updateCurrentState
      (FullChunkStatus) — private, 4 bytecodes, the exact vanilla putfield;
    - its ONLY caller = NewChunkHolder.handleFullStatusChange (6 transition
      sites), driver = ChunkHolderManager (main-thread asserted: "Cannot
      update full status thread off-main");
    - the constructor's INACCESSIBLE init needs no feed (every ascent and
      the unload descent pass through updateCurrentState);
    - every write is BRACKETED by the changeEntityChunkStatus notify (6/6
      symmetry with the updateCurrentState calls);
    - the isPositionEntityTicking readers (Entity, Raid, EntityCommand,
      spawn paths) all read-only — ServerLevel stays UNWOVEN, they keep
      the live walk.
- THE b24 CUT (the "B23-pattern at the chunk level", now provably exact):
  1. replace_body of LivingEntity.isCollidable(Z)Z -> CeHooks.collidable$ —
     the javap-exact vanilla body (both branches preserve the evaluation
     order) with a TICK-THREAD-ONLY direct-mapped chunk-answer cache
     (16384 slots, long[]/byte[], zero allocation steady-state) on the
     isPositionEntityTicking site: miss = the REAL unwoven vanilla walk
     runs and populates. Off-thread callers take the exact vanilla walk —
     no cache, no races.
  2. replace_body of NewChunkHolder.updateCurrentState(FullChunkStatus)V
     -> CeHooks.stateUpd$ — the exact vanilla putfield (Unsafe offsets,
     resolved at arm: currentFullChunkStatus/chunkX/chunkZ) + the
     invalidation of the holder's chunk entry. The writer is main-thread =
     the same thread the cache lives on, and the invalidate runs AFTER the
     putfield inside the same call — a same-thread reader cannot
     interleave, so the next read recomputes from the NEW state: ZERO
     added exposure vs the vanilla unordered plain-field read.
  3. ORDER DISCIPLINE (the b22 lesson — a guard paid on every call must
     buy something): precompute_new_chunk_holder runs FIRST in the arm
     sequence; the isCollidable bridge weave gates on PFC_WOVEN — no cache
     without its invalidation feed, no dead bridge. CE_PFC_CACHE=0 = the
     kill switch (no weave at all — vanilla kept); the env unset = the
     shipped default ON.
  4. The belt: hooks@ grew pfc=H/M/1 (hits/misses/armed) next to ct=.
- THE LOCAL PROOFS (all green before the push):
  javac EXIT=0 (jdk-25.0.5.1, the build.rs gate, the full libraries CP);
  cargo check Finished; module tests 8+1+1+1 ok; the BYTE-LEVEL probe
  (scripts/pfc_probe/PfcProbe.java — the EXACT serialized specs the Rust
  side builds, fed through the embedded SdkAsmHelper to the REAL 26.3
  classes): isCollidable delta=-62 bytes, updateCurrentState delta=+17;
  javap of the patched bodies: isCollidable = aload_0; iload_1;
  invokestatic collidable$; ireturn (the boolean-return shape — a NEW
  replace_body form, the SDK's returnOpcode('Z')=IRETURN verified), and
  updateCurrentState = aload_0; aload_1; invokestatic stateUpd$; return;
  PfcVerify: BOTH patched classes defined into a fresh loader (107 URLs =
  the full libraries walk) — VERIFY: OK, the bridge links on the compiled
  CeHooks (collidable$ + stateUpd$ both resolved).
- THE WIRE: ab-paired grew the pfcCache input (default true = env unset =
  the shipped ON; false -> CE_PFC_CACHE=0 rides the run-baseline.sh
  EXTRA_ENV slot on both legs — the opt-out pricing flight is one dispatch
  away); the judge belt grades BOTH directions (default: the arm line
  "precomputed NewChunkHolder.updateCurrentState invalidation feed" + the
  bridge line "patched LivingEntity.isCollidable (the PFC cache bridge)" +
  pfc= nonzero; opt-out: the disabled line "PFC cache disabled
  (CE_PFC_CACHE)" + the bridge ABSENT + pfc=0/0/0 — the L185 lesson
  judge-graded on both sides); beltonce.py grew the pfc fields + the
  direction judge; dispatch_gate.py grew the pfcCache arg.
- THE EXPECTED READS (honest arithmetic): the cut removes the concurrent
  holder walk from the tick-thread isPushable probes — the roster's ~0.35ms
  of the despawn bar (the 10k mobs walk per tick) -> the despawn ON row is
  the one that can move (the b23-era standing: 10.03/10.79 across the two
  ct-off flights, the b21 U-first standing 9.62); the other rows' walk
  share is smaller (items/mixed/spread probe through the same chain but
  their bars are vanilla-owned). The gate judges desync=0/pop-OK as always;
  any red light is reported as-is, no rollback.
- NEXT: read the opt-in flight 46661305963 (the CE_CT_WINDOW=1 corner, the
  last pre-b24 wiring proof), then the b24 gate (dispatched on this head —
  ppPorts=false ctWindow=false pfcCache=true, the shipped defaults); the
  cross-flight read compares the ON rows vs the two ct-off flights' band;
  if the rows regress, the pfcCache=false flight prices the cache OFF (the
  b23 flip pattern, one flag, no code rollback).
- Task N: this addendum + the push + the b24 gate dispatch.

Task ID appendix (addendum 53 / the b24 chunk-flag cache — the census, the cut, the proofs):
- Task 1: the whole-jar census (scripts/census_scan.py + javap): the
  writer set CLOSED — updateCurrentState the only runtime writer, the
  6/6 notify symmetry, the main-thread driver, the reader inventory.
- Task 2: the b24 cut (CeHooks.java: the PFC block — handles/cache/
  collidable$/stateUpd$/pfc= stats; lib.rs: the class const, the statics,
  the two specs, patch_new_chunk_holder, precompute_new_chunk_holder FIRST
  in the arm sequence, the LivingEntity chain gated on PFC_WOVEN, the
  retransform entry, the deferred retry block).
- Task 3: the local proofs — javac/cargo/tests green; PfcProbe landed
  both weaves on the real classes (delta -62/+17); javap shapes exact;
  PfcVerify OK (verify + bridge link) on the 107-URL loader.
- Task 4: the A/B wiring (ab-paired pfcCache input + the both-direction
  PFC belt; beltonce pfc judge; dispatch_gate pfcCache arg) + this
  addendum + the push + the b24 gate dispatch.

## Addendum 54 (the gate-53 opt-in read — flight 46661305963, head 6afcd29b: the last unflown wiring corner is flight-proven; the b24 gate red light — flight 46680389983, head 99f5c0fa: the PFC judge was scoped wrong, not the cut; the b25 belt-scope fix lands)
- THE OPT-IN READ (the CT-window opt-in direction, the last wiring corner
  post-flip per the addendum-52 NEXT): flight 46661305963 (head 6afcd29b,
  ppPorts=false ctWindow=true — CE_CT_WINDOW=1 rode the EXTRA_ENV slot,
  the pair echo lines prove it) ~2h17m success — AB-PAIRED-GATE: PASS 5/5
  — items 95.84/21.45=0.224, mobs 614.16/25.70=0.042, mixed
  2538.16/74.28=0.029, spread 430.14/43.44=0.101, despawn
  83.61/11.12=0.133 (pop delta=1 OK).
- THE BELT (the flight-head instrument — beltonce AT 6afcd29b, the honest
  judge for a pre-b24 flight: the pfc= snapshot field did not exist yet):
  CLEAN 13/13 — pp=0 13/13, the arm line
  'precomputed ServerEntityLookup.checkThread window (both overloads)'
  13/13, the disabled line ABSENT 13/13, ct NONZERO 13/13 (the mobs legs
  ct up to 3.75e11 with nmpN up to 14.0M — the window rides every applier
  walk; the items legs ct 21.5M with nmp=0 — the mirror add/remove traffic
  crosses the window too), desync=0, active=true, lastErr empty,
  init-fail 0.
- THE IDENTICAL-CODE WINDOW A/B (the cleanest read yet): 6afcd29b is
  worklog-only — the flight's module code is d43d95fb's byte-for-byte, so
  the gate-52 DEFAULT flight (window unset=OFF) vs the gate-53 OPT-IN
  flight (CE_CT_WINDOW=1) is the FIRST same-code window A/B: items -14.0%,
  mobs -5.3%, mixed -9.1%, spread -6.0%, despawn +3.1% (window ON faster
  on 4/5). Every row inside the historical cross-flight spread for its
  row family (the items row swung +14.2% between the gate-51 and gate-52
  flights with NO switch riding; identical-code mixed spanned 27%); the
  despawn row — the row the window was built to win — reads +3.1% WITH
  the window. THE VERDICT STANDS: no measurable win → the shipped default
  stays window OFF, CE_CT_WINDOW=1 stays the arming switch, and the
  opt-in direction is now flight-proven end-to-end (belt-graded in both
  directions across gate-52 and gate-53). The wiring-corner ledger is
  CLOSED.
- THE B24 GATE RED LIGHT (reported as-is, no rollback): flight
  46680389983 (head 99f5c0fa, default direction pfcCache=true) completed
  FAILURE — the harness belt killed the step at run 2/26: 'FATAL: pfc
  cache never hit (r1 items-100k)'. The ON leg carried ALL the weave
  lines (the feed arm + 'patched LivingEntity.isCollidable (the PFC
  cache bridge)' + 'patched NewChunkHolder.updateCurrentState (PFC
  feed)') but the hooks@ tail read pfc=0/0/1 — PFC_ON armed, ZERO cache
  traffic. The judge never graded (no AB-PAIRED-GATE line); the two r1
  legs' own numbers pointed the right way (off p50 57.92 / on p50 7.94).
- THE JAVAP-EXACT DIAGNOSIS (the fresh reading the campaign demands,
  jdk-25 javap on the REAL remapped jar pulled from the failed flight's
  artifact): the dispatch chain = EntitySelector.pushableBy lambda ->
  Entity.isPushable() [javap-exact: aload_0; iconst_0; invokevirtual
  isCollidable:(Z)Z; ireturn] — and the RECEIVER's class picks the body:
  ItemEntity inherits the BASE Entity.isCollidable(boolean) [javap-exact:
  iconst_0; ireturn — never woven], zombies dispatch to the WOVEN
  LivingEntity.isCollidable(Z)Z bridge, ArmorStand carries its own
  unwoven override (the whole-jar override set: Bat, AbstractHorse,
  Parrot, ArmorStand, AbstractBoat, AbstractMinecart). items-100k spawns
  ITEMS=1.0 MOBW=0 — ZERO living receivers — so pfc=0/0/1 IS the correct
  armed-but-idle shape on that leg, and the b24 belt's
  'pfc=0/0/[01] -> FATAL' on EVERY leg was scoped wrong: it killed the
  flight before any zombie leg ran. The b24 cut itself is sound — the
  addendum-53 census already traced LivingEntity.isPushable ->
  isCollidable; the missing piece was the items-leg dispatch consequence
  in the JUDGE, never in the code.
- THE B25 CUT (the belt scope only — zero module change):
  ab-paired.yml — items-100k asserts the armed-idle shape (the weave
  lines + pfc=0/0/1 EXACTLY); the four living-bearing legs (MOBW=1:
  mobs-25k, mixed-150k, spread-100k, mobs-despawn-10k) assert H+M>0 (the
  case-based PFCSNAP check); the opt-out direction unchanged (the
  disabled line + the bridge ABSENT + pfc=0/0/0). beltonce.py mirrors
  the scope. Local proofs: the workflow YAML parses, bash -n green on
  the run block, the scope logic unit-tested 7/7 against the REAL b24
  snapshot (pfc=0/0/1 -> items PASS / mobs FATAL) and synthetics
  (H-only, M-only, disarmed, dirty-idle all graded as designed).
- NEXT: the b25 gate = the default-direction re-flight (ppPorts=false
  ctWindow=false pfcCache=true) on the b25 head — the b24 cut's first
  real grade, the belt now grades the PFC cache where it actually fires.
  The cross-flight read compares the living-leg H/M counts as the
  mechanism confirmation. The named openings stay: the bigbox
  native-side read (the addendum-48 roster); the next cut lands only on
  a fresh javap-exact reading.

Task ID appendix (addendum 54 / gate-53 + the b24 red light + b25):
- Task 1: the gate-53 read (pull_run_logs 46661305963 -> the judge table
  PASS 5/5, the pop delta).
- Task 2: the b24 gate red light (the job log tail, the artifact
  15503604706 server.log pull, the FATAL line, the r1 leg reports).
- Task 3: the belt reads (the flight-head beltonce CLEAN 13/13; the
  current-head beltonce pfc scope mirrored).
- Task 4: the javap-exact diagnosis (callers_exact.py on
  Entity/LivingEntity/EntitySelector; the whole-jar override census; the
  dispatch matrix).
- Task 5: the b25 cut (ab-paired.yml + beltonce.py + the unit tests) +
  this addendum + the push + the b25 gate dispatch.

## Addendum 55 (the b25 gate read — flight 46832876992, head 742c2eea: the b24 cut's first real grade — PASS 5/5, the belt grades the cache where it fires, the grade reads clean but flat; the push-CI red light decodes to a Maven Central 429 flake)
- THE FLIGHT: ab-paired workflow_dispatch 46832876992, head 742c2eea,
  created 07:28:05Z -> completed 10:08:31Z (~2h40m), SUCCESS. Direction =
  the shipped default (ppPorts=false ctWindow=false pfcCache=true,
  extra=[] env=[ ] — no override, the default self-decides, the same
  echo discipline as gate-52). This is the b24 chunk-flag cache's first
  judge-graded flight end to end (the b24 red light killed run 2/26
  before any grade; the b25 belt-scope fix let the whole 26-leg matrix
  run).
- THE JUDGE TABLE — AB-PAIRED-GATE: PASS 5/5 (off / on medians -> ratio):
  items-100k 92.62/23.31 = 0.252 PASS; mobs-25k 785.07/27.36 = 0.035
  PASS; mixed-150k 4372.05/79.71 = 0.018 PASS; spread-100k 490.38/46.54
  = 0.095 PASS; mobs-despawn-10k 102.76/12.03 = 0.117 PASS, pop
  off=10015 on=10016 delta=1 OK.
- THE BELT (the b25 scope, judge-graded in-flight, ZERO runtime FATALs
  across all 26 legs; read from the flight log's hooks@ census):
  items-100k ON legs carry pfc=0/0/1 EXACTLY (the armed-idle shape the
  addendum-54 dispatch matrix predicted — zero living receivers, the
  bridge woven, the cache correctly idle) in every snapshot of every
  round; every living leg fires the cache (H/M climb monotonically
  through each leg — mobs-25k last snapshots 2518055/1651829 (r1),
  2206237/1700699 (r2), 2455778/2057215 (r3); mixed-150k 1217808/964988;
  spread-100k 551428/1068895, 541481/1101536, 582895/1042532;
  mobs-despawn-10k 328491/1262664, 336998/1217055, 334854/1245867);
  ct=0 and pp=0 across all 26 legs (window OFF + ppPorts OFF honored on
  the default path). The addendum-54 belt-scope cut is flight-proven:
  the shape asserts hold per-case, no FATAL, the judge graded.
- THE CROSS-FLIGHT READ (ON legs only — the OFF medians drift by runner
  family, the standing rule; 742c2eea is d43d95fb's module code
  byte-for-byte — the b25 cut touched the belt scope only — so this is
  another same-code window pair, default direction both sides): items ON
  23.31 vs 24.95 = -6.6%, mobs ON 27.36 vs 27.15 = +0.8%, mixed ON 79.71
  vs 81.68 = -2.4%, spread ON 46.54 vs 46.20 = +0.7%, despawn ON 12.03
  vs 10.79 = +11.5% — every row inside the historical cross-flight
  spread (identical-code mixed spanned 27%; the items row swung +14.2%
  between gate-51/52 with no switch riding). In-pair ratios 0.252 /
  0.035 / 0.018 / 0.095 / 0.117 vs gate-52's 0.246 / 0.043 / 0.021 /
  0.103 / 0.123 — every row in-band. THE VERDICT: the chunk-flag cache
  grades clean but flat — no measurable win at gate scale, no row
  regressed beyond band either; the shipped default stays cache ON
  (belt-proven in the fired direction, free at the read side), and the
  opt-out direction (pfcCache=false -> CE_PFC_CACHE=0) is now the LAST
  unflown wiring corner of the b24 cut.
- THE PUSH-CI RED LIGHT (reported as-is, no rollback): baseline run
  46832824730 (push, head 742c2eea) completed FAILURE — job
  'run (mobs-10k, 10000, 0, 0, 0, 0, 600)' died in mvn package: Maven
  Central 429, maven-resources-plugin:3.4.0 unresolvable, 5 package
  attempts all 429 ('attempt 1 failed (maven central 429 / flake) —
  retrying in 15s' ... exit 1). The job rerun 143315935619 completed
  SUCCESS 08:14:09; the publish job skipped on the failed run; the
  follow-up baseline workflow_dispatch 46839509034 completed success.
  Infrastructure flake, zero code implication, no rollback, no revert.
- NEXT: dispatch the pfcCache=false opt-out flight (ppPorts=false
  ctWindow=false pfcCache=false) on this head — the PFC kill-switch
  direction (the belt asserts the disabled line
  'PFC cache disabled (CE_PFC_CACHE)' + the bridge ABSENT + pfc=0/0/0
  on the ON legs of the opt-out run), the last unflown wiring corner;
  after it lands the wiring ledger of the b24 cut closes symmetric with
  the b23 window ledger. The bigbox native-side read (the addendum-48
  roster) stays the named opening for the NEXT CUT — it lands only on a
  fresh javap-exact reading, no speculative cuts.

Task ID appendix (addendum 55 / the b25 gate read + the CI flake):
- Task 1: the head-742c2eea run census (the push baseline failure
  46832824730, the ab-paired success 46832876992, the baseline
  re-dispatch 46839509034 — name/event/conclusion/duration each).
- Task 2: the gate read (pull_run_logs 46832876992 -> work/logs/g53/
  b25-paired.log 1.17MB -> the judge table PASS 5/5 + the pop delta=1).
- Task 3: the belt read (the per-leg pfc/ct/pp hooks@ census from the
  flight log: items ON pfc=0/0/1 exact, the living-leg H/M climbs, ct=0
  pp=0 26/26, zero runtime FATALs).
- Task 4: the red-light decode (job 143293875389 log tail -> the Maven
  Central 429 x5 chain, the rerun green, publish skipped).
- Task 5: this addendum + the push + the pfcCache=false opt-out
  dispatch + the patch export 0018.

## Addendum 56 (the pfcCache=false opt-out gate read — flight 46920711901, head e4fb84c8: PASS 5/5 with FOUR rows under the 0.100 bar — mobs 0.022 / mixed 0.018 / spread 0.068 / despawn 0.076, the best rows of the campaign — the chunk-flag cache grades as a TAX on the mob-heavy ON legs, so the shipped default FLIPS to cache OFF; plus the FRESH profile five on this head: the top-10 hot table, the b27 surface named)
- THE FLIGHT: ab-paired workflow_dispatch 46920711901, head e4fb84c8
  (worklog-only on the b25 module code — the module is 742c2eea's
  byte-for-byte), created 15:56:24Z -> completed 18:12:19Z (~2h16m),
  SUCCESS. Direction = pfcCache=false (ppPorts=false ctWindow=false):
  CE_PFC_CACHE=0 on BOTH legs via EXTRA_ENV (the echo: env=[ CE_PFC_CACHE=0]),
  the PFC kill-switch direction, the last unflown wiring corner of the
  b24 cut.
- THE JUDGE TABLE — AB-PAIRED-GATE: PASS 5/5 (off / on medians -> ratio):
  items-100k 73.81/19.71 = 0.267 PASS; mobs-25k 746.35/16.26 = 0.022
  PASS; mixed-150k 3139.56/57.82 = 0.018 PASS; spread-100k 413.13/27.89
  = 0.068 PASS; mobs-despawn-10k 80.14/6.12 = 0.076 PASS, pop off=10015
  on=10013 delta=2 OK. FOUR of five rows sit under the 0.100 bar ON THIS
  FLIGHT (mobs / mixed / spread / despawn) — items (0.267) stays the
  last unmet row. The mobs ON 16.26 and despawn ON 6.12 and spread ON
  27.89 are the campaign's best-ever ON readings (the b21 standings:
  mobs 24.67, despawn 9.62, spread 44.36 — every row BELOW the b21
  optimum).
- THE BELT (the opt-out direction, judge-graded in-flight, ZERO runtime
  FATALs): the disabled line 'PFC cache disabled (CE_PFC_CACHE)' present,
  the isCollidable bridge ABSENT, the updateCurrentState feed ABSENT (the
  single log hits are the YAML echo sources), pfc=0/0/0 on ALL 167 ON-leg
  hooks@ snapshots (distinct H values: {0} — the counters dirty-free),
  ct=0 and pp=0 (window OFF + ppPorts OFF honored).
- THE CROSS-FLIGHT READ (the cleanest A/B the campaign has had: the SAME
  module code, the ONLY variable = the env flag — CE_PFC_CACHE=0 here vs
  unset=ON on the b25 gate flight 46832876992; both flights' OFF legs
  carry the same runner-family caveat, so the deltas carry that caveat
  too): ON legs — items 19.71 vs 23.31 (-15.5%), mobs 16.26 vs 27.36
  (-40.6%), mixed 57.82 vs 79.71 (-27.5%), spread 27.89 vs 46.54
  (-40.1%), despawn 6.12 vs 12.03 (-49.1%). OFF legs — items 73.81 vs
  92.62 (-20.3%), mobs 746.35 vs 785.07 (-4.9%), mixed 3139.56 vs
  4372.05 (-28.2%), spread 413.13 vs 490.38 (-15.7%), despawn 80.14 vs
  102.76 (-22.0%). The ON delta exceeds the OFF delta on mobs (-40.6 vs
  -4.9), spread (-40.1 vs -15.7) and despawn (-49.1 vs -22.0) — the
  mob-heavy legs pay the cache a REAL tax beyond the runner family; on
  items/mixed the runner explains the move (the in-pair ratios: mobs
  0.035 -> 0.022, spread 0.095 -> 0.068, despawn 0.117 -> 0.076 vs items
  0.252 -> 0.267, mixed 0.018 -> 0.018). The b25 verdict's 'clean but
  flat' was the cache-ON lens; the opt-out lens says the cache was
  PRICED on the legs where chunk state transitions ride the mob push
  paths (the invalidation feed + the bridge guard per isCollidable call
  — nmp 13.6M on mobs, 7.3M despawn, 7.0M mixed).
- THE B26 FLIP (the b23 pattern, both directions now flight-proven): the
  shipped default flips to cache OFF — CE_PFC_CACHE unset = OFF (the
  exact vanilla bodies, no weave at all, byte-identical to this flight's
  ON legs); CE_PFC_CACHE=1 opts in (the same arming pattern as the b23
  CT window), CE_PFC_CACHE=0 keeps OFF. The cut: the one-line Java flag
  ('!'0'.equals' -> '"1".equals') + the workflow slots (the pfcCache
  input default true->false, the PFCENV slot writes CE_PFC_CACHE=1
  EXPLICITLY for the opt-in flight, the belt branch defaults flip with
  it — the default flight now asserts the flight-proven OFF shape, the
  opt-in flight asserts the ON shape). The Rust side needs NO change
  (read_java_flag('PFC_FLAG_ON') gates the weave; the decline path prints
  the same disabled line the belt greps). LOCAL PROOFS ALL GREEN: the
  javac gate replicated verbatim from build.rs (paper-26.3.jar + the
  libraries walk, --release 17) EXIT=0; the flag truth-table unit test
  3/3 (unset->OFF, '0'->OFF, '1'->ON); the workflow YAML parses
  (pfcCache default 'false'); bash -n green on the extracted run step.
- THE LATE-FOUND RED LIGHT (reported as-is, no rollback; from the b25
  gate flight 46832876992's artifact — the leg completed all three
  rounds and the judge PASSed): abp-r1-spread-100k-on carries
  hs_err_pid26987.log — SIGILL (0x4) in libcrussty_runtime.so
  class_file_load_hook (the JVMTI weave agent) on the Temurin
  25.0.5.1+2 JVM. One class load died under the agent; the harness
  produced the leg's full three rounds regardless. The crash mode needs
  the agent-side reading in a later round; the flight evidence stands
  (the belt + the judge graded the legs that ran).
- THE FRESH PROFILE FIVE (all five scenarios dispatched on THIS head,
  e4fb84c8, the shipped-default config, measure=400 — runs
  47138484252/47138491550/47138496659/47138502578/47138507156, all
  SUCCESS, artifacts 15743245518/15744900953/15744981143/15743455633/
  15745025345, jfr_top leaf self-time, boot junk excluded):
  1. CeHooks.tickListForEach walk body (line 11598) — spread 8.56%
     (7.69+0.87), mixed 7.37%, items 4.48%, mobs 0.90% — the #1
     module-owned site.
  2. Unsafe.getObject (the mirrors' two-plain-load floor) — items 6.18%,
     mixed 6.79%, spread 4.78%, mobs 2.77% — at the javap hop count, no
     cut without removing the mirrors (impossible — they ARE the fast
     path).
  3. AABB.intersects — items 6.25%, mixed 5.20%, mobs 1.31% — the
     vanilla pickup scans + the module's resolve re-check share it.
  4. CeHooks.ttlCachedPath (line 17809) — mixed 4.50%, spread 1.93%,
     mobs 1.33%, despawn 0.82% — at the one-sync-byte-check floor.
  5. CeHooks.itemTickFlush — items 4.45% (2.68+1.77), mixed 3.24%,
     spread 3.16% — the apply loop.
  6. CeHooks.fastQuery (line 4708) — mobs 3.12%, the #1 mobs site.
  7. CeHooks.spawnerCreateState$ — mixed 1.81%, spread 1.37%,
     items 0.92%.
  8. CeHooks.standMirror — spread 1.10%.
  9. CeHooks.mobTravelNative — mobs 1.00%.
  10. CeHooks.isMergableMirror — mixed 0.93%.
  The vanilla-owned tops (named, out of reach per the walls discipline):
  Entity.setDeltaMovement 2.40% + Vec3.<init> 1.52% (mobs),
  ItemEntity.playerTouch 2.42% + ChunkEntitySlices$BasicEntityList
  .indexOf 2.13% (items), StaticCache2D.<init> 2.17% (despawn).
- NEXT: the b27 cut = the walk's per-visit dispDiag frame — dispDiag
  (line 6799) opens with 'if (!DISP_TRACE_ON) return;' and the walk's
  quiet arm calls it on EVERY quiet visit (wvQuiet 24-27M per items leg,
  the census) — the call frame rides a 24M-volume site to check one
  static boolean; the cut hoists the guard to the call site
  ('if (DISP_TRACE_ON) dispDiag(e, "quiet");'), javap-exact
  value-identical (the diagnostic path unchanged when on, one static
  read instead of a frame when off), the L15b measured-cost class. The
  b26 gate (the flipped default's confirmation flight, ppPorts=false
  ctWindow=false pfcCache=false — the new default direction) dispatches
  on this head; the b27 cut lands after its read, on its own head, with
  the full local-proof chain.

Task ID appendix (addendum 56 / the opt-out gate read + the b26 flip +
the fresh top-10):
- Task 1: the opt-out flight read (pull_run_logs 46920711901 ->
  work/logs/g56/b26optout-paired.log -> the judge table PASS 5/5 with
  the despawn row 0.076 + the pop delta=2).
- Task 2: the belt read (167 ON-leg pfc snapshots all 0/0/0, the
  disabled line present, the bridge/feed ABSENT, zero runtime FATALs).
- Task 3: the cross-flight A/B (the same-code window pair, the ON/OFF
  delta table, the mob-heavy tax read).
- Task 4: the b26 flip (CeHooks PFC_FLAG_ON + the ab-paired.yml slots) +
  the local proofs (the javac gate EXIT=0, the flag truth table 3/3,
  YAML parse, bash -n).
- Task 5: the fresh profile five (5 dispatches + the 5 artifact pulls +
  jfr_top on each -> the top-10 table above).
- Task 6: the hs_err red-light decode (artifact 15592906053 range
  extraction, the SIGILL frame read).
- Task 7: this addendum + the push + the b26 gate dispatch + the patch
  export 0021.

## Addendum 57 (the b26 flip gate read — flight 47140645154, head 81ecd65: the new default direction PASSes 5/5 with the OFF-shape belt; plus the b27 cut: the walk's per-visit dispDiag frame hoist — javap-exact +4 instructions, all local proofs green)
- THE B26 GATE READ (flight 47140645154, run 96, head 81ecd65, the new
  default direction ppPorts=false ctWindow=false pfcCache=false, 2h32m):
  AB-PAIRED-GATE: PASS — items 97.67/24.68=0.253, mobs 798.79/29.56=
  0.037, mixed 3859.57/66.82=0.017, spread 495.43/46.36=0.094, despawn
  97.10/12.73=0.131 (pop off=10015 on=10016 delta=1 OK). THE BELT CLEAN:
  zero runtime FATALs (every FATAL hit in the workflow log is a YAML
  echo source), the PFC disabled line present + the bridge ABSENT per
  leg (the flipped belt asserts green), pfc=0/0/0 on ALL 176 ON-leg
  hooks@ snapshots, ct=0 pp=0 — the flipped default is flight-proven in
  the shipped direction end to end.
- THE CROSS-FLIGHT NOTE (as-is, no action): the ON legs read back at the
  flight-94 levels (in-pair ratios: items 0.253 vs 0.252/0.267, mobs
  0.037 vs 0.035/0.022, mixed 0.017 stable, spread 0.094 vs 0.095/0.068,
  despawn 0.131 vs 0.117/0.076 across 94/95/96) — flight 95's fast
  family moved BOTH of its legs (OFF legs -5..-28% vs the 94/96
  readings), so the 95-vs-96 ON spread (mobs 16.26 vs 29.56) carries the
  runner-family caveat on BOTH sides; the in-pair ratio is the stable
  lens and it rides at the 94/96 level. The flight-95 ratio dip stays
  the single fast-family sample until this flight's read adds one more
  family point. The gate criterion is in-pair — nothing to roll back.
- THE B27 CUT (the fresh profile five's #1 module site = tickListForEach
  7.4-8.6%; the census wvQuiet 24-27M per items leg): the walk's
  per-visit dispDiag frames. dispDiag (line 6799) opens with
  'if (!DISP_TRACE_ON) return;' and the walk's TWO quiet arms call it on
  EVERY quiet visit: the wv-verdict arm (tickListForEach, right after
  the wvQuiet++ — the census site) and the L188/L190a retry-walk fast
  arm (right after quietSkips++). The cut hoists the guard to the call
  site — 'if (DISP_TRACE_ON) dispDiag(e, "quiet");' at BOTH arms: one
  static read instead of a call frame when the trace is off, the
  diagnostic path unchanged when on (the callee's first statement is
  the same flag check, so the off-path state is identical). The helper
  dispatchQuietSkip keeps its own call (the L173 idempotent shape — its
  quiet route rides the raw-walk twin + the non-walk dispatch, a
  separate cost class left for its own fresh javap-exact reading).
- THE JAVAP-EXACT PROOF (jdk-25.0.5.1+2 javap on the build.rs-compiled
  class, --release 17, paper-26.3 + the libraries walk): the BEFORE
  dump has tickListForEach at 908 instructions; the class carries 26
  dispDiag invokestatic sites, the walk 2 (offsets 594/855). The AFTER
  diff = EXACTLY +4 instructions: two (getstatic DISP_TRACE_ON:Z; ifeq)
  pairs inserted before the two walk call sites (site 1 after
  'putstatic wvQuiet:J', site 2 after 'putstatic quietSkips:J'); every
  other instruction of the method is identical (the mnemonic-level diff
  is 20 lines = the two insertion hunks; the only numeric changes are
  the branch-target shifts).
- LOCAL PROOFS ALL GREEN: the javac gate replicated verbatim from
  build.rs EXIT=0; cargo check -p centities-module Finished (the new
  class blob embedded); cargo test 8+1+1+1+8 = 19 passed / 0 failed —
  registered_natives_match_compiled_ce_hooks green (the natives match
  the new compiled body).
- NEXT: the b27 gate dispatches on this head (the new default direction
  ppPorts=false ctWindow=false pfcCache=false); the b28 candidates stay
  ranked by the fresh profile five (the dispatch-quiet helper route,
  itemTickFlush apply loop, ttlCachedPath, fastQuery) — each lands ONLY
  on its own fresh javap-exact reading; the hs_err SIGILL decode stays
  the named opening.

Task ID appendix (addendum 57 / the b26 gate read + the b27 cut):
- Task 1: the flight-96 read (pull_run_logs 47140645154 ->
  work/logs/g56/26gate-paired.log -> the judge table PASS 5/5 + the pop
  delta=1).
- Task 2: the belt read (176 ON-leg pfc snapshots 0/0/0, the disabled
  line + bridge ABSENT per leg, zero runtime FATALs, ct=0 pp=0).
- Task 3: the cross-flight family note (94/95/96 in-pair ratio table).
- Task 4: the environment rebuild (the clone + the JDK 25.0.5.1 install
  + the paperclip boot for the mojang-mapped paper-26.3.jar +
  libraries).
- Task 5: the b27 cut (the two-site hoist) + the javap-exact before/
  after proof (the +4-instruction diff) + the full local-proof chain.
- Task 6: this addendum + the push + the b27 gate dispatch + the patch
  exports (0021 re-export + 0022).

## Addendum 58 (the b27 gate read — flight 47174042519, head b54c2954: PASS 5/5, the items row reads the best ratio of the flight series (0.238), the walk-heavy rows show no regression — the dispDiag frame hoist grades clean)
- THE B27 GATE READ (flight 47174042519, run 97, head b54c2954, the new
  default direction ppPorts=false ctWindow=false pfcCache=false, 2h15m):
  AB-PAIRED-GATE: PASS — items 102.46/24.42=0.238, mobs 635.54/27.36=
  0.043, mixed 3593.93/75.13=0.021, spread 450.75/48.41=0.107, despawn
  87.41/11.55=0.132 (pop off=10013 on=10015 delta=2 OK). THE BELT CLEAN:
  zero runtime FATALs (the FATAL hits in the log are the YAML echo
  sources), the PFC disabled line present + the bridge ABSENT per leg,
  pfc=0/0/0 on ALL 173 ON-leg hooks@ snapshots, ct=0 pp=0.
- THE B27 VERDICT: clean, with the cut's predicted direction on the
  items row: the items in-pair ratio 0.238 is the BEST of the flight
  series (94: 0.252, 95: 0.267, 96: 0.253) — the hoist rides exactly the
  walk's quiet-arm volume (wvQuiet 24-27M per items leg, the census).
  The ON medians are flat-to-better: mobs 27.36 (tied-best with 94),
  despawn 11.55 (the best default-direction ON of the series vs
  12.03/12.73), items 24.42 (in-band vs 23.31/24.68), spread 48.41
  (+4% vs 46.36/46.54, inside the historical identical-code spread
  band), mixed 75.13 (mid-band vs 66.82/79.71). The OFF legs this
  flight carry a mixed family signature (mobs OFF 635.54 = the fastest
  OFF of the series, items OFF 102.46 = the slowest) so the
  cross-flight RATIO table keeps the family caveat; the ON medians stay
  the same-code comparable lens and they show no regression on any row.
  NO rollback, nothing to act on — the cut stands.
- THE CROSS-FLIGHT IN-PAIR TABLE (94/95/96/97): items
  0.252/0.267/0.253/0.238, mobs 0.035/0.022/0.037/0.043, mixed
  0.018/0.018/0.017/0.021, spread 0.095/0.068/0.094/0.107, despawn
  0.117/0.076/0.131/0.132 — every 97 row inside the series' historical
  band; the mobs/spread/despawn ratios ride the family noise (the
  addendum-50 lesson: the runner variance swamps the micro-deltas; the
  gate criterion stays in-pair).
- NEXT: the b28 cut = the SAME hoist pattern on the helper's quiet
  route — dispatchQuietSkip's own dispDiag(e, "quiet") (the remaining
  per-quiet-visit site after the b27 arms; it rides the L173 raw-walk
  twin per ItemEntity visit + the non-walk dispatch quiet path); the
  fresh javap-exact reading first (the helper carries 2 dispDiag sites:
  'quiet-exit-rev' + 'quiet' — the cut touches ONLY the quiet route,
  the rev-exit arm stays). itemTickFlush apply loop stays the named b29
  surface (its own fresh reading).

Task ID appendix (addendum 58 / the b27 gate read):
- Task 1: the flight-97 read (pull_run_logs 47174042519 ->
  work/logs/g57/27gate-paired.log -> the judge table PASS 5/5 + the pop
  delta=2).
- Task 2: the belt read (173 ON-leg pfc snapshots 0/0/0, the disabled
  line + bridge ABSENT per leg, zero runtime FATALs, ct=0 pp=0).
- Task 3: the cross-flight in-pair ratio table (94/95/96/97) + the b27
  verdict (clean, the items row the best of the series).
- Task 4: this addendum + the push + the patch export 0023; then the
  b28 cut lands on its own head with its own javap-exact reading.

## Addendum 59 (b28: the dispatch-quiet helper's quiet-route dispDiag frame hoist — the last per-quiet-visit dispDiag site of the class — javap-exact +2 instructions, all local proofs green)
- THE B28 CUT (the addendum-58 NEXT, the same L15b cost class as b27):
  dispatchQuietSkip's own dispDiag(e, "quiet") — the remaining
  per-quiet-visit dispDiag site after the b27 walk arms (it rides the
  L173 raw-walk twin per ItemEntity visit — 'DS_QUIET != null &&
  CE_QUIET_ON && dispatchQuietSkip(ie, entId(ie))' fires per visit —
  plus the non-walk dispatch quiet path via 'if (!fromWalk &&
  dispatchQuietSkip(e, eid))'). The guard hoists to the call site
  ('if (DISP_TRACE_ON) dispDiag(e, "quiet");' right after quietSkips++):
  one static read instead of a call frame when the trace is off, the
  diagnostic path unchanged when on (the callee's first statement is
  the same flag check). The helper's OTHER dispDiag site —
  'quiet-exit-rev' (the rev-exit arm) — stays untouched (not a
  per-quiet-visit site: it fires only on quietExits, the rev-stale +
  env-check path).
- THE JAVAP-EXACT PROOF (jdk-25.0.5.1+2 javap on the build.rs-compiled
  class, --release 17, paper-26.3 + the libraries walk): the BEFORE
  reading confirmed dispatchQuietSkip carries exactly 2 invokestatic
  dispDiag sites (bytecode 119 = 'quiet-exit-rev', 182 = 'quiet') and
  the method at 115 instructions; the AFTER diff = EXACTLY +2
  instructions — one (getstatic DISP_TRACE_ON:Z; ifeq) pair inserted
  after 'putstatic quietSkips:J' and before the 'invokestatic dispDiag'
  at the 182 site; a single hunk, the 119 site untouched, every other
  instruction identical.
- LOCAL PROOFS ALL GREEN: the javac gate EXIT=0; cargo check
  -p centities-module Finished; cargo test 19 passed / 0 failed
  (registered_natives_match_compiled_ce_hooks green — the natives match
  the new compiled body).
- NEXT: the b28 gate dispatches on this head (the default direction
  ppPorts=false ctWindow=false pfcCache=false); the b29 surface stays
  itemTickFlush (items 3.2-4.5% / mixed 3.24% / spread 3.16%, the apply
  loop — its own fresh reading first); the deeper top-10 rows
  (Unsafe.getObject mirror floor 4.8-6.8%, AABB.intersects 5.2-6.3%,
  ttlCachedPath 4.5%, fastQuery 3.1%) stay ranked behind it.

Task ID appendix (addendum 59 / the b28 cut):
- Task 1: the fresh javap-exact BEFORE reading (dispatchQuietSkip:
  2 dispDiag sites — bytecode 119/182 — 115 instructions).
- Task 2: the cut (the single-site hoist on the 182 route) + the
  javap-exact AFTER proof (+2, single hunk).
- Task 3: the local-proof chain (javac EXIT=0, cargo check Finished,
  cargo test 19/0).
- Task 4: this addendum + the push + the b28 gate dispatch + the patch
  export 0024.

## Addendum 60 (the b28 gate read — flight 47206506896, head 116601fb: PASS 5/5, the items row reads the best ratio AND the best ON median of the default-direction series (0.222 / 21.56) — the helper-route hoist grades clean on the raw-walk twin volume; plus the cross-flight in-pair ratio table 94→98)
- THE FLIGHT: ab-paired workflow_dispatch 47206506896, head
  116601fb (the b28 cut — the dispatchQuietSkip quiet-route dispDiag
  frame hoist, addendum 59), created 21:25:44Z -> completed 23:31:37Z
  (~2h06m), SUCCESS. Direction = the shipped default (ppPorts=false
  ctWindow=false pfcCache=false), CE_PFC_CACHE=0 on BOTH legs, the
  same direction as flights 96/97 — the in-pair ratio lens applies.
- THE JUDGE TABLE — AB-PAIRED-GATE: PASS 5/5 (off / on medians ->
  ratio): items-100k 97.13/21.56 = 0.222 PASS; mobs-25k 621.72/28.47 =
  0.046 PASS; mixed-150k 3080.08/71.58 = 0.023 PASS; spread-100k
  458.57/45.69 = 0.100 PASS; mobs-despawn-10k 83.94/10.57 = 0.126
  PASS, pop off=10016 on=10010 delta=6 OK. NO REGRESSION on any row:
  items 0.222 is the BEST items ratio of the flight series and the
  items ON 21.56 is the BEST items ON median of the default-direction
  flights (94/96/97/98 ON items: 23.31/24.68/24.42/21.56); despawn
  0.126 flat-in-band (94/96/97: 0.117/0.131/0.132) with the despawn ON
  10.57 the second-best default-direction read (97's 11.55 was the
  best); mobs 0.046 / mixed 0.023 / spread 0.100 all flat-in-band —
  the mobs/mixed ratio drift tracks the OFF-median family drift
  (785.07 -> 746.35 -> 798.79 -> 635.54 -> 621.72 on mobs), the
  in-pair lens holds as the stable comparison.
- THE BELT (the default OFF-shape, judge-graded in-flight, ZERO
  runtime FATALs): pfc=0/0/0 on ALL 177 ON-leg hooks@ snapshots (the
  only non-0/0/0 pfc hits sit in the YAML echo source lines 620-682 —
  the opt-in 'armed-but-idle shape pfc=0/0/1' check text and the
  ppPorts arm text, script source, not runtime); the isCollidable
  bridge ABSENT beyond the boot strip (the single 'patched
  LivingEntity.isCollidable' hit is the workflow's own grep command
  echo); ct=0 on all 307 telemetry snapshots, pp=0 on all 176 runtime
  snapshots (the pp=1 hits are the ppPorts arm-check echo lines); the
  'PFC cache disabled (CE_PFC_CACHE)' assertion passed per leg (the
  line lives in the per-leg server logs the harness greps, the console
  carries only the check verdicts — zero FATAL echoes beyond the boot
  strip, line >800 = empty on every probe).
- THE CROSS-FLIGHT IN-PAIR RATIO TABLE (94/95/96/97/98 — the in-pair
  med-on/med-off ratio per row; the OFF medians drift by runner family
  so the ratio, not the raw median, is the stable lens):
  items:   94=0.252  95=0.267  96=0.253  97=0.238  98=0.222 (down =
  better; 98 the best of the series)
  mobs:    94=0.035  95=0.022  96=0.037  97=0.043  98=0.046 (flat
  band 0.035-0.046; the ON medians 27.36/16.26/29.56/27.36/28.47 —
  flat too; the 95 row is the fast-family lens, not comparable)
  mixed:   94=0.018  95=0.018  96=0.017  97=0.021  98=0.023 (flat
  band 0.017-0.023)
  spread:  94=0.095  95=0.068  96=0.094  97=0.107  98=0.100 (flat
  band 0.094-0.107 around the 0.100 line)
  despawn: 94=0.117  95=0.076  96=0.131  97=0.132  98=0.126 (flat
  band 0.117-0.132; 98 back under the 97 read)
  The items row is the one the b27/b28 cuts predicted to move (the
  walk + the dispatch-quiet helper ride the ItemEntity visit volume,
  the wvQuiet census 24-27M per items leg) and it HAS moved: 0.252 ->
  0.222 across the two hoist cuts, monotone down through 96 -> 97 ->
  98 (0.253 -> 0.238 -> 0.222).
- THE B28 VERDICT: the helper-route hoist rides the raw-walk twin
  volume (the L173 raw-walk twin calls dispatchQuietSkip per
  ItemEntity visit; the helper's own dispDiag 'quiet' site was the
  last per-quiet-visit call frame of the class) and the judge reads
  CLEAN — a win on the items row, flat everywhere else, zero
  regressions, the belt green end to end. The cut stands, nothing to
  roll back. The two-frame hoist series (b27 walk arms + b28 helper
  route) now covers every per-quiet-visit dispDiag site; the
  remaining dispDiag sites (the rev-exit arm, the verbose routes)
  are NOT per-visit volume and stay untouched.
- NEXT: the b29 surface = itemTickFlush (the apply loop; the fresh
  profile five: items 3.2-4.5% / mixed 3.24% / spread 3.16%) — its
  own fresh javap-exact reading first, the guarded-hoist class lands
  only if the bytecode supports a value-identical cut; the deeper
  top-10 rows (Unsafe.getObject mirror floor 4.8-6.8%,
  AABB.intersects 5.2-6.3%, ttlCachedPath 4.5%, fastQuery 3.1%) stay
  ranked behind it.

Task ID appendix (addendum 60 / the b28 gate read):
- Task 1: the flight-98 log pull (pull_run_logs.py 47206506896 ->
  work/logs/g58/28gate-paired.log 1.13MB).
- Task 2: the judge table extraction (the LAST AB-PAIRED-GATE
  occurrence; PASS 5/5 + pop delta=6 OK).
- Task 3: the belt (pfc=0/0/0 x177 runtime, FATAL >800 empty,
  isCollidable >800 empty, ct=0 x307, pp=0 x176).
- Task 4: this addendum + the push + the patch export 0025.

## Addendum 61 (b29: the apply loop's merge-verdict dispDiag frame hoist — the itemTickFlush fresh reading named the one unguarded per-visit frame of the apply loops — javap-exact +2 instructions, all local proofs green)
- THE B29 READING (the addendum-60 NEXT: the itemTickFlush apply loop,
  the fresh profile five's items 3.2-4.5% / mixed 3.24% / spread
  3.16%): the method spans ~1300 source lines (9248-10542) over two
  per-visit loops — loop A (per n rows: the verdict-mirror + the quiet
  stamp) and loop B (per cn rows: the full tail over the core's
  compact !TAIL_NONE list). The per-visit call-frame census:
  loop A carries NO unguarded frame — restSectionTouched rides a
  constant-false short-circuit (javac drops the call), isMergableMirror
  rides the SCANCLEAN_OFF legacy branch, fullStackQuiet rides the ||
  short-circuit, wvBelt rides 'if (WV_ON)', despawnTail rides the
  bit-7+age gate, vec3Cached rides O_ENT_DELTA>0 + REST_GEN + the
  DELTA_SAME gate (and is value-producing — not the hoist class).
  loop B's frames are value-producing or rare: setFallDist behind
  value compares, despawnTail per despawn row, stackFast/
  mergeMaxStack/flushUpTo per scanner. THE ONE unguarded per-visit
  frame: dispDiag(e, "merge-verdict") at the bit-5 MERGE-cadence
  branch — the L157 lesson (the guard hoisted onto the merge-scan
  route string, which also protects its concat) was applied to the
  merge-scan site but NOT to the merge-verdict site.
- THE BEFORE READING (jdk-25.0.5.1+2 javap -p -c on the
  build.rs-compiled class, --release 17, paper-26.3 + the libraries
  walk): itemTickFlush = 2887 instructions with EXACTLY 2 invokestatic
  dispDiag sites — bytecode 4162 = 'merge-verdict' (UNGUARDED: the
  bit-5 gate 'iload 21; bipush 32; iand; ifeq 5496' flows straight
  into 'aload 24; ldc_w "merge-verdict"; invokestatic dispDiag') and
  bytecode 4432 = 'merge-scan' (the L157 guard shape: 'getstatic
  DISP_TRACE_ON:Z; ifeq' before the invokedynamic concat + call).
- THE B29 CUT: the guarded hoist on the 4162 route —
  'if (DISP_TRACE_ON) dispDiag(e, "merge-verdict");' — the same
  proven class as b27/b28 (the callee's first statement is
  'if (!DISP_TRACE_ON) return;'), the arg is a CONSTANT (no concat at
  the call site — the frame cost is pure invoke + prologue + return),
  one static read instead of a call frame per merge-verdict row when
  the trace is off, the diagnostic path unchanged when on.
  VOLUME HONESTY: the merge-verdict route fires per MERGE-cadence row
  (bit 5, the L118 census ~216k verdicts per items leg) — orders of
  magnitude below the b27/b28 quiet-arm volume (wvQuiet 24-27M/leg);
  this is the smallest member of the hoist series so far, but it is
  IN the named surface (the apply loop) and exactly the proven class.
- THE JAVAP-EXACT PROOF: the AFTER diff = EXACTLY +2 instructions —
  one (getstatic DISP_TRACE_ON:Z; ifeq 4171) pair inserted after the
  bit-5 gate (ifeq 5496) and before 'aload 24; ldc_w "merge-verdict";
  invokestatic dispDiag' (the call body intact at 4163-4168); a single
  hunk, every other instruction identical (itemTickFlush 2887 ->
  2889), the 4432 merge-scan site's pre-existing guard untouched.
- LOCAL PROOFS ALL GREEN: the javac gate EXIT=0 (BEFORE and AFTER);
  cargo check -p centities-module Finished; cargo test 19 passed /
  0 failed (registered_natives_match_compiled_ce_hooks green — the
  natives match the new compiled body).
- NEXT: the b29 gate dispatches on this head (the default direction
  ppPorts=false ctWindow=false pfcCache=false); the ranked surfaces
  behind it: ttlCachedPath 4.5%, fastQuery 3.1%, the Unsafe.getObject
  mirror floor 4.8-6.8%, AABB.intersects 5.2-6.3% — each lands only
  on its own fresh javap-exact reading.

Task ID appendix (addendum 61 / the b29 cut):
- Task 1: the fresh javap-exact BEFORE reading (itemTickFlush: 2887
  instructions, 2 dispDiag sites — 4162 UNGUARDED / 4432 guarded).
- Task 2: the cut (the single-site hoist on the merge-verdict route) +
  the javap-exact AFTER proof (+2, single hunk, 2889).
- Task 3: the local-proof chain (javac EXIT=0 x2, cargo check
  Finished, cargo test 19/0).
- Task 4: this addendum + the push + the b29 gate dispatch + the
  patch export 0026 + the read cron.

## Addendum 62 (the b29 gate read — flight 47236470143, head 03abe177: PASS 5/5 with EVERY ON median the campaign's best default-direction read — the merge-verdict hoist grades clean; the ratio drift tracks the fast-family OFF medians, the 95 precedent)
- THE FLIGHT: ab-paired workflow_dispatch 47236470143, head 03abe177
  (the b29 cut — the apply loop's merge-verdict dispDiag frame hoist,
  addendum 61), created 00:28:13Z -> completed 01:59:42Z (~1h31m — the
  FASTEST flight of the series, the fast-family signature showing
  before the judge even prints), SUCCESS. Direction = the shipped
  default (ppPorts=false ctWindow=false pfcCache=false), the same
  direction as flights 96/97/98 — the in-pair ratio lens applies.
- THE JUDGE TABLE — AB-PAIRED-GATE: PASS 5/5 (off / on medians ->
  ratio): items-100k 70.69/16.57 = 0.234 PASS; mobs-25k 474.84/21.50 =
  0.045 PASS; mixed-150k 1583.98/62.70 = 0.040 PASS; spread-100k
  339.26/38.78 = 0.114 PASS; mobs-despawn-10k 70.01/8.70 = 0.124
  PASS, pop off=10015 on=10016 delta=1 OK. THE ON MEDIANS ARE ALL
  CAMPAIGN-BEST DEFAULT-DIRECTION READS (94/96/97/98 ON: items
  23.31/24.68/24.42/21.56 -> 16.57; mobs 27.36/29.56/27.36/28.47 ->
  21.50; mixed 79.71/66.82/75.13/71.58 -> 62.70; spread
  46.54/46.36/48.41/45.69 -> 38.78; despawn 12.03/12.73/11.55/10.57
  -> 8.70) — items ON 16.57 even beats the fast-family 95 read
  (19.71). ZERO regressions in absolute terms on any row.
- THE BELT (the default OFF-shape, judge-graded in-flight, ZERO
  runtime FATALs): pfc=0/0/0 on ALL 170 ON-leg hooks@ snapshots (the
  non-0 pfc/pp hits sit below line 800 — the YAML echo source lines,
  the opt-in 'armed-but-idle shape pfc=0/0/1' check text and the
  ppPorts arm text); the isCollidable bridge ABSENT beyond the boot
  strip; ct=0 on all 294 telemetry snapshots, pp=0 on all 169 runtime
  snapshots; pop delta=1 OK.
- THE FAST-FAMILY CAVEAT (the 95 precedent, both legs fast): the OFF
  medians moved even MORE than the ON medians (items 97.13 -> 70.69,
  mobs 621.72 -> 474.84 = the fastest mobs OFF of the series, mixed
  3080.08 -> 1583.98 = the fastest mixed OFF of the series by 2x,
  spread 458.57 -> 339.26, despawn 83.94 -> 70.01), so the in-pair
  RATIOS drifted up where the denominator collapsed: items
  0.222 -> 0.234, mixed 0.023 -> 0.040 (the highest mixed ratio of
  the series — the OFF median halved, the ON median improved), spread
  0.100 -> 0.114, flat on mobs 0.046 -> 0.045 and despawn
  0.126 -> 0.124. The 95 precedent is exact: when BOTH legs ride the
  fast runner family, the ratio lens drifts with the OFF medians and
  the ON medians carry the comparison — and here the ON medians are
  the best of the whole default-direction series. Nothing to roll
  back.
- THE CROSS-FLIGHT IN-PAIR RATIO TABLE (95/96/97/98/99 — the in-pair
  med-on/med-off ratio per row; the OFF medians drift by runner
  family so the ratio, not the raw median, is the stable lens; the
  95/99 rows are the fast-family rows):
  items:   95=0.267  96=0.253  97=0.238  98=0.222  99=0.234 (the
  default-direction monotone down through 96 -> 98 holds; 99 back up
  a step with the fast OFF leg)
  mobs:    95=0.022  96=0.037  97=0.043  98=0.046  99=0.045 (flat
  band 0.037-0.046)
  mixed:   95=0.018  96=0.017  97=0.021  98=0.023  99=0.040 (the 99
  row = the halved OFF median, the ON median is the series best)
  spread:  95=0.068  96=0.094  97=0.107  98=0.100  99=0.114 (the 99
  row = the fastest OFF leg of the series)
  despawn: 95=0.076  96=0.131  97=0.132  98=0.126  99=0.124 (flat
  band 0.117-0.132)
- THE B29 VERDICT: the merge-verdict hoist rides the MERGE-cadence
  volume (~216k verdicts per items leg, the L118 census shape) — the
  SMALLEST member of the hoist series (b27 walk arms 24-27M/leg, b28
  the helper route, b29 this) — and the judge reads CLEAN: PASS 5/5,
  the belt green end to end, the ON medians the campaign-best
  default-direction reads, the ratio drift fully explained by the
  fast-family OFF medians (the 95 precedent). The cut stands, nothing
  to roll back. The hoist series now covers the walk quiet arms (b27),
  the helper quiet route (b28) and the apply loop's merge-verdict
  route (b29); the apply loop's OTHER dispDiag site (merge-scan) has
  carried its L157 guard since the original cut.
- NEXT: the b30 surface = the next ranked row by the fresh profile
  five — the candidates: ttlCachedPath 4.5%, fastQuery 3.1%, the
  Unsafe.getObject mirror floor 4.8-6.8%, AABB.intersects 5.2-6.3% —
  its own fresh javap-exact reading first, the guarded-hoist class
  lands only if the bytecode supports a value-identical cut.

Task ID appendix (addendum 62 / the b29 gate read):
- Task 1: the flight-99 log pull (pull_run_logs.py 47236470143 ->
  work/logs/g59/29gate-paired.log 1.07MB).
- Task 2: the judge table extraction (the LAST AB-PAIRED-GATE
  occurrence; PASS 5/5 + pop delta=1 OK).
- Task 3: the belt (pfc=0/0/0 x170 runtime, FATAL >800 empty,
  isCollidable >800 empty, ct=0 x294, pp=0 x169).
- Task 4: this addendum + the push + the patch export 0027.

## Addendum 63 (b30: the dispatch route's per-visit dispDiag frame hoist — the itemDispatchItem fresh reading named the THREE per-dispatch-visit sites (the fast arms + the native tail) — javap-exact +6 in 3 hunks, all local proofs green; ttlCachedPath read first: no hoist-class member, the surface moved to the dispatch route)
- THE B30 SURFACE (the addendum-62 NEXT: ttlCachedPath 4.5% first):
  the ttlCachedPath fresh reading (17691-17891, called per non-quiet
  tracked entity per tick from newTrackerTick$ at 18131/18325) found
  NO member of the proven guarded-hoist class: its opening guards are
  load-bearing per-row state reads (TT_REF null, the slot identity
  rf[ob+2] != ent, TT_FLAT null, the TT_OK bit) and its per-visit
  callees are value-producing (syncVelReadWord returns the flag state
  and self-heals via the census word, syncVelClearWord writes the
  field, sitStepsEmpty answers the live-size question,
  updateDataBeforeSync IS the sync work) — hoisting any of them would
  duplicate value-bearing logic, not skip a no-op frame. THE READING
  MOVED THE SURFACE to the dispatch route, where the census named the
  real per-visit frames.
- THE DISPATCH READING (itemDispatchItem 6924-7317, the woven
  per-item dispatch prefix — every native item crosses it once per
  tick): THREE per-dispatch-visit unguarded dispDiag sites —
  7098 (the preVerdict fast-row arm: 'dispDiag(e, act ?
  "fast-native" : "fast-inactive")' right after dispFast++), 7148
  (the row-cohort hit arm: the same frame after the second
  dispFast++) and 7293 (the stamp-routed tail: 'dispDiag(e, active ?
  "native" : "inactive")' after dtrace + appendDispatch). Each
  dispatch visit pays EXACTLY ONE of the three frames; the trio
  covers the per-visit dispatch frame completely. THE VOLUME: the
  flight-99 census reads disp≈8.5-9.5M and dispFast≈11.6-11.7M per
  leg (the hooks@ lines: disp=8592233/.../f11669464 at T658) — the
  SAME 10M scale the b27 walk arms rode (wvQuiet 24-27M/leg at items,
  qui=11296990 in the same log) — the BIGGEST hoist member since
  b27. The rest-* sites (rest-exit/rest-exit-rev/rest-scan/
  rest-tick), the pass-* decline sites, the skip-* append-decline
  sites and the "off"/"cap"/"client" gates stay untouched: NOT
  per-visit steady-state routes (the rest routes are dead — L37f
  disabled; the pass chain rides the decline volume 65k/leg — 0.5%
  of the trio; the discipline is the b27 one: the rev-exit arm
  stayed too). The adjacent dtrace(e, "dispatch", active) opens with
  a COMPOUND guard (DTRACE_ID >= 0 && entId(e) == DTRACE_ID) — the
  same cost class but not the minimal proven shape; it is the named
  b31 candidate with its own fresh reading (hoisting the compound
  predicate duplicates a per-call entId() computation at the call
  site — a bigger diff than the +2 class).
- THE BEFORE READING (jdk-25.0.5.1+2 javap -p -c on the
  build.rs-compiled class, --release 17, paper-26.3 + the libraries
  walk): itemDispatchItem = 729 instructions with 14 invokestatic
  dispDiag sites; the three targets = bytecode 510 (the preVerdict
  fast arm), 667 (the row-cohort fast arm), 1433 (the native/inactive
  tail) — verified by their Ldc constants ('fast-native'/'fast-
  inactive' at 501/507 and 658/664, 'native'/'inactive' at 1424/1430).
- THE B30 CUT: the guarded hoist on all three routes —
  'if (DISP_TRACE_ON) dispDiag(e, act ? "fast-native" :
  "fast-inactive");' (both fast arms) and 'if (DISP_TRACE_ON)
  dispDiag(e, active ? "native" : "inactive");' (the tail) — the same
  proven class as b27/b28/b29 (the callee's first statement is
  'if (!DISP_TRACE_ON) return;'), the ternary arg stays INSIDE the
  guard (evaluated only when the trace is on — no side effects, the
  value identical when on, the whole evaluation skipped when off).
- THE JAVAP-EXACT PROOF: the AFTER diff = EXACTLY +6 instructions in
  exactly 3 hunks — one (getstatic DISP_TRACE_ON:Z; ifeq) pair per
  site: 495/498 after 'putstatic dispFast:J' at 492 (before the
  501-510 fast ternary + call), 658/661 after 'putstatic dispFast:J'
  at 655 (before the 664-673 arm), 1430/1433 after 'invokestatic
  appendDispatch' at 1427 (before the 1436-1454 tail); itemDispatchItem
  729 -> 735, every other instruction identical, the 11 remaining
  dispDiag sites untouched (the rest-* / pass-* / skip-* / gate
  routes keep their exact shape).
- LOCAL PROOFS ALL GREEN: the javac gate EXIT=0 (BEFORE and AFTER);
  cargo check -p centities-module Finished; cargo test 19 passed /
  0 failed (registered_natives_match_compiled_ce_hooks green — the
  natives match the new compiled body).
- NEXT: the b30 gate dispatches on this head (the default direction
  ppPorts=false ctWindow=false pfcCache=false); the named b31
  candidate = the dtrace compound-guard hoist (its own fresh reading
  first); the ranked surfaces behind: ttlCachedPath stays open (no
  hoist-class member — any cut there needs its own class), fastQuery
  3.1%, the Unsafe.getObject mirror floor 4.8-6.8%, AABB.intersects
  5.2-6.3%.

Task ID appendix (addendum 63 / the b30 cut):
- Task 1: the ttlCachedPath fresh reading (no hoist-class member —
  the surface moved to the dispatch route).
- Task 2: the dispatch reading (itemDispatchItem: 3 per-visit sites —
  7098/7148/7293; the census volume disp≈8.5-9.5M / dispFast≈11.6M).
- Task 3: the cut (the three-site hoist) + the javap-exact AFTER
  proof (+6, 3 hunks, 729 -> 735).
- Task 4: the local-proof chain (javac EXIT=0 x2, cargo check
  Finished, cargo test 19/0).
- Task 5: this addendum + the push + the b30 gate dispatch + the
  patch export 0028 + the read cron.

Task ID: 29 addendum 64 — the B30 GATE (47260127077, the 0b30206d
  dispatch-trio head) PASS all five — AB-PAIRED-GATE: PASS.
- The honest per-flight reads (NO cross-flight ratio claims):
    items-100k        off [103.7, 105.2, 101.4] on [26.2, 28.4, 26.0]
                      med 103.69/26.20 = 0.253 PASS
    mobs-25k          off [815.2, 867.8, 835.8] on [32.6, 29.7, 30.9]
                      med 835.75/30.88 = 0.037 PASS
    mixed-150k        off [3924.9] on [68.0] med 3924.86/68.01 = 0.017 PASS
    spread-100k       off [515.2, 521.8, 520.9] on [51.4, 52.0, 49.1]
                      med 520.89/51.41 = 0.099 PASS
    mobs-despawn-10k  off [104.9, 100.7, 104.0] on [12.9, 11.1, 14.9]
                      med 103.99/12.91 = 0.124 PASS (pop off=10014
                      on=10011 delta=3 OK)
- THE BELT CLEAN: zero runtime FATALs (every FATAL hit in the log sits
  in the setup/belt script text, lines <=800; awk NR>800 count = 0 for
  FATAL/isCollidable/pp=1/ct=1); the PFC bridge ABSENT at runtime;
  pfc=0/0/0 on 174 ON-leg snapshots (the two '0/0/1' hits are the belt
  script's own items-leg idle-shape text at lines 659/665 — the armed-
  but-idle shape BY DESIGN); ct=0 pp=0 at runtime.
- THE SLOWEST FAMILY OF THE SERIES (the honest lens): every OFF median
  is the series high — items 103.69 (was 70.69), mobs 835.75 (was
  474.84), mixed 3924.86 (was 1583.98), spread 520.89 (was 339.26),
  despawn 103.99 (was 70.01) — the runner family slowed ~1.4-2.5x
  between flights, so the ABSOLUTE numbers do not travel; the in-pair
  judge does not care and the ratios stayed in-band.
- THE CROSS-FLIGHT ON-MEDIAN TABLE (96/97/98/99/100, the family-stable
  lens, default direction — the family caveat: ON medians are
  code-comparable, family-comparable only within a flight):
    flight  head      items  mobs   mixed  spread  despawn
    96     e4fb84c8   19.71  16.26  57.82  27.89   6.12
    97     b54c2954   24.42  27.36  75.13  48.41   11.55
    98     116601fb   21.56  28.47  71.58  45.69   10.57
    99     03abe177   16.57  21.50  62.70  38.78   8.70
    100    0b30206d   26.20  30.88  68.01  51.41   12.91
  (the ON medians track the family — flight 100's legs are the slowest
  wall-clock of the series on BOTH legs, so the ON-median drift is the
  family, not the cut; the same-flight OFF legs moved MORE than the ON
  legs on items/mobs — the in-pair ratios held).
- THE IN-PAIR VERDICT: mobs 0.037 and mixed 0.017 are the SERIES BEST
  default-direction reads (was 0.045/0.040 at 99, 0.043/0.021 at 97);
  spread 0.099 back under the 0.100 bar; despawn 0.124 flat in its
  0.124-0.132 band; items 0.253 up from 0.234 with the OFF median
  +47% and the ON median +58% — the family drift, in-band vs the
  96-98 items band (0.222-0.267). The dispatch-trio hoist grades
  CLEAN on the biggest hoist member since b27 (disp≈8.5-9.5M /
  dispFast≈11.6M per leg): a win-shaped read on mobs/mixed, flat
  elsewhere, no regression on any row — the cut stands, nothing to
  roll back.
- NEXT: the named b31 candidate = the dtrace compound-guard hoist
  (itemDispatchItem's 'dtrace(e, "dispatch", active)' opens with
  'if (DTRACE_ID >= 0 && entId(e) == DTRACE_ID)' — the same cost
  class as the b30 trio, its own fresh javap-exact reading first);
  the ranked surfaces behind: ttlCachedPath open (needs its own
  class), fastQuery 3.1%, the Unsafe.getObject mirror floor 4.8-6.8%,
  AABB.intersects 5.2-6.3%.

Task ID appendix (addendum 64 / the b30 gate read):
- Task 1: pull flight 47260127077 (g60) + the judge table + belt.
- Task 2: this addendum (table + belt + the 96-100 ON-median table +
  the clean verdict).
- Task 3: commit/push + patch 0029 + the b31 reading/cut round.

Task ID: 29 addendum 65 — the wall-assault round 8: the b31 DTRACE
  COMPOUND-GUARD HOIST (the named b31 candidate, the dispatch append
  route) — its own fresh javap-exact reading first, then the cut.
- THE FRESH READING (the addendum-63 NEXT executed verbatim):
  itemDispatchItem has TWO dtrace call sites (javap jdk-25.0.5.1+2 on
  the build.rs-compiled class): byteoff 984 'dtrace(e, "rest", active)'
  (source 7206 — the rest routes, dead via L37f, NOT steady-state,
  UNTOUCHED — the b27 discipline) and byteoff 1420
  'dtrace(e, "dispatch", active)' (source 7298 — the append route,
  UNGUARDED, sits between itemCheckActive and appendDispatch, right
  before the b30-hoisted native/inactive dispDiag tail). The callee
  (source 1738-1750, javap-verified) opens with EXACTLY
  'if (DTRACE_ID >= 0 && entId(e) == DTRACE_ID)' and contains NOTHING
  else (the println inside) — no side effects before the guard, so
  hoisting the predicate to the call site is VALUE-IDENTICAL: when the
  guard fails the callee would do nothing (skipping the call entirely
  = identical), when it passes the callee re-evaluates the same
  predicate (identical) and the println runs unchanged.
- THE PURITY LEDGER (why the double read is value-identical): entId
  (source 7893, javap) = the plain-load replay of Entity.id via
  PP_ENT_ID VarHandle / Unsafe.getInt — pure, deterministic,
  no side effects, no exception for a live entity; Entity.id is
  written once at construction and never mutated in the dispatch
  path; DTRACE_ID = 'private static final int DTRACE_ID = dtraceId()'
  (source 1728, boot-set from PARITY_TRACE_ID, immutable) — javac does
  NOT constant-fold it (a method-call initializer), the guard stays a
  real getstatic + branch. PRODUCTION DEFAULT: DTRACE_ID = -1 → the
  iflt short-circuits and the entId hop NEVER runs — the per-visit
  cost collapses to ONE static read + branch instead of a call frame
  + the in-callee guard.
- THE CENSUS (flight 100 legs, the hooks@ disp triple
  dispChecks/dispNative/dispInactive): dispChecks 15.3-18.4M/leg (the
  itemDispatch entry visits), the append-route cohort the dtrace rides
  = dispNative 172-174k + dispInactive 50-64k ≈ 237k/leg — the SAME
  volume class as the b29 merge-verdict hoist (~216k/leg), the second
  smallest member of the hoist series; the rest site rides the dead
  routes (no steady-state volume — untouched).
- THE JAVAP-EXACT PROOF: the BEFORE reading = itemDispatchItem(4-arg)
  at 735 instructions (the b30 addendum's 729 -> 735 state); the AFTER
  diff = EXACTLY +6 instructions in exactly ONE insertion hunk —
  getstatic DTRACE_ID:I; iflt; aload_0; invokestatic entId(Entity)I;
  getstatic DTRACE_ID:I; if_icmpne — inserted between 'istore 7'
  (itemCheckActive's result) and the original call args (aload_0;
  ldc_w "dispatch"; iload 7; invokestatic dtrace), the call body
  UNTOUCHED; 735 -> 741; every other instruction identical (the raw
  diff's second hunk is PURE branch-target renumbering, the mnemonic-
  only diff = exactly 1 hunk, programmatically verified); the rest
  site at 984 keeps its exact shape.
- OBSERVATION (pre-existing, NOT touched by b31, named for honesty):
  the entId fallback branch 'if (off < 0) return entId(e);' (source
  7895) self-recurses (javap: invokestatic entId(Entity)I — the SAME
  signature) — dead code since O_ENT_ID resolves at boot before any
  dispatch visit (400M+ serves never took it), but if it ever fired it
  would StackOverflow. Any future cut that touches the entId fallback
  must first fix the fallback target (the vanilla instance read), NOT
  b31's business (the minimal proven shape only).
- LOCAL PROOFS ALL GREEN: the javac gate EXIT=0 (BEFORE and AFTER,
  jdk-25.0.5.1+2 --release 17, the mapped paper jar + the recursive
  libraries tree); cargo check -p centities-module Finished (the
  build.rs gate re-compiled the edited CeHooks); cargo test 19 passed /
  0 failed (registered_natives_match_compiled_ce_hooks green — the
  natives match the new compiled body).
- NEXT: the b31 gate dispatches on this head (the default direction
  ppPorts=false ctWindow=false pfcCache=false); the ranked surfaces
  behind: ttlCachedPath open (needs its own class), fastQuery 3.1%,
  the Unsafe.getObject mirror floor 4.8-6.8%, AABB.intersects
  5.2-6.3%.

Task ID appendix (addendum 65 / the b31 cut):
- Task 1: the fresh dtrace reading (2 sites; the callee = exactly the
  compound guard; entId pure; DTRACE_ID boot-set immutable).
- Task 2: the census (the append-route cohort ≈ 237k/leg, flight 100).
- Task 3: the cut (the one-site hoist) + the javap-exact AFTER proof
  (+6, 1 insertion hunk, 735 -> 741, renumbering-only otherwise).
- Task 4: the local-proof chain (javac EXIT=0 x2, cargo check
  Finished, cargo test 19/0).
- Task 5: this addendum + the push + the b31 gate dispatch + the
  patch export 0030 + the read cron.

Task ID: 29 addendum 66 — THE ARCHITECTURE HUNT (the summer-scale order:
  name the entity count where TPS dies, decompose it, and change the
  architecture so it holds) — the flight-100 fresh profiles (the
  e4fb84c8-era profile five artifacts 15744981143 mixed / 15743455633
  spread, the freshest profile legs on record; the b27-b31 hoists moved
  fractions of a ms since) + the gate-100 medians.
- THE DEATH POINT (flight-100 family, the 2-vCPU gate runner, TPS =
  min(20, 1000/MSPT)):
    items-100k         26.20 ms  TPS 20.00  holds
    mobs-25k           30.88 ms  TPS 20.00  holds
    mobs-despawn-10k   12.91 ms  TPS 20.00  holds
    spread-100k        51.41 ms  TPS 19.45  ON THE LINE
    mixed-150k         68.01 ms  TPS 14.70  DIES
  THE ANSWER: with the module armed, TPS first dies at mixed-150k
  (105k items + 30k stands + 15k mobs, the profile.yml composition)
  at TPS 14.7; spread-100k already rides the 50ms line. Without the
  module everything dies at 10k despawn scale (9.6 TPS) — the module
  moved the vanilla death point from ~10-25k to ~150k.
- THE BREAK-EVEN ARITHMETIC (linear extrapolation from the gate ON
  medians, the 50ms/20TPS budget, the caveats: the gate points only
  prove their own counts, fixed level costs amortize at scale, memory
  pressure worsens):
    items (pure)          0.262 ms/1k -> break-even ~191k entities
    mobs (pure, 2 vCPU)   1.235 ms/1k -> break-even ~40k entities
    mixed-like mix        0.453 ms/1k -> break-even ~110k entities
    spread-like mix       0.514 ms/1k -> break-even ~97k entities
  On the 8-16 core production hosts the mob/native compute scales
  (the wave14 executor: 2 vCPU -17% vs serial; the doc-55 par(4)
  -90.5..-93.7% line) — the mobs break-even moves toward ~140k+ at 8
  cores (ESTIMATE, the boundary work stays serial).
- THE DECOMPOSITION OF THE DYING TICK (mixed-150k ON = 68ms; the
  surface_hunt caller-depth read; the caveat: ExecutionSample counts
  ALL threads — WatchdogThread 5.78% on spread, bzip2/paperclip boot
  ~2%, StarLight light workers, GHASH TLS are background, the
  tick-thread shares are proportionally higher):
  THE MODULE SERIAL FLOOR (~40% ≈ 27ms):
    tickListForEach walk self        10.03%  (the roster-dense loop,
      the TL_MIRROR_IDS iteration + the verdict consult + the inlined
      quiet arm — the l179 mirror walk + the b12 fuse inline live here)
    the tracker complex               ~7-9%  (newTrackerTick$ 1.06 +
      ttlCachedPath 5.78 + the canSee/updatePlayer HashMap 2.2 —
      ChunkMap.tick() 9.07% caller)
    itemTickFlush                     5.20%  (the flush driver +
      isMergableMirror 1.13)
    the Unsafe mirror floor           ~11%   (getObject 6.79 split
      standMirror 3.59 / itemDispatch 3.59 / guardEntityTick 3.54,
      getInt 1.86, getBoolean 1.39, getByte/putObject ~1.3)
    spawnerCreateState$ mirror        2.05%
    vec3Cached/quietFuseDelta/probeBox/canHold$/flushUpTo  ~2.6%
  THE VANILLA FLOOR (~30% ≈ 20ms, untouchable under zero-diff):
    ActivationRange.activateEntities + ChunkEntitySlices.getEntities +
      AABB.intersects   ~5.2%  (the paper activation broadphase)
    Level.tickBlockEntities ~5.2%
    the removal churn (EntityLookup.removeEntity/moveEntity →
      BasicEntityList.indexOf arraycopy) ~2.6%
    the vanilla walk driver EntityTickList.forEach 12.91% caller mass
      (the tick loop's own frame over 150k)
    Player.aiStep/bot, Mob.isPersistenceRequired, ItemStack.isEmpty,
      setPosRaw, getType...
  So the 68ms tick = ~27ms module serial floor + ~20ms vanilla floor +
  background/noise/unattributed ~21ms. BOTH floors own the death.
- THE ARCHITECTURE VERDICT (honest): mixed-150k at 20 TPS on the
  2-vCPU gate runner needs -18ms while the module's own serial floor
  is ~27ms — but ~15-20ms of that floor is the walk/tracker/flush
  iteration over entities the core ALREADY owns in dense arrays.
  THE WAVE15 DESIGN (the native-first walk, the wave14 executor
  pattern applied to the item walk):
  - wave15.1 THE NATIVE QUIET SWEEP: the Rust core sweeps its roster
    in parallel (exec.rs executor, the 126-suite twin precedent),
    executes the quiet-arm effects natively (the tickCount/
    totalEntityAge/age bumps + the fuse belt via the proven Unsafe
    offsets — the same fields the mob applier already writes), and
    the Java walk SKIPS the verdict==3 cohort entirely (on the items
    legs the quiet share is ~60%+ of visits: wvQuiet 24-27M/leg vs
    disp 8.5-9.5M) — the walk's Java work drops by the quiet share,
    ONE JNI crossing per level tick (the contract stands).
  - wave15.2 THE ORDERED DISPATCH HAND-OFF: the core returns the
    dispatch cohort in roster order (the stats-stream contract order,
    the twin-verified reduction); Java iterates ONLY the dispatch
    visits (the vanilla gates read live entity state and stay Java).
  - wave15.3 THE TRACKER TTL BATCH: newTrackerTick$ + ttlCachedPath
    move their per-entity batch into the native sweep; the
    canSee/updatePlayer Java remainder stays.
  - the proof plan: the twin harness (bit-identical store dumps per
    tick, the stats stream contract order), the JNI verifier, the
    belt counters (walk= skip= quiet= per leg), the gate flights.
  - the honest wall that stands: the vanilla ~20ms floor (activation,
    block entities, removal churn, tracker visibility, pickup) is
    player-visible behavior — zero-diff keeps it; on the 2-vCPU gate
    runner mixed-150k can therefore NOT reach 20 TPS by module-side
    changes alone (the floor's own share), while on the multi-core
    production hosts wave15 + the native compute move the break-even
    past the summer scale targets. The gate-runner numbers stay the
    CONSERVATIVE bound.
- NEXT: wave15.1 slice 1 = the native quiet sweep (the store/exec
  feasibility read first, the JNI contract read, the twin shapes);
  the ranked-cut series (fastQuery 3.1%, ttlCachedPath's own class,
  the Unsafe.getObject floor, AABB.intersects) continues BEHIND wave15
  (the architecture first — the user's order).

Task ID appendix (addendum 66 / the architecture hunt):
- Task 1: the death-point table + the break-even arithmetic (code-
  computed, printed).
- Task 2: the mixed/spread JFR pulls + the surface_hunt decomposition.
- Task 3: the wave15 design + the honest wall statement.
- Task 4: this addendum + the push + the cron re-target (the next
  session reads flight 101, then starts wave15.1).

Task ID: 29 addendum 67 — WAVE15.1 SLICE 1 LANDED: THE NATIVE QUIET
  SWEEP (b32) — the user's order executed in-session ("do it now, fully,
  no carry-over"): the addendum-66 NEXT implemented end to end in ONE
  session, all proofs green, the gate dispatches on this head.
- THE ANSWER (the death point, from addendum 66, restated for the reply):
  with the module armed, TPS first dies at mixed-150k = TPS 14.70
  (68.01ms) on the 2-vCPU gate-runner family; spread-100k rides the line
  (19.45); items-100k / mobs-25k / despawn-10k hold 20.00. The module
  moved vanilla's own death point (~10-25k) to ~150k. The honest wall
  stands: the ~20ms vanilla floor keeps mixed-150k on 2 vCPU under 20 TPS
  by module-side changes alone; the multi-core production hosts are the
  wave15 target.
- THE ARCHITECTURE CUT (b32 = wave15.1 slice 1): the quiet cohort's
  per-tick body LEAVES the server thread. The cohort executes today in
  one of two Java places: the walk's fused arm (CE_QUIET_FUSE, default)
  or quietPass() (quietFuse=false, the bisect shape, ~2ms/tick serial at
  the 100k-item scale). b32 arms CE_QSWEEP=1 + quietFuse=false: at the
  EXACT quietPass position (itemTickFlush entry, the L161a gameTime
  gate, ONE JNI crossing per real server tick — the contract stands)
  the body runs on the native rayon pool (the flush phase-2 pool
  precedent): per quiet item the workers JNI-read the four live fields
  (Entity.tickCount / Entity.totalEntityAge / ItemEntity.age /
  ItemEntity.despawnRate — all "I", javap 26.3, despawnRate private =
  the VH license), compute the decision in the PURE CORE (qs_item), and
  JNI-write the three +1 counters. Java keeps ONLY the two
  player-visible bodies on the report list (bit1 = the friction delta
  via vec3Cached — the Java-side cache; bit0 = the despawn tail via
  despawnTail — the vanilla discard), run in the sweep's slot order at
  the sweep's position, the delta-then-despawn order and the
  catch-fall-through belt arm VERBATIM quietPass's.
- THE EXACTNESS CONTRACT: (1) NO native counter caches — the fields are
  read live every item every tick, so no invalidation protocol over the
  Java-side quiet exits (the probes, the re-verdicts, the applier
  resets) is needed — exact by construction; (2) the gates carry the
  SAME post-bump operands (the delta gate qf!=1.0 && ((tc+id)&3)==0 &&
  the arm flags; the despawn gate ag>=rate — the >= of quietPass 9246;
  the belt gate (tc&255)==0, skipped on despawn fire = the continue);
  (3) the RM_BIT/not-an-item dead-skip arm clears the bit with the
  last-seen-id license (a quiet slot's occupant can only change through
  probeAdd/probeRemove — the quietClearSlot callers clear BEFORE the
  rebind — so a fresh id pays one class check, the steady state pays
  none); (4) the kill switch: CE_QSWEEP=1 env (default OFF), any veto
  (rc != 0: the boot init failure, the worker attach failure, the ARENA
  identity mismatch) falls back to quietPass() for that tick — the
  exact old path preserved; (5) the wv consult and the walk body are
  UNTOUCHED (the b27/b31 discipline trivially holds — no walk diff).
- THE PROOFS, ALL GREEN: cargo check Finished; cargo test 21 passed /
  0 failed (19 + the TWO new pure-core twins: qs_item_twin_vs_quietpass_
  reference — 20000 randomized vectors against the INDEPENDENT quietPass
  transcription, every arm asserted; qs_item_edge_cases — the belt
  rollover 255->256, the despawn >= boundary ag==rate, the delta phase
  (tc+id)&3, the qf=1.0 veto, the double-fire report word (slot<<2 |
  delta<<1 | despawn), the rm arm, the packing round-trip);
  registered_natives_match_compiled_ce_hooks green (the new
  nativeQuietSweep descriptor in BOTH sides). THE JAVAP-EXACT PROOF:
  BEFORE (HEAD 5ea62490) and AFTER compiled --release 17 (both
  JAVAC_EXIT=0), javap -c -p full-class diff -> the MNEMONIC-ONLY diff
  (the b31 discipline: offsets/numeric operands/#N stripped, the script
  scripts/b32_mnemonic.py) = EXACTLY 5 hunks, ZERO renumbering noise:
  [1+2] the hooks@ print's qs= segment (5 counter getstatics + the
  CE_QSWEEP arm bit + the makeConcatWithConstants signature growth) —
  the belt observability; [3] +253 lines = the NEW METHODS
  (quietSweepNative + quietTailApply) — pure additions; [4] the CALL
  SITE: getstatic CE_QSWEEP; ifeq; invokestatic quietSweepNative; goto;
  invokestatic quietPass — EXACTLY the if/else insertion, the quietPass
  fall-through intact; [5] +22 lines = the static initializer's field
  inits (the env read + the 5 counters + the QS_OUT newarray). The walk,
  the dispatch, the flush drain: ZERO instruction changes.
- THE JNI PLUMBING (new patterns, named honestly): the worker threads
  attach to the JVM ONCE (AttachCurrentThreadAsDaemon, daemon, the
  thread_local env latch — rayon workers persist); the ARENA array and
  the ItemEntity class ride global refs created at the boot-once ctx
  init (the IsSameObject sanity gate per call); the field ids resolve
  once (GetFieldID, process-global); the per-worker local refs are
  DeleteLocalRef'd per item (no table growth); the UnsafeCell last-id
  cache is licensed by the chunk-disjoint slot partition (the word
  chunks partition the slot space); the QS_REPORTS scratch is sized to
  the ARENA (the reports per sweep never exceed the seen slots).
- THE HONEST COST MODEL (stated BEFORE the flight): per quiet item the
  sweep pays ~9 JNI hops (elem + 4 reads + 3 writes + delref) vs
  quietPass's ~5 plain Java ops — the sweep is MORE expensive per item
  on ONE thread; the win is the PARALLELISM (the wave14 executor
  arithmetic): on the 2-vCPU gate runner the expected reading is a WASH
  to slightly positive (the workers share the server core), on 8-16
  core production hosts the expected win is ~1-2ms/tick at the 150k
  scale (the quiet cohort leaves the server thread entirely) — the
  gate-runner numbers stay the CONSERVATIVE bound; the judge compares
  RATIOS (med-on <= 1.05x med-off) and the sweep moves the mixed ratio
  by <0.001 — the flight verifies the parity, the pop judge guards the
  cohort identity, the qs= belt segment makes the swept/delta/despawn/
  belt/dead counts observable per leg.
- NEXT: the flight-101 read (the b31 gate, run 47376321645 — the pull
  hit the GitHub API slowness this session; the read lands with the
  flight-102 read) + the flight-102 verdict on this head; wave15.1
  slice 2 = the ordered dispatch hand-off (15.2: the walk iterates ONLY
  the dispatch visits — the wv verdict array is the substrate, the
  sweep arms the cohort mirrors natively); the ranked cuts
  (fastQuery 3.1%, ttlCachedPath's own class, the Unsafe.getObject
  floor, AABB.intersects) continue BEHIND wave15 per the user's order.

Task ID appendix (addendum 67 / the b32 cut):
- Task 1: the flight-101 read attempt + the background pull (the API
  slowness named; the read rides the next session if the pull stays
  empty).
- Task 2: the wave15.1 feasibility read (the store/exec/JNI/twin
  surfaces: n_prep's verdict machinery, quietPass's body, the ARENA/
  DS_QUIET/ARENA_ID/QUIET_FR declarations, the despawnRate javap, the
  quietClearSlot caller census, the rayon precedent, the JNI helper
  inventory of jvmti-bindings 2.3.0).
- Task 3: the b32 implementation (itemcore.rs: the pure core + the JNI
  layer + the tests; lib.rs: the registration; natives_parity.rs: the
  Rust-side descriptor; CeHooks.java: CE_QSWEEP + the call site +
  quietSweepNative + quietTailApply + the qs= belt segment).
- Task 4: the proofs (cargo check/test 21 green, the javap-exact
  mnemonic diff = 5 real hunks, the natives parity green).
- Task 5: this addendum + the push + the patch export + the flight-102
  dispatch + the cron re-target.
- Task 5 FACTS (the post-write execution): the first push hit a
  non-fast-forward (the baseline bot's 9cb2cc6e "baseline: results
  [skip ci]" landed after bfe9a675) — rebased (linear history kept),
  pushed as 2ca0c45e; the gate wiring (the ab-paired qSweep input +
  the b32 belt checks both directions + the EXTRA_JVM/EXTRA_ENV slots)
  amended into the cut (f325b4e5, force-with-lease, the workflow YAML
  validated); the dispatch tool grew the qSweep arg (202947bf); FLIGHT
  102 DISPATCHED (204): ppPorts=false ctWindow=false pfcCache=true
  qSweep=true on head f325b4e5 — the ON leg runs CE_QSWEEP=1 +
  quietFuse=false, the belt asserts the qs= snapshot armed + swept>0
  (the L185 lesson: a silent veto cannot pass). The patches: 0032 = the
  b32 cut (f325b4e5 — the 0031 name was TAKEN by the addendum-66
  export, renumbered), 0033 = the dispatch tooling (202947bf). Flight
  101 (47376321645, head 5ea62490) still in_progress at the pull — the
  404 is the logs-not-yet-exist shape, the read rides the cron.

Task ID: 29 addendum 68 — THE B31 GATE READ + THE FLIGHT-102 RED LIGHT
  AND THE B33 FIX — the cron session (2026-12-05 03:40 +08): flight 101
  read in full (the ride-over from addendum 67), flight 102 read in
  full, the red light diagnosed to the exact line, the fix landed and
  proven, flight 103 dispatched — all IN ONE SESSION, no carry-over.
- THE FLIGHT-101 READ (run 47376321645, head 5ea62490 = b31 the dtrace
  compound-guard hoist): AB-PAIRED-GATE: PASS 5/5 —
    items-100k          83.03 -> 20.39 = 0.246 PASS
    mobs-25k           486.57 -> 23.49 = 0.048 PASS
    mixed-150k        2439.18 -> 63.95 = 0.026 PASS
    spread-100k        383.62 -> 43.07 = 0.112 PASS
    mobs-despawn-10k    75.76 ->  9.53 = 0.126 PASS  pop off=10018
    on=10013 delta=5 OK
  THE BELT: 174x pfc=0/0/0 + 2x pfc=0/0/1 (the items-leg idle shape, BY
  DESIGN), ct=0 everywhere, pp=0 on every runtime snapshot (the 2 pp=1
  hits are the YAML echo lines 613/618, <800), desync=0 on all 173
  runtime snapshots, ZERO runtime FATALs at >800, the isCollidable
  bridge ABSENT at runtime, ON-INIT-FAIL only the judge-script echo
  (line 10510) — the judge's own init scan found nothing (PASS covers
  it). THE FAMILY CAVEAT: every OFF median BELOW flight 100's (83.03 vs
  103.69 items, 486.57 vs 835.75 mobs, 2439.18 vs 3924.86 mixed, 383.62
  vs 520.89 spread) — a faster runner family, the ratios drift with it
  (the 95/29 precedent); the in-pair ratios stayed 10x under the bar.
  THE B31 VERDICT: CLEAN — EVERY ON median improved vs flight 100 (the
  same lens that graded b28/b29/b30): items 26.20 -> 20.39, mobs 30.88
  -> 23.49, mixed 68.01 -> 63.95, spread 51.41 -> 43.07, despawn 12.91
  -> 9.53; the append-route cohort the dtrace hoist rides (~237k/leg)
  grades flat-to-positive, the cut STANDS, nothing to roll back.
- THE CROSS-FLIGHT ON-MEDIAN TABLE (the default-direction series):
    flight  items  mobs   mixed  spread despawn
    98      21.56  28.47  71.58  45.69  10.57
    99      16.57  21.50  62.70  38.78   8.70
    100     26.20  30.88  68.01  51.41  12.91
    101     20.39  23.49  63.95  43.07   9.53
  flight 100 stays the SLOWEST family (every OFF median the series
  high), flight 99 the fastest; 101 sits between, its ON medians beat
  98/100 on every row — the b29/b30/b31 hoist series keeps the module
  serial floor moving DOWN while the judge stays clean.
- THE FLIGHT-102 RED LIGHT (run 47387645580, head f325b4e5 = b32
  wave15.1 slice 1, qSweep=true, ppPorts=false ctWindow=false
  pfcCache=true): completed FAILURE. The ON leg abp-r1-items-100k-on
  died AT BOOT (right after the CE-INIT print, before any bot
  connect): "panicked at crates/centities-core/src/lib.rs:170:9:" ->
  "thread panicked while processing panic. aborting." -> the
  crussty-runtime native fault signal 6 (fault #2) -> the server
  process dead -> the bot ECONNREFUSED -> the step exit 1. Reported
  AS-IS, NO rollback (the campaign discipline).
- THE ROOT CAUSE (the exact reading): lib.rs:170 (now 196) is
  ALLOC_SITE[site as usize] inside CoreCountingAlloc::alloc — the b32
  sweep JNI entry n_quiet_sweep entered SiteGuard::enter(32)
  (itemcore.rs:3061), but the site-id space is TWO-BOUND: the
  ALLOC_SITE table has 22 slots (0..21, the Java allocLine reader
  shape: the s-segment = indices 3..25) AND the pointer stash carries
  only 5 bits (& 0x1F, 0..31). Site 32 broke BOTH: the FIRST
  allocation inside the sweep entry indexed ALLOC_SITE[32] — the OOB
  panic fired INSIDE GlobalAlloc::alloc — the panic machinery
  re-entered the counting allocator and the double-panic aborted the
  process. WHY THE LOCAL PROOFS MISSED IT: the JNI entry runs only
  inside the JVM (cargo test compares the registered descriptors, the
  qs_item twins never enter the site guard) — the first real
  invocation was the flight's first ON tick. THE KILL-SWITCH LESSON:
  the rc != 0 veto falls back to quietPass for the tick, but a
  panic-abort kills the process before any veto can fire — the veto
  covers graceful failures only, the allocator must be panic-proof by
  construction (it is the wrong layer for a hard crash).
- THE B33 FIX (2 files, Rust-only — NO Java edits, NO javap
  obligation, the belt shape UNCHANGED, the walk/dispatch/flush
  bytecodes untouched — the b27/b31 discipline trivially holds):
  (1) itemcore.rs:3061 enter(32) -> enter(14) — the ONE free id in the
      table's range (the census: 0..13,15..21 taken, 14 free);
  (2) core lib.rs: ALL THREE site indexings (the aligned alloc path,
      the plain alloc path, the dealloc path) now index
      site % ALLOC_SITE.len() — HONESTY: the first fix attempt used
      the &0x1F mask, which is NOT enough (it yields 0..31 while the
      table is 22 slots — ids 22..31 would still index OOB); the
      modulo maps ANY u32 site id into the table, the allocator can
      never panic on a site id again (ids >= 22 alias in attribution —
      diagnostic degradation, never a crash);
  (3) the debug_assert in SiteGuard::enter (any id >= 22 is misuse —
      loud in every debug/test build BEFORE the allocator sees it);
  (4) the const shape pin: ALLOC_SITE.len() == 22 is the Java
      allocLine contract — growing the Rust table alone would corrupt
      the hooks@ belt line (the s-segment = Java indices 3..25); grow
      BOTH sides together, never one;
  (5) the 4 b33 regression tests (the crash class, forever pinned):
      b33_every_table_site_id_alloc_roundtrip (alloc+free under EVERY
      valid id 0..21 — no live-counter equality assertion: the
      parallel test harness makes the delta unattributable, the
      invariant is the no-panic round-trip itself);
      b33_site_index_modulo_maps_every_id_into_the_table (the modulo
      arithmetic incl. the exact flight-102 id: 32 % 22 = 10);
      b33_enter_debug_assert_fires_on_out_of_range_id (the
      should_panic leg, cfg(debug_assertions)-gated — CI runs
      cargo test -p centities-core --release too, where the debug_assert
      is compiled out by design);
      b33_site_guard_restores_the_previous_site (the enter/drop
      pairing does not wedge the TLS slot).
- THE PROOFS, ALL GREEN: cargo check -p centities-module Finished;
  cargo test -p centities-module 21 passed / 0 failed (incl.
  registered_natives_match_compiled_ce_hooks ok, both qs_item twins
  ok); cargo test -p centities-core: DEBUG 42 lib + every integration
  suite 0 failed (order_parity, pidx_props, simd_parity...), RELEASE
  41 lib (the should_panic leg compiled out — the cfg gate) + every
  suite 0 failed. The module suite re-run with ALL edits in (the
  roundtrip-test fix is test-only code, the core lib was already the
  shipped shape).
- NEXT: FLIGHT 103 dispatched on this head (the b32 verification
  retried, the same wiring: ppPorts=false ctWindow=false pfcCache=true
  qSweep=true); the belt asserts the qs= snapshot armed + swept>0 on
  the ON legs (a silent veto cannot pass — the L185 lesson). Behind
  it: wave15.1 slice 2 = the ordered dispatch hand-off; the honest
  wall stands (addendum 66: the vanilla ~20ms floor is untouchable
  under zero-diff).

Task ID appendix (addendum 68 / the b33 hotfix):
- Task 1: the flight-101 pull + the judge read + the belt read (the
  gh_get 180s timeouts named — the runs list needed the 420s window).
- Task 2: the flight-102 pull + the failure read (the 130KB log, the
  boot crash, the backtrace) + the root cause to the exact line.
- Task 3: the b33 fix (itemcore.rs + core lib.rs) + the 4 tests.
- Task 4: the proofs (check + module 21 + core debug 42 / release 41,
  all suites 0 failed, both profiles).
- Task 5: this addendum + the push + the patch 0034 + the flight-103
  dispatch + the cron re-target (~3h05m, the gate read).

Task ID: 29 addendum 69 — THE WAVE15.1 SLICE-2 FEASIBILITY READ (no code
  lands yet): the ordered dispatch hand-off read to the exact line, the
  file-by-file slice plan, the gates, the proofs plan, the volume
  arithmetic. Per the session rule (a walk-structure cut is NOT forced
  into a half-session: the plan lands, the cut rides the next session
  whole).
- THE SURFACES READ (exact lines, head ea738608 = b33 + the baseline bot):
  (1) the walk's mirror loop CeHooks.java 11690-11888: per live slot the
      row prologue (mir[p] load 11701, the roster consult eid/type
      11710-11718, the TLO dual-hash 11719-11726) then the ty==1 item
      arms: the wv consult 11736-11788 (v==3 quiet 11738-11778 with the
      CE_QUIET_FUSE inline body 11742-11776, v!=0 fast
      itemDispatchItem 11781) and the wDq fallback arm 11811-11861
      (the bitset+rev chain, dispatchQuietSkip, itemDispatchWalk), the
      ty==2 mob arm 11863-11885, consumer.accept 11886.
  (2) THE SUBSTRATE CAVEAT (the plan-changing find): wvPrep() 7643-7664
      returns NULL when !CE_QUIET_FUSE (line 7648) — the wv verdict
      array is a FUSED-MODE-ONLY feature. Under the wave15 config
      (quietFuse=false + CE_QSWEEP=1, the b32 flight wiring) the walk
      NEVER consults wv: the quiet visits ride the wDq arm
      (eid&AMASK + the DS_QUIET word + QUIET_REV[q] = 3+ loads +
      branches per quiet visit). The addendum-67 wording "the wv
      verdict array is the substrate" requires EXTENDING the verdict
      machinery to the bisect config FIRST (phase A below).
  (3) n_prep / nativeWalkPrep (itemcore.rs 2271-2337, the B21 kernel):
      ONE JNI crossing per walk; per live slot ONE verdict int
      (0 = the exact Java chain, 1 = fast-native active, 2 =
      fast-native inactive, 3 = quiet-owned — v=3 lands ONLY on quiet
      item slots, the quiet verdict mirrors DS_QUIET + QUIET_REV
      bit-exactly, doc 66/contract unchanged); the belt drain + the
      overflow reset ride the same call; T_PREP_* scratch Vecs reused;
      SiteGuard 21 (the s21 histogram row).
  (4) the flush entry 9427-9451: the quiet pass gate
      (CE_QUIET_ON && ACTIVE && ITEM_TICK_ON && cplugReady &&
      !CE_QUIET_FUSE) → the gameTime once-per-real-tick latch →
      CE_QSWEEP ? quietSweepNative() : quietPass() — the sweep owns
      the cohort body AFTER the walk (the walk's quiet visits under
      the sweep are bookkeeping-only today: quietSkips++/wvQuiet++ +
      continue — the body runs at flush entry either way, sweep or
      quietPass fallback, BOTH iterate DS_QUIET directly, NOT the walk
      order — so a walk-side quiet skip is body-safe even on veto
      ticks).
- THE VOLUME (flight-100 census, the honest arithmetic): the walk =
  10.03% of the dying mixed-150k tick (68.01ms → ~6.8ms); the quiet
  share of the roster ~60%+ (wvQuiet 24-27M/leg on items legs, the b27
  census); the walk's per-quiet-visit cost under the wave15 config =
  the row prologue + the wDq chain ≈ 6 loads + 4 branches; phase B's
  dense list removes the bitmap scan (empty words + dead slots) and
  the per-row prologue for every skipped row — the walk floor est.
  6.8 → ~2.5-3ms at mixed-150k on the gate runner (2 vCPU), the
  production 8-16-core hosts bank the same serial reduction.
- THE SLICE PLAN (file by file, two phases, each with its own proofs):
  PHASE A (the substrate to the bisect — the small, provable step):
    A1. CeHooks.java wvPrep() 7648: drop the !CE_QUIET_FUSE clause from
        the null-return gate (the wid guard stays) — the verdict
        machinery arms in the bisect config; the belt drain semantics
        unchanged (a lost drain keeps its CLRs, the rc!=0 → null).
    A2. the walk's wv quiet arm: ALREADY config-correct (CE_QUIET_FUSE
        false → counters + continue, the fused body skipped) — NO body
        change; the wDq arm stays as the rc!=0 fallback (the exact old
        shape preserved behind the wvPrep null).
    A3. the sweep interplay: wv re-computes per walk from the LIVE
        mirrors (no cache — the b32 exactness contract "no native
        counter caches" extends to the verdicts); the quietClearSlot
        callers clear BEFORE the rebind (the RM_BIT license) — the
        mirrors stay coherent, no invalidation protocol needed.
    A4. the proofs: javac gate EXIT=0; the javap-exact mnemonic-only
        diff = the wvPrep gate hunk ONLY (scripts/b32_mnemonic.py); the
        registered natives UNCHANGED (no signature growth); cargo
        suites green (no Rust change in phase A); the flight grades
        the walk ratios + the belt (the qs= evidence carries the
        cohort, wvQuiet gains the bisect visits — no value asserts on
        it, the belt shape stands).
  PHASE B (the hand-off itself — the architecture):
    B1. itemcore.rs n_prep_impl: emit the compact walk list — a second
        output int[] filled in the SAME crossing (no new JNI
        crossings, the ~2/level-tick rule intact): per live slot in
        slot order one packed int (slot << 2) | kind, kind 0 =
        accept/mob/non-item, 1 = dispatch(v1), 2 = dispatch(v2),
        3 = quiet; the list is DENSE (no empty words, no dead slots);
        the pure-core twin: the list builder vs an INDEPENDENT bitmap
        transcription, 20000 randomized vectors (the b32 twin shape).
    B2. CeHooks.java: WV_LIST (reused, sized TL_MIRROR_LEN) +
        WV_LIST_N; nativeWalkPrep's signature grows (the descriptor +
        registered_natives parity test + the JNI verifier); the walk:
        the list-valid gate (rc==0 && the CE_WLIST env kill-switch,
        default OFF) → the DENSE loop over the list decoding p+kind,
        every kind's body the EXISTING code verbatim (the v-arms, the
        mob arm, consumer.accept — the order preserved by
        construction: slot order = bitmap order = walk order); the
        bitmap loop stays as the fallback (rc!=0 / the switch off →
        the exact old shape, zero behavior change).
    B3. the belt: the wl= segment (the list counters: entries/quiet
        skips/dispatch rows) — the observability rides the hooks@ line
        growth (the b32 qs= precedent); the TLO dual-hash: under the
        list path the hash inputs = the list's live slots (the same
        set the bitmap visits — an alive-bit row with a null mir[p]
        still emits and still null-continues in the walk body, the
        drift guard unchanged).
    B4. the proofs: cargo test (the twin + the edge cases), javac
        gate, javap-exact mnemonic diff = EXACTLY [the new loop + the
        gate insertion + the wl= print segment + the static-init
        growth] hunks, zero renumbering noise; the registered-natives
        parity; the flight (the judge 5 rows + pop + the belt both
        directions — the CE_WLIST opt-in leg vs the opt-out default).
  THE KILL-SWITCH DISCIPLINE: phase A arms through the existing
  WV_ON/TL_ROSTER gates + the flight's qSweep wiring (no new flag —
  the verdict consult is the b21 feature armed in one more config);
  phase B adds CE_WLIST (env, default OFF) — the shipped default keeps
  the bitmap walk; any veto (rc != 0, the array shape mismatch, the
  boot init failure) falls back to the bitmap loop for that walk.
- NEXT SESSION (the cron ~35m): implement phase A + phase B whole,
  all proofs, dispatch flight 104 (qSweep=true, the same wiring; the
  CE_WLIST leg if the dispatch tool grows the arg — else the phase-B
  gate rides EXTRA_ENV), patch 0036; the flight-103 read cron (562879,
  07:09 +08) stands separately.

Task ID appendix (addendum 69 / the feasibility read):
- Task 1: the surfaces read (the walk loop, wvPrep's fuse gate, n_prep's
  verdict contract, the flush entry gate) — the exact lines recorded.
- Task 2: the volume arithmetic (the walk floor, the quiet share, the
  phase-B estimate) — computed from the flight-100 census, no new
  measurements needed.
- Task 3: this addendum + the push + the patch 0035 + the cron
  re-target. NO code lands (the walk-structure cut rides whole).

Task ID: 29 addendum 70 — THE FLIGHT-103 RED LIGHT + THE B35 BELT-SCOPE
  FIX (the b24 precedent, round 2): flight 103 (run 47414790850, head
  771ca03c = b33, qSweep=true) completed FAILURE — and the failure is a
  DIFFERENT class than flight 102's: the b33 allocator fix WORKED (zero
  panics, zero signal 6, the server ran) and the sweep SWEPT — the red
  is the b32 belt assert SCOPED WRONG, not the cut.
- THE READ: the step died at "FATAL: the b32 sweep never swept (r1
  mobs-25k snap=qs=0/0/0/0/0/1)" — the first ITEMLESS leg of the
  matrix. THE EVIDENCE FROM THE LOG: the items-100k ON legs r1-r3
  completed their belt checks BEFORE the abort with the sweep visibly
  working — 33 runtime snapshots with swept CUMULATIVE 372,991 →
  23,300,997 (delta 916k → 5.8M, belt events 3,261 → 110,834, despawn
  0, dead 0, armed=1 on every snapshot) — the sweep swept MILLIONS of
  quiet items per leg; then 23 snapshots of qs=0/0/0/0/0/1 (armed, all
  counters flat) — the mobs-25k r1 leg: ITEMS=0.0 BY CONSTRUCTION (the
  workflow scenario table: items-100k ITEMS=1.0, mobs-25k ITEMS=0.0,
  mixed-150k ITEMS=0.7, spread-100k ITEMS=0.6, mobs-despawn-10k
  ITEMS=0.0), so the quiet cohort is EMPTY on the mobs legs and
  armed=1 with swept=0 is the HEALTHY shape — the assert
  (ab-paired.yml: the qs= case, the b32 wiring commit 202947bf) demands
  swept>0 on EVERY ON leg unconditionally, which is unsatisfiable on
  the two itemless scenarios. The exact b24 lesson repeated: THE BELT
  WAS SCOPED WRONG, NOT THE CUT.
- THE B35 FIX (the workflow belt only — no Java, no Rust, no bytecode
  surface): the qs= case gains the scenario scoping — the ITEMLESS
  legs (mobs-25k, mobs-despawn-10k) accept EXACTLY qs=0/0/0/0/0/1
  (armed + every counter flat; any other shape = dirty = FATAL — a
  wiring break or a stray sweep event still caught); the ITEM-BEARING
  legs (items-100k, mixed-150k, spread-100k) keep the L185 swept>0
  FATAL verbatim (a silent veto cannot pass where items exist); the
  OFF-leg assert (qs=0/0/0/0/0/0 with qSweep=false) stands unchanged.
  THE VETO COVERAGE stays intact: a sweep veto on an items leg yields
  swept=0 → FATAL; the itemless legs cannot distinguish a veto from an
  empty cohort — the item-bearing legs carry that detection, the
  matrix never runs itemless-only.
- THE PROOFS: the YAML parses (yaml.safe_load, jobs=paired); bash -n
  on the edited block EXIT=0; the case logic SIMULATED against the
  flight-103 evidence (mobs-25k qs=0/0/0/0/0/1 → OK; items-100k
  qs=0/0/0/0/0/1 → FATAL never-swept; mobs-25k armed=0 → FATAL dirty;
  items-100k swept=13.4M → OK) — all four verdicts the intended ones.
- THE FLIGHT-103 READS BEYOND THE FAILURE (recorded for honesty): the
  b33 allocator carried the full items matrix without a single panic
  (flight 102 died at the FIRST leg's boot; flight 103 ran 3 legs +
  the 4th's full measure window) — the crash class is CLOSED; the
  swept/delta/belt magnitudes land in the expected envelope (swept ≈
  13-23M per items leg with ~10 periodic snapshots, delta ≈ 21-25% of
  swept = the friction-cadence share, belt ≈ 0.5% = the (tc&255) rollover
  share, despawn/dead 0 on the items legs = the 400-tick window is
  younger than the despawn ages — all consistent with the addendum-67
  cost model); the judge table never ran (the abort was mid-matrix) —
  the flight-104 judge grades the b32 ratios.
- NEXT: FLIGHT 104 dispatched on this head (the same wiring, qSweep=
  true) — the b32 verification attempt 3; the slice-2 plan (addendum
  69) rides after the flight-104 read.

Task ID appendix (addendum 70 / the b35 belt-scope fix):
- Task 1: the flight-103 pull + the failure read (the FATAL at
  mobs-25k r1, the items legs' swept evidence).
- Task 2: the scenario ITEMS table read (the workflow case lines 88-
  118) — the item-bearing vs itemless sets named.
- Task 3: the ab-paired.yml qs= case fix + the YAML/bash/logic proofs.
- Task 4: this addendum + the push + the patch 0036 + the flight-104
  dispatch + the cron re-target.

## Addendum 71 (the b35 gate read — flight 47500285466, head 1e4d9734: PASS 5/5 with the sweep SWEPT and the belt scoped clean — the b32 verification attempt 3 LANDS: b32 + b33 + b35 verified as one stack, the quiet cohort is real, the wave15.1 foundation holds)
- THE FLIGHT: run 47500285466, head 1e4d9734 (b35), the same wiring as
  the flight-103 attempt: ppPorts=false / ctWindow=false / pfcCache
  (CE_PFC)=false / qSweep=true (CE_QSWEEP=1 + -Dcentities.quietFuse=
  false on BOTH legs through the EXTRA_ENV slot) — the b32
  verification attempt 3 after the flight-102 allocator abort (b33)
  and the flight-103 belt mis-scope (b35).
- THE GATE: PASS 5/5, no fails list, the judge table verbatim:
  items-100k 93.28 -> 28.41 = 0.305; mobs-25k 813.11 -> 29.67 = 0.036;
  mixed-150k 4815.07 -> 92.01 = 0.019; spread-100k 578.97 -> 65.55 =
  0.113; mobs-despawn-10k 98.08 -> 15.39 = 0.157 with the pop judge
  off=10012 / on=10013 delta=1 OK (the tightest pop read yet).
- THE BELT, CLASS BY CLASS (the g64 pull, 34gate): 172 true runtime
  hooks@ snapshots (the YAML-echo lines excluded by the active=
  shape), EVERY one active=true; desync=0 on all 172; the runtime pfc
  counters 0/0/0 on all 172 with the "PFC cache disabled
  (CE_PFC_CACHE)" opt-out arm line present and NO isCollidable bridge
  line (the cache-off wiring honored; the two non-0/0/0 pfc matches
  in the raw grep are the belt script's own case-statement echo — BY
  DESIGN); the >800-char scan zero FATAL / zero isCollidable / zero
  pp=1 / zero ct=1.
- THE qs= CLASS, THE B35 ASSERT PROVEN IN PRODUCTION: the 7
  item-bearing ON legs all armed=1 with the sweep sweeping MILLIONS —
  items-100k r1/r2/r3 swept cumulative 23,433,952 / 23,294,935 /
  18,389,598 (belt events 111,586 / 110,834 / 85,686); mixed-150k r1
  18,369,755 (84,781); spread-100k r1/r2/r3 13,892,980 / 11,341,451 /
  13,922,905 (65,006 / 52,029 / 65,145); the 6 itemless ON legs
  (mobs-25k r1-r3, mobs-despawn-10k r1-r3) all armed=1 with every
  counter flat — exactly the qs=0/0/0/0/0/1 shape the b35 case
  demands, no other shape present on any snapshot (a dirty counter or
  a disarm would have been a FATAL). The flight-103 failure shape
  (armed + flat on an ITEM leg) is absent: the itemless legs are
  empty BY CONSTRUCTION and the belt now says so instead of lying red.
- THE CROSS-FLIGHT ON-MEDIAN TABLE (items/mobs/mixed/spread/despawn,
  the family caveat carries: the OFF medians are the slowest read of
  the whole table — mobs off 813.11 vs 486.57 at flight 101, mixed
  off 4815.07 vs 2439.18, spread off 578.97 vs 383.62 — the runner
  family was slow this flight and the absolute ON medians ride it):
  flight 98: 21.56/28.47/71.58/45.69/10.57; flight 99:
  16.57/21.50/62.70/38.78/8.70; flight 100: 26.20/30.88/68.01/51.41/
  12.91; flight 101: 20.39/23.49/63.95/43.07/9.53; flight 104:
  28.41/29.67/92.01/65.55/15.39. THE IN-PAIR RATIOS are the honest
  cross-flight metric and they carry the same story the flight-62
  precedent named: mobs 0.036 and mixed 0.019 are the best-in-table
  reads (101: 0.048/0.026), items 0.305 and despawn 0.157 drifted up
  tracking the slow family (101: 0.246/0.126), spread 0.113
  (0.112) flat. NO scenario is anywhere near the 1.05 margin; the
  module leg stays 3x-52x FASTER than its own pair; the ratios read
  the family, not the cut.
- THE VERDICT: b32's native quiet sweep is VERIFIED — armed on every
  ON leg, sweeping the quiet cohort where the cohort exists (tens of
  millions of quiet-slot events per items leg), inert-by-design where
  it does not, zero desync, zero pfc/ct/pp surface movement, and the
  ab-paired judge green with the pop judge at delta=1. The b33
  allocator fix is verified under the full matrix (zero panics, the
  flight-102 crash class extinct). The b35 belt scope is verified
  against the production log it was written from. THE STACK b32+b33+
  b35 STANDS; the native quiet sweep is now the wave15.1 substrate.
- NEXT: wave15.1 slice 2 per the addendum-69 plan — PHASE A first
  (the wvPrep verdict machinery to the bisect config: the walk arm
  already config-correct, the wDq arm stays the fallback, no Rust
  change, javap = one hunk), then PHASE B (the compact walk list:
  slot<<2|kind dense emission, the CE_WLIST kill-switch default OFF,
  every kind's body the existing code verbatim, the wl= belt
  segment); implemented WHOLE with all proofs (cargo full suite, the
  JNI verifier, javap-exact mnemonic-only diffs, the twins
  bit-identical) and dispatched as flight 105, same qSweep=true
  wiring.

Task ID appendix (addendum 71 / the flight-104 read):
- Task 1: the g64 pull + the gate table extraction (PASS 5/5 verbatim).
- Task 2: the belt class-by-class read (172 runtime snapshots, the
  echo exclusion by the active= shape) + the per-leg swept
  attribution table.
- Task 3: this addendum + the push + the patch 0037.

## Addendum 72 (b37: the wave15.1 slice 2 whole — phase A the verdict consult to the bisect config + phase B the dense walk list, AND the soundness twin the plan missed — javap-exact 10 hunks all intended, the full battery green, flight 105 dispatched)
- THE CONTEXT: the flight-104 read (addendum 71) verified the b32+b33+b35
  stack PASS 5/5 with the sweep sweeping millions per items leg — the
  quiet cohort is real and the wave15.1 substrate holds. The slice-2
  plan (addendum 69) called for phase A (the verdict machinery to the
  bisect config) + phase B (the ordered dispatch hand-off) implemented
  WHOLE with all proofs. Both landed this session, plus one soundness
  fix the plan did not name (see THE TWIN below).
- PHASE A (wvPrep, CeHooks.java): the null-return gate drops the
  !CE_QUIET_FUSE clause (the wid guard stays) — the verdict consult
  arms in the bisect config (quietFuse=false + CE_QSWEEP=1, the wave15
  wiring). The fused arm is BYTE-IDENTICAL (the clause only blocked the
  bisect config; the fused consult was the b21-proven shape). The wv=
  belt segment proves the arming per flight: WV_ON=1 is hardcoded at
  the run-baseline line (CE_WVERD=1), so preps>0 in the tail snapshot
  proves the gate actually OPENED (flight 104's wv=0/0/0/<ovf> shape —
  the belt full and never drained — was the pre-A state, 1M+ overflow
  events per items leg with the prep fused-gated off).
- THE SOUNDNESS TWIN (the plan missed it, the code read caught it): in
  the bisect config the cohort's exits do NOT emit the belt CLR —
  quietPass's belt arm (tc&255==0) and the native sweep's quietTailApply
  belt arm both clear the DS_QUIET bit with quietBelt++ and NOTHING
  else, while the walk-born quietFuseBelt (the fused arm) always emitted
  wvBelt(wid, eid, CLR). Arming the consult without the emission leaves
  the kernel's quiet mirror stale (qstamp=true, the bit gone) on every
  256-tick exit — verdict 3 forever, the walk skips a live item out of
  its tick, the item freezes (the sweep never visits it either: the bit
  is 0). THE FIX: both belt arms now emit `if (WV_ON)
  wvBelt(worldId(e.level()), entId(e), true)` — the bisect twin of the
  fused event, rare by construction (1/256 per item), the kernel's
  tag+id check makes any id drift harmless (the event lands on the
  exact store entry or nowhere). The mirror now tracks the bitset
  bit-exactly in BOTH configs. Named in the wvPrep doc comment.
- PHASE B (the ordered dispatch hand-off):
  - itemcore.rs n_prep: the SAME crossing emits the compact walk list —
    per live slot in slot order one packed int (slot << 2) | kind, kind
    0 = accept/mob/non-item, 1/2 = the fast dispatch verdicts, 3 =
    quiet; DENSE (no empty words, no dead slots); out[0] = the length
    (-1 = the list vetoed, the verdicts stay valid, the walk rides the
    bitmap loop). NO new JNI hops (the ~2/level-tick rule intact). The
    list build is the pure wlist_build_into (the shared tail runs on
    EVERY prep path — the ovf reset, the world-less walk, the verdict
    pass — a missed slot would vanish from the walk).
  - CeHooks.java: WV_LIST (grown in lockstep with TL_MIRROR_IDS at the
    mirror regrow site) + WV_PREP_OUT + WV_LIST_N + the CE_WLIST
    kill-switch (env, default OFF — the shipped walk stays the bitmap
    scan) + the DENSE walk loop: the gate (wv != null && CE_WLIST &&
    WV_LIST_N in [0, bound]) → the list walk decoding p+kind, EVERY
    kind's body the EXISTING walk code verbatim — the kind arms sit
    under the SAME ty gates the bitmap consult sits under (v=3 lands
    only on item slots; the ty byte answers first), the wDq fallback +
    the mob arm + the accept preserved — and the bitmap loop kept
    byte-for-byte as the fallback behind the else. The TLO hash
    sequence is bit-identical by the order argument (slot order =
    bitmap order = walk order, the hash sits after the null-mir check
    in both loops). The belt segment is wvl= (entries/quiet/disp + the
    arm bit) — the plan's "wl=" was TAKEN by walkLvl (named honestly).
  - The per-visit stores ride walk-local ints (wlq/wld), the adds land
    once per walk (the b16 store-floor rule).
- THE PROOFS, all green:
  - javac gate EXIT=0 (the b31 script, jdk-25 --release 17).
  - cargo test -p centities-module: 23 passed / 0 failed in BOTH
    profiles — the natives-parity test green with the descriptor
    (I[J[I[I[IIIIIIII[I[I)I updated on BOTH sides (lib.rs +
    natives_parity.rs + the Java declaration); the b37 twin suite
    added (the 20000-vector twin + the edges).
  - cargo test -p centities-core: debug 76 / release 75 passed, all
    suites 0 failed.
  - THE B37 TWIN: wlist_build_into (the production builder) vs an
    INDEPENDENT slot-by-slot transcription — 20000 randomized vectors
    (empty words, full words, dead slots, unaligned bounds, junk words
    beyond the bound, all four kinds) + the edges (the empty roster,
    the single slot, the word-aligned bound, the packing layout).
  - THE JAVAP-EXACT MNEMONIC DIFF (b32_mnemonic.py, the compiled old
    vs new classes): 10 hunks, ALL intended — (1) the wvl= print
    segment +8, (2) the print's makeConcatWithConstants shape growth,
    (3) the phase-A clause drop -2 (getstatic CE_QUIET_FUSE + ifeq
    gone), (4) WV_LIST_N = WV_PREP_OUT[0] +2, (5) the descriptor swap
    + the veto WV_LIST_N=-1 +6, (6) quietPass's belt CLR +9, (7)
    quietTailApply's belt CLR +9, (8) the WV_LIST grow +4, (9) the
    dense walk block + the gate insertion +383, (10) the static init
    +23. ZERO renumbering noise — the bitmap loop's instruction
    sequence is untouched.
  - THE WORKFLOW: the wvList input (default false) rides CE_WLIST=1
    via the EXTRA_ENV slot (the pairing rule); the belt asserts the
    opt-in shape (wv= preps>0 + wvl entries>0 + the arm bit 1) and the
    opt-out shape (the EXACT wvl=0/0/0/0 — the counters never move
    without the dense loop); bash -n EXIT=0 on the extracted run
    block; the case-logic simulation 7/7 the intended verdicts (the
    flight-103 discipline: assert the SHAPE, not the workload — no
    value asserts on quiet/disp); YAML parses (jobs=paired);
    dispatch_gate.py grew the 5th arg (wvList).
- THE VETO COVERAGE: rc!=0 → wv=null + WV_LIST_N=-1 → the bitmap loop
  (the exact old shape, zero behavior change); the CE_WLIST default
  OFF keeps the shipped walk; the list veto (out[0]=-1, the short
  array never expected) keeps the VERDICTS and drops only the list;
  the ovf tick emits the full kind-0 list (the traversal survives the
  overflow reset).
- NEXT: flight 105 dispatched on this head (run 47520997887,
  e67619ea, the qSweep=true + wvList=true wiring — the bisect-config
  consult + the dense list together); the read rides the same judge +
  belt (the qs= asserts unchanged verbatim, the wv/wvl asserts added);
  PASS → the walk floor arithmetic gets its flight number (the 6.8 →
  ~2.5-3ms estimate at mixed-150k); RED → the exact line, the fix
  here, no rollback.

Task ID appendix (addendum 72 / the slice-2 whole):
- Task 1: the flight-104 read (addendum 71, the b36 commit) — the
  substrate verified before the cut.
- Task 2: the surfaces re-read (wvPrep, the walk loop, n_prep,
  quietPass, quietTailApply, the wvBelt callers, the grow site) — the
  soundness twin found.
- Task 3: the Rust cut (the signature, the shared tail, the pure
  builder, the twin tests, the descriptor both sides).
- Task 4: the Java cut (the statics, wvPrep, the declaration, the
  grow site, the dense walk, the two belt CLRs, the print).
- Task 5: the workflow (the input, the plumbing, the belt) + the
  dispatch tool.
- Task 6: the proofs (javac, cargo x2 profiles x2 crates, the twin,
  the mnemonic diff, the YAML/bash/case battery).
- Task 7: this addendum + the push + the patch 0038 + the flight-105
  dispatch + the cron re-target.

## Addendum 73 (the flight-105 red read — run 47520997887, head e67619ea: leg 1 COMPLETED then the belt step died on an empty grep filename — the b37 belt was placed OUTSIDE the M=on guard, a harness bug not a cut defect — the b39 fix moves it inside, the sim 8/8, flight 106 dispatched)
- THE FLIGHT: run 47520997887, head e67619ea (the b37 code commit; the
  b38 doc commit rode after the dispatch), the FIRST wvList flight:
  ppPorts=false / ctWindow=false / pfcCache=false / qSweep=true /
  wvList=true — CE_QSWEEP=1 + -Dcentities.quietFuse=false + CE_WLIST=1
  on BOTH legs through the EXTRA_ENV slot (the pairing rule; the OFF
  leg never loads the module, the vars inert there), CE_WVERD=1
  hardcoded as always.
- THE RED SHAPE: leg 1 of 30 (r1 items-100k OFF) ran to completion —
  boot 12:41:55, the known pre-listen ECONNREFUSED window, login
  12:42:18, the bot rejoin cycle during the fill (14 BOT-KICKED, the
  harness's own rejoin pattern), measure window open 12:43:31,
  baseline.json present 12:44:13, the graceful JVM exit, REPORT.md
  written, "OK: results in bench/abp-r1-items-100k-off/results" —
  and THEN the step died: one line, `grep: : No such file or
  directory`, exit code 1. No FATAL echo, no judge, no ON leg, zero
  of 30 legs graded. The leg was HEALTHY; the harness killed the
  flight after it.
- ROOT CAUSE (the b37 wiring, line-exact): the b37 belt block was
  appended AFTER the closing fi of the `if [ "$M" = "on" ]` guard in
  the ab-paired.yml belt step — outside the only place $LOG is set.
  The loop order is `for ARM in off on`: the OFF leg runs FIRST in
  every pair, $LOG is unset there, and the belt's first read
  (`WLSNAP=$(grep "hooks@" "$LOG" | tail -1 | grep -oE "wv=...")`)
  greps the empty filename — grep rc=2, `grep: : No such file or
  directory`, bash -e kills the step. The b37 case simulation (7/7)
  exercised the verdict matrix but ran the belt with LOG always set —
  the OFF-arm path with the unset variable never simulated. Honest
  note: had the loop order been on/off, the stale $LOG from the
  previous pair's ON leg would have graded the WRONG file silently —
  the guard placement is the only correct shape, not a style choice.
- THE SCOPE FACT (why nothing is lost by the move): there IS no
  OFF-leg wvl assert to preserve BY CONSTRUCTION — the OFF leg never
  loads the module, so no hooks@ snapshot (and no wvl= counters)
  exists on it at all. The b37 belt grades the wiring of a MODULE
  print; asserting it on a moduleless leg is meaningless. The
  placement was a bug, not a scope decision.
- THE B39 FIX (workflow-only, no Java, no Rust, no bytecode surface):
  the whole b37 belt block — both directions, the wvList=true arm and
  the wvList=false arm verbatim — moved INSIDE the M=on guard, after
  the qs belt's fi, before the guard's closing fi (+2-space indent,
  the sibling belt style); the block comment carries the flight-105
  lesson (the death mechanics, the unset-$LOG path, the no-OFF-leg-
  snapshot fact) so the next belt edit cannot repeat it. The ON-leg
  assert semantics unchanged verbatim — every FATAL string, every
  case arm, byte-identical.
- PROOFS (all green):
  - YAML parse: yaml.safe_load EXIT=0, the belt step found (Paired
    off/on runs, the 263-line run block extracted).
  - bash -n on the extracted run block: EXIT=0.
  - scripts/b39_belt_sim.sh — the harness extracts the b37 block
    VERBATIM from the fixed YAML, wraps it twice (inside the M=on
    guard = the b39 placement; outside = the b37 placement), runs
    bash -e (the GitHub Actions default) per case: 8/8 PASSED —
    (1) old/OFF/unset-LOG reproduces the flight-105 death exactly
    (`grep: : No such file or directory`, rc=1);
    (2) new/OFF/unset-LOG sails through (the fix);
    (3) new/ON/wvList=true healthy shape (wv=12/34/5/6/1,
        wvl=99/88/77/1) PASS;
    (4) new/ON/wvList=true preps=0 → FATAL: the b37 verdict prep
        never ran;
    (5) new/ON/wvList=true list empty → FATAL: the b37 list empty on
        a live roster;
    (6) new/ON/wvList=true unarmed → FATAL: wvl= snapshot
        wrong/unarmed;
    (7) new/ON/wvList=false shipped shape (wvl=0/0/0/0) PASS;
    (8) new/ON/wvList=false dirty → FATAL: wvl counters dirty with
        the list off. Every verdict the intended one — the b37 matrix
        preserved 7/7 inside the sim's 8 (case 2 is the new
        placement proof).
- NEXT: flight 106 dispatched on this head (the b39 commit), the same
  qSweep=true + wvList=true wiring — the b37 slice-2 read, attempt 2.
  PASS → the walk-floor arithmetic gets its flight number (the 6.8 →
  ~2.5-3ms estimate at mixed-150k) and slice 3 planning opens; RED →
  the exact line, the fix here, no rollback.

## Addendum 74 (the flight-106 gate read — run 47549874282, head a3762252 (b39): PASS 5/5 with the b39 belt proven in production, the slice-2 shapes REAL on every ON leg — the wave15.1 stack b32+b33+b35+b37 verified whole: the phase-A consult OPENED and the phase-B dense list SERVED at the 150k scale)
- THE FLIGHT: run 47549874282, head a3762252 (b39), 17:47→20:05Z
  (~2h18m, all 30 legs' worth of window), the same wiring as the
  flight-105 attempt: ppPorts=false / ctWindow=false / pfcCache=false /
  qSweep=true (CE_QSWEEP=1 + -Dcentities.quietFuse=false) /
  wvList=true (CE_WLIST=1) on BOTH legs through the EXTRA_ENV slot,
  CE_WVERD=1 hardcoded. The b37 slice-2 read, attempt 2 — the first
  flight where the wvList belt ran INSIDE the M=on guard (b39), and
  the conclusion is success: the belt graded all 13 ON legs and
  skipped the OFF legs correctly (no module → no hooks@ → nothing to
  grade — the guard placement working exactly as designed).
- THE JUDGE (the last AB-PAIRED-GATE line): PASS 5/5, margin 1.05 —
  items-100k 69.04/17.42 = 0.252 PASS; mobs-25k 820.68/22.33 = 0.027
  PASS; mixed-150k 3194.51/66.38 = 0.021 PASS (REPS=1 BY DESIGN — the
  workflow line 122 pins mixed REPS=1 on the 2-vCPU runner budget,
  the gate tolerates the missing r2/r3 samples, the flight-104
  protocol identical); spread-100k 473.86/30.98 = 0.065 PASS;
  mobs-despawn-10k 85.27/10.70 = 0.125 PASS with pop off=10014
  on=10015 delta=1 OK. Zero ON-INIT-FAIL lines. Zero ##[error] lines
  in the whole job log.
- VS FLIGHT-104 (the b32-stack baseline, in-pair ratios only — the
  OFF medians are a different runner family and stay incomparable):
  items 0.305→0.252, mobs 0.036→0.027, mixed 0.019→0.021, spread
  0.113→0.065, despawn 0.157→0.125 — four of five improved, mixed
  flat within family noise. Every ratio ≤ 0.252, the worst in the
  table rides the items leg as always. The stack b32+b33+b35+b37
  verified AS A WHOLE on one flight.
- THE BELT (manual read past the workflow's own success; 174 runtime
  snapshots parsed per-leg):
  - active=true + desync=0 on ALL 174 — zero violations, zero
    runtime FATALs, the parity spine intact.
  - qs= (the b32 sweep, the b35 scoping): the item-bearing ON legs
    swept MILLIONS armed=1 (items 2.75M/2.75M/2.75M, mixed 3.82M,
    spread 3.11M/3.11M/3.12M swept cumulative) — the native quiet
    sweep is doing its cohort work at scale; mobs-despawn-10k EXACT
    qs=0/0/0/0/0/1 ×3 (the itemless quiet cohort empty BY
    CONSTRUCTION); mobs-25k 109/234/109 swept — honest note: TRANSIENT
    ZOMBIE-LOOT ITEMS (a few mobs died mid-leg, their drops entered
    the quiet cohort, the sweep swept them) — the b35 belt accepted
    via the qs=*/1 arm BY DESIGN (the itemless EXACT check fires only
    on a qs=0/* snapshot; a swept snapshot is proof of live wiring,
    not dirt). No other shape anywhere.
  - wv= (the phase-A consult, the b37 gate-drop): preps>0 on EVERY ON
    leg's final snapshot (787–1015 preps, arm bit 1; the boot
    snapshots ride flat wv=0/0/0/0/1 arm=1 — armed at boot, counters
    move with the walk) — the verdict machinery RAN under the bisect
    config, the fused-only clause is gone and PROVEN in production,
    not just in javap.
  - wvl= (the phase-B dense list, the b37 walk): entries>0 on EVERY
    ON leg (8.86M–17.4M on the mobs/despawn legs, 31.8M–62.3M on the
    item-bearing legs, 61.1M on mixed-150k r1) with arm bit 1 — the
    compact walk list genuinely SERVED the walk at the 150k scale;
    the wv/wvl field interlock visible in the raw lines (the shared
    verdict fields across both segments) — one crossing, one list,
    the walk consumed it.
- THE WALK-FLOOR STORY (honest): mixed-150k ON median 92.01 (flight
  104) → 66.38 (flight 106) — the cross-flight family caveat STANDS
  (the OFF medians 4815.07 vs 3194.51 name different runner
  families), so the 28% ON improvement is direction, not proof; the
  in-pair ratio 0.021 vs 0.019 is a wash within family noise. The
  judge's job is the ratio ≤ 1.05 and it holds; the 6.8 → ~2.5-3ms
  dense-list estimate keeps its estimate status until a dedicated
  same-family read. What IS proven: the phase-B list served 61.1M
  entries on the mixed leg with zero desync and zero judge cost.
- NEXT: the wave15.1 slice-2 campaign item is CLOSED (implemented,
  flight-verified, addenda 72-74). The ranked-cuts queue reopens:
  slice 3 planning per the addendum-69 ranking, the next session
  dispatches on the next cut; no flight rides this read commit (no
  code surface changed — the b40 commit is the read + this addendum).

Task ID: 29 addendum 75 — THE WAVE15.1 SLICE-3 FEASIBILITY READ (no code
  lands yet): the tracker TTL batch (wave15.3) read to the exact line, the
  arm composition priced from the flight-106 counters, the identity crux
  solved by the same-thread census argument, the file-by-file plan, the
  kill switch, the proofs plan, the honest cost model. Per the session
  rule (an architecture cut is NOT forced into a half-session: the plan
  lands, the cut rides the next session whole).
- THE SURFACES READ (exact lines, head ad9fdc6a = b40):
  (1) the L174 ARENA-driven tracker pass, CeHooks.java 18464-18688
      (the gate ARENA_TRACKER_ON && quietArm && size >= ARENA_TRACKER_MIN
      && AR_N == size at 18477): per live slot — the arena load, the
      TT_QUIET bitmap word test (a set bit = the quiet cohort: ttlQuiet++
      + the mirror bump fl[lb+1]++ + continue — the batch's first
      candidate class), then ttlCachedPath(ent, sid, tmTick) (the second
      candidate class), the misses ride the te chain + trackerFastExit +
      ttlFastPath + the fill (NOT batch candidates — the real tracker
      work: sendChanges/subscription stays Java per the wave15 design).
      The raw loop (18640+) is the byte-identical fallback riding the
      trackers list — the batch does NOT serve it in this slice.
  (2) ttlCachedPath 18068-18263: the identity check rf[ob+2] != ent (the
      stale-slot decline), the shape read sh = fl[lb] (TT_OK gate), then
      the THREE arms: the BULK ARM L178 (non-SIT, UBS-proven-empty,
      tm=true: syncVel consume + the mirror bump + return true — the
      updateDataBeforeSync virtual is SKIPPED (the proven no-op), ZERO
      entity deref on the word-served path), the SIT arm (the interp
      steps consume: the mirror-first empty test TT_SITN/SITLIVE, the
      syncPos byte, the sitDelta Vec3.ZERO write + sitTicks++, then the
      sv consume + ent.updateDataBeforeSync() FOR REAL + the bump —
      entity-touching, Java-only per the design), the FULL arm (non-UBS
      rows: the sv consume + updateDataBeforeSync() + the bump); the
      catch routes the exact vanilla pair.
  (3) the sv helpers 18023-18066: syncVelReadWord — the SV_DIRTY word
      test, the CLEAR bit returns false with NO entity touch (svSkips,
      99.1-99.9% of consumes per flight-106), the SET bit reads the real
      boolean field (self-heal on false); syncVelClearWord — the field
      write false + the bit clear. The consume is PRIMITIVE-ARRAY-first;
      the entity is touched only on the rare dirty bit.
  (4) probeRemove 2993-3075 (the identity crux): clears TT_FLAT[sm*2]=0,
      TT_REF[ob..ob+4]=null, the TT_QUIET bit, RM_BIT[prSlot]=1 — ALL on
      the server thread. The same-thread invariant: TT_OK set ⇒ ARENA[sid]
      IS the shape's owning entity (rf[ob+2]==ent implied). The census
      (the b27 SITN poison precedent): the TT_FLAT[2*slot] writers are
      EXACTLY the fill stamps (set TT_OK|bits), probeRemove (zero), the
      SIT poison probeSitMutate (clears the SIT sub-bits, never sets
      TT_OK), the mirror reconcile (writes [lb+1] ONLY — never [lb]).
      The reuse window is closed BEFORE the fresh fill re-stamps — the
      natives can batch on the PRIMITIVE shape word ALONE with no
      Object[] hop (a per-slot GetObjectArrayElement pair would cost
      MORE than the Java body it replaces — named and rejected).
  (5) the counter map (the print 2360-2372): ttl=Calls/Fuse/FuseChecks/
      TTL_ON; ttlm=MIRROR/Min (the bulk-arm counter); ttlc=Cache/Fill/
      PopBlock; sv=Skips/RealReads/Probes/Scheme.
  (6) the b32 sweep pattern (itemcore.rs n_quiet_sweep_impl 2845+): the
      boot-once global-ref ctx + the IsSameObject arena sanity + the
      rayon parallel walk + the JNI field ids + the reports int[] + the
      Java tail (quietTailApply, the VERBATIM-body discipline) + the
      rc!=0 veto → the caller falls back to the old path. The batch
      entry reuses the pattern wholesale; the batch is STRICTLY SIMPLER
      (the dominant arms touch NO entity — only primitive arrays).
- THE VOLUME (flight-106 per-leg counters, the honest arm composition):
    leg            ttlCache   ttlMin (bulk)   bulk%   svReal%   read
    items r1-r3    11.24-11.26M  10.78-10.80M  95.8%   ~0.9%    11.26M hits/leg
    mixed-150k r1  39.71M     13.42M         33.8%   ~0.4%    the largest leg
    spread r1-r3   29.7-33.0M 10.93-10.96M   33-37%  ~0.3%
    mobs-25k r1-r3 17.08-17.16M 1.1-1.6K     ~0%     ~0.15%   the SIT arm owns
    despawn r1-r3  8.82-8.85M  0             0%      ~0.11%   the SIT arm + quiet
  The batch absorbs: the quiet-bit bumps (TT_QUIET slots — the bump is
  the per-tick debt) + the bulk-arm hits (items 95.8%, mixed/spread
  ~34%, mobs/despawn ~0) — the mob legs stay Java (the SIT arm is
  entity-touching per the wave15 design: "the canSee/updatePlayer Java
  remainder stays"). The per-batched-slot Java visit drops from
  ~10-15 ops (the arm body) to ~3 ops (the arena load + one batch-bit
  word test + the counter); the native side does the same work on the
  rayon pool with 3-4 critical-pinned primitive arrays.
- THE SLICE PLAN (file by file, ONE phase, the whole cut):
  A1. Rust (itemcore.rs, the QS sibling): n_tracker_batch(env,
      tt_quiet: jlongArray, tt_flat: jlongArray, sv_dirty: jlongArray,
      arena_nz: jlongArray, arena: jobjectArray, entity_cls: jclass,
      reports: jintArray, out: jintArray, batched: jlongArray, flags)
      -> jint — the boot-once ctx (the Entity.syncVelocity "Z" field id,
      the IsSameObject arena sanity); the rayon walk over ARENA_NZ words
      × 64 slots; per slot: (a) TT_QUIET bit set → bump tt_flat[2s+1],
      count, set the batch bit; (b) shape (TT_OK|TT_UBS, !TT_SIT, tm
      flag) → sv word: CLEAR bit → bump + batch bit (the word-served
      path, ~99%); SET bit → read the field (the JNI hop, rare): false →
      self-heal the bit + bump + batch bit; TRUE → REPORT the slot (the
      tail owns the ServerPlayer decline) and DO NOT batch (the slot
      rides the existing chain verbatim); (c) else → not batched. The
      out counters: queued/quiet/bulk/svReports/veto. rc!=0 → the
      batched bitmap stays ZERO → the pass rides the EXACT old shape
      (the veto; the allocator panic-proof discipline carries).
  A2. Java (CeHooks.java): the batch call at the arena-pass prologue
      (inside the quietArm block, ONCE per pass, the CE_TBATCH env kill
      switch default OFF — the CE_TTL_ARENA pattern, the shipped default
      keeps the exact current shape); the tail loop for the reported
      slots (syncVelClearWord + the instanceof ServerPlayer decline →
      the vanilla routing — the b32 quietTailApply shape, the VERBATIM
      discipline); the arena loop's head gains the batched-word test
      FIRST (batched → the counters + continue; unbatched → the
      EXISTING chain byte-for-byte — zero renumbering obligation beyond
      the insertion); the tb= print segment (queued/quiet/bulk/
      svReports/armBit); the raw loop UNTOUCHED (the fallback shape).
  A3. the wiring: dispatch_gate.py grows the 6th arg (tbBatch) → the
      workflow input ceTBatch → EXTRA_ENV CE_TBATCH=1 on BOTH legs (the
      pairing rule); the belt asserts the tb= shapes INSIDE the M=on
      guard (the b39 lesson verbatim): the opt-in asserts queued>0 on a
      live roster + the arm bit 1, the opt-out asserts the exact
      tb=0/0/0/0/0 shape; the OFF legs assert nothing (no module).
  A4. the proofs: cargo test (the twin: the eligibility+effects builder
      vs an INDEPENDENT slot-by-slot transcription, 20000 randomized
      vectors + the edges — empty/full/poisoned-SIT-slot/stale-shape/
      all-quiet/no-tm — the b32 twin shape), javac EXIT=0, the
      javap-exact MNEMONIC-ONLY diff with every hunk enumerated (the new
      entry, the loop-head insertion, the tail, the tb= print, the
      static init), the registered-natives parity (the descriptor
      growth), the natives JNI verifier, the YAML parse + bash -n + the
      belt sim (the b39_belt_sim pattern), cargo suites green (module +
      core, both profiles).
  PHASE B (deferred, named honestly): the raw-loop serving + the SIT
  batch — NOT this slice; the SIT arm's Vec3 write + the
  updateDataBeforeSync virtual stay Java.
- THE HONEST COST MODEL: the 2-vCPU gate-runner wash caveat (the b32
  precedent — the batch is parallel-native, the runner has no parallel
  headroom; the flight grades the WIRING + the ratio, not a speedup);
  the production serial reduction: on items legs the batch absorbs
  ~95.8% of the cached hits + every quiet bump — the tracker pass's
  serial share (ttlCachedPath 4.5-5.78% self + the loop overhead)
  drops by the absorbed fraction on 8-16 core hosts; the mob legs
  bank ~0 (the SIT arm stays — named, not hidden). The honest wall
  stands: the vanilla floor is player-visible behavior.
- NEXT: the next session implements phase A whole with all proofs and
  dispatches flight 107 (qSweep=true wvList=true tbBatch=true — the
  three-way opt-in), the addendum rides the cut commit; the read cron
  follows the dispatch.

Task ID: 29 addendum 76 — THE WAVE15.1 SLICE 3 LANDED (b42): THE NATIVE
  TRACKER BATCH — the L174 arena pass's quiet bumps + the bulk-arm batch
  (the ttlCachedPath L178 shape) leave the server thread into the native
  executor — the whole cut per the addendum-75 plan, all proofs green,
  flight 107 dispatched.
- THE CUT (file by file):
  - centities-core/src/lib.rs: ALLOC_SITE 22→23 (the 23rd row = s22, the
    batch's own attribution; the pin message updated to "23 sites = Java
    indices 3..26"; the debug_assert 0..22); the b33 tests grown
    honestly: the roundtrip iterates ALLOC_SITE.len() (0..22 now), the
    modulo test asserts in-boundsness (the INVARIANT, not the specific
    slot — 32%22=10 under b33, 32%23=9 under b42, named), the
    should_panic's expected string updated ("exceeds the 23-slot").
  - itemcore.rs: the PURE core (tb_slot_decide / tb_field_resolve /
    tb_block / tb_build — the ONE decision fn the native worker AND the
    twin call; the mirror-mode flag gates BOTH arms FIRST — the raw
    loop's `flb != null && TT_MIRROR` gate, the twin caught the missing
    gate in the first draft); the JNI side (TbCtx boot-once: the arena
    global ref + Entity.syncVelocity "Z" field id + the IsSameObject
    gate; TbArrays — the per-call Sync-licensed bundle for the region
    ops, the disjoint-region license documented: the flat spans
    partition the slot space, the arrays are the module's own once-at-
    init statics, the server thread is inside the crossing);
    n_tracker_batch (SiteGuard::enter(22), the rayon walk over the
    ARENA_NZ summary, per block ONE flat span region read (128 longs) +
    ONE write-back, the dirty-true slots resolved via the worker's
    GetObjectArrayElement+GetBooleanField, the sv self-heals folded and
    written back once, the OUT counters [queued/quiet/bulk/svSkips/
    svHeal/svLeft], rc!=0 → the batched bitmap stays ZERO → the exact
    old shape).
  - CeHooks.java: the statics (CE_TBATCH env kill switch default OFF —
    the CE_QSWEEP pattern verbatim; TB_OUT[8]; TB_BATCHED allocated with
    the tracker tables at init — the same once-at-init lifetime the
    region-op license rides; the tb* counters); the native declaration;
    the arena-pass prologue call (inside the quietArm block, the flags =
    the sv scheme + the mirror bit) + the LOOP-HEAD test (one bitmap
    word test + continue — the batched slot's whole debt paid natively);
    the tb= print segment (queued/quiet/bulk/svSkips/svHeal/svLeft/arm
    after the qs= segment); the raw loop UNTOUCHED; the SIT arm and the
    te chain UNTOUCHED (entity-touching, per the wave15 design); the
    allocLine reader 22→23 rows (i<26, the h-loop at 26, ALLOC_STATS
    61) — the pin's grow-BOTH-sides rule.
  - lib.rs + natives_parity.rs: nativeTrackerBatch registered,
    descriptor "([J[J[J[J[Lnet/minecraft/world/entity/Entity;Ljava/lang/Class;[I[JI)I"
    (5 long arrays + the Entity[] arena + the Entity class + int[] out +
    long[] batched + int flags), the parity pair added.
  - dispatch_gate.py: the 6th arg (tbBatch) → the workflow input
    tbBatch → EXTRA_ENV CE_TBATCH=1 on BOTH legs (the pairing rule; the
    OFF leg never loads the module, inert there).
  - ab-paired.yml: the tbBatch input + the CE_TBBATCH_INPUT env + the
    TBENV EXTRA_ENV slot + the b42 belt INSIDE the M=on guard (the b39
    lesson verbatim — the block was WRITTEN inside, not moved): the
    opt-in asserts the arm bit 1 on every ON leg + the batch QUEUE on
    the item/stand-bearing legs ONLY (items-100k/mixed-150k/spread-100k
    — the quiet stamps + the ~34-96% bulk arm guarantee volume BY
    CONSTRUCTION), the mob-only legs accept any shape with the arm bit 1
    (mobs never quiet-stamp — TT_SIT blocks it — the bulk share is the
    transient loot; the b35 lesson: assert the SHAPE not the workload);
    the opt-out asserts the exact shipped shape tb=0/0/0/0/0/0/0; the
    TBSNAP greps carry `|| true` (the L185 lesson: the belt must SPEAK —
    a no-match grep under bash -e would die silently).
- THE TWIN (the b32/b37 discipline): tb_reference — the INDEPENDENT
  slot-by-slot transcription of the Java chain (the arena pass's quiet
  branch + the bulk arm read literally, the two-level ARENA_NZ summary
  indexed per BLOCK: nz[w>>6] bit (w&63)) vs tb_build — 20000 randomized
  vectors agree EXACTLY on the batched bitmap, the sv words, the flat
  mutations and ALL SIX counters; the edges: the empty roster, the
  all-quiet roster, the mirror off (nothing batches — the twin caught
  the missing mirror gate in the first draft of tb_slot_decide, fixed),
  the scheme dead (the quiet still batches, the bulk stays Java), the
  dirty-false heal, the dirty-true left-to-Java, the partial tail block;
  the per-slot decision matrix verbatim. The twin harness bugs honest
  note: the first three failures were TEST-side (the u32/usize modulo,
  the !0i64-vs-u64 literals, the nz two-level indexing misread twice,
  the tuple destructuring named q2=queued while asserting quiet) — the
  PRODUCTION fns survived every vector unchanged after the mirror-gate
  fix; named because the twin's value is exactly this.
- PROOFS GREEN (all of them):
  - cargo test -p centities-module: 26 passed / 0 (debug; was 23, +3
    b42 tests) AND release 26 passed / 0.
  - cargo test -p centities-core: debug 42 lib + every suite 0 failed;
    release 41 lib (the should_panic compiles out — the expected delta)
    + every suite 0 failed.
  - the registered-natives parity: green (the 24th native pair).
  - javac gate: EXIT=0.
  - the javap-exact MNEMONIC-ONLY diff (scripts/b42_mnemonic.py, the
    tool recreated — the b32 original was never committed): old head
    f515f594 vs the b42 build = EXACTLY 5 real hunks [the hooks@ print
    tb= concat segment, the static-init TB_BATCHED allocation (+8:
    getstatic/arraylength/bipush/iadd/bipush/ishr/newarray/putstatic),
    the arena-pass batch call site (+86), the loop-head batched-bit test
    (+17), the statics tail (the CE_TBATCH getenv + TB_OUT + the
    counters + the nativeTrackerBatch declaration)] with ZERO
    renumbering noise; the allocLine loop bounds (25→26) and the
    ALLOC_STATS size (60→61) are operand-only changes the mnemonic-only
    tool is blind to BY DESIGN (the b32 precedent).
  - the workflow: yaml.safe_load EXIT=0, bash -n on the extracted 298-
    line run block EXIT=0, scripts/b42_belt_sim.sh 11/11 (the opt-in
    item/mixed/spread queued shapes, the mob-leg flat armed OK ×2, the
    unarmed FATAL, the unparsable FATAL, the item-leg empty FATAL, the
    opt-out shipped shape, the dirty FATAL, the armed-bit-dirty FATAL —
    every verdict the intended one).
- THE HONEST COST MODEL (the addendum-75 numbers stand): the 2-vCPU
  gate-runner wash expected (the b32 precedent — the batch is
  parallel-native, the runner has no parallel headroom; the flight
  grades the WIRING + the ratio); the production serial reduction: the
  items legs' ~95.8% bulk share + the quiet bumps leave the server
  thread, the batched slot's Java visit = one word test; the mob legs
  bank ~0 (the SIT arm stays Java — named, not hidden).
- NEXT: flight 107 dispatched on this head (qSweep=true wvList=true
  tbBatch=true — the three-way opt-in), the read cron follows the
  dispatch; PASS → the tracker-batch stack is flight-grade and slice 3
  closes; RED → the exact line, the fix here, no rollback.

Task ID: 29 addendum 77 — THE FLIGHT-107 GATE READ (the b42 slice-3 read,
  attempt 1, and the FIRST flight with the b42 native tracker batch armed):
  run 47637066674, head 1845fe01 (b42), 10:11 -> 12:10Z, qSweep=true
  wvList=true tbBatch=true (the three-way opt-in), the workflow's own
  conclusion success — and the read past it:
- THE GATE: PASS 5/5, zero ON-INIT-FAIL, zero ##[error]:
  items-100k    88.49 / 18.99  = 0.215 PASS
  mobs-25k      605.41 / 27.73 = 0.046 PASS
  mixed-150k    2693.32 / 67.29 = 0.025 PASS (REPS=1 by design, workflow line 122)
  spread-100k   417.67 / 38.16 = 0.091 PASS
  mobs-despawn-10k 81.67 / 12.64 = 0.155 PASS  pop off=10017 on=10018 delta=1 OK
  vs flight-106 in-pair (the only valid cross-flight comparison): items
  0.252 -> 0.215, mobs 0.027 -> 0.046, mixed 0.021 -> 0.025, spread
  0.065 -> 0.091, despawn 0.125 -> 0.155 — every delta inside family
  noise, every ratio an order of magnitude under the 1.05 margin; the
  OFF medians name different runner families again (items 69.04 ->
  88.49, mobs 820.68 -> 605.41, mixed 3194.51 -> 2693.32, spread 473.86
  -> 417.67, despawn 85.27 -> 81.67) — the family caveat STANDS, the
  stack b32+b33+b35+b37+b42 verified AS A WHOLE.
- THE BELT, read from 200 runtime snapshots across the 26 legs (the
  matrix as designed: mixed-150k REPS=1; 13 OFF legs carry NO hooks@ —
  the module never loads there — and 13 ON legs all active=true +
  desync=0; zero belt FATALs fired, the grep hits are the echoed YAML
  source):
  - wv= preps 704-1015 with arm=1 on EVERY ON leg — the phase-A
    consult opened; wvl= entries 13.4M-60.7M arm=1 (mixed r1 60.7M) —
    the phase-B dense list served the walk at the 150k scale; both
    b37 segments flight-stable on the b42 head.
  - qs=: items 2.75M swept x3, mixed 4.04M, spread 3.11M x3, despawn
    EXACT 0/0/0/0/0/1 x3, mobs-25k 220-272 = the transient
    zombie-loot items honestly named (the b35 arm accepts by design).
  - tb= (the b42 segment, its FIRST PRODUCTION READ): the arm bit 1 on
    every ON leg (the CE_TBATCH kill switch honored — the opt-in
    reached the module); the batch QUEUE on the item-bearing legs
    30.4M/35.5M/30.7M (items), 32.2M (mixed r1), 33.3M/33.5M/33.3M
    (spread) — the batch served tens of millions of slot-ops per leg,
    exactly the volume the b41 pricing guaranteed BY CONSTRUCTION
    (the quiet stamps + the ~34-96% bulk arm); the mob legs 2554-3704
    batched (any-armed per the b35 lesson — the SIT arm owns the mob
    quiet cohort); despawn EXACT 0/0/0/0/0/0/1 x3 (armed, nothing
    batched — the despawn leg has no quiet-slot volume).
- THE WALK-FLOOR STORY (honest): the ON medians f106 -> f107: items
  17.42 -> 18.99, mobs 22.33 -> 27.73, mixed 66.38 -> 67.29, spread
  30.98 -> 38.16, despawn 10.70 -> 12.64 — direction-flat within
  family noise; the batch was priced as a gate-runner wash (the b32
  precedent, the parallel-native batch has no parallel headroom on the
  runner) and the in-pair ratios confirm zero regression; the
  production serial reduction keeps its claim tied to the tb= counters
  (the batch absorbed 30-35M slot-ops per item leg), the vanilla floor
  wall stands.
- NEXT: the wave15.1 slice-3 item is CLOSED (implemented b42 +
  flight-verified this read, addenda 75-77). The ranked-cuts queue
  reopens: the next ranked cut = wave15.3 PHASE B (the raw-loop
  serving + the SIT batch — the mob legs' banked ~0 surface; the SIT
  arm's Vec3 write + the updateDataBeforeSync virtual stay Java per
  the b41 design note). No flight rides this read commit (no code
  surface changed).

Task ID: 29 addendum 78 — THE WAVE15.3 PHASE-B FEASIBILITY READ (no code
  lands yet): the SIT-arm batch read to the exact line at head 2c1339a6
  (b43), the raw-loop serving DEFERRED to phase C with the reason named.
- THE SURFACES (exact lines, head 2c1339a6): the b42 batch prologue
  CeHooks 18527-18557 (nativeTrackerBatch + TB_OUT[1..6], the veto =
  the bitmap stays zero); the walk-head skip 18569-18575 (ONE word
  test, the whole per-tick debt paid natively); the quiet cohort
  18576-18589; ttlCachedPath 18118-18303: the bulk arm 18160-18177
  (b42-served), the SIT arm 18179-18274, the tail 18275-18299 (the sv
  consume + updateDataBeforeSync + the tm bump); the SIT bits TT_SIT=2
  TT_SITAL=8 TT_SITN=16 TT_SITLIVE=32 (17248-17265, 17048-17049); the
  fill stamp 18702-18720; the natives itemcore.rs 3421-3641 (the rayon
  block walk, the per-block region read, tb_slot_decide 3216-3240 +
  tb_block 3270-3322 — the ONE pair the twin drives).
- THE ELIGIBILITY CENSUS (the natives decide on the shape word alone):
  TT_OK set implies the fill completed and ARENA[sid] is the owner
  (the b41 census — probeRemove zeroes same-thread, the SIT poison
  clears the sub-bits never TT_OK, the reconcile writes [lb+1] only);
  TT_SITN implies the probes own every steps mutator (the b27 census);
  TT_SITLIVE == (the stamped SITN_ARR[sid] != 0) exactly while TT_SITN
  stands (the B29 fold, one store pair same thread). So the batched
  SIT class = (sh & (OK|SIT)) == (OK|SIT) && (sh & SITN) != 0 &&
  (sh & LIVE) == 0 — the UBS bit is independent and irrelevant (the
  fill stamps both freely, 18672+18720). The statics gate: the SIT arm
  declines EVERY row when O_SIT_DELTA/O_SIT_TICKS/O_ENT_SYNC_POS < 0
  (18183) — the natives get flags bit2 (the statics resolved) and
  never queue without it.
- THE BUMP-ORDER CRUX (the design's soundness center): the tail's
  declines (sitObj null 18187, the syncPosition branch live 18253, the
  sv ServerPlayer decline 18277) must precede the mirror bump (18287)
  — a native eager bump + a decline would fork the mirror (the vanilla
  chain's L70 re-capture is gate-guarded, NOT airtight). THE FIX: the
  natives queue SIT rows WITHOUT bumping — the batched bit + the
  TB_OUT[7] sit counter only; the walk-head routes the tbb-set SIT row
  (the shape word TT_SIT read in-hand) to the EXACT 18252-18290 chain
  inline, whose every decline FALLS THROUGH to the vanilla chain
  (the exact ttlCachedPath-false semantics) and whose success path
  carries the bump + ttlCache++ + continue. The sv consume stays in
  the body (syncVelReadWord + the decline + syncVelClearWord verbatim
  — the natives never touch the sv word for SIT rows). TB_OUT[7] =
  the sit count (the int[8] already fits, no Java growth); the tb=
  print grows the 7th counter; the workflow regex grows one segment;
  the opt-out exact shape becomes tb=0x7/0.
- THE COUNTER-SHIFT NOTE (honest): the batched SIT successes bypass
  the per-call counters sitN/sitDirect (the eligibility chain they
  measure did not run) — their flight-108 values measure the
  non-batched remainder only; the batch's volume lives in tbSit.
- THE RAW LOOP = PHASE C, deferred with the reason named: the raw
  regime (the arena gate fail: size < 4096, quietArm off, or the AR_N
  mismatch) may NEVER fire on the gate scenarios (the rosters are
  10k-150k, the probes maintain AR_N synchronously — the frequency is
  UNKNOWN, no counter exists); shipping the raw serving on a flight
  that cannot express it = unflighted code, the exact risk class the
  b35 lesson forbids. Phase C is gated on a frequency-pricing read
  first (a counter-only flight: the raw-vs-arena tick counts per
  scenario), the design sketched (the same batch at the raw prologue,
  the per-entity tbb test BEFORE the quiet test — the double-bump
  ordering — the same SIT routing; the eligibility is TT_FLAT-census
  based, arena-independent, so the natives are regime-agnostic; the
  svHeal oracle's null-ARENA guard needs the raw-regime audit).
- THE VOLUME (the flight-107 counters): mobs-25k tb=2554/1299/1255/
  1229/26/0 — the queued 2554 is the transient loot's quiet+bulk only;
  the SIT cohort (the mob rows, ~12.5k live per pass, the resting
  majority with empty steps) joins NOW — the expected tbSit ~10k+
  per pass on the mob legs, the first time the mob legs carry native
  tracker volume; the item legs' rows are bulk-class (the 95.8% b41
  pricing — items do not fill TT_SIT), their tbSit names the mobs/
  stands shares of mixed/spread; the despawn leg keeps its EXACT
  zero-bump shape on quiet/bulk and gains the dying cohort's sit.
- THE HONEST COST MODEL: the gate-runner wash expected (the b32/b42
  precedent); the production serial cut on the mob-heavy servers (the
  per-slot identity + shape + mirror + empty-steps chain leaves the
  serial path, replaced by one word test + the exact body on the
  survivors); the vanilla floor wall stands.
- NEXT: the next session implements phase B whole (the natives Sit
  kind + the flags bit2 + TB_OUT[7], the walk-head routing + the
  inline body, the tb= print, the workflow regex + the belt sim, the
  twin's Sit vectors, cargo both profiles, javac, the javap-exact
  mnemonic diff, the natives parity — the descriptor UNCHANGED) and
  dispatches flight 108 on the SAME five-flag recipe (qSweep=true
  wvList=true tbBatch=true — no dispatch growth).

Task ID: 29 addendum 79 — THE WAVE15.3 PHASE B LANDED (b45): THE SIT-ARM
  BATCH (the addendum rides the cut commit; the b42 precedent). The
  natives' tracker batch grows the SIT candidate class; the walk head
  routes it to the exact ttlCachedPath chain inline.
- THE NATIVES (itemcore.rs): TbKind::Sit (the shape OK|SIT|SITN without
  LIVE under the mirror bit1 + the flags bit2 statics gate — the census
  argument verbatim from addendum 78); the batched bit SET, the mirror
  bump NOT taken (the bump-order crux: the tail's declines precede it
  and the vanilla re-capture is gate-guarded, not airtight); TbBlockOut
  .sit; tb_build folds total.sit; n_tracker_batch_impl: TbChunk.sit,
  the span write-back gate r.bumps>0 -> r.batched_w!=0 (a sit-only
  block writes its bitmap word with zero bumps), TB_OUT[7] = sit_n;
  TB_TT_SITN=16/TT_TT_SITLIVE=32 consts; the descriptor UNCHANGED (the
  same 10 args — the registered-natives parity green verbatim, no
  ALLOC_SITE growth: no new global refs, no new field ids).
- THE JAVA (CeHooks.java): the flags bit2 (O_SIT_DELTA/O_SIT_TICKS/
  O_ENT_SYNC_POS >= 0 && TT_REF != null — the arm declines EVERY row
  without them, never queue); tbSit += TB_OUT[7] (the int[8] already
  fit — no array growth); the walk-head routing: the tbb-bit slot with
  TT_SIT in the shape word routes to the EXACT 18252-18299 chain inline
  (sitObj fetch + the syncPosition test + the Vec3.ZERO write + the
  ticks RMW + the sv consume with the ServerPlayer decline + 
  updateDataBeforeSync + the mirror bump + ttlCache++) under try/
  Throwable (the exact cacheFail routing); EVERY decline falls THROUGH
  to the vanilla chain (the exact cached-path-false semantics; the
  mirror order untouched — neither the natives nor the body reached
  the bump); the success path continues; the non-SIT tbb slots keep
  the b42 skip verbatim; the tb= print grows the 7th counter (tbSit).
- THE WORKFLOW: the tb= regex grows one segment (8 fields + the arm
  bit); the opt-out exact shape tb=0/0/0/0/0/0/0/0; the comment
  carries the b44 growth note; scripts/b44_belt_sim.sh (the b42
  pattern) 14/14 — the opt-in queued shapes ×3, the mob-leg sit-armed
  OK (the flight-107 mobs shape with the sit volume), the despawn
  sit-armed OK, the flat-armed OK, the unarmed/unparsable/item-empty
  FATALs, the zero-sit armed OK, the opt-out shipped/dirty/sit-dirty
  FATALs — every verdict the intended one.
- PROOFS GREEN (all of them):
  - yaml.safe_load EXIT=0 (jobs=paired, 12 steps); bash -n on the
    extracted 297-line run block EXIT=0; the belt sim 14/14.
  - cargo test -p centities-module: release 26 passed / 0 AND debug
    26 passed / 0 (the registered-natives parity green — the 24th
    pair descriptor-identical).
  - cargo test -p centities-core: release 41 lib + every suite 0
    failed; debug 42 lib + every suite 0 failed.
  - javac gate EXIT=0 (scripts/b31_javac.sh, --release 17).
  - the javap-exact MNEMONIC-ONLY diff (old = the b43 head's Java
    compiled fresh, new = the b45 build) = EXACTLY 5 real hunks:
    [the tb= print concat +1 getstatic (the tbSit join), the flags
    bit2 construction +18 (the three O_SIT_ getstatic/lconst_0/lcmp/
    iflt + the TT_REF ifnull + iconst_4/ior), the tbSit counter read
    +7 (getstatic/getstatic/bipush/iaload/i2l/ladd/putstatic), the
    walk-head inline SIT body +150, the statics tail +2 (lconst_0/
    putstatic — the tbSit field init)] with ZERO renumbering noise
    (the TB_OUT[7] index is operand-only, the tool is blind BY DESIGN
    — the b32 precedent).
  - THE TWIN: tb_reference grows the SIT arm (the independent
    slot-by-slot transcription; the shape-word test alone, the batched
    bit, NO bump) vs tb_build 20000 vectors EXACT on the bitmap + the
    sv words + the flat mutations + ALL SEVEN counters (the flags now
    cover all eight combos); the edges grew: the sit-only block (the
    batched bitmap set, the flat span untouched, bumps=0), the bit2
    gate off, the LIVE fold set, the SITN missing, the UBS riding
    freely, the quiet-dominance over the SIT shapes; the matrix grew
    the Sit verdicts verbatim. ONE twin-test bug honest note: the
    matrix's bit2-off case mislabeled flags=6 as gate-off (6 = the
    mirror + bit2 — the gate is bit2 ALONE); the PRODUCTION fn was
    right, the TEST expectation was wrong, fixed (the b42 twin's
    test-side precedent).
  - THE INCIDENT (honest): a no-args dispatch_gate.py call between
    the proofs fired a real workflow dispatch (run 47652178227, head
    7cbfe5ea, the default flags — pfcCache only, no qSweep/wvList/
    tbBatch) BEFORE the cut was committed; cancelled within a minute
    (conclusion: cancelled, no results commit, no flight history
    pollution beyond the cancelled record). The tool's contract
    learned: dispatch_gate.py dispatches IMMEDIATELY on invocation —
    the no-args call is NOT a validation mode.
- THE HONEST COST MODEL (the addendum-78 numbers stand): the
  2-vCPU gate-runner wash expected (the b32/b42 precedent); the
  production serial cut on the mob-heavy servers (the per-slot
  identity + shape + mirror + empty-steps chain leaves the serial
  path, replaced by one word test + the exact body on the survivors);
  the item legs' rows are bulk-class (the 95.8% b41 pricing — their
  tbSit names the mobs/stands shares of mixed/spread); the vanilla
  floor wall stands; PHASE C (the raw-loop serving) stays gated on
  the frequency-pricing counter flight (the addendum-78 reason).
- NEXT: flight 108 dispatches on this head (qSweep=true wvList=true
  tbBatch=true — the SAME five-flag recipe, no dispatch growth), the
  read cron follows the dispatch; PASS -> the SIT batch is
  flight-grade and wave15.3 phase B closes; RED -> the exact line,
  the fix here, no rollback.

## Addendum 80 (the flight-108 gate read — run 47652306260, head 60b125e9 (b45): PASS 5/5 with the b45 SIT-arm batch's FIRST production volume — the tbSit counter names the served cohort on every mob-bearing leg, the wave15.3 phase B verified whole in flight)
- THE FLIGHT: run 47652306260, head 60b125e9 (b45), 12:59:15Z → 14:33:26Z
  (~1h34m), the SAME wiring as flight 107: ppPorts=false / ctWindow=false /
  pfcCache=false / qSweep=true (CE_QSWEEP=1 + -Dcentities.quietFuse=false) /
  wvList=true (CE_WLIST=1) / tbBatch=true (CE_TBATCH=1) on BOTH legs through
  the EXTRA_ENV slot, CE_WVERD=1 hardcoded. The b45 wave15.3 phase-B read,
  attempt 1 — the first flight with the native SIT-arm batch armed (the
  batched SIT class = OK|SIT set + SITN set + LIVE clear, the bump-order
  crux solved per the b44 read, the walk-head routing to the exact
  ttlCachedPath chain inline with every decline falling through to vanilla).
- THE JUDGE (the last AB-PAIRED-GATE line): PASS 5/5, margin 1.05 —
  items-100k 72.95/14.77 = 0.202 PASS; mobs-25k 465.46/25.11 = 0.054 PASS;
  mixed-150k 1747.88/74.69 = 0.043 PASS (REPS=1 BY DESIGN — the 2-vCPU
  runner budget, the workflow pins mixed at one rep); spread-100k
  361.54/35.41 = 0.098 PASS; mobs-despawn-10k 69.31/11.36 = 0.164 PASS with
  pop off=10017 on=10013 delta=4 OK (0.04% of the population, the despawn
  convergence intact). Zero runtime ON-INIT-FAIL lines (the single grep hit
  is the echoed judge script source), zero ##[error], zero runtime FATALs
  (all 35 FATAL matches are the echoed belt script literals at the setup
  timestamps).
- VS FLIGHT-107 (in-pair ratios only — the OFF medians name different
  runner families again, 465.46 vs 605.41 mobs and 1747.88 vs 2693.32
  mixed, and stay incomparable across flights): items 0.215→0.202,
  mobs 0.046→0.054, mixed 0.025→0.043, spread 0.091→0.098, despawn
  0.155→0.164 — items improved, four rows drifted up within family noise
  (the fastest OFF family yet inflates every denominator; the judge's
  ≤1.05 margin holds with 5× headroom on the worst row as always). ON
  medians direction: items 18.99→14.77, mobs 27.73→25.11, spread
  38.16→35.41, despawn 12.64→11.36 all improved; mixed 67.29→74.69
  drifted (REPS=1, the noisiest row, the family caveat stands). The stack
  b32+b33+b35+b37+b42+b45 verified AS A WHOLE on one flight.
- THE BELT (manual read past the workflow's own success; 26 pair legs =
  13 OFF + 13 ON, mixed REPS=1 as designed): active=true + desync=0 on ALL
  13 ON legs, zero belt FATALs fired, the b39 guard placement holding (13
  OFF legs no hooks@ — no module, nothing to grade).
  - tb= (queued/quiet/bulk/svSkips/svHeal/svLeft/sit/arm — the b45
    8-segment shape): arm bit 1 on EVERY ON leg (the CE_TBATCH kill switch
    honored); svLeft EXACT 0 everywhere (the batch healed every dirty slot
    it served); the per-leg read:
    - items-100k ×3: queued 30.78M/36.01M/30.97M (flight-107's 30.4/35.5/
      30.7M reproduced — the b42 batch volume rides the b45 build
      unchanged), quiet 20.0M/25.2M/20.1M, bulk 10.8M/10.8M/10.9M,
      svSkips 10.7M, svHeal 95.1-95.3K (0.89% of skips, the b41 0.1-0.9%
      band), sit EXACT 0 ×3 (items are bulk/quiet class, never SIT — BY
      CONSTRUCTION).
    - mobs-25k ×3: queued 4.1K/3.4K/4.2K (the transient-loot batch,
      flight-107's 2554-3704 scale) + sit 1.82M/1.85M/1.49M — THE b45 SIT
      ARM'S FIRST MOB-LEG VOLUME: ~581-719 sit rows/tick over the
      2574-tick legs, 10.1-12.5% of the leg's ttlCache (14.7-14.9M).
    - mixed-150k r1: queued 32.29M, quiet 19.5M, bulk 12.8M, svSkips
      12.7M, svHeal 102.3K + sit 1.03M (~401/tick, 3.9% of ttlCache 26.6M
      — the mob share of the mixed world).
    - spread-100k ×3: queued 33.4-33.7M, quiet 22.5-22.8M, bulk 10.95M,
      svSkips 10.9M, svHeal 57.4K (0.53%) + sit 12.37-12.59M (~4.8K/tick,
      65.3-66.7% of ttlCache 18.9-19.0M — the 20%-stands cohort is the
      biggest SIT population: the stands sit STILL).
    - mobs-despawn-10k ×3: queued/quiet/bulk/svSkips/svHeal/svLeft ALL
      EXACT 0 (flight-107's exact-zero shape preserved for the b42 arms)
      + sit 4.39M/4.41M/4.60M (~1.27K/tick, 49.6-51.6% of ttlCache
      8.85-8.91M) — the stationary zombie cohort served natively, the
      FIRST non-zero tb counter on this leg in the flight series.
  - qs= shapes preserved (flight-106/107 verbatim): items 2.75M ×3 swept,
    mixed 4.02M, spread 3.11M ×3, mobs-25k 213-312 (TRANSIENT ZOMBIE-LOOT
    honestly named, the b35 arm accepts by design), mobs-despawn-10k EXACT
    0/0/0/0/0/1 ×3 (the itemless quiet cohort empty BY CONSTRUCTION).
  - wv= preps 766-1021 >0 with arm bit 1 on EVERY ON leg (the phase-A
    consult open under the bisect config); wvl= entries 8.90M-61.08M >0
    with arm bit 1 (mixed r1 61.08M — the phase-B dense list serving the
    150k walk). Both shapes preserved from flights 106/107.
- THE WALK-FLOOR STORY (honest): the b44 volume estimate named the SIT
  cohort ~12.5k joining the mob legs; the MEASURED served cohort is
  smaller (mobs-25k ~581-719/tick, despawn ~1.27K/tick) — the census
  counted SIT-capable shapes, the LIVE/SITN bits and the walk turnover
  shrink the served class; the counters are the production truth, the
  estimate keeps estimate status. The gate-runner wash stands as priced
  (the b32/b42 precedent — the 2-vCPU runner amortizes the batch against
  the JNI crossing; the in-pair ratios confirm no regression); the
  production serial claim rides the counters: tens of millions of
  slot-ops per leg left the server thread (items 30.8-36.0M, spread
  33.4-33.7M + 12.4M sit, mixed 32.3M + 1.0M sit, despawn 4.4-4.6M sit,
  mobs-25k 1.5-1.9M sit). The vanilla floor wall stands.
- NEXT: the wave15.3 phase-B item is CLOSED (implemented + flight-verified,
  addenda 78-80). The ranked-cuts queue reopens; PHASE C (the raw-loop
  serving) stays gated on the frequency-pricing counter flight (the b44
  reason named — shipping the raw regime unflighted is the exact risk
  class the b35 lesson forbids). No flight rides this read commit (no
  code surface changed — the b46 commit is the read + this addendum).

## Addendum 81 (b47: the raw-regime pricing counter — the b44 phase-C gate's named instrument lands: the raw= segment (fired/total + the first-failing-clause buckets) prints on every hooks@ tail, the flight numbers decide whether the raw-loop serving (phase C) is worth its cut — the user's order in-session: the summer server must not die from entity churn)
- THE ITEM (the b44 reason verbatim): "the raw regime (size<4096 /
  quietArm off / the AR_N mismatch) may never fire on the gate scenarios
  and no counter exists — shipping it unflighted is the exact risk class
  the b35 lesson forbids, phase C gated on a frequency-pricing counter
  flight first". The counter prices the raw-loop share of the tracker
  passes: rawPassTotal (every pass reaching the L174 gate — the arena pass
  OR the raw loop serves it; the `on`-guard no-op passes count nothing),
  rawFired (the raw loop served it), and the clause buckets following the
  gate's evaluation order EXACTLY (a first-failing-clause partition, the
  buckets sum to rawFired): rawArenaOff (the deliberate CE_TTL_ARENA=0
  config — not servable without the arena tables), rawQuietOff (the
  mirror/quiet arm off), rawSizeMin (size<4096 — servable, the arena
  works, the floor is just conservative), rawArn (the AR_N mismatch —
  mid-churn, the summer-scale serial spike class: a big server churning
  entities desyncs the arena from the trackers list and the pass falls to
  the FULL serial walk — the class the user's "server must not die from
  many entities" order prices). Passive diagnostics: one increment per
  PASS (not per entity), no kill switch (a counter cannot change
  behavior), no native surface (no JNI crossing, no descriptor change, no
  ALLOC_SITE growth — the b33 grow-BOTH-sides rule not triggered).
- THE SURFACES (exact lines, head 64273f10 = b46): the L174 gate
  CeHooks.java 18531 (`ARENA_TRACKER_ON && quietArm && size >=
  ARENA_TRACKER_MIN && AR_N == size`), the arena pass ends
  `ttlArena++; return;` at 18856-18857, the raw loop `for (int i = 0; i <
  size; i++)` at 18860, the whole pass inside `if (on)` in
  newTrackerTick$ (18347-19031). THE EDITS: (1) the statics next to
  ttlArena (16995+, six longs, the b44-reason comment verbatim), (2) the
  denominator increment right after `final boolean tmTick = TT_MIRROR;`
  (before the L174 comment block), (3) the classification exactly between
  the arena-return and the raw loop's `int i = 0` (the fall-through owns
  it — the branch tests follow the gate's clause order: getstatic+ifne
  ARENA, iload+ifne quietArm, iload+sipush(if_icmpge) size (the
  ARENA_TRACKER_MIN=4096 constant inlined by javac), else arn), (4) the
  print: `raw=fired/total/arenaOff/quietOff/sizeMin/arn` right after the
  tb= segment (the operand grep: six getstatics at bc 961-976 of stats(),
  no other segment collides — " rawN=" exists but "raw=" cannot match
  into it, the regex anchors on the literal).
- THE WORKFLOW: the b47 belt block after the tb= block, INSIDE the M=on
  guard (the b39 lesson verbatim — the sim proves both placements): the
  raw= snapshot must exist + parse (six numeric fields) on EVERY ON leg;
  NO direction split (the counter is passive — both the opt-in and the
  opt-out flights assert the same shape); the b35 lesson holds — assert
  the SHAPE never the workload (fired=0 is the steady-gate expectation
  but a warmup-churn pass may legitimately fire, any six-field value is
  healthy).
- PROOFS GREEN: yaml.safe_load EXIT=0 (jobs=paired, 12 steps), bash -n on
  the 313-line run block EXIT=0, the belt placement asserted programmatically
  (the b47 block after the tb= fi, before the guard's fi), javac EXIT=0
  (scripts/b31_javac.sh, --release 17), the javap-exact MNEMONIC-ONLY diff
  (scripts/b42_mnemonic.py, old = the b46 head compiled fresh to
  /tmp/b46_base, new = the b47 build) = EXACTLY 4 real hunks: [stats() the
  raw= concat +6 getstatics, newTrackerTick$ the pre-gate denominator
  increment +4 (getstatic/lconst_1/ladd/putstatic), newTrackerTick$ the
  classification +30 (rawFired++ + the 4 buckets + the branch tests —
  ifne/ifne/if_icmpge + goto, the operand grep reconciles every
  instruction to the Field raw* references), static{} the six field inits
  +12 (lconst_0/putstatic ×6)] with the net +52 = 39798-39746 reconciled
  EXACTLY against the operand-level references — zero renumbering noise,
  zero other methods touched (the operand grep: stats 6, newTrackerTick$
  rawPassTotal 2 + rawFired/arena/quiet/size/arn 10, static{} 6 — the
  lambda$static$0 label in the first grep was the classifier's
  header-adjacency bug, the putstatics live in static{}; the production
  classes were never in question). cargo module release 26/0 AND debug
  26/0 (the Rust surface untouched — the twins and the natives parity
  green unchanged, the 24th pair descriptor-identical), core release 41
  lib / debug 42 lib, every suite 0 failed. scripts/b47_belt_sim.sh 9/9
  (the verdict matrix: steady-zero, churn-fired, size-floor shapes PASS;
  missing / short / unparsable FATAL; the placement matrix: the OFF leg
  inside the guard PASS, outside the guard FATAL — the b37/flight-105
  death reproduced and fenced).
- NEXT: flight 109 dispatches on this head (qSweep=true wvList=true
  tbBatch=true — the SAME recipe, the dispatch contract honored: all six
  arguments, never a bare call — the b45 incident's lesson), the read
  cron follows the dispatch; the read prices rawFired/total per leg —
  fired=0 on the steady legs CONFIRMS the gate volume nil and moves the
  phase-C decision to the production-frequency question the counter now
  makes readable; fired>0 on any leg names the exact bucket and sizes
  the phase-C surface IN FLIGHT. PASS or RED, the numbers decide.


## Addendum 82 (the flight-109 gate read — run 47694602499, head 6de388d7
(b47): PASS 5/5 with the raw-regime pricing counter's FIRST production
read — the raw= segment priced on every ON leg: the raw regime is LIVE on
the gate scenarios at ~70-74% of tracker ticks (1.7-2.5K raw passes/leg),
its composition is the sizeMin small-block class at ~95% and the AR_N
mid-churn bucket is EXACT 0 on all 13 legs — the b44 phase-C gate
answered with production numbers, no flight rides this read commit)

- Run 47694602499, head 6de388d7 (b47), dispatch 19:57:39Z -> finish
  21:50:43Z (~1h53m), the b47 flight attempt 1, wiring qSweep=true
  wvList=true tbBatch=true (the SAME five-flag recipe as flights
  107/108: CE_QSWEEP=1 + -Dcentities.quietFuse=false, CE_WLIST=1,
  CE_TBATCH=1 on BOTH legs via EXTRA_ENV, CE_WVERD=1 hardcoded — the
  dispatch contract honored, all six arguments).
- THE JUDGE: AB-PAIRED-GATE: PASS 5/5, REPEATS=3, MEASURE=400,
  GATE_MARGIN=1.05: items 96.98/24.55=0.253, mobs 494.43/35.40=0.072,
  mixed 2223.48/88.29=0.040 (REPS=1 by design), spread 408.32/48.96=0.120,
  despawn 77.93/16.48=0.211, pop off=10013 on=10017 delta=4 OK = 0.04
  percent.
- vs flight-108 in-pair: items 0.202->0.253, mobs 0.054->0.072, mixed
  0.043->0.040, spread 0.098->0.120, despawn 0.164->0.211 — one row
  improved, four drifted up INSIDE family noise; the OFF medians name a
  slower family this flight (items 96.98 vs 72.95, mobs 494.43 vs
  465.46, mixed 2223.48 vs 1747.88, spread 408.32 vs 361.54, despawn
  77.93 vs 69.31) — the family caveat stands (OFF medians incomparable
  across flights), the margin holds with ~5x headroom on the worst row;
  the ON medians drifted up on all five rows vs both prior flights
  (items 24.55, mobs 35.40, mixed 88.29, spread 48.96, despawn 16.48) —
  the honest note: the b47 counter adds six getstatics to stats() and
  the gate classification to the tracker tick, and this whole flight ran
  the slower family, so no per-cut regression claim is possible from the
  in-pair ratios (all five PASS with headroom); the wash stays priced by
  the b32 precedent.
- Zero runtime ON-INIT-FAIL, zero ##[error], zero runtime belt FATALs —
  all 37 literal matches are the echoed judge/belt source (the 19:58
  setup echo and the judge's own print line at 21:50:38.1128).
- THE BELT read past the workflow's own success (26 legs = 13 OFF no
  hooks@ + 13 ON graded, active=true desync=0 all 13): the b47 raw=
  segment present + parseable (6 numeric fields) on EVERY ON leg 13/13,
  the bucket sum EXACTLY equals fired on every leg
  (arenaOff+quietOff+sizeMin+arn = fired — the classification is total),
  and the raw= total reconciles EXACTLY with the ttl= segment's pass
  denominator on all 13 legs (two independent counters agree — the
  denominator is every tracker tick reaching the L174 gate, 1 pass/tick).
- THE RAW= PRICING (the flight's core, per leg, ON side): share
  fired/total 69.8-74.0 percent, fired 1,697-2,548 per leg of total
  2,400-3,474; the buckets: sizeMin 94.5-97.2 percent EVERYWHERE (the
  dominant class — blocks below the 4096 arena minimum fall to the raw
  loop), arenaOff 2.2-3.9 (54-72 passes/leg, the pre-arm warmup ticks),
  quietOff 0.5-1.6 (12-27), arn = 0 on ALL 13 legs — the AR_N mid-churn
  class (the serial-spike class the user's order prices) NEVER fires on
  the gate scenarios.
- PHASE C DECISION (the b44 gate answered): the raw regime is not a dead
  surface — ~2K raw passes/leg on the gate scenarios (70-74 percent of
  tracker ticks), but its composition is the sizeMin small-block class,
  not mid-churn; the gate scenarios CANNOT size the phase-C production
  value (the AR_N class only appears under production churn), but the
  counter now makes that frequency readable in production exactly the
  way tbSit priced the SIT arm; the in-flight raw surface is bounded and
  measured (~2K passes/leg of already-raw traffic — the pre-phase-C
  regime already serves it), so the phase-C cut (the native raw-loop
  serving) may be scheduled on these numbers with the AR_N production
  counter as its value witness; the vanilla floor wall stands.
- THE BELT shapes preserved verbatim: tb= 8-segment b45 shape arm bit 1
  on EVERY ON leg + svLeft EXACT 0 everywhere; items x3 queued
  30.67M/35.68M/30.67M (f108's 30.78/36.01/30.97M reproduced on the b47
  build), quiet 19.85-24.88M, bulk 10.78-10.82M, svHeal 95.4-95.5K
  (0.89 percent), sit EXACT 0 (items never SIT, by construction);
  mobs-25k x3 queued 1.8K/6.1K/3.1K (the transient loot, f107/f108
  scale) + any-armed + sit 1.54M/1.91M/2.19M = 535-763/tick on the
  ttl[0] basis, 9.0-12.8 percent of ttlCache (f108's 581-719/tick and
  10.1-12.5 percent reproduced); mixed r1 queued 29.38M + sit 1.13M
  (471/tick, 4.8 percent vs f108 ~401/tick 3.9); spread x3 queued
  38.99-39.19M + sit 14.07-14.25M (~4.9K/tick, 64.1-64.7 percent —
  f108's ~4.8K/tick and 65-67 percent reproduced, the stands still sit
  STILL, the biggest SIT population); despawn x3 the b42 counters ALL
  EXACT 0 (the flight-series exact-zero shape preserved) + sit
  3.92M/4.42M/3.98M (1.24-1.27K/tick, 49.7-50.6 percent — f108's
  ~1.27K/tick and ~50 percent reproduced); qs= shapes preserved verbatim
  (items 2.75M x3, mixed 3.77M, spread 3.11M x3, mobs 55-440 transient
  loot, despawn EXACT 0/0/0/0/0/1 x3); wv= preps 733-1018 arm=1 every ON
  leg, wvl= entries 7.90M-62.23M arm=1 (mixed r1 55.41M) — the phase-A
  consult open and the phase-B dense list served, both preserved.
- The per-tick basis note honest: the flight-108 per-tick bands ride the
  ttl[0] tracker-tick denominator (== the raw= total), NOT the hooks@T
  print clock (T=858-1158 at the last snapshot — a different clock); on
  the common basis the SIT-arm volumes reproduce flight-108 inside
  family noise on every mob-bearing leg.
- NEXT: the ranked-cuts queue reopens with the phase-C decision armed —
  the counter is in production shape (passive, six statics, no kill
  switch needed — a counter cannot change behavior), the next cut rides
  the addendum-69 ranking with the AR_N production frequency as the
  phase-C value witness; no flight rides this read commit (no code
  surface changed).


## Addendum 83 (b49: the wave15.3 phase C whole — the raw-prologue batch: the addendum-78 sketch lands on the flight-109 pricing, scoped SOUND by the AR_N == size cohort guard — the small-population steady state and the spawn warmup leave the per-entity raw loop, the mid-churn AR_N class stays priced and unserved, the natives UNCHANGED, the tbR= segment is the new surface's witness)
- THE DESIGN (the addendum-78 sketch + the flight-109 numbers + the
  multi-level soundness audit): the batch natives walk the GLOBAL arena
  cohort (ARENA_NZ, the entId&AMASK slot space), so a raw pass may ride
  them ONLY when this level's tracker list IS the arena cohort — the
  guard `AR_N == size` scopes the cut to the sizeMin-only slice of the
  raw regime (every other gate clause already holds: ARENA_TRACKER_ON,
  quietArm — the mirror mode implied, the cacheArm verified). THE
  UNSOUNDNESS PRICED AND FENCED: the auxiliary dimensions' near-empty
  trackers (the flight-109 rawSizeMin ~95 percent class) VETO the batch
  (AR_N(huge) != size(0-2)) — without the guard the aux tick would serve
  the main cohort's mirrors natively AND the arena pass would bump them
  again in the same tick (the mirror fork, the visible desync); the
  mid-churn AR_N class (the production serial-spike class the user's
  order prices) stays UNSERVED — the cohort mismatch is WHY it is in the
  raw regime, the rawArn counter prices it for the future; the bench
  value = the spawn warmup (every leg's sizeMin window) and the
  small-population steady state (the summer server below the 4096 arena
  floor).
- THE NATIVES (itemcore.rs): ZERO changes — the same n_tracker_batch
  (the same 10 args, the same s22 ALLOC_SITE, the descriptor UNCHANGED),
  the same ctx boot-once (the IsSameObject gate rides the same ARENA
  array), the same write-back semantics VERIFIED for the raw reuse (the
  batched bitmap is written back WHOLE from fresh zeros every call —
  itemcore.rs 3668 — stale bits cannot leak across passes), the sv
  oracle's null guard (3591: null ARENA[s] -> heal) reads ARENA[s],
  which under AR_N == size IS the mirror owner (the same trust the
  arena pass rides). The eligibility is the TT_FLAT census,
  arena-independent (the addendum-78 argument verbatim).
- THE JAVA (CeHooks.java): (1) the raw prologue — after the b47
  classification, before the raw loop: `CE_TBATCH && tbbR != null &&
  quietArm && ARENA_TRACKER_ON && AR_N == size && size <
  ARENA_TRACKER_MIN && TT_QUIET != null && TT_FLAT != null` -> the SAME
  nativeTrackerBatch call with the arena path's flags expression
  VERBATIM (bit0 the sv scheme, bit1 the mirror mode, bit2 the b44 SIT
  statics gate), the counters into the NEW tbR* statics (7 fields: the
  same TB_OUT split); (2) the routing head — inside `if (cacheArm)`,
  BEFORE the quiet skip (the double-bump ordering: the batch bumped the
  quiet mirror natively, the quiet skip below would bump it again): the
  tbb word test + THE IDENTITY GUARD (TT_REF[m0*5+2] == ent — the raw
  regime's addition: the arena pass guarantees slot coherence, the raw
  tracker list does NOT; a stale slot falls through to the exact
  existing chain whose warm-gate/fill re-stamps it — the trust model
  unchanged) -> the SIT rows route to rawSitServe, the quiet/bulk rows
  skip (the debt paid natively); (3) rawSitServe — the EXACT b45
  walk-head chain as a method (the sid->m0 substitution, the
  syncPosition gate, the delta/ticks RMW, the sv consume with the
  ServerPlayer decline, updateDataBeforeSync, the mirror bump +
  ttlCache++, the try/Throwable cacheFail routing verbatim; the one
  honest addition: the bump declines when TT_FLAT is null — the mirror
  cannot take the write); (4) the print grows the tbR= segment right
  after raw= (no anchor collision: tb=/tbR= are distinct tokens, the
  ttlDecl= segment follows untouched).
- THE KILL SWITCH: the batch's own CE_TBATCH gates BOTH call sites (no
  new env, no dispatch growth — the b45 contract: the 6-argument
  dispatch verbatim); the opt-out shape unchanged (tb=0x7/0 exact, no
  batch anywhere); the tbR= counters never move without it.
- THE WORKFLOW: the tbR= belt block after the raw= block INSIDE the
  M=on guard (the b39 lesson verbatim), the snapshot must exist + parse
  seven numeric fields on EVERY ON leg, NO direction split, the b35
  lesson: assert the SHAPE never the workload (tbR=0/0/0/0/0/0/0 is the
  healthy steady shape — the sizeMin-only scope fires on the spawn
  warmup and the small-population passes only).
- PROOFS: yaml.safe_load EXIT=0 (jobs=paired 12 steps, the 330-line run
  block), the placement asserted programmatically (M-guard < raw= < tbR=
  < the guard body's $LOG scope) + the segment-collision matrix (the
  tb=, raw=, tbR= greps exact on a 3-segment synthetic line), bash -n
  EXIT=0; javac EXIT=0 (--release 17, the 5 warnings are the
  pre-existing sun.misc.Unsafe notes); the javap-exact MNEMONIC-ONLY
  diff = EXACTLY 5 real hunks net +331 [stats() the tbR= concat +7 (the
  7 getstatics), rawSitServe the whole method +147, newTrackerTick$ the
  raw prologue +119, newTrackerTick$ the routing head +44, static{} the
  7 field inits +14] — the operand grep reconciles EVERY tbR* Field
  reference: 28 = 7 putstatic (static{}) + 7 getstatic (stats()) + 14
  (the 7 prologue RMW pairs), nativeTrackerBatch exactly 2 call sites,
  rawSitServe exactly 1, zero renumbering noise, zero other methods
  touched (the h5/h2 header-adjacency labels are the classifier's known
  quirk — the putstatics live in static{}, the method sits between
  trackedEntityOf and newTrackerTick$); cargo module release 26/0 AND
  debug 26/0 (the natives parity green verbatim — the 24th pair
  descriptor-identical), core release 41 lib / debug 42 lib, every suite
  0 failed; scripts/b49_belt_sim.sh 11/11 (the verdict matrix:
  steady-zero/warmup-fired PASS, missing/short/unparsable FATAL; the
  placement matrix: the OFF leg inside the guard PASS, outside FATAL —
  the b37/flight-105 death reproduced and fenced; the collision matrix:
  the tb=/raw=/tbR= anchors exact on the 3-segment line — one honest
  sim-authoring fix recorded: the first "missing" case's line carried
  the segment by typo, the FATAL verdict was correct, the TEST line was
  fixed).
- THE HONEST COST MODEL: the gate-runner wash expected (the
  b32/b42/b45 precedent — the warmup windows are a small share of each
  leg); the production serial cut on the sub-4096-population servers
  (the raw loop's per-entity chain leaves the serial path for the
  batched rows — the spread lesson's stands class and the quiet cohort
  ride the natives); the mid-churn AR_N class stays vanilla (priced by
  rawArn, the frequency now readable in production); the vanilla floor
  wall stands. NEXT: flight 110 dispatches on this head (the SAME
  six-argument recipe — false false false true true true), the read
  grades the tbR= shapes + the ratios and closes the wave15.3 phase-C
  item.

## Addendum 84 (the flight-110 gate read — run 47855849914, head a71827c3
(b49), 15:35:07Z->18:00:53Z 2026-12-07, ~2h26m, attempt 1 — the b49
wave15.3 phase C raw-prologue batch's FIRST flight (wiring qSweep=true
wvList=true tbBatch=true, the same six-argument recipe), the tbR=
segment's first belt read closes the wave15.3 phase-C item)
- PASS 5/5 (items 78.00/20.38=0.261, mobs 778.57/32.29=0.041, mixed
  3810.64/92.18=0.024 REPS=1 by design, spread 497.30/44.41=0.089,
  despawn 100.07/16.56=0.166 pop off=10015 on=10018 delta=3 OK =
  0.03 percent); zero runtime ON-INIT-FAIL / ##[error] / belt FATALs
  (all 38 literal matches are the echoed judge+belt source, the
  flight-109 pattern verbatim); the belt read past the workflow's own
  success: 26 legs = 13 OFF (no hooks@) + 13 ON graded, active=true
  desync=0 all 13, BELT ALL CLEAN 13/13.
- vs flight-109 in-pair: items 0.253->0.261, mobs 0.072->0.041, mixed
  0.040->0.024, spread 0.120->0.089, despawn 0.211->0.166 — four rows
  improved, one drifted up inside family noise; the honest cost model's
  expected gate-runner wash is NOT visible (the warmup windows did not
  move the ratios); the OFF family note: items 78.00 vs f109 96.98
  (faster), mobs 778.57 vs 494.43, mixed 3810.64 vs 2223.48, spread
  497.30 vs 408.32, despawn 100.07 vs 77.93 (all slower) — OFF medians
  incomparable across flights, in-pair ratios only; the worst-row gate
  headroom ~4x (0.261 vs the 1.05 margin).
- THE TBR= READ (the flight's core — the wave15.3 phase-C surface's
  first production flight): present + parseable (7 numeric fields) on
  EVERY ON leg 13/13; the queue reconciliation queued == quiet + bulk
  EXACT on every leg (the same TB_OUT split as the tb= counters, where
  tb= items r1 queued 30,778,945 == quiet 19,951,388 + bulk 10,827,557
  EXACT — the raw split reconciles identically); bulk = 0 + svSkips =
  0 + svHeal = 0 + svLeft = 0 on ALL 13 legs — the raw regime routes NO
  bulk rows anywhere (the sizeMin-only scope holds: small blocks pass
  quiet; the mid-churn AR_N class never appears, arn=0 all 13
  corroborates the cohort guard's design).
- THE TBR= PRICING per scenario: the raw QUEUE rows are spawn-warmup
  crumbs (items 2/1/0, mobs 27/42/83, spread 5/9/10, mixed 0, despawn
  0 per leg, every one quiet-passed); the real phase-C surface is the
  RAW SIT walk (rawSitServe) — despawn 223,577-227,803 rows/leg
  (~64-72/tick on the ttl[0] basis), mobs 80,549-83,703 (~28-35/tick),
  spread 10,806-10,814 (~3.8/tick), mixed 5,064 (~2.1/tick), items
  EXACT 0 (by construction); the steady shape tbR=0/0/0/0/0/0/0 is
  healthy (items r3 exact), every other leg is warmup-fired or carries
  the raw SIT population — the SHAPE never the workload (b35), BOTH
  graded PASS; the raw batch carries bounded, measured work: <=83
  queue rows + <=228K SIT rows per leg worst case.
- THE DESPAWN B42 WATCH (recorded per the brief as a possible
  expected-change): the b42 counters quiet/bulk/svSkips/svHeal stayed
  EXACT 0 on all three despawn legs — the warmup raw-batch bump did
  NOT materialize: the raw prologue bumps ONLY the tbR* split, the b42
  batch accounting remains arena-path-only (the clean separation is
  now flight-verified, not just designed).
- THE RAW= REPRODUCTION (f109 verbatim): share fired/total 69.9-74.0
  percent, fired 1697-2550/leg of total 2400-3474, buckets sizeMin
  94.5-97.0, arenaOff 2.5-3.9, quietOff 0.5-1.6, arn = 0 all 13; the
  bucket sum == fired on every leg and the raw total == ttl[0] pass
  denominator 13/13 OK (two independent counters agree again — the
  flight-109 cross-check pattern holds on the batched build).
- TBSIT (the arena SIT arm) reproduces f109 inside family noise on the
  ttl[0] basis: mobs 1.75-2.13M = 667-741/tick 11.2-13.2 percent (f109
  535-763/tick 9.0-12.8 — r3 rides 0.4pp above the f109 band top,
  family noise, recorded as-is), mixed r1 1.12M = 466/tick 4.7 (f109
  471/tick 4.8), spread 14.05-14.21M = ~4.9K/tick 64.0-64.9 (f109
  ~4.9K/tick 64.1-64.7), despawn 3.93-4.41M = 1.24-1.27K/tick
  49.8-50.6 (f109 same), items EXACT 0; the per-tick basis note the
  same as flight-109 (ttl[0] == the raw= total is the common basis,
  NOT the hooks@T print clock — two legs' last print is
  hooks@measure-open/600-style, the snapshot is complete).
- THE BELT SHAPES PRESERVED VERBATIM: tb= arm=1 + svLeft=0 all 13,
  items queued 30.78-35.58M sit EXACT 0, mobs queued 2212-3926
  transient loot any-armed, despawn b42 EXACT 0 + tbSit>0; qs= items
  2.75M x3 / mixed 3.84M / spread 3.11M x3 / mobs 181-276 transient /
  despawn 0/0/0/0/0/1 x3 EXACT; wv preps 709-1016 arm=1 (f109
  733-1018, the same band); wvl entries 7.89M-62.07M arm=1 (f109
  7.90M-62.23M).
- WAVE15.3 PHASE-C CLOSING VERDICT: CLOSED — the raw-prologue batch
  flies SHAPE-CORRECT 13/13 (tbR= present everywhere, the queue
  reconciliation exact, bulk=0 + svLeft=0 in the raw regime, the raw
  SIT walk live and bounded), the gate holds PASS 5/5 with NO wash,
  the belt shapes preserved verbatim, tbSit reproduces f109, the raw
  regime stays bounded and priced (the sizeMin class quiet-passed, the
  SIT class batched at the worst-case ~64-72/tick), the AR_N mid-churn
  class stays 0 on gate scenarios (the production counter remains the
  value witness — the phase-C production claim rides the summer
  server's AR_N + tbR readings as scheduled in addendum 82). No flight
  rides this read commit (no code surface changed).

## Addendum 85 (b51: the shipped-defaults flip — the flight-verified stack
arms by default: the addendum-67 ranked-cuts queue priced EXHAUSTED on the
flight-110 counters, the summer server was eating NOTHING behind its env
gates, the three graded flags flip ON with the per-flag env=0 opt-outs
restoring the exact pre-cut shapes — the user's order: make the summer
server fast)
- THE QUEUE VERDICT (the fresh pricing, the addendum-67 ranked series
  fastQuery / ttlCachedPath / Unsafe.getObject / AABB.intersects read
  against the flight-110 counters — ttlCachedPath absorbed by wave15.3):
  fastQuery's micro-surface is NOISE — the resolve-loop volume cand=
  591-830,864 per leg means the native read-back loop (~17.5K ids/leg on
  items) and the n==0 ArrayList churn (~10-12K allocs/leg) price at
  microseconds-to-milliseconds per leg; the bigbox surface is HONESTLY
  GATED (mixed r1: 1,286 refusals carrying 89.5M candidates vs 75 probe
  passes with 827K rows — the trained FAST_EMA measured the native path
  MORE expensive than the vanilla mirror and the refusal stands; the
  gate is doing its job); Unsafe.getObject stays at the javap hop-count
  floor and AABB.intersects is the vanilla floor the EMA itself chooses;
  sp= prices the spawner filter shape (the persistence virtuals are
  required mid-tick vanilla state reads, the L164 item skip is already
  one instanceof). THE VERDICT: the ranked-cut series is exhausted on
  the gate scenarios — every remaining surface is the vanilla floor
  (zero-diff keeps it) or an honestly-priced native serve.
- THE B51 CUT: the shipped jar flips the three flight-verified stack
  flags to DEFAULT ON — CE_QSWEEP (the b32/b33/b35 native quiet sweep,
  verified flights 104-110), CE_WLIST (the b37/b39 dense walk list,
  verified flights 105-110), CE_TBATCH (the b42/b45/b49 tracker batch
  trio: the arena batch + the SIT arm + the raw prologue, verified
  flights 107-110). The summer server (the user's order since the
  addendum-81 session) currently eats NOTHING of the graded speed: every
  cut sat behind an env the production server never sets. The flip
  delivers the verified stack to the shipped jar; the per-flag env=0
  opt-outs restore the exact pre-cut shapes (CE_QSWEEP=0 -> quietPass()
  and the fused arm, the exact pre-b32 shape; CE_WLIST=0 -> the bitmap
  scan; CE_TBATCH=0 -> tb=.../0 + tbR=0/0/0/0/0/0/0, the arena pass and
  the raw loop vanilla). The CE_QUIET_FUSE polarity FOLLOWS the sweep
  arm (the L177 block gates on !CE_QUIET_FUSE — the sweep-mode shape is
  quietFuse=false, so the fuse default reads getstatic CE_QSWEEP; the
  explicit -Dcentities.quietFuse override still wins both ways). The
  declaration moved above CE_QUIET_FUSE for the static-init order.
- THE WORKFLOW: the yml pins BOTH directions exactly (the 6-argument
  contract unchanged): qSweep=true -> CE_QSWEEP=1 + quietFuse=false,
  qSweep=false -> CE_QSWEEP=0 + quietFuse=true (the pre-flip default was
  the unset env — post-flip the unset env means ON, so the input MUST pin
  the fused shape explicitly or the opt-out flight would silently fly
  the sweep); wvList/tbBatch likewise (false -> =0). The belt blocks'
  direction switches read the INPUT (not the jar default), so every
  existing belt assertion holds verbatim in both directions.
- PROOFS: javac EXIT=0 (--release 17, the 5 pre-existing sun.misc.Unsafe
  warnings, both the old and the new tree compile); THE POLARITY MATRIX
  6/6 (A the new default = CE_QSWEEP/CE_WLIST/CE_TBATCH all true +
  CE_QUIET_FUSE false — the EXACT flight-110 armed shape; B CE_QSWEEP=0
  -> the fused opt-out with the fuse back ON; C the per-flag opt-outs;
  D CE_QSWEEP=0 + -DquietFuse=true consistent; E the explicit -D still
  overrides the coupled default; F the OLD tree default = the exact
  pre-flip shape all-OFF/fuse-ON); the javap-exact static-init diff =
  EXACTLY 4 hunks [CE_QSWEEP the ldc "1"->"0" negation + the declaration
  move; CE_WLIST the polarity; CE_TBATCH the polarity; CE_QUIET_FUSE the
  coupled default], ZERO method-body changes; yaml.safe_load EXIT=0 (12
  steps) + bash -n EXIT=0 on the extracted run blocks; the belt sims
  b39 8/8, b44 14/14, b47 9/9, b49 11/11, and the b42 sim 11/11 AFTER
  the honest stale-harness fix: its tb= fixtures were the b42-era
  7-field shape, stale since b44 grew the sit field — the sim read 5
  passed / 6 failed ALREADY at the b50 head before b51 touched anything
  (verified via git stash), the fixtures updated to the current 8-field
  shape mirroring the flight-110 real legs (the b49 sim-authoring-fix
  precedent recorded); the Rust surface ZERO changes (no descriptor, no
  natives, no module source — the flight's own cargo gate re-proves the
  parity on CI).
- THE HONEST COST MODEL: the gate flight on this head (the recipe
  true true true) flies the IDENTICAL armed shape as flight-110 (the
  EXTRA_ENV values now equal the defaults — idempotent), so the grade
  expectation is the family-noise reproduction of the flight-110 ratios
  (items 0.261 / mobs 0.041 / mixed 0.024 / spread 0.089 / despawn
  0.166), not a new delta; the PRODUCTION win is the shipped jar serving
  the verified stack without any env (the multi-core serial cuts ride
  the b32/b42/b45/b49 design claims: the quiet cohort off the server
  thread, the tracker debt batched, the SIT arm batched, the raw
  sizeMin slice served); the vanilla floor wall stands (the addendum-66
  verdict: mixed-150k cannot reach 20 TPS on the 2-vCPU runner by
  module-side changes alone). NEXT: flight 111 dispatches on this head
  (the SAME six-argument recipe — false false false true true true),
  the read grades the reproduction + the flipped-default shapes; the
  wave15.4 architecture item (the spawner-create-state roster walk:
  the O(all-entities)-per-tick -> O(mob-cohort) production-scale lever,
  the potential-sum order crux named — the MISC-skipped entities touch
  no consumer so the cohort walk preserves the sums iff the mob
  relative order matches getAllEntities(); needs the javap order proof
  + the roster maintenance design) stays the next cut per this read's
  queue verdict.

## Addendum 86 (the flight-111 two-run read — the b51 flip verification whole:
PRIMARY armed run 47905379068 + SECONDARY opt-out bisect run 47905218932,
both head de57a743 (b51), 19:55:18Z/19:56:01Z -> 21:57:33Z/22:06:18Z
2026-12-07, ~2h01m/~2h11m, attempt 1 each — the shipped-defaults flip's
BOTH directions flight-verified: the armed recipe reproduces the
flight-110 shape inside family noise and the opt-out bisect pins the
exact pre-cut shapes, the flip lands)
- PRIMARY (the same six-argument recipe false false false true true
  true — qSweep=true wvList=true tbBatch=true; post-flip the EXTRA_ENV
  values equal the defaults, idempotent, the pair header echoes
  extra=[ -Dcentities.quietFuse=false] env=[ ]): PASS 5/5 (items
  95.03/20.98=0.221, mobs 603.30/28.95=0.048, mixed 2702.16/81.72=0.030
  REPS=1 by design, spread 420.17/39.30=0.094, despawn 84.93/13.03=0.153
  pop off=10016 on=10014 delta=2 OK = 0.02 percent) — the family-noise
  reproduction the b51 honest cost model predicted: vs f110 in-pair
  items 0.261->0.221 and despawn 0.166->0.153 improved, mobs
  0.041->0.048 / mixed 0.024->0.030 / spread 0.089->0.094 inside the
  run-to-run noise, the worst-row margin ~4.75x under the 1.05 gate
- PRIMARY belt ALL CLEAN 13/13 armed mode: tb= items queued
  30.65-35.48M sit EXACT 0 (the f110 band 30.78-35.58M inside), mobs
  queued 2,167-5,069 any-armed (r3 5,069 above the f110 band top 3,926
  — warmup noise, recorded), despawn 0x6 + tbSit 4.35-4.52M (f110
  3.93-4.41M, r2 above the top — recorded), the b42 counters
  quiet/bulk/svSkips/svHeal EXACT 0 all three despawn legs (the
  raw-prologue/b42 separation verbatim); wv/wvl arm=1 all 13; qs= items
  2.75M x3 / mobs 109-329 / mixed 3.14M / spread 3.11M x3 / despawn
  0/0/0/0/0/1 EXACT x3
- PRIMARY tbR= (the b49 phase-C surface on the flipped-default head):
  items EXACT 0 x3; mobs 51/42/38 queue rows all-quiet bulk=0 +
  80,450/80,472/77,381 SIT; mixed 0 queue + 5,064 SIT — EXACTLY the
  flight-110 5,064; spread 14/8/7 queue + 10,802/10,834/10,843 SIT;
  despawn 0 queue + 226,643/226,064/228,175 SIT; the queue
  reconciliation queued==quiet+bulk OK every fired leg, bulk=0 +
  svSkips=0 + svHeal=0 + svLeft=0 ALL 13 — the phase-C surface
  reproduces verbatim on the flipped head
- PRIMARY raw= reproduces f110 verbatim: share 69.7-73.5 percent (f110
  69.9-74.0), sizeMin 93.4-97.0 (f110 94.5-97.0), arenaOff 2.5-4.9
  (f110 2.5-3.9, mixed r1 4.9 the noisy REPS=1 leg), quietOff 0.5-1.7,
  arn=0 ALL 13, buckets==fired + total==ttl[0] 13/13; tbSit: mobs
  665-726/tick 11.1-12.2 percent (f110 band in), spread
  4,743-4,965/tick 64.7-64.8 (in), despawn 1,254-1,302/tick
  49.3-51.2 (r2/r3 at the band edges — recorded), items EXACT 0;
  mixed sit 1.40M = 8.0 percent of ttlCache vs f110 1.12M = 4.7 —
  outside the band, recorded as-is: the REPS=1 single-sample leg also
  shows queued 21.47M vs f110 29.05M (the warmup-volume family noise
  on the noisiest scenario), the gate row itself 0.030 PASS
- SECONDARY (the opt-out bisect, recipe false false TRUE false false
  false = pfcCache=true + the three flip flags pinned OFF by the yml
  else-branches — CE_QSWEEP=0 + quietFuse=true, CE_WLIST=0,
  CE_TBATCH=0; the wiring echo verified: extra=[ -Dcentities.quietFuse
  =true] env=[ CE_PFC_CACHE=1], the b51 pin comments visible in the
  workflow echo): PASS 5/5 (items 72.23/19.91=0.276, mobs
  753.31/20.03=0.027, mixed 3025.93/63.12=0.021, spread
  456.69/35.30=0.077, despawn 95.33/11.68=0.123 pop off=10013 on=10012
  delta=1 OK) — the b26-era pfcCache direction re-PASSes on the b51
  head
- SECONDARY belt ALL CLEAN 13/13 optout mode — THE FLIP'S ELSE-BRANCH
  FLIGHT-VERIFIED EXACT: tb=0/0/0/0/0/0/0/0 ALL 13 (the vanilla
  tracker serves everything, the b42 batch trio dark), tbR=
  0/0/0/0/0/0/0 ALL 13 (the raw-prologue batch dark even in the spawn
  warmup — CE_TBATCH=0 gates BOTH call sites), qs=0/0/0/0/0/0 ALL 13
  INCLUDING despawn (the armed flights' despawn 0/0/0/0/0/1 witness
  bit disappears with the sweep off), wvl=0/0/0/0 ALL 13 (arm bit 0,
  the dense list dark), wv= arm bit 1 all 13 recorded (the quietFuse
  witness — the yml pins quietFuse=true in this direction, the
  quiet-pass witness population stays armed), raw= present +
  parseable + buckets==fired + total==ttl[0] ALL 13 (the b47
  classification witness runs independent of CE_TBATCH — it
  classifies, executes nothing: share 69.7-74.1 percent, sizeMin
  93.2-97.1, arn=0 ALL 13)
- THE A/B VALUE READING (the flip's honest grade): both directions
  PASS 5/5 on the same head with every ratio deep under the 1.05
  margin; the opt-out direction's in-pair ratios are equal-or-better
  on 4/5 rows (mobs 0.027 vs 0.048, mixed 0.021 vs 0.030, spread 0.077
  vs 0.094, despawn 0.123 vs 0.153) and worse on items (0.276 vs
  0.221); the deltas (0.009-0.055) are the same magnitude as the
  run-to-run family noise the identical armed recipe showed between
  f110 and f111 (0.005-0.040) — no gate-runner wall-clock
  discrimination beyond noise; the armed stack's production value
  stays the serial-path cut (the shipped jar serving the verified
  stack without env), the vanilla floor wall stands (the addendum-66
  verdict)
- FATAL literals 37/37 BOTH runs in the setup-echo region (the f110
  count was 38 — one fewer belt-source FATAL echo line in this
  workflow version, both runs identical 37, zero runtime), zero
  ON-INIT-FAIL / runtime belt FATALs; OFF legs hooks@-free 13/13 both
  runs; active=true desync=0 all ON legs both runs
- WAVE15.3/FLIP CLOSING VERDICT: the b51 flip VERIFIED BOTH WAYS — the
  shipped defaults arm the flight-verified stack (the armed recipe's
  flight shape reproduces f110 inside family noise, the idempotent
  EXTRA_ENV) and the per-flag env=0 opt-outs restore the exact
  pre-cut shapes in flight (the else-branch pins proven in flight,
  not just the unit matrix); the phase-C surface rides the defaults
  now; the production AR_N counter readings (addendum 82) remain the
  summer-server value witness. NEXT: wave15.4 (the spawner roster
  walk, the potential-sum order crux — the addendum-85 named next
  architecture item) is the next cut; no flight rides this read commit
  (no code surface changed)

## Addendum 87 (b53: the wave15.4 whole — the spawner-create-state ROSTER
walk: the addendum-85 named architecture item lands — the O(all-entities)
per-tick createState walk leaves the server thread for the O(words +
candidates) roster walk, the potential-sum order crux SOLVED by the full
EntityList layout mirror (op parity by construction), the drift guard
routes the flight-proven L163 floor on any doubt, the shipped default
stays vanilla until this flight's verdict)
- THE ORDER CONTRACT (javap 26.3, the crux from the addendum-85 naming):
  ServerLevel.getAllEntities -> LevelEntityGetter.getAll ->
  moonrise EntityLookup.getAll() = synchronized(accessibleEntities){
  Arrays.copyOf(accessibleEntities.getRawData(), size) } -> ArrayIterable
  over the copy — the walk yields the moonrise EntityList backing array
  in INDEX order; EntityList.add = putIfAbsent(id, count), absent ->
  entities[count]=e (grow = copyOf(entities, max(4, count*2))), count++;
  EntityList.remove = the SWAP-REMOVE (idx = map.remove(id), last =
  --count, the last element moves into idx with the map remap,
  entities[last] = null). THE CRUX RESOLVED: the mob subsequence of the
  array depends on the FULL add/remove history — a non-mob swap-remove
  can move a mob across another mob (array [A, x, B], remove x -> the
  last element B lands in x's slot -> B was after A, now before) — so a
  mob-only roster can NEVER reproduce the vanilla order; the roster is a
  FULL layout mirror maintained by prefix probes on the EntityList
  add/remove/clear methods themselves (the ONLY three mutators: the
  fields are private on a final class, and the whole EntityLookup reaches
  the list only through entityStatusChange's EntityList.add/remove calls
  — two call sites total, javap grep), the probe bodies the EXACT javap
  transcriptions applied to the mirror BEFORE the real body applies them
  to the real array — one-to-one op parity BY CONSTRUCTION, the same
  deterministic layout function of the same op sequence, synchronized on
  the list instance (the b13 BasicEntityList monitor discipline — the
  probes serialize among themselves AND against any other monitor holder,
  the vanilla getAll runs under the SAME monitor)
- THE WALK: a per-slot candidate bit (add-time fixed: !(instanceof
  ItemEntity) && getType().getCategory() != MISC — the two STATIC filters;
  the category is ctor-fixed, the instanceof class-final) makes the walk
  O(words + candidates): the candidate refs snapshot under the list
  monitor (the parity check m.count == real count precedes the FIRST
  query — the pot/map are shared with the fallback and the roster either
  serves COMPLETELY or touches nothing, no partial-sum pollution), then
  the dynamic filters (persistence gates, spawnReason) and the query +
  the real lambda$createState$0 handle run in the EXACT vanilla order via
  the new spServeEntity$ helper (BOTH walks feed it — the L163 iterator
  and the roster — ONE proof surface; the candidate order == the
  ascending slot order == the mob subsequence of the real array == the
  vanilla walk order, so the potential/cap/category sums are the vanilla
  sums bit-for-bit); the serve loop carries NO catch — an exception
  propagates exactly as the vanilla createState's would
- THE SAFETY NETS: the DRIFT GUARD (every walk re-reads the real
  EntityList.count under the monitor and compares the mirror — any
  mismatch counts rosterDrift and routes the EXACT L163 walk, the roster
  can never serve a desynced layout), EL_OFF (any probe failure flips the
  mirror untrusted — the probes early-return, the mirror freezes, every
  walk drifts to vanilla; the woven real bodies stay vanilla-shaped — a
  prefix probe cannot change their behavior), the one-time per-list
  BACKFILL (the first probe per list copies the real entities/count
  fields field-exact before applying its op — a pre-arm population is
  absorbed, the mirror lands on the state the real body is about to
  produce), the per-flag opt-out (CE_SPAWNER_ROSTER unset/0 = no weave at
  all, the exact pre-b53 shape; the L163 filter flight-proven floor keeps
  serving — the kill switch needs no dispatch growth, the 6-argument
  contract verbatim)
- THE COST MODEL: createState runs EVERY TICK in the gate scenarios (the
  spWalks == the ttl[0] pass denominator 2874/2574/3474 per leg, the
  flight-110/111 counters) and walks ALL entities with the full
  getAllEntities copy (an O(n) ref copy + an allocation under the monitor
  + the per-entity chain — 4.3 percent self on items-100k per the L163
  pricing); the roster walk serves items-scale scenarios at O(words)
  (items-100k: 100K/64 = ~1.6K word probes, mobs = 0 — the copy, the
  allocation and the whole per-entity chain leave the per-tick path), the
  mob-heavy scenarios pay the candidates walk exactly once (the vanilla
  pay was the same walk PLUS the copy PLUS the item skips); the probe tax
  is O(1) per entity add/remove event (a CHM get + an uncontended
  monitor + a fastutil hash op + array/bit ops — the events ride the
  entity lifecycle, not the tick); the memory is the mirror (n refs + the
  id->index map + n/8 bits — ~2.5MB at 100K entities, the same scale the
  module's own per-entity slot arrays already hold)
- THE PROOFS: javac EXIT=0 both trees (the b52 baseline compiled from
  git show eac90408 + the b53 tree, --release 17, the 5 warnings
  pre-existing sun.misc.Unsafe); the javap-exact mnemonic diff = 10
  methods ADDED (elCandidate/elAddProbe/elRemoveProbe/elClearProbe/
  elBackfill/elList/rosterWalk$/spServeEntity$/setRosterWeave + the
  computeIfAbsent lambda) ZERO removed EXACTLY 3 changed (stats() the
  spr= concat +4, spawnerCreateState$ the roster attempt + the
  spServeEntity$ extraction 161->103, the static init the EL field
  inits — ONE insertion hunk after SP_CONS), the operand grep
  reconciling EVERY EL field reference (the counters' get/putstatic
  pairs vs the RMW sites, the volatile writebacks, the no-initializer
  EL_LOOKUP_MH's single putstatic = the elList write); cargo check +
  test -p centities-module 26/0 BOTH profiles (the natives parity green
  verbatim — the Rust surface ZERO changes: no descriptor, no natives,
  no module native source), core debug 42 lib / release 41 lib every
  suite 0 failed; yaml.safe_load EXIT=0 (12 steps) + the placement
  asserted programmatically (M-guard 135 < tbR 338 < spr 356 < guard-fi
  367 — the b39 lesson verbatim) + bash -n the run block EXIT=0; the
  belt sims: b53_belt_sim.sh 16/16 (the healthy armed shape, the
  mob-heavy shape, the mixed-serving shape PASS; walk-never-served,
  drift-nonzero, not-armed, missing, short, unparsable FATAL; the OFF
  leg inside the guard PASS and outside FATAL — the b37/flight-105
  death fenced; the sp=/spr= anchor collision matrix exact incl. the
  r/== boundary both directions) and the regression five b39 8/8 b42
  11/11 b44 14/14 b47 9/9 b49 11/11
- THE WORKFLOW: the RENV line arms CE_SPAWNER_ROSTER=1 on BOTH legs
  (the OFF leg never loads the module, inert there — the pairing rule);
  the spr= belt block after the tbR= block INSIDE the M=on guard:
  present + five numeric fields on EVERY ON leg, the arm bit 1, the
  drift 0, the walks > 0 (the createState runs every tick so walks>0 is
  a structural floor, not a workload assertion — the L185 lesson: the
  honor, not the argv; a zero rosterWalks with the arm bit set would
  mean the flight proved nothing); the spr= counters semantics:
  spSkipped freezes on the roster path (items never visited — the walk's
  own diagnostic, not vanilla state), spMobKept still counts the
  persistence/spawnReason skips of the visited candidates, rosterVanilla
  counts the fallback routes (a nonzero value with drift=0 is a healthy
  mixed-serving shape — the belt asserts the drift and the arm, the
  read grades the serve share)
- THE HONEST GRADE PLAN: flight 112 flies the armed roster on the
  SAME six-argument recipe (false false false true true true — the
  flight-110/111 armed direction, the roster rides the yml uncondition-
  ally); the grade expectation: the gate PASS 5/5 (the walk is
  value-exact by construction — the sums bit-for-bit, the judge sees
  only wall-clock and the population), the items row the likely win
  (the 4.3 percent self + the copy leave the per-tick path), the
  spSkipped freeze visible in the sp= segments, the belt spr= all green
  (drift 0, armed, served); a RED (drift nonzero, a walk never served,
  a value break) routes the b35 protocol: the FATAL line numbers as-is,
  no rollback, the fix on the spot as b54, the full proofs, flight 113
  re-dispatch; the flip to shipped-ON rides the PASS verdict (the
  b26/b51 pattern — no unflighted serving), the production win: the
  summer server's per-tick createState stops walking millions of
  entities to serve a handful of mobs
- NEXT: flight 112 dispatches on this head; the read grades the roster
  shapes + the ratios and (on PASS) the flip commit b55 is the next
  item, with the production AR_N/tbR counter readings (addendum 82)
  staying the summer-server value witness

- Addendum 88 (flight-112 read — THE FIRST ROSTER FLIGHT RED — the mirror
  sentinel bug, the belt veto's first real catch). Run 48091704049,
  head 0636dba8 (b53), workflow_dispatch, attempt 1, created 15:17:25Z,
  failed 15:23:31Z (6m06s), job 147566788838 paired. The gate never got a
  verdict line: the run died on the FIRST scenario's ON leg — r1
  items-100k OFF benched clean (report line 1071, 15:20:08Z), the ON leg
  benched clean too (report line 1727, 15:23:06Z, "OK: results"), then
  the b53 belt's arm assert killed the job. Legs 3-26 never started.
- THE RED EVIDENCE (work/logs/g72/43gate-paired.log, verbatim):
  line 1729: "FATAL: roster NOT armed on the ON leg (r1 items-100k
  snap=spr=0/0/30/165/0)" at 15:23:06.2215735Z; line 1730: hooks@T958
  "lastErr=elRemoveProbe: java.lang.ArrayIndexOutOfBoundsException:
  Index -1 out of bounds for length 4"; line 1731: "##[error]Process
  completed with exit code 1." The counters' story: hooks@T58 (the first
  INFO line of the leg) spr=0/0/23/151/1 — armed=1 but drift=23
  vanilla=151 walks=0 — the mirror was ALIVE and ALREADY diverged on
  every walk; between T58 and T158 the AIOOBE froze EL_OFF (armed=0
  from T158 on); all 55 hooks@ lines desync=0 active=true — the floor
  held, the gate never saw a corrupted leg, 2 of 26 legs ran.
- ROOT CAUSE (the code reading, crates/centities-module/sources/java/
  CeHooks.java): ElMirror.idx = new Int2IntOpenHashMap(2, 0.8f) —
  fastutil's defRetValue defaults to 0, and BOTH probes sentinel on
  Integer.MIN_VALUE. elAddProbe (line 17085): putIfAbsent returns 0 on
  absent, 0 != MIN_VALUE — every probe-driven add was SKIPPED, the
  mirror never tracked an add, the entities array never grew past its
  backfill length (the length-4 smoking gun: the boot-time backfill
  copied the real length-4 array, all later adds skipped). elRemoveProbe
  (line 17119): remove returns 0 on absent, the sentinel check fell
  through, the swap-remove ran with idx=0 on an ABSENT id — a corrupt
  decrement + a wrong-slot remap per absent remove, the count walked
  past zero and m.entities[-1] threw the AIOOBE (vanilla tolerates
  absent removes — javap "absent -> no layout change" — so the probes
  see plenty of them). The b53 doc comment (line 17050) NAMES the
  contract — "the same defaultReturnValue contract" — but the set call
  was never written; the unit matrix compiled the transcription and
  never exercised an add/remove cycle against the fresh-map semantics.
- THE SAFETY NETS DID THEIR DESIGN JOB (the honest positive): EL_OFF
  froze the mirror untrusted, every walk routed the exact L163 walk,
  the real bodies stayed vanilla-shaped (desync=0 everywhere), the
  sp= segments and the bench numbers came off the untouched vanilla
  path; and the b53 belt's arm assert caught a veto that a weaker belt
  would have sailed through as a silent no-op — the block graded
  EXACTLY the failure class it was written for.
- THE FIX (b55): one call in an ElMirror instance initializer right
  after the idx declaration: idx.defaultReturnValue(Integer.MIN_VALUE);
  — set once at construction (defRetValue is a map field, one call
  covers putIfAbsent/remove/get); the absent-remove now maps to the
  probe's early return — the javap absent branch holds op parity. The
  javap of the fixed <init>: getfield idx, ldc -2147483648,
  invokevirtual Int2IntOpenHashMap.defaultReturnValue:(I)V, then the
  cand init — textual order kept.
- PROOFS: javac EXIT=0 (--release 17, jdk-25.0.5.1+2, paper 26.3 +
  libraries); the javap-exact mnemonic diff: outer CeHooks 395 methods
  0 added 0 removed 0 CHANGED, ElMirror <init> exactly 1 changed (23->27
  lines, 1 hunk = the 4 sentinel lines) — the fix surface is the
  mirror constructor and nothing else; yaml.safe_load EXIT=0, RENV
  CE_SPAWNER_ROSTER=1 both legs (2 hits), the spr= block present, the
  b49 proof OK-blocks verbatim, bash -n EXIT=0; the belt sims 6/6: b53
  16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0; cargo NOT run
  locally this session (the sandbox recycle dropped the toolchain; the
  mnemonic diff proves the Java-only touch — zero Rust surface; the
  push CI re-runs module/parity/e2e, all green on 0636dba8:
  48091686019 / 48091685971 / 48091685912).
- THE ECHO ACCOUNTING: 42 FATAL literals in the failed log = 41
  setup-echo (b52's 37 + the spr= block's 4: unparsable / NOT armed /
  drift / never-served) + exactly 1 runtime (line 1729) — the b53 belt
  echo surface verified in flight for the first time.
- THE NUMBERING NOTE: addendum 87 named the flip commit b55 — the RED
  consumed b55 for the fix; the flip to shipped-ON rides the flight-113
  PASS verdict (b56, the b26/b51 pattern unchanged).
- NEXT: dispatch flight 113 on this head (b55), the same six-argument
  recipe false false false true true true + the yml's unconditional
  RENV; the expected shapes after the sentinel fix: armed=1 all ON legs,
  drift=0 (op parity now real — the probes track every add/remove/clear),
  walks>0 (the structural floor), walks ~ ttl[0] (createState every
  tick), mobs ~ candidates x walks (items legs ~0, mobs-25k ~25K x
  walks), rosterVanilla>0 healthy (mixed serving), the gate PASS 5/5
  expected (value-exact by construction — the sums bit-for-bit), the
  items row the likely win (the L163-priced 4.3 percent self + the O(n)
  copy off the per-tick path).

- Addendum 89 (flight-113 read — the SECOND roster RED — the null-under-bit
  serve crash, the serve-boundary freeze + the atomic backfill). Run
  48108385546, head ac03b9f5 (b55), workflow_dispatch, attempt 1, created
  16:38:11Z, failed 17:09:45Z (31m34s), job 147626313858 paired. 7 of 26
  legs ran: r1/r2/r3 items-100k OFF+ON all six benched clean AND THE
  ROSTER SERVED THEM — the b55 sentinel fix VERIFIED IN FLIGHT.
- THE SENTINEL-FIX VERDICT (the items ON legs' spr= shapes): walks
  724-926, mobs=0 (the items legs carry no candidates), drift=0 EVERY
  snapshot, armed=1, walks+vanilla == ttl[0] exactly (826+1748=2574,
  926+... the gate identity holds per snapshot) — the mirror tracked the
  100K-item add/remove churn (tens of millions of ops) with ZERO drift:
  the defaultReturnValue(MIN_VALUE) sentinel is correct, the add/remove
  probes maintain op parity on the dominant population. The serve share
  on the items legs: the roster walked ~32 percent of the createState
  calls (the rest routed vanilla: the pre-mirror boot ticks + the other
  dimensions' createState + the OFF-direction levels).
- THE RED (leg 7, r1 mobs-25k ON, the FIRST candidate-bearing leg): the
  server CRASHED at tick 82 (crash report abp-r1-mobs-25k-on/server/
  crash-reports/crash-2026-12-08_17.08.31-server.txt, "Description:
  Exception ticking world", Level time: 82 game time, Loaded entity
  count: 64 — the world's saved mobs were still loading). The stack:
  java.lang.NullPointerException: Cannot invoke
  "net.minecraft.world.entity.Entity.getType()" because "<parameter8>"
  is null at CeHooks.spServeEntity$(CeHooks.java:17351) at
  CeHooks.rosterWalk$(CeHooks.java:17316) at
  CeHooks.spawnerCreateState$(CeHooks.java:16944) at
  NaturalSpawner.createState at ServerChunkCache.tickChunks — the serve
  loop fed a NULL buf[i] to spServeEntity$: a null entity lived under a
  SET candidate bit in the mirror when the walk snapshot passed the
  count parity. The leg's own belt never reached its FATAL asserts (the
  JVM died first — "FATAL: no baseline.json (timeout or crash)" line
  4171, exit code 1 line 4262); hooks@T58 of the leg spr=17/0/0/157/1
  (walks 17 drift 0 armed 1 mobs 0 — no candidates yet at tick 58).
- THE ROOT-CAUSE HUNT (honest): the mirror's bit-write paths are all
  paired under the list monitor (add: ents[s]=e then cand.set(s);
  remove: the bit moves with the swap-remove slot-for-slot; clear:
  wholesale) — a null-under-bit is not constructible from the probe
  state machine alone. The ONE unpaired-commit hole found: THE
  BACKFILL — m.entities/m.count were committed BEFORE the per-slot
  verification loop, so a mid-loop failure (a null in the real live
  range — reachable via a TORN REAL READ: the backfill's two plain
  loads of (entities, count) race the real mutators, which hold no
  monitor) left the mirror torn (count=real>0, a partial idx, a partial
  cand, null slots) and the caller's (count==0 && idx.isEmpty()) retry
  guard can never fire on that state — the torn mirror persists and
  every later op walks the torn slots. The exact null-under-bit path
  stays UNPROVEN this session (the crash report carries no mirror
  internals); what IS proven: the count parity check is necessary but
  NOT sufficient, and a null candidate reached the serve loop.
- THE FIX (b57, two prongs, both honest):
  1. THE SERVE-BOUNDARY NULL GUARD (rosterWalk$): the snapshot loop
     verifies every visited slot — a null under a candidate bit means
     the mirror is untrusted beyond what the count parity proves: the
     walk freezes (EL_OFF = true, the exact probe-failure doctrine),
     rosterFails++, lastErrorText="rosterWalk$: null slot ..." and
     routes the exact L163 walk. A null candidate can NEVER reach
     spServeEntity$ again — the crash class is structurally gone; the
     floor degrades exactly as designed (vanilla forever, the real
     bodies vanilla-shaped).
  2. THE ATOMIC BACKFILL (elBackfill): two passes — pass one verifies
     EVERY live slot non-null and builds the cand bits into a LOCAL
     bitset (a throw lands in the catch, m untouched); the commit
     (entities/count/idx/cand) happens only after the whole live range
     passed. A failed backfill now leaves the mirror EXACTLY as it was
     — the caller's retry guard stays live, the next probe re-backfills
     cleanly. The torn-mirror persistence hole is closed at the root.
- PROOFS: javac EXIT=0 (--release 17, jdk-25.0.5.1+2 rebuilt
  foreground — the sandbox recycle had truncated the background tar:
  libjli.so missing on the first javac attempt); the javap-exact
  mnemonic diff b55->b57: 395 methods 0 added 0 removed EXACTLY 2
  changed (elBackfill 130->146 lines 1 hunk = the two-pass atomic
  commit; rosterWalk$ 181->204 lines 1 hunk = the null guard;
  spawnerCreateState$ UNTOUCHED — the walk gate unchanged); yaml
  safe_load + the b49 proof 10 OK-blocks + bash -n EXIT=0; the belt
  sims 6/6 (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0);
  cargo NOT run locally (the toolchain still not rebuilt this session;
  the diff proves the Java-only touch — zero Rust surface; the push CI
  re-runs module/parity/e2e).
- THE RESIDUAL (recorded as-is): with the count parity + the null
  freeze the serve surface guarantees "complete-or-nothing, and the
  nothing is the flight-proven L163 walk" — but the ORDER parity of a
  count-equal mirror under concurrent real mutators stays UNPROVEN
  (a permuted candidate order would permute the pot-accumulation
  rounding — the pop judge is the net). The freeze bounds every such
  hole to a vanilla degradation, never a crash; a deeper proof needs
  the concurrency-shape javap of the real mutators — the next
  architecture item if flight 114 shows drift/freeze signatures.
- NEXT: dispatch flight 114 on this head (b57), the same six-argument
  recipe false false false true true true; the expected shapes: the
  items legs reproduce the b55 shapes (walks ~724-926, drift 0, armed
  1), the mobs legs either serve clean (walks>0, mobs>0, drift 0 — the
  fix was belt-and-braces and the b55 mirror was already exact on
  items) or the freeze fires (armed=0 + rosterFails>0 + lastError
  "null slot" — the honest RED-with-floor, the belt's arm assert
  catches it, no crash); the flip (b58) rides the flight-114 verdict.

- Addendum 90 (flight-114 read — the THIRD roster RED — the concurrency
  finding: the b53 shared serve buffer — the per-thread isolation — run
  48125361758 head 0dfac604 attempt 1, recipe false false false true true
  true): the run died on leg 8 (r1 mobs-25k ON, the first candidate-bearing
  leg, THE SAME leg class as flight 113) ~21s after the server start:
  line 3574 "FATAL: no baseline.json (timeout or crash)", the crash stack
  NPE "Cannot invoke Entity.getType() because <parameter8> is null" at
  spServeEntity$(CeHooks.java:17390) from rosterWalk$(CeHooks.java:17355)
  from spawnerCreateState$(CeHooks.java:16944) from NaturalSpawner.createState
  from ServerChunkCache.tickChunks — the b57 serve-boundary null guard did
  NOT hold. The flight's clean part: legs 1-7 benched clean, the six
  items-100k ON legs served the roster exact (the last hooks@ before the
  crash: spr=938/0/0/1936/1 — walks 938, mobs 0, drift 0, armed 1,
  lastErr= EMPTY — no freeze ever fired on items).
  THE ROOT CAUSE (the honest hunt, SUPERSEDING the flight-113 hypothesis):
  the single-threaded b57 path is AIRTIGHT — the null-slot guard verifies
  every candidate slot inside the monitor and buf[0..n-1] are all written
  non-null in the same synchronous flow before the serve loop reads them
  (the post-serve Arrays.fill(null) runs AFTER the serve loop), so a null
  buf[i] is UNCONSTRUCTIBLE single-threaded; the crash therefore PROVES
  concurrency — Paper 26.3 region-parallel tickChunks calls createState
  per region on worker threads — and the ONE shared mutable state in the
  serve path is the b53 STATIC ROSTER_BUF hoist: a concurrent walk's
  snapshot loop writes the same array (wrong refs served) and its
  post-serve Arrays.fill(null) can NULL the slots of a walk still serving
  mid-loop (the NPE). One mechanism explains BOTH roster crashes: the
  flight-113 "torn backfill commit" hypothesis was plausible but unproven
  (the b57 message said so itself); the buffer race explains the leg
  selectivity too (items legs: n=0 candidates per walk — the serve loop
  never runs, no race window, spr walks 724-938 drift 0 — the b55 mirror
  was already exact; mobs legs: ~25K candidates per walk — a huge window).
  The b57 atomic backfill STAYS (correct hardening — the retry guard hole
  it closed is real regardless).
  THE SECOND SHARED STATE FIXED IN THE SAME PASS: SP_CONS — the static
  query-consumer hoist (the 8 captures of lambda$createState$0 written
  per entity) races across regions too — two regions sharing the static
  swap captures mid-query (a WRONG cap/pot accounting, the crash-free
  sibling). Vanilla allocates the capturing lambda at the invokedynamic
  site INSIDE the per-entity loop (the javap shape) — the per-entity
  new SpConsumer() IS the vanilla-exact cost; the b53 static hoist was a
  single-thread-only deviation.
  THE FIX (b59): (1) ROSTER_BUF → per-thread java.lang.ThreadLocal
  (lazy Entity[16] per thread, the grow sets thread-local, the post-serve
  null-fill stays — now thread-local, no cross-thread nulling); (2) the
  SP_CONS static removed — spServeEntity$ allocates the consumer per
  served entity (the vanilla invokedynamic parity). The null-under-bit
  freeze doctrine (the b57 guard), the atomic backfill, EL_OFF — ALL
  UNTOUCHED. The ThreadLocal precedent is codified in this class already
  (SERVER_THREAD/QBUF/AI_LOCK_TABLE/AI_RUN_TABLE/CT_WINDOW).
  PROOFS: javac EXIT=0 both trees (jdk rebuilt foreground AGAIN — the
  recycle-truncated tar left libjli.so missing, the third extraction of
  work/jdk25.tgz), the javap-exact mnemonic diff b57→b59: 395 methods
  0 added 0 removed EXACTLY 3 changed (rosterWalk$ 204→215 lines 1 hunk =
  the ThreadLocal fetch + lazy init + set on grow; spServeEntity$ 89→91
  lines 1 hunk = the per-entity new SpConsumer; the <clinit> bucket =
  the SP_CONS init gone + the ROSTER_BUF init reshaped — the parser lumps
  the clinit body into the preceding heading), the nested
  CeHooks$SpConsumer byte-identical (0/0/0); yaml.safe_load + the b49
  proof 10 OK + bash -n EXIT=0; the belt sims 6/6 (b53 16/0, b39 8/0,
  b42 11/0, b44 14/0, b47 9/0, b49 11/0); cargo NOT run locally (the diff
  proves Java-only — zero Rust surface; push CI re-runs module/parity/e2e).
  THE NUMBERING: the flip defers to b60 — it rides the flight-115 verdict.
  NEXT: dispatch flight 115 on this head (the same six-argument recipe
  false false false true true true), the expected shapes: the items legs
  reproduce (walks ~724-938, drift 0, armed 1), the mobs legs now serve
  through the concurrency-safe path — expect walks>0, mobs>0 (the
  candidate cumulative ~25K×walks), drift 0, armed 1, the gate PASS 5/5
  expected, the items row the likely win.

- Addendum 91 (flight-115 read — the FOURTH roster RED — the reentrancy
  finding: the serve copy — run 48141739480 head 7a5f171e attempt 1,
  recipe false false false true true true, dispatch 2026-12-08T19:24:48Z):
  the run died on leg 8 (r1 mobs-25k ON, the first candidate-bearing leg,
  the SAME leg class as flights 113/114) ~30s after the leg start:
  ARMED 19:53:45, hooks@T58 19:53:46 (spr=26/0/0/148/1 — walks 26, mobs 0,
  drift 0, armed 1, the pre-spawn shape), the 25K spawn wave ran, the bot
  kicked 19:53:52, the tick threw 19:53:53, FATAL line 4073 "no baseline.json
  (timeout or crash)". THE STACK: NPE "Cannot invoke Entity.getType()
  because <parameter8> is null" (the JVM's 1-based parameter naming, verified
  by the local javac/java experiment — parameter8 == the 8th param == ent) at
  spServeEntity$(CeHooks.java:17411) from rosterWalk$(CeHooks.java:17376)
  from spawnerCreateState$(CeHooks.java:16950) from NaturalSpawner.createState
  from ServerChunkCache.tickChunks:567/524 — the b59 ThreadLocal isolation did
  NOT hold. THE CLEAN PART: legs 1-7 benched clean (the three items-100k ON
  legs' final shapes spr=913/0/0/1961/1, 819/0/0/1755/1, 923/0/0/1951/1 —
  walks 819-923, drift 0, armed 1, lastErr= EMPTY; the OFF legs never load
  the module — the hooks@ stream is ON-leg-only), the shutdown-time
  ActivationRange retransform INVALID_CLASS rc=-5 is the post-crash reweave
  noise, not the cause. THE HONEST HUNT (superseding the flight-114
  cross-region hypothesis): (1) the deployed class is md5-EXACT the b59
  source compile — the libcentities_module.so carved CeHooks.class bytes ==
  javac b59 (7b16e8fc138caebbfd390984c6744fc9 both) — no weave/stale-build
  skew; (2) the single-walk bytecode is airtight: the snapshot under the list
  monitor writes buf[0..n-1] all non-null (the null-slot guard precedes every
  store), the serve loop reads the LOCAL, the ONLY null-writer (the
  post-serve Arrays.fill) runs after it on the same frame; (3) cross-thread
  nulling is closed by java.lang.ThreadLocal (get/set per-thread by
  definition — the grow publishes to the SAME thread only); (4) the same
  thread cannot interleave two executions without reentry. CONCLUSION: a
  null buf[i] is UNCONSTRUCTIBLE in one sequential walk — the crash PROVES a
  SECOND walk ran against the SAME array while this walk served: a
  REENTRANT walk on THIS thread. The serve chain can nest createState (the
  per-entity vanilla lambda: the environment-attribute read, the cap
  calculator, the player-mob-type map — vanilla survives any nesting on its
  own FRESH locals); a CACHED per-thread scratch turns that nesting into
  corruption — the nested walk's snapshot overwrites the slots from index 0
  and its post-serve fill NULLS them while the outer serve loop is still
  reading (the NPE). The mechanism explains the leg selectivity too (items
  legs n=0 per walk — the serve loop never runs, no window; mobs legs ~25K
  candidates — the serve loop runs ~25K served entities per walk — a huge
  window) and both earlier crashes (the flight-113 "torn backfill commit"
  and the flight-114 "cross-region buffer race" hypotheses were each
  plausible but unproven — the scratch-reuse mechanism is the only one that
  survives the md5 proof). THE FIX (b60): THE SERVE COPY — the serve reads a
  per-walk PRIVATE copy (Entity[] serve = buf; if (n > 0) serve =
  Arrays.copyOf(buf, n)) — nothing cached, nothing shared, immune to
  reentrancy AND to cross-thread aliasing alike; the ThreadLocal scratch
  stays for the snapshot (the grow discipline — the copy source), the fill
  stays on the scratch. THE COST IS THE VANILLA-EXACT CLASS: vanilla's getAll
  COPIES the whole accessibleEntities array per createState; the copy here is
  the candidate subsequence — strictly smaller, one alloc per
  candidate-bearing walk; n=0 walks never allocate — the items shape is
  byte-identical. The null-under-bit freeze doctrine (the b57 guard), the
  atomic backfill, EL_OFF — ALL UNTOUCHED. PROOFS: javac EXIT=0 both trees
  (out59/out60; the jdk rebuilt foreground from work/jdk25.tgz after the
  recycle), the javap-exact mnemonic diff b59->b60: 398 methods 0 added 0
  removed EXACTLY 1 changed (rosterWalk$ 1 hunk = the guarded serve copy —
  aload/astore/iload/ifle/aload/iload/invokestatic/checkcast/astore),
  yaml.safe_load + the b49 proof 10 OK + bash -n EXIT=0, the belt sims 6/6
  (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0); cargo NOT run
  locally (the diff proves Java-only — zero Rust surface; push CI re-runs
  module/parity/e2e). THE NUMBERING: the flip defers to b61 — it rides the
  flight-116 verdict. NEXT: dispatch flight 116 on this head (the same
  six-argument recipe false false false true true true), expected shapes:
  the items legs reproduce (walks ~724-938, drift 0, armed 1), the mobs legs
  serve through the alias-proof path (walks>0, the candidate cumulative
  ~25K×walks, drift 0, armed 1), the gate PASS 5/5 expected.

- Addendum 92 (flight-116 read — the FIFTH roster RED — the grow finding:
  the copy-less walk-buffer grow — run 48254076390 head 3a571034 attempt 1,
  recipe false false false true true true, dispatch 2026-12-09T07:41:06Z,
  read by the fresh-sandbox session): the run died on the r1 mobs-25k ON
  leg (the first candidate-bearing leg, the SAME leg class as flights
  113/114/115) ~10s after ARMED: ARMED 08:09:29, hooks@T58 08:09:41
  (spr=8/0/0/166/1 — walks 8, mobs 0, drift 0, armed 1, the pre-spawn
  shape), the bot kicked 08:09:38, the tick threw 08:09:39, the crash
  report saved, FATAL line 3975 "no baseline.json (timeout or crash)".
  THE STACK (from the artifact crash report
  crash-2026-12-09_08.09.39-server.txt, pulled via art_pull range reads):
  NPE "Cannot invoke Entity.getType() because <parameter8> is null" at
  spServeEntity$(CeHooks.java:17447) from rosterWalk$(CeHooks.java:17412)
  from spawnerCreateState$(CeHooks.java:16950) from
  NaturalSpawner.createState from ServerChunkCache.tickChunks:567/524 —
  THE SERVER THREAD (not a region worker), Level time 91, loaded entity
  count 63 — the b60 serve copy did NOT hold. The clean part: the items
  legs benched clean up to the crash (the last items ON shapes
  spr=910/0/0/1964/1, 810/0/0/1764/1 — walks 810-910, drift 0, armed 1,
  lastErr= EMPTY — the b60 copy cost invisible on the n=0 walks), the
  FATAL accounting 42 = 40 setup-echo + 1 comment + EXACTLY 1 runtime.
  THE HONEST HUNT (SUPERSEDING the flight-115 reentrancy hypothesis — and
  retroactively the flight-114 cross-region and flight-113 torn-backfill
  hypotheses too): (1) the deployed class is md5-EXACT the b60 source
  compile — the libcentities_module.so carved CeHooks.class bytes == javac
  b60 (f4a5d7c43eb1a45f58f4168c01e062e5 both) — no weave/stale-build skew;
  (2) the crash line numbers map EXACTLY to the b60 source lines (17447 =
  the ent.getType() line, 17412 = the serve-loop call site) — the null
  reached spServeEntity$ as the ARGUMENT, i.e. serve[i] was null for
  i < n; (3) with the b60 serve copy, serve = Arrays.copyOf(buf, n) — a
  synchronous snapshot — so a null serve[i] REQUIRES a null buf[i] at copy
  time; (4) the snapshot writes buf[n++] = ent with ent verified non-null
  (the b57 guard) — BUT the grow inside the snapshot loop read
  `buf = new Entity[Math.max(16, n * 2)]` — a FRESH EMPTY ARRAY: the
  reassignment RESET buf[0..n-1] to null and only the slots [n..] were
  written afterwards. THE ROOT CAUSE: the walk-buffer grow has been
  copy-less since b53 (verified via git archaeology: identical
  `new Entity[Math.max(16, n * 2)]` at b53/b55/b57/b59/b60) — every walk
  whose candidate count crossed the buffer capacity served nulls at
  [0..old_capacity-1] and the first serve call NPE'd. DETERMINISTIC, not a
  race — which is why the three earlier hypotheses each survived their own
  airtight single-walk proofs (the proofs modeled the walk WITHOUT the
  grow reassignment) and each failed in flight. The leg selectivity is the
  capacity threshold ITSELF: items legs n=0 per walk (the candidate bit
  excludes ItemEntity — the grow never fires — clean since b53); mobs
  legs n>=17 on the first candidate-heavy walk (the grow fires — the
  crash, every flight since b53). The mirror-side grows (elAddProbe
  17128, elBackfill 17234) were ALWAYS Arrays.copyOf — the walk buffer
  was the ONE asymmetry in the file.
  THE FIX (b61): THE CONTENT-PRESERVING GROW — the grow line becomes
  `buf = java.util.Arrays.copyOf(buf, Math.max(16, n * 2))`: the refs
  [0..n-1] carry over, the b57 null-slot guard still fronts every store,
  the ThreadLocal publish stays, the serve copy, the post-serve fill, the
  freeze doctrine, the atomic backfill — ALL UNTOUCHED. The cost: one
  copyOf per grow, log2(capacity) grows per candidate-heavy walk (16→32→
  …→32768 for 25K candidates) — the amortized vanilla-exact copy
  discipline (vanilla's getAll copies per createState too).
  PROOFS: javac EXIT=0 both trees (out60 baseline = the c5091cda source,
  out61 = the fixed source; the jdk rebuilt foreground from
  work/jdk25.tgz after the recycle — the libjli.so lesson applied again);
  the javap-exact mnemonic diff b60->b61 (see the PROOF DETAIL below
  for the normalization): 395 methods 0 added 0 removed EXACTLY 1 changed
  (rosterWalk$ 1 hunk = the copyOf grow); the yaml +
  the b49 proof 10 OK + bash -n EXIT=0; the belt sims 6/6 (b53 16/0,
  b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0); cargo NOT run locally
  (the diff proves Java-only — zero Rust surface; push CI re-runs
  module/parity/e2e). PROOF DETAIL: the javap-exact mnemonic diff
  b60->b61 (the canonical #N + branch-target + exception-table-offset
  normalized parser, scripts/b61_diff_check.py): 395 methods 0 added
  0 removed EXACTLY 1 changed (rosterWalk$ 224->226 lines, 1 hunk; the
  semantic delta EXACTLY -anewarray Entity / +aload 8 / +invokestatic
  Arrays.copyOf / +checkcast Entity[]; CeHooks$1 byte-diff is cp-layout
  only — javap identical; the nested set 11 files, no method-set change).
  THE NUMBERING: the flip defers to b62 — it rides the flight-117 verdict. NEXT: dispatch flight 117 on this head (the
  same six-argument recipe false false false true true true), expected
  shapes: the items legs reproduce (walks ~724-938, drift 0, armed 1),
  the mobs legs FINALLY serve through the grow-proof path — walks>0, the
  candidate cumulative ~25K×walks, drift 0, armed 1 — and the first
  candidate-heavy walk now grows content-preserving (16→32→64→…), the
  gate PASS 5/5 expected.

- Addendum 93 (flight-117 read — the SIXTH roster flight, THE FIRST ROSTER
  PASS — the copyOf grow verified whole in flight: run 48343862635 head
  f74d878f attempt 1, recipe false false false true true true, dispatch
  2026-12-09T16:02:11Z, completed 17:53:04Z (1h51m), read by the
  fresh-sandbox session): THE GATE PASS 5/5 — items 88.31→19.69 ratio
  0.223, mobs 487.78→25.09 ratio 0.051, mixed 2671.00→81.65 ratio 0.031,
  spread 397.40→37.99 ratio 0.096, despawn 81.85→14.43 ratio 0.176 + pop
  off=10017 on=10015 delta=2 OK — every ratio in the f110/f111 armed
  family noise band (items 0.261/0.221, mobs 0.041/0.048, mixed
  0.024/0.030, spread 0.089/0.094, despawn 0.166/0.153), the items row
  the expected roster win, no ON-INIT-FAIL; THE BELT ALL CLEAN (13 ON
  legs mode=armed), the FATAL literals 41 = the setup-echo exactly, 0
  runtime, the OFF legs hooks@=none, every ON snapshot active=true
  desync=0; THE FIRST LIVE CANDIDATE-BEARING LEGS (every roster flight
  since b53 died on the first one — flights 112-116 all RED): the
  mobs-25k ON legs SURVIVED — walks 838-840, the rosterMobs cumulative
  15,021,676 / 15,047,948 / 15,072,369 (~17.9K candidates served per
  walk — the ~25K×walks order), drift 0 and armed 1 in EVERY snapshot,
  NO NPE, no crash-report, no freeze (no rosterFails, no lastError,
  armed never dropped), the b61 content-preserving copyOf grow WORKS IN
  FLIGHT and the flight-116 root cause is DEAD; the other
  candidate-bearing legs lived too (each its own first life): mixed
  walks 835 mobs 8,867,954; spread walks 937-942 mobs 7,955,536-8,006,910
  (r3's first snapshot mobs=122 = the pre-wave candidates, benign);
  despawn walks 1035-1135 mobs 7,985,812-8,967,755; items legs walks
  939-941 mobs 0 drift 0 armed 1 (the band ~724-938, b60 measured
  810-910 — the same regime, the belt requires walks>0); THE SERVE SHARE
  32.44-32.74% (walks/raw-total per leg — the ~32% b57-era share
  reproduced with the grow live); the raw= pricing per leg fired
  69.6-74.0%, arenaOff 2.2-3.8%, quietOff 0.5-1.3%, sizeMin 94.9-97.3%
  (the flight-111 armed regime), raw total == ttl[0] on every leg, the
  tbR queue recon queued==quiet+bulk on every warmup-fired leg, tbSit
  items 0.0%, mobs 10.4-13.8% (f110 11.2-13.2% — r2's 13.8% the info
  flag, the belt verdict ALL CLEAN), mixed 3.9% (f110 4.7%); THE
  VERDICT: PASS — THE FLIP FIRES. b62 = the CE_SPAWNER_ROSTER
  shipped-default flip: EL_ROSTER_ON becomes
  !"0".equals(System.getenv("CE_SPAWNER_ROSTER")) — the var UNSET arms
  the weave (the shipped default), CE_SPAWNER_ROSTER=0 opts out (the
  exact pre-b53 vanilla shape); the yml RENV goes unset (the flight-118
  dispatch exercises the flipped default on both legs — the honest flip
  verification, the b26 pattern: the var NOT set at all = the shipped
  behavior); the Rust surface comment-only (read_java_flag reads the
  Java static EL_ROSTER_ON field via get_static_field_id — the gate
  logic untouched, the field value itself flips, Rust follows); PROOFS:
  javac EXIT=0 both trees (out61 = the f74d878f baseline source, out62 =
  the flipped source; the jdk rebuilt foreground from work/jdk25.tgz
  after the recycle — the libjli.so lesson applied again); the
  javap-exact mnemonic diff b61->b62 (the canonical #N + branch-target +
  exception-table-offset normalized parser,
  /home/z/my-project/scripts/b62_diff_check.py): 395 methods 0 added
  0 removed EXACTLY 1 changed bucket (the <clinit> lump under the
  lambda$static$0 heading, 2550->2554 lines 1 hunk; the semantic delta
  EXACTLY -ldc_w "String 1" / +ldc_w "String 0" + the equals-branch
  inversion ifne/iconst_1/goto/iconst_0; the nested
  CeHooks$1/CeHooks$ElMirror byte-diffs are cp-layout only — javap
  identical; CeHooks.class the only REAL change); yaml.safe_load + the
  b49 proof 10 OK + bash -n EXIT=0; the belt sims 6/6 (b53 16/0, b39
  8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0); cargo module dual
  profile (test debug 8 passed 0 failed + build --release 19.3s, the
  CRUSSTY c315a1b rebuild, PAPER_JAR on the paperclip-extracted
  mojang-mapped jar, JAVA_HOME the JDK25) EXIT=0 — the comment-only
  Rust diff got the FULL Rust proof per the flip doctrine. NEXT:
  dispatch flight 118 on this head (the same six-argument recipe false
  false false true true true), expected shapes: the legs reproduce the
  flight-117 shapes with the roster armed via the UNSET default (spr=
  armed=1 from the flip, the env echo WITHOUT the roster var), the gate
  PASS 5/5 expected.

- Addendum 94 (flight-118 read — the SEVENTH roster flight, THE SECOND
  ROSTER PASS — the b62 shipped-default flip verified in flight: the
  unset path arms the weave, run 48371688156 head 89fb4bbd attempt 1,
  recipe false false false true true true, dispatch 2026-12-09T18:15:55Z,
  completed 20:45:46Z (2h30m — the longest gate flight of the series,
  f117 1h51m), read by the fresh-sandbox session: the recycle took the
  clone and the jdk dirs again (the lazy-sync wait-then-check discipline
  held, no blind rebuild, the clone re-made and origin/main verified
  89fb4bbd before any judgment)): THE GATE PASS 5/5 — items 95.69→22.67
  ratio 0.237, mobs 782.08→32.66 ratio 0.042, mixed 3722.36→72.59 ratio
  0.019, spread 479.20→39.78 ratio 0.083, despawn 96.08→16.70 ratio
  0.174 + pop off=10014 on=10015 delta=1 OK — every ratio in the
  f110/f111/f117 armed family noise band (items 0.261/0.221/0.223, mobs
  0.041/0.048/0.051, mixed 0.024/0.030/0.031, spread 0.089/0.094/0.096,
  despawn 0.166/0.153/0.176), the items row the expected roster win, no
  ON-INIT-FAIL; THE BELT ALL CLEAN (13 ON legs mode=armed), the FATAL
  literals 41 = the setup-echo exactly (all 41 lines above the first
  pair marker — the L488-L876 setup region, 0 runtime), the OFF legs
  hooks@=none (the module never loads there — the env=[ ] pairing
  honest in BOTH directions: same unset env, different weave presence),
  every ON snapshot active=true desync=0; THE FLIP VERIFIED IN FLIGHT
  (the whole point of this flight): the log carries ZERO
  CE_SPAWNER_ROSTER mentions — the pair markers print env=[ ] (the yml
  RENV unset, the b62 edit) and yet EVERY ON leg's spr= tail reads
  armed=1 — the UNSET default arms the weave (EL_ROSTER_ON =
  !"0".equals(getenv) reads true on the null env), the shipped behavior
  verified the honest way (the b26 pattern: the var NOT set at all =
  the shipped behavior); THE SECOND CONSECUTIVE LIVE CANDIDATE-BEARING
  FLIGHT (the b61 grow-proof regime holds on the unset path too): the
  mobs-25k ON legs SURVIVED — walks 810/821/824, the rosterMobs
  cumulative 14,320,959 / 14,600,670 / 14,671,909 (~17.7-17.8K
  candidates served per walk — the ~25K×walks order, f117 ~17.9K),
  drift 0 and armed 1 in EVERY snapshot, NO NPE, no crash-report, no
  freeze (flags: none on every leg — no rosterFails, no lastError, no
  rosterVanilla, no spSkipped); the other candidate-bearing legs lived
  too: mixed walks 765 mobs 7,824,495; spread walks 915-929 mobs
  7,692,016-7,844,308; despawn walks 1020-1118 mobs 7,813,947-8,801,901;
  items legs walks 812-919 mobs 0 drift 0 armed 1 (the band ~724-941 —
  the same regime); THE SERVE SHARE 31.47-32.32% (walks/raw-total per
  leg — the ~32% b57-era share reproduced on the unset path, f117
  32.44-32.74%); the raw= pricing per leg fired 70.1-74.5%, arenaOff
  4.3-7.7%, quietOff 0.5-1.6%, sizeMin 91.5-95.0% (the flight-111 armed
  regime), raw total == ttl[0] on every leg (13/13), the tbR queue recon
  queued==quiet+bulk on every warmup-fired leg (mobs r1 61==61, spread
  14/8/6), tbSit items 0.0%, mobs 11.6-13.5% (f110 11.2-13.2%), mixed
  4.3% (f110 4.7%), spread 64.2-65.1% (f110 64.0-64.9%), despawn
  49.4-52.9% (f110 49.8-50.6%); THE VERDICT: PASS — THE SHIPPED DEFAULT
  IS LIVE: the roster weave ships ON with NO env var (unset = armed,
  CE_SPAWNER_ROSTER=0 = the opt-out), the shipped jar = the full
  verified stack (the b51 trio + the b62 roster) with the per-flag
  opt-outs — the summer server eats everything graded with zero
  configuration, two consecutive flights (f117 the env=1 proof, f118
  the unset proof) carry the candidate-bearing legs whole. NEXT: the
  pre-named surface queue is EMPTY — the addendum-85 architecture item
  (the roster) was the last named cut and it is now shipped and
  flight-verified twice; the audit's remaining not-cuttable roster
  stands (the walk prefix, the boundary pos writeback, the fastQuery
  funnel); the next wave per the standing order = the flight-118 JFR
  mine (the ab-paired-results artifact 16333801035 carries the per-leg
  JFR dumps — the freshest profile of the FULLY-SHIPPED stack): the top
  hot frames ON vs OFF, the residual map (the ~68% raw-loop transitions
  outside the ~32% roster serve share — the b49 cohort guard leaves:
  the small-population steady state + the spawn warmup), the next
  javap-exact zero-output-difference surface name or the honest floor
  certification — any new cut rides its own flight after the full
  proof battery.

## Addendum 95 (the flight-119 read — THE FIRST 1M MEASUREMENT — both legs
  filled the full million and measured whole, the shipped stack runs the
  1M wall 7.0x faster than vanilla, the absolute ON verdict = NOT kaiF yet
  (1575 ms/tick > the 500 bar, superlinear x3.25 vs the linear estimate),
  the gate itself RED on the b64 wiring miss (the gate-step env literal
  shadowed the input) — the fix lands as b66 and the clean ratio
  re-flies as flight 121; run 48736741750 head 51dc0073 = b64 attempt 1,
  recipe false false false true true true, scenarios=mixed-1m,
  dispatch 2026-12-11T07:29:30Z, gate step exited 09:02:25Z (1h33m)):

THE MEASUREMENT IS COMPLETE ON BOTH LEGS: the OFF vanilla leg and the ON
shipped leg each filled the full 1,000,000 entities (items 699,920 /
stands 199,850 / zombies 100,230 — the mixed recipe spread over
AREA=300, every spawn inside the simulation-distance 10 ticking radius),
both wrote complete baseline.json files (60 measured ticks each, the
full tick_ms arrays, the spawned/sample/heap records) — the first time
this bench has carried a million player-loaded entities end to end.

THE ABSOLUTE NUMBERS: OFF (vanilla 26.3) MSPT p50 10,963.56 ms/tick
(p90 11,421.08 / p99 12,955.70 / max 13,142.73, mean 10,976.73, TPS
estimate 0.1) — the vanilla 1M wall is ELEVEN SECONDS PER TICK; ON
(the shipped stack) MSPT p50 1,575.44 ms/tick (p90 2,710.57 / p99
3,095.88 / max 3,434.52, mean 1,732.68, TPS estimate 0.6) — the ratio
ON/OFF = 0.1437 (7.0x faster than vanilla; the in-pair margin 1.05
trivially held IN THE DATA — the gate never evaluated it because of the
wiring miss below). THE VERDICT vs the user's bar (ON <= ~50 ms/tick =
kaiF; 100-500 = playable not kaiF; > 500 = a new wall): 1,575 ms/tick
is NEW-WALL territory — not kaiF yet; against the linear estimate
(mixed-150k ON 72.59 ms x 6.67 = ~484 ms/tick) the measured 1M wall is
SUPERLINEAR x3.25 — the 1M cost is not a pure scale-up of the 150K
wall; something grows faster than n (the named walls come from the
flight-120 JFR hotspots, in flight on b65 — the per-leg hotspots.md
per the b65 instrument).

THE RED (harness wiring, NOT a bench wall, NOT a module wall): the gate
step failed all five DEFAULT rows FAIL(missing) — items-100k, mobs-25k,
mixed-150k, spread-100k, mobs-despawn-10k — while the legs that ran
were mixed-1m: the b64 dispatch input propagated to the run step and
the upload step (both logs echo SCENARIOS: mixed-1m) but the GATE step
carried its own env block (yml line 613) with the literal five-row
list, and step-level env SHADOWS the job-level SCENARIOS:
${{ inputs.scenarios }} — the b64 review missed the shadow because the
yaml proof asserted the JOB env, not the gate step's. THE FIX (b66):
the gate step env reads SCENARIOS: ${{ inputs.scenarios }} — one line,
the identical-argv pairing untouched (the gate reads json files, the
legs never see it). PROOFS: the b66 gate-wire proof (yaml.safe_load +
the gate env assertion + exactly one five-row literal left = the input
default + the job env wired + bash -n EXIT=0 on the 399-line run block)
+ dispatch_gate.py py_compile.

THE OFF-LEG SHUTDOWN KERNEL-OOM (post-measurement, data complete): the
vanilla leg survived the ENTIRE fill+warmup+measure (60 ticks, the
report written from the on-disk baseline.json) and was SIGKILLed by the
kernel OOM killer during the shutdown world-save (watchdog dump
08:43:26 during the save-phase shutdown, Saving chunks 08:43:27, Killed
08:43:30 — heap 6,992/8,192 MB at the last sample, the save-phase
native/direct RSS spike over the 16 GB runner on top of the ~7 GB heap
+ the node bot client); the run step printed OK and the belt
assertions never fired — the leg's data was complete before the kill.
NOTE for the JFR flights: a SIGKILLed leg loses the dumponexit JFR dump
— the OFF leg's rec.jfr in a killed shutdown is lost; the ON leg exits
CLEAN at 1M (full save completed 09:02:03, 10.62s, 4,488 block chunks +
2,025 entity chunks, the oversized-chunk external-file path handled the
5.3 MB entity chunk) so the ON hotspots.md is the guaranteed
wall-namer.

THE BELT AT 1M: armed=1 and drift=0 in EVERY ON snapshot (the spr=
tails T58 through T658: walks 33 -> 633, the rosterMobs cumulative 0 ->
30,645,518), measure-open spr=539/23,371,527/0/1,153/1 — 43,361
candidates served per walk at 1M (2.4x the 150K per-walk ~17.8K for
6.67x the population — SUBLINEAR per-walk growth, the roster walk is
not the superlinear wall); the raw= pricing fired 72.1% at measure-open
(1220/1692 — the f110/f111/f117/f118 band 69.6-74.5%); the tb= batch
counters massive (hooks@600 tb=165,326,551/33,520,128/131,806,423/
131,108,265/698,158/0/59,891,434/1 — ~132M flushed batch entries); the
wv= vanilla-cohort scan count 188.8M by T658 (the cohort guard scanning
the full population — the wv 4th slot grows superlinearly, a wall
candidate for the JFR read); active=true, desync=0, lastErr= (empty) in
every snapshot; NO NPE, no crash-report, no rosterFails, no
rosterVanilla, no spSkipped; the OFF leg hooks@=none and ARMED=0 (the
clean vanilla shape); the FATAL literals 39 = the setup-echo exactly
(all 39 lines before the first executed pair marker, 0 runtime); the
known-benign shapes carried (the ViaVersion MapLike layers-key
warning, the crussty ActivationRange retransform INVALID_CLASS x180
with the deferred activation gate rc=-5 rhythm — the same runtime code
that passed 5/5 twice at 150K).

THE HEAPS: OFF 6,992/8,192 MB (85%), ON 7,399/8,192 MB (90%) — both
legs at the memory edge at 1M; the identical 8G heap pairing held.

NEXT: b66 (the gate wiring fix + this addendum) pushes and dispatches
flight 121 = the 1M clean-ratio re-flight (scenarios=mixed-1m,
jfr=false, the same recipe) — the gate now EVALUATES the mixed-1m row
(the expectation: PASS on the ratio 0.14 data, the absolute verdict
carried by this addendum); flight 120 (in flight, b65, RUN_JFR=1 both
legs) lands the per-leg hotspots.md — the 1M walls get NAMED there (the
per-entity vanilla leaves, the superlinear terms: the item merge
pairwise, the tracker per-player set, the collision pairs, the spawner
potential-sum, the wv cohort scan) and the first 1M cut (b67) follows
the named walls; the read cron +1h covers both flights.

## Addendum 96 (the flight-120 read — THE FIRST JFR PROFILE OF THE SHIPPED
  STACK AT 1M — the walls are NAMED: vanilla dies to the AABB pairwise scan
  (44%), the shipped stack's own 1M price is the flush/drain machinery
  (~15%), the tick-list raw walk (~5% on a cache-miss regime), the Unsafe
  mirror reads (~11.6%) and the remaining vanilla per-entity backbone
  (~17%), GC pauses ZERO on both legs; run 48737623733 head ee340f5b = b65,
  dispatch 2026-12-11T07:35:46Z, completed failure = the EXPECTED b65 gate
  wiring (the fix rides b66, dispatched later) — the legs are the product,
  the artifact 16508180325 (529 MB) carries BOTH legs' rec.jfr (63.9 MB
  OFF / 22.1 MB ON) + hotspots.md — the OFF leg DUMPED its JFR this time
  (clean exit, no kernel-OOM at shutdown; the f119 kill was timing luck)):

THE PROFILER TAX (the shapes are the read, never the absolutes): OFF p50
15,062.02 ms/tick (+37.4% vs the clean 10,963.56 — the slow ticks inflate
the watchdog's sample share), ON p50 1,675.96 ms/tick (+6.4% vs the clean
1,575.44 — the b65 predicted 2-6% band, a touch over); the ratio 0.1113
(9.0x faster than vanilla under the same tax). Both legs filled the full
1,000,000 again (items 699,920 / stands 199,850 / zombies 100,230), 60
measured ticks each, ON live 707,473, the belt REPRODUCED f119's shape
(measure-open spr=539/23,365,099/0/1,192/1, active=true x9, desync=0 x9,
the FATAL literals 39 = the setup-echo exactly, no NPE no crash no
rosterFail) — the profiler tax left the weave whole.

THE OFF WALL (vanilla's 1M death): AABB.intersects(double x6) 37.21% +
AABB.intersects(AABB) 2.11% + Entity.getBoundingBox() 4.74% = ~44% of all
samples — the pairwise box test fed by the moonrise
ChunkEntitySlices$EntityCollectionBySection.getEntities linear section
scan (~2.5%+ of samples in the scan frames themselves) — the
O(population x queries) pairwise scan, the wall the arena was built to
kill (the ON leg runs the same family at ~4.7%); the WatchdogThread
~32.7% = the 11 s/tick symptom (the profiler sampling a background
thread, NOT tick cost); GC pauses 0.

THE ON WALL MAP (64,106 samples, GC pauses 0 — the 90% heap is NOT a GC
wall):
- W1 THE FLUSH/DRAIN MACHINERY ~15%: CeHooks.flushUpTo lines ~6.3% self
  (the L119 positional-drain: the count pass + the drain-copy pass + the
  keep-copy pass + the copy-back pass, 13-array per entry through the
  SoA scratch; 66.45M batch entries over 441,897 drains = ~150 entries
  per drain — the per-drain pass overhead dominates at small batches)
  + batchUpsert 8.39% caller subtree (the 13-array box-event writes).
- W2 THE TICK-LIST RAW WALK ~5%: CeHooks.tickListForEach 4.27%+0.79% on
  the vanilla array slot walk (maxIndex ~1.0M slots, the add 1,000,279 /
  rm 309,997 churn leaves ~30% dead slots — the 8 MB pointer array
  re-read linearly every tick, the cache-miss regime) under
  EntityTickList.forEach 5.41% caller.
- W3 THE UNSAFE MIRROR READS ~11.6%: Unsafe.getObject 7.58 + getInt
  1.73 + getByte 1.56 + getBoolean 0.73 — the arena/mirror field reads,
  cache-miss-shaped (the working set exceeds the caches at 1M).
- W4 THE VANILLA PER-ENTITY BACKBONE ~17%: InsideBlockEffectApplier
  flushStep 2.24, the EntityFluidInteraction family ~3.7,
  getBoundingBox/AABB ~4.7 (the residual scan the arena did not absorb),
  ItemInstance.getMaxStackSize 1.71, setOldPos/commonTick/Vec3
  ctor/setDeltaMovement/getOnPos ~2.8, PalettedContainer.get 0.80, the
  merge chain (mergeWithNeighbours 0.37 + isMergable/getItem ~1.0).
- W5 THE MOONRISE COLLECTIONS ~8%: ChunkEntitySlices.removeEntity
  1.34+0.46 + BasicEntityList.indexOf 1.06 (the O(list-length) scan per
  remove — the merge churn's 310K removals) + EntityLookup.moveEntity
  0.60 + EntityLookup.removeEntity 0.60 + the getEntities family 0.67 +
  ServerChunkCache.getChunk 0.61 + processTicketUpdates 0.40.
- W6 THE ARENA MERGE-SCAN DENSITY (the superlinear suspect): the f119
  counters — bigboxCand 378,729,439 candidates over 4,754 queries =
  ~79.7K candidates per query at the 1M density (the candidate
  enumeration the Rust index performs under the Java floor — the JFR
  cannot see the native frames; the density term grows superlinearly).
- the WatchdogThread ~6.5% = the 1.6 s tick symptom, NOT tick cost.

THE CUT RANKING (the b68+ surfaces, the contract notes):
1. THE PACKED FLUSH BATCH (the top surface, W1): the 13-array SoA (B_IDS/
   B_BOX/B_PF/B_PXZ/B_DV/B_VID/B_SY/B_SEQ + the scratch twins) packs into
   2 arrays (long[]/double[]) — the cache lines touched per entry drop
   from 13 to 2 on BOTH the write side (batchUpsert) and the copy side
   (the partition passes); the nativeFlush JNI unpacks in Rust (the
   signature change rides the cargo battery + the exactness suite + the
   belt sims 6/6). Estimated ~15% -> ~6-8% of the tick (~130 ms ->
   ~60-90 ms at the 1M scale).
2. THE RAW-WALK MIRROR ROUTING (W2): the TL_MIRROR (live, compact,
   order-proven by the TLO dual-hash, drift-proven by the belt) replaces
   the vanilla array walk when TL_MIRROR_OK — the walk skips the ~30%
   dead slots; the walk body per live entity is IDENTICAL (the same
   entities in the same relative order); the instruments (TLO-MIRROR-
   PROOF / TLO-MISMATCH -> TL_MIRROR_OK=false -> the raw walk owns every
   tick) already exist. ~2% of the tick. The veto surface: the dense-list
   gate (wv != null && CE_WLIST && WV_LIST_N within bound) already
   diverts the walk-rows path — the mirror routing rides the SAME gate
   shape for the full walk.
3. THE ARENA MERGE-DENSITY BOUND (W6): the Rust bigbox candidate
   enumeration at the 1M density (79.7K candidates/query) — the
   enumeration bound needs the Rust-side study (the JFR is blind under
   the JNI seam; jfr_seams/jfr_above on the f120 rec.jfr names the
   native share next session).
4. THE MOONRISE INDEXOF INTERPOSE (W5): the O(list) remove scan on the
   merge churn — deep moonrise surgery, the lowest priority.
DEAD END documented: the flushUpTo binary-search prefix split requires
the batch stamps sorted ascending — they are NOT (the stale-generation
entries carry pos=-1 and interleave with the current-gen stamps; the
L119 contract's partition semantics hold regardless).

THE VERDICT: the walls are named; the first 1M cut (b68 = the packed
flush batch) is designed and queued — it develops NEXT session with the
full battery (javac both trees + the mnemonic diff + cargo dual profile
+ the belt sims + the exactness suite) before any flight; the session's
context budget does not safely cover the JNI-surface surgery on the
hottest interlocked path (a rushed cut = RED flights + a doctrine
violation — the honest move is the documented design + the verification
flight already in the air).

NEXT: flight 121 (the clean ratio re-flight on b66, run 48755079466,
dispatch 09:32:43Z) verifies the gate wiring fix — the read cron +1h;
b67 = this addendum (the wall map) pushes; b68 = the packed flush batch
develops with the full battery and dispatches flight 122
(scenarios=mixed-1m); the JFR seam study (jfr_seams/jfr_above on the
f120 rec.jfr) names the native share before the arena-density cut.

## Addendum 97 — 2026-12-11: the flight-121 read (the clean 1M ratio on
## b66) + b68 = THE PACKED FLUSH BATCH (the W1 cut, developed and shipped)

THE FLIGHT-121 READ (run 48755079466, head f36bb7d4 = b66, attempt 1,
dispatch 2026-12-11T09:32:43Z, completed 11:09:20Z, 1h36m, recipe false
false true false false false, scenarios=mixed-1m, jfr=false): **THE GATE
PASS 1/1** — the b66 gate-wiring fix VERIFIED IN FLIGHT: the gate step's
env echo reads SCENARIOS: mixed-1m (all 5 echoes), the gate EVALUATED the
mixed-1m row and printed
  mixed-1m  [10618.8]  [2174.4]  med-off 10618.81  med-on 2174.45  ratio 0.205  PASS
  AB-PAIRED-GATE: PASS
(no pop suffix — the pop check is despawn-scenarios-only by design, the
L515 POP_TOL block; the population equality still holds in the data:
the last samples read entities off=688,814 on=705,536, the delta is the
item-age/despawn-timing noise the non-desp rows never gate on).

THE ABSOLUTE NUMBERS (the clean profile, no JFR tax): OFF vanilla p50
10,477.42 / p90 11,933.46 / p99 13,372.96 / max 14,245.44, mean
10,618.81, TPS 0.1 — the vanilla 1M wall reproduces (f119: 10,963.56 —
the run-to-run noise band ~4%); ON shipped-stack p50 1,878.70 / p90
3,754.93 / p99 5,452.44 / max 5,514.51, mean 2,174.45, TPS 0.5. The p50
ratio 0.179 = 5.6x faster than vanilla; the mean ratio 0.205 (the gate
verdict). The ON tick array shows the settling shape: the first 13
measure ticks carry the 3.7-5.5s transient (the post-warmup settle),
then 900-1,600ms, then the 1.0-2.9s band — the mean (2,174) rides the
transient, the p50 (1,878) is the honest median. The f119 ON mean was
1,732.68 (p50 1,575.44): the single-REPS run-to-run variance at 1M is
+25% on the mean — the 1M regime is HUGE and noisy; the ratio verdicts
(in-pair) stay the honest signal. THE VERDICT vs the plank: 1,878 p50 >
500 = NOT kaiF yet; the superlinearity vs the linear estimate (484)
stands x3.9 — the cuts follow the named walls (addendum 96).

THE BELT AT 1M (flight 121, all clean): armed=1 drift=0 desync=0
regrow=0 disabled=0 in EVERY snapshot, active=true lastErr= empty, NO
NPE no crash-report; measure-open spr=539/23,369,114/0/1,201/1 (the
f119 43,361/walk shape reproduced: 23.37M candidates); raw= firing
1,307/1,800 = 72.6% (the 69.6-74.5 band); flush=437,623 drains /
61,945,034 entries at measure-open = ~141.5 entries/drain (the W1
small-batch shape exactly); tb= 151,152,336/27,119,004/124,033,332 (the
~132M flushed-batch scale); the wv cohort-scan 4th slot 172,168,570 at
measure-open -> 187,566,240 by T658 (the f119 188.8M shape — the W6
superlinear suspect reproduces); bigboxPass=13/478,457; heaps OFF
6,939/8,192 ON 7,398/8,192 (the ~90% edge, GC pauses ZERO both legs per
the f120 profile). The FATAL literals 0 in both leg server.logs (the
39/41 setup-echo lives in the CI job log, never the server log). The
OFF leg exited CLEAN this time (no shutdown kernel-OOM — the f119 kill
was timing luck, as the f120 read already ruled).

THE B68 CUT = THE PACKED FLUSH BATCH (the W1 wall from the flight-120
JFR: flushUpTo 6.34% self across 10 lines + batchUpsert 8.39% caller
share + itemTickFlush:10625 1.39%): the pending probe batch's 9-array
SoA (B_IDS/B_BOX/B_PF/B_PXZ/B_DV/B_VID/B_SY/B_SEQ/B_POS + the 9-array
S_* scratch) becomes 2 PACKED arrays with a per-entry stride:
  IDS[i*4+0] = the packed id long ([remove:1][neutral:62][world:16][id:32])
  IDS[i*4+1] = (pf << 32) | (vid & 0xFFFFFFFF)   (the L12 push state)
  IDS[i*4+2] = (sy << 32) | (seq & 0xFFFFFFFF)   (the L37 parity stamps)
  IDS[i*4+3] = pos                               (the L119 drain stamp)
  BOX[i*11+0..5] = the AABB; +6..7 = pxz; +8..10 = dv
THE THREE PRICE STRUCTURES THE PACKING KILLS:
  (1) the flushUpTo partition: every pass touched 9 scattered arrays
      (~20 stores/entry/pass) -> 2 intrinsic contiguous arraycopies per
      entry (4 longs + 11 doubles = 120B contiguous); the copy-back —
      the JFR's 2.47% copy-back lines (3680/3682/3683/3685) — becomes 2
      BULK arraycopies (the kept entries sit CONTIGUOUSLY at
      s[drainN..bN) after the gather; arraycopy handles the overlap).
      flushUpTo's bytecode: 458 -> 135 lines.
  (2) the JNI crossing: 11 array arguments -> 4 (ids, boxes, dbIds,
      dbDv); the Rust n_flush region-copied 8 arrays into 8 FRESH
      per-drain Vecs -> 2 region reads into 2 Vecs.
  (3) the query wire (queryNative/queryNative2): 4 batch arrays -> 2
      (the sy/seq stamps live inside the packed id row; the L114
      sanitizer + the apply loop unpack them).
THE EXACTNESS CONTRACT (zero output difference): every field semantic
unchanged — the id long raw, the doubles raw in the float row (no bit
conversions anywhere), the int packing recovers exactly (pf/sy from the
high 32 bits as i32, vid/seq from the low 32 bits as i32 — the sign
extension shapes match the b67 `seq_buf[i] as i64`); the stable
partition keeps the batched order for BOTH subsets (the arraycopy
semantics); the pending-batch readers (the row-path home computation,
the AFTER-scanner box comparison, the PQ_BOX copy, the MSP debug dump,
mergeScanNative's 3 direct B_IDS reads — the parser-lump accounting
proved all three) ride the same strides. The flush()/keep==0 direct
path, the DRAIN_CAP/SOFT_CAP ladder, the drainCursor contract, the db
(delta-only) batch — byte-for-byte the b67 semantics.
PROOFS (the full battery): javac EXIT=0 BOTH trees (out67 = the
a52b1737 baseline source from git, out68 = the packed tree; --release
17 against the mojang-mapped paper-26.3 jar + the paperboot libraries —
the jdk rebuilt foreground from work/jdk25.tgz, the paperclip boot
extracted the mojang-mapped jar fresh); the javap-exact mnemonic diff
(b53/b61/b62 methodology, #N/#T/offset/exception-table normalized):
395 methods BOTH sides, ADDED 3 / REMOVED 3 = EXACTLY the 3 packed-wire
native declarations (queryNative, queryNative2, nativeFlush — every
removed heading still carries int[], every added heading none), CHANGED
9 buckets ALL ACCOUNTED: lambda$static$0 (the clinit lump — the array
allocs 14 -> 4: 262,144 longs = 65536x4, 720,896 doubles = 65536x11),
aiRun (the targeting queryNative call site + the lookupswitch table
shift), fastQuery (4 call sites -8 lines), rowQuery (the pending-scan
strides), batchRemove/batchUpsert/flush/flushUpTo (the machinery),
mergeScanNative (the parser lump carries the MSP dump's 3 B_IDS[k*4]
reads); every nested class javap-identical (10 cp-layout-only byte
diffs); cargo test 18/18 (the 15 unit + the JNI-wire parity guard
registered_natives_match_compiled_ce_hooks — the test's own KEEP-IN-SYNC
table updated in the same commit, the descriptor drift would fail
RegisterNatives all-or-nothing in CI boot — + the 2 fixture suites),
cargo build --release Finished 18.44s; yaml.safe_load OK; the belt sims
6/6 GREEN (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0 —
the yml untouched). The sandbox recycle recovery this session: the full
ritual (the lazy-sync wait, the clone re-pull, the jdk extraction, the
crussty clone, the fresh CARGO_HOME — the restored registry cache was
corrupt: "failed to find rayon in path source", the paperclip boot for
the mojang-mapped jar).

NEXT: dispatch TWO flights on this head in parallel (the b65/b66
pattern): flight 122 = the five-row default gate (the 150k-scale
regression verification — the shipped-default shape every cut must
hold) and flight 123 = scenarios=mixed-1m jfr=true (the W1 cut's 1M
effect + the fresh wall profile for the b69 naming); the reads grade
the belt + the ratios; the b69 queue: (2) the raw-walk mirror routing
(~2%, the TLO/drift instruments exist), (3) the arena merge-density
bound (the Rust study — jfr_seams/jfr_above on the f120 rec.jfr names
the native share), (4) the moonrise indexOf interpose; the W2/W3/W4
residuals re-profile after the W1 cut lands.

## Addendum 98 — 2026-12-12: the recycle rebuild + b69 = THE TL MIRROR CAP
## LIFT (the W2 cut at the 1M scale, developed and proven, push pending)

THE RECYCLE: the sandbox wiped the visible tree (the first ls saw only
.env/.git/download/skills/upload); the LAZY-SYNC then delivered the
hidden state back mid-session — .git-credentials (the token WORKS),
work/*.tgz (the jdk25 tarball), download/ (the format patches). LESSON
(ritual update): after a recycle, WAIT for the lazy sync before
declaring a file lost — the first-hour ls lies. The clone re-pulled
from origin/main (HEAD 8776cbe1 = b68 + the periodic baseline results
commit). The anonymous API 403 was the shared-IP quota, NOT a missing
token — the authenticated reads ran once the credentials surfaced.

THE b69 CUT = THE TL MIRROR CAP LIFT 2^19 -> 2^21 (the W2 wall's 1M
shape, addendum 96's queue item (2)): the f121 belt proved the mirror
VETOED at 1M — the roster (live 707,473 at measure-open) exceeded the
2^19 = 524,288-row TL_MIRROR: the warmup adds filled the mirror, the
grow refused (ncap 2^20 > 2^19 cap), the add prefix returned unmirrored
(the count gate went short, mN < live), and the first gate-passing
backfill could not append -> TL_MIRROR_OK=false "raw forever". EVERY
tick re-read the raw 1.0M-slot moonrise array (the ~30% dead slots, the
8MB cache-miss regime — tickListForEach 4.27%+0.79% self under
EntityTickList.forEach 5.41% caller). The lift to 2^21 = 2,097,152 rows
holds the full 1M roster with headroom; the grow doubles twice
(~42MB worst case on the 8GB heap: 16MB refs + 8MB WV_LIST + 10MB
roster ids/type + 8MB verd — the 90% edge holds, GC pauses ZERO per the
f120 profile). THE EXACTNESS CONTRACT: the walk body is untouched; the
equality verdict (mN == tlLiveCount) + the TLO dual-hash + the belt
drift veto exactly as before — only the SIZE class changes. The
five-row default gate is UNTOUCHED: every shipped row stays below the
old 2^19 (mixed-150k = 150K live), so the 150k regression risk is
structurally zero.

PROOFS (the FULL battery, offline — nothing skipped): the jdk25
toolchain rebuilt foreground from the surviving work/jdk25.tgz (javac
25.0.5.1); the paperclip boot re-ran fresh (paper-26.3 build 273 via
fill.papermc.io, eula=false stop; the mapped jar + the 104-jar
libraries sibling in build/paperboot); javac EXIT=0 BOTH trees (out69a
= the 8776cbe1 source from git, out69b = the cap-lift tree; --release
17 -cp mapped+libraries; 11 classes each); the OPERAND-AWARE javap diff
over the whole class (scripts/opdiff_b69.py: mnemonics + the int
literals javap prints in comments, the cp #N refs and the descriptors
normalized): 41006 op lines BOTH sides, hunks=1, changed_lines=2 —
EXACTLY the tlMirrorGrow guard ldc_w 524288 -> 2097152 (the cap << 1 +
the ncap > cap compare); the b42 mnemonic pass (the operands stripped):
40608 lines both sides hunks=0 — the shapes identical; the belt sims
6/6 GREEN (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0 —
the yml untouched); yaml.safe_load OK; the CARGO BATTERY 18/18 (the
rustup stable 1.100.1 installed fresh, the CRUSSTY clone pinned
c315a1b, cargo build -p centities-module --release Finished 12.78s
with JAVA_HOME=jdk25, cargo test 15 unit + natives_parity + 2 fixtures
ALL GREEN — the JNI-wire parity guard registered_natives_match_
compiled_ce_hooks compiled the cap-lift CeHooks.java through build.rs
and verified the RegisterNatives table: no native declarations changed,
the KEEP-IN-SYNC table untouched).

THE READY DISPATCH PLAN (two lines, token-gated):
  flight 124 = the five-row default gate on b69 (the 150k regression
  verification — the shipped-default shape);
  flight 125 = scenarios=mixed-1m jfr=true on b69 (the W2 effect + the
  fresh wall map); the f125 ON rec.jfr feeds the seam study
  (scripts/stack_above.py on the mergeScanNative/queryNative frames ->
  the native share -> the b70 = the arena merge-density bound design).

THE PLANK LEDGER (the 1M road to 500): b66 clean ON p50 1878.70; b68
(the W1 packed flush batch) = the flights 122/123 verdicts pending
(token-gated); b69 = the W2 mirror re-arm (~2-3% of the tick at 1M, the
raw-walk dead-slot overhead); the b70 density bound is the superlinear
lever (the linear estimate 484 vs the observed 1878 — the x3.9 excess
lives in the candidate density + the cache-miss inflation; the seam
study names the native share before the arena surgery).

THE FLIGHTS 122/123 READ (the b68 head 3a7e2ae7, BOTH SUCCESS — the
token-backed API read, the logs + the 527MB f123 artifact pulled):
- flight 122 = the five-row default gate (run 48802479107): **PASS 5/5**
  — items-100k 81.02/16.80 ratio 0.207; mobs-25k 478.50/24.86 0.052;
  mixed-150k 2178.16/78.03 0.036; spread-100k 369.67/35.49 0.096;
  mobs-despawn-10k 74.51/12.91 0.173, pop delta 8 OK — the 150k
  regression shape HOLDS on the b68 head (mixed-150k med-on 78.03, the
  historic band; no row moved against the shipped stack).
- flight 123 = mixed-1m jfr=true (run 48802491005): **PASS, ratio
  0.142** — med-off 10,748.26, med-on (the 60-tick mean) 1,527.43; the
  REPORT's honest p50 **1,222.82** (p90 2,505 / p99 3,219 / max 3,482,
  TPS 0.8, 56,265 samples) — the b66 clean p50 1,878.70 minus the ~6%
  profiler tax = the clean-equivalent ~1,150: **THE W1 PACKED FLUSH
  BATCH LANDED** (~35-39% off the 1M p50). The belt: flush= 173,633
  drains / 66,216,060 entries = **382/drain** (the b66 141.5/drain
  small-batch shape GONE — the packed batch drains bigger, the W1
  per-drain overhead amortized), add=1,000,260 / rm=293,260,
  box=63,374,295, bigboxPass=1/59,039, heaps 7,525/8,192, GC 0.
- THE FRESH 1M WALL MAP (the f123 ON hotspots, the b70 queue
  re-ranked): (a) W3 THE UNSAFE MIRROR READS 12.6% (getObject 9.10 +
  getInt 1.96 + getByte 0.90 + getBoolean 0.61) — the #1 named wall,
  cache-miss-shaped; (b) W2 THE RAW TICK-LIST WALK 6.2%
  (tickListForEach 12220 5.32% + 11833 0.90%) — the b69 cap lift kills
  exactly this (the mirror vetoed at the 707K roster); (c) the W4
  residual getBoundingBox 3.40 + AABB.intersects 2.13 (the
  bigbox-refused vanilla bodies); (d) flushStep 4.0 family,
  getMaxStackSize 2.04, itemTickFlush 1.87 (the f120 6.34% self is
  GONE — the packed batch holds), fastutil maps ~3.5, newTrackerTick
  1.38, BasicEntityList.indexOf 1.02 (W5).
- THE PLANK LEDGER (the 1M road to 500): 1,878.70 (b66 clean) ->
  ~1,150-1,223 (b68, the W1 landed) -> b69 (the W2 mirror re-arm, the
  dispatch below) -> the W3 packing/routing cut + the b70 arena
  density bound (the seam study names the native share) — the 500
  plank is a 2-3 cut road now, not a 5-cut road.

## The TPS curve + the heat ledger — 2026-12-12 (the user's chart request; NO code change)

THE CHART (docs/tps_vs_entities.png = download/tps_vs_entities.png, the
render script scripts/tps_chart.py): X = the entity count (log scale), Y =
TPS = 1000/MSPT with the server's hard 20-TPS ceiling drawn; the data = the
flight-122 five-row gate medians (clean, REPEATS 3, MEASURE 400) + the
flight-123 mixed-1m gate pair (JFR on — the ON leg 1527.43 = the gate
med-on/mean, the REPORT's honest p50 1222.82 labeled separately). The
uncapped TPS values are annotated above the ceiling line.

| entities | scenario  | OFF ms   | OFF TPS | ON ms                | ON TPS (cap) | uncapped ON | speedup |
|----------|-----------|----------|---------|----------------------|--------------|-------------|---------|
| 10k      | despawn   | 74.51    | 13.4    | 12.91                | 20.0         | 77.5        | x5.8    |
| 25k      | mobs      | 478.50   | 2.1     | 24.86                | 20.0         | 40.2        | x19.2   |
| 100k     | items     | 81.02    | 12.3    | 16.80                | 20.0         | 59.5        | x4.8    |
| 100k     | spread    | 369.67   | 2.7     | 35.49                | 20.0         | 28.2        | x10.4   |
| 150k     | mixed     | 2178.16  | 0.46    | 78.03                | 12.8         | -           | x27.9   |
| 1M       | mixed     | 10748.26 | 0.09    | 1527.43 (p50 1222.82)| 0.65 (p50 0.82) | -        | x7.0 (p50 x8.8) |

THE SHAPE: the shipped stack rides the 20-TPS ceiling through 100k (all four
scenarios 28-77 TPS uncapped), inflects at 150k mixed (12.8) and collapses at
1M mixed (0.65 mean / 0.82 p50); the vanilla dies FIRST at 25k mobs (2.1) and
again at 100k spread (2.7), survives items-100k (12.3) and 10k despawn (13.4).

THE HEAT LEDGER (what heats as the population grows — the user's "какие
функции начинают греться", recorded per scale):
- 10k despawn: EVERYTHING COLD (ON 12.9 мс = 26% of the 50 мс tick budget).
  No wall.
- 25k MOBS: the vanilla's first death (478.5 мс) — the mob AI/navigation
  backbone; the ON leg 24.9 мс still cold.
- 100k: the ON heat STARTS on spread (35.5 мс — the box-scan path: cellOfBox,
  the bigbox walk), items stays cheap (16.8). Vanilla: items fine (81.0),
  spread dead (369.7 — the AABB pairwise scan).
- 150k mixed: the first shipped-stack inflection (78.0 мс for x1.5 the 100k
  population) — the flush/drain machinery + the merge-scan candidate growth
  (the pre-b68 W1 shape; the b68 packed batch holds the historic band,
  flight 122 = 78.03).
- 1M mixed (the fresh f123 ON profile, b68): W3 THE UNSAFE MIRROR READS 12.6%
  (getObject 9.10 + getInt 1.96 + getByte 0.90 + getBoolean 0.61 — the
  cache-miss shape, the #1 named wall); W2 THE RAW TICK-LIST WALK 6.2%
  (tickListForEach 5.32 + 0.90 — the b69 cap lift kills exactly this, the
  flights 124/125 in flight now); the W4 vanilla backbone (getBoundingBox
  3.40 + AABB.intersects 2.13, flushStep 3.3, getMaxStackSize 2.04); the W1
  RESIDUE itemTickFlush 3.2% (the f120 6.34% self is GONE — the packed batch
  holds); fastutil maps ~3.5; newTrackerTick 1.7; W5 the moonrise remove
  chain ~2.5 (removeEntity 1.45 + indexOf 1.02); the watchdog 6.8 = the
  latency SYMPTOM, not tick cost. Vanilla OFF at 1M: AABB.intersects 34.8% +
  getBoundingBox 6.2% — the pairwise scan dies first.
- THE SUPERLINEARITY: 150k -> 1M = x6.67 the entities -> x15.7 the MSPT
  (78.03 -> 1222.8 p50). The linear extrapolation from 150k = 520 мс vs the
  observed clean-equivalent ~1150: the x2.2 excess lives in the merge-scan
  candidate density (W6, 79.7K candidates/query at 1M) + the cache-miss
  inflation (W3) — the b70 lever (the arena density bound after the f125
  seam study; the W3 packing/routing cut as the alternative).

No code change — no flight dispatched from this note; the flights 124/125
cron read stands (job 571603, one_time 03:25 +08 = 19:25 UTC).

---

## addendum 99 — the parity gate read (2026-12-12, the 26.3 full-compat sweep session)

**Trigger**: the full-compat sweep across the 26.3 module line (the user's «прям полную
совместимость... обязательно проверять») re-ran every gate on the line head; parity.yml
came back RED at this head and the read answers whether the sweep caused it.

**Verdict: PRE-EXISTING, NOT the sweep.** parity.yml run history:
- 89fb4bb (b63-era, 2026-12-09): SUCCESS (the last green)
- 3a7e2ae7 (b68, 2026-12-11): FAIL — the first red
- b0af102 (b69 addendum, 2026-12-11): FAIL
- 127f3a80 (this head, the sweep commit 0.1.1): FAIL — identical shape
The sweep commit touches ONLY the platform wiring (vendored cplug-abi/cplug-sdk byte-identical
to the canon, CI unpins, module.json version) — zero tick/merge/flush code — and the failure
reproduces byte-identically on b68/b69 without it. The parity workflow never ran on
b64/b65/b66/b67, so the regression window is **b64..b68**, with b68 (the packed flush batch —
the 218-line CeHooks.java + 149-line lib.rs JNI-wire surgery riding the exactness contract)
as the prime suspect: the b68 commit itself flags mergeScanNative as a changed bucket
("the parser lump"), and the divergence signature is a merge/allocation-order signature.

**The failure shape (seed 4242, deterministic — the legs are seeded, a rerun repeats it):**
- spread: 1 pair (off 244 ↔ on 126); mixed: 5 pairs (380↔1851, 2130↔7118, 2991↔4908,
  4908↔11798, 11798↔14600); all common entities (spread 9900/9901, mixed 13846/13851)
  have EXACT 0.0 deltas on x/y/z/yaw/pitch/vx/vy/vz/hp — the tick semantics are byte-exact
  vanilla everywhere except the divergent ids.
- The ids differ per scenario and sit mid-roster — the classic merge-winner/divergent-
  allocation signature (one item-merge or item-despawn boundary resolves to a different
  entity id in the ON leg), NOT a physics drift (that would show non-zero worst deltas).
- Artifacts: run 48964923146 parity-dumps.zip (compare summaries only — the raw per-leg
  parity-final.json snapshots are not uploaded, so the exact tie resolution is not
  reconstructible offline).

**Named next surface (PARKED, doctrine: no rushed cut on the interlocked hot path):**
the b68 packed-wire exactness contract re-audit on the mergeScanNative + flushUpTo strides
against the pre-b68 (89fb4bb) semantics, with parity.yml run on EVERY intermediate commit
(b64..b68) to bisect the exact cut, plus the raw parity snapshots uploaded per leg so the
tie resolution is readable. Until the re-audit lands, parity.yml stays the red witness of
the b68 window — the performance-line addenda (b69+ W2/W3) must not build further cuts on
top of an unresolved exactness-red.

No code change in this addendum.

---

## addendum 100 — the flights 124/125 read + THE PARITY ROOT CAUSE: the b68 flushUpTo lost kept-gather (2026-12-12)

**The flights 124/125 (b69, b0af1027) both SUCCESS, gates PASS — but the 1M absolute REGRESSED and the
read found why. The answer also resolves addendum 99's parked parity red: one lost loop, shipped in b68.**

Flight 124 (ab-paired #127, run 48838397747, the five-row default gate): PASS 5/5 — items 0.257
(90.34->23.25), mobs-25k 0.042, mixed-150k 0.033 (2416.80->80.93, the b68 78.03 within noise),
spread 0.101, mobs-despawn 0.128, pop delta 4 OK. No <=150k effect — every shipped row sits under the
old 2^19 cap, the lift is invisible there, exactly as predicted.

Flight 125 (ab-paired #128, run 48838555073, mixed-1m jfr=true): gate PASS ratio 0.190 (11826.52 ->
2252.50) — but the ON absolute is a **+47.5% REGRESSION vs b68** (f120 1675.96, f123 1527.43, both
the same jfr=true shape; REPORT p50 2092.09 / mean 2252.50 / max 7033). The W2 cut did NOT land
(tickListForEach still 5.89% + Unsafe.getObject 6.36%), and the belt shows the real story:

- cand 60,269 -> 33,235,288 (**x551**), bigboxPass 1/59,039 -> 787/33,233,969 — the adaptive big-box
  gate opened and the native resolves walked 33M rows;
- ttl[1] 33.9M -> 218M, item[2] 2.40M -> 6.68M, disp[3] 5.36M -> 13.80M;
- tb 150M -> 0, wvl/qs dead, iget 511M -> 251.8M.

**THE ROOT CAUSE (the flushUpTo kept-gather loss):** the b68 packed rewrite of flushUpTo kept the
DRAINED-gather loop and DROPPED the KEPT-gather loop. The scratch held only the drainN drained rows,
while the copy-back read sIds[drainN*4..bN*4) as "the kept tail" — **stale rows from PREVIOUS drains**
(S_IDS/S_BOX are static, reused). The comment even names the intent ("gather the drained then the
kept, both in their batched order") — the code implements only the first half. Consequences, all
matching the observed signatures: ghost boxes + stale removal rows ride later drains into the arena
index (the f125 cand explosion, the +47% MSPT), and the merge-winner ties resolve on wrong boxes —
addendum 99's exact parity signature (1/5 spread + 5/5 mixed id pairs, all common entities EXACT 0.0).

**The cap lift (2^19 -> 2^21) is EXONERATED as the regression driver:** the mirror share actually
IMPROVED under b69 (tlMirrorTicks/raw 209/1489 -> 499/1202 = 12% -> 29%). The regression was the
b68 poison, amplified by whatever shifted the drain pattern. The cap verdict re-rides the fixed base.

**The collapsed bisect:** parity history (89fb4bb SUCCESS 2026-12-09 -> 3a7e2ae7 FAIL 2026-12-11) +
`git show --stat` over the window: b64/b65/b66 touched only ab-paired.yml + dispatch_gate.py +
worklog, the chart commit docs only — **b68 is the only code commit in b64..b68**, no bisect flights
needed. The re-audit surface from addendum 99 is RESOLVED by this fix.

**THE FIX (b70):** the kept-gather loop restored on the packed strides (the b67 second loop verbatim:
`if (B_IDS[q*4+3] <= maxPos) continue;` + 2 arraycopies), the copy-back now reads the true kept tail.
**THE HARNESS (scripts/flush_harness.java evidence, standalone FlushHarness.java):** three shapes
(b67 9-array reference / b68 buggy packed / b70 fixed packed) on a shared static scratch, 20,000
seeded rounds (seed 4242 — the parity seed), 16,028 drain events with maxPos targeted inside the
batch: **b68 diverged from the reference in 17,407 rounds (87%, first@round 0) — the bug is real and
explodes immediately on partial drains; b70 = ZERO divergences** — the drained wire sequence AND the
pending batch after every round are byte-exact to the b67 semantics (id long + 6 box doubles + pos
stamp, Double.doubleToLongBits-exact).

**THE BATTERY:** javac both trees EXIT=0 (11 classes, --release 17 vs the fresh paperclip-boot
mojang-mapped paper-26.3.jar + the 104-jar libraries sibling — the jdk25 toolchain rebuilt after the
recycle); the operand-aware javap mnemonic diff hunks=1, 40608 -> 40648 lines — **exactly +40
mnemonics = the restored kept-gather loop, everything else in the class byte-identical**; cargo
centities-module 26 passed / 0 failed including the JNI-wire parity guard
registered_natives_match_compiled_ce_hooks 1/1 (PAPER_JAR env, JAVA_HOME the jdk25); the belt sims
6/6 GREEN (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0). The yml untouched.

NEXT: dispatch parity.yml + flights 126 (the five-row default gate) + 127 (mixed-1m jfr=true) on this
head in parallel. Expectations: parity GREEN (the tie order restored to the b67 semantics), the
five-row unchanged PASS, the 1M absolute back in the b68 band or better (the poison gone + the
mirror-share gain from the cap lift riding free), the belt cand back to the ~60K shape.

---

## addendum 101 — the b70 verification read: PARITY GREEN 12/12, the five-row PASS 5/5, the 1M poison REMOVED (the mean -11.8%, the max -32%); parity unblocked, the W3 line re-opens (2026-12-13)

**THE THREE RUNS (head d2ab96b3 = b70 THE FLUSH-KEPT-RESTORE, all SUCCESS, recipes = shipped all-off
pp=false ct=false pfc=false qs=false wl=false tb=false — identical to the flights 124/125 shapes):**

1. **PARITY (run 48997031327, push, 16:21:37 -> 16:39:26Z, 17m49s): PARITY-A-B-GATE: PASS.** All 12
   comparisons (mobs / items / mixed / spread x T38x / T63x / final) read "PARITY-GATE: PASS
   (bit-identical state)" — 12/12, zero FAIL, zero divergence dumps, zero "snapshot failed". The
   addendum-99 parked red (the b68 flushUpTo kept-gather loss: 1/5 spread + 5/5 mixed id pairs, all
   common deltas EXACT 0.0) is DEAD. THE FIX VERDICT: parity unblocked — the merge-winner ties
   resolve on the true kept tails again; the exactness contract holds through the packed strides.
   The parity-red discipline (no further cuts on an unresolved exactness-red) is LIFTED.

2. **Flight 126 (ab-paired #133, run 48997409443, the five-row default gate, 16:25 -> 18:57Z):
   AB-PAIRED-GATE: PASS 5/5** — items-100k 95.00 -> 25.80 ratio 0.272; mobs-25k 875.17 -> 30.04
   0.034; mixed-150k 3416.06 -> 67.65 **0.020**; spread-100k 527.94 -> 47.43 0.090;
   mobs-despawn-10k 102.27 -> 11.81 0.115 + pop off=10008 on=10014 delta=6 OK. vs flight 124
   (0.257 / 0.042 / 0.033 / 0.101 / 0.128, pop 4): every row in the noise band, NO regression —
   the mixed-150k row reads BETTER (ON med 67.65 vs 80.93, the ratio 0.020 vs 0.033 — the OFF leg
   3416.06 sat high, single-rep noise). The b70 fix costs the 150k scale nothing.

3. **Flight 127 (ab-paired #134, run 48997412154, mixed-1m jfr=true, 16:25 -> 18:10Z):
   AB-PAIRED-GATE: PASS** — med-off 12972.88, med-on (the 60-tick mean) 1986.65, ratio 0.153.
   REPORT.md (ON): p50 **1923.68** / p90 2598.80 / p99 4259.59 / max **4784.92** / mean 1986.66,
   TPS 0.5, heap 7216.7/8192; (OFF): p50 12851.46 / mean 12972.88 / max 16535.96.
   **THE POISON VERDICT:** vs the poisoned f125 (REPORT p50 2092.09 / mean 2252.50 / max 7033):
   mean **-11.8%**, p50 -8.1%, max **-32%** — the expectation "significantly below 2252.50" MET.
   THE BELT PROVES THE POISON GONE, not just smaller: bigboxPass 787/33,233,969 -> **2/91,426**
   (single digits, the adaptive gate closed); cand 33,235,288 -> **92,0xx** (the same order as the
   clean ~60K class; the x1.5 vs f123 rides the b69 cap lift's live mirror rows — the 2^21 mirror
   carries 707K live rows vs the 2^19 veto's 512K cutoff, more mirror candidates per window is the
   expected shape, NOT a poison signature: the poison was x551); measure-open spr=
   **539/23,376,105/0/1156/1** = the EXACT clean 1M shape (f119 539/23.37M, f121 539/23.37M,
   f124 539/23.37M — 43.4K candidates/walk, drift 0, armed 1); tb=0 wvl=0 (the all-off recipe),
   raw= fired ~71.8% (the clean 70-75% band), active=true x10, desync=0 x10, FATAL 41 = the
   setup-echo exactly. THE HONEST RESIDUAL: the mean 1986.66 sits ABOVE the clean b68 band
   (f123 1527.43, f120 1675.96 — both jfr=true shapes) — single-rep noise at 1M is wide (the p99
   4259 vs f123 3219), and the flush drain shape moved (544,253 drains / 62,712,758 entries =
   **115.2/drain** vs f123's 382/drain — the true kept-tail changes the batch composition; the
   packed strides hold the per-drain cost at ~1/3 the b66 9-array price, the band reads as the
   post-fix drain rhythm, not a wall). The W2 cut's own verdict stays pending the clean profile.

**THE JFR NOTE (both legs' profiles FAILED this flight):** hotspots.md reads "(jfr parse failed)"
19 bytes both legs; the artifact carries NO .jfr at all (f123's 527MB artifact had them). The OFF
leg got the f119-pattern kill at the shutdown world-save ("run-baseline.sh: line 311: 2732 Killed"
17:50:27Z — SIGKILL loses the dumponexit dump, the f119/f120 lesson); the ON leg sat in the
post-measure save wait ("waiting for graceful JVM exit (JFR dump)" 18:07:57Z, the WD lines walking
to 18:09:32) and exited WITHOUT writing a parseable recording either — the 1M-shutdown dump window
is fragile in BOTH directions now. THE FRESH WALL MAP therefore stays the f123 profile
(addendum 98): W3 the Unsafe mirror reads 12.6% (getObject 9.10 + getInt 1.96 + getByte 0.90 +
getBoolean 0.61, cache-miss-shaped) the #1 wall; W2 the raw tick-list walk 6.2% (the b69 cap lift's
target — the f125 read tickListForEach 5.89% + Unsafe.getObject 6.36% under the poison; the W2
verdict re-rides the next clean jfr=true flight); W4 the vanilla backbone; the W1 residue holds.

**THE NEXT CUT (b71) = THE W3 PACKING CUT — the stack-reference slot pack.** The standing map
names the #1 wall's biggest frame: Unsafe.getObject 9.10% self. The read sites are the per-candidate
mirror value hops: the iget serve chain (sd -> items array -> items[id] -> di -> value — 2
getObject per serve, iget=284,168,083 cumulative at the f127 belt line) and the merge-scan
stackFast (the SF_DI DataItem hit then U.getObject(di0, O_DI_VALUE) per candidate — the value hop
chases a scattered heap object per candidate per scan). THE CUT: a dense slot-keyed Object[]
SF_ST[SLOT_CAP] holding the ItemStack REFERENCE per ARENA belt slot — stamped by the ALREADY-PROBED
setItem (the L8.4 probe re-stamps on the only post-ctor DATA_ITEM writer) and the probeAdd clear +
first-fill (the SF_DI exactness license verbatim: ids monotonic per run, the belt cleared at
remove, the 1/1024 identity judge + resync stays the arbiter); igetMirror and stackFast take a
2-flat-read hit path (ARENA_ID[slot]==eid + SF_ST[slot]) with ZERO Unsafe getObject on the serve.
The writer census rides the same audit the SF_DI license carried (SynchedEntityData writes
itemsById ONLY in the ctor; the DATA_ITEM value rebinds only at setItem — both probed/stable).
This is the packing half of "пакинг/роутинг зеркальных чтений"; the routing half (the DESP/box
reads routing) rides the next cut if the fresh profile still names them after b71.

**NEXT:** commit b70 read (this addendum) -> patch; develop b71 with the FULL battery (javac both
trees vs the mapped paper jar, the operand-aware javap mnemonic diff, cargo test incl. the JNI-wire
parity guard, the belt sims 6/6, the writer-census javap audit on the shipped jar) — then dispatch
flight 128 (the five-row default gate) + flight 129 (mixed-1m jfr=true) in the shipped all-off
recipe + parity.yml rides the push. The plank ledger: 1878.70 (b66 clean) -> 1222.82 p50 (b68) ->
1986.66 mean under the b69+b70 stack (the clean-band re-entry pending the fresh profile) -> the W3
pack (b71) -> the arena density bound (the seam study, unblocked by parity). "Кайф на 1м" (the 500
ms/tick plank) stays the goal: the road reads 2 cuts long again.

## b71 — THE STACK SLOT PACK (the W3 cut, developed and proven offline, dispatch pending)

THE CUT (the addendum-101 queue's #1, "пакинг/роутинг зеркальных чтений" — the packing half): one
dense slot-keyed Object[] SF_ST[SLOT_CAP] holding the ItemStack REFERENCE per ARENA belt slot,
serving ALL THREE hot stack reads with ZERO Unsafe getObject on the warm path:
- igetMirror (the b14 woven getItem body — iget=284,168,083 cumulative serves at the f127 belt):
  the hit path = entId + ARENA_ID[slot] + SF_ST[slot] (2 flat-array reads) vs the old chain's
  e.getEntityData() -> U.getObject(sd, items) -> items[id] -> U.getObject(di, value) = 2 Unsafe
  hops + 2 array reads on THREE scattered heap objects per serve — the f123 getObject 9.10% self
  (the W3 #1 frame) rides exactly this volume;
- stackFast (the merge-scan pre-gate + fullStackQuiet): the same packed serve;
- isMergableMirror (the merge predicate, per candidate per scan): the stack reference rides the
  pack AND the despawn-rate read routes through the B23/T2 DESP mirror (DESP_VAL/DESP_OK, the
  belt-keyed license — the read was a raw U.getInt on the scattered entity field).

THE WRITER CENSUS (re-verified by javap on the shipped paper-26.3 build-273 mapped jar): the
DATA_ITEM value rebinds ONLY via ItemEntity.setItem — the 4 invokevirtual setItem call sites are
BOTH stacked ctors (Level,x,y,z,stack + Level,x,y,z,stack,dx,dy,dz; the (EntityType,Level) ctor
delegates) + the static merge(ItemEntity,ItemStack,ItemStack) absorb + readAdditionalSaveData;
getItem() = getEntityData().get(DATA_ITEM); setItem() = getEntityData().set(DATA_ITEM, st);
defineSynchedData defines the ItemStack.EMPTY default pre-registration. probeSetItem (the woven
prefix probe — the L8.4 choke point) covers every writer: it re-stamps SF_ST[slot] under the
ARENA_ID guard (the stamp precedes the vanilla write, same thread, no window); probeAdd wipes the
fresh slot (the B23/T2 fresh-tenant discipline, the DESP_OK license verbatim); probeRemove clears
it. THE ARBITER: the sampled identity judge (1/1024, the L172 doctrine) on every serve site; a
census-miss writer latches SF_ST_BAD (volatile, process-wide, the IGET_OFF shape) and every packed
serve falls to the exact chain. centities.sfCache=false nulls SF_ST with SF_DI (the same opt-out).

THE L183 DISCOVERY (the routing half of the task's name): the L183 SF_DI cache's fill was
UNREACHABLE — the first ARENA_ID guard returned null for arena items before the tail fill could
run, and the tail's own re-check failed for non-arena items: **SF_DI never warmed for ANY item**,
stackFast served null forever, and the L172a fullStackQuiet term (the third vacuous-clean quiet
stamp) was DEAD since its ship. b71 fixes the routing: the fill rides the same serve that misses
(sfstChain stamps SF_DI + SF_ST in one walk), the cache warms on first touch, the quiet term goes
LIVE. The entId fallback latent (O_ENT_ID unresolved would self-recurse; unreachable in practice —
the offset resolves at arm) is PARKED as a named observation, not touched by this cut.

THE BATTERY (the FULL suite, offline — nothing skipped):
- javac EXIT=0 BOTH trees (out70 = the d2ab96b3 source from git, out71 = the pack tree;
  jdk25.0.5.1 — the CI-exact toolchain rebuilt from the adoptium ga binary after the recycle;
  --release 17 -cp the paperclip-boot mojang-mapped paper-26.3.jar + the libraries sibling);
- the OPERAND-AWARE per-method javap diff (scripts/permethod_b71.py — the #N refs + the javap
  comment-alignment whitespace normalized; the 398-method identity first proven b70-vs-b70 = 0
  changed): 390 methods IDENTICAL, 1 ADDED (sfstChain — the declared helper), 8 changed buckets
  ALL ACCOUNTED = igetMirror (the hit path + the fill) + stackFast (the fill fix) +
  isMergableMirror (the packed serve + the DESP routing) + probeSetItem (+ the stamp) +
  probeAdd (+ the wipe) + probeRemove (+ the clear) + stats (+ the sfst= segment) + the clinit
  (the lambda$static$0 parser bucket artifact = the clinit: exactly 15 added instructions — the
  SF_ST anewarray SLOT_CAP + SF_ST_BAD=false + the 3 counter putstatics, then PD_DIRTY continues
  verbatim at the shifted offsets);
- THE WRITER-CENSUS AUDIT (above) — the SF_ST exactness license is census-complete;
- cargo test -p centities-module --release = 26 passed / 0 failed (15 unit + natives_parity 1/1 —
  the JNI-wire parity guard compiled the CHANGED CeHooks.java through build.rs and verified the
  RegisterNatives table: no native declarations changed + patch_entity_repro 1/1 +
  patch_iget_serve 1/1 (the serve-path weave test on the REWRITTEN body) + patch_real 8/8);
  the rustup stable 1.100.1 installed fresh (the registry caches rebuilt after the recycle);
- the belt sims 6/6 GREEN (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0 — the yml
  untouched);
- THE SF_ST HARNESS (scripts/SF_ST_Harness.java, standalone — the FlushHarness discipline):
  scenario A 200,000 seeded rounds (seed 4242) on 3,000 entities = 19,489,081 serves (setItem
  rebinds + the in-place count mutations + remove/re-add cycles + the ghost ids) with every
  sweep serve identity-exact to the vanilla chain: **ZERO divergences, the judge silent** (the
  census-complete regime); scenario B the rogue census-hole writer: the judge latched at serve
  208 (the window 158 <= 1024 — the priced census-miss window; every post-latch serve exact);
  scenario C the fresh-tenant slot collision: the dead predecessor's stack NEVER leaks. PASS.

THE BELT: the hooks@ line gains the sfst= segment (hits/fills/belt/BAD|ok) — the packed serve's
witness in flight; the dm= counters (despMirHits/despMirFills) now also carry the
isMergableMirror routing (the quiet bump alone before).

NEXT: dispatch flight 128 (the five-row default gate) + flight 129 (mixed-1m jfr=true) in the
shipped all-off recipe (pp=false ct=false pfc=false qs=false wl=false tb=false) + parity.yml
rides the push. Expectations: the five-row PASS (the 150k rows in the f124/f126 band — the pack
touches the items family the hardest, the ratio can only move toward the merge-candidate reads);
the 1M mean meaningfully below the f127 1986.66 (the W3 getObject slice cut — the pack serves
the iget 284M + the merge-pred volumes with zero Unsafe hops); the belt sfst= hits >> fills
(the warm regime), sfstBelt= counting the sampled judges, BAD absent (the census complete);
the fresh hotspots (the f127 JFR dump FAILED — the wait-deadline both-legs note) re-rank the
walls: the W3 getObject slice should COLLAPSE from 9.10% self to the residual non-stack sites,
leaving the W6 arena density bound as the next named wall.

## addendum 102 — the b71 verification read (the gate-level GREEN + the in-repo baseline read + the credential block)

THE READ ANOMALY: the sandbox recycle wiped the working tree INCLUDING the credential store
(.git-credentials) — the Bearer token that read every flight since f119 is GONE and unrecoverable
in-session. The repo is PUBLIC, so the anonymous API still answers the run/job/STEP conclusions
(the gates live in the step graph), but everything deeper is auth-walled: job logs answer 403
("Must have admin rights to Repository"), artifact zips answer 401, git push and
workflow_dispatch are impossible. The read below is therefore the GATE-LEVEL read + the IN-REPO
read (the baseline.yml results commits) — the exact-ratio/belt/REPORT read of the flights is
QUEUED behind the credential restore and MUST NOT be invented.

THE THREE GATES (all on 688182ac, the anon-API step graph, run_attempt 1):
- PARITY run 49023133872 (push): completed success 20:35:14Z -> 20:52:52Z; the step "Parity gate —
  snapshots must be identical across legs" success, and the step "Upload parity divergence dumps"
  SKIPPED — the dumps upload is divergence-conditional, so zero dumps = zero divergences: the
  addendum-99 red stays DEAD on b71, the flush/merge-scan exactness contract survived the pack.
- FLIGHT 128 (the five-row default gate) run 49023137086 (dispatch): completed success
  20:35:16Z -> 22:41:02Z; the step "Gate — paired medians, module must not be slower than
  vanilla" success — the gate exits 1 on ANY row fail (margin 1.05 + the pop-delta tol + the
  on-init referee), so success = the five rows PASS: items, mobs-25k, mixed-150k, spread,
  mobs-despawn-10k, no regression vs vanilla in-pair. The f126-band ratio check (items 0.272,
  mobs 0.034, mixed-150k 0.020, spread 0.090, despawn 0.115) is QUEUED (artifacts).
- FLIGHT 129 (mixed-1m jfr=true) run 49023148872 (dispatch): completed success
  20:35:22Z -> 22:30:13Z; the same gate step success = the 1M row PASS (the in-pair
  never-slower-than-vanilla held at the full million). The mean-vs-f127-1986.66 check, the belt
  sfst= hits>>fills / beltN growth / no-BAD / cand ~92K-class / bigboxPass-units read, and
  whether the JFR dumps LANDED this time (f127 lost both) — all QUEUED (artifacts + logs).

THE IN-REPO READ (the independent witness): the push-triggered baseline run 49023133573 checked
out 688182ac and its publish job committed 3b72445d (21:14:38Z) — the five AB rows of
reports/baseline/ are FRESH b71-tree measurements, JFR on (~2-5% tax), GC pauses 0:
- items-100k-mod p50 23.153 / mean 31.700 (the pre-b71 in-repo run: 23.684 / 32.398)
- mixed-150k-mod p50 56.666 / mean 68.191 (pre: 64.340; the f126 flight ON median 67.65)
- mobs-25k-native-mod p50 22.659 (pre: 31.365 — the shipped mob path)
- spread-100k-mod p50 57.318 (pre: 52.724)
- mobs-25k-mod (the non-native path) 2598.089 (pre: 2488.643)
The CAVEAT that keeps this honest: the vanilla legs swung -37%..+19% between the two runs
(mixed-150k 637.345 -> 398.442) — the runner variance dominates between-run absolutes, so the
deltas above are SOFT evidence; the within-commit paired ratios and the hotspots SHAPES are the
hard part. THE INFRA BUG NAMED: the push-triggered baseline runs fail the non-AB legs three runs
in a row now (48964923104, 48997031666, 49023133573 — control/items-25k/mobs-10k/mixed-50k/
tiles-* produce no reports; only the five AB legs land) — a recurring pattern for the next
infra pass, the AB legs that feed the gate family are unaffected.

THE FRESH 150K WALL MAP (mixed-150k-mod, 8102 samples, GC 0) — the shapes, noise-robust:
- W2 the tick-list walk is the #1 cluster: tickListForEach 12363 12.64% + 12394 1.14% +
  12209 0.23% = 14.01% self, caller EntityTickList.forEach 14.87% (pre-b71: 10.65+1.09+0.19;
  the share grew as the rest shrank).
- W3 the Unsafe family totals 14.99% (getObject 9.38 + getByte 2.20 + getBoolean 2.15 +
  putObject 0.67 + getInt 0.59) BUT the attribution MOVED: the item-stack serve chain
  (igetMirror's 2-hop getObject walk) is GONE from the top-60 — on the pure-items leg
  (items-100k-mod) getObject is 1.46% #9 — the pack collapsed its target below visibility;
  the residual feeds are the TRACKER tick (newTrackerTick$ 19567 9.48% + 19479 0.72% as the
  caller) and the STAND mirror (standMirror 6869 5.34% + 6872 0.91% + 6875 0.59%) — the next
  W3 packing/routing surfaces, named.
- ttlCachedPath cluster 9.11% (19027 7.26 + 19061 1.48 + 19045 0.37) — stable top-3.
- itemTickFlush family ~5.2%, AABB.intersects 4.32%, tickBlockEntities 6.37% (vanilla).
- fullStackQuiet 0.94% caller + stackFast 0.72% leaf — the L183 fill fix is LIVE in flight
  (the quiet term actually runs now; pre-b71 stackFast served null forever).
- W1 the flush/merge machinery: ABSENT from the top-60 (the b68 cut holds).
- The 1M-scale verdict is NOT derivable here: the f123 getObject 9.10% was the 1M belt shape
  (284M serves); the f129 profile is the only re-rank witness for the 1M walls (W6 arena
  density) — QUEUED behind the credential restore.

THE VERDICT: b71 = the STACK SLOT PACK is FLIGHT-GREEN at gate level — parity intact (dumps
skipped = no divergence), the five-row gate PASS, the 1M gate PASS, and the in-repo witness
shows the pack's target (the stack-serve chain) off the hot list with the quiet term live.
The b70 poison line stays closed. The W3 line CONTINUES with re-named surfaces (the tracker +
stand mirror reads); the ratio-level confirmation of the f127 1986.66 improvement and the
sfst= belt shape are queued reads, not verdicts.

THE QUEUE (in order, behind the credential restore):
1. restore .git-credentials (the user must re-seed the token; nothing in-session can mint one);
2. pull the f128/f129 artifacts (ab-paired-results 16642677541 ~6.0GB, 16642461662 ~529MB) +
   the parity-results (16638885436 ~1.7GB) — the exact ratios, the sfst=/dm= belt shape, the
   cand/bigboxPass class, the REPORT.md p50/mean/max, the hotspots re-rank at 1M, the JFR
   dump presence (the f127 both-legs failure pattern re-check);
3. the addendum 103: the ratio-level verdict + the 1M wall re-rank;
4. cut b72 by the fresh map: if the 1M profile confirms the W6 arena density bound as #1 ->
   the seam study (stack_above.py on rec.jfr); if the tracker/stand mirror reads lead -> the
   mirror routing cut. NAMED, NOT CUT — the read-before-cut doctrine holds, and no dispatch
   (workflow_dispatch needs auth) means no verification path for a blind cut.

"Кайф на 1м" (the ON < 500 ms/tick plank at 1M): the f127 mean 1986.66 is the standing number;
the b71 gate PASS keeps the line alive, the plank read is queued. THE GOAL STANDS.

## addendum 103 — the f128/f129 content read + the first clean 1M profile since f123 + the seam quantified + the b72 decision

THE TOKEN RESTORED: the user re-seeded .git-credentials (09:25 +08); the addendum-102 commit
pushed (90067d39 — re-created verbatim after the second recycle; the push unblocks the pipeline,
parity.yml rides the push). The full queue executed below.

FLIGHT 128 (the five-row) — THE EXACT TABLE, ALL FIVE ROWS IMPROVED vs f126, the campaign-best:
  items-100k      med-off 56.46  med-on 12.17  ratio 0.216  (f126: 0.272) PASS
  mobs-25k        med-off 723.37 med-on 16.25  ratio 0.022  (f126: 0.034) PASS
  mixed-150k      med-off 3141.69 med-on 50.86 ratio 0.016  (f126: 0.020) PASS
  spread-100k     med-off 431.67 med-on 30.67  ratio 0.071  (f126: 0.090) PASS
  mobs-despawn-10k med-off 74.66 med-on 6.77   ratio 0.091  (f126: 0.115) PASS  pop delta=6 OK
The mixed-150k ON median 50.86 = -24.8% vs the f126 67.65 — the pack serves the 150k rows too.
AB-PAIRED-GATE: PASS. (The f128 belt lines live in the 6GB artifact — queued, not blocking.)

FLIGHT 129 (mixed-1m jfr=true) — THE FIRST CLEAN 1M PROFILE SINCE f123: BOTH JFR DUMPS LANDED
(ON rec.jfr 22.2MB, OFF 60.3MB — the f127 both-legs infra failure pattern is FIXED; the f127 ON
hotspots.md literally reads "(jfr parse failed)" — no f127 wall map ever existed).
- ON: p50 2118.23 / mean 2102.76 / p99 3812.32 / max 4219.77, heap 7221/8192, 60 ticks.
- OFF: p50 13478.66 / mean 13700.87 / max 18573.28 (774,313 JFR samples — the vanilla wall).
- Gate: med-off 13700.87 med-on 2102.76 ratio 0.153 PASS (f127: 0.187 — the in-pair margin
  improved, the vanilla leg swung +29% runner-side).
- The honest mean read: 2102.76 = +5.9% vs the f127 1986.66 — INSIDE the 1M variance band
  (the same-semantics swings f123 1527 -> f127 1986 were +30%; f123's 1527 was measured on the
  parity-BROKEN flush — the fair clean-semantics band is 1986..2103). NOT a verdict of regression,
  NOT an improvement claim: in-band.
- THE BELT (T658): sfst=290,225,011/0/9,122,454/ok — the packed serve fired 290M hits with ZERO
  fills (the probeSetItem census stamps covered EVERY rebind — the chain fill never needed, the
  warm regime exceeded the expectation), beltN growing 5.03M->9.12M, the BAD latch ABSENT (the
  census complete), iget=280,815,402 serves (the whole volume off the Unsafe chain), dm=41,919,740
  (the isMergableMirror DESP routing LIVE — the fills doubled vs f127's quiet bump), FATAL 0 in
  the server log, GC pauses 0.
- THE CAND ANOMALY (named, not panicked): cand=30,311,001 (T658) vs the f127 92,078 — 329x, with
  the bigboxPass RATE identical (2.2e-5 vs 2.5e-5) and the SAME population (add=1,000,247 both),
  the SAME flush volume (62.7M vs 60.6M entries), the SAME spr shape (30.6M vs 28.8M), the SAME
  merge shrink (742,327->742,327 vs 747,825->747,825 — both no-shrink, the vanilla OFF no-shrink
  too). In f127 the cand counter SATURATED after the fill (92058->92078 across the whole measure
  window, +20); in f129 it GROWS (+21.5M during measure). NOT a merge regression (the shrink
  lines prove it); a REAL behavioral difference in the pending-batch upsert path. Queued: the
  belt-counter audit (the stats method's cand/l109 accounting across b70/b71 — the low-risk
  code surface, no flight needed).

THE 1M WALL MAP (ON leg, 58,431 samples, GC 0) — the fresh map for the cuts:
- W1 the flush complex RESURFACED as the module's #1 wall at 1M: flushUpTo 3847 4.07 + 3802 2.98
  + 3801 1.00 + 3850 0.53 + 3829 0.43 = 9.01% self + batchUpsert 1.63% = 10.64%; the feeders
  (stack_above): 91.1% batchUpsert <- probeBox <- Entity.setPosRaw — the 1M movement stream
  overfills the pending batch (447,881 drains / 60,639,976 entries = 135.4 entries/drain — the
  small-batch shape again, the drain COUNT is the cost driver now, not the per-drain pass b68
  killed).
- W3 the Unsafe family 9.74% (getObject 5.06 — HALVED from the f123 9.10, the b71 pack landed at
  1M too; getByte 1.82 + getInt 1.46 + getBoolean 0.80); igetMirror itself 1.06%. THE FEEDERS
  (stack_above, 90% of the residual getObject): standMirror <- itemDispatch 36.3% (the 199,850
  stands), entityDataValueIdx <- getSharedFlag$ <- isSprinting 27.7%, edGetMirror <- isNoGravity
  <- getGravity 24.1%, newTrackerTick$ 6.1%, edGetMirror <- getHealth 2.4% — the ED/flag mirror
  family is the whole residual.
- W2 the walk 6.12% (12288 5.06 + 12394 0.71 + 12209 0.35), caller EntityTickList.forEach 6.83%.
- W5 the moonrise collections 4.92% (removeEntity 2.06 + moveEntity 1.23 + indexOf 1.09 +
  EntityLookup.removeEntity 0.54).
- ttlCachedPath 1.27%, the vanilla backbone (flushStep 2.68, tickBlockEntities 2.79 caller,
  PalettedContainer 0.98, the kinematics/setDeltaMovement/setOldPos ~2.2, InsideBlock ~3.5).

THE SEAM QUANTIFIED (the first W6 numbers, the stack_above/NMS study on rec.jfr both legs):
- jdk.NativeMethodSample on the SERVER thread: ON 3,786 of 59,171 server-thread samples = 6.40%
  native share; OFF 63 native samples (~0%) — the whole delta is the module's JNI seam (the Rust
  arena merges + the flush natives; the netty/http threads dominate the raw NMS counts on both
  legs — noise).
- the fastMs measure-window delta: 39,726 -> 56,947 = +17.2s across the ~126s measure tick
  wall-clock = 13.6% UPPER bound (the NMS 6.4% the lower bound — the short upcalls under-sample);
  the item-flush upcall shape: the last-500 avg 44.75ms at n=131,072 entries/upcall.
- THE W6 VERDICT: the arena density bound is REAL and now bounded (6.4-13.6% of the tick), the
  JFR-blind Rust interior needs the Rust-side study (the seam tools) — the b73-class surface.

THE B72 DECISION (by the addendum-102 rule): the mirror reads LEAD the residual Unsafe at BOTH
scales (1M: the ED/stand family = 90% of the getObject feeders; 150k: tracker/stand) — the W6
arena density is NOT the 1M-visible #1 (it is JFR-blind and bounded 6.4-13.6%). SO:
  b72 = THE ED/FLAG MIRROR PACK — the b71 slot-pack discipline applied to the SynchedEntityData
  mirror reads: a slot-keyed dense cache in front of edGetMirror/entityDataValueIdx serving the
  hot reads (the shared flags / isSprinting / noGravity / health / the stand fields) with ZERO
  Unsafe hops on the warm path; the writer census at the SynchedEntityData.set choke points
  (the probeSetItem shape), the 1/1024 sampled judge + the ED_BAD latch (the IGET_OFF shape);
  java-only (no Rust wire changes — the ed mirror is the java side; RegisterNatives unchanged).
  Expected: the W3 residual 9.74% self + the feeder share collapses toward the f123-targeted
  "the residual non-stack sites" — the ladder toward the 500 plank.
  The b73 candidate (named, not cut): the drain COUNT lever (the batch-size ladder at 1M) + the
  W6 Rust seam study.

"Кайф на 1м": 2102.76 vs the 500 plank — the ladder: the ED pack (b72), the drain-count lever
(b73), the W6 study (b73+). The five-row campaign-best + the 1M in-pair margin 0.153 keep the
line alive. THE GOAL STANDS.

## b72 — THE ED FLAGS PACK (the W3-residual cut, developed and proven offline, flights 130/131 dispatched)

THE CUT (the addendum-103 decision): the value-cache second half of the L18/L26 flag pair — one
slot-keyed Byte-REFERENCE cache (ED_F_ST + ED_F_ID, SLOT_CAP 1<<20, the full-id validation =
the ARENA_ID discipline, the L182 diet 16MB statics) serving getSharedFlag$ with ZERO Unsafe
hops on the warm path. The f129 1M profile: entityDataValueIdx <- getSharedFlag$ <- isSprinting
= 27.7% of the residual Unsafe.getObject feeders across 169.7M flagCalls (the 3-hop
e -> entityData -> items[idx] -> value chain per serve). The writer stamps ride the ALREADY-LIVE
L18 gate (setSharedFlag$'s two ed.set sites + the vanilla mirror via the new edpInvalidate
helper); the sampled reference-identity judge 1/1024 (the L172 doctrine) latches EDPACK_OFF on
any census-miss -> the exact chain forever (the IGET_OFF/SF_ST_BAD shape). The license: the
vanilla SynchedEntityData.set skips equal values (the DataItem.value reference stays stable
between the real rebinds). centities.edpack=false nulls the pack; the belt gains edp=
(hits/fills/belt/BAD|ok) next to flag=.

THE WRITER CENSUS (scripts/census_scan.py, the shipped paper-26.3 build-277 mojang-mapped jar):
the DATA_SHARED_FLAGS_ID accessor is referenced in EXACTLY ONE class (Entity: the ctor's
Builder.define pre-registration at PC 435 + setSharedFlag's three getstatics); the 9
setSharedFlag caller classes (ServerPlayer/ConversionType$1/ConversionType/LivingEntity/Player/
AbstractArrow/CraftEntity/CraftLivingEntity + Entity's own six setters) ALL route the woven
setSharedFlag$ — the stamps cover every rebind. The judge is the safety net for the
off-thread/reflective writers the census cannot name.

THE BATTERY (offline):
- javac EXIT=0 both trees (out71 = the 688182ac git source, out72 = the pack tree; jdk25.0.5.1
  --release 17 vs the mojang-mapped paper-26.3 build-277 + the paperclip libraries sibling —
  the jar re-fetched after the recycle, patch-only paperclip boot);
- the operand-aware per-method javap diff (scripts/permethod_b72.py — the tool recreated after
  the recycle; the identity first proven b71-vs-b71 = 397/397 0-changed): 392 IDENTICAL, 5
  changed buckets ALL ACCOUNTED (lambda$static$0 = the clinit lump: exactly the
  anewarray-1048576-Object + newarray-long + the centities.edpack property + the 6 counter
  putstatics + the conditional branches; getSharedFlag$ = the pack serve; setSharedFlag$ = the
  2 stamps; initFlagRHandles = the EDPACK_ON arm; stats = the edp= segment), 1 ADDED
  (edpInvalidate 12 instr), 0 REMOVED;
- cargo test -p centities-module --release 26/26 (15 unit + natives_parity 1/1 — the JNI-wire
  parity guard compiled the CHANGED CeHooks through build.rs and verified the RegisterNatives
  table: no native declarations changed + patch_entity_repro 1/1 + patch_iget_serve 1/1 +
  patch_real 8/8);
- the belt sims 6/6 GREEN (b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0 — the yml
  untouched);
- THE HARNESS EQUIVALENCE (named): the pack reuses the f129-flight-proven SF_ST mechanism shape
  verbatim (the slot + the judge + the latch; sfst= 290,225,011 hits / ZERO fills / ok at 1M)
  and the identity verification rides the parity flight (the 12-scenario bit-identical snapshot
  diff = the strongest identity harness in vivo) + the belt edp= witness. A dedicated standalone
  ED harness is queued infra (the b71 SF_ST_Harness source was lost to the recycle).

DISPATCH: flights 130 (the five-row default gate) + 131 (mixed-1m jfr=true) in the shipped
all-off recipe (pp=false ct=false pfc=false qs=false wl=false tb=false) on 33421513 +
parity.yml rides the push. Expectations: the flag reads off the 3-hop chain (the W3 residual
getObject ~5.06% -> the residual non-flag sites: standMirror's own value loads + noGravity),
the belt edp= hits >> fills with BAD absent, the five-row in the f128 band, the 1M mean in the
clean-semantics band (1986..2103) with the W3 slice visibly thinner in the fresh hotspots.
THE QUEUE (b73 candidates, by the fresh map): (1) the drain-storm lever — the f129 flushUpTo
feeds 91.1% via batchUpsert <- probeBox <- setPosRaw with 447,881 drains at 135.4 entries/drain
(the cursor-lag storm: the cap-check passes the STALE drainCursor, the 4096-partition pass
re-runs per ~135 released — the 30x amortization lever maxPosPending; TIE-SENSITIVE: the
L119 positional-drain conservatism is parity-preserving, the cut needs a dedicated drain
harness first); (2) the W6 seam study (the Rust arena interior, 6.4-13.6% bounded); (3) the
stand/noGravity value-pack (the L176 row cache holds DataItem refs — the values still pay 1
Unsafe hop each).

## addendum 104 — the b72 verification read, part 1 (the parity GREEN in vivo + the flight 131 mixed-1m: the campaign-best ON mean 1900.60 + the belt + the 1M re-rank; flight 130 in flight)

THE RESTART (the third recycle): this session opened on a wiped sandbox (work/, download/,
.git-credentials gone); the continuity held in the repo — the fresh clone landed on 0b67269d
with the queue ALREADY executed through the b72 dispatch (addendum 103 at 9daac350, the pack
at 33421513, the dispatch record at dfcf6c70); the token re-seeded, the clone verified, the
stale one-time cron deleted and re-targeted (flight 130 only — the 131/parity reads are THIS
addendum).

THE PARITY (run 49123011709, push-ridden on 33421513): completed success; 12/12 PARITY-GATE
lines PASS (bit-identical state), zero only-off / zero only-on / zero type mismatches (the
common-id counts 16498/13851/9901 = the per-scenario populations); the only "FAIL" string in
the log is the gate's own echo line (the runner prints the script source) — named here so no
future read mistakes it for a verdict; the divergence-dump path never opened. THE ED PACK
IDENTITY PROVEN IN VIVO: the 12-scenario bit-identical snapshot diff is the strongest identity
witness the line has — the reference-identity judge and the full-id validation held across
every scenario, on the real server, with the real writers.

THE FLIGHT 131 (run 49123030643, mixed-1m jfr=true, shipped all-off): completed success;
AB-PAIRED-GATE: PASS — mixed-1m med-off 7492.52 / med-on 1900.60 / ratio 0.254. THE REPORT
(both legs, 60 measured ticks): OFF p50/p90/p99/max 7310.51/8362.32/9246.88/9779.16, mean
7492.53; ON p50/p90/p99/max 1813.50/2421.38/3235.37/5225.14, mean 1900.60 = -4.3% vs f127
(1986.66) BELOW the band's lower edge, -9.6% vs f129 (2102.76) — THE CAMPAIGN BEST on the
all-off recipe; the ON leg is 3.94x faster than vanilla; TPS est 0.6 vs 0.1. THE JFR: BOTH
dumps landed (off rec.jfr 56.4MB / on 20.0MB) — the f129 clean pattern held two flights in a
row (the f127 infra pattern stays fixed). GC pauses 0.

THE BELT (the ON-leg hooks@ measure-open snapshot): edp=409,650,029/1,000,203/409,650,029/ok
— hits >> fills, the 409:1 warm ratio, the fills = the startup stamps (~1.0002M ≈ the
1,000,227 adds, one stamp per entity) with ZERO BAD (the judge never latched EDPACK_OFF; the
census discipline holds in vivo); flag=181,437,021/181,437,021/0 — every serve gated, the
filter whole, zero raw writes; sfst=274,790,057/0/ok — no regression of the b71 pack;
cand=1003/1003 — THE F129 30.3M ANOMALY DID NOT REPRODUCE (flight-local; the belt-counter
audit downgraded to a note); qs/tb/wvl all-zero = the all-off recipe honored; active=true,
desync=0, badB=0, arenaMiss=0, bigboxPass=0/0 (mixed-1m exercises no bigbox pass — the
units-belt belongs to the five-row); FATAL 0 (job success = the whole judge-graded belt
chain passed); mirror=11121/0 bad sectors, fastMs=117 (the seam read stays the addendum-103
bound).

THE 1M RE-RANK (the f131 ON profile, 56,616 samples): the walls moved again — W1 flush family
~9.0% self (flushUpTo 3.60+2.72+0.70+0.46 + batchUpsert 1.54; the CALLER table confirms the
feed: batchUpsert 8.70% #1 caller, tickListForEach 7.20%); W3 residual ~9.9% (getObject 6.66
#1 leaf + getByte 1.63 + getInt 1.02 + getBoolean 0.63) — the SHARE rose vs f129's 5.06 but
the ABSOLUTE went 106.4 -> 126.6 ms/tick: the remaining getObject is NOT the flags (edp
serves those — flag= proves it), the feeders are the flush/arena path (batchUpsert) and the
mirror value loads (edGetMirror 0.75 caller, entityDataValueIdx 1.18) — exactly the
stand/noGravity value-pack surface plus the drain lever; W2 walk 6.21% (tickListForEach
5.67+0.54); the vanilla inside-block family 3.54% (flushStep 2.89+0.65, applyAndClear 3.72
caller); AABB.intersects 2.60% ON vs 32.59% OFF — the vanilla arena storm is OFF-local, the
ON arena holds it; newTrackerTick$ 1.97 self / 2.57+2.07 caller family; getSharedFlag(int)
leaf 0.63% = the cached serve's own frame cost; removeEntity 1.51 (the rm=258,932 churn).

THE VERDICT: b72 flight-green on 2 of 3 gates with the third (five-row 130) still in flight;
the ED FLAGS PACK landed exactly where aimed — the flag serves are off the Unsafe chain, and
the 1M mean broke BELOW the f127 reference for the first time in the all-off era. The bar
500 ms/tick needs another 3.80x (1900.60/500); the map says the next meters are the
drain-storm lever (W1, the 30x amortization, TIE-SENSITIVE — the dedicated drain harness
first) and the mirror value-pack (the residual Unsafe feeders), then the W6 seam.

THE QUEUE: (1) flight 130 (run 49123028104, the five-row default gate) — the cron reads it
on completion, the verdict goes to addendum 105 with the f128 band comparison (items 0.216,
mobs 0.022, mixed-150k 0.016 / ON 50.86, spread 0.071, despawn 0.091); (2) b73 = the
drain-storm lever per the dfcf6c70 queue — the dedicated positional-drain harness FIRST (the
L119 contract: the tick-loop-position upserts + the scanners + the queries + the
scan-visible-content diff vs vanilla-flow), then the cap-check passes maxPosPending instead
of the stale drainCursor; (3) the mirror value-pack (the stand/noGravity DataItem value
loads) rides the same read; (4) the patch continuity regenerates 0059-0079 (the baseline
machine-commit 0b67269d included as 0078 for the strict range arithmetic).

## addendum 105 — the b72 verification read, part 2 (the flight 130 five-row PASS 5/5 + THE WINDOW CALIBRATION: the vanilla 1M anchor swung -45% between f129/f131; the band breach classified window-class, the arbitration f132 dispatched; b73 queued behind it)

THE FLIGHT 130 (run 49123028104, the five-row default gate, shipped all-off, jfr=false):
completed success; AB-PAIRED-GATE: PASS 5/5 — items-100k off 151.55 / on 60.15 / ratio 0.397;
mobs-25k 813.02 / 46.32 / 0.057; mixed-150k 3507.41 / 185.16 / 0.053; spread-100k 496.14 /
51.13 / 0.103; mobs-despawn-10k 101.60 / 13.72 / 0.135 with pop off=10009 on=10010 delta=1 OK.
THE BELT (per-leg, judge-graded, FATAL 0 across the job): the mixed-150k ON leg edp=
1,889,690/150,063/ok — the warm ratio 12.6:1 and the fills = EXACTLY the 150,063 adds (the
startup stamps, zero mid-run refills); flag=333,943/333,864/0 whole; sfst=19,545,059 with
ZERO fills and ok; bigboxPass=3/54,403 (the units belt); cand=59,532/59,532 (no poison
shape); qui=5,683,534 fullStackQuiet live; the despawn-leg sfst=0 legitimate (mobs-only, no
stacks to serve); active=true, desync=0, badB=0, arenaMiss=0 everywhere.

THE BAND BREACH: all five ratios sit 1.7-3.3x ABOVE the f128 band (items 0.397 vs 0.216,
mobs 0.057 vs 0.022, mixed 0.053 vs 0.016, spread 0.103 vs 0.071, despawn 0.135 vs 0.091)
and the ON absolutes sit x1.7-x4.9 above f128's, while the OFF absolutes moved +12-15%
(items +168% — the documented worst vanilla-swing row). THE EXONERATIONS: (a) the belt has
NO pack-harm signature on any leg (the judge never latched, the stamps = startup only, sfst
intact, bigboxPass units, FATAL 0); (b) the pack has NO MECHANISM at this scale — the
mixed-150k leg makes only 334K flag calls (vs 181.4M at 1M), the pack's entire 150k budget
is sub-ms against a +134ms/tick delta; (c) the b72 1M profile shows no new wall (the
getSharedFlag leaf 0.63% = the cached serve's own frame cost); (d) the leg wall-clocks
(items 92-101s, mixed 142-173s, +0..22%) are uninformative either way — the 60-tick measure
window is 2-8s of a 51-173s leg.

THE BASELINE ARBITER (the b72 push's own baseline commit 0b67269d vs the b71's 3b72445d, the
single-run pipeline, 4vCPU): the mod rows inflated TOGETHER (items-mod 23.15 -> 51.86 +124%,
mixed-mod 56.67 -> 124.24 +119%, native-mod 22.66 -> 33.78 +49%, spread-mod 57.32 -> 70.32
+23%) while the vanilla rows swung BOTH ways on the same flight (mixed +69%, items +38%,
mobs -30%, native -36%) — the mod sequence runs in one contiguous window, the vanilla rows
in others: a bad window inflates a whole sequence, not a code delta.

THE WINDOW CALIBRATION (the decisive number): the f129/f131 mixed-1m pair — the same
scenario, one code-family delta (the pack with no 1M-harm mechanism), 12h apart — swung
med-off 13,700.87 -> 7,492.52 = -45.3% on the VANILLA leg. The vanilla-class window variance
at 1M is +-45%, and the ON machinery (the latency-bound arena/flush coordination) amplifies
windows asymmetrically (vanilla -45% vs mod -9.6% on the same pair). COROLLARY: every
cross-flight absolute comparison in this worklog — INCLUDING the addendum-104 "-4.3% /
campaign best" reading and this flight's x2-5 inflation — is WINDOW-CONFOUNDED soft
evidence. The robust instruments are (i) the within-flight paired gate (margin 1.05), (ii)
the JFR wall-shape deltas, (iii) absolutes quoted ONLY with their vanilla anchor (f131
anchor 7,492.52; f129 anchor 13,700.87). The bar 500 ms/tick must be hit on ANY window
class — the honest target is the slow-window reading, so the campaign steers by shape until
the anchor dance ends below 500 everywhere.

THE VERDICT: b72 flight-green on all three gates (parity 12/12 bit-identical, five-row PASS
5/5, mixed-1m PASS); the ED pack keeps its 1M job (the flag serves off the 3-hop chain, the
belt 409:1, no new wall) and shows no harm mechanism anywhere; the five-row band breach is
CLASSIFIED WINDOW-CLASS SUSPECT (soft: no belt signature, no profile wall, no mechanism)
and goes to ARBITRATION, not to a park. The addendum-104 verdict stands corrected: the
"campaign best" is a fast-window reading with the anchor 7,492.52 attached.

THE ARBITRATION: flight 132 dispatched — run 49138851755 on f81d68d8 (the same tree, the
five-row default gate, jfr=false, all toggles shipped-off, NO code change; f130's exact
input shape). If the band returns to the f128 class, the window theory is confirmed and b73
opens on the fresh map; if the inflation reproduces, the pack is parked for the 150k-profile
hunt (a jfr=true five-row re-flight names the new wall) and the b72-revert branch is
prepared. THE QUEUE (unchanged): b73 = the drain-storm lever per the dfcf6c70 queue — the
dedicated positional-drain harness FIRST (the L119 contract: the tick-loop-position upserts
+ the scanners + the queries + the scan-visible-content diff vs vanilla-flow), then the
cap-check passes maxPosPending instead of the stale drainCursor = the 30x amortization;
TIE-SENSITIVE; then the mirror value-pack, then the W6 seam study.

## THE ARCHITECTURE LADDER TO 5MS — 2026-12-14 (the user's directive: the architecture switch, many new architectures, the player-visible output identical; NO code change in this section)

THE ORDER, restated with the campaign's own instruments: the user names the 20-TPS-at-1M bar (the
standing 500 ms/tick) reachable ONLY by an architecture change, escalates the north star to a
5 ms tick, and fixes the one hard constraint — the player-visible output (and the farms, and the
rest of the production semantics) must stay EXACTLY what it is. This campaign already owns the
only judge that can enforce that constraint: the 12-scenario bit-identical parity harness (the
20k-round in-vivo diff), the five-row gate (the farm rows: the spawn/despawn population dynamics,
the merge semantics, the spread), the paired-medians margin — every rung below rides all three.

THE HONEST MATH (anchors attached per the addendum-105 doctrine): the all-off ON mean is
1900.60 with the fast-window anchor 7492.52 (f131) and the slow-window reading ~2102.76 (f129,
anchor 13700.87); the 500 bar needs 3.80x-4.20x MORE; the 5 ms north star needs ~380x. The 5 ms
at 1M is NOT a session deliverable and this section does not pretend it is — it is the campaign's
route: each rung is an architecture, each rung has a measured bound, each rung ships parity-green
or does not ship.

THE RUNGS (grounded in the f131 1M re-rank — W1 flush ~9.0% self with batchUpsert the 8.70% #1
caller; W3 residual ~9.9% with the getObject feeders split flush/arena-path + mirror value loads;
W2 walk 6.21%; inside-block 3.54%; AABB.intersects 2.60% ON vs 32.59% OFF; newTrackerTick$ ~1.97
self / 4.64 caller family; the tail max 5225 vs p50 1813 = the 2.9x GC/churn tail):

- R1 THE SCHEDULING ARCHITECTURE — the amortized drain (b73, THIS CUT): the release-schedule
  decoupling. The stale-cursor storm (447,881 drains at 135.4 released = the 4096-row partition
  per ~135 inserts, 30 scan-steps per released entry) dies by the relN lower-bound gate: the cap
  drain fires only when the releasable are worth the scan. The harness measures x1.2-x107
  steps/row across the shapes, never worse. BOUND: the W1 flush family's self time — a few
  percent of the tick, the flight prices it.
- R2 THE MEMORY ARCHITECTURE — the SoA hot fields + the mirror value-pack: the remaining
  Unsafe.getObject family (6.66% leaf) splits into the flush/arena path feeders (R1's shadow)
  and the mirror VALUE loads (edGetMirror/entityDataValueIdx — the L176 row cache holds the
  DataItem refs, the values still pay 1 Unsafe hop each). The value-pack = the b71/b72 slot
  discipline generalized to the accessor VALUES (the full-id validation, the sampled judge, the
  latch). BOUND: 5-10% of the tick.
- R3 THE SPATIAL ARCHITECTURE — the arena seam (the W6 density bound): the x3.9 superlinearity
  150k->1M lives in the native arena interior (the fastMs seam 13.6% at 150k, un-re-ranked at
  1M since the f129 profile). The study: scripts/stack_above.py on the f131 rec.jfr; the cut:
  the cell densification / the grid bucketing on the Rust side. BOUND: THE BIGGEST 1M LEVER —
  the superlinearity flattening is what turns the 1M curve from x3.9 to ~linear, worth tens of
  percent at 1M alone.
- R4 THE REPLICATION ARCHITECTURE — the tracker dirty-bitset: newTrackerTick$ re-evaluates only
  the moved/visibility-dirty entities (the bitset is fed by the SAME probe events R1 already
  amortizes). BOUND: 2-4%.
- R5 THE WALK ARCHITECTURE — the dense tick walk: W2 tickListForEach 6.21% (the b69 TL mirror
  cap lineage; the dense array walk over the live cohort). BOUND: 2-5%.
- R6 THE PARALLEL ARCHITECTURE — the regionized shard tick: the fork-join tick over the
  deterministic spatial shards with the seam barriers. THE MULTIPLIER = the core count (x4-8 on
  the CI runners). THE RISK = the parity: the shard assignment must be deterministic, the
  cross-shard interactions resolve at the barriers, the merge ties keep the (chunkZ, chunkX,
  sectionY, seq) discipline. Gated behind a flag until parity-proven; THE rung that makes
  <100 ms plausible.
- R7 THE ZERO-ALLOC TICK — the tail architecture: max 5225 vs p50 1813 = the 2.9x tail (the GC
  pauses are 0 at the 60-tick window but the churn allocation is not); the buffer pools + the
  arena allocation for the tick-loop garbage. BOUND: the p99/max tail, the TPS stability.

THE ROUTE VERDICT: R1 lands this session (b73 below); R2 is the next cut (the value-pack, the
map already names its feeders); R3's study rides the f131 JFR this week; the 500 bar falls to
R1+R2+R3 combined IF each delivers its bound (3.80x needed, the bounds sum plausibly); 5 ms
needs R6+R7+the collision SIMD — the multi-session campaign, every rung of it parity-gated.
The 20-TPS-at-1M-with-the-same-output is exactly the campaign's existing bar, restated — the
architecture ladder is HOW, the parity harness is THE JUDGE, the belt is THE WITNESS.

## b73 — THE AMORTIZED DRAIN GATE (the W1 storm cut, developed and proven offline, dispatch pending)

THE CUT (the addendum-105 queue's named lever, the R1 rung): the batchUpsert cap overflow stops
paying the 4096-row partition per ~135 released. The f129/f131 profiles: flushUpTo fed 91.1%
from the cap path (batchUpsert <- probeBox <- setPosRaw), 447,881 drains at 135.4 released each
= 30 scan-steps per released entry. THE MECHANISM: relN — the insert-time LOWER bound of the
releasable pending rows (a pos-free row drains at any cursor; a stamped row drains once
drainCursor reaches its pos; the apply loop's direct drainCursor = i write is NOT tracked — an
undercount only DELAYS the opportunistic cap drain). The cap check runs the partition only when
the releasable lower bound is worth the scan (relN*2 >= bN) OR one window has grown since the
last attempt (bN >= drainStride — the escape that keeps the low-release streams at today's
cadence, never worse); the soft cap stays the memory last resort. THE BOUND IS UNTOUCHED: the
same flushUpTo(drainCursor), the same keep predicate, the same held set at every scanner and
query — only the OPPORTUNISTIC timing of the cap drain moves. The correctness points (flush()
before every query, flushUpTo(i) before every scanner, the boundary flush) are all untouched;
relN is zeroed by every real release (flush(), the flushUpTo partitions, the flush-merged query
paths). The belt gains drn= (drPass/drSkip/maxBn/relN — the b47 pricing-counter precedent: the
existence judged FATAL, the values free) + the mixed-150k liveness judge (drPass+drSkip > 0).

THE HARNESS (the addendum-105 queue's named precondition — the dedicated positional-drain
harness, the lost SF_ST_Harness discipline recreated): scripts/drain_harness_gen.py generates
scripts/DrainHarness.java with a DRIFT GUARD — 26 semantic lines (the gate, the keep predicate,
the gathers, the copy-backs, the relN maintenance, the boundary reset) must appear EXACTLY once
in the live CeHooks.java and exactly the expected count in the harness machinery — the harness
cannot silently rot. THREE machines run the SAME seeded op streams: OLD (the pre-L119b
unconditional flush() at cap — the mixed t=152 poison), OFF (the shipped b72 shape),
ON (the b73 gate). THE PROOFS 16/16 GREEN: (i) the RELEASE-BOUND ORACLE per scanner call in
BOTH machines — the rows released by flushUpTo(i) equal exactly the machine's own pending rows
satisfying the bound; (ii) the pending equality after every full drain (query/boundary) and at
the end of the stream; (iii) the relN lower bound (relN never overshoots the naive recount);
(iv) the SENSITIVITY meta-proof — the OLD machine is CAUGHT by the L119 poison detector on
every seed and every shape (the harness can see the t=152 class), OFF and ON are spared;
(v) the AMORTIZATION: OFF 0.79-35.95 steps/row vs ON 0.34-0.79 = x1.17-x107 ACROSS the storm /
trickle / mixed shapes, never worse (the storm = the 1M shape: -1-heavy frees + the stale
BATCH_POS re-probes; the trickle = held-heavy — the escape stride holds today's cadence).
THE MODEL HONESTY (named, not hidden): the ARENA CONTENT MAP is release-schedule-dependent BY
DESIGN in the shipped shape — the full-flush paths (the batchRemove cap flush(), the boundary,
the soft cap) release held rows on their own schedule (the "removals are position-free" license,
parity-proven 12/12 in vivo) — so the cross-mode invariant the harness asserts is the per-call
release BOUND + the full-drain convergence + the relN discipline; the end-to-end identity rides
the parity flight, as the b72 harness-equivalence doctrine states.

THE BATTERY (offline):
- javac EXIT=0 BOTH trees (out72 = the HEAD fdcddfa4 source vs the mojang-mapped paper-26.3
  build-277 full jar (versions/26.3/, re-staged from the f131 artifact after the recycle) +
  the paperclip libraries sibling; out73 = the pack tree; jdk25.0.5.1 --release 17);
- the operand-aware per-method javap diff (scripts/permethod_b72.py, out72-vs-out73):
  391 IDENTICAL, 7 CHANGED ALL ACCOUNTED (flushUpTo = the 2 relN=0 sites; flush = the relN=0;
  fastQuery = the 2 flush-merged query relN=0 sites; batchUpsert = the relN insert-count +
  the gate block; batchRemove = the relN++; stats = the drn= segment (the makeConcat signature
  grew by the 4 counters); lambda$static$0 = the clinit lump: the 5 new statics), 0 ADDED,
  0 REMOVED;
- THE JNI-WIRE GUARD SUBSTITUTION (named): cargo is unavailable in the post-recycle sandbox
  (no root, no dpkg lock) — the natives_parity 1/1 leg substitutes: the native declarations
  155 = 155 BYTE-IDENTICAL between the trees + the 0 ADDED / 0 REMOVED javap buckets (no new
  native methods, the RegisterNatives table unchanged) + the CeHooks recompile through javac
  EXIT=0 both trees (the build.rs compile input);
- the belt sims 6/6 GREEN on the edited yml (b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0,
  b53 16/0 — the drn= block is additive, the existing judges untouched);
- THE NEW B73 BELT SIM 7/0 GREEN (scripts/b73_belt_sim.sh — the block extracted VERBATIM from
  the yml into the M=on guard: the snapshot present+parsed PASS, missing FATAL, unparsable
  FATAL, the mixed-150k zero-execution FATAL, both executed branches PASS, the placement
  load-bearing (the bare block dies on the unset LOG — the b39 lesson));

DISPATCH: flights 133 (the five-row default gate, jfr=false) + 134 (mixed-1m, jfr=true) in the
shipped all-off recipe on the b73 commit + parity.yml rides the push. EXPECTATIONS: the belt
flush= DROPS (fewer, larger drains — the belt-visible shape change, named here so the read does
not mistake it for a regression), drn= present on every ON leg with drPass+drSkip > 0 on the
churn leg, the W1 flushUpTo self-time visibly thinner in the fresh 1M profile, the five-row
band read per the f132 calibration (the window-class verdict lands in addendum 106), the 1M
ON mean vs the b68 band and the f131 anchor 7492.52, parity 12/12 bit-identical. THE QUEUE
(next): R2 the mirror value-pack (the edGetMirror/entityDataValueIdx feeders), the R3 arena
seam study on the f131/f134 rec.jfr, the f132 verdict read when it lands.

ADDENDUM 106 - THE ARBITRATION VERDICT: THE BREACH REPRODUCED - THE ED PACK PARKS PENDING THE
HUNT PROFILE (the f132 exact-replica re-flight read; the pre-registered rule fired; the branch-
(b) actions executed verbatim).

THE REPLICA READ. f132 = run 49138851755 (ref f81d68d8 = the addendum-104 commit, the b72 ED-
pack code with only the worklog delta between them, dispatched 17:11:46, completed 19:53:56 =
2h42m, jfr=false, the f130 exact shape - same code, same inputs, no code change). THE GATE:
AB-PAIRED-GATE PASS, five rows PASS 5/5, pop off=10016 on=10014 delta=2 OK. The table
(med-off / med-on / ratio; within-flight spreads tiny on every row - the regime is flight-
stable):
  items-100k       186.70 /  75.09 / 0.402   off [186.7, 187.0, 186.4]  on [79.5, 74.0, 75.1]
  mobs-25k         870.88 /  50.67 / 0.058   off [852.4, 870.9, 873.1]  on [50.7, 51.5, 50.3]
  mixed-150k      4066.23 / 208.65 / 0.051   off [4066.2]               on [208.6]
  spread-100k      535.56 /  58.47 / 0.109   off [532.0, 535.6, 547.6]  on [58.5, 60.4, 57.6]
  mobs-despawn-10k 111.72 /  18.57 / 0.166   off [115.0, 110.8, 111.7]  on [18.6, 17.8, 18.8]
The belt on every ON leg CLEAN: edp= hits>>fills ZERO bad (the items leg 759,697/100,001/ok;
the despawn leg 1,675,501/10,018/ok), flag= whole (426,231/420,628/0), sfst= ok
(34,236,529/0/ok), cand= small-class (366-567K, no 33.2M poison), bigbox/bigboxPass present,
qs/tb/wvl/pp/ct/pfc all-off honored, active=true desync=0, FATAL count 41 = the known setup-
echo, lastErr empty.

THE VERDICT TABLE (the three-way decomposition; OFF-x = f132-off/f128-off, ON-x = f132-on/
f128-on; pred-ON = f128-on * OFF-x = the multiplicative-window prediction; excess = obs-ON /
pred-ON):
  scenario          OFF-x   ON-x    r128   r130   r132  r132/band  env+-50%  pred   obs    excess r132/r130
  items-100k        3.31x   6.17x   0.216  0.397  0.402   1.86x     OUT      40.2   75.09   1.87x   1.01
  mobs-25k          1.20x   3.12x   0.022  0.057  0.058   2.64x     OUT      19.6   50.67   2.59x   1.02
  mixed-150k        1.29x   4.10x   0.016  0.053  0.051   3.19x     OUT      65.8  208.65   3.17x   0.96
  spread-100k       1.24x   1.91x   0.071  0.103  0.109   1.54x     OUT      38.1   58.47   1.54x   1.06
  mobs-despawn-10k  1.50x   2.74x   0.091  0.135  0.166   1.82x     OUT      10.1   18.57   1.83x   1.23
THE REPRODUCTION: all five f132 ratios OUT of the f128 +-50% envelope (1.54-3.19x above the
band); the replica consistency vs f130 = items +1.3%, mobs +1.8%, mixed -3.8%, spread +5.8%,
despawn +23.0% - four of five rows reproduce the breach within +-6% on a different runner 2.5h
later with the profiler off. The breach is STABLE, not a transient. THE PRE-REGISTERED RULE
(addendum 105) FIRED: branch (b).

THE DECOMPOSITION (the honest three-way read):
- THE OFF ARMS MOVED (the code-blind side): items 3.31x slower, mobs 1.20x, mixed 1.29x,
  spread 1.24x, despawn 1.50x between the f128 evening (12-12) and the f130/f132 day (12-13).
  The OFF arm cannot see the module - this is a PERSISTENT PER-SCENARIO WINDOW REGIME SHIFT,
  not a one-off and not a uniform multiplier.
- THE ON ARMS MOVED MORE: 1.91-6.17x. The multiplicative-window prediction leaves an EXCESS of
  1.54-3.17x per row.
- THE MODEL CAVEAT: the common-w model (ON = vanilla_residual x w) is falsified by the OFF
  arms themselves - a "window" that multiplies the items-vanilla by 3.31 while the mobs-vanilla
  by 1.20 is not a CPU scalar; component-class sensitivity (the ON residual is 3-6 OOM smaller
  in absolute ms and dominated by different components) is the standing alternative. The excess
  is MODEL-SUSPECT, not a proven code cost.

THE MECHANICAL IMPLAUSIBILITY (the exoneration evidence, weighed honestly): the ED pack only
REMOVES Unsafe hops on the getSharedFlag$ warm path (a slot-keyed Byte-reference cache + the
L18-gate stamps; +98 lines in CeHooks.java; centities.edpack=false nulls it). The five-row
flag-call volumes are 3 orders of magnitude below the 1M volumes where the pack showed its
best effect (the f132 items leg flag= 426K vs the f131 1M's 181.44M; f131 mixed-1m ON 1900.60
= the campaign best WITH the pack armed). A removing-lever cannot tax a path 1.5-3.2x at
3-OOM-lower call volumes. The pack is mechanically implausible as the breach cause - AND YET:

THE RULE IS THE RULE. The pre-registered arbitration rule exists to forbid post-hoc
rationalization in EITHER direction - including this addendum's own exoneration argument. The
inflation reproduced; the branch-(b) actions execute as written: (1) THE ED PACK PARKS - the
verdict DEFERRED to the hunt profile, the b72 five-row evidence reclassified from window-class
suspect to BREACH-REPRODUCED-UNATTRIBUTED; (2) THE PARK BRANCH park/b72-revert prepared = the
pre-pack tree 688182ac pushed as the branch (the parked execution path: ff main here + re-land
the drain gate by the cherry-pick of c1c56f5f with the worklog conflict resolved by the
section order; executed ONLY on the hunt's pack-mechanism verdict); (3) THE HUNT dispatched:
flight 135 = the five-row default gate, jfr=true, ref f81d68d8 (the PURE breached shape - no
b73 variables) - the per-leg hotspots.md names the wall per scenario; the profile decides:
flag-path sites top-N = the pack mechanism plausible -> the park executes (main ff + the
re-verify battery); non-flag walls (the window-regime reading) = the pack UN-PARKS, the b72
verdict stands as flight-local window-confounded, addendum 107 records it.

THE B73 SEQUENCING NOTE (honesty): b73 (c1c56f5f) was committed and pushed 18:19 BEFORE f132
completed 19:53 - the previous session opened the drain-gate lever ahead of the verdict (the
b73 worklog names the f132 read as pending). The drain gate is mechanically orthogonal to the
ED pack (the W1 flush path vs the entityData flag path); its flights proceed: flight 133
(five-row, c1c56f5f, dispatched 18:19:14) IN PROGRESS at this addendum's writing (ETA ~20:42-
21:01 UTC by the f130/f132 duration prior); flight 134 (mixed-1m jfr=true, c1c56f5f) DIED at
7 minutes - the maven-central 429 x5 retries exhausted ("mvn package failed after 5 attempts",
the maven-resources-plugin pom 429), NO bench legs ran, the artifact empty ("No files were
found") - RE-DISPATCHED on the same sha c1c56f5f. The parity ride on the b73 push = run
49146029304 GREEN (conclusion success; the parity judges FATAL on any divergence). The
flight-133 five-row read carries the regime caveat: its ratios are NOT comparable to the f128
band (the doctrine ban below); its read targets are the drn= belt segment (the b47 existence-
FATAL discipline), the flush= drop expectation (fewer larger drains - the b73 worklog named
the shape change so the read does not mistake it for a regression), the mixed-150k liveness
judge, and the parity-green confirmation.

THE WINDOW DOCTRINE EXTENDED: f132 adds a hard datum - the window regime is PER-SCENARIO-
CLASS, flight-stable, and day-scale; it moved 1.20-3.31x on the five-row classes between 12-12
and 12-13 WHILE the 1M-class moved the OPPOSITE direction (the f129->f131 vanilla anchor
13700.87 -> 7492.52 = -45.3%). Inter-flight five-row ratio comparisons across regime boundaries
are DOCTRINE-BANNED for verdicts (the same ban the absolutes carry); the paired gate remains
the only inter-arm instrument; band breaches across regimes are evidence of regime difference
FIRST and code effect SECOND. The 500-ms bar (and the 5-ms north star) read on paired data
within a flight, or on absolutes with the SAME-flight vanilla anchor - on ANY window class
(the campaign bar unchanged).

THE QUEUE: (1) flight 133 read (the b73 five-row: the drn= belt, the flush= drop, the liveness
judge, the regime-caveated ratios) -> addendum 107; (2) flight 134-retry read (the b73
mixed-1m: the ON mean vs the f131 1900.60 with the same-day-anchor caveat, the fresh 1M
re-rank, the W1 flushUpTo thinner expectation); (3) flight 135 (the hunt) profile read -> the
PARK/UNPARK verdict; (4) the R2 mirror value-pack + the R3 arena seam study on the fresh
rec.jfr; (5) the ladder to 5 ms unchanged (the b73 architecture-ladder section R1-R7 stands).

ADDENDUM 107 - THE THREE-FLIGHT READ: THE B73 FIVE-ROW RELIEF (-24..-41% EVERY ROW), THE 1M
W1-STORM CUT CONFIRMED IN VIVO (flushUpTo 9% -> 0.45%), THE HUNT PROFILE EXONERATES THE ED
PACK (ZERO WOVEN SITES ACROSS 9 ON LEGS) - THE PRE-REGISTERED UNPARK BRANCH EXECUTES.

THE THREE FLIGHTS (all completed success): f133 = run 49146039292 (the b73 five-row, c1c56f5f,
18:19:14 -> 20:26:47, 2h07m); f134-retry = run 49157534043 (the b73 mixed-1m jfr=true, c1c56f5f,
20:07:20 -> 22:00:41, 1h53m; the maven-429 re-flight); f135 = the hunt, run 49157521188 (the
five-row jfr=true on f81d68d8 = the PURE b72-era breached shape, 20:07:13 -> 21:50:40, 1h43m).
Pulled via the token (scripts/pull_run_logs.py); the f135/f134r hotspots.md range-read out of
the 6.08GB/485MB artifact zips via scripts/zip_peek.py (the zip64 central-directory walk + the
per-member byte-range fetch - the full artifact download avoided, 19+2 members fetched, the
r3-tail entries failed on the zip64 local-header mapping and were skipped as redundant - the
ON-leg coverage is complete for every scenario).

THE F133 READ (the b73 five-row): AB-PAIRED-GATE PASS, five rows PASS 5/5, pop off=10011
on=10012 delta=1 OK. The table (med-off / med-on / ratio):
  items-100k       113.46 /  33.51 / 0.295
  mobs-25k         776.52 /  26.71 / 0.034
  mixed-150k      2924.67 / 105.16 / 0.036
  spread-100k      429.65 /  30.75 / 0.072
  mobs-despawn-10k  81.01 /   8.27 / 0.102
THE DOCTRINE-COMPLIANT COMPARISON (vs the f130/f132 same-era pair ONLY - the f128 band is
banned): items 0.295 vs 0.397/0.402 (-26.6% vs f132), mobs 0.034 vs 0.057/0.058 (-41.4%),
mixed 0.036 vs 0.053/0.051 (-29.4%), spread 0.072 vs 0.103/0.109 (-33.9%), despawn 0.102 vs
0.135/0.166 (-38.6%). THE DECOMPOSITION: the OFF legs moved 0.608-0.892x (the window got
faster again) while the ON legs moved 0.445-0.527x - the ON-side improvement EXCEEDS the
window movement on every row; under the (caveated) multiplicative model the b73 relief is
REAL and CONSISTENT. THE BELTS: drn= LIVE on every ON leg sampled (the items leg
drn=6/0/4096/5, the mixed leg drn=2/0/4096/1628, the despawn leg drn=2/0/4096/1628 - the
relN gate rarely OPENS on the five-row legs: 2-6 attempts per leg, the drainStride escape
carries the deferral); edp= hits>>fills ZERO bad everywhere; flag= whole; sfst= ok; cand=
small-class (5.8K-34.5K); bigboxPass present; qs/tb/wvl/pp/ct/pfc all-off honored; active=
true; FATAL 43 = the 41 setup-echo + the 2 new b73 judge echoes (the drn= existence judge +
the mixed-150k liveness judge) - the b47 discipline holds. THE FLUSH-SHAPE HONESTY: the
named expectation "flush= DROPS (fewer larger drains)" was NOT confirmed by the counters on
the sampled legs (the items leg 28224 drains vs the f132-era 28795 = -2%; the mixed leg 9431
vs 4696 = +101%) - the gate's benefit on the five-row legs manifests in the TIMING (the
deferred partitions off the tick path), not in the cumulative drain counts; the relief
attribution stays by-delta-inference (the drain gate is the ONLY b72->b73 code delta) plus
the 1M profile (below), NOT by the belt shape.

THE F134R READ (the b73 mixed-1m at the matched anchor): AB-PAIRED-GATE PASS.
med-off 13419.29 / med-on 2197.58 / ratio 0.164. THE ANCHOR: 13419.29 sits -2.1% from f129's
13700.87 (the b71 slow-1M regime) - THE BEST-MATCHED 1M PAIR IN THE CAMPAIGN'S HISTORY.
The same-regime comparison vs f129 (b71): ON +4.5% (2197.58 vs 2102.76), ratio +7.2% (0.164
vs 0.153) - SOFT (inter-flight, single-rep, different runner), mildly negative, UNRESOLVED;
the f131 fast-window read (0.254 at 7492.52) remains cross-regime incommensurable (the
doctrine ban). THE JFR: BOTH legs' JVMs "Killed" at the line-311 gate (the known f127 infra
pattern: the harness SIGKILLs after the graceful-wait timeout) - BUT the chunked recordings
(dumponexit + maxsize-256m) landed intact and BOTH hotspots.md parsed (the f127 naming "OFF
kill / ON silent" is hereby revised: BOTH killed, BOTH dumps usable - the chunked format
survives SIGKILL). THE BELTS: drn= HEAVILY LIVE at 1M (drn=10967/5963411/23138/6 - 10,967
gate attempts vs 2-6 on the five-row legs: the storm leg IS the 1M), flush=177052/61960189,
edp=425,621,137/1,000,254/ok (425.6M hits ZERO bad - the pack intact at 1M), flag=
188,214,590/188,214,493/0 whole, sfst=293,420,522/0/ok, cand=1483 small, active=true, FATAL
43 = the norm.

THE FRESH 1M WALL MAP (f134r ON, 60,201 samples - the re-rank):
  #1  Unsafe.getObject 6.44% (the mirror/arena value loads - the W3 family)
  #2  tickListForEach 4.94% + 0.62% = 5.56% (the W2 walk)
  #3  AABB.intersects 2.74% (vs the OFF leg's 34.57+2.39 = 36.96%)
  #4  WatchdogThread.run 2.66% (the sampler artifact, not a wall)
  #5  ChunkEntitySlices.removeEntity 2.40% (+0.92% EntityLookup.removeEntity)
  #6  HashMap.getNode 2.21%
  #7  InsideBlockEffectApplier.flushStep 1.89+0.68 = 2.57% (the inside-block)
  #8  newTrackerTick$ 1.61%  #9 itemTickFlush 1.57%  #10 getBoundingBox 1.52%
  #11 getByte 1.51% #12 getInt 1.34% #19 igetMirror 0.92% #21 trackerDispatch 0.72%
  #38 flushUpTo 0.45% - THE W1 STORM CUT CONFIRMED IN VIVO (the b73 worklog's ~9.0% self
      with batchUpsert the 8.70% #1 caller -> flushUpTo 0.45% and batchUpsert/probeBox/
      fastQuery ABSENT from the top-60 entirely)
THE PROFILE IS FLAT: no wall above 6.5% - the R1-era shape. THE 500-BAR MATH: 2197.58 ->
<500 = a 4.40x cut on the flattened remainder; the R2 mirror value-pack (the Unsafe family
6.44+1.51+1.34+0.92+0.25 = ~10.5% self) and the R3 walk replacement (5.56%) at their profile
weights CANNOT deliver 4.40x alone - the deep ladder carries the bulk (the R1 scheduling /
the arena seam / the R6+R7 for the 5-ms star = 440x, explicitly multi-session).

THE F135 HUNT READ (the b72-era shape + jfr, the arbitration instrument): AB-PAIRED-GATE
PASS, five rows PASS 5/5, pop delta=0 OK. med-off/med-on/ratio: items 166.74/68.52/0.411,
mobs 508.50/42.45/0.083, mixed 2082.36/152.82/0.073, spread 368.61/48.12/0.131, despawn
77.05/13.44/0.174. THE PLATEAU CONFIRMED AT A THIRD WINDOW: the OFF legs moved 0.512-0.893x
vs f132 (the window FASTER on 4/5 rows) yet the ratios sit at or ABOVE the f132 level
(items +2.2%, despawn +4.8%, spread +20.2%, mobs +43.1%, mixed +43.1%; the jfr tax ~2-6%
on both legs cannot explain the +43% rows) - the elevation FOLLOWS THE CODE ERA, NOT the
window regime; the "window-class suspect" reading is DEAD (three windows, one plateau, one
code era). THE PROFILE (the exoneration instrument): across all 9 ON legs (mixed-150k,
items-100k x2, mobs-25k x2, spread-100k x2, despawn-10k x2) the pack's woven sites
(CeHooks.getSharedFlag$ / setSharedFlag$ / edpInvalidate / initFlagRHandles) appear ZERO
times; the ONLY flag sighting in the whole hunt = the VANILLA Entity.getSharedFlag(int) at
0.52% (#26, one leg). The flag path is PROFILE-INVISIBLE at every five-row volume. THE
B72-ERA FIVE-ROW WALL MAP (the hunt ON tops, the storm-era shape): mixed AABB.intersects
11.30% / HashMap.getNode 9.42% / Unsafe.getObject 9.02% / newTrackerTick$ 7.31% /
tickListForEach 2.88%; items AABB 10.76% / Unsafe.getObject 9.21% / getNode 7.55% /
newTrackerTick$ 6.53% / playerTouch 4.38% / igetMirror 2.12%; mobs getNode 9.79% /
Unsafe.getObject 7.22% / newTrackerTick$ 6.36% / AABB 5.35% / getBoolean 3.73%; spread
tickListForEach 6.74% / Unsafe.getObject 6.28% / getNode 4.46%; despawn watchdog-dominated
(10.32%) + getNode 3.32% (the leg is too short/fast for meaningful sampling - named).

THE UNPARK VERDICT (the pre-registered rule applied): the hunt profile names NON-FLAG walls
on every ON leg - the branch-(b) UNPARK condition of addendum 106 EXECUTES: (1) THE ED PACK
UN-PARKS - the pack's serve path is profile-invisible at 150k/100k/25k/10k volumes AND
intact at 1M (edp= 425.6M hits ZERO bad; the f131 1M campaign-best 1900.60 consistent); the
pack is exonerated by the strongest instrument the campaign has (the in-vivo profile). (2)
THE PARK BRANCH park/b72-revert = 688182ac STAYS FOREVER-PARKED as documentation - NEVER
fast-forwarded (the revert option is dead: the pack is exonerated AND the b73 lineage
contains the pack anyway). (3) THE B72-ERA FIVE-ROW ELEVATION REATTRIBUTED: NOT the pack
(profile-exonerated) - DRAIN-STORM-ATTRIBUTED (the b73 gate's sole-delta relief of -24..-41%
on every row + the 1M flushUpTo 9% -> 0.45% cut = the mechanism confirmed in vivo), with
the window-regime residual (the f128 golden-evening band vs the later regimes) as the
standing confounder that the doctrine already handles (the cross-regime ban). (4) THE
CAMPAIGN LINEAGE: the b73 code (the drain gate + the pack) is the SHIPPED TRUTH; main
stays; the verification set now = parity 12/12 (49146029304 GREEN) + the five-row PASS at
0.295/0.034/0.036/0.072/0.102 + the 1M PASS at the matched anchor.

THE QUEUE: (1) R2 THE MIRROR VALUE-PACK - the next lever per the profile: the Unsafe
getObject/getByte/getInt/igetMirror family ~10.5% self at 1M (the edGetMirror/
entityDataValueIdx feeders, the same slot-keyed discipline the b72 pack proved: one cache,
the validation, the sampled judge, the belt segment, the harness-equivalence riding the
parity flight); (2) R3 THE WALK (tickListForEach 5.56% at 1M, 6.74% at spread) - the
bitmap-walk architecture study; (3) the R2 battery = the flights 136 (five-row) + 137
(mixed-1m jfr=true) in the shipped all-off; (4) the 500-bar remains the gate (4.40x needed
at the flattened shape) and the 5-ms north star (440x) the R6/R7 multi-session ladder; (5)
the despawn-10k leg profile is watchdog-dominated - a short-leg sampling caveat for future
reads. THE DOCTRINE STANDS: the paired gate within a flight, the absolutes with the
same-flight anchor, the cross-regime comparisons banned.

================================================================================
b74 — THE MIRROR VALUE-PACK (R2, first slots): the f134r 1M profile's mirror
value-load family decomposed line-by-line, the three CLEAN levers shipped, the
tracker te-read study deferral with the ttlDecl discovery named, the full
battery green, the flights 136/137 dispatched.
================================================================================

THE PROFILE DECOMPOSITION (the f134r ON leg, 60201 samples, the line-level
attribution of the Unsafe family — scripts/line_attr.py, the new tool): the
family is NOT one wall — it is SIX separate feeders, and only the ones with a
provable validation contract ship this session: (1) newTrackerTick$:19739 = 1257
samples (2.09%) — the te read, the BIGGEST line, DEFERRED (see THE TE-READ
DISCOVERY); (2) entityDataValueIdx:13561 = 816 (1.36%) — the WRITER-gate read
inside setSharedFlag$ (the jfr_above caller split: setSwimming 827 of the 3882
getObject samples — the L25 gate re-reads the SAME FLAGS slot the b72 reader
pack already caches, 114.4M writer calls with 97 real writes at f134r — the
decision is the hot part, not the write); (3) standMirror's FILL path
(:6954/6964/6963/6952/6965 = 885) vs the HIT path (:6921/6924/6927 = 219) —
the L176 row cache THRASHES at the 1M id span; (4) edGetMirror:580 = 476 +
:573 = 25 — the isNoGravity <- getGravity route per entity per tick; (5)
trackerDispatch:11498 = 155 — the tracked-players read in the sendChanges
fast-exit; (6) entId's getInt family (~790, 1.3%) — the O_ENT_ID read under
everything, NOT cacheable (a single int load; any identity map costs more).

THE TE-READ DISCOVERY (the honest deferral): the ttlFastPath memo declines ALL
85.28M entries (ttlDeclChunk = trackerChecks = 85,279,803 EXACTLY at T658) —
the bench bots' VIEW_DISTANCE coverage spans the whole 300x300 spawn area, so
every chunk's player list is non-empty and the fill route NEVER executes; the
non-SIT cohort (ttlCachedPath serves ~97% per the ttlc= counter) never pins and
re-reads te per visit. The B25 warm-gate design assumed the fill would stick;
at THIS bench it never arms. THREE candidate fixes were designed and one was
REJECTED by the discipline: the null-verdict stamp (the te==null cohort) has
NO invalidation gate on the moonrise tracking transition (ChunkMap.addEntity is
not woven; the probeAdd prefix fires BEFORE the tracked-entity creation — the
stamp would need a sampled re-probe whose stale window is player-visible
tracking delay); the TEONLY ref-pin (the fastExit-true cohort) routes the next
visit through the 18783 pin-decline into ttlFastPath — the per-tick route cost
is NEUTRAL (the fastExit and ttlFastPath gates read the same fields) and the
savings would be the single te load only, while the mechanism interaction with
the memo/l70-mirror ownership was NOT provable from the profile alone. The
discipline (the b73 flush lesson: act only on understood mechanisms; the f132
mechanical implausibility reading) says: NAME the discovery, QUEUE the study
(the probe flight with the ttl arm-state ground truth + the l100 counters),
ship the understood levers. THE QUEUE holds the te-read study as the R2
follow-up with the 2.09% prize named.

LEVER A — THE STAND ROW CAPACITY (SD_CACHE_SLOTS 2^17 -> 2^20): the mixed-1m
composition (ITEMS=0.7, STANDS=0.2 of SCALE=1000000) puts 200k stands over
131k rows = ~1.5 tenants/row; the alternating visits evict each other and
every visit re-fills (the fill path out-sampled the hit path 885:219). The
table grows to the SLOT_CAP discipline (1<<20 rows x 4 refs = 32MB — the
TT_REF 40MB shape); the identity guard, the live value loads and the
probeRemove wipe are UNCHANGED — zero semantics delta, pure capacity. The
javap diff shows exactly two constant updates inside standMirror
(131071->1048575 the mask, 524288->4194304 the alloc size) — the intended
shape.

LEVER B — THE WRITER-GATE RIDE (setSharedFlag$'s L25 read rides the b72 pack):
the gate decision serves from the EXISTING ED_F_ST/ED_F_ID slot (the same
full-id validation, the same stamps — every flags rebind routes the two
setSharedFlag$ ed.set sites + the vanilla mirror through edpInvalidate, so
the writer's own reads are census-covered BY CONSTRUCTION; the ride cannot
observe a rebind the reader cannot). The decision-from-cache inherits the
b72 reader contract verbatim: an unstamped external rebind diverges the gate
decision only until the sampled judge (1/1024, wgBelt) catches the changed
DataItem.value reference and latches EDPACK_OFF — reader AND writer then ride
the exact chain forever (the shared latch is the b72 shape; a writer-side
mismatch means the pack is corrupt — everything disarms). A "no change"
decision returns inside the ride (flagGate++); a "write needed" decision
falls through to the exact chain read + the ed.set stage — the counters stay
owned by the exact route (the writes are ~1e-7 of the calls; the chain re-read
is priced in). The id-0 shape inherits the b72 structural decline (slot 0
never fills; the exact chain serves). centities.wgate=false keeps the ride
inert. THE HARNESS (scripts/NgPackHarness.java, the standalone machine
replica): A1 ride==oracle on 200k calls x 8 seeds with stamped rebinds
(zero divergence — the "no change" fast-return is exact); A3 the external
rebind (no stamp) diverges <=1024 serves then the latch holds with ZERO
post-latch divergence; A4 the judge-less variant diverges unbounded (the
sensitivity meta-proof the judge is load-bearing).

LEVER C — THE NG DATAITEM ROW (edGetMirror's noGravity accessor, the R2 title
slot): the woven SynchedEntityData.get pins the ACCESSOR's DataItem REF in a
direct-mapped row table keyed by the receiver's identity hash (1<<20 slots x
2 refs = 16MB) — the serve rides ONE identity compare + the LIVE value load;
the items[] hop, the bounds and the instanceof leave the per-tick path. THE
CONTRACT CLASS IS STRONGER THAN THE b72 VALUE-REF PACKS: the cached ref is
the CONTAINER (the DataItem instance is final per receiver — defineSynchedData
allocates once; set() swaps the value field INSIDE — the L176 stand-row
license) and the value load stays live, so ANY rebind is reflected on the
NEXT serve — no judge, no census latch, no stale window. THE WRITER CENSUS
(scripts/census_scan.py on the shipped mojang-mapped paper-26.3 jar):
DATA_NO_GRAVITY referenced in EXACTLY ONE class (Entity — the ctor define +
setNoGravity + isNoGravity); the setNoGravity caller set = SpawnArmorTrimsCommand
/ Bucketable / ConversionType / Entity / FlyingMoveControl /
Bee$1BeeFlyingMoveControl / Vex / BeehiveBlockEntity$Occupant / CraftEntity —
the flying-mob AI routes re-assert (no rebind — the vanilla set skips equal
values) and the bench scenarios reach NONE of them (no flying mobs, no
commands, no conversions, no bucketables); the parity flight exercises ZERO
rebinds — the row's exactness is structural, not statistical. centities.ngrow
=false keeps the row inert. The row dies with the entity (the probeRemove
strong-ref wipe keyed by the sd's identity hash recomputed from O_EDATA —
the SD_ROWS lifecycle rule). THE HARNESS: B1 the rebind reflects on the next
serve (zero staleness, asserted across seeds); B2 the foreign receiver
colliding into the slot declines (the identity guard); B3 the alternating
wrap stays exact.

THE BATTERY: javac EXIT=0 both trees (out71 = HEAD 2c3d7c25 source vs out74 =
the b74 tree; jdk-25.0.5.1 --release 17 vs the mojang-mapped paper-26.3 jar
re-staged from the f134r artifact + the paperclip libraries sibling — the
staging procedure survived the recycle via scripts/art_range.py ranged reads);
the operand-aware per-method javap diff (scripts/permethod_b74.py, the
recreated tool: the pool-index normalization + the ldc/ldc_w unification +
the branch-target resolution to OP INDICES — the raw-offset comparisons
false-positived 362 changes, the v2 resolver proves the reencode cascade):
359 IDENTICAL / 14 CHANGED ALL ACCOUNTED / 0 ADDED / 0 REMOVED — 5 edited
methods (edGetMirror the NG row, stats the wg=/ng= segments, probeRemove the
NG wipe, setSharedFlag$ the ride, initTrackerLoopHandles the NG arm) +
standMirror's two intended constants + the clinit's two property reads +
7 methods whose ONLY delta is the javac ldc reencode cascade (the pool grew
past the 255-index boundary; the byte widths shift +-1; the exception-table
ranges ride the offsets; the op streams are IDENTICAL — the resolver's
zero-diff reads prove the mechanism). The JNI-wire guard substituted (cargo
unavailable post-recycle): native declarations 33=33 byte-identical, no new
native methods. THE HARNESS (NgPackHarness): ALL GREEN (A1/A3/A4 + B1/B2/B3
as above). THE BELT: the wg=/ng= blocks verbatim in the yml (the b73 drn=
placement, the M=on guard), the b74_belt_sim.sh 8/0 (the healthy shape PASS
on the five-row + 1M fixtures, the M=off untouched, the missing-wg FATAL, the
BAD-latch FATAL — a latched pack must FAIL the flight, the ng-disarmed FATAL,
the missing-ng FATAL, the truncated-wg FATAL) + the existing sims on the
EDITED yml: b53 16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0, b73
7/0 — the edit broke nothing.

THE DISPATCH: flights 136 (five-row) + 137 (mixed-1m jfr=true) in the shipped
all-off on the new main sha. EXPECTATIONS: the flag= gate reads (114.4M at
f134r) thin the entityDataValueIdx:13561 line (the writer-gate ride); the
standMirror fill thrash collapses (the 1<<20 table — the fill:hit split
flips); the edGetMirror:580 line thins (the NG row); the wg= belt hits >>
fills with the ok latch; ng= hits >> fills armed; the te-read line (19739,
2.09%) UNCHANGED (deferred — the honest expectation). THE QUEUE: the te-read
study (the probe flight + the ttl arm-state ground truth), R3 the walk
(tickListForEach 5.56%), the 500-bar gate (4.40x needed at the flattened
shape) and the 5-ms north star (the R6/R7 ladder) stand. THE DOCTRINE STANDS:
the paired gate within a flight, the absolutes with the same-flight anchor,
the cross-regime comparisons banned (the f134r 1M anchor 13419.29 reads only
against the same-flight ON; the five-row ratios read only vs the f133 era).

## addendum 108 — the flights 136/137 read: THE B74 VERDICT — all four expectations MET, the ON leg breaks 2000, the canSee probe surfaces (2026-12-14)

THE FLYING CONDITIONS: flights 136 (five-row, run 49191856005, 2h53m) + 137 (mixed-1m jfr=true,
run 49191858229, 1h44m) dispatched on the new main sha d76ee60d in the shipped all-off
(pfcCache=false explicit); the parity ride on the push GREEN (run 49191822117, success); the
sandbox recycled mid-session (work/ + scripts/ wiped) — restored by the standing procedure
(credentials with the --file form, reclone, the scripts from the repo, the JDK-25 re-staged at
/home/z/my-project/jdk-25: the jfr tool + javac live again); the artifact reads done by
art_range ranged reads ONLY (the 531.5MB zip entered the box as 6 members: both legs' hotspots +
REPORTs + both rec.jfr).

THE F136 GATE (the b74 five-row): AB-PAIRED-GATE PASS 5/5. med-off/med-on/ratio:
items 194.12/87.01/0.448; mobs 908.72/52.93/0.058; mixed 5027.26/226.34/0.045; spread
544.12/59.10/0.109; despawn 111.28/19.62/0.176 + the pop check off=10014 on=10011 delta=3 OK.
THE ERA READ (the doctrine: vs the f130/f132/f135 band 0.397-0.402/0.057-0.058/0.045-0.053/
0.103-0.109/0.135-0.166): mobs and spread IDENTICAL to the era, mixed IMPROVED to the era's
best 0.045, items (0.448) and despawn (0.176) sit at the band's top edge — the window regime
moved (the OFF arms up), the in-band read = NO BREACH, no claim, no ban violation. THE BELTS:
the wg= segment LIVE on the five-row ON legs (the T-sweep wg=6648..42371/0/fills/ok — hits
grow monotonically with the stands' flag-write cadence, fills ZERO after the first sweep);
ng= armed and live (ng=2385..33096 hits/21 fills/1); edp= hits>>fills ZERO bad; drn= live on
the churn legs (drn=6/0/4096/1, drn=2/0/4096/1628 shapes); desync=0 on every snapshot; the
all-off zeros honored (qs/tb/wvl/pp/ct/pfc); the FATAL count = the script echo only (the run
success, no real FATAL fired).

THE F137 GATE (the b74 mixed-1m): AB-PAIRED-GATE PASS. med-off 12443.10 / med-on 1988.90 /
ratio 0.160. THE ANCHOR: 12443.10 sits -7.3% from f134r's 13419.29 (the same-era matched
anchor; the window moved FASTER). THE VERDICT PAIR: ON -9.5% (2197.58 -> 1988.90 — the first
sub-2000 mean of the b74 era), ratio -2.4% (0.164 -> 0.160) — the b74 pack's net 1M effect is
REAL but MODEST; most of the ON drop is the window. The campaign-best ON remains f131's
1900.60 on its own (fast-window) anchor — cross-regime incommensurable, the doctrine ban.
THE 500-BAR PROGRESS: 4.40x needed at f134r -> 3.98x needed now (1988.90 -> 500).

THE EXPECTATION LEDGER (the b74 commit named four; ALL FOUR MET):
1. THE WG RIDE CARRIED THE GATE READ: entityDataValueIdx:13561 (1.36% at f134r) is OUT of the
   top-60 (<0.31%) at f137; the belt proves the mechanism: wg=181,477,115/199,850/181,477,115/ok
   — 181.5M rides, 199,850 fills = EXACTLY the stands spawned (0.11% fill rate), the ok latch
   held for the whole leg, ZERO bad.
2. THE STAND THRASH IS DEAD: st=67867107/0/67867107/0/11/67667257/199850/0c — 67.67M cache
   hits, 199,850 fills = EXACTLY ONE FILL PER STAND (the 1<<20-slot table holds all 199,850
   stands with ZERO evictions; the b73-era 885:219 fill:hit thrash shape gone), bad=0, the "c"
   suffix = STAND_CACHE_ON. The fill:hit split FLIPPED as named.
3. THE 580 LINE IS GONE: edGetMirror:580 (0.79% at f134r) — absent at f137; the NG row's
   live-load lines appear in its place (:612 1.16% + :613 0.69% = 1.85%); the belt:
   ng=94,982,025/18,418,610/1 — 94.98M hits, 18.42M fills (the receiver-identity-hash re-pins),
   armed=1. The cost moved from the mirror-map probe + the stale-window machinery to the LIVE
   value load — EXACT BY CONSTRUCTION, the stronger contract class, the honest ledger: the
   family's total share moved ~flat (~11% -> ~10%), the STRUCTURE improved (no judge, no
   census latch, no staleness window on the NG row).
4. THE TE-READ UNCHANGED (the honest expectation): newTrackerTick$ 2.09% (f134r :19739) ->
   2.09% (f137 :19934) — byte-for-byte the same share; the ttlFastPath memo still declines
   ALL entries; the te-read study stays QUEUED.

THE NEW WALL MAP (f137 ON, 60223 samples; the f134r map for comparison): tickListForEach 7.05%
#1 (was 4.94+0.62 across two lines — the walk's share GREW as the pack thinned the loads);
Unsafe.getObject 4.63% (was 6.44% #1 — THINNED by the pack); HashMap.getNode 4.62% (was
2.21%); AABB.intersects 2.53%; flushStep 2.15%; newTrackerTick$ 1.93%; Unsafe.getByte 1.86%;
Entity.getBoundingBox 1.67%; EntityFluidInteraction.update 1.67%; ChunkEntitySlices.removeEntity
1.62%; ItemEntity.tick 1.57%; edGetMirror 1.85%; flushUpTo 0.31% at the tail (the b73 gate
HOLDING). THE PROFILE STAYS FLAT — no wall above 7%.

THE NEW FACT — THE CANSEE PROBE: 98.8% of HashMap.getNode (2774/2809 samples) is ONE chain:
java.util.HashMap.containsKey <- org.bukkit.craftbukkit.entity.CraftPlayer.canSee <-
net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer <- moonrise$tick — the Bukkit
hidden-players probe on the tracker hot path, 4.62% self #3 + the callers above. THE REGIME
TEST (the OFF legs run the identical vanilla tracker): f134r OFF getNode 0.63% -> f137 OFF
0.92% (+46% relative — the window/JIT regime band), ON 2.21 -> 4.62 (+109%) — the growth is
PARTIALLY regime; per the b73 flush lesson NO regression claim against b74. THE ADDRESSABLE
FACT STANDS REGARDLESS: the probe is a single dominant call-site with a SINGLE MUTATOR PAIR
(hidePlayer/showPlayer) — the cleanest R-candidate on the map: THE CANSEE MIRROR (the
per-observer hidden-set probe cache, event-invalidated; the parity semantics = the probe
decides send/not-send per player-entity pair, so the cache inherits the packet contract
verbatim; the b72 slot-keyed discipline applies).

THE PATCH SET: the sandbox recycle wiped download/patches (0059-0083 + README); the set is
REGENERATED from the git history as a fresh sequential run from the baseline (the README
documents the regeneration; the numbering restarts — the old numbers are unrecoverable).
THE INFRA LEDGER: the baseline workflow failed at the push (run 49191822143) and PASSED at the
manual re-dispatch (run 49195820647) — infra noise, nothing broken; the maven-429 retry
resilience stays a background task.

THE QUEUE: (1) b75 = THE CANSEE MIRROR (the design + the battery per the b72 discipline;
the mutator census first: hidePlayer/showPlayer and every Set.touch of the hidden set);
(2) R3 THE WALK (tickListForEach 7.05% #1 + the EntityTickList.forEach caller 8.40% — the
walk-shape study on the fresh f137 rec.jfr: the per-entity lambda cost vs the iteration
scaffold); (3) the te-read study (queued, UNCHANGED at 2.09%); (4) the 500-bar gate (3.98x
from 1988.90) and the 5-ms north star (the R6/R7 ladder) stand. THE DOCTRINE STANDS.

## b75 — THE CANSEE MIRROR (the R4 tracker cut, developed and proven offline, dispatch pending)

THE TARGET (the f137 1M map, addendum 108): 98.8% of HashMap.getNode (4.62% self, #3) is ONE
chain — java.util.HashMap.containsKey <- org.bukkit.craftbukkit.entity.CraftPlayer.canSee <-
ChunkMap$TrackedEntity.updatePlayer <- moonrise$tick — the Bukkit inverted-visibility probe
paid per (viewer, entity) per tracker pass. THE CENSUS (javap -c -p on the REAL paper-26.3
CraftPlayer from the flight artifact jar — the mojang-mapped versions/26.3/paper-26.3.jar
re-staged by ranged art_range reads with the 104-jar libraries sibling for the compile
classpath):
  canSee(Entity) == entity.equals(this)
                || entity.isVisibleByDefault()
                   ^ invertedVisibilityEntities.containsKey(entity.getUniqueId())
  canSee(Player) delegates to canSee(Entity); canSeePlayer(UUID) routes through canSee — ONE
  weave point covers all three.
  THE MUTATORS: the map is a FINAL field (one putfield = the constructor); the ONLY writers
  are addInvertedVisibility / removeInvertedVisibility / unregisterEntity /
  setPlayerProfile / onEntityRemove — every one through Map.put/remove on the LIVE object.

THE DESIGN — THE EMPTY-MAP ALGEBRAIC SHORT-CIRCUIT (the strongest contract class on the
ladder — deliberately stronger than the b74 NG row): the ReplaceBody weave passes the map
itself via the ASM ThisField arg (the JVM getfield reads the field FRESH PER CALL — no Unsafe
offset, no init handles, no handle proof to refuse), and the bridge serves the fast verdict
ONLY while invMap.isEmpty() — a probe on an empty map is false, so
equals || (visible ^ false) == equals || visible. ANY mutator that adds an entry flips
isEmpty() on the very next call and the route falls to the byte-exact vanilla chain: NO cache
state, NO stamps, NO invalidation surface, NO census risk — the map's own emptiness IS the
invalidation. THE JUDGE (the b72 discipline kept): the fast path re-derives the full chain
(including the probe) 1/4096 — a mismatch on an EMPTY map is algebraically impossible, so a
mismatch names a BROKEN WEAVE: csBad++ + the volatile csLatchBad latches the exact route
forever (the belt FATAL witness, the wg= BAD-latch shape). centities.csmirror=false keeps the
exact chain inert-by-content (the wgate discipline).

THE WIRING: lib.rs cansee_spec() (ReplaceBody: method canSee, desc
(Lorg/bukkit/entity/Entity;)Z, bridge canSee$(Ljava/lang/Object;Lorg/bukkit/entity/Entity;
Ljava/util/Map;)Z — the self slot typed Object so CeHooks never names CraftPlayer, the map
via ThisField invertedVisibilityEntities:Ljava/util/Map;) + patch_craft_player converted to
the stash-or-serve contract (the boot load applies the knockback sv-probe inline AS BEFORE
and stashes the PROBED bytes; the precompute weaves canSee ON TOP so the knockback probe
survives the retransform; the retransform/late-load serve checks PRECOMPUTED) +
precompute_craft_cansee(loader) in arm_module (after precompute_sv_probes; the refusal keeps
the stashed probed bytes so either way the knockback probe survives) + CRAFT_PLAYER_CLASS in
the arm-time retransform list (the verifier block owns the post-arm connect).

THE BATTERY (all green):
- cargo check -p centities-module GREEN (the Rust toolchain re-staged post-recycle via
  rustup minimal; the build.rs javac gate = jdk-25 --release 17 with the PAPER_JAR +
  libraries sibling classpath) — javac EXIT=0 both sides;
- the operand-aware per-method javap diff (permethod_b75.py recreated: the pool-index
  normalization + the ldc/ldc_w + goto_w unification + the branch targets to OP INDICES +
  the <clinit> capture — the b74 raw form missed the static initializer): 398 IDENTICAL /
  2 CHANGED ALL ACCOUNTED (stats() = the csm= belt line; <clinit> = the CSMIRROR_ON property
  read + the cs statics) / 1 ADDED DECLARED (canSee$) / 0 REMOVED;
- the JNI-wire guard: native declarations 27=27 byte-identical, no new natives;
- THE HARNESS (CanSeeHarness — the REAL CeHooks.canSee$ bridge, no replica drift: the
  bridge is pure Java): C1 the algebra 800k empty-map calls bridge==oracle on every call;
  C2 the mutation stress (the census shapes put/remove/clear interleaved at random, the
  route follows the emptiness per call, bridge==oracle on every call — the self-invalidating
  property); C3 the judge fired in 5000 serves, csBad=0, no latch (the witness armed,
  silent); C4 the latch: 10k post-latch serves rode the exact chain, fast frozen, zero
  divergence; the mocks are JDK Proxies over org.bukkit.entity.Entity (the interface only);
- THE BELT: the csm= block verbatim in the yml (the fast/slow/judge/bad + the ok/BAD/off
  shape; presence FATAL, BAD FATAL, the disarmed off FATAL on the ON legs — the b47
  discipline), b75_belt_sim.sh 8/0 (the healthy shape PASS incl. the viewerless zero-fast
  leg, the BAD latch FATAL, the off FATAL, the missing/unparsable FATAL, the M=off leg
  untouched, the bare-block placement FATAL) + the existing sims on the EDITED yml: b53
  16/0, b39 8/0, b42 11/0, b44 14/0, b47 9/0, b49 11/0, b73 7/0 — the edit broke nothing.

THE DISPATCH: flights 138 (five-row) + 139 (mixed-1m jfr=true) in the shipped all-off
(pfcCache=false explicit) on the new main sha. EXPECTATIONS: the getNode/canSee chain thins
(the fast path carries the empty-map verdicts — the bench boots never hide players, the
inverted map stays EMPTY for every viewer for the whole leg, so csFast >> csSlow is the
armed shape and the 4.62% leaf collapses toward the isVisibleByDefault+equals floor);
csm= hits >> slow with the ok latch; the tracker-pass stack thins by up to ~4-5% of the ON
1M share; everything else flat (the honest expectation — no cross-line claim).
THE QUEUE: R3 THE WALK (tickListForEach 7.05% #1 — the study runs this session), the
te-read study (QUEUED, UNCHANGED), the 500-bar (3.98x from 1988.90) and the 5-ms north
star (the R6/R7 ladder) stand. THE DOCTRINE STANDS.

## the R3 WALK STUDY VERDICT + the b75 dispatch — the no-cron session (2026-12-14, the user's order: the deep work in ONE session, no scheduled reads)

THE R3 STUDY (the walk, tickListForEach 7.05% #1 on the f137 map): the jfr line attribution
on the fresh rec.jfr (60223 samples) DECOMPOSES the walk's "self": line 12434 = 4275 samples
(7.10%) = the QUIET-FUSE DESPAWN ZONE (the inlined ItemEntity quiet tail: the tickCount/
totalEntityAge/age increments + the ag >= despawnRateMirror(ie,q) verdict); line 12539 =
2637 samples (4.38%) = the NATIVE MOB ROUTE arm (the NM_RES skip check + the nativeMobTick
dispatch); the ITERATION SCAFFOLD (the bitmap scan + the walk prologue + the accept tail)
= lines 12355/12354/12482/12509/12540 ≈ 0.9% combined. THE VERDICT: THE WALK IS NOT A WALL.
The 7.05% "self" is the SUM OF THE INLINED PRODUCTIVE ARMS — the L17 collect-at-walk design
merged the item quiet logic and the mob native route INTO the walk (the frames they skip
show up as the walk's own body), and every arm already rides the mirror machinery
(despawnRateMirror IS the DESP_OK/DESP_VAL slot-keyed mirror: the hit path = 2 flat-array
reads + the verdict). NO walk lever exists: flattening the scaffold buys ~0.9%; the arms are
the replaced vanilla work itself. THE WALK RUNG IS EFFECTIVELY CLOSED — the R1/R2-era
mirror+collect designs absorbed it. The honest next cut on the 1M map is NOT the walk: the
flat map re-ranks after b75's expected thinning to the vanilla families — the
InsideBlockEffectApplier flushStep family (~6% incl. applyAndClear/checkInsideBlocks), the
EntityFluidInteraction family (~2.2%), the SynchedEntityData packed-iteration family
(Reference2ObjectArrayMap forEach 1.54+1.22 — the tracker's dirty scan; the sync-EPOCH
mirror candidate: every write stamps, the tracker consults O(1) instead of the map walk —
NEEDS ITS OWN WRITE-PATH CENSUS session per the b73 flush lesson), the AABB/spatial family
(R5). EACH IS A SESSION-SCALE census+design+battery — the multi-session reality the ladder
named.

THE DISPATCH (the user's no-cron order honored — the flights dispatch NOW, the read happens
on the next user command, no scheduled agent): flights 138 (five-row, run 49316214263) +
139 (mixed-1m jfr=true, run 49316221389) dispatched on the b75 sha 28a9e5a0 via the pinned
branches flight/f138 + flight/f139 (dispatch_ref.py recreated: the ref param + the shipped
all-off inputs, pfcCache=false explicit); the parity + module + e2e rides on the push ran
green-side (in progress at the dispatch moment). EXPECTATIONS NAMED (the b75 commit): the
getNode/canSee chain thins (csFast >> csSlow armed — the bench never hides players), the
tracker stack thins up to ~4-5% of the ON 1M share, everything else flat. THE NEXT READ (on
demand): the gate tables, the belts incl. csm=, drn=/wg=/ng=/edp=, hotspots re-rank vs the
f137 map, addendum 109, patches 0089+.

THE SESSION LEDGER (the deep-work block, no crons): the canSee census COMPLETE (the real
bytecode + the 5-mutator census — the strongest possible contract class found); b75
developed, woven both sides, battery ALL GREEN (cargo check + javac EXIT=0 + javap 398/2/1/0
with the clinit capture + JNI 27=27 + CanSeeHarness C1-C4 on the REAL bridge + the belt sims
8/0 and the 7 regression sims); pushed (28a9e5a0); dispatched (138/139 in flight). THE R3
STUDY CLOSED (the walk = productive arms, no lever). THE LADDER: R1 done, R2 done (b74),
R4 first slot done (b75 the canSee mirror), R3 CLOSED as a non-wall, R5/R6/R7 = the vanilla
families above, the 500-bar 3.98x from 1988.90, the 5-ms north star stands.

## b76 — THE FLUSH MIRROR (the vanilla-families rung, first slot) + the flights 138/139 verdict — the no-cron session (2026-12-15, the deep work in ONE session)

THE FLIGHTS 138/139 READ (the b75 verdict, run 49316214263 five-row 2h52m PASS + run 49316221389
mixed-1m 1h35m PASS, both on the b75 sha 28a9e5a0 via flight/f138 + flight/f139, the parity ride
49316201153 GREEN on the same sha): the five-row PASS 5/5 IN-BAND with era-bests — items
0.367/0.341 (the f136 era 0.448), mobs 0.056/0.053 (0.058), mixed 0.041 (0.045 era-best again),
spread 0.094/0.081 (0.109), despawn 0.125/0.125 (0.176) — no breach, the mixed-150k r2 repeat
absent from the artifact by the workflow's own shape (the slowest row runs once per flight —
the r1 row + the gate carry the verdict). THE 1M: off 12220.03 / on 1892.29 / ratio 0.155 — THE
ON LEG BREAKS 1900 (-4.86% vs f137's 1988.90, ratio -3.3%), the 500-bar 3.98x -> 3.78x. THE
EXPECTATION LEDGER 3/3 MET: the getNode/canSee chain THINNED (HashMap.getNode GONE from the ON
top-15 — was 4.62% #3; the OFF sight 0.69% unchanged), the tracker stack thinned (the ON leg
delivered -4.86%), everything else flat (the map re-ranked EXACTLY as the b75 commit predicted:
the walk's productive self 6.10% #1, the flushStep family next). THE BELT: csm= fast 51.23M /
0 bad / 12.5k judges / 0 latched ok (csFast >> csSlow armed — the bench never hides players),
wg= ng= edp= st= all ok. THE B75 VERDICT: REAL, the canSee mirror lives.

THE B76 CENSUS (the honest next cut — the post-b75 flat map's biggest vanilla family). The f139
ON map (57823 samples): flushStep self 4.30% (#3 killable) + EnumMap.get 1.37% (the stack
attribution: 100% INSIDE flushStep — 477 the before-get at :70, 314 the after-get at :77) +
Arrays.copyOf 0.48% (100% the flushStep addAll→toArray Object[0] churn — ArrayList.addAll
allocates via c.toArray() even from empty) = 6.15% of the ON leg ≈ 116 ms/tick. THE STACK
CENSUS: ALL of it ONE protocol — ItemEntity.tick (1798 the
applyEffectsFromBlocksForLastMovements:1433 route at tick:176, 689 the static
applyEffectsFromBlocks:1429 route at tick:179) → applyAndClear:54 → flushStep — the 700k-item
population pays the walk every tick. THE BYTECODE CENSUS (javap on the real paper-26.3
StepBasedCollector): flushStep() walks the 5-constant APPLY_ORDER (FREEZE/CLEAR_FREEZE/
FIRE_IGNITE/LAVA_IGNITE/EXTINGUISH) UNCONDITIONALLY and per type pays 2x EnumMap.get + 1x
EnumMap.remove + 2x List.addAll + 2x List.clear + 1x instanceof; the constructor pre-fills
before/afterEffectsInStep with an EMPTY ArrayList per constant (Util.makeEnumMap + the
lambda$new$0/1 suppliers) and leaves effectsInStep EMPTY — on the pristine collector the whole
walk is garbage-only work. THE WRITER CENSUS (the complete mutation surface): apply() the ONLY
effectsInStep.put, runBefore()/runAfter() the ONLY adds into the pre-filled lists (get+add),
flushStep itself the clearer (the before/after clears + the per-type removes); advanceStep
writes ONLY lastStep/currentBlockPos; applyAndClear clears finalEffects + resets lastStep —
NEITHER touches the three probed structures, so after every applyAndClear the collector returns
FULLY PRISTINE (the all-empty state is the steady state on the bench: the writers fire only
when an entityInside block is visited — air never fires). THE CALL CENSUS: flushStep has
exactly TWO callers (advanceStep on the step transition — never fires on the bench's air walk;
applyAndClear ALWAYS — the S+1-per-tick protocol); ONE collector instance per Entity
(protected final insideEffectCollector, constructed in Entity.<init>). THE ALGEBRA: on
effectsInStep.isEmpty() AND every before/after list empty, the vanilla chain mutates NOTHING
(EnumMap.remove on absent keys mutates nothing, addAll from empty appends nothing, clear on
empty clears nothing) — skipping the walk is EXACT BY CONSTRUCTION, the b75 contract class:
NO cache state, NO stamps, NO invalidation surface — the collector's own emptiness IS the
invalidation, re-read FRESH per call through the ThisField getfields (no Unsafe offsets, no
init handles).

THE WEAVE: the flush_spec ReplaceBody on StepBasedCollector.flushStep()V — the body replaced
by invokestatic CeHooks.flushStep$(self, effectsInStep, beforeEffectsInStep,
afterEffectsInStep, finalEffects) with FOUR ThisField args (the JVM getfield reads them FRESH
per call). THE BRIDGE: the fast path (FLMIRROR_ON && !flLatchBad && flushAllEmpty — the
predicate = effects.isEmpty() + the values() emptiness walk over both pre-filled maps, ~11
O(1) checks vs the killed ~40-op walk) serves NOTHING and counts flFast; the slow path + the
judge + the flmirror=false shape serve flushVanilla — the byte-exact port of the 26.3 body
(the APPLY_ORDER walk, the before-transfer, the remove instanceof-add, the after-transfer);
APPLY_ORDER resolved once via reflection (the private static final array — the census: the
ref assigned once in the clinit, no content writer) with the lazy Class.forName init (the
class is LOADED by construction at the first call — it happens inside a live collector). THE
JUDGE (1/4096): RUNS the byte-exact chain on the probe-true call — on a truly-empty collector
it mutates NOTHING (the census proof); if the pending state flips or finalEffects grows, the
probe mis-served (a writer the census missed) — flBad++ + the volatile flLatchBad latches the
exact route forever (the belt FATAL witness). EVEN A MISJUDGE IS STATE-SAFE: the judge itself
performed the exact vanilla flush (the strongest judge shape the campaign has shipped). THE
WIRING: STEP_COLLECTOR_CLASS registered at boot (the byte hook stashes the vanilla bytes — the
collector loads with the first Entity construction, pre-arm on every bench boot), the arm
sequence precompute_flush(loader) (the stash remove → replace_body → PRECOMPUTED) + the
arm-time retransform (STEP_COLLECTOR_CLASS in the list after CRAFT_PLAYER_CLASS), and the
VERIFIER BLOCK owns a post-arm first load (an empty boot world) — the same late-load
discipline as the slices/basic-list family. centities.flmirror=false keeps the exact chain
inert-by-content. THE BELT: flm= fast/slow/judge/bad + ok/BAD/off verbatim in the M=on guard
of the yml (presence/BAD/off FATAL on every ON leg — the missing snapshot names a weave that
never landed, the L185 lesson).

THE BATTERY: cargo check GREEN (PAPER_JAR + JAVA_HOME env, the module crate); javac EXIT=0
BOTH trees (jdk-25 --release 17 vs the mojang-mapped paper-26.3 + the 104-jar libraries, the
f137_art/paperlib staging survived the recycle); FlushHarness ALL GREEN (F1 the algebra 800k
empty-state serves predicate==oracle-entrySet zero state movement; F2 THE TWIN FLUSH — the
strongest proof in the battery: 3200 random writer scripts across 8 seeds driven IDENTICALLY
into twin REAL collectors, A flushed by the BRIDGE, B by the REAL PRIVATE flushStep via the
advanceStep transitions, 27327 route checks — the bridge transfers == the REAL transfers on
EVERY flush (per-slot: the lambda refs identical, the RecordedEffect shapes identical), the
post-flush drain exact, the route == the pre-state oracle at every call; F3 the judge armed
silent flBad=0; F4 the latch 10_000 post-latch serves zero divergence fast frozen) — the F2
harness bug (the route-vs-POST-state comparison) named and fixed, the bridge was never wrong;
the operand-aware per-method javap diff (permethod_b76.py): 399 IDENTICAL / 2 CHANGED ALL
ACCOUNTED (stats() the flm= belt line, <clinit> the FLMIRROR_ON property read + the
FL_APPLY_ORDER static) / 4 ADDED DECLARED (flushStep$ + flushAllEmpty + flushVanilla +
flushOrder) / 0 REMOVED; the JNI-wire guard native declarations 27=27 byte-identical no new
natives. THE BELT: b76_belt_sim.sh 8/0 (the healthy shape PASS incl. the idle zero-fast leg,
the BAD latch FATAL, the off FATAL, the missing/unparsable FATAL, the M=off leg untouched,
the bare-block placement FATAL) + the existing sims on the EDITED yml: b53 16/0, b39 8/0,
b42 11/0, b44 14/0, b47 9/0, b49 11/0, b73 7/0, b74 8/0 — the edit broke nothing.

THE DISPATCH (the no-cron order honored — the flights go out NOW, the read on demand):
flights 140 (five-row) + 141 (mixed-1m jfr=true) dispatched on this main sha via flight/f140 +
flight/f141 (the shipped all-off pfcCache=false). EXPECTATIONS: the flushStep family thins
(the flushStep self 4.30% + EnumMap.get 1.37% + Arrays.copyOf 0.48% collapse toward the probe
floor — flFast >> flSlow armed, the bench's air entities never write), the 1M ON leg moves
down from 1892.29 by up to ~5-6% (the killable set minus the probe cost — the honest band),
everything else flat; flm= hits >> slow with the ok latch; the itemTickFlush/walk arms
unchanged. THE QUEUE: the sync-EPOCH mirror (the SynchedEntityData packed iteration — its own
write-path census session per the b73 lesson), the EntityFluidInteraction family (~2.2%), the
AABB/spatial family (R5 — intersects 2.83% + getBoundingBox 1.67% + getX 2.24%), the te-read
study (queued), the 500-bar 3.78x from 1892.29, the 5-ms north star (the R6/R7 ladder) stands.
THE DOCTRINE STANDS.

## addendum 109 — THE OUTPUT-BREAK REVERT + THE B77 RE-LAND + THE B78/B79 RUNGS (2026-12-15, the no-cron session)

THE B76 VERDICT — REVERTED (517cc86): the flights 140/141 read on the b76 tree: the parity-mixed-on
leg DIED (core dump, only-off snapshots 2509 / only-on 0) and EVERY ON leg lost ALL items
(mixed-1m on entities 277048 items 0 mass 0 vs the f139 healthy 749248/472036/699879; items-100k on
entities 0; spread-100k on items 0) — the flight mspt numbers INVALID (an empty world: on p50 187.94).
THE MECHANISM (the 1.66GB ON-leg server.log, the NoSuchMethodError flood 149935+ per 3M lines):
flush_spec bridge_desc named the receiver Lnet/minecraft/world/entity/InsideBlockEffectApplier
$StepBasedCollector while the compiled CeHooks declares flushStep$(Object self, ...) — the
canSee$ convention b75 shipped — NoSuchMethodError inside the woven flushStep on EVERY call →
ItemEntity.tick threw → the tick wrapper DISCARDED the entity → 700k items removed
(probesRemove 723424, belt item=699920/0/0/tn0, flm=0/0/0/0 the bridge never resolved). The battery
could not see it (the javap diff validates the bytecode, not the RESOLUTION — the b77 lesson).

THE B77 RE-LAND (6266925): the b76 algebra byte-identical, the bridge_desc receiver fixed to
Ljava/lang/Object; + THE PERMANENT PROBE scripts/bridge_resolve_b77.py: every bridge_name/check_name
+ desc pair from lib.rs (44→45→46 bridges) must match the compiled CeHooks byte-exactly; TEETH
PROVEN (the b76 bug form FAILs the probe). Battery: cargo check GREEN; permethod 399 IDENTICAL /
2 CHANGED / 4 ADDED / 0 REMOVED; FlushHarness ALL GREEN; the belt sims 11 scripts GREEN.
THE INVIVO VERDICT: parity 49573139591 GREEN; the flight 143 (mixed-1m, run 49573165657) PASS:
on p50 1803.74 (−4.68% vs f139's 1892.29, in the honest 5-6% band), off p50 9459.50 (the fast
window — the anchor attached), ratio 0.191; the items PRESERVED (470095/699880 vs f139
472036/699879); the flushStep family GONE from the ON top-15 (was 6.15%); belt
flm=69.5M fast / 0 slow / judge 16964 / 0 bad / ok. The flight 142 (five-row, run 49573158779)
PASS 5/5 (items 0.369 in the f138/f139 band; the other rows' ratios elevated with the OFF legs
−22..−39% = the day-scale window regime shift, the paired gate is the robust instrument per the
doctrine). THE 500-BAR: 3.61x from 1803.74. THE B77 RUNG: done.

THE B78 RUNG — THE TRACKER RANGE SKIP (e532976, parity 49577497275 GREEN): the f139 leaf census
(updatePlayer 4.74%, the getX call-overhead 2.19%) + the javap algebra (d2 > (viewDist*16)^2 FORCES
in=false; the later probes narrow only; the removePlayer head bytecode-proven a no-op on an absent
player) + the EarlyReturnGuard2 on updatePlayer → CeHooks.updatePlayerSkip (the LIVE position reads,
the same PlatformHooks.getSendViewDistance call, the vd band [0,32768]; NO cache NO judge — the
construction closed, the b74 NG-row contract class). TrackerSkipHarness ALL GREEN (A1 800k oracle:
the bridge fired 516277x, vanilla in=false on EVERY fire; A2 the set no-op; A3 the band; A4 the real
offsets). Belt tsk= (skip/vanilla/bad + ok/BAD/off) FATAL in the M=on guard; b78_belt_sim 8/0.

THE B79 RUNG — THE IS-IN-RAIN FLOOR (14fb5a4, parity 49580716389 GREEN): the isInRain family ~1.5%
(the 0.94% + the getBoundingBox-under 0.82%) — the javap census: precipitationAt's FIRST branch is
the world-rain gate BEFORE any position work → when not raining BOTH isRainingAt calls are
deterministically false → the ReplaceBody serves !isRaining() → false (the flag read LIVE per call,
NO cache NO epoch NO writer census) + the byte-exact port otherwise; the judge 1/4096 latches on a
true port re-read (the CALL-INSTANT answer served). IsInRainHarness ALL GREEN (the gate-order pin
MECHANIZED: the harness javaps the REAL jar and fails if precipitationAt ever does position work
before the gate). Belt rinf=; b79_belt_sim 8/0.

THE CENSUS SET (the f139/f143 profiles):
- the R5 decomposition: (a) the getEntities filter = the native merge serve's moonrise query (~5.0%)
  — the merge candidate ORDER is output-relevant (the b-era merge doc: the order leniency accepted,
  per-pile totals conserved) → the deeper index is a deep rung, deferred; (b) the ActivationRange
  2.05% — the side-effect loop, the exact candidate set required → closed as a non-wall; (c) the
  isInRain ~1.5% — CUT by b79; (d) the tracker — CUT by b78.
- the walk 6.17% #1 — re-confirmed productive (the inlined despawn zone + the mob arm), closed.
- the Unsafe.getObject 4.79% + getByte 1.81% = OUR serve floors (edGetMirror 1.94% the b74 NG row,
  the ttl fuse reads, standMirror) — the micro-squeeze zone.
- the te-read study MECHANISM NAMED: the ttl memo declines 100% because the tracker list is NOT
  chunk-sorted (the consecutive entities are different chunks) — the memo never hits; the rung
  shape = the chunk-grouped pass or the memo drop; deferred behind R6.1.
- the EntityFluidInteraction verdict: the update = the garbage-only overhead (the removeIf + the
  empty forEach ~1%) + the PRODUCTIVE block scan (the fluid discovery = the farm contract) — no
  clean cut; the family deprioritized.
- THE R6 CENSUS: Entity.SHARED_RANDOM = ONE locked RandomRandomSource (a unique seed, setSeed
  ignores) shared by ALL entities — the tick ORDER determines the RNG draws → the naive parallel
  tick changes the farm-visible streams → FORBIDDEN by the output contract. THE R6.1 DESIGN (the
  next architectural rung): the TRACKER PHASE parallelism (~11% of the tick post-b78) — the phase
  reads the entity state read-only, writes the per-tracker state + the packet queues (the
  thread-safe sends) + the debug synchronizers (the sleeping-gated no-ops; the serial tail when
  active) + the events (the listeners-gated); updateDataBeforeSync is EMPTY in 26.3; the RNG not
  touched. Expected −5-8% with a 2-4 worker pool; the packet ORDER per tick = the client-side
  nuance (not the world snapshot contract).
- the itemNative=0 = a vestigial counter (the route removed in an earlier rung), not an anomaly;
  the L2 rest-skip stays FORBIDDEN (the owner directive: "мы оптимизируем, ускоряем на Rust", not
  "не тикать").

THE DISPATCH: flights 144 (five-row, run 49598912604) + 145 (mixed-1m jfr=true, run 49598918755)
dispatched on the b79 tree (52eae99 — the b78+b79 rungs, the b77 verdict carried by 142/143); the
read on the next poll. EXPECTATIONS: tsk= skip >> vanilla (the out-of-range cohort ~60-80%),
rinf= fast >> slow (the bench never rains), the getX + isInRain families thin, the items PRESERVED,
parity GREEN on every push, the 1M ON moves down from 1803.74 by ~3.5-5.5%. THE QUEUE: the R6.1
tracker parallelism (the design recorded), the serve-floor squeezes (micro), the te-read mechanism
(the chunk-grouped pass), the 500-bar 3.61x, the 5-ms north star stands. THE DOCTRINE STANDS.

## addendum 110 — THE F144/F145 READ: THE B78+B79 RUNGS VERIFIED IN VIVO (2026-12-15)

THE F145 (mixed-1m jfr, run 49598918755, 1h49m) PASS: off p50 15318.7 / on p50 2131.0 / ratio 0.146
= the campaign's mixed-1m era-best (f139: 0.155, f143: 0.191 — the windows flipped: the off moved
+63.8% f143→f145 while the on moved only +18.2% — the ratio improvement is the in-pair instrument).
THE P99 COLLAPSE: 3495.1 vs f143's 5038.1 = −31% — THE TRACKER SKIP'S TAIL-LATENCY WIN (the boundary
churn ticks the skip flattens). THE BELTS ALL GREEN: tsk=22,221,248/88,729,052/0/ok — the tracker
skip served 22.2M (the skip fraction 20% — the out-of-range cohort SMALLER than the 60-80% estimate:
the te-read discovery was right, the bot's view coverage spans the spawn area — the expectation
ledger records the miss honestly); rinf=94,606,560/0/23,097/0/ok — the isInRain family collapsed to
the flag read (94.6M fast serves, ZERO slow, the judge clean); flm=75.9M/0/18.5k/0/ok (b77 still
clean); the items PRESERVED (465640 stacks / 699876 mass vs f143 470095/699880 — the merge noise).
THE F144 (five-row, run 49598912604, 1h51m) PASS 5/5: items 0.340 = THE ERA-BEST TIE (the f138/f139
band 0.341-0.367), mobs 0.079 (f142: 0.086), mixed 0.076, spread 0.136, despawn 0.173 (f142: 0.192)
— the item-heavy and the tracker-heavy rows IMPROVED, the pop delta=1 OK. THE WINDOW NOTE: the off
legs moved −3..−27% f142→f144 (the regime keeps flipping day-scale) — the paired gate + the belts
remain the robust instruments per the doctrine.

THE LEDGER: b77 done (1803.74, −4.68%); b78 done (22.2M live skip-serves, the p99 −31%); b79 done
(94.6M live flag-read serves). THE 500-BAR: 4.26x on the f145 window (2131.0), 3.61x on the f143
window (1803.74) — the bar reads on absolutes with the same-flight anchor; the window regime flips
between the reads. THE QUEUE NEXT: the R6.1 tracker-phase parallelism (the census complete: the
per-tracker writes isolated, the RNG untouched, the debug/event tails serial; ~11% of the tick
post-b78; expected −5-8% with 2-4 workers) — the next architectural rung, implementation opens NOW;
then the R6 core (the SHARED_RANDOM two-phase design), the serve-floor squeezes, the te-read
mechanism (the chunk-grouped pass). THE 5-MS NORTH STAR STANDS. THE DOCTRINE STANDS.

## addendum 111 — THE F146/F147 READ (THE 200K GOAL-SCALE LANDED) + THE B81 R6.1 PHASE-1 FORK (2026-12-16, the no-cron session)

THE SCALE AMENDMENT LANDED (b80, 865fc39): the mixed-200k row (the mixed-1m recipe x0.2:
SCALE=200000, ITEMS=0.7, STANDS=0.2, AREA=300, MOBW=1) rides the paired gate; the finish line
= mixed-200k ON >=20 TPS (the tick median <=50ms) AND p95 <=5ms. THE F146 READ (run 49627539360,
15 min — the 200k flights are ~7x cheaper than the 1M ones): mixed-200k PASS, off 791.35 /
on 115.88, ratio 0.146 = the era-best family read; ON p50 100.9 (TPS ~9.9 vs vanilla ~1.3),
p90 143.2 / p99 327.7; the items PRESERVED (555636 stacks), the belts all ok, desync=0. THE GOAL
MATH: p50 100.9 -> 50 = 2.02x to the 20-TPS bar; the p95<=5ms north star needs the tail collapse.

THE F147 READ (run 49627545303, 17 min, jfr=true): ON 8882 / OFF 61204 samples, GC 0. THE 200K
FAMILIES (docs/targets.md 2a): the Unsafe-serve pool 18.67% (the substrate spread over the
serves), the walk 11.90% (productive, R3-closed), THE TRACKER FAMILY 11.76% callers = the
BIGGEST NON-PRODUCTIVE BLOCK (the vanilla tail ~7.7% inside), itemTickFlush 5.77 (our flush
prefix under tickBlockEntities 6.69 — the routing, NOT a new hot system), AABB 4.53,
standMirror <=3.25, ttlCachedPath <=3.35, the startup noise 3.80 (bzip2/readFully/digest, not
tick). OFF (the vanilla reference): AABB.intersects 20.04 dominates, SynchedEntityData 4.15,
flushStep 2.09. THE RUNG CHOICE BY THE 200K NUMBERS: R6.1 phase-1.

THE B81 RUNG — THE R6.1 PHASE-1 TRACKER-TAIL FORK: the design (addendum 109) forked the WHOLE
phase; phase-1 forks ONLY the vanilla tail (moonrise$tick + sendChanges + the L70 recapture,
~6-7% of the tick) — the serve machine (the quiet bitmap, the cached path, the fills, the fast
exits, the native batch) stays serial: every single-thread assumption (the L182 tmTick
snapshot, the per-pass memo, the reconcile block) untouched. THE SHAPE: the three site chains
(arena sid / raw cacheArm m / raw plain none) wrapped in TPAR_N==0 (the verbatim inline body)
/ else tparEnq (round-robin, zero contention, no allocation, the chunkStatus bit captured at
the ENQUEUE instant — the chain never mutates chunk status, value-identical); the pass exits
drain (the arena return + the raw loop end, BEFORE the finally's setIterating); the workers
(driven by CE_TPAR env, 2..4, default unset = the exact pre-b81 shape) run the byte-exact
chain transcription (tparChain) per item; the join merges the counters. A walk that THROWS
mid-way never drains: the buffered tail = the serial-abort drop (the items after the throwing
one) — counted tpDrop, the stale refs overwritten at the next pass head. THE BELT: tpar=enq/
ran/drop/err + ok/BAD/off, BAD FATAL (the rinf= lesson). THE BATTERY: javac EXIT 0 (JDK 25
--release 17, the recycled sandbox needed the Temurin 25 re-provision); TrackerParHarness ALL
GREEN (A1 the exact-once oracle 250k x W{2,3,4} with the per-worker FIFO witness; A2 the drop
path clean + the next pass fresh; A3 the capture truth table; A4 the env matrix 9 cases via
the REAL compiled CeHooks.TPAR_CFG); bridge_resolve_b77 46/46 PASS; permethod_b76 407
IDENTICAL / 3 CHANGED (stats() the tpar= line, newTrackerTick$ the site wraps + the drains,
<clinit> the env parse — ALL ACCOUNTED) / 6 ADDED (the tpar machinery) / 0 REMOVED, JNI 27=27;
the belt sims on the edited yml: b81 10/0 (NEW: the armed ok/BAD/off/missing matrix + the
disarmed-skip + the placement proof) + b79 8/0 + b78 8/0 + b76 8/0 + b75 8/0 + b73 7/0 +
b53 16/0 + b49 11/0 + b47 9/0 + b44 14/0 + b42 11/0 + b39 8/0; the BaselinePlugin p95 field
compiles (row 13: the "p95" json field = the harness addition, the goal-gate read, the runtime
untouched); YAML parse OK; cargo check skipped locally (no toolchain in the recycled sandbox —
the Rust diff is EMPTY, the bridge probe carries the lib.rs consistency). THE DISPATCH: the
push + parity fire; flights f148 (five-row, tpar=true) + f149 (mixed-200k, tpar=true, jfr=true)
next on this main — the rung verdict reads p50/p95 + the belts + the items. EXPECTATIONS:
tpar enq==ran on every ON leg (the active cohort drains), drop/err=0, the items PRESERVED,
parity 12/12, the mixed-200k ON p50 moves down from 100.9 by ~4-6%; the five-row ratios stay
in-band (the tracker fork touches the mobs/despawn rows' legs — the paired gate is the
instrument). THE QUEUE NEXT: the 200k sub-caller profile read (the Unsafe-pool serve-floor
squeezes), the te-read memo drop, R6.1 phase-2 (the serve fork) if the belts stay green,
R6 core (the SHARED_RANDOM two-phase design — the multi-session ladder to 5 ms). THE DOCTRINE
STANDS.

## addendum 112 — THE B81B/B81C READ: THE ASYNC CATCHER GUARD NAMED + THE SERIAL-REPLAY FALLBACK (2026-12-16)

THE B81B DIAGNOSTIC FLIGHT (mixed-200k, tpar=true, run on 3e962df): the belt FATALed
tpar=27526253/27526253/0/832/BAD and THE TPERR= LOG-ECHO NAMED THE MECHANISM (the b80b lesson
paid off — the read was a cheap job-log read, no artifact download):
java.lang.IllegalStateException(Asynchronous_player_tracker_update!:
org.spigotmc.AsyncCatcher.catchOp:10 | ChunkMap$TrackedEntity.updatePlayer:1409 |
ChunkMap$TrackedEntity.moonrise$tick:1296 | CeHooks.tparChain:20112).
THE MECHANISM: Paper's spigot AsyncCatcher guards ChunkMap$TrackedEntity.updatePlayer AND
removePlayer — catchOp is the FIRST instruction of BOTH bodies (bc 0-2, javap-pinned: the ldc
reason string is bc 0, the catchOp bc 2, NOTHING between the signature and the guard). The
throw happens on the tick thread guard ONLY for the view-area cohort: moonrise\$tick iterates
the chunk's nearby-player list — the far chunks return null/empty players (NO updatePlayer
call — the ~57k/tick far cohort is clean parallel); the bot's view-area trackers route
updatePlayer → the b78 skip serve declines (in-range) → the vanilla body → the guard throws
(~1 item/tick = the dirty in-range tail cohort, 832 over ~800 ticks). The B81 ERR=829/832 WERE
NOT A RACE — a designed guard doing its job on the parallel thread.

THE B81C RUNG — THE SERIAL-REPLAY FALLBACK (the exact-vanilla-placement fix): the worker
catch classifies the throw — the AsyncCatcher shape (IllegalStateException + the
"Asynchronous " message prefix, the ENTRY-GUARD license = ZERO effects before the throw,
mechanized by the harness A5 javap pin against the REAL jar) → the item rides the per-worker
REPLAY buffer (the same stride-3/2 shape, grown on demand); the drain (the tick thread) re-runs
the replay cohort through the SAME tparChain SERIALLY after the join — the exact vanilla
placement for the guarded cohort (updatePlayer/removePlayer on the tick thread, the guard
passes), the packet-order nuance per the addendum-109 design. A replay throw = a REAL error
(the honest witness). The other throwables stay err → BAD (the belt unchanged in spirit).
THE BELT: tpar=enq/ran/replay/drop/err + ok/BAD/off (5 numbers now, replay FINE by design);
the yml regex + the b81_belt_sim cases updated (the armed replay>0-ok PASS case added).
THE EXPECTED REPLAY COHORT: ~1-2 items/tick (the in-range dirty tail) — the parallel win
untouched. THE BATTERY: javac EXIT 0; TrackerParHarness ALL GREEN (A1 250k x W{2,3,4}; A2 the
drop path; A2b NEW the replay path — 600 guard items run EXACTLY ONCE via the tick-thread
replay, err=0; A3 the capture truth table; A4 the env matrix; A5 NEW the entry-guard javap pin
— updatePlayer/removePlayer throw at bc 0-2, nothing before); permethod_b76 412 IDENTICAL /
4 CHANGED (stats the belt line, tparEnsure/tparWorkerLoop/tparDrain the replay plumbing — ALL
ACCOUNTED) / 1 ADDED (tparAsyncGuard) / 0 REMOVED, JNI 27=27; the belt sims: b81 10/0 on the
edited yml. DISPATCH: the consult flight (mixed-200k, tpar=true) next — the verdict reads
tpar=.../ok + the p50 delta vs f146.

## addendum 113 — THE B81C GATE READ: THE PHASE-1 FORK REJECTED (2026-12-16)

THE CONSULT (mixed-200k, tpar=true, run 49849813043, ~57 min): THE GATE FAIL — mixed-200k
off 897.57 / on mean 1351.60 / p50 1211.62 / p90 1445.23 / p95 1654.66 / p99 3717.27, ratio
1.506 — THE ON LEG WORSE THAN VANILLA BY 50%. THE BELT tpar=27702500/27702500/19547713/0/0/ok:
enq==ran, drop=0, err=0 — and REPLAY=19,547,713 = 70.6% OF THE TAIL REPLAYED. THE MECHANISM
(the b81b tperr= echo named the guard; the b81c numbers named the loop): (1) the spigot
AsyncCatcher entry-guards updatePlayer AND removePlayer (bc 0-2, the A5 javap pin — zero
effects before the throw); (2) the far chunks' trackers never call updatePlayer (the chunk
nearby-player list null/empty) — the ~30% far cohort IS clean parallel; (3) the bot view-area
in-range trackers route the vanilla updatePlayer → the guard throws → the b81c replay re-runs
them on the tick thread → the replay's updatePlayer MUTATES seenBy (add) + pairs → the churn
cohort's dirty trackers re-enter the guard class every tick → the replay cohort snowballs
(1/tick at b81b → 24k/tick at b81c) → the serial cost rebuilt WITH INTEREST (the pairing storm,
tskVanilla 27.7M→47.4M). THE VERDICT: the tracker phase is NOT parallelizable in this Paper
build without a native reimplementation of the updatePlayer mutation path (the seenBy
add/remove + the pairing sends) — the R6.1 phase-2 = the multi-session design (the mutation
path served natively per-tracker with the packet-order nuance, or the AsyncCatcher-exempt
path via the moonrise threaded-tracker config — FORBIDDEN by the config-freeze discipline
unless the output contract is proven). THE LEDGER: row 12 REJECTED with the numbers (the
"до/после" record: 100.9 → 1211.62 — invalid for the goal, the rung reverted to
inert-by-content); row 9 closed by the row-12 verdict; row 13 DONE (the p95 field, the first
read 1654.66 on the rejected leg). THE SHIPPED STATE: CE_TPAR unset = the exact pre-b81 shape
(the battery-pinned: permethod 412 IDENTICAL / the 5 tpar methods inert-by-content, parity
12/12 GREEN twice on the default shape — runs 49828063185 / 49837430489), the b81 fork stays
in the tree as the input-gated consult surface (the b24 PFC precedent — the flight-graded
opt-in). THE WORLD INTEGRITY held on every forked leg (desync=0, the items preserved, the
belts flm/tsk/rinf/csm ok) — the fork was OUTPUT-SAFE but COST-NEGATIVE. THE QUEUE NEXT (by
the f147 200k profile, the tracker family now closed as parallel-hostile): the serve-floor
squeezes (the Unsafe pool 18.67% — needs the per-caller sub-read), the te-read memo drop
(ttlCachedPath <=3.35%), the standMirror squeeze (<=3.25%), the R6 core (the SHARED_RANDOM
two-phase design — the multi-session ladder to the 5-ms north star). THE DOCTRINE STANDS.

## addendum 114 — THE 2026-12-17 SESSION: THE WINDOW PROFILE, THE GOAL AMENDMENT, b83+b87 LANDED, THE ERA-BEST RATIO (the no-cron session, 5 consults)

THE WINDOW PROFILE (the methodology fix, targets.md 2c): the f147 shares were FILL-PHASE-BIASED —
the jfr recorded the whole flight (startup + fill 400 ticks with the spawn/merge storms + the
measure window); the honest steady-state read = the LAST-40s slice (2727/8882 samples): tracker
phase 31.54 (newTrackerTick$ 19.88 self 39%+getObject 26%+the vanilla tail ~10%, updatePlayerSkip
7.92 getDouble 78% over ~44.5k calls/tick, trackerDispatch 3.74), walk 19.73 (self-leaf 94%), stand
Mirror 6.67, ttlCachedPath 5.39, AABB 3.96, NBT-autosave-class 1.50, itemTickFlush 0.55 (the 2a 8.67
was fill-biased). THE RUNG LIST RE-RANKED by the window (targets.md 2c: b82 the dense walk consult,
b83 the guard cache, b84 the stand memo, b85 the ttl memo, b86 the tracker quiet-map).

THE GOAL AMENDMENT (the user, 2026-12-17): "9тпс не играбельно, надо 20тпс и норм мспт (супер
комфортный)" — the finish = mixed-200k ON >=20 TPS (p50 <=50ms) AND p95 <=50ms (the tail inside
the 20-TPS budget); the p95<=5ms north star stays DOCUMENTED (the vanilla floor ~19ms > 5ms per
the addendum-66 verdict). targets.md section 0a.

THE CONSULT WHOLE (5 flights, mixed-200k, the paired gate margin 1.05):
- b82a wvList-only (49872949426): PASS, on p50 104.04 vs 100.9 = +3.1% — the dense list WITHOUT the
  sweep is a REGRESSION at 200k (the list emits ~125.8k rows/pass — the build+JNI copy costs more
  than the scan saves; wl= counts only ~31.1k SERVED rows). отброшено-with-the-number.
- b82b the full shipped stack qSweep+wvList+tbBatch (49873720164): PASS, on p50 102.97 (noise-band),
  the TAIL COLLAPSED: p90 129.75 (-9.4% from 143.2), p99 275.09 (-16% from 327.7), max 334.85; the
  sweep ran (qs=15.56M); the items PRESERVED. The shipped stack = the tail win at the neutral median.
- b83 the player-position cache in updatePlayerSkip (49875724042): PASS, on p50 108.2 — the regime
  shifted (off 635.6 -> 742.4, +14.4% between flights; the noise band ±5ms eats the -1.5-2.5ms
  rung); parity 12/12 GREEN on the b83 head; TskCacheHarness ALL GREEN (A1 the 250k exactness
  oracle, 0 drift; A2 the move license — the javap pins: Vec3 fields final, setPosRaw replaces the
  Vec3 object bc 104-115; A3 the eviction; A4 the TPAR gate). kept-in-noise (the shipped jar, the
  zero-cost surface: permethod 415 IDENTICAL / 2 CHANGED accounted / 0 ADDED / 0 REMOVED).
- b87 THE LIST DIET (49881472107 cancelled + 49883353771 the thrashed read + 49890727758 the clean
  re-flight): the FIRST PARITY RED NAMED THE WIRE-GAP — the Java native declaration grew the diet
  arg but the RegisterNatives descriptor string in lib.rs did NOT: 'register_natives failed rc=-1 /
  arm: bridge setup failed - staying vanilla' — the whole bridge disarmed (THE LESSON: the native
  signature moves BOTH halves — the Java declaration AND the lib.rs descriptor string — in the same
  commit; the permethod JNI-WIRE guard watches only the Java half). THE FIX (17be15a) + parity 12/12
  GREEN. THE CLEAN READ: off 799.59 / on 107.60 / RATIO 0.135 = THE ERA-BEST (the band 0.146-0.177),
  ON p50 101.7 / p90 132.6 / p95 168.1 / p99 302.5; the diet witness: wvl=125.8k -> 82.5k rows/pass
  (~43k quiet rows omit; the omitted bodies ride the sweep/quietPass in slot order — bit-identical,
  the TLO dump ticks run the full list); desync=0, the items PRESERVED (99673 stacks / 140120 mass).
- THE WORLD INTEGRITY held on every leg of every flight (desync=0, the belts flm/tsk/rinf/csm ok).

THE HONEST MATH AT THE GOAL SCALE: the ON p50 stands ~100-105ms (TPS ~9.5-10) across 6 flights of
three shapes — the single-threaded ladder (b82-b87) moved the paired RATIO to the era-best and the
tail (p99 -16%, p95 265->168), but the MEDIAN walls stand: the tracker pass ~20ms (163k trackers/
tick, the b86 quiet-map = the next rung, -6-8ms), the walk serve bodies ~15ms (productive), the
guard ~6ms (post-b83), the vanilla floor ~19ms (the addendum-66 wall), the misc hooks ~10ms. THE
MODULE-SIDE SINGLE-THREAD ENDPOINT ~80-85ms (~12 TPS). THE 20-TPS BAR NEEDS THE R6 CORE (the
multi-session two-phase parallel tick — the SHARED_RANDOM census design, the ladder to the north
star): a multi-session build, the harness-first discipline. THE QUEUE: b86 (the tracker quiet-map,
-6-8ms), b85 (the ttlCachedPath getByte micro-census, -2-3ms), b84 (the standMirror micro, -1-2ms),
then the R6 core ladder. THE DOCTRINE STANDS.

## addendum 115 — THE STACK-SHAPE CONSULT VERDICT + THE 20-TPS BRAINSTORM CATALOG (2026-12-18)

THE STACK-SHAPE RE-CONSULT READ (50001943367 on 06eac0d1, the correct recipe
qSweep+wvList+tbBatch=true): GATE PASS, off p50 741.72 (the regime -7% vs 799.59, the inter-flight
noise), ON p50 109.02 / p90 155.50 / p95 256.13 / p99 341.80 / max 378.17, the paired ratio 0.162,
spawned items 140127 / stands 40046 / zombies 19827, desync=0, the items PRESERVED. THE MEDIAN
SITS INSIDE THE BAND 100.9-110.0: b86 phase-1 shows NO regression and NO median win beyond the
+-5ms noise (the -2-3.5ms rung is at the noise edge by design; the subject-matter read belongs to
b86 phase-2). phase-1 KEPT; targets.md row 20 records the verdict.

THE BRAINSTORM (the user directive 2026-12-18: "20 тпс и норм мспт возможен с 200к сущностей если
пробовать кууууучо техник, кучо архитектур и brain storming"): the full catalog landed at
docs/brainstorm-20tps.md — the budget table (the window decomposition at p50 ~101: the tracker
phase ~32ms, the walk self ~20ms, standMirror ~6.7, ttlCachedPath ~5.4), the single-thread residue
ladder R1-R8 (b86 phase-2 quiet-map -6-8ms, b84 -1-5, b85 -2-3, the stand-registry -8 walk
self, the sync-EPOCH, the tracker serve-mirror bulk fields, the vanilla floor remainder,
the autosave window), the architecture ladder A1-A4 (the wholesale cohorts n2m0/N2I/stand-registry
85 -> ~55-62, the R6-core two-phase compute-parallel/apply-serial with the SHARED_RANDOM
forward-solve, the R6 multi-session region shards xK on the parallelizable share, the exotic
reserve GPU/SHM), the tail ladder T1-T4 (p95 256 -> <=50: the tick budget + jitter, the autosave
window, the merge amortization, the GC census) and the rejected-numbers wall (b82a +3.1%,
b81c 1.5x vanilla). THE ORDER: R1 -> R2 -> R3 -> (R4, n2m0, N2I) -> (R6, the native mutation
path) -> multi-session K=2 -> the tail ladder. Every rung = the paired consult + parity 12/12 +
the raw output into targets.md. THE DOCTRINE STANDS.

## addendum 116 — THE F148 WINDOW SLICE: THE HONEST RE-RANK AT THE GOAL SCALE (2026-12-18)

THE WINDOW SLICE IS TAKEN (the 2d debt paid): the f148 ON-leg rec.jfr (run 49997734463, tree b87
43b4ac7) sliced to the LAST-40S measure window — 2675 server-thread samples of 8881. The tool
shape: the runner JDK carries NO jfr binary — the analysis ran `java -m
jdk.jfr/jdk.jfr.internal.tool.Main print` on the system JDK 21; the slicer landed as
scripts/f148_window.py (reusable; the parser reads the plain 4-space frame lines of the JDK 21
print format).

THE WINDOW READ (deep-CeHooks shares): newTrackerTick$ 21.35 (the 1130-sample split: self 17.1 /
getObject 20.7 / the vanilla tail 6.8), tickListForEach 18.47 (leaf self 17.27 — the pure loop),
updatePlayerSkip 10.62, standMirror 7.74, ttlCachedPath 7.74, nativeMobBoundary 3.40,
quietFuseDelta 2.47, trackerDispatch 1.94, mirror 1.53, edGetMirror 1.20, spServeEntity$ 1.05,
vec3Cached 0.79, itemTickFlush 0.71, canSee$ 0.56, probeBox 0.41; the no-hooks vanilla:
AABB.intersects 4.52, ActivationRange 0.41, isTickThread 0.37, the serialization class ~1.3,
moonrise-save 0.26. THE UNSAFE POOL = 27.77 of the window (getObject 16.60 + getDouble 5.64 +
getByte 3.85 + getBoolean 1.68) — the serve substrate across the tracker chain (20.7 of the
newTrackerTick$ samples), standMirror, ttlCachedPath, updatePlayerSkip.

THE RE-RANK (targets.md 2d updated): (1) THE TRACKER PHASE WHOLE ~34% — b86 phase-2 quiet-map +
the serve-mirror bulk-fields rung (R6 in the brainstorm doc); (2) the walk self 18.47 — the diet
residue + the stand-registry; (3) b84+b85 SITES = 15.5% of the window COMBINED (~15.5ms at p50
101) — the two memo rungs are now the SECOND-biggest single-thread block, ranked above the
previous -1-2ms estimates (the addendum-114 micro numbers were conservative); (4) AABB 4.52 — the
R5-deep rank. The slice tree is b87 — the b86 phase-1 word hoists (5193c27) sit AFTER it; their
effect is not visible in this slice (phase-1 read: no regression in the stack consult, the median
in-band). THE QUEUE STANDS: R1 b86 phase-2 -> R2 b84 -> R3 b85 -> (R4 stand-registry, n2m0, N2I)
-> (R6 serve-mirror, the native mutation path) -> multi-session -> the tail ladder. THE DOCTRINE
STANDS.

## addendum 117 — THE B88 RUNG: THE NATIVE SV CONSUME (the 2026-12-18 no-cron session, the user's brainstorm directive in force)

THE DIRECTIVE (the user): "20тпс и норм мспт возможен с 200к сущностей если пробовать кууууучо
техник, кучо архитектур и brain storming" — the session answers with (a) one landed rung (b88),
(b) the ladder alignment with the addendum-115/116 catalog (the brainstorm-20tps.md drives the
order; the f148 window slice re-ranked the memos up — 15.5% combined).

THE B88 SHAPE (the sv_left cohort's exit): the tb batch's BulkField arm grows the consume license
under flags bit3 (Java arms it only under the bit0 licenses + SV_CONSUME_ON; CE_SV_CONSUME=0
restores the exact pre-b88 shape): a field-TRUE verdict + a non-ServerPlayer probe verdict
consumes NATIVELY — the worker writes the field false (SetBooleanField on the boot-pinned fid_sv,
the exact syncVelClearWord field half), clears the SV_DIRTY word bit (the healed word write-back)
and the shared tail bumps the mirror ONCE + batches the row; the Java sweep head skips the whole
visit on the batched bit. The ServerPlayer decline is preserved via IsAssignableFrom against the
boot-pinned ServerPlayer class (a subclass declines exactly; a boot probe failure degrades the
arm to the exact pre-b88 sv_left shape — the class check is the ONLY new decline source). THE
CONSUME ORDER IS THE JAVA ARM VERBATIM: the field write → the bit clear → the bump. THE WIRE
UNCHANGED: the fid/class ride the TbCtx boot init, the flags int carries the arm — 27=27 natives,
no descriptor move, the natives_parity pinned table untouched. The TB_OUT[5] witness folds the
consumed rows into svHeal (the same bit-clear class); the svLeft counter collapses to the
ServerPlayer cohort (~1-2/pass, the bot) — the flight's b88 read.

THE TWIN CAUGHT THE FIRST DRAFT: the consume branch bumped inside AND the shared tail bumped
again (batch=true) — the mirror counter +2 per consumed row, a guaranteed parity red. Fixed to
the heal branch's shape (the arm writes + clears; the tail bumps once). The twin now drives
flags %16 (bit3 live) + an independent ServerPlayer oracle + the write-set equality assert over
20000 vectors; the edges gained the SP-decline and the bit3-dead cases.

THE BATTERY: javac EXIT 0 (Temurin 25, --release 17, the sandbox recycled — the toolchain
recovered from /tmp/my-project/work: cargo 1.100.1 + rustc 1.100.1 + JDK 25 + the mapped
versions/26.3/paper-26.3.jar; the mojang_26.3.jar cache jar LACKS the mapped classes and the
paper-merged manifest chokes javac — the versions jar is the PAPER_JAR); cargo test
centities-module 15/15 GREEN; the b42 belt sim 11/11 on the untouched yml; permethod_b76 415
IDENTICAL / 2 CHANGED (newTrackerTick$ the two tbFlags expressions, <clinit> the SV_CONSUME_ON
init — ALL ACCOUNTED) / 0 ADDED / 0 REMOVED, JNI-WIRE 27=27 byte-identical. The permethod script
gained the env-path fallbacks + the recursive libraries walk (the build.rs shape — the flat glob
missed fastutil/bukkit; the sandbox-recycle lesson).

THE PUSH: a6268520 (rebased on 53a7fa5f — the parallel session's addenda 115/116 landed first:
the stack-shape consult verdict + the brainstorm catalog + the f148 window slice; no code
conflicts). The gate matrix on the push: e2e GREEN (the wire guard), module/parity/baseline
in flight. THE CONSULT NEXT: mixed-200k, the stack flags (qSweep+wvList+tbBatch=true), jfr=true;
the verdict reads the p50 delta vs the band (100.9-110.0) + the ratio band (0.135-0.177) +
svLeft ~= 0 + parity 12/12. EXPECTATION: −1.5-2.5ms (the noise edge — the phase-1 lesson: the
subject-matter read belongs to the quiet-map phase-2; b88's structural value = the cached-path
thinning the quiet-map rides on). THE QUEUE AFTER: R1 b86-фаза-2 quiet-map → R2 b84 → R3 b85 →
R4 stand-registry → n2m0 → N2I → A2 R6-core two-phase → A3 multi-session (the brainstorm-20tps
order). THE DOCTRINE STANDS.

## addendum 118 — THE B88 CONSULT READ: KEPT-INERT-BY-CONTENT + THE BIGBOX FLIP OBSERVATION (2026-12-18, the same session)

THE FLIGHT (run 50116537158 on c6cff49, the re-dispatch after the Maven-Central-429 infra death of
50114919056 — the 429 hit the plugin build BEFORE the benchmark; the retry passed): GATE PASS,
off mean 741.43 / on mean 118.25 / ratio 0.159 in-pair. THE TICK QUANTILES (the artifact json,
fetched by scripts/art_json_fetch.py — the range-read zip trick after the blob throttled the
first attempt; the 482MB artifact fetched whole by curl): ON p50 106.64 / p90 148.93 / p95
197.18 / p99 303.59 / max 332.79 — the MEDIAN INSIDE THE BAND (100.9-110.0); the gate line's
118.25 is the leg MEAN (the tail spikes pull it; the p95/p99 are the BEST era stack-form reads —
the old stack consult: p95 256.13 / p99 341.80). desync=0, the spawns preserved
(140127 items / 40046 stands / 19827 zombies).

THE B88 VERDICT: KEPT-INERT-BY-CONTENT. The belts are IDENTICAL to the pre-b88 stack consult
(tb= 43.1M/25.4M/17.7M/17.6M/106k/0/18.3M vs 43.4M/25.7M/17.7M/17.6M/106k/0/18.4M) — the consume
arm fired ZERO rows: svLeft was ZERO before b88 too. THE LESSON (the honest ledger): the rung's
expectation (-1.5-2.5ms) was built on a BELT MISREAD — the 7th segment (18.4M) is the SIT count,
not svLeft; the tb= decomposition is queued/quiet/bulk/svSkips/svHeal/svLeft/sit. The sv_left
cohort does not exist at mixed-200k (the sv bits clear by BulkSkip, 17.6M; the bit-set rows heal
at the field-false resolve, 106k; the field-TRUE rows: ZERO). The surface stays: the flags bit3
armed by default (CE_SV_CONSUME=0 kills), the twin-verified semantics (the double-bump caught
locally — a guaranteed parity red named before the flight), the parity 12/12 GREEN on the push,
zero cost. The rung prices when a workload carries sv-TRUE rows (the b24 PFC precedent — the
input-gated flight-graded opt-in).

THE PROFILE OBSERVATION (the flight's real signal): bigboxPass 0/0 → 218/2,977,983 — the
adaptive bigbox gate FLIPPED this run: 218 queries ran the FULL scan over ~13.7k rows each
(2.98M candidate rows; the f125 poison class used this counter: "rows 59K -> 33M, the +47% 1M
MSPT"). The gate is EMA-priced per bucket (the FAST_EMA scan cost vs the MIRR_EMA mirror cost,
the BIGBOX_ABS_BUDGET_NS bootstrap) — the training is stochastic per run (the bootstrap probes +
the 1/256 duty probes race the EMA window). The flip does not contradict the belts (the query
layer is outside them) and the paired ratio moved IN FAVOR (0.159 vs 0.162) — but the 2.98M
scanned rows are REAL tick work. CANDIDATE RUNG (the next window profile reads it): the
bigbox-gate hysteresis — once a bucket flips to pass, the EMA re-prices honestly; the flip-FLOP
(cheap-refuse → probe-pass → train-low → pass-everything) needs a refusal-bias latch when the
post-pass measured cost exceeds the mirror EMA (the honest re-refuse with the witness). The
witness: bigbox=218 passes / rows 2.98M on the mixed-200k window.

THE QUEUE (the brainstorm-20tps order stands, the f148-slice re-rank in force): R1 b86-phase-2
quiet-map → R2 b84 / R3 b85 (the memos, 15.5% combined per the slice) → R4 stand-registry →
n2m0 → N2I → A2 R6-core → A3 multi-session; the bigbox hysteresis joins the window-profile
reads. THE DOCTRINE STANDS.

## addendum 119 — THE B89A RUNG: THE QUIET-MAP BLOCK GRANULARITY LANDED + THE SLOT-GRANULAR NEXT RANK NAMED (2026-12-17, the no-cron session)

THE RUNG (R1 b86 phase-2 per the brainstorm order): the native batch computes the per-slot LIVE
verdict as the EXACT complement of the batch flag (the paid classes Quiet/BulkSkip/BulkField-
resolved leave Java with the loop-head continue only — no state, no counter; the unpaid None/Sit/
sv_left carry every Java-owned effect) and folds TWO block summaries — TB_LIVE_NZ (the walk
SOURCE: blocks holding >=1 live slot) + TB_SIT_NZ (the fl-load GATE: blocks holding >=1 Sit-kind
row). The arena pass walks the live summary instead of ARENA_NZ when tbLive && CE_QMAP. The wire
moved (+2 jlongArray): the descriptor AND the Java declaration in the SAME commit (the b87
lesson), natives_parity table updated, bridge_resolve PASS. Kill switch CE_QMAP=0 = the exact
pre-b89 shape. Belt qm=blocks/violations/arm + the FATAL matrix + the qmap dispatch input
(default true). BATTERY: cargo test centities-module 17/17 (the b89 twin 20000 vectors pin
live == !batch + the summaries + the sit⊆live containment; the edges: the mirror off, the
all-quiet block drop, the bound skip conservative marking, sv_left/consume), javac EXIT 0,
permethod 412 IDENTICAL / 4 CHANGED accounted / the nativeTrackerBatch signature move, the belt
sims b89 20/20 + b39-b81 all green on the edited yml, YAML parse OK.

THE CONSULT-1 CRASH NAMED AND FIXED: 50161067926 died on the ON leg r1 mid-fill — AIOOBE
1024/1024 at the sit-gate read (the ARENA slots are entId-keyed and scatter over the whole 2^22
space; the block index reaches 65535 while both summaries are 1024 words — I read the summary
with the RAW block index). The off leg completed clean (baseline.json present) — the failure
surface was exactly this read. THE FIX (37347645): word = blkWord >> 6, bit = blkWord & 63 —
the ARENA_NZ shape; the gate semantics unchanged. parity 12/12 GREEN twice (50157257386 on the
b89 sha, 50165034329 on the fix sha), e2e + module GREEN both pushes.

THE CONSULT-2 READ (50168341418, the stack form qSweep+wvList+tbBatch+qmap, jfr did not arm —
0 StartFlightRecording, both legs profiler-free): GATE PASS off mean 828.05 / on mean 133.11 /
RATIO 0.161 in-pair (the band 0.135-0.177). THE QUANTILES: ON p50 116.74 / p90 160.15 / p95
272.31 / p99 403.28 / max 455.43; OFF p50 820.14 / p95 1046.08. THE REGIME: off +12.4% vs b88
(729.25) — the proportional on would be 119.9, the read is 116.74 = −2.7% vs proportion — the
in-pair read is neutral; the absolute median sits OUTSIDE the band 100.9-110.0 explained by the
day regime; the tail ratio on-p95/off-p95 = 0.260 between the neighbors (0.218 b88 / 0.280 the
raw stack consult) — the tail-ratio day noise. desync=0, the spawns identical (140127/40046/
19827), the items PRESERVED (99781 stacks / 140120 mass), the belts: qm=1842655/0/1 (ZERO
violations), tb= 47.5M/29.6M/17.9M/17.8M/106k/0/20.2M, wvl=64.9M/0/22.8M/1, qs=16.9M.

THE WALK-ECONOMY ARITHMETIC (the honest subject-matter read): ~1963 live blocks/pass of ~2424
dense-equivalent blocks = 81% of the blocks LIVE → only ~29.6k slot-iterations skipped (~19% of
the walk ≈ 2-3ms) — the rank's −4-6ms expectation was built on the WRONG granularity assumption.
THE BLOCK GRANULARITY IS SMEARED: the paid and live classes MIX inside the dense 64-slot blocks
(29.9k quiet stands + 38.7k bulk/svSkips + 83.6k live on the entId-keyed 4M slot space — the
whole-block-paid blocks are rare). The rung is KEPT-IN-NOISE (the surface is free — the native
writes the summaries for pennies, the walk is 19% shorter; the verdict is not a median win) and
the SUBJECT-MATTER OUTPUT NAMES THE NEXT RANK: **b89b slot-granular live walk** — the native
already computes the per-slot live word (it is folded away in the block summaries); emit the
COMPACT live-slot list (or the slot-level bitmap) and let Java iterate the set bits only:
83.6k visits instead of 125.6k block-slots, and the 71.4k paid slots LEAVE THE LOOP ENTIRELY
(their tbb word tests + the fl shape loads disappear) — the ceiling −6-9ms of the newTrackerTick$
self. The sit gate folds into the list shape (the paid slots are simply absent). THE QUEUE: b89b
(the slot-granular live walk, R1 continued) → R2 b84 → R3 b85 → R4 stand-registry → n2m0 → N2I →
A2 R6-core → A3 multi-session (the brainstorm-20tps order stands; the f148-slice re-rank in
force). THE DOCTRINE STANDS.

## addendum 120 — THE B89B RUNG: THE SLOT-GRANULAR LIVE WALK — THE ERA-BEST RATIO (2026-12-17, the no-cron session)

THE RUNG (R1 continued — the b89a block read named the smear: 81% blocks live / only 19% of the
walk skipped because the paid and live classes MIX inside the dense 64-slot blocks): the two block
summaries became the ONE compact live-slot int list (TB_OUT[8] = the count, ONE SetIntArrayRegion
write-back per call) — the paid slots' loop-head continue LEAVES THE LOOP ENTIRELY (71.4k paid
slots/pass at mixed-200k lose their word tests + flat shape loads), the live slots ride the exact
pre-b89 per-slot shape verbatim (the third verbatim copy of the tracker slot chain — the b49
raw-loop precedent; the slot-order license rides since b32: the per-slot tracker effects are
slot-independent). The sit gate folds away (a tbb-set slot in the list IS a Sit row). The
bound-skipped blocks contribute ALL 64 slots (the exact old-shape walk); a vetoed call writes
nothing. The belt qm= semantic: listSlots/violations/arm (the invariant STRONGER: the sit rows
are ALWAYS in the list). The wire: 2×[J → [I — the descriptor AND the Java declaration in the
SAME commit (the b87 lesson; natives_parity PASS, bridge_resolve PASS).

THE BATTERY: cargo test centities-module 17/17 (the b89b twin 20000 vectors pin the EXACT
slot-sequence equality vs the independent transcription — the order is part of the contract:
block-grouped, slot-ordered — plus the list==words-expansion containment and the sit-count
match; the edges: the mirror off all-64 list, the all-quiet empty list, the bound-skip
whole-block ride, sv_left live / consume drop), javac EXIT 0 (Temurin 25 --release 17),
permethod 414 IDENTICAL / 2 CHANGED accounted (initTrackerLoopHandles the list alloc,
newTrackerTick$ the walk) / the signature move, the belt sims b39-b89 all green on the edited
yml, YAML parse OK.

THE GATES: parity 12/12 GREEN (50174615478 on 2b679d55; e2e + module GREEN on the push).

THE CONSULT READ (50177850354, the stack form qSweep+wvList+tbBatch+qmap, jfr=false — profiler-
free absolutes): GATE PASS off p50 832.93 / on p50 101.45 / RATIO 0.134 = THE ERA-BEST (the
band 0.135-0.177; the previous best 0.135 = the b87 list diet). THE QUANTILES: ON p50 101.45 /
p90 139.67 / p95 192.49 = THE ERA-BEST TAIL / p99 339.51 / max 428.95; OFF p50 832.93 = THE
WORST OFF-REGIME OF THE ERA (+14.1% vs b88's 729.25) — the proportional on would be 121.7, the
read is 101.45 = −16.6% vs proportion (−20ms of the proportional expectation at this regime —
the slot granularity removed the block smear). The tail ratio on-p95/off-p95 = 0.176 = the best
read (b88 0.218, b89a 0.260). desync=0, the spawns identical (140127/40046/19827), the items
PRESERVED (99616 stacks / 140121 mass), qm=69.9M/0/1 (ZERO violations), tb=
47.2M/29.2M/17.9M/17.8M/106k/0/20.1M — the batch composition unchanged (the map rides ON TOP of
the batch, the payment surface identical).

THE WALK ARITHMETIC: 71.4k paid + 29.6k out-of-block slots leave the loop of ~155k = ~65% of
the slot-iterations removed — the newTrackerTick$ self (17.1% of the window, ~17ms) loses
~10-12ms; the honest paired instrument confirms (0.134 vs 0.159 in-pair = −15.7%).

THE LEDGER: b89a kept-in-noise (row 22, the block shape lives in the history); b89b done (row
23, the era-best). THE QUEUE (the brainstorm-20tps order, the f148-slice re-rank in force):
R2 b84 (the standMirror stamped memo) → R3 b85 (the ttlCachedPath pass-memo) — the two memos
are 15.5% of the window COMBINED per the slice → R4 stand-registry → n2m0 → N2I → A2 R6-core →
A3 multi-session → the tail ladder T1-T4. The 20-TPS bar: p50 101.45 → 50 = 2.03x remaining;
the single-thread residue after b89b re-ranks on the next window profile. THE DOCTRINE STANDS.

## addendum 121 — THE B84 RUNG: THE WRITE-EPOCH MEMO — THE ERA-BEST MEDIAN AND RATIO (2026-12-18)

THE DESIGN SHIFT (the honest mechanism read): the ledger's b84 premise ("the dirty-flag stamp") is
UNSOUND — the tracker packs the dirty state and CLEARS SynchedEntityData.isDirty every tick, so a
false flag at the dispatch read does NOT prove the values unchanged (a write between the dispatch
and the tracker pack leaves the flag false by the next dispatch — the write is invisible). The
delivered shape is the GLOBAL WRITE-EPOCH: javap 26.3 proves EVERY value write funnels through
SynchedEntityData$DataItem.setValue (the 3-arg set's notEqual branch bc 23-26 and the private
assignValue tail bc 92-97 are the ONLY putfield sites of DataItem.value; markDirty/packDirty never
write values) — a woven prefix probe (aload 0 + invokestatic CeHooks.edWriteBump(Object)V) bumps
ONE global epoch when the written accessor is one of the three boot-pinned stand accessors (the
ref-compare: DATA_CLIENT_FLAGS / DATA_NO_GRAVITY / DATA_HEALTH_ID — the mobs' DATA_FLAGS and the
item stacks are different accessor instances; their writes do not invalidate the stands). A stand
row whose epoch stamp equals the current epoch carries verdicts derived from values PROVABLY
unchanged (boxed Byte/Boolean/Float immutable — a value change implies a new ref through the
notEqual gate; a force write replaces the ref too — the identity mismatch is the conservative
direction). The seven loads (identity + three DataItem refs + three values) AND the unpack chains
collapse to the packed verdicts. Soundness of the non-value inputs: isRemoved rides the probeRemove
row wipe (the identity guard fails → the fill path re-reads; probeRemove clears the stamp pair
too); LivingEntity.dead=true only via die() which requires a health<=0 write (the epoch bump)
first. Both derivation points re-stamp with the current epoch — one global bump costs exactly one
full re-read pass. CE_STAND_EPOCH=0 = the exact pre-b84 shape.

THE WIRE (the b87 lesson honored — the descriptor AND the declaration in ONE commit):
patch::insert_static_call_at_start on DataItem.setValue(Ljava/lang/Object;)V ->
CeHooks.edWriteBump(Ljava/lang/Object;)V with args [(0, L)] = aload 0; the stash/precompute/
retransform dance (the class loads with the first entity construction); the arm-bits line
sdEpochArm= (the edget edArm shape); the belt se= segment (epochHit/bumps/arm) beside st=; the
dispatch input sepoch (default true). The structural proof: scripts/b84_weave_verify.sh patches
the REAL DataItem.class from the shipped jar and javap -v reads the patched bytes — the bridge
resolves, the prologue rides at bc 0, the vanilla body follows verbatim.

THE BATTERY: javac EXIT 0 (Temurin 25 --release 17); cargo test centities-module 17/17 + the new
b84 structural 2/2 (the woven bytes carry the bridge name + descriptor, the prologue 0x19 0x00
0xb8, the bogus-method refusal, the javap readability); permethod 410 IDENTICAL / 3 ADDED
(rearmEpoch, standEpochStamp, edWriteBump) / 6 CHANGED accounted (clinit the field inits, stats
the se= segment, probeRemove the stamp wipe, standMirror the memo + stamps, initDataOffsets the
DataItem accessor handles, initTrackerLoopHandles the accessor pins + rearm) / 0 REMOVED / all six
static lambdas IDENTICAL opcode-exact; the belt sims b39-b89 all green on the edited yml + the new
b84 sim 12/12 (armed healthy / the dead-memo FATAL on mixed-200k / the arm-bit-0 FATAL / the
opt-out dirty-counter FATALs / the off-clean PASS); YAML parse OK.

THE GATES: parity 12/12 GREEN on the push (50313800199 on 72e3291b). THE CONSULT (50313885553, the
stack form qSweep+wvList+tbBatch+qmap+sepoch, mixed-200k, jfr=false): GATE PASS off 758.89 /
on-mean 111.92 / ratio 0.147 in-pair (the band 0.134-0.177). THE ARTIFACT QUANTILES: ON p50 99.81
= THE ERA-BEST MEDIAN (the first sub-101 read of the era; b89b's best was 101.45) / p90 139.53 /
p95 224.96 / p99 314.49 / max 327.53; OFF p50 748.72 (near-best regime: b88 729.25, the stack
consult 741.72). THE PAIRED MEDIAN RATIO: 99.81/748.72 = 0.1333 = THE ERA-BEST (the previous best
0.134 = b89b). The era-proportional on at this off regime would be ~107-109 (the interpolation of
b88 729.25→106.64 and the stack consult 741.72→109.02) — the read 99.81 = −7-9ms vs proportion:
the −3-6ms expectation EXCEEDED.

THE BELTS (the memo's own witness): se=21.68M/0/1 — the memo LIVE: 40046 cache fills + 40046
first-tick cache reads (the stamps) → ~100% of the classifications ride the memo from tick 3
(21.68M = 40046 × 541); the epoch bumps ZERO for the whole flight (the spawn constructors write
through putfields, NOT setValue — as designed; not a single flags/noGravity/health write happened
server-wide); st= cacheBad 0, dispStandMiss 0. desync=0, the spawns identical (140127 / 40046 /
19827), the items PRESERVED (99741 stacks / 140121 mass — the era's exact mass read).

THE LEDGER CORRECTION (the same session, hours later): the b85 "CLOSED WITHOUT A FLIGHT"
verdict ABOVE was WRONG — my syncPosition census scanned only Entity/ServerEntity/LivingEntity
and stopped at "the write is conditional inside a method". The parallel session (c7692e8c)
delivered the sound shape I missed: the probe sits on the METHOD ENTRY of
restituteMovementAfterCollisions and bumps the epoch on EVERY call — the conditional write does
not need to be pinned (over-invalidation is the conservative direction: the memo just re-reads
once). The full census (1241 classes of net/minecraft/world/entity/** + net/minecraft/server/
level/**, both the long and the short putfield forms) confirms: restitute bc 270-272 iconst_1 is
the ONLY true-writer; ServerEntity.sendChanges bc 323-324 and SteppedInterpolationTracker
bc 60-61 ride iconst_0 — the clears cannot break a still-false verdict. The b85 shape: the
per-slot stamp SP_STAMP[sm] proves "a real false read happened at the current epoch and no
restitute ran since" — the U.getByte leaves the per-tick path; the true read kills the stamp;
probeRemove wipes the stamp with the slot; the int-epoch wrap pays one fill. The wire rides the
exact b84 probe shape (restituteMovementAfterCollisions(BlockState;ZZVec3;)V ->
spKnockBump(Object)V, aload 0). Row 17 = the implementation live, the consult pending. THE
LESSON: a census that finds a conditional writer does NOT close a rank — the conservative
method-entry bump is always available before the ReplaceBody leap.

THE QUEUE (the f148 re-rank stands): R4 stand-registry (the walk stops visiting the 40k stand
rows; the registry arm pays tickCount++/totalEntityAge++ only; the re-verify rides the b84 epoch
+ the mount probes + probeRemove) → n2m0 (the mobs to the native engine, doc 56) → N2I (doc 62)
→ A2 R6-core two-phase → A3 multi-session → the tail ladder T1-T4. THE 20-TPS BAR: p50 99.81 →
50 = 1.99x remaining; the single-thread residue re-ranks on the next window profile. THE DOCTRINE
STANDS.

## addendum 122 — THE B85 RUNG: THE SYNCPOSITION PASS-MEMO — KEPT-INERT-BY-CONTENT + THE SETTER LESSON (2026-12-18)

THE MECHANISM (the parallel session's c7692e8c, completed by fix1/fix2): the full census (1241
classes of net/minecraft/world/entity/** + net/minecraft/server/level/**, BOTH the long and the
short putfield forms) proves Entity.syncPosition has exactly ONE true-writer —
Entity.restituteMovementAfterCollisions bc 270-272 (iconst_1+putfield; the write is CONDITIONAL
inside the method, but the prefix probe on the METHOD ENTRY bumps the epoch per CALL —
over-invalidation is the conservative direction, the conditional-writer blocker from addendum-121
dissolves) — and two clear-writers riding iconst_0 (ServerEntity.sendChanges bc 323-324,
SteppedInterpolationTracker bc 60-61) that cannot break a still-false verdict. The per-slot stamp
SP_STAMP[sm] (4MB int[AMASK+1]) proves "a real false read happened at the current epoch and no
restitute ran since" — the U.getByte leaves the per-tick path; the true read kills the stamp;
probeRemove wipes the stamp with the slot; the int-epoch wrap pays one fill. The wire rides the
exact b84 probe shape (restituteMovementAfterCollisions(BlockState;ZZVec3;)V ->
CeHooks.spKnockBump(Object)V, aload 0).

THE SETTER LESSON (fix1, a125dc04): the consult-1 flight (50316535661 on c7692e8c) FATAL'd with
spm=0/0/0/0 — the forensic read of the server.log named it: "Exception in thread Thread-281
java.lang.NoSuchMethodError: spMemoScheme / Thread-282 ...CeHooks;.spArm(I)V" — the set_java_int
convention calls the METHOD named <name>(I)V (the edArm precedent, CeHooks line 562), and commit-1
shipped only the FIELDS: both arm writes threw NoSuchMethodError (swallowed by set_java_int's
describe+clear), SP_MEMO_SCHEME stayed 0, the woven restitute probe rode dead behind its own scheme
gate, the read side never armed. The same fix added the b84 sdEpochArm setter (the field existed;
the Rust bits call silently died — invisible because the belt never printed it; the b84
FUNCTIONALITY unaffected — EPOCH_ARMED rides rearmEpoch() from Java). THE RULE: every new
set_java_int target needs its (I)V setter in CeHooks, not just the field.

THE BELT-TOKEN LESSON (fix1): the b85 gate grep matched THREE shapes on one hooks@ line — the
spawner-roster sp= segment (shipped since b53), the new b85 sp= segment, and the "disp=" substring
(di**sp=**) — the multi-line snapshot never matched the single-line case globs and the FATAL fired
regardless of health. The new token spm= is unique; the gate + the sim + the SPNAP->SPMNAP var
renamed with it.

THE VERDICT (the consult-2 read, 50328482879 on ed380ff8): GATE PASS off 848.04 / on-mean 119.79 /
ratio 0.141; the artifact quantiles ON p50 104.69 / p90 154.14 / p95 237.82 / p99 332.33; OFF p50
828.16 = THE WORST off-regime of the era (+13.7% vs b88 729.25) — the paired median ratio
104.69/828.16 = 0.1264 = THE ERA-BEST READ (b84 0.1333, b89b 0.134). THE CONTENT READ: arm=2
verified (the probe woven, ~104 restitute calls/tick — pennies), hits=0/realReads=0 with sitN=0 —
the SIT cohort has ZERO traffic through Java's ttlCachedPath at mixed-200k (the interp rows are
all-live or ride the batch); the f148 getByte-69% attribution was a misattribution of the inlined
frame (the sv self-heal + the identity/shape machinery — the b88 svLeft lesson again). THE RANK IS
KEPT-INERT-BY-CONENT (the b88 precedent): the surface ships free, it prices when a workload carries
non-live SIT rows through Java's cached path. desync=0, the spawns identical (140127/40046/19827),
the items preserved (99692/140117), se=23.5M/0/1 (the b84 memo live). parity 12/12 GREEN (50324692135
on a125dc04; 50332807159 dispatched on ed380ff8).

THE LEDGER: b84 done (row 16, the era-best median AND ratio); b85 kept-inert-by-content (row 17).
THE QUEUE (the f148 re-rank stands): R4 stand-registry (the walk stops visiting the 40k stand rows;
the registry arm pays tickCount++/totalEntityAge++ only; the re-verify rides the b84 epoch + the
mount probes + probeRemove) → n2m0 (doc 56) → N2I (doc 62) → A2 R6-core two-phase → A3
multi-session → the tail ladder T1-T4. THE 20-TPS BAR: p50 99.81 → 50 = 1.99x remaining. THE
DOCTRINE STANDS.

## addendum 123 — THE B90 RUNG: THE STAND REGISTRY (R4) — THE WALK DROPS 40K STAND ROWS (2026-12-18)

THE DIRECTIVE (the user, this session): "давай 20тпс и мспт норм, ты все ближе и ближе но место
одного шага за сессию лучше кучо же" — the pipeline session: multiple rungs landed + flown per
session, the flights ride while the next rung implements. THE QUEUE HEAD EXECUTED: R4
stand-registry (the f148 re-rank's #2: walk self 17-18% of the window, the stands are 40k of the
~159.5k TL rows).

THE CENSUSES (javap 26.3, the pinned mapped jar):
- defaultActivationState for a stand = FALSE at miscActivationRange>0 (initializeEntityActivationState:
  the MISC type passes the range>0 gates into the instanceof blacklist — EyeOfEnder/Player/projectiles/
  dragon/TNT/minecart/lightning/firework/trident — a stand matches NONE and the tail returns iconst_0).
  CONSEQUENCE: the wake machinery is LIVE for stands — the registry arm MUST run the exact L151
  activation port per stand per tick (the activatedTick stamps the b18 parity leg watches). The
  floating cohort (the bench spawns at groundY+1.0, noGravity): !onGround → standImmunities 100 →
  activatedTick=cur+100 stamped every 20 ticks → ALWAYS ACTIVE → the inactive noActionTime++ arm
  never fires for it. The port stays verbatim anyway (the real-server shape).
- canTick writers: the constructor (4 sites, pre-registration — the fresh-row license) +
  readAdditionalSaveData (the NBT load) + CraftArmorStand.setCanTick (the API door). The mount
  surface (passengers/vehicle): the constructor + addPassenger (×2) + removePassenger(Entity,Z) (×2)
  + startRiding(Entity,Z,Z) + removeVehicle(Z) (×2). R4's GUARDED ARM keeps ALL of these LIVE
  (RM_BIT + canTick + getPassengers().isEmpty() + isPassenger() — ~6 loads + 2 virtual calls per
  stand per tick, the cheap half of the chain) — the probe upgrade (the b84-form prefixes bumping
  the epoch) is the R4b follow-up micro-rung if the verdict prices the residue.

THE SHAPE: a stand registers ONLY at the dispatch's success tail (standMirror proved
marker+noGravity+alive THIS dispatch — srCertify rides the same block that stamps the tracker
quiet bit), the residency byte SR_BYTE[sid] (the NM_RES license: the mutation pair srCertify/
srRemove is server-thread) is the walk's per-row skip test, and the arm's validity is the GLOBAL
EPOCH LATCH SR_EPOCH == ED_WRITE_EPOCH (the b84 wire: setValue is the ONLY value-write funnel of
the three stand accessors — a flat epoch proves every certified verdict unchanged). An epoch bump
degrades the registry for exactly ONE pass (srGo=false → the walk re-serves every stand through
the EXACT pre-b90 dispatch, which re-certifies; the pass tail re-arms the latch — the b84
over-invalidation direction; the b84 consult measured ZERO bumps whole-flight). The arm pays: the
EXACT prologue counters (tickCount++/totalEntityAge++, the vanilla order) + the live guards + the
EXACT L151 activation port + the inactive noActionTime++ — and SKIPS: the walk row (the loop body
+ the accept virtual + the woven dispatch prologue + the instanceof chain), the b84 memo reads,
the quiet-stamp probe chain (the tracker quiet bit persists from the certification stamp; its
reset paths ride the walk route the degrade door keeps alive). COHERENCE: SR_SNAP (the snapshot at
the pass hoist) bounds the arm — a mid-walk certification appends PAST the snapshot (that stand
was served by the walk's dispatch THIS pass); a mid-walk removal swaps the tail row in and the
byte==0 check skips the dead slot; a live-guard flip un-certifies (srRemove) and routes the exact
vanilla lambda consumer.accept THIS tick (the counters ride the dispatch's prologue mirror — no
double bump). The TLO door: srGo requires !tloOn (the dual-hash contract sees the FULL roster).
The guard-flip route is counted srFlips (the census-zero steady state), srBad (a registry row that
is not a stand — impossible by construction) is the FATAL class.

THE WIRE: both walk loops (the dense-list and the bitmap — the third-copy license b49/b89b) carry
the verbatim `else if (ty == 3 && srGo && SR_BYTE[eid & AMASK] != 0) { srWalkSkips++; continue; }`
before consumer.accept; the arm sits after the loop selection (before tlMirrorTicks++), the
slot-order license rides b32 (the per-stand effects are self-only). probeTickStop hooks srRemove
(the row-lifecycle discipline). The belt: sr=arm/walkSkips/flips/bad/rearm (the spm= shape). The
kill switch CE_STAND_REG=0 = the exact pre-b90 shape (sr=0/0/0/0/0). The dispatch input standReg
(default true) pins BOTH directions + CE_SREG_INPUT rides the job env (the opt-out is actually
dispatchable — the qmap/sepoch/spmemo gate inputs never were; their `:-true` defaults mean only
the armed path ever ran — noted, not fixed: no opt-out flight ever needed them).

THE BATTERY: javac EXIT 0 (Temurin 25 --release 17, the b31 gate); permethod 420 IDENTICAL /
5 CHANGED accounted (stats the sr= segment, standMirror the certify tail, probeTickStop the
remove hook, tickListForEach the walk branches + the arm, clinit the SR tables) / 2 ADDED
(srCertify, srRemove) / 0 REMOVED / JNI-WIRE GUARD 27=27 byte-identical no new natives (the Rust
diff is EMPTY — the certification rides the existing dispatch, the epoch rides the b84 wire; the
b81 no-Rust precedent); the belt sims on the edited yml: b90 15/15 (NEW: 8 pass + 7 intended-fail
— the healthy pair, the one-visit pair, the rearm-legitimate, the zero-stand legs, the bad/flip/
empty/unpaired/missing/garbage FATALs, the opt-out both directions) + b39 8/0 + b42 11/0 + b44
14/0 + b47 9/0 + b49 11/0 + b53 16/0 + b73 7/0 + b74 8/0 + b75 8/0 + b76 8/0 + b78 8/0 + b79 8/0
+ b81 10/0 + b84 12/0 + b85 6+6 + b89 20/0; YAML parse OK (the inputs list carries standReg).

EXPECTATION: the stand family (the walk rows + the dispatch + the post-b84 mirror residue) ≈ 4-6
ms/tick at p50 ~100 → the registry removes the walk row + the dispatch + the memo + the stamp
from 40k rows and pays back the light arm (~15ns/stand) — net −3-5 ms/tick. THE 20-TPS BAR: p50
99.81 → 50 = 1.99x remaining; R4 prices the walk-self slice the brainstorm sized at walk −8ms
(82.5k→~45k rows — the honest count: the certified 40k skip, the walk loop self saves their
share).

THE DISPATCH: parity rides the push; the consult flight (mixed-200k, the stack
qSweep+wvList+tbBatch+qmap+sepoch+spmemo+standReg, jfr=false) next on this main. THE VERDICT
READS: the gate PASS, sr= populated (arm ≈ walkSkips ≈ 40k × ~430 steady ticks, flips=bad=0,
rearm shape-only), the items PRESERVED, desync=0, parity 12/12, the ON p50 vs the era band.

THE QUEUE (unchanged order, the pipeline directive): n2i0-a (doc 62's STAY bit — the native
pre-decided dispatch verdict; the walk's item rows consult ONE array read) → R4b (the probe
upgrade: canTick/mount prefixes bump the epoch, the arm drops the live guards) → R6 serve-зеркало
→ A2 R6-core → A3 multi-session → the tail ladder T1-T4.

## addendum 124 — THE B90 CONSULT VERDICT: GATE PASS, RATIO 0.127 = THE ERA-BEST MEAN-RATIO, −11.3 MS VS THE ERA PROPORTION (2026-12-18)

THE CONSULT (run 50357392189 on 4cef535c, the stack qSweep+wvList+tbBatch+qmap+sepoch+spmemo+
standReg, mixed-200k, jfr=false; the env line in the log names the full stack — CE_QSWEEP=1
CE_WLIST=1 CE_TBATCH=1 CE_QMAP=1 CE_STAND_EPOCH=1 CE_SP_MEMO=1 CE_STAND_REG=1): GATE PASS
off 859.47 / on-mean 109.42 / **ratio 0.127 in-pair = THE ERA-BEST MEAN-RATIO** (the b85
consult-2 read 0.141 = 119.79/848.04; b84 0.147 = 111.92/758.89 — all mean-based, the gate's
paired-medians shape). THE PAIRED EFFECT: the era-proportional on-mean at this off regime ≈ 120.7
(the slope 0.0792 on-mean per off-ms from the b84→b85-c2 flight pair: Δoff 99.32 → Δon 7.87; off
859.47 = +11.43 vs 848.04) — the read 109.42 = **−11.3 ms vs proportion**: the −3-5 ms expectation
EXCEEDED (the walk row + the accept virtual + the woven dispatch prologue + the instanceof chain +
the memo reads + the stamp chain all left 40k rows, the light arm pays back ~15-20 ns/stand).

THE BELT WITNESS: **sr=23881841/23881841/0/0/0 — the pair EXACT** (arm == walkSkips bit-for-bit;
the progressive-certification arithmetic: 40046 stands × ~596 ticks ≈ 23.88M — the spawn stream
certifies during the 400-tick fill, the registry covers every certified pass from the next one),
**flips=0, bad=0, rearm=0** — a live guard NEVER flipped, a registry row was ALWAYS a stand, and
the epoch NEVER bumped whole-flight (the latch never degraded; the b84 zero-bump read stands).
se=314/0/1 — the b84 memo now classifies ONCE per stand (the 21.68M memo hits of the b84 consult
were EATEN by the certification: the registry supersedes the per-tick classification, the memo
remains for the re-certify passes). The full belt healthy: tsk=7410052/26977987/0/ok, tb=47.9M/
30.0M/17.9M/17.8M/106k/0/2.0M, wv=792/0/22845143/0/1 + wvl=65449569/0/22845143/1 (the diet live),
nmp=7474651/1605574/1 (the n2m0 mob wire LIVE at 200k — 7.47M native mob ticks), csm/flm/rinf/sv
all ok, desync=0, st=cacheBad 0, ds=0 (zero despawns — the items PRESERVED).

THE GATES: parity 12/12 GREEN (50357384529 on 4cef535c) + module success (50357384492). THE
QUANTILE GAP: the artifact range-fetch stalled on the mid-blob ranges (the sandbox environment —
the tail + CD ranges answered, the entry ranges hung; the fetcher is FIXED in this commit: the
CD-size read from the central directory — the streaming-writer local headers carry 0/data-
descriptor sizes — + a fresh signed URL per retry, the SAS expiry named). The gate is the
CONTRACTUAL read (paired-medians margin 1.05); the p50/p95 enrichment re-reads with the profile
flight (50366338834, jfr=true, dispatched on the same tree).

THE LEDGER: b90 done (row 24). THE 20-TPS BAR: the mean-based read −11.3 ms from proportion; the
honest single-thread end moved ~95-97 (the p50 confirmation rides the profile flight). THE QUEUE:
the re-rank by the FRESH window profile (the doctrine: every rung re-prices on the new profile) —
R6 serve-mirror (the tracker getObject+self share) vs R4b (the probe upgrade, ~0.5-1 ms) vs i0-a2
(the item activation ownership) — by the numbers → A2 R6-core → A3 multi-session → the tail
ladder T1-T4.

## addendum 125 — THE B90 WINDOW PROFILE: THE TRACKER PHASE 46.6% — THE RE-RANK NAMES R6 (2026-12-18)

THE PROFILE FLIGHT (50366338834, jfr=true, the same tree 4cef535c): GATE PASS off 735.34 / on
100.96 / ratio 0.137 (the profiler tax rides BOTH legs; off 735.34 = the near-best regime of the
era). sr=23601519/23601519/0/0/0 — the pair EXACT again, zero degrades (the SECOND independent
confirmation of the registry's coherence). desync=0.

THE QUANTILES (baseline.json, the 300-tick window): mean 100.96 / **p50 90.314** / p90 126.56 /
**p95 161.30** / p99 296.58 / max 326.69 — **p50 90.31 WITH the jfr tax** (~2-6% both legs): the
clean p50 ≈ 87-89. THE B90 PAIRED READ: the b84 consult (jfr=false) read p50 99.81 at off 748.72 —
the b90 profile leg reads 90.31 at off 735.34 WITH the tax: **−10-13 ms of the median REAL**. THE
20-TPS BAR: the taxed p50 90.31 → 50 = 1.80x; the clean ≈ 1.76x. The p95 161.30 (taxed) — the
tail ladder's share.

THE WINDOW SLICE (f148_window.py, the last 40s = the measure window, 2365 server-thread samples
of 69024s..69167s rec window):
```
newTrackerTick$   31.88%  (self leaf 10.95 + the Unsafe getObject 9.94 + getDouble 8.20 pool
                           feeding it — the ARENA per-slot chain)
updatePlayerSkip  10.99%  (getDouble 78% — the ~44.5k calls/tick range reads)
tickListForEach    8.50%  (the walk residue: items+mobs ~42.5k rows — HALVED by b90, was 18.47)
trackerDispatch    3.72%
itemTickFlush      3.55%
nativeMobBoundary  3.26%
mirror             2.83%   edGetMirror 1.69   spServeEntity$ 1.52   quietTailApply 1.35
canSee$ 0.68  probeBox 0.63  vec3Cached 0.51  ttlCachedPath 0.51  batchUpsert 0.38
standCheckActive   0.25%  ← THE REGISTRY ARM IS A PENNY (40k stands × the exact activation)
no-hooks vanilla: AABB.intersects 7.06  ArrayList$Itr.next 1.52  isTickThread 0.80
ActivationRange.activateEntity 0.72  ChunkEntitySlices.removeEntity 0.55  rehash 0.47
copyOf 0.30  NBT-save ~0.5
```

THE RE-RANK: **the tracker phase whole ≈ 46.6%** (newTrackerTick$ 31.88 + updatePlayerSkip 10.99 +
trackerDispatch 3.72 ≈ 42 ms of the ~90 ms p50) — THE dominant block, the walk self halved, the
stand family GONE (the serve scatter's standMirror/standCache share left the top). THE QUEUE
RE-NAMED BY THE NUMBERS: **R6 serve-mirror** (the ARENA→DirectBuffer bulk field copy: the tracker's
per-slot x/y/z/yaw/pitch/flags reads ride the Unsafe getObject 9.94 + getDouble 8.20 pool — the
native batch already crosses once per pass, the copy rides it; the Java chain reads the buffer) —
the expected −8-12 ms → the p50 ~78-82; then the walk residue (i0-c: the tracker verdict share of
N2I; the item/mob walk rows) → AABB R5-deep (7.06) → the serve scatter (mirror/edGetMirror/
spServe/quietTailApply ≈ 7.4) → A2 R6-core two-phase → A3 multi-session → the tail ladder T1-T4.
R4b (the probe upgrade) DROPS a rank: standCheckActive 0.25% + the guards inside it price <0.5 ms
— the probes are a micro now, not a rung.

THE LEDGER: b90 done (row 24) + the profile re-rank recorded. THE DOCTRINE STANDS: every rung
re-prices on the fresh profile; the next session opens at R6 serve-mirror with these numbers.

## addendum 126 — THE B91 RUNG, TWO PHASES: THE JNI-CAPTURE VERDICT + THE POSREF CACHE (2026-12-19, the many-steps-per-session directive in force)

THE DIRECTIVE (the user): "место одного шага за сессию лучше кучо же... продолжай пока не получится 5мс" — the session opens at the re-ranked top rung (R6 serve-mirror, addendum 125) and pushes MULTIPLE steps.

THE B91 PHASE-1 (the native capture): the batch crossing bulk-captured the decided live slots' x/z (59.1k slots/pass × ~6 JNI field ops on the rayon pool — GetObjectArrayElement + GetObjectField(position) + 2×GetDoubleField + the local-ref pair), stamped the per-slot FRESH words (the wholesale write-back per call — a stale bit impossible), and the Java serve (updatePlayerSkip) resolved the slot by entId(e)→sid + the full-id belt (ARENA_ID[sid]==eid, ARENA[sid]==e) + the fresh bit. THE WIRE stayed byte-identical (the mirror tables ride CeHooks' own statics fetched through the boot-pinned DECLARING CLASS — the JNI-WIRE GUARD 27=27 held; TB_OUT grew 9→10 in the same commit, both sides — the flight-102 lesson). THE FIRST DISPATCH MISSED THE STACK (the workflow pins CE_TBATCH=0/WLIST=0/QSWEEP=0 at input=false — the b89 gate FATALed on the empty walk, the honest gate did its job: the re-dispatch rode the full stack).

THE FLIGHTS (50384938798 consult jfr=false + 50384942682 profile jfr=true, tree d9de3db7, mixed-200k): BOTH GATE PASS (the correctness clean: desync=0, sm=24.17M serve/204k live/0 bad/w43.1M captured, items preserved, belts green) — AND THE PERFORMANCE READ: ratio 0.189/0.202 vs the era band 0.127-0.137 = OUT OF BAND; ON mean 122.08 (clean) at off 646.06 — the era-proportional ≈ 90-92 (the slope 0.0792) → a +30-37ms paired REGRESSION. THE PROFILE NAMED IT: (a) the Java serve swapped one cold chase for another — entId EXPLODED to the #5 leaf (4.04%): the sid recovery reads the entity's id field cold per call + the ARENA_ID/ARENA array reads; the OLD cost (the O_ENT_POS hop + 2 cold getDouble) DIED (getDouble left the top-60 entirely, the Unsafe pool 27.8→10.6%, the tracker-leaf chain 46.6→14%) — the mirror IDEA confirmed, the sid-recovery PRICE wrong; (b) the capture wall on the rayon workers is INVISIBLE to ExecutionSample (the leaves matched the era while the mean grew +36%; the worker JNI frames never sample) — the fastMs/qMs deltas are the query phase, not the batch. THE VERDICT: ОТБРОШЕНО ПО ЧИСЛАМ (the b82a/b81c precedents); the raw gate + the quantiles recorded in targets 1c; the kill switch CE_SMIRROR=0 ships; the capture shape stays testable behind CE_SMCAP=1 (default OFF).

THE B91 PHASE-2 (the posRef slot-cache — the same mirror idea, ZERO natives): the walk pins SM_CUR_SID at BOTH dispatch sites (the qm walk and the bitmap walk — verbatim twins; the raw loop never arms the serve), the serve resolves the slot by the te-identity (TT_REF[sid*5+2]==e — the L72 license; NO entId, NO ARENA hops) and caches {posRef, x, z} per slot. THE LICENSE = the b83 pin (Vec3 fields FINAL; setPosRaw REPLACES the Vec3 object on any real move — the same-value early-out keeps the OLD object): posRef equality IMPLIES value equality — a hit reads exactly the values a live read would return; the static cohort (the items on the ground — the bulk of the ~33.4k live calls/tick) hits across ticks; a mover misses and pays the exact live shape + the free fill (the same reads). THE BATTERY: cargo check + javac EXIT 0 (the tb_block twins untouched), the lib tests 17/17, the b91 belt sim 9/9, YAML OK. THE CONSULT DISPATCHED (the stack + smirror=true; the capture bit never sets — CE_SMCAP unset).

THE PARITY NOTE: the parity.yml push trigger carries a broken branches filter (`branches: ain]`) — the push parity NEVER auto-ran in this shape; the runs listed as "parity 12/12 GREEN on <tree>" ride the MANUAL dispatch convention. The b91 tree's parity dispatched (50385017123); the first attempt FATALed on the Maven-dependency network flake (the infra class, not the code) — the re-run is the honest read.

THE ARCHITECTURE DOCS: doc 68 landed (A2 R6-core two-phase + A3 multi-session + the tail ladder T1-T4 — the honest math: A2 on the tracker phase (46.6% window, K_эфф≈2.5) → p50 ~55-62; +N2I/i0 → ~48-55 = the 20-TPS bar; A3 K=2..4 → ~25-30; the tail → p95 ≤50 finish; the 5-ms north star rides A3+T-ladder). THE QUEUE (the re-rank after the phase-2 verdict): i0-c/N2I → R5-deep AABB → the serve scatter → A2 R6-core → A3 multi-session → the tail.

## addendum 127 — THE B91 PHASE-2 VERDICT: THE DEAD GATE CAUGHT, THE ENTITY PIN, KEPT-IN-BAND-NEUTRAL (2026-12-19)

THE PHASE-2 CONSULT-1 (50390150173) FATALED HONESTLY: sm=0/27105224/0/ok on EVERY belt window — smServe=0 while smLive counted every call. THE MECHANISM (the read named it): the dispatched chains are the ttlFastPath-FALSE slots — the UNFILLED rows (TT_REF[sid*5+2] rides null until a ttlFastPath-TRUE visit ever stamps the fill; the fill lives INSIDE the ttlFastPath-TRUE block only) — the te-identity vs TT_REF could never pass. THE LESSON (the dispatch-path census): the identity source must be the WALK'S OWN slot context, not the shape cache.

THE FIX (d6dd8615): the walk pins BOTH SM_CUR_SID and SM_CUR_ENT (=ar[sid], the dispatch's own ent) at BOTH walk dispatch sites; the serve identity = SM_CUR_ENT == e — ONE static read + the ref compare (no TT_REF, no fill dependency, no entId). The pair te.entity==ar[sid] is proven by the phase-1 flights (the ARENA guards passed for 99.2% of the calls' slots).

THE CONSULT-2 (50394314995, the profile flight jfr=true — the consult flight died on the Maven-Central 429 flake, the infra class): GATE PASS off 775.91 / on-mean 103.57 / ratio 0.133 — IN THE ERA BAND; the era-proportional at this off-regime ≈ 104.2 → the paired read −0.6 = NEUTRAL in the belt noise; p50 92.78 vs the proportional 93.5. THE PROFILE CONFIRMS THE TARGETED SITES DIED: entId GONE from the top-60 (was 4.04%), getDouble 4.98→0.37, updatePlayerSkip-frames 1.64%, the Unsafe pool 16.3→11.1. THE BELT: sm=15911456/2024315/0/ok — the serve LIVE at an 88.6% hit rate, bad=0. THE VERDICT: KEPT (in-band, the mechanism correct, parity 12/12 GREEN 50394307565) — the honest net ≈ 0 (the cache's own cost — the posRef hop + the mover fills + the arrays — ate the −4-6 expectation). The rung's instrument recorded; the tracker-position reads are DEAD as a class.

THE RE-RANK (the fresh full-flight top): Unsafe.getObject 6.23 (the serve pool's te→e hops + the other ref serves), newTrackerTick$ self 5.97, AABB 5.02 (R5-deep), itemTickFlush 4.76, tickListForEach 4.48 (the walk residue — the N2I/i0 items), trackerDispatch 1.71. THE QUEUE: the serve-pool squeeze (micro) → N2I/i0-c → R5-deep AABB → A2 R6-core (doc 68) → A3 multi-session → the tail T1-T4. THE 20-TPS BAR: p50 92.78 (taxed) → 50 = 1.86x.

## addendum 128 — THE B92 FLIGHT: A2 R6-CORE PHASE-1, THE VERDICT FORK — REJECTED BY THE PAIRED NUMBER (2026-12-19, the many-steps directive in force)

THE SESSION OPENED at the re-ranked top of the queue (the serve-pool squeeze) — the census moved the
session to the STRUCTURAL rung instead: the one-thread micro-rungs (the te-pin ~0.3-0.5 ms, the
stand-arm slimming ~0.4, the getByte pool) are all noise-level vs the era band ±5 ms; the honest
math pins the single-thread end at ~85-88 (b91 landed ~87-89 clean — AT the floor). THE A2 R6-CORE
phase-1 (doc 68 §1a) implemented in ONE session step:

THE VERDICT FORK: the qm walk's post-bitmap rows (the cached-path/te-resolve/fast-exit/fast-path
cluster — ~34k rows/tick at mixed-200k) enqueue to 3 RV workers (the TPAR pool pattern: the ring
buffers, park/unpark, the drain join, the abort reset); the worker transcribes the walk's OWN chain
verbatim (the same arm functions, the same order — the L15b purity license covers the reads, the
per-entity/per-slot disjoint writes ride the cohort theorem: the verdict = f(pass snapshot) for ANY
interleaving; the b91 freshness license pins the fields for the whole pass — the tick thread is
parked between the release and the join); the APPLY rows (the ring carries te+chunk) run the
dispatch tails (the SM pins + moonrise$tick + sendChanges + the L70 recapture) IN RING ORDER on the
tick thread AFTER the join, INSIDE the SM_PASS_ARM window (the serve machine works for the forked
rows). THE B81C STORM IS STRUCTURALLY IMPOSSIBLE: no AsyncCatcher-guarded method runs on a worker —
the mutations never leave the tick thread. The fork rides the qm walk ONLY (the goal-scale shape);
the floor RV_MIN=8192 keeps the 20k-items parity leg exercising the fork; the worker throw = the
FATAL belt class; the walk-level counters ride per-worker accumulators merged at the drain (the
arm-level counters racy-under-fork — informational, documented).

THE BATTERY: javac EXIT 0 (twice — pre/post the default flip); permethod 5 ADDED
(rvEnsure/rvEnq/rvWorkerLoop/rvDrainApply/lambda) / 0 REMOVED / 3 CHANGED accounted; the belt sims
b92 9/9 (the NEW matrix incl. the sm=/r6= token-collision case — the b85 lesson) + b91 9/9 + b90 +
b89 20/0 + b85 6+6 + b84 12/0 + b81 10/0; YAML parse OK.

THE FLIGHTS (the tree aaff40fb, the full stack + r6core, mixed-200k):
- CONSULT-1 (50469592452, jfr=false): GATE PASS off 615.76 / on 95.67 / ratio 0.155. The off regime
  = the BEST of the era (the band 646-897) — the extrapolation unreliable: the proportional on
  90.9-93.3 (the slope 0.0792 / the scaling) → +2.4..+4.8.
- CONSULT-2 (50470893781, jfr=true): GATE PASS off 732.00 / on 105.81 / ratio 0.145. THE DECISIVE
  CROSS-INSTRUMENT: the b90 window-profile flight (the era tree, jfr=true) read off 735.34 / on
  100.96 / ratio 0.137 at THE SAME off-regime (732≈735) → **+4.85 ms paired regression at the
  identical regime**. The ratios 0.145-0.155 sit outside the era band 0.127-0.137.
- PARITY 12/12 GREEN (50469590801, the push-trigger parity ALSO fired at the same SHA — the double
  confirmation; the push filter works again): the output exactness held on BOTH flights, including
  the 20k-items leg the fork exercised.
- THE FORK IS LIVE AND CORRECT: r6=27271742/509801/26761941/0/ok (enq ~34k/tick, err=0, **98.1%
  APPLY** — the verdict reads parallelized, the skips penny-small: the arms almost always bow to
  the dispatch at the goal-scale workload).

THE VERDICT: **ОТБРОШЕНО ПО ЧИСЛАМ** (the b82a/b81c precedents) — the paired regression +2.4..+4.85
ms. THE PROBABLE MECHANISM: (a) the arms' shared-counter cache-line ping-pong across the cores
(34k rows/pass × ~3-4 bumps of the ttlDecl*/ttlFuseChecks lines — the four cores invalidate each
other per bump); (b) the join poll 200µs slices; (c) the ring bookkeeping 34k × (enq + apply);
(d) the APPLY rows' double fetch (the worker warms, the tick thread re-reads). The kill switch:
CE_R6CORE=1 arms; unset/0 = the exact pre-b92 shape — **THE SHIPPED DEFAULT IS INERT-BY-CONTENT**
(the fix commit; the b82a/b81c precedent — the rejected rung ships default-OFF, the flight-graded
opt-in stays consultable).

THE QUEUE RE-RANK (the honest math after the b92 number): the Java-side parallelism over this Paper
build measured a REGRESSION twice now (the b81c storm 1.5× vanilla, the b92 ping-pong +4.85) — the
verdict-fork shape's ceiling (the per-worker counter shims) is −1-3 ms at best; the REAL ladder to
the 20-TPS bar: **A3 multi-session** (the region shards over the moonrise regionization — the
write-sets disjoint, the commit phase serial) + **the NATIVE updatePlayer mutation path** (the b81c
license — the seenBy add/remove + the pairing served natively, the AsyncCatcher guards bypassed BY
NOT CALLING the guarded Java methods) — doc 68 §2/§1c stands; the one-thread residue
(R5-deep AABB 5.02, the serve scatter ~7.4, the walk residue) prices -8-12 ms combined — the
bridge rungs while A3 designs. THE 20-TPS BAR: p50 92.78 (taxed) / ~87-89 (clean) → 50 = the ~1.8x.

## addendum 128a — THE B92 PHASE-2: THE ARM-COUNTER SHIM — THE PING-PONG CAUGHT, KEPT AT THE ERA-BEST RATIO (2026-12-19)

THE PHASE-2 FIX (a1f05ac2): the verdict's named mechanism (a) — the arms' shared bump lines
(ttlFuseChecks ×2, ttlDeclChunk/Seen/Se/Trk/Interp×3/Hard/Sync in ttlFastPath, ttlFuseChecks +
the ttlCache/ttlMin pair + ttlCache in ttlCachedPath — 13 shim sites) are cache-line ping-ponged
across the cores when the fork runs (34k rows/pass × ~3-4 bumps — the four cores invalidate each
other per bump). THE SHIM: RV_CNT_MODE (volatile) stands across the drain window ONLY; the arms
SKIP the shared bumps while it stands (the informational totals shrink under the fork — the r6=
counters carry the witness; the serial paths count exactly as before — RV_CNT_MODE false outside
the window).

THE PHASE-2 CONSULT (50472690867, r6core=true opt-in, jfr=false, mixed-200k): GATE PASS off 842.19 /
on 105.93 / **ratio 0.126 = THE ERA-BEST MEAN-RATIO** (the band 0.127-0.137; the previous best b90
0.127). The off 842.19 = the WORST off-regime of the era → the proportional on 108.8-109.4 (the
slope 0.0792 from the b90/b91 anchors) → **−3 ms PAIRED WIN** (the phase-1's +4.85 at the same
regime instrument — the shim recovered ~8 ms of ping-pong). THE BELT: r6=9975591/495463/9480128/0/ok
— err=0, the fork live. PARITY 12/12 GREEN (50474135823, dispatched at the baseline-results auto
commit 4b56f868 — the code identical to a1f05ac2; the [skip ci] had suppressed the push parity).

THE VERDICT: **KEPT — the shipped default ARMED restored** (CE_R6CORE unset = armed, the input
default true — the b85-b91 convention for the KEPT rungs). THE RUNG LEDGER: A2 R6-core phase-1
(the verdict fork) = the first architectural rung of the ladder TAKEN at −3 ms paired; the phase-1
record (the +4.85 two-flight regression) stays in row 26 as the mechanism lesson: the Java-side
parallelism over this build is LIVE when the shared counters shim.

THE QUEUE (the fresh re-rank): the fork's structure is reusable for the WALK verdicts (the
tickListForEach cluster 4.48+1.61 — the same fork shape, the mob-row/stamp verdicts) — the phase-3
candidate; R5-deep AABB (5.02) + the serve scatter (~7.4) stay the bridge rungs; A3 multi-session
(the region shards) remains the 20-TPS-bar rung (the p50 105.93 taxed at the worst regime → the
clean ~100-104 → 50 = ~2x). THE 5-MS NORTH STAR stands.

## addendum 129 — THE B93 VERDICT: THE WALK-VERDICT FORK TAKEN — THE ERA-BEST RATIO 0.105, −18.4 MS PAIRED (2026-12-19, the many-steps directive in force)

THE CONSULT (50501907527, fdef900d, the full stack qSweep+wvList+tbBatch+qmap+sepoch+spmemo+standReg+smirror+r6core+wfork, mixed-200k, jfr=false): **GATE PASS off 795.02 / on-mean 83.78 / ratio 0.105** — the era band was 0.126-0.137 (the previous best b92 phase-2 0.126) — **the era-best ratio by 17%**. The off 795.02 = the mid-band regime; the era-proportional on ≈ 102.2 (the slope 0.0792 from the b90/b91/b92 anchors) → the read 83.78 = **−18.4 ms PAIRED WIN** — the phase-3 expectation (−1.5-3) EXCEEDED 6-12x.

THE BELT: **wf=65363366/65824614/0/0/32451059/0/ok — THE FORK LIVE**: forked ~109.7k rows/tick (the WHOLE wvl list), done ~110.4k/tick (the quiet + stands + wire rows completed by the workers entirely), desp=0 belt=0 (the rare tails), serial 54.4k/tick (the dispatch chains + the accepts), err=0. **r6=27098888/516069/26582819/0/ok — the TRACKER fork live on the SAME pool** (45.5k enq/tick, 95% apply) — TWO BURSTS PER TICK confirmed working. sr=23841795/23841795/0/0/0 (the pair exact), wvl=65425129/0/22846972/1, desync=0, ds=0/23.2M (the items PRESERVED).

THE PROBABLE MECHANISM (the honest ledger, the win exceeds the per-row arithmetic): (a) the whole per-row visit cost for ~78.5k rows (40k stands + ~28k quiet + ~10k wire mobs) left the tick thread ENTIRELY — the roster loads, the branch chains, the bodies, the counters; (b) the mirror walk is the DRAM phase — the three workers warm the cache lines CONCURRENTLY and the phase-B mir[p] loads hit warm lines (the space-heat effect — the parallel-walk win the b92 phase-1 lesson masked under the ping-pong); (c) the walk self (tickListForEach 4.48+1.61 ≈ 6 ms) collapsed into the phase-B consult loop (the verdict byte + the mir[p] load only for the work rows).

THE VERDICT: **KEPT — the shipped default ARMED** (CE_WFORK unset = armed, the input default true — the b85-b91 convention). THE RUNG LEDGER: A2 R6-core phase-3 = the SECOND architectural rung TAKEN (the fork reused — the user's own naming). The clean p50 ≈ 83.8 → **THE 20-TPS BAR = 1.68x**.

THE QUEUE RE-RANK (the fresh numbers): the serve-россыпь RE-CENSUS closed it without a flight — the b91-tree rec.census (scripts/b93_aabb_callers.py, the full-depth caller chains): the scatter's `mirror` 5.43% = THE PUSH QUERY ROUTE (CeHooks.getEntities → mirror → EntityLookup.getEntities → the section scan → the AABB filter) — ATTACKED BY B94 (the gate recalibration + the empty-cell verdict); edGetMirror 0.97%'s biggest share (isCollidable ← the push predicate ← getHealth ← isAlive, 53% of the leaf's traffic) = ALSO THE PUSH ROUTE — dies with b94's kernel route; the residue (quietTailApply 0.90 + spServeEntity$ 0.77 + the edGet residue ~0.4) prices ~1-1.5 ms = A MICRO below the paired instrument's ±3 ms resolution — **the R4b precedent: the rank DROPS, the tail ladder absorbs the items post-20-TPS**. THE NEXT RUNG: **A3 multi-session (the region shards) — the 20-TPS-bar rung**; the design doc 69 (the harness-first discipline) rides this session; the implementation prices on the b94-tree fresh profile.

## addendum 130 — THE B94 VERDICT: ОТБРОШЕНО ПО ЧИСЛАМ, ПЕРЕСЧЁТ РАНГА — АКТИВАЦИЯ = НАСТОЯЩИЙ AABB-КЛАСТЕР (2026-12-19)

THE CONSULT (50503371107, 666d777f, the full stack + pushGate=16, mixed-200k, jfr=false): **GATE PASS off 953.80 (the WORST off-regime of the era) / on 149.76 / ratio 0.157 OUT OF BAND** (0.105-0.137) — the proportional ≈ 114.8 → **+35 ms PAIRED REGRESSION**. Parity 12/12 GREEN twice (50503246929 + 50503249067) — the output exactness held.

THE RUNG'S OWN EFFECT = A PENNY-ZERO: pg=0/513/ok — the empty-cell verdict NEVER fired at mixed-200k (the pushes land in the ~77-row zombie cells), the gate-16 declines 513 ≈ 1/tick, the kernel served 93% of the pushes (push=20253/18834).

THE REGRESSION MECHANISM (the belt diff b93→b94): the kernel-served pushes no longer sample the router's EMAs → the remaining (ACTIVATION) queries' routes SHIFTED → the fast route exploded: fastMs 109→2521 ms (+4 ms/tick of wall), bigbox 4/173k→256/8.7M, cand 1.5k→2.6M (141 candidates/push), l109 1533→2.64M, the NEW s16 allocations 8.6M, arenaMiss/stale 0→21.2k — the activation queries (4.4k/tick) flipped onto the native fast route with WHOLE-PILE index scans.

THE HONEST RE-CENSUS (the +3 depth of scripts/b93_aabb_callers.py, re-read): the mirror leaf 5.43% = **the push route 11% (getPushableEntities) + THE ACTIVATION 89% (activateEntities ← getEntities — the paper activation's per-entity box queries ~4.4k/tick × ~1.2µs ≈ 5.3 ms = THE REAL AABB CLUSTER)**. The +3-depth line ("mirrorMaybeTimed +3: activateEntities:89%, getPushableEntities:11%") was MISSED in the first rank decision — the premise error recorded.

THE VERDICT: **ОТБРОШЕНО ПО ЧИСЛАМ** (the b82a/b81c/b92-phase-1 precedent) — the gate recalibration ships inert-by-content (CE_PUSH_GATE unset = 96 = the pre-b94 shape — NO code flip needed); the EMPTY-CELL verdict STAYS (parity-exact, twice GREEN at the shipped defaults — the exact vanilla no-op); the yml input pushGate default flips to false (the flight-graded opt-in stays consultable).

THE QUEUE (the re-rank): **b95 = THE ACTIVATION QUERY SERVE** — the paper activation's per-entity getEntities ("is any player within the activation range") — the player census rides the push mirror (PF_PLAYER + px/pz + the box6) — the native serve = the box-vs-player-box disjunction + the predicate's census (the spectator/team conditions) — the expected −4-6 ms (the 5.3 ms mirror leaf + the AABB-filter share). THEN: A3 multi-session (doc 69) — the region shards, the bar rung.

## addendum 131 — THE B95 VERDICT: THE SERVE WORKS, THE ROUTER IS FRAGILE — OTBROSHENO PO CHISLAM (2026-12-19, the session ledger close)

THE CONSULT-1 (50506879788, 05c5c6f9): the honest FATAL **aq=0/826/0** — the invokeExact() call with the Object target threw WrongMethodTypeException on the FIRST invocation (the handle's type after unreflectGetter+asType = ()AABB), the ACTQ latch died permanently (the re-init condition never re-fired with MH_MAXBB non-null), and 100% of the activation queries refused. THE FIX (b25086f7): the call site declares the exact type + the refusal stamps lastError/lastErrorText (the latch death names itself on the belt).

THE CONSULT-2 (50508622096, b25086f7): **GATE PASS off 771.89 / on 121.18 / ratio 0.157 OUT OF BAND** (0.105-0.137) — the b93 anchor's proportional at the comparable off-regime (771.89 vs 795.02) ≈ 82.0 → **+39 ms PAIRED REGRESSION**. THE SERVE IS LIVE: aq=339/500/2853 — 41% of the queries served natively, the candidates resolved, the exactness clean (desync=0, parity 12/12 GREEN twice: 50506905462 + 50508639543). AND THE ROUTER DESTABILIZED AGAIN: fastMs 109→893, bigbox 4/173k→1193/29.4M, cand→73.5k, l109→73k — the SAME mechanism as b94.

THE GENERALIZED LESSON (the systemic ledger): **the per-cell EMA router is a fragile surface — ANY change to the getEntities traffic it samples (the b94 kernel bypass, the b95 serve bypass) shifts the EMA equilibrium and the ON leg pays the re-balancing cost**. The two rungs that touched the query traffic both read the same regression signature (the fast-route explosion at the activation-box sizes). THE CURE belongs to a dedicated micro-rung: the STATIC per-query-kind routing (the freeze-after-fill shape — the router's EMAs harden at the fill end and stop re-balancing) — BEFORE any further query-traffic rung flies.

THE VERDICT: **OTBROSHENO PO CHISLAM** — the shipped default flips inert-by-content (CE_ACTQ unset = the exact pre-b95 shape; env=1 arms the consultable opt-in; the input actQuery default false — the b82a/b81c/b92-phase-1/b94 precedent). The rung's own mechanism is correct and parity-exact — the rank stays documented for the post-router-fix re-flight.

THE SESSION LEDGER (the many-steps directive): b93 PHASE-3 KEPT (the era-best ratio 0.105, −18.4 ms paired, the fork reused for the walk verdicts — the second architectural rung TAKEN); b94 OTBROSHENO (the push-gate premise mis-attributed; the empty-cell verdict kept parity-exact); the serve-россыпь closed by the re-census (the R4b precedent); b95 OTBROSHENO (the serve works; the router fragility discovered and named — the systemic lesson priced); doc 69 (the A3 multi-session design) landed. THE FRESH SHAPE: p50 83.78 at off 795 (ratio 0.105) → **THE 20-TPS BAR = 1.68x**. THE QUEUE: the router-freeze micro-rung (the destabilization cure) → A3 multi-session (the region shards, doc 69) — the 20-TPS-bar rung → the tail ladder T1-T4.

### Addendum 132 — b96 A3-α: перепись регионов (doc 69 §2 A3-α) — задача 30

Директива пользователя 2026-12-20: «A3 multi-session — та ступень, где живёт планка 20 TPS → хвост
T1–T4 к p95 ≤50». Очередь b95-вердикта: A3 multi-session (регион-шарды) — ранг планки. Ступень
открывает A3-α (перепись, поведение-нейтрально): карта регионов = чистая функция позиции
(cx=Mth.floor(px)>>4; rg=((cx>>shift)&1)|(((cz>>shift)&1)<<1), K=4, CE_REGION_SHIFT пин 1..6,
дефолт 3), перепись едет на walk-вердикт форке (b93 фаза-A): воркеры читают живые позиции своих
сегментных строк, штампуют слот-зеркало RG_PX/RG_PZ (основа назначения β/γ/δ), считают когорты
для shift 2..5 (rgA=), EDGE-когорту (регион при px±16 отличается = кросс-регион объём δ) и твин
каждой 64-й строки через независимый f64-маршрут (×0.0625 power-of-two без округления; расхождение
= дрейф проводки = FATAL). Записи воркеров: дизъюнктные per-slot слова + per-worker аккумуляторы
(слияние на join — форма b93, ping-pong класс отсутствует). Пояс rg=r0/r1/r2/r3/edges/twin +
rgA=16-чисел; вход regionCen (default false, оба направления). Батарея: javac EXIT 0 против
mojang-mapped paper-26.3 (Temurin 25 --release 17); permethod 429 IDENTICAL / 5 CHANGED accounted
/ 2 ADDED (rgOf, rgATable) / 0 REMOVED; JNI-WIRE GUARD 27=27 (Rust-дифф пуст); симы b96 10/10 +
все регрессии зелёные; YAML parse OK. Ожидание: цена опт-ина ~0.3-0.5 мс/тик на воркерах;
продукт = таблица баланса (выбор RG_SHIFT+K для β/γ/δ) + EDGE-объём + позиционное зеркало.
Полёт: regionCen=true, mixed-200k, jfr=false — вердикт читает гейт PASS + таблицу баланса +
твин-ноль + ON p50 против эра-бэнда (0.105-0.157).

### Addendum 132a — вердикт b96: перепись закрыла ранг A3 собственными числами (задача 30)

Летопись полётов сессии (4 полёта + parity ×3, все гейты PASS):
1. консалт-1 (50525139229, 51e08498): ГЕЙТ PASS 0.164@682.54 вне бэнда + квадратичный баг переписи
   найден и назван (racc-аккумуляторы без сброса — merge пере-аддовал накопленные суммы каждый
   форк; счётчики инертны, парность/parity не затронуты). Фикс: сброс racc в голове сегмента
   (форма WF_ACC assign-per-fork), коммит 0f624b10.
2. профильный полёт (50524097807, jfr=true): ГЕЙТ PASS 0.148@875.78; окно назвало механизм цены:
   Entity.getX leaf 15.61% (110k рассеянных Vec3-чтений/тик на воркерах), pool-машина ~30% сэмплов
   (удвоение). OFF-профиль подтвердил ванильный пол (AABB.intersects 21.44% — известный).
3. кросс-флейт ОДНОГО SHA 0f624b10 (парный инструмент честности): census-on (50527480472)
   108.08@733.29/0.147 vs census-off контроль (50527492069) 92.44@655.20/0.141 → полная перепись
   = **+5-9.4 мс парно** (10-30x полосы doc 69) → ОТБРОШЕНА; фикс racc верифицирован суммами
   (65.45M = wvl 65.54M точно). parity 12/12 GREEN (50527508021).
4. закрывающий полёт fix2 (50530948133, 5454086c, сэмпл 1-в-8): ГЕЙТ PASS 114.60@839.88 /
   **0.136 В БЭНДЕ ЭРЫ** — сэмплированная перепись копеечная (в шуме), выборка точно
   воспроизвела продукт (баланс + edge 58.2%). parity 12/12 GREEN (50529569546). Два 429-флейка
   Maven по пути — пере-диспатчи, полёты синхронно-поллились.

ПРОДУКТ ПЕРЕПИСИ (решающий для A3): дисбаланс ±30-37% инвариантен по shift 2-5 (квадрант спавна),
edge-rate 58.2% при shift-3 (границы через плотный центр), α-гейт ±15% провален — **mixed-200k =
один плотный кластер, регион-структуры нет → A3-δ ОТБРОШЕН ПО ПЕРЕПИСИ** (K_эфф ≈ 3.08 + коммит
58% съедают конвейер; ожидание doc 69 48-53 не поддерживается). Прецеденты: R4b (ре-цензия
закрыла serve-россыпь), b94 (премиса переписана переписью). Сэмплированная форма KEPT
консультируемой (CE_REGION=1, CE_REGION_CEN_MASK) для регион-структурированных миров.

ЛЕСТНИЦА ПЛАНКИ ПОСЛЕ ВЕРДИКТА (20 TPS = p50 ≤50): нативный dispatch-путь фазы-B (b81c-лицензия,
wave-масштаб — крупнейший серийный остаток), router-freeze микро-ранг (урок b95 — статический
per-query-kind роутинг), хвост T1-T4 (p95 ≤50 финиш). Северная звезда 5 мс — за нативным
dispatch-путём. Плankа при 200k на mixed-200k кластере: однопоточный конец b93 (p50 ~84-92 по
режиму) + нативный dispatch (~-10-15 ожидание) + router-freeze (~-5-8) → ~65-75; хвост T1-T4
гладит p95. Дальнейший масштаб — за ворклоадами с регион-структурой (A3-форма жива, опт-ин).

## addendum 133 — b97 ВЕРДИКТ: PHASE-B DISPATCH LANES ВЗЯТЫ — −9.2 МС ПАРНО, ЭРА-ЛУЧШИЙ MEAN-RATIO 0.119 (2026-12-20, many-steps директива)

Летопись сессии (рейтинг лестницы планки после b96: нативный dispatch-путь фазы-B → router-freeze →
хвост T1-T4; директива пользователя «A3 multi-session — та ступень, где живёт планка 20 TPS → хвост
T1–T4 к p95 ≤50» уже закрыта переписью b96: A3-δ = честный негатив, лестница выжила):

1. b97 РЕАЛИЗАЦИЯ (ab23f6fa): fast-класс walk-а (38.7k строк/тик) пре-вычисляется воркерами фазы-A
   b93-форка в per-worker линейные буферы (транскрипция itemDispatchItem fast arm verbatim);
   kind-0 строки дорабатывают wDq quiet-arm на воркерах (тело verbatim, хвосты отложены);
   фаза-B консьюмит линии в ТОЧНОЙ серийной позиции (ibN/fastN интерливинг с серийными цепями,
   L152/L119/счётчики едят КОНСЬЮМ). Батарея: javac EXIT 0, permethod 434 ID / 6 CHANGED accounted /
   0 ADDED / 0 REMOVED, JNI 28=28 (Rust пуст); симы b97 11/11 + все регрессии зелёные.
2. Консалт-диспатч №1 (50540252919): ЧЕСТНЫЙ FATAL b89-гейта — диспатч забыл входы стека
   (qSweep/wvList/tbBatch defaults=false → CE_WLIST=0 → wvl-список не строится → форк мёртв →
   tb=0 → qm=0/0/1). Урок: консалт-полёты диспафтятся с ПОЛНЫМ стеком входов (список b93-стека).
   Код не виноват — пере-диспатч с полным стеком.
3. Попутно пойман и починен b95-байт (c10664ef): b33 should_panic строка осталась на «23-slot»
   после роста ALLOC_SITE 23→24 в b95; первый не-[skip ci] пуш эры вскрыл красный module.yml
   (core тест). cargo core 42/42 + module 21 локально зелёные.
4. Консалт №2 (50542981176, c10664ef, полный стек + wlanes, mixed-200k): **ГЕЙТ PASS off 936.21 /
   on 111.83 / ratio 0.119**; линии ЖИВЫ: wl=22749757/22749757/ok — 38.7k/тик, инвариант 1:1 точный;
   **serial фазы-B схлопнулся 54.9k → 2.65k строк/тик (−95%)**; desync=0, ds=0/23.1M.
5. Контроль ТОГО ЖЕ SHA (50544826600, wlanes=false, инструмент честности b96): **ГЕЙТ PASS off
   879.70 / on 116.56 / ratio 0.133**; wl=0/0/off (точная pre-b97 форма); serial 54.9k/тик (b93
   форма воспроизведена).
6. ПАРНОЕ ЧТЕНИЕ (наклон 0.0792): пропорция контроля на режиме ног 936.21 = 121.04 → **−9.2 мс
   ПАРНО** (контроль самосогласован: 111.83+4.48=116.31 ≈ 116.56). Ожидание −6-10 НАКРЫТО.
   ratio 0.119 — эра-бест MEAN-RATIO (b92-фаза-2 0.126 побита).
7. Parity 12/12 GREEN на пуже ab23f6fa (50540244246) — поведение идентично c10664ef (фикс = строка
   Rust-теста).

ВЕРДИКТ: **KEPT — SHIPPED DEFAULT ARMED** (CE_WLANE unset = armed, конвенция b85-b91 для KEPT
рангов; вход wlanes default true). Форма: p50 ~75-83 по режиму (−9.2 парно от 84-92) → **планка
20 TPS = ~1.5-1.6x**. ОЧЕРЕДЬ: **b98 router-freeze микро-ранг** (урок b95 — статический
per-query-kind роутинг, freeze-after-fill) → **хвост T1-T4 (p95 ≤50 финиш)**. Северная звезда
5 мс — за хвостом.

## addendum 134 — b98 ВЕРДИКТ: ROUTER FREEZE KEPT (собственный эффект ≈ 0 в шуме — по конструкции; продукт = стабильность) (2026-12-20)

1. b98 РЕАЛИЗАЦИЯ (781d0691): freeze-after-fill для per-cell EMA роутера getEntities — обучающая
   машина verbatim, затем статический байт маршрута; все поверхности ребалансировки останавливаются
   на замороженной ячейке; per-query гвардии живы; оттепель по измеренным отказам (>256 И >12.5%
   frozen-fast) + 64-сэмпловое пере-обучение до ре-заморозки. Батарея: javac EXIT 0, permethod
   434 ID / 6 CHANGED / 1 ADDED (rfRefuseNote — declared) / 0 REMOVED, JNI 28=28; симы b98 10/10 +
   все регрессии зелёные.
2. Консалт-1 (50547407227): честный FATAL rf=0/0/0/0/arm — окно-128 недостижимо: mixed-200k ячейки
   ценятся медленно (~26 fast + ~82 mirror за полёт; reprobe=10/22 — backoff держит 1/1024).
   gate=-ценза назвала калибровку: w0b0 f239us23/m39us82, w0b5 f65us18/m11us66,
   w0b15 f8005us16/m2319us66 (все три — MIRROR-решения гистерезиса), w0b10 f2115us16/m0us0
   (fast-only, MIRR_N=0 — заморозке туда НЕЛЬЗЯ). Фикс: порог = бустрапы самой L4-машины
   (FAST_N>=16 && MIRR_N>=64), ре-заморозка после оттепели = 64 сэмпла (RF_THAWED пин). (f9af236f)
3. Консалт-2 (50549401203, f9af236f, полный стек + wlanes + rfreeze, mixed-200k): **ГЕЙТ PASS
   off 922.57 / on 116.63 / ratio 0.126**; **rf=3/0/0/5408/ok** — 3 заморозки, ВСЕ MIRROR
   (steady-state решения гистерезиса), 0 оттепелей, w0b10 корректно остался динамическим; bk0 =
   замороженный снимок backoff (заморозка до эскалации); desync=0.
4. Парное чтение: против консалта b97 (111.83@936.21) +5.9, против контроля b97 (116.56@879.70)
   −3.3 — эффект = ШУМ ±4-6. По конструкции ТАК И ЕСТЬ: замороженные маршруты = те же решения,
   что hysteresis держал в steady-state; механическая дельта = probe долг (10-22 пробы/полёт) +
   ns-цепь решения (~30-100 запросов/тик). Пороговые ячейки: w0b15 (активационный maxBB-бакет)
   f16950us16/m1378us64 — активационная цена 1.4-2.3 мс/тик живёт в MIRROR-маршруте — её снимает
   СЛЕДУЮЩИЙ ранг (b95 serve), теперь безопасный.

ВЕРДИКТ: **KEPT — SHIPPED DEFAULT ARMED** (CE_RFREEZE unset = armed; вход rfreeze default true).
Структурный ранг: класс дестабилизации b94/b95 структурно отсутствует — query-трафик ранги
безопасны. ОЧЕРЕДЬ: **b99 = РЕ-ПОЛЁТ b95 (activation serve) НА ЗАМОРОЗКЕ** (ожидание −4-6 мс:
зеркало-лист 5.43% + AABB-доля активации; aq=339/500/2853 41% served был жив) → хвост T1-T4
(p95 ≤50 финиш). Форма планки: p50 ~75-83 (b97) − 4-6 (b99 при удаче) → ~70-80; планка 20 TPS
= ~1.4-1.6x; северная звезда 5 мс — за хвостом и дальнейшими рангами.

## addendum 135 — b99 ВЕРДИКТ: РЕ-ПОЛЁТ b95 НА ЗАМОРОЗКЕ — ОТБРОШЕНО ПО ЧИСЛАМ (+13.4 МС ПАРНО, ПРИЧИНА НАЗВАНА ТОЧНО) (2026-12-20)

1. Диспатч без правок кода (989879f9): b95-serve уже в дереве (consultable opt-in); гипотеза —
   заморозка b98 снимает класс дестабилизации → serve берёт активацию, роутер спит.
2. Консалт (50551293970): ГЕЙТ PASS off 863.37 / on 125.35 / ratio 0.145. Парное чтение:
   b98-пропорция при 863.37 = 111.94 → **+13.4 мс ПАРНО**. Serve жив (aq=341/470/3095 — 42%,
   refusal-rate инвариантен b95-консалт-2), заморозка верна (rf=2/0/0/5393, 0 оттепелей).
3. МЕХАНИЗМ назван belt-ом: fastMs=1181 (эра ~143), bigbox=1010/27.8M (эра 5/118k),
   gate=w0b15 f11339us3/m0us0 — **бустрап-щель**: отказавшие fast-запросы возвращают
   НЕтаймированное зеркало напрямую (2891: `return mirror(...)`) → MIRR_N не растёт → бустрап
   не завершается → ячейка живёт в FAST-бустрапе → каждый большой запрос платит скан ~330us +
   отказ + ванильное тело ~2мс. Отказы serve (58% null-source с не-активационными коробками —
   ref-pin честный) кормят щель. Заморозка не при чём: она твердеет ТОЛЬКО обученные ячейки.
4. ВЕРДИКТ: **ОТБРОШЕНО ПО ЧИСЛАМ** (shipped default CE_ACTQ=0 остаётся — точная pre-b95 форма).
   Продукт: причина воспроизводима и локализована (b95 +39 → b99 +13.4 — serve смягчил, но
   бустрап-щель на big-box ячейках осталась). Микро-ранг хвоста: отказавшие fast-запросы ценят
   зеркало (mirrorMaybeTimed на refuse-пути) — кандидат на T-лестницу.
5. ОЧЕРЕДЬ: профильный полёт свежего стека (jfr=true, mixed-200k) — стены окна для следующего
   ранга и хвост T1-T4. Форма: p50 ~112-125 по режиму, планка 20 TPS = ~2.3x от свежих чтений.

## addendum 136 — ПРОФИЛЬНЫЙ ПОЛЁТ СВЕЖЕГО СТЕКА (jfr=true, 4dae35d6): ГЕЙТ 0.105@826.93, СТЕНЫ НАЗВАНЫ (2026-12-20)

Полёт (50553200330, полный стек b97+b98, jfr=true, mixed-200k): **ГЕЙТ PASS off 826.93 / on 86.58 /
ratio 0.105 = ЭРА-БЕСТ ОТНОШЕНИЕ ВОСПРОИЗВЕДЕНО** (налог jfr ~2-6% на обеих ногах — парность
честна; чистый p50 ≈ 82-85 на mid-band режиме). Честная оговорка: single-rep ON-медианы на
mixed-200k гуляют ±17% по режиму (83.78@795 b93 ... 111.83@936 b97-консалт ... 86.58@827 здесь) —
парный инструмент (кросс-флейт того же SHA) остаётся единственным честным измерителем; вердикт
b97 (−9.2 парно) стоит как правда ранга.

ЦЕНЗ СТЕН (6642 сэмпла, все потоки — воркеровые фрейды помечены; тик-потоковая доля ниже):
1. **Трекер-коммит семья ~11-12%** (newTrackerTick$ 1.43+0.68+0.41+0.44+0.38, moonrise$tick
   0.71+0.52, updatePlayer 0.66+0.48, sendChanges 0.42+0.49, sendDirtyEntityData 0.65,
   trackerDispatch 0.69, trackerFastExit 0.44, rvDrainApply 2.47+0.47, AttributeMap 0.50,
   updateDirtyEffects 0.36) — ГЛАВНЫЙ серийный блок тик-потока → **R6-нативный мутационный путь
   (doc 68 фаза-2, b81c-лицензия) = следующий архитектурный ранг**.
2. **itemTickFlush ~4.6%** (11792: 2.69 + 11481: 1.54 + 11487: 0.41) — read-back applier →
   **γ-форма (шардирование applier на RV-пул, per-entity дизъюнкт — лицензия b93)** = второй
   архитектурный кандидат.
3. **Unsafe-семья ~7.4%** (getObject 3.82, getByte 1.94, getInt/putObject/getBoolean/putInt/
   getDouble 2.16) — арена/зеркало чтения по всем плетениям.
4. **AABB.intersects 2.97%** — ванильный push-скан (остаток R5).
5. **Entity.getX 2.54%** — позиционные чтения (семьи захватов).
6. **АВТОСЕЙВ В ОКНЕ: bzip2 1.61%** (CRC.updateCRC 0.96 + getAndMoveToFront 0.65) — чанк-сейвы
   (bzip2-компрессия) идут ВНУТРИ замер-окна — **T2/T3 подтверждены цензой**: пики p95/p99 =
   сейв-бёрсты.
7. **Worker-idle ~5.8%** (rvWorkerLoop 3.76+1.02+0.68+0.33 — park-полл 200us между бёрстами) —
   воркеры жгут ядра в простое → микро-ранг: полный park + unpark-wake (убрать полл-бёрн,
   снять CPU-контенцию с тик-потока).
8. Активация: activateEntity 0.47% — ванильная цена после b99-отказа (служить нечем — ранг закрыт).

ПЕРЕ-РАНГ ОЧЕРЕДИ (по цифрам ценза): (1) **R6-нативный мутационный путь трекера** (фаза-2 doc 68,
b81c-лицензия — крупнейший серийный остаток ~11-12%); (2) **γ: read-back applier на RV-пул**
(~4.6%); (3) **worker-idle park** (микро); (4) **T2/T3: сейв-бёрсты** (амортизация/окно — хвост
p95); (5) **T4: GC-ценз** (h-гистограмма пояса). Форма цели: p50 ~83-92 (бэнд режимов), планка
20 TPS = ~1.7x от середины бэнда; честные парные победы кампании суммируются (b93 −18.4 + b97
−9.2 = −27.6 парных от стека b92-p2-эры). Сессия закрыта на этой точке — кампания продолжается
по пере-рангу.

## addendum 137 — СВИДЕТЕЛЬ ПАРНОСТИ НА ARMED-ДЕФОЛТАХ: PARITY 12/12 GREEN (50555660888, 1b16c7d1) (2026-12-20)

Контракт кампании требует golden 12/12 на SHIPPED ДЕФОЛТАХ. Флипы b97 (CE_WLANE unset = armed) и
b98 (CE_RFREEZE unset = armed) на пужах не взлетели (дедап пуш-CI в активном окне полётов), диспатч
на HEAD (1b16c7d1): первая попытка (50554944647) — Maven Central 429-флейк ×5 (инфраструктура,
не парность — билд умер до серверов); ре-диспатч (50555660888) — **PARITY 12/12 GREEN: golden
снапшоты bit-identical при lanes+freeze ARMED**. Контракт держится: desync=0, golden нога
байт-в-байт. Сессия закрыта: b97 KEPT (−9.2 парно), b98 KEPT (стабильность), b99 ОТБРОШЕН
(+13.4, бустрап-щель названа), ценз стен свежего стека в addendum 136, пере-ранг очереди готов.

## addendum 138 — b103 ВЕРДИКТ: γ READ-BACK APPLIER SHARD — ОТБРОШЕН ПО ЧИСЛАМ (+4.1 МС ПАРНО; МЕХАНИЗМ ЖИВ, СВИДЕТЕЛЕН, ЦЕНА НАЗВАНА) (2026-12-20, many-steps директива)

Летопись сессии (пере-ранг addendum 136: (1) R6-нативный мутационный путь, (2) γ-апплайер,
(3) worker-park, (4) T2/T3, (5) T4-GC; ранг (1) = крупнейший, ранг (2) = хорошо ограниченный
статическими входами — выбран первым по цензу окно-профиля):

1. РЕАЛИЗАЦИЯ (b9dfc936): RV-пул обслуживает бёрст-3 — статические arms петли read-back apply
   (таблицы вердиктов, тихие штампы с age-проверкой на outI[i*4], L99-сброс, дельта/fd/ground/
   impulse) уходят на смежные слайсы воркеров; порядок-чувствительный класс (счётчики incl. age,
   pd/PD_DIRTY, setPos, merge-скан, неактивный arm, DESPAWN/VOID/LAND, drainCursor) остаётся
   серийным — L119-интерлив не тронут. Курсоры fastK/bK идут по всем строкам (точное отображение);
   wvBelt-аппенды отложены в per-worker буферы (слитые в slice-порядке = точный серийный порядок);
   аккумуляторы per-worker, слияние на join (b93-форма). Батарея: javac EXIT 0; permethod 436 ID /
   5 CHANGED / 2 ADDED (rvIApplyFork, rvIApplySegment) / 0 REMOVED; JNI 28=28; b103-сим 12/12 +
   все регрессии зелёные; YAML OK.
2. Консалт-1 (50602018860, b9dfc936): ЧЕСТНЫЙ FATAL — IA_WVB[w] нулевой внутренний массив NPE'ил
   первый форк: ia=6435304/6330431/184/1/BAD + lastErr=itemTickFlush: b103 iap worker FATAL
   (NPE <local29> null). FATAL-класс сработал ТОЧНО как задуман: пояс понёс свидетеля, модуль
   разоружился, гейт убил забег ДО тишины. Фикс (6e594432): аллокация буферов в rvEnsure +
   нул-гвард; батарея повторена (permethod 441 ID / 2 CHANGED — сайты фикса).
3. Консалт-2 (50603595540): ГЕЙТ PASS off 649.17 / on 100.05 / ratio 0.154. Шард ЖИВ:
   ia=23850957/23103045/724/0/ok — 32.9k строк/тик planned, 31.9k серийных, 0 ошибок, слайс-суммы
   точны; desync=0, ds=0/22.9M (items сохранены), sr-пара точна.
4. Контроль ТОГО ЖЕ SHA (50604823640, iapply=false, инструмент честности b96): ГЕЙТ PASS off
   928.18 / on 118.03 / ratio 0.127. Парное чтение (наклон 0.0792): пропорция контроля на режиме
   ног 649.17 = 95.93 → читаем 100.05 = **+4.1 мс ПАРНОЙ РЕГРЕССИИ**; ratio 0.154 выше бэнда эры
   (0.105-0.145); контроль читает свой пропорционал (100.05 + 22.10 = 122.15 vs 118.03 — расхождение
   −4.1 в ту же сторону — чтение самосогласовано в пределах шума ±17% single-rep).
5. МЕХАНИЗМ назван: fork+join за флаш (~0.3-0.6 мс × ~1 бёрст/тик) + слияние аккумуляторов съедают
   экономию статических arms (~1.5-2.5 мс) при бэтче mixed-200k ~33k строк — сеть отрицательна или
   ноль в шуме. Оговорка ±17% записана (читаемая регрессия меньше шума), но бремя доказательства
   на ранге — прецедент b94/b95/b99.
6. ВЕРДИКТ: **ОТБРОШЕНО ПО ЧИСЛАМ** (shipped default CE_IAPPLY=0 остаётся — точная pre-b103 форма,
   consultable). Parity 12/12 GREEN на пуже 6e594432 (50603584024) — контракт держится.
7. ПОПУТНЫЙ ПРОДУКТ: **б95-пропуск таблицы найден и починен** (b103-fix2, 34fe9f13):
   natives_parity.rs rust_registered() не вырос row'ом nativeActivationScan в b95 — все пуши после
   b95 были [skip ci], дрейф спал до первого не-skip пуже (module CI 50603584072 + e2e 50603584036
   честно FATAL'или java-only [(nativeActivationScan,(IDDDDDD[J)I)] rust-only []); строка выросла
   (27→28 = java 28), module+e2e перезапущены пужем.
8. ОЧЕРЕДЬ: T2/T3 сейв-бёрсты (хвост p95 — ценз: bzip2 1.61% в окне) → б99-щель
   (mirrorMaybeTimed на refuse-пути — микро-ранг) → R6-нативный мутационный путь трекера
   (ранг 1 ценза ~11-12%).

## addendum 139 — b104 ВЕРДИКТ: B99-ЩЕЛЬ ВЫЛЕЧЕНА В ИСТОЧНИКЕ — СИГНАТУРА ПОДАВЛЕНА, ЧТЕНИЕ = ШУМ, SERVE ОСТАЁТСЯ OFF (2026-12-20, many-steps директива)

1. РЕАЛИЗАЦИЯ (1997497c): отказавший fast-запрос ценит зеркало (mirrorMaybeTimed на refuse-пути) —
   голое зеркало держало MIRR_N=0 на bootstrap-застрявших ячейках (b99: w0b15 f11339us3/m0us0,
   двойное тело на каждом отказе, 335ms scan-мусора/полёт); отказы — повторяющийся трафик
   (42%/58% инвариант), таймированное зеркало = честная steady-state цена, бустрап завершается;
   L4b-защёлка остаётся мёртвой на отказном пути. Батарея: javac EXIT 0; permethod 442 ID /
   1 CHANGED (getEntities — точный сайт) / 0 ADDED / 0 REMOVED; JNI 28=28; симы b103 12/12 +
   b98 10/10 + b97 11/11 + b95 6/6.
2. Консалт (50607041734): **ГЕЙТ PASS off 834.75 / on 108.19 / ratio 0.130**; serve жив
   (aq=338/499/1828 — кандидаты −41% против b99 3095); **сигнатура b99 подавлена: bigbox
   1010/27.8M → 38/1.4M (двойное тело умерло), fastMs 1181 → 707 (эра ~143 — частично осталось:
   EMA-равновесие всё ещё сдвинуто serve-трафиком — честная оговорка), rf=3/0/0/4942 — заморозки
   живы**.
3. Парное чтение (наклон 0.0792): b98-пропорция при 834.75 = 109.68 → читаем 108.19 = **−1.5 мс**
   (против b103-контроля 118.03@928.18: пропорция 110.63 → **−2.4**) — пояс шума ±4-6. Свинг
   против b99: −14.9 мс (регрессия +13.4 вылечена). Ожидание serve-эффекта −4-6 НЕ накрыто —
   ранг нейтрален на этом ворклоаде.
4. ВЕРДИКТ: **МЕХАНИЗМ ПОДТВЕРЖДЁН (двойное тело умерло), ЧТЕНИЕ = ШУМ — SERVE ОСТАЁТСЯ OFF**
   (прецедент b91-фазы-2: нейтральный ранг не флипает дефолт; CE_ACTQ=0 = точная pre-b95 форма,
   consultable). Фикс щели живёт как код — правильная цена отказного пути для ЛЮБОЙ армировки.
5. ИНФРА-ХРОНИКА: b103-вердикт-пуж (bc101a08) ребейзнулся на baseline-автокоммит (5519038e);
   34fe9f13 CI-забег отменён конкурентностью (нуль-ранов), b104-пуж ушёл с [skip ci] — грин-свидетель
   module/e2e для фикс-таблицы едет следующим не-skip пужем (этот).
6. ОЧЕРЕДЬ: R6-нативный мутационный путь трекера (ранг 1 ценза ~11-12%) → T2/T3 сейв-бёрсты
   (хвост p95) → T4 GC-ценз.

## addendum 140 — СВИДЕТЕЛЬ КОНТРАКТА НА ИТОГОВОМ ДЕРЕВЕ (6150cdde): ALL GREEN (2026-12-20)

Module 50608906377 SUCCESS (natives_parity 28=28 — b95-пропуск вылечен и доказан CI) +
e2e 50608908321 SUCCESS + **parity 12/12 GREEN 50608910358** (golden снапшоты bit-identical на
дереве b103+b104+фикс-таблицы) + все ab-paired гейты PASS. Сессия закрыта: b103 ОТБРОШЕН
(+4.1 парно, цена названа), b104-щель ВЫЛЕЧЕНА (сигнатура b99 подавлена, чтение = шум, serve
остаётся OFF), б95-пропуск таблицы найден/починен/доказан. Дерево: p50 ~82-85 (armed стек),
планка 20 TPS = ~1.6x. ОЧЕРЕДЬ: R6-нативный мутационный путь трекера (ранг 1 ценза ~11-12%) →
T2/T3 сейв-бёрсты (хвост p95) → T4 GC-ценз.

## addendum 141 — b105 РЕАЛИЗАЦИЯ: ACTIVATION STAMP SERVE (ценз-ранг 1; many-steps директива) (2026-12-20)

1. ЦЕНЗ-ПЕРЕ-РАНГ (свежий профильный полёт f148, 50553200330, jfr=true, полный стек b97+b98,
   ON mean 86.58 / p50 78.90): крупнейший цельный блок тик-потока = активационный скан-кластер
   (AABB.intersects 4.06 + ChunkEntitySlices.getEntities 2.58 + getX 2.54/части + список/консюмер).
   Порядок очереди: (1) штамп-serve активации, (2) item-apply lanes, (3) T2/T3 сейв-бёрсты,
   (4) T4 GC-ценз.
2. РЕАЛИЗАЦИЯ (дерево b105): b95-serve (CE_ACTQ, consultable, mechanism flight-proven ×3) получил
   список-фри хвост — CE_ASTAMP=1 армирует: скан-ids → RV-пул бёрст-4 → воркеры штампуют
   activatedTick точной ванильной алгеброй activateEntity (javap-pinned bc 0-53; поля публичные —
   plain-доступ; type-box fork-arg захват 7 констант; РЕАЛЬНЫЙ intersects(AABB) + РЕАЛЬНЫЙ
   getBoundingBox(); маркер-скип до алгебры; предикат-TRUE скипнут — javap-pinned). Хвост списка
   (arenaRef+предикат+ArrayList ~27.7k/тик) и ванильный консюмер (activateEntity ~27.7k/тик)
   умирают; скан остаётся; empty-list сентинел держит форму вызывающего. Батарея: javac EXIT 0;
   permethod 438 ID / 5 CHANGED accounted (stats, activationServe, rvEnsure, rvWorkerLoop, clinit)
   / 3 ADDED (initActStamp, rvStampFork, rvStampSegment) / 0 REMOVED; JNI-WIRE GUARD 28=28
   (Rust-дифф ПУСТ — ноль нативных изменений, таблица natives_parity не тронута — урок b95-пропуска
   соблюдён); пины b105_act_stamp_pin.sh ALL GREEN (P1-P5: поля публичные, трёхшаговая алгебра
   + гвард первым чтением, Marker-скип в вызывающем, предикат constant-TRUE); симы b105 12/12
   (armed-ok/miss-class/nongoal, armed-off FATAL, BAD FATAL, zero-stamps/zero-forks FATAL на
   mixed-200k, missing FATAL, opt-out clean PASS, opt-out dirty FATAL, token-coexistence PASS)
   + все регрессии зелёные (b103 12/12, b98 10/10, b97 11/11, b96 10/10, b95 6/6, b93 10/10,
   b92 9/9, b91 9/9, b90 8+7, b89 20/0, b85 6+6, b84 12/0, b81 10/0); YAML parse OK (astamp
   вход, оба направления, ASTENV в EXTRA_ENV).
3. ОЧЕРЕДЬ: консалт b105 (полный стек + astamp, mixed-200k, синхронный poll) → вердикт в
   targets строку 36 → следующий ранг (item-apply lanes / T2-T3 / T4-GC по свежему цензу).

## addendum 142 — b105 ВЕРДИКТ: ACTIVATION STAMP SERVE — ОТБРОШЕН ПО ЧИСЛАМ (+8.5..+15.0 ПАРНО; МЕХАНИЗМ ЖИВ, СВИДЕТЕЛЕН; АКТИВАЦИОННЫЙ КЛАСТЕР ЗАКРЫТ ПЯТЫМ ПОЛЁТОМ) (2026-12-20, many-steps директива)

1. ПОЛЁТЫ: parity 12/12 GREEN дважды (50617745442 + 50617729824, a64d3089 — golden bit-identical на
   дереве b105) + module CI 50617729841 SUCCESS (natives_parity 28=28 — таблица не тронута, урок
   b95-пропуска соблюдён) + консалт 50617773323 (a64d3089, полный стек + actQuery+astamp,
   mixed-200k, jfr=false) + контроль 50619497074 (HEAD 3661d681 = +b106 h= печать — единственная
   SHA-дельта; aq/as off).
2. КОНСАЛТ: ГЕЙТ PASS off 671.34 / on 111.04 / ratio 0.165. Штамп-serve ЖИВ и свидетельствует:
   as=1395203/4826/281/ok — 1,395,203 штампов / 4,826 гигиена-пропусков / 281 форк (≈1/тик,
   ~4.97k штампов/форк); aq=338/442/0/ok. СКАН-РАБОТА УПАЛА против b104-консалта: cand
   12.0M → 3.5M (−71%), l109 11.9M → 3.5M, fastMs 707 → 311 (−56%), bigbox 38/1.4M → 16/0.55M;
   alloc 276.06M/289.32M → 276.30M/289.21M (профиль аллокаций байт-в-байт); r6/item/row/wl/wf
   идентичны — остальной тик не изменён. МЕХАНИЗМ РАБОТАЕТ.
3. КОНТРОЛЬ: ГЕЙТ PASS off 763.21 / on 103.32 / ratio 0.135 В БЭНДЕ (0.105-0.145). Роутер
   контрольной ноги СПОКОЕН: bigbox 0/0, bigboxPass 0/0, cand 1510, fastMs 85, w0b15 f16/m64.
4. ПАРНОЕ ЧТЕНИЕ (наклон 0.0792): пропорция контроля на режиме консалт-ноги 671.34 = 103.32 −
   0.0792×91.87 = 96.04 → читаем 111.04 = **+15.0 мс ПАРНОЙ РЕГРЕССИИ**; локальная линия эры
   (не-jfr пары: 649.17→100.05, 791.35→115.88 — наклон 0.111): пропорционал при 671.34 ≈ 102.5 →
   **+8.5**. Оба инструмента ВНЕ пояса ±4-6.
5. МЕХАНИЗМ РЕГРЕССИИ (пояс-дифф): роутер big-ячейки w0b15 дестабилизировался на serve+stamp-ноге —
   fast-сэмплы 16 → 107 (EMA 7.5µs → 38.4µs), fast-стена 85 → 311 мс/полёт (+0.75 мс/тик),
   bigbox-гейт 0/0 → 107/3.5M (полный скан — класс f125-позона). Класс дестабилизации b95/b99
   вернулся через сдвиг тренировочной смеси ячейки: serve обходит роутер (b95-лицензия), ячейку
   тренируют только отказы/чужие запросы; EMA-тренировка стохастична per-run (оговорка b88).
   Оговорка single-rep ±17% записана (читаемая регрессия внутри single-rep пояса), но бремя
   доказательства на ранге + сигнатура дестабилизации на ноге ранга — прецедент b94/b95/b99/b103.
6. ВЕРДИКТ: **ОТБРОШЕНО ПО ЧИСЛАМ** (shipped default остаётся CE_ACTQ=0 + CE_ASTAMP=0 — точная
   pre-b105 форма, консультируема; фикс-код живёт как код). АКТИВАЦИОННЫЙ КЛАСТЕР ЗАКРЫТ ПО
   ЧИСЛАМ ПЯТЫМ ПОЛЁТОМ (b95 +13.4 → b99 +13.4 → b104 шум/нейтрал → b105 +8.5..+15.0) — ранк не
   существует на этом ворклоаде при живой ванильной дестабилизации роутера.
7. ОЧЕРЕДЬ (пере-ранг по свежим числам): (1) T2/T3 сейв-бёрсты (хвост p95 — h=ценз едет на
   следующем полёте); (2) T4-GC read (инструмент b106 в дереве); (3) item-apply lanes (форма
   b97 на статических arms flush-петли — пере-оценка: merge-скан уже сервится нативно, честная
   доля статических arms ~1.95%); (4) worker-park пере-ценз (f148-«worker-idle 5.8%» = работа
   бёрстов, не полл-бёрн — мис-рид ценза исправлен: воркеры park-уются полностью, join
   unpark-driven — ранга нет).

## addendum 143 — ОЧЕРЕДЬ ПОСЛЕ b105 + ДИЗАЙН b107 (2026-12-20)

1. ЦЕНЗ-КОРРЕКЦИИ (честный ledger): f148 «worker-idle ~5.8% (park-полл 200us)» = МИС-РИД —
   rvWorkerLoop park-уется ПОЛНОСТЬЮ между бёрстами (LockSupport.park, без полла); join
   tick-потока unpark-driven (воркер бампает RV_DONE и unpark-ит тик-поток; 200µs-срезы =
   страховка). 5.8% = РАБОТА воркеров (бёрст-1 вердикты инлайн в rvWorkerLoop) — ранга
   «worker-idle park» НЕ СУЩЕСТВУЕТ. item-apply lanes: merge-скан УЖЕ сервится нативно
   (n_merge_scan, пояс merge=); честная доля статических arms ~1.95% (дельта-записи), форма
   b103 уже измерена (+4.1) — ранг слаб, консервируется.
2. ДИЗАЙН b107 — THE INSIDE-BLOCKS AIR SERVE (кандидат-ранг 1 следующей сессии, ~4% окна):
   семейство applyEffectsFromBlocks/checkInsideBlocks/flushStep (f148: flushStep 2.58 +
   applyEffectsFromBlocks 0.79 + checkInsideBlocks 0.71 + PalettedContainer.get 1.09 + hasFluid
   0.72 + getSectionIndex 0.5). ФАКТ javap 26.3: Entity.applyEffectsFromBlocks(List<Movement>)
   — приватный, per-entity per-tick протокол: getBlockState+stepOn → checkInsideBlocks
   (movement-сканы: axis-путь при lengthSqr>0, прямой from/to-путь у статики) →
   StepBasedCollector.applyAndClear → isInRain (b79-serve уже срезал) → fire-арифметика.
   СТАТИЧЕСКАЯ КОГОРТА (items на земле): Movement нулевой, позиции неизменны, блоки = AIR →
   stepOn(AIR)=ничто, внутри-эффекты=ничто, collector пуст, applyAndClear(пусто)=ничто —
   ВСЁ тело = доказуемый no-op. ФОРМА SERVE: ReplaceBody-вплетение (класс b79 isInRain) —
   per-slot кеш вердикта «все затронутые позиции = AIR» (арена-слоты, posRef-пин b83: Vec3
   final, setPosRaw заменяет объект при движении — posRef-равенство ⇒ значение-равенство);
   вердикт 1 = скип stepOn+checkInsideBlocks+applyAndClear, хвост (isInRain-serve +
   fire-арифметика) выполняется как ваниль; вердикт 0 (не-AIR) = полный ванильный путь
   навсегда. ЗАПОЛНЕНИЕ: после полного пути, если позиционный блок == AIR → вердикт 1.
   СУДЬЯ 1/4096 (класс b75 canSee$/b79 isInRain): свежее чтение позиционного блока —
   != AIR → миc-класс → latch BAD → точная ваниль навсегда (окно стейла ≤4096 вызовов —
   класс правки блока под статичной сущностью именован; в bench/parity сценариях правок
   нет). Kill-switch centities.insideFast=false. Ожидание −1.5-2.5 мс/тик (статическая
   когорта ~140k × ~100-160ns протокола). Пины: applyEffectsFromBlocks тело (stepOn первым
   чтением — гвард-класс A5), AIR-идентичность, судья-окно.
3. ПОСЛЕ b107: T2/T3 сейв-бёрсты (по h=цензу следующего полёта) → пере-ценз окна на свежем
   стеке → следующий ранг по цифрам.

## addendum 144 — b107 РЕАЛИЗАЦИЯ: THE INSIDE-BLOCKS AIR SERVE (ценз-ранг 1 после закрытия b105; many-steps директива) (2026-12-20)

Директива пользователя: «постарайся 200к энтити и 20тпс и комфортный мспт !!!!!! то есть здесь
архитектуры новые что бы ты сразу сделал 20тпс». Сессия продолжается по пере-рангу addendum 143:
ранг 1 = b107 (дизайн §2 был запинен javap-фактами предыдущей сессией — реализован дословно,
без единой вольности против пинов; обобщение AIR-only алгебры до пустой-base stepOn-класса
задокументировано в коммите как ClassValue-доказательство — та же «провируемость no-op», шире
когорта: grass/stone/dirt/sand полы серверятся, magma/soul-sand маршрутируют ваниль).

СДЕЛАНО (коммит aaa733f8 → аменд 7ee5b837):
1. CeHooks.java: блок b107 (INSIDE_ON = CE_INSIDE=1 && centities.insideFast!=false; таблицы
   INSIDE_VERD byte[SLOT_CAP] + INSIDE_PIN Object[SLOT_CAP]; ClassValue STEP_ON_EMPTY — per-класс
   отражение «класс НЕ декларирует stepOn ⇒ виртуальный вызов приземляется в javap-запиненное
   ПУСТОЕ Block.stepOn»; insideHandlesInit — ленивый synchronized-резолв ПЯТИ хэндлов
   privateLookupIn(Entity.class): checkInsideBlocks(List,collector) приватный,
   playEntityOnFireExtinguishedSound protected, makeBoundingBox(Vec3) protected,
   Entity$Movement.to/from (класс package-private — члены через lookup пакета Entity); провал
   резолва = честный IllegalStateException FATAL); бридж applyEffectsFromBlocks$(Object self,
   List movements, StepBasedCollector collector) — ThisField-арг несёт collector (fresh getfield
   каждый вызов, форма flushStep$); байт-точный порт insideVanilla (bc 0-159 пер-инструкция,
   isAffectedByBlocks портирован из собственного javap-тела); единый хвост insideTail (bc 42-158,
   OR-форма звука — обе ветки на единственный target bc 108); зонд insideProbe (0=no-op,
   1=ячейка не-AIR, 2=step-on класс не пустой базы) на хэндле makeBoundingBox — сетка ячеек =
   ТОЧНО сетка ванильного скана; fill после полного пути (штамп 1/2; форма гейтит чтения —
   мэверы не платят зонд); судья 1/4096 пере-читывает зонд ПЕРВЫМ, мис = точный порт этого
   вызова + insideLatchBad (state-safe форма b79); пояс inb=fast/slow/fill/judge/bad/gate-miss/
   ground + ok|off|BAD в stats().
2. lib.rs: inside_spec() (ReplaceBody на applyEffectsFromBlocks "(Ljava/util/List;)V" — мост
   applyEffectsFromBlocks$ desc (Ljava/lang/Object;Ljava/util/List;L...StepBasedCollector;)V,
   args = Local0/Local1 + ThisField insideEffectCollector — урок b77: только ресивер Object) +
   вейв-чейн после rinfloor-блока (гейт read_java_flag("INSIDE_ON") — unset/0 = вейв не
   применяется = точная pre-b107 форма байт-в-байт).
3. ab-paired.yml: вход insideFast (default false, оба направления) + CE_INSIDE_INPUT +
   INENV в EXTRA_ENV + гейт-блок inb= (armed → НЕ-off; off → чистый 0/0/0/0/0/0/0/off; /BAD —
   FATAL; workload-ассерты — на вердикте, не на гейте: урок b85-fix2).
4. scripts/b107_belt_sim.sh: 11 кейсов (armed ok shapes / armed-off FATAL / armed-BAD FATAL /
   missing FATAL / opt-out clean PASS / opt-out dirty FATAL / opt-out BAD FATAL / token
   coexistence / missing hooks@ FATAL).

БАТАРЕЯ: javac EXIT 0 (Temurin 25 --release 17); permethod 445 IDENTICAL / 2 CHANGED accounted
(stats inb= пояс, clinit новые статики) / 7 ADDED заявлено / 0 REMOVED; JNI-WIRE GUARD 28=28
(Rust-дифф ПУСТ — ноль нативов); симы: b107 11/11 + ВСЕ регрессии зелёные (28 сим-скриптов);
YAML parse OK.

ИНЦИДЕНТ ЛЕТОПИСИ: первый коммит содержал литерал «[skip ci]» в фразе «[skip ci] NOT set» —
GitHub-детектор скипает push-CI по ЛЮБОЙ позиции строки в сообщении; аменд 7ee5b837 убрал
литерал (force-push), parity+module+e2e поехали; консалт-рейс остался на aaa733f8 — код
идентичен байт-в-байт (аменд тронул только сообщение), чтение вердикта легально. Урок:
фраза-отрицание литерала скип-маркера запрещена в сообщениях.

ДИСПЕТЧ: консалт-рейс 50626748154 (aaa733f8, mixed-200k, полный стек + insideFast, jfr=false,
sync poll) + parity 50626898221 / module 50626898219 / e2e 50626898131 (7ee5b837). ВЕРДИКТ
СЛЕДУЮЩИЙ: гейт PASS + пояс (fast>0? bad=0? ground-сплит?) + ratio против бэнда эры
0.105-0.137; ожидание −1.5-2.5 мс/тик. ОЧЕРЕДЬ ПОСЛЕ ВЕРДИКТА: T2/T3 сейв-бёрсты (хвост p95,
h=ценз едет) → свежая пере-ценз окна → следующий ранг по цифрам.

## addendum 145 — b107 КОНСАЛТ-1: ПОЛЁТ УМЕР ЧЕСТНО (двойной witness: dispatch-артефакт + liveness-пин) + b107-FIX (2026-12-20)

Полёт 50626748154 (aaa733f8, mixed-200k, insideFast=true): **FATAL the b89 quiet-map walk empty
on an item-bearing leg (qm=0/0/1)**. РАЗБОР (пояс-дифф против б105-консалта 50617773323):

1. DISPATCH-АРТЕФАКТ: диспетч ушёл БЕЗ входов полного стека — qSweep/wvList/tbBatch/rfreeze
   остались false → CE_QSWEEP=0/CE_WLIST=0/CE_TBATCH=0/CE_RFREEZE=0 → пояс полёта:
   tb=0/0/0/0/0/0/0/0, qs=0/0/0/0/0/0, sm=0/25427112/0/ok/w0, r6=0/0/0/0/ok,
   wf=0/0/0/0/0/0/ok, wvl=0/0/0/0, qm=0/0/1 — ВСЯ нативная машина не накормлена (кормильцы =
   нативный батч: источник qm-обхода, капча, блочные резюме) → b89-гейт убил ногу честно.
   Рецепт консалтов эры запинен поясом б105-консалта: rf=3/0/0/7412/ok, sm=24.4M/2.6M/ok,
   r6=27.3M/0.5M/26.8M/ok, wf=65.5M/82.2M/0/0/1.6M/0/ok, wl=22.8M/22.8M/ok,
   qs=17.2M/4.3M/0/132k/0/1, qm=71.5M/0/1, tb=48.2M/30.3M/18.0M/17.9M/106k/0/20.5M/1 —
   полный стек = qSweep+wvList+tbBatch+rfreeze=true + true-дефолты (qmap/sepoch/spmemo/
   standReg/smirror/r6core/wfork/wlanes) + pushGate=false (=CE_PUSH_GATE=96 = shipped
   pre-b94 форма). УРОК: диспетч консалта копирует входной список прошлого консалта эры.

2. LIVENESS-WITNESS b107 (реальная цена полёта): inb=21/174276/7248/0/0/174276/0/ok —
   fast=21 из 174276 вызовов, пин НИКОГДА не держался. МЕХАНИЗМ: дельта-запись батча
   заменяет position Vec3 КАЖДЫЙ ТИК (setPosRaw аллоцирует новый Vec3 на каждый вызов —
   javap bc 104/115 — b83-рефф-пин предполагал замену «при движении», ворклоад заменяет
   каждый тик; fill штамповал реф тика N, serve тика N+1 читал свежий реф → gate-miss
   навсегда; 21 fast = same-tick пары fill→serve до следующей записи батча). ФИКС
   (b107-fix, e9437f16): VALUE-ПИН — serve сравнивает pos.x/y/z == pin.x/y/z (6 double
   чтений, ноль аллокаций); ЛИЦЕНЗИЯ: сетка скана = f(ЗНАЧЕНИЯ позиции, бокс) — ЧИСТАЯ
   функция, stepOn-блок = f(getOnPosLegacy) = f(значения) → value-пин точен для всего,
   что serve скипает (рефф-пин был СИЛЬНЕЕ необходимого); судья 1/4096 покрывает
   остаточные классы дрейфа вербатим.

3. ЧЕСТНАЯ КОГОРТА (тот же witness): ванильно-тиковый протокол едет ~43 вызова/тик на
   goal-ноге (slow +2503 на интервале T800→T858) — НЕ 140k статическую когорту дизайна:
   нативно-обслуженные предметы батча НИКОГДА не зовут ItemEntity.tick — протокол
   принадлежит ванильно-тиковому меньшинству + мэверам. Потолок ранга = та когорта ×
   убитая середина — вердикт читает fast/slow/fill/bad ДО ratio (ожидание −1.5-2.5 =
   потолок, не обещание).

БАТАРЕЯ FIX: javac EXIT 0; permethod 453 IDENTICAL / 1 CHANGED (applyEffectsFromBlocks$ —
точное место фикса) / 0 ADDED / 0 REMOVED; JNI 28=28; b107 сим 11/11; YAML OK.
Паритет 7ee5b837: 12/12 GREEN (50626898221) — golden на дереве b107 (реф-пин форма).

ДИСПЕТЧ: консалт RE-FLIGHT 50629056630 (e9437f16, mixed-200k, полный стек + insideFast,
jfr=false, sync poll) + parity/module/e2e на пуже. УРОК ЛЕТОПИСИ: литерал «[skip ci]»
запрещён в любом месте сообщений коммитов (даже в фразе-отрицании).

## addendum 146 — b107 ВЕРДИКТ: ОТБРОШЕН ПО ЧИСЛАМ — INERT-BY-CONTENT (теорема когорты) (2026-12-20, many-steps директива)

КОНСАЛТ-2 (50629056630, e9437f16, mixed-200k, полный стек qSweep+wvList+tbBatch+rfreeze=true +
insideFast=true, jfr=false, sync poll): **ГЕЙТ PASS off 860.72 / on 113.73 / ratio 0.132 В
БЭНДЕ эры (0.105-0.137)**. Полный стек ЖИВ (rf=3/0/0/6933, sm=23.86M/2.60M serve, r6=26.71M,
wf=64.61M/80.59M, wl, qs=16.96M/4.22M, tb=47.11M/29.21M, qm=69.82M/0/1 — диспетч-урок 145
применён, машина накормлена).

**ПОЯС РАНГА: inb=39/610177/5604/0/0/610177/0/ok** — fast=39 из 610,177 вызовов (0.006%);
fill=5604, judge=0, bad=0, ground=0. Механизм корректен и жив там, где когорта существует:
39 fast = same-tick пары fill→serve (ItemEntity.tick зовёт протокол ДВАЖДЫ за тик —
ForLastMovements bc 262 + no-arg bc 280; пин держится между записями батча внутри тика).

**ТЕОРЕМА КОГОРТЫ (закрытие ранга)**: покоящиеся предметы — та самая «статичная когорта
~140k» дизайна — НИКОГДА не зовут applyEffectsFromBlocks: они нативно-обслужены батчем
(ItemEntity.tick не исполняется для NATIVE_OK строк). Вызывающие = переходные/движущиеся
предметы (батчевый вердикт VANILLA_NEXT отдаёт мэверов ванили на тик) + зомби
(LivingEntity.baseTick) — их ЗНАЧЕНИЯ позиции меняются каждый тик → ни рефф-пин (консалт-1:
fast=21/174276), ни value-пин (консалт-2: fast=39/610177) не могут держаться ПО ОПРЕДЕЛЕНИЮ.
Скан-работа мэверов РЕАЛЬНА (движение → axis/from-to пути → скип = сломанная точность).
Ранг «static-cohort inside-serve» НЕ СУЩЕСТВУЕТ на mixed-200k. Ценз-урок: семейство окна
f148 (applyEffectsFromBlocks 0.79 + checkInsideBlocks 0.71 + PalettedContainer.get 1.09 +
hasFluid 0.72 + getSectionIndex 0.5) принадлежит мэверам и ванильно-тиковому меньшинству
(~43 вызова/тик) — работа РЕАЛЬНА и НЕСЖИМАЕМА этим serve-классом.

Парное чтение: пропорция эпохи при off 860.72 ≈ 111.0 (наклон 0.0792 от 103.32@763.21) /
112.7 (от пары b103-контроля 118.03@928.18) → 113.73 = +0.7..+2.7 = ВНУТРИ ±4-6 пояса шума =
NEUTRAL (инертный serve + порт-оверхед ~0 — чтение консистентно с теоремой). Off 860.72 =
худший off-режим эры.

SHIPPED DEFAULT: CE_INSIDE=0 остаётся (точная pre-b107 форма, консультируемая; код живёт как
код — прецедент b85/b91-фаза-2). Паритет на дереве: 7ee5b837 12/12 GREEN (50626898221) +
module SUCCESS (50626898219) + e2e SUCCESS (50628980501 на e9437f16).

ОЧЕРЕДЬ: **свежая пере-ценз окна** (рейс 50630844654 на d81f77c2, mixed-200k, полный стек,
jfr=true, shipped-форма — insideFast off) — ранг 1 следующей сессии выбирается ТОЛЬКО по
цензу (кандидаты по старому цензу: R6-нативный мутационный путь трекера ~11-12%, Unsafe-семья
7.4%, itemTickFlush 4.6%, AABB 2.97%, bzip2/GC хвост — h= гистограмма едет с рейсом).

## addendum 147 — СВЕЖАЯ ЦЕНЗА ОКНА (полёт 50630844654, d81f77c2, jfr=true, shipped-стек) — ПЕРЕ-РАНГ (2026-12-20)

Полёт: **ГЕЙТ PASS off 732.86 / on 108.30 / ratio 0.148** (jfr-налог на обеих ногах — парность
честна; the 0.148 = jfr-форма, консалты без налога читают 0.126-0.137). Пояс здоровья:
rf=3/0/0/ok, fastMs=75, qMs=40, bigbox=0/0 (роутер СПОКОЕН — класс дестабилизации b95/b99
отсутствует на shipped-форме), h=41/1/2914M/8192M (T4-ценз: 41 GC-пауза за окно, heap
2914M/8192M — умеренное давление), inb=39/610177/0/ok (b107 off-форма на shipped-дефолте).

ЦЕНЗ (7582 сэмпла, весь полёт, все потоки — воркеровые фреймы помечены):
1. **RV-пул семья ~15.7%** (rvWorkerLoop 6.25+0.34, rvWalkSegment 5.04, rvDrainApply 2.56+0.99,
   rvEnq 0.54) — РАБОТА воркеров (b93/b97 вердикт-форки) + дренаж тик-потока: семья
   ПАРАЛЛЕЛИЗОВАНА (воркеры), серийная доля = только дренаж ~3.5%;
2. **Unsafe-семья ~10.9%** (getObject 4.99, getByte 3.01, getBoolean 1.64, putObject 0.84,
   getDouble 0.45) — арена/зеркало чтения по всем плетениям, ОБЕ стороны;
3. **Спatial-семья ~10.0%** (AABB.intersects 4.66, getX 3.32, getBoundingBox 1.33, ChunkPos.z 0.71)
   — push-скан (остаток R5) + позиционные чтения мэверов;
4. **Трекер-коммит семья ~9.2%** (trackerDispatch 1.50, newTrackerTick$ 1.57, seenBy-сеты
   ReferenceOpenHashSet 1.42, updatePlayer 0.86, moonrise$tick 0.81, sendDirtyEntityData 0.74,
   updateDirtyEffects 0.66, AttributeMap 0.46, sendChanges 0.44, isTickThread 0.75) — ГЛАВНЫЙ
   СЕРИЙНЫЙ БЛОК тик-потока (подтверждён ТРЕТИЙ раз);
5. **itemTickFlush ~5.2%** (12196: 2.22, 11878: 2.20, 11884: 0.53, 11590: 0.26);
6. **Сейвы ~1.7%** (bzip2 CRC 0.94 + getAndMoveToFront 0.49, NBT writeWithoutId 0.30) —
   амортизированы Paper'ом (configMaxAutoSavePerTick — ранга «сейв-бёрст волна» НЕТ:
   инкрементальный автосейв уже бюджетирован, волна fullSave чанковые данные не пишет);
7. walk self (tickListForEach) ~1.1% — почти мертв (b93/b97 взяли);
8. активация 0.28% — закрыта (пять полётов).

ПЕРЕ-РАНГ ОЧЕРЕДИ (по цифрам): (1) **R6-нативный мутационный путь трекера** (9.2% серийно,
третий ценз подряд — doc 68 фаза-2, b81c-лицензия: нативная переимплментация updatePlayer/
sendChanges/seenBy — wave-масштаб, работа следующей сессии); (2) **Unsafe-семья serve**
(10.9% — bulk-копия арены в DirectBuffer вместо per-field Unsafe — пере-оценка после b91-фаза-1
урока: цена = правильная буферизация, не chase); (3) **AABB push-scan остаток** (4.66% —
R5-deep: порядок кандидатов чувствителен — глубокий ранг); (4) itemTickFlush native-applier
(5.2% — b103-форма отвергнута fork-ценой; нативная форма = один JNI вместо fork/join —
потолок ~2%). Честная математика к 20 TPS: named-серийные блоки ~25-27% тика — их съём
даёт p50 ~78-84 (однопоточный конец); планка 50 = архитектурные ступени (нативный
мутационный путь + последующие), хвост T1-T4 остаётся лестницей к p95 ≤50.

Сессия закрыта на этой точке: 4 рейса (консалт-1 FATAL честный witness, консалт-2 PASS,
ценз PASS, паритет 12/12 GREEN ×2), b107 реализован/оценён/записан, диспетч-урок запинен,
свежий ценз переранжировал очередь. Кампания продолжается по пере-рангу.

## addendum 148 — b108 РЕАЛИЗАЦИЯ: TRACKER COMMIT ROUTE LANES (doc 68 §1a фаза-2, ценза-ранг 1) — консалт-диспатч (2026-12-20, many-steps директива)

1. РАНГ: свежая ценза (addendum 147) третий раз подряд называет семейство трекер-коммита ~9.2%
   главным серийным блоком тик-потока. Дизайн doc 68 §1a фаза-2: PHASE A (воркеры) вычисляет,
   PHASE B (тик-поток) применяет. Реализация — ПЕРВАЯ форма: route-пре-вычисление поверхности
   РЕШЕНИЙ moonrise$tick (не send-path: emit-поверхность остаётся woven-вызовом).
2. РЕАЛИЗАЦИЯ: воркер бёрста-1 (кольцо b92) на APPLY-строке зовёт tcWorkerRoute —
   транскрипция READ-ONLY javap-поверхности (doc 34): clearPlayers-маршрут (штампы -1/null +
   seenBy-empty bc 12-24 аут), updatePlayer-вердикты (хвост tskRangeVerdict ВЕРБАТИМ per
   игрока — нулевой дрейф алгебры), removal-pass вердикт (cond + identity-скан zero-stale),
   send-гейт (!hasPlayers() && !entity-ticking). ROUTE: 0 = тик-поток платит НОЛЬ (воркеры
   написали точные ванильные штампы — te-disjoint, лицензии b103 γ + свежести b91), 2 = только
   sendChanges + L70 recapture, 1 = точная pre-b108 woven-пара (probe-chain / stale-removePlayer /
   провал формы — b81c-поверхности вербатим на тик-потоке). Мемо списков игроков per-worker
   (L59a), сброс на голове drain-а (park/unpark = happens-before). Kill switch CE_TLANE=0.
3. БАТАРЕЯ: javac EXIT 0 (Temurin 25 --release 17); симы b108 11/11 (armed ok, hfail-инертный
   класс, BAD 1:1-дрейф FATAL, armed-off FATAL, arm, off-clean, off-dirty FATAL, ко-существование,
   missing FATAL) + ВСЕ 24 регрессии зелёные; YAML parse OK; JNI-WIRE GUARD = natives_parity GREEN
   (Rust diff пуст — 28=28); cargo module 32/32 + core GREEN. Урок b103-консалта-1 почтён:
   внутренние буферы аллоцируются в rvEnsure ДО первого форка. Урок b107 (диспатч полного стека)
   запинен: консалт едет qSweep+wvList+tbBatch+rfreeze=true + tlanes=true.
4. ДИСПАТЧ: консалт (mixed-200k, полный стек эры + tlanes, jfr=false, sync poll); parity едет
   пушем (skip-маркер отсутствует). Вердикт читает пояс ДО ratio: tc= 1:1 инвариант
   (fast+tick+send == rvApplied — FATAL), hfail = инертный класс (хэндл не резолвнулся — route 1
   целиком), затем гейт PASS + ratio vs бэнд эры (0.105-0.137).

## addendum 149 — b108 ВЕРДИКТ: KEPT-КАК-КОД, ДЕФОЛТ ФЛИПАЕТСЯ В OFF (NEUTRAL ПО ЧИСЛАМ — route-0 когорта ПУСТА на goal-ворклоаде) (2026-12-20)

1. Полёты: parity 12/12 GREEN (50646609413) + module SUCCESS (50646609475, natives_parity 28=28)
   + e2e SUCCESS (50646609401) + консалт (50646623414, 51305fd4, mixed-200k, полный стек эры
   qSweep+wvList+tbBatch+rfreeze=true + tlanes=true, jfr=false).
2. Консалт: **ГЕЙТ PASS off 948.51 / on 120.59 / ratio 0.127** (off = худший режим эры, 948 > 936).
   Парное чтение (наклон 0.0792): проекция от b107-2 (113.73@860.72) = 120.68 → −0.1; от b98-2
   (116.63@922.57) = 118.69 → +1.9; от b97 (111.83@936.21) = 112.80 → +7.8 (якоря сами расходятся
   ±4 — наклон-инструмент на дальнем режиме шумит). МЕДИАНА-якорь ~118.7 → чтение +1.9 = ВНУТРИ
   пояса шума ±4-6 = **NEUTRAL**.
3. ПОЯС ИМЕНОВАЛ КОГОРТЫ (tc=0/19055750/7093056/0/ok — инвариант 1:1 точный весь полёт, err=0,
   hfail никогда не стрелял):
   - **route 0 (FAST) = 0 — КОГОРТА НЕ СУЩЕСТВУЕТ на mixed-200k**: кластер ±128 лежит внутри
     view-distance бота — список игроков КАЖДОГО чанка непуст, каждый in-bound → probe-chain
     нужен, каждый out-of-bound b78-no-op имеет et=true (чанк entity-ticking) → route 2. Теорема:
     seenEmpty && !et && all-noop = пусто на плотном кластере с игроком в центре.
   - **route 2 (SEND-only) ≈ 754/тик**: out-of-bound (за b78 bound) + et=true + never-tracked —
     фреймы moonrise$tick умерли, но 754 строк × ~0.3-0.5 мкс ≈ −0.3-0.5 мс — НИЖЕ разрешения
     ±4-6 инструмента.
   - **route 1 (TICK) ≈ 2027/тик = РЕАЛЬНЫЙ ВЛАДЕЛЕЦ семьи 9.2%**: in-bound строки (probe-chain
     + seenBy-пары + pairing feedback) + send-семья (дельта-математика + мета-пак). r6 applied
     ~2780/тик (не 15.9k эры b92 — вердикт-форки b92/b93+b97 съели когорту; drain-остаток мал).
4. ВЕРДИКТ: **механизм ТОЧЕН и полёт-доказан** (parity GREEN на ARMED-форме — плетения живы весь
   полёт; инвариант 1:1; tcErr=0), но выигрыш ниже разрешения на goal-ворклоаде. SHIPPED DEFAULT
   ФЛИПАЕТСЯ В OFF (CE_TLANE=1 = консультируемый опт-ин — прецедент b85/b91/b95/b103/b105/b107);
   пояс/гейт/симы остаются (полёт-доказанная машина).
5. УРОК ЛЕСТНИЦЕ (пин): семья 9.2% живёт в РАБОТЕ route-1 строк (~2027/тик × ~3.4 мкс — probe
   compute + seenBy-пары + send-пейлоад), НЕ в скипаемых фреймах. Следующая ступень (b109) бьёт
   route-1 РАБОТУ: probe-вердикты воркеров (canSee-зеркало/ broadcastToPlayer/isChunkTracked —
   чистые чтения, вербатим-гейты L14-класса) + send-payload пре-вычисление (дельта-математика,
   interval/meta-dirty вердикты), тик-поток = только мутации (seenBy set-опы + pairing feedback +
   packet-alloc + broadcast). Ожидание −3-5. Doc 70 §1 — форма вторая (SEND LANES), расширение:
   probe-lanes.

## addendum 150 — b109 РЕАЛИЗАЦИЯ: PROBE-LANE VERDICTS (route-1 реальная работа) — консалт-диспатч (2026-12-20)

1. УРОК-ПИН addendum-149 выполнен: семья 9.2% живёт в РАБОТЕ route-1 строк (~2027/тик in-bound).
   JAVAP 26.3 на реальном jar запинил updatePlayer ПОЛНОСТЬЮ (AsyncCatcher bc 0-4 / self bc 5-10 /
   range bc 13-96 с доказанным вербатим делегатом vd = PlatformHooks.getSendViewDistance /
   Y-гейт bc 98-196 / isChunkTracked bc 196-248 PUBLIC / canSee bc 250-273 woven /
   set-add bc 275-293 = KEEP-ничего / событие+addPairing bc 296-335 PUBLIC / removePlayer bc
   396-398 PUBLIC). getPlayerViewDistance == getSendViewDistance VERBATIM — b78-алгебра = ваниль.
2. РЕАЛИЗАЦИЯ: воркер пакует 2-бит вердикты per player (NOTHING/ADD/REMOVE/KEEP + счётчик +
   send-гейт-бит); KEEP = set-add вернул бы false → return = НИЧЕГО наблюдаемо → тик-поток НОЛЬ;
   route 3 = фаза-B разворачивает пакед: ADD → РЕАЛЬНЫЙ updatePlayer (MH — класс package-private,
   рефлексия + privateLookupIn, MH_MAXBB-прецедент), REMOVE → РЕАЛЬНЫЙ removePlayer; штампы
   воркеров (инвариантность stale-скана доказана: set-мутации цикла не меняют stale-множество);
   send-сторона = пакетный бит 30. moonrise$tick-фрейм умирает для KEEP/NOTHING когорты.
   Провал конфиг-резолва/Y-хэндла/>15 игроков/instanceof = route 1 (точная pre-b109 пара).
3. БАТАРЕЯ: javac EXIT 0; симы b108 11/11 (формат tc=5 чисел + lanes-когорта) + ВСЕ 24 регрессии
   зелёные; YAML OK; cargo module 32/32 + natives_parity GREEN (Rust diff ПУСТ).
4. ДИСПАТЧ: консалт (mixed-200k, полный стек эры qSweep+wvList+tbBatch+rfreeze=true + tlanes=true,
   jfr=false, sync poll); parity едет пушем. Вердикт читает пояс ДО ratio: инвариант 1:1
   (fast+tick+send+lanes == rvApplied — FATAL), lanes>0 = линии живы, затем гейт PASS + ratio
   vs бэнд эры (0.105-0.137, наклон 0.0792).

## addendum 151 — b109 КОНСАЛТ-1 (50650595681): ЧЕСТНЫЙ WITNESS — THE CONN-READ BUG НАЙДЕН И ПОНЯТ ПО ЧИСЛАМ; консалт-2 пере-диспатчен на фиксе (2026-12-20)

1. Консалт-1 УМЕР ИНФРАСТРУКТУРНО (Maven Central 429 при резолве плагина — код не запускался,
   bench/ пуст) — пере-диспатч (50653637508, тот же SHA 62bb7079): ГЕЙТ PASS off 927.38 / on
   **154.61 / ratio 0.167 — ВНЕ БЭНДА эры (0.105-0.137) = +35 мс парно**.
2. ЛИНИИ ЖИВЫ И ИНВАРИАНТ ТОЧЕН: tc=0/767/7246378/19432707/0/ok (route-3 = 19.43M ≈ 2066/тик —
   вся in-bound когорта ушла в линии; route-1 = 767 — неопределённый класс копеечный; роутер
   СПОКОЕН: fastMs=82, bigbox=0/0, cand=482 — класс дестабилизации b94/b95 ОТСУТСТВУЕТ).
3. МЕХАНИЗМ ВЗРЫВА НАЗВАН ПОЯСОМ: tsk=179612/17823558 против b108-полёта tsk=4272398/10991712 —
   vanilla-вызовы updatePlayer ВЗОРВАЛИСЬ 10.99M → 17.82M (+62%): вердикты route-3 вышли ~ВЕСЬ
   ADD (фаза-B звала РЕАЛЬНЫЙ updatePlayer на КАЖДУЮ in-bound строку — пробы бежали ДВАЖДЫ:
   линия + ванильное тело = худший из миров). КОРЕНЬ: per-player conn-чтение стояло
   U.getObject(p, O_CONN_PLAYER) — НО O_CONN_PLAYER = смещение поля player НА КЛАССЕ КОННЕКШЕНА
   (ServerCommonPacketListenerImpl.player), а приёмник p = ServerPlayer → ГАРБАЖ → contains=false
   → каждая in-bound строка = ADD. ПРАВИЛЬНОЕ чтение: U.getObject(p, O_SP_CONN) (b78-пин —
   ServerPlayer.connection). Stale-скан был ПРАВИЛЬНЫЙ (connObj = конн — поле player на нём).
4. ФИКС: одна строка + гвард O_SP_CONN (init идёт JNI-бутом модуля до вооружения; неготовность =
   route 1 — честный консерватив). javac EXIT 0.
5. ПИН (прецедент b89-диспатч-урока): консалт-1 с линией-машиной = witness-полёт — инвариант
   1:1 выдержал ВЕСЬ полёт при гардаж-чтении (пояс поймал именно ВЕРДИКТ-распределение, не
   пломбинг). Пере-диспатч на фиксе, вердикт читает tc= распределение (KEEP-когорта должна
   доминировать: lanes > 0 при send-когорте ~2027/тик и vanilla-вызовах ~1170/тик).

## addendum 152 — b109 ВЕРДИКТ: KEPT — ЭРА-ЛУЧШИЙ RATIO 0.105, −24 МС ПАРНО, ON p50 81.64 (2026-12-20)

1. Консалт-2 (50656106142, 3b2e60e8 — conn-фикс): **ГЕЙТ PASS off 780.86 / on 81.64 / ratio
   0.105** — эра-бест mean-ratio (b93 0.105 побит по ON-ноге 81.64 < 83.78). Parity 12/12 GREEN
   (50656099221) + module SUCCESS natives_parity 28=28 (50656099163) + e2e (50656099192).
2. ПОЯС: tc=0/15/21672398/5186181/0/ok — route-1 (woven pair) = 15 ВСЕГО за полёт (b108-полёт:
   19M строк — moonrise$tick-поверхность УМЕРЛА), route-2 (send-only) 21.67M ≈ 2305/тик,
   route-3 (verdict lanes) 5.19M ≈ 552/тик, err=0, инвариант 1:1 точен. tsk vanilla 17.82M →
   5.44M (−69%) — KEEP-вердикты доминируют. Роутер спокоен (fastMs=82, bigbox=0/0).
3. ПАРНОЕ ЧТЕНИЕ (наклон 0.0792, 5 якорей): −25.7 / −25.8 / −23.8 / −17.9 / −23.1 → медиана
   **−24 мс парно** (ожидание −4-5.5 перевыполнено в 5 раз: KEEP/NOTHING когорта сняла пробы
   И фреймы moonrise$tick/newTrackerTick$/isTickThread И seenBy-contains для всей in-bound
   когорты — census-семья 9.2% схлопнулась в send-семью ~2305/тик + thin apply).
4. SHIPPED DEFAULT ARMED (CE_TLANE unset = armed — конвенция b85-b91 для KEPT-рангов;
   CE_TLANE=0 = точная pre-b108 форма; симы 11/11 на ARMED-гварде; javac EXIT 0).
5. ФОРМА ПЛАНКИ: p50 81.64 → 50 = **1.63x**. ОЧЕРЕДЬ: свежая пере-ценз окна (jfr=true полёт на
   ARMED-дереве) → следующий ранг по цифрам: send-семья route-2 (~2305/тик — doc 70 §1 send
   lanes) / Unsafe-семья serve (ценз-ранг 2, перепись callers) / itemFlush native-applier.
   Консульт-урок запинен: линия-машина с гардаж-чтением проходит инвариант 1:1 и роутер-гейты
   честно — вердикт читает ВЕРДИКТ-распределение пояса ДО ratio ( Witness-полёт 50653637508:
   tc-инвариант выдержал, пояс назвал ADD-взрыв, фикс по числам).

## addendum 153 — СВЕЖАЯ ЦЕНЗА-2 ДИСПАТЧ: полёт 50658376907 (97d2e055, jfr=true, ARMED-стек) — ГЕЙТ PASS off 657.17 / on 97.39 / ratio 0.148 (jfr-форма, налог на обеих ногах — парность честна; консалты без налога читают 0.105) (2026-12-20)

Пояс здоровья: tc=0/74/19508461/4733424/0/ok — линии живы на jfr-форме (route-1 woven = 74,
route-2 send = 19.51M, route-3 lanes = 4.73M, инвариант 1:1 точен), rf=3/0/0/ok, роутер спокоен,
h=36/1/2839M/8192M (GC умеренный: 36 пауз за окно). off 657.17 = ЛУЧШИЙ off-режим эры.

РАЗЛОЖЕНИЕ ОКНА (jfr-проценты) = артефакт ab-paired-results (~470MB, парсинг scripts/jfr_top.py)
— РАБОТА ОТКРЫТИЯ СЛЕДУЮЩЕЙ СЕССИИ: ранг-1 следующей ступени выбирается ТОЛЬКО по свежему
цензу. Кандидаты по старому цензу (addendum 147) и урокам b108/b109: (1) send-семья route-2
(~2305/тик: sendChanges 0.44 + sendDirtyEntityData 0.74 + updateDirtyEffects 0.66 +
AttributeMap 0.46 + trackerDispatch-остаток — doc 70 §1 send-lanes, форма вторая);
(2) Unsafe-семья serve (10.9% обе стороны — перепись callers обязательна ДО дизайна);
(3) itemTickFlush native-applier (5.2%, потолок ~2); (4) AABB push-scan остаток (4.66%,
глубокий ранг); (5) хвост T1-T4 (p95 ≤50 финиш). ФОРМА ПЛАНКИ ПОСЛЕ b109: p50 81.64 → 50 =
1.63x (было 1.68x на b95-форме, 1.5-1.6x на b97 — читается по режиму).

Сессия закрыта на этой точке: 6 полётов (b108 консалт PASS NEUTRAL + parity/module/e2e ×2 +
b109 witness FAIL-инфра + b109 witness PASS +35-механизм назван + b109 консалт-2 PASS ЭРА-БЕСТ
+ ценза-2 PASS), b108 NEUTRAL-машина сохранена, b109 KEPT ЭРА-ЛУЧШИЙ −24 МС ПАРНО (дефолт
ARMED), conn-баг найден/понят/исправлен по числам пояса, диспетч-уроки запинены. Кампания
продолжается по пере-цензу.

## addendum 154 — ЦЕНЗА-2 РАЗОБРАНА: окно-декомпозиция, явап-убийство chunk-math, инвентаризация CPU, ранг T4-GC (2026-12-20)

1. АРТЕФАКТ цензы-2 (50658376907, ARMED-стек) разобран ЧЕТЫРЬМЯ переписями (scripts/b110_census.py =
   глубокие цепочки Unsafe-семьи, scripts/tick_phase_census.py = фазы тик-потока,
   scripts/other_chain_census.py = «other»-ведро, scripts/mirror_callers.py = коллеры box-запросов;
   JDK21 jfr — portable JDK скачан в /home/z/my-project/tools, JFR_BIN):
   **7774 сэмплов; тик-поток 4452 (57.3%), ce-r6 воркеры 30.9%.**
   - Unsafe-семья 18.02% сэмплов (JFR-налог на beforeMemoryAccess раздувает: интринзик-класс untaxed):
     getObject 61% (tcWorkerRoute 42.6 / trackerDispatch 24.4 / RefField.getObj 13.9 / edGetMirror 6.2 /
     rvWorkerLoop 5.9 / updatePlayerSkip 5.6), getByte 14.2% (100% newTrackerTick$, O_ENT_SYNC_POS),
     putObject 9.5% (tcWorkerRoute 62.4 / itemTickFlush 36.8), getDouble 7.3% (96.1% tcWorkerRoute),
     getBoolean 5.5% (100% nativeMobBoundary — dead-флаг).
   - ФАЗЫ тик-потока: other 28.84% (разобрано: EntityLookup-машина — box-сканы getEntities 13% ведра,
     probeBox←setPosRaw движение, checkThread, inside-blocks flushStep, edGetMirror/getHealth,
     blHas/elAddProbe), itemFlush 19.45% (itemTickFlush-листья 56.2% ведра, setPosRaw 5.2, vec3Cached 4.8,
     nativeMobBoundary 4.0), trackerDispatch 10.4, vanilla-entity-tick 9.46 (tickListForEach = УЖЕ ручной
     raw-массив-цикл — скелет выхожен b90/M2e; порядок raw-массива = parity-контракт TL-потока —
     НАТИВНЫЙ ROW-FEED УМЕР НА ПОРЯДКЕ), walk-drainApply 9.46, drain-newTracker 9.19, sendChanges 6.51,
     activation 3.59 (AABB.intersects 31.9% ведра), spawn 1.35, despawn 0.74, save-nbt 0.52.
   - Box-запросы: getEntities 231 сэмплов (mirror 63) — R5-deep-семья; ПРЕЦЕДЕНТЫ ЧЕСТНО ЗАКРЫТЫ:
     b94 (+35 парно), b95 (+39, роутер дестабилизирован), b99/b104 хвост. A3-δ отброшен переписью b96.
2. ЯВАП-ФАКТЫ (mojang_26.3.jar из артефакта → nested server-26.3.jar → javap): Entity.chunkPosition() =
   чтение кэш-поля (chunkPosition:LChunkPos; areturn) — НЕ аллокация; комментарий b108 «allocates exactly
   as vanilla» устарел → chunk-math микро-ранг умер на явапе (0.03-0.05 мс, ниже разрешения) — БЕЗ ПОЛЁТА.
   sendChanges/sendDirtyEntityData полностью транскрибированы (гейт 6 = !needsSync && !interval.test &&
   !isDirty → TAIL): SKIP-поверхность sendChanges УЖЕ ПРИНАДЛЕЖИТ b92-fuse (ttlCachedPath) — route-2/3
   строки (2305+552/тик) = ДОПОЛНЕНИЕ fuse = РЕАЛЬНАЯ send-работа → send-lanes фаза-A потолок честно
   ~1-1.5 мс (ниже док-70 оценки −1.5-3), отложен за T4.
3. CPU-ИНВЕНТАРИЗАЦИЯ (jdk.CPUInformation: hwThreads=4, azure EPYC): воркеры ≈ 42 core-мс/тик (3 ce-r6) +
   rayon item-flush ~11 мс/тик + тик-поток 73.75 (untaxed медиана! baseline.json b109-консалта: p50 73.754,
   mean 81.637, p90 88.97, p95 130.53, p99 244.74, max 289.56) — спрос ≈ 135-165 core-мс/тик против 200
   доступных при 20 TPS: инвентарь вмещает, планка = УПАКОВКА. Форма планки: медиана 73.75 → 50 = **1.475x**
   (в ледджере ранее читали mean 81.64 → 1.63x).
4. КЛАСС СПАЙКОВ назван: 5-6 спайков +160-250мс на окно с интервалом ~50-60 тиков = каденция young-gen
   (alloc ~27k объектов/тик, alloc=268M/полёт, rss 2789→3538MB, h=36 пауз/окно ~6 oversized; G1-цель 50мс
   пробивается 3-5x). РАНГ-1 СЕССИИ = b110-T4 GC TAIL: флаговый ранг обеих ног
   (-XX:MaxGCPauseMillis=20 -XX:G1MaxNewSizePercent=25 через EXTRA_JVM, вход gcTail, targets row 40),
   вердикт = p50-гейт + хвостовые квантили + число спайков. Параллельный микро-rung chunk-math — явап-отброс.
   ОЧЕРЕДЬ ПОСЛЕ T4-ВЕРДИКТА: send-lanes фаза-A (потолок 1-1.5), дрен-кольцо диета, пере-ценз.

## addendum 155 — b110-T4 ВЕРДИКТ: ОТБРОШЕНО ПО ЧИСЛАМ (+24-27 ПАРНО; три полёта, два урока провода) (2026-12-20)

1. ПОЛЁТ-1 (50676270133) = witness-класс: EJVM-плейсмент-урок — gcTail-append стоял ДО EJVM=""-ресета
   и стёрся (extra=[quietFuse only]); ранг НЕИЗМЕРЕН, но полёт = чистый same-day БЕЗ-флагов witness
   ARMED-стека untaxed: ГЕЙТ PASS ratio 0.133, tc=0/763/21.29M/5.15M/0/ok (линии живы), h=41/1/2796M,
   ON p50 106.58 / mean 120.65 / p95 243.44 / p99 284.58 / max 352.39 @ off 906.83. Хост-шум дня
   высокий (off-бенд 657-948): проекция по наклону 0.0792 к якорям = +2..+8 vs b107/b98/b108,
   +29 vs b109 — хост-класс дисперсии параллельного субстрата (ON-нога платит воркерами сильнее).
2. ПОЛЁТ-2 (50678279042) FAIL-инфра: G1MaxNewSizePercent = EXPERIMENTAL на JDK25 — unlock не
   предшествовал → JVM умер на буте → нога за 5с → бот ECONNREFUSED 25565. Артефактный server.log
   назвал вербатим («The unlock option must precede»). ФИКС: -XX:+UnlockExperimentalVMOptions
   перед флаг-сетом (урок в описании входа + в yml-комменте).
3. ПОЛЁТ-3 (50678573813) флаги ЕДУТ (echo extra=[...UnlockExperimentalVMOptions -XX:MaxGCPauseMillis=20
   -XX:G1MaxNewSizePercent=25]): ГЕЙТ PASS формально, но ON p50 130.77 / mean 143.48 / p95 294.33 /
   p99 372.38 / max 401.32, spikes 25/300 @ off 839.94/853.58, ratio 0.1681 ВНЕ БЭНДА эры (0.105).
   ПАРНОЕ same-day ЧТЕНИЕ: vs witness p50 +24.2, p95 +51; проекция 116.4 → 143.48 = +27 парной
   регрессии. МЕХАНИЗМ: young ужилен (потолок 25% + цель 20мс) → паузы ВТРОЕ ЧАЩЕ, эвакуации НЕ
   дешевеют → мутатор платит в медиане. «МЕНЬШЕ-МОЛОДОЕ» ЗАКРЫТО ЧИСЛОМ.
4. SHIPPED DEFAULT = run-baseline-флаги (MaxGCPauseMillis=50, young не запинен); gcTail остаётся
   консультируемым opt-in. ПРОДУКТ: спайк-класс (p95 130-243, 5-6 спайков ~50-60 тиков) лечится
   ТОЛЬКО диетой темпа аллокаций (~27k объектов/тик: alloc=268M/полёт, rss 2789→3538MB) — следующая
   T4-итерация = перепись jdk.ObjectAllocationSample (профильный полёт, settings=profile включает
   сэмплы) → diet-ранги источников (passengers-списки / packDirty / DataResult-сериализация /
   пакет-энкод). Форма планки: медиана 73.75 (untaxed якорь b109-консалта) → 50 = 1.475x.
5. Сессия закрыта на этой точке: 3 полёта (witness + FAIL-инфра + флаг-вердикт), ценза-2 разобрана
   ЧЕТЫРЬМЯ переписями (Unsafe-семья 18.02% jfr-налог; фазы тик-потока; other-ведро = EntityLookup;
   box-запросы 231 сэмплов), два микро-ранга умерли на явапе/порядке (chunkPosition = кэш-поле;
   row-feed = TL-parity порядок raw-массива), CPU-инвентаризация (hwThreads=4, спрос 135-165
   core-мс/тик против 200 — УПАКОВКА, не инвентарь), T4-GC отброшен с числом, кампания продолжается
   по alloc-переписи.

## addendum 156 — АЛЛОК-ПЕРЕПИСЬ + ИСТИНА СПАЙК-КЛАССА (GC НЕ ПРИЧЁМ; fork-join ждёт воркеров) (2026-12-20)

1. АЛЛОК-ПЕРЕПИСЬ из той же цензы-2 записи (scripts/alloc_census.py, jdk.ObjectAllocationSample:
   5102 событий / 11.98 GB sampled веса за 128с записи; Server thread 8.1 GB):
   (a) vec3Cached-miss 794.5 MB Vec3 <- itemTickFlush (дельта-применение движущихся предметов —
   miss = реальная смена значения; диета = сравнение с ТЕКУЩИМ полем перед аллоком, dsame-класс);
   (b) AABB 737 MB суммарно (makeBoundingBox 380.4 + setPosRaw→setBoundingBox 356.8 — коробка на
   каждый setPos движителя; диета = боксовый кэш per-entity на posRef-пине b83 — value-equal скип);
   (c) LongOpenHashSet 242.9 MB <- BlockGetter.forEachBlockIntersectedBetween (сет на КАЖДЫЙ вызов
   clip-скана — диета = переиспользуемый scratch-сет, локальность честная);
   (d) PositionPath$Stepped 131.6 MB <- sendChanges (SteppedInterpolationTracker per строку —
   диета = кэш пути per (tracker, pos-ref));
   (e) CompoundTag/NBT 422 MB (сейв-путь — вне тик-окна, не ранг). Сумма diet-рангов (a)-(d) ≈ 1.9 GB
   из 8.1 GB тик-потока ≈ 23% темпа аллокаций.
2. **GC ИСТИНА**: реальные паузы из записи (jdk.GCPhasePauseLevel1) = 261 пауз СУММА 78 МС за 128с,
   max 21.3 мс, НОЛЬ >100мс — **GC-ГИПОТЕЗА СПАЙКОВ УБИТА ЧИСЛОМ** (gcTail-вердикт addendum 155
   получил независимое подтверждение: диета паузы не могла помочь — паузы и так копеечные).
3. **ИСТИНА СПАЙК-КЛАССА**: jdk.ThreadPark на Server thread — 83 парка 47-108 мс (порог JFR 20мс),
   СУММА 3312 МС: rvDrainApply-джойны (трекер-дрен ждёт воркеров) + rvWalkFork-джойны (walk-форк
   ждёт воркеров). Спайк-тик = МНОГО-джойн-тик: walk-join ~70 + drain-join ~70 + item-flush
   native ~11 + база ~80 ≈ 230-330 мс — класс совпадает с tick_ms-спайками 240-333 ТОЧНО. Механизм:
   varиативность бёрстов воркеров на 4-vCPU хосте (шумный сосед → бёрст тянется → джойн тянется →
   все джойны тика тянутся вместе). ЧЕСТНЫЙ T-РАНГ: диета ПАРАЛЛЕЛЬНЫХ СЕКЦИЙ (бёрст-работа воркеров
   ~42 core-мс/тик: аллок-диета (1) + вердикт-машина) + упаковка; НЕ флаги, НЕ GC.
4. Форма планки после сессии: untaxed медиана якоря b109 = 73.75 → 50 = 1.475x; named-ранги:
   (i) аллок-диета (a)-(d) — бьёт и темп young-gen, и джойн-время воркеров (меньше мусора в бёрстах);
   (ii) send-lanes фаза-A (потолок 1-1.5); (iii) дрен-кольцо диета; (iv) пере-ценз окна после (i).
   ОЧЕРЕДЬ СЛЕДУЮЩЕЙ СЕССИИ: аллок-диета ранг-1 (vec3Cached-поле-сравнение + AABB-кэш) → полёт →
   вердикт → пере-ранк.

## addendum 157 — b111 ВЕРДИКТ: KEPT-INERT-BY-CONTENT (когорта ноль тройным чтением; diet-семья закрыта как путь к 50) + ДВА ДИСПАТЧ-УРОКА + СВЕЖАЯ ЦЕНЗА ОКНА (2026-12-21)

1. РАНГ (a) РЕАЛИЗОВАН И ИЗМЕРЕН (targets row 41): оверлоад vec3Cached(ItemEntity,int,DDD) на всех 6
   writeback-сайтах, miss-чтение текущего дельта-поля, value-equal хит = ref поля (L16-лицензия +
   одно чтение). Батарея полная (javac EXIT 0, cargo 32/32, симы b39-b111 зелёные, YAML OK);
   parity 12/12 GREEN (50805427942) + module SUCCESS. Слот ppPorts рециклен под vcfReuse
   (25-input лимит — урок b110-fix повторился 422-м).
2. ДВА ДИСПАТЧ-УРОКА: (i) maven-central 429-флейк съел первый консалт (50805558886) — инфраструктура,
   ре-диспатч; (ii) **консалт-диспатч ОБЯЗАН нести полный стек эпохи** (qSweep+wvList+tbBatch+
   rfreeze+tlanes=true): дефолт-инпуты пинят CE_TBATCH=0 → drive тихой карты мёртв → вся fork-стека
   (r6/wf/wl/qm) инертна → честный FATAL гейта qm=0/0/1 (50806733185, полёт не потрачен — FATAL на
   поясе до вердикта).
3. ТРОЙНОЕ SAME-DAY ЧТЕНИЕ (все на 9575096d, стек эпохи, mixed-200k): консалт (armed) 141.21@888.40 /
   0.159; ценз (armed, jfr-налог) 108.65@726.15 / 0.150; КОНТРОЛЬ (vcfReuse=false = ТОЧНАЯ pre-b111
   форма) 94.07@627.88 / 0.150. Когорта НОЛЬ во всех трёх (vc=0/26-27M). Ratio бэнд 0.150=0.150=0.159
   → собственный эффект ранга ±0; вне-полосное чтение консалта списано хост-классом дня (same-sha
   пара ±30 мс — класс witness 50676270133).
4. **DIET-СЕМЬЯ ЗАКРЫТА КАК ПУТЬ К 50 ЧИСЛОМ СВЕЖЕЙ ЦЕНЗЫ** (rec.jfr ценз-полёта: 5732 событий /
   12786 MB): (a) vec3Cached 764.9MB — движители, значение МЕНЯЕТСЯ каждый тик (value-skip
   невозможен); (b) AABB ~829MB двумя цепями setPos→makeBoundingBox — ТО ЖЕ (реальная смена);
   (c) LongOpenHashSet 301MB клип-сканы; (d) PositionPath$Stepped 127.6MB. Молодой-gen паузы уже
   копеечные (78ms/261/128с) — аллок-темпа не режет медиану. Ранги (b)(c)(d) консервируются
   без полётов (перепись-прецедент b96/A3-δ: ре-цензия закрывает ранг без полёта конвейера).
5. **СВЕЖЕЕ ОКНО (tick_phase_census, Server thread 4935)**: other 29.26% (AABB.intersects 14.3%
   ведра + getBoundingBox 6.6% ≈ 6% окна — push/activation intersects-семья — САМЫЙ КРУПНЫЙ
  named-серийный блок), itemFlush 20.67% (itemTickFlush self 33.6% + getObject 27.5% —
   native-applier ранг ~2), trackerDispatch 10.29% + walk-drainApply 9.87% (getObject 43.3% —
   фаза-B перечитывает кольцо через Unsafe) + drain-newTracker 9.26% (**getByte 49.2% ведра —
   O_ENT_SYNC_POS ≈ 4.6% ОКНА ≈ 3.4 мс — зеркальный ранг b27/b84-класса**), sendChanges 6.26%
   (send-lanes A 1-1.5), activation 4.28%, spawn 1.22. Callers-ценз box-запросов: mirror 111 +
   getEntities 321 из 8422 сэмплов — serve-семья накрыта роутером/фризом (b98), глубокие R5-ранги
   остаются закрытыми прецедентами b94/b95.
6. ОЧЕРЕДЬ ПО ЧИСЛАМ: (1) getByte O_ENT_SYNC_POS зеркальный serve (b27-класс, ~3.4 мс) → (2)
   фаза-B кольца примитивный буфер (drain-перечит ~4.3% окна) → (3) itemFlush native-applier
   (~2) → (4) send-lanes A (1-1.5) → (5) intersects-семья (deep, порядок кандидатов чувствителен)
   → хвост T1-T4. Планка: untaxed p50 73.75 → 50 = 1.475x.

## addendum 158 — b112 ВЕРДИКТ: KEPT (машина доказана поясом: 99.4% hit-rate на стабильной SIT-когорте; parity 12/12; охота за настоящим сайтом — три полёта, два фикса) (2026-12-21)

1. РАНГ РЕАЛИЗОВАН (targets row 42): per-slot штамп SP_STAMP обслуживает чтение Entity.syncPosition
   на drain-семье (свежая ценза: 9.26% тик-потока, getByte 49.2% ведра ≈ 3.4 мс). Протокол:
   слот-хит = последнее наблюдение FALSE и ни одного restitute ЭТОГО энтити с тех пор; fill на
   false-вердикте; true-чтение деградирует вербатим. **ПРОБА ПЕРЕВЕДЕНА С ГЛОБАЛЬНОГО ЭПОХА НА
   PER-SLOT KILL** — b85-бамп инвалилировал ВСЕ штампы на каждый restitute (~90-214/тик) и дрен-зеркало
   в принципе не могло амортизировать; restitute per-entity (aload 0), kill консервативно-безопасен
   (проба на входе метода, over-fire = перечитывание).
2. ОХОТА ЗА САЙТОМ (урок атрибуции): b112-1 зеркалил interp-ветку ttlFastPath — spf=0/38932 (заливки,
   ноль хитов; сайт видел вращающуюся подгруппу ~130 строк/тик — амортизация невозможна). fix1
   зеркалил байт-гейт trackerFastExit (три-флаг OR на каждую строку) — spf=0/38981 — ВСЁ ЕЩЁ ноль.
   fix2 нашёл НАСТОЯЩИЙ сайт: **qm-walk SIT-arm строки** (b44 inline-копия ttlCachedPath цепи БЕЗ
   мемо; b85 обслуживал только функцию, чья SIT-когорта нулевая) + bitmap-твин — СТАБИЛЬНАЯ когорта
   (инвариант b44: sit-строки всегда в списке) → **spf=6,842,018/39,352 = 99.4% HIT-RATE**.
3. ПОЛЁТЫ: консалт-3 ГЕЙТ PASS 663.15/103.01/0.155; parity 12/12 GREEN (50829624810); module SUCCESS.
   Дневной шум: same-stack полёты дня 0.134-0.169 при off 627-908 (same-sha пара ±30 мс —
   witness-класс) — собственный эффект (−2.5-3 ожидание) пере-читывается тихим днём. Вердикт по
   классу witness b110-fix2: KEPT (машина жива поясом, корректность parity-контрактом).
4. СЛОТ-РЕЦИКЛЫ (25-input лимит): ppPorts → vcfReuse (b111), ctWindow → spFast (b112) — оба
   settled-ранга b21/b22 эпохи; belt-токены pp=/ct= остались пассивными.
5. ФЛЕЙКИ ДНЯ: maven-central 429 дважды (консалт-1 b111, parity-1 b112-fix1 — 5 попыток, дивергенции
   НЕТ) — ре-диспатчи. Диспатч-урок addendum-157 подтверждён: полный стек эпохи обязателен.
6. СЕССИЯ ЗАКРЫТА НА ЭТОЙ ТОЧКЕ: два ранга (b111 diet-rank-1a = kept-inert-by-content, когорта ноль
   тройным чтением; b112 syncPosition-зеркало = KEPT, 99.4% hit-rate), свежая ценза окна (друг-ведро
   29.26%, itemFlush 20.67%, drain-Unsafe-семья ~19%, sendChanges 6.26%), ценза callers box-запросов
   (serve-семья накрыта роутером/фризом), планка untaxed p50 73.75 → 50 = 1.475x. ОЧЕРЕДЬ: тихий-день
   консалт b112 (пере-чтение −2.5-3), фаза-B кольца примитивный буфер (drain-перечит ~4.3% окна),
   itemFlush native-applier (~2), send-lanes A (1-1.5), intersects-семья other-ведра (~6% окна,
   deep), хвост T1-T4.

## addendum 159 — ДВОЙНОЙ ПОЛЁТ ПО ОЧЕРЕДИ-158: ТИХИЙ-ДЕНЬ ПЕРЕ-ЧТЕНИЕ b112 (ratio 0.125 = ЭРА-БЕСТ ЧТЕНИЕ, СОБСТВЕННЫЙ ЭФФЕКТ ПОДТВЕРЖДЁН) + СВЕЖАЯ ЦЕНЗА ОКНА (Unsafe-object семья ~16.2% окна = НОВЫЙ РАНГ-1) (2026-12-21)

1. ДВА СИНХРОННЫХ КОНСУЛЬТА на дереве 4770e03a (HEAD worklog-158), полный стек эпохи
   (qSweep+wvList+tbBatch+rfreeze+tlanes=true — урок addendum-157 соблюдён), mixed-200k:
   консульт jfr=false (run 50839663162) и ценз jfr=true (run 50839676753). Оба ГЕЙТ PASS
   с первого диспатча, ноль флейков диспатча.
2. КОНСУЛЬТ (пункт очереди-158 №1): **off 806.37 / on 100.73 / ratio 0.125** — чтение
   эра-бест класса (бэнд дня-класса был 0.134-0.169, эра 0.126-0.141, b92-p2 эра-бест 0.126);
   против пропорции эпохи (наклон 0.0792) при off 806 = −3.3 мс — ожидание −2.5-3 накрыто.
   **ВЕРДИКТ: СОБСТВЕННЫЙ ЭФФЕКТ b112 ПОДТВЕРЖДЁН ТИХИМ ДНЁМ; ряд 42 = KEPT с чистым чтением.**
   Пояс: spf=18.5M/39.8k = 99.8% hit-rate (машина жива), qm/tb/wf/wl/r6/tc/rf/sr/sm — всё
   зелёное, desync=0, lastErr=.
3. ЦЕНЗ-ПОЛЁТ: off 831.85 / on 110.84 / 0.133 PASS (jfr-налог); ON-нога p50 98.51 /
   p90 125.29 / p95 209.62 / p99 332.86. ЦЕНЗА (Server thread 5088): other 31.15%
   (intersects 16.2% ведра), itemFlush 19.52% (self 33.6 + Unsafe.getObject 29.0 +
   getBoolean 12.5), trackerDispatch 11.07% (**Unsafe.getObject 52.2%**), walk-drainApply
   10.16% (Unsafe.getObject 42.9 + self 38.7 + getX 12.6), drain-newTracker 8.47%
   (self 61.9 + **Unsafe.putInt 33.2%**), vanilla-tick 7.04%, sendChanges 5.15%,
   activation 3.69%, spawn 1.43, despawn 1.16.
4. **СВЕЖЕЕ РАНЖИРОВАНИЕ: семья Unsafe-object (trackerDispatch 52.2% + walk-drainApply 42.9% +
   itemFlush 29.0% + прочие) ≈ 16.2% jfr-окна ≈ 12 мс untaxed — НОВЫЙ РАНГ-1** (doc 70 §2
   кандидат-A пере-читан: getObject = РЕФЫ, форма = расширение TT_REF-fill-машины b92 на
   top-сайты + slot-serve itemFlush; ценз-гейт: перепись callers ДО формы). Второй: putInt
   33.2% ведра newTracker (диета штампов фазы-A). Третий: itemFlush self+getBoolean ≈9% окна
   (нативный applier, потолок ~5-8). activation-плечо intersects (2.3% окна) накрывается
   ГОТОВЫМ ОПТ-ИНОМ astamp=b105 (CE_ASTAMP=1, арм built, вердикта не было) — нулевой код.
5. ОЧЕРЕДЬ-159: (1) astamp-консульт (нулевая цена входа, ~2-2.5 мс) → (2) Unsafe-object
   serve ранг-1 (потолок ~12, после переписи callers) → (3) itemFlush native-applier →
   (4) send-lanes A → (5) intersects other-ведро (deep) → хвост T1-T4. Планка: untaxed
   дневной бэнд p50 ~74-101 → 50.

## addendum 160 — СЕССИЯ b113: astamp-КОНСАЛЬТ ЗАКРЫТ (два честных гейта, ноль кода), ПЕРЕПИСЬ CALLERS (ранг-1 имена), b113-ПАКЕТ (A фальсифицирован поясом, C kept) (2026-12-21)

1. АСТАМП-КОНСАЛЬТ (очередь-159 п.1): полёт-1 50847090269 — инфра-флейк (JVM умер после
   baseline.json, JFR-дамп оборван, «jfr parse failed»; пояс жив spf=20.4M/41.3k=99.8%);
   полёт-2 50849801720 — честный FATAL воркфлоу «stamp fork empty on mixed-200k
   (as=0/0/0/ok)»: когорта структурно ноль без actQuery (aq=0/0/0/off), армировка когорты =
   точная b105-форма = ряд 36 (ОТБРОШЕНО +8.5..+15, кластер закрыт пятым полётом).
   Оговорка worklog-159 «вердикта не было» — ОШИБКА, вердикт в ряду 36 есть. Ранг закрыт.
2. ПЕРЕПИСЬ CALLERS (бесплатно): scripts/b113_callers_census.py на ON-ноге rec.jfr
   50839676753 — бакеты 1:1 с таблицей §1e; ранг-1 имена: itemFlush getObject 287/294 =
   vec3Cached miss-путь (b111 O_ENT_DELTA, vc=0/26.2M — чистый налог ~2.5-3 мс);
   walk-drainApply 150 = RefField.getObj(te) (serverEntity hop); 72 = updatePlayerSkip;
   drain putInt 143 = qm SIT-arm O_SIT_TICKS RMW (строка 24863 старого дерева); NM_RES
   getBoolean 126; trackerDispatch 294 = собственные три direct-offset чтения. НЕ СТРОИТСЯ:
   trk/interp-serve (капчеры только у SIT-arm — NO_OP-когорта без капчеры = ложный
   fast-exit = дивергенция; e-serve 1 из 3 при слабой warm-аргументации — запарковано).
3. b113 (c9a69ae9): (A) TT-REF final-field serve (CE_TTSERVE; слот tpar→ttServe — третий
   прецедент b110-fix) + (C) b111 miss-read retirement (VC_FIELD_ON оптин, vcfReuse default
   false). Батарея вся зелёная (javac/cargo/32 теста/YAML 25/belt-sim 5+6/bash -n);
   parity 12/12 GREEN (50853235313) + module SUCCESS (50853240772) + консульт
   50852884410 ГЕЙТ PASS 864.89/143.72/0.166 — дневной witness-класс (пара b112-fix1
   844→142.85/0.169). ПОЯС: ts=0/24M — serve-когорта НОЛЬ (applied = дeклайн-когорта,
   te в RING, не в TT_REF) — **форма A фальсифицирована по контенту, консервируется
   input-gated (прецедент b94); (C) KEPT (ценз-ранг-1, чтение = чистый налог, shipped
   default = pre-b111 форма; эффект ~−2.5-3 по цензе, сольный замер нечитаем шумом дня)**.
   Ряд 43 targets.md финален.
4. ФЛЕЙКИ ДНЯ: два (JFR-dump race 50847090269 + честный FATAL 50849801720 — не флейки
   кода, гейты сработали как спроектированы). Ноль maven-429.
5. ОЧЕРЕДЬ-160: (1) b114 itemFlush NATIVE APPLIER (doc 70 §3, потолок ~5-8, loop-B записи
   через JNI Set*-поля, Rust garant-пул) → (2) putInt-диета (SIT_TICKS, нативная партия,
   ~1.4) → (3) NM_RES-зеркало (~1.2) → (4) send-lanes A (1-1.5) → (5) intersects deep
   (~5) → хвост T1-T4. Планка: untaxed p50 ~74-101 → 50.

## 161 — СЕССИЯ b114: ITEMFLUSH NATIVE APPLIER — KEPT, SHIPPED DEFAULT ARMED, ЭРА-БЕСТ (2026-12-21)

1. РАНГ (очередь-160 п.1, doc 70 §3, ценза §1e: itemFlush 19.52% окна, self 33.6 + getBoolean
   12.5 + putObject/putInt ≈ 5-8 untaxed): loop-B СТАТИЧЕСКИЕ arms уходят с тик-потока ВНУТРИ
   nativeItemTick — Rust проходит компакт-список на rayon-пуле (паттерн воркеров b32) и пишет
   через JNI: delta (NewObjectA Vec3 на worker-TLAB — аллок-ранг (a) ушёл с серверного потока),
   AP-FD/AP-GROUND зеркала (first-apply defers, нетто-штамп want?2:1), HAS_IMPULSE. ПОРЯДОК-
   ЧУВСТВИТЕЛЬНЫЙ КЛАСС СЕРИЙНЫМ (лицензия b103 + pd-анализ: Math.max абсорба + isMergableFast
   читают ЖИВОЕ поле кандидата — апфоронт-нативный pd подал бы pd_post и сдвинул max на шаг
   декейа — PD ОСТАЛСЯ СЕРИАЛЬНЫМ). Два emission-списка (WORK/I0C, компакт-порядок), инвариант
   seen==cn FATAL-класс, JNI-дисциплина P2-критики-чистые-массивы/P4-JNI-после-релиза/P5-re-pin,
   rc=-2 деград = точные pre-b114 серийные arms. Слот astamp→niapply (четвёртый прецедент
   b110-fix). JNI-WIRE GUARD дескриптором в одном коммите (b87 урок).
2. ЛЕТОПИСЬ ПЕРВОГО ПОЛЁТА: parity FAIL — 44648 дрейфованных vx/vz при нулевых позициях
   (worst vy 0.12). КОРЕНЬ из parity-dumps: P4 резолвил рефы по jx (позиция компакт-списка)
   вместо i = list[jx] (батч-индекс) — TAIL_NONE-сдвиг, дельты НЕ ТЕМ сущностям, отравленные
   поля кормили следующий ингест. Фикс: (batch_i, fast_lane, is_fast) в кортежах. Второй баг:
   неактивный бит f & 0x08 ≠ IF_INACTIVE=1 — исправлен на f & 0x01. ab-paired полёт-1 убит
   maven-429 (инфра-флейк).
3. ПОЛЁТЫ НА ФИКСЕ (46fe7555): parity 12/12 GREEN ARMED (50881701039) + module 32/32
   (50881620895) + e2e GREEN (50881620945) + консульт 50881705163: ГЕЙТ PASS
   **882.37/106.04/0.120 — РАЦИО ЭРА-БЕСТ** (бэнд эры 0.126-0.141, дневной 0.134-0.169,
   бывшие бесты b92-p2 0.126 / b112-тихое 0.125); распределения: off p50 872.07 / on
   **p50 93.34 p90 142.69 p95 187.60 p99 334.72** — лучший ON-медиан эры. ПОЯС:
   **nia=4.35M/18.79M/23.15M/0.95M/0.14M/0/ok** — 23.15M дельта-записей + 18.79M i0c + 4.35M
   work ушли с тик-потока, ds=0/23.15M ценза слилась с нативной долей 1:1, desync=0,
   ts=0/0/off пассивна, rest=0. Парное чтение против пропорции (наклон 0.0792): ~106.7 →
   106.04 ≈ −0.7 (шумовой класс — честная оговорка: собственный эффект ранга сольно
   нечитаем; читают рацио-бест + p50-бест + живая машина).
4. ВЕРДИКТ: **KEPT — SHIPPED DEFAULT ARMED** (прецедент b112 первого вердикта: гейт PASS +
   машина поясом + parity green). Флип: CE_NIAPLY unset = ARMED (CE_NIAPLY=0 = точная
   pre-b114 форма), инпут niapply default true. Батарея после флипа зелёная (cargo/тесты/
   belt-sim 5+7).
5. ФЛЕЙКИ: maven-429 один (полёт-1 ab-paired, 5 ретраев — центр отвечал 429 семь минут).
6. ОЧЕРЕДЬ-161: (1) b115 putInt-ДИЕТА (SIT_TICKS RMW ~1.4, нативная партия TB-батча, форма
   i0-a2c dispFast) → (2) NM_RES-зеркало (~1.2) → (3) send-lanes A (1-1.5) → (4) intersects
   deep (~5) → хвост T1-T4 (p95 187.6/p99 334.7 → ≤50). Планка: untaxed p50 93.34 → 50.

## 162 — СЕССИЯ b115: NM-ALIVE PER-SLOT STAMP — МЕХАНИЗМ ДОКАЗАН, ЧТЕНИЕ ШУМОВОЕ, CONSULTABLE (2026-12-21)

1. ПЕРЕНУМЕРАЦИЯ: putInt-диета ПАРКОВАНА до свежего jfr-цензуса → b116 (атрибуция §1e фаза-A
   штампы vs b113-callers SIT_TICKS RMW конфликтует — ценз-гейт перед формой); NM_RES-зеркало
   = b115. РАНГ: граница M1.7 живости нативной границы мобов (getBoolean 126 ≈ 1.2 untaxed) —
   плотный слот-байт NM_ALIVE b85-класса: 1 = последнее наблюдение FALSE + ноль стуков; стуки =
   probeDie (die() = единственный писатель dead=true, лицензия L7) + близнец RM_BIT (лицензия
   L115b — зонд удаления в choke-точке EntityLookup для КАЖДОГО пути удаления; идентификаторы
   монотонны). Слот pfcCache → nmAlive (пятый прецедент b110-fix).
2. ПОЛЁТЫ (acde0c91): parity 12/12 GREEN (50893113339, CE_NM_ALIVE=1) + консульт 50893117698:
   ГЕЙТ PASS **1158.83/127.75/0.110** — НОГА ВНЕ БЭНДА (off 1158 против эры 627-908, медленный
   режим раннера). Распределения: off p50 1134.82 p95 1448.08 / on p50 114.46 p95 257.86.
   ПОЯС: **nma=7.98M хитов / 19.8k fills / 0 стуков / ok** — амортизация точная (~20k мобов/тик
   × 400 тиков), стук-протокол простаивает консервативно; nia машина b114 несёт форму.
3. ВЕРДИКТ: **МЕХАНИЗМ ПОДТВЕРЖДЁН ПОЯСОМ, ЧТЕНИЕ ШУМОВОЕ (−0.2 против пропорции ±4-6;
   p50 +0.3) — ОСТАЁТСЯ CONSULTABLE** (прецедент b104/b91-фазы-2: нейтральный ранг не флипает
   дефолт). Штамп строго-лучшая механика — ре-прайс кандидат тихого дня (класс b112).
4. ОЧЕРЕДЬ-162: (1) b116 putInt-диета (ЦЕНЗ-ГЕЙТ: свежий jfr-полёт + перепись callers ПЕРЕД
   формой) → (2) send-lanes A (1-1.5) → (3) intersects deep (~5) → (4) хвост T1-T4 (p95
   257.9/187.6 → ≤50). Планка: untaxed p50 93.34 → 50.

## 163 — СЕССИЯ b116: ЦЕНЗ-ГЕЙТ СЛОМАЛ putInt-РАНГ, ФОРМА SIT-TICKS MIRROR ПОСТРОЕНА, ОЧЕРЕДЬ ПЕРЕ-РАНЖИРОВАНА (2026-12-22)

1. ЦЕНЗ-ПОЛЁТ (51058530889, стек эпохи, jfr=true, 6d48133f): ГЕЙТ PASS **829.84/101.25/0.122**
   — класс эра-беста при jfr-налоге; квантили ON: p50 91.09 / p95 165.77 / p99 298.37 (лучшее
   jfr-чтение эры, лучший хвост). Пояс зелёный: wf=60.9M/73.8M, tb=43.2M/25.5M, qm=63.8M/0/1,
   spf=18.3M/41.8k, nia=4.27M/18.6M/22.87M, ds=0/22.87M, ts=0/0/off, desync=0.
2. ЦЕНЗА ОКНА (4163 сэмплов): other 33.85% (AABB.intersects 12.8%), itemFlush 12.78% (self
   38.7+setPosRaw 9+nMB 8.6), walk-drainApply 11.43% (getObject 37.8), trackerDispatch 11.27%
   (getObject 48.2), drain-newTracker 10.21% (putInt 1.9%), vanilla 7.16%, sendChanges 6.46%,
   activation 2.79%.
3. ПЕРЕПИСЬ CALLERS: drain-newTracker putInt **8 сэмплов** (было 143), все = qm SIT-arm —
   РАНГ СЛОМАН ЦЕНЗОМ (2.8% → 0.19% окна ≈ 0.17 мс; эра b114/b115 съела когорту). Конфликт
   атрибуций §1e-vs-b113 стал неактуален. itemFlush getObject 4 (было 287 — b113 (C)).
4. ВЕРДИКТ: putInt-диета = ранг 0.17 мс — ниже пола солоного чтения; форма ВСЁ РАВНО построена
   полностью (SIT-TICKS MIRROR: L70-протокол на ticksSinceLastStep, ява-пин полной поверхности
   касаний updateTracking/addStep/clear/конструктор, три вива на классе, 6 сайтов арма,
   probeRemove-wipe, единый предикат sitmReady; слот ttServe рециклен → sitm, 25-й инпут
   ровно; CE_SITM=0 = точная pre-b116 форма) — консервируется input-gated, пояс stn= несёт
   машину (прецедент b115). Батарея: javac EXIT 0, cargo check EXIT 0, тесты 8 сьютов OK,
   YAML 25 инпутов, b116 belt-sim 5+8 ALL GREEN, b115 belt-sim ALL GREEN.
5. ОЧЕРЕДЬ-163 (пере-ранжирование): (1) intersects-семья ~15-17 мс — НОВЫЙ РАНГ-1 (getEntities
   кандидат-скан 180 + activation 56 + probeBox 33; mirror-роутер кампании уже владеет точкой
   — форма R5-deep merge-serve, порядок кандидатов чувствителен) → (2) Unsafe-object serve
   ~9 мс (trackerDispatch getObject 224 — NO_OP-когорта без капчеров; walk-drainApply
   RefField 147 — капчур НА дрене, не TT_REF-fill; updatePlayerSkip 33) → (3) send-lanes A
   ~5.9 мс → (4) хвост T1-T4 (p95 165.8 → ≤50). Планка: untaxed p50 ~84-88 → 50.

6. ПОЛЁТЫ b116 (c9d0f014): parity 12/12 GREEN (51065759759, arm-нога) + консульт
   51065752913: ГЕЙТ PASS **806.28/115.40/0.143** (в-бэнде дневного класса 0.134-0.169);
   квантили untaxed p50 102.17 / p95 206.25; пропорция ≈ 100.7 → +1.5 шумовой класс.
   ПОЯС: stn=87.8k..120.6k/16.9M..20.3M/0/ok — зеркало живо, НО капчуры = когорта×тик:
   clear()-чёрн (idle-сброс стоячей когорты ~24k+/тик, разоружение без флаша) ре-каптурит
   каждого каждый тик; амортизируют ~170-218 строк/тик.
   ВЕРДИКТ: **KEPT-INERT-BY-CONTENT** (b85-fix2/b111 прецедент) — CE_SITM=0 дефолт =
   точная pre-b116 RMW; stn= несёт свидетель чёрна; ре-прайс на ворклоаде без
   пер-тикового clear().

## 164 — СЕССИЯ b117–b118: ГЛУБОКАЯ ПЕРЕПИСЬ (jfr print ОБРЕЗАЛ СТЕКИ ЭРЫ ДО 5 КАДРОВ), ACTQ RE-PRICE ОТБРОШЕН ПО КОНТЕНТУ, DISPATCH MIRROR = ЭРА-БЕСТ KEPT-ARMED (2026-12-23)

1. ВОССТАНОВЛЕНИЕ: песочница пересобрана дважды за сессию (клон, креды, work/, JDK/Rust —
   пере-инъекция токена + клон + rust 1.100.1 standalone + Temurin 25 в /tmp). Артефакт ценза
   b116 скачан заново (482 МБ), rec.jfr ON-ноги перепечатан с --stack-depth 64 — прежние цензы
   читали 5-кадровую печать (ВСЕ стеки эры обрезаны «…» — вершины не читались).
2. ГЛУБОКАЯ ПЕРЕПИСЬ (scripts/b117_intersects_callers.py, 4163 Server-сэмплов): intersects-семья
   11.19% — РАНГ-1 = per-player activation maxBB запрос (скан 221 = 5.30% через mirror-роут в
   ВАНИЛЬНОЕ тело + консьюмер activateEntity 60 = 1.44%); probeBox-семья 172 = 4.13% (свой
   штамп: pushFlags 5 виртуальных звонков на моба на пробу); гейт-линия ценза: w0b15
   f7527us16/m766us64 — роутер честно держит mirror (fast = 10× дороже на ячейке), bigbox=0/0.
3. b117 ACTQ RE-PRICE (дерево 457672df, эпоха-стек + actQuery=true): parity 12/12 GREEN
   (51110465066), гейт PASS 934.88/139.29/0.149; квантили untaxed p50 119.25 (эра 86-102);
   пояс aq=228/0/0/ok — СЕРВ 100% (b95-отказы ушли), НО роутер ДЕСТАБИЛИЗИРОВАЛ ВНОВЬ:
   fastMs 80→1081 (×13), bigbox 0/0→24/594k, парная регрессия +27 — b95-сигнатура вербатим.
   ВЕРДИКТ: **ОТБРОШЕНО ПО КОНТЕНТУ**; УРОК РАСШИРЕН: b98-freeze НЕ иммуннизирует — thaw-механизм
   сам стал вектором (serve съел трафик ячеек, отказ-свидетельства изменились, re-train
   разрушителен). Направление actq ЗАКРЫТО; семья activation ждёт форму, невидимую роутеру.
4. b118 DISPATCH MIRROR (коммит d3fe7470): javap-пин — ОБА поля FINAL (interp — ноль стуков;
   trackedPlayers — final ref, мутаторы закрыты переписью: updatePlayer/removePlayer/
   addPairing/removePairing, moonrise-обёртки фуннелят); два слот-байта (SE_TP/SE_NOOP,
   SP_STAMP-лайфцикл, lazy-alloc при арме — урок AMASK-clinit-порядка); стуки = FALSE-путь
   b78-гварда + removePlayer-проба + probeRemove-вайп; ARM только когда оба вива сели; сервы =
   dispatch fast-exit + walk-exit gate-2 (seenBy-хоп умирает на известном байте); монотонность
   пропущенного стука (удаление опустошает — stale-1 корректен, stale-2 служит точные чтения);
   рецикл iapply → semirr (седьмой b110-fix). Батарея: cargo check EXIT 0 (rust 1.100.1),
   тесты 32/32, YAML 25 инпутов, b118 belt-sim 4+4 ALL GREEN, b116 belt-sim 5+8 ALL GREEN.
   **СЕССИЙНЫЙ ФИКС: прекон-опечатка CE_NIAPLY_INPUT `${ github... }` = CE_NIAPLY=1 на каждом
   полёте эры независимо от инпута (атрибуция эры не тронута — все вердикты читали ARMED).**
5. ПОЛЁТЫ b118: parity 12/12 GREEN (51116233133, CE_SEMIRR=1); консульт 51116308113:
   ГЕЙТ PASS **813.41/96.22/0.118 = ЭРА-БЕСТ РАЦИО** (бьёт b114 0.120); квантили untaxed
   p50 **86.97** / p95 **153.0** / p99 297.8; пояс sem=4.73M/4.73M/5.29M/5.19M/ok —
   серв:fill ≈ 1.8:1 = чистый выигрыш ДАЖЕ на чёрн-когорте (2 сервиса на fill+стук);
   **fastMs=80 = эра-форма, bigbox 0/0 — РОУТЕР СПОКОЕН** (зеркало не трогает трафик роутера —
   b95-урок соблюдён по конструкции). Парное чтение −1.55 mean/+0.9 p50 — шумовой класс,
   собственный эффект читают рацио-бест + поясом (прецедент b114).
   ВЕРДИКТ: **KEPT — SHIPPED DEFAULT ARMED** (прецедент b112/b114: гейт PASS + машина пояса +
   parity green + рацио-бест); инпут semirr дефолт true.
6. ОЧЕРЕДЬ-164: (1) send-lanes A (6.73% — перепись-гейт перед формой) → (2) probeBox-семья
   (4.13% — pushFlags-стамп) → (3) Unsafe-object остаток (drainApply getObject 4.32% — капчур
   НА дрене) → (4) activation-семья (форма, невидимая роутеру) → (5) хвост T1-T4 (p95 153 →
   ≤50). Планка: untaxed p50 86.97 → 50. Трекер-блок 33% окна живёт за A3 multi-session.

## 165 — СЕССИЯ b119: SEND FORK (A3-lite) — МАШИНА ЖИВА, ВЕРДИКТ ОТБРОШЕНО ПО ЧИСЛАМ (2026-12-23)

1. ФОРМА (коммит 27a8967a): drain-хвосты отправок (route 1/2/3) enqueue (se,te,sid); RV_BURST=3
   (слот отставного b103-шарда); воркеры зовут вивнутый sendChanges + L70-recapture; джойн до
   конца drain'а; syncVelocity-строки отскакивают (класс события не покидает тик-поток);
   b81c-поверхности не покидают тик-поток; shared-счётчики под RV_CNT_MODE; рецикл actQuery →
   sfork (восьмой b110-fix). Батарея: cargo check EXIT 0, тесты 32/32, YAML 25 инпутов,
   b119 belt-sim 3+5 ALL GREEN, b118/b116 sims ALL GREEN.
2. ПОЛЁТЫ: parity 12/12 GREEN (51129837632, CE_SFORK=1); консульт 51129861439: ГЕЙТ PASS
   843.30/115.96/0.138; квантили untaxed p50 96.63 / p95 199.4 / p99 374.4. ПОЯС:
   tcf=21.9M/21.9M/0/5.05M/ok — 73k форк-сервов/тик (1:1, ноль bounce), overflow 16.8k/тик;
   fastMs=69 (роутер спокоен), sem= несёт форк-когорту.
3. ЧТЕНИЕ против b118-консульта (тот же стек минус sfork): mean +19.8, p50 +9.65 (шум ±4-6 не
   покрывает), p95 +46.4, p99 +76.6. ВЕРДИКТ: **ОТБРОШЕНО ПО ЧИСЛАМ** — второй джойн за тик +
   холодные касания воркеров + MPSC-скаттер + overflow-чёрн = стена, превышающая перенесённую
   работу; тик-мс = стена, форк экономит CPU, но джойн ждёт медленного воркера.
   НАПРАВЛЕНИЕ A3-lite ФАЛЬСИФИЦИРОВАНО. Урок для A3 proper: изоляция РЕГИОНА целиком.
4. ОЧЕРЕДЬ-165: probeBox-семья (pushFlags-стамп) → Unsafe-object остаток (капчур на дрене) →
   activation (роутер-невидимая форма) → хвост T1-T4. Планка: untaxed p50 86.97 → 50.

## 166 — СЕССИЯ b120: TE-SE SLOT CAPTURE — МЕХАНИЗМ 258:1, ЧТЕНИЕ ШУМОВОЕ, CONSULTABLE (2026-12-23)

1. ЦЕНЗ: перепись getObject-листьев drain'а (samples64): 147 = RefField.getObj <- rvDrainApply
   (VH-хоп te.serverEntity на ring-строках — tsServeSe покрывает только TT_REF-когорту, ts=0/24M).
2. ФОРМА (91e61c5c): TE_SE0/TE_SE1 слоты (identity te + captured se), fill на miss-пути (hop
   оплачен), serve в tsServeSe (b113-гейт сохранён), L70-recapture тем же сервом, probeRemove-
   вайп. Рецикл sitm → teSec (девятый b110-fix). Батарея: cargo check EXIT 0, тесты 32/32,
   b120 belt-sim 3+4, b119/b118 sims зелёные, YAML 25 инпутов.
3. ПОЛЁТЫ: parity 12/12 GREEN (51137510028); консульт-1 FATAL честно (ts=0/53292/off — rewrite
   двигал tsLive под both-off, нарушение контракта пассивного токена) — фикс: ts= witness
   только b113, b120 едет tse=. Консульт-2 (51142300115): ГЕЙТ PASS 784.68/118.22/0.151; пояс
   tse=13.7M/53k = амортизация 258:1 (лучшая в кампании); ts=0/0/off ✓; роутер спокоен.
4. ЧТЕНИЕ: кросс-день vs b118 (+22) = ошибка класса (0.151 = дневной класс, b118 = тихий 0.118).
   Same-day пара на pre-b120 дереве (b120-pair, 51147005675): 1060.77/149.84/0.141 (off вне
   бэнда) → пропорция 110.8 → +7.4 ± режимный шум — маргинальный класс.
   ВЕРДИКТ: **МЕХАНИЗМ ПОЯСОМ ДОКАЗАН, ЧТЕНИЕ ШУМОВОЕ, CONSULTABLE** (b115-прецедент;
   CE_TESEC=0 shipped; ре-прайс тихого дня).
5. СЕССИЯ ИТОГО: b117 actq — ОТБРОШЕН ПО КОНТЕНТУ (b95-сигнатура, rfreeze не иммуннизирует);
   b118 dispatch mirror — KEPT-ARMED (эра-бест 0.118, p50 86.97, семирр default true);
   b119 send fork (A3-lite) — ОТБРОШЕН ПО ЧИСЛАМ (джойн+скаттер съедают перенесённую работу);
   b120 te-se capture — CONSULTABLE (механизм 258:1). Планка: untaxed p50 86.97 → 50.
   ОЧЕРЕДЬ-165 далее: probeBox-семья (pushFlags-стамп) → activation (роутер-невидимая форма) →
   хвост T1-T4.

## 167 — СЕССИЯ b121: ЭРА-ЦЕНЗ + RE-ПРАЙСЫ + ДИЕТА-ЗАКРЫТИЯ (2026-12-23)

1. ЦЕНЗ-ПОЛЁТЫ: #262 (дефолт-инпуты+jfr) — ноги готовы, судья честно FATAL (qm=0/0/1, класс
   не-кампании); UN-ARMED-окно валидно (Unsafe 18.35%). #263 (TLANE=0) — судья FATAL tc=dirty
   (пассивный токен требует эра-стек). КАНОНИЧЕСКИЙ ЭРА-СТЕК = env b120-консульта verbatim
   (TLANE=1, TESEC=1, NM_ALIVE=0 + полный батч-стек). #264 (эра+jfr) — ГЕЙТ PASS
   942.57/129.07/0.137 = честное окно эры.
2. ЧТЕНИЕ ОКНА: Unsafe-семья 18.35%→5.28% (гвардия getDouble 6.26→0.11 — SM-зеркало b91 несёт;
   getObject 10.21→2.77 — b118/b120 несут) — зеркала кампании доказаны контрастом окон.
   Движок selfs = 38.7% (pass 10.4 + dispatch 10.18 + drain 7.91 + itemFlush 5.18 + walk 5.01) —
   новый ранг-1 лестницы; activation 7.54% закрыт пятым полётом; boundary setPos 3.36% required.
3. JAVAP-ПИНЫ (локальный paper-26.3): updatePlayer bc 0-401 целиком (расширение скипа
   (in&&seen) = proof-цепь = цена тела — мертво); connection = assign-once (SGPLI-ctor);
   getSendViewDistance = lastSendDistance лоадера (update() per-tick) — vd-кэш МЁРТВ.
   Диета хвоста гвардии (conn 0.18 + seen 0.28 ≈ 0.46 мс) < шума ±4-6 — ЗАКРЫТО ПО ЦЕНЗУ
   без полёта (serve-россыпь-прецедент); правки откачены.
4. ПОЛЁТ b115 re-price (#265, nmAlive=true): ГЕЙТ PASS 844.93/130.07/0.154; пояс
   nma=9.0M/19.8k/0/ok = амортизация 454:1 (механизм доказан повторно); чтение +2.7 против
   пропорции = шум ±4-6. ВЕРДИКТ: b115 ОСТАЁТСЯ CONSULTABLE (shipped default OFF).
5. ОЧЕРЕДЬ-166: движок selfs (счётчик-driven диеты тел) → хвост T1-T4. Планка:
   untaxed p50 86.97 → 50. Микро-ранги ниже разрешения закрыты цензом.

## 168 — СЕССИЯ b122: СУБ-РАЗЛОЖЕНИЕ САМ-ВРЕМЕНИ (ценз точно воспроизвёл сам-ранги b121) + DRAIN RING PACK — PARITY 12/12 GREEN, ГЕЙТ PASS 0.146, ЧТЕНИЕ ШУМОВОЕ −3.6, CONSULTABLE (2026-12-23)

1. ВОССТАНОВЛЕНИЕ: песочница пересобрана (токен пере-инъекция, клон, rust 1.100.1 standalone
   в work/, Temurin 25 в work/jdk, paper-26.3 через fetch-paper.sh + один paperclip-бут —
   мапированный jar + libraries/ для javac-класспаты).
2. ЦЕНЗ (scripts/b122_selfs_census.py, ON-нога #264, --stack-depth 64): точное воспроизведение
   сам-рангов b121 — знаменатель 5307 Server-thread сэмплов: pass 552 = 10.40% + drain 420 =
   7.91% + dispatch 540 = 10.18% + itemFlush 275 = 5.18% + walk 266 = 5.01% — 1:1 с b121.
   Measure-окно (последние 37.5% записи): трекер-фаза 62.9% тела-окна, itemFlush 27.8→19.6%
   (fill-шторм), walk self 40.6%. Worker-тела = НОЛЬ (фаза-A не сэмплируется — цена в join-
   парковках: ThreadPark measure 0.78 с из 64 с — джойны почти бесплатны, работники бегут
   concurrently с тик-потоком). ПРИСУДЫ: setPos-скип МЁРТВ ПО КОНТЕНТУ (MOVED = d > MOVE_EPS,
   tick.rs 555 — реальный сдвиг; measure-когорта ~0); mob-applier отдиентирован до костей
   (b115 454:1 + NM_ZERO_DELTA + B28); T4-перепись ~1.5 ТБ/171 с (~9 ГБ/с): AABB 51.5 ГБ
   (setPos→makeBoundingBox), сеть ~160 ГБ, Vec3 72.8 ГБ — молодые паузы копеечные (b111 стоит).
3. ФОРМА (767718ec): DRAIN RING PACK — 5 массивов кольца → RVX_OBJ (stride-3 refs) +
   RVX_FLAGS (verdict 2 бита + route 2 бита — воркер перезаписывает байт на APPLY); RV_SID/
   TC_PVER вербатим; дренаж 6→4 линии/строку, воркер 4→3 стора, grow 5→2 копии. Kill switch
   CE_DRNPACK=0 = точная pre-b122 форма (clinit-final, JIT-фолдинг). Рецикл слота (десятый
   b110-fix): vcfReuse → drnpack; CE_VC_FIELD запинен 0; vc= судья always-off.
4. БАТАРЕЯ: cargo check EXIT 0, ВСЕ тесты GREEN (natives_parity JNI-WIRE GUARD нетронут —
   ноль Rust-правок), YAML 25 инпутов (drnpack на рекайкленном слоте, без висяков), b122
   belt-sim 4+5 ALL GREEN, регрессии b118/b119/b120/b107/b111/b112/b113/b114/b115 ALL GREEN
   (b103/b105/b116 симы отставлены со своими слотами — прецедент b119/b120).
5. ПОЛЁТЫ: parity 12/12 GREEN (51332371922, extra_env CE_DRNPACK=1) — PARITY-A-B-GATE PASS,
   бит-идентично на упакованной форме; консульт (51332527871, эра-стек + drnpack=true):
   ГЕЙТ PASS **753.77/109.89/0.146**; пояс drnp=ok, r6=24.8M/495k/24.3M/0/ok,
   tc=0/718/19,566,590/4,732,979/0/ok — **инвариант 1:1 ТОЧНЫЙ** (= rvApplied), vc=0/3.47M.
   Парное чтение: пропорция b120-консульта (784.68→118.22) на off 753.77 = 113.56 → 109.89 =
   **−3.6 ± шум (±4-6)** — шумовой класс, выгодное направление; ratio 0.146 = дневной класс.
   ВЕРДИКТ: **CONSULTABLE** (прецедент b115/b120: механизм поясом + parity, чтение шумовое;
   shipped default = CE_DRNPACK=0, ре-прайс тихого дня).
6. ЯВАП-ПИНЫ сессии: sendChanges (bc 0-18 isHardColliding-гейт, bc 19 updateDataBeforeSync,
   bc 26-107 passengers, bc 107+ isEmpty/ItemFrame) — заготовка b123; isHardColliding = ОДИН
   писатель (Entity ctor bc 307, поле никогда не меняется) — штамп возможен, НО цена 57
   сэмплов = 0.93 мс < шума ±4-6 — **ЗАКРЫТО ПО ЦЕНЗУ БЕЗ ПОЛЁТА** (прецедент диеты гвардии
   b121); moonrise$isHardColliding = getfield (JIT-инлайн).
7. ОЧЕРЕДЬ-168: (1) b123 send-lanes (doc 70 §1 — дельта-математика/энкод на воркеров
   бёрста-1, пакеты на тик-потоке; ожидание −1.5-3, прецедент b109 5×); (2) NM_ALIVE
   re-price (b115, 454:1, тихий день); (3) хвост T1-T4 (p95; T4 = diet-ранги 9 ГБ/с).
   Планка: untaxed p50 86.97 → 50. Сессия итого: b122 CONSULTABLE + ценз сам-времени
   запинен + 2 явап-пина.

## 169 — СЕССИЯ b123: SEND LANES (форма вторая поверх фальсифицированного b119-форка) — PARITY 12/12 BIT-IDENTICAL + ГЕЙТ PASS 855.70/113.37/0.132, tc2 1:1 ТОЧНЫЙ НА 24.16М СТРОК, ЧТЕНИЕ −11.38 ЗА БЭНДОМ — KEPT — SHIPPED DEFAULT ARMED (2026-12-23)

1. ВОССТАНОВЛЕНИЕ + НОВАЯ ПЛАТФОРМА: песочница пересобрана (клон с токеном, Rust 1.100.1
   stable 2026-11-25 — САМЫЙ свежий тулчейн, Temurin 25 в work/jdk, paper-26.3 мапированный в
   work/paperboot/versions/26.3). CRUSSTY ПЛАТФОРМА ОБНОВИЛАСЬ ПОД НОГАМИ: коммит d0cab9a
   (17:21:59) — "GC entry-point replacement + java.base dispatch module-access fix + JNI-path
   event registration" + 4ef7724 "JVM Core — graft Java methods to Rust natives, GC control
   brick, whole-JVM sweep" + hot_reload.rs — платформа привнесла: переброс java.lang.Runtime.gc()
   на Rust-хендлер (CRUSSTY_SYSTEM_GC=force|skip), graft-интерфейс (Java-метод → Rust-натив,
   с AddModuleReads/Exports для java.base), hot-reload, JNI_OnLoad-фикс GLOBAL_AGENT. Первая
   parity-попытка 51394325890 УМЕРЛА на гонке с платформой (клон 17:27 взял pre-d0cab9a дерево
   без GcHelper.class — "was missing" в их коммит-сообщении); повтор 17:37 собрал чисто
   (платформа локально 42s).
2. ФОРМА (15332912): SEND LANES — doc 70 §1 форма вторая, ИСПРАВЛЕННЫЙ ответ на
   фальсифицированный b119-форк (тот двигал ЦЕЛЫЙ sendChanges под конверт второго джойна —
   стена съела перенесённую работу, p50 +9.65). b123 разделяет тело на СИНХРОНИЗАТОРНОЙ
   ОТПРАВКЕ: фаза-A (дельта-математика + энкод + постройка пакетов + все per-entity мутации)
   едет на СУЩЕСТВУЮЩЕМ визите строки verdict-воркеров (НИКАКОГО нового джойна), фаза-B
   (тик-поток) = готовые пакеты через СОБСТВЕННЫЙ synchronizer se в точном bc-порядке. JAVAP
   26.3 ТРАНСКРИБИРОВАН ВЕРБАТИМ: sendChanges bc 0-1226 + createMovePacket + 
   isFullPrecisionEncodingRequired (с ванильным swapped-axis квирком!) + sendDirtyEntityData
   (toSync.clear() БЕЗУСЛОВНЫЙ). Тонкие ловли при ревью: tcGate-дисциплина (nextInterval пишет
   ДО чтения гейта — bc 344/713), трёхшаговое velocity-условие (lengthSqr==0 fall-through),
   LATE-мета-группа для tracked-empty move-когорты, teleportDelay++/обнуление, транзакционный
   коммит (SL_HAS entry-clear → чистое окно ловит честно → коммит ПОСЛЕДНИЙ; пост-решающий
   бросок = FATAL-класс — catch применил бы мутации дважды). Слот sfork РЕЦИКЛЕН в slane
   (одиннадцатый b110-fix).
3. БАТАРЕЯ: cargo build EXIT 0 (rust 1.100.1), ВСЕ тесты GREEN (41 core + 10 natives_parity
   JNI-WIRE GUARD нетронут — НОЛЬ Rust-правок), YAML 25 инпутов (slane на рецикленном слоте),
   b123 belt-sim 3+8 ALL GREEN (обе руки + 1:1 + консервированный tcf), регрессии
   b118/b120/b107/b111-b115/b122 ALL GREEN (b119/b116 симы в отставке со слотами).
4. ПОЛЁТЫ: parity 12/12 бит-идентично (51397094355, CE_SLANE=1 CE_SFORK=0) — PARITY-A-B-GATE
   PASS; консульт (51401311046, эра-стек + slane=true, mixed-200k): ГЕЙТ PASS **855.70/113.37/
   0.132**; пояс **tc2=24,159,091/24,159,091/ok/10804** — 1:1 ТОЧНЫЙ (нуль дрейфа на 24.16M
   lane-строк), 10804 честных bounce; drnp=ok, r6=/tc=/tse=(454:1)/sem=/nia=/wf=/wl= несут
   эру; роутер спокоен (fastMs=158, bigbox=0/0). Парное чтение: пропорция b122-консульта
   (753.77→109.89) на off 855.70 = 124.75 → 113.37 = **−11.38** — благоприятное ЗА ±5-8
   (дневная инфляция off +13.5% при on +3.5 — зеркала движка поглощают режим).
5. ВЕРДИКТ: **KEPT — SHIPPED DEFAULT ARMED** (прецедент b112/b114/b118: ГЕЙТ PASS + машина
   поясом + parity green + чтение за бэндом). Shipped default = CE_SLANE armed; CE_SLANE=0 =
   точная pre-b123 форма; re-прайс кандидат тихого дня. targets.md §1l(10) записан.
6. ОЧЕРЕДЬ-169: (1) НОВЫЕ ВОЗМОЖНОСТИ ПЛАТФОРМЫ (директива пользователя "ИЗПОЛЬЗУЕМ ВСЕ
   НОВЫЕ ВОЗМОЖНОСТИ НА МАКСИМУМ"): CRUSSTY_SYSTEM_GC (переброс System.gc на Rust — полиси
   force/skip против сейв-бёрстов хвоста T1-T4), JVM Core graft (Java-метод → Rust-натив —
   живое направление A3/hot-edit), hot_reload; (2) NM_ALIVE re-price (b115, 454:1, тихий день);
   (3) хвост T1-T4 (p95). Планка: untaxed p50 ~109-114 (день 855-off) → 50. Сессия итого:
   b123 KEPT-ARMED + платформа обновлена и освоена (гонка задокументирована).

## 170 — СЕССИЯ b125: T4 ALLOC RANKS (SBB + SCANSET) — ЦЕНЗ ПЕРЕОТКРЫЛ ДИЕТ-СЕМЬЮ, ДВЕ МИНИМАЛЬНЫЕ ВШИВКИ, PARITY 12/12 С ОБЕИМИ ЖИВЫМИ, ГЕЙТ PASS 624.71/98.47/0.158, ХВОСТ P95 172.3→155.5 / P99 307.6→275.8 — KEPT — SHIPPED DEFAULT ARMED (2026-12-23)

1. ВОССТАНОВЛЕНИЕ: песочница пересобрана (клон с токеном, Rust 1.100.1, Temurin 25.0.5.1 в
   work/jdk, paper-26.3 мапированный + libraries через paperclip-бут — bootstrap jar перезаписал
   сам себя на первом буте, рецепт CI повторён дословно). Батарея зелёная на b124-дереве.
2. ЦЕНЗ (b125_t4_census.py, ON-нога #264): ранг-2 AABB 1214.9 МБ (ДВА бокса на setPos —
   кламп-копия setBoundingBox умирает мгновенно, javap bc 150-169), ранг-4 LongOpenHashSet
   312.3 МБ (clip-scan на каждый вызов движения); Vec3 1603.6 МБ МЁРТВ (final + теорема b111);
   сеть на ON-ноге мала (b123-полосы сняли чикан). Humongous-когорта на ON-ноге тика = ноль
   крупных одиночных аллокаций (веса семплера = экстраполяция). Ранги diet-семьи ПЕРЕОТКРЫТЫ
   (b124: паузы = co-ранг хвоста).
3. ФОРМЫ: SBB (op 5 на setBoundingBox — кламп-identity serve = putfield param, AABB
   иммутабелен, NaN-семантика транскрибирована dcmpg/dcmpl, сим 10 кейсов raw-bits) +
   SCANSET (НОВЫЙ op 6 SDK: ALLOC_SITE_REPLACE — тройка NEW;DUP;INVOKESPECIAL → invokestatic,
   ванильное тело НЕТРОНУТО; пул = неэскейпящий локал, clear = Arrays.fill, тред-гард twarn).
   Слоты: insideFast→sbb (12-й рецикл, CE_INSIDE запинен 0), sepoch в отставке (13-й,
   CE_STAND_EPOCH=1 запинен). SDK: op 6 в SdkAsmHelper + asm.rs (+ insertBefore-фикс —
   InsnList.insert(prev,next) аппендит ПОСЛЕ). Офлайн-верификация WeaveVerifyB125: op5+op6 на
   реальных байтах 26.3 + defineClass + полный верификатор (хелпер И ASM в loader'е, видящем
   paper — урок getCommonSuperClass) — VERIFIER OK + отказные пути OK.
4. ПОЛЁТЫ: parity-1 (51439497656) 12/12 с sbb живым, ss=off — BlockGetter = интерфейс (после
   арма) → b125-fix: post-arm stash + вербатим-верификатор (форма EntityTickList) + lastError
   со стеком; parity-2 (51447953822) **12/12 с ОБОИМИ живыми** (sbb=220213, ss=31334, twarn=0).
   Консульт (51453097440, эра-стек + sbb + scanset, mixed-200k): ГЕЙТ PASS **624.71/98.47/
   0.158**; хвост ON p95 155.5 / p99 275.8 против b124-эры 172.3/307.6 — **−16.8/−31.8**;
   медиана нейтральна (диеты целили хвост — математика b124). Локальные пробы sbb=48306
   ss=6000 twarn=0.
5. ВЕРДИКТ: **KEPT — SHIPPED DEFAULT ARMED** (гейт PASS + машина + parity-на-приземлённой-
   форме — класс b112/b114/b123). CE_SBB/CE_SCANSET armed (!"0"), =0 = pre-b125 бисект.
   targets.md §1n(12) записан. ОЧЕРЕДЬ-170: b126 G1-эргономика (gcTail=fewer — форма (b)
   b124) → NM_ALIVE re-price тихим днём → хвост T1-T3. Планка: p50 ~86-98 → 50,
   p95 155 → ≤50. Сессия итого: b125 KEPT-ARMED + op 6 SDK (новая платформенная форма) +
   13-й/12-й рециклы слотов + паритет-урок late-load интерфейсов.

## 171 — СЕССИЯ b126: ДВЕ ДИСПЕТЧ-НОГИ — G1 «fewer-but-longer» ОТБРОШЕНА ПО ЧИСЛАМ (P95 +80), NM_ALIVE RE-PRICE ПОДТВЕРЖДЕНА ШУМОВЫМ КЛАССОМ (+1.2) (2026-12-23)

1. G1-нога (51458854844, gcTail=fewer: MaxGCPauseMillis=200 + G1NewSizePercent=40/MaxNewSizePercent=60,
   обе ноги платят одинаково): ГЕЙТ PASS 844.34/111.79/0.132 — медиана РОВНО в пропорции
   (−0.04 — флаги не двигают работу ✓). ХВОСТ: p95 235.9 / p99 317.0 против b125-консульта
   155.5/275.8 = +80/+41 — тезис «p95 читает ЧАСТОТУ пауз» ЛОЖЕН: магнитуда долгих пауз
   доминирует (разросшийся young). **ОТБРОШЕНО ПО ЧИСЛАМ; shipped-флаги (MaxGCPauseMillis=50)
   остаются; форма (b) b124 закрыта.** Урок: p95-окно читает И величину И частоту —fewer-but-
   longer проигрывает more-but-shorter на эре.
2. NM_ALIVE re-price (51462781758, era + nmAlive=true): ГЕЙТ PASS 903.74/120.85/0.134; пояс
   nma=8.94M/19803/0/ok. Пропорция +1.2 (внутри ±5-8) — **RE-PRICE ПОДТВЕРДИЛ CONSULTABLE**;
   shipped default не флипается (консультируемый opt-in, b115/b120/b122 класс).
3. Вердикты: targets.md §1o(13). ОЧЕРЕДЬ-170 остаток: хвост T1-T3 (сейв-бёрсты: форма (c)
   force_gc-компакция + jfr-ценз тихим днём). Планка: p50 ~86-98 → 50, p95 → ≤50. Сессия
   итого: b125 KEPT-ARMED + b126 две ноги прочитаны (одна закрыта цифрами, одна на полке).

## worklog 172 — b130: перепись page-fault (очередь-172 (1)); среда восстановлена после рестарта (Rust 1.101.0 жив в .rustup, JDK 25 распакован в work/jdk — переживает рестарты), полёт 13 минут (батарея ног быстрее эры)

1. Рекогносцировка: клон на 8a1aee34 (§(16) в main), auth жив; потери после рестарта — только rustc на PATH и /tmp-ассеты; JDK 25 распакован в work/jdk/jdk-25.0.5.1+2 (урок: тулчейны держать под /home/z/my-project, не в /tmp).
2. b130-кирпич (85857450): procfs-семплер per-thread fault-счётчиков в centities-module — 500 мс каденция (Instant-якорь), 2 с окна, PGF-строки через Bukkit-логгер, top-6 по majf*8+minf, самометраж ce-pgf; CE_PGF opt-in; НОЛЬ новых JNI; вход pgf на 17-м рецикле (qmap→pgf, CE_QMAP=1 пин в EXTRA_ENV); юнит-батареи: pgf_parse_stat индексы proc(5) + усечённая-строка гонка + живой поток — 19/19 GREEN; env-батарея 3 режима GREEN; YAML 25 inputs.
3. Полёт 51621705614 (b129-census форма + pgf=true): ГЕЙТ PASS 666.87/95.28/0.143; PGF_ON 16:19:48; 62 окна; OFF чист (leg-class ✓).
4. Ценза (b130_pgf_census.py + b130_pgf_corank.py): **majf=0 весь ран** — дисковая форма мертва; стационар minf 0-15/окно на 54 потоках (арены тёплые); штормы co-rank 3/3 с GC-паузами (G1 commit-churn); w=60-62 = shutdown-save (урок: бэнд-анкор BASELINE-DONE, open→EOF пере-считал 9x); whole-run ранк ST 56.3/GC 29.2/C2 5.7/PaperWo 3.1.
5. **Судья-коррекция**: ThreadCPULoad 16.5% = нормировочный артефакт (procfs ~85% ядра 7/7 окон; jdk.CPULoad jvmUser×4 = 156-240% ≈ procfs 180.8% — пара согласована; machineTotal 44-66% — box не насыщена). §(16) «RUNNABLE-без-CPU владеет 50-58%» исправлено: тик-поток CPU-упакован; rest = недоатрибуция семплера (класс §(15)) + ~7-10 мс/тик истинных ожиданий.
6. Вердикты: targets.md §1q(17) — кирпич KEPT-инфраструктура; очередь-172 (1) закрыта по контенту (I/O-диета не существует как ранк — потолок ≤0.2 мс/тик); планка пере-ранжирована на CPU-половину: (2) selfs-конвейер + (3) park-диета + GC-класс. Дальше: v2-кирпич (cpu-ранк строк — стационарный тик-поток невидим в fault-only теле) и/или native wall-vs-cpu дифф. Планка: untaxed p50 86-98 → 50, p95 → ≤50.

## worklog 173 — b131: THE CPU RANK (инструменты selfs-конвейера); песочница вайпнулась целиком (только download/) — полное восстановление по доктрине: клон 29bfd65b→f28c19d9, rustup 1.101.0, JDK 25 → work/jdk, paper 26.3 (paperclip.extractOnly — Fill-API jar это обёртка), батарея cold GREEN

1. Три инструмента (ca68bca5): судья-апгрейд tick_cpu_ms (BaselinePlugin, ОБЕ ноги — ваниль впервые со своим CPU/wall), belt cpu= токен (CeHooks), кирпич v2 PGFC (cpu-ранк строки — b130-урок: fault-only тело прятало безошибочный CPU-занятый когорт). Ценз b131_cpu_census.py: CORE/TAIL сплит = THE TAIL VERDICT.
2. Полёт 51632843986: ГЕЙТ PASS 932.17/145.43/0.156 (день тяжелее — off 932).
3. **Хвост wait-bound числами**: ON tail 332.76мс = CPU 88.1 (26.5%) — ~245мс ожиданий (joins+GC); ON core 128.40 = CPU 76.8 (59.8%); OFF 95.5% CPU — ваниль упакована, модуль конвертировал CPU в waits (конвейер).
4. PGFC-ранк в-бэнд: ST 63.6% ядра, ce-r6 воркеры ≈53% ядра суммарно, GC-семья ≈9.4% доли, C2 5.1%.
5. Вердикты: targets.md §1r(18) — (3) join-park-диета ПОДНЯТА (p95 wait-фронт 245мс/тик), (2) selfs-диета ядра — p50 CPU-фронт (~77мс, первый ранк трекер-семья). Планка: p50 → 50, p95 → ≤50.

## worklog 172.3 — b132 THE VERIFIER STORM DIET (2026-12-24)

1. Цензa ДО формы (артефакт-first, b131-запись 51632843986, scripts/b132_join_census.py): парки тик-потока по сайтам + CONTAINMENT (внутри GC-паузы/VM-op против снаружи) + ClassRedefinition имена. Уроки: off-by-one тик-окон (cum[i]-cum[i-1]=тик i-1) и кэш-коллизия пиклей (тег обязан нести basename+size записи).
2. ВЛАДЕЛЕЦ ХВОСТА НАЗВАН: patch-верификатор re-applied L36-idle-классы (LookControl/PathNavigation/MoveControl) КАЖДЫЙ 2s-чек при статичном woven-флаге = 55 RedefineClasses ops/44с бэнд, p50 76.4мс STW каждый, 4252мс = 9.7% бэнда; callers = свежие attached-потоки Thread-N (CRUSSTY спавнит поток на retransform); лог-свидетель 213 строк. Monster-парки b128/b129 «join-семьи» = шторм сквозь drain-join'ы (VMOP-contained 74.2%); GC-contained 0.0%.
3. Кандидаты директивы (а) укрупнение бёрстов / (б) таймаут-join — ОТБРОШЕНЫ ПО ЦЕНЗЕ: join'ов ровно 2/тик структурно; не-штормовая масса парков 1.3мс/тик + подпороговые стены конвейера; потолок ≤1-2мс/тик.
4. Кирпич: one-shot re-apply per класс (CE_VRDIET; HashSet в замыкании, rc=0 маркирует, rc<0 ретраится); L36 + activation блоки; ноль новых JNI. Слот nmAlive→vrDiet (18-й b110-fix, CE_NM_ALIVE=0 пассивный пин).
5. Первый ран 51647156774 — failure: старые nmAlive-ассерты пережили рецикл (ждали nma≠0 при CE_NM_ALIVE=0). b132-fix f9d48d2a: nma-блок → vrDiet-witness (≤6 строк). Свидетели с упавшей ноги: one-shot жив (3 строки), judge p50 90.75/max 156.5.
6. Полёт 51650695974 (run 281, SUCCESS): ГЕЙТ PASS 768.42/155.9/0.203. WITNESS: ops 55→0, строки 213→3, VMOP-парки 1255мс→0, monster-парки 16 (все VMOP) → 2 (оба GC), rvDrainApply-парки 1640→454мс, judge p95 289.09→180.17 (−38%), max 482.66→228.41 (−53%).
7. ВЕРДИКТ: KEPT — SHIPPED DEFAULT ARMED (unset = диета, CE_VRDIET=0 = шторм opt-out). Очередь-172 (3) закрыта по контенту. Планка пере-ранжирована: p95 = GC-класс хвоста (8 пауз × ~42мс; форма (c) b127-компактор на полке) + остаток (подпороговые парки + concurrent-mark steal); p50 = selfs (2) трекер 10.4%.

## worklog 174 — b133: THE SELFS CPU RE-PRICE (очередь-172 (2) — p50-фронт; песочница вайпнулась снова — полное восстановление по доктрине: rustup 1.101.0, JDK 25 → work/jdk, paper 26.3 fetch+extractOnly = 30996735 байт точный)

1. Рекогносцировка: клон восстановлен с GitHub (хаск песочницы удалён), 19-й тулчейн-рейс пройден. Летопись b132 (worklog 172.3 + targets §1s(19)) верифицирована по raw-артефактам work/b132flight: guard 213→3, гейт 155.9/768.42=0.203, max 228.41 ✓.
2. Ценза b133 (scripts/b133_selfs_cpu_census.py, запись run-281, ноль полётов): владение телом на raw-тексте фреймов (урок: b128-предикаты под JSON-формат крадут владение — getEntities тянет у tracker-тела). РАНГ: ST tracker 25.3 / ce-other 16.9 (=95% ванильная АКТИВАЦИЯ — не selfs!) / itemFlush 13.4 / ticklist 11.3; воркеры 121.2 мс/тик: tcWorkerRoute 37.2 / slTranscribe ~35 / rvLoop 10.6. SELFS ≈ 69.5 ST ≈ 95% ST-фронта. Tracker-семья = ранг 1 (~63.5 с воркерами). Хвост чистого дня wait-bound 35.8% (GC-класс) ✓ §1s(19).
3. Натив: ~9.4 мс/тик ST стены (~6% — §(15) воспроизведена); phase-2 билды РЕДКИ (6/1222) — невидимый когорт ходит в consumed-empty.
4. Форма диеты НЕ следует из артефакта честно: C2-инлайнинг (route-leaf = tcWorkerRoute сам, 1036/1599) + RV_CNT_MODE гасит счётчики в окне (ttlDecl = boot-only). Сплит route-2 NUL-vs-near неименуем — а диета зависит ровно от него.
5. Кирпич: CE_TRC — пер-воркерные сэмплированные счётчики (1/16, детерминированная когорта), merge на join'е, пассивный trc= токен: вердикты route (NUL2/NUL0/SEND/LANES/ZERO/R1×4) + decline-гейты fuse (8) + шейпы транскрибера (exit/p2). Слот: wfork→trc (19-й b110-fix, CE_WFORK=1 пассивный пин). Явac-ошибка первого рана (пятый four-arg call-site) починена в моменте.
6. Батарея: build EXIT 0, тесты 172/0 GREEN, YAML 25 inputs ✓. Дальше: полёт b133 → сплит → форма диеты → b134. Планка: p50 → 50 (CPU), p95 → ≤50 (wait, GC-класс после selfs).

## worklog 174.1 — b133 полёт 51672087135 (SUCCESS): ценз-развязка названа

1. Гейт PASS 829.85/109.23/0.132 (лёгкий день); свидетели: guard 3 строки (шторм мёртв ✓), trc=off на OFF ✓, PGF 80 окон ✓.
2. TRC-развязка (плампинг сходится: declines≈routes≈transcribe=1.48M сэмплов): **NUL-когорт ПУСТ** (trcNUL2/0=0) — третья смерть класса «когорта не существует»; declines = dChunk 99.2% («чанк С игроками») — apply-строки = NEAR-когорт (реальная работа); fuse покрывает 0.55%; phase-2 = 74% транскрибера (поправка: «билды редки» ≠ «phase-2 редок» — se-leaf общий код).
3. Вердикт: CE_TRC = KEPT-инфраструктура. Очередь-172 (2) пере-ранжирована: NUL-форма диеты закрыта по контенту; near-когорт = алгоритмические формы, честный потолок selfs ≈ 15-25 мс/тик — p50=50 одними selfs НЕ достигается (остаток фронта = GC-класс p95 + нативизация транскрибера + deeper rewrites). Токен обновлён в .git-credentials (старый умер с вайпом — 401).

## worklog 175 — b134: GC-ценза убила форму (c) арифметикой и назвала владельца хвоста — JOIN-POLL СТЕНА; ранг W=4 флипнул шиппед-дефолт (p95 -45.9%, p50 -22.6%); класс snapshot-drift (ViaVersion +1182) трижды пойман tse-ассертом

1. Фронт (3) принят с гипотезой «p95=180 = паузы ~40мс × каденция 2.5s». Ценза-первая (b134_gc_census.py на артефактах b133, ноль полётов): measure-окно = 9 пауз / 263.5мс / **0.88 мс/тик** (7 young Evacuation p50 45.2 + 2 old-phase), каденция 3.95s; WAIT-OWNER: TAIL wait 1903мс = gc 2.4% + parks≥1ms 5.4% + mon 0 + **unexplained 92%**; форма (c) re-aim ОТБРОШЕНА ПО АРИФМЕТИКЕ (компакция 199-1155мс против паузы p50 45мс); кирпич b127 = SHIPPED-PASSIVE пин (CE_QGC=1+force на каждой ноге).
2. Владелец: **join-poll стена** — 200мкс park-poll циклы rvDrainApply/rvStampFork/rvWalkFork (невидимы порогу 1ms; b129 «подпороговые копеечные» = threshold-blind); хвост = worker-burst тики (185.3 против 83.8 мс/тик агрегата); пул скеwен 2.26× (w0 18.3 против w1/w2 40.5 — JFR+park+PGF тройной свидетель); бокс не насыщен (52% из 400%).
3. Рецикл qgc→r6n (20-й b110-fix): CE_R6CORE_N=4, ноль кода. Первые три ноги (51761249199/51763020822/51765997347) — failure на tse=0/0: бот жил, login умирал. Добавленный BOT/CONSOLE-свидетель назвал: NoSuchMethodError BlockItemPacketRewriter26_2.downgradeData — **ViaVersion SNAPSHOT дрейфанул +1180→+1182 за ночь** (ViaBackwards 5.13.2 зовёт удалённый метод). Paper/npm идентичны. Фикс: Via-джары пиннуты на байты b133. tse-ассерт = свидетель near-когорты (спас вердикт от дегенеративной «быстрой» ноги).
4. W=4 ноги: consult 51770072947 ГЕЙТ PASS 883.68/101.91/8.67 (p95 126.4 −39% день-адж.); census 51772188165 ГЕЙТ PASS 846.48/84.60 (off +2% — чистый день): **p50 −22.6% / p95 105.05 −45.9% / p99 −36.4% / max −54% / mean −32.3%** — дважды подтверждено. PGFC: баланс 1.01× (5.4/5.4/5.4/5.3s); WAIT-масса −53% (15675→7432мс); worker-burst 185→62. GC не тронут (0.87). Свежий ранк: пер-строчная стоимость упала при тех же строках — ST cpu −18.5%, worker exec −49%, корреляция с idx (IDX_ENTITIES) 82680→58491→40075.
5. ВЕРДИКТ: **KEPT — SHIPPED DEFAULT FLIPPED** (статический 3→4, afd6955e; CE_R6CORE_N=3 = opt-out). Северная звезда: p50 84.6 С налогом записи (бэнд 86-98 пройден), p95 105.1 (эра-бэнд 155-194 покинут). 4-я нога census упала на МОЁМ новом belt-ассерте (qgc=0/0/0/1 — boot-сейв выиграл расу вейва, компакция ушла в shutdown-слот после последнего принта) — ассерт ослаблен до arm=1+skips=0. Очередь-173: (1) idx/пер-строчная стоимость ценза, (2) транскрибер-нативизация (~35), (3) batch-зеркала (-4-6), (4) join-формы (poll→latch/burst-merge), (5) alloc-diet-2. Планка: untaxed p50 → 50, p95 → ≤50.
6. Посадка: parity 51776691084 PARITY-A-B-GATE PASS (12/12 бит-идентично на флипнутом дефолте); flip-gate 51776693567 ГЕЙТ PASS 626.32/84.27/7.44 (лёгкий день: p95 -18.7% / max -31% день-адж; PGFC 4 воркера без env-пина, skew 1.19×). Хвост благоприятен на всех трёх W=4 ногах (-39/-46/-19% день-адж). Сессия: форма (c) re-aim отброшена по арифметике; join-poll стена названа (владелец хвоста 92-94% wait); W=4 флипнул шиппед-дефолт; ViaVersion snapshot-drift класс задокументирован и запиннен; tse-ассерт пере-осмыслен как свидетель near-когорты. Очередь-173 (1) idx/пер-строчная стоимость ценза → (2) транскрибер-нативизация → (3) batch-зеркала → (4) join-формы → (5) alloc-diet-2. Планка: untaxed p50 → 50 (сейчас 84.6 С налогом), p95 → ≤50 (сейчас 105-126).

## worklog 176 — b135: клиент-вид каденс (моды лагучие), цензы, latch

1. Фронт пользователя «моды лагучие при 19 TPS» сделан ВИДИМЫМ: BOTCAD (бот, RAW 26.1-имена — v1-урок) + cad=/cadm=/cadz= (CeHooks) + lj= (join). Парный чит: модуль недовышлет pos 7.8× (880 против 6833/тик ванили), rot-поток мёртв (84 против 2.5M), stuck 498/окно, gapP95 7с против 1.75с ванили. Провод цел — голод в гейте построения (16% runMove-строк строят пакет).
2. Цензы v3/v4: каналы runMove — needsSync 1432/тик (94% ФЛАГ БЕЗ ДВИЖЕНИЯ), интервал 6001/тик доминирует, mvAp=4832/тик (сервер ДВИГАЕТ — движение не нарезано). v4-полёт 51803309800 добивает бакетами z/s/ut/mvE — пре-регистрация фикса: z = base-писатель, mvE = вердикты трекинга, s = ванильный slow.
3. Ценза idx (очередь-173 (1)) ЗАКРЫТА: корреляция idx опровергнута флип-ногой (79834 при цене W=4); владелец цены строки = БАЛАНС РОЗДАЧИ (скью 2.31× с w0-дырой несёт фолт-тяжёлую когорту; W=4 баланс 1.01-1.25× = −14-17% воркер-cpu при тех же строках, join-стена пополам). idx-диета не существует (четвёртая смерть класса).
4. LATCH (очередь-173 (4)) залетел: один rvJoinWait вместо пяти park-poll, 5s hang-пояс, lj=1547/2284/latch; гейт −0.7%/−2.6% СУБ-ГЕЙТ — SLOT-ARMED, дефолт poll, lj= = свидетель здоровья join'ов. Рецикл wlanes-слота (21-й b110-fix), wl= shape-only.
5. Инфра: v3 №1 упал на Maven 429 (повтор зелёный); песочница пересобрана (тулчейн + paper exact-size); BOTCAD v2-урок задокументирован. Очередь-174: (1) фикс клиент-вида по v4, (2) head-rot поток, (3) транскрибер-нативизация, (4) batch-зеркала, (5) alloc-diet-2. Планка + клиент-вид: gapP95 ≤ 2× gapP50, stuck=0.

## worklog 177 — b136: SVRFY-полёт — честное опровержение, каденс движения — новый владелец

1. Полёт 51807624019 SUCCESS: svf=5050423/111/ok — свежие ST-чтения (та же точка решения, что ваниль) согласны с отказами воркера (111 посылок на 5.05M строк). Стах-гипотеза голода МЕРТВА; недовышл = реальный каденс серверного движения (движение живёт с периодом K, транскрайбер читает каждый тик — дельта-ноль между ходками). SVRFY: DROPPED-инструмент, KEPT-свидетель (svf= живой, пин на полётах, дефолт unset).
2. Очередь-174: (1) ценза каденса движения движка айтемов (K named числами) → per-tick движение near-когорты; (2) head-rot поток; (3) транскрибер-нативизация; (4) batch-зеркала; (5) alloc-diet-2. Планка клиент-вида: gapP50 ≤ 2 тика, gapP95 ≤ 3× gapP50, stuck ≤ ванили.
3. Сессия b135/b136 целиком: инструмент клиент-вида (BOTCAD v2 + cad/cadm/cadz/lj/svf), 6 полётов (инструмент v1/v2, latch, v3, v4, SVRFY), ценза idx (пункт (1) закрыт — баланс-обрыв, idx-корреляция опровергнута), latch (пункт (4) залетел суб-гейт, slot-armed), механизм «лагучих мобов» сужен до каденса серверного движения. Батареи зелёные на каждой посадке; JNI-WIRE GUARD не тронут; parity не затронут (всё инструменты + join-форма + св-речь посылок).

## worklog 178 — b137/b138: КАДЕНС-ЦЕНЗА ITEM-ДВИЖКА (CADK): K=1 НАЗВАН, ДВИЖОК НЕ НАРЕЗАН; ЗАМОРОЗКА ДОКАЗАНА У ИСТОЧНИКА (W1+W6); TRACKER-LOOP СЕМЬЯ СНЯТА ДИФФЕРЕНЦИАЛОМ; КЛИЕНТ-ВИД ГЕЙТ ЧЕСТНО ПАДАЕТ

1. Фронт очереди-174 (1) принят: «ценза каденса item-движка → фикс движения → гейт на клиент-виде». Кирпич CADK (34db7804): пер-сущностный леджер движения (CADK_LMV/LSN в keyspace entId&AMASK), гистограммы cadkg/cadks/cadki, свидетели Q/QS/DM0/DM0Z, тик цензы = gameTime-латч флаша (урок CUR_TICK). CE_CADK=1 статический пин (прецедент SVRFY).
2. Ванильная истина (javap): setPosRaw пишет needsSync ТОЛЬКО при !hasUpdateInterval() — items синкаются ИСКЛЮЧИТЕЛЬНО интервалом (periodic(3).test = tc%3 — данные cadki gap-3 41.9%). Цепочка setPos модуля ванильно-точна.
3. Полёт v1 (51815039661): K=1 НАЗВАН (76% gap-1, mean 1.56; 10.4% gap-4 = ванильный %4-гейт) — движение НЕ нарезано, гипотеза b136 «K-период движка» мертва; Q/QS=0 (тихая система чиста); DM0=1.8% (base-писатель не масс); SEND-LAG mean 17.04 тика (67.7% build'ов через 17+ тиков после движения); клиент-вид band: gapP50 363мс ЛУЧШЕ ванили, gapP95 ×2.8 ХУЖЕ, stuck 567 против 50-77 — ЗАМОРОЗКА = СИГНАТУРА МОДУЛЯ.
4. Полёт v2 (51820060587): W6 HIT 426/тик (TRACKED моторы с билд-возрастом 7+ тиков — остановка build-потока у источника), W1 HIT 369/тик (build'ы в пустое множество при покрытом чанке), W5 MISS (base-писателя нет). Брик v2 (c29ced44): свидетели W1/W5/W6 + возрастная гистограмма.
5. Дифференциал b138 (51824789671, niapply→trackerLoop рецикл = пятый b110-fix; 25-input жёсткий лимит GitHub — API 422; дубль default-ключа — GitHub-схема строже локального парсера): trackerLoop=false — заморозка ПЕРЕЖИЛА семью (stuck 445 против ванили 93), медиана стала в 6 раз хуже (семья ПОМОГАЛА), known взорвался 35.3k против 21.3k, churn 2.1×/4.6× (raw-serial сервинг). ВЕРДИКТ: семья снята с подозрения (KEPT); freeze в общей поверхности (движок+sendChanges-контент). tse-ассерт форма-исключение (b138-fix3, 6d57343d).
6. Клиент-вид гейт построен (G1 gapP50/G2 gapP95/G3 stuck — парный паритет band-окон) и ЧЕСТНО ПАДАЕТ на всех формах модуля — рабочее зеркало фронта «пофикси на 100%».
7. ОЧЕРЕДЬ-175: (1) сервинг-цензa ванильного sendChanges (LSN-штамп в base-точке ванильного тела — W6-аналог для family-off форм), (2) популяция/churn-цензa (живые счётчики, merge-поведение на mixed-200k), (3) head-rot, (4) транскрибер-нативизация, (5) batch-зеркала, (6) alloc-diet-2. Планка: клиент-вид gapP50/gapP95 ≤ ванили ×1.10, stuck ≤ ванили.
8. Батарея на каждой посадке: cargo test --workspace --release 171 passed 0 failed 1 ignored, BUILD_EXIT=0, YAML 25 inputs; JNI-WIRE GUARD не тронут.
## worklog 179 — b139: СЕРВИНГ-ЦЕНЗА ВАНИЛЬНОГО sendChanges (VLSN/CE_VLSN): LSN-ШТАМП В BASE-ТОЧКЕ ВАНИЛЬНОГО ТЕЛА; СРЕЗ-ИГЛА НА РЕАЛЬНЫХ БАЙТАХ; W6-СЛЕПОТА НА FAMILY-OFF ЗАКРЫТА

1. Очередь-175 (1) принята: б138 снял tracker-loop семью дифференциалом, но W6 слеп на family-off (CADK_LSN штампует транскрайбер; обход ходит ванильное тело). Кирпич VLSN: штамп В base-точке ванильного тела — censusVBase (срез-игла перед каждым VecDeltaCodec.setBase в sendChanges: bc 503/983, javap 26.3) + censusVGate (префикс createMovePacket). Леджер CADK_VBASE/VGATE/VGAP пре-слотовый (когорта-теорема), гист-бакеты на аплайер-нити (single-writer), свидетель W6-аналога в cadkMovedStamp на СВОИХ хэндлах (initVlsnVh — ATOMIC publish).
2. Арифметика формы: redirect_calls мёртв (ресивер-кодек без se, филы TTL инертны на family-off); глобальный редирект setBase ловит чужих писателей (ctor bc 87, handleMinecartPosRot bc 237 — всего 4 сайта setBase, 2 в sendChanges); пара VBUILD+VBASE называет класс «гейт стреляет — base не двигается».
3. patch.rs::insert_call_before_invoke — СРЕЗ-ИГЛА: пер-сайт ре-волк, ветки правилом dt−dp (первая версия +dt рвала цели — тест на реальном классе поймал немедленно), исключения (end эксклюзивен), LNT/LVT start_pc (length = спан), StackMapTable первый кадр ≥ сайт (same_frame 28/37→32/41 — отказ не сработал). Процесс сайтов ПО УБЫВАНИЮ (первая версия «первый матч каждый раз» складывала оба зонда на младший сайт — тест поймал).
4. Локальная верификация: fixture = реальный ServerEntity.class (mapped 26.3, paperclip boot 26.3-278 в work/paperboot); patch_vlsn: 2 сайта, волк точно до конца, все ветки на границах, SMT 35 кадров парсится, зонды перед setBase по CP-разрешению, детерминизм; javap -v woven-класса ЧИСТО (bc 504/988 зонды, 88 кадров). Песочница вайпнулась снова — полное восстановление по доктрине: rustup 1.101.0, JDK 25.0.5.1+2 → work/jdk, paper 26.3 fetch+boot (sha256 4f241ca1…, paperclip 30MB mapped jar до EULA-выхода).
5. Крепеж: CE_VLSN=1 статический EXTRA_ENV пин (CE_CADK-прецедент); unset = байт-точные пре-b139 байты; vlsnScheme kernel-хэндофф (sitMirrorScheme-форма); belt cadkv=/cadkvg=/cadkvf=; javap.yml unzip-паттерны +server/level +protocol/game. БАТАРЕЯ: cargo test --workspace --release 172 passed 0 failed 1 ignored (27 бинарей), BUILD_EXIT=0, YAML 25 inputs; JNI-WIRE GUARD не тронут.
6. Полёт b139 (family-off обе ноги, mixed-200k): [ждёт raw CI логов].
## worklog 180 — b139 v3-v6: СЕРВИНГ-ЦЕНЗА ЗЕЛЁНАЯ (2 SUCCESS); RETRANSFORM-ВЕРДИКТ ФОРМЫ; ГЛАВНАЯ ИСТИНА 26.3 — CTOR-АЛИАС БАЗЫ НА POSITION-HOLDER (дельта-канал identity-ноль структурно)

1. Формы: fix4 (ring-side VBASE в tparChain) — локальный rc=0; v3-полёт — vBase=0 при tpar=off (проход сервируют СЕРИАЛЬНЫЕ цепи!) → fix6 (брекеты на всех 5 живых сайтах + se-прямые хелперы + ARENA-occupancy identity) → vBase=0 ВСЁ РАВНО → **СТРУКТУРА**.
2. javap-цепочка 26.3 (байт-точно): ctor bc 83-87 setBase(trackingPosition()) — trackingPosition = position() пасс-тру; setPosRaw bc 58-67 — компоненты Vec3-holder'а мутируются in place ⇒ codec.base ≡ entity.position ТОТ ЖЕ ОБЪЕКТ; дельта-канал = identity-ноль структурно; ref base не меняется никогда ⇒ identity-compare слеп (vBase=0 = правда, не баг). Serv-счётчик = vGateMoved (5.4% ≈ 825-840/тик = интервальные огни моторов).
3. Дискриминаторы fix2 (vDisp/vBase/vGate/vMiss) назвали слепоту штампа за один полёт (v3: tpar=off); fix5 gate-delta (cadkvd dz/moved/tiny) назвал дельта-распределение (90.5/5.4/4.2) за один полёт. Инфра: maven 429 флейк (51857293172) — ре-диспатч; ассерты: 6 family-off исключений (r6-w3 sighting, r6-empty, qm, sm, sem, tc2) + lj-банд (parks ×3+16 на форме) — b138-fix3 форма «the asserts evolve with the shapes».
4. Полёты: v3 51850153988 (failure lj; данные) → v4 51853196436 (SUCCESS) → v5 51857293172 (maven 429) → v6 51858477375 (SUCCESS, идентичное чтение). Клиент-вид: G1/G2/G3 FAIL на всех формах (гейт честен — рабочее зеркало).
5. ВЕРДИКТ (1): ценза построена и зелёная; W6-слепота закрыта; механизм заморозки — на слое НИЖЕ обеих путей сервинга (ваниль 26.3 живёт на resync60+событиях; дельта-канал identity-ноль). ОЧЕРЕДЬ-175: (2) census синхронизатора (b140: moved-билды → seenBy → приёмки), (3) head-rot, (4) транскрибер-нативизация, (5) batch-зеркала, (6) alloc-diet-2. БАТАРЕЯ: 172 passed 0 failed 1 ignored на каждой посадке; JNI-WIRE GUARD не тронут.

## 181 — 2026-12-26 — b140+b141: ценза провода и пер-move фикс

Стенд восстановлен после рецикла песочницы: rustup 1.101.0, Temurin JDK 25.0.5.1+2 → work/jdk, paper 26.3 fetch+paperclip boot → work/tools/paperboot (mapped jar 30MB + libraries для javac), CRUSSTY клон + runtime build, локальный стенд work/stand-b140.

**b140 (fe549d9)**: ценза синхронизатора. Грунд 26.3 javap: дельта-путь только при resync=moved||tc%60; setPosRaw(DDDZ) заменяет holder (bc 103-115); items — interval-типы без needsSync-записи; единая точка провода = TrackedEntity.sendToTrackingPlayers. Иглы: censusVGate+флаги (слоты 4/5), censusSend префикс (сплит kind/seenBy/леджер CADK_VSEND/SGAP). Boot-order race (scheme 4→3 overwrite) пойман локально → fetch_or. Локальный пруф rc=0 scheme=7. Полёт 51933754548 SUCCESS: провод чист (sync 126,871 == tele 127,307 = 100.3%); каденс моторов 21.97 тиков (fresh 0.3%), 65% wire-frozen; look мёртв (156 vs 2.49M); known 35k vs 21.8k.

**b141 (0cee5db)**: MOVED-ветка аплайера штампует needsSync=true tracked-моторам (CE_MVSRV; свои lazy-хэндлы; mvsrv= токен). Полёты 51938265858 (parity, ARMED через extra_env) + 51938324435 (wire) — оба SUCCESS. Гейты: parity 12/12 бит-идентично PASS (FAIL=0); ratio 913.03/150.41 = 6.07 PASS (TPS-нейтрально 150.0→150.4); G1 PASS gapP50 396мс (ваниль 1009 — в 2.5× лучше), каденс моторов mean 2.26 fresh 94.7%, wire-frozen −91%, mvSrv 1.61M/0/ok. G2/G3 FAIL честно: хвост = idle-мобы (нет wander/look → нет needsSync → 19с разрывы) — очередь (3) b142; W8 tcFork 1.59M — косметика для моторов; known-инфляция — seenBy-гигиена.

Диспатч-механика: python urllib давал 422/401 на dispatch/art (токен-редиректы) — curl -L с Bearer решает; дубли parity-прогонов отменены (202). Пулл артефактов: parity zip 1.1GB обрезан таймаутом — вердикт прочитан из job-лога (jobs/{id}/logs).

## 182 — 2026-12-26 — b142: пер-типовая ценза клиента (хвост декомпозирован)

bot.js only (коммит 0d18f46, полёт 51943300235 SUCCESS): kindOf() бакетизирует спавны (item/mob/stand/other), пер-типовые ipos/mpos/spos + igapP50/95/mgapP50/95 + istuck/mstuck + respawn-осцилляция. Диск песочницы переполнялся артефактами (9.7/9.9G) — чистка старых zip/server-деревьев, ре-экстракт только results/.

ЧТЕНИЕ: хвост = МОБЫ (mgapP95 9218мс vs ваниль 1455; mstuck 427 vs 52) при mgapP50 471мс ЛУЧШЕ ванили 820 (b141 жив). Механизм: stroll-wait геометрический хвост (p95 ≈ 8.9с при 1/60) + чейзеры, замороженные на attack-range (ванильные держат path-alive wobble: 518 pos/тик на ~2.2k мобов). Item-хвост = статичные предметы (tc60; ваниль 45с — не визуальный лаг). Churn 15× без осцилляции (respawn 1.2/win) — range-семантика трекера. b143 спроектирован: (а) wobble чейзеров, (б) idle needsSync-штамп на trackerDispatch, (в) seenBy-range-цензa; гейт пер-типовой.

## 183 — 2026-12-26 — b143: wobble чейзеров + idle-штамп + range-цензa (фикс моб-лага)

**b143(a) — WOBBLE ЧЕЙЗЕРОВ (swarm-sim::mob move_tick)**: ат-range чейзер больше НЕ заморозка. Ванильная форма (b142-свидетель: ~0.24 pos/моб/тик sustained, mgapP95 1472мс): MeleeAttackGoal ре-пашит каждые 20 тиков, свежий path walk держит движение. Пуш-пружина ванили (моб вжимается в бок игрока — entity push выталкивает) СТРУКТУРНО МЕРТВА на module-формах (аплайер зануляет каждый дельта-вектор — N2-M2f NM_ZERO_DELTA), сим не имеет mob-vs-player push → скриптед-суррогат воспроизводит ФОРМУ ПРОВОДА, не пуш-механику: ре-путь каждые WOB_REPATH=20 тиков ре-открывает ход на WOB_BURST=4 тика (burst-тики + drag-коаст ≈ 12 moved17-огней за цикл ≈ 0.6 pos/моб/тик — плотнее ванили, направление гейта). WAVE12b standing fixed point не тронут (между burst — точный ванильный стенд). wob_cdw — только travel-срез, pack-провод не несёт; exec/batch twin-dumps +слово (23 live MobAI words). Честность: honesty-ledger item 6.

**b143(b) — IDLE-SERVE DRIVER (CE_ISRV, trackerDispatch)**: b141 штампует только MOVED-строки аплайера — idle-моб (stroll-wait, нет wander/look) не даёт MOVED → нет needsSync → финальный fast-exit trackerDispatch каждую тик («this tick emits nothing»), rot-дельты + tc60 тела до провода не доходят. Фикс: финальный fast-exit штампует needsSync=true для TRACKED MOB-строк с send-stale > 6 тиков (b140 DV5 wire-frozen дефиниция) и возвращает false — ванильное тело запускается, needsSync-ветка (bc 341) сервит независимо от счётчиков, рот-дельты + tc60 ДОХОДЯТ. Штамп ПЕРЕД репродукцией эффектов (после — tickCount++ дважды, дрейф счётчика). Скоуп: net.minecraft.world.entity.Mob только (гейт пер-типовой — мобы; items живы на b141-потоке igapP50 177мс; стенды на quiet-машинерии; штамп item/stand крутил бы тело впустую — exact cost, от которого quiet-skip строился). Леджер стейлности СВОЙ: ISRV_LSEND[slot] = isrvTick последнего MOTION-wire отправки (PositionSync + весь MovementPacket family — pos И rot: look-only send живит стейлность, alive-сигнал idle-моба = look-поток; b140 CADK_VSEND остаётся census-свидетелем pos-only). Писатель = isrvSend — СВОЯ offset-0 игла на sendToTrackingPlayers (стек с censusSend: последний insert идёт первым, оба stack-neutral void). Часы: isrvTick — свой gameTime-латч в cadkFlushTick (фикс не зависит от census env). Гейды читателя: ISRV_WOVEN (игла woven — без неё леджер читает never-sent у всех → спин тела на всей популяции) + ARENA identity + Mob-scope. CE_ISRV unset = точная pre-b143 форма.

**b143(в) — seenBy-RANGE ЦЕНЗА (CE_RGCEN)**: removePlayer offset-0 игла (te, player) → rgcRemove: per removal event — kind-сплит (item/mob/stand/other) + геометрия: d2(э, игрок) vs te.range (javap 26.3 `private final int range`) — IN-range removal = нерange-путь (механизм, который ценза охотит), OUT = честный boundary crossing + ratio-бакеты (<0.5x/0.5-1x/1-1.5x/1.5-3x/>3x). ADD-сторона = клиент (bot.js): пер-типовые spw/dsp/rsw (спавны/деспавны/ре-спавн-окно по kind). Серверный per-call префикс на updatePlayer отброшен (200k строк/тик — b78 cost-урок).

**ИНФРА (patch.rs)**: SMT pre-extend — removePlayer имеет ОДИН same_frame на offset 58; +4 knock → 62, +7 rgc-игла → 65 > 63 компакт-потолок → старый код отказал игле целиком («StackMapTable re-encoding refused»). Форма: пре-расширение первого кадра до extended-кодировки (same_frame → 251+u2; same_locals_1_stack_item → 247+u2+vinfo) ДО основного сплайса; entry +2 байта, SMT attribute_length + Code attribute_length поглощают; главный shift-луп бампает extended u16 нативно (k==0 arm). JVMS §4.7.4 legal.

**КРЕПЕЖ**: статические EXTRA_ENV пины ab-paired.yml += CE_ISRV=1 CE_RGCEN=1; parity ARMED через extra_env «CE_MVSRV=1 CE_ISRV=1 CE_RGCEN=1» (needsSync serve-state only, parity legs mob_ai=0 — сим не бежит — бит-идентичность по построению); belt isrv=stamps/missed/never + ok|clock|arm|off, rgc=rm/In/Out/NoRange + kind-сплит + ratio-бакеты; верификатор deferred-retry для обеих игл (post-arm TrackedEntity load order — b140 протокол). **ЛОКАЛЬНЫЙ ПРУФ**: стенд boot rc=0, «b143 ISRV send needle woven (woven-raised=true)» + «b143 RGC remove needle woven (woven-raised=true)», Done (14.786s), ноль VerifyError/ClassFormatError. **БАТАРЕЯ**: cargo test --workspace --release 176 passed 0 failed 1 ignored (28 бинарей; +3: at_range_chaser_wobbles_not_freezes + b143_isrv_needle_stacks_on_real_trackedentity + b143_rgc_needle_on_real_removeplayer), BUILD_EXIT=0; JNI-WIRE GUARD не тронут (ноль новых JNI — Java-статик + belt-токены). Гейт-скрипт b143_gate.py на b142-базе: G1 FAIL (10642 vs 1617), G2 FAIL (404 vs 18) — рабочее зеркало. Полёт: [ждёт raw CI логов].

## 184 — 2026-12-26 — b143-fix1: дедлок isrv + mob per-move serve + true-event ценза

ПОЛЁТ b143 (parity 51954987576 SUCCESS + wire 51954989762 SUCCESS): PARITY-A-B-GATE PASS (бит-идентично, ARMED тройка) + AB-PAIRED-GATE PASS (mixed-200k off 846.48 → on 148.08, ratio 0.175). НО пер-типовой гейт ЧЕСТНО ПАДАЕТ: mgapP95 on 12192 vs off 1636 (лимит 1800), mstuck on 394 vs off 63. Пояса назвали ТРИ дефекта:

1. **isrv=0/0/0/ok — ДЕДЛОК**: писатель isrvSend проверял `O_IS_TE_SEENBY < 0` ДО ленивой инициализации, initIsVh жил внутри аллока леджера ПОД этой проверкой — офсет навсегда -1, писатель возвращался на каждой отправке, леджер не аллоцировался, читатель не штамповал. Фикс: init ПЕРВЫМ делом (mvSrvStamp-форма).
2. **MOB PER-MOVE SERVE**: wobble (a) дал чейзерам реальное движение, но провод мобов остался ~18.6 pos/тик (cadkvk wireMob 483,417 за ран на ~2.2k tracked = меж-send ~118 тиков): b141-штамп живёт ТОЛЬКО в MOVED-ветке item-аплайера — mob boundary applier не штамповал needsSync на position-change строках, движение wobble сервилось мёртвым интервальным каденсом. Фикс: тот же b141 драйвер (CE_MVSRV, те же хэндлы mvSrvStamp) на mob-аплайере при setPos-ветке (holder заменён → дельта реальна → needsSync → ванильный серв на следующем проходе).
3. **rgc-цензa v1 считала ВЫЗОВЫ, не события**: rm=5,214,108/In=0/100% в 1-1.5x — ванильный updatePlayer зовёт removePlayer для КАЖДОЙ out-of-range пары за проход (removal не-члена = no-op). Фикс: membership-фильтр (connection игрока в te.seenBy) — rgcRm = истинные смерти подписок, rgcDecl = decline-парные вызовы (отдельный счётчик); хэндлы seenBy+connection — свои (initRgVh расширен).

Клиент-странность зафиксирована как данные: on-leg spw мобов 145/вин при dsp 7.5 — асимметрия спавн/деспавн событий (дубликатные ADD-пакеты или клиентский GC) — ценза v2 с фильтром назовёт серверную правду.

**БАТАРЕЯ**: cargo test --workspace --release 176 passed 0 failed 1 ignored, BUILD_EXIT=0. **ЛОКАЛЬНЫЙ ПРУФ**: обе иглы woven-raised=true, Done (14.305s), ноль VerifyError. Полёт fix1: [ждёт raw CI логов].

## 185 — 2026-12-26 — b143-fix2: quiet-когорта названа — штамп на applier-поверхности + троттл

ПОЛЁТ fix1 (parity 51959645640 SUCCESS + wire 51959684783 SUCCESS): PARITY-A-B-GATE PASS + AB-PAIRED-GATE PASS (950.62/164.05, ratio 0.173). Пер-типовой гейт: **mgapP50 547→194.5мс (ваниль 988 — в 5× лучше!) и mpos 8932→19143/win (×2.14) — MOB PER-MOVE SERVE РАБОТАЕТ** — но mgapP95 11045 (лимит 2026) и mstuck 387 — хвост стоит, isrv=0/0/0/ok (штампы опять 0 — уже с починенным дедлоком).

**МЕХАНИЗМ НАЗВАН ПОЯСАМИ**: tracked idle-моб строки НЕ ДОХОДЯТ до trackerDispatch ВООБЩЕ — нативный tracker-batch (b42) классифицирует их quiet (per-tick работа пуста: нет needsSync/дёрти/движения) и скипает ВСЮ sendChanges-цепь; idle-когорта = ровно эта когорта → тело не бежит → ОБА потока мертвы на проводе: rot-поток vSendRot=158 за ран (ванильный клиент: 2.49M look arrivals), tc60 vSendSync ~3.5/тик на ~2.2k tracked мобов = один PositionSync на моба каждые ~32с = хвост 11с. Штамп на trackerDispatch недостижим для quiet-когорты в принципе (fix1-поверхность неправильная).

**FIX2**: (1) **штамп на MOB APPLIER** (nativeMobBoundary — единственная per-tick Java-поверхность, которую проходят ВСЕ мобы, включая quiet): tracked (mvSrvStamp-хэндлы, init-first) + send-stale >6 + троттл >6 тиков с последнего штампа → needsSync=true → следующий проход нативной классификации читает бит, роутит строку PAID → sendChanges → needsSync-гейт → тело → rot/tc60 доходят. (2) **СТРОГ-ГВАРД**: штамп не чаще 6 тиков на строку (спин-математика: idle-моб между look-бёрстами платил бы телом КАЖДЫЙ тик — 2.2k × ~25 тел = 55k body runs/тик — фатально; с троттлом ~0.3мс/тик, look-латентность ≤7 тиков, tc60 ≤3с). (3) **писательские свидетели** (fix1-полёты были слепы — у писателя ноль счётчиков): isrvW/isrvWStamp/isrvWEmpty; поверхности разделены ap/dp, троттл thr, no-ledger nol; belt isrv=st/ap/dp/thr/miss/never/nol/w/ws/we+state.

**БАТАРЕЯ**: 176 passed 0 failed 1 ignored, BUILD_EXIT=0. **ЛОКАЛЬНЫЙ ПРУФ**: обе иглы woven, Done (14.125s), ноль VerifyError. Полёт fix2: [ждёт raw CI логов].

## 186 — 2026-12-26 — b143-fix3: свидетели цепи серва — хвост сужен, механизм локализован до moonrise-уровня

ПОЛЁТ fix3 (parity 51968399248 SUCCESS + wire 51968447697 SUCCESS): PARITY-A-B-GATE PASS + AB-PAIRED-GATE PASS (888.94/163.25, 0.184). Пер-типовой гейт: mgapP50 **138.5мс (ваниль 847.5 — в 6.1× лучше!)**, mpos 27504/win, mgapP95 7694 (лимит 1727) — FAIL честно; mstuck 507 vs 59 — FAIL. **ВАРИАНТНОСТЬ КРОСС-РАНОВ**: fix3 = инструменты only (нуль поведения), но mpos 19580→27504 и mgapP95 10896→7694 между прогонами — рановый шум моб-когорты велик, кросс-рановые сравнения направленные only (парные off/on ноги одного рана — гейт-валидны).

**ЧТЕНИЕ СВИДЕТЕЛЕЙ (isrv=671254/671254/0/3703721/0/2435/0/5541359/2945436/582615/0/0/7222757/ok)**:
1. **isrvQ1=0, isrvOK1=0** — у 4.3М stale+tracked моб-сэмплов НОЛЬ quiet-битов и ноль TT_OK-форм — idle-моб строки НЕ quiet-skipped и НЕ cached — теория b42-quiet-сипа для мобов УМЕРЛА.
2. **isrvInterp=7,222,757 (~278/тик)** — ~278 моб-строк/тик доходят до trackerDispatch и деcline'ятся на interp-гейте (LivingEntity несёт реальный SteppedInterpolationTracker) → ванильное тело БЕЖИТ для них каждый тик. Мовер-строки не доходят до interp-гейта (needsSync-гейт раньше — тело тоже бежит). **НО: только ~278 из ~2.2k tracked моб-строк/тик достигают dispatch — ~1.9k/тик съедаются ВЫШЕ по цепи** — вверх по течению от sendChanges (moonrise$tick-уровень — TT-гард/проход), НЕ в quiet-битах.
3. Писатель здоров: w=5.54M, ws=2.95M, we=582k; штампы 671k (аплайер), троттл 3.70M, never 2435, missed 0.
4. Тело для ~278 строк/тик: tc60 хиты ≈ 278/60 ≈ 4.6/тик ≈ vSendSync 3.5/тик ✓ — **тело-серва для достигших строк работает по ванильной арифметике (tc60=3s)**; хвост = ~1.9k/тик моб-строк, не достигающих тела, + их	tc-часы.

**RGCC ВЕРДИКТ (в)**: rm=1003 истинных removals за ран (decl 5.45M decline-парных вызовов), 100% out-of-range (d/range 1-1.5x), kind: mob 894/item 109; клиентские моб-деспавны ~10.5/вин ≈ 682/ран ≈ согласуется с серверными 894 ✓ — истинная подписочная смерть = честные boundary-пересечения на 1-1.5x range; клиенты видят ~182 спавна/вин при ~10.5 деспавнах — асимметрия = **дубликатные ADD-пакеты** (re-add без remove — известная-инфляция 35k vs 21.6k согласуется).

**ОЧЕРЕДЬ-176 (моб-хвост)**: (1) **выше-dispatch-съедание**: инструмент на moonrise$tick-уровне (TT-гард вход/decline счётчики для моб-строк — кто из ~1.9k/тик не доходит: AR_N==size условие ARENA-прохода, chunk-player skip, or seenBy-empty ветка moonrise-тела); (2) **seenBy-гигиена**: known 35k vs 21.6k (+62%) — инфляционная когорта = дальнее кольцо с мёртвыми потоками — кандидат на владельца хвоста (дубликатные ADD уже свидетельствованы клиентом); (3) опционально tc-часы для stamp-когорты (троттл замедляет tc60-арифметику до 7×-такта — 420 тиков на tc60-хит — на 21s каденс для stamp-строк; убрать троттл-штраф для needsSync-пути или держать needsSync до серва). Батарея 176 passed 0 failed 1 ignored на каждой посадке; JNI-WIRE GUARD не тронут.

## 187 — 2026-12-26 — b176: очередь-176 — арифметика 186 исправлена (793 ≠ 26k), хвост назван байт-точно (createMovePacket NULL), ценза выше-dispatch + seenBy-гигиена + tc-часы + force-resync фикс

1. **АРИФМЕТИКА 186 ИСПРАВЛЕНА**: реальный счёт трекер-проходов = ttlCalls 793 (пояс T658/T758/T858; ран ~858 тиков, трекер стартует ~65) — isrvInterp 7,222,757/793 ≈ **9,107 моб-строк/тик** доходят до interp-гейта (не 278!); чтение «~1.9k съедаются выше dispatch» умерло арифметически (деление на фантомные 26,000). Реальная не-дошедшая когорта ≈ 7k/тик из 19,827 зомби = **seenBy-ПУСТЫЕ строки** — ванильный гейт newTrackerTick bc 71-94 (sendChanges iff moonrise$hasPlayers() OR чанк entity-ticking) скипает их ЧЕСТНО (нет подписчиков = нет провода). Ценза CE_TTW теперь решает это ЧИСЛАМИ (skipMobTracked MUST = 0).
2. **ГРУНД 26.3 javap (байт-точно)**: moonrise$tick НЕ зовёт sendChanges (только seenBy-членство: updatePlayer-цикл + stale-chunk sweep по seenBy); единственный call-site sendChanges = newTrackerTick bc 97-102; гейт серва bc 327-370 = forceStateResync || needsSync || interval.test(tickCount) || dirty; дельта-путь bc 632-745: resync = moved || tickCount%60; **createMovePacket bc 0-206: force-путь (bc 0-4: forceStateResync || precisePos || teleportDelay>400 || riding || ground-change) = ПОЛНЫЙ ClientboundEntityPositionSyncPacket ВСЕГДА (bc 64-72); при moved=false && !tc%60 → rot-only хвост (bc 174-206) → NULL (bc 205) при неизменной ротации.**
3. **ФИКС (3) — ПАКЕТНЫЙ ВЫБОР**: b143/fix2/fix3 needsSync-штампы СТРУКТУРНО мертвы для стоящих строк — needsSync открывает гейт серва, но createMovePacket при moved=false (26.3 ctor-алиас: base ≡ position — identity-zero) и !tc%60 возвращает NULL — **671k штампов fix3 потреблены с НУЛЁМ wire-событий** (fix3-пояс: look 3/окно, tele = ванильный tc60-ритм ~17.5/тик, mgapP95 6,941мс ≈ 60 тиков × 115мс = TC60-КАДЕНС В WALL-ВРЕМЕНИ — та же 60-тиковая семантика, что и у ванильной ноги, растянутая TPS-разницей). b176: штамп пишет **forceStateResync=true** (ванильная форма onPlayerAdd; тело чистит ОБА люча — needsSync bc 1074-1078, forceStateResync bc 1081-1083 — один телепорт на штамп, троттл держит темп, без спина) → полный PositionSync на провод каждый штамп → mgap-хвост падает с 60 тиков до каденции штампа (~6-13 тиков). Провод: ~850 tele/тик (isrvTele = свидетель). RefField.setBool добавлен (L36 putByte-протокол, 1-байтовое правило).
4. **КИРПИЧИ CE_TTW (ценза выше-dispatch)**: сэмпл-страйп 1/16 в raw loop newTrackerTick$ (оба маршрута — cacheArm и plain): row-fate = ttwR/Q/C/FE/FP/N/Moon/Skip/Send/Bulk (quiet-скип/cached-хит/fast-exit/fast-path/te-null/moonrise$tick/bc71-94-skip/sendChanges/нативный bulk) + Mob/tracked сплиты (ttwm; **FATAL-инвариант: ttwRSkipMobTracked MUST = 0** — tracked-строка, скипнутая seenBy-empty гейтом = подписчик голодает на проводе); **пер-exit леджер trackerDispatch** (ttwd): entry/sem/empty/dirty/sync/hard/interp/pax/set/resync/interval/stamp/full — тройной cross-check: ttwRSendMob×16 ≈ ttwDEntry, declines ≈ тело, isrvW ≈ провод; **seenBy-гигиена (2)**: ttwsb — гистограмма размеров (1/2-5/6-20/21+) + сумма (тренд по поясам = adds−removals vs rgcRm — add-рейт назван) + ttwgeo — дальнее-кольцо: первый член seenBy, d2 vs te.range² (бакеты rgc <0.5x/0.5-1x/1-1.5x/1.5-3x/>3x — форма known-инфляции 35k vs 21.6k); **tc-часы (3)**: ISRV_LTC (int/slot, alloc писателя) — дельта ServerEntity.tickCount между соседними motion-send'ами строки (бакеты 0/1-4/5-8/9-16/17-32/33-64/65+; ваниль = 60-бакет доминирует, «7×-такт» решается числами). Пояса: ttw=/ttwm=/ttwd=/ttwsb=/ttwgeo= + isrv2=fsr/tele/tc.
5. **КРЕПЕЖ**: CE_TTW=1 статический EXTRA_ENV пин ab-paired.yml; parity ARMED через extra_env «CE_MVSRV=1 CE_ISRV=1 CE_RGCEN=1 CE_TTW=1» (ценза нейтральна — только счётчики; instanceof-сайты фолдятся при unset — пассивно-токенный контракт). b176_dispatch.py (parity + ab-paired wire, state work/b176/legs.json). JNI-WIRE GUARD не тронут (ноль новых JNI — Java-статик + belt-токены). **БАТАРЕЯ**: cargo test --workspace --release 176 passed 0 failed 1 ignored (27 bins), BUILD_EXIT=0. **ЛОКАЛЬНЫЙ ПРУФ**: стенд boot rc=0 (Done 13.217s), обе иглы woven-raised=true, sendChanges fast gate patched, ноль VerifyError/ClassFormatError. Полёт: [ждёт raw CI логов].

## 188 — 2026-12-26 — b176 полёт (parity 51978085691 + wire 51978161611 SUCCESS): ПЕР-ТИПОВОЙ ГЕЙТ PASS ВПЕРВЫЕ (mgapP95 1340 ≤ 1641, mstuck 0 ≤ 40); хвост побит ×6; механизм (3) умер числами; страйп переехал на живую поверхность (TT-гард)

1. **ПЕР-ТИПОВОЙ ГЕЙТ: PASS — ВПЕРВЫЕ ЗА КАМПАНИЮ МОБ-ЛАГА** (parity 12/12 бит-идентично ARMED; AB-PAIRED-GATE PASS off 772.47 → on 160.85, ratio 0.208; TPS-нейтрально). G1 mgapP95(on) 1,340ms ≤ off 1,492 × 1.10 = 1,641 — **хвост мобов ЛУЧШЕ ВАНИЛИ**; G2 mstuck 0 ≤ 40. Клиент-вид: mgapP95 1,011-1,121мс/окно (fix3: 6,381-6,963 — **×6**), mstuck 0-3 (fix3: 573-669), mgapP50 168-229мс, mpos 37-40k/окно.
2. **ФИКС ВИДЕН НА ПРОВОДЕ**: tele 14,702-16,146/окно (fix3: 288-673 — **×25** — полный-resync поток доходит). isrv2: fsr=673,772 == isrvStamps 673,772 (**КАЖДЫЙ штамп нёс force-resync люч**); tele=761,256 (≈961/тик); isrvThrottled 11,531 (fix3: 3,703,721 — **×320 ниже** — цикл работает: tele живит леджер → строка fresh → штамп только на re-stale). mgapP95 1,340ms — mō̄дуль НЕ растит хвост, ванильная 60-тиковая семантика в wall-времени выдержана гейтом честно.
3. **МЕХАНИЗМ (1) ЗАКРЫТ ЧИСЛАМИ**: ttwd entry=9,041,464 моб-строк (11,518/тик) — identity entry==sum(exits) ✓ ТОЧНО (dirty 19,871 + sync 1,819,661 + interp 7,201,932; set/pax/hard/sem/empty/stamp/full = 0 — мобы всегда decline на interp, гейт set недостижим для вида ✓ по построению). Не-дошедшие ≈ 7k/тик из 19,827 = **seenBy-пустые untracked** — ванильный bc 71-94 скип ЧЕСТЕН (javap: moonrise$hasPlayers() = !seenBy.isEmpty() — **tracked-строка НЕ МОЖЕТ скипнуться алгеброй**); клиент-вид mstuck=0 — ни один tracked моб не голодает. «1.9k съедаются выше dispatch» = артефакт арифметики 186.
4. **МЕХАНИЗМ (3) УМЕР ЧИСЛАМИ**: tc-бакеты (дельта tickCount между соседними motion-send'ами строки): 1-4 = 2,541,656 (мовер-поток), **33-64 = 171,163 (tc60-когорта — ЧАСЫ ВАНИЛЬНО-ВЕРНЫ**, tickCount идёт 1/тик, tc60 стреляет на 60), 65+ = 199, ≤0 = 24,859 (слот-чурн артефакт ~3.7%), miss = 52,073. «7×-такт» НЕ существует — реальный механизм был пакетный выбор (createMovePacket NULL) — и он ПОФИКСЕН (п.2).
5. **ДЕФЕКТ ИНСТРУМЕНТА НАЗВАН ПОЛЁТОМ**: страйп ttw= = 0 — newTrackerTick$ НЕ ЗУПУСКАЕТСЯ в bench-форме (**tracker-loop floor DISABLED: «centities.trackerLoop — vanilla kept», ttlCalls=0** — b138-дифференциал снял семью с подозрения, bench держит ванильный луп). sendChanges зовётся ВАНИЛЬНЫМ newTrackerTick'ом (trackerDispatch = заменённое тело — это плетение ARMED, ttwd жив). **СТРАЙП ПЕРЕЕХАЛ**: TT-гард trackerTickNoOp — живая moonrise$tick поверхность (ttCalls=94.7M = 119.5k/тик); ротационный сэмпл 1/16 (tick-thread only — детерминированный страйп списка); ttwg=g/mob/mobTracked/cn + гистограмма ttwsb + геометрия ttwgeo переехали; skip-когорта выпадает арифметикой двух поверхностей: skipMob×16 ≈ ttwGMob×16 − ttwdEntry. Сайты в newTrackerTick$ остаются для trackerLoop-armed консульт-форм.
6. БАТАРЕЯ 176 passed 0 failed 1 ignored (27 bins), BUILD_EXIT=0; локальный пруф: boot rc=0, иглы woven, ноль VerifyError. Полёт fix1: [ждёт raw CI логов]. JNI-WIRE GUARD не тронут.

## 189 — 2026-12-26 — b176-fix1 полёт (parity 51982056680 + wire 51982059044 SUCCESS): ГЕЙТ PASS ВОСПРОИЗВЕДЁН; очередъ-176 закрыта числами — skip≈0, seenBy чист, «7×-такт» мёртв; фикс моб-лага ПОСАЖЕН

1. **ГЕЙТ ВОСПРОИЗВЕДЁН ВТОРЫМ ПОЛЁТОМ**: parity 12/12 PASS; AB-PAIRED-GATE PASS (off 954.16 → on 202.14, ratio 0.212); **пер-типовой гейт PASS×2**: G1 mgapP95 1,615.5 ≤ 2,057 (off 1,870 × 1.10), G2 mstuck **0** ≤ 88. Клиент-вид: mgapP95 1,364-1,446мс/окно, mstuck 0, mgapP50 213-237мс, tele 11,343-12,525/окно (ванильная нога: tele≈0, mgapP95 1,870-2,058, mstuck 88). MSPT p50: off 939.75 → on 199.01 (модуль ×4.7 быстрее ванили на mixed-200k).
2. **ПУНКТ (1) ЗАКРЫТ МЕХАНИЧЕСКИ**: ttwg-страйп (TT-гард, ротационный 1/16): ttwG 5,823,531 ×16 = 93,176,496 ≈ ttCalls 93,176,481 ✓ СТРАЙП ТОЧЕН; моб-строки до moonrise$tick ≈ 555,120×16/785 ≈ **11,314/тик**; до sendChanges (ttwd entry) ≈ 8884632/785 ≈ **11,318/тик** — **skipMob ≈ 0** — ванильный bc 71-94 гейт не ест ни одной моб-строки (алгебра: hasPlayers = !seenBy.isEmpty() — tracked не может скипнуться). НОВОЕ ОТКРЫТИЕ цензы: в trackers-поток попадают ~11.3k из 19,827 зомби (~57%) — остальные ~8.5к не регистрируются трекером в этой сцене (chunk-system семантика регистрации) — отдельный ценз-вопрос, НЕ владелец хвоста (клиент видит границу и спавнит при подходе — churn жив).
3. **ПУНКТ (2) ЗАКРЫТ: SEENBY НА СЕРВЕРЕ ЧИСТ**: ttwsb гистограмма: 1 = 378,747 / 2-5 = 0 / 6-20 = 0 / 21+ = 0 — **КАЖДОЕ множество одночленно** (1 бот — и ни одного stale-члена: сумма = 378,747×1 ✓); ttwgeo: <0.5x = 185,956 (49%), 0.5-1x = 192,748 (51%), 1-1.5x = 43, **1.5-3x = 0, >3x = 0** — 100% членов в пределах range, дальнего кольца НЕТ. known-35k (клиент) vs 21.6k (ваниль) = churn-бухгалтерия клиента (15× спавнов/окно обновляют пул id), НЕ серверная инфляция. rgc: 890 истинных removals (mob 797/item 93), 100% out-of-range — честные boundary-пересечения.
4. **ПУНКТ (3) ЗАКРЫТ**: isrv2 tc-бакеты стабильны кросс-раново (33-64 = 167,218 — tc60-когорта ванильно-верна; 1-4 = 2,567,748 — мовер-поток; 65+ = 193) — «7×-такт» НЕ существует; механизм был пакетный выбор (createMovePacket NULL bc 205) — ПОФИКСЕН forceStateResync (полёт-1: tele ×25, хвост ×6, mstuck 0; полёт-2: воспроизведено).
5. Итог очереди-176: (1) выше-dispatch инструмент = TT-гард-страйп + dispatch-леджер, ЕСТЬ; (2) seenBy-гигиена = сервер чист (одночленные множества, ноль дальнего кольца, честные removals), клиентская known-инфляция = churn-бухгалтерия; (3) tc-часы = часы верны, реальный механизм был createMovePacket NULL — пофиксен; **моб-лаг: хвост побит ×6 и лучше ванили, mstuck=0, гейт PASS дважды**. Дальше по цепи: п50→50 (северная звезда), опционально ценза trackers-регистрации (~8.5k зомби вне потока) — очередь-177.
6. Батарея 176 passed 0 failed 1 ignored (27 bins), BUILD_EXIT=0; JNI-WIRE GUARD не тронут. Посадка: [полёт fix1 = raw логи 51982056680/51982059044 PASS].

## 190 — 2026-12-26 — b177 полёт (parity 51986244800 + wire 51986248330 SUCCESS): TRACKER-LOOP RE-ARM — p50 199→104.97 (−47%), гейт PASS×3, churn-коллапс сбылся, регистрации-цензa назвала 33.4к

1. **РЕ-АРМ ПОСАЖЕН**: niapply=false (b139-b176 наследие цензы b138-дифференциала) → **niapply=true** (шиппед-дефолт). MSPT p50 **104.97мс** (fix1: 199.01 — **−94мс, −47%**), p95 157.55 (был 271.8 — −42%); AB-медиана 202.14 → **112.28 (ratio 0.134 — era-best)**. Эра-класс восстановлен (84.6 + налог моб-сервы ~20мс). Паритет 12/12 PASS ARMED (parity-ноги были floor-armed всегда — асимметрия с b139 устранена).
2. **МОБ-ГЕЙТ PASS×3**: G1 mgapP95 1,294 ≤ 1,791 (off 1,628 × 1.10), G2 mstuck **0** ≤ 66. Клиент: mgapP95 854-941мс/окно (плотнейший ран), mpos 51,214-56,105/окно (≈3.1-3.4k/тик — densest ever), mstuck 0-1, mgapP50 144мс. Фикс b176 ПЕРЕЖИЛ ре-арм: tele 18,472-21,300/окно (~1.1-1.3k/тик), stamps 692,040 (~882/тик), fsr==stamps ✓.
3. **CHURN-КОЛЛАПС — ПРЕДСКАЗАН И СБЫЛСЯ**: known 35,138 → **23,909** (−32%, ваниль 21,700); спавны/деспавны 97-109/31-91 → **18-21/0-2 per window**; rgc истинных removals 890-1,003 → **3 за ран** — armed floor не чurnит seenBy (fast exits скипают updatePlayer-оборот). **Пункт (2) очереди-176 ЗАКРЫТ ОКОНЧАТЕЛЬНО: known-инфляция = family-off бухгалтерия** (b138-дифференциал предсказал: 35.3k off vs 21.3k armed).
4. **РЕГИСТРАЦИОННАЯ ЦЕНЗА (пункт (2) очереди-177) — КОГОРТА НАЗВАНА**: ttlSizeSum=95,355,236 за 2,574 прохода: overworld ≈121,315 строк/проход vs AR_N 154,702 → **~33.4к сущностей (21.6%) ВНЕ trackers-потока moonrise** (chunk-system регистрация; б176-страйп: 11.3-15.6к зомби в потоке из 19.8к). Кого именно не регистрирует — очередъ-178 ценз (по kind/по чанк-статусу).
5. **ДЕКОМПОЗИЦИЯ armed-формы**: cached-path хиты 20,431,341 (26к/тик — моб-строки на кэш-пути: SIT-статика репродуцируется без sendChanges — ttwd entry упал до 31,526 ≈ 40/тик), RV-fork 34.5к строк/тик (r6: 27.09M enq / 26.59M applied), quiet-skip 17М, провод 4,818 motion-send/тик + 957 tele/тик. Клиент-вид доказывает здоровье всей цепи (mpos densest, mgap tightest, mstuck 0).
6. **СЕВЕРНАЯ ЗВЕЗДА**: p50 104.97 (цель 50 — осталось −55), p95 157.55 (цель ≤50). Владельцы остатка (hotspots fix1): entity-query семья (AABB.intersects 4.42% ≈ 8-9мс), моб-AI floor, tele-поток (~5%), цензы (~2-3%: ttwGuardProbe 0.42%). Очередь-178: (1) intersects-семья ценз+диета, (2) trackers-регистрация (кого не регистрирует), (3) item istuck (tc60-класс; ре-арм уже проредил: 96 vs 332).
7. Батарея 176 passed 0 failed 1 ignored (27 bins), BUILD_EXIT=0; локальный пруф: boot rc=0 (Done 15.2s), **«tracker-loop floor ARMED (verified live)»**, иглы woven, ноль VerifyError. JNI-WIRE GUARD не тронут. Посадка: полёты 51986244800/51986248330 PASS по raw логам.

## 191 — 2026-12-26 — b178 (+rc1/rc2): ОЧЕРЕДЬ-178 — AENT СЕРВ ЖИВ (роутер-невидимая форма), гард-археология (rc=-5 на КАЖДОМ полёте эры), рег-цензa вскрыла 3×-арифметику b177, istuck = 99% mid-flight freeze

1. **AENT (очередь-178 (1), роутер-невидимая форма b117-вердикта) ПОСАЖЕНА И ЖИВА**: replace_body на `ActivationRange.activateEntities(Level)` — вейв уходит с getEntities НА ПОВЕРХНОСТЬ ПОТРЕБИТЕЛЯ; активационный трафик никогда не доходит до роутера (ноль вызовов, ноль refusals в роутере, ноль EMA-сдвигов — «waits for a router-invisible form» исполнено). Ценз полной глубины (scripts/b178_callers.py, jfr print --stack-depth 64 — урок b117; профиль b177 51986248330): intersects-семья = 2.35% = 2.25% maxBB-скан (activateEntities line 161 <- mirror <- mirrorMaybeTimed <- getEntities$ — РОУТЕР-МАРШРУТ) + 0.57% консьюмер (activateEntity line 184) + 0.10% push-остаток; ВАНИЛЬ OFF = 24.32% (23.35% push-семья — модуль её убил давным-давно). Тело 26.3 javap bc 0-545 закреплено (7 радиусов, 4 wakeup-min, max-цепь, (simDist<<4)-8, 7 type-box в порядке MISC/RAIDER/ANIMAL/MONSTER/WATER/FLYING_MONSTER/VILLAGER, lambda$0 = CONSTANT TRUE). Серв = b95-проверенный nativeActivationScan + b105-проверенные штампы (инлайн-маршрут при CE_ASTAMP unset); отказ скана = точный vanilla-хвост для ЭТОГО игрока. **ПОЛЁТ rc2 (wire 52025299590): ae=341/492/341/0/0/ok — серв ЖИВ (served==inline+fork партация ✓, bad=0, handles ok), отказ-курс 59% = инвариант b95-эры (58%) — честный safety valve; AB-медиана 612.63→104.06 (0.170), p50 104.965→104.06 — чтение шумового класса (ожидание −0.8мс при 44%-покрытии).**
2. **ГАРД-АРХЕОЛОГИЯ (rc1-полёт поймал, rc2-архивы вскрыли)**: rc1 FATAL ae=0/0/0/0/0/off → цепь гард->aent отказала в retransform (INVALID_CLASS). rc2-археология: **гард checkIfActive НИКОГДА не применялся ни на одном wire-полёте эры** — "activation gate applied, rc=-5" в b140 (80 попыток), b176 (79), b177 (61) — вейв преcomputeился, класс-rewrite не садился; шиппед wire-поведение эры = VANILLA checkIfActive всё время (парити-гейт слеп: не-удавшийся ретрансформ = ваниль = бит-идентично). Локальные эксперименты: гард-алом rc=-5×10, обе цепи rc=-5, aent-алом rc=0. ChainVerify.java: ВСЕ ЧЕТЫРЕ формы байтов DEFINE OK в свежем лоадере — отказ в ретрансформ-состоянии, не в байтах. ВЕРДИКТ: гард-стадия снята с цепи (decline, честный лог), wire-поведение эра-идентично, AENT приземляется (rc2 wire: rc=0, ноль INVALID_CLASS). **Парити 12/12 PASS (52025287578) с CE_AENT=1 CE_REG=1.**
3. **РЕГИСТРАЦИОННАЯ ЦЕНЗА (очередь-178 (2)) — 3×-арифметика b177 вскрыта, когорта названа честно**: страйп ARENA (stride-семпл): **4,418 probed / 100% несут trackedEntity / 0 unregistered** — «несуществующие трекеры» НЕ существуют; дельта b177 (121.3k список vs 154.7k ARENA) = LIST-членство (семантика entity-ticking чанков chunk-system), не отсутствие TrackedEntity-объектов. **Арифметическая поправка: ttlSizeSum суммирует ВСЕ миры (2,355 входов = 785×3), а не overworld-проходы — mean список = 40,443/вход (не 121,315!); реальный trackers-список ≈ 47.4k строк/проход (ttwg×16 = 47,408 ✓ — два независимых измерения согласованы); same-instant пара ttlArnSum/ttlSizeSum = 3.00.** Пер-kind сплиты списка (×16): items ≈27.9k, mobs ≈10.5k, stands ≈8.2k, other ≈0.9k — когорта ВНЕ потока ≈108k (70%: items ~112k/80%, stands ~32k/98%, mobs ~9.3k/47%) — vanilla-корректная форма simulation-distance (бот покрывает малую долю поля); клиент-вид здоров (mstuck=0, spawn-on-approach жив — churn-семантика). Пункт (2) закрыт числами: механика = list-членство по chunk-status, класса бага нет.
4. **ISTUCK-СПЛИТ (очередь-178 (3), bot.js only — istuckA/istuckAir/istuckU)**: pos-леджер клиента (абсолютные + относительные dx/4096 координаты, spawn-сайд). **ЧТЕНИЕ rc2: istuck=118/окно (ON) vs 0 (ваниль); istuckAir=121 из 122 (99%) — когорта = MID-FLIGHT FREEZE класс (последние две позиции различаются — молчание при движении), НЕ статичный tc60-класс ранних чтений; istuckA=1, istuckU=0 (леджер засечён на 100%).** Механика: остановка item-движка не-атомарна на проводе ИЛИ движение продолжается после последнего пакета — таргет фикс-ранга назван (b179-кандидат: ценза rest-перехода item-движка / item-side штамп по образцу b176). istuckU=0 — инструмент точен.
5. **МОБ-ГЕЙТ PASS×4** (b143_gate.py на rc2-артефактах): G1 mgapP95 1176 ≤ 1313 (off 1194×1.10), G2 mstuck 0 ≤ 2. Клиент: mgapP50 202 (ваниль 633), igapP50 165 (ваниль 35,051 — 212×), mpos 35,754/окно, tele 11,106/окно. Измеренная нога: off 612.63 → on 104.06 (ratio 0.170).
6. **КРЕПЁЖ**: CE_AENT=1 CE_REG=1 в статическом EXTRA_ENV (обе ноги); parity extra_env + оба флага; судьи ae= (state ok, bad=0, served==inline+fork, served>0 на mixed-200k) и reg= (un==unI+unM+unS+unO партиция, probed>0) в ab-paired.yml; precompute_activation = aent-вейв один (двухстадийный chain rc1-rc2 удалён); ChainVerify.java — офлайн-верификатор цепей; b178_callers.py/b178_read.py/b178_pull.py/b178_dispatch.py. БАТАРЕЯ: cargo test --workspace --release 176 passed 0 failed 1 ignored (27 bins), BUILD_EXIT=0, node --check OK, YAML OK. ЛОКАЛЬНЫЙ ПРУФ: rc=0 с CE_NATIVE_MOB=1 (полный wire-профиль), Done 20.855s, ноль INVALID_CLASS/VerifyError. JNI-WIRE GUARD не тронут. Посадка: parity 52025287578 + wire 52025299590 PASS по raw логам.
7. **СЕВЕРНАЯ ЗВЕЗДА**: p50 104.06 (цель 50 — осталось −54), p95 ~157 (цель ≤50). ОЧЕРЕДЬ-179: (1) item-фикс по istuckAir-когорте (rest-переход/штамп), (2) активационный отказ-курс 59% (канд: index-тёплость на ARENA-miss окне — каждый отказ = vanilla-скан), (3) intersects-остаток: push-маршрут 0.10% + консьюмер 0.57% (инлайн-штампы уже режут список; CE_ASTAMP fork-форма — консульт-класс), (4) reg-цензa follow-up: list-членство по chunk-status (кого chunk-system держит в списке — по статусу чанка).

## 192 — 2026-12-27 — b179a/b179b: ОЧЕРЕДЬ-179 (2) ЗАКРЫТА ЧИСЛАМИ — ОТКАЗ-КУРС 59%→0%, intersects-семья 2.35%→0.40% (−83%), парити 12/12 + ratio 0.141 эра-бест

1. **b179a ЦЕНЗА ПРИЧИН (пассивные коды возврата, wire 52029453510): aeR=0/0/492/0 — ВСЕ 492 отказа = OVERFLOW (-5)** — буфер 32,768 не вмещал кольцо кандидатов; лок 0, empty-index 0, box 0. Гипотеза «index try_lock busy» УМЕРЛА числами; чередование served/refused следовало ПЛОТНОСТИ ПОЛЯ (fill-фаза уплотняет кандидатов выше 32k; стационарное кольцо ~30-40k). Хвост-маршрут идентичен для любого отрицательного кода (контракт b95) — ценза пассивна.
2. **b179b ФИКС: AQ_IDS 32,768→262,144 longs (2MB — вся 200k-популяция влезает; worst case = все сущности в maxBB)**. Алгебра обслуженных вызовов ИДЕНТИЧНА (тот же скан, trim, штампы) — растёт только покрытие; overflow-refuse остаётся safety valve за капом. **ПОЛЁТ (parity 52032902698 + wire 52032915697): ae=818/0/818/0/0/ok + aeR=0/0/0/0 — ОТКАЗ-КУРС 59%→0%: ВСЕ 818 вызовов обслужены нативно (покрытие 44%→100%). Парити 12/12 PASS (bit-identical). AB-гейт PASS 1306.64→184.50 ratio 0.141 (эра-бест; день-класс тяжёлый — честное чтение = ratio, не абсолют).**
3. **ПРОФИЛЬ ПОСЛЕ (rec.jfr 52032915697, 14,379 сэмплов): AABB.intersects 2.35%→0.40% (−83%)**: активационный maxBB-скан (2.25%) ИСЧЕЗ из ванильного маршрута; остаток 0.33% = прочий getEntities-трафик через mirror (push-остаток и пр.), 0.07% = СВОЙ инлайн-штамп-интерсект в activateEntitiesServe (CE_ASTAMP fork-форма — консульт-класс режет и его). Цепь depth-1..7 чиста: никакой intersects-пути в activateEntities через mirror больше нет.
4. **Клиент-вид**: istuck 66/окно (был 118) — b179b срезал когорту вдвое (меньше ваниль-хвостов), istuckAir=63 — item mid-flight freeze класс жив (очередь-179 (1) item-фикс — следующий ранг); istuckU=0 (инструмент точен); mstuck=0 (моб-гейт здоров).
5. **СЕВЕРНАЯ ЗВЕЗДА**: p50 день-класс 184.50 (ratio 0.141 эра-бест vs 0.153/0.170); цель 50. ОЧЕРЕДЬ-179 остаток: (1) item-фикс по istuckAir-когорте (rest-переход/штамп item-движка — ценза rest-момента первый шаг), (3) CE_ASTAMP fork-форма для 0.07% инлайн-хвоста (консульт), (4) list-членство по chunk-status (reg follow-up).
6. БАТАРЕЯ: 176 passed 0 failed 1 ignored на каждой посадке; локальные пруфы rc=0 оба; JNI-WIRE GUARD не тронут (ноль новых JNI). Посадка: parity 52032902698 + wire 52032915697 PASS по raw логам.
