# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 73.375 | 134.820 | 191.464 | 234.801 | 13.6 | 1928 |
| mobs-25k | 25000 | 0 | 566.838 | 643.954 | 748.488 | 930.444 | 1.8 | 1886 |
| mixed-150k | 150000 | 0 | 645.816 | 907.635 | 1291.691 | 1619.231 | 1.5 | 2348 |
| items-100k-mod | 100000 | 0 | 23.336 | 55.251 | 112.686 | 266.807 | 20.0 | 1545 |
| mixed-150k-mod | 150000 | 0 | 66.290 | 112.543 | 289.174 | 459.467 | 15.1 | 2024 |
| mobs-25k-mod | 25000 | 0 | 3167.044 | 3276.924 | 3480.092 | 3568.095 | 0.3 | 1874 |
| mobs-25k-native-mod | 25000 | 0 | 22.541 | 42.442 | 113.471 | 165.680 | 20.0 | 1327 |
| mobs-25k-native | 25000 | 0 | 498.814 | 575.096 | 683.395 | 804.881 | 2.0 | 1440 |
| spread-100k-mod | 100000 | 0 | 47.623 | 78.675 | 188.639 | 257.374 | 20.0 | 2399 |
| spread-100k | 100000 | 0 | 326.614 | 426.993 | 535.181 | 650.928 | 3.1 | 1885 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

