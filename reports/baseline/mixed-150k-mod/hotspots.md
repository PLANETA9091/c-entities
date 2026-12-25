# JVM hotspots (JFR ExecutionSample)

Samples: 6779

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14864` |
| 2 | 5.12% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23093` |
| 3 | 3.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12651` |
| 4 | 3.05% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23164` |
| 5 | 2.74% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 6 | 2.74% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 6069` |
| 7 | 2.07% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23123` |
| 8 | 2.05% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 9 | 2.04% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 23157` |
| 11 | 1.48% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 12 | 1.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 13 | 1.39% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24046` |
| 14 | 1.22% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 15 | 1.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28095` |
| 16 | 1.05% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14942` |
| 17 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.94% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9181` |
| 19 | 0.91% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9172` |
| 20 | 0.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28042` |
| 21 | 0.84% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27932` |
| 23 | 0.75% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 24 | 0.71% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 25 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 26 | 0.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12887` |
| 27 | 0.65% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11367` |
| 28 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27991` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11379` |
| 30 | 0.47% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 31 | 0.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11372` |
| 32 | 0.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14960` |
| 33 | 0.46% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 34 | 0.44% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 35 | 0.41% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 36 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19125` |
| 37 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 38 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14959` |
| 39 | 0.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9184` |
| 40 | 0.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28949` |
| 41 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27939` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14935` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.standCheckActive(ArmorStand) line: 8275` |
| 44 | 0.32% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 45 | 0.30% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 22970` |
| 46 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8658` |
| 47 | 0.30% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21398` |
| 48 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19067` |
| 49 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12184` |
| 50 | 0.27% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 22974` |
| 51 | 0.25% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 52 | 0.25% | `java.util.ArrayList.isEmpty() line: 263` |
| 53 | 0.25% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 54 | 0.25% | `dev.planeta9091.centities.CeHooks.standCheckActive(ArmorStand) line: 8270` |
| 55 | 0.24% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 56 | 0.24% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 57 | 0.24% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 58 | 0.24% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14721` |
| 60 | 0.22% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.35% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 24054` |
| 2 | 8.63% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 6.17% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.94% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 3.58% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23813` |
| 6 | 3.16% | `dev.planeta9091.centities.CeHooks.getEntitiesOfClass(Level, Class, AABB, Predicate) line: 3730` |
| 7 | 2.43% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 8 | 2.29% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8895` |
| 9 | 2.08% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11356` |
| 10 | 1.84% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19022` |
| 11 | 1.78% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 12 | 1.03% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11457` |
| 15 | 0.96% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 16 | 0.83% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14943` |
| 18 | 0.71% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 19051` |
| 19 | 0.69% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9709` |
| 20 | 0.69% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14961` |
| 21 | 0.66% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14873` |
| 23 | 0.65% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8658` |
| 24 | 0.55% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 28095` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 21363` |
| 28 | 0.46% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20675` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 21389` |

GC pauses: 0, total 0 ms

