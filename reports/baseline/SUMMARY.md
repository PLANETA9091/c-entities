# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 66.783 | 132.670 | 197.753 | 272.949 | 15.0 | 2009 |
| mobs-25k | 25000 | 0 | 493.808 | 568.852 | 675.683 | 731.089 | 2.0 | 1932 |
| mixed-150k | 150000 | 0 | 398.442 | 547.731 | 721.909 | 870.942 | 2.5 | 2759 |
| items-100k-mod | 100000 | 0 | 23.153 | 61.575 | 114.904 | 322.241 | 20.0 | 1292 |
| mixed-150k-mod | 150000 | 0 | 56.666 | 94.982 | 215.671 | 302.850 | 17.6 | 1816 |
| mobs-25k-mod | 25000 | 0 | 2598.089 | 2698.883 | 2852.639 | 2926.843 | 0.4 | 1368 |
| mobs-25k-native-mod | 25000 | 0 | 22.659 | 45.713 | 112.675 | 152.536 | 20.0 | 1349 |
| mobs-25k-native | 25000 | 0 | 489.867 | 583.794 | 674.129 | 715.421 | 2.0 | 1003 |
| spread-100k-mod | 100000 | 0 | 57.318 | 101.710 | 226.494 | 375.145 | 17.4 | 2191 |
| spread-100k | 100000 | 0 | 460.822 | 546.756 | 656.775 | 779.348 | 2.2 | 2271 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

