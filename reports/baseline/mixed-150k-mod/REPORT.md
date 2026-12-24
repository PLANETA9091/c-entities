# Baseline run: `mixed-150k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111790 -> 111332) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 130.756 / 186.885 / 313.401 / 419.677 |
| MSPT mean, ms | 145.290 |
| TPS estimate (1000/p50) | 7.6 |
| heap used / max, MB | 2003.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 15.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 3 | 6.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.30% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.75% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 7 | 2.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14684` |
| 8 | 2.38% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25418` |
| 10 | 1.83% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 11 | 1.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.43% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 13 | 1.31% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 1.26% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.10% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

