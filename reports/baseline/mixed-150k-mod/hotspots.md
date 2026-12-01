# JVM hotspots (JFR ExecutionSample)

Samples: 10345

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 12.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 8.01% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.45% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 4 | 5.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 5 | 3.61% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.54% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.38% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 2.30% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 9 | 1.60% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 10 | 1.37% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 12 | 0.91% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 0.90% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.79% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.79% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3848` |
| 17 | 0.77% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 18 | 0.74% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11724` |
| 19 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 20 | 0.67% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 21 | 0.67% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 22 | 0.65% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 23 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 24 | 0.59% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 26 | 0.51% | `java.lang.ThreadLocal.get() line: 171` |
| 27 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.47% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 29 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 30 | 0.40% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 31 | 0.38% | `java.util.ArrayList$Itr.next() line: 1058` |
| 32 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11539` |
| 33 | 0.34% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 35 | 0.32% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3847` |
| 36 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11669` |
| 37 | 0.30% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 38 | 0.30% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18285` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 41 | 0.28% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7027` |
| 43 | 0.26% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3285` |
| 45 | 0.25% | `java.util.IdentityHashMap.containsKey(Object) line: 374` |
| 46 | 0.24% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 47 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 48 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17946` |
| 50 | 0.23% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7417` |
| 52 | 0.22% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3449` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4703` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17481` |
| 56 | 0.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14920` |
| 57 | 0.18% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6522` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9736` |
| 59 | 0.17% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 60 | 0.16% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 17.01% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.81% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 3 | 7.52% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.39% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6661` |
| 5 | 3.61% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.77% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 7 | 2.58% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 2.54% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6866` |
| 9 | 2.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 10 | 1.37% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 11 | 1.19% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 12 | 1.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7140` |
| 15 | 0.93% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 16 | 0.91% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 17 | 0.90% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16333` |
| 18 | 0.84% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 19 | 0.80% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6664` |
| 20 | 0.68% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.68% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 22 | 0.67% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 23 | 0.65% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 24 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10030` |
| 25 | 0.62% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 26 | 0.55% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 27 | 0.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 28 | 0.52% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 29 | 0.51% | `dev.planeta9091.centities.CeHooks.checkThreadE$(Object, Entity, String) line: 14677` |
| 30 | 0.48% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |

GC pauses: 0, total 0 ms

