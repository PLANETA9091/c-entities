# JVM hotspots (JFR ExecutionSample)

Samples: 24083

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 3.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.54% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 4 | 1.46% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 5 | 1.31% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 6 | 1.26% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 7 | 0.94% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 0.93% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 9 | 0.91% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 10 | 0.83% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 11 | 0.78% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 12 | 0.74% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 13 | 0.74% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25105` |
| 14 | 0.74% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 15 | 0.70% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 16 | 0.68% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 17 | 0.66% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25300` |
| 18 | 0.65% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25159` |
| 19 | 0.60% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5947` |
| 20 | 0.60% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 21 | 0.59% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15469` |
| 22 | 0.59% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 23 | 0.58% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 24 | 0.51% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 25 | 0.47% | `jdk.internal.util.ArraysSupport.hashCodeOfUnsigned(byte[], int, int, int) line: 273` |
| 26 | 0.46% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 27 | 0.44% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 28 | 0.43% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 15122` |
| 30 | 0.41% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 31 | 0.40% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 32 | 0.39% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 33 | 0.39% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 34 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.next() line: 524` |
| 35 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 36 | 0.36% | `java.util.HashMap.getNode(Object) line: 586` |
| 37 | 0.35% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 38 | 0.35% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21287` |
| 39 | 0.34% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, boolean, ChannelPromise) line: 798` |
| 40 | 0.34% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 41 | 0.34% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 42 | 0.33% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 43 | 0.33% | `io.netty.buffer.AbstractByteBuf.ensureAccessible() line: 1479` |
| 44 | 0.32% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 15300` |
| 45 | 0.32% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 46 | 0.31% | `net.minecraft.world.level.pathfinder.Path.getNextNodePos() line: 113` |
| 47 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 48 | 0.29% | `net.minecraft.world.item.ItemStack.getDamageValue() line: 584` |
| 49 | 0.29% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 506` |
| 50 | 0.29% | `io.netty.channel.AbstractChannelHandlerContext.isNotValidPromise(ChannelPromise, boolean) line: 895` |
| 51 | 0.29% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 52 | 0.29% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 53 | 0.29% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 16109` |
| 54 | 0.28% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 55 | 0.28% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15547` |
| 56 | 0.27% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 57 | 0.27% | `java.util.ArrayDeque.size() line: 647` |
| 58 | 0.27% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 59 | 0.27% | `java.net.InetAddress.toString() line: 867` |
| 60 | 0.26% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.06% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 1.87% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 3 | 1.62% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23637` |
| 4 | 1.58% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 5 | 1.57% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 6 | 1.48% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 7 | 1.35% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 8 | 1.20% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 9 | 1.15% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10542` |
| 10 | 1.01% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 11 | 0.89% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26134` |
| 12 | 0.88% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26204` |
| 13 | 0.86% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 17078` |
| 14 | 0.83% | `io.netty.util.concurrent.MpscIntQueue$MpscAtomicIntegerArrayQueue.offer(int) line: 163` |
| 15 | 0.81% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 16 | 0.81% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3622` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15562` |
| 18 | 0.77% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15547` |
| 19 | 0.76% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 20 | 0.76% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25003` |
| 22 | 0.73% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 289` |
| 23 | 0.71% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 24 | 0.70% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 25 | 0.68% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 26 | 0.60% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25067` |
| 27 | 0.60% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 28 | 0.59% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 29 | 0.56% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 15468` |
| 30 | 0.53% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |

GC pauses: 0, total 0 ms

