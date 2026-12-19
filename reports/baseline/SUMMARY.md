# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 96.912 | 122.477 | 193.643 | 259.790 | 10.3 | 952 |
| mobs-25k | 25000 | 0 | 764.195 | 896.635 | 990.809 | 1057.776 | 1.3 | 995 |
| mixed-150k | 150000 | 0 | 927.253 | 1162.158 | 1425.137 | 1705.889 | 1.1 | 2490 |
| items-100k-mod | 100000 | 0 | 59.265 | 82.578 | 225.691 | 282.151 | 16.9 | 1723 |
| mixed-150k-mod | 150000 | 0 | 130.613 | 202.415 | 396.042 | 462.335 | 7.7 | 2313 |
| mobs-25k-mod | 25000 | 0 | 2956.629 | 3449.503 | 3725.842 | 4017.477 | 0.3 | 2099 |
| mobs-25k-native-mod | 25000 | 0 | 39.026 | 60.617 | 197.061 | 245.336 | 20.0 | 1505 |
| mobs-25k-native | 25000 | 0 | 350.924 | 415.293 | 473.225 | 559.193 | 2.8 | 2307 |
| spread-100k-mod | 100000 | 0 | 60.686 | 91.315 | 244.030 | 320.280 | 16.5 | 2182 |
| spread-100k | 100000 | 0 | 462.097 | 564.960 | 663.558 | 755.028 | 2.2 | 3099 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

