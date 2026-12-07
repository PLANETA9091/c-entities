# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111759 -> 111341) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.122 / 105.580 / 226.007 / 309.926 |
| MSPT mean, ms | 75.462 |
| TPS estimate (1000/p50) | 16.1 |
| heap used / max, MB | 1928.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12164` |
| 2 | 7.99% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.97% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18306` |
| 4 | 4.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10622` |
| 5 | 4.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.71% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16945` |
| 7 | 2.43% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.57% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.48% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.18% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6693` |
| 12 | 0.91% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 13 | 0.91% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9481` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 15 | 0.88% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

