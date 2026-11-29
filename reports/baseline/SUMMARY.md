# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 70.113 | 129.130 | 199.064 | 245.809 | 14.3 | 2802 |
| mobs-25k | 25000 | 0 | 416.402 | 495.428 | 608.995 | 678.575 | 2.4 | 960 |
| mixed-150k | 150000 | 0 | 738.677 | 1068.285 | 1406.957 | 1528.485 | 1.4 | 2406 |
| items-100k-mod | 100000 | 0 | 15.673 | 31.338 | 103.244 | 332.140 | 20.0 | 1355 |
| mixed-150k-mod | 150000 | 0 | 63.657 | 118.629 | 248.244 | 412.705 | 15.7 | 2131 |
| mobs-25k-mod | 25000 | 0 | 2290.705 | 2431.817 | 2578.024 | 2672.217 | 0.4 | 2026 |
| mobs-25k-native-mod | 25000 | 0 | 23.490 | 43.866 | 118.518 | 228.257 | 20.0 | 1358 |
| mobs-25k-native | 25000 | 0 | 501.683 | 578.224 | 656.697 | 904.416 | 2.0 | 1084 |
| spread-100k-mod | 100000 | 0 | 48.776 | 81.575 | 214.780 | 267.004 | 20.0 | 2211 |
| spread-100k | 100000 | 0 | 458.621 | 548.316 | 642.555 | 783.496 | 2.2 | 1832 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

