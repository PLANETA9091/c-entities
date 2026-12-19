# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111750 -> 111327) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 137.937 / 215.484 / 419.414 / 470.811 |
| MSPT mean, ms | 158.170 |
| TPS estimate (1000/p50) | 7.2 |
| heap used / max, MB | 2446.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.63% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 2 | 8.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.07% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.35% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 5 | 4.66% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13103` |
| 7 | 2.34% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 8 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11515` |
| 9 | 1.72% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 11 | 1.18% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20209` |
| 12 | 1.18% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22647` |
| 15 | 0.90% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |

