# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 98.773 | 122.895 | 189.994 | 239.148 | 10.1 | 1965 |
| mobs-25k | 25000 | 0 | 466.292 | 563.896 | 615.469 | 695.254 | 2.1 | 872 |
| mixed-150k | 150000 | 0 | 599.985 | 724.364 | 901.892 | 1094.541 | 1.7 | 2789 |
| items-100k-mod | 100000 | 0 | 59.221 | 99.132 | 239.885 | 370.082 | 16.9 | 1742 |
| mixed-150k-mod | 150000 | 0 | 127.049 | 177.086 | 336.232 | 430.001 | 7.9 | 2017 |
| mobs-25k-mod | 25000 | 0 | 363.980 | 537.665 | 657.244 | 770.664 | 2.7 | 2702 |
| mobs-25k-native-mod | 25000 | 0 | 31.042 | 49.088 | 127.825 | 239.650 | 20.0 | 1779 |
| mobs-25k-native | 25000 | 0 | 301.042 | 368.432 | 423.997 | 456.666 | 3.3 | 1868 |
| spread-100k-mod | 100000 | 0 | 62.947 | 101.957 | 242.941 | 292.533 | 15.9 | 2548 |
| spread-100k | 100000 | 0 | 486.836 | 583.856 | 684.056 | 793.723 | 2.1 | 1665 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

