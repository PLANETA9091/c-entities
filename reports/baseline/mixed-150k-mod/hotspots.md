# JVM hotspots (JFR ExecutionSample)

Samples: 10517

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11689` |
| 2 | 6.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17838` |
| 3 | 5.88% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.69% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10346` |
| 5 | 3.43% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.57% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 7 | 2.54% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.56% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.44% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7427` |
| 10 | 1.35% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 12 | 1.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17872` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 15 | 0.87% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11751` |
| 17 | 0.82% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6673` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 20 | 0.65% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 21 | 0.59% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 22 | 0.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11694` |
| 23 | 0.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11696` |
| 25 | 0.50% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 26 | 0.49% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 28 | 0.47% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 29 | 0.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11720` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 31 | 0.43% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 32 | 0.41% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11708` |
| 33 | 0.40% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 34 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 35 | 0.38% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11566` |
| 37 | 0.35% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.35% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 39 | 0.34% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 40 | 0.33% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 41 | 0.30% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18130` |
| 43 | 0.30% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3454` |
| 44 | 0.29% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 45 | 0.29% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18132` |
| 46 | 0.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10041` |
| 47 | 0.28% | `dev.planeta9091.centities.CeHooks.fastQuery(Level, Entity, AABB, Predicate, boolean, Class) line: 4708` |
| 48 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18469` |
| 49 | 0.25% | `java.lang.Double.isFinite(double) line: 1023` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 51 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7436` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18144` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 55 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 56 | 0.19% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17856` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6938` |
| 59 | 0.17% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 60 | 0.17% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11565` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.73% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.91% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18148` |
| 3 | 6.94% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.55% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6666` |
| 5 | 3.43% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.04% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.61% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15009` |
| 8 | 1.90% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6871` |
| 9 | 1.78% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.72% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7150` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17845` |
| 12 | 1.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10041` |
| 13 | 1.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16508` |
| 14 | 1.05% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.04% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.89% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11698` |
| 17 | 0.87% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16517` |
| 18 | 0.85% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 19 | 0.84% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 20 | 0.82% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 21 | 0.68% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 22 | 0.65% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 23 | 0.64% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 24 | 0.56% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 25 | 0.51% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 26 | 0.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10052` |
| 27 | 0.44% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3327` |
| 28 | 0.43% | `net.minecraft.server.level.ServerChunkCache$MainThreadExecutor.pollTask() line: 848` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11729` |
| 30 | 0.39% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |

GC pauses: 0, total 0 ms

