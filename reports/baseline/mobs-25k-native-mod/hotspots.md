# JVM hotspots (JFR ExecutionSample)

Samples: 2983

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.69% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.32% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 1.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 5 | 1.88% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 6 | 1.71% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.68% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14804` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 9 | 1.24% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 10 | 1.17% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 11 | 1.07% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 12 | 0.91% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 13 | 0.77% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.77% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21342` |
| 16 | 0.64% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 17 | 0.64% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19150` |
| 18 | 0.60% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 19 | 0.57% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 20 | 0.54% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 21 | 0.50% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 22 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 23 | 0.50% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 24 | 0.47% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 25 | 0.47% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 26 | 0.47% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 27 | 0.47% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 28 | 0.44% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 29 | 0.44% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23206` |
| 31 | 0.40% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3264` |
| 32 | 0.40% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 33 | 0.40% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4632` |
| 34 | 0.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 35 | 0.37% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.getTailOpaque() line: 80` |
| 36 | 0.37% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 37 | 0.37% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 38 | 0.34% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 39 | 0.34% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 40 | 0.34% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24134` |
| 41 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19182` |
| 43 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 44 | 0.30% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23214` |
| 45 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 46 | 0.27% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 47 | 0.27% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 48 | 0.27% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23240` |
| 50 | 0.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 51 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 52 | 0.23% | `com.viaversion.viaversion.util.MinecraftKey.isValidPath(String) line: 92` |
| 53 | 0.23% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 54 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.removeEntity(Entity, int) line: 314` |
| 55 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 56 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 57 | 0.20% | `com.sun.crypto.provider.CounterMode.increment(byte[]) line: 169` |
| 58 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 59 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 60 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19105` |
| 2 | 3.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 3 | 2.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 4 | 2.41% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.31% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 6 | 2.28% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23901` |
| 7 | 2.04% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.71% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 9 | 1.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11538` |
| 10 | 1.61% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21446` |
| 12 | 1.27% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 13 | 1.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14956` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19134` |
| 15 | 0.94% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 20945` |
| 16 | 0.91% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 17 | 0.91% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.87% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 19 | 0.84% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.80% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.77% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21472` |
| 22 | 0.67% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.64% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 24 | 0.60% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 25 | 0.57% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 26 | 0.57% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 27 | 0.57% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19153` |
| 28 | 0.54% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 29 | 0.47% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 30 | 0.47% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

GC pauses: 0, total 0 ms

