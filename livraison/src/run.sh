#!/bin/bash

SRC_DIR="src"
BUILD_DIR="build"

# Créer le dossier build s'il n'existe pas
mkdir -p $BUILD_DIR

# Supprimer les anciennes classes
rm -rf $BUILD_DIR/*

echo "Compilation..."

# Compiler tous les fichiers Java
javac -d $BUILD_DIR $(find $SRC_DIR -name "*.java")

if [ $? -eq 0 ]; then
    echo "Compilation réussie !"
else
    echo "Erreur de compilation."
    exit 1
fi
