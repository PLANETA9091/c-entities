# Baseline run: `mixed-150k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111745 -> 111344) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 129.066 / 179.846 / 385.990 / 464.464 |
| MSPT mean, ms | 146.917 |
| TPS estimate (1000/p50) | 7.7 |
| heap used / max, MB | 2070.2 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 19.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.41% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22744` |
| 3 | 6.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.57% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23853` |
| 6 | 3.36% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 7 | 2.44% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 2.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14070` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23349` |
| 10 | 1.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12301` |
| 12 | 1.42% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 13 | 1.42% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.17% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.14% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

