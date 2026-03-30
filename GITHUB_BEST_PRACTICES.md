# GitHub Best Practices for 2D Game Engine

This guide explains what should and shouldn't be uploaded to GitHub, and why.

## ✅ SHOULD Be in GitHub

### Source Code
- **Java files** (`src/main/java/**/*.java`) - All source code
- **Test files** (`src/test/java/**/*.java`) - Unit and integration tests
- **Configuration files** - build.gradle, settings.gradle, gradle.properties
- **Scripts** - gradlew, gradlew.bat (Gradle wrapper - MUST include!)
- **Documentation** - README, GETTING_STARTED, ARCHITECTURE, guides, etc.
- **License** - LICENSE file
- **Configuration** - .editorconfig, .gitattributes
- **.github/** folder - Workflows, issue templates, PR templates

### Assets (Small)
- **Small images** - logo_pro.svg, documentation images
- **Scene files** - scenes/*.json (if reasonably sized)
- **Code examples** - Demo code and samples

### Configuration
- **GitHub workflows** - `.github/workflows/*.yml`
- **Dependabot config** - `.github/dependabot.yml`
- **Docker files** - Dockerfile, docker-compose.yml
- **IDE configs** (select ones):
  - `.editorconfig` ✅ (helps consistency)
  - `.gitattributes` ✅ (normalizes line endings)

## ❌ SHOULD NOT Be in GitHub

### Build Artifacts
```
❌ build/               - Compiled .class files
❌ out/                 - IDE output
❌ target/             - Maven build output
❌ dist/               - Distribution files
❌ *.class             - Compiled bytecode
❌ *.jar               - Built JAR files (except wrapper)
```

### Large Binary/Library Files
```
❌ javafx-lib/         - JavaFX JMOD files (~500MB) ← PROBLEM!
❌ *.jmod             - Java module files
❌ lib/               - 3rd party binaries
❌ node_modules/      - NPM packages
❌ *.exe, *.dmg, *.app - Executables
```

### IDE & Editor Configuration
```
❌ .idea/             - IntelliJ IDEA cache & config
❌ .vscode/*.json     - VSCode workspace settings
❌ .eclipse/          - Eclipse files
❌ *.iml              - IntelliJ module files
❌ .project           - Eclipse project file
❌ .classpath         - Eclipse classpath
❌ .gradle/           - Gradle build cache
```

### Temporary & Cache Files
```
❌ *.log              - Log files
❌ *.swp, *.swo       - Editor swap files
❌ *~                 - Backup files
❌ .DS_Store          - macOS folder metadata
❌ Thumbs.db          - Windows image cache
❌ .cache/            - Any cache directories
```

### Secrets & Credentials
```
❌ .env               - Environment variables
❌ credentials.json   - API keys/tokens
❌ *.pem, *.key      - SSH/TLS keys
❌ secrets.json       - Secrets file
❌ access_tokens      - Any authentication
```

## Managing Dependencies

### ✅ Gradle Handles Dependencies Automatically

The `build.gradle` file declares dependencies, and Gradle downloads them automatically:

```gradle
dependencies {
    implementation 'com.google.code.gson:gson:2.10.1'
    implementation 'org.slf4j:slf4j-api:2.0.9'
    // NO NEED to commit these - Gradle fetches them
}
```

**You never need to:**
- Commit JAR files
- Commit library folders
- Commit maven cache (.m2/)
- Commit gradle cache (.gradle/)

### For JavaFX Specifically

Your current issue: JavaFX JMOD files are in the repo.

**Fix**: Use the Gradle JavaFX plugin (already in build.gradle):
```gradle
javafx {
    version = '21'
    modules = ['javafx.controls', 'javafx.graphics', ...]
}
```

This automatically:
- ✅ Downloads correct javafxversion for your OS
- ✅ Manages modules
- ✅ Handles classpath
- ✅ Requires NO local javafx-lib/ folder

### To Clean Up Existing Local Javafx-lib/

```bash
# Keep local copy for development (ignored by git)
# Just let Gradle download it when needed
# Delete if you want Gradle to re-download:
rm -r javafx-lib/

# Gradle will re-download on next build
./gradlew clean build
```

## Current Repository Status

### Problems Found
1. ❌ **javafx-lib/** - 500MB of binary files (JUST REMOVED)
2. ⚠️ **scenes/*.json** - Keep this (small, useful)
3. ✅ **All source code** - Good!
4. ✅ **Documentation** - Good!
5. ✅ **Build scripts** - Good!

### Fixed
- ✅ Updated .gitignore with proper patterns
- ✅ Removed javafx-lib/ from Git tracking
- ✅ Added comprehensive ignore rules
- ✅ Documented best practices

## Files That MUST Be in Repository

These are critical for building/running the project:

| File | Purpose | Include? |
|------|---------|----------|
| `build.gradle` | Build config | ✅ YES |
| `settings.gradle` | Project structure | ✅ YES |
| `gradle.properties` | Build properties | ✅ YES |
| `gradlew` | Gradle wrapper (Unix) | ✅ YES |
| `gradlew.bat` | Gradle wrapper (Windows) | ✅ YES |
| `gradle/wrapper/` | Wrapper metadata | ✅ YES |
| `.gitignore` | What to ignore | ✅ YES |
| `src/` | Source code | ✅ YES |
| `README.md` | Documentation | ✅ YES |

## Files That Should NEVER Be in Repository

These are security/privacy risks:

```bash
# DANGEROUS - Never commit!
.env                    # API keys, passwords
credentials.json        # Auth tokens
*.pem, *.key           # SSH/TLS keys
secrets.yml            # Secret configs
.aws/credentials       # AWS credentials
.git/config            # Local git config with tokens
```

Use `.gitignore` to prevent accidental commits:
```gitignore
.env
.env.local
credentials.json
*.key
*.pem
.aws/credentials
```

## Best Practices Checklist

- [ ] Source code (.java files) - Included
- [ ] Build config (build.gradle) - Included
- [ ] Gradle wrapper - Included & committed
- [ ] Documentation - Included
- [ ] `.gitignore` - Proper patterns
- [ ] IDE files (.idea/, .vscode/) - Ignored
- [ ] Build artifacts (build/, out/) - Ignored
- [ ] Dependencies (lib/, .gradle/) - Ignored
- [ ] Large binaries (*.jmod, *.jar) - Ignored
- [ ] Secrets (.env, credentials) - Ignored
- [ ] Log files - Ignored
- [ ] Cache files (.DS_Store, Thumbs.db) - Ignored

## Next Steps

### 1. Verify Repository is Clean
```bash
git status
git clean -fd          # Preview what would be deleted
git clean -fdx         # Remove untracked files
```

### 2. Add & Commit Changes
```bash
git add .
git commit -m "chore: Update .gitignore and remove large binary files"
```

### 3. Push to GitHub
```bash
git push origin master
```

### 4. Verify on GitHub
- Visit: https://github.com/Rohit4programme/2d-game-engine
- Check repository size decreased
- Verify javafx-lib/ no longer shows

## Repository Size Comparison

**Before cleanup:**
- With javafx-lib: ~500MB+ (BAD!)

**After cleanup:**
- Without javafx-lib: ~50MB (GOOD!)
- Faster clones
- Less bandwidth
- Cleaner repository

## References

- [GitHub - Ignoring Files](https://docs.github.com/en/get-started/getting-started-with-git/ignoring-files)
- [Gitignore Best Practices](https://github.com/github/gitignore)
- [Don't Commit Binaries](https://docs.github.com/en/repositories/working-with-files/managing-large-files/about-git-large-file-storage)

---

**Rule of Thumb**: If it can be generated (compiled, downloaded, or created from source), it shouldn't be in Git.

For questions, see [DEVELOPMENT.md](DEVELOPMENT.md) or [contributing guidelines](CONTRIBUTING.md).
