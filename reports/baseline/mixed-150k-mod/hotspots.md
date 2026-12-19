# JVM hotspots (JFR ExecutionSample)

Samples: 20845

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.14% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 2 | 6.51% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.93% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 4.36% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 5 | 3.68% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21652` |
| 7 | 2.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13464` |
| 8 | 2.12% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20570` |
| 9 | 2.12% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12395` |
| 11 | 1.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11695` |
| 12 | 1.47% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21592` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21690` |
| 14 | 1.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 1.15% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21845` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11384` |
| 17 | 0.90% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 18 | 0.87% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 19 | 0.86% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20391` |
| 20 | 0.71% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20378` |
| 21 | 0.69% | `java.util.ArrayList$Itr.next() line: 1058` |
| 22 | 0.61% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 23 | 0.57% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 24 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 25 | 0.55% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 26 | 0.55% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 18881` |
| 27 | 0.50% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15209` |
| 29 | 0.47% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13535` |
| 32 | 0.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7840` |
| 33 | 0.41% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10554` |
| 34 | 0.40% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8354` |
| 35 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 36 | 0.40% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 37 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 38 | 0.40% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21829` |
| 39 | 0.39% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21838` |
| 40 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 41 | 0.37% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 42 | 0.37% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21827` |
| 43 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 44 | 0.35% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 20362` |
| 45 | 0.35% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12396` |
| 46 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22804` |
| 47 | 0.34% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 48 | 0.34% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19578` |
| 49 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 50 | 0.33% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21833` |
| 51 | 0.32% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 52 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 53 | 0.32% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 54 | 0.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20844` |
| 55 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 56 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 57 | 0.31% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 58 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3902` |
| 59 | 0.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 60 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.57% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21568` |
| 2 | 7.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23048` |
| 3 | 5.93% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 4.17% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18830` |
| 5 | 3.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 3.58% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.53% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.21% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 2.20% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21690` |
| 10 | 2.14% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 2.12% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21829` |
| 12 | 2.12% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21682` |
| 13 | 2.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 22857` |
| 14 | 1.78% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21838` |
| 15 | 1.52% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 16 | 1.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 17 | 1.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21676` |
| 18 | 1.03% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17225` |
| 19 | 0.95% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.82% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10538` |
| 21 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 22 | 0.76% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 23 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11390` |
| 24 | 0.71% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.68% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 26 | 0.66% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 27 | 0.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 28 | 0.60% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18838` |
| 29 | 0.59% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 30 | 0.59% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

