# JVM hotspots (JFR ExecutionSample)

Samples: 7255

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.04% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 6.45% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 3 | 4.11% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23176` |
| 4 | 4.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 5 | 3.07% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6150` |
| 6 | 2.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.45% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 8 | 1.85% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23247` |
| 9 | 1.56% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.45% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 11 | 1.36% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 12 | 1.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |
| 13 | 1.19% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 14 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 15 | 1.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15018` |
| 16 | 0.87% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21481` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11453` |
| 18 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 19 | 0.70% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11448` |
| 21 | 0.69% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28678` |
| 22 | 0.66% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23206` |
| 23 | 0.62% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.61% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 25 | 0.59% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 15025` |
| 26 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23214` |
| 28 | 0.54% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 29 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 29642` |
| 30 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28729` |
| 31 | 0.47% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4595` |
| 32 | 0.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28626` |
| 33 | 0.44% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 34 | 0.44% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24134` |
| 35 | 0.43% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19208` |
| 36 | 0.43% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 37 | 0.40% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 38 | 0.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9262` |
| 39 | 0.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12913` |
| 40 | 0.36% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 4788` |
| 41 | 0.34% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 42 | 0.33% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 43 | 0.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23053` |
| 44 | 0.33% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 45 | 0.32% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28619` |
| 46 | 0.29% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4632` |
| 47 | 0.29% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 48 | 0.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11473` |
| 49 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 50 | 0.28% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 51 | 0.28% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23240` |
| 52 | 0.23% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12096` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11460` |
| 55 | 0.21% | `java.lang.Iterable.forEach(Consumer) line: 75` |
| 56 | 0.21% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 57 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup.getEntityStatus(Entity) line: 401` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1875` |
| 59 | 0.19% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9787` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.76% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.31% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24142` |
| 3 | 7.25% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 7.14% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23901` |
| 5 | 4.59% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 3.38% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3811` |
| 7 | 3.23% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19105` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11437` |
| 9 | 1.94% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 10 | 1.75% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8976` |
| 11 | 1.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.53% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 13 | 1.30% | `net.minecraft.world.entity.LivingEntity.updateGlowingStatus() line: 1025` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9790` |
| 15 | 0.94% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21446` |
| 16 | 0.80% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 18 | 0.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11538` |
| 19 | 0.69% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 20 | 0.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 21 | 0.62% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 22 | 0.61% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.58% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 24 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14956` |
| 25 | 0.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20758` |
| 26 | 0.44% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 8725` |
| 27 | 0.40% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 28 | 0.39% | `dev.planeta9091.centities.CeHooks.sbbGate(Entity, AABB) line: 13691` |
| 29 | 0.37% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4632` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28782` |

GC pauses: 0, total 0 ms

