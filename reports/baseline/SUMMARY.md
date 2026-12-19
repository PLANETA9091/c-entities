# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 95.809 | 112.953 | 180.356 | 258.506 | 10.4 | 2577 |
| mobs-25k | 25000 | 0 | 525.116 | 625.676 | 685.013 | 757.082 | 1.9 | 1934 |
| mixed-150k | 150000 | 0 | 725.509 | 899.604 | 1160.792 | 1425.495 | 1.4 | 1718 |
| items-100k-mod | 100000 | 0 | 56.260 | 84.107 | 221.899 | 293.027 | 17.8 | 1488 |
| mixed-150k-mod | 150000 | 0 | 137.937 | 215.484 | 419.414 | 470.811 | 7.2 | 2446 |
| mobs-25k-mod | 25000 | 0 | 2083.543 | 2601.542 | 3017.283 | 3220.368 | 0.5 | 2035 |
| mobs-25k-native-mod | 25000 | 0 | 35.991 | 55.876 | 121.743 | 184.729 | 20.0 | 1346 |
| mobs-25k-native | 25000 | 0 | 485.476 | 584.755 | 636.520 | 678.639 | 2.1 | 878 |
| spread-100k-mod | 100000 | 0 | 63.922 | 97.768 | 245.703 | 266.248 | 15.6 | 2528 |
| spread-100k | 100000 | 0 | 502.965 | 601.425 | 711.341 | 772.825 | 2.0 | 2096 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

