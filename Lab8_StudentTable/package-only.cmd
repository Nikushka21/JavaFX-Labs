@echo off
setlocal
cd /d "%~dp0"
if exist "C:\Program Files\Java\jdk-23\bin\jpackage.exe" set "PATH=C:\Program Files\Java\jdk-23\bin;%PATH%"
if not exist "target\Lab8_StudentTable-1.0-SNAPSHOT.jar" (echo Build Maven package first & pause & exit /b 1)
if not exist "target\package-input\javafx-controls-21.0.6-win.jar" (echo Copy Windows runtime dependencies first & pause & exit /b 1)
copy /y "target\Lab8_StudentTable-1.0-SNAPSHOT.jar" "target\package-input\" >nul
if exist "dist\StudentApp" rmdir /s /q "dist\StudentApp"
jpackage --type app-image --name StudentApp --app-version 1.0 --input target\package-input --main-jar Lab8_StudentTable-1.0-SNAPSHOT.jar --main-class com.example.lab8.Launcher --icon student.ico --dest dist --add-modules java.se,jdk.unsupported,jdk.crypto.ec  
if errorlevel 1 (echo Packaging failed & pause & exit /b 1)
echo Done: dist\StudentApp\StudentApp.exe
pause
