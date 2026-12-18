# JVM hotspots (JFR ExecutionSample)

Samples: 9685

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.03% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12818` |
| 2 | 3.59% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11262` |
| 3 | 3.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21767` |
| 4 | 3.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.82% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.77% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 7 | 2.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20952` |
| 8 | 2.30% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 9 | 2.27% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 2.10% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 11 | 1.62% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8021` |
| 12 | 1.61% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.23% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7342` |
| 14 | 1.08% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.02% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10951` |
| 16 | 1.00% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11951` |
| 17 | 0.80% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 18797` |
| 18 | 0.73% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7228` |
| 19 | 0.72% | `net.minecraft.server.level.ServerLevel.lambda$tick$0(TickRateManager, ProfilerFiller, Entity) line: 914` |
| 20 | 0.62% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 21 | 0.57% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 22 | 0.53% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 23 | 0.47% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 24 | 0.47% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 25 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 26 | 0.45% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 27 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.43% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7236` |
| 29 | 0.38% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 30 | 0.38% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 31 | 0.36% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 32 | 0.34% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 33 | 0.32% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 34 | 0.32% | `java.util.ArrayList$Itr.next() line: 1058` |
| 35 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 36 | 0.31% | `ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager.getChunkHolder(int, int) line: 930` |
| 37 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 38 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 39 | 0.28% | `java.util.Collections$UnmodifiableCollection$1.<init>(Collections$UnmodifiableCollection) line: 1077` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3656` |
| 41 | 0.27% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 42 | 0.26% | `net.minecraft.world.entity.Entity.isRemoved() line: 5334` |
| 43 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 44 | 0.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10957` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16597` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10121` |
| 47 | 0.25% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 48 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21057` |
| 49 | 0.24% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 50 | 0.21% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 51 | 0.21% | `java.lang.Class.cast(Object) line: 3491` |
| 52 | 0.21% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 53 | 0.20% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 54 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10674` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20979` |
| 56 | 0.19% | `net.minecraft.world.entity.Entity.getSharedFlag(int)` |
| 57 | 0.18% | `ca.spottedleaf.moonrise.patches.starlight.light.StarLightEngine.performLightIncrease(LightChunkGetter) line: 1155` |
| 58 | 0.18% | `dev.planeta9091.centities.CeHooks.batchUpsert(int, int, Entity, AABB, boolean, int) line: 3852` |
| 59 | 0.18% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 60 | 0.18% | `dev.planeta9091.centities.CeHooks.standMirror(ArmorStand) line: 7356` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 8.55% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 7.11% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 5.99% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 4 | 2.77% | `dev.planeta9091.centities.CeHooks.itemDispatch(Entity) line: 7465` |
| 5 | 2.77% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 6 | 2.34% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 7 | 2.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21082` |
| 8 | 2.00% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18086` |
| 9 | 1.89% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7744` |
| 10 | 1.65% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 16502` |
| 11 | 1.12% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 12 | 1.05% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 13 | 0.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10968` |
| 14 | 0.83% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 18762` |
| 15 | 0.78% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12848` |
| 16 | 0.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21206` |
| 17 | 0.72% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 18 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.66% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10205` |
| 21 | 0.53% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7507` |
| 22 | 0.52% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 23 | 0.52% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10105` |
| 24 | 0.50% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 25 | 0.49% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 26 | 0.47% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10957` |
| 27 | 0.43% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 28 | 0.43% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 231` |
| 29 | 0.42% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 30 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |

GC pauses: 0, total 0 ms

