# JVM hotspots (JFR ExecutionSample)

Samples: 27077

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 2.50% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.29% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 3 | 1.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.19% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 5 | 1.09% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 6 | 1.06% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 7 | 1.04% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 8 | 0.99% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 9 | 0.94% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 10 | 0.89% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 11 | 0.82% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 12 | 0.82% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.80% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 14 | 0.78% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14333` |
| 15 | 0.78% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 16 | 0.77% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 17 | 0.76% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 18 | 0.76% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14411` |
| 19 | 0.75% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 20 | 0.71% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 21 | 0.68% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 22 | 0.66% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getModifier(Identifier) line: 66` |
| 23 | 0.65% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 24 | 0.62% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14164` |
| 25 | 0.61% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 26 | 0.60% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3708` |
| 27 | 0.54% | `net.minecraft.world.entity.ai.control.MoveControl.tick() line: 97` |
| 28 | 0.54% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 14973` |
| 29 | 0.53% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 13986` |
| 30 | 0.51% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21834` |
| 31 | 0.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 32 | 0.48% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 33 | 0.48% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22382` |
| 34 | 0.47% | `java.util.HashMap.getNode(Object) line: 586` |
| 35 | 0.47% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 36 | 0.47% | `java.util.ArrayDeque.size() line: 647` |
| 37 | 0.47% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 38 | 0.44% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 39 | 0.43% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 40 | 0.42% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 41 | 0.38% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 42 | 0.37% | `it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.get(Object) line: 323` |
| 43 | 0.37% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 15533` |
| 44 | 0.37% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 45 | 0.37% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 46 | 0.36% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 47 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$hasPlayers() line: 1347` |
| 48 | 0.35% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 49 | 0.35% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 15534` |
| 50 | 0.35% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 51 | 0.35% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 15574` |
| 52 | 0.35% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 53 | 0.33% | `dev.planeta9091.centities.CeHooks.aiShadowPeek(Object) line: 14013` |
| 54 | 0.32% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 55 | 0.32% | `java.lang.invoke.VarHandleLongs$Array.getVolatile(VarHandle, Object, int) line: 769` |
| 56 | 0.31% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 57 | 0.31% | `net.minecraft.world.level.pathfinder.Path.isDone() line: 63` |
| 58 | 0.31% | `java.util.EnumMap$EnumMapIterator.hasNext() line: 523` |
| 59 | 0.31% | `io.netty.channel.AbstractChannelHandlerContext.write(Object, ChannelPromise) line: 737` |
| 60 | 0.30% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.31% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 2 | 1.87% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 1.84% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 4 | 1.69% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 5 | 1.62% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22392` |
| 6 | 1.60% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14426` |
| 7 | 1.25% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 8 | 1.19% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 9 | 1.18% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 15575` |
| 10 | 1.13% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 11 | 1.08% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 12 | 1.05% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntities(Class, Entity, AABB, List, Predicate) line: 722` |
| 13 | 0.99% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 14 | 0.94% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14411` |
| 15 | 0.91% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 16 | 0.89% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 17 | 0.88% | `dev.planeta9091.centities.CeHooks.goalSelectorTickRunning(GoalSelector, boolean) line: 14502` |
| 18 | 0.81% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18995` |
| 20 | 0.74% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14332` |
| 21 | 0.73% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 22 | 0.71% | `net.minecraft.world.entity.Mob.aiStep() line: 538` |
| 23 | 0.69% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21721` |
| 24 | 0.68% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 25 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23656` |
| 26 | 0.67% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 27 | 0.66% | `net.minecraft.world.entity.LivingEntity.removeFrost() line: 558` |
| 28 | 0.66% | `net.minecraft.world.entity.Mob.serverAiStep() line: 858` |
| 29 | 0.65% | `net.minecraft.world.entity.ai.sensing.Sensing.tick()` |
| 30 | 0.63% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18983` |

GC pauses: 0, total 0 ms

