#!/usr/bin/env bash
# b81 — the R6.1 tracker-tail fork belt proof harness.
#
# Extracts the b81 tpar= belt block VERBATIM from the workflow, wraps it
# in the M=on guard (the b39 lesson: the placement is load-bearing) and
# grades the case matrix: the armed (CE_TPAR_INPUT=true) snapshot present
# and parsed with ok, the BAD latch FATAL (a worker throw or a mid-walk
# abort drop must FAIL the flight), the disarmed (tpar=...off) FATAL when
# armed, the missing/unparsable snapshot FATAL, and the DISARMED input
# skipping the check entirely (the exact pre-b81 shape must pass clean).
#
# Usage: b81_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b81_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b81 belt block VERBATIM from the YAML ---
# start: the b81 comment line; end: the TPSNAP case's closing esac PLUS
# the block's own closing fi (the b81 block carries its own input-gate if,
# unlike the b79 block which ends bare at the esac)
awk '/# b81 — the R6.1 tracker-tail fork belt: the tpar=/{f=1}
     f{print}
     f && /tpar= snapshot missing or unparsable/{getline; print; getline; print; exit;}' "$YAML" \
  > "$WORK/b81_block.sh"
[ -s "$WORK/b81_block.sh" ] || { echo "SIM-FATAL: the b81 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b81_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC log-fixture expected armed
  local tag="$1" m="$2" sc="$3" fixture="$4" exp="$5" armed="$6"
  local out rc
  out=$(CE_TPAR_INPUT="$armed" bash "$WORK/new.sh" "$m" "$sc" "$fixture" 2>&1); rc=$?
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

L_OK=$(mklog 'hooks@ t=900 active=true desync=0 csm=8500/12/2/0/ok flm=9100/8/2/0/ok tsk=512000/240000/0/ok rinf=850000/100/207/0/ok tpar=163000/163000/900/0/0/ok' a)
L_BADERR=$(mklog 'hooks@ t=900 active=true desync=0 csm=8500/12/2/0/ok tsk=1/2/0/ok rinf=1/2/0/0/ok tpar=163000/162997/0/0/3/BAD' b)
L_BADDROP=$(mklog 'hooks@ t=900 active=true desync=0 csm=8500/12/2/0/ok tsk=1/2/0/ok rinf=1/2/0/0/ok tpar=163000/150000/0/12997/0/BAD' d)
L_OFF=$(mklog 'hooks@ t=900 active=true desync=0 csm=8500/12/2/0/ok tsk=1/2/0/ok rinf=1/2/0/0/ok tpar=0/0/0/0/0/off' c)
L_MISS=$(mklog 'hooks@ t=900 active=true desync=0 csm=8500/12/2/0/ok tsk=1/2/0/ok rinf=1/2/0/0/ok' m)
L_JUNK=$(mklog 'hooks@ t=900 active=true desync=0 csm=8500/12/2/0/ok tsk=1/2/0/ok rinf=1/2/0/0/ok tpar=abc' j)

run_case "tpar= armed ok PASS"                    on items-100k      "$L_OK"     PASS true
run_case "tpar= armed replay>0 ok PASS"          on mobs-despawn-10k "$L_OK"    PASS true
run_case "tpar= armed worker-err BAD -> FATAL"    on items-100k      "$L_BADERR" DIE  true
run_case "tpar= armed abort-drop BAD -> FATAL"    on items-100k      "$L_BADDROP" DIE true
run_case "tpar= armed disarmed(off) -> FATAL"     on items-100k      "$L_OFF"    DIE  true
run_case "tpar= armed missing -> FATAL"           on spread-100k     "$L_MISS"   DIE  true
run_case "tpar= armed unparsable -> FATAL"        on mixed-1m        "$L_JUNK"   DIE  true
run_case "tpar= DISARMED input skips (off leg)"   off items-100k     "$L_MISS"   PASS false
run_case "tpar= DISARMED input skips (on leg)"    on  items-100k     "$L_OFF"    PASS false

# the placement proof: the block WITHOUT the guard dies on the unset LOG
# (the b39 lesson — the b81 block must stay inside the M=on guard)
out=$(CE_TPAR_INPUT=true bash "$WORK/b81_block.sh" on items-100k "$L_OK" 2>&1); rc=$?
if [ $rc -ne 0 ]; then echo "ok   placement: bare block dies (the guard is load-bearing)"; PASS=$((PASS+1));
else echo "FAIL placement: bare block survived"; FAIL=$((FAIL+1)); fi

echo "B81-SIM: $PASS passed, $FAIL failed"
[ "$FAIL" -eq 0 ]
