# Baseline run: `mobs-25k-native-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25053 -> 25043) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 39.726 / 73.225 / 144.408 / 255.546 |
| MSPT mean, ms | 50.771 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1763.3 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.22% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.80% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 3.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 4 | 3.86% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 5 | 3.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.06% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 8 | 1.65% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 9 | 1.57% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 11 | 1.19% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 12 | 1.14% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 13 | 1.01% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 15 | 0.97% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |

