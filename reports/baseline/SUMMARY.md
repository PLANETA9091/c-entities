# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 101.289 | 121.017 | 187.419 | 320.981 | 9.9 | 1346 |
| mobs-25k | 25000 | 0 | 417.592 | 491.867 | 551.050 | 637.560 | 2.4 | 1444 |
| mixed-150k | 150000 | 0 | 739.245 | 892.317 | 1119.853 | 1386.402 | 1.4 | 3156 |
| items-100k-mod | 100000 | 0 | 61.713 | 82.458 | 252.311 | 304.626 | 16.2 | 1290 |
| mixed-150k-mod | 150000 | 0 | 151.055 | 249.545 | 483.652 | 645.817 | 6.6 | 2187 |
| mobs-25k-mod | 25000 | 0 | 1986.356 | 2392.019 | 2580.228 | 2719.525 | 0.5 | 1654 |
| mobs-25k-native-mod | 25000 | 0 | 40.841 | 59.305 | 182.443 | 197.357 | 20.0 | 1493 |
| mobs-25k-native | 25000 | 0 | 560.576 | 673.073 | 758.077 | 810.552 | 1.8 | 1942 |
| spread-100k-mod | 100000 | 0 | 53.964 | 77.037 | 189.353 | 204.912 | 18.5 | 2202 |
| spread-100k | 100000 | 0 | 427.957 | 503.813 | 609.872 | 648.651 | 2.3 | 1778 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

