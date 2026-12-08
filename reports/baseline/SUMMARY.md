# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 73.717 | 129.674 | 195.242 | 250.311 | 13.6 | 1687 |
| mobs-25k | 25000 | 0 | 316.398 | 382.129 | 461.588 | 603.855 | 3.2 | 1002 |
| mixed-150k | 150000 | 0 | 409.927 | 583.500 | 768.323 | 887.450 | 2.4 | 2629 |
| items-100k-mod | 100000 | 0 | 23.044 | 58.996 | 121.177 | 263.382 | 20.0 | 1451 |
| mixed-150k-mod | 150000 | 0 | 57.185 | 96.504 | 199.168 | 357.800 | 17.5 | 1835 |
| mobs-25k-mod | 25000 | 0 | 2025.492 | 2152.125 | 2279.599 | 2363.786 | 0.5 | 1991 |
| mobs-25k-native-mod | 25000 | 0 | 23.030 | 58.355 | 113.029 | 228.741 | 20.0 | 1462 |
| mobs-25k-native | 25000 | 0 | 315.584 | 379.043 | 473.491 | 605.708 | 3.2 | 1210 |
| spread-100k-mod | 100000 | 0 | 47.369 | 95.354 | 194.694 | 269.962 | 20.0 | 2042 |
| spread-100k | 100000 | 0 | 383.506 | 476.032 | 579.229 | 738.276 | 2.6 | 1832 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

