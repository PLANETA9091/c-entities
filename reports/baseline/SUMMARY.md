# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 95.396 | 118.663 | 193.786 | 280.152 | 10.5 | 1320 |
| mobs-25k | 25000 | 0 | 412.999 | 503.615 | 583.915 | 674.507 | 2.4 | 886 |
| mixed-150k | 150000 | 0 | 672.422 | 813.282 | 1056.232 | 1295.576 | 1.5 | 3030 |
| items-100k-mod | 100000 | 0 | 51.035 | 77.580 | 198.164 | 247.430 | 19.6 | 1513 |
| mixed-150k-mod | 150000 | 0 | 130.756 | 186.885 | 313.401 | 419.677 | 7.6 | 2003 |
| mobs-25k-mod | 25000 | 0 | 378.041 | 605.594 | 770.788 | 918.586 | 2.6 | 2053 |
| mobs-25k-native-mod | 25000 | 0 | 39.726 | 73.225 | 144.408 | 255.546 | 20.0 | 1763 |
| mobs-25k-native | 25000 | 0 | 411.955 | 507.691 | 583.817 | 657.470 | 2.4 | 1766 |
| spread-100k-mod | 100000 | 0 | 63.600 | 110.582 | 211.244 | 275.195 | 15.7 | 2203 |
| spread-100k | 100000 | 0 | 556.165 | 664.728 | 775.307 | 879.284 | 1.8 | 2222 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

