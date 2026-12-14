#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out src/university/*.java
java -Dfile.encoding=UTF-8 -cp out university.Main --demo
