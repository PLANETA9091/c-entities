# JVM hotspots (JFR ExecutionSample)

Samples: 8983

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.05% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12533` |
| 2 | 7.84% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 4.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20483` |
| 4 | 3.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 5 | 2.63% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20663` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10977` |
| 7 | 2.37% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 2.12% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 9 | 2.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 10 | 1.20% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7800` |
| 11 | 1.14% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 12 | 1.04% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 13 | 0.99% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 14 | 0.96% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 15 | 0.92% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7046` |
| 17 | 0.76% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7035` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20406` |
| 19 | 0.73% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11158` |
| 20 | 0.71% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 21 | 0.71% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11666` |
| 22 | 0.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.69% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7809` |
| 24 | 0.66% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 25 | 0.66% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 26 | 0.60% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16371` |
| 27 | 0.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10666` |
| 28 | 0.56% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 29 | 0.55% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 30 | 0.50% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 31 | 0.48% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 32 | 0.43% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18437` |
| 33 | 0.42% | `java.util.ArrayList$Itr.next() line: 1058` |
| 34 | 0.39% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 35 | 0.38% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 36 | 0.38% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 37 | 0.37% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 38 | 0.35% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 39 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9836` |
| 40 | 0.32% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 41 | 0.32% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 42 | 0.32% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16312` |
| 43 | 0.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10672` |
| 44 | 0.30% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 45 | 0.28% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 46 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7286` |
| 47 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 48 | 0.27% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 49 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 50 | 0.26% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4229` |
| 51 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20453` |
| 52 | 0.26% | `net.minecraft.world.entity.Mob.isPersistenceRequired() line: 1308` |
| 53 | 0.23% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 54 | 0.23% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 55 | 0.23% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 56 | 0.23% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 57 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10380` |
| 58 | 0.22% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 188` |
| 59 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9831` |
| 60 | 0.20% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17735` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 9.01% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 8.63% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 5.17% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 3.76% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7039` |
| 5 | 3.06% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17726` |
| 6 | 2.53% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 2.09% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7523` |
| 8 | 2.00% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.80% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7244` |
| 10 | 1.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9920` |
| 11 | 1.18% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16217` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20673` |
| 13 | 1.11% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 14 | 1.01% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.01% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17723` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12563` |
| 17 | 0.86% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 898` |
| 18 | 0.82% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 19 | 0.80% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9820` |
| 20 | 0.76% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 21 | 0.71% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 22 | 0.69% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 23 | 0.68% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20549` |
| 24 | 0.67% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20664` |
| 25 | 0.63% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7042` |
| 26 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10672` |
| 27 | 0.56% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 28 | 0.56% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 8324` |
| 29 | 0.55% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20436` |
| 30 | 0.53% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |

GC pauses: 0, total 0 ms

