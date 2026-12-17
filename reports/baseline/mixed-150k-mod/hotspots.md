# JVM hotspots (JFR ExecutionSample)

Samples: 19837

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.83% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20904` |
| 3 | 8.68% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 7.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.15% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 6 | 3.09% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11698` |
| 7 | 2.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11009` |
| 8 | 2.25% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.36% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.08% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 0.94% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 12 | 0.92% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 13 | 0.88% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.68% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 15 | 0.66% | `java.util.ArrayList$Itr.next() line: 1058` |
| 16 | 0.65% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 17 | 0.65% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18544` |
| 18 | 0.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 19 | 0.59% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 20 | 0.56% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9868` |
| 21 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 22 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12596` |
| 23 | 0.49% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 24 | 0.48% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 25 | 0.46% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 26 | 0.45% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17842` |
| 27 | 0.45% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 28 | 0.42% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20660` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 31 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 32 | 0.39% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 34 | 0.35% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14233` |
| 35 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20782` |
| 36 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 37 | 0.34% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 39 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 40 | 0.29% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 41 | 0.28% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 42 | 0.26% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19781` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12411` |
| 45 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20763` |
| 46 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 47 | 0.22% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 48 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 49 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20803` |
| 51 | 0.20% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 52 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10698` |
| 53 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 54 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 55 | 0.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 56 | 0.16% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 57 | 0.16% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17793` |
| 58 | 0.14% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 59 | 0.14% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 60 | 0.14% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.87% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.28% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17833` |
| 3 | 8.00% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20790` |
| 4 | 7.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 7.40% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.92% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.30% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.29% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 2.28% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 10 | 1.72% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16249` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20914` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20905` |
| 16 | 1.03% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 17 | 1.00% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 18 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 19 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10704` |
| 20 | 0.90% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11648` |
| 21 | 0.84% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9852` |
| 22 | 0.76% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17843` |
| 23 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 24 | 0.72% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17798` |
| 25 | 0.66% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18509` |
| 26 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 28 | 0.55% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 29 | 0.53% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 30 | 0.47% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |

GC pauses: 0, total 0 ms

