# JVM hotspots (JFR ExecutionSample)

Samples: 9292

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 4.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 4.80% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.88% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.63% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.58% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 7 | 2.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 8 | 2.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 2.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 10 | 1.96% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18827` |
| 11 | 1.65% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.50% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 13 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 14 | 1.26% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 16 | 0.84% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 17 | 0.82% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 18 | 0.70% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 19 | 0.60% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12198` |
| 20 | 0.58% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15611` |
| 21 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.57% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 23 | 0.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.45% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 26 | 0.44% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 27 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12013` |
| 28 | 0.41% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 29 | 0.40% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 30 | 0.38% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 31 | 0.36% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 32 | 0.34% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 33 | 0.31% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19326` |
| 34 | 0.30% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 35 | 0.29% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 36 | 0.29% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 37 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 762` |
| 38 | 0.25% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 39 | 0.25% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 40 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 41 | 0.23% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 42 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19267` |
| 43 | 0.22% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 44 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 45 | 0.22% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18861` |
| 46 | 0.22% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 47 | 0.20% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 48 | 0.20% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 49 | 0.20% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3324` |
| 50 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 51 | 0.19% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 52 | 0.19% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |
| 53 | 0.19% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 54 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 389` |
| 55 | 0.18% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 56 | 0.18% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 57 | 0.18% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.schedule(int, int, ChunkStatus, NewChunkHolder, List, Priority) line: 740` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12012` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19788` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.67% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.80% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 2.97% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 4 | 2.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19279` |
| 5 | 2.46% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 6 | 2.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19367` |
| 7 | 2.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 8 | 2.23% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 9 | 1.63% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.50% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17474` |
| 11 | 1.49% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 12 | 1.31% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17483` |
| 13 | 1.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 14 | 1.08% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 16 | 0.82% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 17 | 0.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 18 | 0.76% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 19 | 0.70% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 20 | 0.69% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 21 | 0.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 22 | 0.60% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.56% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 24 | 0.51% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 25 | 0.50% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 30` |
| 26 | 0.43% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getAtIndexAcquire(ConcurrentChainedLong2ReferenceHashTable$TableEntry[], int) line: 187` |
| 27 | 0.43% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 28 | 0.43% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 29 | 0.42% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 30 | 0.40% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |

GC pauses: 0, total 0 ms

