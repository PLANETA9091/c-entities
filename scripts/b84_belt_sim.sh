#!/usr/bin/env bash
# b84 — the stand-mirror write-epoch memo belt simulation (the b89 harness
# pattern): the b84 belt block is extracted VERBATIM from the workflow YAML
# and graded against the intended verdict matrix under bash -e (the GitHub
# Actions default). The se= segment: epochHit/bumps/arm.
# Usage: b84_belt_sim.sh <ab-paired.yml>
set -u
YAML="${1:?usage: b84_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b84 belt block VERBATIM (from its comment header to the
# closing fi of the if/else) ---
awk '/# b84 — the stand-mirror write-epoch memo belt: the se=/{f=1}
     f{print}
     /se= counters dirty with the memo off/{getline; print; exit}' "$YAML" \
  > "$WORK/se_block.sh"
[ -s "$WORK/se_block.sh" ] || { echo "SIM-FATAL: the b84 block not found"; exit 1; }

cat > "$WORK/sim.sh" <<'HDR'
set -e
LOG="$1"; CE_SEPOCH_INPUT="$2"; SC="$3"
HDR
cat "$WORK/se_block.sh" >> "$WORK/sim.sh"
cat >> "$WORK/sim.sh" <<'FTR'
echo "CASE-PASS"
FTR

FIXTURE="$WORK/server.log"
PASS=0; FAIL=0
run_case() { # tag sepoch sc expected
  local tag="$1" se="$2" sc="$3" exp="$4"
  local out rc
  out=$(bash -e "$WORK/sim.sh" "$FIXTURE" "$se" "$sc" 2>&1); rc=$?
  case "$exp" in
    PASS) if [ $rc -eq 0 ] && [ "${out#CASE-PASS}" != "$out" ]; then
            echo "ok   $tag"; PASS=$((PASS+1)); return; fi ;;
    FATAL:*)
          if [ $rc -ne 0 ] && [[ "$out" == FATAL:* ]]; then
            echo "ok   $tag (rc=$rc: $out)"; PASS=$((PASS+1)); return; fi ;;
  esac
  echo "FAIL $tag: expected [$exp] rc=$rc out=[$out]"; FAIL=$((FAIL+1))
}

mk(){ printf 'hooks@ t=999 active=true desync=0 st=12000/0/12000/0/11/11800/60/0c rest=0/0/0 se=%s\n' "$1" > "$FIXTURE"; }

# --- armed direction: the 3-field se= shape ---
mk "12000000/14/1"; run_case "armed/healthy mixed-200k populated"  true  mixed-200k   PASS
mk "12000000/14/1"; run_case "armed/healthy items-100k zero-hit"   true  items-100k   PASS
mk "12000000/14/1"; run_case "armed/healthy mobs-25k zero-hit"     true  mobs-25k     PASS
mk "0/0/1";         run_case "armed/empty mixed-200k (dead memo)"  true  mixed-200k   "FATAL:the b84 epoch memo empty on mixed-200k"
mk "0/0/1";         run_case "armed/empty items-100k (no stands)"  true  items-100k   PASS
mk "12000000/14/0"; run_case "armed arm-bit 0 (dead surface)"       true  mixed-200k   "FATAL:se= arm bit 0"
mk "garbage";       run_case "armed unparsable"                    true  mixed-200k   "FATAL:se= snapshot missing"
mk "";              run_case "armed missing segment"               true  mobs-25k     "FATAL:se= snapshot missing"

# --- opt-out direction: the counters must be silent ---
mk "0/0/0";         run_case "off clean"                           false mixed-200k   PASS
mk "5/1/0";         run_case "off dirty epochHit"                  false mixed-200k   "FATAL:se= counters dirty"
mk "0/7/0";         run_case "off dirty bumps"                     false items-100k   "FATAL:se= counters dirty"
mk "0/0/1";         run_case "off armed bit"                       false mobs-25k     "FATAL:se= counters dirty"

echo "b84 belt sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ]
