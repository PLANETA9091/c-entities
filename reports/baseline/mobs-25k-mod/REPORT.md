# Baseline run: `mobs-25k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 25000 (items 0 / stands 0 / zombies 25000) (merge shrink: 23176 -> 18601) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 393.816 / 616.133 / 822.602 / 946.802 |
| MSPT mean, ms | 430.225 |
| TPS estimate (1000/p50) | 2.5 |
| heap used / max, MB | 1735.5 / 4096.0 |
| measured ticks | 600 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 2.39% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.12% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.41% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.41% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 1.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 6 | 0.96% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 7 | 0.95% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 8 | 0.88% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 9 | 0.85% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 10 | 0.84% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.83% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 12 | 0.76% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 13 | 0.75% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 14 | 0.71% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 15 | 0.69% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |

