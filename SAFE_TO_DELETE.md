# Safe to Delete - Quick Reference

Use this guide to safely clean your local workspace of unwanted files and directories.

## Safe to Delete (Won't Affect Git)

These files and directories can be safely deleted anytime. Git ignores them, and they'll be regenerated when needed.

### Directories - SAFE TO DELETE
```bash
# Build & Compilation
rm -rf build/          # ./gradlew build regenerates this
rm -rf out/            # IDE output
rm -rf dist/           # Distribution

# Build Tools Cache
rm -rf .gradle/        # ./gradlew rebuilds the cache
rm -rf .m2/            # Maven cache (if used)

# IDE Caches (if present)
rm -rf .idea/          # IntelliJ IDEA
rm -rf .vscode/        # VSCode (workspace settings)
rm -rf .settings/      # Eclipse
rm -rf .nb-gradle/     # NetBeans

# Dependencies (handled by Gradle)
rm -rf lib/            # Manual libraries
rm -rf javafx-lib/     # JavaFX modules
rm -rf node_modules/   # NPM packages (if using)

# Temporary & Cache
rm -rf .gradle-cache/
rm -rf .cache/
rm -rf __pycache__/    # Python cache
rm -rf *.egg-info/     # Python packages

# IDE-Generated
rm -rf target/         # Maven build output
rm -rf .nb-gradle/     # NetBeans
```

### Files - SAFE TO DELETE
```bash
# Logs
rm -f *.log
rm -f error.log
rm -f debug.log

# Compiled Classes
rm -f *.class
rm -f *.pyc

# Temporary Files
rm -f *.swp            # Vim swap
rm -f *.swo            # Vim
rm -f *~               # Backup
rm -f *.bak            # Backup
rm -f *.tmp            # Temporary

# IDE-Generated
rm -f *.iml            # IntelliJ
rm -f .project         # Eclipse
rm -f .classpath       # Eclipse
rm -f .factorypath     # Eclipse

# OS-Generated
rm -f .DS_Store        # macOS
rm -f Thumbs.db        # Windows
rm -f Desktop.ini      # Windows
```

## One-Command Cleanup

### Full Clean (Recommended before committing)
```bash
# Windows PowerShell
Write-Host "Cleaning build and cache files..."
Remove-Item -Recurse -Force build, .gradle, .idea, out -ErrorAction SilentlyContinue
Remove-Item -Recurse -Force *.log -ErrorAction SilentlyContinue
Write-Host "Cleanup complete!"

# Linux/macOS Bash
rm -rf build .gradle .idea out
rm -f *.log
echo "Cleanup complete!"
```

### Using Gradle
```bash
# Clean build (removes build/ directory)
./gradlew clean

# Clean + Rebuild (regenerates everything)
./gradlew clean build
```

## NEVER Delete These
These files and directories are CRITICAL - don't delete them!

```
❌ DO NOT DELETE:
   .git/              # Version control history
   src/               # Source code
   scenes/            # Game scenes
   .github/           # GitHub workflows
   build.gradle       # Build configuration
   gradlew/ gradlew.bat  # Gradle wrapper
   .gitignore         # Git ignore rules
   README.md          # Project documentation
   LICENSE            # License file
```

## If You Accidentally Delete Something

### Restore from Git
```bash
# Check what's gone
git status

# Restore a file
git restore path/to/file.java

# Restore entire directory
git restore path/to/directory/

# Restore everything
git restore .
```

### Undo Deletion (before committing)
```bash
# If you deleted but haven't committed yet
git checkout -- .

# Or specific file
git checkout -- src/MyFile.java
```

## Cleanup Checklist Before Pushing to GitHub

- [ ] Ran `./gradlew clean` to remove build artifacts
- [ ] Deleted unneeded IDE cache folders
- [ ] Removed any log files
- [ ] Ran `git status` - working tree is clean
- [ ] Committed all changes: `git commit -m "..."`
- [ ] Ready to push: `git push origin master`

## Storage Estimation

### Safe to Delete (Without Rebuilding)
```
build/          ~100 MB
.gradle/        ~50 MB
.idea/          ~100 MB
javafx-lib/     ~500 MB
─────────────────────────
Total:          ~750 MB recoverable
```

### Final Repository Size (When Clean)
```
src/            ~500 KB
.github/        ~50 KB
scenes/         ~50 KB
Docs (.md)      ~200 KB
Config files    ~30 KB
─────────────────────────
Total:          ~1-2 MB (very lean!)
```

## Automatic Cleanup Before Commits

Create a Git pre-commit hook (optional):

### On Linux/macOS: `.git/hooks/pre-commit`
```bash
#!/bin/sh
# Clean build artifacts before committing
rm -rf build .gradle
echo "Cleaned build artifacts before commit"
```

Make it executable:
```bash
chmod +x .git/hooks/pre-commit
```

## Questions?

See:
- [GITHUB_BEST_PRACTICES.md](GITHUB_BEST_PRACTICES.md) - What should be in Git
- [CLEANUP_REPORT.md](CLEANUP_REPORT.md) - Detailed cleanup report
- [.gitignore](.gitignore) - Current ignore rules

---

**Remember**: If it can be generated or downloaded, it doesn't belong in Git!
