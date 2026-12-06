# JVM hotspots (JFR ExecutionSample)

Samples: 2687

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18252` |
| 2 | 5.99% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 2.83% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16909` |
| 4 | 2.79% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.34% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.12% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 1.75% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11985` |
| 8 | 1.64% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.38% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.23% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.97% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.93% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 14 | 0.71% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 15 | 0.60% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 16 | 0.56% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 17 | 0.52% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 18 | 0.52% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15455` |
| 19 | 0.52% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 0.48% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 21 | 0.48% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 22 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15487` |
| 23 | 0.48% | `java.lang.Double.isFinite(double) line: 1023` |
| 24 | 0.45% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 25 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 26 | 0.41% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 27 | 0.41% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 28 | 0.41% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 29 | 0.41% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18693` |
| 31 | 0.41% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 32 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15513` |
| 34 | 0.33% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 35 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 36 | 0.33% | `java.util.HashMap.getNode(Object) line: 586` |
| 37 | 0.33% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 38 | 0.33% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 39 | 0.30% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 40 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 41 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 42 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 43 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 44 | 0.30% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11275` |
| 45 | 0.30% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 46 | 0.30% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3559` |
| 47 | 0.26% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 48 | 0.26% | `java.lang.StringLatin1.charAt(byte[], int) line: 45` |
| 49 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 50 | 0.22% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3473` |
| 53 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 54 | 0.19% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 55 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 56 | 0.19% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 57 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 743` |
| 58 | 0.19% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 59 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18693` |
| 2 | 6.51% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15418` |
| 3 | 3.20% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 2.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.34% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.08% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18259` |
| 7 | 1.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9529` |
| 8 | 1.97% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 1.64% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 12 | 1.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16917` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12137` |
| 15 | 0.86% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 17 | 0.74% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.71% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 19 | 0.71% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 20 | 0.67% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 21 | 0.63% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 22 | 0.63% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15439` |
| 24 | 0.52% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 25 | 0.48% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18275` |
| 27 | 0.45% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.45% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 29 | 0.45% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 30 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

GC pauses: 0, total 0 ms

