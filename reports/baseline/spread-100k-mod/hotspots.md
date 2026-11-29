# JVM hotspots (JFR ExecutionSample)

Samples: 8530

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 4.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9817` |
| 4 | 2.78% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.52% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 6 | 2.46% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 2.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 8 | 2.06% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6544` |
| 9 | 1.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 10 | 1.54% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 11 | 1.29% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 12 | 1.23% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 13 | 1.22% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 15 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 16 | 1.06% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6259` |
| 17 | 0.96% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 18 | 0.91% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 19 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.81% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 21 | 0.77% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.77% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 23 | 0.75% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 24 | 0.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6255` |
| 26 | 0.56% | `java.util.HashMap.getNode(Object) line: 586` |
| 27 | 0.55% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 28 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3466` |
| 29 | 0.52% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.50% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 31 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 32 | 0.48% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 2936` |
| 33 | 0.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 34 | 0.47% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 35 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 36 | 0.46% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 37 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11126` |
| 38 | 0.43% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 39 | 0.38% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 40 | 0.38% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7005` |
| 41 | 0.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 42 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11138` |
| 43 | 0.33% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 44 | 0.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.32% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1103` |
| 46 | 0.32% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3461` |
| 47 | 0.29% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14194` |
| 48 | 0.29% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 49 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 50 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 10983` |
| 51 | 0.27% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 52 | 0.27% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 53 | 0.27% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1291` |
| 54 | 0.26% | `net.minecraft.world.level.chunk.ProtoChunk.setBlockState(BlockPos, BlockState, int) line: 215` |
| 55 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16744` |
| 56 | 0.23% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7008` |
| 58 | 0.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6348` |
| 59 | 0.23% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1105` |
| 60 | 0.22% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.77% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.30% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 4 | 2.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 5 | 2.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16866` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6256` |
| 7 | 2.06% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6457` |
| 8 | 1.49% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6731` |
| 10 | 1.28% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 11 | 1.21% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15599` |
| 12 | 1.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11168` |
| 14 | 1.01% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 15 | 1.00% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15590` |
| 17 | 0.86% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.86% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 19 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 20 | 0.82% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11116` |
| 22 | 0.75% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6485` |
| 23 | 0.75% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7466` |
| 24 | 0.70% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 25 | 0.70% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14117` |
| 26 | 0.70% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1102` |
| 27 | 0.67% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 28 | 0.60% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 29 | 0.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8735` |
| 30 | 0.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9478` |

GC pauses: 0, total 0 ms

