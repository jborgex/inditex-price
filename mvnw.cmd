@echo off
setlocal enabledelayedexpansion
where mvn >nul 2>nul
if %errorlevel%==0 (
  mvn %*
  goto :eof
)
set MVN_VERSION=3.9.4
set MVN_DIR=.mvn\apache-maven-%MVN_VERSION%
if not exist "%MVN_DIR%" (
  echo Maven not found. Please install Maven or run this script on a machine with curl/wget to auto-download.
  exit /b 2
)
"%MVN_DIR%\bin\mvn" %*
