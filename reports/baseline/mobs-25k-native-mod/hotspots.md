# JVM hotspots (JFR ExecutionSample)

Samples: 2701

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.26% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18292` |
| 3 | 2.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16931` |
| 4 | 2.52% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.44% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.93% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12007` |
| 9 | 1.41% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 0.85% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 13 | 0.70% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 14 | 0.70% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 15 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18832` |
| 16 | 0.67% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 17 | 0.63% | `java.util.HashMap.getNode(Object) line: 586` |
| 18 | 0.63% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 19 | 0.59% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 20 | 0.59% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 21 | 0.56% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18310` |
| 22 | 0.48% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 23 | 0.48% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.44% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15509` |
| 26 | 0.44% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 27 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 28 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 29 | 0.41% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 30 | 0.41% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 31 | 0.37% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 32 | 0.37% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 33 | 0.37% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 34 | 0.33% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 35 | 0.33% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 36 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 37 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 38 | 0.33% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 39 | 0.30% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 40 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 41 | 0.30% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 42 | 0.30% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 43 | 0.30% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13874` |
| 44 | 0.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15535` |
| 45 | 0.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15555` |
| 46 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 47 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 48 | 0.30% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18326` |
| 49 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 50 | 0.26% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 51 | 0.26% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 52 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 53 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 54 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 55 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15477` |
| 56 | 0.26% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 57 | 0.26% | `java.lang.Double.isFinite(double) line: 1023` |
| 58 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 59 | 0.26% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3571` |
| 60 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15440` |
| 2 | 5.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18832` |
| 3 | 3.37% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 2.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18299` |
| 5 | 2.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 1.89% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 7 | 1.81% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 1.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9551` |
| 9 | 1.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.41% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 11 | 1.26% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16939` |
| 12 | 1.11% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.04% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 15 | 0.85% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 16 | 0.81% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 17 | 0.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12159` |
| 18 | 0.70% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 19 | 0.67% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 20 | 0.67% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 21 | 0.67% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 22 | 0.63% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.63% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18315` |
| 24 | 0.59% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 25 | 0.56% | `java.util.HashMap.containsKey(Object) line: 603` |
| 26 | 0.48% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15461` |
| 28 | 0.48% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 29 | 0.44% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 30 | 0.44% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |

GC pauses: 0, total 0 ms

