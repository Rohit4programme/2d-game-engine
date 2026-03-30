# Makefile for 2D Game Engine
# Convenient shortcuts for common development tasks

.PHONY: help build run test clean rebuild editor jar lint format

# Color output
RED := \033[0;31m
GREEN := \033[0;32m
YELLOW := \033[0;33m
NC := \033[0m # No Color

help:
	@echo "$(GREEN)2D Game Engine - Build Targets$(NC)"
	@echo "=================================="
	@echo "$(YELLOW)make build$(NC)       - Build the project"
	@echo "$(YELLOW)make run$(NC)         - Run the editor"
	@echo "$(YELLOW)make test$(NC)        - Run all tests"
	@echo "$(YELLOW)make clean$(NC)       - Clean build artifacts"
	@echo "$(YELLOW)make rebuild$(NC)     - Clean and rebuild"
	@echo "$(YELLOW)make jar$(NC)         - Build executable JAR"
	@echo "$(YELLOW)make editor$(NC)      - Run the editor (alias for run)"
	@echo "$(YELLOW)make lint$(NC)        - Check code style"
	@echo "$(YELLOW)make help$(NC)        - Show this help message"
	@echo ""
	@echo "Examples:"
	@echo "  make run          # Launch the editor"
	@echo "  make clean build  # Full rebuild"

build:
	@echo "$(GREEN)Building project...$(NC)"
	./gradlew build
	@echo "$(GREEN)✓ Build complete$(NC)"

run:
	@echo "$(GREEN)Starting 2D Game Engine Editor...$(NC)"
	./gradlew run

editor: run

test:
	@echo "$(GREEN)Running tests...$(NC)"
	./gradlew test
	@echo "$(GREEN)✓ Tests complete$(NC)"

clean:
	@echo "$(GREEN)Cleaning project...$(NC)"
	./gradlew clean
	@echo "$(GREEN)✓ Clean complete$(NC)"

rebuild: clean build
	@echo "$(GREEN)✓ Full rebuild complete$(NC)"

jar:
	@echo "$(GREEN)Building executable JAR...$(NC)"
	./gradlew buildJar
	@echo "$(GREEN)✓ JAR created at build/libs/$(NC)"

lint:
	@echo "$(GREEN)Checking code style...$(NC)"
	./gradlew check
	@echo "$(GREEN)✓ Style check complete$(NC)"

format:
	@echo "$(GREEN)Note: Use your IDE for auto-format (Ctrl+Alt+L in IntelliJ)$(NC)"

.DEFAULT_GOAL := help
