# docs/targets.md — единый список работы кампании

Цель: **1M сущностей, ≥20 TPS, p95 тика ≤5 мс**, вывод для игрока и ферм НЕ меняется
(golden-тесты / parity 12/12 bit-identical — контракт, не редактируются).

Эквиваленты цели: при 1M энтити 20 TPS = медиана тика ≤50 мс; p95 ≤5 мс.
Контрольный замер: сценарий mixed-1m (paired A/B, ab-paired.yml), пять five-row строк — гейт
paired-medians margin 1.05. Правило окна: ratio читается только против same-era полосы.

## 1. Бенчмарк (сырой вывод — в этом файле, по состоянию на чтение рейсов 138–141)

Последний ЗДОРОВЫЙ замер 1M — полёт f139 (sha 28a9e5a0, b75, run 49316221389, 2026-12-14):

```
abp-r1-mixed-1m-off | mean 12012.6 p50 12220.0 p90 13144.8 p99 14768.5 max 14802.4 | entities 675668 items 406962 mass 704061
abp-r1-mixed-1m-on  | mean  2151.0 p50  1892.3 p90  3209.9 p99  5373.1 max  6816.2 | entities 749248 items 472036 mass 699879
```

→ до цели: медиана тика 1892.3 мс → 50 мс = **37.8x**; до p95 ≤5 мс — лестница R1–R7.
TPS при 1M: ≈0.5 (ON) против ≈0.1 (vanilla) — по якорю f131 (TPS 0.6 vs 0.1, там же окно).

Five-row полоса f138/f139 (ratio on/off, PASS 5/5 in-band):
```
items 0.367/0.341 | mobs 0.056/0.053 | mixed 0.041 | spread 0.094/0.081 | despawn 0.125/0.125
```

## 2. Профиль — доли времени по системам (f139 ON 1M, 57823 сэмпла, jfr)

| Система | Доля | Комментарий |
|---|---|---|
| walk/tickListForEach (продуктивный self, инлайн-arms) | ~6.10% | R3 изучен: НЕ стена, ранг закрыт |
| flushStep-семья (self 4.30% + EnumMap.get 1.37% + Arrays.copyOf 0.48%) | 6.15% (~116 мс/тик) | ItemEntity.tick → applyAndClear → flushStep, 700k предметов платят обход каждый тик |
| SynchedEntityData packed iteration (sync-EPOCH кандидат) | 2.76% | нужна своя перепись write-пути (урок b73) |
| AABB/spatial (intersects 2.83% + getBoundingBox 1.67% + getX 2.24%) | ~6.7% | R5 |
| EntityFluidInteraction | ~2.2% | |
| te-read (ttl-путь) | 2.09% | исследование отложено, риск неверной гипотезы |
| canSee/getNode | устранено b75 | csm= 51M fast / 0 bad |
| Unsafe.getObject (наши serve-ы: edGetMirror 2.45% + ttl-fuse/standMirror/igetMirror ~2.2%) | 4.68% | пол serve-ов, сжатие = микро-оптимизация |
| itemNative=0 | — | реликвия счётчика (маршрут снят ранее), НЕ аномалия |

Перепись R5 (f139, deep): (a) getEntities-фильтр = moonrise-запрос native merge serve (970 intersects + 460 getBoundingBox + 487 mirror + 976 truncated ≈ 5.0%) — порядок кандидатов ЧУВСТВИТЕЛЕН для результата merge → индекс обязан сохранять section-порядок (глубокий ранг, отложен); (b) ActivationRange 1.15% + self 1.0% — побочный цикл writes activatedTick, множество кандидатов обязано быть exact → остаток честный (ранг закрыт как не-стена без нового входа); (c) isInRain 0.82% — короткое замыкание по world-rain epoch, нужна перепись писателей дождя; (d) tracker — закрыт b78.

## 3. Список архитектурных изменений (порядок — по цифрам профиля)

| # | Изменение | Ожидаемый выигрыш | Статус | Сырой замер до → после |
|---|---|---|---|---|
| 1 | b76 flush-зеркало (skip пустого flushStep) | −5-6% ON 1M | **отброшено** | до: on p50 1892.29 (f139) → «после»: недействителен — см. причину ниже, одной строкой |
| 2 | b77 flush-зеркало повторно (та же алгебра, фикс дескриптора моста) | −5-6% ON 1M | **done — f143 (run 49573165657): on p50 1803.74 (−4.68% от 1892.29), off p50 9459.50, ratio 0.191, PASS; items СОХРАНЕНЫ (470095 стеков / 699880 mass vs f139: 472036/699879); flushStep-семья ИСЧЕЗЛА из top-15 (была 6.15%); belt flm=69.5M fast/0 slow/0 bad/ok; parity 49573139591 GREEN** | до: 1892.29 → после: **1803.74** (500-бар: 3.61x) |
| 3 | b78 tracker range skip (EarlyReturnGuard2 на updatePlayer) | −2.5-4% ON 1M | **done — f145 (run 49598918755): belt tsk=22.2M skip / 88.7M vanilla / 0 bad / ok (skip-доля 20% — cohort меньше оценки: view бота покрывает площадь); p99 3495 (−31% vs f143: 5038) — хвостовой выигрыш skip-а; items СОХРАНЕНЫ** | до: updatePlayer 4.74% / getX 2.19% (f139) → после: 22.2M живых skip-serve, 0 bad |
| 4 | b79 isInRain floor (ReplaceBody на Entity.isInRain) | −1.2-1.5% ON 1M | **done — f145: belt rinf=94.6M fast / 0 slow / judge 23097 / 0 bad / ok — семья свернулась к чтению флага; items СОХРАНЕНЫ (465640/699876)** | до: isInRain 0.94% + getBoundingBox 0.82% (f139) → после: 94.6M fast-serve, 0 slow |
| 5 | sync-EPOCH зеркало (SynchedEntityData packed iteration; уточнено: ядро = edGetMirror serve 2.45%, наш b74 NG-row) | −1-2% ON 1M | todo | пол serve-ов — сжатие микро |
| 6 | EntityFluidInteraction семья (~2.2%, из них forEach:697 1.04%) | −1-2% ON 1M | todo | |
| 7 | R5 AABB/spatial: (a) getEntities-фильтр merge-serve 5.0% (порядок кандидатов чувствителен → глубокий ранг, отложен), (b) ActivationRange 2.05% — ранг закрыт как не-стена (побочный цикл, exact-множество), (c) isInRain — закрыт b79 | — | todo/partial | |
| 8 | te-read исследование (2.09%, отложено по b73-уроку) | −2% при подтверждении | todo | |
| 9 | R6.1 трекер-параллелизм (фаза трекера ~11% пост-b78: per-tracker writes изолированы, RNG не трогается, debug/event хвосты serial) | −5-8% ON 1M (2-4 воркера) | **todo — перепись завершена, дизайн в addendum 109** | |
| 10 | R6 core параллелизм тика (SHARED_RANDOM = один locked instance — порядок определяет стрим; нужен two-phase design) | лестница к 5 мс | todo (мульти-сессия) | |

## 4. Причина «отброшено» п.1 — одна строка

b76 сломал вывод для игрока (все предметы исчезают из мира ON: item_count=0 на КАЖДОЙ строке
f140/f141, parity-mixed-on упал — только-off снапшоты 2509 / только-on 0, core dump): в bridge_desc
плетения flushStep назван тип-получатель `StepBasedCollector`, а CeHooks объявляет `flushStep$(Object
self, …)` → NoSuchMethodError на КАЖДЫЙ вызов flushStep → ItemEntity.tick бросает → Paper отбрасывает
сущность-нарушителя → 700k предметов удалены (probesRemove 723,424; belt `item=699920/0/0/tn0`;
флуд NoSuchMethodError 149,935+ на 3M строк лога; server.log 1.66GB против 0.7MB здорового).

## 5. Правило цикла

изменение → бенчмарк + golden-тесты → сырой вывод в этот файл → новый профиль → следующее узкое
место. Если изменения не дали выигрыша — «отброшено» с числом, берём следующее. Выбор шага — только
по цифрам профиля. Golden-тесты не редактировать и не отключать. Критерии/замеры не переписывать
задним числом. Конец: бенчмарк ≥20 TPS при 1M и p95 ≤5 мс.
