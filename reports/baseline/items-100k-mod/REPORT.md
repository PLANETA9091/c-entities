# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62896 -> 62896) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 55.031 / 74.881 / 209.082 / 250.822 |
| MSPT mean, ms | 64.885 |
| TPS estimate (1000/p50) | 18.2 |
| heap used / max, MB | 1528.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.95% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 2 | 9.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.91% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 4 | 8.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 7 | 2.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 8 | 1.88% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 10 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 11 | 1.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11032` |

