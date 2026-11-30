# JVM hotspots (JFR ExecutionSample)

Samples: 9230

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11527` |
| 2 | 5.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10186` |
| 3 | 4.29% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.33% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 5 | 2.89% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.13% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 1.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16053` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17383` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9887` |
| 10 | 1.51% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.51% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7339` |
| 12 | 1.46% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 13 | 1.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.12% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 1.03% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 16 | 1.03% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6591` |
| 17 | 0.76% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.75% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 19 | 0.75% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 20 | 0.62% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 21 | 0.60% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 22 | 0.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.59% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6602` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3798` |
| 26 | 0.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17417` |
| 27 | 0.51% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 28 | 0.51% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17209` |
| 29 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.47% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11532` |
| 33 | 0.37% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14662` |
| 35 | 0.35% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 36 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11531` |
| 37 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 38 | 0.33% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 39 | 0.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 40 | 0.31% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 41 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11558` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1420` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7348` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1415` |
| 45 | 0.26% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3228` |
| 47 | 0.25% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 48 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11534` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11546` |
| 51 | 0.22% | `java.lang.Double.isFinite(double) line: 1023` |
| 52 | 0.21% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16060` |
| 54 | 0.20% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 55 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 56 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 57 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 58 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 59 | 0.20% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17389` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.18% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.33% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.42% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17389` |
| 4 | 3.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17681` |
| 5 | 3.00% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6595` |
| 6 | 2.31% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.00% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7074` |
| 8 | 1.90% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6800` |
| 9 | 1.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14578` |
| 10 | 1.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9897` |
| 11 | 1.20% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16061` |
| 12 | 1.17% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 1.05% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16070` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9893` |
| 16 | 0.96% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 17 | 0.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9154` |
| 18 | 0.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11588` |
| 19 | 0.76% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 20 | 0.74% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14564` |
| 22 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11536` |
| 23 | 0.68% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 24 | 0.67% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6842` |
| 25 | 0.62% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 26 | 0.61% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 27 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 28 | 0.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17410` |
| 29 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 30 | 0.48% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |

GC pauses: 0, total 0 ms

