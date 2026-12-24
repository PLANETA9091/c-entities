# JVM hotspots (JFR ExecutionSample)

Samples: 24277

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.00% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.09% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.43% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.33% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 1.19% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 6 | 1.01% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 7 | 0.94% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 0.92% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 9 | 0.82% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 10 | 0.79% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 11 | 0.77% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25036` |
| 12 | 0.75% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 13 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 14 | 0.69% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25231` |
| 15 | 0.69% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25090` |
| 16 | 0.68% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 17 | 0.63% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 18 | 0.62% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 19 | 0.61% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 20 | 0.61% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 21 | 0.61% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 22 | 0.59% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 23 | 0.52% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |
| 24 | 0.48% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15400` |
| 25 | 0.48% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 15053` |
| 27 | 0.43% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 28 | 0.42% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 29 | 0.42% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 30 | 0.41% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 31 | 0.40% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15231` |
| 32 | 0.40% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 33 | 0.40% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 34 | 0.39% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 35 | 0.38% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5940` |
| 36 | 0.38% | `jdk.internal.util.ArraysSupport.hashCodeOfUnsigned(byte[], int, int, int) line: 273` |
| 37 | 0.38% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 38 | 0.37% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 39 | 0.37% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 40 | 0.37% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 41 | 0.37% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21218` |
| 42 | 0.37% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 43 | 0.36% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 44 | 0.35% | `java.lang.Enum.ordinal() line: 128` |
| 45 | 0.33% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 46 | 0.32% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 47 | 0.31% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 506` |
| 48 | 0.30% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 49 | 0.30% | `io.netty.channel.epoll.AbstractEpollStreamChannel.filterOutboundMessage(Object) line: 526` |
| 50 | 0.30% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 901` |
| 51 | 0.30% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5921` |
| 52 | 0.30% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 53 | 0.30% | `java.util.ArrayDeque.size() line: 647` |
| 54 | 0.29% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15478` |
| 55 | 0.28% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 56 | 0.28% | `java.util.EnumMap.get(Object) line: 248` |
| 57 | 0.28% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 58 | 0.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 59 | 0.27% | `java.util.HashMap.getNode(Object) line: 586` |
| 60 | 0.27% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.09% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 2.05% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 3 | 1.59% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23568` |
| 4 | 1.54% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 1.48% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 6 | 1.35% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 1.18% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 8 | 1.15% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 1.09% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 10 | 0.96% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 11 | 0.87% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3615` |
| 12 | 0.87% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 13 | 0.87% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26065` |
| 14 | 0.85% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15493` |
| 15 | 0.84% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 17009` |
| 16 | 0.79% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 17 | 0.76% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15478` |
| 19 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 20 | 0.74% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 21 | 0.72% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24934` |
| 23 | 0.64% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 24 | 0.63% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 25 | 0.63% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 26 | 0.61% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 27 | 0.61% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 28 | 0.61% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 29 | 0.60% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 15569` |
| 30 | 0.59% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |

GC pauses: 0, total 0 ms

