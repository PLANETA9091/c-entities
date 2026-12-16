# JVM hotspots (JFR ExecutionSample)

Samples: 23374

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.23% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.74% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 8.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20844` |
| 4 | 6.40% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 5.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12538` |
| 6 | 2.45% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11671` |
| 7 | 2.45% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10982` |
| 9 | 1.51% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 11 | 1.11% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 12 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 13 | 1.06% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.89% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 15 | 0.89% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 16 | 0.88% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 17 | 0.77% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 18 | 0.73% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.71% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 20 | 0.64% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 21 | 0.61% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 22 | 0.60% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 23 | 0.57% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18517` |
| 24 | 0.54% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9841` |
| 25 | 0.53% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 26 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 27 | 0.51% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10671` |
| 28 | 0.50% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17815` |
| 31 | 0.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 33 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12569` |
| 34 | 0.42% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 35 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 36 | 0.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 37 | 0.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19754` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 39 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 40 | 0.29% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 41 | 0.28% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 42 | 0.27% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 44 | 0.25% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 45 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 46 | 0.24% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14206` |
| 48 | 0.23% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20722` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 51 | 0.21% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9861` |
| 52 | 0.20% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20589` |
| 54 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 55 | 0.18% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 56 | 0.16% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 57 | 0.16% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17766` |
| 58 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20743` |
| 59 | 0.15% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 60 | 0.15% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.07% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.74% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 3 | 8.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20730` |
| 4 | 6.28% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 5 | 6.11% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17806` |
| 6 | 3.10% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.71% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.50% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 2.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 10 | 1.84% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 11 | 1.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20845` |
| 12 | 1.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20854` |
| 13 | 1.57% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16222` |
| 14 | 1.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 15 | 1.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17816` |
| 16 | 1.01% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 17 | 0.93% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10677` |
| 18 | 0.93% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9825` |
| 19 | 0.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 20 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.88% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 22 | 0.86% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11621` |
| 23 | 0.80% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 24 | 0.71% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 25 | 0.71% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 26 | 0.60% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18482` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 29 | 0.51% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 30 | 0.50% | `net.minecraft.util.Mth.packDegrees(float) line: 183` |

GC pauses: 0, total 0 ms

