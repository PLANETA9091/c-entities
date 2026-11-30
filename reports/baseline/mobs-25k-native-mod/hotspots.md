# JVM hotspots (JFR ExecutionSample)

Samples: 3631

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.34% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.10% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 3 | 2.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.31% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.29% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 6 | 2.12% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 1.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 8 | 1.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 10 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.57% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 12 | 1.13% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.91% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.88% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 0.52% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.47% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 18 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 19 | 0.44% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 20 | 0.44% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 21 | 0.41% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 22 | 0.39% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 23 | 0.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 24 | 0.39% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.39% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3285` |
| 26 | 0.36% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 27 | 0.36% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 28 | 0.36% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 29 | 0.36% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3449` |
| 30 | 0.36% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |
| 31 | 0.36% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 32 | 0.33% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14920` |
| 34 | 0.33% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 35 | 0.30% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 36 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 37 | 0.30% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 38 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 39 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14862` |
| 41 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 42 | 0.25% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 43 | 0.25% | `java.util.concurrent.ConcurrentHashMap.get(Object) line: 948` |
| 44 | 0.25% | `java.util.ArrayList$Itr.next() line: 1058` |
| 45 | 0.25% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 46 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 47 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 48 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 49 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 50 | 0.22% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16338` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3535` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17672` |
| 54 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 55 | 0.19% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 56 | 0.19% | `jdk.internal.misc.Unsafe.allocateInstance(Class)` |
| 57 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 58 | 0.19% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 59 | 0.19% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 60 | 0.19% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.getTailOpaque() line: 80` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.87% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 2 | 4.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 3 | 2.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 4 | 2.84% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 2.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 6 | 2.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 2.23% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 8 | 2.15% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 2.09% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 10 | 1.87% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 14 | 1.02% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 16 | 0.88% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14846` |
| 18 | 0.74% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 19 | 0.69% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.69% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 21 | 0.66% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.52% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 23 | 0.50% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.44% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 25 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 26 | 0.39% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 27 | 0.39% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 28 | 0.39% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |
| 29 | 0.39% | `net.minecraft.world.level.chunk.LevelChunk.getBlockState(BlockPos) line: 295` |
| 30 | 0.33% | `net.minecraft.world.level.chunk.ChunkAccess.setBlockState(BlockPos, BlockState) line: 206` |

GC pauses: 0, total 0 ms

