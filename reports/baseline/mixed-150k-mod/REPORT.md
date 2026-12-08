# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111694 -> 111301) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 57.185 / 96.504 / 199.168 / 357.800 |
| MSPT mean, ms | 69.145 |
| TPS estimate (1000/p50) | 17.5 |
| heap used / max, MB | 1834.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 7.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 4 | 4.25% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 6 | 2.48% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 7 | 2.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.71% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.58% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18726` |
| 10 | 1.57% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.52% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 14 | 1.06% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 1.05% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |

