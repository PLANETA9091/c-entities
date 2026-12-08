# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111757 -> 111278) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 66.892 / 116.679 / 249.866 / 429.782 |
| MSPT mean, ms | 81.709 |
| TPS estimate (1000/p50) | 14.9 |
| heap used / max, MB | 2114.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 7.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18731` |
| 4 | 6.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 5 | 3.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.19% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 8 | 1.62% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.46% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.37% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 11 | 1.10% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18765` |
| 12 | 1.09% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 13 | 0.95% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 14 | 0.95% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.92% | `net.minecraft.world.entity.Entity.getType() line: 633` |

