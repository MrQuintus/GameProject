#!/bin/bash
# Number Trap Game - Shell Runner

echo "Compiling Number Trap Game..."
javac GameLogic.java GameWindow.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful! Starting game..."
java GameWindow
