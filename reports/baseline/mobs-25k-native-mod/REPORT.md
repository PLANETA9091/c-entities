# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25057 -> 25051) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 24.630 / 42.764 / 134.041 / 232.349 |
| MSPT mean, ms | 32.458 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1238.2 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.75% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 5.87% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17830` |
| 3 | 2.26% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11569` |
| 5 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 6 | 1.64% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16492` |
| 7 | 1.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.15% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 0.94% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.76% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 13 | 0.76% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 0.62% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 15 | 0.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |

