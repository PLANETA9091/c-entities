# Baseline run: `items-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63031 -> 63031) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 63.357 / 110.131 / 235.362 / 296.819 |
| MSPT mean, ms | 76.851 |
| TPS estimate (1000/p50) | 15.8 |
| heap used / max, MB | 1535.9 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 16.21% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 3 | 6.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.47% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.83% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 7 | 2.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14753` |
| 8 | 2.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 9 | 2.13% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25487` |
| 10 | 1.83% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.77% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12540` |
| 13 | 1.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.31% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.06% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |

