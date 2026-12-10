#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
case "${1:-}" in 1|2|3|4) ;; *) echo 'Usage: bash run.sh 1|2|3|4'; exit 1;; esac
lab="lab$1"
mkdir -p "$lab/build"
find "$lab/src" -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d "$lab/build"
java -cp "$lab/build" testclasses.TestBanking
