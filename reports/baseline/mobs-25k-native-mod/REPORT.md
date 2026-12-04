# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25060 -> 25047) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.873 / 44.101 / 97.750 / 111.658 |
| MSPT mean, ms | 27.681 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1359.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.59% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 2 | 2.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 2.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 5 | 2.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.50% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 9 | 1.10% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 10 | 1.10% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.06% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 12 | 1.03% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 13 | 1.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11713` |
| 14 | 0.96% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 15 | 0.86% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

