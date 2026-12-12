# Baseline run: `mobs-25k-native-mod`

Server: `26.3-276-017191b (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25057 -> 25045) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 22.659 / 45.713 / 112.675 / 152.536 |
| MSPT mean, ms | 30.521 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1349.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 3.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 2 | 3.57% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 3.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 6 | 2.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.96% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 8 | 1.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19567` |
| 10 | 1.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17682` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15690` |
| 13 | 1.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19526` |
| 14 | 1.18% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 15 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12220` |

