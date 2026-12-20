# JVM hotspots (JFR ExecutionSample)

Samples: 9675

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.18% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 2 | 3.68% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 3 | 3.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.68% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 5 | 2.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 6 | 2.03% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 25501` |
| 7 | 1.70% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 1.68% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 1.57% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 10 | 1.57% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 11 | 1.49% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8318` |
| 12 | 1.43% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 13 | 1.20% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 14 | 1.14% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24765` |
| 15 | 1.12% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 16 | 1.06% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 17 | 0.97% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 18 | 0.93% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 19 | 0.80% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 20 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 21 | 0.74% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 22 | 0.67% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 23 | 0.61% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 24 | 0.60% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.60% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 26 | 0.59% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 27 | 0.56% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21280` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21267` |
| 29 | 0.54% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.48% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 31 | 0.44% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 32 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 33 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 34 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 35 | 0.41% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11032` |
| 36 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 37 | 0.39% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 38 | 0.38% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23266` |
| 39 | 0.35% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 40 | 0.35% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 20467` |
| 41 | 0.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13832` |
| 42 | 0.33% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18268` |
| 43 | 0.32% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 44 | 0.32% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8841` |
| 45 | 0.31% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 46 | 0.31% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14064` |
| 47 | 0.31% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 4297` |
| 48 | 0.31% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 49 | 0.31% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 50 | 0.30% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 51 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 52 | 0.29% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4945` |
| 53 | 0.28% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 54 | 0.28% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 55 | 0.28% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11027` |
| 56 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 57 | 0.27% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14060` |
| 58 | 0.26% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18209` |
| 59 | 0.25% | `net.minecraft.world.entity.LivingEntity.getAttributes() line: 2830` |
| 60 | 0.25% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.84% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.33% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 3 | 5.42% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.48% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 1.91% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24956` |
| 6 | 1.81% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 7 | 1.79% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 8 | 1.70% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 10 | 1.49% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 8304` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8555` |
| 12 | 1.31% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 13 | 1.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 18114` |
| 14 | 1.18% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 15 | 1.10% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 16 | 0.98% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 17 | 0.93% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22633` |
| 18 | 0.87% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11016` |
| 19 | 0.83% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 20 | 0.81% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.81% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 22 | 0.79% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 23 | 0.74% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11116` |
| 24 | 0.72% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 495` |
| 25 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 26 | 0.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 27 | 0.65% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11916` |
| 29 | 0.54% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9369` |
| 30 | 0.52% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8318` |

GC pauses: 0, total 0 ms

