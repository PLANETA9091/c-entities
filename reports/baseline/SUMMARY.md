# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 72.913 | 117.736 | 182.433 | 220.808 | 13.7 | 2576 |
| mobs-25k | 25000 | 0 | 416.511 | 491.176 | 617.338 | 680.193 | 2.4 | 1568 |
| mixed-150k | 150000 | 0 | 426.949 | 617.715 | 862.466 | 1030.941 | 2.3 | 2797 |
| items-100k-mod | 100000 | 0 | 16.939 | 29.766 | 100.926 | 255.970 | 20.0 | 1362 |
| mixed-150k-mod | 150000 | 0 | 52.749 | 75.578 | 219.964 | 299.445 | 19.0 | 2018 |
| mobs-25k-mod | 25000 | 0 | 2347.703 | 2452.421 | 2597.141 | 2653.482 | 0.4 | 2005 |
| mobs-25k-native-mod | 25000 | 0 | 19.483 | 34.851 | 108.598 | 123.408 | 20.0 | 1476 |
| mobs-25k-native | 25000 | 0 | 313.493 | 387.838 | 502.011 | 578.547 | 3.2 | 1431 |
| spread-100k-mod | 100000 | 0 | 48.500 | 78.192 | 199.489 | 352.408 | 20.0 | 2038 |
| spread-100k | 100000 | 0 | 446.857 | 550.034 | 672.939 | 734.685 | 2.2 | 1872 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

