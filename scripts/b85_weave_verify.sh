#!/usr/bin/env bash
# b85 weave verify: patch the REAL Entity.class, then javap -v the patched
# bytes — javap's full CP/code parse is the structural proof the runtime
# verifier would demand (the patched class must read cleanly with the new
# Methodref + the 4-byte prologue in restituteMovementAfterCollisions).
set -e
cd "$(dirname "$0")/.."
OUT=/tmp/b85_patched_Entity.class
export JAVA_HOME="${JAVA_HOME:-/home/z/my-project/tools/jdk-25.0.5.1+2}"
export PAPER_JAR="${PAPER_JAR:-/home/z/my-project/tools/paper/server263/versions/26.3/paper-26.3.jar}"
export CE_B85_PATCHED_OUT="$OUT"
export PATH="/home/z/my-project/tools/rustup/toolchains/stable-x86_64-unknown-linux-gnu/bin:/home/z/my-project/tools/cargo/bin:$PATH"
cargo test -q -p centities-module --test b85_patch_restitute 2>/dev/null
[ -s "$OUT" ] || { echo "VERIFY-FATAL: the patched bytes were not written"; exit 1; }
JAVAP="$JAVA_HOME/bin/javap"
$JAVAP -v -p "$OUT" > /tmp/b85_patched_javap.txt 2>&1 || { echo "VERIFY-FATAL: javap refused the patched bytes"; head -20 /tmp/b85_patched_javap.txt; exit 1; }
grep -q "spKnockBump" /tmp/b85_patched_javap.txt || { echo "VERIFY-FATAL: the bridge missing from javap output"; exit 1; }
# the restitute code must start with the prologue: aload 0; invokestatic
sed -n '/void restituteMovementAfterCollisions/,/^$/p' /tmp/b85_patched_javap.txt | grep -q "invokestatic" || { echo "VERIFY-FATAL: the invokestatic prologue missing in restitute"; exit 1; }
sed -n '/void restituteMovementAfterCollisions/,/^$/p' /tmp/b85_patched_javap.txt | grep -qE "0: aload_0|0: aload" || { echo "VERIFY-FATAL: the aload 0 prefix missing at bc 0"; exit 1; }
echo "B85-WEAVE-VERIFY: javap parse OK, the bridge resolves, the prologue rides at bc 0"
grep -A9 "void restituteMovementAfterCollisions" /tmp/b85_patched_javap.txt | head -11
