# JVM hotspots (JFR ExecutionSample)

Samples: 18187

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.70% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.96% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21211` |
| 3 | 9.52% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 7.30% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12833` |
| 6 | 3.79% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 7 | 1.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11277` |
| 8 | 1.61% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.28% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.18% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 1.00% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7357` |
| 12 | 0.98% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 0.89% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 15 | 0.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21782` |
| 16 | 0.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21110` |
| 17 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21089` |
| 18 | 0.68% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 19 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10966` |
| 20 | 0.65% | `java.util.ArrayList$Itr.next() line: 1058` |
| 21 | 0.61% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 22 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 23 | 0.56% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 24 | 0.53% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18812` |
| 26 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 27 | 0.49% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4267` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 30 | 0.47% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7243` |
| 31 | 0.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18110` |
| 32 | 0.46% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8036` |
| 33 | 0.45% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 34 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 35 | 0.43% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 36 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12864` |
| 37 | 0.40% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 38 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 39 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 40 | 0.36% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 20067` |
| 41 | 0.36% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 42 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 43 | 0.31% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 44 | 0.29% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 45 | 0.27% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 46 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20944` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10136` |
| 48 | 0.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 49 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7251` |
| 51 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 52 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 53 | 0.21% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 54 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 55 | 0.20% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3856` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 58 | 0.19% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 59 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 427` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.43% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.95% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18101` |
| 3 | 8.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21097` |
| 4 | 7.30% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.60% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 4.28% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 3.38% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.09% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7480` |
| 9 | 1.76% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21212` |
| 12 | 1.34% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16517` |
| 13 | 1.18% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 14 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21221` |
| 15 | 1.07% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 16 | 0.96% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 17 | 0.92% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18066` |
| 18 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10972` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18111` |
| 20 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10120` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11966` |
| 23 | 0.68% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 24 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 25 | 0.64% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7759` |
| 26 | 0.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11916` |
| 28 | 0.58% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18102` |
| 29 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 30 | 0.54% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |

GC pauses: 0, total 0 ms

