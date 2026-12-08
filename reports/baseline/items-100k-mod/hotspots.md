# JVM hotspots (JFR ExecutionSample)

Samples: 4062

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 8.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 6.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.13% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 5 | 2.31% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 6 | 2.22% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 7 | 1.70% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16966` |
| 8 | 1.50% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.35% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 10 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19177` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 13 | 0.89% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.81% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 15 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.66% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 17 | 0.62% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 18 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19179` |
| 19 | 0.57% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9491` |
| 20 | 0.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12013` |
| 21 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 22 | 0.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10806` |
| 23 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19716` |
| 25 | 0.37% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 26 | 0.37% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 27 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 28 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 29 | 0.34% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.32% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 31 | 0.32% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 32 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 33 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19195` |
| 34 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 35 | 0.30% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 36 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12012` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 39 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 40 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7473` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 42 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 43 | 0.25% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 44 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 45 | 0.25% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 48 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 49 | 0.22% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 50 | 0.22% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 51 | 0.22% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3896` |
| 53 | 0.20% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 54 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 55 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 58 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 59 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 60 | 0.17% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.57% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 2 | 11.57% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 6.52% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.36% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 5 | 3.30% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.78% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 7 | 1.75% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 1.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 10 | 1.50% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.48% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16958` |
| 12 | 1.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 1.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 14 | 0.91% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 15 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.69% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9498` |
| 17 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.52% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 19 | 0.49% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 20 | 0.47% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 21 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9493` |
| 22 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10477` |
| 24 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 25 | 0.37% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.34% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7972` |
| 27 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 28 | 0.32% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 29 | 0.32% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue.<init>() line: 90` |
| 30 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19596` |

GC pauses: 0, total 0 ms

