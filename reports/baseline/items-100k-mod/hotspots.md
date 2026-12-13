# JVM hotspots (JFR ExecutionSample)

Samples: 8153

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 15.71% | `java.util.HashMap.getNode(Object) line: 586` |
| 2 | 14.22% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19852` |
| 3 | 11.60% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 7.36% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 3.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12415` |
| 6 | 3.12% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10859` |
| 7 | 1.74% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 8 | 1.35% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11548` |
| 9 | 1.28% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1810` |
| 10 | 1.14% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7682` |
| 11 | 1.04% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1430` |
| 12 | 1.01% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 13 | 1.01% | `java.util.ArrayList$Itr.next() line: 1058` |
| 14 | 0.67% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 15 | 0.49% | `net.minecraft.world.entity.Entity.getUUID() line: 4506` |
| 16 | 0.49% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9718` |
| 17 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 18 | 0.44% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 19 | 0.43% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1288` |
| 20 | 0.43% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 21 | 0.42% | `net.minecraft.world.entity.Entity.getZ() line: 5140` |
| 22 | 0.42% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 23 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 24 | 0.37% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 25 | 0.34% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 26 | 0.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1290` |
| 27 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19596` |
| 28 | 0.23% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4114` |
| 29 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10548` |
| 30 | 0.21% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 31 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19752` |
| 32 | 0.18% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 33 | 0.18% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10554` |
| 34 | 0.18% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 35 | 0.17% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19731` |
| 36 | 0.17% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 37 | 0.17% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9725` |
| 38 | 0.16% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 39 | 0.15% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 40 | 0.15% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 41 | 0.15% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10271` |
| 42 | 0.15% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 4110` |
| 43 | 0.15% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7691` |
| 44 | 0.15% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 45 | 0.15% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 162` |
| 46 | 0.13% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 47 | 0.13% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 48 | 0.13% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 49 | 0.13% | `ca.spottedleaf.moonrise.patches.starlight.light.SWMRNibbleArray.getUpdating(int) line: 393` |
| 50 | 0.13% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 51 | 0.13% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 52 | 0.13% | `net.minecraft.world.level.Level.paperConfig() line: 169` |
| 53 | 0.12% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 54 | 0.12% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 55 | 0.12% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 56 | 0.12% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 57 | 0.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19598` |
| 58 | 0.12% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1292` |
| 59 | 0.12% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 427` |
| 60 | 0.12% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19614` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 15.70% | `java.util.HashMap.containsKey(Object) line: 603` |
| 2 | 15.54% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 3 | 10.19% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19739` |
| 4 | 7.36% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 4.62% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 6 | 3.63% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 7 | 1.73% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 8 | 1.61% | `net.minecraft.server.level.ServerEntity.sendChanges()` |
| 9 | 1.40% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1446` |
| 10 | 1.39% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7405` |
| 11 | 1.35% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19853` |
| 12 | 1.32% | `net.minecraft.server.level.ChunkMap$TrackedEntity.moonrise$tick(NearbyPlayers$TrackedChunk) line: 1296` |
| 13 | 1.05% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 14 | 1.01% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 15 | 0.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 16 | 0.82% | `dev.planeta9091.centities.CeHooks.trackerDispatch(ServerEntity) line: 11498` |
| 17 | 0.82% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9702` |
| 18 | 0.81% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 19 | 0.63% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10565` |
| 20 | 0.61% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10554` |
| 21 | 0.50% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19862` |
| 22 | 0.48% | `org.bukkit.craftbukkit.entity.CraftEntity.getUniqueId() line: 614` |
| 23 | 0.45% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 24 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1414` |
| 25 | 0.39% | `net.minecraft.server.level.ServerEntity.sendChanges() line: 200` |
| 26 | 0.38% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9732` |
| 27 | 0.33% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9727` |
| 28 | 0.31% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 7168` |
| 29 | 0.31% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 30 | 0.28% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |

GC pauses: 0, total 0 ms

