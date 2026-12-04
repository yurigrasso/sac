#!/usr/bin/env pwsh

$ErrorActionPreference = "Stop" # stop the script if a command fails
Set-Location $PSScriptRoot # change the current directory to the script's

$VERSION = "0.0.1-alpha.2"
$JAR_NAME = "sac-v${VERSION}.jar"

Remove-Item bin -Recurse -Force -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force -Path bin | Out-Null

# compilation
$JAVA_FILES = Get-ChildItem src -Filter "*.java" -File | ForEach-Object { $_.FullName }
& javac -d bin $JAVA_FILES

# resource adding
Copy-Item resources/* -Destination bin -Recurse -Force

Write-Host "Creating JAR..."

# JAR creation
& jar --create `
    --file $JAR_NAME `
    --main-class App `
    -C bin .

Write-Host "JAR created successfully: ${JAR_NAME}"