# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 85.948 | 98.993 | 165.913 | 254.695 | 11.6 | 914 |
| mobs-25k | 25000 | 0 | 407.338 | 493.667 | 556.697 | 598.820 | 2.5 | 2546 |
| mixed-150k | 150000 | 0 | 512.862 | 641.614 | 822.730 | 981.980 | 1.9 | 2502 |
| items-100k-mod | 100000 | 0 | 54.154 | 70.664 | 203.224 | 247.265 | 18.5 | 1320 |
| mixed-150k-mod | 150000 | 0 | 126.287 | 174.021 | 311.246 | 436.705 | 7.9 | 1852 |
| mobs-25k-mod | 25000 | 0 | 2004.946 | 2383.887 | 2540.343 | 2656.922 | 0.5 | 1423 |
| mobs-25k-native-mod | 25000 | 0 | 34.787 | 51.065 | 131.130 | 169.955 | 20.0 | 1653 |
| mobs-25k-native | 25000 | 0 | 558.035 | 674.124 | 744.342 | 876.204 | 1.8 | 1688 |
| spread-100k-mod | 100000 | 0 | 67.012 | 121.483 | 264.103 | 328.716 | 14.9 | 2200 |
| spread-100k | 100000 | 0 | 506.184 | 610.663 | 729.233 | 900.072 | 2.0 | 1788 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

