# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 68.461 | 105.716 | 157.237 | 212.348 | 14.6 | 1131 |
| mobs-25k | 25000 | 0 | 424.988 | 504.882 | 601.562 | 782.382 | 2.4 | 1771 |
| mixed-150k | 150000 | 0 | 584.970 | 773.321 | 1107.770 | 1211.797 | 1.7 | 1962 |
| items-100k-mod | 100000 | 0 | 13.040 | 22.689 | 91.997 | 203.491 | 20.0 | 1521 |
| mixed-150k-mod | 150000 | 0 | 62.048 | 109.713 | 246.812 | 419.356 | 16.1 | 1818 |
| mobs-25k-mod | 25000 | 0 | 2536.554 | 2638.072 | 2860.578 | 2927.816 | 0.4 | 1605 |
| mobs-25k-native-mod | 25000 | 0 | 20.196 | 42.635 | 115.462 | 210.934 | 20.0 | 1418 |
| mobs-25k-native | 25000 | 0 | 529.583 | 596.638 | 670.521 | 804.491 | 1.9 | 1573 |
| spread-100k-mod | 100000 | 0 | 49.444 | 76.729 | 205.414 | 359.966 | 20.0 | 1972 |
| spread-100k | 100000 | 0 | 448.166 | 536.374 | 649.725 | 800.053 | 2.2 | 1834 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

