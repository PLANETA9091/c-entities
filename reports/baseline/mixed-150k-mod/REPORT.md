# Baseline run: `mixed-150k-mod`

Server: `26.3-265-26549c0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111680 -> 111336) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 52.749 / 75.578 / 219.964 / 299.445 |
| MSPT mean, ms | 64.008 |
| TPS estimate (1000/p50) | 19.0 |
| heap used / max, MB | 2018.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 7.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.36% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 4 | 3.49% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 6 | 2.76% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 7 | 2.18% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.96% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.90% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 11 | 1.45% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6255` |
| 12 | 1.42% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 13 | 1.22% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 15 | 0.98% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |

