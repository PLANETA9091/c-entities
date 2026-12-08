# JVM hotspots (JFR ExecutionSample)

Samples: 3468

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.48% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19254` |
| 3 | 2.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 4 | 2.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 5 | 1.96% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 1.90% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18755` |
| 7 | 1.85% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 8 | 1.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19295` |
| 12 | 0.98% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 0.98% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 14 | 0.89% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 15 | 0.89% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 0.87% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.75% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 18 | 0.69% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.63% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18789` |
| 20 | 0.61% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 21 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 22 | 0.52% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 23 | 0.46% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 24 | 0.46% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.46% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 26 | 0.43% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 27 | 0.43% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 28 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 29 | 0.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3361` |
| 31 | 0.35% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 32 | 0.35% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 33 | 0.35% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 34 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19177` |
| 35 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 36 | 0.35% | `java.util.ArrayList$Itr.next() line: 1058` |
| 37 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 38 | 0.32% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 39 | 0.32% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 40 | 0.32% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 41 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15494` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 43 | 0.32% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 44 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 45 | 0.32% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3574` |
| 46 | 0.29% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 47 | 0.29% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 48 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 49 | 0.29% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 50 | 0.29% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 51 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 52 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 53 | 0.26% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 54 | 0.23% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 55 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 56 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 57 | 0.23% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 58 | 0.23% | `com.viaversion.viaversion.util.MinecraftKey.isValidPath(String) line: 92` |
| 59 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 60 | 0.20% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 6.34% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 2 | 5.57% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 3.09% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 4 | 2.94% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19295` |
| 5 | 2.71% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 2.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 7 | 1.96% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.82% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 11 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 12 | 0.98% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 13 | 0.95% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15478` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17402` |
| 15 | 0.84% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 16 | 0.78% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 17 | 0.78% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.72% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.66% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.61% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 21 | 0.61% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18762` |
| 22 | 0.58% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 23 | 0.58% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.55% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 26 | 0.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12176` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3361` |
| 28 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 29 | 0.43% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 30 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 885` |

GC pauses: 0, total 0 ms

