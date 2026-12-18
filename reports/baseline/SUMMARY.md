# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 95.723 | 115.493 | 182.090 | 247.914 | 10.4 | 2176 |
| mobs-25k | 25000 | 0 | 563.152 | 680.486 | 758.098 | 773.817 | 1.8 | 1121 |
| mixed-150k | 150000 | 0 | 534.779 | 680.958 | 909.166 | 1097.189 | 1.9 | 2521 |
| items-100k-mod | 100000 | 0 | 58.357 | 80.996 | 238.025 | 341.906 | 17.1 | 1376 |
| mixed-150k-mod | 150000 | 0 | 130.641 | 187.007 | 394.012 | 455.400 | 7.7 | 2123 |
| mobs-25k-mod | 25000 | 0 | 2699.465 | 3316.105 | 3548.454 | 3675.616 | 0.4 | 1524 |
| mobs-25k-native-mod | 25000 | 0 | 43.315 | 63.182 | 194.023 | 217.348 | 20.0 | 1642 |
| mobs-25k-native | 25000 | 0 | 712.684 | 862.136 | 932.874 | 1017.746 | 1.4 | 1718 |
| spread-100k-mod | 100000 | 0 | 64.457 | 97.735 | 251.109 | 356.016 | 15.5 | 2637 |
| spread-100k | 100000 | 0 | 497.138 | 607.832 | 728.357 | 805.369 | 2.0 | 1799 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

