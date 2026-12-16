# JVM hotspots (JFR ExecutionSample)

Samples: 21194

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 9.11% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20692` |
| 3 | 8.88% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 8.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12534` |
| 6 | 3.11% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11667` |
| 7 | 2.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10978` |
| 8 | 2.14% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.18% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.08% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.01% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 12 | 0.92% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 0.83% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 14 | 0.79% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 15 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 16 | 0.66% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 17 | 0.62% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9837` |
| 18 | 0.61% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 19 | 0.58% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 20 | 0.57% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 21 | 0.53% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19675` |
| 22 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12565` |
| 23 | 0.53% | `java.util.ArrayList$Itr.next() line: 1058` |
| 24 | 0.52% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18438` |
| 25 | 0.49% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7801` |
| 26 | 0.46% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7036` |
| 27 | 0.42% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 28 | 0.39% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4226` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14202` |
| 31 | 0.37% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7047` |
| 33 | 0.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 34 | 0.33% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.33% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 36 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 37 | 0.30% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17736` |
| 39 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 40 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 41 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 42 | 0.25% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 43 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4230` |
| 44 | 0.23% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 45 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10667` |
| 46 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 47 | 0.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 48 | 0.22% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 49 | 0.21% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 50 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20591` |
| 51 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 52 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20570` |
| 53 | 0.17% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 54 | 0.17% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 55 | 0.15% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20435` |
| 56 | 0.15% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 57 | 0.14% | `net.minecraft.world.phys.Vec3.lengthSqr() line: 191` |
| 58 | 0.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12380` |
| 59 | 0.13% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 60 | 0.12% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.60% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17727` |
| 3 | 8.20% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 8.09% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20578` |
| 5 | 7.03% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.41% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 7 | 3.25% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 8 | 2.39% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7040` |
| 9 | 2.17% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 11 | 1.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20702` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16218` |
| 13 | 1.13% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 14 | 1.01% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17737` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7245` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20693` |
| 17 | 0.98% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 18 | 0.96% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 19 | 0.95% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17724` |
| 20 | 0.92% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9821` |
| 21 | 0.90% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 22 | 0.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10673` |
| 23 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 24 | 0.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7524` |
| 25 | 0.64% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 26 | 0.61% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20553` |
| 27 | 0.56% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18403` |
| 29 | 0.53% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |

GC pauses: 0, total 0 ms

