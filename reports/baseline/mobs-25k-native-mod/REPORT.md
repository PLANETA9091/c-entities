# Baseline run: `mobs-25k-native-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25060 -> 25037) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 35.476 / 52.317 / 134.975 / 188.696 |
| MSPT mean, ms | 43.598 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1926.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 6.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 4 | 3.83% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.50% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 6 | 2.38% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 8 | 1.33% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 9 | 1.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14610` |
| 10 | 1.16% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 11 | 1.12% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21287` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 13 | 0.97% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.95% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 15 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

