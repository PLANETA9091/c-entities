# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 97.560 | 121.916 | 185.277 | 247.045 | 10.3 | 2133 |
| mobs-25k | 25000 | 0 | 687.336 | 827.790 | 888.921 | 934.893 | 1.5 | 1880 |
| mixed-150k | 150000 | 0 | 727.560 | 880.776 | 1193.051 | 1320.043 | 1.4 | 3202 |
| items-100k-mod | 100000 | 0 | 55.031 | 74.881 | 209.082 | 250.822 | 18.2 | 1529 |
| mixed-150k-mod | 150000 | 0 | 138.475 | 196.173 | 445.879 | 497.260 | 7.2 | 2424 |
| mobs-25k-mod | 25000 | 0 | 440.656 | 640.073 | 798.706 | 947.841 | 2.3 | 1960 |
| mobs-25k-native-mod | 25000 | 0 | 41.561 | 65.849 | 196.499 | 235.475 | 20.0 | 1699 |
| mobs-25k-native | 25000 | 0 | 497.832 | 608.167 | 673.758 | 717.729 | 2.0 | 1238 |
| spread-100k-mod | 100000 | 0 | 65.084 | 111.930 | 238.296 | 286.478 | 15.4 | 2530 |
| spread-100k | 100000 | 0 | 489.030 | 585.461 | 682.388 | 828.200 | 2.0 | 1841 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

