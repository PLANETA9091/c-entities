# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111740 -> 111300) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 129.018 / 169.279 / 366.725 / 424.305 |
| MSPT mean, ms | 145.025 |
| TPS estimate (1000/p50) | 7.8 |
| heap used / max, MB | 2031.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 14.04% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 10.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 4 | 7.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12415` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 7 | 2.06% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 9 | 1.15% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 0.94% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 0.82% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 0.65% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6917` |
| 14 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19731` |
| 15 | 0.63% | `java.util.ArrayList$Itr.next() line: 1058` |

