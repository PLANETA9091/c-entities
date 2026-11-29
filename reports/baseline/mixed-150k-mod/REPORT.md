# Baseline run: `mixed-150k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111354 -> 111278) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.048 / 109.713 / 246.812 / 419.356 |
| MSPT mean, ms | 76.664 |
| TPS estimate (1000/p50) | 16.1 |
| heap used / max, MB | 1818.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11425` |
| 2 | 6.40% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17180` |
| 4 | 3.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10085` |
| 5 | 3.16% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.59% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15900` |
| 7 | 2.35% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14524` |
| 8 | 1.44% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.29% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7308` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9786` |
| 12 | 1.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17199` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.89% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.88% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |

