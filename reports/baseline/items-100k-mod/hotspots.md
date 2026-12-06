# JVM hotspots (JFR ExecutionSample)

Samples: 3647

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.55% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 2 | 6.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 3 | 5.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10586` |
| 4 | 3.45% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12101` |
| 6 | 2.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7446` |
| 8 | 1.95% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10275` |
| 9 | 1.15% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16906` |
| 10 | 1.01% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 11 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 0.99% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.93% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10281` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6932` |
| 15 | 0.88% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 16 | 0.80% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18575` |
| 18 | 0.74% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 19 | 0.71% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7455` |
| 20 | 0.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12116` |
| 21 | 0.60% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10767` |
| 23 | 0.58% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12104` |
| 24 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10276` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3876` |
| 26 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19014` |
| 27 | 0.49% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 28 | 0.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6957` |
| 29 | 0.49% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3871` |
| 30 | 0.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12099` |
| 31 | 0.47% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12128` |
| 33 | 0.44% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 34 | 0.44% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7051` |
| 35 | 0.38% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 37 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11974` |
| 38 | 0.38% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 39 | 0.36% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 40 | 0.36% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 41 | 0.33% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 42 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 43 | 0.30% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 44 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 45 | 0.27% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10131` |
| 47 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 48 | 0.25% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 49 | 0.25% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 50 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18689` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18685` |
| 52 | 0.22% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 53 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 54 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 55 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 56 | 0.22% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 58 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10162` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.46% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 12.06% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 6.55% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.15% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7169` |
| 5 | 2.58% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.41% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 7 | 1.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.34% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6932` |
| 9 | 1.23% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.18% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16898` |
| 11 | 1.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10281` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12106` |
| 13 | 1.01% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 0.99% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 15 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.90% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6918` |
| 17 | 0.88% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 18 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 19 | 0.66% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 20 | 0.60% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.55% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 22 | 0.52% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 23 | 0.47% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 24 | 0.47% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7955` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10438` |
| 26 | 0.41% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 27 | 0.38% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 28 | 0.36% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 29 | 0.33% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 30 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

GC pauses: 0, total 0 ms

