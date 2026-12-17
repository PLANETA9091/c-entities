# JVM hotspots (JFR ExecutionSample)

Samples: 43838

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 34.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5015` |
| 2 | 5.11% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5087` |
| 3 | 1.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.44% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5014` |
| 5 | 1.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4997` |
| 6 | 1.09% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 0.81% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 8 | 0.81% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 9 | 0.67% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.63% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 11 | 0.60% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 12 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 13 | 0.57% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 14 | 0.55% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 15 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 16 | 0.51% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5029` |
| 17 | 0.43% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 18 | 0.39% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 19 | 0.39% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 20 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 21 | 0.35% | `java.util.HashMap.getNode(Object) line: 586` |
| 22 | 0.33% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 23 | 0.32% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 24 | 0.31% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13190` |
| 25 | 0.31% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 26 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 27 | 0.30% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 28 | 0.29% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 29 | 0.29% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 30 | 0.27% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 31 | 0.26% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 32 | 0.25% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 33 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 34 | 0.22% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13021` |
| 35 | 0.21% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 12843` |
| 36 | 0.21% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 37 | 0.20% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 38 | 0.20% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 39 | 0.20% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 40 | 0.20% | `java.util.Arrays.copyOfRange(byte[], int, int) line: 3843` |
| 41 | 0.20% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 42 | 0.19% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 13830` |
| 43 | 0.19% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 44 | 0.19% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 45 | 0.19% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 46 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 47 | 0.19% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 48 | 0.18% | `java.lang.Enum.ordinal() line: 128` |
| 49 | 0.18% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 50 | 0.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 51 | 0.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 52 | 0.17% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 53 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 54 | 0.17% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 55 | 0.17% | `com.viaversion.viaversion.api.type.types.ShortType.read(ByteBuf) line: 50` |
| 56 | 0.16% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.writeProcessedValues(ByteBuf) line: 297` |
| 57 | 0.16% | `jdk.internal.foreign.MemorySessionImpl.checkValidStateRaw() line: 200` |
| 58 | 0.16% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 59 | 0.16% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 60 | 0.16% | `java.util.EnumMap.get(Object) line: 248` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 42.79% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2885` |
| 2 | 1.09% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 0.89% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 0.84% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 5 | 0.84% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 0.83% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 7 | 0.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20893` |
| 8 | 0.68% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 0.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20769` |
| 10 | 0.60% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 11 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 12 | 0.59% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 13 | 0.56% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 14 | 0.56% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 15 | 0.56% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 16 | 0.47% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13283` |
| 17 | 0.46% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14432` |
| 18 | 0.44% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 19 | 0.42% | `com.viaversion.viaversion.protocol.ProtocolPipelineImpl.transform(Direction, State, PacketWrapper) line: 110` |
| 20 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13268` |
| 21 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 22 | 0.38% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 23 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 24 | 0.36% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 25 | 0.36% | `java.util.HashMap.get(Object) line: 565` |
| 26 | 0.35% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 27 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 28 | 0.32% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 29 | 0.31% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 30 | 0.30% | `net.minecraft.world.entity.LivingEntity.travel(Vec3)` |

GC pauses: 0, total 0 ms

