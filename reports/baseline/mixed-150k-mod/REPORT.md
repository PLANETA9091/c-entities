# Baseline run: `mixed-150k-mod`

Server: `26.3-272-d749869 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111743 -> 111282) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 56.714 / 94.178 / 215.723 / 414.219 |
| MSPT mean, ms | 69.554 |
| TPS estimate (1000/p50) | 17.6 |
| heap used / max, MB | 2323.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 7.57% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 4 | 5.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 5 | 4.41% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.34% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 7 | 2.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.78% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.47% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 10 | 1.23% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.15% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11724` |
| 12 | 1.13% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 13 | 1.03% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.01% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.95% | `net.minecraft.world.entity.Entity.getType() line: 633` |

