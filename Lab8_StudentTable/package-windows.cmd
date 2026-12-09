@echo off
setlocal
cd /d "%~dp0"
if not exist "C:\Program Files\Java\jdk-23\bin\jpackage.exe" goto check
set "JAVA_HOME=C:\Program Files\Java\jdk-23"
set "PATH=%JAVA_HOME%\bin;%PATH%"
:check
where jpackage >nul 2>&1 || (echo JDK 23 jpackage not found & pause & exit /b 1)
where mvn >nul 2>&1 || (echo Run Maven package and dependency:copy-dependencies in OpenIDE first, then run package-only.cmd & pause & exit /b 1)
call mvn clean package dependency:copy-dependencies -DincludeScope=runtime -DoutputDirectory=target/package-input
if errorlevel 1 exit /b 1
call package-only.cmd
