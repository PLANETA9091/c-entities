# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 72.343 | 132.559 | 193.589 | 337.731 | 13.8 | 2783 |
| mobs-25k | 25000 | 0 | 535.487 | 589.642 | 659.092 | 817.116 | 1.9 | 1449 |
| mixed-150k | 150000 | 0 | 649.986 | 994.241 | 1408.131 | 1591.146 | 1.5 | 2589 |
| items-100k-mod | 100000 | 0 | 15.616 | 31.002 | 101.548 | 210.757 | 20.0 | 1418 |
| mixed-150k-mod | 150000 | 0 | 65.230 | 115.337 | 250.165 | 449.189 | 15.3 | 1916 |
| mobs-25k-mod | 25000 | 0 | 3078.354 | 3379.649 | 3560.803 | 3736.208 | 0.3 | 1961 |
| mobs-25k-native-mod | 25000 | 0 | 18.228 | 33.416 | 106.154 | 129.943 | 20.0 | 1407 |
| mobs-25k-native | 25000 | 0 | 331.925 | 403.576 | 483.797 | 574.428 | 3.0 | 1046 |
| spread-100k-mod | 100000 | 0 | 67.032 | 168.416 | 287.894 | 513.530 | 14.9 | 2153 |
| spread-100k | 100000 | 0 | 592.443 | 681.977 | 807.120 | 909.613 | 1.7 | 1812 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

