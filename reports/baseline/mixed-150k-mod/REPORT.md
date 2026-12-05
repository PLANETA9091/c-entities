# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111830 -> 111287) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.557 / 108.684 / 251.757 / 401.870 |
| MSPT mean, ms | 78.148 |
| TPS estimate (1000/p50) | 16.0 |
| heap used / max, MB | 1981.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12048` |
| 2 | 6.49% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18198` |
| 3 | 6.14% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10537` |
| 5 | 3.31% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.71% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16860` |
| 7 | 2.66% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.69% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.41% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.27% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7436` |
| 12 | 1.15% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18232` |
| 13 | 1.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10226` |
| 14 | 0.83% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6671` |
| 15 | 0.81% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |

