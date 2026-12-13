# JVM hotspots (JFR ExecutionSample)

Samples: 41616

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 31.77% | `net.minecraft.world.entity.EntitySelector.lambda$static$4(Entity) line: 17` |
| 2 | 5.22% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4967` |
| 3 | 1.64% | `java.util.HashMap.getNode(Object) line: 586` |
| 4 | 1.15% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4885` |
| 5 | 1.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 0.87% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 0.86% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4895` |
| 8 | 0.84% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 9 | 0.80% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 10 | 0.79% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 11 | 0.74% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 12 | 0.74% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 70` |
| 13 | 0.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19673` |
| 14 | 0.58% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4894` |
| 15 | 0.57% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 16 | 0.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 17 | 0.50% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 18 | 0.50% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 19 | 0.50% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 20 | 0.48% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4876` |
| 21 | 0.39% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 22 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 23 | 0.37% | `java.util.EnumMap.get(Object) line: 248` |
| 24 | 0.36% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 25 | 0.36% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 26 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 27 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 28 | 0.34% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13054` |
| 29 | 0.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 30 | 0.32% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 31 | 0.31% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 32 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 33 | 0.28% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 34 | 0.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4877` |
| 35 | 0.26% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 36 | 0.26% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 37 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 38 | 0.25% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 39 | 0.25% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 40 | 0.24% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 41 | 0.24% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 42 | 0.24% | `java.lang.Enum.ordinal() line: 128` |
| 43 | 0.23% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12707` |
| 44 | 0.23% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 45 | 0.22% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 12885` |
| 47 | 0.21% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 48 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 49 | 0.21% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 50 | 0.21% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 51 | 0.20% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 52 | 0.19% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 53 | 0.19% | `java.util.ArrayDeque.size() line: 647` |
| 54 | 0.19% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4927` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13694` |
| 57 | 0.17% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 58 | 0.17% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep() line: 77` |
| 59 | 0.17% | `dev.planeta9091.centities.CeHooks.mobTravelNative(LivingEntity, Vec3) line: 8691` |
| 60 | 0.16% | `java.util.Arrays.copyOfRange(byte[], int, int) line: 3843` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 31.77% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 2 | 9.05% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2782` |
| 3 | 1.39% | `java.util.HashMap.containsKey(Object) line: 603` |
| 4 | 1.33% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 1.00% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 0.94% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.applyAndClear(Entity) line: 54` |
| 7 | 0.83% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 8 | 0.83% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 9 | 0.81% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 10 | 0.74% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19862` |
| 11 | 0.67% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 12 | 0.64% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 13 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 14 | 0.51% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 15 | 0.49% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 16 | 0.48% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13147` |
| 17 | 0.45% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 18 | 0.43% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 19 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 20 | 0.40% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 21 | 0.40% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 22 | 0.40% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |
| 23 | 0.38% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 24 | 0.37% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13132` |
| 25 | 0.37% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 26 | 0.36% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 27 | 0.34% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 28 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 29 | 0.32% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 30 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13223` |

GC pauses: 0, total 0 ms

