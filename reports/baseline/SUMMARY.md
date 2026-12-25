# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 68.377 | 89.922 | 151.321 | 214.222 | 14.6 | 2483 |
| mobs-25k | 25000 | 0 | 791.707 | 874.919 | 958.403 | 1014.295 | 1.3 | 1286 |
| mixed-150k | 150000 | 0 | 566.220 | 745.575 | 934.349 | 1048.732 | 1.8 | 2314 |
| items-100k-mod | 100000 | 0 | 19.837 | 28.605 | 103.745 | 259.547 | 20.0 | 1380 |
| mixed-150k-mod | 150000 | 0 | 53.858 | 66.683 | 167.185 | 229.988 | 18.6 | 2100 |
| mobs-25k-mod | 25000 | 0 | 422.182 | 554.497 | 703.634 | 1195.262 | 2.4 | 1729 |
| mobs-25k-native-mod | 25000 | 0 | 23.435 | 28.012 | 101.066 | 159.294 | 20.0 | 1357 |
| mobs-25k-native | 25000 | 0 | 495.082 | 561.701 | 602.261 | 670.561 | 2.0 | 1641 |
| spread-100k-mod | 100000 | 0 | 43.219 | 62.615 | 137.117 | 220.560 | 20.0 | 2315 |
| spread-100k | 100000 | 0 | 382.661 | 458.373 | 566.998 | 618.551 | 2.6 | 1912 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

