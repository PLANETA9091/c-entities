# JVM hotspots (JFR ExecutionSample)

Samples: 10533

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.71% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11825` |
| 2 | 6.53% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17974` |
| 3 | 6.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10482` |
| 5 | 3.67% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.91% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.80% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16636` |
| 8 | 1.59% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 9 | 1.39% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7432` |
| 10 | 1.20% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 11 | 1.17% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6667` |
| 12 | 1.11% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18008` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10171` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11886` |
| 15 | 0.85% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 16 | 0.84% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.81% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3858` |
| 18 | 0.73% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 19 | 0.70% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 20 | 0.69% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 21 | 0.69% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 23 | 0.63% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11830` |
| 24 | 0.56% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6678` |
| 26 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.42% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 29 | 0.40% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18266` |
| 31 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11844` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11829` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 34 | 0.35% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 35 | 0.35% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11832` |
| 36 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18268` |
| 37 | 0.33% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 38 | 0.33% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 39 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11856` |
| 40 | 0.32% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7037` |
| 41 | 0.28% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18605` |
| 43 | 0.25% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17992` |
| 44 | 0.25% | `java.util.ArrayList$Itr.next() line: 1058` |
| 45 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9894` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 47 | 0.23% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 48 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18280` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11702` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15240` |
| 51 | 0.20% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18276` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 54 | 0.18% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 56 | 0.17% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 57 | 0.17% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6876` |
| 58 | 0.17% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3867` |
| 59 | 0.16% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 60 | 0.16% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.93% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18284` |
| 3 | 6.51% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.67% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 3.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6671` |
| 6 | 3.10% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15145` |
| 8 | 2.13% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6876` |
| 9 | 1.99% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7155` |
| 11 | 1.59% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16644` |
| 12 | 1.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10177` |
| 13 | 1.07% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17981` |
| 14 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 0.94% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11834` |
| 17 | 0.85% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 18 | 0.81% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6918` |
| 19 | 0.77% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16653` |
| 20 | 0.76% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 21 | 0.69% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 22 | 0.67% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 23 | 0.66% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 24 | 0.66% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 25 | 0.63% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 26 | 0.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9425` |
| 27 | 0.53% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6674` |
| 28 | 0.47% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 544` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10188` |

GC pauses: 0, total 0 ms

