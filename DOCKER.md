# Docker Compose - Quick reference

## Building the Docker image
```bash
docker-compose build
```

## Running a build inside Docker
```bash
docker-compose run --rm game-engine ./gradlew build
```

## Running tests inside Docker
```bash
docker-compose run --rm game-engine ./gradlew test
```

## Running the editor with X11 forwarding (Linux only)
```bash
# First, allow Docker to access your X11 display
xhost +local:docker

# Then run the editor
docker-compose run --rm game-engine ./gradlew run

# Disable X11 access when done
xhost -local:docker
```

## Interactive shell
```bash
docker-compose run --rm game-engine bash
```

## Notes
- Docker support is optional - use local Gradle if preferred
- X11 forwarding only works on Linux for GUI applications
- Windows and macOS users should use local Gradle instead
- Requires Docker and Docker Compose to be installed
