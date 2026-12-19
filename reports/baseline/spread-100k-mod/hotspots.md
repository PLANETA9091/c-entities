# JVM hotspots (JFR ExecutionSample)

Samples: 9897

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13103` |
| 2 | 3.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11515` |
| 3 | 3.81% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21253` |
| 4 | 3.09% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22647` |
| 6 | 2.54% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 7 | 2.44% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8174` |
| 9 | 2.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 2.09% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.91% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21421` |
| 12 | 1.59% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 1.44% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.38% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11204` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13174` |
| 17 | 0.72% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19217` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21246` |
| 19 | 0.69% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12204` |
| 21 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.64% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 23 | 0.63% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 24 | 0.57% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 25 | 0.55% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 26 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21438` |
| 28 | 0.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 30 | 0.47% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 31 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13181` |
| 32 | 0.45% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.45% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 34 | 0.43% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20209` |
| 35 | 0.42% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 36 | 0.39% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 37 | 0.35% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 38 | 0.35% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10374` |
| 39 | 0.33% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 40 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 41 | 0.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 42 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3885` |
| 44 | 0.25% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21858` |
| 46 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.23% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16959` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17018` |
| 50 | 0.22% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 51 | 0.21% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20017` |
| 53 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 54 | 0.19% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 55 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4300` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4296` |
| 58 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8186` |
| 60 | 0.18% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.87% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.22% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 5.00% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21187` |
| 4 | 3.00% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22102` |
| 6 | 2.73% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7897` |
| 7 | 2.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16864` |
| 9 | 2.00% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18469` |
| 10 | 1.71% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 11 | 1.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11221` |
| 13 | 1.02% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21431` |
| 15 | 0.82% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 16 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 0.78% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 18 | 0.76% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19182` |
| 19 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11210` |
| 21 | 0.70% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10458` |
| 23 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 24 | 0.62% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21284` |
| 25 | 0.60% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 26 | 0.60% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10358` |
| 28 | 0.54% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 29 | 0.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 30 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |

GC pauses: 0, total 0 ms

