# JVM hotspots (JFR ExecutionSample)

Samples: 10728

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11613` |
| 2 | 6.86% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 3 | 6.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17490` |
| 4 | 4.11% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 5 | 4.06% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 6 | 3.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10272` |
| 7 | 2.97% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.91% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14781` |
| 9 | 2.76% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 10 | 2.26% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16160` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6631` |
| 12 | 1.33% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.85% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11618` |
| 17 | 0.81% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3826` |
| 18 | 0.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11675` |
| 19 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11617` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6642` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9982` |
| 22 | 0.73% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 23 | 0.72% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 24 | 0.71% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7379` |
| 25 | 0.71% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 26 | 0.68% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 27 | 0.63% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17503` |
| 28 | 0.62% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14766` |
| 29 | 0.56% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3822` |
| 30 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11644` |
| 31 | 0.44% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1453` |
| 33 | 0.43% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1443` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3821` |
| 35 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 36 | 0.35% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 37 | 0.35% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1448` |
| 38 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9972` |
| 39 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 40 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 41 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 42 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6496` |
| 44 | 0.28% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3259` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3423` |
| 47 | 0.27% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1450` |
| 50 | 0.24% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7388` |
| 51 | 0.24% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 52 | 0.24% | `dev.planeta9091.centities.CeHooks.standCheckActive(ArmorStand) line: 6541` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14740` |
| 54 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18107` |
| 55 | 0.21% | `java.util.ArrayList$Itr.next() line: 1058` |
| 56 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9689` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6717` |
| 59 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10452` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.66% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17788` |
| 3 | 5.47% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9233` |
| 5 | 3.87% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6634` |
| 6 | 3.02% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6840` |
| 7 | 2.97% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 2.76% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 9 | 2.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9982` |
| 10 | 2.56% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 11 | 2.37% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17496` |
| 12 | 1.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11622` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16168` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.ppByteFlag(Object, VarHandle, long) line: 7954` |
| 15 | 1.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9972` |
| 16 | 1.15% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 17 | 1.10% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7114` |
| 18 | 1.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17503` |
| 19 | 1.03% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1453` |
| 20 | 0.98% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.98% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6637` |
| 22 | 0.85% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.82% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 24 | 0.75% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 25 | 0.72% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16177` |
| 26 | 0.70% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 27 | 0.64% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 28 | 0.57% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14667` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 30 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |

GC pauses: 0, total 0 ms

