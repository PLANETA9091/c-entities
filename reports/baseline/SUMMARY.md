# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 71.062 | 123.829 | 191.143 | 244.618 | 14.1 | 848 |
| mobs-25k | 25000 | 0 | 408.685 | 484.716 | 605.600 | 730.631 | 2.4 | 1135 |
| mixed-150k | 150000 | 0 | 620.570 | 848.121 | 1098.103 | 1201.915 | 1.6 | 2271 |
| items-100k-mod | 100000 | 0 | 15.494 | 28.131 | 97.291 | 252.046 | 20.0 | 1223 |
| mixed-150k-mod | 150000 | 0 | 60.004 | 111.581 | 222.710 | 356.203 | 16.7 | 1910 |
| mobs-25k-mod | 25000 | 0 | 2375.785 | 2472.918 | 2632.556 | 2686.529 | 0.4 | 1406 |
| mobs-25k-native-mod | 25000 | 0 | 17.763 | 30.166 | 103.672 | 141.965 | 20.0 | 1329 |
| mobs-25k-native | 25000 | 0 | 305.861 | 368.781 | 471.282 | 562.994 | 3.3 | 1699 |
| spread-100k-mod | 100000 | 0 | 43.621 | 73.920 | 166.800 | 236.045 | 20.0 | 2077 |
| spread-100k | 100000 | 0 | 319.402 | 419.224 | 530.728 | 600.378 | 3.1 | 1870 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

