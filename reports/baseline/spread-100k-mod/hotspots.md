# JVM hotspots (JFR ExecutionSample)

Samples: 7813

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 10.14% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 8.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 6.21% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.48% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 3.01% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 6 | 2.07% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18755` |
| 7 | 1.98% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.91% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 9 | 1.75% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16969` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 11 | 1.33% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 12 | 1.05% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.05% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 14 | 0.90% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 0.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 16 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 17 | 0.73% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 18 | 0.72% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 19 | 0.69% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6696` |
| 20 | 0.68% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 21 | 0.64% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 22 | 0.64% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 23 | 0.59% | `java.util.HashMap.getNode(Object) line: 586` |
| 24 | 0.52% | `net.minecraft.util.StaticCache2D.<init>(int, int, int, int, StaticCache2D$Initializer) line: 26` |
| 25 | 0.52% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6707` |
| 26 | 0.49% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.46% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 1000` |
| 28 | 0.46% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15552` |
| 30 | 0.41% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19254` |
| 31 | 0.38% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 32 | 0.37% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15611` |
| 33 | 0.36% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3321` |
| 34 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 35 | 0.29% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 18789` |
| 36 | 0.29% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 37 | 0.28% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 38 | 0.28% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 39 | 0.27% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 40 | 0.27% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 41 | 0.26% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 42 | 0.24% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 43 | 0.24% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 44 | 0.23% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 45 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19224` |
| 47 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10170` |
| 50 | 0.20% | `net.minecraft.world.entity.LivingEntity.getHealth() line: 1395` |
| 51 | 0.19% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 52 | 0.19% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 53 | 0.19% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 54 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 55 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3896` |
| 56 | 0.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19716` |
| 57 | 0.19% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3488` |
| 58 | 0.18% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 59 | 0.18% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 60 | 0.18% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.idFor(Object, PaletteResize) line: 135` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 10.78% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 10.47% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.98% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6700` |
| 4 | 2.60% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19207` |
| 5 | 2.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19295` |
| 6 | 2.04% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15457` |
| 7 | 1.82% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.78% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 9 | 1.66% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 10 | 1.64% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 11 | 1.60% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6905` |
| 12 | 1.33% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17402` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 17411` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9568` |
| 15 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12197` |
| 17 | 0.92% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 18 | 0.77% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 19 | 0.76% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 20 | 0.73% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.73% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19233` |
| 22 | 0.68% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 23 | 0.68% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 24 | 0.67% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 26 | 0.64% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 27 | 0.58% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 28 | 0.56% | `java.util.HashMap.containsKey(Object) line: 603` |
| 29 | 0.52% | `net.minecraft.util.StaticCache2D.map(StaticCache2D$MappingFunction) line: 36` |
| 30 | 0.52% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 537` |

GC pauses: 0, total 0 ms

