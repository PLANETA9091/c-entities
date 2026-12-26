# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 67.428 | 89.345 | 149.583 | 158.272 | 14.8 | 1118 |
| mobs-25k | 25000 | 0 | 506.002 | 572.694 | 610.930 | 646.628 | 2.0 | 1247 |
| mixed-150k | 150000 | 0 | 445.620 | 583.461 | 808.153 | 1018.496 | 2.2 | 3171 |
| items-100k-mod | 100000 | 0 | 19.668 | 27.516 | 98.627 | 173.097 | 20.0 | 1459 |
| mixed-150k-mod | 150000 | 0 | 58.072 | 72.520 | 176.904 | 275.832 | 17.2 | 1999 |
| mobs-25k-mod | 25000 | 0 | 2654.291 | 2746.134 | 2922.487 | 2968.947 | 0.4 | 1447 |
| mobs-25k-native-mod | 25000 | 0 | 26.371 | 35.248 | 104.293 | 133.338 | 20.0 | 1471 |
| mobs-25k-native | 25000 | 0 | 569.440 | 638.360 | 705.394 | 768.361 | 1.8 | 2344 |
| spread-100k-mod | 100000 | 0 | 42.948 | 64.857 | 122.630 | 162.719 | 20.0 | 2375 |
| spread-100k | 100000 | 0 | 381.708 | 450.847 | 548.571 | 608.313 | 2.6 | 1958 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

