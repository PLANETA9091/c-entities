# JVM hotspots (JFR ExecutionSample)

Samples: 3258

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17150` |
| 2 | 4.45% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14494` |
| 3 | 2.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 4 | 2.15% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17428` |
| 6 | 1.90% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.81% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15870` |
| 8 | 1.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11283` |
| 9 | 1.69% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 11 | 1.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 12 | 1.26% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 0.95% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.77% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.68% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 16 | 0.68% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.61% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 18 | 0.58% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 20 | 0.55% | `java.util.HashMap.getNode(Object) line: 586` |
| 21 | 0.46% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 22 | 0.43% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3437` |
| 23 | 0.40% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 24 | 0.40% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 25 | 0.40% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.40% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 27 | 0.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 28 | 0.40% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 29 | 0.37% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14482` |
| 31 | 0.34% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 237` |
| 32 | 0.34% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3224` |
| 34 | 0.31% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 35 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 36 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 37 | 0.31% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 38 | 0.31% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 39 | 0.31% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 40 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 41 | 0.28% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 42 | 0.28% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 43 | 0.25% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 44 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 45 | 0.25% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 2447` |
| 46 | 0.25% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 47 | 0.25% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 13139` |
| 49 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 50 | 0.21% | `org.objectweb.asm.ClassReader.readCode(MethodVisitor, Context, int) line: 1744` |
| 51 | 0.21% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 52 | 0.21% | `java.lang.Class.cast(Object) line: 3491` |
| 53 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 513` |
| 55 | 0.21% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 510` |
| 57 | 0.18% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 58 | 0.18% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 59 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 60 | 0.18% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9023` |
| 2 | 4.94% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17428` |
| 3 | 2.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.39% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 6 | 2.21% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.15% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 2.15% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.90% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14405` |
| 10 | 1.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17154` |
| 11 | 1.47% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.38% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 13 | 1.01% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 512` |
| 14 | 0.95% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15878` |
| 15 | 0.77% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11435` |
| 17 | 0.71% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.64% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 19 | 0.64% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.61% | `org.objectweb.asm.ClassReader.readMethod(ClassVisitor, Context, int) line: 1534` |
| 21 | 0.58% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 507` |
| 23 | 0.55% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 24 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 25 | 0.52% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3219` |
| 27 | 0.40% | `java.util.ArrayList.grow(int) line: 238` |
| 28 | 0.40% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |
| 29 | 0.40% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17157` |

GC pauses: 0, total 0 ms

