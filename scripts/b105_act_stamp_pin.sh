#!/usr/bin/env bash
# b105 — the ACTIVATION STAMP SERVE javap pins (the A5-class entry-guard
# discipline, applied to the stamp algebra).
#
# The worker replica's exactness license rests on five javap facts about
# the shipped 26.3 jar. If any moves, the stamp serve MUST be re-censused
# (the harness FAILS and the consult dies honestly — the A5 precedent).
#
#   P1  Entity.activatedTick is `public long` (non-final)  — the plain
#       worker write is the same field access the vanilla body makes.
#   P2  Entity.defaultActivationState is `public final boolean`.
#   P3  Entity.activationType is `public final ActivationType`.
#   P4  ActivationRange.activateEntity: the body is EXACTLY the three-step
#       algebra (the currentTick guard FIRST — no work before it; the
#       default stamp; the type-box intersects stamp) and the consumer's
#       Marker skip lives in activateEntities (the caller), not the
#       per-entity body.
#   P5  lambda$activateEntities$0 is the constant TRUE (iconst_1; ireturn)
#       — the predicate the stamp serve skips is observationally void.
#
# Usage: b105_act_stamp_pin.sh [paper-jar]
set -u
JAR="${1:-/home/z/my-project/work/server/versions/26.3/paper-26.3.jar}"
JAVAP=/tmp/jdk-25.0.5.1+2/bin/javap
[ -x "$JAVAP" ] || JAVAP=$(command -v javap)
[ -f "$JAR" ] || { echo "PIN-FATAL: jar missing: $JAR"; exit 1; }

T=$(mktemp -d)
trap 'rm -rf "$T"' EXIT

# --- P1..P3: the field access flags ---
"$JAVAP" -p -cp "$JAR" net.minecraft.world.entity.Entity > "$T/entity.txt" 2>&1
grep -qE "^  public long activatedTick;" "$T/entity.txt" || {
  echo "PIN-FATAL P1: activatedTick not 'public long'"; exit 1; }
grep -qE "^  public final boolean defaultActivationState;" "$T/entity.txt" || {
  echo "PIN-FATAL P2: defaultActivationState not 'public final boolean'"; exit 1; }
grep -qE "^  public final io.papermc.paper.entity.activation.ActivationType activationType;" "$T/entity.txt" || {
  echo "PIN-FATAL P3: activationType not 'public final ActivationType'"; exit 1; }
echo "ok P1-P3 (the stamp fields are the plain public access the worker replica makes)"

# --- P4: activateEntity's three-step algebra ---
"$JAVAP" -c -p -cp "$JAR" io.papermc.paper.entity.activation.ActivationRange > "$T/ar.txt" 2>&1
# extract the activateEntity body (the exact signature — NOT activateEntities;
# the sed range ends at the NEXT method line — checkEntityImmunities)
AW=$(sed -n '/private static void activateEntity(net\.minecraft\.world\.entity\.Entity);/,/^  public static int checkEntityImmunities/p' "$T/ar.txt")
[ -n "$AW" ] || AW=$(sed -n '/private static void activateEntity(net\.minecraft\.world\.entity\.Entity);/,/return$/p' "$T/ar.txt")
echo "$AW" | grep -q "getstatic.*currentTick" || {
  echo "PIN-FATAL P4a: activateEntity does not read currentTick first"; exit 1; }
# the guard is the FIRST field read (no putfield/invokevirtual before the
# getfield activatedTick — the A5 "no work before the guard" window)
HDR=$(echo "$AW" | sed -n '1,/getfield.*activatedTick/p')
echo "$HDR" | grep -qE "putfield|invokevirtual|invokestatic|invokespecial|invokeinterface" && {
  echo "PIN-FATAL P4b: activateEntity does work BEFORE the activatedTick guard"; exit 1; }
echo "$AW" | grep -q "getfield.*defaultActivationState" || {
  echo "PIN-FATAL P4c: the default stamp missing"; exit 1; }
echo "$AW" | grep -q "getfield.*boundingBox" || {
  echo "PIN-FATAL P4d: the type box read missing"; exit 1; }
echo "$AW" | grep -q "intersects:" || {
  echo "PIN-FATAL P4e: the AABB intersects call missing"; exit 1; }
# the body must NOT contain the Marker check (the skip lives in the caller)
AWBODY=$(echo "$AW" | sed -n '/private static void activateEntity/,/public static int checkEntityImmunities/p')
echo "$AWBODY" | grep -q "Marker" && {
  echo "PIN-FATAL P4f: the Marker check leaked into activateEntity (the caller owns it)"; exit 1; }
# the caller carries the skip
"$JAVAP" -c -p -cp "$JAR" io.papermc.paper.entity.activation.ActivationRange 2>/dev/null | \
  awk '/public static void activateEntities/,/private static void activateEntity/' | \
  grep -q "Marker" || {
  echo "PIN-FATAL P4g: the caller's Marker skip missing from activateEntities"; exit 1; }
echo "ok P4 (the three-step algebra + the caller-owned Marker skip)"

# --- P5: the predicate is constant TRUE ---
LAM=$(awk '/private static boolean lambda\$activateEntities\$0/,/^$/' "$T/ar.txt")
echo "$LAM" | grep -q "iconst_1" || {
  echo "PIN-FATAL P5: the lambda not constant-true"; exit 1; }
echo "$LAM" | grep -qE "invokevirtual|invokestatic|getfield" && {
  echo "PIN-FATAL P5b: the lambda does work beyond iconst_1"; exit 1; }
echo "ok P5 (the skipped predicate is observationally void)"

echo "ACTSTAMP-PIN: ALL GREEN"
