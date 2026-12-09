# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 72.222 | 133.232 | 197.172 | 275.876 | 13.8 | 2012 |
| mobs-25k | 25000 | 0 | 505.026 | 578.092 | 670.276 | 810.740 | 2.0 | 1115 |
| mixed-150k | 150000 | 0 | 409.618 | 579.050 | 740.517 | 924.015 | 2.4 | 2769 |
| items-100k-mod | 100000 | 0 | 26.330 | 50.650 | 110.897 | 324.804 | 20.0 | 1370 |
| mixed-150k-mod | 150000 | 0 | 57.874 | 89.857 | 249.711 | 383.165 | 17.3 | 2183 |
| mobs-25k-mod | 25000 | 0 | 2963.694 | 3138.668 | 3423.248 | 3651.967 | 0.3 | 1991 |
| mobs-25k-native-mod | 25000 | 0 | 24.043 | 51.348 | 111.616 | 196.699 | 20.0 | 1447 |
| mobs-25k-native | 25000 | 0 | 572.212 | 644.364 | 750.739 | 847.625 | 1.7 | 1492 |
| spread-100k-mod | 100000 | 0 | 54.855 | 119.526 | 227.606 | 386.991 | 18.2 | 2160 |
| spread-100k | 100000 | 0 | 551.091 | 658.202 | 760.666 | 1018.400 | 1.8 | 2259 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

