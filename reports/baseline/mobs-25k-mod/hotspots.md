# JVM hotspots (JFR ExecutionSample)

Samples: 24063

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.69% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 2 | 2.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 1.84% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5651` |
| 4 | 1.68% | `net.minecraft.core.BlockPos.betweenCornersInDirection(int, int, int, int, int, int, Vec3) line: 602` |
| 5 | 1.62% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.09% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 7 | 1.03% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 8 | 0.98% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 9 | 0.92% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 10 | 0.90% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.90% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 12 | 0.87% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.84% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 14 | 0.83% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 15 | 0.80% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 16 | 0.79% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 17 | 0.79% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 18 | 0.79% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 19 | 0.77% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 20 | 0.74% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14699` |
| 21 | 0.74% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 22 | 0.71% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14621` |
| 23 | 0.69% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 24 | 0.64% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 25 | 0.62% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14452` |
| 26 | 0.61% | `java.util.stream.MatchOps$MatchOp.evaluateSequential(PipelineHelper, Spliterator) line: 230` |
| 27 | 0.60% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 28 | 0.57% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 29 | 0.56% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 30 | 0.55% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14274` |
| 31 | 0.55% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 32 | 0.53% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 33 | 0.49% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 34 | 0.49% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 35 | 0.47% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 36 | 0.45% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 15261` |
| 37 | 0.43% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 15821` |
| 38 | 0.42% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 39 | 0.42% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 40 | 0.38% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 15822` |
| 41 | 0.37% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 42 | 0.37% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 43 | 0.36% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 44 | 0.35% | `jdk.internal.util.ArraysSupport.hashCodeOfUnsigned(byte[], int, int, int) line: 273` |
| 45 | 0.34% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 46 | 0.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 47 | 0.34% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 48 | 0.32% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 49 | 0.32% | `net.minecraft.world.level.pathfinder.Path.isDone() line: 63` |
| 50 | 0.32% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 51 | 0.32% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 52 | 0.30% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 53 | 0.29% | `java.util.ArrayDeque.size() line: 647` |
| 54 | 0.29% | `java.util.EnumMap$EnumMapIterator.hasNext() line: 523` |
| 55 | 0.28% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 56 | 0.28% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 57 | 0.27% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 14301` |
| 58 | 0.27% | `java.util.Optional.ifPresent(Consumer) line: 178` |
| 59 | 0.27% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 60 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.71% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 2 | 2.34% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3425` |
| 3 | 1.87% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 1.73% | `net.minecraft.core.BlockPos.betweenCornersInDirection(AABB, Vec3) line: 562` |
| 5 | 1.67% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14714` |
| 6 | 1.62% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.57% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 8 | 1.51% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22694` |
| 9 | 1.34% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 10 | 1.27% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 15863` |
| 11 | 1.19% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 12 | 1.07% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 13 | 0.98% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 14 | 0.96% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14699` |
| 15 | 0.95% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 16 | 0.92% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 14790` |
| 17 | 0.92% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 18 | 0.89% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 19 | 0.79% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19283` |
| 21 | 0.77% | `net.minecraft.world.entity.ai.control.MoveControl.tick() line: 97` |
| 22 | 0.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 23 | 0.72% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14620` |
| 24 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 25 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23958` |
| 26 | 0.66% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 27 | 0.64% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 28 | 0.61% | `java.util.stream.MatchOps$MatchOp.evaluateSequential(PipelineHelper, Spliterator) line: 196` |
| 29 | 0.61% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 30 | 0.60% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |

GC pauses: 0, total 0 ms

