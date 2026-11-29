# JVM hotspots (JFR ExecutionSample)

Samples: 4646

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 5.88% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 4 | 2.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 5 | 2.41% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.15% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 7 | 1.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 8 | 1.21% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15579` |
| 9 | 1.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 10 | 1.10% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.10% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17122` |
| 14 | 0.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11114` |
| 15 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11126` |
| 16 | 0.75% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 17 | 0.73% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 18 | 0.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17136` |
| 19 | 0.47% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3466` |
| 20 | 0.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 21 | 0.41% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 22 | 0.34% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 23 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11138` |
| 24 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10984` |
| 25 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 26 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 27 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11109` |
| 28 | 0.34% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6524` |
| 29 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1100` |
| 30 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9191` |
| 31 | 0.32% | `java.util.ArrayList$Itr.next() line: 1058` |
| 32 | 0.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7005` |
| 33 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 34 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 35 | 0.30% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 36 | 0.28% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 37 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 38 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 39 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17124` |
| 40 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 41 | 0.26% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 42 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 43 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3462` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3471` |
| 47 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 48 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 49 | 0.24% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 50 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17132` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9355` |
| 52 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3461` |
| 53 | 0.24% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6618` |
| 54 | 0.24% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1105` |
| 55 | 0.22% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 56 | 0.22% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 57 | 0.22% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 58 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 59 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 60 | 0.19% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.70% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.98% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.88% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.76% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6731` |
| 6 | 2.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1102` |
| 8 | 1.27% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 10 | 1.18% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 11 | 1.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11116` |
| 14 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 15 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9478` |
| 16 | 0.67% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15571` |
| 17 | 0.56% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.43% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 19 | 0.43% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 21 | 0.43% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6485` |
| 22 | 0.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9619` |
| 23 | 0.39% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 24 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1107` |
| 25 | 0.32% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 26 | 0.32% | `java.util.ArrayList.grow(int) line: 238` |
| 27 | 0.30% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 28 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 29 | 0.28% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 30 | 0.28% | `com.mojang.serialization.Codec$2.encode(Object, DynamicOps, Object) line: 79` |

GC pauses: 0, total 0 ms

