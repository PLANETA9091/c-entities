# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 57.534 | 96.722 | 154.762 | 249.518 | 17.4 | 1509 |
| mobs-25k | 25000 | 0 | 514.952 | 585.784 | 660.601 | 726.726 | 1.9 | 1633 |
| mixed-150k | 150000 | 0 | 467.715 | 642.619 | 869.129 | 932.376 | 2.1 | 3077 |
| items-100k-mod | 100000 | 0 | 10.638 | 20.413 | 78.712 | 123.917 | 20.0 | 1547 |
| mixed-150k-mod | 150000 | 0 | 56.714 | 94.178 | 215.723 | 414.219 | 17.6 | 2324 |
| mobs-25k-mod | 25000 | 0 | 3028.629 | 3148.364 | 3343.653 | 3560.958 | 0.3 | 1777 |
| mobs-25k-native-mod | 25000 | 0 | 21.046 | 50.994 | 108.157 | 198.675 | 20.0 | 1414 |
| mobs-25k-native | 25000 | 0 | 413.821 | 495.840 | 614.207 | 741.544 | 2.4 | 1737 |
| spread-100k-mod | 100000 | 0 | 53.643 | 101.015 | 223.199 | 378.121 | 18.6 | 2161 |
| spread-100k | 100000 | 0 | 447.974 | 544.161 | 657.690 | 712.714 | 2.2 | 2044 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

