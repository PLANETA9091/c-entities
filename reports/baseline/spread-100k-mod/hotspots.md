# JVM hotspots (JFR ExecutionSample)

Samples: 9566

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.50% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13464` |
| 2 | 3.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11695` |
| 3 | 3.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.77% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23593` |
| 5 | 2.68% | `org.spigotmc.WatchdogThread.run() line: 72` |
| 6 | 2.30% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21659` |
| 7 | 2.24% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 8 | 2.16% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 9 | 2.10% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8354` |
| 10 | 2.08% | `org.spigotmc.WatchdogThread.run() line: 69` |
| 11 | 1.87% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21828` |
| 12 | 1.81% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 13 | 1.66% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.52% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 15 | 1.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11384` |
| 16 | 1.08% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12395` |
| 17 | 0.77% | `dev.planeta9091.centities.CeHooks.spServeEntity$(ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap, Entity) line: 19578` |
| 18 | 0.66% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 19 | 0.65% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 4989` |
| 20 | 0.64% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13535` |
| 21 | 0.55% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13542` |
| 22 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 23 | 0.50% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 24 | 0.49% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 25 | 0.49% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 26 | 0.46% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 27 | 0.46% | `net.minecraft.server.level.ServerEntity.sendDirtyEntityData() line: 496` |
| 28 | 0.46% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 29 | 0.45% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 30 | 0.45% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 31 | 0.43% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 32 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 33 | 0.42% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 156` |
| 34 | 0.42% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 35 | 0.39% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 36 | 0.38% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 21652` |
| 37 | 0.36% | `ca.spottedleaf.moonrise.patches.fast_palette.FastHashMapPalette.getEntry(Object) line: 88` |
| 38 | 0.29% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 39 | 0.28% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 40 | 0.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21845` |
| 41 | 0.27% | `sun.misc.Unsafe.putInt(Object, long, int) line: 210` |
| 42 | 0.27% | `dev.planeta9091.centities.CeHooks.probeBox(Entity, AABB) line: 3865` |
| 43 | 0.25% | `net.minecraft.world.entity.Entity.getPassengers() line: 4812` |
| 44 | 0.25% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 45 | 0.25% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 46 | 0.23% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10554` |
| 47 | 0.23% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 20570` |
| 48 | 0.22% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 49 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4473` |
| 50 | 0.22% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17320` |
| 51 | 0.22% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 21592` |
| 52 | 0.21% | `java.util.ArrayList$Itr.next() line: 1058` |
| 53 | 0.21% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11107` |
| 54 | 0.20% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 55 | 0.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 56 | 0.19% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 57 | 0.19% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 58 | 0.19% | `net.minecraft.world.entity.ai.attributes.AttributeMap.getAttributesToSync() line: 34` |
| 59 | 0.18% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 60 | 0.18% | `net.minecraft.util.StaticCache2D.get(int, int) line: 49` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 7.37% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 6.45% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.12% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 21568` |
| 4 | 3.03% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 5 | 2.48% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8077` |
| 6 | 2.43% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 23048` |
| 7 | 2.29% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 8 | 2.24% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 9 | 1.90% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18830` |
| 10 | 1.86% | `dev.planeta9091.centities.CeHooks.nativeMobBoundary(Level) line: 17225` |
| 11 | 1.65% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 12 | 1.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11401` |
| 13 | 1.18% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 14 | 1.09% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 15 | 1.07% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 21838` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.rosterWalk$(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean, boolean, PotentialCalculator, Object2IntOpenHashMap) line: 19543` |
| 17 | 0.71% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11390` |
| 18 | 0.71% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 19 | 0.70% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 20 | 0.66% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 21 | 0.62% | `net.minecraft.world.entity.LivingEntity.getBukkitEntity() line: 157` |
| 22 | 0.55% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 23 | 0.55% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 24 | 0.54% | `it.unimi.dsi.fastutil.objects.ReferenceCollections$UnmodifiableCollection.contains(Object) line: 344` |
| 25 | 0.54% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 26 | 0.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 27 | 0.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10638` |
| 28 | 0.48% | `net.minecraft.world.entity.Entity.setBoundingBox(AABB)` |
| 29 | 0.45% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable$TableEntry.getValueVolatile() line: 1812` |
| 30 | 0.45% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10538` |

GC pauses: 0, total 0 ms

