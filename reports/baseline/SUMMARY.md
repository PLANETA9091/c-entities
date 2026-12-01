# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 71.823 | 124.379 | 179.806 | 240.085 | 13.9 | 946 |
| mobs-25k | 25000 | 0 | 570.702 | 653.363 | 759.149 | 1165.993 | 1.8 | 1855 |
| mixed-150k | 150000 | 0 | 502.868 | 745.563 | 1076.763 | 1210.374 | 2.0 | 3250 |
| items-100k-mod | 100000 | 0 | 13.099 | 24.965 | 98.616 | 368.071 | 20.0 | 1208 |
| mixed-150k-mod | 150000 | 0 | 63.930 | 108.627 | 265.316 | 438.142 | 15.6 | 2198 |
| mobs-25k-mod | 25000 | 0 | 3098.317 | 3284.851 | 3515.690 | 3690.298 | 0.3 | 1868 |
| mobs-25k-native-mod | 25000 | 0 | 20.046 | 38.354 | 110.514 | 162.757 | 20.0 | 1270 |
| mobs-25k-native | 25000 | 0 | 539.586 | 606.336 | 699.910 | 849.470 | 1.9 | 1274 |
| spread-100k-mod | 100000 | 0 | 45.853 | 78.858 | 181.077 | 291.512 | 20.0 | 2208 |
| spread-100k | 100000 | 0 | 396.916 | 497.204 | 608.021 | 673.120 | 2.5 | 1945 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

