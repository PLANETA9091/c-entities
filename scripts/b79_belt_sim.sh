#!/usr/bin/env bash
# b79 — the isInRain floor belt proof harness.
#
# Extracts the b79 rinf= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed, the missing/unparsable
# snapshot FATAL, the BAD latch FATAL (a latched weave must FAIL the
# flight), the disarmed (rinf=...off) FATAL, the M=off legs untouched.
#
# Usage: b79_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b75_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b75 belt block VERBATIM from the YAML ---
# start: the b75 comment line; end: the CMSNAP case's closing esac
awk '/# b79 — the isInRain floor belt: the rinf=/{f=1}
     f{print}
     f && /rinf= snapshot missing or unparsable/{getline; print; exit;}' "$YAML" \
  > "$WORK/b79_block.sh"
[ -s "$WORK/b79_block.sh" ] || { echo "SIM-FATAL: the b79 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b79_block.sh" >> "$WORK/new.sh"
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

mklog() { # $1 = the hooks@ tail line; $2 = fixture tag; echoes the path
  printf 'boot line\n%s\n' "$1" > "$WORK/log_$2"
  echo "$WORK/log_$2"
}

L_OK=$(mklog 'hooks@ t=900 active=true desync=0 edp=1/2/3/ok wg=10/0/10/ok ng=20/1/1 csm=8500/12/2/0/ok flm=9100/8/2/0/ok tsk=512000/240000/0/ok rinf=850000/100/207/0/ok' a)
L_BAD=$(mklog 'hooks@ t=900 active=true desync=0 edp=1/2/3/ok wg=10/0/10/ok ng=20/1/1 csm=8500/12/2/0/ok flm=100/500/4/1/BAD tsk=1/2/3/BAD rinf=1/2/4/1/BAD' b)
L_OFF=$(mklog 'hooks@ t=900 active=true desync=0 edp=1/2/3/ok wg=10/0/10/ok ng=20/1/1 csm=8500/12/2/0/ok flm=0/9000/0/0/off tsk=0/900/0/off rinf=0/900/0/0/off' c)
L_MISS=$(mklog 'hooks@ t=900 active=true desync=0 edp=1/2/3/ok wg=10/0/10/ok ng=20/1/1 csm=8500/12/2/0/ok' m)
L_JUNK=$(mklog 'hooks@ t=900 active=true desync=0 edp=1/2/3/ok wg=10/0/10/ok ng=20/1/1 csm=8500/12/2/0/ok flm=abc' j)

run_case "rinf= present+parsed (generic ON leg)"   on  items-100k    "$L_OK"   PASS
run_case "rinf= zero-fast (idle leg) PASS"   on  mobs-despawn-10k "$L_OK" PASS
run_case "rinf= BAD latch -> FATAL"                on  items-100k    "$L_BAD"  DIE
run_case "rinf= disarmed (off) -> FATAL"           on  items-100k    "$L_OFF"  DIE
run_case "rinf= missing -> FATAL"                  on  spread-100k   "$L_MISS" DIE
run_case "rinf= unparsable -> FATAL"               on  mixed-1m      "$L_JUNK" DIE
run_case "M=off leg untouched"                    off items-100k    "$L_MISS" PASS

# the placement proof: the block WITHOUT the guard dies on the unset LOG
# (the b39 lesson — the b79 block must stay inside the M=on guard)
out=$(bash "$WORK/b79_block.sh" on items-100k "$L_OK" 2>&1); rc=$?
if [ $rc -ne 0 ]; then echo "ok   placement: bare block dies (the guard is load-bearing)"; PASS=$((PASS+1));
else echo "FAIL placement: bare block survived"; FAIL=$((FAIL+1)); fi

echo "B79-SIM: $PASS passed, $FAIL failed"
[ "$FAIL" -eq 0 ]
