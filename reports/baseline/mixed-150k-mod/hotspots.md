# JVM hotspots (JFR ExecutionSample)

Samples: 10364

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 6.76% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18791` |
| 3 | 6.68% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 5 | 3.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 3.00% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.35% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 8 | 1.72% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 10 | 1.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 11 | 1.15% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 13 | 0.92% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18825` |
| 16 | 0.75% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 17 | 0.69% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 18 | 0.68% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 19 | 0.66% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 20 | 0.65% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 21 | 0.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 22 | 0.64% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 23 | 0.60% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 24 | 0.56% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 25 | 0.52% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9504` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 31 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19231` |
| 32 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.30% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 34 | 0.27% | `java.lang.Double.isFinite(double) line: 1023` |
| 35 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19213` |
| 36 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19215` |
| 37 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3324` |
| 38 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19752` |
| 39 | 0.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 40 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 41 | 0.21% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 42 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19216` |
| 43 | 0.19% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 44 | 0.19% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 45 | 0.19% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 46 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 47 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 48 | 0.18% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 49 | 0.18% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB) line: 4745` |
| 50 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 51 | 0.17% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 52 | 0.16% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 53 | 0.16% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 54 | 0.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19323` |
| 55 | 0.16% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 56 | 0.16% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 57 | 0.16% | `dev.planeta9091.centities.CeHooks.standQuietStamp(ArmorStand, int) line: 6561` |
| 58 | 0.16% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 59 | 0.16% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17437` |
| 60 | 0.16% | `java.lang.Iterable.forEach(Consumer) line: 75` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.13% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19331` |
| 3 | 7.53% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.92% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 5 | 3.36% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.04% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 7 | 2.49% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 2.11% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 9 | 1.73% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 10 | 1.59% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 12 | 1.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 13 | 1.26% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17438` |
| 14 | 1.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12197` |
| 15 | 1.03% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.94% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 18 | 0.94% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19243` |
| 19 | 0.92% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17447` |
| 20 | 0.77% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 21 | 0.73% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 22 | 0.69% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18798` |
| 23 | 0.60% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 24 | 0.51% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 25 | 0.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 26 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6703` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7972` |

GC pauses: 0, total 0 ms

