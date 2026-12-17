# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111876 -> 111467) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 142.116 / 213.017 / 414.386 / 483.638 |
| MSPT mean, ms | 161.112 |
| TPS estimate (1000/p50) | 7.0 |
| heap used / max, MB | 2472.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 3 | 8.68% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 7.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.15% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 6 | 3.09% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 7 | 2.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11009` |
| 8 | 2.25% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.08% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 0.94% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 0.92% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.68% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 15 | 0.66% | `java.util.ArrayList$Itr.next() line: 1058` |

