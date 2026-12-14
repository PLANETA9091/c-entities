# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25069 -> 25056) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 41.953 / 76.699 / 201.177 / 247.946 |
| MSPT mean, ms | 54.993 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1791.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.62% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 2 | 4.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 3 | 4.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 4 | 3.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.47% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 8 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 10 | 1.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 12 | 1.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 1.13% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 1.13% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.80% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |

