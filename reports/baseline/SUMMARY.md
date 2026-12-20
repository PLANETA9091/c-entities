# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 106.843 | 156.050 | 212.297 | 263.430 | 9.4 | 1758 |
| mobs-25k | 25000 | 0 | 551.244 | 661.640 | 730.648 | 867.530 | 1.8 | 1186 |
| mixed-150k | 150000 | 0 | 638.701 | 772.027 | 997.392 | 1144.901 | 1.6 | 3034 |
| items-100k-mod | 100000 | 0 | 65.900 | 123.929 | 239.550 | 413.351 | 15.2 | 1695 |
| mixed-150k-mod | 150000 | 0 | 135.617 | 190.788 | 383.760 | 435.500 | 7.4 | 2609 |
| mobs-25k-mod | 25000 | 0 | 511.064 | 726.326 | 894.850 | 1050.801 | 2.0 | 2071 |
| mobs-25k-native-mod | 25000 | 0 | 50.803 | 133.943 | 237.415 | 284.998 | 19.7 | 1442 |
| mobs-25k-native | 25000 | 0 | 530.885 | 640.591 | 716.268 | 821.344 | 1.9 | 1712 |
| spread-100k-mod | 100000 | 0 | 53.041 | 80.541 | 172.134 | 246.299 | 18.9 | 2386 |
| spread-100k | 100000 | 0 | 417.931 | 500.250 | 616.233 | 695.508 | 2.4 | 2805 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

