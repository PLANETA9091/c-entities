# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 73.308 | 128.791 | 198.525 | 277.332 | 13.6 | 1880 |
| mobs-25k | 25000 | 0 | 348.658 | 442.931 | 549.681 | 619.338 | 2.9 | 1368 |
| mixed-150k | 150000 | 0 | 440.022 | 656.643 | 949.774 | 1160.680 | 2.3 | 2953 |
| items-100k-mod | 100000 | 0 | 20.133 | 39.158 | 126.436 | 236.577 | 20.0 | 1414 |
| mixed-150k-mod | 150000 | 0 | 63.818 | 108.124 | 233.845 | 351.211 | 15.7 | 1965 |
| mobs-25k-mod | 25000 | 0 | 2137.845 | 2389.963 | 2613.574 | 2714.046 | 0.5 | 1334 |
| mobs-25k-native-mod | 25000 | 0 | 28.897 | 50.177 | 132.750 | 226.687 | 20.0 | 1297 |
| mobs-25k-native | 25000 | 0 | 551.458 | 625.105 | 708.029 | 847.524 | 1.8 | 1336 |
| spread-100k-mod | 100000 | 0 | 49.043 | 71.222 | 195.594 | 334.642 | 20.0 | 2070 |
| spread-100k | 100000 | 0 | 327.512 | 408.223 | 503.397 | 563.644 | 3.1 | 2738 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

