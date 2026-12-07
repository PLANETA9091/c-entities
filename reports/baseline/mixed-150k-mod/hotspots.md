# JVM hotspots (JFR ExecutionSample)

Samples: 9185

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12164` |
| 2 | 7.99% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.97% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18306` |
| 4 | 4.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10622` |
| 5 | 4.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.71% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16945` |
| 7 | 2.43% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.57% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.48% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.18% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6693` |
| 12 | 0.91% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 13 | 0.91% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9481` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 15 | 0.88% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.87% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18340` |
| 17 | 0.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.84% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 19 | 0.78% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10311` |
| 21 | 0.66% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6704` |
| 23 | 0.58% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 24 | 0.56% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 25 | 0.54% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 26 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3884` |
| 28 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 29 | 0.38% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 30 | 0.36% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9501` |
| 31 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19267` |
| 32 | 0.30% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9476` |
| 33 | 0.29% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 34 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3321` |
| 35 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15549` |
| 36 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3883` |
| 37 | 0.26% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.25% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 39 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18746` |
| 40 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3888` |
| 41 | 0.22% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3571` |
| 42 | 0.21% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 43 | 0.21% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 44 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.20% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3329` |
| 46 | 0.20% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3485` |
| 47 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18185` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18728` |
| 50 | 0.17% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 51 | 0.17% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 52 | 0.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10317` |
| 53 | 0.16% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 54 | 0.16% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 55 | 0.16% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9488` |
| 56 | 0.16% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18324` |
| 57 | 0.15% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 58 | 0.15% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 59 | 0.15% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10362` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.10% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18846` |
| 3 | 7.02% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6697` |
| 5 | 4.00% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.10% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.57% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15454` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6902` |
| 9 | 1.96% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9465` |
| 10 | 1.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16953` |
| 11 | 1.56% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.15% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7181` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16962` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10317` |
| 15 | 0.99% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12194` |
| 17 | 0.87% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 18 | 0.82% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 19 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 20 | 0.78% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18313` |
| 21 | 0.77% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 0.74% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 23 | 0.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9565` |
| 25 | 0.56% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 26 | 0.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10328` |
| 27 | 0.51% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 28 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18758` |
| 29 | 0.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7969` |

GC pauses: 0, total 0 ms

