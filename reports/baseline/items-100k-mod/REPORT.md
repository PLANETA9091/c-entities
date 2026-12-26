# Baseline run: `items-100k-mod`

Server: `26.3-278-3ea487e (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) (merge shrink: 62966 -> 62966) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 19.668 / 27.516 / 98.627 / 173.097 |
| MSPT mean, ms | 23.704 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1458.6 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 10.34% | `dev.planeta9091.centities.CeHooks.tickListForEach(EntityTickList, Consumer) line: 14947` |
| 2 | 3.53% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12733` |
| 3 | 3.07% | `sun.misc.Unsafe.getObject(Object, long) line: 222` |
| 4 | 2.13% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 5 | 1.80% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9253` |
| 6 | 1.67% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 7 | 1.67% | `dev.planeta9091.centities.CeHooks.itemDispatchItem(ItemEntity, int, boolean) line: 8739` |
| 8 | 1.60% | `dev.planeta9091.centities.CeHooks.appendDispatch(ItemEntity, boolean, int) line: 9262` |
| 9 | 1.53% | `dev.planeta9091.centities.CeHooks.stackFast(ItemEntity) line: 1878` |
| 10 | 1.50% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11460` |
| 11 | 1.47% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11448` |
| 12 | 1.43% | `dev.planeta9091.centities.CeHooks.itemTickFlush(Level) line: 12969` |
| 13 | 0.93% | `dev.planeta9091.centities.CeHooks.quietTailApply(int) line: 11453` |
| 14 | 0.70% | `ca.spottedleaf.moonrise.common.util.TickThread.isTickThread() line: 122` |
| 15 | 0.67% | `sun.misc.Unsafe.putObject(Object, long, Object) line: 240` |

