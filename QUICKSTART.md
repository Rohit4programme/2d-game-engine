# Quick Start Guide - 30 Seconds to Running the Editor

## Prerequisites
- Java 17 or newer (`java -version`)
- Git (for cloning)

## Start the Editor (3 Steps)

### 1. Clone the Repository
```bash
git clone https://github.com/Rohit4programme/2d-game-engine.git
cd 2d-game-engine
```

### 2. Build and Run
**On Windows:**
```bash
.\gradlew.bat run
```

**On Linux/macOS:**
```bash
./gradlew run
```

### 3. Start Creating!
The editor launches with a default scene ready to use.

## What's Next?

1. **Create a GameObject** - Click `+` in Hierarchy panel
2. **Add a Sprite** - Add SpriteRenderer component in Inspector
3. **Move it** - Adjust Transform position
4. **Test it** - Click Play button
5. **Save** - Click Save to persist

## Common Commands

| Task | Command |
|------|---------|
| Run Editor | `./gradlew run` |
| Build JAR | `./gradlew buildJar` |
| Run Tests | `./gradlew test` |
| Clean Build | `./gradlew clean build` |
| Project Info | `./gradlew projectInfo` |
| Help | `./gradlew tasks` |

## Keyboard Shortcuts

| Key | Action |
|-----|--------|
| `Space` | Play/Pause |
| `Ctrl+S` | Save Scene |
| `Ctrl+O` | Load Scene |
| Arrow Keys | Move selected object |
| `Delete` | Delete selected object |

## Full Documentation

- **[GETTING_STARTED.md](GETTING_STARTED.md)** - In-depth setup guide
- **[ARCHITECTURE.md](ARCHITECTURE.md)** - System design overview
- **[DEVELOPMENT.md](DEVELOPMENT.md)** - For contributors
- **[README.md](README.md)** - Complete feature list

## Troubleshooting

**Build fails with "JavaFX not found"**
- Solution: Gradle automatically downloads JavaFX. Rebuild with `./gradlew clean build`

**Black screen when running**
- Solution: Ensure your GPU supports OpenGL 2.1+

**Out of memory errors**
- Solution: Increase heap: `export GRADLE_OPTS="-Xmx2g"` then rebuild

## Need Help?

- 📖 Check [GETTING_STARTED.md](GETTING_STARTED.md)
- 🏗️ See [ARCHITECTURE.md](ARCHITECTURE.md) for design patterns
- 💬 Visit [Discussions](https://github.com/Rohit4programme/2d-game-engine/discussions)
- 🐛 Report [Issues](https://github.com/Rohit4programme/2d-game-engine/issues)

---

**You're ready to create!** 🎮

For more details, read the full [README.md](README.md).
