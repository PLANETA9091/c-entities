# JVM hotspots (JFR ExecutionSample)

Samples: 9563

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.11% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14674` |
| 3 | 3.64% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23760` |
| 4 | 3.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 6 | 2.28% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.00% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25221` |
| 8 | 1.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27161` |
| 10 | 1.42% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26056` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 13 | 1.10% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 1.09% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 15 | 1.05% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 16 | 0.92% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.86% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 18 | 0.83% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 19 | 0.82% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 20 | 0.79% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 21 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12769` |
| 22 | 0.75% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 23 | 0.71% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 24 | 0.69% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24924` |
| 25 | 0.68% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27057` |
| 27 | 0.67% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21208` |
| 28 | 0.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27946` |
| 29 | 0.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14745` |
| 30 | 0.59% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24886` |
| 31 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27108` |
| 32 | 0.51% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 33 | 0.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8543` |
| 34 | 0.47% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 35 | 0.45% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18935` |
| 36 | 0.45% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25507` |
| 37 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 38 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14752` |
| 39 | 0.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18994` |
| 40 | 0.37% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 41 | 0.36% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26164` |
| 42 | 0.36% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9069` |
| 43 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 44 | 0.35% | `java.util.ArrayList$Itr.next() line: 1058` |
| 45 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 46 | 0.33% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 47 | 0.33% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26055` |
| 48 | 0.33% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 49 | 0.32% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 50 | 0.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 51 | 0.30% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25026` |
| 52 | 0.30% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11252` |
| 53 | 0.29% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 54 | 0.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11257` |
| 55 | 0.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 56 | 0.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23799` |
| 57 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 58 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9066` |
| 59 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 60 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.30% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.04% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24854` |
| 3 | 4.77% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23558` |
| 4 | 3.86% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 3.76% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.62% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23872` |
| 7 | 2.84% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26055` |
| 8 | 2.59% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 9 | 2.20% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24988` |
| 10 | 2.10% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24924` |
| 11 | 1.84% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8780` |
| 12 | 1.75% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 13 | 1.34% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18832` |
| 14 | 1.23% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26162` |
| 15 | 1.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26175` |
| 16 | 1.06% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25128` |
| 17 | 1.01% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 18 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11341` |
| 19 | 0.97% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26125` |
| 20 | 0.97% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27352` |
| 21 | 0.87% | `dev.planeta9091.centities.CeHooks.slMetaGroup(Entity, ServerEntity) line: 25220` |
| 22 | 0.81% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 23 | 0.79% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 24 | 0.78% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11241` |
| 25 | 0.75% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24916` |
| 26 | 0.73% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16419` |
| 27 | 0.71% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21173` |
| 28 | 0.67% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26205` |
| 29 | 0.60% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.55% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

