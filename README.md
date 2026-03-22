# Number Trap - Strategy Game

A Java-based strategy number game where players compete against an AI opponent.

## Game Rules

- **Objective**: Avoid reaching 21
- **Gameplay**: Players take turns adding 1, 2, or 3 to a running total
- **Losing Condition**: The player who makes the total reach 21 (or higher) **loses**
- **Winning Condition**: Force your opponent to reach 21

## Features

✓ Player vs AI gameplay
✓ Smart AI with strategic logic
✓ Score tracking across multiple games
✓ Beautiful GUI interface
✓ Easy-to-use controls

## How to Run

### Option 1: Compile and Run

```bash
# Navigate to the NumberTrap folder
cd "c:\Users\Syhmon Louis\.vscode\Coding 101\Code Archive\NumberTrap"

# Compile all Java files
javac GameLogic.java GameWindow.java

# Run the game
java GameWindow
```

### Option 2: Run from IDE

- Open the project in VS Code or any Java IDE
- Right-click on `GameWindow.java`
- Select "Run" or "Debug"

## Game Strategy Tips

**For You (Human Player):**
- Try to leave the AI with a total of 17 or higher
- If the total is 18, any move (1-3) results in 21 - forcing the AI to lose!
- Work backward: if you want AI to get 21, try to leave them at 17 or 18

**AI Strategy:**
- The AI uses strategic logic to analyze game positions
- It calculates winning and losing positions
- It adapts to try to force you into a trap

## Files Included

- **GameLogic.java**: Core game mechanics and AI logic
- **GameWindow.java**: GUI interface using Java Swing
- **README.md**: This file

## How to Play

1. **Start the game** by running `GameWindow`
2. **Choose your move**: Click "Add 1", "Add 2", or "Add 3"
3. **AI makes its move**: Watch as the AI calculates its strategy
4. **Continue the game**: Keep adding numbers until someone reaches 21
5. **View scores**: Track wins between you and the AI
6. **Play again**: Click "New Game" for another round or "Reset Scores" to start fresh

## GUI Features

- **Current Total Display**: Shows the running sum
- **Player Turn Indicator**: Tells you whose turn it is
- **Score Counter**: Keeps track of wins
- **Status Messages**: Game feedback and announcements
- **Button Controls**: Easy number selection

## Technical Details

- **Language**: Java
- **GUI Framework**: Swing
- **Architecture**: Object-oriented design with clear separation of concerns
- **AI Algorithm**: Minimax-inspired strategy with game position analysis

Enjoy the game!
