# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111703 -> 111288) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 130.641 / 187.007 / 394.012 / 455.400 |
| MSPT mean, ms | 148.230 |
| TPS estimate (1000/p50) | 7.7 |
| heap used / max, MB | 2123.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.70% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21211` |
| 3 | 9.52% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 7.30% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12833` |
| 6 | 3.79% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 7 | 1.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11277` |
| 8 | 1.61% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.18% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.00% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7357` |
| 12 | 0.98% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 0.89% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |

