# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111694 -> 111292) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 128.042 / 178.406 / 389.380 / 471.876 |
| MSPT mean, ms | 146.416 |
| TPS estimate (1000/p50) | 7.8 |
| heap used / max, MB | 2197.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 2 | 8.86% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.37% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 6.97% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 5 | 5.93% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.75% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 8 | 2.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 9 | 2.02% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.75% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22544` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |
| 12 | 1.20% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 0.97% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24918` |
| 15 | 0.86% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |

