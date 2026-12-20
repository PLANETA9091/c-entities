# JVM hotspots (JFR ExecutionSample)

Samples: 21411

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.28% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.11% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 3 | 6.09% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 4 | 5.27% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.53% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 4.16% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 7 | 2.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 8 | 1.89% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 1.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |
| 10 | 1.60% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 11 | 1.54% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 12 | 1.44% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.42% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 14 | 1.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 15 | 1.09% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 17 | 0.99% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21267` |
| 18 | 0.99% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21280` |
| 19 | 0.97% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.92% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23266` |
| 21 | 0.92% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 22 | 0.87% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 23 | 0.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 24 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 25 | 0.71% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 26 | 0.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 27 | 0.68% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 28 | 0.68% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 29 | 0.65% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 30 | 0.57% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8318` |
| 31 | 0.56% | `java.util.ArrayList$Itr.next() line: 1058` |
| 32 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 33 | 0.54% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23188` |
| 34 | 0.53% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19770` |
| 35 | 0.50% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 36 | 0.49% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 37 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 38 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 39 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14064` |
| 40 | 0.38% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4297` |
| 41 | 0.36% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 42 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 43 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 44 | 0.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 45 | 0.33% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 46 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 47 | 0.29% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 48 | 0.29% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 49 | 0.28% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 50 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25509` |
| 51 | 0.28% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 52 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 53 | 0.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 54 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24720` |
| 55 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 56 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4945` |
| 57 | 0.25% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15731` |
| 58 | 0.24% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 59 | 0.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 60 | 0.24% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22540` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.38% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 2 | 6.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24964` |
| 3 | 5.27% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 5.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 5 | 4.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 3.26% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.25% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.88% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 9 | 2.87% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 2.37% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 11 | 2.10% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 12 | 1.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.70% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19771` |
| 14 | 1.57% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 15 | 1.54% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22633` |
| 16 | 1.53% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 18 | 1.10% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22627` |
| 19 | 0.97% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 20 | 0.96% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 21 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 22 | 0.87% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 23 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 24 | 0.77% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 25 | 0.70% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18114` |
| 26 | 0.68% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 27 | 0.64% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11016` |
| 28 | 0.64% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 29 | 0.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 30 | 0.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24773` |

GC pauses: 0, total 0 ms

