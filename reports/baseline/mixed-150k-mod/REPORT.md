# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111781 -> 111352) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 145.426 / 227.426 / 424.743 / 477.758 |
| MSPT mean, ms | 166.119 |
| TPS estimate (1000/p50) | 6.9 |
| heap used / max, MB | 1864.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.30% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 9.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 4 | 8.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 6 | 2.72% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 7 | 2.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10963` |
| 8 | 2.32% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.77% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.20% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 12 | 0.84% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.82% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 14 | 0.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7021` |
| 15 | 0.62% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |

