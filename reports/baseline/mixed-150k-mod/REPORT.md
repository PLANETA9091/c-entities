# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111760 -> 111289) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 139.721 / 194.345 / 429.069 / 471.585 |
| MSPT mean, ms | 160.369 |
| TPS estimate (1000/p50) | 7.2 |
| heap used / max, MB | 2224.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 2 | 9.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 3 | 8.30% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 8.16% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.77% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 8 | 2.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 9 | 1.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22556` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21438` |
| 12 | 1.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.01% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.69% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |

