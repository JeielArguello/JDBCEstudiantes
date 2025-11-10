#!/bin/bash

# Cross-platform compile/run script for this Java project.
# - Detects Unix-like vs Windows-like environments (Git Bash / Cygwin / MSYS).
# - Uses ':' on Unix (Linux/macOS/WSL) and ';' on Windows-like environments for the classpath.

set -e

# Detect OS via uname (works in Bash / Git Bash / Cygwin / WSL)
unameOut="$(uname -s 2>/dev/null || echo Unknown)"
case "$unameOut" in
    Linux*|Darwin*|FreeBSD*)
        SEP=:
        ;;
    CYGWIN*|MINGW*|MSYS*)
        # Git Bash, Cygwin, MSYS on Windows — Java on Windows expects ';' as classpath sep
        SEP=";"
        ;;
    *)
        # Fallback: if cmd.exe is available, prefer Windows classpath sep
        if command -v cmd.exe >/dev/null 2>&1; then
            SEP=";"
        else
            SEP=:
        fi
        ;;
esac

LIBS="lib/sqlite-jdbc-3.44.1.0.jar${SEP}lib/slf4j-api-2.0.9.jar${SEP}lib/slf4j-simple-2.0.9.jar"
CP="bin${SEP}${LIBS}"

echo "Detected environment: $unameOut"
echo "Using classpath separator: '$SEP'"

echo "Compilando proyecto Java..."
javac -cp ".${SEP}${LIBS}" -d bin src/*.java

if [ $? -eq 0 ]; then
        echo "Compilación exitosa. Ejecutando aplicación..."
        echo ""
        java -cp "$CP" MainGUI
else
        echo "Error en la compilación"
        exit 1
fi
