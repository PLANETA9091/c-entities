# JVM hotspots (JFR ExecutionSample)

Samples: 3006

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.59% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 2 | 2.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 2.46% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 5 | 2.06% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.50% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 9 | 1.10% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 10 | 1.10% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.06% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 12 | 1.03% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 13 | 1.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11713` |
| 14 | 0.96% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 15 | 0.86% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.83% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15182` |
| 17 | 0.80% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 18 | 0.53% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 19 | 0.53% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 20 | 0.50% | `java.util.HashMap.getNode(Object) line: 586` |
| 21 | 0.47% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 22 | 0.47% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 23 | 0.43% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.43% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 25 | 0.40% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 26 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 27 | 0.40% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 28 | 0.40% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 30 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 31 | 0.37% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.33% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 33 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 34 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 35 | 0.33% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 36 | 0.33% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 37 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 38 | 0.30% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 39 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 40 | 0.30% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 41 | 0.30% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3332` |
| 42 | 0.27% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 43 | 0.27% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 44 | 0.27% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 45 | 0.27% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 46 | 0.27% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 47 | 0.27% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 48 | 0.27% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15214` |
| 50 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 51 | 0.23% | `jdk.internal.misc.Unsafe.allocateInstance(Class)` |
| 52 | 0.23% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 53 | 0.23% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 54 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 55 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 740` |
| 56 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 57 | 0.23% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 58 | 0.23% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3545` |
| 59 | 0.23% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16653` |
| 60 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15240` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 2 | 3.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15145` |
| 3 | 2.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.46% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.06% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9425` |
| 7 | 1.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 8 | 1.70% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.53% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 1.50% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15166` |
| 11 | 1.36% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 1.10% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 14 | 1.06% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17981` |
| 16 | 0.96% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16644` |
| 17 | 0.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11865` |
| 18 | 0.73% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.70% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.63% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 21 | 0.63% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 22 | 0.57% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 23 | 0.57% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 24 | 0.57% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 25 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 27 | 0.53% | `net.minecraft.world.level.levelgen.synth.NoiseStack$SmearedPerlin.addToVolume(DensityBuffer, DensityVolume, double, double, float) line: 153` |
| 28 | 0.50% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 29 | 0.50% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 30 | 0.47% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |

GC pauses: 0, total 0 ms

