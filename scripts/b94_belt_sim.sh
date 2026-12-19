#!/usr/bin/env bash
# b94 — the R5-deep push-gate belt proof harness.
#
# Extracts the b94 pg= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the healthy armed shapes (any serve/decline split — the b35
# lesson: assert the SHAPE, never the workload), the state-not-ok FATAL on
# the module leg, the missing snapshot FATAL, the wf= coexistence PASS
# (the b85 token-collision lesson: the pg= token must not shadow or be
# shadowed by the wf=/r6=/sm= tokens).
#
# Usage: b94_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b94_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/# b94 - the R5-deep push-gate belt/{f=1}
     f{print}
     f && /pg= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b94_block.sh"
[ -s "$WORK/b94_block.sh" ] || { echo "SIM-FATAL: the b94 block not found"; exit 1; }

cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b94_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC log-fixture expected
  local tag="$1" m="$2" sc="$3" fixture="$4" exp="$5"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { printf 'boot line\n%s\n' "$1" > "$WORK/log_tmp"; echo "$WORK/log_tmp"; }

# 1. the healthy armed shape on the goal scale (both counters populated)
L1=$(mklog 'hooks@800: pg=4123/187/ok wf=109800000/78000000/1200/4500/31000000/0/ok r6=2145600/1892300/253300/0/ok desync=0')
run_case "armed-goal-shape" on mixed-200k "$L1" PASS
# 2. the zero/zero shape (the empty serves + the gate declines both zero —
#    the workload-dependent split is legitimate)
L2=$(mklog 'hooks@800: pg=0/0/ok wf=0/0/0/0/0/0/off r6=0/0/0/0/off desync=0')
run_case "zero-shape-PASS" on mixed-200k "$L2" PASS
# 3. the state-not-ok FATAL (the module leg with /off — the property lost)
L3=$(mklog 'hooks@800: pg=4123/187/off wf=109800000/0/0/0/0/0/ok desync=0')
run_case "armed-off-FATAL" on mixed-200k "$L3" DIE
# 4. the missing snapshot FATAL
L4=$(mklog 'hooks@800: wf=109800000/0/0/0/0/0/ok desync=0')
run_case "missing-FATAL" on mixed-200k "$L4" DIE
# 5. the token-collision guard: the wf= gate still matches the line that
#    carries pg= (the b85 lesson — the pg= token must not shadow wf=)
L5=$(mklog 'hooks@800: pg=100/50/ok wf=109800000/78000000/1200/4500/31000000/0/ok sm=100/100/0/ok/w200 desync=0')
WFBLOCK=$(awk '/# b93 - the PHASE-3 walk-verdict fork belt/{f=1}
     f{print}
     f && /wf counters dirty with the fork off/{getline; print}
     f && /wf= snapshot missing/{getline; print; exit;}' "$YAML" > "$WORK/b93_block.sh"; cat "$WORK/b93_block.sh")
cat > "$WORK/both.sh" <<'HDR2'
set -e
M="$1"; SC="$2"; LOG="$3"; WFI="$4"; R6I="$5"
CE_WFORK_INPUT="$WFI"
CE_R6CORE_INPUT="$R6I"
if [ "$M" = "on" ]; then
HDR2
cat "$WORK/b93_block.sh" >> "$WORK/both.sh"
cat "$WORK/b94_block.sh" >> "$WORK/both.sh"
cat >> "$WORK/both.sh" <<'FTR2'
fi
echo "CASE-PASS"
FTR2
out=$(bash "$WORK/both.sh" on mixed-200k "$L5" true true 2>&1); rc=$?
if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
  echo "ok   token-collision-PASS"; PASS=$((PASS+1))
else
  echo "FAIL token-collision-PASS (rc=$rc: $(echo "$out" | tail -1))"; FAIL=$((FAIL+1))
fi

echo "b94 belt sim: $PASS pass / $FAIL fail"
[ "$FAIL" -eq 0 ] || exit 1
