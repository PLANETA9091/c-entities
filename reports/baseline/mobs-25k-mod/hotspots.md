# JVM hotspots (JFR ExecutionSample)

Samples: 21854

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.75% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.62% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 5 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 6 | 1.47% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 7 | 1.44% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 1.37% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 9 | 0.92% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 10 | 0.86% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 11 | 0.85% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 0.83% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 13 | 0.79% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 14 | 0.72% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25080` |
| 15 | 0.72% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 16 | 0.72% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 17 | 0.71% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 18 | 0.69% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25026` |
| 20 | 0.67% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 901` |
| 21 | 0.62% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 22 | 0.62% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 23 | 0.61% | `io.netty.channel.AbstractChannelHandlerContext.isNotValidPromise(ChannelPromise, boolean) line: 895` |
| 24 | 0.59% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 25 | 0.57% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 26 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.54% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 28 | 0.53% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |
| 29 | 0.52% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 30 | 0.49% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15390` |
| 31 | 0.47% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 32 | 0.47% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 16958` |
| 33 | 0.46% | `java.util.HashMap.getNode(Object) line: 586` |
| 34 | 0.46% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 35 | 0.45% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 36 | 0.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 37 | 0.41% | `java.util.EnumMap.get(Object) line: 248` |
| 38 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 39 | 0.39% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 40 | 0.38% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 41 | 0.38% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 42 | 0.38% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 43 | 0.38% | `net.minecraft.network.protocol.game.VecDelta$Stepped.stepCount() line: 104` |
| 44 | 0.37% | `java.util.ArrayDeque.size() line: 647` |
| 45 | 0.37% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 46 | 0.36% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 47 | 0.35% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15221` |
| 48 | 0.35% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 49 | 0.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 50 | 0.33% | `it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap$ValuesCollection.forEach(Consumer) line: 698` |
| 51 | 0.33% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 52 | 0.33% | `java.net.InetAddress.toString() line: 867` |
| 53 | 0.32% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16030` |
| 54 | 0.32% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 55 | 0.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15468` |
| 56 | 0.31% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 57 | 0.30% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 58 | 0.29% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 15043` |
| 59 | 0.28% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 60 | 0.28% | `dev.planeta9091.centities.CeHooks.setConverting$(Object, boolean) line: 28495` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 2.01% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23558` |
| 3 | 1.97% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 4 | 1.81% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 5 | 1.62% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 6 | 1.57% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 7 | 1.52% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 8 | 1.45% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 9 | 1.29% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16999` |
| 10 | 1.27% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15483` |
| 11 | 1.07% | `net.minecraft.world.entity.Entity.push(double, double, double, Entity) line: 2515` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26055` |
| 13 | 1.05% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 14 | 1.04% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 16 | 0.83% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24924` |
| 17 | 0.76% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15468` |
| 18 | 0.72% | `java.util.concurrent.locks.StampedLock.unlockWrite(long) line: 656` |
| 19 | 0.72% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24988` |
| 21 | 0.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14713` |
| 22 | 0.64% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 23 | 0.63% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 24 | 0.61% | `io.netty.channel.AbstractChannelHandlerContext.validateWrite(Object, ChannelPromise) line: 846` |
| 25 | 0.60% | `net.minecraft.world.entity.EntityFluidInteraction.update(Entity, boolean) line: 39` |
| 26 | 0.60% | `dev.planeta9091.centities.CeHooks.pushDispatch(Entity) line: 7494` |
| 27 | 0.59% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 28 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.sendToTrackingPlayers(Packet) line: 1370` |
| 29 | 0.58% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 30 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |

GC pauses: 0, total 0 ms

