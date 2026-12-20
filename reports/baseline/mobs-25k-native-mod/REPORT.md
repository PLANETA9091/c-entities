# Baseline run: `mobs-25k-native-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 25056 -> 25041) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 31.042 / 49.088 / 127.825 / 239.650 |
| MSPT mean, ms | 39.494 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1778.7 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 7.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 4.02% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 3.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.71% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 6 | 2.65% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 7 | 2.26% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 8 | 1.25% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 9 | 1.22% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 10 | 1.22% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.16% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 1.01% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 0.98% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 14 | 0.86% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 15 | 0.80% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |

