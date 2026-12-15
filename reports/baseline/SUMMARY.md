# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 103.501 | 127.579 | 195.581 | 237.819 | 9.7 | 1064 |
| mobs-25k | 25000 | 0 | 408.908 | 494.141 | 559.048 | 598.891 | 2.4 | 1227 |
| mixed-150k | 150000 | 0 | 766.877 | 939.825 | 1197.588 | 1334.753 | 1.3 | 1951 |
| items-100k-mod | 100000 | 0 | 57.363 | 88.255 | 229.759 | 332.204 | 17.4 | 1810 |
| mixed-150k-mod | 150000 | 0 | 142.321 | 221.887 | 421.464 | 502.694 | 7.0 | 2189 |
| mobs-25k-mod | 25000 | 0 | 1981.402 | 2409.001 | 2705.283 | 2855.893 | 0.5 | 1854 |
| mobs-25k-native-mod | 25000 | 0 | 40.337 | 58.649 | 139.904 | 197.062 | 20.0 | 1363 |
| mobs-25k-native | 25000 | 0 | 409.267 | 514.193 | 580.439 | 625.162 | 2.4 | 2163 |
| spread-100k-mod | 100000 | 0 | 64.227 | 101.613 | 234.057 | 338.308 | 15.6 | 2103 |
| spread-100k | 100000 | 0 | 413.530 | 506.529 | 590.431 | 669.059 | 2.4 | 2565 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

