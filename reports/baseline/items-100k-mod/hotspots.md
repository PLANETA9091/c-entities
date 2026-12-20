# JVM hotspots (JFR ExecutionSample)

Samples: 9735

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 11.95% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22610` |
| 2 | 9.81% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 3 | 8.91% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23235` |
| 4 | 8.00% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 5.91% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 6 | 3.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 13986` |
| 7 | 2.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12217` |
| 8 | 1.88% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 9 | 1.61% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 12917` |
| 10 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22603` |
| 11 | 1.35% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.20% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 13 | 1.08% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8832` |
| 14 | 0.97% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 15 | 0.93% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11032` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object) line: 21459` |
| 17 | 0.81% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 18 | 0.78% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 19 | 0.54% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23266` |
| 20 | 0.53% | `java.util.ArrayList$Itr.next() line: 1058` |
| 21 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 22 | 0.45% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19770` |
| 23 | 0.44% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 24 | 0.39% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 25 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 26 | 0.37% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19727` |
| 27 | 0.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 28 | 0.31% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 29 | 0.31% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11899` |
| 31 | 0.29% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 32 | 0.28% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 33 | 0.28% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23254` |
| 34 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 35 | 0.26% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 36 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add(Object) line: 367` |
| 37 | 0.26% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23188` |
| 38 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24765` |
| 39 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4945` |
| 40 | 0.22% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4949` |
| 41 | 0.22% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11039` |
| 42 | 0.21% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object) line: 21267` |
| 43 | 0.20% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 44 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 45 | 0.18% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22711` |
| 46 | 0.18% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22540` |
| 47 | 0.18% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 15731` |
| 48 | 0.18% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 49 | 0.17% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 22506` |
| 50 | 0.17% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 51 | 0.16% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 52 | 0.16% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 53 | 0.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 54 | 0.16% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 55 | 0.15% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 56 | 0.15% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 8844` |
| 57 | 0.15% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19679` |
| 58 | 0.14% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23252` |
| 59 | 0.14% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 60 | 0.14% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.09% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 22457` |
| 2 | 10.37% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24956` |
| 3 | 8.67% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19719` |
| 4 | 8.00% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.91% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 6 | 4.28% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 3.35% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 2.05% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.82% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 10 | 1.45% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 11 | 1.42% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11016` |
| 12 | 1.38% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8555` |
| 13 | 1.38% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23236` |
| 14 | 1.26% | `dev.planeta9091.centities.CeHooks.tskRangeVerdict(Object, Object, Object, double, double, double, double) line: 19771` |
| 15 | 0.91% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22633` |
| 16 | 0.91% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 0.85% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 18 | 0.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11905` |
| 19 | 0.74% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 20 | 0.70% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 21 | 0.66% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 22 | 0.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 24765` |
| 23 | 0.58% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11916` |
| 24 | 0.56% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22641` |
| 25 | 0.53% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 26 | 0.51% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 22627` |
| 27 | 0.50% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 28 | 0.47% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 19727` |
| 29 | 0.43% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 23257` |
| 30 | 0.41% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |

GC pauses: 0, total 0 ms

