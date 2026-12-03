# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 73.257 | 129.962 | 196.803 | 264.053 | 13.7 | 1172 |
| mobs-25k | 25000 | 0 | 498.549 | 563.505 | 678.035 | 744.481 | 2.0 | 1426 |
| mixed-150k | 150000 | 0 | 414.136 | 562.756 | 792.151 | 1040.736 | 2.4 | 2751 |
| items-100k-mod | 100000 | 0 | 16.531 | 32.931 | 108.933 | 315.821 | 20.0 | 1246 |
| mixed-150k-mod | 150000 | 0 | 53.595 | 94.637 | 189.145 | 380.877 | 18.7 | 1850 |
| mobs-25k-mod | 25000 | 0 | 3008.989 | 3167.083 | 3373.011 | 3548.608 | 0.3 | 1531 |
| mobs-25k-native-mod | 25000 | 0 | 21.921 | 41.553 | 108.238 | 271.408 | 20.0 | 1308 |
| mobs-25k-native | 25000 | 0 | 594.532 | 676.211 | 780.196 | 1020.283 | 1.7 | 1872 |
| spread-100k-mod | 100000 | 0 | 39.266 | 65.520 | 171.862 | 266.905 | 20.0 | 2332 |
| spread-100k | 100000 | 0 | 292.292 | 367.250 | 459.794 | 520.488 | 3.4 | 2572 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

