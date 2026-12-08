# JVM hotspots (JFR ExecutionSample)

Samples: 3548

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 8.23% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12167` |
| 2 | 5.38% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10625` |
| 3 | 5.27% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 4 | 2.68% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7461` |
| 5 | 2.68% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10314` |
| 6 | 1.80% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 7 | 1.72% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 8 | 1.66% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19153` |
| 9 | 1.55% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9479` |
| 10 | 1.24% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9484` |
| 11 | 1.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 12 | 1.16% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16960` |
| 13 | 1.07% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 0.99% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 0.93% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 16 | 0.82% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 17 | 0.79% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10806` |
| 18 | 0.79% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 19 | 0.76% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 20 | 0.70% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 12013` |
| 21 | 0.68% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 22 | 0.62% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9491` |
| 23 | 0.54% | `ca.spottedleaf.moonrise.patches.collisions.CollisionUtil$MergedVoxelCoordinateList.merge(double[], double, double[], double, boolean, boolean) line: 1496` |
| 24 | 0.54% | `java.util.ArrayList$Itr.next() line: 1058` |
| 25 | 0.51% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19171` |
| 26 | 0.51% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7066` |
| 27 | 0.48% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 28 | 0.48% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7473` |
| 29 | 0.45% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3887` |
| 30 | 0.42% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7470` |
| 31 | 0.42% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 32 | 0.39% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 19692` |
| 33 | 0.37% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 34 | 0.37% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 35 | 0.37% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3886` |
| 36 | 0.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10170` |
| 37 | 0.34% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 38 | 0.34% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3891` |
| 39 | 0.31% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 40 | 0.31% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10037` |
| 41 | 0.28% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 42 | 0.28% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7075` |
| 43 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10809` |
| 44 | 0.28% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 45 | 0.25% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3896` |
| 46 | 0.25% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1659` |
| 47 | 0.23% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 48 | 0.23% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 49 | 0.23% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 50 | 0.23% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 51 | 0.23% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 52 | 0.23% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10201` |
| 53 | 0.23% | `org.bukkit.craftbukkit.entity.CraftEntity.isValid() line: 510` |
| 54 | 0.20% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 55 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3890` |
| 56 | 0.20% | `java.lang.Double.isFinite(double) line: 1023` |
| 57 | 0.20% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 58 | 0.17% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 59 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 714` |
| 60 | 0.17% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.49% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 2 | 9.64% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 3 | 5.27% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.66% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7184` |
| 5 | 3.66% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 9468` |
| 6 | 3.38% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 7 | 1.61% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16952` |
| 8 | 1.52% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 1.32% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10320` |
| 10 | 1.27% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6947` |
| 11 | 1.21% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 12 | 1.21% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 13 | 1.13% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10331` |
| 14 | 1.01% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 15 | 0.99% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 16 | 0.70% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9493` |
| 17 | 0.68% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6933` |
| 18 | 0.62% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 19 | 0.59% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 20 | 0.59% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.59% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 9498` |
| 22 | 0.56% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 23 | 0.54% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 24 | 0.45% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 25 | 0.42% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThreadFor(Entity) line: 170` |
| 26 | 0.42% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7972` |
| 27 | 0.42% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 28 | 0.37% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 29 | 0.34% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 30 | 0.34% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

GC pauses: 0, total 0 ms

