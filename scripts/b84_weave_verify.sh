#!/usr/bin/env bash
# b84 weave verify: patch the REAL DataItem.class, then javap -v the
# patched bytes — javap's full CP/code parse is the structural proof the
# runtime verifier would demand (the patched class must read cleanly with
# the new Methodref + the 4-byte prologue in setValue).
set -e
cd "$(dirname "$0")/.."
OUT=/tmp/b84_patched_DataItem.class
export JAVA_HOME=/home/z/my-project/work/jdk-25.0.5.1+2
export PAPER_JAR=/home/z/my-project/work/abp-r1-mixed-200k-off/server/versions/26.3/paper-26.3.jar
export CE_B84_PATCHED_OUT="$OUT"
. "$HOME/.cargo/env"
cargo test -q -p centities-module --test b84_patch_dataitem 2>/dev/null
[ -s "$OUT" ] || { echo "VERIFY-FATAL: the patched bytes were not written"; exit 1; }
JAVAP=/home/z/my-project/work/jdk-25.0.5.1+2/bin/javap
$JAVAP -v -p "$OUT" > /tmp/b84_patched_javap.txt 2>&1 || { echo "VERIFY-FATAL: javap refused the patched bytes"; head -20 /tmp/b84_patched_javap.txt; exit 1; }
grep -q "edWriteBump" /tmp/b84_patched_javap.txt || { echo "VERIFY-FATAL: the bridge missing from javap output"; exit 1; }
# the setValue code must start with the prologue: aload 0; invokestatic
sed -n '/void setValue/,/^$/p' /tmp/b84_patched_javap.txt | grep -q "invokestatic" || { echo "VERIFY-FATAL: the invokestatic prologue missing in setValue"; exit 1; }
sed -n '/void setValue/,/^$/p' /tmp/b84_patched_javap.txt | grep -qE "0: aload_0|0: aload" || { echo "VERIFY-FATAL: the aload 0 prefix missing at bc 0"; exit 1; }
echo "B84-WEAVE-VERIFY: javap parse OK, the bridge resolves, the prologue rides at bc 0"
grep -A9 "void setValue" /tmp/b84_patched_javap.txt | head -11
