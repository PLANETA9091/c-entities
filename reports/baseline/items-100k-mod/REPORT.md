# Baseline run: `items-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63044 -> 63044) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 55.938 / 89.711 / 202.998 / 294.492 |
| MSPT mean, ms | 66.836 |
| TPS estimate (1000/p50) | 17.9 |
| heap used / max, MB | 1464.1 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 18.05% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.89% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 3 | 7.38% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 6.13% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 3.21% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 7 | 2.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14674` |
| 8 | 2.16% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25408` |
| 9 | 1.81% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 12 | 1.47% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.41% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.21% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.20% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |

