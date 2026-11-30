# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 72.950 | 114.762 | 181.339 | 233.580 | 13.7 | 1343 |
| mobs-25k | 25000 | 0 | 408.505 | 478.722 | 616.528 | 716.405 | 2.4 | 1477 |
| mixed-150k | 150000 | 0 | 534.948 | 733.893 | 913.808 | 1013.270 | 1.9 | 3146 |
| items-100k-mod | 100000 | 0 | 14.725 | 29.712 | 102.259 | 279.792 | 20.0 | 1366 |
| mixed-150k-mod | 150000 | 0 | 51.708 | 82.188 | 203.655 | 418.425 | 19.3 | 1876 |
| mobs-25k-mod | 25000 | 0 | 2308.036 | 2435.481 | 2592.835 | 2642.373 | 0.4 | 1487 |
| mobs-25k-native-mod | 25000 | 0 | 22.984 | 43.097 | 119.132 | 193.378 | 20.0 | 1335 |
| mobs-25k-native | 25000 | 0 | 503.698 | 579.389 | 673.644 | 789.651 | 2.0 | 1263 |
| spread-100k-mod | 100000 | 0 | 49.839 | 80.891 | 199.858 | 281.172 | 20.0 | 1996 |
| spread-100k | 100000 | 0 | 521.070 | 608.850 | 710.454 | 861.557 | 1.9 | 2335 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

