# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 93.418 | 111.574 | 179.480 | 221.941 | 10.7 | 1546 |
| mobs-25k | 25000 | 0 | 540.781 | 651.792 | 708.493 | 773.647 | 1.8 | 1854 |
| mixed-150k | 150000 | 0 | 724.517 | 883.538 | 1068.632 | 1238.172 | 1.4 | 2020 |
| items-100k-mod | 100000 | 0 | 59.998 | 99.921 | 207.362 | 234.784 | 16.7 | 1543 |
| mixed-150k-mod | 150000 | 0 | 126.238 | 183.262 | 366.525 | 477.958 | 7.9 | 2264 |
| mobs-25k-mod | 25000 | 0 | 436.710 | 665.026 | 810.704 | 905.561 | 2.3 | 1767 |
| mobs-25k-native-mod | 25000 | 0 | 39.551 | 61.912 | 179.703 | 222.059 | 20.0 | 1315 |
| mobs-25k-native | 25000 | 0 | 409.252 | 497.569 | 562.282 | 596.720 | 2.4 | 1972 |
| spread-100k-mod | 100000 | 0 | 65.169 | 105.730 | 220.561 | 299.137 | 15.3 | 2178 |
| spread-100k | 100000 | 0 | 565.921 | 692.858 | 803.535 | 917.408 | 1.8 | 2505 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

