# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25048 -> 25035) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 23.030 / 58.355 / 113.029 / 228.741 |
| MSPT mean, ms | 32.617 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1461.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.06% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.78% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 3 | 3.67% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.00% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 5 | 2.01% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17748` |
| 6 | 1.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.73% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 8 | 1.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 9 | 1.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.38% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 11 | 1.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.30% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 13 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.99% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.91% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

