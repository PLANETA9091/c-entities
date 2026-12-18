# JVM hotspots (JFR ExecutionSample)

Samples: 17744

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.56% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 10.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21102` |
| 3 | 9.27% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 6.78% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12744` |
| 6 | 2.50% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 7 | 1.57% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 8 | 1.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.50% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 10 | 1.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11188` |
| 11 | 1.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 1.21% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 13 | 1.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 14 | 1.11% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7268` |
| 16 | 0.80% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21001` |
| 17 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 18 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10877` |
| 19 | 0.64% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 20 | 0.63% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 21 | 0.61% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7947` |
| 22 | 0.57% | `java.util.ArrayList$Itr.next() line: 1058` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4251` |
| 24 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18723` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20858` |
| 27 | 0.52% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 28 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12775` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 31 | 0.46% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20980` |
| 33 | 0.43% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18021` |
| 34 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 35 | 0.38% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7154` |
| 37 | 0.37% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 38 | 0.37% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 39 | 0.37% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 40 | 0.33% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 41 | 0.33% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 42 | 0.32% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19978` |
| 44 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 45 | 0.28% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4255` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11866` |
| 47 | 0.25% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 48 | 0.24% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10047` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7162` |
| 51 | 0.22% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 52 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 7012` |
| 54 | 0.21% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 55 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 56 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20961` |
| 58 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 427` |
| 59 | 0.20% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7299` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.42% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.77% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18012` |
| 3 | 8.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20988` |
| 4 | 6.78% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.53% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.08% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.94% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 1.93% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7391` |
| 9 | 1.73% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18022` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21103` |
| 11 | 1.62% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.61% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 13 | 1.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.50% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 15 | 1.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 16 | 1.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 17 | 1.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16428` |
| 18 | 1.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 19 | 1.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10883` |
| 20 | 0.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7670` |
| 21 | 0.79% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 22 | 0.74% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 23 | 0.73% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17977` |
| 24 | 0.66% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 25 | 0.64% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10031` |
| 26 | 0.57% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 27 | 0.56% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18688` |
| 29 | 0.52% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.50% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18013` |

GC pauses: 0, total 0 ms

