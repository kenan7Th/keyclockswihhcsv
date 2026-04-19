@echo off
title Keycloak Tool 
color 0A

echo ======================================================
echo    Keycloak User Management Tool - Tool Launcher
echo ======================================================
echo.

set JAR_NAME=keyclockswihhcsv-0.0.1-SNAPSHOT.jar
set JAR_PATH=target\%JAR_NAME%

if not exist %JAR_PATH% (
    set JAR_PATH=%JAR_NAME%
)

if not exist %JAR_PATH% (
    color 0C
    echo [ERROR] Could not find %JAR_NAME%
    echo Please run 'mvn clean package' first.
    pause
    exit /b
)

echo [INFO] Using JAR: %JAR_PATH%
echo [INFO] Starting the process...
echo.

java -jar %JAR_PATH% import --excel-file="kenan.xlsx" --url="http://localhost:8080" --user="admin" --pass="admin" --realm="master"

echo.
echo ======================================================
echo    Process Finished.
echo ======================================================
pause