# Baseline run: `mobs-25k-native-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25060 -> 25048) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.483 / 34.851 / 108.598 / 123.408 |
| MSPT mean, ms | 25.725 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1475.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.35% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 2 | 3.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 3 | 2.86% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 4 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 5 | 2.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.07% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 1.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 1.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.78% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10995` |
| 12 | 1.32% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 13 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.24% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 1.08% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |

