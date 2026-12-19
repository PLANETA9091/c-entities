#!/usr/bin/env bash
# b92 — the A2 R6-core tracker verdict fork belt proof harness.
#
# Extracts the b92 r6= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the empty fork on mixed-200k FATAL (a dead fork), the BAD
# (err>0) FATAL, the state-not-ok FATAL, the missing snapshot FATAL, the
# opt-out clean shape PASS, the opt-out dirty counters FATAL, the
# items-leg enq=0 PASS (only the goal-scale leg asserts the enq), the
# sm= token coexistence PASS (the b85 token-collision lesson: the r6=
# token must not shadow or be shadowed by the sm=/csm=/tpar= tokens).
#
# Usage: b92_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b92_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b92 belt block VERBATIM from the YAML ---
awk '/# b92 - the A2 R6-core verdict fork belt/{f=1}
     f{print}
     f && /r6 counters dirty with the fork off/{getline; print}
     f && /r6= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b92_block.sh"
[ -s "$WORK/b92_block.sh" ] || { echo "SIM-FATAL: the b92 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; R6I="$4"
CE_R6CORE_INPUT="$R6I"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b92_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC R6I log-fixture expected
  local tag="$1" m="$2" sc="$3" r6i="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$r6i" 2>&1); rc=$?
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
# 1. the healthy armed pair on the goal scale (enq>0, /ok)
L1=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/1892300/253300/0/ok sm=43000/1500/0/ok/w44500 tpar=0/0/0/0/off desync=0')
run_case "armed-ok-mixed200k" on mixed-200k true "$L1" PASS
# 2. the empty fork on the goal scale FATAL (a dead fork)
L2=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=0/0/0/0/ok sm=0/44500/0/ok/w0 desync=0')
run_case "armed-empty-FATAL" on mixed-200k true "$L2" DIE
# 3. the BAD latch (err>0) FATAL
L3=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=100/90/8/2/BAD sm=43000/1500/0/ok/w44500 desync=0')
run_case "armed-err-FATAL" on mixed-200k true "$L3" DIE
# 4. the state-not-ok FATAL (armed but /off — the env lost the arm)
L4=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=100/90/8/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "armed-off-FATAL" on mixed-200k true "$L4" DIE
# 5. the missing snapshot FATAL
L5=$(mklog 'hooks@800: tsk=10200/34300/0/ok desync=0')
run_case "missing-FATAL" on mixed-200k true "$L5" DIE
# 6. the opt-out clean shape PASS
L6=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=0/0/0/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "optout-clean-PASS" on mixed-200k false "$L6" PASS
# 7. the opt-out dirty counters FATAL
L7=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=100/90/8/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "optout-dirty-FATAL" on mixed-200k false "$L7" DIE
# 8. the items leg enq=0 PASS (only the goal scale asserts the enq)
L8=$(mklog 'hooks@800: tsk=10/2/0/ok r6=0/0/0/0/ok sm=0/2100/0/ok/w0 desync=0')
run_case "items-enq0-PASS" on items-100k true "$L8" PASS
# 9. the token-collision guard: the sm= gate still matches the line that
#    carries r6= (the b85 lesson — the r6= token must not shadow sm=)
L9=$(mklog 'hooks@800: tsk=10/2/0/ok r6=2145600/1892300/253300/0/ok sm=100/100/0/ok/w200 desync=0')
SMBLOCK=$(awk '/# b91 - the tracker serve-mirror belt/{f=1}
     f{print}
     f && /sm counters dirty with the mirror off/{getline; print; exit;}' "$YAML" > "$WORK/b91_block.sh"; cat "$WORK/b91_block.sh")
cat > "$WORK/both.sh" <<'HDR2'
set -e
M="$1"; SC="$2"; LOG="$3"; SMI="$4"; R6I="$5"
CE_SMIRROR_INPUT="$SMI"
CE_R6CORE_INPUT="$R6I"
if [ "$M" = "on" ]; then
HDR2
cat "$WORK/b91_block.sh" >> "$WORK/both.sh"
cat "$WORK/b92_block.sh" >> "$WORK/both.sh"
cat >> "$WORK/both.sh" <<'FTR2'
fi
echo "CASE-PASS"
FTR2
out=$(bash "$WORK/both.sh" on mixed-200k "$L9" true true 2>&1); rc=$?
if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
  echo "ok   token-collision-PASS"; PASS=$((PASS+1))
else
  echo "FAIL token-collision-PASS (rc=$rc: $(echo "$out" | tail -1))"; FAIL=$((FAIL+1))
fi

echo "b92 belt sim: $PASS pass / $FAIL fail"
[ "$FAIL" -eq 0 ] || exit 1
