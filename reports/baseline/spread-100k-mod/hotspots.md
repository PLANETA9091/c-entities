# JVM hotspots (JFR ExecutionSample)

Samples: 4618

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 7.64% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 5.46% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12519` |
| 3 | 3.55% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 4 | 3.44% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20082` |
| 5 | 3.36% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19583` |
| 7 | 1.58% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20005` |
| 9 | 1.39% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 10 | 1.26% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 995` |
| 11 | 1.17% | `net.minecraft.world.level.Level.guardEntityTick(Consumer, Entity) line: 1532` |
| 12 | 1.02% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 13 | 1.00% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 14 | 0.97% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 15 | 0.84% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.84% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16228` |
| 17 | 0.80% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7032` |
| 18 | 0.78% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 19 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 20 | 0.71% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18225` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7021` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20035` |
| 23 | 0.61% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 24 | 0.58% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20047` |
| 25 | 0.54% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 644` |
| 26 | 0.48% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 27 | 0.43% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 28 | 0.41% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 29 | 0.39% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20123` |
| 31 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 32 | 0.35% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 33 | 0.32% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 34 | 0.32% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 35 | 0.32% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 36 | 0.30% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 37 | 0.30% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 38 | 0.30% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16133` |
| 39 | 0.30% | `net.minecraft.core.SectionPos.blockToSectionCoord(int) line: 90` |
| 40 | 0.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 41 | 0.28% | `net.minecraft.server.level.WorldGenRegion.lambda$new$2(ChunkAccess, ChunkStep, GenerationChunkHolder, int, int) line: 124` |
| 42 | 0.26% | `java.util.concurrent.ConcurrentHashMap.tabAt(ConcurrentHashMap$Node[], int) line: 771` |
| 43 | 0.26% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7107` |
| 44 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16170` |
| 45 | 0.24% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 46 | 0.24% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler.lambda$schedule$0(int, int, NewChunkHolder, List, int, int) line: 765` |
| 47 | 0.24% | `java.util.concurrent.ConcurrentHashMap.get(Object) line: 951` |
| 48 | 0.24% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 49 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20052` |
| 50 | 0.24% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3644` |
| 51 | 0.22% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 52 | 0.22% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3604` |
| 53 | 0.19% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 54 | 0.19% | `java.lang.Class.cast(Object) line: 3491` |
| 55 | 0.19% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1156` |
| 56 | 0.19% | `it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.find(int) line: 238` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.getSharedFlag$(Entity, int) line: 14368` |
| 58 | 0.19% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(long) line: 934` |
| 59 | 0.19% | `net.minecraft.world.entity.Mob.requiresCustomPersistence() line: 778` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks$NmMap.get(int) line: 14575` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.25% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 5.98% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 4.14% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7025` |
| 4 | 3.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20123` |
| 5 | 3.03% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 6 | 2.60% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7230` |
| 7 | 2.10% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16133` |
| 8 | 2.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9906` |
| 9 | 1.30% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 10 | 1.26% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7028` |
| 12 | 1.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.02% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 14 | 0.97% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 15 | 0.97% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 16 | 0.93% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 17 | 0.89% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16154` |
| 18 | 0.82% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 648` |
| 19 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12528` |
| 20 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 21 | 0.76% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20035` |
| 22 | 0.74% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18190` |
| 23 | 0.67% | `net.minecraft.network.syncher.SynchedEntityData.get(EntityDataAccessor)` |
| 24 | 0.61% | `net.minecraft.world.entity.LivingEntity.isAlive() line: 2207` |
| 25 | 0.58% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7031` |
| 26 | 0.52% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1160` |
| 27 | 0.52% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 28 | 0.48% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 126` |
| 29 | 0.48% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 641` |
| 30 | 0.45% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

