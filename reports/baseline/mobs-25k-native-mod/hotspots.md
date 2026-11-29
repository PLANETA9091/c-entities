# JVM hotspots (JFR ExecutionSample)

Samples: 3474

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 2 | 5.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 3 | 2.94% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 4 | 2.01% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10995` |
| 5 | 1.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.27% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.21% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 0.98% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 0.83% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 12 | 0.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 13 | 0.69% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 14 | 0.66% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 15 | 0.66% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 0.52% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 17 | 0.49% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 18 | 0.49% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 19 | 0.46% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 20 | 0.46% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 21 | 0.46% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 22 | 0.43% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 23 | 0.43% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 24 | 0.43% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 25 | 0.43% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 26 | 0.40% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 27 | 0.40% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 28 | 0.37% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 29 | 0.37% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3149` |
| 30 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 31 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 32 | 0.35% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 33 | 0.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 34 | 0.32% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 35 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 36 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 37 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 38 | 0.29% | `java.util.HashMap.getNode(Object) line: 586` |
| 39 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 40 | 0.29% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 41 | 0.26% | `java.util.HashMap.getNode(Object) line: 579` |
| 42 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 43 | 0.26% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 44 | 0.26% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 45 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 12843` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17422` |
| 48 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 49 | 0.23% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14146` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 2899` |
| 52 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 53 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 54 | 0.20% | `java.util.BitSet.expandTo(int) line: 357` |
| 55 | 0.20% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 56 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5188` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14145` |
| 58 | 0.20% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 59 | 0.20% | `java.util.ArrayList$Itr.next() line: 1058` |
| 60 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8735` |
| 2 | 5.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 3 | 3.11% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 4 | 3.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.39% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 1.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.55% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14117` |
| 8 | 1.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.21% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.21% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 11 | 1.18% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.12% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 13 | 0.95% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16866` |
| 14 | 0.83% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11147` |
| 15 | 0.66% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.66% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15590` |
| 17 | 0.60% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 18 | 0.60% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.60% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 20 | 0.52% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 21 | 0.49% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 22 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 23 | 0.43% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 24 | 0.43% | `java.util.zip.ZipFile.getEntry(String) line: 294` |
| 25 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 26 | 0.43% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 27 | 0.40% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 28 | 0.40% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 29 | 0.40% | `net.minecraft.util.StaticCache2D.lambda$map$0(StaticCache2D$MappingFunction, int, int) line: 36` |
| 30 | 0.37% | `net.minecraft.world.level.chunk.ChunkAccess.setBlockState(BlockPos, BlockState) line: 206` |

GC pauses: 0, total 0 ms

