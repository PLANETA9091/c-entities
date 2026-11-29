# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 78.892 | 137.421 | 210.531 | 285.221 | 12.7 | 2650 |
| mobs-25k | 25000 | 0 | 585.904 | 674.252 | 773.749 | 860.883 | 1.7 | 1751 |
| mixed-150k | 150000 | 0 | 450.209 | 623.472 | 829.207 | 912.692 | 2.2 | 3024 |
| items-100k-mod | 100000 | 0 | 17.339 | 33.073 | 106.647 | 207.645 | 20.0 | 1223 |
| mixed-150k-mod | 150000 | 0 | 57.732 | 104.530 | 210.306 | 479.081 | 17.3 | 1803 |
| mobs-25k-mod | 25000 | 0 | 3303.401 | 3485.609 | 3670.291 | 3895.488 | 0.3 | 1723 |
| mobs-25k-native-mod | 25000 | 0 | 22.828 | 43.552 | 107.289 | 176.825 | 20.0 | 1319 |
| mobs-25k-native | 25000 | 0 | 741.432 | 832.044 | 884.918 | 973.932 | 1.3 | 1296 |
| spread-100k-mod | 100000 | 0 | 47.411 | 80.210 | 209.002 | 339.775 | 20.0 | 2004 |
| spread-100k | 100000 | 0 | 524.391 | 622.561 | 702.125 | 773.983 | 1.9 | 1988 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

