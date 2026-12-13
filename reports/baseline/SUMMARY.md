# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 90.435 | 113.732 | 180.011 | 222.226 | 11.1 | 1467 |
| mobs-25k | 25000 | 0 | 405.405 | 495.687 | 577.399 | 622.630 | 2.5 | 2149 |
| mixed-150k | 150000 | 0 | 595.501 | 718.221 | 918.228 | 1046.702 | 1.7 | 2393 |
| items-100k-mod | 100000 | 0 | 49.132 | 72.872 | 183.078 | 302.817 | 20.0 | 1698 |
| mixed-150k-mod | 150000 | 0 | 129.018 | 169.279 | 366.725 | 424.305 | 7.8 | 2032 |
| mobs-25k-mod | 25000 | 0 | 1941.703 | 2375.976 | 2507.438 | 2625.342 | 0.5 | 1788 |
| mobs-25k-native-mod | 25000 | 0 | 27.650 | 41.309 | 100.326 | 155.331 | 20.0 | 1439 |
| mobs-25k-native | 25000 | 0 | 501.231 | 595.019 | 652.290 | 694.336 | 2.0 | 998 |
| spread-100k-mod | 100000 | 0 | 62.222 | 91.402 | 195.041 | 251.943 | 16.1 | 2169 |
| spread-100k | 100000 | 0 | 403.976 | 498.199 | 625.375 | 715.171 | 2.5 | 2744 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

