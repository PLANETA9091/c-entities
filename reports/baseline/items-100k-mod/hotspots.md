# JVM hotspots (JFR ExecutionSample)

Samples: 4365

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 4.08% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 3.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 4 | 3.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 5 | 2.96% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6544` |
| 6 | 2.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 7 | 2.54% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11126` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.37% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 12 | 1.17% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 14 | 0.99% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17122` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11109` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15579` |
| 17 | 0.92% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 18 | 0.85% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 19 | 0.78% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 20 | 0.71% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 21 | 0.69% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.69% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1100` |
| 23 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17136` |
| 24 | 0.64% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3466` |
| 25 | 0.60% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 27 | 0.57% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11114` |
| 28 | 0.50% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7005` |
| 29 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 30 | 0.44% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 31 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11138` |
| 32 | 0.39% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3461` |
| 34 | 0.39% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1291` |
| 35 | 0.37% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 36 | 0.34% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 37 | 0.32% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 38 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9191` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17459` |
| 40 | 0.30% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 41 | 0.30% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 42 | 0.30% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 43 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 44 | 0.27% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10984` |
| 47 | 0.27% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 48 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 49 | 0.25% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 50 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9376` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1103` |
| 53 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 54 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 55 | 0.23% | `java.lang.Double.isFinite(double) line: 1023` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3471` |
| 57 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9355` |
| 58 | 0.21% | `net.minecraft.world.entity.Entity.updateFluidInteraction() line: 2218` |
| 59 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 60 | 0.18% | `com.viaversion.viaversion.util.MinecraftKey.isValidPath(String) line: 92` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.14% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 10.79% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.08% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.67% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 5 | 3.00% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 1.95% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1102` |
| 8 | 1.74% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6731` |
| 9 | 1.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15571` |
| 11 | 1.15% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11116` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 14 | 0.99% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 15 | 0.89% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.78% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6485` |
| 17 | 0.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9478` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1107` |
| 19 | 0.60% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7466` |
| 20 | 0.53% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 22 | 0.48% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 23 | 0.46% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 24 | 0.46% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.44% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9619` |
| 27 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.41% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 994` |
| 30 | 0.37% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

