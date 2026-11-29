# JVM hotspots (JFR ExecutionSample)

Samples: 10109

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11254` |
| 2 | 5.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17009` |
| 3 | 4.58% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.10% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17028` |
| 6 | 2.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9914` |
| 7 | 2.56% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15729` |
| 8 | 1.96% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9615` |
| 9 | 1.65% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6691` |
| 10 | 1.64% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 11 | 1.41% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 12 | 1.41% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 1.33% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11258` |
| 15 | 1.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14353` |
| 16 | 1.12% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6402` |
| 17 | 1.04% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 18 | 0.88% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7143` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3609` |
| 21 | 0.69% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3083` |
| 22 | 0.69% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6406` |
| 23 | 0.66% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 24 | 0.66% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 25 | 0.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 26 | 0.62% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 27 | 0.60% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3613` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11259` |
| 29 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16891` |
| 30 | 0.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11273` |
| 31 | 0.53% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1245` |
| 32 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 33 | 0.52% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 34 | 0.50% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 35 | 0.49% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 36 | 0.48% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 37 | 0.46% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1248` |
| 38 | 0.44% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3046` |
| 39 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11285` |
| 40 | 0.38% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 41 | 0.37% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 42 | 0.37% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 43 | 0.36% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 44 | 0.36% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 45 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9659` |
| 46 | 0.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9621` |
| 47 | 0.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6646` |
| 48 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17283` |
| 49 | 0.29% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 50 | 0.28% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3296` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3608` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14341` |
| 53 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17269` |
| 54 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11261` |
| 55 | 0.24% | `net.minecraft.world.entity.EntitySelector.lambda$pushableBy$0(Entity, Team, Team$CollisionRule, Entity) line: 52` |
| 56 | 0.23% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 550` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks$NmMap.probe(int) line: 12990` |
| 58 | 0.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6671` |
| 59 | 0.23% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1436` |
| 60 | 0.21% | `java.util.ArrayList$Itr.next() line: 1058` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.79% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.78% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17287` |
| 3 | 6.76% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.10% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 2.96% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 2.44% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6604` |
| 7 | 2.40% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6646` |
| 8 | 2.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6403` |
| 9 | 1.66% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15746` |
| 10 | 1.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8882` |
| 11 | 1.52% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.50% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 13 | 1.45% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 1.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9621` |
| 15 | 1.15% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11263` |
| 16 | 1.10% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 17 | 1.08% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6878` |
| 18 | 1.06% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17013` |
| 19 | 1.04% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15737` |
| 20 | 1.04% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 21 | 0.98% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11315` |
| 22 | 0.96% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 23 | 0.94% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14264` |
| 24 | 0.73% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 25 | 0.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 26 | 0.62% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6404` |
| 27 | 0.61% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 28 | 0.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11294` |
| 29 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1247` |

GC pauses: 0, total 0 ms

