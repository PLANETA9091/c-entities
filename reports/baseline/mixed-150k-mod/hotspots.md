# JVM hotspots (JFR ExecutionSample)

Samples: 9436

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 2 | 7.72% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18252` |
| 4 | 5.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10586` |
| 5 | 3.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.62% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16909` |
| 7 | 2.21% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.69% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.40% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.29% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6681` |
| 11 | 1.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12159` |
| 12 | 1.09% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18286` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |
| 16 | 0.79% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 17 | 0.74% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6692` |
| 18 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10275` |
| 19 | 0.71% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7446` |
| 20 | 0.67% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3876` |
| 21 | 0.67% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 22 | 0.64% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 23 | 0.63% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.61% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12128` |
| 26 | 0.57% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12101` |
| 29 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.40% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.40% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3871` |
| 32 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 33 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11974` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12104` |
| 36 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 37 | 0.32% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.31% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3306` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 41 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19014` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 43 | 0.25% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 18078` |
| 44 | 0.24% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12116` |
| 46 | 0.24% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6546` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7051` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9998` |
| 50 | 0.22% | `java.lang.Double.isFinite(double) line: 1023` |
| 51 | 0.22% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 52 | 0.20% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 53 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3473` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3559` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1485` |
| 57 | 0.18% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 58 | 0.18% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7455` |
| 60 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 16.82% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18693` |
| 3 | 7.99% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.51% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6685` |
| 5 | 3.52% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.00% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.40% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6890` |
| 8 | 2.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15418` |
| 9 | 1.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10281` |
| 10 | 1.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18259` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16917` |
| 12 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12106` |
| 13 | 1.08% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7169` |
| 15 | 0.92% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16926` |
| 17 | 0.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 18 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 19 | 0.74% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 20 | 0.64% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 21 | 0.63% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 22 | 0.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9529` |
| 23 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 24 | 0.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 25 | 0.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6932` |
| 26 | 0.56% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 27 | 0.56% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 29 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |

GC pauses: 0, total 0 ms

