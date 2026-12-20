# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 102.966 | 122.596 | 202.463 | 234.347 | 9.7 | 861 |
| mobs-25k | 25000 | 0 | 517.566 | 614.265 | 667.644 | 703.159 | 1.9 | 1142 |
| mixed-150k | 150000 | 0 | 659.726 | 772.032 | 973.998 | 1043.849 | 1.5 | 3060 |
| items-100k-mod | 100000 | 0 | 53.232 | 71.818 | 223.119 | 349.836 | 18.8 | 1438 |
| mixed-150k-mod | 150000 | 0 | 128.042 | 178.406 | 389.380 | 471.876 | 7.8 | 2198 |
| mobs-25k-mod | 25000 | 0 | 470.041 | 727.862 | 891.272 | 1009.664 | 2.1 | 1714 |
| mobs-25k-native-mod | 25000 | 0 | 44.190 | 66.981 | 217.936 | 281.936 | 20.0 | 1450 |
| mobs-25k-native | 25000 | 0 | 503.013 | 606.785 | 655.950 | 709.227 | 2.0 | 1402 |
| spread-100k-mod | 100000 | 0 | 54.373 | 92.970 | 215.790 | 245.626 | 18.4 | 2335 |
| spread-100k | 100000 | 0 | 402.086 | 488.258 | 572.876 | 653.415 | 2.5 | 2586 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

