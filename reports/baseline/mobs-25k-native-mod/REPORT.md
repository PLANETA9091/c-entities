# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25059 -> 25038) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 41.196 / 62.244 / 182.086 / 229.953 |
| MSPT mean, ms | 49.923 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1374.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.70% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.81% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.13% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 4 | 4.07% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 4.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 3.05% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 1.66% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 9 | 1.44% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.26% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 11 | 1.24% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 1.12% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 1.06% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 14 | 1.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13927` |

