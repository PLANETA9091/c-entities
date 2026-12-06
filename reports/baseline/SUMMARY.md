# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 70.729 | 127.239 | 195.485 | 253.637 | 14.1 | 1679 |
| mobs-25k | 25000 | 0 | 420.134 | 521.857 | 638.565 | 795.285 | 2.4 | 1538 |
| mixed-150k | 150000 | 0 | 613.281 | 938.445 | 1280.000 | 1585.352 | 1.6 | 2859 |
| items-100k-mod | 100000 | 0 | 16.616 | 33.004 | 104.763 | 220.513 | 20.0 | 1292 |
| mixed-150k-mod | 150000 | 0 | 63.547 | 117.766 | 261.957 | 394.869 | 15.7 | 1854 |
| mobs-25k-mod | 25000 | 0 | 2527.341 | 2761.456 | 2949.808 | 3086.460 | 0.4 | 1358 |
| mobs-25k-native-mod | 25000 | 0 | 20.240 | 39.653 | 120.003 | 286.260 | 20.0 | 1308 |
| mobs-25k-native | 25000 | 0 | 549.985 | 626.930 | 705.086 | 1010.840 | 1.8 | 1573 |
| spread-100k-mod | 100000 | 0 | 48.446 | 74.742 | 192.671 | 381.635 | 20.0 | 2100 |
| spread-100k | 100000 | 0 | 425.958 | 512.088 | 609.240 | 753.584 | 2.3 | 1867 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

