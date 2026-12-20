# Baseline run: `mobs-25k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23268 -> 18673) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 440.656 / 640.073 / 798.706 / 947.841 |
| MSPT mean, ms | 472.422 |
| TPS estimate (1000/p50) | 2.3 |
| heap used / max, MB | 1959.8 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 2.69% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 1.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 0.97% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 4 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 5 | 0.89% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 6 | 0.89% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.83% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 8 | 0.79% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 9 | 0.79% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.77% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 11 | 0.77% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 12 | 0.76% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 13 | 0.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.67% | `dev.planeta9091.centities.CeHooks.setTicksFrozen$(Entity, int) line: 25957` |
| 15 | 0.65% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |

