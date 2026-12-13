# JVM hotspots (JFR ExecutionSample)

Samples: 18037

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 14.04% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 13.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 10.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 4 | 7.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 6.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12415` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 7 | 2.06% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 9 | 1.15% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 0.94% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 11 | 0.82% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 12 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 13 | 0.65% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6917` |
| 14 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19731` |
| 15 | 0.63% | `java.util.ArrayList$Itr.next() line: 1058` |
| 16 | 0.61% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 17 | 0.60% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17829` |
| 18 | 0.60% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 19 | 0.59% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4110` |
| 20 | 0.55% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 21 | 0.50% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 22 | 0.47% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 23 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12446` |
| 24 | 0.45% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 25 | 0.44% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7682` |
| 27 | 0.42% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 28 | 0.37% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 29 | 0.35% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.35% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9718` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4114` |
| 32 | 0.32% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 33 | 0.28% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 34 | 0.28% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 35 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 36 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 37 | 0.25% | `java.util.ArrayList.add(Object, Object[], int) line: 483` |
| 38 | 0.24% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 39 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 40 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 41 | 0.22% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 42 | 0.22% | `net.minecraft.world.entity.SteppedInterpolationTracker.addStep(Vec3) line: 29` |
| 43 | 0.21% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6928` |
| 44 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 45 | 0.18% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 46 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19752` |
| 47 | 0.18% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 48 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10548` |
| 49 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 50 | 0.16% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 189` |
| 51 | 0.15% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 52 | 0.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19673` |
| 53 | 0.13% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 54 | 0.13% | `net.minecraft.world.entity.LivingEntity.getYHeadRot() line: 4107` |
| 55 | 0.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19599` |
| 56 | 0.12% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3803` |
| 57 | 0.12% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 58 | 0.12% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3506` |
| 59 | 0.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19614` |
| 60 | 0.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19596` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.03% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 12.24% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 8.57% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19739` |
| 4 | 7.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 6.77% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 6 | 3.43% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.38% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6921` |
| 8 | 2.13% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 9 | 2.08% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 10 | 1.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19862` |
| 11 | 1.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15798` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7126` |
| 13 | 1.10% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 14 | 1.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10554` |
| 15 | 0.93% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 16 | 0.91% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 17 | 0.90% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19853` |
| 18 | 0.70% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7405` |
| 20 | 0.65% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 21 | 0.63% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17794` |
| 22 | 0.62% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 23 | 0.61% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11498` |
| 25 | 0.60% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9702` |
| 26 | 0.58% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 27 | 0.44% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19626` |
| 29 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.37% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |

GC pauses: 0, total 0 ms

