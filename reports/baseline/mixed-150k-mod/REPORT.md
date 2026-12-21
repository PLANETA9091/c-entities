# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111723 -> 111307) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 134.014 / 189.376 / 306.545 / 525.269 |
| MSPT mean, ms | 147.892 |
| TPS estimate (1000/p50) | 7.5 |
| heap used / max, MB | 1983.8 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 20.66% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.60% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 3 | 5.83% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.37% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 6 | 3.30% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 2.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 8 | 2.05% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 9 | 1.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.49% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 11 | 1.46% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 12 | 1.45% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 14 | 1.34% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22843` |

