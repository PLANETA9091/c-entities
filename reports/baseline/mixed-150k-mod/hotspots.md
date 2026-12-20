# JVM hotspots (JFR ExecutionSample)

Samples: 21983

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22563` |
| 2 | 9.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23111` |
| 3 | 8.30% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 8.16% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.77% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12896` |
| 7 | 2.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13965` |
| 8 | 2.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12196` |
| 9 | 1.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.22% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22556` |
| 11 | 1.16% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21438` |
| 12 | 1.05% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.01% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.69% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8811` |
| 15 | 0.67% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 16 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 17 | 0.65% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 18 | 0.63% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 19 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 20 | 0.51% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 21 | 0.51% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11878` |
| 22 | 0.51% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4924` |
| 23 | 0.50% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 24 | 0.47% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 25 | 0.45% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 26 | 0.43% | `java.util.ArrayList$Itr.next() line: 1058` |
| 27 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 28 | 0.43% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 29 | 0.40% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 30 | 0.40% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22471` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14036` |
| 33 | 0.38% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23128` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15710` |
| 35 | 0.36% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 36 | 0.35% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23110` |
| 37 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14043` |
| 38 | 0.32% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 39 | 0.30% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.29% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20446` |
| 41 | 0.29% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 42 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 43 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24089` |
| 44 | 0.29% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11031` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11011` |
| 47 | 0.25% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21246` |
| 49 | 0.25% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 50 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 51 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4928` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23116` |
| 53 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 54 | 0.22% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 55 | 0.22% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19749` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22594` |
| 58 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 59 | 0.19% | `net.minecraft.world.entity.Entity.moonrise$getChunkStatus() line: 423` |
| 60 | 0.18% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.56% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22436` |
| 2 | 10.94% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24385` |
| 3 | 8.16% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 7.19% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19698` |
| 5 | 4.76% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.11% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 3.63% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 3.31% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 9 | 1.72% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23121` |
| 10 | 1.63% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 1.20% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22586` |
| 14 | 1.06% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18093` |
| 15 | 1.06% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 16 | 0.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11884` |
| 17 | 0.84% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24194` |
| 18 | 0.81% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8534` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 20 | 0.74% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10995` |
| 21 | 0.68% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23112` |
| 22 | 0.66% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 23 | 0.61% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 24 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 25 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 26 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 27 | 0.51% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22594` |
| 29 | 0.48% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 30 | 0.48% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |

GC pauses: 0, total 0 ms

