# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111807 -> 111271) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 62.013 / 117.476 / 241.094 / 386.210 |
| MSPT mean, ms | 78.111 |
| TPS estimate (1000/p50) | 16.1 |
| heap used / max, MB | 2354.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 7.41% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.84% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 4 | 3.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 5 | 3.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 6 | 3.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.72% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.54% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.48% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 10 | 1.33% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 12 | 1.28% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6678` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 14 | 1.19% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |

