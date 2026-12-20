# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63015 -> 63015) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.169 / 103.098 / 253.814 / 380.320 |
| MSPT mean, ms | 76.984 |
| TPS estimate (1000/p50) | 15.8 |
| heap used / max, MB | 1741.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.20% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.74% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 3 | 8.60% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 4 | 8.53% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.37% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 7 | 2.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 8 | 1.97% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 9 | 1.86% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22556` |
| 13 | 1.10% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21438` |

