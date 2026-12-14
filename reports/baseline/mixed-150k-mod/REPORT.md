# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111732 -> 111383) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 124.870 / 175.680 / 355.992 / 401.984 |
| MSPT mean, ms | 138.969 |
| TPS estimate (1000/p50) | 8.0 |
| heap used / max, MB | 1962.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 3 | 9.51% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 4 | 7.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12514` |
| 6 | 2.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 7 | 2.14% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 2.05% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10958` |
| 9 | 1.97% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 0.90% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 0.88% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 13 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19935` |
| 15 | 0.65% | `java.util.ArrayList$Itr.next() line: 1058` |

