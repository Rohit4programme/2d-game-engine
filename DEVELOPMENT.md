# Development Guide

This guide helps developers set up their local development environment and contribute to the 2D Game Engine.

## Prerequisites

- **Java Development Kit (JDK)**: Java 17 or newer
  - [Download JDK](https://www.oracle.com/java/technologies/downloads/)
  - Verify: `java -version`

- **Gradle**: 7.0 or newer (comes with gradlew)
  - Verify: `./gradlew --version` or `./gradlew.bat --version`

- **Git**: Latest version
  - [Download Git](https://git-scm.com/)

- **IDE** (Recommended):
  - IntelliJ IDEA Community Edition
  - VS Code with Java Extension Pack
  - Eclipse IDE

## Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/2D_GAME_ENGINE.git
cd 2D_GAME_ENGINE
```

### 2. Build the Project

**On Linux/macOS:**
```bash
./gradlew build
```

**On Windows:**
```bash
.\gradlew.bat build
```

### 3. Run the Editor

**On Linux/macOS:**
```bash
./gradlew run
```

**On Windows:**
```bash
.\gradlew.bat run
```

### 4. Run Tests

```bash
./gradlew test
```

### 5. IDE Setup

#### IntelliJ IDEA
1. Open project: `File > Open` → select project folder
2. Set JDK: `File > Project Structure > Project` → Set Java 17+
3. Gradle sync happens automatically
4. Run: `Run > Run Main` or `Shift+F10`

#### VS Code
1. Install [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
2. Open folder: `File > Open Folder`
3. Create `.vscode/launch.json` for debugging
4. Run: `Run > Run Without Debugging`

#### Eclipse
1. Import: `File > Import > Gradle > Existing Gradle Project`
2. Select project folder
3. Right-click project > `Gradle > Refresh Gradle Project`
4. Run as Java Application

## Project Structure

```
src/
├── main/java/com/gameengine/
│   ├── GameEngine.java              # Engine entry point
│   ├── core/                        # Core systems
│   ├── render/                      # Rendering system
│   ├── physics/                     # Physics engine
│   ├── input/                       # Input handling
│   ├── assets/                      # Asset management
│   ├── editor/                      # GUI editor
│   └── ... (other systems)
└── test/java/                       # Unit tests (when added)

scenes/
├── default_scene.json
└── demo_level.json

build/                              # Build output (auto-generated)
```

## Code Style Guidelines

### Naming Conventions
- **Classes**: PascalCase (e.g., `GameObject`, `SpriteRenderer`)
- **Methods**: camelCase (e.g., `onStart()`, `handleInput()`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_VELOCITY`)
- **Variables**: camelCase (e.g., `isActive`, `deltaTime`)

### Formatting
- **Indentation**: 4 spaces
- **Line Length**: Max 100 characters (aim for 80)
- **Braces**: K&R style (opening brace on same line)

```java
public class Example {
    public void method() {
        if (condition) {
            // code
        }
    }
}
```

### Documentation
- Add Javadoc comments to public methods
- Add inline comments for complex logic
- Keep comments up-to-date with code changes

```java
/**
 * Updates the GameObject each frame.
 * 
 * @param deltaTime Time elapsed since last frame in seconds
 */
public void update(float deltaTime) {
    // Implementation
}
```

## Making Changes

### Creating a Feature Branch

```bash
git checkout -b feature/my-feature
```

Branch naming convention:
- `feature/` - New features
- `bugfix/` - Bug fixes
- `docs/` - Documentation changes
- `refactor/` - Code refactoring
- `test/` - Test improvements

### Commit Messages

Follow conventional commits:

```
type(scope): description

body (optional)

footer (optional)
```

**Types**: `feat`, `fix`, `docs`, `style`, `refactor`, `test`, `chore`

**Examples**:
- `feat(physics): add angular velocity support`
- `fix(editor): resolve NPE in hierarchy panel`
- `docs: update API documentation`

### Testing Your Changes

1. **Build**: `./gradlew build`
2. **Test**: `./gradlew test`
3. **Run Editor**: `./gradlew run`
4. **Manual Testing**: Test your changes in the editor

## Debugging

### Enable Verbose Output
```bash
./gradlew build --info
```

### Debug in IDE

**IntelliJ IDEA**:
1. Set breakpoint (click line number)
2. Run > Debug Main
3. Use Debug panel to step through code

**VS Code**:
1. Create `.vscode/launch.json`
2. Set breakpoints
3. Run > Start Debugging

### Logging

Use SLF4J:
```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyClass {
    private static final Logger logger = LoggerFactory.getLogger(MyClass.class);
    
    public void doSomething() {
        logger.info("Starting operation");
        logger.debug("Debug information: {}", value);
        logger.error("An error occurred", exception);
    }
}
```

## Before Submitting a PR

- [ ] Code follows style guidelines
- [ ] All tests pass: `./gradlew test`
- [ ] Code builds successfully: `./gradlew build`
- [ ] No compiler warnings
- [ ] Javadoc comments added for public methods
- [ ] Changes are documented (README, wiki, etc.)
- [ ] Commit messages are clear and descriptive
- [ ] Branch is up-to-date with main: `git rebase main`

## Common Tasks

### Clean Build
```bash
./gradlew clean build
```

### Update Dependencies
Check `build.gradle` for dependency versions and update as needed.

### Generate Javadoc
```bash
./gradlew javadoc
```

### Profile Performance
Use JProfiler, JetBrains profiler, or Java Flight Recorder for profiling.

## Troubleshooting

### Build Failures
```bash
# Clean and rebuild
./gradlew clean build

# Check Java version
java -version

# Update Gradle wrapper
./gradlew wrapper
```

### Import Issues in IDE
- Clear IDE caches
- Invalidate and reload: `File > Invalidate Caches / Restart` (IntelliJ)
- Delete `.idea` folder and reimport
- Run `./gradlew clean` and rebuild

### Memory Issues
Increase Gradle memory in `gradle.properties`:
```
org.gradle.jvmargs=-Xmx2048m
```

## Additional Resources

- [Java Documentation](https://docs.oracle.com/en/java/javase/17/)
- [Gradle User Guide](https://docs.gradle.org/current/userguide/)
- [JavaFX Documentation](https://openjfx.io/)
- [GSON Library Guide](https://github.com/google/gson/blob/master/UserGuide.md)

## Getting Help

- Check [Discussions](https://github.com/YOUR_USERNAME/2D_GAME_ENGINE/discussions)
- Review [Architecture Documentation](ARCHITECTURE.md)
- Ask in Pull Request comments
- Check existing Issues for similar problems

## Code Review Process

1. Create Pull Request with clear description
2. Pass CI/CD checks (automated build & tests)
3. Code review by maintainers
4. Address review feedback
5. Merge after approval

**Thank you for contributing!** 🎉
