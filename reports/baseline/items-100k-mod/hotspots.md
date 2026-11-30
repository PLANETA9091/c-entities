# JVM hotspots (JFR ExecutionSample)

Samples: 3928

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11527` |
| 2 | 7.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10186` |
| 3 | 5.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 3.08% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11532` |
| 6 | 1.99% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7339` |
| 7 | 1.91% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11531` |
| 8 | 1.65% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.40% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16050` |
| 10 | 1.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 11 | 1.20% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9887` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17663` |
| 16 | 0.74% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7348` |
| 17 | 0.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11558` |
| 18 | 0.59% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 19 | 0.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11529` |
| 20 | 0.56% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7351` |
| 21 | 0.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10367` |
| 23 | 0.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11534` |
| 24 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3798` |
| 25 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1422` |
| 27 | 0.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9610` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17665` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18000` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11546` |
| 31 | 0.33% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 32 | 0.33% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17673` |
| 34 | 0.33% | `java.lang.Double.isFinite(double) line: 1023` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9893` |
| 36 | 0.33% | `java.util.ArrayList$Itr.next() line: 1058` |
| 37 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 38 | 0.31% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 39 | 0.31% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1420` |
| 41 | 0.28% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 42 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 43 | 0.28% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17677` |
| 45 | 0.25% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 46 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 47 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 48 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 49 | 0.25% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 50 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3793` |
| 51 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 52 | 0.23% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 53 | 0.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6855` |
| 54 | 0.23% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11404` |
| 56 | 0.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6961` |
| 57 | 0.20% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 58 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 59 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 60 | 0.20% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.66% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 11.79% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.39% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7074` |
| 5 | 2.75% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1419` |
| 7 | 1.86% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.65% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 1.40% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 11 | 1.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9897` |
| 12 | 0.99% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16042` |
| 13 | 0.92% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6842` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9893` |
| 15 | 0.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11536` |
| 17 | 0.56% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.51% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 19 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.46% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10038` |
| 22 | 0.38% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 23 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.36% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 25 | 0.36% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 26 | 0.33% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 27 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 28 | 0.31% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 29 | 0.31% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |
| 30 | 0.28% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

