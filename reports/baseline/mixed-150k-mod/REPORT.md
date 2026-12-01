# Baseline run: `mixed-150k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111717 -> 111243) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.930 / 108.627 / 265.316 / 438.142 |
| MSPT mean, ms | 80.321 |
| TPS estimate (1000/p50) | 15.6 |
| heap used / max, MB | 2197.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 12.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 8.01% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.45% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 4 | 5.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 5 | 3.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.54% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.38% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 2.30% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 9 | 1.60% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 10 | 1.37% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 12 | 0.91% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.90% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.79% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |

