#!/usr/bin/env bash
set -eu
DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$DIR"
mkdir -p out
find src/main/java -name '*.java' -print0 | xargs -0 javac -d out
java -cp out cl.llanquihuetour.app.Main
