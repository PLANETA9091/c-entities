#!/usr/bin/env bash
# b89 — the quiet-map belt simulation (the b42 harness pattern): the b89
# belt block is extracted VERBATIM from the workflow YAML and graded
# against the intended verdict matrix under bash -e (the GitHub Actions
# default). The block's placement inside the M=on guard is structural (it
# was WRITTEN there in b89, cloned from the b42 block) — the sim proves
# the shapes themselves. The qm= segment: blocks/violations/arm.
# Usage: b89_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b89_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b89 belt block VERBATIM (from its comment header to the
# closing fi of the if/else) ---
awk '/# b89b — the quiet-map belt: the qm= snapshot/{f=1}
     f{print}
     /qm counters dirty with the map off/{getline; print; exit}' "$YAML" \
  > "$WORK/qm_block.sh"
[ -s "$WORK/qm_block.sh" ] || { echo "SIM-FATAL: the b89 block not found"; exit 1; }

cat > "$WORK/sim.sh" <<'HDR'
set -e
LOG="$1"; CE_QMAP_INPUT="$2"; SC="$3"
HDR
cat "$WORK/qm_block.sh" >> "$WORK/sim.sh"
cat >> "$WORK/sim.sh" <<'FTR'
echo "CASE-PASS"
FTR

FIXTURE="$WORK/server.log"
PASS=0; FAIL=0
run_case() { # tag qmap sc expected
  local tag="$1" qm="$2" sc="$3" exp="$4"
  local out rc
  out=$(bash -e "$WORK/sim.sh" "$FIXTURE" "$qm" "$sc" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    FATAL:*)
          if [ $rc -ne 0 ] && [[ "$out" == FATAL:* ]]; then
            echo "ok   $tag (rc=$rc: $out)"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag: expected [$exp] rc=$rc out=[$out]"; FAIL=$((FAIL+1))
}

mk(){ printf 'hooks@ t=999 active=true desync=0 pp=0 ct=0 pfc=0/0/0 qs=23/5/1/0/0/1 wv=887/2/1/6/1 wvl=99/2/1/1 tb=1000/900/100/990/5/5/0/1 qm=%s\n' "$1" > "$FIXTURE"; }

# the armed direction — the fixtures carry the 3-field qm= shape
# (listSlots/violations/arm); the shapes mirror the mixed-200k
# expectation (~84k live slots/pass x the flight passes) scaled
mk "15800000/0/1"; run_case "in/mixed-200k armed populated" true mixed-200k PASS
mk "11200000/0/1"; run_case "in/items-100k armed populated" true items-100k PASS
mk "8900000/0/1";  run_case "in/mixed-150k armed populated" true mixed-150k PASS
mk "7600000/0/1";  run_case "in/spread-100k armed populated" true spread-100k PASS
mk "0/0/1";     run_case "in/mob-leg zero blocks armed OK" true mobs-25k PASS
mk "0/0/0";     run_case "in/zero counters with armed env FATAL" true mobs-despawn-10k "FATAL:qm= unarmed but the env pins CE_QMAP=1"
mk "15800000/1/1"; run_case "in/violations nonzero armed FATAL" true mixed-200k "FATAL:qm violations nonzero"
mk "11200000/7/0"; run_case "in/violations nonzero unarmed FATAL" true items-100k "FATAL:qm violations nonzero"
mk "83212/12/1";  run_case "in/violations multi-digit FATAL" true mixed-200k "FATAL:qm violations nonzero"
mk "0/0/0";     run_case "in/item-leg zero counters armed FATAL" true items-100k "FATAL:qm= unarmed but the env pins CE_QMAP=1"
mk "0/0/0";     run_case "in/mixed-leg zero counters armed FATAL" true mixed-200k "FATAL:qm= unarmed but the env pins CE_QMAP=1"
mk "0/0/1";     run_case "in/item-leg empty armed FATAL" true items-100k "FATAL:the b89 quiet-map empty on an item-bearing leg"
mk "0/0/1";     run_case "in/mixed-leg empty armed FATAL" true mixed-200k "FATAL:the b89 quiet-map empty on an item-bearing leg"
mk "1234/0";     run_case "in/two-field missing FATAL" true items-100k "FATAL:qm= snapshot missing"
mk "x/y/z";      run_case "in/junk missing FATAL" true items-100k "FATAL:qm= snapshot missing"
# the missing snapshot: the fixture without any qm= segment
printf 'hooks@ t=999 active=true desync=0 tb=1000/900/100/990/5/5/0/1\n' > "$FIXTURE"
run_case "in/snapshot missing FATAL" true items-100k "FATAL:qm= snapshot missing"
# the opt-out direction — the counters must stay the exact zero shape
mk "0/0/0";     run_case "out/opt-out clean" false items-100k PASS
mk "0/0/1";     run_case "out/opt-out dirty arm FATAL" false items-100k "FATAL:qm counters dirty with the map off"
mk "5/0/0";     run_case "out/opt-out dirty blocks FATAL" false items-100k "FATAL:qm counters dirty with the map off"
mk "0/1/0";     run_case "out/opt-out dirty violations FATAL" false items-100k "FATAL:qm counters dirty with the map off"

echo "b89_belt_sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ]
