# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63013 -> 63013) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 51.861 / 79.126 / 219.776 / 232.539 |
| MSPT mean, ms | 62.367 |
| TPS estimate (1000/p50) | 19.3 |
| heap used / max, MB | 1282.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 15.97% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 12.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 3 | 10.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 9.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12366` |
| 6 | 2.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10810` |
| 7 | 2.41% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.55% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 9 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 10 | 1.05% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7633` |
| 12 | 0.94% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 0.88% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 14 | 0.63% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9669` |
| 15 | 0.51% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |

