#!/usr/bin/env python3
"""Server-thread split of a rec.jfr: pure-vanilla samples (NO module frame in
the stack) vs module-context samples (CeHooks/centities frame somewhere in
the stack), plus the module self (leaf) table. The split is the UPPER bound
of what gating could still save: module-context includes vanilla-obligatory
work the hook performs to keep the output identical.
Usage: jfr_split.py <jfr> [topN]"""
import subprocess, sys, re, collections

JFR = '/home/z/my-project/jdk-25/bin/jfr'
path = sys.argv[1]
topn = int(sys.argv[2]) if len(sys.argv) > 2 else 25

proc = subprocess.run([JFR, 'print', '--events', 'jdk.ExecutionSample', path],
                      capture_output=True, text=True)
txt = proc.stdout

MOD = re.compile(r'dev\.planeta9091|centities|CeHooks')

samples = server = mod_ctx = 0
leaf = collections.Counter()
mod_leaf = collections.Counter()
van_leaf = collections.Counter()
cur_thread = None
cur_stack = []
in_stack = False

for line in txt.splitlines():
    if line.startswith('jdk.ExecutionSample {'):
        samples += 1
        cur_thread = None
        cur_stack = []
        in_stack = False
        continue
    if cur_thread is None:
        m = re.search(r'sampledThread = "(.+?)"', line)
        if m:
            cur_thread = m.group(1)
            if cur_thread == 'Server thread':
                server += 1
        continue
    if line.strip().startswith('stackTrace = ['):
        in_stack = True
        continue
    if in_stack:
        if line.strip() == ']':
            in_stack = False
            if cur_thread == 'Server thread' and cur_stack:
                leaf[cur_stack[0]] += 1
                is_mod = any(MOD.search(f) for f in cur_stack)
                if is_mod:
                    mod_ctx += 1
                    mod_leaf[cur_stack[0]] += 1
                else:
                    van_leaf[cur_stack[0]] += 1
            cur_stack = []
            continue
        m = re.match(r'\s*([\w$.]+\.[\w$<>]+\(.+?\))(?: line: (\d+))?', line)
        if m:
            cur_stack.append(m.group(1))

tot = server or 1
mv = mod_ctx
pv = server - mod_ctx
print(f'total={samples} server={server} module-context={mv} ({100*mv/tot:.1f}%) pure-vanilla={pv} ({100*pv/tot:.1f}%)')
print('--- TOP pure-vanilla leaves ---')
for f, c in van_leaf.most_common(topn):
    print(f'{c:6d} {100*c/tot:6.2f}  {re.sub(r"\\(.*\\)$", "", f)}')
print('--- TOP module-context leaves ---')
for f, c in mod_leaf.most_common(topn):
    print(f'{c:6d} {100*c/tot:6.2f}  {re.sub(r"\\(.*\\)$", "", f)}')
