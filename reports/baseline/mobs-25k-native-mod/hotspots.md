# JVM hotspots (JFR ExecutionSample)

Samples: 3217

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.37% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.29% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19583` |
| 3 | 1.93% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18225` |
| 4 | 1.83% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 6 | 1.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.40% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 18626` |
| 8 | 1.21% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 9 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12376` |
| 11 | 0.81% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 12 | 0.78% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 13 | 0.62% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 14 | 0.62% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 15 | 0.59% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 16 | 0.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 17 | 0.59% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 18 | 0.59% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 19 | 0.59% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 20 | 0.56% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 21 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20123` |
| 22 | 0.50% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 23 | 0.44% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 24 | 0.44% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 14567` |
| 26 | 0.40% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 27 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 28 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 29 | 0.34% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16228` |
| 30 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19601` |
| 32 | 0.31% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 33 | 0.31% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 34 | 0.31% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 35 | 0.31% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 36 | 0.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.31% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 38 | 0.31% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 39 | 0.28% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 40 | 0.28% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16170` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 43 | 0.28% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3904` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 19414` |
| 46 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 47 | 0.25% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 48 | 0.25% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 49 | 0.25% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 50 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 51 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 52 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 53 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.lambda$setGenerationTask$0(ChunkProgressionTask, ChunkStatus, List, ChunkAccess, Throwable) line: 1622` |
| 54 | 0.22% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18141` |
| 56 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 57 | 0.22% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 58 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20005` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18086` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.12% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16133` |
| 2 | 6.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20123` |
| 3 | 3.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.21% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18190` |
| 5 | 2.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9906` |
| 6 | 1.55% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 7 | 1.46% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20205` |
| 10 | 1.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 11 | 1.09% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 12 | 0.96% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 0.84% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 14 | 0.78% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 17689` |
| 15 | 0.78% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 16 | 0.75% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 17 | 0.75% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 18 | 0.65% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 19 | 0.65% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3644` |
| 20 | 0.62% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.59% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 22 | 0.59% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18216` |
| 23 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 24 | 0.56% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19590` |
| 25 | 0.53% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16154` |
| 27 | 0.50% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 28 | 0.50% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 14574` |
| 30 | 0.47% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20557` |

GC pauses: 0, total 0 ms

