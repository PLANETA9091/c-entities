# JVM hotspots (JFR ExecutionSample)

Samples: 4154

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 2 | 4.31% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10329` |
| 4 | 3.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |
| 5 | 2.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 7 | 2.21% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 8 | 1.61% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11677` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11691` |
| 11 | 1.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16480` |
| 13 | 1.18% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.16% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 16 | 1.08% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 17 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11674` |
| 18 | 0.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17930` |
| 19 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18113` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11679` |
| 21 | 0.72% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 24 | 0.48% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 25 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 26 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.41% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 28 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 29 | 0.39% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 30 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 31 | 0.36% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11703` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10510` |
| 34 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 35 | 0.34% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 36 | 0.34% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 37 | 0.34% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 38 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 39 | 0.31% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 40 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 41 | 0.29% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 43 | 0.26% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 44 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7145` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7422` |
| 47 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 48 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 49 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 50 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 51 | 0.24% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 52 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18123` |
| 53 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18127` |
| 54 | 0.24% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 55 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 56 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18452` |
| 58 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9905` |
| 59 | 0.19% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9741` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.45% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 10.16% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.31% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.25% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 6 | 2.21% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6899` |
| 7 | 2.21% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 8 | 2.02% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7145` |
| 9 | 1.52% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 10 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 11 | 1.30% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 12 | 1.18% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 14 | 1.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 15 | 1.13% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16472` |
| 16 | 0.75% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 17 | 0.65% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 18 | 0.63% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 20 | 0.58% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 21 | 0.48% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 22 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 23 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 25 | 0.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 26 | 0.41% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 27 | 0.36% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 28 | 0.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10181` |
| 29 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 30 | 0.36% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |

GC pauses: 0, total 0 ms

