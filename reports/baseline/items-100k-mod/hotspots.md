# JVM hotspots (JFR ExecutionSample)

Samples: 14282

## Top 60 by self-time (leaf frames)

| # | % | method |
|---:|---:|---|
| 1 | 16.21% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 2 | 8.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23839` |
| 3 | 6.22% | `sun.misc.Unsafe.getDouble(Object, long) line: 409` |
| 4 | 5.73% | `net.minecraft.world.phys.AABB.intersects(double, double, double, double, double, double) line: 235` |
| 5 | 4.47% | `sun.misc.Unsafe.getBoolean(Object, long) line: 253` |
| 6 | 2.83% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26135` |
| 7 | 2.77% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14753` |
| 8 | 2.23% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 9 | 2.13% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25487` |
| 10 | 1.83% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 1.77% | `net.minecraft.world.level.ChunkPos.z() line: 20` |
| 12 | 1.67% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12540` |
| 13 | 1.54% | `net.minecraft.world.entity.Entity.getBoundingBox() line: 4712` |
| 14 | 1.31% | `net.minecraft.world.entity.Entity.getX() line: 5100` |
| 15 | 1.06% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 16 | 0.76% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.contains(Object) line: 446` |
| 17 | 0.74% | `net.minecraft.world.entity.Entity.getEntityData() line: 692` |
| 18 | 0.73% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 19 | 0.68% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11264` |
| 20 | 0.67% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9064` |
| 21 | 0.66% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23878` |
| 22 | 0.49% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23844` |
| 23 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 24 | 0.44% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.remove(Object) line: 430` |
| 25 | 0.43% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25159` |
| 26 | 0.41% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 27 | 0.41% | `it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.isEmpty() line: 477` |
| 28 | 0.39% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26152` |
| 29 | 0.38% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16498` |
| 30 | 0.37% | `dev.planeta9091.centities.CeHooks.semKnockTe(Object) line: 13403` |
| 31 | 0.36% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23876` |
| 32 | 0.35% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26150` |
| 33 | 0.33% | `dev.planeta9091.centities.CeHooks.tcTryResolve(Object) line: 26063` |
| 34 | 0.33% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25034` |
| 35 | 0.33% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26148` |
| 36 | 0.33% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25350` |
| 37 | 0.30% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26128` |
| 38 | 0.29% | `java.util.ArrayList$Itr.next() line: 1058` |
| 39 | 0.27% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23847` |
| 40 | 0.26% | `sun.misc.Unsafe.getByte(Object, long) line: 279` |
| 41 | 0.25% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25005` |
| 42 | 0.25% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26206` |
| 43 | 0.25% | `net.minecraft.world.entity.Entity.getId() line: 651` |
| 44 | 0.22% | `net.minecraft.world.entity.UpdateInterval$2.test(int) line: 24` |
| 45 | 0.21% | `ca.spottedleaf.moonrise.common.misc.NearbyPlayers$TrackedChunk.getPlayers(NearbyPlayers$NearbyMapType) line: 181` |
| 46 | 0.20% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 47 | 0.20% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26219` |
| 48 | 0.20% | `dev.planeta9091.centities.CeHooks.ttlFastPath(Entity, Object, Object, int) line: 22253` |
| 49 | 0.19% | `it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains(long) line: 477` |
| 50 | 0.18% | `net.minecraft.world.phys.Vec3.distanceToSqr(Vec3) line: 138` |
| 51 | 0.18% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23855` |
| 52 | 0.18% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27240` |
| 53 | 0.18% | `dev.planeta9091.centities.CeHooks.canSee$(Object, Entity, Map) line: 16499` |
| 54 | 0.18% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26243` |
| 55 | 0.18% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26147` |
| 56 | 0.17% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25586` |
| 57 | 0.16% | `dev.planeta9091.centities.CeHooks.entId(Entity) line: 9598` |
| 58 | 0.15% | `dev.planeta9091.centities.CeHooks.rvEnq(int, Entity) line: 23766` |
| 59 | 0.15% | `sun.misc.Unsafe.getInt(Object, long) line: 180` |
| 60 | 0.15% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24922` |

## Top 30 callers of hot leaves

| # | % | method |
|---:|---:|---|
| 1 | 12.74% | `dev.planeta9091.centities.CeHooks.lambda$rvEnsure$0(int) line: 23637` |
| 2 | 7.39% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26134` |
| 3 | 5.85% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26204` |
| 4 | 5.73% | `net.minecraft.world.phys.AABB.intersects(AABB) line: 231` |
| 5 | 5.66% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23951` |
| 6 | 4.41% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 25003` |
| 7 | 4.24% | `dev.planeta9091.centities.CeHooks$RefField.getObj(Object) line: 10542` |
| 8 | 3.00% | `net.minecraft.world.level.entity.EntityTickList.forEach(Consumer)` |
| 9 | 2.88% | `dev.planeta9091.centities.CeHooks.newTrackerTick$(Object) line: 27431` |
| 10 | 2.47% | `net.minecraft.world.level.Level.tickBlockEntities()` |
| 11 | 2.12% | `dev.planeta9091.centities.CeHooks.slTranscribe(int, int, Entity, Object, int, int, int) line: 24933` |
| 12 | 1.94% | `dev.planeta9091.centities.CeHooks.updatePlayerSkipInner(Object, Object) line: 20539` |
| 13 | 1.89% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26241` |
| 14 | 1.75% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26284` |
| 15 | 1.53% | `ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices$EntityCollectionBySection.getEntities(Entity, AABB, List, Predicate) line: 546` |
| 16 | 1.25% | `net.minecraft.server.level.ChunkMap$TrackedEntity.updatePlayer(ServerPlayer) line: 1413` |
| 17 | 1.24% | `dev.planeta9091.centities.CeHooks.fullStackQuiet(ItemEntity) line: 1514` |
| 18 | 1.04% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23983` |
| 19 | 1.04% | `dev.planeta9091.centities.CeHooks.quietSweepNative() line: 11248` |
| 20 | 0.96% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23864` |
| 21 | 0.87% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean, int) line: 8787` |
| 22 | 0.81% | `dev.planeta9091.centities.CeHooks.tcWorkerRoute(int, int, Entity, Object, Object) line: 26254` |
| 23 | 0.78% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock() line: 326` |
| 24 | 0.73% | `dev.planeta9091.centities.CeHooks.slTranscribeSe(int, int, Entity, ServerEntity) line: 24995` |
| 25 | 0.67% | `net.minecraft.server.level.ChunkMap.newTrackerTick()` |
| 26 | 0.65% | `org.bukkit.craftbukkit.entity.CraftPlayer.canSee(Entity)` |
| 27 | 0.57% | `dev.planeta9091.centities.CeHooks.slEmit(int, int, Object) line: 25349` |
| 28 | 0.55% | `dev.planeta9091.centities.CeHooks.rvDrainApply() line: 25559` |
| 29 | 0.50% | `dev.planeta9091.centities.CeHooks.rvWorkerLoop(int) line: 23878` |
| 30 | 0.49% | `net.minecraft.server.level.ChunkMap$TrackedEntity.removePlayer(ServerPlayer) line: 1400` |

GC pauses: 0, total 0 ms

