# JVM hotspots (JFR ExecutionSample)

Samples: 8868

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 4.94% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 4 | 3.23% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.98% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.17% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 8 | 1.95% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.94% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18731` |
| 11 | 1.89% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 12 | 1.45% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 14 | 1.12% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 1.11% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.88% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12198` |
| 19 | 0.62% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 20 | 0.61% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 21 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.60% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15611` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 25 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 26 | 0.48% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 27 | 0.46% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 28 | 0.45% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 29 | 0.39% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12013` |
| 31 | 0.37% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 33 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 34 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 35 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19230` |
| 36 | 0.28% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 37 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19692` |
| 40 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19171` |
| 42 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 43 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 44 | 0.24% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 45 | 0.23% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17380` |
| 46 | 0.23% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 47 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 48 | 0.21% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 49 | 0.21% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 50 | 0.20% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 51 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 54 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |
| 55 | 0.19% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6796` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19200` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 60 | 0.18% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.98% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.70% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 2.99% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 4 | 2.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19183` |
| 5 | 2.40% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19271` |
| 7 | 2.11% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 8 | 1.97% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.93% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.78% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 11 | 1.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 12 | 1.45% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17381` |
| 13 | 1.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 1.14% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17390` |
| 15 | 1.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 16 | 0.92% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 17 | 0.88% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 18 | 0.86% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 20 | 0.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 21 | 0.61% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 22 | 0.58% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 24 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.48% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 27 | 0.47% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 28 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19209` |
| 30 | 0.42% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

