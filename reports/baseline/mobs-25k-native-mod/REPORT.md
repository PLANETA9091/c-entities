# Baseline run: `mobs-25k-native-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25061 -> 25046) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 20.240 / 39.653 / 120.003 / 286.260 |
| MSPT mean, ms | 28.963 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1307.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.55% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18248` |
| 3 | 2.56% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.73% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16905` |
| 6 | 1.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11981` |
| 7 | 1.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.05% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.02% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.96% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18590` |
| 14 | 0.74% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.65% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3555` |

