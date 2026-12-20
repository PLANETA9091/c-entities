# JVM hotspots (JFR ExecutionSample)

Samples: 20050

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22136` |
| 2 | 8.45% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 7.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22684` |
| 5 | 5.27% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.41% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12836` |
| 7 | 2.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13905` |
| 8 | 2.35% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12136` |
| 9 | 2.09% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.28% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22129` |
| 11 | 1.03% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 0.94% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24503` |
| 13 | 0.93% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22167` |
| 14 | 0.92% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.91% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21011` |
| 17 | 0.74% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 18 | 0.65% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 19 | 0.65% | `java.util.ArrayList$Itr.next() line: 1058` |
| 20 | 0.61% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8751` |
| 21 | 0.60% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20019` |
| 22 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 23 | 0.52% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 24 | 0.52% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 25 | 0.50% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 26 | 0.50% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19322` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4864` |
| 28 | 0.49% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15650` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13976` |
| 32 | 0.43% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22044` |
| 33 | 0.41% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 34 | 0.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 35 | 0.37% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 36 | 0.36% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 37 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 38 | 0.35% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 39 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 40 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 41 | 0.34% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 42 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 43 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 44 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10951` |
| 45 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 46 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13983` |
| 47 | 0.30% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 48 | 0.30% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 49 | 0.29% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 50 | 0.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11818` |
| 51 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22701` |
| 53 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 54 | 0.24% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 55 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4868` |
| 56 | 0.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22689` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23662` |
| 58 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22683` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19230` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.97% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22009` |
| 2 | 8.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23958` |
| 3 | 7.70% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 6.95% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19271` |
| 5 | 5.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.07% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.74% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 3.32% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 9 | 2.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.54% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22694` |
| 11 | 1.52% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 22685` |
| 15 | 0.96% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 16 | 0.95% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17666` |
| 17 | 0.89% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11824` |
| 18 | 0.86% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19323` |
| 19 | 0.82% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22159` |
| 20 | 0.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8474` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10935` |
| 23 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 24 | 0.61% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19984` |
| 25 | 0.61% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 26 | 0.61% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 27 | 0.60% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 28 | 0.59% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22153` |
| 29 | 0.57% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 30 | 0.56% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |

GC pauses: 0, total 0 ms

