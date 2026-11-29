# JVM hotspots (JFR ExecutionSample)

Samples: 8433

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.90% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11107` |
| 2 | 7.15% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.36% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16862` |
| 4 | 3.49% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9767` |
| 6 | 2.76% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15582` |
| 7 | 2.18% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.96% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.90% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14206` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9468` |
| 11 | 1.45% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6255` |
| 12 | 1.42% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16881` |
| 13 | 1.22% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11111` |
| 15 | 0.98% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 16 | 0.94% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11112` |
| 17 | 0.91% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 18 | 0.90% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 19 | 0.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 6996` |
| 20 | 0.82% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 21 | 0.82% | `net.minecraft.network.syncher.SynchedEntityData.getItem(EntityDataAccessor) line: 49` |
| 22 | 0.81% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3462` |
| 23 | 0.77% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3466` |
| 24 | 0.72% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.69% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 26 | 0.63% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1103` |
| 27 | 0.62% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 28 | 0.60% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 29 | 0.56% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1100` |
| 30 | 0.53% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 31 | 0.52% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$BasicEntityList.indexOf(Entity) line: 447` |
| 32 | 0.50% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 33 | 0.50% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 34 | 0.49% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 35 | 0.46% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6259` |
| 36 | 0.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11126` |
| 37 | 0.45% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6544` |
| 38 | 0.45% | `net.minecraft.network.syncher.SynchedEntityData$DataItem.getValue() line: 216` |
| 39 | 0.42% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 40 | 0.40% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3461` |
| 41 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 42 | 0.34% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9512` |
| 44 | 0.32% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 2899` |
| 45 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17459` |
| 46 | 0.31% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 47 | 0.31% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6618` |
| 48 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 49 | 0.30% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 50 | 0.30% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7005` |
| 51 | 0.30% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 52 | 0.28% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14194` |
| 53 | 0.27% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 54 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11138` |
| 55 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 56 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 57 | 0.26% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 58 | 0.26% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6524` |
| 59 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9948` |
| 60 | 0.23% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.89% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17140` |
| 3 | 7.04% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.20% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6256` |
| 5 | 3.49% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.15% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 8735` |
| 8 | 2.41% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6457` |
| 9 | 1.96% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15590` |
| 10 | 1.83% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 16866` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11116` |
| 12 | 1.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9474` |
| 13 | 1.32% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 14 | 1.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6731` |
| 15 | 1.27% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor) line: 53` |
| 16 | 1.23% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6499` |
| 17 | 1.09% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 18 | 1.08% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 19 | 1.06% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 20 | 0.98% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 21 | 0.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11168` |
| 22 | 0.85% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6257` |
| 23 | 0.84% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15599` |
| 24 | 0.72% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 25 | 0.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 26 | 0.69% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1107` |
| 27 | 0.68% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 28 | 0.65% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14117` |
| 29 | 0.60% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6258` |
| 30 | 0.57% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |

GC pauses: 0, total 0 ms

