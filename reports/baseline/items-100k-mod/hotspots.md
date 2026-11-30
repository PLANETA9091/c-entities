# JVM hotspots (JFR ExecutionSample)

Samples: 5030

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 6.06% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11630` |
| 2 | 4.71% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadWrite.set(VarHandle, Object, Object) line: 148` |
| 3 | 4.04% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10289` |
| 4 | 3.80% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 2.88% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11634` |
| 6 | 2.47% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.get(VarHandle, Object) line: 92` |
| 7 | 2.25% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9999` |
| 8 | 1.85% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16174` |
| 9 | 1.65% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6899` |
| 11 | 1.35% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 12 | 1.31% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1470` |
| 13 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 14 | 1.23% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7396` |
| 15 | 1.09% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11635` |
| 16 | 1.01% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 164` |
| 17 | 0.95% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup$ArrayIterable$ArrayIterator.next() line: 161` |
| 18 | 0.76% | `java.lang.invoke.VarHandleInts$FieldInstanceReadOnly.get(VarHandle, Object) line: 90` |
| 19 | 0.70% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17821` |
| 20 | 0.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9989` |
| 21 | 0.58% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3843` |
| 22 | 0.52% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 23 | 0.52% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17807` |
| 24 | 0.44% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 6924` |
| 25 | 0.44% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1460` |
| 26 | 0.42% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3838` |
| 27 | 0.38% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7405` |
| 28 | 0.36% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 29 | 0.36% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7018` |
| 30 | 0.34% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17809` |
| 31 | 0.32% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 32 | 0.32% | `java.util.ArrayList$Itr.next() line: 1058` |
| 33 | 0.32% | `net.minecraft.world.entity.Entity.setPosRaw(double, double, double, boolean) line: 5186` |
| 34 | 0.30% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 35 | 0.30% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9981` |
| 36 | 0.30% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7131` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1658` |
| 38 | 0.28% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9706` |
| 39 | 0.28% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11661` |
| 40 | 0.26% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17817` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11619` |
| 42 | 0.22% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 43 | 0.22% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 44 | 0.22% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 45 | 0.22% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 46 | 0.22% | `net.minecraft.world.level.chunk.PalettedContainer.get(int) line: 236` |
| 47 | 0.22% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 7408` |
| 48 | 0.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9829` |
| 49 | 0.20% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 50 | 0.20% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7874` |
| 51 | 0.20% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17624` |
| 52 | 0.20% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3839` |
| 53 | 0.20% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11632` |
| 54 | 0.18% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |
| 55 | 0.18% | `java.util.Objects.equals(Object, Object) line: 62` |
| 56 | 0.18% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.getNode(long) line: 248` |
| 57 | 0.18% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 58 | 0.18% | `java.lang.invoke.VarHandleReferences$FieldInstanceReadOnly.getVolatile(VarHandle, Object) line: 99` |
| 59 | 0.18% | `dev.planeta9091.centities.CeHooks.vec3Cached(int, double, double, double) line: 3848` |
| 60 | 0.18% | `java.lang.Double.isFinite(double) line: 1023` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 11.89% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 2 | 9.62% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 3 | 3.80% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 4 | 3.70% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9999` |
| 5 | 2.86% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 6 | 2.11% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 11639` |
| 7 | 1.99% | `net.minecraft.world.level.NaturalSpawner.createState(int, ServerLevel, NaturalSpawner$ChunkGetter, LocalMobCapCalculator, boolean)` |
| 8 | 1.97% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 9 | 1.97% | `dev.planeta9091.centities.CeHooks.spawnerCreateState$(int, Object, Object, Object, boolean) line: 16166` |
| 10 | 1.87% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 7131` |
| 11 | 1.79% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1470` |
| 12 | 1.65% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA() line: 880` |
| 13 | 1.59% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 6899` |
| 14 | 1.45% | `dev.planeta9091.centities.CeHooks.quietFuseDelta(ItemEntity, int) line: 1464` |
| 15 | 1.41% | `dev.planeta9091.centities.CeHooks.itemDispatchWalk(ItemEntity, int) line: 6885` |
| 16 | 1.37% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 0.91% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 9989` |
| 18 | 0.80% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 7874` |
| 19 | 0.60% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 10141` |
| 20 | 0.56% | `net.minecraft.world.entity.Entity.setPos(double, double, double) line: 832` |
| 21 | 0.52% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 22 | 0.50% | `ca.spottedleaf.moonrise.patches.starlight.light.SkyStarLightEngine.lightChunk(LightChunkGetter, ChunkAccess, boolean) line: 551` |
| 23 | 0.48% | `io.papermc.paperclip.Util.readBytes(Path) line: 30` |
| 24 | 0.44% | `ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable.get(long) line: 264` |
| 25 | 0.40% | `java.math.BigInteger.modPow(BigInteger, BigInteger) line: 2924` |
| 26 | 0.38% | `com.sun.crypto.provider.GHASH.update(byte[], int, int) line: 180` |
| 27 | 0.38% | `sun.security.provider.DigestBase.implCompressMultiBlock(byte[], int, int) line: 143` |
| 28 | 0.38% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1354` |
| 29 | 0.36% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 30 | 0.30% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 17747` |

GC pauses: 0, total 0 ms

