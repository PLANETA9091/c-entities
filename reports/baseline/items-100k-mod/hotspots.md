# JVM hotspots (JFR ExecutionSample)

Samples: 3010

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.45% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10346` |
| 2 | 4.95% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.12% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11693` |
| 4 | 3.65% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 3.36% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11689` |
| 6 | 2.49% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10035` |
| 7 | 1.96% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11694` |
| 8 | 1.73% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7427` |
| 9 | 1.36% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 10 | 1.16% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11691` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11708` |
| 12 | 1.06% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 13 | 1.06% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18130` |
| 14 | 0.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 15 | 0.90% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10041` |
| 16 | 0.90% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16497` |
| 17 | 0.83% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 18 | 0.76% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11696` |
| 19 | 0.73% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7436` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10527` |
| 21 | 0.70% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 22 | 0.70% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 23 | 0.63% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 24 | 0.63% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 25 | 0.60% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 26 | 0.56% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 27 | 0.53% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 28 | 0.50% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 29 | 0.50% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7032` |
| 30 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3853` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 32 | 0.40% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 33 | 0.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9922` |
| 34 | 0.37% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6938` |
| 35 | 0.33% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 36 | 0.33% | `java.util.zip.ZipFile$Source.getEntryPos(String, boolean, ZipCoder) line: 1879` |
| 37 | 0.33% | `java.util.ArrayList$Itr.next() line: 1058` |
| 38 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 39 | 0.33% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18140` |
| 40 | 0.33% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 41 | 0.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9891` |
| 42 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 43 | 0.30% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 44 | 0.30% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11720` |
| 45 | 0.30% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 46 | 0.30% | `net.minecraft.world.level.chunk.LevelChunkSection.hasFluid() line: 177` |
| 47 | 0.27% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 450` |
| 48 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18469` |
| 49 | 0.27% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10530` |
| 50 | 0.27% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 51 | 0.23% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 52 | 0.23% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 53 | 0.23% | `java.util.HashMap.putVal(int, Object, Object, boolean, boolean) line: 647` |
| 54 | 0.23% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 55 | 0.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11677` |
| 56 | 0.23% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 57 | 0.20% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 58 | 0.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9758` |
| 59 | 0.20% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 60 | 0.20% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.32% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 12.16% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.95% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 2.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7150` |
| 5 | 2.59% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.33% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 7 | 1.86% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 8 | 1.40% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6913` |
| 9 | 1.26% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10041` |
| 10 | 1.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16489` |
| 11 | 1.06% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 12 | 1.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11698` |
| 13 | 1.00% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 14 | 0.96% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 15 | 0.90% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 16 | 0.80% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10052` |
| 18 | 0.70% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6899` |
| 19 | 0.53% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 20 | 0.47% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 21 | 0.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10198` |
| 22 | 0.40% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 23 | 0.40% | `java.util.zip.ZipFile.getEntry(String) line: 294` |
| 24 | 0.40% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 25 | 0.40% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 26 | 0.40% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 27 | 0.33% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 28 | 0.33% | `java.util.HashMap.put(Object, Object) line: 619` |
| 29 | 0.33% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 30 | 0.30% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |

GC pauses: 0, total 0 ms

