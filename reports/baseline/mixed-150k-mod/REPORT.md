# Baseline run: `mixed-150k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 150000 (items 105073 / stands 30072 / zombies 14855) (merge shrink: 111723 -> 111351) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 129.254 / 185.615 / 320.431 / 453.139 |
| MSPT mean, ms | 145.509 |
| TPS estimate (1000/p50) | 7.7 |
| heap used / max, MB | 2069.7 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 15.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 7.79% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 3 | 5.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.33% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 3.00% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 7 | 2.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14753` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25487` |
| 9 | 1.61% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.59% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 11 | 1.56% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.49% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 13 | 1.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 1.20% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 15 | 1.15% | `net.minecraft.world.level.ChunkPos.z() line: 20` |

