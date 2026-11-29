# Baseline run: `mixed-150k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111862 -> 111359) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.657 / 118.629 / 248.244 / 412.705 |
| MSPT mean, ms | 81.864 |
| TPS estimate (1000/p50) | 15.7 |
| heap used / max, MB | 2130.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 5.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 3 | 5.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 5 | 2.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.58% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 7 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 9 | 1.85% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 10 | 1.75% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6544` |
| 12 | 1.35% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.21% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6255` |
| 14 | 1.21% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 1.06% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

