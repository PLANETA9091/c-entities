# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 104.251 | 137.683 | 199.109 | 286.329 | 9.6 | 869 |
| mobs-25k | 25000 | 0 | 418.913 | 513.546 | 570.881 | 627.131 | 2.4 | 1701 |
| mixed-150k | 150000 | 0 | 753.060 | 911.095 | 1159.521 | 1425.623 | 1.3 | 3040 |
| items-100k-mod | 100000 | 0 | 57.118 | 94.745 | 210.200 | 233.939 | 17.5 | 1300 |
| mixed-150k-mod | 150000 | 0 | 169.078 | 279.345 | 531.785 | 610.724 | 5.9 | 2293 |
| mobs-25k-mod | 25000 | 0 | 1909.139 | 2274.913 | 2460.653 | 2660.029 | 0.5 | 1958 |
| mobs-25k-native-mod | 25000 | 0 | 35.021 | 54.906 | 125.468 | 191.127 | 20.0 | 1506 |
| mobs-25k-native | 25000 | 0 | 402.935 | 479.547 | 533.053 | 623.311 | 2.5 | 1472 |
| spread-100k-mod | 100000 | 0 | 69.774 | 127.769 | 230.419 | 283.456 | 14.3 | 2350 |
| spread-100k | 100000 | 0 | 502.338 | 668.922 | 797.149 | 899.578 | 2.0 | 1893 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

