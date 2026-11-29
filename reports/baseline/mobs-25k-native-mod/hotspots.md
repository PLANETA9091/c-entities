# JVM hotspots (JFR ExecutionSample)

Samples: 2416

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 4.35% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 2 | 3.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 3 | 2.86% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 4 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 5 | 2.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.07% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 1.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 1.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.78% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10995` |
| 12 | 1.32% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 13 | 1.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.24% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 1.08% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 16 | 0.83% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 17 | 0.79% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 18 | 0.70% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 19 | 0.70% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.62% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 21 | 0.58% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 22 | 0.58% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 23 | 0.58% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 24 | 0.58% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14167` |
| 25 | 0.58% | `java.util.HashMap.getNode(Object) line: 586` |
| 26 | 0.54% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 27 | 0.54% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 28 | 0.50% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 29 | 0.46% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 30 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 31 | 0.41% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 32 | 0.41% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 33 | 0.41% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 34 | 0.41% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 35 | 0.37% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 36 | 0.37% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 2936` |
| 37 | 0.33% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 38 | 0.33% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 39 | 0.33% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5192` |
| 40 | 0.33% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3149` |
| 41 | 0.29% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 42 | 0.29% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 43 | 0.29% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 44 | 0.29% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 45 | 0.29% | `net.minecraft.world.level.chunk.ProtoChunk.setBlockState(BlockPos, BlockState, int) line: 190` |
| 46 | 0.29% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 47 | 0.29% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 48 | 0.25% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 49 | 0.25% | `java.lang.String.length() line: 1583` |
| 50 | 0.25% | `net.minecraft.server.level.WorldGenRegion.getChunk(int, int) line: 175` |
| 51 | 0.25% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 52 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 53 | 0.25% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 12851` |
| 54 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 55 | 0.21% | `java.lang.AbstractStringBuilder.ensureCapacityNewCoder(byte[], byte, int, int, byte) line: 290` |
| 56 | 0.21% | `jdk.internal.classfile.impl.EntryMap.firstToken(int) line: 92` |
| 57 | 0.21% | `java.util.ArrayList.elementData(int) line: 412` |
| 58 | 0.21% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 59 | 0.21% | `java.lang.Class.cast(Object) line: 3491` |
| 60 | 0.21% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 2 | 5.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8735` |
| 3 | 4.18% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 4 | 3.10% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14117` |
| 5 | 2.98% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 2.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16866` |
| 8 | 1.99% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.90% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 10 | 1.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 11 | 1.82% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.78% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 13 | 1.66% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11147` |
| 15 | 1.12% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 16 | 1.03% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 17 | 0.87% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 18 | 0.83% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15590` |
| 19 | 0.70% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16869` |
| 20 | 0.66% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14137` |
| 21 | 0.62% | `java.util.HashMap.containsKey(Object) line: 603` |
| 22 | 0.54% | `java.util.zip.ZipFile.getEntry(String) line: 294` |
| 23 | 0.54% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.46% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 25 | 0.46% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.46% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14145` |
| 28 | 0.41% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 29 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 30 | 0.41% | `net.minecraft.world.entity.Entity.isPassenger() line: 3733` |

GC pauses: 0, total 0 ms

