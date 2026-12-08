# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 79.552 | 128.133 | 189.863 | 257.171 | 12.6 | 1563 |
| mobs-25k | 25000 | 0 | 572.621 | 649.083 | 750.932 | 835.330 | 1.7 | 1558 |
| mixed-150k | 150000 | 0 | 564.696 | 754.858 | 998.447 | 1131.086 | 1.8 | 1867 |
| items-100k-mod | 100000 | 0 | 21.562 | 45.844 | 119.181 | 262.723 | 20.0 | 1314 |
| mixed-150k-mod | 150000 | 0 | 68.434 | 129.432 | 260.226 | 351.369 | 14.6 | 1918 |
| mobs-25k-mod | 25000 | 0 | 3165.384 | 3287.491 | 3463.449 | 3586.475 | 0.3 | 1365 |
| mobs-25k-native-mod | 25000 | 0 | 29.013 | 58.688 | 138.743 | 196.081 | 20.0 | 1345 |
| mobs-25k-native | 25000 | 0 | 793.123 | 909.292 | 1031.207 | 1087.067 | 1.3 | 1485 |
| spread-100k-mod | 100000 | 0 | 48.646 | 77.053 | 188.307 | 319.210 | 20.0 | 2126 |
| spread-100k | 100000 | 0 | 384.744 | 471.780 | 587.465 | 653.079 | 2.6 | 2238 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

