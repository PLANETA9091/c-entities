#!/usr/bin/env python3
"""b135 CADENCE CENSUS: the client-view stutter read (paired).

Parses per leg (bot.log + server.log):
  - the BOTCAD lines (bot.js b135): the per-window client-view cadence —
    the move-family inter-arrival distribution (gapP50/gapP95/gapMax/jit),
    the hitch cohort (slow120/slow500), the freeze cohort (stuck/stuckMax),
    the full-position sync mass (tele), the rotation mass (rot);
  - the hooks@ cad= token (CeHooks b135): cad=run/move/slow/sync/exit —
    the per-tick server-side verdict deltas (per-100-tick hooks@ lines);
  - the PGF w= lines (the 2s wallclock windows) — the pause/GC correlation
    of the worst BOTCAD windows.

The readout pairs ON vs OFF and names the mechanism:
  - OFF gapP95 heavy too  → the vanilla/day class (the load shape);
  - ON gapP95 >> OFF      → the module-made cadence class;
  - cad slow/tick heavy   → the sub-threshold cohort (the resync60 3s
    step class) — the fix = the cadence-send brick;
  - stuck > 0             → the freeze cohort (the worst stutter shape);
  - gapMax windows co-anchored with the GC/pause PGF windows → the
    arrival-jitter class (the tail fix owns it).

Usage: b135_cad_census.py [flight_dir]   (default work/b135flight_cad)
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
CAD_RE = re.compile(
    r' cad=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(ok|off|arm|BAD)')
CADM_RE = re.compile(
    r' cadm=(\d+)/(\d+)/(\d+)/(\d+)/(\d+)/(\d+)')
PGF_RE = re.compile(r'\[c-entities\] PGF w=(\d+)')


def parse_leg(resdir):
    out = {'bot': [], 'cad': [], 'cadm': [], 'pgf_windows': 0}
    bpath = os.path.join(resdir, 'bot.log')
    if os.path.exists(bpath):
        for line in open(bpath, errors='replace'):
            m = BOT_RE.search(line)
            if m:
                out['bot'].append({
                    'w': int(m.group(1)), 'known': int(m.group(2)),
                    'pos': int(m.group(3)), 'look': int(m.group(4)),
                    'p50': int(m.group(5)),
                    'p95': int(m.group(6)), 'max': int(m.group(7)),
                    'jit': float(m.group(8)), 'slow120': int(m.group(9)),
                    'slow500': int(m.group(10)), 'stuck': int(m.group(11)),
                    'stuckMax': int(m.group(12)), 'tele': int(m.group(13)),
                    'spawns': int(m.group(14)),
                    'despawns': int(m.group(15))})
    spath = os.path.join(resdir, 'server.log')
    if os.path.exists(spath):
        for line in open(spath, errors='replace'):
            if 'hooks@' in line:
                m = HOOKS_RE.search(line)
                c = CAD_RE.search(line)
                if m and c:
                    out['cad'].append({
                        'tick': int(m.group(1)),
                        'run': int(c.group(1)), 'move': int(c.group(2)),
                        'slow': int(c.group(3)), 'sync': int(c.group(4)),
                        'exit': int(c.group(5)), 'state': c.group(6)})
            elif '[c-entities] PGF w=' in line:
                out['pgf_windows'] += 1
    return out


def agg_bot(bot):
    if not bot:
        return None
    known = [b['known'] for b in bot if b['known'] > 0]
    p50s = [b['p50'] for b in bot if b['pos'] > 20]
    p95s = [b['p95'] for b in bot if b['pos'] > 20]
    mxs = [b['max'] for b in bot if b['pos'] > 20]
    jits = [b['jit'] for b in bot if b['pos'] > 20]
    return {
        'windows': len(bot), 'windows_moving': len(p95s),
        'known_mean': st.mean(known) if known else 0,
        'pos_total': sum(b['pos'] for b in bot),
        'look_total': sum(b['look'] for b in bot),
        'pos_mean_win': st.mean([b['pos'] for b in bot]) if bot else 0,
        'gapP50_med': st.median(p50s) if p50s else 0,
        'gapP95_med': st.median(p95s) if p95s else 0,
        'gapP95_max': max(p95s) if p95s else 0,
        'gapMax_of_max': max(mxs) if mxs else 0,
        'jit_mean': st.mean(jits) if jits else 0,
        'slow120': sum(b['slow120'] for b in bot),
        'slow500': sum(b['slow500'] for b in bot),
        'stuck_mean': st.mean([b['stuck'] for b in bot]) if bot else 0,
        'stuck_max': max(b['stuck'] for b in bot) if bot else 0,
        'stuckMax_max': max(b['stuckMax'] for b in bot) if bot else 0,
        'tele_total': sum(b['tele'] for b in bot),
        'spawns_total': sum(b['spawns'] for b in bot),
        'despawns_total': sum(b['despawns'] for b in bot),
        'worst': sorted(bot, key=lambda b: -b['p95'])[:5],
    }


def cad_rates(cad):
    if len(cad) < 2:
        return None
    first, last = cad[0], cad[-1]
    ticks = last['tick'] - first['tick']
    if ticks <= 0:
        return None
    d = {k: (last[k] - first[k]) for k in ('run', 'move', 'slow', 'sync',
                                          'exit')}
    rates = {k: v / ticks for k, v in d.items()}
    rates['ticks'] = ticks
    rates['slow_share'] = (d['slow'] / d['run']) if d['run'] else 0.0
    rates['move_share'] = (d['move'] / d['run']) if d['run'] else 0.0
    rates['exit_per_tick'] = rates['exit']
    rates['state_last'] = last['state']
    # the per-line slow deltas (the window series — the churn shape)
    rates['slow_series'] = [
        {'tick': cad[i]['tick'],
         'slow_pt': cad[i]['slow'] - cad[i - 1]['slow'],
         'run_pt': cad[i]['run'] - cad[i - 1]['run']}
        for i in range(1, len(cad))]
    return rates


def fmt_leg(name, bot, rates):
    print(f'--- {name} ---')
    if bot:
        print(f"BOTCAD windows={bot['windows']} moving={bot['windows_moving']} "
              f"known~{bot['known_mean']:.0f} pos_total={bot['pos_total']} "
              f"look_total={bot['look_total']} pos/win={bot['pos_mean_win']:.0f}")
        print(f"  gapP50_med={bot['gapP50_med']:.0f}ms "
              f"gapP95_med={bot['gapP95_med']:.0f}ms "
              f"gapP95_max={bot['gapP95_max']}ms "
              f"gapMax={bot['gapMax_of_max']}ms jit~{bot['jit_mean']:.1f}ms")
        print(f"  slow120={bot['slow120']} slow500={bot['slow500']} "
              f"stuck_mean={bot['stuck_mean']:.1f} stuck_max={bot['stuck_max']} "
              f"stuckMax={bot['stuckMax_max']}ms")
        print(f"  tele_total={bot['tele_total']} spawns={bot['spawns_total']} "
              f"despawns={bot['despawns_total']}")
        for b in bot['worst']:
            print(f"    worst w{b['w']}: pos={b['pos']} p50={b['p50']} "
                  f"p95={b['p95']} max={b['max']} stuck={b['stuck']} "
                  f"slow120={b['slow120']}")
    else:
        print('BOTCAD: NO LINES (the bot absent or the recorder dead)')
    if rates:
        print(f"cad= {rates['state_last']} ticks={rates['ticks']} "
              f"run/tick={rates['run']:.1f} move/tick={rates['move']:.1f} "
              f"slow/tick={rates['slow']:.1f} sync/tick={rates['sync']:.2f} "
              f"exit/tick={rates['exit_per_tick']:.1f}")
        print(f"  move_share={rates['move_share']:.3f} "
              f"slow_share={rates['slow_share']:.3f}")
        heavy = [s for s in rates['slow_series']
                 if s['run_pt'] and s['slow_pt'] / max(1, s['run_pt']) > 0.3
                 and s['run_pt'] > 500]
        if heavy:
            print(f"  slow-heavy lines (slow/run>0.3, run>500): "
                  f"{[(s['tick'], s['slow_pt'], s['run_pt']) for s in heavy[:8]]}")
    else:
        print('cad=: NO TOKENS (the lanes off or the build stale)')


def main():
    base = sys.argv[1] if len(sys.argv) > 1 else \
        '/home/z/my-project/work/b135flight_cad'
    legs = {}
    for arm in ('on', 'off'):
        hits = sorted(glob.glob(
            os.path.join(base, 'bench', f'abp-r*-mixed-200k-{arm}',
                         'results')))
        if hits:
            legs[arm] = parse_leg(hits[-1])
    if not legs:
        # the direct-results layout fallback
        for arm in ('on', 'off'):
            hits = sorted(glob.glob(
                os.path.join(base, f'abp-r*-mixed-200k-{arm}', 'results')))
            if hits:
                legs[arm] = parse_leg(hits[-1])
    if not legs:
        print('no leg dirs found under', base)
        return
    aggs = {}
    for arm, data in legs.items():
        bot = agg_bot(data['bot'])
        rates = cad_rates(data['cad'])
        m = cadm_rates(data.get('cadm') or [])
        aggs[arm] = (bot, rates, m)
        fmt_leg(f'LEG {arm} (pgf_windows={data["pgf_windows"]})', bot, rates)
    if 'on' in aggs and 'off' in aggs and aggs['on'][0] and aggs['off'][0]:
        on, off = aggs['on'][0], aggs['off'][0]
        print('--- PAIRED CLIENT-VIEW READ ---')
        print(f"gapP95_med: OFF {off['gapP95_med']:.0f}ms -> "
              f"ON {on['gapP95_med']:.0f}ms "
              f"({(on['gapP95_med'] / max(1, off['gapP95_med']) - 1) * 100:+.1f}%)")
        print(f"gapP50_med: OFF {off['gapP50_med']:.0f}ms -> "
              f"ON {on['gapP50_med']:.0f}ms "
              f"({(on['gapP50_med'] / max(1, off['gapP50_med']) - 1) * 100:+.1f}%)")
        print(f"jit_mean:   OFF {off['jit_mean']:.1f}ms -> "
              f"ON {on['jit_mean']:.1f}ms")
        print(f"slow120:    OFF {off['slow120']} -> ON {on['slow120']}  "
              f"slow500: OFF {off['slow500']} -> ON {on['slow500']}")
        print(f"stuck_max:  OFF {off['stuck_max']} -> ON {on['stuck_max']}  "
              f"stuckMax: OFF {off['stuckMax_max']}ms -> "
              f"ON {on['stuckMax_max']}ms")
        print(f"tele_total: OFF {off['tele_total']} -> ON {on['tele_total']}")




def cadm_rates(cadm):
    if len(cadm) < 2:
        return None
    first, last = cadm[0], cadm[-1]
    ticks = last['tick'] - first['tick']
    if ticks <= 0:
        ticks = 1
    d = {k: (last[k] - first[k]) for k in ('nsy', 'int', 'dty', 'nsyMove',
                                          'nsyStuck', 'mvAp')}
    return {k: v / ticks for k, v in d.items()} | {'ticks': ticks}


if __name__ == '__main__':
    main()
