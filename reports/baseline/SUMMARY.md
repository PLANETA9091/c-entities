# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 97.726 | 126.816 | 181.625 | 225.105 | 10.2 | 898 |
| mobs-25k | 25000 | 0 | 357.390 | 424.720 | 482.966 | 530.855 | 2.8 | 1056 |
| mixed-150k | 150000 | 0 | 713.220 | 840.601 | 1044.902 | 1166.749 | 1.4 | 1750 |
| items-100k-mod | 100000 | 0 | 55.938 | 89.711 | 202.998 | 294.492 | 17.9 | 1464 |
| mixed-150k-mod | 150000 | 0 | 121.568 | 169.728 | 290.837 | 397.986 | 8.2 | 1963 |
| mobs-25k-mod | 25000 | 0 | 345.534 | 568.481 | 729.364 | 901.899 | 2.9 | 1635 |
| mobs-25k-native-mod | 25000 | 0 | 36.025 | 62.574 | 160.014 | 198.714 | 20.0 | 1918 |
| mobs-25k-native | 25000 | 0 | 418.532 | 511.872 | 588.823 | 617.309 | 2.4 | 1888 |
| spread-100k-mod | 100000 | 0 | 58.389 | 111.640 | 207.516 | 255.820 | 17.1 | 2128 |
| spread-100k | 100000 | 0 | 389.105 | 475.780 | 579.535 | 644.786 | 2.6 | 2519 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

