# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111772 -> 111235) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 64.340 / 116.078 / 257.113 / 449.076 |
| MSPT mean, ms | 80.398 |
| TPS estimate (1000/p50) | 15.5 |
| heap used / max, MB | 1849.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12139` |
| 2 | 6.93% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 3 | 6.59% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10597` |
| 5 | 3.60% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.82% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7433` |
| 10 | 1.11% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18837` |
| 11 | 1.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12170` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10286` |
| 13 | 1.03% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3863` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 15 | 0.74% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6679` |

