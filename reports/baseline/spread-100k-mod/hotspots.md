# JVM hotspots (JFR ExecutionSample)

Samples: 5972

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14864` |
| 2 | 4.79% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 3 | 3.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12651` |
| 4 | 3.37% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 5 | 3.10% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9172` |
| 7 | 2.13% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.98% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28042` |
| 10 | 1.51% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12887` |
| 11 | 1.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27991` |
| 12 | 1.24% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.92% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23093` |
| 16 | 0.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14942` |
| 17 | 0.77% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21398` |
| 18 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 19 | 0.75% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 20 | 0.72% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 21 | 0.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.64% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 23 | 0.62% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19125` |
| 25 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 26 | 0.50% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14935` |
| 28 | 0.40% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12184` |
| 30 | 0.40% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 31 | 0.40% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6055` |
| 32 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 33 | 0.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9181` |
| 34 | 0.32% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 35 | 0.30% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 36 | 0.30% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9184` |
| 38 | 0.30% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 39 | 0.28% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 40 | 0.28% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 41 | 0.28% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 42 | 0.27% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4522` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28949` |
| 45 | 0.23% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 46 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 47 | 0.23% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4514` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.standCheckActive(ArmorStand) line: 8275` |
| 50 | 0.22% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 51 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9706` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12886` |
| 54 | 0.20% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 55 | 0.20% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23164` |
| 58 | 0.18% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 59 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 60 | 0.18% | `java.util.Collections.unmodifiableCollection(Collection) line: 1044` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.57% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.76% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.04% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 3.43% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 5 | 3.11% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8895` |
| 6 | 2.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19022` |
| 7 | 1.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28021` |
| 8 | 1.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 9 | 1.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 10 | 1.05% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14873` |
| 11 | 1.02% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 12 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11457` |
| 13 | 0.95% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 14 | 0.87% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 15 | 0.82% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21363` |
| 17 | 0.77% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.77% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 19 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 20 | 0.74% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23813` |
| 22 | 0.70% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 23 | 0.64% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9709` |
| 24 | 0.62% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 25 | 0.60% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11356` |
| 26 | 0.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 27 | 0.52% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3730` |
| 28 | 0.47% | `net.minecraft.world.entity.LivingEntity.updateGlowingStatus() line: 1025` |
| 29 | 0.44% | `net.minecraft.world.level.chunk.status.ChunkStatusTasks.lambda$buildTerrain$0(ChunkAccess) line: 130` |
| 30 | 0.42% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |

GC pauses: 0, total 0 ms

