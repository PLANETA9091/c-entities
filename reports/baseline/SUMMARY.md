# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 70.984 | 114.680 | 168.377 | 244.182 | 14.1 | 2326 |
| mobs-25k | 25000 | 0 | 409.703 | 476.032 | 588.518 | 761.050 | 2.4 | 1100 |
| mixed-150k | 150000 | 0 | 524.521 | 764.089 | 1038.913 | 1155.596 | 1.9 | 1750 |
| items-100k-mod | 100000 | 0 | 20.159 | 46.147 | 113.099 | 263.869 | 20.0 | 1329 |
| mixed-150k-mod | 150000 | 0 | 66.892 | 116.679 | 249.866 | 429.782 | 14.9 | 2114 |
| mobs-25k-mod | 25000 | 0 | 2419.108 | 2601.023 | 2786.627 | 2928.427 | 0.4 | 1504 |
| mobs-25k-native-mod | 25000 | 0 | 26.361 | 51.267 | 131.185 | 139.476 | 20.0 | 1277 |
| mobs-25k-native | 25000 | 0 | 538.328 | 599.404 | 687.770 | 742.093 | 1.9 | 1344 |
| spread-100k-mod | 100000 | 0 | 53.767 | 108.580 | 218.609 | 284.767 | 18.6 | 2178 |
| spread-100k | 100000 | 0 | 441.567 | 542.916 | 637.856 | 730.560 | 2.3 | 1954 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

