# JVM hotspots (JFR ExecutionSample)

Samples: 8102

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12363` |
| 2 | 9.38% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 7.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19027` |
| 4 | 4.32% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10807` |
| 6 | 2.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 7 | 2.15% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.48% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19061` |
| 9 | 1.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10496` |
| 10 | 1.16% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 11 | 1.15% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6865` |
| 12 | 1.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12394` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7630` |
| 14 | 1.02% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.89% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 0.83% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 17 | 0.81% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6876` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 19 | 0.67% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 20 | 0.64% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4060` |
| 21 | 0.64% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 22 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.59% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17682` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9661` |
| 26 | 0.49% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4064` |
| 28 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10502` |
| 30 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 31 | 0.37% | `java.util.ArrayList$Itr.next() line: 1058` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19045` |
| 33 | 0.36% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 34 | 0.35% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19526` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9666` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15748` |
| 38 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7116` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9686` |
| 40 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7235` |
| 41 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19988` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10547` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4843` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4059` |
| 45 | 0.25% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6730` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6965` |
| 48 | 0.23% | `java.lang.ThreadLocal$ThreadLocalMap.getEntryAfterMiss(ThreadLocal, int, ThreadLocal$ThreadLocalMap$Entry) line: 514` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12209` |
| 50 | 0.23% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 51 | 0.22% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 576` |
| 53 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 54 | 0.20% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 55 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3539` |
| 57 | 0.20% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10988` |
| 59 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10987` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.87% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19567` |
| 3 | 6.37% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 5.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6869` |
| 5 | 4.32% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.60% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7074` |
| 7 | 2.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15653` |
| 8 | 1.62% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10502` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9650` |
| 11 | 1.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7353` |
| 12 | 1.26% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19034` |
| 14 | 1.16% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 15 | 1.00% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 17 | 0.91% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6872` |
| 18 | 0.90% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.88% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 20 | 0.83% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 21 | 0.72% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19479` |
| 22 | 0.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 23 | 0.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7116` |
| 24 | 0.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12372` |
| 25 | 0.62% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17647` |
| 26 | 0.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9750` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6875` |
| 28 | 0.58% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 580` |
| 29 | 0.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10513` |

GC pauses: 0, total 0 ms

