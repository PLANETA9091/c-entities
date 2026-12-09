# JVM hotspots (JFR ExecutionSample)

Samples: 7501

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.49% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 6.13% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 5.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 4 | 3.32% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.05% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.16% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.12% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18791` |
| 8 | 1.75% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 9 | 1.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 10 | 1.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 11 | 1.31% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.19% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19290` |
| 14 | 1.07% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.01% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 17 | 0.92% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 18 | 0.88% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 19 | 0.87% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 20 | 0.85% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 21 | 0.84% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 22 | 0.61% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 23 | 0.59% | `java.util.HashMap.getNode(Object) line: 586` |
| 24 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 25 | 0.57% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 26 | 0.56% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 27 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 29 | 0.47% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18825` |
| 31 | 0.36% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 32 | 0.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10201` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10060` |
| 34 | 0.35% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 35 | 0.33% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 36 | 0.31% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 37 | 0.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10806` |
| 38 | 0.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 39 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10170` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 540` |
| 41 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 42 | 0.27% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 43 | 0.25% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 44 | 0.24% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.valueFor(int) line: 161` |
| 45 | 0.24% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 46 | 0.24% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 47 | 0.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 48 | 0.23% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 49 | 0.21% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19752` |
| 50 | 0.21% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 51 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 53 | 0.19% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 54 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 56 | 0.19% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 57 | 0.19% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 58 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19260` |
| 59 | 0.19% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3324` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.20% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.85% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.64% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 4 | 2.79% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19331` |
| 5 | 2.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19243` |
| 6 | 2.43% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 7 | 2.39% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 8 | 1.92% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 9 | 1.81% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.75% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 11 | 1.31% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17438` |
| 12 | 1.20% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17447` |
| 13 | 0.92% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 14 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12197` |
| 15 | 0.89% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6703` |
| 16 | 0.85% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 17 | 0.85% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 18 | 0.79% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 19 | 0.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 20 | 0.77% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 22 | 0.71% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 23 | 0.71% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7972` |
| 24 | 0.69% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.68% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 26 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 27 | 0.64% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 28 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 29 | 0.57% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.53% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |

GC pauses: 0, total 0 ms

