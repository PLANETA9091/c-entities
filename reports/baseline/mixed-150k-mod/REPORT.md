# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111774 -> 111377) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 127.049 / 177.086 / 336.232 / 430.001 |
| MSPT mean, ms | 141.164 |
| TPS estimate (1000/p50) | 7.9 |
| heap used / max, MB | 2016.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 2 | 8.45% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 5 | 5.27% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 7 | 2.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13905` |
| 8 | 2.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12136` |
| 9 | 2.09% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 11 | 1.03% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 0.94% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24503` |
| 13 | 0.93% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22167` |
| 14 | 0.92% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.91% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |

