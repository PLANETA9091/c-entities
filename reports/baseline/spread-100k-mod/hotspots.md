# JVM hotspots (JFR ExecutionSample)

Samples: 8274

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11613` |
| 2 | 6.36% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 3 | 6.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 4 | 4.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10272` |
| 5 | 4.25% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 6 | 2.88% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14826` |
| 7 | 2.45% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 2.13% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17490` |
| 9 | 1.75% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 10 | 1.46% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16160` |
| 11 | 1.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.14% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.12% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.08% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 15 | 1.08% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6631` |
| 16 | 0.93% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7379` |
| 17 | 0.92% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14766` |
| 18 | 0.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11675` |
| 19 | 0.69% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 20 | 0.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 21 | 0.62% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 22 | 0.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9982` |
| 23 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6642` |
| 25 | 0.50% | `java.lang.invoke.VarHandleReferences$Array.getVolatile(VarHandle, Object, int) line: 604` |
| 26 | 0.50% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 28 | 0.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11617` |
| 29 | 0.48% | `java.util.HashMap.getNode(Object) line: 586` |
| 30 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11618` |
| 31 | 0.47% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 32 | 0.46% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7388` |
| 33 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17503` |
| 34 | 0.40% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3826` |
| 35 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9972` |
| 36 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 37 | 0.36% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7001` |
| 38 | 0.36% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1443` |
| 39 | 0.35% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6731` |
| 40 | 0.33% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 41 | 0.33% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 42 | 0.31% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 43 | 0.31% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 44 | 0.30% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3259` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11602` |
| 46 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 47 | 0.27% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1448` |
| 48 | 0.27% | `dev.planeta9091.centities.CeHooks.standCheckActive(ArmorStand) line: 6541` |
| 49 | 0.25% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1453` |
| 50 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10453` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6496` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3821` |
| 53 | 0.23% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 54 | 0.23% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 55 | 0.22% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 56 | 0.22% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3831` |
| 58 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11644` |
| 60 | 0.21% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6497` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.51% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.94% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.46% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17496` |
| 4 | 4.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9233` |
| 5 | 3.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17788` |
| 6 | 3.37% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6634` |
| 7 | 2.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9982` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6840` |
| 9 | 1.75% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 10 | 1.72% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7114` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16168` |
| 13 | 1.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17503` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11622` |
| 15 | 1.10% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16177` |
| 16 | 1.06% | `dev.planeta9091.centities.CeHooks.ppByteFlag(Object, VarHandle, long) line: 7954` |
| 17 | 0.95% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6637` |
| 18 | 0.88% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7857` |
| 19 | 0.86% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 20 | 0.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14667` |
| 21 | 0.81% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 22 | 0.75% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1453` |
| 23 | 0.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 24 | 0.69% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 25 | 0.65% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 26 | 0.64% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.64% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 28 | 0.63% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 29 | 0.62% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |
| 30 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |

GC pauses: 0, total 0 ms

