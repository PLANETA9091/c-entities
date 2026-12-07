#!/usr/bin/env bash
# b42 — the tracker-batch belt simulation (the b39 harness pattern): the
# b42 belt block is extracted VERBATIM from the workflow YAML and graded
# against the intended verdict matrix under bash -e (the GitHub Actions
# default). The block's placement inside the M=on guard is structural (it
# was WRITTEN there in b42) — the sim proves the shapes themselves.
# Usage: b42_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b42_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b42 belt block VERBATIM (from its comment header to the
# closing fi of the if/else) ---
awk '/# b42 — the wave15.1 slice-3 belt, both directions/{f=1}
     f{print}
     /tb counters dirty with the batch off/{getline; print; exit}' "$YAML" \
  > "$WORK/tb_block.sh"
[ -s "$WORK/tb_block.sh" ] || { echo "SIM-FATAL: the b42 block not found"; exit 1; }

cat > "$WORK/sim.sh" <<'HDR'
set -e
LOG="$1"; CE_TBBATCH_INPUT="$2"; SC="$3"
HDR
cat "$WORK/tb_block.sh" >> "$WORK/sim.sh"
cat >> "$WORK/sim.sh" <<'FTR'
echo "CASE-PASS"
FTR

FIXTURE="$WORK/server.log"
PASS=0; FAIL=0
run_case() { # tag log wvlist sc expected
  local tag="$1" log="$2" wl="$3" sc="$4" exp="$5"
  local out rc
  out=$(bash -e "$WORK/sim.sh" "$log" "$wl" "$sc" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    FATAL:*)
          if [ $rc -ne 0 ] && [[ "$out" == FATAL:* ]]; then
            echo "ok   $tag (rc=$rc: $out)"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag: expected [$exp] rc=$rc out=[$out]"; FAIL=$((FAIL+1))
}

mk(){ printf 'hooks@ t=999 active=true desync=0 pp=0 ct=0 pfc=0/0/0 qs=23/5/1/0/0/1 wv=887/2/1/6/1 wvl=99/2/1/1 tb=%s\n' "$1" > "$FIXTURE"; }

# the opt-in direction — the fixtures carry the CURRENT 8-field tb= shape
# (queued/quiet/bulk/svSkips/svHeal/svLeft/sit/arm — the b44 sit field; the
# b42-era 7-field fixtures went stale when b44 grew the segment, found and
# fixed in b51; the shapes mirror the flight-110 real legs, scaled)
mk "1000/900/100/990/5/5/0/1";  run_case "in/item-leg queued"        "$FIXTURE" true items-100k PASS
mk "500/400/100/495/2/3/50/1";   run_case "in/mixed-leg queued"       "$FIXTURE" true mixed-150k PASS
mk "200/150/50/195/1/4/20/1";    run_case "in/spread-leg queued"      "$FIXTURE" true spread-100k PASS
mk "275/160/115/113/2/0/21/1";   run_case "in/mob-leg flat armed OK"  "$FIXTURE" true mobs-25k PASS
mk "0/0/0/0/0/0/39/1";           run_case "in/despawn flat armed OK"  "$FIXTURE" true mobs-despawn-10k PASS
mk "1000/900/100/990/5/5/0/0";  run_case "in/unarmed verdict"        "$FIXTURE" true items-100k "FATAL:tb= unarmed"
mk "1/2/3";                   run_case "in/unparsable verdict"     "$FIXTURE" true items-100k "FATAL:tb= snapshot unparsable"
mk "0/900/100/990/5/5/0/1";     run_case "in/item-leg empty verdict" "$FIXTURE" true items-100k "FATAL:the b42 batch empty on an item-bearing leg"
# the opt-out direction
mk "0/0/0/0/0/0/0/0";           run_case "out/shipped shape"         "$FIXTURE" false items-100k PASS
mk "5/0/0/0/0/0/0/0";           run_case "out/dirty verdict"         "$FIXTURE" false spread-100k "FATAL:tb counters dirty with the batch off"
mk "0/0/0/0/0/0/0/1";           run_case "out/armed-bit dirty"       "$FIXTURE" false mobs-25k "FATAL:tb counters dirty with the batch off"

echo "=== $PASS passed / $FAIL failed ==="
[ "$FAIL" -eq 0 ]
