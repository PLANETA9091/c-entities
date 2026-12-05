# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 73.836 | 122.156 | 181.098 | 244.462 | 13.5 | 1206 |
| mobs-25k | 25000 | 0 | 489.109 | 559.030 | 692.546 | 829.068 | 2.0 | 1378 |
| mixed-150k | 150000 | 0 | 593.441 | 800.407 | 1109.145 | 1329.674 | 1.7 | 2132 |
| items-100k-mod | 100000 | 0 | 16.352 | 29.820 | 99.491 | 204.019 | 20.0 | 1312 |
| mixed-150k-mod | 150000 | 0 | 62.557 | 108.684 | 251.757 | 401.870 | 16.0 | 1981 |
| mobs-25k-mod | 25000 | 0 | 3058.947 | 3219.740 | 3416.926 | 3503.823 | 0.3 | 1643 |
| mobs-25k-native-mod | 25000 | 0 | 21.781 | 45.159 | 116.691 | 241.290 | 20.0 | 1448 |
| mobs-25k-native | 25000 | 0 | 492.004 | 560.450 | 656.186 | 1005.273 | 2.0 | 1068 |
| spread-100k-mod | 100000 | 0 | 40.913 | 64.895 | 158.986 | 298.469 | 20.0 | 2120 |
| spread-100k | 100000 | 0 | 422.035 | 539.629 | 652.112 | 726.180 | 2.4 | 1947 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

