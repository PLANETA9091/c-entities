#!/usr/bin/env python3
"""Server-thread-only leaf attribution from `jfr print --events jdk.ExecutionSample`.
Usage: jfr_leaves.py <jfr> [topN]
Prints: total samples, Server-thread samples, then leaf table self%/tree%."""
import subprocess, sys, re, collections

JFR = '/home/z/my-project/jdk-25/bin/jfr'
path = sys.argv[1]
topn = int(sys.argv[2]) if len(sys.argv) > 2 else 40

proc = subprocess.run([JFR, 'print', '--events', 'jdk.ExecutionSample', path],
                      capture_output=True, text=True)
txt = proc.stdout

# Parse events: blocks start with "jdk.ExecutionSample {"
samples = 0
server = 0
leaf = collections.Counter()
tree = collections.Counter()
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
                for f in set(cur_stack):
                    tree[f] += 1
            cur_stack = []
            continue
        m = re.match(r'\s*([\w$.]+\.[\w$<>]+\(.+?\))(?: line: (\d+))?', line)
        if m:
            fr = m.group(1)
            ln = m.group(2)
            cur_stack.append(f'{fr}@{ln}' if ln else fr)

tot = server or 1
print(f'total={samples} server={server}')
def short(f):
    f = re.sub(r'\(.*\)$', '', f)
    return f
for f, c in leaf.most_common(topn):
    print(f'{c:6d} {100*c/tot:6.2f} {100*tree[f]/tot:6.2f}  {short(f)}')
