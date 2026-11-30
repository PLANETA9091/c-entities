# JVM hotspots (JFR ExecutionSample)

Samples: 9537

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.51% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 7.89% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.39% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 4 | 5.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 5 | 3.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.44% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 7 | 2.14% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.67% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.58% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.30% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 11 | 1.29% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 12 | 1.01% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 13 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 14 | 0.94% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 15 | 0.93% | `java.lang.ThreadLocal.get() line: 171` |
| 16 | 0.86% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 17 | 0.81% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 18 | 0.78% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 19 | 0.77% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 0.75% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 23 | 0.66% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 24 | 0.63% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3848` |
| 25 | 0.59% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 27 | 0.50% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 28 | 0.49% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 30 | 0.47% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 31 | 0.40% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 32 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 33 | 0.37% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 34 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 35 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18285` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3847` |
| 37 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17480` |
| 39 | 0.28% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3285` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11669` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7417` |
| 43 | 0.26% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3449` |
| 45 | 0.25% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3535` |
| 49 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17948` |
| 50 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11539` |
| 53 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10499` |
| 55 | 0.19% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 56 | 0.19% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 57 | 0.18% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 58 | 0.18% | `java.lang.Double.isFinite(double) line: 1023` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10500` |
| 60 | 0.18% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.30% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 3 | 7.64% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.90% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6661` |
| 5 | 3.84% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.83% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.49% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6866` |
| 8 | 2.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 9 | 1.67% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 10 | 1.42% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7140` |
| 11 | 1.41% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 13 | 1.28% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 15 | 1.04% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 16 | 0.93% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 17 | 0.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16333` |
| 18 | 0.82% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11723` |
| 19 | 0.80% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 20 | 0.78% | `dev.planeta9091.centities.CeHooks.checkThreadE$(Object, Entity, String) line: 14677` |
| 21 | 0.72% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 22 | 0.67% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.64% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 24 | 0.62% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 25 | 0.58% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 26 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10030` |
| 27 | 0.50% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 29 | 0.46% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6664` |

GC pauses: 0, total 0 ms

