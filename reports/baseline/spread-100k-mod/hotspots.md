# JVM hotspots (JFR ExecutionSample)

Samples: 8518

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12363` |
| 2 | 5.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.92% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 4 | 2.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10807` |
| 5 | 2.76% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19526` |
| 7 | 2.00% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 1.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10496` |
| 9 | 1.75% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 10 | 1.69% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7116` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 12 | 1.56% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6876` |
| 14 | 0.93% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.81% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.81% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 17 | 0.80% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 19 | 0.79% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7630` |
| 20 | 0.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12394` |
| 21 | 0.76% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6865` |
| 22 | 0.68% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 23 | 0.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10502` |
| 24 | 0.61% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9666` |
| 25 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 26 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19061` |
| 27 | 0.49% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17682` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12209` |
| 30 | 0.46% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 31 | 0.45% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 32 | 0.38% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 33 | 0.38% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3539` |
| 34 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9661` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19474` |
| 36 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10988` |
| 37 | 0.29% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1807` |
| 38 | 0.28% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 39 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7642` |
| 41 | 0.28% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 42 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15748` |
| 44 | 0.27% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 45 | 0.26% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 46 | 0.25% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 47 | 0.25% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6965` |
| 49 | 0.23% | `java.util.Collection.stream() line: 748` |
| 50 | 0.23% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7639` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10645` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4059` |
| 54 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19496` |
| 55 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 56 | 0.20% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4060` |
| 58 | 0.20% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 59 | 0.19% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.01% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.23% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.53% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 3.17% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6869` |
| 5 | 2.56% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19567` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19479` |
| 7 | 2.32% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7074` |
| 8 | 1.93% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 9 | 1.77% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15653` |
| 10 | 1.69% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 7102` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7353` |
| 12 | 1.28% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9650` |
| 13 | 1.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.88% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 15 | 0.80% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 16 | 0.80% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 17 | 0.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10502` |
| 18 | 0.72% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 19 | 0.68% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 20 | 0.66% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.65% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8154` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6872` |
| 23 | 0.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7116` |
| 24 | 0.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9750` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10513` |
| 26 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 27 | 0.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 28 | 0.49% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17647` |
| 29 | 0.48% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 30 | 0.46% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |

GC pauses: 0, total 0 ms

