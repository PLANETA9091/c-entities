# JVM hotspots (JFR ExecutionSample)

Samples: 8992

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11425` |
| 2 | 4.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10135` |
| 4 | 3.16% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.78% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.09% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15900` |
| 7 | 2.04% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 1.83% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7308` |
| 9 | 1.81% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14569` |
| 10 | 1.71% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17180` |
| 11 | 1.68% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9786` |
| 13 | 1.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 1.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 15 | 0.90% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6567` |
| 17 | 0.76% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 18 | 0.70% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17199` |
| 20 | 0.67% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 21 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.66% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3774` |
| 23 | 0.54% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6571` |
| 24 | 0.51% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 25 | 0.51% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11430` |
| 27 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.46% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11429` |
| 30 | 0.41% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 31 | 0.41% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1402` |
| 32 | 0.38% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 33 | 0.36% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 34 | 0.36% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 35 | 0.34% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 36 | 0.34% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17014` |
| 37 | 0.34% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 38 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14512` |
| 39 | 0.33% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 40 | 0.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7317` |
| 41 | 0.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1405` |
| 42 | 0.30% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 43 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11432` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11456` |
| 45 | 0.27% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 46 | 0.27% | `java.util.Collection.stream() line: 748` |
| 47 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3770` |
| 49 | 0.22% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3204` |
| 51 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 52 | 0.21% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11444` |
| 54 | 0.20% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9792` |
| 56 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 57 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 58 | 0.19% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 59 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 60 | 0.18% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.52% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.96% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.29% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6568` |
| 4 | 2.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17458` |
| 5 | 2.74% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17184` |
| 6 | 2.49% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.39% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7043` |
| 8 | 2.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9053` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6769` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9796` |
| 11 | 1.26% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15908` |
| 12 | 1.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.00% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15917` |
| 15 | 0.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11434` |
| 16 | 0.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11486` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9792` |
| 18 | 0.76% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 19 | 0.70% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.68% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 21 | 0.61% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 22 | 0.58% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6811` |
| 23 | 0.54% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14435` |
| 25 | 0.48% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1409` |
| 26 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 28 | 0.43% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7784` |
| 29 | 0.42% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 30 | 0.40% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1026` |

GC pauses: 0, total 0 ms

