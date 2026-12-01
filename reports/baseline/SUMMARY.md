# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 74.655 | 123.745 | 177.224 | 322.264 | 13.4 | 2101 |
| mobs-25k | 25000 | 0 | 511.566 | 597.998 | 700.393 | 855.339 | 2.0 | 1894 |
| mixed-150k | 150000 | 0 | 566.338 | 786.140 | 1058.581 | 1156.887 | 1.8 | 1944 |
| items-100k-mod | 100000 | 0 | 14.979 | 28.027 | 106.484 | 242.226 | 20.0 | 1207 |
| mixed-150k-mod | 150000 | 0 | 75.466 | 142.039 | 278.307 | 375.441 | 13.3 | 1894 |
| mobs-25k-mod | 25000 | 0 | 3152.616 | 3309.782 | 3507.115 | 3578.314 | 0.3 | 1847 |
| mobs-25k-native-mod | 25000 | 0 | 19.680 | 38.519 | 111.861 | 186.105 | 20.0 | 1401 |
| mobs-25k-native | 25000 | 0 | 538.826 | 607.909 | 687.905 | 818.019 | 1.9 | 1297 |
| spread-100k-mod | 100000 | 0 | 51.643 | 88.507 | 202.876 | 384.423 | 19.4 | 2132 |
| spread-100k | 100000 | 0 | 536.763 | 635.269 | 740.611 | 813.676 | 1.9 | 1782 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

