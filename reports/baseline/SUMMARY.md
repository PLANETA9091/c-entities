# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 73.392 | 126.573 | 191.818 | 279.156 | 13.6 | 1701 |
| mobs-25k | 25000 | 0 | 414.119 | 494.600 | 590.266 | 776.479 | 2.4 | 1106 |
| mixed-150k | 150000 | 0 | 637.345 | 970.797 | 1346.952 | 1593.609 | 1.6 | 2566 |
| items-100k-mod | 100000 | 0 | 23.684 | 60.861 | 128.182 | 243.476 | 20.0 | 1232 |
| mixed-150k-mod | 150000 | 0 | 64.340 | 116.078 | 257.113 | 449.076 | 15.5 | 1849 |
| mobs-25k-mod | 25000 | 0 | 2488.643 | 2634.826 | 2786.531 | 2898.546 | 0.4 | 1708 |
| mobs-25k-native-mod | 25000 | 0 | 31.365 | 59.451 | 140.669 | 236.429 | 20.0 | 1376 |
| mobs-25k-native | 25000 | 0 | 782.418 | 888.957 | 963.078 | 1012.513 | 1.3 | 1563 |
| spread-100k-mod | 100000 | 0 | 52.724 | 91.210 | 214.305 | 397.771 | 19.0 | 2029 |
| spread-100k | 100000 | 0 | 540.954 | 639.780 | 731.888 | 823.465 | 1.8 | 2360 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

