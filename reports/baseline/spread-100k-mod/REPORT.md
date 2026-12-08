# Baseline run: `spread-100k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88742 -> 88616) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 48.646 / 77.053 / 188.307 / 319.210 |
| MSPT mean, ms | 57.823 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2126.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 8.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 6.21% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.48% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 3.01% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.07% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18755` |
| 7 | 1.98% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.91% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.75% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 11 | 1.33% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.05% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.05% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.90% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 0.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |

