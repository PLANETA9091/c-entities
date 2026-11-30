# Baseline run: `mixed-150k-mod`

Server: `26.3-270-98df9e0 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111745 -> 111330) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 51.708 / 82.188 / 203.655 / 418.425 |
| MSPT mean, ms | 62.941 |
| TPS estimate (1000/p50) | 19.3 |
| heap used / max, MB | 1876.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 8.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17383` |
| 3 | 6.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11527` |
| 4 | 3.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11531` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10186` |
| 7 | 2.19% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 8 | 1.69% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16053` |
| 9 | 1.61% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17417` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6602` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11589` |
| 13 | 1.14% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.98% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.97% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |

