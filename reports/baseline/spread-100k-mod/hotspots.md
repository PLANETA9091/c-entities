# JVM hotspots (JFR ExecutionSample)

Samples: 7971

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 5.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 4.52% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.76% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 6 | 2.33% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 7 | 2.26% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.99% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.94% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 11 | 1.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.15% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.13% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.09% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 16 | 0.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 17 | 0.77% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 18 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 19 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12198` |
| 20 | 0.66% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 21 | 0.61% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.59% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 23 | 0.54% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15611` |
| 24 | 0.53% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 25 | 0.50% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 26 | 0.46% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19191` |
| 28 | 0.43% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 29 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.35% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 31 | 0.31% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 32 | 0.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 33 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12013` |
| 34 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3321` |
| 35 | 0.29% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 36 | 0.28% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 37 | 0.28% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 38 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 39 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 40 | 0.26% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 41 | 0.25% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 42 | 0.24% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 43 | 0.24% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 44 | 0.24% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 46 | 0.23% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7473` |
| 48 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |
| 49 | 0.20% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 50 | 0.20% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 53 | 0.19% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 54 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 55 | 0.19% | `java.lang.Class.cast(Object) line: 3491` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getChunkIfPresentUnchecked(ChunkStatus) line: 476` |
| 57 | 0.19% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 58 | 0.19% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 59 | 0.19% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 60 | 0.19% | `java.util.concurrent.ConcurrentSkipListMap.doRemoveFirstEntry() line: 866` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.86% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.05% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 2.84% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 4 | 2.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19232` |
| 5 | 2.76% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 6 | 2.11% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 7 | 2.07% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19144` |
| 8 | 2.03% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.64% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 11 | 1.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17342` |
| 14 | 1.09% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17351` |
| 15 | 1.02% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 17 | 0.89% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.84% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 19 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 20 | 0.78% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.60% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 22 | 0.54% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 23 | 0.53% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7972` |
| 24 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19170` |
| 25 | 0.50% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 26 | 0.50% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 28 | 0.44% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 30 | 0.43% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |

GC pauses: 0, total 0 ms

