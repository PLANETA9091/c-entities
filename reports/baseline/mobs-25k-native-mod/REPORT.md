# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25058 -> 25045) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 39.045 / 65.408 / 144.308 / 243.939 |
| MSPT mean, ms | 48.731 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1595.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.19% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 3 | 3.76% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 3.72% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 6 | 3.64% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 7 | 1.80% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20551` |
| 8 | 1.23% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 9 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13927` |
| 10 | 1.10% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 12 | 1.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |
| 13 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.91% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |

