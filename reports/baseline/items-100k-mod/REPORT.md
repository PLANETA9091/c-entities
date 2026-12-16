# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62923 -> 62923) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 51.864 / 78.632 / 199.488 / 247.948 |
| MSPT mean, ms | 61.227 |
| TPS estimate (1000/p50) | 19.3 |
| heap used / max, MB | 1321.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 2 | 12.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 11.00% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12533` |
| 6 | 2.18% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 2.00% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 8 | 1.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10977` |
| 9 | 1.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.39% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10666` |
| 12 | 1.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7800` |
| 14 | 1.00% | `java.util.ArrayList$Itr.next() line: 1058` |
| 15 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |

