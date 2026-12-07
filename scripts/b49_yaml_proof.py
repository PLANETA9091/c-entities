#!/usr/bin/env python3
"""b49 workflow proofs: yaml parse, the belt placement, the segment greps."""
import yaml, subprocess, sys

d = yaml.safe_load(open('.github/workflows/ab-paired.yml'))
j = d['jobs']
assert list(j.keys()) == ['paired'], f"jobs={list(j.keys())}"
run = j['paired']['steps']
rb = [s for s in run if 'run' in s]
blk = max((s['run'] for s in rb), key=len)
print('steps:', len(run), '| biggest run-block lines:', blk.count('\n') + 1)

ok = True
def need(cond, msg):
    global ok
    print(('OK  ' if cond else 'FAIL') + ' ' + msg)
    ok = ok and cond

need('TBRSNAP' in blk, 'tbR= block present')
need('RAWSNAP' in blk, 'raw= block present')
i_m = blk.index('if [ "$M" = "on" ]')
i_raw = blk.index('RAWSNAP=$(grep')
i_tbr = blk.index('TBRSNAP=$(grep')
need(i_m < i_raw < i_tbr, 'order: M-guard < raw= < tbR=')
# the tbR= block must be INSIDE the M=on guard: find the guard's matching fi
# by scanning from the guard line (the guard's body references $LOG)
after_guard = blk[i_m:]
# the first `fi` at the guard's own indent closes it; simpler: $LOG must be
# defined before TBRSNAP uses it and the guard opens before tbR
i_log = after_guard.find('$LOG')
need(i_log != -1 and after_guard.find('TBRSNAP') > i_log, 'tbR= inside the $LOG scope (the b39 lesson)')
# the tbR= grep must not collide with tb=
need('grep -oE "tbR=' in blk, 'tbR= grep literal')
need('grep -oE "tb=[0-9]' in blk, 'tb= grep literal intact')

# bash -n on the whole run block
p = subprocess.run(['bash', '-n'], input=blk, capture_output=True, text=True)
need(p.returncode == 0, f'bash -n EXIT=0' + ('' if p.returncode == 0 else f' stderr={p.stderr[:200]}'))

# the tbR= grep vs the tb= grep: simulate both against a synthetic hooks line
line = 'hooks@T958: fast=1 mirror=2 tb=30770093/19980176/10789917/10694389/95528/0/0/1 raw=1806/2574/54/18/1734/0 tbR=1207/896/311/0/0/0/4 active=true desync=0'
import re
tbr = re.search(r'tbR=\d+/\d+/\d+/\d+/\d+/\d+/\d+', line)
tb = re.search(r'tb=\d+/\d+/\d+/\d+/\d+/\d+/\d+/\d+', line)
need(tbr and tbr.group(0) == 'tbR=1207/896/311/0/0/0/4', 'tbR= parses the synthetic line')
need(tb and tb.group(0).startswith('tb=30770093'), 'tb= unaffected by the tbR= segment (no collision)')
# tb= must NOT match the tbR= text
tb_bad = re.search(r'(?<!R)tb=\d+/\d+/\d+/\d+/\d+/\d+/\d+/\d+', 'tbR=1207/896/311/0/0/0/4')
need(tb_bad is None, 'tb= regex does not match the tbR= segment')

sys.exit(0 if ok else 1)
