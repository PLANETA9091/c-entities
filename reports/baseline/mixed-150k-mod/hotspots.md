# JVM hotspots (JFR ExecutionSample)

Samples: 19358

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.48% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 3 | 9.14% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12533` |
| 6 | 3.17% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 7 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10977` |
| 8 | 2.24% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 0.96% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 0.96% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 12 | 0.88% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.79% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 15 | 0.75% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 16 | 0.72% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 17 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 18 | 0.66% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4225` |
| 19 | 0.63% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 20 | 0.63% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 21 | 0.62% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7035` |
| 22 | 0.55% | `java.util.ArrayList$Itr.next() line: 1058` |
| 23 | 0.50% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 24 | 0.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 25 | 0.47% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7800` |
| 26 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9836` |
| 27 | 0.46% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 28 | 0.45% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18437` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7046` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19674` |
| 32 | 0.39% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 33 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 34 | 0.35% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17735` |
| 36 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 37 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 38 | 0.32% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 39 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 40 | 0.29% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 41 | 0.28% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14201` |
| 43 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 44 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20408` |
| 46 | 0.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 47 | 0.21% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 48 | 0.19% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 49 | 0.19% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 50 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20562` |
| 51 | 0.18% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 52 | 0.17% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 53 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 54 | 0.17% | `net.minecraft.server.level.ServerChunkCache.pollTask() line: 449` |
| 55 | 0.16% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10666` |
| 56 | 0.15% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 57 | 0.14% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 58 | 0.14% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 59 | 0.13% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 60 | 0.13% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.89% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.71% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17726` |
| 3 | 8.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20549` |
| 4 | 8.20% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.33% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.44% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.37% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.32% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 2.32% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7039` |
| 10 | 1.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20673` |
| 11 | 1.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 1.26% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7244` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16217` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10672` |
| 15 | 1.09% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17736` |
| 16 | 1.02% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 17 | 0.95% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 18 | 0.95% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 19 | 0.92% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 20 | 0.82% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9820` |
| 21 | 0.76% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 22 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 23 | 0.71% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17723` |
| 24 | 0.69% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.65% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11616` |
| 26 | 0.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 27 | 0.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7523` |
| 28 | 0.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20436` |
| 29 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.49% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |

GC pauses: 0, total 0 ms

