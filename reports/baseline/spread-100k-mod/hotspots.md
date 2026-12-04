# JVM hotspots (JFR ExecutionSample)

Samples: 7182

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11672` |
| 2 | 6.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10329` |
| 4 | 3.62% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 5 | 2.05% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.02% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17855` |
| 7 | 1.96% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 8 | 1.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10018` |
| 9 | 1.88% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 10 | 1.82% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16483` |
| 11 | 1.57% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17821` |
| 12 | 1.35% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7410` |
| 13 | 1.31% | `net.minecraft.world.entity.Entity.getType() line: 633` |
| 14 | 1.16% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6662` |
| 15 | 1.00% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.96% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 17 | 0.93% | `net.minecraft.world.entity.LivingEntity.updateDirtyEffects() line: 996` |
| 18 | 0.92% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 19 | 0.92% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11676` |
| 20 | 0.84% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11734` |
| 21 | 0.75% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.70% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 23 | 0.68% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7419` |
| 25 | 0.58% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11677` |
| 26 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.56% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15087` |
| 28 | 0.52% | `java.util.HashMap.getNode(Object) line: 586` |
| 29 | 0.52% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11703` |
| 30 | 0.52% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 31 | 0.47% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6673` |
| 32 | 0.47% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17839` |
| 33 | 0.46% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 34 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 35 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 36 | 0.43% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 15146` |
| 37 | 0.38% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 38 | 0.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10510` |
| 39 | 0.38% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11549` |
| 40 | 0.35% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.processTicketUpdates() line: 1518` |
| 41 | 0.33% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1465` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11691` |
| 43 | 0.29% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 44 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 45 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 46 | 0.26% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 47 | 0.26% | `net.minecraft.world.entity.Mob.getLeashData() line: 1487` |
| 48 | 0.26% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1467` |
| 49 | 0.26% | `dev.planeta9091.centities.CeHooks.standCheckActive(ArmorStand) line: 6572` |
| 50 | 0.25% | `net.minecraft.world.entity.Entity.getVehicle() line: 4939` |
| 51 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9764` |
| 52 | 0.24% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 53 | 0.24% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 54 | 0.24% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 55 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 56 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9905` |
| 57 | 0.24% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9874` |
| 58 | 0.21% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 59 | 0.21% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11548` |
| 60 | 0.19% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 13.95% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 8.88% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18131` |
| 4 | 3.40% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 17828` |
| 5 | 3.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6666` |
| 6 | 2.30% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 7 | 2.16% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 14992` |
| 8 | 2.10% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7145` |
| 9 | 1.98% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 6871` |
| 10 | 1.87% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16491` |
| 11 | 1.32% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16500` |
| 12 | 1.17% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9281` |
| 13 | 0.96% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 14 | 0.93% | `net.minecraft.world.entity.LivingEntity.updateDataBeforeSync() line: 939` |
| 15 | 0.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 16 | 0.82% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6669` |
| 18 | 0.79% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 19 | 0.79% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 20 | 0.78% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 6672` |
| 21 | 0.75% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7888` |
| 22 | 0.74% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 23 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 24 | 0.68% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 25 | 0.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10024` |
| 26 | 0.67% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 27 | 0.65% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 28 | 0.58% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.56% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 30 | 0.54% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |

GC pauses: 0, total 0 ms

