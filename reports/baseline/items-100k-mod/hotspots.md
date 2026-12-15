# JVM hotspots (JFR ExecutionSample)

Samples: 1464

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.58% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 2 | 2.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 3 | 1.02% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 4 | 0.96% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 5 | 0.89% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 6 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 7 | 0.89% | `java.util.HashMap.getNode(Object) line: 586` |
| 8 | 0.82% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 9 | 0.82% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 10 | 0.68% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 11 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 12 | 0.48% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 13 | 0.48% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 14 | 0.48% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 15 | 0.41% | `java.lang.String.valueOf(Object) line: 4530` |
| 16 | 0.41% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 17 | 0.41% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 18 | 0.41% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 19 | 0.41% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 20 | 0.41% | `java.lang.String.length() line: 1583` |
| 21 | 0.34% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 22 | 0.34% | `java.io.BufferedReader.<init>(Reader, int) line: 108` |
| 23 | 0.34% | `java.lang.Math.unsignedMultiplyHigh(long, long) line: 1433` |
| 24 | 0.34% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 25 | 0.27% | `com.sun.crypto.provider.CounterMode.increment(byte[]) line: 169` |
| 26 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 27 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1410` |
| 28 | 0.27% | `java.nio.HeapByteBuffer.<init>(int, int, MemorySegment) line: 75` |
| 29 | 0.27% | `java.lang.AbstractStringBuilder.append(String) line: 656` |
| 30 | 0.27% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 31 | 0.27% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 32 | 0.27% | `net.minecraft.world.level.levelgen.Heightmap.lambda$static$0(BlockState) line: 28` |
| 33 | 0.27% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 34 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 35 | 0.27% | `java.lang.StackStreamFactory$ClassFrameBuffer.fill(ClassFrameInfo[], int, int) line: 696` |
| 36 | 0.27% | `java.util.concurrent.ConcurrentHashMap.get(Object) line: 951` |
| 37 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 38 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartB() line: 938` |
| 39 | 0.20% | `java.util.BitSet.expandTo(int) line: 357` |
| 40 | 0.20% | `jdk.internal.classfile.impl.SplitConstantPool.internalAdd(PoolEntry) line: 236` |
| 41 | 0.20% | `jdk.internal.classfile.impl.EntryMap.firstToken(int) line: 92` |
| 42 | 0.20% | `java.lang.StringLatin1.newString(byte[], int, int) line: 760` |
| 43 | 0.20% | `java.util.stream.ReferencePipeline$3$1.accept(Object) line: 214` |
| 44 | 0.20% | `net.minecraft.world.level.biome.Climate$RTree.buildParameterSpace(List) line: 455` |
| 45 | 0.20% | `java.math.BigInteger.implMultiplyToLen(int[], int, int[], int, int[]) line: 1863` |
| 46 | 0.20% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 47 | 0.20% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 48 | 0.20% | `java.util.Objects.requireNonNull(Object) line: 219` |
| 49 | 0.20% | `java.lang.AbstractStringBuilder.append(char) line: 903` |
| 50 | 0.20% | `org.objectweb.asm.Frame.execute(int, int, Symbol, SymbolTable) line: 835` |
| 51 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 741` |
| 52 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.addGenerationBlockingNeighbour(NewChunkHolder) line: 514` |
| 53 | 0.20% | `net.minecraft.world.level.levelgen.synth.SmearedPerlinNoise.addToVolume(DensityBuffer, DensityVolume, double, double, float) line: 204` |
| 54 | 0.20% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 55 | 0.20% | `java.util.concurrent.ConcurrentSkipListMap.cpr(Comparator, Object, Object) line: 393` |
| 56 | 0.20% | `net.minecraft.nbt.CompoundTag.<init>() line: 195` |
| 57 | 0.20% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.nextEntry() line: 655` |
| 58 | 0.20% | `java.lang.ThreadLocal.getMap(Thread) line: 285` |
| 59 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1158` |
| 60 | 0.20% | `java.lang.Class.cast(Object) line: 3491` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 2 | 4.58% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 3 | 1.64% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 4 | 1.02% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 5 | 1.02% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 6 | 1.02% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 7 | 0.96% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 8 | 0.89% | `java.util.HashMap.get(Object) line: 565` |
| 9 | 0.82% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 10 | 0.61% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 11 | 0.61% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 12 | 0.61% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 13 | 0.48% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 14 | 0.41% | `sun.security.util.math.intpoly.IntegerPolynomial$MutableElement.setProduct(IntegerModuloP) line: 753` |
| 15 | 0.41% | `java.util.ArrayList.grow(int) line: 238` |
| 16 | 0.41% | `net.minecraft.world.level.biome.Climate$RTree$SubTree.<init>(List) line: 525` |
| 17 | 0.41% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 126` |
| 18 | 0.41% | `net.minecraft.world.level.chunk.ProtoChunk.getBlockState(int, int, int) line: 161` |
| 19 | 0.34% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 20 | 0.34% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.isJoinNonEmpty(VoxelShape, VoxelShape, BooleanOp) line: 1336` |
| 21 | 0.34% | `java.util.Objects.equals(Object, Object) line: 62` |
| 22 | 0.34% | `java.io.BufferedReader.<init>(Reader) line: 121` |
| 23 | 0.34% | `java.lang.StringBuilder.append(String) line: 179` |
| 24 | 0.34% | `net.minecraft.world.level.chunk.PalettedContainer.pack(Strategy) line: 364` |
| 25 | 0.34% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 26 | 0.34% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 27 | 0.34% | `java.lang.StringBuilder.append(Object) line: 173` |
| 28 | 0.34% | `java.lang.AbstractStringBuilder.append(String) line: 659` |
| 29 | 0.27% | `java.math.BigInteger.multiplyToLen(int[], int, int[], int, int[]) line: 1844` |
| 30 | 0.27% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 206` |

GC pauses: 0, total 0 ms

