# JVM hotspots (JFR ExecutionSample)

Samples: 3008

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.38% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 2.46% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 3 | 1.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.86% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 5 | 1.83% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 6 | 1.63% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 7 | 1.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 0.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14804` |
| 11 | 0.70% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 12 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 29579` |
| 13 | 0.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 14 | 0.60% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 15 | 0.60% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 17 | 0.53% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 4892` |
| 18 | 0.50% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 19 | 0.50% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 20 | 0.47% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 21 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 22 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 23 | 0.43% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 24 | 0.43% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19150` |
| 25 | 0.40% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 26 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 27 | 0.37% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 28 | 0.37% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 29 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 30 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 31 | 0.33% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.getTailOpaque() line: 80` |
| 32 | 0.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 33 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 34 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 35 | 0.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19208` |
| 36 | 0.30% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 37 | 0.30% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 38 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 39 | 0.27% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 40 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 41 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 42 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 43 | 0.27% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 44 | 0.27% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 45 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 46 | 0.23% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 47 | 0.23% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 48 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 49 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 50 | 0.23% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 51 | 0.23% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21341` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 54 | 0.23% | `jdk.internal.foreign.HeapMemorySegmentImpl$OfByte.unsafeGetBase() line: 114` |
| 55 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 56 | 0.20% | `java.util.HashMap.getNode(Object) line: 586` |
| 57 | 0.20% | `java.math.BigInteger.implMultiplyToLen(int[], int, int[], int, int[]) line: 1864` |
| 58 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 59 | 0.20% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 60 | 0.20% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.91% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19105` |
| 2 | 3.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 3 | 2.79% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 4 | 2.59% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21446` |
| 5 | 2.06% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23901` |
| 6 | 1.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14956` |
| 7 | 1.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 8 | 1.53% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 10 | 1.43% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 11 | 1.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11538` |
| 12 | 1.00% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 0.76% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 14 | 0.70% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 15 | 0.70% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 16 | 0.66% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 17 | 0.63% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 18 | 0.60% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 19 | 0.60% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.57% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 21 | 0.53% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 22 | 0.53% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 23 | 0.53% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 20945` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4627` |
| 25 | 0.50% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 27 | 0.47% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 28 | 0.43% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.43% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 30 | 0.40% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |

GC pauses: 0, total 0 ms

