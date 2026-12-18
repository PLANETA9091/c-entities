# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25055 -> 25046) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 34.787 / 51.065 / 131.130 / 169.955 |
| MSPT mean, ms | 42.025 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1652.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.08% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21673` |
| 2 | 4.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.46% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 3.02% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.00% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.71% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.66% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 9 | 1.42% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 10 | 1.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.31% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 12 | 1.20% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 13 | 0.91% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 14 | 0.88% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |

