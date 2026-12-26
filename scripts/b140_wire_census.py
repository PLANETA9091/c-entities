#!/usr/bin/env python3
"""b140 WIRE CENSUS: the synchronizer census — moved-builds -> seenBy sends
-> client receipts, the per-cohort wire reconciliation.

Parses per leg (results/):
  - the hooks@ cadkv=/cadkvw=/cadkvk=/cadkvs=/cadkvsg= tokens (CeHooks b140,
    CE_VLSN=1): the build-side resync split + the send-side wire ledger;
  - the cadkvd=/cadkvg= tokens (the b139 pair, the cross contrast);
  - the BOTCAD windows (bot.js): the client view (pos = rel_move + move_look
    + sync + teleport; tele = sync_entity_position + entity_teleport).

THE 26.3 WIRE MODEL (javap ground truth, the b140 commit):
  the client's motion view = resync60 PositionSync (tc%60) + the onGround
  flip sync-branch events + teleports; the continuous movers with the
  alias-zero delta send NOTHING per move (the delta path rides resync=true
  only); the module shapes must PRESERVE those streams.

THE PRE-REGISTERED DECIDERS (b140):
  DV1 (the instrument): cadkv arm == ok (scheme 7 = ring+gate+send) AND
      vSendAll/tick > 0 on the ON leg — the send census MUST be live;
      exit 1 otherwise (the instrument broken).
  DV2 (THE WIRE EQUATION — THE DECIDER): B = vGateMoved/tick (the moved
      builds) vs S = (vSendSync + vSendPos)/tick (the pos-wire sends) vs
      W = vSendPlayers/tick (the carried sends, SUM seenBy.size()) vs
      R = BOTCAD pos/win / ticks-per-win (the client receipts):
      - W1-loss = B - S >= 5% of B  -> the builds that never became sends
        (the serve surface stops below the build);
      - W2-loss = S - W >= 5% of S  -> the seenBy-empty sends (the wire
        carried nobody);
      - W3-loss = W - R >= 5% of W  -> the wire/Via/client loss;
      - S == W and W ~= R           -> the wire is CLEAN end-to-end and the
        freeze lives at the BUILD CADENCE (the resync60/flip streams).
  DV3 (the build-side resync split): vGateSyncTc60/tick vs
      vGateSyncMoved/tick vs vGateRotPath/tick — the client motion channel
      (tc60) vs the holder-replaced events vs the rot/null cohort. The tc60
      cadence must be ALIVE (vGateSyncTc60 > 0); a dead tc60 stream = the
      frozen-client mechanism (the tickCount mirror fork — the b137 W8
      witness rides the same counter).
  DV4 (the REAL mover send cadence): the cadkvs= hist — the 17+ share (the
      resync60 cohort reads ~60 -> the 17+ bucket is the EXPECTED shape;
      the fresh interval cohort reads 1-4). The frozen share =
      cadkVSndFrozen/vTrk.
  DV5 (the WIRE-FROZEN witness — THE DECIDER): cadkVSndFrozen/tick > 0
      with the cadkvsg= age hist — the tracked movers whose pos-wire send
      is > 6 ticks stale while the applier keeps moving them: the serving
      stop PROVEN AT THE TRUE WIRE SURFACE.
  DV6 (the per-kind cohort): the pos-wire sends per entity kind
      (item/mob/other) — WHO freezes (the mob cohort is the user's
      complaint).

THE CLIENT-VIEW GATE (the paired parity, reported):
  G1  gapP50_med(ON) <= gapP50_med(OFF) * 1.10,
  G2  gapP95_med(ON) <= gapP95_med(OFF) * 1.10,
  G3  stuck: ON mean <= OFF mean + max(10, 0.25*OFF mean) AND
      ON band max <= OFF band max + 50.

Usage: b140_wire_census.py [flight_dir]
"""
import glob
import os
import re
import statistics as st
import sys

BOT_RE = re.compile(
    r'BOTCAD w=(\d+) known=(\d+) pos=(\d+) look=(\d+) gapP50=(\d+) '
    r'gapP95=(\d+) gapMax=(\d+) jit=([\d.]+) slow120=(\d+) slow500=(\d+) '
    r'stuck=(\d+) stuckMax=(\d+) tele=(\d+) spawns=(\d+) despawns=(\d+)')
HOOKS_RE = re.compile(r'hooks@T(-?\d+): ')
CADKV_RE = re.compile(
    r' cadkv=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/([a-z0-9]+)')
CADKVW_RE = re.compile(r' cadkvw=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVK_RE = re.compile(r' cadkvk=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVS_RE = re.compile(r' cadkvs=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVSG_RE = re.compile(r' cadkvsg=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVG_RE = re.compile(r' cadkvg=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVD_RE = re.compile(r' cadkvd=(\d+)/(\d+)/(\d+)')
MVSRV_RE = re.compile(r' mvsrv=(\d+)/(\d+)/(ok|BAD|arm|off)')

K_BUCKETS = ['1', '2', '3', '4', '5-8', '9-16', '17+']
K_MID = [1.0, 2.0, 3.0, 4.0, 6.5, 12.5, 25.0]
FZ_BUCKETS = ['7-10', '11-16', '17-32', '33-64', '65+']
TICKS_PER_WIN = 40  # the 2s BOTCAD window at 20 TPS


def parse_leg(resdir):
    out = {'bot': [], 'cadkv': []}
    bpath = os.path.join(resdir, 'bot.log')
    if os.path.exists(bpath):
        for line in open(bpath, errors='replace'):
            m = BOT_RE.search(line)
            if m:
                out['bot'].append({
                    'w': int(m.group(1)), 'known': int(m.group(2)),
                    'pos': int(m.group(3)), 'look': int(m.group(4)),
                    'p50': int(m.group(5)), 'p95': int(m.group(6)),
                    'max': int(m.group(7)), 'jit': float(m.group(8)),
                    'slow120': int(m.group(9)), 'slow500': int(m.group(10)),
                    'stuck': int(m.group(11)), 'stuckMax': int(m.group(12)),
                    'tele': int(m.group(13))})
    spath = os.path.join(resdir, 'server.log')
    if os.path.exists(spath):
        for line in open(spath, errors='replace'):
            if 'hooks@' not in line:
                continue
            t = HOOKS_RE.search(line)
            v = CADKV_RE.search(line)
            if t and v:
                rec = {'tick': int(t.group(1)),
                       'vTrk': int(v.group(1)), 'vFrozen': int(v.group(2)),
                       'vGhost': int(v.group(3)), 'vBad': int(v.group(4)),
                       'vDisp': int(v.group(5)), 'vBase': int(v.group(6)),
                       'vGate': int(v.group(7)), 'vMiss': int(v.group(8)),
                       'arm': v.group(9)}
                for key, rx, n in (
                        ('vw', CADKVW_RE, 8), ('vk', CADKVK_RE, 6),
                        ('vs', CADKVS_RE, 7), ('vsg', CADKVSG_RE, 5),
                        ('vg', CADKVG_RE, 7), ('vd', CADKVD_RE, 3)):
                    mm = rx.search(line)
                    if mm:
                        rec[key] = [int(mm.group(i)) for i in range(1, n + 1)]
                m2 = MVSRV_RE.search(line)
                if m2:
                    rec['mvsrv'] = [int(m2.group(1)), int(m2.group(2)),
                                    m2.group(3)]
                out['cadkv'].append(rec)
    return out


def band_windows(bot):
    if not bot:
        return []
    kmax = max(b['known'] for b in bot)
    cut = 0.9 * kmax
    return [b for b in bot if b['w'] > 5 and b['known'] >= cut]


def hist_stats(counts, mids):
    tot = sum(counts)
    if not tot:
        return None
    mean = sum(c * m for c, m in zip(counts, mids)) / tot
    shares = [c / tot for c in counts]
    return {'total': tot, 'mean': mean, 'shares': shares}


def fmt_hist(name, h, labels):
    if not h:
        print(f'{name}: EMPTY')
        return
    sh = ' '.join(f'{l}={s * 100:.1f}%' for l, s in zip(labels, h['shares']))
    print(f'{name}: total={h["total"]} mean={h["mean"]:.2f} {sh}')


def v_rates(cadkv):
    if len(cadkv) < 2:
        return None
    first, last = cadkv[0], cadkv[-1]
    ticks = last['tick'] - first['tick']
    if ticks <= 0:
        return None
    r = {}
    for key in ('vTrk', 'vFrozen', 'vGhost', 'vBad', 'vDisp', 'vBase',
                'vGate', 'vMiss'):
        r[key] = (last[key] - first[key]) / ticks
    for key in ('vw', 'vk', 'vs', 'vsg', 'vg', 'vd'):
        if key in first and key in last:
            r[key] = [last[key][i] - first[key][i]
                      for i in range(len(last[key]))]
    if 'mvsrv' in last:
        r['mvsrv'] = last['mvsrv']
    r['ticks'] = ticks
    r['arm'] = last['arm']
    return r


def fmt_leg(name, bot, rates):
    print(f'--- {name} ---')
    b = band_windows(bot)
    if b:
        print(f'BOTCAD band windows={len(b)} '
              f'known~{st.mean([x["known"] for x in b]):.0f} '
              f'pos/win~{st.mean([x["pos"] for x in b]):.0f} '
              f'tele/win~{st.mean([x["tele"] for x in b]):.0f}')
        print(f'  band gapP50_med={st.median([x["p50"] for x in b]):.0f}ms '
              f'gapP95_med={st.median([x["p95"] for x in b]):.0f}ms '
              f'gapMax={max(x["max"] for x in b)}ms')
        print(f'  band stuck mean={st.mean([x["stuck"] for x in b]):.1f} '
              f'max={max(x["stuck"] for x in b)} '
              f'stuckMax={max(x["stuckMax"] for x in b)}ms')
    else:
        print('BOTCAD: no band windows')
    if not rates:
        print('cadkv: NO TOKENS (the vanilla leg or the census absent)')
        return
    print(f'cadkv= arm={rates["arm"]} ticks={rates["ticks"]} '
          f'vTrk/tick={rates["vTrk"]:.1f} vFrozen/tick={rates["vFrozen"]:.2f} '
          f'vGhost/tick={rates["vGhost"]:.2f} vBad/tick={rates["vBad"]:.3f}')
    print(f'  sanity: disp/tick={rates["vDisp"]:.1f} gate/tick='
          f'{rates["vGate"]:.1f} miss/tick={rates["vMiss"]:.1f}')
    vw = rates.get('vw')
    if vw:
        a, s, p, ro, o, e, pl, mi = vw
        print(f'  WIRE: all={a / rates["ticks"]:.1f}/t sync={s / rates["ticks"]:.1f}/t '
              f'pos={p / rates["ticks"]:.1f}/t rot={ro / rates["ticks"]:.1f}/t '
              f'other={o / rates["ticks"]:.1f}/t')
        print(f'  SEENBY: empty={e / rates["ticks"]:.1f}/t '
              f'carried={pl / rates["ticks"]:.1f}/t miss={mi / rates["ticks"]:.3f}/t')
    vk = rates.get('vk')
    if vk and len(vk) == 6:
        sm, tc, rp, wi, wm, wo = vk
        t = rates['ticks']
        print(f'  BUILD-SPLIT: syncMoved={sm / t:.1f}/t syncTc60={tc / t:.1f}/t '
              f'rotPath={rp / t:.1f}/t')
        print(f'  WIRE-KIND: item={wi / t:.1f}/t mob={wm / t:.1f}/t '
              f'other={wo / t:.1f}/t')
    if 'vs' in rates:
        fmt_hist('cadkvs (the REAL inter-send cadence, MOVER cohort)',
                 hist_stats(rates['vs'], K_MID), K_BUCKETS)
    if 'vsg' in rates:
        fmt_hist('cadkvsg (the wire-frozen age hist)',
                 hist_stats(rates['vsg'], [8.5, 13.5, 24.5, 48.5, 90.0]),
                 FZ_BUCKETS)
    if 'vg' in rates:
        fmt_hist('cadkvg (the GATE cadence, MOVER cohort)',
                 hist_stats(rates['vg'], K_MID), K_BUCKETS)
    mv = rates.get('mvsrv')
    if mv:
        print(f'  MVSRV: stamps={mv[0]} missed={mv[1]} state={mv[2]} '
              f'({mv[0] / rates["ticks"]:.1f}/t)')
    if 'vd' in rates:
        tot = sum(rates['vd'])
        if tot:
            dz, mv, tn = rates['vd']
            print(f'cadkvd (the GATE DELTA): dz={dz / tot * 100:.1f}% '
                  f'moved={mv / tot * 100:.1f}% tiny={tn / tot * 100:.1f}% '
                  f'(total {tot})')


def wire_equation(rates, bot):
    """DV2: B (builds) -> S (pos-wire sends) -> W (carried) -> R (receipts)."""
    if not rates or 'vw' not in rates or not bot:
        return None
    t = rates['ticks']
    b = rates['vGate'] * 0  # B comes from the gate-delta moved cohort:
    vd = rates.get('vd', [0, 0, 0])
    B = vd[1] / t if len(vd) == 3 else 0.0  # moved builds/tick
    vw = rates['vw']
    S = (vw[1] + vw[2]) / t          # sync + pos sends/tick
    W = vw[6] / t                    # carried (SUM seenBy.size())/tick
    bb = band_windows(bot)
    if not bb:
        return None
    R = st.mean([x['pos'] for x in bb]) / TICKS_PER_WIN
    e = vw[5] / t
    print(f'WIRE EQUATION (per tick): B(moved builds)={B:.1f} -> '
          f'S(pos-wire sends)={S:.1f} -> W(carried)={W:.1f} -> '
          f'R(client receipts)={R:.1f}')
    losses = []
    if B > 0 and B - S >= 0.05 * B:
        losses.append(f'W1-loss B->S = {B - S:.1f}/t '
                      f'({(B - S) / B * 100:.1f}% of builds never sent)')
    if S > 0 and S - W >= 0.05 * S:
        losses.append(f'W2-loss S->W = {S - W:.1f}/t '
                      f'({(S - W) / S * 100:.1f}% carried nobody; '
                      f'empty={e:.1f}/t)')
    if W > 0 and W - R >= 0.05 * W:
        losses.append(f'W3-loss W->R = {W - R:.1f}/t '
                      f'({(W - R) / W * 100:.1f}% of the carried wire never '
                      f'reached the client)')
    if losses:
        for l in losses:
            print(f'  LOSS: {l}')
        return False
    print('  LOSS: none >= 5% — the wire is CLEAN end-to-end at this '
          'resolution; the freeze lives at the BUILD CADENCE (the '
          'resync60/flip streams — DV3/DV4 decide)')
    return True


def gate(bot_off, bot_on):
    b_off = band_windows(bot_off)
    b_on = band_windows(bot_on)
    if not b_off or not b_on:
        return None, 'no band windows'
    p50_off = st.median([x['p50'] for x in b_off])
    p50_on = st.median([x['p50'] for x in b_on])
    p95_off = st.median([x['p95'] for x in b_off])
    p95_on = st.median([x['p95'] for x in b_on])
    sm_off = st.mean([x['stuck'] for x in b_off])
    sm_on = st.mean([x['stuck'] for x in b_on])
    sx_off = max(x['stuck'] for x in b_off)
    sx_on = max(x['stuck'] for x in b_on)
    g1 = p50_on <= p50_off * 1.10
    g2 = p95_on <= p95_off * 1.10
    g3 = (sm_on <= sm_off + max(10, 0.25 * sm_off)
          and sx_on <= sx_off + 50)
    verdict = 'PASS' if (g1 and g2 and g3) else 'FAIL'
    print(f'CLIENT-VIEW GATE: {verdict} '
          f'(G1 {p50_on:.0f}<={p50_off:.0f}*1.10 {g1} | '
          f'G2 {p95_on:.0f}<={p95_off:.0f}*1.10 {g2} | '
          f'G3 stuck {sm_on:.1f}/{sx_on} vs {sm_off:.1f}/{sx_off} {g3})')
    return (g1, g2, g3), verdict


def main(flight_dir):
    dirs = sorted(glob.glob(os.path.join(flight_dir, '**', 'results'),
                            recursive=True))
    legs = {}
    for d in dirs:
        name = os.path.basename(os.path.dirname(d.rstrip('/')))
        legs[name] = parse_leg(d)
    if not legs:
        raise SystemExit('no results/ dirs found')
    def leg_of(*suffixes):
        for k, v in legs.items():
            if any(k.endswith(s) for s in suffixes):
                return v
        return None
    off = leg_of('-off', 'vanilla')
    on = leg_of('-on', 'module')
    r_off = v_rates(off['cadkv']) if off else None
    r_on = v_rates(on['cadkv']) if on else None
    fmt_leg('OFF (vanilla)', off['bot'] if off else [], r_off)
    fmt_leg('ON (module + wire census)', on['bot'] if on else [], r_on)
    if on:
        # ---- DV1: the instrument ----
        if not r_on or r_on['arm'] != 'ok':
            print('DV1 FAIL: the census arm is not ok '
                  f'({r_on["arm"] if r_on else "no tokens"}) — the '
                  f'send needle refused or the handoff raced: the '
                  f'instrument broken')
            sys.exit(1)
        vw = r_on.get('vw')
        if not vw or vw[0] <= 0:
            print('DV1 FAIL: vSendAll=0 — the send census never fired')
            sys.exit(1)
        print(f'DV1 PASS: the wire census live (arm=ok, '
              f'vSendAll/tick={vw[0] / r_on["ticks"]:.1f}, '
              f'vBad/tick={r_on["vBad"]:.3f})')
        # ---- DV2: THE WIRE EQUATION ----
        weq = wire_equation(r_on, on['bot'])
        # ---- DV3: the build-side resync split ----
        vk = r_on.get('vk')
        if vk and len(vk) == 6:
            sm, tc, rp, wi, wm, wo = vk
            t = r_on['ticks']
            print(f'DV3: the build-side resync split over {t} ticks — '
                  f'syncMoved={sm / t:.1f}/t syncTc60={tc / t:.1f}/t '
                  f'rotPath={rp / t:.1f}/t')
            if tc > 0:
                print('DV3a PASS: the tc60 cadence is ALIVE (the client '
                      'motion channel builds)')
            else:
                print('DV3a FAIL: vGateSyncTc60=0 — the resync60 stream is '
                      'DEAD (the frozen-client mechanism: the tickCount '
                      'fork — the b137 W8 witness rides the same counter)')
            print(f'DV6: the pos-wire sends per kind — item={wi / t:.1f}/t '
                  f'mob={wm / t:.1f}/t other={wo / t:.1f}/t')
        else:
            print('DV3/DV6: cadkvk= EMPTY — the build split missing')
        # ---- DV4: the REAL send cadence ----
        if 'vs' in r_on:
            h = hist_stats(r_on['vs'], K_MID)
            if h:
                fresh = sum(h['shares'][:4]) * 100
                stale = h['shares'][6] * 100
                print(f'DV4: the mover-cohort REAL inter-send cadence — '
                      f'fresh (gap<=4) {fresh:.1f}%, 17+ {stale:.1f}% '
                      f'(mean {h["mean"]:.2f}) — the resync60 cohort reads '
                      f'~60 (the 17+ bucket); the module cadki contrast: '
                      f'47.3% at 17+ (b137)')
        # ---- DV5: THE WIRE-FROZEN witness ----
        if r_on['vFrozen'] > 0 or 'vsg' in r_on:
            pass
        if r_on.get('vsg') is not None or True:
            sg = r_on.get('vsg')
            fz = r_on.get('vFrozen', 0)
            if sg is not None and sum(sg) > 0:
                t = r_on['ticks']
                print(f'DV5 HIT: the WIRE-FROZEN cohort — cadkVSndFrozen/'
                      f'tick={sum(sg) / t:.2f} (the age hist '
                      f'{sg}) — the tracked movers whose pos-wire send is '
                      f'stale while moving: the serving stop PROVEN AT THE '
                      f'TRUE WIRE SURFACE')
            elif r_on['vTrk'] > 0:
                print(f'DV5 MISS: no wire-frozen cohort (the pos-wire sends '
                      f'track the movers; vTrk/tick={r_on["vTrk"]:.1f})')
    if off and on:
        gate(off['bot'], on['bot'])
    if on and weq is not None:
        print(f'WIRE RECONCILIATION: {"CLEAN" if weq else "LOSSES NAMED"}')


if __name__ == '__main__':
    d = sys.argv[1] if len(sys.argv) > 1 else \
        '/home/z/my-project/work/b140/art'
    main(d)
