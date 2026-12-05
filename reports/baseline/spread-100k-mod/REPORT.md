# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88765 -> 88643) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 40.913 / 64.895 / 158.986 / 298.469 |
| MSPT mean, ms | 48.635 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2120.3 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12048` |
| 2 | 6.19% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10537` |
| 4 | 3.13% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.41% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18198` |
| 6 | 2.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18232` |
| 7 | 2.26% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 2.13% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 9 | 1.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12052` |
| 10 | 1.73% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 18024` |
| 11 | 1.71% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16860` |
| 12 | 1.28% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.28% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 1.08% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7436` |
| 15 | 1.05% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |

