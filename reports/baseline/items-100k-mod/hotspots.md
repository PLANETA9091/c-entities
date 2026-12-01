# JVM hotspots (JFR ExecutionSample)

Samples: 3000

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 5.40% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11666` |
| 2 | 4.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 3 | 4.77% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10319` |
| 4 | 3.27% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 5 | 2.97% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11667` |
| 6 | 2.93% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11662` |
| 7 | 2.20% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10013` |
| 8 | 2.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 9 | 1.20% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 10 | 1.13% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7414` |
| 11 | 1.13% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17946` |
| 12 | 1.10% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11681` |
| 13 | 1.07% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.07% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16313` |
| 15 | 1.00% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.93% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10500` |
| 17 | 0.87% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 18 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 19 | 0.83% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 20 | 0.73% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 21 | 0.67% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11669` |
| 22 | 0.63% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3852` |
| 23 | 0.60% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6933` |
| 24 | 0.60% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 25 | 0.57% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3848` |
| 26 | 0.53% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11664` |
| 27 | 0.50% | `java.lang.ThreadLocal.get() line: 171` |
| 28 | 0.47% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 29 | 0.43% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 30 | 0.43% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 31 | 0.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9869` |
| 32 | 0.40% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7027` |
| 33 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 18285` |
| 34 | 0.40% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 35 | 0.33% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 36 | 0.33% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 37 | 0.33% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 38 | 0.33% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 39 | 0.33% | `net.minecraft.world.entity.Entity.setOldPos(Vec3) line: 2409` |
| 40 | 0.33% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 41 | 0.33% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9900` |
| 42 | 0.33% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3847` |
| 43 | 0.33% | `net.minecraft.nbt.CompoundTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 57` |
| 44 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.30% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 46 | 0.30% | `java.util.ArrayList$Itr.next() line: 1058` |
| 47 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9736` |
| 48 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9759` |
| 49 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17948` |
| 50 | 0.30% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 51 | 0.27% | `java.lang.invoke.VarHandleReferences$Array.getAcquire(VarHandle, Object, int) line: 637` |
| 52 | 0.27% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 53 | 0.27% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3857` |
| 54 | 0.27% | `java.lang.Double.isFinite(double) line: 1023` |
| 55 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17960` |
| 56 | 0.27% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17956` |
| 57 | 0.23% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 58 | 0.23% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 59 | 0.23% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 60 | 0.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7417` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 14.87% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 11.40% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 4.80% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.53% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7140` |
| 5 | 2.83% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.10% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 7 | 1.80% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6908` |
| 8 | 1.73% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 1.37% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 10 | 1.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10019` |
| 11 | 1.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 12 | 1.10% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 13 | 1.00% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 14 | 0.90% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16305` |
| 15 | 0.87% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11671` |
| 16 | 0.83% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 17 | 0.83% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10030` |
| 18 | 0.67% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 19 | 0.67% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1472` |
| 20 | 0.60% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6894` |
| 21 | 0.50% | `dev.planeta9091.centities.CeHooks.checkThreadE$(Object, Entity, String) line: 14677` |
| 22 | 0.47% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 23 | 0.47% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 24 | 0.40% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 25 | 0.40% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17886` |
| 26 | 0.37% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 27 | 0.33% | `net.minecraft.server.level.ServerLevel.tickChunk(LevelChunk, int) line: 1028` |
| 28 | 0.33% | `net.minecraft.world.entity.Entity.setOldPos() line: 2401` |
| 29 | 0.33% | `net.minecraft.nbt.ListTag.moonrise$writeWithoutId(AbstractBufferOutputStream, boolean) line: 74` |
| 30 | 0.30% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |

GC pauses: 0, total 0 ms

