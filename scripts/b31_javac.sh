#!/bin/bash
# b31 javac gate: compile CeHooks.java to a given out dir (jdk-25, --release 17)
set -e
OUT="$1"
JAVA=/home/z/my-project/work/jdk-25.0.5.1+2/bin/javac
PAPER=/home/z/my-project/work/server/versions/26.3/paper-26.3.jar
LIBS=$(find /home/z/my-project/work/server/libraries -name '*.jar' | sort | tr '\n' ':')
mkdir -p "$OUT"
cd /home/z/my-project/work/c-entities
"$JAVA" --release 17 -nowarn -cp "$PAPER:$LIBS" -d "$OUT" crates/centities-module/sources/java/CeHooks.java
echo "JAVAC_EXIT=0 out=$OUT"
