# JVM hotspots (JFR ExecutionSample)

Samples: 4656

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 5.78% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 3 | 5.39% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 6 | 1.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 7 | 1.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 8 | 1.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 9 | 1.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16475` |
| 10 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 11 | 1.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 1.01% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11674` |
| 15 | 0.86% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11686` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18108` |
| 18 | 0.52% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 19 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 20 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18110` |
| 21 | 0.43% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 23 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11669` |
| 24 | 0.37% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 25 | 0.37% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 26 | 0.37% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 27 | 0.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 28 | 0.34% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 29 | 0.34% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 31 | 0.32% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 32 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 34 | 0.30% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 35 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 36 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 37 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18447` |
| 38 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 39 | 0.24% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.24% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 41 | 0.24% | `java.lang.String.equals(Object) line: 1926` |
| 42 | 0.24% | `ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue$LinkedNode.<init>(Object, MultiThreadedQueue$LinkedNode) line: 1250` |
| 43 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9740` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10505` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18109` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11655` |
| 48 | 0.24% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 49 | 0.21% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 50 | 0.21% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 51 | 0.21% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 52 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7422` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 55 | 0.19% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 56 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 57 | 0.19% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9741` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11698` |
| 60 | 0.19% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 16.09% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.88% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.39% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7145` |
| 5 | 2.56% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.87% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 8 | 1.46% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.35% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 11 | 0.99% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 12 | 0.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16467` |
| 13 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 15 | 0.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |
| 16 | 0.69% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 17 | 0.58% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.49% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 19 | 0.43% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.43% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.41% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 22 | 0.39% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 23 | 0.34% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.34% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 25 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10176` |
| 26 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 27 | 0.32% | `java.util.ArrayList.grow(int) line: 238` |
| 28 | 0.32% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 29 | 0.32% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7888` |
| 30 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

GC pauses: 0, total 0 ms

