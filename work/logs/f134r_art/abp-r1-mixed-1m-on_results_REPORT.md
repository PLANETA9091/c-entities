# Baseline run: `abp-r1-mixed-1m-on`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 1000000 (items 699920 / stands 199850 / zombies 100230) (merge shrink: 748643 -> 748643) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 1998.082 / 3036.014 / 6234.825 / 6346.939 |
| MSPT mean, ms | 2197.582 |
| TPS estimate (1000/p50) | 0.5 |
| heap used / max, MB | 6734.3 / 8192.0 |
| measured ticks | 60 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 6.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12340` |
| 3 | 2.74% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.66% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.40% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.removeEntity(Entity, int) line: 314` |
| 6 | 2.21% | `java.util.HashMap.getNode(Object) line: 586` |
| 7 | 1.89% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 8 | 1.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 10 | 1.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.51% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.34% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.moveEntity(Entity) line: 546` |
| 14 | 1.23% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 15 | 1.01% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |

