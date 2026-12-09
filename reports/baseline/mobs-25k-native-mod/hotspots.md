# JVM hotspots (JFR ExecutionSample)

Samples: 3186

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 2 | 3.77% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18791` |
| 3 | 2.13% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 1.95% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 5 | 1.91% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 1.66% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 7 | 1.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 8 | 1.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 9 | 1.16% | `dev.planeta9091.centities.CeHooks.ubsEmpty(Entity) line: 17847` |
| 10 | 1.04% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 0.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12024` |
| 12 | 0.94% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 13 | 0.85% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 0.82% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 15 | 0.82% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 0.60% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 17 | 0.53% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 18 | 0.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 20 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 21 | 0.47% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 22 | 0.44% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 23 | 0.44% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 24 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18825` |
| 25 | 0.41% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 26 | 0.41% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 27 | 0.41% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 29 | 0.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19331` |
| 30 | 0.38% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 31 | 0.31% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 32 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 33 | 0.31% | `java.lang.Class.cast(Object) line: 3491` |
| 34 | 0.31% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 35 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 36 | 0.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15494` |
| 37 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 38 | 0.31% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 39 | 0.28% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 767` |
| 41 | 0.28% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 42 | 0.28% | `jdk.internal.foreign.HeapMemorySegmentImpl$OfByte.unsafeGetBase() line: 114` |
| 43 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 44 | 0.28% | `java.util.HashMap.getNode(Object) line: 586` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3574` |
| 46 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 47 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 48 | 0.25% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 49 | 0.25% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 50 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15526` |
| 51 | 0.25% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 52 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 53 | 0.22% | `net.minecraft.world.level.levelgen.material.rule.ConditionRule.lambda$compile$0(ConditionEvaluator, RuleEvaluator, int, int, int) line: 27` |
| 54 | 0.22% | `java.util.ArrayList$Itr.next() line: 1058` |
| 55 | 0.22% | `java.lang.Double.isFinite(double) line: 1023` |
| 56 | 0.22% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 57 | 0.19% | `jdk.internal.classfile.impl.EntryMap.firstToken(int) line: 92` |
| 58 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 59 | 0.19% | `com.mojang.serialization.DataResult$Success.<init>(Object, Lifecycle) line: 137` |
| 60 | 0.19% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 230` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.09% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 2 | 4.74% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19331` |
| 3 | 3.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 4 | 1.95% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 1.91% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 1.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 7 | 1.66% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 8 | 1.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 9 | 1.32% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 10 | 1.19% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19413` |
| 12 | 0.97% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12176` |
| 14 | 0.85% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15478` |
| 15 | 0.82% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17438` |
| 16 | 0.78% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 17 | 0.78% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 19 | 0.72% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 20 | 0.66% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 21 | 0.60% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 22 | 0.56% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 24 | 0.53% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 25 | 0.50% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 26 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 27 | 0.44% | `com.sun.crypto.provider.CounterMode.crypt(byte[], int, int, byte[], int) line: 195` |
| 28 | 0.44% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.light(LightChunkGetter, ChunkAccess, Boolean[]) line: 914` |
| 29 | 0.44% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5195` |
| 30 | 0.41% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

GC pauses: 0, total 0 ms

