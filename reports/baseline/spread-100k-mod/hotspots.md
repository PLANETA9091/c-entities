# JVM hotspots (JFR ExecutionSample)

Samples: 8779

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11395` |
| 2 | 4.98% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10105` |
| 3 | 4.36% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.00% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.57% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.49% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 1.96% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15870` |
| 8 | 1.77% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17150` |
| 9 | 1.50% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9762` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7284` |
| 12 | 1.21% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.20% | `net.minecraft.world.entity.Entity.discard(EntityRemoveEvent$Cause) line: 685` |
| 14 | 1.10% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6543` |
| 16 | 0.92% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 912` |
| 17 | 0.84% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 18 | 0.84% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 19 | 0.77% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 20 | 0.59% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 21 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 22 | 0.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17169` |
| 23 | 0.56% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3754` |
| 24 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11400` |
| 26 | 0.46% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 27 | 0.46% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 28 | 0.44% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6547` |
| 29 | 0.42% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 30 | 0.40% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 31 | 0.38% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 32 | 0.38% | `dev.planeta9091.centities.CeHooks.syncVelReadWord(Entity, int) line: 16984` |
| 33 | 0.38% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 34 | 0.35% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 35 | 0.35% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 36 | 0.34% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11426` |
| 38 | 0.34% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7293` |
| 39 | 0.33% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11399` |
| 41 | 0.30% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7283` |
| 42 | 0.30% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1385` |
| 43 | 0.27% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14482` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3184` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17412` |
| 46 | 0.26% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 47 | 0.25% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 48 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11414` |
| 49 | 0.23% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 50 | 0.23% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3750` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1382` |
| 53 | 0.22% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 54 | 0.22% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1387` |
| 55 | 0.22% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11402` |
| 56 | 0.22% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 57 | 0.21% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 58 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9756` |
| 59 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 60 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.11% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.85% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.04% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6544` |
| 4 | 3.00% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17428` |
| 5 | 2.54% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17154` |
| 6 | 2.38% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.14% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7019` |
| 8 | 1.72% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6745` |
| 9 | 1.32% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.29% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9766` |
| 11 | 1.22% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.21% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15878` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14419` |
| 14 | 1.06% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 15887` |
| 15 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11456` |
| 16 | 0.84% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 17 | 0.82% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 18 | 0.82% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6787` |
| 19 | 0.80% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9762` |
| 20 | 0.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9023` |
| 21 | 0.79% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11404` |
| 22 | 0.69% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 896` |
| 23 | 0.67% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14405` |
| 24 | 0.60% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 26 | 0.56% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 27 | 0.52% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 28 | 0.47% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 29 | 0.44% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1389` |
| 30 | 0.43% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

