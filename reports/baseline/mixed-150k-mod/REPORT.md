# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111723 -> 111304) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 126.287 / 174.021 / 311.246 / 436.705 |
| MSPT mean, ms | 138.472 |
| TPS estimate (1000/p50) | 7.9 |
| heap used / max, MB | 1851.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.56% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21102` |
| 3 | 9.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 6.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12744` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 7 | 1.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 1.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.50% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 10 | 1.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11188` |
| 11 | 1.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.21% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 1.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 1.11% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7268` |

