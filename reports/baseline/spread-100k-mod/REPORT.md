# Baseline run: `spread-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 59941 / stands 20059 / zombies 20000) (merge shrink: 88682 -> 88551) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 58.389 / 111.640 / 207.516 / 255.820 |
| MSPT mean, ms | 70.573 |
| TPS estimate (1000/p50) | 17.1 |
| heap used / max, MB | 2127.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.11% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14674` |
| 3 | 3.64% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 4 | 3.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 6 | 2.28% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.00% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 8 | 1.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27161` |
| 10 | 1.42% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 13 | 1.10% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 15 | 1.05% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |

