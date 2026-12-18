# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111811 -> 111290) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 153.460 / 226.613 / 395.093 / 485.444 |
| MSPT mean, ms | 171.157 |
| TPS estimate (1000/p50) | 6.5 |
| heap used / max, MB | 1911.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.66% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 6.60% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12818` |
| 5 | 4.82% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21196` |
| 6 | 4.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21767` |
| 7 | 2.34% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 8 | 2.11% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11262` |
| 10 | 1.43% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 12 | 1.13% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7342` |
| 14 | 1.08% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 15 | 0.91% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |

