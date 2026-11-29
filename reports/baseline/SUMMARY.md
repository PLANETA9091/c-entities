# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 77.434 | 125.347 | 179.024 | 233.207 | 12.9 | 1978 |
| mobs-25k | 25000 | 0 | 586.858 | 677.331 | 776.365 | 822.296 | 1.7 | 1566 |
| mixed-150k | 150000 | 0 | 716.859 | 1026.643 | 1254.567 | 1502.808 | 1.4 | 2698 |
| items-100k-mod | 100000 | 0 | 15.112 | 29.181 | 109.737 | 387.514 | 20.0 | 1271 |
| mixed-150k-mod | 150000 | 0 | 60.197 | 102.555 | 224.622 | 425.110 | 16.6 | 1980 |
| mobs-25k-mod | 25000 | 0 | 3339.957 | 3573.037 | 3851.680 | 4299.169 | 0.3 | 1318 |
| mobs-25k-native-mod | 25000 | 0 | 22.784 | 45.924 | 117.209 | 131.122 | 20.0 | 1312 |
| mobs-25k-native | 25000 | 0 | 502.226 | 592.364 | 699.165 | 828.049 | 2.0 | 1717 |
| spread-100k-mod | 100000 | 0 | 44.878 | 66.961 | 191.226 | 383.519 | 20.0 | 2140 |
| spread-100k | 100000 | 0 | 371.420 | 462.315 | 565.032 | 701.918 | 2.7 | 1812 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

