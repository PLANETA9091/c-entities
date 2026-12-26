# JVM hotspots (JFR ExecutionSample)

Samples: 8359

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 4.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 3 | 4.01% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 4 | 3.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 5 | 2.88% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.79% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.66% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 8 | 2.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28729` |
| 9 | 1.99% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 10 | 1.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 11 | 1.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28678` |
| 12 | 1.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 13 | 1.18% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 1.09% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15018` |
| 16 | 0.96% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 17 | 0.92% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 18 | 0.92% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 19 | 0.75% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 20 | 0.75% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 29579` |
| 22 | 0.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15025` |
| 23 | 0.71% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 24 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11453` |
| 26 | 0.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19267` |
| 28 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 29 | 0.47% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 30 | 0.44% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 31 | 0.39% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19208` |
| 33 | 0.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9262` |
| 34 | 0.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 35 | 0.29% | `net.minecraft.world.level.chunk.LevelChunkSection.updateBlockCallback(int, int, int, BlockState, BlockState) line: 123` |
| 36 | 0.29% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9265` |
| 37 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4595` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 39 | 0.26% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 40 | 0.26% | `java.util.Collection.stream() line: 748` |
| 41 | 0.25% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 42 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12124` |
| 43 | 0.23% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 44 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15021` |
| 45 | 0.20% | `java.lang.Class.cast(Object) line: 3491` |
| 46 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 47 | 0.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 48 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28626` |
| 49 | 0.20% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 50 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 51 | 0.19% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 52 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 53 | 0.19% | `net.minecraft.world.level.levelgen.Heightmap.lambda$static$0(BlockState) line: 28` |
| 54 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.getCurrentGenStatus() line: 1328` |
| 55 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 389` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 4788` |
| 57 | 0.18% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 58 | 0.18% | `net.minecraft.world.level.chunk.LevelChunk.getListenerRegistry(int) line: 272` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9787` |
| 60 | 0.17% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.91% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.49% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.28% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 4.10% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 5 | 3.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8976` |
| 6 | 3.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19105` |
| 7 | 1.99% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28708` |
| 8 | 1.59% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 9 | 1.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 10 | 1.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11538` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23901` |
| 12 | 1.03% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9790` |
| 13 | 0.96% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21446` |
| 14 | 0.92% | `net.minecraft.world.entity.LivingEntity.updateGlowingStatus() line: 1025` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11437` |
| 16 | 0.79% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 17 | 0.77% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.75% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 19 | 0.74% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14956` |
| 21 | 0.56% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11467` |
| 22 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 23 | 0.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 24 | 0.47% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 25 | 0.45% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 26 | 0.45% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 27 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.checkNeighbour(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 782` |
| 28 | 0.42% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 29 | 0.36% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 30 | 0.35% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

