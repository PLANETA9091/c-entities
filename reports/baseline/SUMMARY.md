# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 82.585 | 103.372 | 162.496 | 244.750 | 12.1 | 900 |
| mobs-25k | 25000 | 0 | 486.444 | 582.215 | 629.608 | 673.245 | 2.1 | 1724 |
| mixed-150k | 150000 | 0 | 767.916 | 950.186 | 1258.765 | 1502.054 | 1.3 | 2107 |
| items-100k-mod | 100000 | 0 | 53.928 | 94.261 | 195.102 | 233.931 | 18.5 | 1637 |
| mixed-150k-mod | 150000 | 0 | 153.460 | 226.613 | 395.093 | 485.444 | 6.5 | 1912 |
| mobs-25k-mod | 25000 | 0 | 2024.237 | 2436.874 | 2571.654 | 2677.587 | 0.5 | 1686 |
| mobs-25k-native-mod | 25000 | 0 | 44.558 | 59.989 | 232.197 | 253.987 | 20.0 | 1534 |
| mobs-25k-native | 25000 | 0 | 578.492 | 664.233 | 746.213 | 899.949 | 1.7 | 1110 |
| spread-100k-mod | 100000 | 0 | 62.748 | 108.263 | 231.635 | 311.072 | 15.9 | 2167 |
| spread-100k | 100000 | 0 | 465.361 | 564.057 | 663.210 | 741.083 | 2.1 | 3178 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

