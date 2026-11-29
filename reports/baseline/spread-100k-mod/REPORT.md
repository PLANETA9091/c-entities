# Baseline run: `spread-100k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88821 -> 88709) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 47.411 / 80.210 / 209.002 / 339.775 |
| MSPT mean, ms | 58.061 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 2003.5 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11395` |
| 2 | 4.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10105` |
| 3 | 4.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.00% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.57% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.49% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 1.96% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15870` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17150` |
| 9 | 1.50% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9762` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7284` |
| 12 | 1.21% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.20% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 14 | 1.10% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6543` |

