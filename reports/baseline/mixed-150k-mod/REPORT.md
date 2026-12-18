# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111695 -> 111241) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 128.704 / 184.262 / 383.810 / 427.390 |
| MSPT mean, ms | 144.898 |
| TPS estimate (1000/p50) | 7.8 |
| heap used / max, MB | 2124.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.30% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 8.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21436` |
| 4 | 7.15% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12981` |
| 6 | 1.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 7 | 1.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 1.56% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 9 | 1.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 10 | 1.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11393` |
| 11 | 1.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.18% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 1.11% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 14 | 1.06% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18335` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |

