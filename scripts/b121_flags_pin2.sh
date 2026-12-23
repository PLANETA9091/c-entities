#!/usr/bin/env bash
# b121 KNOCK CENSUS (v2): targeted javap of the pushFlags writer methods.
# Dumps the full disassembly of named methods so the writer surface can be
# pinned field-by-field. Usage: b121_flags_pin2.sh <server.jar> <out.txt>
set -uo pipefail
JAR="${1:?server.jar}"
OUT="${2:?out txt}"
JAVAP=/tmp/jdk25/bin/javap

dump_method() { # class method... (javap has no per-method flag: grep blocks)
  local cls="$1"; shift
  local mset=("$@")
  "$JAVAP" -p -c -classpath "$JAR" "$cls" 2>/dev/null | awk -v cls="$cls" '
    BEGIN{want=0; n=0}
    /^[[:space:]]+(public|protected|private|static|final|final static| [a-z]).*\(/ {
      sig=$0; w=0
      for (i in ARGV) {}
      for (m in MSET) if (sig ~ MSET[m]) w=1
      want=w; if (want) { print "\n----- " cls " " sig " -----"; n=1 }
      next
    }
    want { print }
    '
}

{
echo "=== Entity: ride/passenger/noPhysics surface ==="
"$JAVAP" -p -c -classpath "$JAR" net.minecraft.world.entity.Entity 2>/dev/null \
  | awk '
    /startRiding\(|endRiding\(|removePassenger|addPassenger|setNoPhysics|isPassenger\(\)|isVehicle\(\)|dismountsUnderwater|setVehicle/ {want=1; print "\n----- Entity " $0 " -----"; next}
    /^[[:space:]]+(public|protected|private|static|final).*\(|^  [a-z].*\(.*\);/ {if (want==2) {want=0} }
    want {print}
  ' | head -400
} > "$OUT"

{
echo "=== LivingEntity: isPushable/isCollidable/isSpectator/onClimbable ==="
"$JAVAP" -p -c -classpath "$JAR" net.minecraft.world.entity.LivingEntity 2>/dev/null \
  | awk '
    /isPushable\(|isCollidable|isSpectator\(\)|onClimbable|isAlive\(\)|die\(/ {want=1; print "\n----- LivingEntity " $0 " -----"; next}
    want {print; if (/^$/) {want=0}}
  ' | head -300
} >> "$OUT"

{
echo "=== ServerPlayer: noPhysics/spectator writers ==="
"$JAVAP" -p -c -classpath "$JAR" net.minecraft.server.level.ServerPlayer 2>/dev/null \
  | awk '
    /noPhysics|isSpectator|setGameMode|requestedGame/ {want=1; print "\n----- ServerPlayer " $0 " -----"; next}
    want {print; if (/^$/) {want=0}}
  ' | head -200
} >> "$OUT"

echo "written $OUT"
