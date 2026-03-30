# Installation Guide

This guide helps you set up the 2D Game Engine for development or usage.

## System Requirements

- **Java 17 or newer** (required)
- **2GB RAM minimum** (4GB+ recommended)
- **1GB disk space** for installation
- **GPU** with OpenGL 2.1+ support (for rendering)

## Platform-Specific Installation

### Windows

#### 1. Install Java 17+
- Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [Eclipse Adoptium](https://adoptium.net/)
- Run the installer and follow prompts
- Set JAVA_HOME environment variable:
  1. Press `Win + R`, type `sysdm.cpl`
  2. Click `Environment Variables`
  3. Click `New` under "System variables"
  4. Variable name: `JAVA_HOME`
  5. Variable value: `C:\Program Files\Java\jdk-21` (adjust version as needed)
  6. Click OK

#### 2. Install Gradle (Optional but Recommended)
- Download from [gradle.org](https://gradle.org/releases/)
- Extract to `C:\gradle`
- Add to PATH:
  1. Environment Variables > System variables
  2. Select `Path` > Click `Edit`
  3. Click `New` and add `C:\gradle\bin`

#### 3. Clone and Build
```powershell
git clone https://github.com/Rohit4programme/2d-game-engine.git
cd 2d-game-engine
.\gradlew.bat build
.\gradlew.bat run
```

### macOS

#### 1. Install Java 17+
```bash
# Using Homebrew (recommended)
brew install openjdk@17

# Set JAVA_HOME
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc
source ~/.zshrc
```

#### 2. Install Gradle (Optional)
```bash
brew install gradle
```

#### 3. Clone and Build
```bash
git clone https://github.com/Rohit4programme/2d-game-engine.git
cd 2d-game-engine
./gradlew build
./gradlew run
```

### Linux (Ubuntu/Debian)

#### 1. Install Java 17+
```bash
sudo apt update
sudo apt install openjdk-17-jdk

# Verify installation
java -version
```

#### 2. Install Gradle (Optional)
```bash
# Using SDKMAN (recommended)
curl -s "https://get.sdkman.io" | bash
sdk install gradle 8.3

# Or using apt
sudo apt install gradle
```

#### 3. Clone and Build
```bash
git clone https://github.com/Rohit4programme/2d-game-engine.git
cd 2d-game-engine
chmod +x gradlew
./gradlew build
./gradlew run
```

### Docker (Optional)

If you prefer containerized development:

```bash
docker-compose build
docker-compose run --rm game-engine ./gradlew build
```

See [DOCKER.md](DOCKER.md) for details.

## Build & Run Commands

After installation, use these commands:

```bash
# Build the project
./gradlew build          # Linux/macOS
.\gradlew.bat build      # Windows

# Run the editor
./gradlew run            # Linux/macOS
.\gradlew.bat run        # Windows

# Run tests
./gradlew test           # Linux/macOS
.\gradlew.bat test       # Windows

# Clean build
./gradlew clean build    # Linux/macOS
.\gradlew.bat clean build # Windows

# Build executable JAR
./gradlew buildJar       # Linux/macOS
.\gradlew.bat buildJar   # Windows
```

Or use Makefile (Linux/macOS):
```bash
make help    # Show all targets
make build   # Build
make run     # Run editor
make test    # Run tests
```

## Troubleshooting

### "Java not found"
```bash
# Check Java installation
java -version

# If not found, reinstall Java or set JAVA_HOME
export JAVA_HOME=/path/to/jdk17  # Linux/macOS
set JAVA_HOME=C:\path\to\jdk17   # Windows
```

### "Gradle not found"
The project uses Gradle wrapper, so you don't need Gradle installed separately. However:
- Windows: Use `.\gradlew.bat` 
- Linux/macOS: Use `./gradlew`

If you get permission errors on Linux/macOS:
```bash
chmod +x gradlew
```

### Build fails with memory errors
Increase Gradle memory:
```bash
# Linux/macOS
export GRADLE_OPTS="-Xmx2g"

# Windows
set GRADLE_OPTS=-Xmx2g
```

### "Cannot find module" errors
Some IDEs may require Gradle refresh:
```bash
./gradlew --refresh-dependencies
```

## IDE Setup

### IntelliJ IDEA
1. File → Open → Select project folder
2. Wait for Gradle sync
3. Run → Run Main or press Shift+F10

### VS Code
1. Install [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
2. Open project folder
3. Run → Run Without Debugging

### Eclipse
1. File → Import → Gradle Project
2. Select project folder
3. Right-click → Gradle → Refresh

## Next Steps

1. Read [QUICKSTART.md](QUICKSTART.md) for a 30-second start
2. Follow [GETTING_STARTED.md](GETTING_STARTED.md) for detailed usage
3. Review [ARCHITECTURE.md](ARCHITECTURE.md) to understand the design
4. Check [DEVELOPMENT.md](DEVELOPMENT.md) for contributing

## Support

- 📖 [Documentation](README.md)
- 💬 [Discussions](https://github.com/Rohit4programme/2d-game-engine/discussions)
- 🐛 [Issues](https://github.com/Rohit4programme/2d-game-engine/issues)

---

**Happy Coding!** 🎮
