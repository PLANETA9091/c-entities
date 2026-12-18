#!/usr/bin/env bash
# b91 — the tracker serve-mirror belt proof harness.
#
# Extracts the b91 sm= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE anchor
# — "csm=" contains "sm=" as a substring, the b85 belt-token lesson), the
# empty serve on mixed-200k FATAL (a dead capture), the BAD latch FATAL,
# the state-not-ok FATAL, the missing snapshot FATAL, the opt-out clean
# shape PASS, the opt-out dirty counters FATAL, the items-leg serve=0 PASS
# (only the goal-scale leg asserts the serve).
#
# Usage: b91_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b91_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b91 belt block VERBATIM from the YAML ---
# start: the b91 comment line; end: the else-branch dirty-check's closing
# line + the block's fi (the getline prints the matched line and one more —
# the b79 awk shape).
awk '/# b91 - the tracker serve-mirror belt/{f=1}
     f{print}
     f && /sm counters dirty with the mirror off/{getline; print; exit;}' "$YAML" \
  > "$WORK/b91_block.sh"
[ -s "$WORK/b91_block.sh" ] || { echo "SIM-FATAL: the b91 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; SMI="$4"
CE_SMIRROR_INPUT="$SMI"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b91_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC SMI log-fixture expected
  local tag="$1" m="$2" sc="$3" smi="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$smi" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $(echo "$out" | tail -1 | cut -c1-60))"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag (rc=$rc: $(echo "$out" | tail -2 | head -1 | cut -c1-70))"; FAIL=$((FAIL+1))
}

mklog() { # $1 = the hooks@ tail line; echoes the fixture path
  printf 'boot line\n%s\n' "$1" > "$WORK/log_tmp"
  echo "$WORK/log_tmp"
}

# --- the case matrix ---
L1=$(mklog 'hooks@800: tsk=10200/34300/0/ok sm=43000/1500/0/ok/w44500 rinf=342013/0/83/0/ok csm=12291951/0/3000/0/ok desync=0')
run_case "armed-200k-healthy-PASS"   on mixed-200k true  "$L1" PASS
L2=$(mklog 'hooks@800: tsk=10200/34300/0/ok sm=0/44500/0/ok/w0 rinf=342013/0/83/0/ok desync=0')
run_case "armed-200k-dead-capture-DIE" on mixed-200k true "$L2" DIE
L3=$(mklog 'hooks@800: tsk=10200/34300/0/ok sm=100/100/5/BAD/w200 rinf=342013/0/83/0/ok desync=0')
run_case "armed-BAD-latch-DIE"       on mixed-200k true  "$L3" DIE
L4=$(mklog 'hooks@800: tsk=10200/34300/0/ok sm=100/100/0/off/w200 rinf=342013/0/83/0/ok desync=0')
run_case "armed-state-off-DIE"       on mixed-200k true  "$L4" DIE
L5=$(mklog 'hooks@800: tsk=10200/34300/0/ok rinf=342013/0/83/0/ok desync=0')
run_case "missing-snapshot-DIE"      on mixed-200k true  "$L5" DIE
L6=$(mklog 'hooks@800: csm=12291951/0/3000/0/ok desync=0')
run_case "csm-substring-no-match-DIE" on mixed-200k true "$L6" DIE
L7=$(mklog 'hooks@800: tsk=10/2/0/ok sm=0/2100/0/ok/w0 desync=0')
run_case "armed-items-leg-serve0-PASS" on items-100k true "$L7" PASS
L8=$(mklog 'hooks@800: tsk=10/2/0/ok sm=0/0/0/off/w0 desync=0')
run_case "optout-clean-PASS"         on mixed-200k false "$L8" PASS
L9=$(mklog 'hooks@800: tsk=10/2/0/ok sm=100/100/0/ok/w200 desync=0')
run_case "optout-dirty-DIE"          on mixed-200k false "$L9" DIE

echo "b91 belt sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ] || exit 1
