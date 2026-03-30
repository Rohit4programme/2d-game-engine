FROM eclipse-temurin:21-jdk

LABEL maintainer="2D Game Engine Team"
LABEL description="2D Game Engine Docker image with JavaFX support"

# Install required packages for JavaFX GUI support
RUN apt-get update && apt-get install -y \
    libgl1-mesa-glx \
    libxrender1 \
    libxext6 \
    libxrandr2 \
    && rm -rf /var/lib/apt/lists/*

# Set working directory
WORKDIR /2d-game-engine

# Copy project files
COPY . .

# Build the project
RUN ./gradlew build --no-daemon

# Expose ports if needed
# EXPOSE 8080

# Default command - show help
CMD ["./gradlew", "tasks"]

# To run the editor (requires X11 forwarding):
# docker run -e DISPLAY=$DISPLAY -v /tmp/.X11-unix:/tmp/.X11-unix -v $(pwd):/2d-game-engine 2d-game-engine ./gradlew run
