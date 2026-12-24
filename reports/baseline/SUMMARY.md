# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 113.807 | 133.076 | 207.047 | 270.908 | 8.8 | 1232 |
| mobs-25k | 25000 | 0 | 413.293 | 492.879 | 542.142 | 591.015 | 2.4 | 1423 |
| mixed-150k | 150000 | 0 | 665.055 | 932.599 | 1212.003 | 1332.756 | 1.5 | 3294 |
| items-100k-mod | 100000 | 0 | 63.357 | 110.131 | 235.362 | 296.819 | 15.8 | 1536 |
| mixed-150k-mod | 150000 | 0 | 129.254 | 185.615 | 320.431 | 453.139 | 7.7 | 2070 |
| mobs-25k-mod | 25000 | 0 | 358.259 | 582.071 | 729.397 | 869.618 | 2.8 | 2780 |
| mobs-25k-native-mod | 25000 | 0 | 35.476 | 52.317 | 134.975 | 188.696 | 20.0 | 1926 |
| mobs-25k-native | 25000 | 0 | 331.145 | 431.273 | 489.972 | 557.811 | 3.0 | 2272 |
| spread-100k-mod | 100000 | 0 | 56.981 | 114.016 | 208.715 | 274.976 | 17.5 | 2257 |
| spread-100k | 100000 | 0 | 455.722 | 558.605 | 649.788 | 752.097 | 2.2 | 2990 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

