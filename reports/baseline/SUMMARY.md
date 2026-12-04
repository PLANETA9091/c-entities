# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 74.488 | 140.756 | 206.375 | 303.453 | 13.4 | 2179 |
| mobs-25k | 25000 | 0 | 374.587 | 443.204 | 537.130 | 640.213 | 2.7 | 1384 |
| mixed-150k | 150000 | 0 | 484.494 | 664.821 | 849.656 | 965.595 | 2.1 | 2857 |
| items-100k-mod | 100000 | 0 | 17.555 | 32.853 | 106.447 | 341.067 | 20.0 | 1215 |
| mixed-150k-mod | 150000 | 0 | 55.637 | 96.897 | 213.671 | 324.648 | 18.0 | 1911 |
| mobs-25k-mod | 25000 | 0 | 2233.962 | 2325.640 | 2478.832 | 2550.545 | 0.4 | 1358 |
| mobs-25k-native-mod | 25000 | 0 | 24.630 | 42.764 | 134.041 | 232.349 | 20.0 | 1238 |
| mobs-25k-native | 25000 | 0 | 557.368 | 631.482 | 725.799 | 808.743 | 1.8 | 936 |
| spread-100k-mod | 100000 | 0 | 40.160 | 58.958 | 170.907 | 200.137 | 20.0 | 2000 |
| spread-100k | 100000 | 0 | 298.844 | 373.528 | 456.790 | 568.055 | 3.3 | 2071 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

