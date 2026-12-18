# JVM hotspots (JFR ExecutionSample)

Samples: 8418

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 15.34% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 11.17% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 3 | 10.91% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21102` |
| 4 | 7.20% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.54% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12744` |
| 6 | 2.16% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 7 | 1.94% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.75% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 11188` |
| 9 | 1.16% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 10 | 1.13% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11877` |
| 11 | 0.95% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7947` |
| 12 | 0.86% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 13 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 14 | 0.82% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 15 | 0.81% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 16 | 0.64% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21001` |
| 17 | 0.57% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 18 | 0.56% | `java.util.ArrayList$Itr.next() line: 1058` |
| 19 | 0.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 20 | 0.50% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10054` |
| 21 | 0.45% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11866` |
| 22 | 0.43% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 14412` |
| 23 | 0.42% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20980` |
| 24 | 0.40% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 25 | 0.38% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4251` |
| 26 | 0.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10877` |
| 27 | 0.36% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 28 | 0.36% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11878` |
| 29 | 0.36% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 30 | 0.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 31 | 0.34% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10883` |
| 32 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 33 | 0.30% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 34 | 0.30% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10042` |
| 35 | 0.29% | `io.netty.channel.ChannelOutboundBuffer.addFlush() line: 159` |
| 36 | 0.27% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 37 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4250` |
| 38 | 0.26% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18021` |
| 39 | 0.26% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 40 | 0.24% | `dev.planeta9091.centities.CeHooks.edGetMirror(SynchedEntityData, EntityDataAccessor) line: 612` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4255` |
| 42 | 0.24% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7552` |
| 43 | 0.23% | `dev.planeta9091.centities.CeHooks.ttlCachedPath(Entity, int, boolean) line: 19978` |
| 44 | 0.21% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 45 | 0.21% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7956` |
| 46 | 0.20% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 47 | 0.20% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7433` |
| 48 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 49 | 0.19% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4260` |
| 50 | 0.19% | `org.bukkit.craftbukkit.entity.CraftEntity.isVisibleByDefault() line: 780` |
| 51 | 0.18% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 52 | 0.18% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18013` |
| 53 | 0.18% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 54 | 0.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1439` |
| 55 | 0.15% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 56 | 0.15% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 57 | 0.15% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 58 | 0.15% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 443` |
| 59 | 0.14% | `net.minecraft.util.Mth.floor(float) line: 63` |
| 60 | 0.14% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 10047` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.91% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 2 | 10.69% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18012` |
| 3 | 8.04% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 20988` |
| 4 | 7.20% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.55% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 17977` |
| 6 | 3.27% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 7 | 2.95% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 8 | 2.48% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21103` |
| 9 | 2.26% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1431` |
| 10 | 2.11% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 11 | 1.92% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 12 | 1.31% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7670` |
| 13 | 1.13% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 14 | 1.08% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11827` |
| 15 | 1.03% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 10031` |
| 16 | 0.99% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 17 | 0.97% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10883` |
| 18 | 0.94% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 19 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 20 | 0.86% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer)` |
| 21 | 0.82% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10894` |
| 23 | 0.55% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7433` |
| 24 | 0.55% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 25 | 0.53% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 21112` |
| 26 | 0.51% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18022` |
| 27 | 0.50% | `dev.planeta9091.centities.CeHooks.updatePlayerSkip(Object, Object) line: 18013` |
| 28 | 0.45% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices.getEntities(Entity, AABB, List, Predicate) line: 327` |
| 29 | 0.44% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 30 | 0.36% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

GC pauses: 0, total 0 ms

