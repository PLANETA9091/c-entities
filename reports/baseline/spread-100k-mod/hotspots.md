# JVM hotspots (JFR ExecutionSample)

Samples: 8827

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12139` |
| 2 | 5.10% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.95% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10597` |
| 4 | 3.86% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.88% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.87% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.61% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.07% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7433` |
| 9 | 1.95% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 10 | 1.57% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10286` |
| 12 | 0.97% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 13 | 0.85% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 14 | 0.75% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 15 | 0.70% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 16 | 0.67% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 17 | 0.66% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6679` |
| 18 | 0.58% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 19 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.56% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 21 | 0.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.50% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 23 | 0.50% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 24 | 0.48% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 25 | 0.42% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 26 | 0.41% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 27 | 0.40% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 28 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 29 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 30 | 0.34% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 31 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 32 | 0.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9456` |
| 33 | 0.29% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 34 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19243` |
| 35 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19302` |
| 36 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3863` |
| 37 | 0.26% | `java.util.Collection.stream() line: 748` |
| 38 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3867` |
| 39 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3321` |
| 40 | 0.24% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18837` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3494` |
| 42 | 0.24% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 43 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 44 | 0.23% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 45 | 0.22% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 47 | 0.22% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 48 | 0.22% | `java.util.ArrayList$Itr.next() line: 1058` |
| 49 | 0.20% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 50 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7047` |
| 51 | 0.19% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 52 | 0.19% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 53 | 0.19% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10173` |
| 55 | 0.19% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 56 | 0.18% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 57 | 0.18% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 58 | 0.18% | `net.minecraft.server.level.WorldGenRegion.getChunk(int, int) line: 175` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9926` |
| 60 | 0.17% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.17% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.18% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.63% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6672` |
| 4 | 3.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19255` |
| 5 | 2.91% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15429` |
| 6 | 2.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19343` |
| 7 | 2.25% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7156` |
| 8 | 1.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.63% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6877` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10303` |
| 11 | 1.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 13 | 0.97% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 14 | 0.85% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17423` |
| 15 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12169` |
| 16 | 0.74% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 17 | 0.60% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6919` |
| 18 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 19 | 0.58% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9440` |
| 20 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.57% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.53% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 23 | 0.52% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 24 | 0.50% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 25 | 0.50% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7944` |
| 26 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 27 | 0.46% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 28 | 0.46% | `net.minecraft.server.waypoints.ServerWaypointManager.untrackWaypoint(WaypointTransmitter) line: 59` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9540` |
| 30 | 0.42% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |

GC pauses: 0, total 0 ms

