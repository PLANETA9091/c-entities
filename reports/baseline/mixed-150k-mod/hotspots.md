# JVM hotspots (JFR ExecutionSample)

Samples: 20055

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.38% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 8.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20883` |
| 4 | 6.88% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 4.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12551` |
| 6 | 3.05% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11684` |
| 7 | 2.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10995` |
| 8 | 2.04% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.49% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 11 | 0.99% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 12 | 0.88% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7805` |
| 13 | 0.87% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 14 | 0.77% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 15 | 0.69% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 16 | 0.68% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.59% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 18 | 0.58% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 19 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 20 | 0.55% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 21 | 0.54% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17828` |
| 22 | 0.54% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 23 | 0.53% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 24 | 0.53% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.51% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 26 | 0.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10684` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20639` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 29 | 0.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 30 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 31 | 0.43% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 32 | 0.42% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18530` |
| 33 | 0.38% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14219` |
| 35 | 0.34% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 36 | 0.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 37 | 0.31% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7051` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9854` |
| 40 | 0.28% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 41 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 42 | 0.26% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 43 | 0.26% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9874` |
| 45 | 0.24% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4234` |
| 47 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19767` |
| 49 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 50 | 0.21% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 51 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20761` |
| 52 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20782` |
| 53 | 0.18% | `net.minecraft.world.phys.Vec3.lengthSqr() line: 191` |
| 54 | 0.17% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 55 | 0.14% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 56 | 0.14% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 57 | 0.14% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 58 | 0.14% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 59 | 0.13% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 60 | 0.13% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17779` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20769` |
| 3 | 8.38% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 6.58% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17819` |
| 5 | 5.33% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.75% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.30% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 9 | 2.09% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 2.02% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7044` |
| 11 | 1.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20884` |
| 12 | 1.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16235` |
| 13 | 1.47% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20893` |
| 14 | 1.32% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11634` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7528` |
| 16 | 1.00% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 17 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10690` |
| 18 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 19 | 0.87% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 20 | 0.81% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 21 | 0.80% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17829` |
| 22 | 0.80% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9838` |
| 23 | 0.76% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 24 | 0.73% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7249` |
| 25 | 0.62% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 26 | 0.59% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12581` |
| 28 | 0.58% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17784` |
| 29 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.51% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |

GC pauses: 0, total 0 ms

