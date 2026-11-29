# Baseline run: `mixed-150k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111854 -> 111311) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 60.197 / 102.555 / 224.622 / 425.110 |
| MSPT mean, ms | 74.787 |
| TPS estimate (1000/p50) | 16.6 |
| heap used / max, MB | 1979.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11254` |
| 2 | 5.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 3 | 4.58% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17028` |
| 6 | 2.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9914` |
| 7 | 2.56% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |
| 8 | 1.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9615` |
| 9 | 1.65% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6691` |
| 10 | 1.64% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 11 | 1.41% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.41% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11258` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14353` |

