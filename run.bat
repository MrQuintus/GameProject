@echo off
REM Number Trap Game - Batch Runner

echo Compiling Number Trap Game...
javac GameLogic.java GameWindow.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful! Starting game...
java GameWindow

pause
