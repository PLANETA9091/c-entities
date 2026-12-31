"""Validate the local workload and report elapsed TPS separately from tick percentiles."""
import json
from pathlib import Path
import re

def check(results, module, scale, stack, require_target=False, measure=300,
          drop_height=0, target_mspt=None):
    data = json.loads((results / "baseline.json").read_text())
    server = (results / "server.log").read_text(errors="replace")
    bot = (results / "bot.log").read_text(errors="replace")
    spawned = sum(data["spawned"][k] for k in ("items", "stands", "zombies"))
    if spawned != scale or data["config"].get("item_stack_size") != stack:
        raise SystemExit("Wrong population or stale benchmark plugin")
    samples = data["samples"]
    minimum = data.get("minimum_live_entities")
    if len(data["tick_ms"]) != measure or (not samples and minimum is None):
        raise SystemExit("Incomplete measurement window")
    if (drop_height or require_target or scale >= 200000) and not samples:
        raise SystemExit("Missing required population samples")
    if drop_height:
        if data["config"].get("item_drop_height") != drop_height:
            raise SystemExit("Wrong item drop height")
        if any(s.get("airborne_items", 0) <= 0 for s in samples):
            raise SystemExit("No airborne items in at least one sample")
        print(f"Airborne items across samples: {min(s['airborne_items'] for s in samples)}.."
              f"{max(s['airborne_items'] for s in samples)}")
    if "BOT-SPAWNED" not in bot or not re.search(r"BOTCAD .*\bpos=[1-9]", bot):
        raise SystemExit("No moving entities observed by bot")
    if module == "on":
        stats = [line for line in server.splitlines() if "hooks@" in line]
        if not stats or "active=true" not in stats[-1] or "active=false" in server:
            raise SystemExit("Module was not continuously active")
        lane = re.search(r" tc2=(\d+)/(\d+)/(ok|arm|off)/", stats[-1])
        if not lane or lane[1] != lane[2]:
            raise SystemExit("Tracker rows are unbalanced")
        if (require_target or scale >= 200000) and (lane[1] == "0" or lane[3] != "ok"):
            raise SystemExit("Tracker send lane did not activate at full scale")
    live = [s["entities"] for s in samples]
    population = f"sampled live {min(live)}..{max(live)}, " if live else ""
    print(f"Spawned {spawned}, {population}TPS {data['measured_tps']:.3f}, "
          f"mean {data['mspt']['mean']} ms, p95 {data['mspt']['p95']} ms")
    if minimum is not None:
        print(f"Minimum live population across all measured ticks: {minimum}")
    if require_target:
        if measure < 300:
            raise SystemExit("Target failed: need at least 300 measured ticks")
        if minimum is None or minimum < 200000:
            raise SystemExit("Target failed: need at least 200,000 live entities on every measured tick")
        # A capped 20 TPS server can exhibit sub-millisecond timing drift
        # at the measurement boundaries. Allow 0.25% on elapsed TPS.
        failures = []
        if data["measured_tps"] < 19.95:
            failures.append("nominal 20 TPS")
        if data["mspt"]["p95"] > 50:
            failures.append("p95 at most 50 ms")
        if target_mspt is not None and data["mspt"]["mean"] > target_mspt:
            failures.append(f"mean MSPT at most {target_mspt:g}")
        if failures:
            raise SystemExit("Target failed: require " + ", ".join(failures))
    elif (minimum if minimum is not None else min(live)) < 200000:
        print("Fewer than 200k live entities sampled. This run cannot establish the live 200k target.")

if __name__ == "__main__":
    from argparse import ArgumentParser

    parser = ArgumentParser()
    parser.add_argument("results", type=Path)
    parser.add_argument("module")
    parser.add_argument("scale", type=int)
    parser.add_argument("stack", type=int)
    parser.add_argument("--require-target", action="store_true")
    parser.add_argument("--measure", type=int, default=300)
    parser.add_argument("--drop-height", type=int, default=0)
    parser.add_argument("--target-mspt", type=float)
    check(**vars(parser.parse_args()))
