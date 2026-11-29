# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 66.756 | 109.043 | 167.845 | 222.974 | 15.0 | 1128 |
| mobs-25k | 25000 | 0 | 351.220 | 418.985 | 558.997 | 598.668 | 2.8 | 1582 |
| mixed-150k | 150000 | 0 | 582.928 | 807.677 | 1045.911 | 1172.502 | 1.7 | 2070 |
| items-100k-mod | 100000 | 0 | 11.601 | 20.040 | 86.828 | 209.116 | 20.0 | 1483 |
| mixed-150k-mod | 150000 | 0 | 51.106 | 79.614 | 228.203 | 306.527 | 19.6 | 2237 |
| mobs-25k-mod | 25000 | 0 | 1001.553 | 2157.408 | 2330.961 | 2494.712 | 1.0 | 1638 |
| mobs-25k-native-mod | 25000 | 0 | 22.813 | 43.492 | 127.851 | 195.896 | 20.0 | 1516 |
| mobs-25k-native | 25000 | 0 | 512.125 | 582.081 | 691.052 | 875.319 | 2.0 | 945 |
| spread-100k-mod | 100000 | 0 | 40.493 | 65.363 | 161.956 | 223.216 | 20.0 | 2085 |
| spread-100k | 100000 | 0 | 322.652 | 413.582 | 512.053 | 585.456 | 3.1 | 1805 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

