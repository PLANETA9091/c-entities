# JVM hotspots (JFR ExecutionSample)

Samples: 3523

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 5.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 4 | 3.63% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 7 | 1.73% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 8 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 9 | 1.25% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.11% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16633` |
| 11 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 12 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18266` |
| 14 | 0.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11844` |
| 17 | 0.74% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 18 | 0.68% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7441` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 20 | 0.68% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 21 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10663` |
| 22 | 0.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11832` |
| 23 | 0.60% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.54% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 26 | 0.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11827` |
| 27 | 0.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18276` |
| 28 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 29 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 30 | 0.37% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 31 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 32 | 0.37% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18605` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9894` |
| 35 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 36 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10058` |
| 37 | 0.31% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 38 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11856` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3858` |
| 41 | 0.28% | `java.lang.Class.cast(Object) line: 3491` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 44 | 0.26% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 46 | 0.26% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1659` |
| 48 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 49 | 0.23% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 50 | 0.23% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 51 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 52 | 0.23% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 53 | 0.23% | `java.util.ArrayList$Itr.next() line: 1058` |
| 54 | 0.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7037` |
| 55 | 0.20% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 56 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 57 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 58 | 0.20% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18268` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6943` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.24% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 11.47% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 6.78% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.87% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 5 | 2.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.64% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7155` |
| 7 | 1.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10188` |
| 9 | 1.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 10 | 1.14% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16625` |
| 12 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11834` |
| 14 | 0.91% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 15 | 0.88% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 16 | 0.74% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 17 | 0.60% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.60% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7910` |
| 19 | 0.54% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.54% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6904` |
| 21 | 0.54% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 22 | 0.51% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 23 | 0.45% | `net.minecraft.world.entity.item.ItemEntity.getItem()` |
| 24 | 0.43% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.40% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 26 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 27 | 0.37% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 28 | 0.34% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 29 | 0.31% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 30 | 0.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |

GC pauses: 0, total 0 ms

