#!/usr/bin/env python3
"""b139 VLSN CENSUS: the vanilla-body serving census (the W6 analog for
the family-off shapes) + THE CLIENT-VIEW GATE (paired).

Parses per leg (results/):
  - the hooks@ cadkv=/cadkvg=/cadkvf= tokens (CeHooks b139, CE_VLSN=1):
      cadkv=  vTrk/vFrozen/vGhost/vBad/arm-state (ok = both needles live),
      cadkvg= the mover-cohort vanilla inter-send gap hist
              1/2/3/4/5-8/9-16/17+ (the vanilla body's own cadence),
      cadkvf= the frozen-age hist 7-10/11-16/17-32/33-64/65+;
  - the cadk=/cadkg=/cadki= tokens (the b137 module-side pair for the
    contrast);
  - the BOTCAD windows (bot.js): the client view.

THE PRE-REGISTERED DECIDER (b139):
  DV1 (the instrument): cadkv arm == ok AND vTrk/tick > 0 on the ON leg
      — the census MUST be live; exit 1 otherwise (the instrument broken).
  DV2 (the W6 analog — THE DECIDER): vFrozen/tick > 0 with the fz hist
      — the vanilla body's own serving stalls for tracked movers while
      the applier keeps moving them: the serving/build stop PROVEN AT
      THE VANILLA MOTION SOURCE on the family-off shape. The frozen
      share = vFrozen / vTrk names the cohort size.
  DV3 (the ghost class): vGhost/tick > 0 — the move gate fires (VBUILD
      fresh within 2 ticks) but the base never advances (>6 stale) for a
      tracked mover: the client-invisible serving class at the vanilla
      body.
  DV4 (the vanilla cadence contrast): the cadkvg hist — gap-4 dominant
      = the vanilla-equal interval shape (%4); a heavy 17+ share = the
      stall cohort the client feels. The cross-flight pair: the ON-leg
      cadki (the b137 read: 47.3% at 17+) vs this OFF-shape vanilla read.

THE CLIENT-VIEW GATE (the paired parity, the b137 plank — reported, not
a brick blocker: the b138 differential already FAILED it honestly on this
shape and the census documents the working mirror state) — the BAND
windows (known >= 0.9*max, the first 5 ramp windows dropped):
  G1  gapP50_med(ON) <= gapP50_med(OFF) * 1.10,
  G2  gapP95_med(ON) <= gapP95_med(OFF) * 1.10,
  G3  stuck: ON mean <= OFF mean + max(10, 0.25*OFF mean) AND
      ON band max <= OFF band max + 50.

Usage: b139_vlsn_census.py [flight_dir]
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
CADKVG_RE = re.compile(r' cadkvg=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVF_RE = re.compile(r' cadkvf=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKVD_RE = re.compile(r' cadkvd=(\d+)/(\d+)/(\d+)')
CADKI_RE = re.compile(
    r' cadki=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADK_RE = re.compile(
    r' cadk=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(ok|off)')

K_BUCKETS = ['1', '2', '3', '4', '5-8', '9-16', '17+']
K_MID = [1.0, 2.0, 3.0, 4.0, 6.5, 12.5, 25.0]
FZ_BUCKETS = ['7-10', '11-16', '17-32', '33-64', '65+']


def parse_leg(resdir):
    out = {'bot': [], 'cadkv': [], 'cadk': []}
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
                vg = CADKVG_RE.search(line)
                if vg:
                    rec['vg'] = [int(vg.group(i)) for i in range(1, 8)]
                vf = CADKVF_RE.search(line)
                if vf:
                    rec['vf'] = [int(vf.group(i)) for i in range(1, 6)]
                vd = CADKVD_RE.search(line)
                if vd:
                    rec['vd'] = [int(vd.group(i)) for i in range(1, 4)]
                ki = CADKI_RE.search(line)
                if ki:
                    rec['ki'] = [int(ki.group(i)) for i in range(1, 8)]
                k = CADK_RE.search(line)
                if k:
                    rec['M'] = int(k.group(1))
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
                'vGate', 'vMiss', 'M'):
        r[key] = (last[key] - first[key]) / ticks
    for key in ('vg', 'vf', 'vd', 'ki'):
        if key in first and key in last:
            r[key] = [last[key][i] - first[key][i]
                      for i in range(len(last[key]))]
    r['ticks'] = ticks
    r['arm'] = last['arm']
    return r


def fmt_leg(name, bot, rates):
    print(f'--- {name} ---')
    b = band_windows(bot)
    if b:
        print(f'BOTCAD band windows={len(b)} '
              f'known~{st.mean([x["known"] for x in b]):.0f} '
              f'pos/win~{st.mean([x["pos"] for x in b]):.0f}')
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
    print(f'  sanity: disp/tick={rates["vDisp"]:.1f} base/tick={rates["vBase"]:.1f} '
          f'gate/tick={rates["vGate"]:.1f} miss/tick={rates["vMiss"]:.1f}')
    if 'vg' in rates:
        fmt_hist('cadkvg (the vanilla inter-send cadence, MOVER cohort)',
                 hist_stats(rates['vg'], K_MID), K_BUCKETS)
    if 'vf' in rates:
        fmt_hist('cadkvf (the frozen-age hist, the W6 analog)',
                 hist_stats(rates['vf'], [8.5, 13.5, 24.5, 48.5, 90.0]),
                 FZ_BUCKETS)
    if 'vd' in rates:
        tot = sum(rates['vd'])
        if tot:
            dz, mv, tn = rates['vd']
            print(f'cadkvd (the GATE DELTA distribution): dz={dz / tot * 100:.1f}% '
                  f'moved={mv / tot * 100:.1f}% tiny={tn / tot * 100:.1f}% '
                  f'(total {tot})')
        else:
            print('cadkvd: EMPTY')
    if 'ki' in rates:
        fmt_hist('cadki (the module inter-build pair, the cross contrast)',
                 hist_stats(rates['ki'], K_MID), K_BUCKETS)
    if rates['vTrk'] > 0 and rates['vFrozen'] > 0:
        print(f'  frozen share of tracked movers: '
              f'{rates["vFrozen"] / rates["vTrk"] * 100:.1f}%')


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
    fmt_leg('ON (module, family-off + census)', on['bot'] if on else [], r_on)
    if on:
        # ---- DV1: the instrument ----
        if not r_on or r_on['arm'] != 'ok':
            print('DV1 FAIL: the census arm is not ok '
                  f'({r_on["arm"] if r_on else "no tokens"}) — the instrument broken')
            sys.exit(1)
        if r_on['vTrk'] <= 0:
            print('DV1 FAIL: the witness never fired (vTrk=0) — the census dead')
            sys.exit(1)
        print(f'DV1 PASS: the census live (vTrk/tick={r_on["vTrk"]:.1f}, '
              f'arm={r_on["arm"]}, vBad/tick={r_on["vBad"]:.3f})')
        # ---- DV1b/1c: the discriminating sanity table (b139-fix2) ----
        if r_on['vDisp'] <= 0:
            print('DV1b: disp=0 — the vanilla sendChanges is NEVER entered '
                  'on this shape (the tracker pass walk itself starves)')
        elif r_on['vBase'] <= 0 and r_on['vMiss'] > 0:
            print(f'DV1c: base=0 with miss/tick={r_on["vMiss"]:.1f} — the '
                  f'ARENA identity gate eats the stamps (the census keyspace '
                  f'mismatch — a census bug, not a server verdict)')
        elif r_on['vGate'] <= 0:
            print('DV1d: disp>0 but gate=0 — the move gate NEVER fires at '
                  'the vanilla body (the interval/needsSync channel dead)')
        elif r_on['vBase'] <= 0:
            print(f'DV1e: disp>0 gate>0 base=0 — the gate fires but the '
                  f'base never advances (the ghost class at the body)')
        else:
            print(f'DV1f: disp/tick={r_on["vDisp"]:.1f} base/tick='
                  f'{r_on["vBase"]:.1f} gate/tick={r_on["vGate"]:.1f} — the '
                  f'vanilla body SERVES (the per-slot ledger is alive; the '
                  f'cadkvg hist below is the vanilla cadence)')
        # ---- DV2: the W6 analog ----
        if r_on['vFrozen'] > 0:
            print(f'DV2 HIT: the vanilla-body serving stalls for tracked '
                  f'movers (vFrozen/tick={r_on["vFrozen"]:.2f}, share '
                  f'{r_on["vFrozen"] / r_on["vTrk"] * 100:.1f}% of tracked) '
                  f'— the W6 analog PROVEN AT THE VANILLA MOTION SOURCE '
                  f'on the family-off shape')
        else:
            print('DV2 MISS: no frozen tracked movers — the vanilla body '
                  'serves the mover cohort (the module-side W6 class is '
                  'the module\'s own serve path)')
        # ---- DV5: the gate delta distribution (b139-fix5) ----
        if 'vd' in r_on:
            tot = sum(r_on['vd'])
            if tot:
                dz, mv, tn = r_on['vd']
                print(f'DV5: the gate delta distribution over {tot} fires — '
                      f'dz={dz / tot * 100:.1f}% moved={mv / tot * 100:.1f}% '
                      f'tiny={tn / tot * 100:.1f}%')
                if mv > 0 and r_on['vBase'] <= 0:
                    # b139 v6 VERDICT: NOT the plumbing drift — the STRUCTURAL
                    # 26.3 alias truth (javap-proven): the ctor's setBase(
                    # trackingPosition()) aliases the codec.base to the
                    # entity's position Vec3 holder, and setPosRaw mutates the
                    # holder IN PLACE (getfield position; getfield Vec3.x;
                    # dcmpl ...) — the base ref NEVER changes after the ctor,
                    # so the ring-side identity compare can never fire. The
                    # vanilla serving counter = vGateMoved (moved ⇒ the
                    # positional build ⇒ the send in the same body).
                    print(f'DV6 (the 26.3 alias truth): vBase=0 is STRUCTURAL '
                          f'(the base ref never changes — the ctor aliases it '
                          f'to the position holder, setPosRaw mutates in '
                          f'place); the vanilla serving counter = vGateMoved '
                          f'({mv}, {mv / r_on["ticks"]:.1f}/tick builds)')
                elif dz / tot >= 0.5:
                    print('DV5 HIT: the gate delta reads EXACT zero for the '
                          'dominant cohort — the base holds the current '
                          'position WITHOUT a client-visible send: the W5/ghost '
                          'class AT the vanilla body (the freeze mechanism is '
                          'below both serve paths)')
        # ---- DV3: the ghost class ----
        if r_on['vGhost'] > 0:
            print(f'DV3 HIT: the gate-fires-base-never-advances class '
                  f'(vGhost/tick={r_on["vGhost"]:.2f}) — the client-'
                  f'invisible serving at the vanilla body')
        else:
            print('DV3 MISS: no ghost cohort')
        # ---- DV4: the vanilla cadence ----
        if 'vg' in r_on:
            h = hist_stats(r_on['vg'], K_MID)
            if h:
                fresh = sum(h['shares'][:4]) * 100
                stale = h['shares'][6] * 100
                print(f'DV4: the vanilla mover-cohort inter-send cadence — '
                      f'fresh (gap<=4) {fresh:.1f}%, 17+ {stale:.1f}% '
                      f'(mean {h["mean"]:.2f}) — the ON-leg cadki contrast: '
                      f'47.3% at 17+ (b137)')
    if off and on:
        gate(off['bot'], on['bot'])


if __name__ == '__main__':
    d = sys.argv[1] if len(sys.argv) > 1 else \
        '/home/z/my-project/work/b139/art'
    main(d)
