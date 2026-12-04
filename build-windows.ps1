#!/usr/bin/env pwsh

$ErrorActionPreference = "Stop" # stop the script if a command fails
Set-Location $PSScriptRoot # change the current working directory to the script's

$VERSION = "0.0.1-alpha.2"
$JAR_NAME = "sac-v${VERSION}.jar"

$APP_NAME = "sac"
$APP_DESCRIPTION = "A simple program to manage your school grades & subjects."

Write-Host "Building SAC v${VERSION} for Windows..."

# we need the JAR first
./makejar.ps1

Write-Host "Creating native application image for Windows..."

# prepare packaging directories
Remove-Item packaging/input -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path packaging/input, dist | Out-Null

# copy the JAR where it needs to be
Copy-Item $JAR_NAME packaging/input/sac.jar -Force

# remove any previous application
Remove-Item "dist/$APP_NAME" -Recurse -Force -ErrorAction SilentlyContinue

# create the native application image
& jpackage `
    --type app-image `
    --name $APP_NAME `
    --app-version "0.0.1" `
    --description $APP_DESCRIPTION `
    --icon resources/icons/sac_icon.ico `
    --vendor "yurigrasso" `
    --input packaging/input `
    --main-jar sac.jar `
    --main-class App `
    --dest dist

# create the distribution archive (UNUSED RIGHT NOW)
# Compress-Archive `
#     -Path "dist/$APP_NAME" `
#     -DestinationPath "dist/${APP_NAME}-v${VERSION}-Windows-x64.zip" `
#     -Force

Write-Host "Build is complete: dist/$APP_NAME"
