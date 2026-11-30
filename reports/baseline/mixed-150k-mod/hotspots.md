# JVM hotspots (JFR ExecutionSample)

Samples: 8565

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.42% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 6.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17383` |
| 3 | 6.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11527` |
| 4 | 3.68% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11531` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10186` |
| 7 | 2.19% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 8 | 1.69% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16053` |
| 9 | 1.61% | `java.lang.invoke.VarHandleBooleans$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17417` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6602` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11589` |
| 13 | 1.14% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.98% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.97% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 16 | 0.93% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 17 | 0.92% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3794` |
| 18 | 0.89% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 19 | 0.86% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 20 | 0.86% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11532` |
| 21 | 0.81% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6591` |
| 22 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9887` |
| 24 | 0.69% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7339` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1415` |
| 26 | 0.63% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 27 | 0.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11546` |
| 28 | 0.57% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3798` |
| 29 | 0.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 30 | 0.53% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 31 | 0.53% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7348` |
| 32 | 0.53% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14677` |
| 33 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 34 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10367` |
| 35 | 0.44% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17209` |
| 36 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11558` |
| 37 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11529` |
| 38 | 0.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9893` |
| 39 | 0.41% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 40 | 0.36% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 41 | 0.34% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 42 | 0.34% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3793` |
| 43 | 0.30% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3395` |
| 44 | 0.30% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 45 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6842` |
| 46 | 0.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 47 | 0.28% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 48 | 0.28% | `net.minecraft.world.entity.EntitySelector.lambda$pushableBy$0(Entity, Team, Team$CollisionRule, Entity) line: 52` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11404` |
| 50 | 0.25% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3481` |
| 51 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14662` |
| 53 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14602` |
| 54 | 0.25% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6867` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9610` |
| 56 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11403` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6691` |
| 58 | 0.23% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18000` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6633` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.05% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17681` |
| 3 | 5.57% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.35% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6595` |
| 5 | 3.68% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.00% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6800` |
| 7 | 1.98% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.90% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 9 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9893` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17389` |
| 11 | 1.39% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7074` |
| 12 | 1.27% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9154` |
| 14 | 1.13% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16070` |
| 15 | 1.02% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 16 | 0.96% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 17 | 0.95% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11536` |
| 18 | 0.89% | `net.minecraft.world.entity.Leashable.isLeashed() line: 49` |
| 19 | 0.86% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 20 | 0.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16061` |
| 21 | 0.84% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6598` |
| 22 | 0.79% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 24 | 0.78% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14586` |
| 25 | 0.75% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 26 | 0.71% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 27 | 0.68% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14564` |
| 28 | 0.60% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1419` |
| 29 | 0.56% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 30 | 0.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6842` |

GC pauses: 0, total 0 ms

