# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111823 -> 111310) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 66.290 / 112.543 / 289.174 / 459.467 |
| MSPT mean, ms | 82.992 |
| TPS estimate (1000/p50) | 15.1 |
| heap used / max, MB | 2024.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 6.76% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18791` |
| 3 | 6.68% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 5 | 3.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 3.00% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 8 | 1.72% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 10 | 1.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18825` |

