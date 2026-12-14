# JVM hotspots (JFR ExecutionSample)

Samples: 17526

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20114` |
| 3 | 9.51% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 4 | 7.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12514` |
| 6 | 2.24% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11647` |
| 7 | 2.14% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 8 | 2.05% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10958` |
| 9 | 1.97% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 10 | 1.03% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 0.90% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 0.88% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 13 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 14 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19935` |
| 15 | 0.65% | `java.util.ArrayList$Itr.next() line: 1058` |
| 16 | 0.64% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 17 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19993` |
| 18 | 0.58% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7016` |
| 19 | 0.58% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 20 | 0.58% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18078` |
| 21 | 0.55% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4206` |
| 22 | 0.52% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7781` |
| 23 | 0.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.46% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 25 | 0.45% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7027` |
| 27 | 0.43% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 28 | 0.42% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 29 | 0.42% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 30 | 0.42% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 31 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12545` |
| 33 | 0.37% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 34 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 35 | 0.35% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 36 | 0.30% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 37 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4210` |
| 38 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1422` |
| 39 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19315` |
| 40 | 0.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9817` |
| 42 | 0.26% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 43 | 0.25% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 44 | 0.25% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 45 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 46 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 47 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 48 | 0.21% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3602` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20014` |
| 50 | 0.19% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 51 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4205` |
| 52 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10647` |
| 53 | 0.18% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14182` |
| 54 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19876` |
| 55 | 0.17% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 56 | 0.17% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 57 | 0.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 58 | 0.17% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 59 | 0.15% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3899` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.73% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 9.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 3 | 8.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20001` |
| 4 | 7.78% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.52% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.01% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7020` |
| 7 | 2.97% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.51% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 2.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 10 | 2.02% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 11 | 1.92% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 1.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20124` |
| 13 | 1.14% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7225` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15986` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10653` |
| 16 | 1.00% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 17 | 0.99% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20115` |
| 18 | 0.88% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11597` |
| 20 | 0.72% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7504` |
| 21 | 0.65% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 22 | 0.64% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 23 | 0.60% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18043` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9801` |
| 25 | 0.56% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 26 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 27 | 0.47% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 28 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10664` |
| 30 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19888` |

GC pauses: 0, total 0 ms

