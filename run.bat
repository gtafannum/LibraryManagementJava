@echo off
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
    echo Java JDK was not found. Install a JDK, then run this file again.
    pause
    exit /b 1
)
if not exist out mkdir out
javac -encoding UTF-8 -d out src\librarymanagement\*.java src\librarymanagement\model\*.java src\librarymanagement\data\*.java src\librarymanagement\gui\*.java
if errorlevel 1 (
    pause
    exit /b 1
)
java -cp out librarymanagement.Main
