# JVM hotspots (JFR ExecutionSample)

Samples: 9969

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.65% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12139` |
| 2 | 6.93% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18803` |
| 3 | 6.59% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 4.50% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10597` |
| 5 | 3.60% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 6 | 2.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 1.82% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 8 | 1.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7433` |
| 10 | 1.11% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18837` |
| 11 | 1.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12170` |
| 12 | 1.07% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10286` |
| 13 | 1.03% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3863` |
| 14 | 0.89% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17458` |
| 15 | 0.74% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6679` |
| 16 | 0.72% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 17 | 0.68% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9456` |
| 18 | 0.64% | `net.minecraft.world.entity.EntitySelector.lambda$pushableBy$0(Entity, Team, Team$CollisionRule, Entity) line: 52` |
| 19 | 0.63% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 20 | 0.63% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 21 | 0.58% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 22 | 0.58% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 23 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.51% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 25 | 0.50% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9476` |
| 28 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3867` |
| 29 | 0.43% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 30 | 0.34% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11985` |
| 32 | 0.31% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 33 | 0.31% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 34 | 0.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10009` |
| 35 | 0.28% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19243` |
| 36 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3324` |
| 37 | 0.25% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 38 | 0.25% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19764` |
| 39 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 40 | 0.24% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3494` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9451` |
| 42 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3862` |
| 43 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19302` |
| 44 | 0.21% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 45 | 0.21% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 46 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19225` |
| 47 | 0.21% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB) line: 4745` |
| 48 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 49 | 0.19% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 50 | 0.19% | `java.lang.ThreadLocal.get() line: 171` |
| 51 | 0.19% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11984` |
| 52 | 0.19% | `sun.misc.Unsafe.beforeMemoryAccess() line: 1777` |
| 53 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3872` |
| 54 | 0.19% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7038` |
| 56 | 0.18% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 57 | 0.17% | `java.lang.Double.isFinite(double) line: 1023` |
| 58 | 0.17% | `net.minecraft.world.entity.Entity.checkDespawn() line: 5225` |
| 59 | 0.17% | `java.util.ArrayList.isEmpty() line: 263` |
| 60 | 0.16% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5200` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.09% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19343` |
| 3 | 7.84% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 4.04% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6672` |
| 5 | 3.60% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15429` |
| 7 | 1.84% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10292` |
| 8 | 1.83% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6877` |
| 9 | 1.82% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.63% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7156` |
| 11 | 1.62% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.59% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9440` |
| 13 | 1.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 17423` |
| 15 | 0.93% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 16 | 0.87% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19255` |
| 17 | 0.85% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18810` |
| 19 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 20 | 0.64% | `java.util.function.Predicate.lambda$and$0(Predicate, Object) line: 69` |
| 21 | 0.63% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 22 | 0.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6919` |
| 23 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 24 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 25 | 0.49% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 26 | 0.43% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7944` |
| 27 | 0.39% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3361` |
| 28 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10303` |
| 29 | 0.38% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9540` |

GC pauses: 0, total 0 ms

