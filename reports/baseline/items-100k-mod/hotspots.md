# JVM hotspots (JFR ExecutionSample)

Samples: 5285

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 4.56% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 4 | 3.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 5 | 2.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 6 | 2.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 7 | 1.84% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.72% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.63% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16633` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11844` |
| 11 | 1.36% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 13 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 14 | 0.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 15 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 16 | 0.91% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 17 | 0.89% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 18 | 0.76% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18083` |
| 20 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 21 | 0.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11856` |
| 22 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18266` |
| 23 | 0.59% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 24 | 0.45% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7444` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 27 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11832` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7441` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11814` |
| 31 | 0.40% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 32 | 0.38% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.38% | `java.util.ArrayList$Itr.next() line: 1058` |
| 34 | 0.36% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 35 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 36 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6943` |
| 37 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7046` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7037` |
| 40 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 41 | 0.26% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 42 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 43 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3858` |
| 45 | 0.23% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 46 | 0.23% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 47 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18280` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11701` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11813` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11831` |
| 52 | 0.23% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$EntryIterator.next() line: 745` |
| 53 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 54 | 0.21% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 55 | 0.21% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9769` |
| 57 | 0.21% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10169` |
| 60 | 0.19% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.52% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 10.65% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.56% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.59% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 6 | 2.14% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7155` |
| 7 | 1.80% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16625` |
| 9 | 1.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 10 | 1.70% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 12 | 1.36% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6904` |
| 13 | 1.23% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 14 | 1.08% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11834` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10188` |
| 16 | 0.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 17 | 0.74% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 18 | 0.59% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 19 | 0.57% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 20 | 0.55% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.49% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 23 | 0.44% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 24 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Level, int, int) line: 146` |
| 25 | 0.40% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.40% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 27 | 0.40% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 28 | 0.40% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7910` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10334` |
| 30 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |

GC pauses: 0, total 0 ms

