# Baseline profile of Paper 26.3 (no optimizations)

Measured on GitHub Actions (ubuntu-latest, 4 vCPU), JFR enabled (~2-5% overhead, identical across runs).

| run | entities | block entities | MSPT p50 | p90 | p99 | max, ms | TPS est. | heap, MB |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| items-100k | 100000 | 0 | 68.399 | 89.028 | 162.794 | 205.927 | 14.6 | 1635 |
| mobs-25k | 25000 | 0 | 754.487 | 864.672 | 958.043 | 1047.564 | 1.3 | 1968 |
| mixed-150k | 150000 | 0 | 645.886 | 831.803 | 1069.337 | 1173.589 | 1.5 | 2862 |
| items-100k-mod | 100000 | 0 | 19.894 | 30.832 | 104.402 | 197.055 | 20.0 | 1532 |
| mixed-150k-mod | 150000 | 0 | 56.349 | 70.092 | 148.389 | 252.565 | 17.7 | 2066 |
| mobs-25k-mod | 25000 | 0 | 2930.623 | 3242.492 | 3581.429 | 3751.197 | 0.3 | 2193 |
| mobs-25k-native-mod | 25000 | 0 | 22.703 | 31.348 | 108.058 | 152.750 | 20.0 | 1462 |
| mobs-25k-native | 25000 | 0 | 516.235 | 584.481 | 654.411 | 683.260 | 1.9 | 1006 |
| spread-100k-mod | 100000 | 0 | 59.808 | 79.945 | 175.812 | 213.872 | 16.7 | 2174 |
| spread-100k | 100000 | 0 | 510.990 | 633.042 | 775.194 | 980.094 | 2.0 | 1958 |

Per-run reports: `reports/baseline/<run>/REPORT.md`; raw data: `baseline.json` in run artifacts.

