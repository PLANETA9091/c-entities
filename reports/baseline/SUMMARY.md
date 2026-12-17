# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 96.718 | 122.507 | 184.844 | 252.836 | 10.3 | 1963 |
| mobs-25k | 25000 | 0 | 430.724 | 524.914 | 581.484 | 614.936 | 2.3 | 2101 |
| mixed-150k | 150000 | 0 | 633.169 | 783.018 | 1029.947 | 1198.797 | 1.6 | 3022 |
| items-100k-mod | 100000 | 0 | 54.437 | 71.922 | 212.174 | 307.869 | 18.4 | 1342 |
| mixed-150k-mod | 150000 | 0 | 142.116 | 213.017 | 414.386 | 483.638 | 7.0 | 2473 |
| mobs-25k-mod | 25000 | 0 | 2013.998 | 2495.412 | 2690.708 | 2856.339 | 0.5 | 1472 |
| mobs-25k-native-mod | 25000 | 0 | 41.494 | 55.332 | 197.332 | 238.638 | 20.0 | 1665 |
| mobs-25k-native | 25000 | 0 | 503.789 | 606.203 | 651.250 | 708.138 | 2.0 | 866 |
| spread-100k-mod | 100000 | 0 | 57.504 | 109.977 | 202.067 | 247.856 | 17.4 | 2313 |
| spread-100k | 100000 | 0 | 354.281 | 423.945 | 513.077 | 572.160 | 2.8 | 2296 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

