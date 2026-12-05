#!/usr/bin/env bash
# b39 — the flight-105 belt-placement proof harness.
#
# Reproduces the flight-105 death on the OLD placement (the b37 belt outside
# the M=on guard: unset $LOG on the OFF leg -> grep: : No such file or
# directory -> bash -e kills the step) and proves the NEW placement (the b37
# belt INSIDE the M=on guard, extracted VERBATIM from the fixed YAML) passes
# the same case and grades the intended verdict matrix (the b37 7/7 style).
#
# Usage: b39_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b39_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b37 belt block VERBATIM from the fixed YAML ---
# start: the b39-annotated b37 comment line; end: the else-branch assert line
# plus its closing fi (the block's own last line inside the guard).
awk '/# b37 — the wave15.1 slice-2 belt, both directions — and/{f=1}
     f{print}
     /wvl counters dirty with the list off/{getline; print; exit}' "$YAML" \
  > "$WORK/b37_block.sh"
[ -s "$WORK/b37_block.sh" ] || { echo "SIM-FATAL: the b37 block not found"; exit 1; }

# harness NEW: the block sits INSIDE the M=on guard (the fixed placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; CE_WVLIST_INPUT="${2:-false}"; LOG="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b37_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

# harness OLD: the block OUTSIDE the guard (the b37 placement, verbatim)
cat > "$WORK/old.sh" <<'HDR'
set -e
M="$1"; CE_WVLIST_INPUT="${2:-false}"; LOG="$3"
HDR
cat "$WORK/b37_block.sh" >> "$WORK/old.sh"
cat >> "$WORK/old.sh" <<'FTR'
echo "CASE-PASS"
FTR

FIXTURE="$WORK/server.log"
PASS=0; FAIL=0

run_case() { # tag harness M wvlist log expected
  local tag="$1" h="$2" m="$3" wl="$4" log="$5" exp="$6"
  local out rc
  out=$(bash -e "$WORK/$h.sh" "$m" "$wl" "$log" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    DIE)  if [ $rc -ne 0 ]; then echo "ok   $tag (rc=$rc: $out)"; PASS=$((PASS+1)); return; fi ;;
    FATAL:*)
          if [ $rc -ne 0 ] && [[ "$out" == FATAL:* ]]; then
            echo "ok   $tag (rc=$rc: $out)"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag: expected [$exp] rc=$rc out=[$out]"; FAIL=$((FAIL+1))
}

# --- the flight-105 repro pair ---
# case 1 OLD: OFF leg, LOG unset -> grep: : No such file or directory, rc!=0
run_case "old/off/unset-LOG (the flight-105 death)" old off true "" DIE
# case 2 NEW: the same leg must sail through (the belt is inside the guard)
run_case "new/off/unset-LOG (the b39 fix)"          new off true "" PASS

# --- the verdict matrix on the ON leg (LOG always set there) ---
mk(){ printf 'hooks@ t=999 active=true desync=0 pp=0 ct=0 pfc=0/0/0 qs=23/5/1/0/0/1 wv=%s wvl=%s\n' "$1" "$2" > "$FIXTURE"; }

mk "12/34/5/6/1" "99/88/77/1"; run_case "new/on/wvList=true healthy shape"        new on  true  "$FIXTURE" PASS
mk "0/0/0/0/0"   "99/88/77/1"; run_case "new/on/wvList=true preps=0 verdict"      new on  true  "$FIXTURE" "FATAL:the b37 verdict prep never ran"
mk "12/34/5/6/1" "0/3/0/1";    run_case "new/on/wvList=true list empty verdict"   new on  true  "$FIXTURE" "FATAL:the b37 list empty on a live roster"
mk "12/34/5/6/1" "99/88/77/0"; run_case "new/on/wvList=true unarmed verdict"      new on  true  "$FIXTURE" "FATAL:wvl= snapshot wrong/unarmed"
mk "12/34/5/6/1" "0/0/0/0";    run_case "new/on/wvList=false shipped shape"       new on  false "$FIXTURE" PASS
mk "12/34/5/6/1" "1/2/3/1";    run_case "new/on/wvList=false dirty verdict"       new on  false "$FIXTURE" "FATAL:wvl counters dirty with the list off"

echo "=== $PASS passed / $FAIL failed ==="
[ "$FAIL" -eq 0 ]
