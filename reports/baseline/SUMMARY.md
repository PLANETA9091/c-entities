# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 78.138 | 96.122 | 160.644 | 224.511 | 12.8 | 1349 |
| mobs-25k | 25000 | 0 | 542.087 | 654.331 | 753.720 | 796.613 | 1.8 | 988 |
| mixed-150k | 150000 | 0 | 590.334 | 714.119 | 877.054 | 1032.978 | 1.7 | 2723 |
| items-100k-mod | 100000 | 0 | 57.269 | 78.165 | 219.275 | 304.571 | 17.5 | 1533 |
| mixed-150k-mod | 150000 | 0 | 134.014 | 189.376 | 306.545 | 525.269 | 7.5 | 1984 |
| mobs-25k-mod | 25000 | 0 | 498.723 | 746.541 | 999.704 | 1085.584 | 2.0 | 1663 |
| mobs-25k-native-mod | 25000 | 0 | 41.196 | 62.244 | 182.086 | 229.953 | 20.0 | 1375 |
| mobs-25k-native | 25000 | 0 | 419.008 | 502.195 | 549.630 | 605.014 | 2.4 | 959 |
| spread-100k-mod | 100000 | 0 | 75.236 | 168.226 | 296.626 | 547.378 | 13.3 | 2226 |
| spread-100k | 100000 | 0 | 521.383 | 645.826 | 773.296 | 923.540 | 1.9 | 2052 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

