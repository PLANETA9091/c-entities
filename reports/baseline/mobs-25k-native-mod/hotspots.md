# JVM hotspots (JFR ExecutionSample)

Samples: 3443

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.71% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.51% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18731` |
| 3 | 2.50% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19230` |
| 5 | 2.24% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 6 | 2.06% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 9 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.19% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 0.76% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18765` |
| 12 | 0.76% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19271` |
| 14 | 0.67% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.61% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 16 | 0.61% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 17 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 18 | 0.52% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 19 | 0.49% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 20 | 0.49% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 21 | 0.46% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 22 | 0.44% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 23 | 0.44% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 24 | 0.44% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 25 | 0.44% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 26 | 0.44% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 27 | 0.41% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 28 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 29 | 0.35% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 30 | 0.29% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 31 | 0.29% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 32 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 33 | 0.29% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 34 | 0.29% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 35 | 0.29% | `dev.planeta9091.centities.CeHooks.pushFlags(LivingEntity) line: 3552` |
| 36 | 0.29% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 37 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 38 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 39 | 0.26% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 40 | 0.26% | `java.util.ArrayList$Itr.next() line: 1058` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3574` |
| 42 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 43 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 44 | 0.23% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 45 | 0.23% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 46 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 48 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 49 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |
| 50 | 0.23% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15572` |
| 52 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 53 | 0.20% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 54 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 55 | 0.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 56 | 0.20% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 57 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 59 | 0.20% | `java.util.IdentityHashMap.remove(Object) line: 545` |
| 60 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartB() line: 938` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.00% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 2 | 4.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19271` |
| 3 | 3.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 2.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.50% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.32% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 1.77% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.19% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 10 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 11 | 0.87% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 0.87% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 0.81% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 14 | 0.76% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12176` |
| 15 | 0.67% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.67% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 17 | 0.67% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.67% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.61% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 20 | 0.58% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.55% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 22 | 0.55% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 23 | 0.46% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 24 | 0.44% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 25 | 0.41% | `net.minecraft.nbt.ListTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 74` |
| 26 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 27 | 0.41% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17381` |
| 28 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 29 | 0.35% | `java.util.ArrayList.grow(int) line: 238` |
| 30 | 0.35% | `net.minecraft.world.level.levelgen.synth.NoiseStack$SmearedPerlin.addToVolume(DensityBuffer, DensityVolume, double, double, float) line: 153` |

GC pauses: 0, total 0 ms

