# 🚀 Quick Start Guide

Get the Multiplayer Dice Game running in under 5 minutes!

## Prerequisites Check

```bash
# Check Java version (need 11+)
java -version

# Check Maven (optional but recommended)
mvn -version
```

Don't have Java? Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/).

## Option 1: Run with Maven (Easiest)

```bash
# Clone the repository
git clone https://github.com/yourusername/multiplayer-dice-game.git
cd multiplayer-dice-game

# Run immediately (Maven will handle everything)
mvn clean compile exec:java
```

That's it! The game window should open.

## Option 2: Run with IDE

### IntelliJ IDEA
1. Open IntelliJ IDEA
2. Click **File → Open** → Select project folder
3. Wait for Maven import to complete
4. Right-click `Main.java` → **Run 'Main.main()'**

### Eclipse
1. Open Eclipse
2. Click **File → Import → Existing Maven Projects**
3. Select project folder → **Finish**
4. Right-click `Main.java` → **Run As → Java Application**

### VS Code
1. Open VS Code
2. Install "Extension Pack for Java"
3. Open project folder
4. Open `Main.java`
5. Click **Run** button or press `F5`

## Option 3: Create Executable JAR

```bash
# Build JAR file
mvn clean package

# Run the JAR
java -jar target/multiplayer-dice-game-1.0.0.jar
```

Now you can distribute this JAR file to anyone with Java installed!

## 🎮 Playing Your First Game

1. **New Game** - Select number of players (2-6)
2. **Enter Names** - Optionally customize player names
3. **Roll Dice** - Click "Roll Dice" button
4. **Hold Dice** - Click individual dice to keep them
5. **Re-roll** - Roll again (up to 3 times)
6. **End Turn** - Click "End Turn" when satisfied
7. **Win** - First to target score wins!

## ⚙️ Customization

### Change Target Score
1. Click **Game → Settings**
2. Enter new target score
3. Click **Save**

### Learn Rules
- Click **Help → How to Play** for detailed rules
- See scoring combinations and gameplay tips

## 🐛 Troubleshooting

### "Java not found"
- Install Java JDK 11 or higher
- Set JAVA_HOME environment variable

### "Maven not found"
- Install Maven from [maven.apache.org](https://maven.apache.org)
- Or use IDE's built-in Maven

### "Port already in use" or similar errors
- This is a local GUI app, no ports needed!
- Just restart the application

### Window doesn't appear
- Check if window is behind other windows
- Try running from terminal to see error messages

## 📝 Next Steps

- ⭐ Star the repository
- 🍴 Fork and customize
- 🐛 Report bugs
- 💡 Suggest features
- 🤝 Contribute improvements

## 💬 Need Help?

- 📖 Read the full [README.md](README.md)
- 🐛 Check [Issues](https://github.com/yourusername/multiplayer-dice-game/issues)
- 💬 Ask questions in Discussions

Enjoy the game! 🎲
