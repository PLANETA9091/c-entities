#!/usr/bin/env bash
# b103 — the γ read-back applier shard belt proof harness.
#
# Extracts the b103 ia= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the armed ok shape PASS, the /arm (the shard never ran — the
# sparse legs) PASS, the all-zero planned on mixed-200k FATAL (a dead
# shard), the BAD (the worker throw / the slice mismatch — the
# missed-write class) FATAL, the missing snapshot FATAL, the opt-out clean
# shape PASS, the opt-out dirty counters FATAL, the armed-off-state FATAL
# (the b185 lesson: a silent refusal kept vanilla behind a PASS once),
# and the token coexistence PASS (the b85 token-collision lesson: the ia=
# token must not shadow or be shadowed by the wl=/rf=/wf= tokens).
#
# Usage: b103_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b103_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b103 belt block VERBATIM from the YAML ---
awk '/# b103 - the γ READ-BACK APPLIER SHARD belt/{f=1}
     f{print}
     f && /ia= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b103_block.sh"
[ -s "$WORK/b103_block.sh" ] || { echo "SIM-FATAL: the b103 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; IAI="$4"
CE_IAPPLY_INPUT="$IAI"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b103_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC IAI log-fixture expected
  local tag="$1" m="$2" sc="$3" iai="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$iai" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { # $1 = the fixture index, $2 = the hooks@ tail line (a UNIQUE file per fixture)
  printf 'boot line\n%s\n' "$2" > "$WORK/log_tmp_$1"
  echo "$WORK/log_tmp_$1"
}

# the fixtures (the hooks@ tail line carries the ia= token with the
# LEADING-SPACE anchor — the b85 lesson)
L_OK=$(mklog 1 'hooks@ t=400 r6=11040447/495463/ok wl=22749757/22749757/ok ia=44213769/12870098/587/0/ok rf=3/0/0/5408/ok sr=1/0/0/0/0')
L_ARM=$(mklog 2 'hooks@ t=400 r6=10/0/ok wl=0/0/arm ia=0/0/0/0/arm rf=0/0/0/2/arm')
L_DEAD=$(mklog 3 'hooks@ t=400 r6=1/0/ok wl=0/0/arm ia=0/0/0/0/arm')
L_BAD=$(mklog 4 'hooks@ t=400 ia=44213769/12870098/587/1/BAD')
L_OFF=$(mklog 5 'hooks@ t=400 ia=0/0/0/0/off')
L_OFFDIRTY=$(mklog 6 'hooks@ t=400 ia=5/0/1/0/off')
L_ARMED_OFFSTATE=$(mklog 7 'hooks@ t=400 ia=0/0/0/0/off')
L_ZERO200=$(mklog 8 'hooks@ t=400 ia=0/0/0/0/ok')
L_COEX=$(mklog 9 'hooks@ t=400 ia=44213769/12870098/587/0/ok')

run_case "armed-ok-mixed200k"    on  mixed-200k true  "$L_OK"           PASS
run_case "armed-ok-sparse"       on  items-100k  true  "$L_OK"           PASS
run_case "armed-arm-sparse"      on  mobs-25k    true  "$L_ARM"          PASS
run_case "armed-off-state"       on  mixed-200k  true  "$L_ARMED_OFFSTATE" DIE
run_case "armed-zero-mixed200k"  on  mixed-200k  true  "$L_ZERO200"      DIE
run_case "bad-worker-throw"      on  mixed-200k  true  "$L_BAD"          DIE
run_case "snapshot-missing"      on  mixed-200k  true  "$L_DEAD"         DIE
run_case "off-clean"             on  mixed-200k  false "$L_OFF"          PASS
run_case "off-dirty"             on  mixed-200k  false "$L_OFFDIRTY"     DIE
run_case "off-bad-counters"      on  mixed-200k  false "$L_BAD"          DIE
run_case "token-coexistence"     on  mixed-200k  true  "$L_COEX"         PASS
run_case "module-off-guard"      off mixed-200k  true  "$L_BAD"          PASS

echo "b103 sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ] || exit 1
exit 0
