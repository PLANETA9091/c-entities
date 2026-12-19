#!/usr/bin/env bash
# b93 — the PHASE-3 walk-verdict fork belt proof harness.
#
# Extracts the b93 wf= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the empty fork on mixed-200k FATAL (a dead fork), the BAD
# (err>0) FATAL, the state-not-ok FATAL, the missing snapshot FATAL, the
# opt-out clean shape PASS, the opt-out dirty counters FATAL, the
# items-leg forked=0 PASS (only the goal-scale leg asserts the forked),
# the wfork-true-r6core-false off-shape PASS (the pool absent — the reuse
# story), the r6= token coexistence PASS (the b85 token-collision lesson:
# the wf= token must not shadow or be shadowed by the r6=/sm= tokens).
#
# Usage: b93_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b93_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b93 belt block VERBATIM from the YAML ---
awk '/# b93 - the PHASE-3 walk-verdict fork belt/{f=1}
     f{print}
     f && /wf counters dirty with the fork off/{getline; print}
     f && /wf= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b93_block.sh"
[ -s "$WORK/b93_block.sh" ] || { echo "SIM-FATAL: the b93 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; WFI="$4"; R6I="$5"
CE_WFORK_INPUT="$WFI"
CE_R6CORE_INPUT="$R6I"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b93_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC WFI R6I log-fixture expected
  local tag="$1" m="$2" sc="$3" wfi="$4" r6i="$5" fixture="$6" exp="$7"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$wfi" "$r6i" 2>&1); rc=$?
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
# 1. the healthy armed pair on the goal scale (forked>0, /ok)
L1=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/1892300/253300/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok sm=43000/1500/0/ok/w44500 desync=0')
run_case "armed-ok-mixed200k" on mixed-200k true true "$L1" PASS
# 2. the empty fork on the goal scale FATAL (a dead fork)
L2=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/1892300/253300/0/ok wf=0/0/0/0/0/0/ok sm=0/44500/0/ok/w0 desync=0')
run_case "armed-empty-FATAL" on mixed-200k true true "$L2" DIE
# 3. the BAD latch (err>0) FATAL
L3=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/0/0/0/ok wf=109800000/78000000/1200/4500/31000000/2/BAD sm=43000/1500/0/ok/w44500 desync=0')
run_case "armed-err-FATAL" on mixed-200k true true "$L3" DIE
# 4. the state-not-ok FATAL (armed but /off — the env lost the arm)
L4=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/0/0/0/ok wf=109800000/78000000/1200/4500/31000000/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "armed-off-FATAL" on mixed-200k true true "$L4" DIE
# 5. the missing snapshot FATAL
L5=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/0/0/0/ok desync=0')
run_case "missing-FATAL" on mixed-200k true true "$L5" DIE
# 6. the opt-out clean shape PASS
L6=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/0/0/0/ok wf=0/0/0/0/0/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "optout-clean-PASS" on mixed-200k false true "$L6" PASS
# 7. the opt-out dirty counters FATAL
L7=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/0/0/0/ok wf=100/90/8/2/0/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "optout-dirty-FATAL" on mixed-200k false true "$L7" DIE
# 8. the items leg forked=0 PASS (only the goal scale asserts the forked)
L8=$(mklog 'hooks@800: tsk=10/2/0/ok r6=0/0/0/0/ok wf=0/0/0/0/0/0/ok sm=0/2100/0/ok/w0 desync=0')
run_case "items-forked0-PASS" on items-100k true true "$L8" PASS
# 9. wfork=true with r6core=false: the pool absent -> the off shape PASS
L9=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=0/0/0/0/off wf=0/0/0/0/0/0/off sm=43000/1500/0/ok/w44500 desync=0')
run_case "wf-on-r6-off-PASS" on mixed-200k true false "$L9" PASS
# 10. the token-collision guard: the r6= gate still matches the line that
#     carries wf= (the b85 lesson — the wf= token must not shadow r6=)
L10=$(mklog 'hooks@800: tsk=10/2/0/ok r6=2145600/1892300/253300/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok sm=100/100/0/ok/w200 desync=0')
R6BLOCK=$(awk '/# b92 - the A2 R6-core verdict fork belt/{f=1}
     f{print}
     f && /r6 counters dirty with the fork off/{getline; print}
     f && /r6= snapshot missing/{getline; print; exit;}' "$YAML" > "$WORK/b92_block.sh"; cat "$WORK/b92_block.sh")
cat > "$WORK/both.sh" <<'HDR2'
set -e
M="$1"; SC="$2"; LOG="$3"; R6I="$4"; WFI="$5"
CE_R6CORE_INPUT="$R6I"
CE_WFORK_INPUT="$WFI"
if [ "$M" = "on" ]; then
HDR2
cat "$WORK/b92_block.sh" >> "$WORK/both.sh"
cat "$WORK/b93_block.sh" >> "$WORK/both.sh"
cat >> "$WORK/both.sh" <<'FTR2'
fi
echo "CASE-PASS"
FTR2
out=$(bash "$WORK/both.sh" on mixed-200k "$L10" true true 2>&1); rc=$?
if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
  echo "ok   token-collision-PASS"; PASS=$((PASS+1))
else
  echo "FAIL token-collision-PASS (rc=$rc: $(echo "$out" | tail -1))"; FAIL=$((FAIL+1))
fi

echo "b93 belt sim: $PASS pass / $FAIL fail"
[ "$FAIL" -eq 0 ] || exit 1
