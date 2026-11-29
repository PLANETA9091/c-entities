# Baseline run: `mixed-150k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111679 -> 111273) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.732 / 104.530 / 210.306 / 479.081 |
| MSPT mean, ms | 70.963 |
| TPS estimate (1000/p50) | 17.3 |
| heap used / max, MB | 1802.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.01% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11395` |
| 2 | 8.11% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17150` |
| 4 | 4.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10055` |
| 5 | 4.01% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.49% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15870` |
| 7 | 2.15% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14494` |
| 8 | 1.44% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6543` |
| 9 | 1.43% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.33% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.09% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 0.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11400` |
| 13 | 0.90% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17169` |
| 14 | 0.87% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.84% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

