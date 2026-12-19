#!/usr/bin/env bash
# b96 — the A3-α region census belt proof harness.
#
# Extracts the b96 rg= belt block VERBATIM from the workflow, wraps it in
# the M=on guard (the b39 lesson: the placement is load-bearing) and grades
# the case matrix: the snapshot present and parsed (the LEADING-SPACE
# anchor), the armed ok shape PASS, the all-zero cohorts on mixed-200k
# FATAL (a dead fork ride), the BAD (twin>0) FATAL, the state-not-ok
# (/arm — the fork never ran) FATAL, the missing snapshot FATAL, the
# opt-out clean shape PASS, the opt-out dirty counters FATAL, the
# non-goal-scale armed legs PASS (only mixed-200k asserts the cohorts),
# and the token coexistence PASS (the b85 token-collision lesson: the rg=
# token must not shadow or be shadowed by the wf=/r6=/aq= tokens).
#
# Usage: b96_belt_sim.sh <yaml-path>
set -u
YAML="${1:?usage: b96_belt_sim.sh <ab-paired.yml>}"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

# --- extract the b96 belt block VERBATIM from the YAML ---
awk '/# b96 — the region census belt/{f=1}
     f{print}
     f && /rg counters dirty with the census off/{getline; print}
     f && /rg= snapshot missing/{getline; print; exit;}' "$YAML" \
  > "$WORK/b96_block.sh"
[ -s "$WORK/b96_block.sh" ] || { echo "SIM-FATAL: the b96 block not found"; exit 1; }

# the harness: the block INSIDE the M=on guard (the shipped placement)
cat > "$WORK/new.sh" <<'HDR'
set -e
M="$1"; SC="$2"; LOG="$3"; RGI="$4"
CE_REGION_INPUT="$RGI"
if [ "$M" = "on" ]; then
HDR
cat "$WORK/b96_block.sh" >> "$WORK/new.sh"
cat >> "$WORK/new.sh" <<'FTR'
fi
echo "CASE-PASS"
FTR

PASS=0; FAIL=0
run_case() { # tag M SC RGI log-fixture expected
  local tag="$1" m="$2" sc="$3" rgi="$4" fixture="$5" exp="$6"
  local out rc
  out=$(bash "$WORK/new.sh" "$m" "$sc" "$fixture" "$rgi" 2>&1); rc=$?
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
# 1. the healthy armed shape on the goal scale (the cohorts populated, /ok)
L1=$(mklog 'hooks@800: r6=2145600/1892300/253300/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok rg=27122443/27435361/27592136/27730846/652345/0/ok rgA=27122/27435/27592/27730/27122/27435/27592/27730/27122/27435/27592/27730/27122/27435/27592/27730 aq=0/0/0/off desync=0')
run_case "armed-ok-mixed200k" on mixed-200k true "$L1" PASS
# 2. the all-zero cohorts on the goal scale FATAL (a dead fork ride)
L2=$(mklog 'hooks@800: r6=2145600/1892300/253300/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok rg=0/0/0/0/0/0/ok rgA=- aq=0/0/0/off desync=0')
run_case "armed-empty-FATAL" on mixed-200k true "$L2" DIE
# 3. the BAD twin (twinErr>0) FATAL — the plumbing drift class
L3=$(mklog 'hooks@800: r6=2145600/1892300/253300/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok rg=27122443/27435361/27592136/27730846/652345/3/BAD rgA=- aq=0/0/0/off desync=0')
run_case "armed-twin-BAD-FATAL" on mixed-200k true "$L3" DIE
# 4. the state-not-ok FATAL (armed but /arm — the fork never ran)
L4=$(mklog 'hooks@800: r6=2145600/1892300/253300/0/ok wf=0/0/0/0/0/0/ok rg=0/0/0/0/0/0/arm rgA=- aq=0/0/0/off desync=0')
run_case "armed-arm-FATAL" on mixed-200k true "$L4" DIE
# 5. the missing snapshot FATAL
L5=$(mklog 'hooks@800: r6=2145600/0/0/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok aq=0/0/0/off desync=0')
run_case "missing-FATAL" on mixed-200k true "$L5" DIE
# 6. the opt-out clean shape PASS
L6=$(mklog 'hooks@800: r6=2145600/0/0/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok rg=0/0/0/0/0/0/off rgA=- aq=0/0/0/off desync=0')
run_case "optout-clean-PASS" on mixed-200k false "$L6" PASS
# 7. the opt-out dirty counters FATAL
L7=$(mklog 'hooks@800: r6=2145600/0/0/0/ok wf=109800000/78000000/1200/4500/31000000/0/ok rg=5/0/0/0/1/0/off rgA=- aq=0/0/0/off desync=0')
run_case "optout-dirty-FATAL" on mixed-200k false "$L7" DIE
# 8. the armed non-goal-scale leg (items-20k parity leg) — the state must
#    still be ok (the fork rides there too — WF_MIN=8192 < 20k rows)
L8=$(mklog 'hooks@800: r6=9800/8700/1200/0/ok wf=20400/15300/2/5/5100/0/ok rg=5200/5100/5000/5100/120/0/ok rgA=52/51/50/51/52/51/50/51/52/51/50/51/52/51/50/51 aq=0/0/0/off desync=0')
run_case "armed-items-leg-PASS" on items-20k true "$L8" PASS
# 9. the token coexistence — the rg= token never shadows wf=/r6=/aq=
L9=$(mklog 'hooks@800: tsk=10200/34300/0/ok r6=2145600/1892300/253300/0/ok sm=43000/1500/0/ok/w44500 wf=109800000/78000000/1200/4500/31000000/0/ok rg=27122443/27435361/27592136/27730846/652345/0/ok rgA=- aq=339/500/2853/ok desync=0')
run_case "token-coexistence-PASS" on mixed-200k true "$L9" PASS
# 10. the M=off leg — the whole block inert (the harness guard)
L10=$(mklog 'hooks@800: vanilla line, no belt tokens')
run_case "M-off-inert" off mixed-200k true "$L10" PASS

echo "b96 belt sim: PASS=$PASS FAIL=$FAIL"
[ "$FAIL" -eq 0 ]
