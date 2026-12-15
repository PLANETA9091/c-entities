# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62985 -> 62985) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 49.583 / 73.663 / 206.867 / 256.288 |
| MSPT mean, ms | 59.144 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1721.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 2 | 11.78% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 11.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 8.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 6 | 3.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10963` |
| 7 | 2.44% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 2.16% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.59% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 10 | 1.39% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7786` |
| 11 | 1.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 0.88% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.88% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.76% | `java.util.ArrayList$Itr.next() line: 1058` |

