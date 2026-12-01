# JVM hotspots (JFR ExecutionSample)

Samples: 12263

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 7.49% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 6.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17809` |
| 4 | 3.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 5 | 3.37% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16471` |
| 6 | 3.23% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.52% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.68% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.61% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 11 | 1.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17843` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 13 | 1.15% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.10% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.94% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 16 | 0.88% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 18 | 0.80% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 19 | 0.77% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 20 | 0.77% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 21 | 0.69% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 22 | 0.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 23 | 0.67% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 25 | 0.58% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 26 | 0.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 27 | 0.54% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6673` |
| 28 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 29 | 0.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 30 | 0.41% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 31 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18103` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 34 | 0.34% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 35 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11686` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18101` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11674` |
| 38 | 0.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 39 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18440` |
| 40 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11698` |
| 41 | 0.29% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 17635` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 44 | 0.25% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3454` |
| 47 | 0.24% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 48 | 0.24% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17827` |
| 49 | 0.21% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 50 | 0.20% | `java.util.ArrayList$Itr.next() line: 1058` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3540` |
| 52 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 53 | 0.18% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 54 | 0.18% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 55 | 0.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9741` |
| 56 | 0.17% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 57 | 0.16% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 58 | 0.16% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6527` |
| 59 | 0.16% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3290` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7116` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.68% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18119` |
| 3 | 6.30% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.32% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6666` |
| 5 | 3.73% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 6 | 3.23% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 7 | 2.64% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14980` |
| 8 | 2.21% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6871` |
| 9 | 1.72% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7145` |
| 11 | 1.61% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16479` |
| 12 | 1.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 13 | 1.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 14 | 1.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |
| 15 | 1.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16488` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11728` |
| 17 | 0.95% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 18 | 0.90% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 19 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.82% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.82% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 22 | 0.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 23 | 0.78% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 24 | 0.75% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 25 | 0.67% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 26 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 27 | 0.55% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6669` |
| 28 | 0.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.49% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9281` |

GC pauses: 0, total 0 ms

