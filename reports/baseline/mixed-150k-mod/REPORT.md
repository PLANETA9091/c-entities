# Baseline run: `mixed-150k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111689 -> 111314) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 51.106 / 79.614 / 228.203 / 306.527 |
| MSPT mean, ms | 62.615 |
| TPS estimate (1000/p50) | 19.6 |
| heap used / max, MB | 2237.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11268` |
| 2 | 6.64% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.64% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17023` |
| 4 | 3.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9928` |
| 6 | 2.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11272` |
| 7 | 2.10% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 8 | 2.00% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17042` |
| 9 | 1.91% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15743` |
| 10 | 1.42% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.24% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 12 | 1.17% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6420` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3623` |

