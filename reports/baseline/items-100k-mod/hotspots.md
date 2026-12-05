# JVM hotspots (JFR ExecutionSample)

Samples: 4410

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12048` |
| 2 | 4.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10537` |
| 3 | 3.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12052` |
| 5 | 3.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12067` |
| 7 | 2.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10226` |
| 8 | 1.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6922` |
| 9 | 1.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.22% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16857` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7436` |
| 13 | 1.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12053` |
| 15 | 1.00% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18490` |
| 17 | 0.88% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 18 | 0.77% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 19 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10232` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12055` |
| 21 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12050` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10227` |
| 23 | 0.63% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7041` |
| 25 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18504` |
| 26 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12079` |
| 27 | 0.36% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 28 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 29 | 0.36% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 30 | 0.36% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7445` |
| 32 | 0.34% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3866` |
| 33 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 34 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 35 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 36 | 0.32% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9949` |
| 38 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10718` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3861` |
| 40 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 41 | 0.29% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 42 | 0.29% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 43 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 44 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 45 | 0.27% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7159` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3871` |
| 47 | 0.25% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18431` |
| 49 | 0.25% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 50 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18500` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 52 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 53 | 0.23% | `java.lang.Class.cast(Object) line: 3491` |
| 54 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7448` |
| 56 | 0.23% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10113` |
| 58 | 0.20% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 59 | 0.20% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 60 | 0.20% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.74% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 10.93% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.85% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.81% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.38% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 6 | 2.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7159` |
| 8 | 1.68% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6908` |
| 9 | 1.54% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6922` |
| 10 | 1.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 11 | 1.29% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16849` |
| 13 | 1.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10232` |
| 14 | 1.02% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10243` |
| 17 | 0.61% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 18 | 0.52% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 19 | 0.52% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 20 | 0.52% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 21 | 0.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10389` |
| 22 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 23 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.41% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.41% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12057` |
| 27 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 28 | 0.34% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 29 | 0.34% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7945` |
| 30 | 0.32% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |

GC pauses: 0, total 0 ms

