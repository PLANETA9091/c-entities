# JVM hotspots (JFR ExecutionSample)

Samples: 3453

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.92% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17383` |
| 2 | 3.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14677` |
| 3 | 2.32% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 4 | 2.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.94% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.56% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16053` |
| 9 | 1.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11415` |
| 10 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.30% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17417` |
| 12 | 1.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 13 | 0.84% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.75% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 15 | 0.72% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 16 | 0.72% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.70% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 18 | 0.67% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 19 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17681` |
| 20 | 0.52% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.49% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 22 | 0.49% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 23 | 0.49% | `java.util.HashMap.getNode(Object) line: 586` |
| 24 | 0.49% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 25 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 26 | 0.43% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 27 | 0.41% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 28 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 29 | 0.41% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 30 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 31 | 0.41% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3481` |
| 32 | 0.38% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 33 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 34 | 0.38% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 35 | 0.35% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 36 | 0.35% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 37 | 0.32% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 38 | 0.32% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 39 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 40 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 41 | 0.29% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13263` |
| 42 | 0.29% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 43 | 0.29% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 44 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 45 | 0.26% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 46 | 0.26% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 47 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14662` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 50 | 0.23% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 51 | 0.23% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14602` |
| 53 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 54 | 0.20% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 55 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 56 | 0.20% | `java.lang.String.equals(Object) line: 1926` |
| 57 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 58 | 0.20% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 59 | 0.20% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 60 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17681` |
| 2 | 4.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9154` |
| 3 | 2.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17389` |
| 5 | 2.43% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14564` |
| 6 | 2.20% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.77% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.74% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 11 | 0.90% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 12 | 0.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16061` |
| 13 | 0.84% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 14 | 0.81% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 15 | 0.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 16 | 0.75% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 17 | 0.72% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11567` |
| 19 | 0.67% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.67% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 21 | 0.64% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14586` |
| 22 | 0.61% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.58% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 24 | 0.55% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 25 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 26 | 0.52% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 27 | 0.46% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.43% | `java.util.HashMap.containsKey(Object) line: 603` |
| 29 | 0.43% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 30 | 0.41% | `java.util.ArrayList.grow(int) line: 238` |

GC pauses: 0, total 0 ms

