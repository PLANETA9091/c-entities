# JVM hotspots (JFR ExecutionSample)

Samples: 9530

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.47% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 2 | 4.12% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 2.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10324` |
| 4 | 2.76% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.67% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 7 | 2.43% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17843` |
| 9 | 2.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16471` |
| 10 | 1.76% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 11 | 1.54% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17809` |
| 12 | 1.54% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 13 | 1.11% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.06% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 15 | 1.04% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 17 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.86% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 19 | 0.80% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6673` |
| 20 | 0.79% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 22 | 0.66% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 23 | 0.64% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 24 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.58% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 26 | 0.57% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 27 | 0.50% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 28 | 0.44% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 30 | 0.39% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 31 | 0.38% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15075` |
| 32 | 0.37% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 33 | 0.37% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 34 | 0.34% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 35 | 0.33% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3290` |
| 37 | 0.33% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 38 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11686` |
| 39 | 0.30% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 40 | 0.29% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 42 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3327` |
| 45 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 46 | 0.25% | `org.spigotmc.WatchdogThread.run() line: 62` |
| 47 | 0.25% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11543` |
| 48 | 0.25% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 49 | 0.24% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 50 | 0.23% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 51 | 0.23% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11698` |
| 53 | 0.23% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 54 | 0.22% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 55 | 0.21% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 56 | 0.21% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 57 | 0.21% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 58 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 59 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10016` |
| 60 | 0.19% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.40% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.84% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.62% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18119` |
| 4 | 2.53% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 2.41% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17816` |
| 6 | 2.22% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6666` |
| 7 | 1.97% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14980` |
| 8 | 1.87% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6871` |
| 9 | 1.54% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6899` |
| 10 | 1.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7145` |
| 11 | 1.18% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16488` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16479` |
| 13 | 1.04% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 1.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 15 | 0.95% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.93% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 17 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 18 | 0.86% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 19 | 0.76% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 20 | 0.68% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7888` |
| 21 | 0.68% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11728` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9281` |
| 23 | 0.63% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 24 | 0.63% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 25 | 0.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |
| 26 | 0.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 27 | 0.58% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 28 | 0.57% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 29 | 0.51% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 30 | 0.45% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |

GC pauses: 0, total 0 ms

