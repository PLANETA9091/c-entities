# Baseline run: `mixed-150k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111758 -> 111351) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 121.568 / 169.728 / 290.837 / 397.986 |
| MSPT mean, ms | 133.657 |
| TPS estimate (1000/p50) | 8.2 |
| heap used / max, MB | 1962.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 14.78% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 3 | 5.43% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 4 | 5.00% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 4.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.50% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 1.78% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 1.76% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 9 | 1.75% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25408` |
| 11 | 1.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14674` |
| 12 | 1.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 13 | 1.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26164` |
| 15 | 1.09% | `net.minecraft.world.entity.Entity.getX() line: 5100` |

