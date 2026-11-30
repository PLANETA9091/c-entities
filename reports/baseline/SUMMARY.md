# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 70.362 | 122.766 | 180.403 | 222.260 | 14.2 | 2089 |
| mobs-25k | 25000 | 0 | 496.770 | 558.126 | 666.437 | 887.472 | 2.0 | 1652 |
| mixed-150k | 150000 | 0 | 624.952 | 840.401 | 1188.234 | 1372.725 | 1.6 | 2080 |
| items-100k-mod | 100000 | 0 | 19.237 | 36.895 | 110.710 | 207.680 | 20.0 | 1397 |
| mixed-150k-mod | 150000 | 0 | 78.146 | 136.421 | 320.544 | 403.705 | 12.8 | 1847 |
| mobs-25k-mod | 25000 | 0 | 2929.840 | 3064.415 | 3284.536 | 3357.036 | 0.3 | 1485 |
| mobs-25k-native-mod | 25000 | 0 | 28.601 | 78.174 | 113.582 | 155.937 | 20.0 | 1409 |
| mobs-25k-native | 25000 | 0 | 738.771 | 836.578 | 913.117 | 957.941 | 1.4 | 1626 |
| spread-100k-mod | 100000 | 0 | 52.607 | 86.697 | 216.523 | 314.925 | 19.0 | 1990 |
| spread-100k | 100000 | 0 | 317.871 | 384.055 | 497.841 | 617.129 | 3.1 | 1691 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

