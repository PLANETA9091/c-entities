# JVM hotspots (JFR ExecutionSample)

Samples: 42069

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 31.00% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5015` |
| 2 | 5.65% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5087` |
| 3 | 1.10% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.08% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5005` |
| 5 | 1.01% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.01% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 7 | 0.89% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 8 | 0.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 9 | 0.61% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 10 | 0.60% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 11 | 0.57% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5014` |
| 12 | 0.56% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 13 | 0.56% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 14 | 0.53% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 15 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 16 | 0.51% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 17 | 0.51% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 18 | 0.51% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 19 | 0.43% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 20 | 0.43% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 21 | 0.43% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 22 | 0.43% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 23 | 0.37% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 24 | 0.37% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13177` |
| 25 | 0.36% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 26 | 0.35% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 27 | 0.32% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4996` |
| 28 | 0.30% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12830` |
| 29 | 0.29% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 30 | 0.28% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 31 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 32 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 33 | 0.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4997` |
| 34 | 0.25% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 35 | 0.25% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 36 | 0.24% | `java.util.HashMap.getNode(Object) line: 586` |
| 37 | 0.24% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 38 | 0.24% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 39 | 0.24% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 40 | 0.24% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 41 | 0.22% | `java.util.EnumMap.get(Object) line: 248` |
| 42 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 43 | 0.21% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 44 | 0.21% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 45 | 0.21% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 46 | 0.21% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 47 | 0.20% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 48 | 0.19% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13008` |
| 50 | 0.19% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 51 | 0.19% | `java.lang.Enum.ordinal() line: 128` |
| 52 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 53 | 0.18% | `java.util.ArrayDeque.size() line: 647` |
| 54 | 0.18% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 55 | 0.18% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13817` |
| 57 | 0.18% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14378` |
| 59 | 0.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 60 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 39.02% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2885` |
| 2 | 1.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 1.03% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 4 | 1.01% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 0.98% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 6 | 0.92% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 7 | 0.91% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20854` |
| 8 | 0.79% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 0.66% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 10 | 0.65% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 11 | 0.59% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17806` |
| 12 | 0.59% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 13 | 0.57% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 14 | 0.56% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 15 | 0.54% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14419` |
| 16 | 0.52% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13270` |
| 17 | 0.47% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 18 | 0.46% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13255` |
| 19 | 0.44% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 20 | 0.43% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 21 | 0.43% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 22 | 0.43% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 23 | 0.42% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 24 | 0.39% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13176` |
| 25 | 0.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 26 | 0.37% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 27 | 0.36% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 28 | 0.35% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 29 | 0.35% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 30 | 0.34% | `net.minecraft.world.entity.LivingEntity.handleRelativeFrictionAndCalculateMovement(Vec3, float) line: 3315` |

GC pauses: 0, total 0 ms

