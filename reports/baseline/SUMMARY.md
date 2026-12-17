# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 100.390 | 117.932 | 182.555 | 230.684 | 10.0 | 1473 |
| mobs-25k | 25000 | 0 | 391.300 | 483.781 | 538.721 | 571.009 | 2.6 | 1333 |
| mixed-150k | 150000 | 0 | 762.250 | 929.452 | 1194.418 | 1488.116 | 1.3 | 3126 |
| items-100k-mod | 100000 | 0 | 62.339 | 101.213 | 248.847 | 321.725 | 16.0 | 1288 |
| mixed-150k-mod | 150000 | 0 | 140.165 | 226.632 | 433.517 | 485.004 | 7.1 | 2335 |
| mobs-25k-mod | 25000 | 0 | 1979.821 | 2475.862 | 2656.616 | 2730.244 | 0.5 | 1660 |
| mobs-25k-native-mod | 25000 | 0 | 47.648 | 66.465 | 246.107 | 259.767 | 20.0 | 1733 |
| mobs-25k-native | 25000 | 0 | 532.221 | 654.628 | 718.576 | 737.848 | 1.9 | 938 |
| spread-100k-mod | 100000 | 0 | 64.302 | 96.334 | 239.770 | 381.900 | 15.6 | 2512 |
| spread-100k | 100000 | 0 | 420.573 | 516.685 | 608.778 | 692.152 | 2.4 | 2729 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

