# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25049 -> 25036) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 26.738 / 47.390 / 127.891 / 220.537 |
| MSPT mean, ms | 35.356 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1302.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.16% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.01% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18306` |
| 3 | 2.27% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.27% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16945` |
| 5 | 1.80% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17362` |
| 6 | 1.65% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12021` |
| 8 | 1.62% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 9 | 1.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 0.85% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 12 | 0.74% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.71% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18340` |
| 14 | 0.65% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |

