# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 68.473 | 109.789 | 171.907 | 217.602 | 14.6 | 1960 |
| mobs-25k | 25000 | 0 | 519.264 | 596.977 | 673.432 | 839.855 | 1.9 | 1363 |
| mixed-150k | 150000 | 0 | 495.918 | 668.760 | 856.304 | 966.857 | 2.0 | 3241 |
| items-100k-mod | 100000 | 0 | 14.059 | 29.010 | 102.857 | 253.610 | 20.0 | 1458 |
| mixed-150k-mod | 150000 | 0 | 56.614 | 89.249 | 228.551 | 342.597 | 17.7 | 1968 |
| mobs-25k-mod | 25000 | 0 | 3037.415 | 3171.937 | 3362.216 | 3649.871 | 0.3 | 1603 |
| mobs-25k-native-mod | 25000 | 0 | 20.239 | 42.010 | 111.524 | 220.533 | 20.0 | 1238 |
| mobs-25k-native | 25000 | 0 | 388.618 | 460.612 | 594.233 | 654.084 | 2.6 | 979 |
| spread-100k-mod | 100000 | 0 | 55.181 | 106.409 | 226.640 | 361.074 | 18.1 | 2223 |
| spread-100k | 100000 | 0 | 502.501 | 591.159 | 698.938 | 854.882 | 2.0 | 1942 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

