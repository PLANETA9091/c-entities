# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 84.027 | 100.145 | 161.178 | 191.414 | 11.9 | 2123 |
| mobs-25k | 25000 | 0 | 522.771 | 637.871 | 716.917 | 756.425 | 1.9 | 1023 |
| mixed-150k | 150000 | 0 | 712.928 | 868.741 | 1094.612 | 1240.591 | 1.4 | 2046 |
| items-100k-mod | 100000 | 0 | 53.607 | 88.049 | 207.024 | 245.728 | 18.7 | 1546 |
| mixed-150k-mod | 150000 | 0 | 130.900 | 174.194 | 395.854 | 452.651 | 7.6 | 2084 |
| mobs-25k-mod | 25000 | 0 | 2741.687 | 3457.925 | 4102.225 | 4503.967 | 0.4 | 2059 |
| mobs-25k-native-mod | 25000 | 0 | 42.592 | 60.417 | 206.925 | 230.757 | 20.0 | 1701 |
| mobs-25k-native | 25000 | 0 | 572.878 | 686.652 | 756.762 | 842.896 | 1.7 | 1566 |
| spread-100k-mod | 100000 | 0 | 76.389 | 136.397 | 261.062 | 340.537 | 13.1 | 2116 |
| spread-100k | 100000 | 0 | 532.902 | 633.407 | 772.816 | 1069.446 | 1.9 | 2151 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

