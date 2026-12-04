# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 70.262 | 114.771 | 170.638 | 261.139 | 14.2 | 1638 |
| mobs-25k | 25000 | 0 | 559.851 | 643.185 | 755.018 | 885.961 | 1.8 | 1665 |
| mixed-150k | 150000 | 0 | 575.808 | 809.359 | 1143.089 | 1343.516 | 1.7 | 1960 |
| items-100k-mod | 100000 | 0 | 12.825 | 23.932 | 98.162 | 227.238 | 20.0 | 1313 |
| mixed-150k-mod | 150000 | 0 | 62.378 | 113.848 | 250.923 | 404.056 | 16.0 | 1838 |
| mobs-25k-mod | 25000 | 0 | 3166.099 | 3798.839 | 4289.217 | 4688.448 | 0.3 | 1597 |
| mobs-25k-native-mod | 25000 | 0 | 20.873 | 44.101 | 97.750 | 111.658 | 20.0 | 1360 |
| mobs-25k-native | 25000 | 0 | 723.818 | 804.981 | 891.817 | 1151.291 | 1.4 | 1889 |
| spread-100k-mod | 100000 | 0 | 43.655 | 63.108 | 167.264 | 266.866 | 20.0 | 2096 |
| spread-100k | 100000 | 0 | 316.035 | 406.195 | 507.174 | 593.888 | 3.2 | 2849 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

