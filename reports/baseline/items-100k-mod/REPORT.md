# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62963 -> 62963) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 53.232 / 71.818 / 223.119 / 349.836 |
| MSPT mean, ms | 63.120 |
| TPS estimate (1000/p50) | 18.8 |
| heap used / max, MB | 1438.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.71% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 2 | 9.20% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.47% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 4 | 7.64% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.69% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 7 | 3.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 8 | 1.95% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.56% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22544` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 12 | 1.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |
| 15 | 1.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21700` |

