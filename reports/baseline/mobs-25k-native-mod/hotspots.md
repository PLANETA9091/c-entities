# JVM hotspots (JFR ExecutionSample)

Samples: 3322

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.11% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14367` |
| 2 | 5.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17023` |
| 3 | 2.68% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15743` |
| 4 | 2.05% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 1.87% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 8 | 1.29% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.14% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 10 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11156` |
| 11 | 0.84% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 12 | 0.78% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.75% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 14 | 0.57% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.54% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 16 | 0.54% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 17 | 0.51% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 18 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17301` |
| 19 | 0.48% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 20 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 21 | 0.48% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 22 | 0.48% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 23 | 0.45% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 24 | 0.45% | `java.util.HashMap.getNode(Object) line: 586` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3310` |
| 26 | 0.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.39% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 28 | 0.36% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 29 | 0.36% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 30 | 0.36% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 31 | 0.36% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 32 | 0.33% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 33 | 0.33% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 34 | 0.33% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 35 | 0.33% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 36 | 0.33% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 37 | 0.33% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 38 | 0.33% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 39 | 0.27% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 40 | 0.27% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 41 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 740` |
| 42 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14355` |
| 44 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 45 | 0.24% | `com.mojang.serialization.DataResult$Instance.ap2(App, App, App) line: 434` |
| 46 | 0.24% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 47 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkLoadTask.<init>(ChunkTaskScheduler, ServerLevel, int, int, NewChunkHolder, Priority) line: 49` |
| 48 | 0.24% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14373` |
| 50 | 0.24% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11308` |
| 52 | 0.21% | `java.lang.Class.cast(Object) line: 3492` |
| 53 | 0.21% | `net.minecraft.world.level.chunk.ProtoChunk.moonrise$getBlock(int, int, int) line: 67` |
| 54 | 0.21% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 55 | 0.21% | `it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.nextEntry() line: 655` |
| 56 | 0.21% | `java.lang.Class.cast(Object) line: 3491` |
| 57 | 0.21% | `net.minecraft.util.SimpleBitStorage.get(int) line: 348` |
| 58 | 0.21% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 59 | 0.21% | `java.util.ArrayList$Itr.next() line: 1058` |
| 60 | 0.21% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5173` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8896` |
| 2 | 6.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17301` |
| 3 | 3.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 2.92% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 2.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14278` |
| 6 | 2.05% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 1.60% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 8 | 1.54% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 10 | 1.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17027` |
| 11 | 1.14% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 12 | 1.08% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 0.90% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 0.75% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11308` |
| 15 | 0.69% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 16 | 0.66% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 17 | 0.66% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.63% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 19 | 0.60% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 20 | 0.54% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 21 | 0.54% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 22 | 0.51% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.51% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15751` |
| 24 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.48% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 26 | 0.48% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 27 | 0.45% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3092` |
| 28 | 0.42% | `net.minecraft.nbt.ListTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 74` |
| 29 | 0.42% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 30 | 0.39% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |

GC pauses: 0, total 0 ms

