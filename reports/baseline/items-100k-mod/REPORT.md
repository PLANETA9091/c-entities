# Baseline run: `items-100k-mod`

Server: `26.3-277-1f0289c (MC: 26.3)`

## Results

| metric | value |
|---|---|
| entities spawned | 100000 (items 100000 / stands 0 / zombies 0) |
| block entities | 0 (hoppers 0 / furnaces 0) |
| MSPT p50 / p90 / p99 / max, ms | 1.987 / 2.689 / 175.938 / 418.024 |
| MSPT mean, ms | 5.475 |
| TPS estimate (1000/p50) | 20.0 |
| heap used / max, MB | 1711.0 / 4096.0 |
| measured ticks | 1200 |

## What burns the time (JFR, top-15 self-time)

| # | % | method |
|---:|---:|---|
| 1 | 4.58% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.CRC.updateCRC(int) line: 119` |
| 2 | 2.87% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 742` |
| 3 | 1.02% | `io.papermc.paperclip.Util.readFully(InputStream) line: 46` |
| 4 | 0.96% | `net.minecraft.world.level.chunk.ChunkAccess.getPos() line: 279` |
| 5 | 0.89% | `com.sun.crypto.provider.GHASH.processBlocks(byte[], int, int, long[], long[]) line: 284` |
| 6 | 0.89% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 758` |
| 7 | 0.89% | `java.util.HashMap.getNode(Object) line: 586` |
| 8 | 0.82% | `io.papermc.paperclip.Util.readFully(InputStream) line: 49` |
| 9 | 0.82% | `sun.security.provider.DigestBase.implCompressMultiBlock0(byte[], int, int) line: 148` |
| 10 | 0.68% | `java.util.Arrays.copyOf(byte[], int) line: 3537` |
| 11 | 0.55% | `paperclip.libs.org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode() line: 764` |
| 12 | 0.48% | `java.util.Arrays.copyOf(Object[], int) line: 3478` |
| 13 | 0.48% | `java.lang.invoke.DirectMethodHandle.allocateInstance(Object) line: 500` |
| 14 | 0.48% | `java.math.BigInteger.oddModPow(BigInteger, BigInteger) line: 3263` |
| 15 | 0.41% | `java.lang.String.valueOf(Object) line: 4530` |

