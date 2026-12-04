# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111732 -> 111281) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 60.004 / 111.581 / 222.710 / 356.203 |
| MSPT mean, ms | 73.828 |
| TPS estimate (1000/p50) | 16.7 |
| heap used / max, MB | 1909.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 2 | 6.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.46% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17821` |
| 4 | 3.18% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17855` |
| 5 | 2.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10329` |
| 7 | 1.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 8 | 1.62% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16483` |
| 9 | 1.59% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 10 | 1.48% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.45% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6673` |
| 12 | 1.44% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.44% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 15 | 1.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |

