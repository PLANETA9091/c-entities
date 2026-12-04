# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 74.173 | 134.428 | 192.472 | 250.986 | 13.5 | 1730 |
| mobs-25k | 25000 | 0 | 397.694 | 471.053 | 584.231 | 759.685 | 2.5 | 1677 |
| mixed-150k | 150000 | 0 | 638.676 | 885.471 | 1135.388 | 1279.779 | 1.6 | 2254 |
| items-100k-mod | 100000 | 0 | 17.714 | 35.170 | 115.304 | 274.658 | 20.0 | 1350 |
| mixed-150k-mod | 150000 | 0 | 62.013 | 117.476 | 241.094 | 386.210 | 16.1 | 2354 |
| mobs-25k-mod | 25000 | 0 | 2327.676 | 2460.518 | 2640.338 | 2863.030 | 0.4 | 1868 |
| mobs-25k-native-mod | 25000 | 0 | 19.794 | 40.822 | 106.247 | 119.765 | 20.0 | 1260 |
| mobs-25k-native | 25000 | 0 | 417.635 | 503.847 | 629.913 | 934.526 | 2.4 | 1022 |
| spread-100k-mod | 100000 | 0 | 50.140 | 79.971 | 209.727 | 356.316 | 19.9 | 1986 |
| spread-100k | 100000 | 0 | 530.137 | 648.410 | 762.464 | 879.199 | 1.9 | 1991 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

