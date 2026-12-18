# JVM hotspots (JFR ExecutionSample)

Samples: 8292

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.01% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12981` |
| 2 | 5.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11393` |
| 3 | 4.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22007` |
| 4 | 4.05% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.42% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 3.33% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 7 | 2.86% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 8 | 2.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21192` |
| 9 | 2.11% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8152` |
| 10 | 1.75% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 11 | 1.72% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.64% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12082` |
| 14 | 1.15% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19037` |
| 15 | 0.89% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 16 | 0.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11082` |
| 17 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13052` |
| 18 | 0.76% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.69% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.66% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 21 | 0.64% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 22 | 0.63% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.62% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 24 | 0.55% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13059` |
| 26 | 0.48% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.46% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 28 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 29 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 30 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 31 | 0.37% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16896` |
| 33 | 0.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 34 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16837` |
| 35 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 36 | 0.30% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 37 | 0.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11574` |
| 39 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 40 | 0.25% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 41 | 0.24% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 42 | 0.24% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3667` |
| 43 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 44 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 45 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 46 | 0.22% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 47 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4283` |
| 48 | 0.21% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 49 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8161` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21219` |
| 51 | 0.19% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 52 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11088` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4274` |
| 55 | 0.19% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8164` |
| 57 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 58 | 0.18% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 59 | 0.18% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 60 | 0.17% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1158` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.33% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 2 | 8.07% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 7.69% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 3.42% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 5 | 2.75% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18326` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7875` |
| 7 | 2.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21322` |
| 8 | 1.76% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16742` |
| 9 | 1.75% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11099` |
| 11 | 1.23% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19002` |
| 12 | 1.22% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10336` |
| 14 | 0.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21446` |
| 15 | 0.87% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 16 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.81% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 18 | 0.77% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 20 | 0.77% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.69% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11088` |
| 23 | 0.62% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 24 | 0.62% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 25 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 26 | 0.54% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.53% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8689` |
| 28 | 0.47% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 29 | 0.46% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21228` |

GC pauses: 0, total 0 ms

