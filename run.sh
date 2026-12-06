#!/bin/bash
set -e

if ! command -v javac >/dev/null 2>&1; then
    echo "Error: javac is required." >&2
    exit 1
fi

if ! command -v java >/dev/null 2>&1; then
    echo "Error: java is required." >&2
    exit 1
fi

if [ "$(basename "$PWD")" = "src" ]; then
    cd ..
fi

mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out hospital.Main