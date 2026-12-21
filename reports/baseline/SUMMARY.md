# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 86.812 | 105.830 | 170.991 | 234.161 | 11.5 | 960 |
| mobs-25k | 25000 | 0 | 336.874 | 404.105 | 460.858 | 519.172 | 3.0 | 2418 |
| mixed-150k | 150000 | 0 | 600.371 | 727.378 | 905.761 | 1044.186 | 1.7 | 2916 |
| items-100k-mod | 100000 | 0 | 58.919 | 77.528 | 229.160 | 256.009 | 17.0 | 1595 |
| mixed-150k-mod | 150000 | 0 | 129.066 | 179.846 | 385.990 | 464.464 | 7.7 | 2070 |
| mobs-25k-mod | 25000 | 0 | 357.277 | 572.826 | 709.048 | 850.720 | 2.8 | 1660 |
| mobs-25k-native-mod | 25000 | 0 | 39.045 | 65.408 | 144.308 | 243.939 | 20.0 | 1595 |
| mobs-25k-native | 25000 | 0 | 419.289 | 506.339 | 562.485 | 664.804 | 2.4 | 1422 |
| spread-100k-mod | 100000 | 0 | 52.180 | 80.572 | 212.207 | 297.633 | 19.2 | 2131 |
| spread-100k | 100000 | 0 | 396.649 | 482.863 | 566.655 | 644.252 | 2.5 | 2507 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

