# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111698 -> 111310) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 124.235 / 160.178 / 355.943 / 407.886 |
| MSPT mean, ms | 138.601 |
| TPS estimate (1000/p50) | 8.0 |
| heap used / max, MB | 2544.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 19.37% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 11.23% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 4 | 6.72% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12366` |
| 6 | 2.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 7 | 1.37% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.21% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 10 | 1.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10810` |
| 11 | 0.94% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 0.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 13 | 0.83% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.70% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6879` |
| 15 | 0.66% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |

