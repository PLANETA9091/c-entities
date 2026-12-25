#!/usr/bin/env python3
"""b139-fix4: the ring-side VBASE stamp (the retransform INVALID_CLASS
verdict). The mid-body censusVBase hook is removed; the pre/post codec.base
identity compare rides the ring's vanilla-call rows (tparChain) with two
static helpers; initVlsnVh gains the codec offsets; the censusVGate prefix
hook stays (the offset-0 form — the PROVEN landing shape).
"""
import sys

PATH = 'crates/centities-module/sources/java/CeHooks.java'
src = open(PATH, encoding='utf-8').read()
if 'vlsnBasePre' in src:
    print('fix4 already present — no-op')
    sys.exit(0)

lines = src.splitlines(keepends=True)

def find_one(needle, start=0):
    hits = [i for i, l in enumerate(lines) if needle in l]
    assert len(hits) == 1, f'anchor {needle!r}: {len(hits)} hits'
    assert hits[0] >= start
    return hits[0]

def find_block(needles, start=0):
    for i in range(start, len(lines) - len(needles)):
        if all(n in lines[i + k] for k, n in enumerate(needles)):
            return i
    raise AssertionError(f'block anchor {needles[0]!r} not found')

# ---- 1. the codec offsets in initVlsnVh ----
i_iv = find_one('private static synchronized boolean initVlsnVh() {')
i_a = find_one('long oet = offOf(Entity.class, "trackedEntity");', i_iv)
lines.insert(i_a + 1, '''            long ovc = offOfNoOpen(
                    net.minecraft.network.protocol.game.VecDeltaCodec.class,
                    "base");''')
i_pub = find_one('O_V_ENT_TRACKED = oet;', i_iv)
lines.insert(i_pub + 1, '''            O_V_SE_CODEC = offOfNoOpen(
                    net.minecraft.server.level.ServerEntity.class,
                    "positionCodec");
            O_V_CODEC_BASE = ovc;''')

# ---- 2. the declaration of the new handles ----
i_decl = find_one('private static volatile RefField VH_V_SE_ENT, VH_V_TE_SE, VH_V_SE_TRK;')
lines[i_decl] = lines[i_decl].replace(
    'private static volatile RefField VH_V_SE_ENT, VH_V_TE_SE, VH_V_SE_TRK;',
    'private static volatile RefField VH_V_SE_ENT, VH_V_TE_SE, VH_V_SE_TRK;')
i_off = find_one('private static volatile long O_V_SE_ENT = -1, O_V_TE_SE = -1,')
lines[i_off] = lines[i_off].replace(
    'private static volatile long O_V_SE_ENT = -1, O_V_TE_SE = -1,\n'
    '            O_V_ENT_TRACKED = -1, O_V_SE_TRK = -1;',
    'private static volatile long O_V_SE_ENT = -1, O_V_TE_SE = -1,\n'
    '            O_V_ENT_TRACKED = -1, O_V_SE_TRK = -1,\n'
    '            O_V_SE_CODEC = -1, O_V_CODEC_BASE = -1;')

# ---- 3. remove the mid-body censusVBase hook (retired by the verdict) ----
i_cb = find_one('public static void censusVBase(net.minecraft.server.level.ServerEntity se) {')
# the hook block: the javadoc above it (/** ... */) + the body to the closing brace
j = i_cb - 1
while j > 0 and not lines[j].strip().startswith('/**'):
    j -= 1
k = i_cb
depth = 0
started = False
while k < len(lines):
    depth += lines[k].count('{') - lines[k].count('}')
    if '{' in lines[k]:
        started = True
    if started and depth == 0:
        break
    k += 1
del lines[j:k + 1]
# re-find anchors after the deletion
i_hook = find_one('public static void censusVGate(net.minecraft.server.level.ServerEntity se) {')
# ---- 4. the ring-side helpers before censusVGate ----
HELPERS = '''    /** b139-fix4: the ring-side BASE pre-read (the vanilla-call rows). The
     *  pre-call read of the codec.base ref; null disables the post compare
     *  (the census off / the handles unresolved / the ledger absent). The
     *  mid-body censusVBase needle is RETIRED (the retransform
     *  INVALID_CLASS verdict — see compose_vlsn_needles). */
    private static Object vlsnBasePre(Object te) {
        if (!VLSN_ON || CADK_VBASE == null) return null;
        try {
            if (O_V_SE_CODEC < 0 && !initVlsnVh()) return null;
            Object se = VH_TE_SERVERENT.getObj(te);
            if (!(se instanceof net.minecraft.server.level.ServerEntity)) return null;
            Object codec = U.getObject(se, O_V_SE_CODEC);
            if (codec == null) return null;
            return U.getObject(codec, O_V_CODEC_BASE);
        } catch (Throwable vbp0) {
            vBad++; // the swallow keeps the ring row exact
            return null;
        }
    }

    /** b139-fix4: the ring-side BASE post-compare — the vanilla body
     *  advanced the base (setBase stored the FRESH trackingPosition Vec3
     *  ref — javap 26.3: `putfield base`) = the client-visible position
     *  send: the VBASE LSN stamp (the W6 analog's ledger, captured OUTSIDE
     *  the body; the mid-body needle retired by the retransform
     *  INVALID_CLASS verdict). The identity gate keys the ARENA slot. */
    private static void vlsnBasePost(Object te, Object base0, int sid,
            net.minecraft.world.entity.Entity ent) {
        if (!VLSN_ON || CADK_VBASE == null) return;
        try {
            Object se = VH_TE_SERVERENT.getObj(te);
            if (!(se instanceof net.minecraft.server.level.ServerEntity)) return;
            Object codec = U.getObject(se, O_V_SE_CODEC);
            if (codec == null) return;
            Object base1 = U.getObject(codec, O_V_CODEC_BASE);
            if (base1 == base0) return; // no base advance = no position send
            vBaseStamps++;
            if (sid < 0 || ent == null) return;
            if (ARENA[sid] != ent) return; // the identity gate
            long t = cadkTick;
            long prev = CADK_VBASE[sid];
            CADK_VBASE[sid] = t;
            if (prev != 0 && t > prev) CADK_VGAP[sid] = t - prev;
        } catch (Throwable vbp1) {
            vBad++; // the swallow keeps the ring row exact
        }
    }

'''
lines.insert(i_hook, HELPERS)

# ---- 5. the tparChain wiring (the pre/post around the vanilla call) ----
i_tc = find_one('private static void tparChain(')
i_gate = next(i for i in range(i_tc, i_tc + 12)
              if '.moonrise$hasPlayers() || et) {' in lines[i])
i_call = next(i for i in range(i_gate, i_gate + 6) if '.sendChanges();' in lines[i])
i_close = next(i for i in range(i_call, i_call + 4)
               if lines[i].strip() == '}')
# rewrite: boolean serve = ...; the pre-read; if (serve) { call }; the post
lines[i_gate] = lines[i_gate].replace(
    '.moonrise$hasPlayers() || et) {',
    '.moonrise$hasPlayers() || et;\n'
    '        Object vBase0 = serve ? vlsnBasePre(te) : null; // b139-fix4: the pre-read\n'
    '        if (serve) {')
lines.insert(i_close + 1, '''        if (vBase0 != null) {
            vlsnBasePost(te, vBase0, sid, ent); // b139-fix4: the post-compare stamp
        }
''')

open(PATH, 'w', encoding='utf-8').write(''.join(lines))
print('fix4 applied: the ring-side VBASE stamp wired; the mid-body hook removed')
