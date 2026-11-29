# Baseline run: `spread-100k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88665 -> 88513) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 44.878 / 66.961 / 191.226 / 383.519 |
| MSPT mean, ms | 53.264 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2139.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11254` |
| 2 | 6.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9964` |
| 3 | 4.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.34% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.57% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 7 | 1.88% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.79% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |
| 9 | 1.51% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 10 | 1.45% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.36% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6402` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7143` |
| 13 | 1.17% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.17% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.83% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |

