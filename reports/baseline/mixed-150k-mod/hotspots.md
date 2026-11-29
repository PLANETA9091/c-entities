# JVM hotspots (JFR ExecutionSample)

Samples: 10600

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11425` |
| 2 | 6.40% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17180` |
| 4 | 3.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10085` |
| 5 | 3.16% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.59% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15900` |
| 7 | 2.35% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14524` |
| 8 | 1.44% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.29% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.25% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7308` |
| 11 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9786` |
| 12 | 1.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17199` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.89% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.88% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 16 | 0.77% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.76% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3770` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6567` |
| 19 | 0.72% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3774` |
| 20 | 0.66% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6571` |
| 21 | 0.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11430` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1405` |
| 23 | 0.60% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 24 | 0.60% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 25 | 0.60% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3769` |
| 27 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.45% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 29 | 0.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11444` |
| 32 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11432` |
| 33 | 0.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3207` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11456` |
| 36 | 0.33% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 37 | 0.30% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3371` |
| 39 | 0.29% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 40 | 0.29% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17015` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17442` |
| 42 | 0.26% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 43 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17777` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17440` |
| 45 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11429` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9792` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14512` |
| 49 | 0.21% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6930` |
| 50 | 0.20% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 51 | 0.19% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 52 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntityStatus(Entity) line: 401` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9509` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11301` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6432` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17450` |
| 57 | 0.17% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 58 | 0.17% | `java.util.ArrayList$Itr.next() line: 1058` |
| 59 | 0.17% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 60 | 0.16% | `java.lang.Double.isFinite(double) line: 1023` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.02% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.10% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17458` |
| 3 | 6.74% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.97% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6568` |
| 5 | 3.16% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.05% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9053` |
| 8 | 1.78% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6769` |
| 9 | 1.64% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7043` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9792` |
| 11 | 1.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.44% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15908` |
| 13 | 1.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17184` |
| 14 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11434` |
| 15 | 0.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11486` |
| 16 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.93% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.91% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15917` |
| 20 | 0.84% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.72% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6811` |
| 22 | 0.72% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1409` |
| 23 | 0.68% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 24 | 0.60% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 25 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 26 | 0.45% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.44% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3244` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14435` |
| 30 | 0.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |

GC pauses: 0, total 0 ms

