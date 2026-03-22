# Number Trap - Strategy Game

A strategic number game where players compete to avoid reaching 21. Available as both a **web-based game** (playable on GitHub Pages) and a **Java desktop application**.

**Play Online**: Deploy on GitHub Pages for instant access!

---

## 🎮 Game Overview

**Objective**: Avoid reaching 21

- **Gameplay**: Players take turns adding 1, 2, or 3 to a running total
- **Losing Condition**: The player who makes the total reach 21 (or higher) **loses**
- **Winning Condition**: Force your opponent to reach 21

## ✨ Features

✅ **Two Game Modes**
- Player vs AI (with smart opponent)
- 2-Player mode (same device)

✅ **Comprehensive Tracking**
- Real-time score tracking
- Turn counter
- Clear turn indicators

✅ **Two Versions**
- **Web Version**: Play in browser (GitHub Pages ready)
- **Desktop Version**: Java application (compiled executable)

---

## 🌐 Web Version - Deploy on GitHub Pages

### Fastest Way to Play Online

1. **Create GitHub Repository**
   - Go to https://github.com/new
   - Name it `number-trap` or similar

2. **Upload Files**
   - Upload `index.html` to root folder
   - Commit and push

3. **Enable GitHub Pages**
   - Settings → Pages
   - Select `main` branch, `/root` folder
   - Save

4. **Play Online**
   - Your game URL: `https://your-username.github.io/number-trap/`
   - Share and play immediately!

### Running Locally

Simply open `index.html` in any modern browser:

```bash
# Windows
start index.html

# Mac
open index.html

# Linux
xdg-open index.html
```

---

## 💻 Java Desktop Version

### Requirements
- Java 8 or higher

### Compile

```bash
javac GameLogic.java GameWindow.java
```

### Run

```bash
java GameWindow
```

Or use the provided scripts:
```bash
# Windows
run.bat

# Mac/Linux
./run.sh
```

---

## 🎯 How to Play

### Mode Selection
- **🤖 AI Mode**: Challenge the AI opponent
- **👥 2-Player Mode**: Play with a friend

### Game Controls

**Action Buttons**:
- **Add 1/2/3**: Add that number to total

**Control Buttons**:
- **New Game**: Fresh round
- **Reset Scores**: Clear all scores
- **Change Mode**: Switch modes
- **Pass Turn** (2-Player): Hand control to next player

### Game Display

- **Current Total**: Large display of running sum
- **Turn Counter**: Which turn number (1, 2, 3...)
- **Turn Indicator**: Whose turn it is
- **Score**: Wins for each player

---

## 🚀 Deployment Guide

### GitHub Pages (Web Version - Recommended)

**Most accessible option for sharing!**

```
1. Create repo on GitHub
2. Upload index.html
3. Enable Pages in Settings
4. Share the live URL
5. Anyone can play with just a link!
```

### Desktop Distribution

For sharing the Java version:

```bash
# Create JAR file
jar cfm NumberTrap.jar manifest.txt GameWindow.class GameLogic.class

# Users download and run:
java -jar NumberTrap.jar
```

---

## 💡 Strategy Tips

**Winning Against AI:**
- Try leaving AI with 17+ total
- If total is 18, any move (1-3) = 21 = AI loses!
- Plan moves backward

**For 2-Player:**
- Same strategy applies
- Coordinate turns if needed
- First to force opponent to 21 wins!

---

## 📁 Files

```
NumberTrap/
├── index.html         # Web game (HTML/CSS/JS)
├── GameLogic.java     # Game logic
├── GameWindow.java    # Desktop GUI
├── run.bat            # Windows launcher
├── run.sh             # Mac/Linux launcher
└── README.md          # Documentation
```

---

## 🔧 Technology Stack

**Web Version**:
- HTML5
- CSS3 (Responsive)
- Vanilla JavaScript

**Desktop Version**:
- Java
- Swing GUI
- OOP Design

---

## 📊 Comparison

| | Web | Desktop |
|---|---|---|
| **Access** | Browser (instant) | Download + Java |
| **Deploy** | GitHub Pages ⭐ | Manual |
| **Cross-platform** | ✅ | ✅ |
| **Performance** | Great | Excellent |

---

## 🎓 Learning Resources

- **Game Theory**: Combinatorial game theory & winning positions
- **AI**: Minimax-inspired strategy algorithm
- **Web Dev**: Pure HTML/CSS/JS (no frameworks)
- **Java**: Swing GUI & OOP patterns

---

## 📄 License

Open source - feel free to use, modify, and distribute!

---

**Enjoy the game! 🎮**
