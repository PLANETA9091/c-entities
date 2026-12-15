# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 68.088 | 83.705 | 145.174 | 186.654 | 14.7 | 1841 |
| mobs-25k | 25000 | 0 | 478.200 | 591.636 | 655.218 | 734.164 | 2.1 | 1306 |
| mixed-150k | 150000 | 0 | 698.059 | 854.847 | 1058.293 | 1218.885 | 1.4 | 1945 |
| items-100k-mod | 100000 | 0 | 1.987 | 2.689 | 175.938 | 418.024 | 20.0 | 1711 |
| mixed-150k-mod | 150000 | 0 | 29.956 | 84.367 | 279.857 | 717.221 | 20.0 | 1827 |
| mobs-25k-mod | 25000 | 0 | 2.753 | 3.755 | 182.163 | 332.620 | 20.0 | 1290 |
| mobs-25k-native-mod | 25000 | 0 | 19.683 | 45.246 | 420.541 | 976.964 | 20.0 | 1360 |
| mobs-25k-native | 25000 | 0 | 530.812 | 637.221 | 712.845 | 770.768 | 1.9 | 1532 |
| spread-100k-mod | 100000 | 0 | 17.257 | 51.302 | 267.844 | 423.889 | 20.0 | 2159 |
| spread-100k | 100000 | 0 | 345.211 | 433.839 | 515.909 | 592.960 | 2.9 | 2399 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

