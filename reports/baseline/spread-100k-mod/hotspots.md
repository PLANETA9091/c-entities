# JVM hotspots (JFR ExecutionSample)

Samples: 9098

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 4.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 3.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 4 | 2.75% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.65% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 6 | 2.21% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 7 | 2.19% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 8 | 2.11% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 9 | 1.79% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 10 | 1.43% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 11 | 1.40% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.36% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 14 | 1.17% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 15 | 0.96% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 17 | 0.93% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 18 | 0.92% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 20 | 0.73% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 21 | 0.70% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 22 | 0.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 23 | 0.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.59% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 25 | 0.55% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 26 | 0.48% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 27 | 0.48% | `java.lang.ThreadLocal.get() line: 171` |
| 28 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 29 | 0.44% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 30 | 0.44% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 31 | 0.44% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14979` |
| 32 | 0.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 33 | 0.41% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 34 | 0.38% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 35 | 0.37% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 36 | 0.37% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 37 | 0.36% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3322` |
| 38 | 0.34% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 39 | 0.33% | `org.spigotmc.WatchdogThread.run() line: 66` |
| 40 | 0.33% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 41 | 0.33% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 42 | 0.32% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 44 | 0.30% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 45 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7027` |
| 46 | 0.29% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 47 | 0.27% | `net.minecraft.world.level.levelgen.Heightmap.primeHeightmaps(ChunkAccess, Set) line: 76` |
| 48 | 0.27% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 49 | 0.26% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 50 | 0.26% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17533` |
| 51 | 0.26% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7417` |
| 52 | 0.25% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 53 | 0.24% | `net.minecraft.world.level.levelgen.Heightmap.update(int, int, int, BlockState) line: 101` |
| 54 | 0.24% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3285` |
| 55 | 0.23% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 243` |
| 56 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10499` |
| 57 | 0.23% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 58 | 0.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6757` |
| 59 | 0.22% | `org.spigotmc.WatchdogThread.run() line: 67` |
| 60 | 0.22% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.76% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.69% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.45% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 4 | 2.20% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 5 | 2.12% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6661` |
| 6 | 1.99% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 7 | 1.80% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7140` |
| 8 | 1.65% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6866` |
| 9 | 1.48% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 10 | 1.43% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6894` |
| 11 | 1.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16333` |
| 12 | 1.07% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 13 | 1.03% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 14 | 0.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 16 | 0.92% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10030` |
| 17 | 0.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 18 | 0.87% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 19 | 0.87% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 20 | 0.86% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 21 | 0.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 22 | 0.75% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 23 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 24 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11723` |
| 25 | 0.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 26 | 0.62% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6664` |
| 27 | 0.60% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7883` |
| 28 | 0.56% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 29 | 0.46% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 30 | 0.46% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |

GC pauses: 0, total 0 ms

