# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25079 -> 25066) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 27.650 / 41.309 / 100.326 / 155.331 |
| MSPT mean, ms | 34.125 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1439.2 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.06% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 4.03% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 4 | 2.41% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 5 | 2.35% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.36% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 9 | 1.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19673` |
| 11 | 1.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 13 | 1.08% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12272` |
| 15 | 0.89% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |

