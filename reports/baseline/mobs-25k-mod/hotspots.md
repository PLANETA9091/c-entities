# JVM hotspots (JFR ExecutionSample)

Samples: 51346

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 38.38% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5048` |
| 2 | 3.67% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5120` |
| 3 | 1.69% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.12% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5047` |
| 5 | 1.11% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 6 | 0.85% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5030` |
| 7 | 0.66% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5038` |
| 8 | 0.61% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 9 | 0.59% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 0.57% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 11 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21767` |
| 12 | 0.51% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 13 | 0.48% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 14 | 0.48% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5029` |
| 15 | 0.48% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 16 | 0.47% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 324` |
| 17 | 0.47% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 18 | 0.45% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 19 | 0.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.42% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13457` |
| 21 | 0.42% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 22 | 0.41% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 23 | 0.41% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5062` |
| 24 | 0.39% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 25 | 0.38% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5080` |
| 26 | 0.38% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13288` |
| 27 | 0.35% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13535` |
| 28 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 29 | 0.34% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 30 | 0.33% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 31 | 0.33% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 32 | 0.30% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 13110` |
| 33 | 0.30% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 34 | 0.30% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 14097` |
| 35 | 0.28% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 36 | 0.28% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 37 | 0.27% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 38 | 0.25% | `java.util.AbstractCollection.containsAll(Collection) line: 310` |
| 39 | 0.25% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 13137` |
| 40 | 0.24% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 41 | 0.23% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 42 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 43 | 0.23% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 44 | 0.22% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 45 | 0.22% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 46 | 0.22% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 47 | 0.21% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 48 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 49 | 0.21% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 50 | 0.20% | `java.util.ArrayDeque.size() line: 647` |
| 51 | 0.20% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 52 | 0.19% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14658` |
| 53 | 0.19% | `net.minecraft.world.entity.InsideBlockEffectApplier$StepBasedCollector.flushStep()` |
| 54 | 0.19% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 55 | 0.19% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 56 | 0.19% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 14657` |
| 58 | 0.18% | `net.minecraft.world.level.pathfinder.Path.isDone() line: 63` |
| 59 | 0.18% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int) line: 1103` |
| 60 | 0.18% | `com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.encode(ChannelHandlerContext, Object, List) line: 38` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 46.17% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 2905` |
| 2 | 1.15% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 3 | 1.02% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 4 | 0.99% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 0.99% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 6 | 0.83% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13550` |
| 7 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21206` |
| 8 | 0.71% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 9 | 0.69% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 0.64% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 11 | 0.61% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 14699` |
| 12 | 0.59% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 13 | 0.57% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 14 | 0.56% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18086` |
| 15 | 0.54% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 13626` |
| 16 | 0.50% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 17 | 0.50% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 18 | 0.46% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13535` |
| 19 | 0.43% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 20 | 0.41% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 13456` |
| 21 | 0.41% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 22 | 0.39% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 23 | 0.38% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 24 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21082` |
| 25 | 0.34% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 13272` |
| 26 | 0.34% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 27 | 0.33% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 28 | 0.33% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18051` |
| 29 | 0.31% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3793` |
| 30 | 0.30% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |

GC pauses: 0, total 0 ms

