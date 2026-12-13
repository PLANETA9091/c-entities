# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 63012 -> 63012) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 49.132 / 72.872 / 183.078 / 302.817 |
| MSPT mean, ms | 58.020 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1698.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 15.71% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 14.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 3 | 11.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 7.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12415` |
| 6 | 3.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 7 | 1.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.35% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 9 | 1.28% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 10 | 1.14% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7682` |
| 11 | 1.04% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 12 | 1.01% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.01% | `java.util.ArrayList$Itr.next() line: 1058` |
| 14 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.49% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |

