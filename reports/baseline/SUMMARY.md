# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 59.518 | 101.880 | 153.532 | 184.210 | 16.8 | 1842 |
| mobs-25k | 25000 | 0 | 407.383 | 485.099 | 619.638 | 686.634 | 2.5 | 2176 |
| mixed-150k | 150000 | 0 | 464.959 | 647.513 | 839.605 | 991.108 | 2.2 | 3092 |
| items-100k-mod | 100000 | 0 | 11.948 | 23.793 | 91.518 | 191.590 | 20.0 | 1425 |
| mixed-150k-mod | 150000 | 0 | 58.518 | 100.157 | 225.196 | 365.221 | 17.1 | 1833 |
| mobs-25k-mod | 25000 | 0 | 2385.115 | 2549.183 | 2729.199 | 2881.155 | 0.4 | 1914 |
| mobs-25k-native-mod | 25000 | 0 | 25.538 | 51.980 | 126.418 | 254.443 | 20.0 | 1302 |
| mobs-25k-native | 25000 | 0 | 736.794 | 818.667 | 926.278 | 1071.772 | 1.4 | 1055 |
| spread-100k-mod | 100000 | 0 | 48.951 | 81.177 | 186.470 | 266.103 | 20.0 | 2206 |
| spread-100k | 100000 | 0 | 514.839 | 606.369 | 705.835 | 797.797 | 1.9 | 2351 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

