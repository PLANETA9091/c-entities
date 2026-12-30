#!/usr/bin/env bash
# Linux, prebuilt dependencies from local-bench.sh. Run the entire workload
# (Paper, native workers and bot) inside a single transient user service.
set -euo pipefail
cd "$(dirname "$0")/.."
run="${RUN_NAME:-mixed-200k-$(date +%Y%m%d-%H%M%S)}"
[[ "$run" =~ ^[A-Za-z0-9_-]+$ && ! -e bench/$run ]] || { echo "Use a fresh RUN_NAME" >&2; exit 1; }
port="${BOT_PORT:-25585}"
[[ "$port" =~ ^[1-9][0-9]{3,4}$ && "$port" -le 65535 ]] || exit 1
python3 - "$port" <<'PY'
import socket,sys
with socket.socket() as s:
    s.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
    s.bind(("127.0.0.1", int(sys.argv[1])))
PY
mkdir -p "bench/$run/server"
if [[ -f build/paperboot/cache/mojang_26.3.jar ]]; then
    mkdir -p "bench/$run/server/cache"
    cp build/paperboot/cache/mojang_26.3.jar "bench/$run/server/cache/"
fi

# Retain the historical profile for comparisons. The lean profile turns
# off optional telemetry while keeping the workload and optimizer switches.
bench_diagnostics="${BENCH_DIAGNOSTICS:-1}"
[[ "$bench_diagnostics" == 0 || "$bench_diagnostics" == 1 ]] || {
    echo "BENCH_DIAGNOSTICS must be 0 or 1" >&2
    exit 1
}
# Explicit b179 mixed-200k switches. Several workflow dispatch defaults
# disable optimizations that were enabled for the reference run.
flags=(
    CE_SP_FAST=1 CE_QSWEEP=1 CE_WLIST=1 CE_TBATCH=1 CE_PGF="$bench_diagnostics" CE_STAND_EPOCH=1 CE_QMAP=1
    CE_SP_MEMO=1 CE_STAND_REG=1 CE_SMIRROR=1 CE_R6CORE=1 CE_TRC="$bench_diagnostics" CE_PUSH_GATE=96
    CE_ACTQ=0 CE_REGION=0 CE_QGC=1 CRUSSTY_SYSTEM_GC=force CE_R6CORE_N=4 CE_LATCH=1
    CE_RFREEZE=1 CE_SEMIRR=1 CE_SLANE=1 CE_SFORK=0 CE_TESEC=1 CE_ASTAMP=0 CE_NM_ALIVE=0
    CE_WFORK=1 CE_VRDIET=1 CE_SITM=0 CE_SBB=1 CE_SCANSET=1 CE_TLANE=1 CE_DRNPACK=1
    CE_SVRFY=1 CE_CADK="$bench_diagnostics" CE_VLSN=1 CE_MVSRV=1 CE_ISRV=1 CE_RGCEN="$bench_diagnostics" CE_TTW="$bench_diagnostics" CE_AENT=1
    CE_REG="$bench_diagnostics" CE_VC_FIELD=0 CE_INSIDE=0
)
cpu_args=()
if [[ -n "${CE_CPUS:-}" ]]; then cpu_args=(-p "AllowedCPUs=$CE_CPUS"); fi
systemd-run --user --wait --pipe --collect --working-directory="$PWD" \
    -p CPUQuota=400% "${cpu_args[@]}" -p "MemoryMax=${CE_MEMORY_MAX:-7G}" \
    -p MemorySwapMax=0 -p RuntimeMaxSec=1800 -p KillMode=control-group \
    --setenv="PATH=$PATH" /usr/bin/env "${flags[@]}" \
    RUN_NAME="$run" BOT_HOST=127.0.0.1 BOT_PORT="$port" \
    MODULE="${MODULE:-on}" SCALE="${SCALE:-200000}" AREA=300 PCT_ITEMS=0.7 PCT_STANDS=0.2 \
    ITEM_STACK_SIZE="${ITEM_STACK_SIZE:-1}" ITEM_DROP_HEIGHT="${ITEM_DROP_HEIGHT:-0}" \
    FILL_TICKS="${FILL_TICKS:-400}" WARMUP_TICKS="${WARMUP_TICKS:-100}" MEASURE_TICKS="${MEASURE_TICKS:-300}" \
    CE_NATIVE_MOB=1 CE_WVERD=1 DESPAWN=0 RUN_TIMEOUT=850 \
    RUN_JFR="${RUN_JFR:-}" XMS=2G XMX=8G \
    EXTRA_JVM="-XX:ActiveProcessorCount=4 -Dcentities.quietFuse=false ${CE_JVM_FLAGS:-}" \
    bash scripts/local-bench.sh
check_args=()
if [[ "${REQUIRE_TARGET:-0}" == 1 ]]; then check_args+=(--require-target); fi
if [[ -n "${TARGET_MSPT:-}" ]]; then check_args+=(--require-target --target-mspt "$TARGET_MSPT"); fi
python3 scripts/check-local-200k.py "bench/$run/results" "${MODULE:-on}" "${SCALE:-200000}" "${ITEM_STACK_SIZE:-1}" \
    --measure "${MEASURE_TICKS:-300}" --drop-height "${ITEM_DROP_HEIGHT:-0}" "${check_args[@]}"
