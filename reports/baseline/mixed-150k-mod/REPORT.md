# Baseline run: `mixed-150k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111735 -> 111299) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 58.518 / 100.157 / 225.196 / 365.221 |
| MSPT mean, ms | 71.657 |
| TPS estimate (1000/p50) | 17.1 |
| heap used / max, MB | 1832.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 7.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 4 | 5.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 5 | 3.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.44% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 7 | 2.14% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.67% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.58% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 11 | 1.29% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 12 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 14 | 0.94% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 15 | 0.93% | `java.lang.ThreadLocal.get() line: 171` |

