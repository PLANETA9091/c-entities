# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111943 -> 111425) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.547 / 117.766 / 261.957 / 394.869 |
| MSPT mean, ms | 79.964 |
| TPS estimate (1000/p50) | 15.7 |
| heap used / max, MB | 1853.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12093` |
| 2 | 6.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18248` |
| 3 | 5.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10582` |
| 5 | 3.49% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.78% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16905` |
| 8 | 1.38% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7442` |
| 10 | 1.27% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6677` |
| 12 | 1.05% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10271` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12155` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.85% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18282` |

