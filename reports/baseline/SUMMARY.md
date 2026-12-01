# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 82.766 | 140.690 | 212.402 | 360.858 | 12.1 | 2475 |
| mobs-25k | 25000 | 0 | 559.343 | 637.359 | 753.099 | 882.063 | 1.8 | 1939 |
| mixed-150k | 150000 | 0 | 460.055 | 627.971 | 809.320 | 928.812 | 2.2 | 3079 |
| items-100k-mod | 100000 | 0 | 16.725 | 35.582 | 116.092 | 221.837 | 20.0 | 1235 |
| mixed-150k-mod | 150000 | 0 | 58.761 | 100.267 | 215.677 | 262.719 | 17.0 | 1931 |
| mobs-25k-mod | 25000 | 0 | 2963.436 | 3083.411 | 3287.489 | 3367.929 | 0.3 | 1869 |
| mobs-25k-native-mod | 25000 | 0 | 24.835 | 56.655 | 112.892 | 246.169 | 20.0 | 1332 |
| mobs-25k-native | 25000 | 0 | 740.112 | 830.533 | 914.937 | 1000.295 | 1.4 | 1837 |
| spread-100k-mod | 100000 | 0 | 48.902 | 78.413 | 218.192 | 402.129 | 20.0 | 2156 |
| spread-100k | 100000 | 0 | 355.749 | 458.978 | 570.833 | 639.095 | 2.8 | 1627 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

