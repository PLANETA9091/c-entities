# JVM hotspots (JFR ExecutionSample)

Samples: 3718

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14864` |
| 2 | 4.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12651` |
| 3 | 2.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9172` |
| 5 | 1.83% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11372` |
| 6 | 1.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 1.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12887` |
| 9 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.05% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 0.59% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11367` |
| 12 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeItemTick(int, int, long[], int[], double[], int, int[], double[], int[], double[], int[], int[], int, long[], int[], int, Object[], Object[], byte[], float[], byte[], int[], int[], int[], int[], int, Class, Class, Class)` |
| 13 | 0.46% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 14 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 15 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 16 | 0.46% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 17 | 0.43% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 18 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 19 | 0.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8777` |
| 20 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 21 | 0.38% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 22 | 0.38% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 23 | 0.38% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.35% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 25 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14710` |
| 26 | 0.35% | `dev.planeta9091.centities.CeHooks.vec3Cached(ItemEntity, int, double, double, double) line: 5276` |
| 27 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 28 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8658` |
| 29 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11379` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9184` |
| 31 | 0.30% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9706` |
| 32 | 0.27% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 33 | 0.27% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 34 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12015` |
| 35 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 36 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 37 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28949` |
| 38 | 0.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 39 | 0.22% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 40 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 41 | 0.22% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 42 | 0.22% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 43 | 0.22% | `java.lang.Class.cast(Object) line: 3491` |
| 44 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9181` |
| 45 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 46 | 0.22% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 47 | 0.19% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 48 | 0.19% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 49 | 0.19% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 50 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 51 | 0.19% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 52 | 0.19% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8786` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.probeTpKnock(Object) line: 13660` |
| 54 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 55 | 0.16% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 56 | 0.16% | `java.lang.String.hashCode() line: 2433` |
| 57 | 0.16% | `java.util.HashMap.getNode(Object) line: 586` |
| 58 | 0.16% | `java.lang.Math.multiplyHigh(long, long) line: 1406` |
| 59 | 0.16% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 60 | 0.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12418` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.32% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.07% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8895` |
| 4 | 3.04% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11356` |
| 5 | 2.77% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 1.75% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 1.40% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8658` |
| 8 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.05% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11386` |
| 10 | 1.00% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11381` |
| 11 | 0.75% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 0.70% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 13 | 0.65% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 14 | 0.56% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 15 | 0.54% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.51% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 17 | 0.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11653` |
| 18 | 0.46% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 19 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.46% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20675` |
| 21 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28818` |
| 22 | 0.46% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11387` |
| 23 | 0.43% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.35% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 25 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27760` |
| 26 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 8644` |
| 27 | 0.30% | `java.math.BigInteger.multiplyToLen(int[], int, int[], int, int[]) line: 1844` |
| 28 | 0.30% | `net.minecraft.world.level.levelgen.synth.NoiseStack$SmearedPerlin.addToVolume(DensityBuffer, DensityVolume, double, double, float) line: 153` |
| 29 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12503` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20673` |

GC pauses: 0, total 0 ms

