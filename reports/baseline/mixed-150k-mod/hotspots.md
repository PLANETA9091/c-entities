# JVM hotspots (JFR ExecutionSample)

Samples: 19984

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.30% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 3 | 9.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20261` |
| 4 | 8.52% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 6 | 2.72% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11652` |
| 7 | 2.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10963` |
| 8 | 2.32% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.77% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 10 | 1.20% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 12 | 0.84% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 0.82% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 14 | 0.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7021` |
| 15 | 0.62% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 16 | 0.56% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18225` |
| 17 | 0.54% | `java.util.ArrayList$Itr.next() line: 1058` |
| 18 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4211` |
| 19 | 0.50% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 20 | 0.50% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9822` |
| 21 | 0.49% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 22 | 0.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12550` |
| 23 | 0.48% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 24 | 0.45% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 25 | 0.45% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7786` |
| 26 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 27 | 0.42% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 28 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20140` |
| 29 | 0.40% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.40% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 31 | 0.38% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 32 | 0.38% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 33 | 0.37% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 34 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1422` |
| 35 | 0.33% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 36 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7032` |
| 38 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 39 | 0.29% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 40 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 41 | 0.26% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 42 | 0.25% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 43 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14187` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4215` |
| 46 | 0.24% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19462` |
| 48 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12365` |
| 50 | 0.19% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 51 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10652` |
| 52 | 0.17% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 53 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20007` |
| 54 | 0.17% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 55 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 56 | 0.16% | `net.minecraft.server.level.ServerChunkCache.pollTask() line: 449` |
| 57 | 0.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20161` |
| 58 | 0.14% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 59 | 0.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11143` |
| 60 | 0.14% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3607` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 3 | 8.52% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 8.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20148` |
| 5 | 7.13% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.52% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.02% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.47% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7025` |
| 9 | 2.33% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 2.14% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20271` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16133` |
| 14 | 1.13% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7230` |
| 15 | 1.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20262` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 0.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10658` |
| 18 | 0.88% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 19 | 0.84% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9806` |
| 20 | 0.72% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11602` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7509` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18190` |
| 24 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 25 | 0.53% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 26 | 0.48% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 27 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1453` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20035` |
| 29 | 0.43% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.42% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |

GC pauses: 0, total 0 ms

