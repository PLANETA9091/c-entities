# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 90.601 | 110.823 | 170.172 | 222.709 | 11.0 | 1661 |
| mobs-25k | 25000 | 0 | 411.300 | 496.504 | 553.769 | 576.507 | 2.4 | 1219 |
| mixed-150k | 150000 | 0 | 657.986 | 782.507 | 998.660 | 1226.047 | 1.5 | 3124 |
| items-100k-mod | 100000 | 0 | 49.583 | 73.663 | 206.867 | 256.288 | 20.0 | 1721 |
| mixed-150k-mod | 150000 | 0 | 145.426 | 227.426 | 424.743 | 477.758 | 6.9 | 1864 |
| mobs-25k-mod | 25000 | 0 | 1956.011 | 2438.146 | 2618.080 | 2913.793 | 0.5 | 2116 |
| mobs-25k-native-mod | 25000 | 0 | 42.536 | 57.520 | 213.539 | 263.878 | 20.0 | 1762 |
| mobs-25k-native | 25000 | 0 | 576.326 | 694.238 | 756.098 | 783.711 | 1.7 | 1575 |
| spread-100k-mod | 100000 | 0 | 65.165 | 112.207 | 233.514 | 321.724 | 15.3 | 2369 |
| spread-100k | 100000 | 0 | 400.273 | 485.182 | 582.271 | 646.503 | 2.5 | 2696 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

