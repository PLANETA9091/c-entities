# JVM hotspots (JFR ExecutionSample)

Samples: 11713

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 17.91% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23770` |
| 3 | 7.40% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.99% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.17% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.56% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26066` |
| 7 | 2.42% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14684` |
| 8 | 1.84% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 9 | 1.83% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25418` |
| 10 | 1.82% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 11 | 1.67% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 12 | 1.40% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12533` |
| 13 | 1.31% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 14 | 1.22% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 15 | 0.97% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 16 | 0.96% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.85% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9057` |
| 18 | 0.84% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 19 | 0.67% | `java.util.ArrayList$Itr.next() line: 1058` |
| 20 | 0.65% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23809` |
| 21 | 0.55% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 22 | 0.53% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 23 | 0.42% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25090` |
| 24 | 0.42% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26059` |
| 25 | 0.39% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 26 | 0.39% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 27 | 0.38% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 28 | 0.36% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11257` |
| 29 | 0.34% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24965` |
| 30 | 0.33% | `dev.planeta9091.centities.CeHooks.semKnockTe(Object) line: 13334` |
| 31 | 0.32% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16429` |
| 32 | 0.32% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26083` |
| 33 | 0.31% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 34 | 0.31% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26081` |
| 35 | 0.30% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26137` |
| 36 | 0.29% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23807` |
| 37 | 0.29% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26079` |
| 38 | 0.27% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 179` |
| 39 | 0.26% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23775` |
| 40 | 0.24% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23772` |
| 41 | 0.24% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25490` |
| 42 | 0.24% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27171` |
| 43 | 0.23% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9591` |
| 44 | 0.22% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16428` |
| 45 | 0.22% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25281` |
| 46 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 22184` |
| 47 | 0.20% | `dev.planeta9091.centities.CeHooks.trackerFastExit(Entity, Object, int) line: 22422` |
| 48 | 0.19% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11264` |
| 49 | 0.18% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 50 | 0.18% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24834` |
| 51 | 0.18% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 52 | 0.17% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26174` |
| 53 | 0.17% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 180` |
| 54 | 0.16% | `net.minecraft.world.entity.UpdateInterval$2.test(int) line: 24` |
| 55 | 0.15% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23786` |
| 56 | 0.15% | `io.papermc.paper.entity.activation.ActivationRange.activateEntity(Entity) line: 184` |
| 57 | 0.15% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25197` |
| 58 | 0.15% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9066` |
| 59 | 0.15% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 23639` |
| 60 | 0.14% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 281` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.00% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23568` |
| 2 | 8.21% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26065` |
| 3 | 6.90% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 4 | 5.99% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.08% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23882` |
| 6 | 4.14% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24934` |
| 7 | 3.96% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10535` |
| 8 | 2.74% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 2.65% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27362` |
| 10 | 2.22% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20470` |
| 11 | 2.05% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 12 | 1.97% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26172` |
| 13 | 1.83% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24864` |
| 14 | 1.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23795` |
| 15 | 1.37% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26215` |
| 16 | 1.21% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 17 | 1.17% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 18 | 1.11% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8780` |
| 19 | 1.06% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26185` |
| 20 | 0.97% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24926` |
| 21 | 0.96% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 22 | 0.85% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23914` |
| 23 | 0.82% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 24 | 0.74% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11241` |
| 25 | 0.67% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 163` |
| 26 | 0.65% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 27 | 0.62% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 28 | 0.60% | `io.papermc.paper.entity.activation.ActivationRange.activateEntities(Level) line: 168` |
| 29 | 0.58% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |
| 30 | 0.55% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25490` |

GC pauses: 0, total 0 ms

