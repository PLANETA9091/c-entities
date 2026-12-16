# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62949 -> 62949) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.118 / 94.745 / 210.200 / 233.939 |
| MSPT mean, ms | 68.155 |
| TPS estimate (1000/p50) | 17.5 |
| heap used / max, MB | 1299.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 12.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 3 | 10.28% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 6.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12538` |
| 6 | 3.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10982` |
| 7 | 2.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.62% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 9 | 1.52% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 1.49% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 12 | 1.23% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.19% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.04% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |

