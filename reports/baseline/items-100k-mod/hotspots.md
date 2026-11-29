# JVM hotspots (JFR ExecutionSample)

Samples: 4100

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9914` |
| 2 | 7.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11254` |
| 3 | 6.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.66% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11258` |
| 6 | 2.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7143` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11259` |
| 8 | 1.37% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 9 | 1.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15726` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 0.95% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 0.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11261` |
| 15 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17269` |
| 16 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9615` |
| 17 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 18 | 0.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11285` |
| 19 | 0.51% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 20 | 0.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11131` |
| 21 | 0.49% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17283` |
| 23 | 0.46% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 24 | 0.41% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7152` |
| 25 | 0.41% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1250` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11273` |
| 27 | 0.39% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 28 | 0.39% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10095` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3613` |
| 31 | 0.37% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3608` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11256` |
| 34 | 0.37% | `java.util.ArrayList$Itr.next() line: 1058` |
| 35 | 0.34% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 36 | 0.34% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9338` |
| 38 | 0.32% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17271` |
| 40 | 0.27% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 41 | 0.27% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9621` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17279` |
| 44 | 0.27% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 45 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 46 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 47 | 0.24% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 48 | 0.24% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 49 | 0.22% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 50 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 51 | 0.20% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 52 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 740` |
| 53 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6691` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6765` |
| 56 | 0.17% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 57 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 58 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 59 | 0.17% | `net.minecraft.world.level.levelgen.Heightmap.lambda$static$0(BlockState) line: 28` |
| 60 | 0.17% | `net.minecraft.server.level.WorldGenRegion.getChunk(int, int) line: 175` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 16.61% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 11.39% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 6.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.05% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6878` |
| 5 | 2.44% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 1.95% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1247` |
| 7 | 1.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9625` |
| 10 | 1.34% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 11 | 1.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6646` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15718` |
| 13 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 1.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9621` |
| 15 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.78% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11263` |
| 18 | 0.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9766` |
| 19 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.41% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 21 | 0.41% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 22 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 23 | 0.41% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 24 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 25 | 0.37% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 26 | 0.37% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 27 | 0.37% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 28 | 0.32% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 29 | 0.32% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |
| 30 | 0.29% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |

GC pauses: 0, total 0 ms

