# JVM hotspots (JFR ExecutionSample)

Samples: 20308

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.61% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 2 | 8.86% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.37% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 6.97% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23099` |
| 5 | 5.93% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.75% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 8 | 2.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 9 | 2.02% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.75% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22544` |
| 11 | 1.46% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |
| 12 | 1.20% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 0.97% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 0.93% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24918` |
| 15 | 0.86% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 16 | 0.80% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21700` |
| 17 | 0.68% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 18 | 0.61% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 19 | 0.59% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20434` |
| 20 | 0.55% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4924` |
| 21 | 0.52% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 22 | 0.50% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19737` |
| 23 | 0.47% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 24 | 0.46% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 25 | 0.45% | `java.util.ArrayList$Itr.next() line: 1058` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15710` |
| 27 | 0.43% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 28 | 0.42% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 29 | 0.41% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 30 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 31 | 0.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 32 | 0.39% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 33 | 0.37% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 34 | 0.36% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 35 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 36 | 0.35% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22459` |
| 37 | 0.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.34% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 39 | 0.34% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 40 | 0.33% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23116` |
| 41 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11011` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14043` |
| 43 | 0.31% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4928` |
| 44 | 0.31% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21426` |
| 45 | 0.28% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24077` |
| 47 | 0.28% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 48 | 0.28% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14039` |
| 50 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 51 | 0.25% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23104` |
| 53 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 54 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 55 | 0.24% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19694` |
| 56 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 21702` |
| 57 | 0.22% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 58 | 0.22% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 59 | 0.21% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 60 | 0.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.46% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22424` |
| 2 | 8.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24373` |
| 3 | 7.37% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19686` |
| 5 | 5.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.12% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 4.11% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 3.17% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 9 | 2.11% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23109` |
| 11 | 1.41% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 13 | 1.10% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22551` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18081` |
| 15 | 0.96% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23100` |
| 16 | 0.95% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 17 | 0.88% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 0.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.84% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8534` |
| 20 | 0.78% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10995` |
| 22 | 0.65% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 23 | 0.62% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 24 | 0.61% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23106` |
| 25 | 0.61% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 20399` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22568` |
| 27 | 0.53% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19694` |
| 28 | 0.49% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19738` |
| 29 | 0.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22582` |
| 30 | 0.48% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

