# JVM hotspots (JFR ExecutionSample)

Samples: 11369

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11595` |
| 2 | 5.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.06% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 4 | 3.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10254` |
| 5 | 2.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17472` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17506` |
| 7 | 1.93% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 8 | 1.88% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 9 | 1.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 10 | 1.82% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16142` |
| 12 | 1.12% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.09% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.03% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6642` |
| 15 | 0.99% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 16 | 0.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14808` |
| 17 | 0.94% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 18 | 0.85% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6631` |
| 19 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.84% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 21 | 0.79% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7379` |
| 22 | 0.69% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 23 | 0.69% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 24 | 0.68% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11599` |
| 25 | 0.63% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 26 | 0.62% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.61% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.59% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.51% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3826` |
| 30 | 0.50% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 31 | 0.48% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3296` |
| 32 | 0.47% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1448` |
| 33 | 0.46% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 34 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17351` |
| 35 | 0.43% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 36 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9954` |
| 37 | 0.39% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 38 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 39 | 0.37% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 40 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11614` |
| 41 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14748` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11626` |
| 43 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3259` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10435` |
| 46 | 0.28% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 47 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7001` |
| 48 | 0.28% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1443` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1641` |
| 50 | 0.25% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6731` |
| 52 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7388` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3822` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11471` |
| 56 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17702` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1450` |
| 59 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11600` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.84% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.40% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17770` |
| 4 | 5.08% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17478` |
| 5 | 2.81% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6635` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6840` |
| 7 | 1.88% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6868` |
| 8 | 1.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9215` |
| 9 | 1.42% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7114` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16159` |
| 12 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11604` |
| 13 | 0.99% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14664` |
| 14 | 0.96% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 15 | 0.90% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 16 | 0.89% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 17 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 18 | 0.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16150` |
| 19 | 0.80% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9954` |
| 21 | 0.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11656` |
| 22 | 0.71% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1447` |
| 23 | 0.70% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14650` |
| 24 | 0.69% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 25 | 0.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6882` |
| 26 | 0.63% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 27 | 0.62% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 28 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 30 | 0.55% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |

GC pauses: 0, total 0 ms

