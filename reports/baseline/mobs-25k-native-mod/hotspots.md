# JVM hotspots (JFR ExecutionSample)

Samples: 3094

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 4.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 3 | 2.04% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.87% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 6 | 1.65% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 7 | 1.62% | `java.lang.ThreadLocal.get() line: 171` |
| 8 | 1.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.20% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 10 | 0.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11550` |
| 11 | 0.84% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 0.81% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 13 | 0.71% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 14 | 0.68% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 15 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 16 | 0.58% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 17 | 0.58% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 18 | 0.55% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 19 | 0.55% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 21 | 0.45% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 22 | 0.45% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 23 | 0.45% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 24 | 0.45% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 25 | 0.42% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 26 | 0.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 27 | 0.42% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 28 | 0.42% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 29 | 0.42% | `java.util.HashMap.getNode(Object) line: 586` |
| 30 | 0.42% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3535` |
| 32 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.36% | `java.util.Comparator.lambda$comparingLong$6043328a$1(ToLongFunction, Object, Object) line: 515` |
| 34 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 35 | 0.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 36 | 0.32% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 37 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 38 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 39 | 0.29% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 40 | 0.29% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 41 | 0.29% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14862` |
| 43 | 0.29% | `com.mojang.serialization.Encoder$1.encode(Object, DynamicOps, Object) line: 25` |
| 44 | 0.26% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 45 | 0.26% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 46 | 0.26% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 49 | 0.23% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1475` |
| 50 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13416` |
| 52 | 0.23% | `net.minecraft.world.entity.LivingEntity.isPushable() line: 4085` |
| 53 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 54 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 55 | 0.19% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 56 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 743` |
| 57 | 0.19% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 58 | 0.19% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 59 | 0.19% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 5.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 2 | 5.56% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 3 | 3.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 1.87% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 1.87% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 1.62% | `dev.planeta9091.centities.CeHooks.checkThreadE$(Object, Entity, String) line: 14677` |
| 7 | 1.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 8 | 1.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 9 | 1.16% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 1.10% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 11 | 1.07% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14846` |
| 12 | 1.00% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 13 | 0.90% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 14 | 0.87% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 15 | 0.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 16 | 0.81% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 17 | 0.78% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.71% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 19 | 0.71% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 21 | 0.65% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 23 | 0.52% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 24 | 0.48% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 25 | 0.45% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 26 | 0.45% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 27 | 0.42% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 28 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 29 | 0.42% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 30 | 0.42% | `java.util.HashMap.containsKey(Object) line: 603` |

GC pauses: 0, total 0 ms

