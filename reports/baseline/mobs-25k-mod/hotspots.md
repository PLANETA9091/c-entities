# JVM hotspots (JFR ExecutionSample)

Samples: 22410

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.73% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 2.30% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 1.88% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 4 | 1.71% | `dev.planeta9091.centities.CeHooks.setTicksFrozen$(Entity, int) line: 26155` |
| 5 | 1.39% | `java.lang.invoke.VarHandleInts$FieldInstanceReadWrite.compareAndSet(VarHandle, Object, int, int) line: 178` |
| 6 | 1.32% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 7 | 1.12% | `io.netty.channel.ChannelOutboundBuffer.forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor) line: 805` |
| 8 | 1.00% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 9 | 0.97% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 5799` |
| 10 | 0.96% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 82` |
| 11 | 0.96% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 12 | 0.95% | `net.minecraft.world.entity.ai.goal.WrappedGoal.getFlags() line: 73` |
| 13 | 0.84% | `java.util.concurrent.atomic.AtomicLongFieldUpdater$CASUpdater.compareAndSet(Object, long, long) line: 444` |
| 14 | 0.84% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.83% | `it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next() line: 989` |
| 16 | 0.83% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 17 | 0.77% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 18 | 0.76% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.get(Object) line: 323` |
| 19 | 0.75% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22737` |
| 20 | 0.72% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTaskFrom(Queue) line: 289` |
| 21 | 0.67% | `net.minecraft.world.entity.Entity.setDeltaMovement(Vec3) line: 5079` |
| 22 | 0.67% | `net.minecraft.network.codec.StreamCodec$1.encode(Object, Object) line: 32` |
| 23 | 0.66% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 13001` |
| 24 | 0.66% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.64% | `ca.spottedleaf.moonrise.common.set.OptimizedSmallEnumSet.getBackingSet() line: 62` |
| 26 | 0.62% | `java.util.HashMap.getNode(Object) line: 586` |
| 27 | 0.62% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 28 | 0.59% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.58% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14786` |
| 30 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Class, Entity, AABB, List, Predicate) line: 381` |
| 31 | 0.53% | `java.util.concurrent.atomic.AtomicInteger.set(int) line: 101` |
| 32 | 0.50% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14864` |
| 33 | 0.49% | `net.minecraft.world.entity.Entity.applyEffectsFromBlocks() line: 1420` |
| 34 | 0.47% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 16354` |
| 35 | 0.45% | `net.minecraft.world.entity.Entity.getOnPos(float) line: 1575` |
| 36 | 0.44% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 37 | 0.43% | `dev.planeta9091.centities.CeHooks.sensingTick$(Sensing) line: 15426` |
| 38 | 0.42% | `net.minecraft.world.entity.ai.attributes.AttributeInstance.getValue() line: 140` |
| 39 | 0.41% | `java.util.concurrent.locks.StampedLock.releaseWrite(long) line: 462` |
| 40 | 0.38% | `java.util.concurrent.locks.StampedLock.casState(long, long) line: 424` |
| 41 | 0.37% | `dev.planeta9091.centities.CeHooks.tickRunningImpl(GoalSelector, boolean) line: 14617` |
| 42 | 0.37% | `net.minecraft.core.Vec3i.getX() line: 63` |
| 43 | 0.37% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 44 | 0.36% | `dev.planeta9091.centities.CeHooks.flushAllEmpty(Map, Map, Map) line: 16353` |
| 45 | 0.35% | `dev.planeta9091.centities.CeHooks.shadowOf(Object) line: 14439` |
| 46 | 0.34% | `net.minecraft.world.phys.Vec3.add(double, double, double) line: 123` |
| 47 | 0.34% | `com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply(Direction, State, List) line: 491` |
| 48 | 0.34% | `com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.encode(ChannelHandlerContext, Object, List) line: 38` |
| 49 | 0.33% | `io.netty.buffer.AbstractByteBuf.writeBytes(ByteBuf, int, int) line: 1111` |
| 50 | 0.33% | `com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.get(int) line: 327` |
| 51 | 0.33% | `net.minecraft.world.entity.Mob.serverAiStep() line: 831` |
| 52 | 0.31% | `net.minecraft.core.component.DataComponentPatch.getFromPatchAndPrototype(Reference2ObjectMap, DataComponentGetter, DataComponentType) line: 167` |
| 53 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 54 | 0.30% | `net.minecraft.world.entity.Entity.checkInsideBlocks(List, InsideBlockEffectApplier$StepBasedCollector) line: 1867` |
| 55 | 0.30% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getInstance(Holder) line: 46` |
| 56 | 0.29% | `java.util.ArrayDeque.size() line: 647` |
| 57 | 0.28% | `net.minecraft.world.phys.Vec3.<init>(double, double, double) line: 74` |
| 58 | 0.28% | `net.minecraft.network.protocol.game.VecDelta$Stepped.stepCount() line: 104` |
| 59 | 0.28% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 60 | 0.27% | `net.minecraft.world.item.ItemStack.getDamageValue() line: 584` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 2.30% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 2 | 1.92% | `net.minecraft.world.entity.LivingEntity.getAttributeValue(Holder) line: 2822` |
| 3 | 1.79% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 4 | 1.71% | `net.minecraft.world.entity.Entity.setTicksFrozen(int)` |
| 5 | 1.59% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 6 | 1.46% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23383` |
| 7 | 1.45% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3516` |
| 8 | 1.42% | `io.netty.channel.AbstractChannel$AbstractUnsafe.flush() line: 757` |
| 9 | 1.42% | `net.minecraft.world.entity.ai.goal.GoalSelector.tick()` |
| 10 | 1.39% | `io.netty.util.internal.RefCnt$VarHandleRefCnt.release0(RefCnt, int) line: 371` |
| 11 | 1.37% | `dev.planeta9091.centities.CeHooks.flushStep$(Object, Map, Map, Map, List) line: 16395` |
| 12 | 1.37% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22591` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14879` |
| 14 | 1.31% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10394` |
| 15 | 1.21% | `io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple(ChannelOutboundBuffer) line: 513` |
| 16 | 1.08% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 17 | 0.96% | `com.viaversion.viaversion.api.type.types.VarIntType.read(ByteBuf) line: 32` |
| 18 | 0.89% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12951` |
| 19 | 0.87% | `dev.planeta9091.centities.CeHooks.goalSelectorTick(GoalSelector) line: 14864` |
| 20 | 0.85% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 21 | 0.81% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 22 | 0.81% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3740` |
| 23 | 0.79% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getValue(Holder) line: 59` |
| 24 | 0.72% | `io.netty.util.concurrent.SingleThreadEventExecutor.pollTask() line: 284` |
| 25 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 221` |
| 26 | 0.69% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 27 | 0.68% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 23852` |
| 28 | 0.67% | `net.minecraft.network.codec.StreamCodec$8.encode(Object, Object) line: 155` |
| 29 | 0.62% | `java.util.HashMap.get(Object) line: 565` |
| 30 | 0.58% | `net.minecraft.world.entity.LivingEntity.aiStep() line: 3793` |

GC pauses: 0, total 0 ms

