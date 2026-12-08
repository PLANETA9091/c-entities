# JVM hotspots (JFR ExecutionSample)

Samples: 8415

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 7.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.73% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18692` |
| 4 | 4.25% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.54% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 6 | 2.48% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16963` |
| 7 | 2.01% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.71% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.58% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18726` |
| 10 | 1.57% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.52% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 12 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 14 | 1.06% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 1.05% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 17 | 0.96% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.94% | `java.util.HashMap.getNode(Object) line: 586` |
| 19 | 0.88% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 20 | 0.83% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 21 | 0.78% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 22 | 0.74% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.70% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 24 | 0.56% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 25 | 0.55% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19191` |
| 30 | 0.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 31 | 0.42% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18710` |
| 32 | 0.40% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 33 | 0.39% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19653` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 36 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 37 | 0.33% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6796` |
| 38 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 39 | 0.32% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 40 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 41 | 0.32% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 550` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9504` |
| 43 | 0.31% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 44 | 0.31% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 45 | 0.30% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5219` |
| 46 | 0.29% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 47 | 0.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10365` |
| 48 | 0.27% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6561` |
| 50 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10806` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 53 | 0.25% | `java.util.ArrayList$Itr.next() line: 1058` |
| 54 | 0.25% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 55 | 0.24% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3361` |
| 56 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 57 | 0.23% | `dev.planeta9091.centities.CeHooks.cellOfBox(AABB) line: 3574` |
| 58 | 0.23% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 59 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 60 | 0.21% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1485` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.24% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.02% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19232` |
| 3 | 6.54% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.25% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.05% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 6 | 2.79% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 7 | 2.58% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 2.12% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 9 | 1.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.64% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17342` |
| 12 | 1.41% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 13 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 14 | 1.38% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 15 | 1.19% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 1.13% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 17 | 1.08% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12197` |
| 18 | 1.06% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 19 | 1.03% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 20 | 0.97% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 21 | 0.92% | `java.util.HashMap.containsKey(Object) line: 603` |
| 22 | 0.87% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18699` |
| 23 | 0.86% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6703` |
| 24 | 0.83% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17351` |
| 25 | 0.71% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 26 | 0.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12176` |
| 27 | 0.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 28 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19144` |
| 29 | 0.63% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 30 | 0.57% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |

GC pauses: 0, total 0 ms

