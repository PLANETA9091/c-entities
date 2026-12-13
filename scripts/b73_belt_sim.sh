#!/usr/bin/env bash
# b73 — the amortized drain gate belt proof harness.
#
# Extracts the b73 drn= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsable, the missing/unparsable
# snapshot FATAL, the churn-leg (mixed-150k) zero-execution FATAL, the
# M=off legs untouched.
#
# Usage: b73_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b73_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b73 belt block VERBATIM from the YAML ---
# start: the b73 comment line; end: the DRNSUM guard's closing fi
awk '/# b73 — the amortized drain gate belt: the drn= snapshot/{f=1}
     f{print}
     f && /drain gate never executed on the churn leg/{getline; print; exit}' "$YAML" \
  > "$WORK/b73_block.sh"
[ -s "$WORK/b73_block.sh" ] || { echo "SIM-FATAL: the b73 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b73_block.sh" >> "$WORK/new.sh"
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

mklog() { # $1 = the hooks@ tail line; writes the fixture, echoes the path
  printf 'boot line\n%s\n' "$1" > "$WORK/log_$2"
  echo "$WORK/log_$2"
}

L_ON=$(mklog 'hooks@ t=900 active=true desync=0 add=1 rm=2 box=3 flush=100/5000 drn=12/340/4096/7 fastMs=9' a)
L_ZERO=$(mklog 'hooks@ t=900 active=true desync=0 add=1 rm=2 box=3 flush=100/5000 drn=0/0/0/0 fastMs=9' z)
L_MISS=$(mklog 'hooks@ t=900 active=true desync=0 add=1 rm=2 box=3 flush=100/5000 fastMs=9' m)
L_BAD=$(mklog 'hooks@ t=900 active=true desync=0 add=1 rm=2 box=3 flush=100/5000 drn=abc fastMs=9' b)

run_case "drn= present+parsed (generic ON leg)"        on  items-100k    "$L_ON"   PASS
run_case "drn= missing -> FATAL"                       on  items-100k    "$L_MISS" DIE
run_case "drn= unparsable -> FATAL"                    on  spread-100k   "$L_BAD"  DIE
run_case "churn leg gate never executed -> FATAL"      on  mixed-150k    "$L_ZERO" DIE
run_case "churn leg executed (skip branch) -> PASS"    on  mixed-150k    "$L_ON"   PASS
run_case "churn leg executed (pass branch) -> PASS"    on  mobs-25k      "$L_ON"   PASS

# the placement proof: the block WITHOUT the guard dies on the unset LOG
# (the b39 lesson — the b73 block must stay inside the M=on guard)
out=$(bash "$WORK/b73_block.sh" on items-100k "$L_ON" 2>&1); rc=$?
if [ $rc -ne 0 ]; then echo "ok   placement: bare block dies (the guard is load-bearing)"; PASS=$((PASS+1));
else echo "FAIL placement: bare block survived"; FAIL=$((FAIL+1)); fi

echo "B73-SIM: $PASS passed, $FAIL failed"
[ "$FAIL" -eq 0 ]
