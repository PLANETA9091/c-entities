# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 72.949 | 130.579 | 197.789 | 281.111 | 13.7 | 2084 |
| mobs-25k | 25000 | 0 | 340.836 | 411.705 | 515.941 | 643.504 | 2.9 | 1442 |
| mixed-150k | 150000 | 0 | 439.252 | 609.269 | 878.141 | 1140.173 | 2.3 | 3336 |
| items-100k-mod | 100000 | 0 | 20.157 | 39.652 | 131.083 | 284.661 | 20.0 | 1250 |
| mixed-150k-mod | 150000 | 0 | 56.337 | 107.378 | 201.078 | 343.916 | 17.8 | 1882 |
| mobs-25k-mod | 25000 | 0 | 1953.511 | 2085.243 | 2212.331 | 2402.254 | 0.5 | 1714 |
| mobs-25k-native-mod | 25000 | 0 | 17.161 | 32.675 | 105.290 | 210.188 | 20.0 | 1419 |
| mobs-25k-native | 25000 | 0 | 361.268 | 426.226 | 511.137 | 648.143 | 2.8 | 1632 |
| spread-100k-mod | 100000 | 0 | 46.129 | 78.921 | 191.869 | 330.586 | 20.0 | 2144 |
| spread-100k | 100000 | 0 | 373.912 | 465.287 | 578.937 | 653.311 | 2.7 | 1751 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

