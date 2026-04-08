#!/bin/bash
# Compile and run only adssystem (run from design-patterns project root)
set -e
ROOT="$(cd "$(dirname "$0")/../../../../../../../" && pwd)"
cd "$ROOT"
SRC=src/main/java
OUT=target/adssystem-classes
mkdir -p "$OUT"
find src/main/java/org/bhupendra/year26/adssystem -name "*.java" -print0 | xargs -0 javac -d "$OUT" -sourcepath "$SRC"
exec java -cp "$OUT" org.bhupendra.year26.adssystem.Simulation
