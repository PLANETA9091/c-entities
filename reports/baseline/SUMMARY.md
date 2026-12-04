# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 59.639 | 104.115 | 151.497 | 209.434 | 16.8 | 1706 |
| mobs-25k | 25000 | 0 | 547.094 | 617.330 | 715.328 | 924.786 | 1.8 | 1575 |
| mixed-150k | 150000 | 0 | 560.387 | 814.519 | 1054.683 | 1272.873 | 1.8 | 2119 |
| items-100k-mod | 100000 | 0 | 10.691 | 19.735 | 82.378 | 218.669 | 20.0 | 1280 |
| mixed-150k-mod | 150000 | 0 | 61.680 | 103.479 | 269.731 | 400.545 | 16.2 | 2064 |
| mobs-25k-mod | 25000 | 0 | 2952.341 | 3089.818 | 3365.929 | 3424.900 | 0.3 | 1693 |
| mobs-25k-native-mod | 25000 | 0 | 13.421 | 22.174 | 93.308 | 211.120 | 20.0 | 1284 |
| mobs-25k-native | 25000 | 0 | 465.381 | 546.507 | 627.132 | 731.896 | 2.1 | 1775 |
| spread-100k-mod | 100000 | 0 | 43.641 | 69.704 | 184.532 | 283.858 | 20.0 | 2073 |
| spread-100k | 100000 | 0 | 425.302 | 524.044 | 628.093 | 776.939 | 2.4 | 1950 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

