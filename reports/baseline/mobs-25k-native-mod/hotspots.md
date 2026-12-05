# JVM hotspots (JFR ExecutionSample)

Samples: 3194

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.85% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18198` |
| 3 | 2.29% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 1.63% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 1.63% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16860` |
| 6 | 1.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.35% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 9 | 1.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11936` |
| 10 | 1.25% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.00% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 12 | 0.94% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 0.81% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 14 | 0.78% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18508` |
| 16 | 0.59% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 17 | 0.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 18 | 0.47% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 19 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 20 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 21 | 0.47% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 22 | 0.44% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 23 | 0.41% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 24 | 0.41% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 25 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 26 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 27 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15464` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3549` |
| 30 | 0.38% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 31 | 0.34% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 32 | 0.34% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 33 | 0.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15406` |
| 35 | 0.31% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 36 | 0.31% | `jdk.internal.foreign.HeapMemorySegmentImpl$OfByte.unsafeGetBase() line: 114` |
| 37 | 0.31% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 38 | 0.31% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 39 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 40 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 41 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 42 | 0.28% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 43 | 0.28% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 44 | 0.25% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 45 | 0.25% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 46 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 47 | 0.22% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 48 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18232` |
| 50 | 0.22% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15484` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13803` |
| 53 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.removeEntity(Entity, int) line: 314` |
| 54 | 0.22% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 55 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 56 | 0.19% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 57 | 0.19% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 58 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 59 | 0.19% | `it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.find(int) line: 238` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12088` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.54% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15369` |
| 2 | 5.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18508` |
| 3 | 3.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.29% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 1.88% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 1.75% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 8 | 1.35% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 9 | 1.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9480` |
| 10 | 1.25% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18205` |
| 11 | 1.22% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.00% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 0.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15390` |
| 14 | 0.94% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16868` |
| 15 | 0.81% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 16 | 0.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12088` |
| 17 | 0.69% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 19 | 0.66% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.59% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.59% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.59% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 23 | 0.53% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 25 | 0.47% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 26 | 0.47% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 27 | 0.44% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 28 | 0.44% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 29 | 0.41% | `net.minecraft.world.level.levelgen.synth.NoiseStack$SmearedPerlin.addToVolume(DensityBuffer, DensityVolume, double, double, float) line: 153` |
| 30 | 0.38% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |

GC pauses: 0, total 0 ms

