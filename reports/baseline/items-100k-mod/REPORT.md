# Baseline run: `items-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62977 -> 62977) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.837 / 28.605 / 103.745 / 259.547 |
| MSPT mean, ms | 24.836 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1380.4 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 13.56% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14864` |
| 2 | 4.22% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12651` |
| 3 | 2.37% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.37% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9172` |
| 5 | 1.83% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11372` |
| 6 | 1.53% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 8 | 1.37% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12887` |
| 9 | 1.29% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 10 | 1.05% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |
| 11 | 0.59% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11367` |
| 12 | 0.48% | `dev.planeta9091.centities.CeHooks.nativeItemTick(int, int, long[], int[], double[], int, int[], double[], int[], double[], int[], int[], int, long[], int[], int, Object[], Object[], byte[], float[], byte[], int[], int[], int[], int[], int, Class, Class, Class)` |
| 13 | 0.46% | `com.sun.crypto.provider.CounterMode.implCrypt(byte[], int, int, byte[], int) line: 209` |
| 14 | 0.46% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 15 | 0.46% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |

