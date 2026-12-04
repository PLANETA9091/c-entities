# JVM hotspots (JFR ExecutionSample)

Samples: 2085

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 3.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.12% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17838` |
| 3 | 2.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.11% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 5 | 2.11% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 1.68% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 8 | 1.58% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 9 | 1.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18148` |
| 10 | 1.34% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 11 | 1.34% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 0.91% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 13 | 0.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11577` |
| 14 | 0.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15046` |
| 15 | 0.67% | `java.util.HashMap.getNode(Object) line: 586` |
| 16 | 0.62% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 17 | 0.62% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 18 | 0.58% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3540` |
| 19 | 0.58% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 20 | 0.53% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 21 | 0.53% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 22 | 0.53% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 23 | 0.53% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 24 | 0.48% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 25 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 26 | 0.48% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15104` |
| 28 | 0.38% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 29 | 0.38% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 30 | 0.38% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 31 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 32 | 0.38% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 33 | 0.38% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 34 | 0.38% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 35 | 0.38% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 36 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 37 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17856` |
| 38 | 0.34% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 39 | 0.34% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 40 | 0.29% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 41 | 0.29% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 43 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 44 | 0.24% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 45 | 0.24% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 46 | 0.24% | `java.lang.Math.unsignedMultiplyHigh(long, long) line: 1433` |
| 47 | 0.24% | `java.lang.invoke.VarHandle.checkAccessModeThenIsDirect(VarHandle$AccessDescriptor) line: 2099` |
| 48 | 0.24% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17665` |
| 50 | 0.24% | `it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.find(int) line: 238` |
| 51 | 0.24% | `java.util.IdentityHashMap.containsKey(Object) line: 365` |
| 52 | 0.24% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 53 | 0.24% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2LongHashTable$TableEntry.setValueRelease(long) line: 1486` |
| 54 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartC() line: 954` |
| 55 | 0.19% | `java.util.Objects.equals(Object, Object) line: 62` |
| 56 | 0.19% | `java.util.ArrayList.grow(int) line: 238` |
| 57 | 0.19% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 58 | 0.19% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 59 | 0.19% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 60 | 0.19% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 3.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18148` |
| 2 | 3.69% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15009` |
| 3 | 3.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 5 | 1.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9298` |
| 6 | 1.92% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 7 | 1.77% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 1.63% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.63% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15030` |
| 10 | 1.58% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17845` |
| 12 | 1.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 14 | 1.01% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 15 | 0.91% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 16 | 0.86% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 17 | 0.77% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 19 | 0.67% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.62% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 21 | 0.58% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |
| 23 | 0.58% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 24 | 0.58% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16508` |
| 25 | 0.53% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15049` |
| 27 | 0.48% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 28 | 0.48% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 29 | 0.48% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 30 | 0.43% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

GC pauses: 0, total 0 ms

