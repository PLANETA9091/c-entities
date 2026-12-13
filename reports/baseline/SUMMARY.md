# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 92.394 | 116.159 | 181.760 | 219.819 | 10.8 | 904 |
| mobs-25k | 25000 | 0 | 343.834 | 413.874 | 479.552 | 545.917 | 2.9 | 1487 |
| mixed-150k | 150000 | 0 | 673.431 | 821.080 | 1039.314 | 1121.903 | 1.5 | 1629 |
| items-100k-mod | 100000 | 0 | 51.861 | 79.126 | 219.776 | 232.539 | 19.3 | 1282 |
| mixed-150k-mod | 150000 | 0 | 124.235 | 160.178 | 355.943 | 407.886 | 8.0 | 2545 |
| mobs-25k-mod | 25000 | 0 | 1678.638 | 1892.842 | 2024.012 | 2177.959 | 0.6 | 2001 |
| mobs-25k-native-mod | 25000 | 0 | 33.780 | 49.136 | 119.519 | 197.294 | 20.0 | 1384 |
| mobs-25k-native | 25000 | 0 | 314.392 | 384.942 | 429.477 | 501.791 | 3.2 | 1438 |
| spread-100k-mod | 100000 | 0 | 70.319 | 99.001 | 300.852 | 394.742 | 14.2 | 2368 |
| spread-100k | 100000 | 0 | 469.892 | 574.185 | 664.750 | 816.500 | 2.1 | 3264 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

