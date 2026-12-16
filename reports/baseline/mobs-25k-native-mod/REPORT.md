# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25065 -> 25047) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 40.841 / 59.305 / 182.443 / 197.357 |
| MSPT mean, ms | 49.336 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1492.9 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 5.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 4.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 4 | 3.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.45% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 7 | 1.94% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 11 | 1.06% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 0.97% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20512` |
| 13 | 0.88% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.81% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 15 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |

