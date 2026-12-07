# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 74.012 | 133.790 | 202.651 | 259.959 | 13.5 | 2449 |
| mobs-25k | 25000 | 0 | 545.521 | 621.809 | 760.914 | 896.069 | 1.8 | 1825 |
| mixed-150k | 150000 | 0 | 465.846 | 650.998 | 857.218 | 958.324 | 2.1 | 3051 |
| items-100k-mod | 100000 | 0 | 23.920 | 55.925 | 119.534 | 252.190 | 20.0 | 1362 |
| mixed-150k-mod | 150000 | 0 | 62.122 | 105.580 | 226.007 | 309.926 | 16.1 | 1929 |
| mobs-25k-mod | 25000 | 0 | 2808.704 | 2969.946 | 3183.444 | 3249.363 | 0.4 | 1562 |
| mobs-25k-native-mod | 25000 | 0 | 26.738 | 47.390 | 127.891 | 220.537 | 20.0 | 1303 |
| mobs-25k-native | 25000 | 0 | 512.390 | 593.709 | 703.933 | 857.998 | 2.0 | 2209 |
| spread-100k-mod | 100000 | 0 | 57.296 | 112.241 | 207.809 | 228.629 | 17.5 | 2094 |
| spread-100k | 100000 | 0 | 545.750 | 631.601 | 740.966 | 807.353 | 1.8 | 2364 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

