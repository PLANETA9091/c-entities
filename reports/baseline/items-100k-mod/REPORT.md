# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63086 -> 63086) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 59.221 / 99.132 / 239.885 / 370.082 |
| MSPT mean, ms | 72.703 |
| TPS estimate (1000/p50) | 16.9 |
| heap used / max, MB | 1742.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.70% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 2 | 8.76% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.92% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 5 | 5.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13905` |
| 7 | 2.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12136` |
| 8 | 1.84% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.73% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 10 | 1.58% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 11 | 1.32% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21285` |
| 13 | 1.14% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8751` |
| 15 | 0.86% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11818` |

