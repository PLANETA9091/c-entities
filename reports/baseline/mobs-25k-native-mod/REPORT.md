# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25057 -> 25046) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 42.536 / 57.520 / 213.539 / 263.878 |
| MSPT mean, ms | 52.445 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1762.0 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.89% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 2 | 4.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 3 | 3.56% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.31% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.93% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 7 | 1.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.47% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12376` |
| 10 | 1.20% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 11 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 0.91% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 0.91% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |

