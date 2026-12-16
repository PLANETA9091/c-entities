# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111722 -> 111280) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 137.488 / 209.718 / 407.477 / 478.168 |
| MSPT mean, ms | 156.860 |
| TPS estimate (1000/p50) | 7.3 |
| heap used / max, MB | 2286.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.48% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 3 | 9.14% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12533` |
| 6 | 3.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 7 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10977` |
| 8 | 2.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 0.96% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 0.96% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 12 | 0.88% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.79% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 15 | 0.75% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |

