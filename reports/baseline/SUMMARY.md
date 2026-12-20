# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 105.901 | 121.687 | 190.521 | 241.626 | 9.4 | 1893 |
| mobs-25k | 25000 | 0 | 415.112 | 497.939 | 546.425 | 587.213 | 2.4 | 1754 |
| mixed-150k | 150000 | 0 | 717.517 | 877.613 | 1141.215 | 1279.782 | 1.4 | 3262 |
| items-100k-mod | 100000 | 0 | 63.169 | 103.098 | 253.814 | 380.320 | 15.8 | 1741 |
| mixed-150k-mod | 150000 | 0 | 139.721 | 194.345 | 429.069 | 471.585 | 7.2 | 2224 |
| mobs-25k-mod | 25000 | 0 | 393.816 | 616.133 | 822.602 | 946.802 | 2.5 | 1736 |
| mobs-25k-native-mod | 25000 | 0 | 43.422 | 60.884 | 225.960 | 266.716 | 20.0 | 1569 |
| mobs-25k-native | 25000 | 0 | 494.091 | 605.556 | 678.043 | 737.406 | 2.0 | 866 |
| spread-100k-mod | 100000 | 0 | 61.538 | 99.266 | 243.046 | 256.257 | 16.3 | 2273 |
| spread-100k | 100000 | 0 | 459.996 | 564.189 | 645.290 | 832.788 | 2.2 | 3330 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

