# Baseline run: `mixed-150k-mod`

Server: `26.3-273-f9a9898 (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111734 -> 111311) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 58.761 / 100.267 / 215.677 / 262.719 |
| MSPT mean, ms | 71.399 |
| TPS estimate (1000/p50) | 17.0 |
| heap used / max, MB | 1930.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 11.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 8.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 4 | 5.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 5 | 3.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16323` |
| 7 | 2.50% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.73% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.55% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 11 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11724` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17695` |
| 13 | 1.02% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.89% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

