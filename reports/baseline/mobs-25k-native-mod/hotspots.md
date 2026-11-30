# JVM hotspots (JFR ExecutionSample)

Samples: 3869

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.00% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14781` |
| 2 | 4.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17490` |
| 3 | 3.26% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 4 | 2.97% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 5 | 2.30% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16160` |
| 6 | 1.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11501` |
| 7 | 1.78% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 8 | 1.52% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 9 | 1.52% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 10 | 1.50% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 1.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 13 | 0.67% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 14 | 0.65% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14740` |
| 15 | 0.62% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 16 | 0.54% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 17 | 0.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.49% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17503` |
| 19 | 0.49% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 20 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 21 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 22 | 0.44% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 23 | 0.44% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 24 | 0.44% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 25 | 0.41% | `java.util.HashMap.getNode(Object) line: 586` |
| 26 | 0.39% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 27 | 0.39% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 28 | 0.34% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 29 | 0.34% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 30 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 13367` |
| 32 | 0.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3509` |
| 34 | 0.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14710` |
| 35 | 0.31% | `java.lang.Double.isFinite(double) line: 1023` |
| 36 | 0.28% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 37 | 0.28% | `java.lang.invoke.VarHandle.checkAccessModeThenIsDirect(VarHandle$AccessDescriptor) line: 2099` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7857` |
| 39 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14766` |
| 40 | 0.26% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 41 | 0.26% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 42 | 0.26% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 43 | 0.26% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 44 | 0.26% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 45 | 0.26% | `net.minecraft.world.level.chunk.LevelChunk.getBlockStateFinal(int, int, int) line: 285` |
| 46 | 0.26% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 91` |
| 47 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14706` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14734` |
| 50 | 0.26% | `net.minecraft.world.entity.EntitySelector.lambda$static$4(Entity) line: 17` |
| 51 | 0.23% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 52 | 0.23% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 53 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 54 | 0.23% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17511` |
| 56 | 0.23% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14787` |
| 58 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock() line: 824` |
| 59 | 0.21% | `com.google.common.collect.RegularImmutableList.get(int) line: 80` |
| 60 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17496` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9233` |
| 2 | 5.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17788` |
| 3 | 2.97% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 4 | 2.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 5 | 2.53% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 2.12% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.84% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17496` |
| 8 | 1.76% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 9 | 1.52% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17503` |
| 10 | 1.52% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14667` |
| 11 | 1.50% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 12 | 1.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 1.09% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 14 | 0.75% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 16 | 0.62% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 17 | 0.59% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.52% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 20 | 0.52% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 21 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 22 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List) line: 673` |
| 23 | 0.49% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 24 | 0.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11653` |
| 25 | 0.47% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 26 | 0.47% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14690` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3296` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16168` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 30 | 0.41% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |

GC pauses: 0, total 0 ms

