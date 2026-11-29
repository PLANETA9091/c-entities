# JVM hotspots (JFR ExecutionSample)

Samples: 9162

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 5.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9817` |
| 3 | 3.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.25% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.61% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.24% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 1.91% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.88% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 9 | 1.82% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 10 | 1.54% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 11 | 1.54% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 12 | 1.34% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 14 | 1.11% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6255` |
| 15 | 0.98% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 16 | 0.98% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.92% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 18 | 0.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 19 | 0.70% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 20 | 0.55% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3466` |
| 21 | 0.51% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 22 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.50% | `java.util.HashMap.getNode(Object) line: 586` |
| 24 | 0.49% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 16696` |
| 25 | 0.47% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 26 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6259` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11138` |
| 30 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 31 | 0.39% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.39% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 34 | 0.36% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 35 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 36 | 0.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6995` |
| 37 | 0.33% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 38 | 0.32% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.32% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 40 | 0.29% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 41 | 0.29% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1100` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7005` |
| 44 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 45 | 0.27% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1103` |
| 47 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17124` |
| 49 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17459` |
| 50 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 51 | 0.24% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14194` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3063` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 2899` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17122` |
| 56 | 0.20% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 57 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3462` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11114` |
| 60 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.93% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.11% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 2.95% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 4 | 2.66% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6256` |
| 5 | 2.51% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16866` |
| 6 | 2.22% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6731` |
| 7 | 2.20% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6457` |
| 9 | 1.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9478` |
| 10 | 1.54% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14131` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15590` |
| 12 | 1.21% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11168` |
| 15 | 0.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 16 | 0.95% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15599` |
| 17 | 0.90% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 18 | 0.86% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 19 | 0.85% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.85% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11116` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8735` |
| 23 | 0.58% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14117` |
| 24 | 0.51% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 25 | 0.51% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16874` |
| 26 | 0.48% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.47% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |
| 28 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.45% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 30 | 0.45% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |

GC pauses: 0, total 0 ms

