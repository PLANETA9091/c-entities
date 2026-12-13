# JVM hotspots (JFR ExecutionSample)

Samples: 17536

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 19.37% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 11.23% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19803` |
| 4 | 6.72% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12366` |
| 6 | 2.15% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11499` |
| 7 | 1.37% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.21% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 9 | 1.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 10 | 1.03% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10810` |
| 11 | 0.94% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 12 | 0.87% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 13 | 0.83% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 14 | 0.70% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6879` |
| 15 | 0.66% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 16 | 0.60% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6868` |
| 17 | 0.60% | `java.util.ArrayList$Itr.next() line: 1058` |
| 18 | 0.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12397` |
| 19 | 0.51% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 20 | 0.50% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4063` |
| 21 | 0.49% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 22 | 0.49% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19703` |
| 23 | 0.43% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7633` |
| 24 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.40% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 26 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.35% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 28 | 0.35% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 29 | 0.34% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 31 | 0.32% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 32 | 0.32% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4067` |
| 33 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 34 | 0.31% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 35 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 36 | 0.29% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 37 | 0.29% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7238` |
| 38 | 0.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9676` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11500` |
| 40 | 0.26% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10499` |
| 42 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 43 | 0.23% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 44 | 0.22% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 45 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19624` |
| 46 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7642` |
| 47 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9664` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4062` |
| 49 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 50 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 51 | 0.18% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 52 | 0.17% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 53 | 0.17% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9669` |
| 54 | 0.17% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6910` |
| 55 | 0.16% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 56 | 0.16% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 57 | 0.15% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 58 | 0.15% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 59 | 0.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19682` |
| 60 | 0.14% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17780` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 19.35% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 10.52% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 6.72% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 6.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19690` |
| 5 | 5.65% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 2.89% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6872` |
| 7 | 2.66% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19804` |
| 9 | 2.16% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 10 | 1.98% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19813` |
| 11 | 1.79% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7077` |
| 12 | 1.48% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 13 | 1.21% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10505` |
| 15 | 0.98% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 16 | 0.96% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 17 | 0.79% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9653` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15749` |
| 19 | 0.71% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7356` |
| 20 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 21 | 0.58% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 22 | 0.57% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 23 | 0.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7119` |
| 24 | 0.46% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 25 | 0.44% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11449` |
| 27 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19577` |
| 28 | 0.40% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6875` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |

GC pauses: 0, total 0 ms

