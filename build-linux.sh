#!/usr/bin/env bash

set -euo pipefail # stop the script if a command fails
cd "$(dirname "$0")" # change the current working directory to the script's

VERSION="0.0.1-alpha.2"
JAR_NAME="sac-v${VERSION}.jar"

APP_NAME="sac"
APP_DESCRIPTION="A simple program to manage your school grades & subjects."

echo "Building SAC v${VERSION} for Linux..."

# we need the JAR first
./makejar.sh

echo "Creating native application image for Linux..."

# prepare packaging directories
rm -rf packaging/input
mkdir -p packaging/input dist

# copy the JAR where it needs to be
cp "$JAR_NAME" packaging/input/sac.jar

# remove any previous application
rm -rf "dist/${APP_NAME}"

# create the native application image
jpackage \
    --type app-image \
    --name "$APP_NAME" \
    --app-version "0.0.1" \
    --description "$APP_DESCRIPTION" \
    --icon resources/icons/sac_icon.png \
    --vendor "yurigrasso" \
    --input packaging/input \
    --main-jar sac.jar \
    --main-class App \
    --dest dist

# create the distribution archive (UNUSED RIGHT NOW)
# tar -czf "dist/${APP_NAME}-v${VERSION}-Linux-x64.tar.gz" \
#    -C dist "$APP_NAME"

echo "Build is complete: dist/$APP_NAME"