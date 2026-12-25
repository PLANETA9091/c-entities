#!/usr/bin/env bash
# b134 wait loop: poll until BOTH legs complete, then pull the artifacts.
cd /home/z/my-project/work/src/c-entities
for i in $(seq 1 60); do
  python3 scripts/b134_dispatch.py poll >> /home/z/my-project/work/b134/wait.log 2>&1
  if grep -q "ALL LEGS COMPLETE" /home/z/my-project/work/b134/wait.log 2>/dev/null; then
    echo "$(date +%H:%M:%S) legs complete — pulling artifacts" >> /home/z/my-project/work/b134/wait.log
    python3 scripts/b134_dispatch.py art >> /home/z/my-project/work/b134/wait.log 2>&1
    break
  fi
  sleep 60
done
echo "$(date +%H:%M:%S) wait loop exit" >> /home/z/my-project/work/b134/wait.log
