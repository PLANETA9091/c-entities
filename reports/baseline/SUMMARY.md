# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 96.333 | 130.378 | 186.042 | 232.358 | 10.4 | 976 |
| mobs-25k | 25000 | 0 | 584.366 | 708.131 | 774.929 | 816.762 | 1.7 | 1529 |
| mixed-150k | 150000 | 0 | 706.119 | 833.692 | 1041.283 | 1152.407 | 1.4 | 2259 |
| items-100k-mod | 100000 | 0 | 60.516 | 83.362 | 248.438 | 374.562 | 16.5 | 1504 |
| mixed-150k-mod | 150000 | 0 | 128.704 | 184.262 | 383.810 | 427.390 | 7.8 | 2124 |
| mobs-25k-mod | 25000 | 0 | 2783.951 | 3452.117 | 3688.645 | 3875.082 | 0.4 | 1634 |
| mobs-25k-native-mod | 25000 | 0 | 39.067 | 64.810 | 152.572 | 246.017 | 20.0 | 1617 |
| mobs-25k-native | 25000 | 0 | 412.771 | 498.781 | 562.793 | 586.661 | 2.4 | 1241 |
| spread-100k-mod | 100000 | 0 | 54.462 | 91.807 | 196.109 | 219.193 | 18.4 | 2406 |
| spread-100k | 100000 | 0 | 403.830 | 491.096 | 576.890 | 687.067 | 2.5 | 2642 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

