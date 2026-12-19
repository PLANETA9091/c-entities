# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62974 -> 62974) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.260 / 84.107 / 221.899 / 293.027 |
| MSPT mean, ms | 66.943 |
| TPS estimate (1000/p50) | 17.8 |
| heap used / max, MB | 1488.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 2 | 9.17% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.74% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 4 | 8.37% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.32% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13103` |
| 7 | 3.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11515` |
| 8 | 2.33% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.51% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 11 | 1.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 13 | 1.17% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8174` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10374` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20483` |

