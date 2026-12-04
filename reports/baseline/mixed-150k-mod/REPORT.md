# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111888 -> 111330) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 61.680 / 103.479 / 269.731 / 400.545 |
| MSPT mean, ms | 76.948 |
| TPS estimate (1000/p50) | 16.2 |
| heap used / max, MB | 2064.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 9.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11689` |
| 2 | 6.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17838` |
| 3 | 5.88% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10346` |
| 5 | 3.43% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 7 | 2.54% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.56% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.44% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7427` |
| 10 | 1.35% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 12 | 1.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17872` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 15 | 0.87% | `net.minecraft.world.entity.Entity.getType() line: 633` |

