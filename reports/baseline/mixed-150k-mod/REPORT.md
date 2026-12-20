# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111795 -> 111399) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 135.617 / 190.788 / 383.760 / 435.500 |
| MSPT mean, ms | 153.155 |
| TPS estimate (1000/p50) | 7.4 |
| heap used / max, MB | 2608.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 17.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22599` |
| 3 | 5.91% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.44% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 5 | 3.92% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23182` |
| 6 | 3.59% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, Entity, Object, Object) line: 23500` |
| 7 | 2.98% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12916` |
| 8 | 2.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13985` |
| 9 | 2.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22698` |
| 10 | 1.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12216` |
| 11 | 1.84% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.43% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 13 | 1.05% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.03% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 15 | 1.00% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

