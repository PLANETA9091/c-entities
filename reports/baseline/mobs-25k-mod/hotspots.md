# JVM hotspots (JFR ExecutionSample)

Samples: 1387

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 2 | 3.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 3 | 1.08% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 4 | 1.01% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 5 | 0.79% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 6 | 0.65% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 7 | 0.65% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 8 | 0.65% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 9 | 0.58% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 10 | 0.58% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 11 | 0.58% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 12 | 0.58% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 13 | 0.50% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 14 | 0.50% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 15 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 16 | 0.43% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 17 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 883` |
| 18 | 0.36% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.lambda$setGenerationTask$0(ChunkProgressionTask, ChunkStatus, List, ChunkAccess, Throwable) line: 1622` |
| 19 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 20 | 0.29% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 21 | 0.29% | `net.minecraft.world.level.biome.Climate$RTree.lambda$comparator$0(int, boolean, Climate$RTree$Node) line: 405` |
| 22 | 0.29% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 23 | 0.29% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 24 | 0.29% | `java.lang.Class.cast(Object) line: 3491` |
| 25 | 0.29% | `java.util.Collection.stream() line: 748` |
| 26 | 0.29% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 27 | 0.29% | `net.minecraft.server.level.WorldGenRegion.getChunk(int, int) line: 175` |
| 28 | 0.29% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.29% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1156` |
| 30 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 31 | 0.29% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 32 | 0.29% | `java.lang.StringBuilder.append(String) line: 179` |
| 33 | 0.22% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 636` |
| 34 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 35 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 36 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 37 | 0.22% | `paperclip.libs.io.sigpipe.jbsdiff.Patch.patch(byte[], byte[], OutputStream) line: 94` |
| 38 | 0.22% | `java.lang.String.hashCode() line: 2433` |
| 39 | 0.22% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 40 | 0.22% | `java.util.Objects.checkIndex(int, int) line: 365` |
| 41 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil.isJoinNonEmpty(VoxelShape, VoxelShape, BooleanOp) line: 1336` |
| 42 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 43 | 0.22% | `java.util.Objects.equals(Object, Object) line: 62` |
| 44 | 0.22% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 45 | 0.22% | `java.util.zip.ZipFile$ZipFileInflaterInputStream.fill() line: 449` |
| 46 | 0.22% | `jdk.internal.misc.Unsafe.allocateUninitializedArray(Class, int) line: 1396` |
| 47 | 0.22% | `java.math.BigInteger.montReduce(int[], int[], int, int) line: 3290` |
| 48 | 0.22% | `java.lang.String.equals(Object) line: 1926` |
| 49 | 0.22% | `org.objectweb.asm.ClassReader.readUtf(int, char[]) line: 3749` |
| 50 | 0.22% | `org.objectweb.asm.commons.Remapper.mapType(Type) line: 129` |
| 51 | 0.22% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 52 | 0.22% | `java.lang.Class.cast(Object) line: 3492` |
| 53 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 54 | 0.22% | `net.minecraft.world.attribute.EnvironmentAttributeSystem.lambda$addBiomeLayer$0(Holder$Reference) line: 85` |
| 55 | 0.22% | `net.minecraft.world.level.biome.BiomeManager.getBiome(int, int, int) line: 58` |
| 56 | 0.22% | `net.minecraft.world.level.chunk.LevelChunkSection.setBlockState(int, int, int, BlockState, boolean) line: 167` |
| 57 | 0.22% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 58 | 0.22% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 29` |
| 59 | 0.22% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 60 | 0.22% | `net.minecraft.server.PlayerAdvancements.checkForAutomaticTriggers(ServerAdvancementManager) line: 106` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 2 | 4.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 3 | 1.80% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 4 | 1.30% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 5 | 0.94% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 6 | 0.87% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 7 | 0.87% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 8 | 0.87% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 9 | 0.72% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 10 | 0.65% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 11 | 0.65% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 12 | 0.58% | `java.util.HashMap.put(Object, Object) line: 619` |
| 13 | 0.58% | `sun.security.util.math.intpoly.IntegerPolynomial$MutableElement.setProduct(IntegerModuloP) line: 753` |
| 14 | 0.58% | `net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator.buildSurface(ChunkAccess, NoiseChunk, RandomState, BiomeManager, Set, MaterialRule, ServerLevel) line: 227` |
| 15 | 0.58% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 16 | 0.50% | `java.lang.AbstractStringBuilder.append(String) line: 656` |
| 17 | 0.43% | `net.minecraft.world.phys.shapes.Shapes.joinIsNotEmpty(VoxelShape, VoxelShape, BooleanOp) line: 227` |
| 18 | 0.43% | `net.minecraft.util.StaticCache2D.create(int, int, int, StaticCache2D$Initializer) line: 18` |
| 19 | 0.43% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.light(LightChunkGetter, ChunkAccess, Boolean[]) line: 914` |
| 20 | 0.43% | `com.mojang.serialization.codecs.RecordCodecBuilder$2.encode(Object, DynamicOps, RecordBuilder) line: 112` |
| 21 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkProgressionTask.complete0(ChunkAccess, Throwable) line: 91` |
| 22 | 0.43% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 23 | 0.36% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.36% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder.lambda$setGenerationTask$0(ChunkProgressionTask, ChunkStatus, List, ChunkAccess, Throwable) line: 1624` |
| 25 | 0.36% | `net.minecraft.world.level.chunk.PalettedContainer.pack(Strategy) line: 364` |
| 26 | 0.36% | `net.minecraft.server.MinecraftServer.lambda$spin$0(AtomicReference) line: 300` |
| 27 | 0.29% | `io.papermc.paperclip.PatchEntry.applyPatch(Map, Path, Path) line: 122` |
| 28 | 0.29% | `java.lang.String.replace(char, char) line: 2998` |
| 29 | 0.29% | `net.minecraft.util.parsing.packrat.Rule$WrappedTerm.parse(ParseState) line: 38` |
| 30 | 0.29% | `java.util.Comparator.lambda$comparingLong$6043328a$1(ToLongFunction, Object, Object) line: 515` |

GC pauses: 0, total 0 ms

