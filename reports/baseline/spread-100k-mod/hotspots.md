# JVM hotspots (JFR ExecutionSample)

Samples: 5939

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 4.39% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 3 | 3.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 4 | 2.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 5 | 2.76% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 2.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 2.34% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.90% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 9 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 10 | 1.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28678` |
| 11 | 1.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28729` |
| 12 | 1.06% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 1.04% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 14 | 0.93% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 17 | 0.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15021` |
| 18 | 0.88% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 19 | 0.83% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.83% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15025` |
| 21 | 0.69% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 22 | 0.67% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.66% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 24 | 0.61% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19208` |
| 26 | 0.47% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 27 | 0.45% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 28 | 0.44% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14793` |
| 30 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 29642` |
| 31 | 0.34% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 32 | 0.32% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 33 | 0.32% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 34 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12265` |
| 35 | 0.29% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1158` |
| 36 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 37 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 38 | 0.29% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4592` |
| 40 | 0.27% | `java.util.concurrent.CompletableFuture.isDone() line: 2076` |
| 41 | 0.27% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12968` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11453` |
| 44 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 45 | 0.25% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 46 | 0.25% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 47 | 0.25% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 48 | 0.24% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 49 | 0.24% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 389` |
| 50 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28626` |
| 52 | 0.24% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9787` |
| 53 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9265` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15018` |
| 56 | 0.22% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 57 | 0.20% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 58 | 0.20% | `java.lang.Double.isFinite(double) line: 1023` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 60 | 0.20% | `net.minecraft.world.level.chunk.LevelChunk.getListenerRegistry(int) line: 272` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.48% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.95% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.33% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 3.40% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8976` |
| 5 | 2.85% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 6 | 2.54% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19105` |
| 7 | 1.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28708` |
| 8 | 1.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 9 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 10 | 1.23% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 11 | 1.04% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21446` |
| 12 | 0.99% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 13 | 0.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14956` |
| 14 | 0.93% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 15 | 0.91% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11538` |
| 17 | 0.72% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23901` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11437` |
| 19 | 0.69% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 20 | 0.67% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.67% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.66% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9790` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 24 | 0.51% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 25 | 0.49% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 26 | 0.45% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 27 | 0.45% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 28 | 0.45% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 29 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 30 | 0.40% | `net.minecraft.world.level.chunk.status.ChunkStatusTasks.lambda$buildTerrain$0(ChunkAccess) line: 130` |

GC pauses: 0, total 0 ms

