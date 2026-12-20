# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 94.425 | 120.708 | 189.568 | 241.201 | 10.6 | 921 |
| mobs-25k | 25000 | 0 | 456.552 | 556.101 | 624.167 | 726.372 | 2.2 | 1246 |
| mixed-150k | 150000 | 0 | 785.474 | 939.865 | 1173.089 | 1284.868 | 1.3 | 3255 |
| items-100k-mod | 100000 | 0 | 52.604 | 80.440 | 208.323 | 236.992 | 19.0 | 1530 |
| mixed-150k-mod | 150000 | 0 | 133.521 | 203.748 | 401.070 | 547.714 | 7.5 | 2065 |
| mobs-25k-mod | 25000 | 0 | 356.332 | 522.829 | 656.616 | 699.706 | 2.8 | 2321 |
| mobs-25k-native-mod | 25000 | 0 | 44.914 | 85.780 | 213.596 | 252.009 | 20.0 | 1441 |
| mobs-25k-native | 25000 | 0 | 453.781 | 551.398 | 625.546 | 674.455 | 2.2 | 1867 |
| spread-100k-mod | 100000 | 0 | 63.862 | 103.469 | 231.703 | 251.814 | 15.7 | 2260 |
| spread-100k | 100000 | 0 | 477.648 | 589.546 | 680.648 | 781.552 | 2.1 | 1685 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

