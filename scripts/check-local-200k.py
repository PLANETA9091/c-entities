"""Validate the local workload and report elapsed TPS separately from tick percentiles."""
import json
from pathlib import Path
import re
import sys

def check(results, module, scale, stack, require_target=False):
    data = json.loads((results / "baseline.json").read_text())
    server = (results / "server.log").read_text(errors="replace")
    bot = (results / "bot.log").read_text(errors="replace")
    spawned = sum(data["spawned"][k] for k in ("items", "stands", "zombies"))
    if spawned != scale or data["config"].get("item_stack_size") != stack:
        raise SystemExit("Wrong population or stale benchmark plugin")
    if len(data["tick_ms"]) != 300 or not data["samples"]:
        raise SystemExit("Incomplete measurement window")
    if "BOT-SPAWNED" not in bot or not re.search(r"BOTCAD .*\bpos=[1-9]", bot):
        raise SystemExit("No moving entities observed by bot")
    if module == "on":
        stats = [line for line in server.splitlines() if "hooks@" in line]
        if not stats or "active=true" not in stats[-1] or "active=false" in server:
            raise SystemExit("Module was not continuously active")
        lane = re.search(r" tc2=(\d+)/(\d+)/ok/", stats[-1])
        if not lane or lane[1] == "0" or lane[1] != lane[2]:
            raise SystemExit("Tracker rows are missing or unbalanced")
    live = [s["entities"] for s in data["samples"]]
    print(f"Spawned {spawned}, sampled live {min(live)}..{max(live)}, "
          f"TPS {data['measured_tps']:.3f}, mean {data['mspt']['mean']} ms, "
          f"p95 {data['mspt']['p95']} ms")
    minimum = data.get("minimum_live_entities")
    if minimum is not None:
        print(f"Minimum live population across all measured ticks: {minimum}")
    if require_target:
        if minimum is None or minimum < 200000:
            raise SystemExit("Target failed: need at least 200,000 live entities on every measured tick")
        # A capped 20 TPS server can exhibit sub-millisecond timing drift
        # at the measurement boundaries. Allow 0.25% on elapsed TPS.
        if data["measured_tps"] < 19.95 or data["mspt"]["p95"] > 50:
            raise SystemExit("Target failed: require nominal 20 TPS and p95 at most 50 ms")
    elif min(live) < 200000:
        print("Fewer than 200k live entities sampled. This run cannot establish the live 200k target.")

if __name__ == "__main__":
    check(Path(sys.argv[1]), sys.argv[2], int(sys.argv[3]), int(sys.argv[4]),
          require_target="--require-target" in sys.argv[5:])
