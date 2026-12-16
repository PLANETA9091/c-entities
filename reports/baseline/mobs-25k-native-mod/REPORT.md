# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25058 -> 25038) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 42.592 / 60.417 / 206.925 / 230.757 |
| MSPT mean, ms | 52.132 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1701.1 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 2 | 5.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20857` |
| 4 | 3.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.97% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.69% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 8 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.30% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 1.15% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 18931` |
| 11 | 0.99% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 12 | 0.99% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 13 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12408` |
| 15 | 0.83% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

