# Baseline run: `items-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62998 -> 62998) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 51.035 / 77.580 / 198.164 / 247.430 |
| MSPT mean, ms | 61.216 |
| TPS estimate (1000/p50) | 19.6 |
| heap used / max, MB | 1512.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 17.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 3 | 7.40% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 7 | 2.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14684` |
| 8 | 1.84% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 9 | 1.83% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25418` |
| 10 | 1.82% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.67% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 13 | 1.31% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.97% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |

