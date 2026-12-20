# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111574 -> 111199) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 126.238 / 183.262 / 366.525 / 477.958 |
| MSPT mean, ms | 142.146 |
| TPS estimate (1000/p50) | 7.9 |
| heap used / max, MB | 2264.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.93% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.84% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 5.02% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 4 | 4.89% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.90% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 6 | 3.75% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20516` |
| 7 | 3.72% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21827` |
| 8 | 2.01% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13617` |
| 10 | 1.73% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 11 | 1.53% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20531` |
| 12 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21865` |
| 13 | 1.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12548` |
| 14 | 1.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 1.29% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |

