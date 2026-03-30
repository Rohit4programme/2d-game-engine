# Contributing to 2D Game Engine

Thank you for your interest in contributing to the 2D Game Engine! We welcome contributions from everyone.

## Code of Conduct

Please read and follow our [Code of Conduct](CODE_OF_CONDUCT.md).

## How to Contribute

### Reporting Bugs

Before creating a bug report, please check the issue list to ensure it hasn't been reported already.

**To report a bug:**
1. Use a clear, descriptive title
2. Describe the exact steps to reproduce the problem
3. Provide specific examples to demonstrate the steps
4. Describe the observed behavior and what you expected instead
5. Include screenshots and animated GIFs if possible
6. Specify your environment (OS, Java version, etc.)

### Suggesting Enhancements

**To suggest an enhancement:**
1. Use a clear, descriptive title
2. Provide a detailed description of the suggested improvement
3. List examples of other game engines that have similar features
4. Explain why this enhancement would be useful

### Pull Requests

1. **Fork** the repository and create your branch from `main`
   ```bash
   git checkout -b feature/your-feature-name
   ```

2. **Follow Code Style**
   - Use proper Java naming conventions (camelCase for variables/methods, PascalCase for classes)
   - Keep methods focused and under 50 lines when possible
   - Add meaningful comments for complex logic
   - Update documentation to reflect any changes

3. **Compile and Test**
   ```bash
   javac -d build/classes -cp build/classes src/main/java/com/gameengine/**/*.java
   java -cp build/classes com.gameengine.test.AdvancedFeaturesTest
   ```

4. **Commit Standards**
   - Use clear, descriptive commit messages
   - Reference issues when applicable (e.g., "Fixes #123")
   - Keep commits atomic and focused on a single feature/fix

5. **Submit Your PR**
   - Provide a detailed description of the changes
   - Link to any related issues
   - Include screenshots/GIFs for UI changes
   - Ensure all tests pass

## Development Setup

### Prerequisites
- Java Development Kit 24 or higher
- Git

### Getting Started
```bash
# Clone the repository
git clone https://github.com/yourusername/2D_GAME_ENGINE.git
cd 2D_GAME_ENGINE

# Compile the engine
javac -d build/classes -cp build/classes src/main/java/com/gameengine/**/*.java

# Run tests
java -cp build/classes com.gameengine.test.AdvancedFeaturesTest

# Launch the editor
java -cp build/classes com.gameengine.editor.swing.FullEditorPro
```

## Project Structure

```
src/main/java/com/gameengine/
├── core/                 # Core engine systems
├── physics/              # Physics engine
├── render/               # Rendering systems
├── editor/               # Editor UI
├── events/               # Event system
├── animation/            # Animation systems
├── audio/                # Audio management
├── ai/                   # AI systems
└── [other systems]
```

## Areas for Contribution

- **Documentation:** Help improve guides, API docs, and tutorials
- **Features:** Add new engine systems (see COMPLETE_FEATURES.md)
- **Bug Fixes:** Fix existing issues and improve stability
- **Tests:** Write comprehensive tests for new features
- **Editor Enhancements:** Improve the GUI editor experience
- **Examples:** Create sample games and demonstrations

## Testing

- All new features should have corresponding tests
- Run the test suite before submitting PR: `AdvancedFeaturesTest.java`
- Ensure existing tests still pass

## Code Review Process

1. At least one maintainer review required
2. Automated tests must pass
3. Code style must be consistent
4. Documentation should be updated

## Questions?

Feel free to:
- Open an issue with the question label
- Reach out to maintainers
- Create a discussion thread

## License

By contributing, you agree that your contributions will be licensed under its MIT License.

---

**Happy Coding! 🚀**
