# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88893 -> 88758) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 52.724 / 91.210 / 214.305 / 397.771 |
| MSPT mean, ms | 63.909 |
| TPS estimate (1000/p50) | 19.0 |
| heap used / max, MB | 2028.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12139` |
| 2 | 5.10% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.95% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10597` |
| 4 | 3.86% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.88% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.87% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.61% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.07% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7433` |
| 9 | 1.95% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 10 | 1.57% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10286` |
| 12 | 0.97% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 0.85% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 14 | 0.75% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 15 | 0.70% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |

