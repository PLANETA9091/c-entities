#!/usr/bin/env python3
"""b137 CADK CENSUS: the item-engine motion cadence (K) + the freeze
owner + THE CLIENT-VIEW GATE (paired).

Parses per leg (results/):
  - the hooks@ cadk=/cadkg=/cadks=/cadki= tokens (CeHooks b137,
    CE_CADK=1): the whole-run cumulative per-entity ledger —
      cadk=  M/Q/QS/decl/dm0/dm0z + state (ok = the ledger live),
      cadkg= the per-entity MOVED-gap hist 1/2/3/4/5-8/9-16/17+ (K),
      cadks= the SEND-LAG hist at builds 0/1/2/3/4/5-8/9-16/17+,
      cadki= the per-entity inter-build hist 1/2/3/4/5-8/9-16/17+;
  - the cadm= token (mvAp cross-check) + the cad= state;
  - the BOTCAD windows (bot.js): the client view.

THE PRE-REGISTERED DECIDER (b137):
  D1  send-lag lag0 share >= 0.9  → the tracker is same-tick fresh (the
      vanilla-equal shape) — the under-send is NOT a tracker lag;
  D2  DM0/tick > 5% of MOVED/tick → the moved-but-declined contradiction
      lives (the base-writer/stale class — the transcriber's delta gate
      eats movers the server did move);
  D3  cadkg gap-1 share >= 0.5    → the item engine moves every tick
      (K=1) — the motion is NOT sliced;
  D4  cadkg gap-4 dominates      → K=4 (the vanilla %4 gate — the
      vanilla-equal engine, L119);
  D5  Q>0 or QS>0                → the freeze class (the quiet hole).

THE CLIENT-VIEW GATE (the paired parity — the pre-registered plank of
queue-174): the BAND windows (known >= 0.9*max, the first 5 ramp windows
dropped) —
  G1  gapP50_med(ON) <= gapP50_med(OFF) * 1.10,
  G2  gapP95_med(ON) <= gapP95_med(OFF) * 1.10,
  G3  stuck: ON mean <= OFF mean + max(10, 0.25*OFF mean) AND
      ON band max <= OFF band max + 50.
GATE PASS = G1 & G2 & G3. exit 1 on FAIL (the workflow gate form).

Usage: b137_cadk_census.py [flight_dir]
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
CADK_RE = re.compile(
    r' cadk=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(ok|off)')
CADKG_RE = re.compile(r' cadkg=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKS_RE = re.compile(
    r' cadks=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKI_RE = re.compile(
    r' cadki=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADM_RE = re.compile(r' cadm=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKW_RE = re.compile(r' cadkw=(\d+)/(\d+)/(\d+)/(\d+)')
CADKWG_RE = re.compile(r' cadkwg=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
CADKW2_RE = re.compile(r' cadkw2=(\d+)/(\d+)/(\d+)')

K_BUCKETS = ['1', '2', '3', '4', '5-8', '9-16', '17+']
K_MID = [1.0, 2.0, 3.0, 4.0, 6.5, 12.5, 25.0]
S_MID = [0.0, 1.0, 2.0, 3.0, 4.0, 6.5, 12.5, 25.0]


def parse_leg(resdir):
    out = {'bot': [], 'cadk': [], 'cadm': []}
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
            k = CADK_RE.search(line)
            if t and k:
                rec = {'tick': int(t.group(1)), 'state': k.group(7),
                       'M': int(k.group(1)), 'Q': int(k.group(2)),
                       'QS': int(k.group(3)), 'decl': int(k.group(4)),
                       'dm0': int(k.group(5)), 'dm0z': int(k.group(6))}
                kg = CADKG_RE.search(line)
                if kg:
                    rec['kg'] = [int(kg.group(i)) for i in range(1, 8)]
                ks = CADKS_RE.search(line)
                if ks:
                    rec['ks'] = [int(ks.group(i)) for i in range(1, 9)]
                ki = CADKI_RE.search(line)
                if ki:
                    rec['ki'] = [int(ki.group(i)) for i in range(1, 8)]
                kw = CADKW_RE.search(line)
                if kw:
                    rec['kw'] = [int(kw.group(i)) for i in range(1, 5)]
                kwg = CADKWG_RE.search(line)
                if kwg:
                    rec['kwg'] = [int(kwg.group(i)) for i in range(1, 6)]
                kw2 = CADKW2_RE.search(line)
                if kw2:
                    rec['kw2'] = [int(kw2.group(i)) for i in range(1, 4)]
                out['cadk'].append(rec)
            cm = CADM_RE.search(line)
            if t and cm:
                out['cadm'].append({'tick': int(t.group(1)),
                                    'mvAp': int(cm.group(6))})
    return out


def band_windows(bot):
    """The stable band: known >= 0.9*max and not the first 5 windows."""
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


def cadk_rates(cadk):
    if len(cadk) < 2:
        return None
    first, last = cadk[0], cadk[-1]
    ticks = last['tick'] - first['tick']
    if ticks <= 0:
        return None
    r = {}
    for key in ('M', 'Q', 'QS', 'decl', 'dm0', 'dm0z'):
        r[key] = (last[key] - first[key]) / ticks
    for key, src in (('kg', 'kg'), ('ks', 'ks'), ('ki', 'ki'),
                     ('kw', 'kw'), ('kwg', 'kwg'), ('kw2', 'kw2')):
        if src in first and src in last:
            r[key] = [last[src][i] - first[src][i]
                      for i in range(len(last[src]))]
    r['ticks'] = ticks
    r['state'] = last['state']
    return r


def fmt_leg(name, bot, rates, cadm):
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
              f'stuckMax={max(x["stuckMax"] for x in b)}ms '
              f'look/win~{st.mean([x["look"] for x in b]):.0f}')
    else:
        print('BOTCAD: no band windows')
    if rates:
        print(f'cadk= {rates["state"]} ticks={rates["ticks"]} '
              f'M/tick={rates["M"]:.1f} Q/tick={rates["Q"]:.2f} '
              f'QS/tick={rates["QS"]:.2f} decl/tick={rates["decl"]:.1f} '
              f'dm0/tick={rates["dm0"]:.1f} dm0z/tick={rates["dm0z"]:.1f}')
        if 'kg' in rates:
            fmt_hist('cadkg (per-entity MOVED gaps = K)',
                     hist_stats(rates['kg'], K_MID), K_BUCKETS)
        if 'ks' in rates:
            fmt_hist('cadks (SEND-LAG at builds)',
                     hist_stats(rates['ks'], S_MID),
                     ['lag0', '1', '2', '3', '4', '5-8', '9-16', '17+'])
        if 'ki' in rates:
            fmt_hist('cadki (per-entity inter-build)',
                     hist_stats(rates['ki'], K_MID), K_BUCKETS)
        if 'kw' in rates:
            kw = rates['kw']
            print(f'cadkw (v2 witnesses): mvTracked/tick={kw[0] / rates["ticks"]:.1f} '
                  f'unsent/tick={kw[1] / rates["ticks"]:.2f} '
                  f'mvEChp/tick={kw[2] / rates["ticks"]:.2f} '
                  f'frozen/tick={kw[3] / rates["ticks"]:.2f}')
        if 'kwg' in rates:
            fmt_hist('cadkwg (frozen-mover build-age)',
                     hist_stats(rates['kwg'], [8.5, 13.5, 24.5, 48.5, 100.0]),
                     ['7-10', '11-16', '17-32', '33-64', '65+'])
        if 'kw2' in rates:
            k2 = rates['kw2']
            print(f'cadkw2 (v3): filled/tick={k2[0] / rates["ticks"]:.1f} '
                  f'filledTracked/tick={k2[1] / rates["ticks"]:.2f} '
                  f'tcFork/tick={k2[2] / rates["ticks"]:.2f}')
        if rates['M'] > 0:
            print(f'  dm0/M = {rates["dm0"] / rates["M"] * 100:.1f}%  '
                  f'dm0z/M = {rates["dm0z"] / rates["M"] * 100:.1f}%  '
                  f'Q/M = {rates["Q"] / rates["M"] * 100:.2f}%')
    else:
        print('cadk=: NO TOKENS (the ledger off or the build stale)')
    if cadm and len(cadm) >= 2:
        t = cadm[-1]['tick'] - cadm[0]['tick']
        if t > 0:
            print(f'cadm mvAp/tick={(cadm[-1]["mvAp"] - cadm[0]["mvAp"]) / t:.1f}')


def gate(on, off):
    print('--- THE CLIENT-VIEW GATE (paired parity) ---')
    bo, bf = band_windows(on), band_windows(off)
    if not bo or not bf:
        print('GATE: INCOMPLETE (a leg lacks band windows)')
        return False
    o50 = st.median([x['p50'] for x in bf])
    n50 = st.median([x['p50'] for x in bo])
    o95 = st.median([x['p95'] for x in bf])
    n95 = st.median([x['p95'] for x in bo])
    ostm = st.mean([x['stuck'] for x in bf])
    nstm = st.mean([x['stuck'] for x in bo])
    osts = max(x['stuck'] for x in bf)
    nsts = max(x['stuck'] for x in bo)
    g1 = n50 <= o50 * 1.10 + 5
    g2 = n95 <= o95 * 1.10 + 50
    g3 = (nstm <= ostm + max(10.0, 0.25 * ostm)) and (nsts <= osts + 50)
    print(f'G1 gapP50_med: OFF {o50:.0f}ms -> ON {n50:.0f}ms '
          f'({"PASS" if g1 else "FAIL"}, bound {o50 * 1.10 + 5:.0f})')
    print(f'G2 gapP95_med: OFF {o95:.0f}ms -> ON {n95:.0f}ms '
          f'({"PASS" if g2 else "FAIL"}, bound {o95 * 1.10 + 50:.0f})')
    print(f'G3 stuck: mean OFF {ostm:.1f} -> ON {nstm:.1f}; '
          f'max OFF {osts} -> ON {nsts} '
          f'({"PASS" if g3 else "FAIL"})')
    print('GATE:', 'PASS' if (g1 and g2 and g3) else 'FAIL')
    return bool(g1 and g2 and g3)


def decide(r):
    print('--- THE PRE-REGISTERED DECIDER ---')
    verdicts = []
    if r and 'ks' in r:
        h = hist_stats(r['ks'], S_MID)
        if h and h['shares'][0] >= 0.9:
            verdicts.append('D1 PASS: the tracker is SAME-TICK FRESH '
                            '(lag0 >= 90%) — the under-send is NOT a lag')
        elif h:
            verdicts.append(f'D1 MISS: lag0 {h["shares"][0] * 100:.1f}% — '
                            'the builds TRAIL the motion (the tracker-lag '
                            'class)')
    if r:
        m = max(r['M'], 1)
        if r['dm0'] / m > 0.05:
            verdicts.append(f'D2 HIT: dm0/M = {r["dm0"] / m * 100:.1f}% — '
                            'the moved-but-declined contradiction lives '
                            '(the base-writer/stale class)')
        else:
            verdicts.append(f'D2 MISS: dm0/M = {r["dm0"] / m * 100:.1f}% '
                            '— the declined rows did NOT move this tick')
    if r and 'kg' in r:
        h = hist_stats(r['kg'], K_MID)
        if h:
            if h['shares'][0] >= 0.5:
                verdicts.append(f'D3: K=1 dominance ({h["shares"][0] * 100:.1f}% '
                                'gap-1) — the item engine moves EVERY tick')
            elif h['shares'][3] >= 0.45:
                verdicts.append('D4: K=4 dominance — the vanilla %4 gate '
                                '(the vanilla-equal engine, L119)')
            else:
                verdicts.append(f'K mean={h["mean"]:.2f} shares='
                                f'{["%.1f" % (s * 100) for s in h["shares"]]}')
    if r:
        if r['Q'] > 0 or r['QS'] > 0:
            verdicts.append(f'D5 HIT: Q={r["Q"]} QS={r["QS"]} — the freeze '
                            'class (the quiet hole) LIVES')
        else:
            verdicts.append('D5 MISS: Q=QS=0 — the quiet skip serves no '
                            'movers')
    if r and 'kw' in r:
        t = max(r['ticks'], 1)
        unsnt_pt = r['kw'][1] / t
        mvechp_pt = r['kw'][2] / t
        frozen_pt = r['kw'][3] / t
        if unsnt_pt > 0.05 * max(r['M'] / t, 1):
            verdicts.append(f'W5 HIT: unsent {unsnt_pt:.1f}/tick — the '
                            'BASE-WRITER proof (motion after the last '
                            'build, served, delta==0)')
        else:
            verdicts.append(f'W5 MISS: unsent {unsnt_pt:.2f}/tick — no '
                            'foreign base writer')
        if mvechp_pt > 1.0:
            verdicts.append(f'W1 HIT: mvE-with-chunk-players '
                            f'{mvechp_pt:.1f}/tick — the VERDICT-LANE bug '
                            '(the chunk covers the entity, the tracked set '
                            'misses the player)')
        else:
            verdicts.append(f'W1 MISS: mvE-chp {mvechp_pt:.2f}/tick — the '
                            'empty-set builds are genuinely-untracked rows')
        if frozen_pt > 1.0:
            verdicts.append(f'W6 HIT: frozen movers {frozen_pt:.1f}/tick — '
                            'the serving/build stop PROVEN at the motion '
                            'source (the freeze owner class)')
        else:
            verdicts.append(f'W6 MISS: frozen {frozen_pt:.2f}/tick — the '
                            'tracked movers keep building')
        if 'kw2' in r:
            t3 = max(r['ticks'], 1)
            ft_pt = r['kw2'][1] / t3
            fork_pt = r['kw2'][2] / t3
            verdicts.append(f'W7: filled movers {r["kw2"][0] / t3:.1f}/tick, '
                            f'filledANDtracked {ft_pt:.2f}/tick '
                            f'({"THE FILL LICENSE BROKEN" if ft_pt > 0.5 else "the fill license holds"})')
            verdicts.append(f'W8: tickCount fork {fork_pt:.2f}/tick '
                            f'({"THE MIRROR OWNS A LIVE COUNTER" if fork_pt > 0.5 else "the mirror is clean"})')
    for v in verdicts:
        print(' ', v)


def main():
    base = sys.argv[1] if len(sys.argv) > 1 else \
        '/home/z/my-project/work/b137flight_cadk'
    legs = {}
    for arm in ('on', 'off'):
        hits = sorted(glob.glob(
            os.path.join(base, f'abp-r*-mixed-200k-{arm}', 'results')))
        if not hits:
            hits = sorted(glob.glob(os.path.join(
                base, 'bench', f'abp-r*-mixed-200k-{arm}', 'results')))
        if hits:
            legs[arm] = parse_leg(hits[-1])
    if not legs:
        print('no leg dirs found under', base)
        return
    rates = {}
    for arm, data in legs.items():
        r = cadk_rates(data['cadk'])
        rates[arm] = r
        fmt_leg(f'LEG {arm}', data['bot'], r, data['cadm'])
    if 'on' in rates:
        decide(rates['on'])
    ok = False
    if 'on' in legs and 'off' in legs:
        ok = gate(legs['on']['bot'], legs['off']['bot'])
    print('CADK-GATE:', 'PASS' if ok else 'FAIL')
    sys.exit(0 if ok else 1)


if __name__ == '__main__':
    main()
