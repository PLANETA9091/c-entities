# Baseline run: `mobs-25k-native-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25056 -> 25043) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 22.784 / 45.924 / 117.209 / 131.122 |
| MSPT mean, ms | 31.773 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1311.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.67% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14353` |
| 2 | 4.70% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 3 | 2.17% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.06% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |
| 5 | 1.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11142` |
| 6 | 1.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.47% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.32% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.06% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 12 | 0.82% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.65% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 14 | 0.62% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.50% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

