#!/usr/bin/env bash
# b95 — the ACTIVATION QUERY SERVE belt proof harness.
#
# Extracts the b95 aq= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the healthy armed shape on the goal scale (served>0,
# /ok), the zero-served FATAL (a dead serve), the opt-out clean shape
# PASS, the opt-out dirty counters FATAL, the missing snapshot FATAL,
# the wf=/pg= token coexistence PASS (the b85 token-collision lesson).
#
# Usage: b95_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b95_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

awk '/# b95 - the ACTIVATION QUERY SERVE belt/{f=1}
     f{print}
     f && /aq counters dirty with the serve off/{getline; print}
     f && /aq= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b95_block.sh"
[ -s "$WORK/b95_block.sh" ] || { echo "SIM-FATAL: the b95 block not found"; exit 1; }

cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; AQI="$4"
CE_ACTQ_INPUT="$AQI"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b95_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC AQI log-fixture expected
  local tag="$1" m="$2" sc="$3" aqi="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$aqi" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { printf 'boot line\n%s\n' "$1" > "$WORK/log_tmp"; echo "$WORK/log_tmp"; }

# 1. the healthy armed shape on the goal scale (served>0, /ok)
L1=$(mklog 'hooks@800: aq=596/12/38/ok pg=4123/187/ok wf=109800000/78000000/1200/4500/31000000/0/ok desync=0')
run_case "armed-ok-mixed200k" on mixed-200k true "$L1" PASS
# 2. the zero-served FATAL on the goal scale (a dead serve)
L2=$(mklog 'hooks@800: aq=0/0/0/ok pg=4123/187/ok desync=0')
run_case "armed-empty-FATAL" on mixed-200k true "$L2" DIE
# 3. the opt-out clean shape PASS
L3=$(mklog 'hooks@800: aq=0/0/0/off pg=4123/187/ok wf=0/0/0/0/0/0/off desync=0')
run_case "optout-clean-PASS" on mixed-200k false "$L3" PASS
# 4. the opt-out dirty counters FATAL
L4=$(mklog 'hooks@800: aq=100/2/1/off pg=0/0/ok desync=0')
run_case "optout-dirty-FATAL" on mixed-200k false "$L4" DIE
# 5. the missing snapshot FATAL
L5=$(mklog 'hooks@800: pg=100/50/ok desync=0')
run_case "missing-FATAL" on mixed-200k true "$L5" DIE
# 6. the token-collision guard: the wf= gate still matches the line that
#    carries aq= (the b85 lesson — the aq= token must not shadow wf=)
L6=$(mklog 'hooks@800: aq=596/12/38/ok wf=109800000/78000000/1200/4500/31000000/0/ok sm=100/100/0/ok/w200 desync=0')
WFBLOCK=$(awk '/# b93 - the PHASE-3 walk-verdict fork belt/{f=1}
     f{print}
     f && /wf counters dirty with the fork off/{getline; print}
     f && /wf= snapshot missing/{getline; print; exit;}' "$YAML" > "$WORK/b93_block.sh"; cat "$WORK/b93_block.sh")
cat > "$WORK/both.sh" <<'HDR2'
set -e
M="$1"; SC="$2"; LOG="$3"; WFI="$4"; R6I="$5"; AQI="$6"
CE_WFORK_INPUT="$WFI"
CE_R6CORE_INPUT="$R6I"
CE_ACTQ_INPUT="$AQI"
if [ "$M" = "on" ]; then
HDR2
cat "$WORK/b93_block.sh" >> "$WORK/both.sh"
cat "$WORK/b95_block.sh" >> "$WORK/both.sh"
cat >> "$WORK/both.sh" <<'FTR2'
fi
echo "CASE-PASS"
FTR2
out=$(bash "$WORK/both.sh" on mixed-200k "$L6" true true true 2>&1); rc=$?
if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
  echo "ok   token-collision-PASS"; PASS=$((PASS+1))
else
  echo "FAIL token-collision-PASS (rc=$rc: $(echo "$out" | tail -1))"; FAIL=$((FAIL+1))
fi

echo "b95 belt sim: $PASS pass / $FAIL fail"
[ "$FAIL" -eq 0 ] || exit 1
