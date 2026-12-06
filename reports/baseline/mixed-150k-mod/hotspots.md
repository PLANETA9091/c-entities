# JVM hotspots (JFR ExecutionSample)

Samples: 10761

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12093` |
| 2 | 6.81% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18248` |
| 3 | 5.71% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.01% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10582` |
| 5 | 3.49% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.78% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16905` |
| 8 | 1.38% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7442` |
| 10 | 1.27% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.11% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6677` |
| 12 | 1.05% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10271` |
| 13 | 1.02% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12155` |
| 14 | 0.92% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.85% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18282` |
| 16 | 0.81% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3868` |
| 18 | 0.69% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 20 | 0.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12098` |
| 21 | 0.63% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 22 | 0.61% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6688` |
| 23 | 0.60% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 24 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.53% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 26 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12100` |
| 28 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12124` |
| 30 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3867` |
| 31 | 0.42% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18567` |
| 33 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11970` |
| 34 | 0.33% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18266` |
| 35 | 0.33% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 36 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12097` |
| 37 | 0.29% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 38 | 0.29% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12112` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11969` |
| 40 | 0.26% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7047` |
| 41 | 0.26% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 18075` |
| 42 | 0.25% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3305` |
| 43 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9994` |
| 44 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18911` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18565` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 47 | 0.23% | `java.util.ArrayList$Itr.next() line: 1058` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18582` |
| 49 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7451` |
| 50 | 0.21% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5185` |
| 51 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 52 | 0.20% | `java.lang.Double.isFinite(double) line: 1023` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10277` |
| 54 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 56 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16912` |
| 58 | 0.19% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 59 | 0.17% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 60 | 0.17% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18124` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 16.00% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.69% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18590` |
| 3 | 7.03% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.73% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6681` |
| 5 | 3.49% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 3.18% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.96% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15414` |
| 8 | 2.11% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6886` |
| 9 | 1.70% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.65% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7165` |
| 11 | 1.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10277` |
| 12 | 1.38% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16913` |
| 13 | 1.14% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18255` |
| 14 | 0.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 0.97% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 16 | 0.86% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6928` |
| 17 | 0.86% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16922` |
| 18 | 0.78% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 19 | 0.76% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 21 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12102` |
| 22 | 0.61% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 23 | 0.60% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 24 | 0.53% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 25 | 0.51% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 26 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.47% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7951` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10288` |
| 29 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9525` |
| 30 | 0.33% | `java.util.Collections$UnmodifiableCollection.iterator() line: 1076` |

GC pauses: 0, total 0 ms

