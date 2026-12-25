#!/usr/bin/env python3
"""b139-fix2: the DISCRIMINATING counters (the flight-51836900243 lesson).

The r1 flight proved the needles weave+live on CI (vlsnScheme=3 raised,
vTrk/tick=2020 growing) but the witness hists stayed EMPTY (cadkvg/cadkvf
all-zero) — ambiguous between:
  (a) the vanilla sendChanges never reached for the mover cohort
      (the tracker pass walk / hasPlayers gate starves);
  (b) the hooks fire but the ARENA identity gate eats the stamps;
  (c) the hooks fire and the body serves FRESH (age <= 6 — no frozen
      cohort, no gap cells only if the slots never re-stamp).
The fix adds four SANITY counters (racy-undercount documented — the house
plain-counter style, the trackerChecks precedent; the per-slot ledger
stays race-free):
  vDisp     — the sendChanges ENTRY census (in trackerDispatch, the woven
              guard = the body's own entry);
  vBase     — the censusVBase stamps that PASSED the identity gate;
  vGate     — the censusVGate stamps that passed;
  vMiss     — the identity-gate skips (ARENA[slot] != e).
Belt: cadkv=vTrk/vFrozen/vGhost/vBad/disp/base/gate/miss/state.
The class table the v2 flight names:
  disp=0                     → the pass never calls sendChanges (walk-dead);
  disp>0, base=0, miss>0     → the identity gate eats the stamps (census bug);
  disp>0, gate=0             → the move gate never fires (interval/needsSync
                               channel dead at the body);
  disp>0, gate>0, base=0     → the gate fires, no base advance (the ghost
                               class at the body);
  disp>0, base>0, vFrozen>0  → the W6 analog HIT at the vanilla source;
  disp>0, base>0, vFrozen=0  → the vanilla body serves the mover cohort
                               FRESH (the freeze must live elsewhere).
"""
import sys

PATH = 'crates/centities-module/sources/java/CeHooks.java'
src = open(PATH, encoding='utf-8').read()
if 'vBaseStamps' in src:
    print('fix2 already present — no-op')
    sys.exit(0)

lines = src.splitlines(keepends=True)

def find_one(needle, start=0):
    hits = [i for i, l in enumerate(lines) if needle in l]
    assert len(hits) == 1, f'anchor {needle!r}: {len(hits)} hits'
    assert hits[0] >= start
    return hits[0]

# ---- 1. the counter declarations (after vBad) ----
i_vb = find_one('public static volatile long vBad = 0;')
lines[i_vb] = lines[i_vb].replace(
    'public static volatile long vBad = 0;',
    'public static volatile long vBad = 0;\n'
    '    // b139-fix2: the SANITY totals (racy plain counters — the\n'
    '    // trackerChecks/semKnock style; a multi-worker undercount is the\n'
    '    // documented tolerance, the per-slot ledger stays the exact data)\n'
    '    public static volatile long vDisp = 0, vBaseStamps = 0,\n'
    '            vGateStamps = 0, vSlotMiss = 0;')

# ---- 2. the trackerDispatch entry census ----
i_td = find_one('public static boolean trackerDispatch(ServerEntity se) {')
i_tc = find_one('if (!RV_CNT_MODE) trackerChecks++;', i_td)
lines[i_tc] = lines[i_tc].replace(
    'if (!RV_CNT_MODE) trackerChecks++;',
    'if (VLSN_ON) vDisp++; // b139-fix2: the vanilla-body ENTRY census (the woven guard = the body\'s own entry)\n'
    '        if (!RV_CNT_MODE) trackerChecks++;')

# ---- 3. censusVBase: the miss/stamp counters ----
i_cb = find_one('public static void censusVBase(net.minecraft.server.level.ServerEntity se) {')
i_cg0 = find_one('public static void censusVGate(net.minecraft.server.level.ServerEntity se) {', i_cb)
i_g1s = [i for i, l in enumerate(lines) if 'if (ARENA[slot] != e) return; // the identity gate' in l]
i_g1 = next(i for i in i_g1s if i_cb < i < i_cg0)
lines[i_g1] = lines[i_g1].replace(
    'if (ARENA[slot] != e) return; // the identity gate',
    'if (ARENA[slot] != e) { vSlotMiss++; return; } // the identity gate\n'
    '            vBaseStamps++;')

# ---- 4. censusVGate: the same ----
i_cg = i_cg0
i_g2 = next(i for i in i_g1s if i > i_cg0)
lines[i_g2] = lines[i_g2].replace(
    'if (ARENA[slot] != e) return; // the identity gate',
    'if (ARENA[slot] != e) { vSlotMiss++; return; } // the identity gate\n'
    '            vGateStamps++;')

# ---- 5. the belt token: 8 fields + state ----
i_belt = find_one('+ " cadkv=" + (VLSN_ON')
i_end = i_belt
while ': "off")' not in lines[i_end]:
    i_end += 1
assert i_end - i_belt < 16, 'cadkv token block drifted'
old_belt = ''.join(lines[i_belt:i_end + 1])
new_belt = old_belt.replace(
    '+ cadkVGhost + "/" + vBad + "/"',
    '+ cadkVGhost + "/" + vBad + "/"\n'
    '                           + vDisp + "/" + vBaseStamps + "/"\n'
    '                           + vGateStamps + "/" + vSlotMiss + "/"')
assert new_belt != old_belt
lines[i_belt:i_end + 1] = [new_belt]

open(PATH, 'w', encoding='utf-8').write(''.join(lines))
print('fix2 applied:',
      sum('vDisp' in l or 'vBaseStamps' in l or 'vSlotMiss' in l for l in lines),
      'counter lines')
