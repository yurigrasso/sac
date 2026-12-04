#!/usr/bin/env bash

set -euo pipefail # stop the script if a command fails
cd "$(dirname "$0")" # change the current working directory to the script's

VERSION="0.0.1-alpha.2"
JAR_NAME="sac-v${VERSION}.jar"

rm -rf bin
mkdir -p bin

# compilation
javac -d bin src/*.java

# resource adding
cp -R resources/. bin/

echo "Creating JAR..."

# JAR creation
jar --create \
    --file "$JAR_NAME" \
    --main-class App \
    -C bin .

echo "JAR created successfully: ${JAR_NAME}"