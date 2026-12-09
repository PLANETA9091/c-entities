# JVM hotspots (JFR ExecutionSample)

Samples: 8301

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.85% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 9.01% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18827` |
| 4 | 4.22% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 6 | 2.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 7 | 2.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.96% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.84% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.45% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18861` |
| 12 | 1.35% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12198` |
| 14 | 1.18% | `java.util.HashMap.getNode(Object) line: 586` |
| 15 | 1.12% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 16 | 1.02% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 17 | 0.96% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 18 | 0.89% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 19 | 0.87% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 20 | 0.84% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 21 | 0.83% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 22 | 0.75% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 23 | 0.69% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.59% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 26 | 0.52% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.46% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 28 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 29 | 0.42% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 550` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 31 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 32 | 0.36% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 33 | 0.35% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 34 | 0.35% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 35 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19788` |
| 37 | 0.31% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9504` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18845` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 41 | 0.29% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 42 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3324` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19326` |
| 44 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10365` |
| 45 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3361` |
| 47 | 0.25% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 48 | 0.25% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 49 | 0.25% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6796` |
| 50 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12013` |
| 51 | 0.22% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 52 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 53 | 0.22% | `net.minecraft.world.entity.Entity.makeBoundingBox(Vec3) line: 841` |
| 54 | 0.22% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 56 | 0.22% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6972` |
| 57 | 0.20% | `java.util.ArrayList$Itr.next() line: 1058` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9491` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6738` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.87% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.59% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19367` |
| 3 | 6.45% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.84% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 5 | 4.22% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.95% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.61% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 8 | 2.57% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 9 | 1.96% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17474` |
| 10 | 1.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 11 | 1.54% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 12 | 1.29% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 13 | 1.28% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 14 | 1.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 15 | 1.17% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 16 | 1.13% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 17 | 1.11% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 1.06% | `java.util.HashMap.containsKey(Object) line: 603` |
| 19 | 0.99% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17483` |
| 20 | 0.96% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.93% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18834` |
| 22 | 0.90% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6703` |
| 23 | 0.89% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 24 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 26 | 0.64% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.59% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 28 | 0.59% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6706` |
| 29 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19279` |
| 30 | 0.49% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |

GC pauses: 0, total 0 ms

