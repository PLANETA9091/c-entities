#!/usr/bin/env bash
# b121 KNOCK CENSUS: the pushFlags state writers (the stamp-form license).
# Every flag pushFlags() folds has a closed-writer surface to enumerate:
#   PF_PASSENGER  = le.isPassenger()          <- vehicle field writers
#   PF_VEHICLE    = le.isVehicle()            <- passengers list writers
#   PF_NOPHYSICS  = le.noPhysics              <- noPhysics field writers
#   PF_SPECTATOR  = le.isSpectator()          <- gamemode / spectator state
#   PF_PUSHABLE   = le.isPushable()           <- isCollidable body (the
#                                                 b24 javap body + isAlive/
#                                                 onClimbable writers)
# Usage: b121_flags_pin.sh <server.jar> <javap-bin> [class ...]
set -uo pipefail
JAR="${1:?server.jar}"
JAVAP="${2:?javap bin}"
shift 2
CLASSES=("$@")
if [ ${#CLASSES[@]} -eq 0 ]; then
  CLASSES=(
    net.minecraft.world.entity.Entity
    net.minecraft.world.entity.LivingEntity
    net.minecraft.world.entity.Mob
    net.minecraft.server.level.ServerPlayer
    net.minecraft.world.entity.decoration.ArmorStand
    net.minecraft.world.entity.animal.AbstractHorse
    net.minecraft.world.entity.animal.Parrot
  )
fi

echo "=== javap $(/tmp/jdk25/bin/javap -version 2>&1) ==="
for C in "${CLASSES[@]}"; do
  echo ""
  echo "############ $C ############"
  # -p (private), -s (signatures), -c (code) for the writer surface; the
  # javap -c output lines carry the method body bytecodes.
  "$JAVAP" -p -c -classpath "$JAR" "$C" 2>&1 | grep -nE \
    -e '^\s+(public|protected|private|static|final|  [a-z]).*\(' \
    || echo "(javap failed for $C)"
done
