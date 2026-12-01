# JVM hotspots (JFR ExecutionSample)

Samples: 7817

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 9.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 2 | 6.88% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 3 | 5.85% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 3.63% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 3.11% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.06% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 7 | 2.03% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17654` |
| 8 | 1.80% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16316` |
| 9 | 1.71% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 10 | 1.48% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 11 | 1.34% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6657` |
| 12 | 1.10% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 13 | 1.06% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 14 | 0.95% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 15 | 0.81% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11724` |
| 16 | 0.78% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6668` |
| 17 | 0.73% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 18 | 0.70% | `java.lang.ThreadLocal.get() line: 171` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 20 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 21 | 0.63% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 22 | 0.60% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17688` |
| 23 | 0.56% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 24 | 0.52% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 25 | 0.51% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 26 | 0.49% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 27 | 0.49% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 28 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11539` |
| 31 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 32 | 0.40% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 33 | 0.40% | `java.util.HashMap.getNode(Object) line: 586` |
| 34 | 0.38% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7417` |
| 35 | 0.38% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 36 | 0.35% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 37 | 0.32% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17672` |
| 38 | 0.31% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 39 | 0.31% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14920` |
| 40 | 0.29% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 41 | 0.29% | `net.minecraft.server.level.ServerChunkCache.runDistanceManagerUpdates() line: 453` |
| 42 | 0.29% | `java.util.Map.forEach(BiConsumer) line: 723` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7414` |
| 44 | 0.26% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 47 | 0.24% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |
| 48 | 0.23% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 49 | 0.23% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3282` |
| 50 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3847` |
| 51 | 0.23% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 52 | 0.22% | `org.spigotmc.WatchdogThread.monotonicMillis() line: 36` |
| 53 | 0.20% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 54 | 0.20% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1158` |
| 55 | 0.20% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 56 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10500` |
| 57 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18285` |
| 58 | 0.19% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 59 | 0.19% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 60 | 0.19% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16323` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.94% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.39% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.77% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6661` |
| 4 | 3.45% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17661` |
| 5 | 3.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17964` |
| 6 | 2.32% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6866` |
| 7 | 2.19% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14825` |
| 8 | 2.16% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7140` |
| 9 | 2.14% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 10 | 1.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10030` |
| 11 | 1.09% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16333` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16324` |
| 13 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 14 | 0.84% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 15 | 0.82% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 16 | 0.82% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 17 | 0.75% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 18 | 0.65% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 19 | 0.65% | `dev.planeta9091.centities.CeHooks.checkThreadE$(Object, Entity, String) line: 14677` |
| 20 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 21 | 0.56% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 22 | 0.51% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 23 | 0.50% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7883` |
| 24 | 0.49% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 25 | 0.49% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17677` |
| 26 | 0.46% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 27 | 0.46% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9276` |
| 28 | 0.46% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.42% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6664` |
| 30 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |

GC pauses: 0, total 0 ms

