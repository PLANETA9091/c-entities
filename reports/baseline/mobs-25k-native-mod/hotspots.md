# JVM hotspots (JFR ExecutionSample)

Samples: 2550

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 3.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 2 | 3.57% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 3 | 3.33% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.35% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 6 | 2.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.96% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 8 | 1.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 9 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19567` |
| 10 | 1.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.25% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17682` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15690` |
| 13 | 1.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19526` |
| 14 | 1.18% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 15 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12220` |
| 16 | 1.02% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 17 | 0.78% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 18 | 0.71% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 19 | 0.67% | `java.util.HashMap.getNode(Object) line: 586` |
| 20 | 0.63% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 21 | 0.63% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 22 | 0.59% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19061` |
| 24 | 0.51% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 25 | 0.51% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 26 | 0.47% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 27 | 0.43% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 28 | 0.43% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17543` |
| 30 | 0.39% | `sun.misc.Unsafe.getFloat(Object, long) line: 383` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 576` |
| 32 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 33 | 0.35% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 34 | 0.35% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 35 | 0.35% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 36 | 0.35% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 37 | 0.31% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 38 | 0.31% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 39 | 0.31% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 40 | 0.31% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 41 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 42 | 0.27% | `net.minecraft.world.level.levelgen.Heightmap.lambda$static$0(BlockState) line: 28` |
| 43 | 0.27% | `ca.spottedleaf.ioutil.stream.AbstractBufferOutputStream.writeBytes(String, int, int) line: 159` |
| 44 | 0.24% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 45 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 46 | 0.24% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 47 | 0.24% | `org.objectweb.asm.commons.Remapper.mapType(Type) line: 129` |
| 48 | 0.24% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 49 | 0.24% | `java.util.ArrayList$Itr.next() line: 1058` |
| 50 | 0.24% | `net.minecraft.world.entity.LivingEntity.isCollidable(boolean) line: 4095` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15748` |
| 52 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15722` |
| 53 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 54 | 0.24% | `java.util.ArrayList.isEmpty() line: 263` |
| 55 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 56 | 0.20% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 57 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 58 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 874` |
| 59 | 0.20% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 60 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 4.82% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15653` |
| 2 | 4.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19567` |
| 3 | 3.33% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 2.71% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.35% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 7 | 2.27% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 8 | 2.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9750` |
| 9 | 1.96% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15674` |
| 10 | 1.96% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17647` |
| 12 | 1.45% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 13 | 1.18% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 573` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12372` |
| 16 | 0.90% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 17 | 0.90% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 18 | 0.71% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 17146` |
| 19 | 0.63% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 20 | 0.63% | `net.minecraft.server.level.ServerLevel.isPositionEntityTicking(BlockPos) line: 2933` |
| 21 | 0.59% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 22 | 0.59% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19034` |
| 23 | 0.55% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 24 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.55% | `java.util.HashMap.containsKey(Object) line: 603` |
| 26 | 0.51% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 27 | 0.51% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 28 | 0.47% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19050` |
| 30 | 0.39% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |

GC pauses: 0, total 0 ms

