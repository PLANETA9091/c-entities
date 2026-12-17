# JVM hotspots (JFR ExecutionSample)

Samples: 8375

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 2 | 8.23% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11009` |
| 4 | 3.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 5 | 3.12% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 6 | 2.95% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 7 | 2.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20660` |
| 8 | 2.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 9 | 1.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10698` |
| 10 | 1.56% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.53% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.41% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 13 | 1.25% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 15 | 0.84% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 16 | 0.82% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.76% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 18 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 19 | 0.62% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 20 | 0.61% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12596` |
| 21 | 0.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7291` |
| 23 | 0.54% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 24 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.48% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 26 | 0.45% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18544` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 28 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10704` |
| 30 | 0.42% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 31 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20765` |
| 32 | 0.41% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 33 | 0.37% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 34 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 35 | 0.36% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16344` |
| 36 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7814` |
| 38 | 0.32% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 39 | 0.31% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 40 | 0.31% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 41 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 42 | 0.29% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20659` |
| 44 | 0.27% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 45 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 46 | 0.24% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9863` |
| 48 | 0.23% | `net.minecraft.world.level.chunk.LevelChunk.getListenerRegistry(int) line: 272` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20803` |
| 50 | 0.21% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 51 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20763` |
| 52 | 0.21% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.21% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 54 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11190` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12411` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9868` |
| 58 | 0.20% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3626` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17842` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.05% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.29% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 7.70% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.44% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17833` |
| 6 | 2.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 7 | 2.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20790` |
| 8 | 2.10% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.72% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16249` |
| 10 | 1.61% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 11 | 1.61% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 12 | 1.33% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 1.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10715` |
| 14 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 0.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 16 | 0.70% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7047` |
| 17 | 0.67% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 18 | 0.67% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 19 | 0.64% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8342` |
| 20 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20914` |
| 21 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20905` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9952` |
| 23 | 0.60% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9852` |
| 24 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.56% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 7277` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10704` |
| 27 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7291` |
| 29 | 0.50% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 30 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |

GC pauses: 0, total 0 ms

