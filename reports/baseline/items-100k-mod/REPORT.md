# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62984 -> 62984) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 54.154 / 70.664 / 203.224 / 247.265 |
| MSPT mean, ms | 63.399 |
| TPS estimate (1000/p50) | 18.5 |
| heap used / max, MB | 1320.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 15.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 11.17% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 10.91% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21102` |
| 4 | 7.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12744` |
| 6 | 2.16% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 1.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11188` |
| 9 | 1.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 10 | 1.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 11 | 0.95% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7947` |
| 12 | 0.86% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 0.81% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |

