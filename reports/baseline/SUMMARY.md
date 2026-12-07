# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 61.259 | 99.754 | 161.210 | 205.700 | 16.3 | 1063 |
| mobs-25k | 25000 | 0 | 415.040 | 495.468 | 591.208 | 689.613 | 2.4 | 1243 |
| mixed-150k | 150000 | 0 | 556.455 | 759.430 | 951.787 | 1084.608 | 1.8 | 2066 |
| items-100k-mod | 100000 | 0 | 10.294 | 19.418 | 76.400 | 155.872 | 20.0 | 1371 |
| mixed-150k-mod | 150000 | 0 | 49.598 | 76.588 | 196.707 | 346.696 | 20.0 | 1976 |
| mobs-25k-mod | 25000 | 0 | 2385.317 | 2526.812 | 2703.722 | 2736.830 | 0.4 | 1868 |
| mobs-25k-native-mod | 25000 | 0 | 21.435 | 43.412 | 113.527 | 122.814 | 20.0 | 1366 |
| mobs-25k-native | 25000 | 0 | 404.655 | 476.443 | 597.078 | 645.591 | 2.5 | 1456 |
| spread-100k-mod | 100000 | 0 | 47.814 | 80.383 | 193.343 | 306.070 | 20.0 | 2292 |
| spread-100k | 100000 | 0 | 359.898 | 445.435 | 557.240 | 711.034 | 2.8 | 1850 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

