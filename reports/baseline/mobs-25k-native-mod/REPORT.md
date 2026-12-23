# Baseline run: `mobs-25k-native-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25051 -> 25009) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 36.025 / 62.574 / 160.014 / 198.714 |
| MSPT mean, ms | 45.590 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1918.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.65% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 5.89% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 4 | 4.38% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 3.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 7 | 1.88% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21208` |
| 8 | 1.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 9 | 1.36% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 10 | 1.10% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14531` |
| 13 | 0.91% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 14 | 0.87% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.87% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |

