# JVM hotspots (JFR ExecutionSample)

Samples: 9211

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.62% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12164` |
| 2 | 4.03% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.06% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10622` |
| 4 | 2.97% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.66% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10311` |
| 7 | 2.28% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16945` |
| 8 | 2.24% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 1.90% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18805` |
| 11 | 1.53% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18306` |
| 13 | 1.27% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 15 | 1.14% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 16 | 1.01% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6693` |
| 17 | 0.90% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7458` |
| 18 | 0.88% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 19 | 0.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 20 | 0.77% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9481` |
| 21 | 0.73% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 22 | 0.72% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18340` |
| 23 | 0.64% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 24 | 0.63% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 25 | 0.58% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6704` |
| 26 | 0.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12195` |
| 28 | 0.47% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.42% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 30 | 0.41% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 31 | 0.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12010` |
| 32 | 0.38% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18753` |
| 33 | 0.38% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 34 | 0.36% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 35 | 0.35% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 36 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10317` |
| 37 | 0.33% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 38 | 0.31% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 39 | 0.30% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7467` |
| 40 | 0.28% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 41 | 0.28% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9476` |
| 42 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 43 | 0.26% | `java.lang.invoke.VarHandleReferences$Array.getVolatile(VarHandle, Object, int) line: 603` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3321` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3358` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 47 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10309` |
| 48 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7063` |
| 50 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 51 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 52 | 0.22% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 53 | 0.22% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 54 | 0.22% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 55 | 0.22% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 56 | 0.22% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 57 | 0.22% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15608` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18185` |
| 60 | 0.20% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.59% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.76% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.19% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 4 | 2.78% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 2.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18846` |
| 6 | 2.27% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6697` |
| 7 | 2.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18758` |
| 8 | 2.12% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15454` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6902` |
| 10 | 1.56% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7181` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16962` |
| 12 | 1.25% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9465` |
| 13 | 1.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10328` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6930` |
| 15 | 1.14% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16953` |
| 16 | 1.04% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.93% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 18 | 0.90% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6944` |
| 19 | 0.77% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 20 | 0.65% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 21 | 0.63% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 22 | 0.63% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 23 | 0.63% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7969` |
| 24 | 0.62% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10317` |
| 25 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9565` |
| 27 | 0.55% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 28 | 0.50% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 30 | 0.45% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

