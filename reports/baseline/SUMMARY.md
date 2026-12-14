# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 96.828 | 120.999 | 184.052 | 230.854 | 10.3 | 1386 |
| mobs-25k | 25000 | 0 | 504.569 | 615.792 | 681.526 | 722.736 | 2.0 | 1779 |
| mixed-150k | 150000 | 0 | 606.976 | 726.118 | 945.111 | 1035.681 | 1.6 | 2892 |
| items-100k-mod | 100000 | 0 | 54.206 | 76.127 | 232.013 | 279.152 | 18.4 | 1600 |
| mixed-150k-mod | 150000 | 0 | 124.870 | 175.680 | 355.992 | 401.984 | 8.0 | 1963 |
| mobs-25k-mod | 25000 | 0 | 1892.180 | 2426.132 | 2603.023 | 2716.106 | 0.5 | 2039 |
| mobs-25k-native-mod | 25000 | 0 | 41.953 | 76.699 | 201.177 | 247.946 | 20.0 | 1792 |
| mobs-25k-native | 25000 | 0 | 580.476 | 693.697 | 760.627 | 898.783 | 1.7 | 1527 |
| spread-100k-mod | 100000 | 0 | 70.963 | 160.077 | 268.493 | 307.838 | 14.1 | 2341 |
| spread-100k | 100000 | 0 | 493.615 | 600.138 | 716.333 | 788.171 | 2.0 | 1711 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

