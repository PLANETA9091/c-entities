# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 86.855 | 116.845 | 168.586 | 209.955 | 11.5 | 1162 |
| mobs-25k | 25000 | 0 | 526.790 | 636.712 | 701.341 | 760.705 | 1.9 | 1686 |
| mixed-150k | 150000 | 0 | 614.404 | 737.186 | 941.702 | 1052.989 | 1.6 | 2621 |
| items-100k-mod | 100000 | 0 | 51.864 | 78.632 | 199.488 | 247.948 | 19.3 | 1321 |
| mixed-150k-mod | 150000 | 0 | 137.488 | 209.718 | 407.477 | 478.168 | 7.3 | 2286 |
| mobs-25k-mod | 25000 | 0 | 2230.350 | 2693.394 | 2910.288 | 3011.099 | 0.4 | 1546 |
| mobs-25k-native-mod | 25000 | 0 | 47.544 | 76.717 | 207.488 | 259.013 | 20.0 | 1493 |
| mobs-25k-native | 25000 | 0 | 500.374 | 593.935 | 681.506 | 812.292 | 2.0 | 1664 |
| spread-100k-mod | 100000 | 0 | 63.701 | 86.696 | 226.521 | 240.746 | 15.7 | 2204 |
| spread-100k | 100000 | 0 | 443.559 | 527.742 | 622.618 | 710.420 | 2.3 | 2662 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

