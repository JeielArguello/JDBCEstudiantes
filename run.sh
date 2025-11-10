#!/bin/bash

# Script para compilar y ejecutar el proyecto Java con JDBC y SQLite

echo "Compilando proyecto Java..."
javac -cp ".:lib/sqlite-jdbc-3.44.1.0.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" -d bin src/*.java

if [ $? -eq 0 ]; then
    echo "Compilación exitosa. Ejecutando aplicación..."
    echo ""
    java -cp "bin:lib/sqlite-jdbc-3.44.1.0.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" MainGUI
else
    echo "Error en la compilación"
    exit 1
fi
