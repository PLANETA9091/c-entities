# JVM hotspots (JFR ExecutionSample)

Samples: 51093

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 29.21% | `net.minecraft.world.entity.EntitySelector.lambda$static$4(Entity) line: 17` |
| 2 | 3.89% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5153` |
| 3 | 1.16% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5080` |
| 4 | 1.13% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 0.83% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5095` |
| 7 | 0.72% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.65% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 9 | 0.60% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5064` |
| 10 | 0.54% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 11 | 0.52% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 12 | 0.48% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 13 | 0.47% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 14 | 0.42% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 15 | 0.42% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 16 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 17 | 0.40% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 18 | 0.39% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 19 | 0.38% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5081` |
| 20 | 0.36% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.35% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 22 | 0.34% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 23 | 0.33% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 24 | 0.32% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 25 | 0.32% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 26 | 0.30% | `java.util.EnumMap.get(Object) line: 248` |
| 27 | 0.28% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 28 | 0.28% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 29 | 0.27% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 30 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 31 | 0.26% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 32 | 0.26% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 33 | 0.25% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 34 | 0.25% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13650` |
| 35 | 0.25% | `net.minecraft.world.item.enchantment.Enchantment.entityContext(ServerLevel, int, Entity, Vec3) line: 509` |
| 36 | 0.25% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13819` |
| 37 | 0.24% | `java.util.concurrent.ConcurrentHashMap.computeIfAbsent(Object, Function) line: 1737` |
| 38 | 0.24% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 39 | 0.24% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 13472` |
| 40 | 0.24% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 41 | 0.24% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 42 | 0.23% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 43 | 0.23% | `java.lang.Enum.ordinal() line: 128` |
| 44 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 45 | 0.23% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5063` |
| 46 | 0.22% | `net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase.getShape(BlockGetter, BlockPos, CollisionContext) line: 867` |
| 47 | 0.22% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 48 | 0.21% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 49 | 0.21% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 50 | 0.20% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 51 | 0.20% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 52 | 0.20% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 53 | 0.20% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 54 | 0.20% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 55 | 0.19% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5062` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 58 | 0.18% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 59 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 60 | 0.18% | `java.lang.ThreadLocal$ThreadLocalMap.getEntry(ThreadLocal) line: 486` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 29.21% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 2 | 7.63% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2938` |
| 3 | 1.08% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 0.86% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.83% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21431` |
| 6 | 0.75% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 0.68% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 8 | 0.64% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 9 | 0.59% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 10 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22102` |
| 11 | 0.56% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 12 | 0.51% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 13 | 0.44% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 14 | 0.43% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13897` |
| 15 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 16 | 0.42% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 17 | 0.41% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 18 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 19 | 0.40% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 20 | 0.40% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 21 | 0.38% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 22 | 0.38% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13912` |
| 23 | 0.38% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 24 | 0.37% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 15061` |
| 25 | 0.37% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18469` |
| 26 | 0.36% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 27 | 0.36% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13818` |
| 28 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 29 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13988` |
| 30 | 0.33% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18481` |

GC pauses: 0, total 0 ms

