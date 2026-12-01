# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111912 -> 111417) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 75.466 / 142.039 / 278.307 / 375.441 |
| MSPT mean, ms | 92.929 |
| TPS estimate (1000/p50) | 13.3 |
| heap used / max, MB | 1894.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 7.49% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17809` |
| 4 | 3.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 5 | 3.37% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16471` |
| 6 | 3.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.52% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.68% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.61% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 11 | 1.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17843` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 13 | 1.15% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.10% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.94% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |

