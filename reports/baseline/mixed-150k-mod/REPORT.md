# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111784 -> 111239) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 169.078 / 279.345 / 531.785 / 610.724 |
| MSPT mean, ms | 198.108 |
| TPS estimate (1000/p50) | 5.9 |
| heap used / max, MB | 2293.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.23% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.74% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 8.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 4 | 6.40% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 5.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12538` |
| 6 | 2.45% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 7 | 2.45% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10982` |
| 9 | 1.51% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 11 | 1.11% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 12 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 13 | 1.06% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.89% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 15 | 0.89% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |

