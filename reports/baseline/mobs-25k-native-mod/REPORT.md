# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25066 -> 25058) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 21.435 / 43.412 / 113.527 / 122.814 |
| MSPT mean, ms | 29.957 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1365.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.26% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18292` |
| 3 | 2.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 4 | 2.52% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.93% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12007` |
| 9 | 1.41% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.85% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 13 | 0.70% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 14 | 0.70% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 15 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18832` |

